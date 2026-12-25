package org.luaj.vm2.luajc;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Hashtable;
import org.luaj.vm2.Lua;
import org.luaj.vm2.LuaString;
import org.luaj.vm2.Print;
import org.luaj.vm2.Prototype;
import org.luaj.vm2.Upvaldesc;

public class ProtoInfo {
   public final String name;
   public final Prototype prototype;
   public final ProtoInfo[] subprotos;
   public final BasicBlock[] blocks;
   public final BasicBlock[] blocklist;
   public final VarInfo[] params;
   public final VarInfo[][] vars;
   public final UpvalInfo[] upvals;
   public final UpvalInfo[][] openups;

   public ProtoInfo(Prototype var1, String var2) {
      this(var1, var2, null);
   }

   private ProtoInfo(Prototype var1, String var2, UpvalInfo[] var3) {
      this.name = var2;
      this.prototype = var1;
      this.upvals = var3 != null ? var3 : new UpvalInfo[]{new UpvalInfo(this)};
      this.subprotos = var1.p != null && var1.p.length > 0 ? new ProtoInfo[var1.p.length] : null;
      this.blocks = BasicBlock.findBasicBlocks(var1);
      this.blocklist = BasicBlock.findLiveBlocks(this.blocks);
      this.params = new VarInfo[var1.maxstacksize];

      for (int var4 = 0; var4 < var1.maxstacksize; var4++) {
         VarInfo var5 = VarInfo.PARAM(var4);
         this.params[var4] = var5;
      }

      this.vars = this.findVariables();
      this.replaceTrivialPhiVariables();
      this.openups = new UpvalInfo[var1.maxstacksize][];
      this.findUpvalues();
   }

   @Override
   public String toString() {
      StringBuffer var1 = new StringBuffer();
      var1.append("proto '" + this.name + "'\n");
      int var2 = 0;

      for (int var3 = this.upvals != null ? this.upvals.length : 0; var2 < var3; var2++) {
         var1.append(" up[" + var2 + "]: " + this.upvals[var2] + "\n");
      }

      for (BasicBlock var5 : this.blocklist) {
         int var6 = var5.pc0;
         var1.append("  block " + var5.toString());
         this.appendOpenUps(var1, -1);

         for (int var7 = var6; var7 <= var5.pc1; var7++) {
            this.appendOpenUps(var1, var7);
            var1.append("     ");

            for (int var8 = 0; var8 < this.prototype.maxstacksize; var8++) {
               VarInfo var9 = this.vars[var8][var7];
               String var10 = var9 == null
                  ? ""
                  : (var9.upvalue != null ? (!var9.upvalue.rw ? "[C] " : (var9.allocupvalue && var9.pc == var7 ? "[*] " : "[]  ")) : "    ");
               String var11 = var9 == null ? "null   " : String.valueOf(var9);
               var1.append(var11 + var10);
            }

            var1.append("  ");
            ByteArrayOutputStream var19 = new ByteArrayOutputStream();
            PrintStream var20 = Print.ps;
            Print.ps = new PrintStream(var19);

            try {
               Print.printOpCode(this.prototype, var7);
            } finally {
               Print.ps.close();
               Print.ps = var20;
            }

            var1.append(var19.toString());
            var1.append("\n");
         }
      }

      var2 = 0;

      for (int var18 = this.subprotos != null ? this.subprotos.length : 0; var2 < var18; var2++) {
         var1.append(this.subprotos[var2].toString());
      }

      return var1.toString();
   }

   private void appendOpenUps(StringBuffer var1, int var2) {
      for (int var3 = 0; var3 < this.prototype.maxstacksize; var3++) {
         VarInfo var4 = var2 < 0 ? this.params[var3] : this.vars[var3][var2];
         if (var4 != null && var4.pc == var2 && var4.allocupvalue) {
            var1.append("    open: " + var4.upvalue + "\n");
         }
      }
   }

   private VarInfo[][] findVariables() {
      int var1 = this.prototype.code.length;
      int var2 = this.prototype.maxstacksize;
      VarInfo[][] var3 = new VarInfo[var2][];

      for (int var4 = 0; var4 < var3.length; var4++) {
         var3[var4] = new VarInfo[var1];
      }

      for (BasicBlock var7 : this.blocklist) {
         BasicBlock var8 = var7;
         int var9 = var8.prev != null ? var8.prev.length : 0;

         for (int var10 = 0; var10 < var2; var10++) {
            VarInfo var11 = null;
            if (var9 == 0) {
               var11 = this.params[var10];
            } else if (var9 == 1) {
               var11 = var3[var10][var8.prev[0].pc1];
            } else {
               for (int var12 = 0; var12 < var9; var12++) {
                  BasicBlock var13 = var8.prev[var12];
                  if (var3[var10][var13.pc1] == VarInfo.INVALID) {
                     var11 = VarInfo.INVALID;
                  }
               }
            }

            if (var11 == null) {
               var11 = VarInfo.PHI(this, var10, var8.pc0);
            }

            var3[var10][var8.pc0] = var11;
         }

         for (int var20 = var8.pc0; var20 <= var8.pc1; var20++) {
            if (var20 > var8.pc0) {
               propogateVars(var3, var20 - 1, var20);
            }

            int var14 = this.prototype.code[var20];
            int var15 = Lua.GET_OPCODE(var14);
            switch (var15) {
               case 0:
               case 19:
               case 20:
               case 21:
               case 28:
                  int var45 = Lua.GETARG_A(var14);
                  int var60 = Lua.GETARG_B(var14);
                  var3[var60][var20].isreferenced = true;
                  var3[var45][var20] = new VarInfo(var45, var20);
                  break;
               case 1:
               case 3:
               case 5:
               case 11:
                  int var44 = Lua.GETARG_A(var14);
                  var3[var44][var20] = new VarInfo(var44, var20);
                  break;
               case 2:
               default:
                  throw new IllegalStateException("unhandled opcode: " + var14);
               case 4:
                  int var43 = Lua.GETARG_A(var14);

                  for (int var59 = Lua.GETARG_B(var14); var59-- >= 0; var43++) {
                     var3[var43][var20] = new VarInfo(var43, var20);
                  }
                  break;
               case 6:
                  int var42 = Lua.GETARG_A(var14);
                  int var70 = Lua.GETARG_C(var14);
                  if (!Lua.ISK(var70)) {
                     var3[var70][var20].isreferenced = true;
                  }

                  var3[var42][var20] = new VarInfo(var42, var20);
                  break;
               case 7:
                  int var41 = Lua.GETARG_A(var14);
                  int var58 = Lua.GETARG_B(var14);
                  int var69 = Lua.GETARG_C(var14);
                  var3[var58][var20].isreferenced = true;
                  if (!Lua.ISK(var69)) {
                     var3[var69][var20].isreferenced = true;
                  }

                  var3[var41][var20] = new VarInfo(var41, var20);
                  break;
               case 8:
                  int var57 = Lua.GETARG_B(var14);
                  int var68 = Lua.GETARG_C(var14);
                  if (!Lua.ISK(var57)) {
                     var3[var57][var20].isreferenced = true;
                  }

                  if (!Lua.ISK(var68)) {
                     var3[var68][var20].isreferenced = true;
                  }
                  break;
               case 9:
               case 27:
                  int var40 = Lua.GETARG_A(var14);
                  var3[var40][var20].isreferenced = true;
                  break;
               case 10:
                  int var39 = Lua.GETARG_A(var14);
                  int var56 = Lua.GETARG_B(var14);
                  int var67 = Lua.GETARG_C(var14);
                  var3[var39][var20].isreferenced = true;
                  if (!Lua.ISK(var56)) {
                     var3[var56][var20].isreferenced = true;
                  }

                  if (!Lua.ISK(var67)) {
                     var3[var67][var20].isreferenced = true;
                  }
                  break;
               case 12:
                  int var38 = Lua.GETARG_A(var14);
                  int var55 = Lua.GETARG_B(var14);
                  int var66 = Lua.GETARG_C(var14);
                  var3[var55][var20].isreferenced = true;
                  if (!Lua.ISK(var66)) {
                     var3[var66][var20].isreferenced = true;
                  }

                  var3[var38][var20] = new VarInfo(var38, var20);
                  var3[var38 + 1][var20] = new VarInfo(var38 + 1, var20);
                  break;
               case 13:
               case 14:
               case 15:
               case 16:
               case 17:
               case 18:
                  int var37 = Lua.GETARG_A(var14);
                  int var54 = Lua.GETARG_B(var14);
                  int var65 = Lua.GETARG_C(var14);
                  if (!Lua.ISK(var54)) {
                     var3[var54][var20].isreferenced = true;
                  }

                  if (!Lua.ISK(var65)) {
                     var3[var65][var20].isreferenced = true;
                  }

                  var3[var37][var20] = new VarInfo(var37, var20);
                  break;
               case 22:
                  int var36 = Lua.GETARG_A(var14);
                  int var53 = Lua.GETARG_B(var14);

                  for (int var64 = Lua.GETARG_C(var14); var53 <= var64; var53++) {
                     var3[var53][var20].isreferenced = true;
                  }

                  var3[var36][var20] = new VarInfo(var36, var20);
                  break;
               case 23:
                  int var34 = Lua.GETARG_A(var14);
                  if (var34 > 0) {
                     var34--;

                     while (var34 < var2) {
                        var3[var34][var20] = VarInfo.INVALID;
                        var34++;
                     }
                  }
                  break;
               case 24:
               case 25:
               case 26:
                  int var52 = Lua.GETARG_B(var14);
                  int var63 = Lua.GETARG_C(var14);
                  if (!Lua.ISK(var52)) {
                     var3[var52][var20].isreferenced = true;
                  }

                  if (!Lua.ISK(var63)) {
                     var3[var63][var20].isreferenced = true;
                  }
                  break;
               case 29:
                  int var33 = Lua.GETARG_A(var14);
                  int var51 = Lua.GETARG_B(var14);
                  int var62 = Lua.GETARG_C(var14);
                  var3[var33][var20].isreferenced = true;
                  var3[var33][var20].isreferenced = true;

                  for (int var76 = 1; var76 <= var51 - 1; var76++) {
                     var3[var33 + var76][var20].isreferenced = true;
                  }

                  for (int var77 = 0; var77 <= var62 - 2; var33++) {
                     var3[var33][var20] = new VarInfo(var33, var20);
                     var77++;
                  }

                  while (var33 < var2) {
                     var3[var33][var20] = VarInfo.INVALID;
                     var33++;
                  }
                  break;
               case 30:
                  int var32 = Lua.GETARG_A(var14);
                  int var50 = Lua.GETARG_B(var14);
                  var3[var32][var20].isreferenced = true;

                  for (int var75 = 1; var75 <= var50 - 1; var75++) {
                     var3[var32 + var75][var20].isreferenced = true;
                  }
                  break;
               case 31:
                  int var31 = Lua.GETARG_A(var14);
                  int var49 = Lua.GETARG_B(var14);

                  for (int var74 = 0; var74 <= var49 - 2; var74++) {
                     var3[var31 + var74][var20].isreferenced = true;
                  }
                  break;
               case 32:
                  int var30 = Lua.GETARG_A(var14);
                  var3[var30][var20].isreferenced = true;
                  var3[var30 + 2][var20].isreferenced = true;
                  var3[var30][var20] = new VarInfo(var30, var20);
                  var3[var30][var20].isreferenced = true;
                  var3[var30 + 1][var20].isreferenced = true;
                  var3[var30 + 3][var20] = new VarInfo(var30 + 3, var20);
                  break;
               case 33:
                  int var29 = Lua.GETARG_A(var14);
                  var3[var29 + 2][var20].isreferenced = true;
                  var3[var29][var20] = new VarInfo(var29, var20);
                  break;
               case 34:
                  int var25 = Lua.GETARG_A(var14);
                  int var61 = Lua.GETARG_C(var14);
                  var3[var25++][var20].isreferenced = true;
                  var3[var25++][var20].isreferenced = true;
                  var3[var25++][var20].isreferenced = true;

                  for (int var73 = 0; var73 < var61; var25++) {
                     var3[var25][var20] = new VarInfo(var25, var20);
                     var73++;
                  }

                  while (var25 < var2) {
                     var3[var25][var20] = VarInfo.INVALID;
                     var25++;
                  }
                  break;
               case 35:
                  int var24 = Lua.GETARG_A(var14);
                  var3[var24 + 1][var20].isreferenced = true;
                  var3[var24][var20] = new VarInfo(var24, var20);
                  break;
               case 36:
                  int var23 = Lua.GETARG_A(var14);
                  int var48 = Lua.GETARG_B(var14);
                  var3[var23][var20].isreferenced = true;

                  for (int var72 = 1; var72 <= var48; var72++) {
                     var3[var23 + var72][var20].isreferenced = true;
                  }
                  break;
               case 37:
                  int var22 = Lua.GETARG_A(var14);
                  int var47 = Lua.GETARG_Bx(var14);
                  Upvaldesc[] var71 = this.prototype.p[var47].upvalues;
                  int var17 = 0;

                  for (int var18 = var71.length; var17 < var18; var17++) {
                     if (var71[var17].instack) {
                        var3[var71[var17].idx][var20].isreferenced = true;
                     }
                  }

                  var3[var22][var20] = new VarInfo(var22, var20);
                  break;
               case 38:
                  int var21 = Lua.GETARG_A(var14);
                  int var46 = Lua.GETARG_B(var14);

                  for (int var16 = 1; var16 < var46; var21++) {
                     var3[var21][var20] = new VarInfo(var21, var20);
                     var16++;
                  }

                  if (var46 == 0) {
                     while (var21 < var2) {
                        var3[var21][var20] = VarInfo.INVALID;
                        var21++;
                     }
                  }
            }
         }
      }

      return var3;
   }

   private static void propogateVars(VarInfo[][] var0, int var1, int var2) {
      int var3 = 0;

      for (int var4 = var0.length; var3 < var4; var3++) {
         var0[var3][var2] = var0[var3][var1];
      }
   }

   private void replaceTrivialPhiVariables() {
      for (BasicBlock var4 : this.blocklist) {
         for (int var5 = 0; var5 < this.prototype.maxstacksize; var5++) {
            VarInfo var6 = this.vars[var5][var4.pc0];
            VarInfo var7 = var6.resolvePhiVariableValues();
            if (var7 != null) {
               this.substituteVariable(var5, var6, var7);
            }
         }
      }
   }

   private void substituteVariable(int var1, VarInfo var2, VarInfo var3) {
      int var4 = 0;

      for (int var5 = this.prototype.code.length; var4 < var5; var4++) {
         this.replaceAll(this.vars[var1], this.vars[var1].length, var2, var3);
      }
   }

   private void replaceAll(VarInfo[] var1, int var2, VarInfo var3, VarInfo var4) {
      for (int var5 = 0; var5 < var2; var5++) {
         if (var1[var5] == var3) {
            var1[var5] = var4;
         }
      }
   }

   private void findUpvalues() {
      int[] var1 = this.prototype.code;
      int var2 = var1.length;
      String[] var3 = this.findInnerprotoNames();

      for (int var4 = 0; var4 < var2; var4++) {
         if (Lua.GET_OPCODE(var1[var4]) == 37) {
            int var5 = Lua.GETARG_Bx(var1[var4]);
            Prototype var6 = this.prototype.p[var5];
            UpvalInfo[] var7 = new UpvalInfo[var6.upvalues.length];
            String var8 = this.name + "$" + var3[var5];

            for (int var9 = 0; var9 < var6.upvalues.length; var9++) {
               Upvaldesc var10 = var6.upvalues[var9];
               var7[var9] = var10.instack ? this.findOpenUp(var4, var10.idx) : this.upvals[var10.idx];
            }

            this.subprotos[var5] = new ProtoInfo(var6, var8, var7);
         }
      }

      for (int var11 = 0; var11 < var2; var11++) {
         if (Lua.GET_OPCODE(var1[var11]) == 9) {
            this.upvals[Lua.GETARG_B(var1[var11])].rw = true;
         }
      }
   }

   private UpvalInfo findOpenUp(int var1, int var2) {
      if (this.openups[var2] == null) {
         this.openups[var2] = new UpvalInfo[this.prototype.code.length];
      }

      if (this.openups[var2][var1] != null) {
         return this.openups[var2][var1];
      }

      UpvalInfo var3 = new UpvalInfo(this, var1, var2);
      int var4 = 0;

      for (int var5 = this.prototype.code.length; var4 < var5; var4++) {
         if (this.vars[var2][var4] != null && this.vars[var2][var4].upvalue == var3) {
            this.openups[var2][var4] = var3;
         }
      }

      return var3;
   }

   public boolean isUpvalueAssign(int var1, int var2) {
      VarInfo var3 = var1 < 0 ? this.params[var2] : this.vars[var2][var1];
      return var3 != null && var3.upvalue != null && var3.upvalue.rw;
   }

   public boolean isUpvalueCreate(int var1, int var2) {
      VarInfo var3 = var1 < 0 ? this.params[var2] : this.vars[var2][var1];
      return var3 != null && var3.upvalue != null && var3.upvalue.rw && var3.allocupvalue && var1 == var3.pc;
   }

   public boolean isUpvalueRefer(int var1, int var2) {
      if (var1 > 0 && this.vars[var2][var1] != null && this.vars[var2][var1].pc == var1 && this.vars[var2][var1 - 1] != null) {
         var1--;
      }

      VarInfo var3 = var1 < 0 ? this.params[var2] : this.vars[var2][var1];
      return var3 != null && var3.upvalue != null && var3.upvalue.rw;
   }

   public boolean isInitialValueUsed(int var1) {
      VarInfo var2 = this.params[var1];
      return var2.isreferenced;
   }

   public boolean isReadWriteUpvalue(UpvalInfo var1) {
      return var1.rw;
   }

   private String[] findInnerprotoNames() {
      if (this.prototype.p.length <= 0) {
         return null;
      }

      String[] var1 = new String[this.prototype.p.length];
      Hashtable var2 = new Hashtable();
      int[] var3 = this.prototype.code;
      int var4 = var3.length;

      for (int var5 = 0; var5 < var4; var5++) {
         if (Lua.GET_OPCODE(var3[var5]) == 37) {
            int var6 = Lua.GETARG_Bx(var3[var5]);
            String var7 = null;
            int var8 = var3[var5 + 1];
            switch (Lua.GET_OPCODE(var8)) {
               case 8:
               case 10:
                  int var13 = Lua.GETARG_B(var8);
                  if (Lua.ISK(var13)) {
                     var7 = this.prototype.k[var13 & 0xFF].tojstring();
                  }
                  break;
               case 9:
                  int var12 = Lua.GETARG_B(var8);
                  LuaString var15 = this.prototype.upvalues[var12].name;
                  if (var15 != null) {
                     var7 = var15.tojstring();
                  }
                  break;
               default:
                  int var9 = Lua.GETARG_A(var3[var5]);
                  LuaString var10 = this.prototype.getlocalname(var9 + 1, var5 + 1);
                  if (var10 != null) {
                     var7 = var10.tojstring();
                  }
            }

            var7 = var7 != null ? toJavaClassPart(var7) : String.valueOf(var6);
            if (var2.containsKey(var7)) {
               String var14 = var7;
               int var16 = 1;

               do {
                  var7 = var14 + '$' + var16++;
               } while (var2.containsKey(var7));
            }

            var2.put(var7, Boolean.TRUE);
            var1[var6] = var7;
         }
      }

      return var1;
   }

   private static String toJavaClassPart(String var0) {
      int var1 = var0.length();
      StringBuffer var2 = new StringBuffer(var1);

      for (int var3 = 0; var3 < var1; var3++) {
         var2.append(Character.isJavaIdentifierPart(var0.charAt(var3)) ? var0.charAt(var3) : '_');
      }

      return var2.toString();
   }
}
