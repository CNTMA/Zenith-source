package org.luaj.vm2.luajc;

import org.luaj.vm2.LocVars;
import org.luaj.vm2.Lua;
import org.luaj.vm2.Prototype;
import org.luaj.vm2.Upvaldesc;

public class JavaGen {
   public final String classname;
   public final byte[] bytecode;
   public final JavaGen[] inners;

   public JavaGen(Prototype var1, String var2, String var3, boolean var4) {
      this(new ProtoInfo(var1, var2), var2, var3, var4);
   }

   private JavaGen(ProtoInfo var1, String var2, String var3, boolean var4) {
      this.classname = var2;
      JavaBuilder var5 = new JavaBuilder(var1, var2, var3);
      this.scanInstructions(var1, var2, var5);

      for (int var6 = 0; var6 < var1.prototype.locvars.length; var6++) {
         LocVars var7 = var1.prototype.locvars[var6];
         var5.setVarStartEnd(var6, var7.startpc, var7.endpc, var7.varname.tojstring());
      }

      this.bytecode = var5.completeClass(var4);
      if (var1.subprotos != null) {
         int var8 = var1.subprotos.length;
         this.inners = new JavaGen[var8];

         for (int var9 = 0; var9 < var8; var9++) {
            this.inners[var9] = new JavaGen(var1.subprotos[var9], var1.subprotos[var9].name, var3, false);
         }
      } else {
         this.inners = null;
      }
   }

   private void scanInstructions(ProtoInfo var1, String var2, JavaBuilder var3) {
      Prototype var4 = var1.prototype;
      int var5 = -1;

      for (BasicBlock var9 : var1.blocklist) {
         for (int var10 = 0; var10 < var4.maxstacksize; var10++) {
            int var11 = var9.pc0;
            boolean var12 = var1.isUpvalueCreate(var11, var10);
            if (var12 && var1.vars[var10][var11].isPhiVar()) {
               var3.convertToUpvalue(var11, var10);
            }
         }

         for (int var26 = var9.pc0; var26 <= var9.pc1; var26++) {
            int var13;
            int var27;
            var27 = var26;
            int var28 = var4.code[var26];
            var13 = var26 < var4.lineinfo.length ? var4.lineinfo[var26] : -1;
            int var14 = Lua.GET_OPCODE(var28);
            int var15 = Lua.GETARG_A(var28);
            int var16 = Lua.GETARG_B(var28);
            int var17 = Lua.GETARG_Bx(var28);
            int var18 = Lua.GETARG_sBx(var28);
            int var19 = Lua.GETARG_C(var28);
            label234:
            switch (var14) {
               case 0:
                  var3.loadLocal(var26, var16);
                  var3.storeLocal(var26, var15);
                  break;
               case 1:
                  var3.loadConstant(var4.k[var17]);
                  var3.storeLocal(var26, var15);
               case 2:
               default:
                  break;
               case 3:
                  var3.loadBoolean(var16 != 0);
                  var3.storeLocal(var26, var15);
                  if (var19 != 0) {
                     var3.addBranch(var26, 1, var26 + 2);
                  }
                  break;
               case 4:
                  var3.loadNil();

                  while (var16 >= 0) {
                     if (var16 > 0) {
                        var3.dup();
                     }

                     var3.storeLocal(var26, var15);
                     var15++;
                     var16--;
                  }
                  break;
               case 5:
                  var3.loadUpvalue(var16);
                  var3.storeLocal(var26, var15);
                  break;
               case 6:
                  var3.loadUpvalue(var16);
                  this.loadLocalOrConstant(var4, var3, var26, var19);
                  var3.getTable();
                  var3.storeLocal(var26, var15);
                  break;
               case 7:
                  var3.loadLocal(var26, var16);
                  this.loadLocalOrConstant(var4, var3, var26, var19);
                  var3.getTable();
                  var3.storeLocal(var26, var15);
                  break;
               case 8:
                  var3.loadUpvalue(var15);
                  this.loadLocalOrConstant(var4, var3, var26, var16);
                  this.loadLocalOrConstant(var4, var3, var26, var19);
                  var3.setTable();
                  break;
               case 9:
                  var3.storeUpvalue(var26, var16, var15);
                  break;
               case 10:
                  var3.loadLocal(var26, var15);
                  this.loadLocalOrConstant(var4, var3, var26, var16);
                  this.loadLocalOrConstant(var4, var3, var26, var19);
                  var3.setTable();
                  break;
               case 11:
                  var3.newTable(var16, var19);
                  var3.storeLocal(var26, var15);
                  break;
               case 12:
                  var3.loadLocal(var26, var16);
                  var3.dup();
                  var3.storeLocal(var26, var15 + 1);
                  this.loadLocalOrConstant(var4, var3, var26, var19);
                  var3.getTable();
                  var3.storeLocal(var26, var15);
                  break;
               case 13:
               case 14:
               case 15:
               case 16:
               case 17:
               case 18:
                  this.loadLocalOrConstant(var4, var3, var26, var16);
                  this.loadLocalOrConstant(var4, var3, var26, var19);
                  var3.binaryop(var14);
                  var3.storeLocal(var26, var15);
                  break;
               case 19:
               case 20:
               case 21:
                  var3.loadLocal(var26, var16);
                  var3.unaryop(var14);
                  var3.storeLocal(var26, var15);
                  break;
               case 22:
                  for (int var32 = var16; var32 <= var19; var32++) {
                     var3.loadLocal(var26, var32);
                  }

                  if (var19 > var16 + 1) {
                     var3.tobuffer();
                     int var33 = var19;

                     while (--var33 >= var16) {
                        var3.concatbuffer();
                     }

                     var3.tovalue();
                  } else {
                     var3.concatvalue();
                  }

                  var3.storeLocal(var26, var15);
                  break;
               case 23:
                  if (var15 > 0) {
                     for (int var31 = var15 - 1; var31 < var1.openups.length; var31++) {
                        var3.closeUpvalue(var26, var31);
                     }
                  }

                  var3.addBranch(var26, 1, var26 + 1 + var18);
                  break;
               case 24:
               case 25:
               case 26:
                  this.loadLocalOrConstant(var4, var3, var26, var16);
                  this.loadLocalOrConstant(var4, var3, var26, var19);
                  var3.compareop(var14);
                  var3.addBranch(var26, var15 != 0 ? 3 : 2, var26 + 2);
                  break;
               case 27:
                  var3.loadLocal(var26, var15);
                  var3.toBoolean();
                  var3.addBranch(var26, var19 != 0 ? 3 : 2, var26 + 2);
                  break;
               case 28:
                  var3.loadLocal(var26, var16);
                  var3.toBoolean();
                  var3.addBranch(var26, var19 != 0 ? 3 : 2, var26 + 2);
                  var3.loadLocal(var26, var16);
                  var3.storeLocal(var26, var15);
                  break;
               case 29:
                  var3.loadLocal(var26, var15);
                  int var30 = var16 - 1;
                  switch (var30) {
                     case -1:
                        this.loadVarargResults(var3, var26, var15 + 1, var5);
                        var30 = -1;
                        break;
                     case 0:
                     case 1:
                     case 2:
                     case 3:
                        for (int var36 = 1; var36 < var16; var36++) {
                           var3.loadLocal(var26, var15 + var36);
                        }
                        break;
                     default:
                        var3.newVarargs(var26, var15 + 1, var16 - 1);
                        var30 = -1;
                  }

                  boolean var37 = var30 < 0 || var19 < 1 || var19 > 2;
                  if (var37) {
                     var3.invoke(var30);
                  } else {
                     var3.call(var30);
                  }

                  switch (var19) {
                     case 0:
                        var5 = var15;
                        var3.storeVarresult();
                        break label234;
                     case 1:
                        var3.pop();
                        break label234;
                     case 2:
                        if (var37) {
                           var3.arg(1);
                        }

                        var3.storeLocal(var26, var15);
                        break label234;
                     default:
                        int var38 = 1;

                        while (true) {
                           if (var38 >= var19) {
                              break label234;
                           }

                           if (var38 + 1 < var19) {
                              var3.dup();
                           }

                           var3.arg(var38);
                           var3.storeLocal(var26, var15 + var38 - 1);
                           var38++;
                        }
                  }
               case 30:
                  var3.loadLocal(var26, var15);
                  switch (var16) {
                     case 0:
                        this.loadVarargResults(var3, var26, var15 + 1, var5);
                        break;
                     case 1:
                        var3.loadNone();
                        break;
                     case 2:
                        var3.loadLocal(var26, var15 + 1);
                        break;
                     default:
                        var3.newVarargs(var26, var15 + 1, var16 - 1);
                  }

                  var3.newTailcallVarargs();
                  var3.areturn();
                  break;
               case 31:
                  if (var19 == 1) {
                     var3.loadNone();
                  } else {
                     switch (var16) {
                        case 0:
                           this.loadVarargResults(var3, var26, var15, var5);
                           break;
                        case 1:
                           var3.loadNone();
                           break;
                        case 2:
                           var3.loadLocal(var26, var15);
                           break;
                        default:
                           var3.newVarargs(var26, var15, var16 - 1);
                     }
                  }

                  var3.areturn();
                  break;
               case 32:
                  var3.loadLocal(var26, var15);
                  var3.loadLocal(var26, var15 + 2);
                  var3.binaryop(13);
                  var3.dup();
                  var3.dup();
                  var3.storeLocal(var26, var15);
                  var3.storeLocal(var26, var15 + 3);
                  var3.loadLocal(var26, var15 + 1);
                  var3.loadLocal(var26, var15 + 2);
                  var3.testForLoop();
                  var3.addBranch(var26, 2, var26 + 1 + var18);
                  break;
               case 33:
                  var3.loadLocal(var26, var15);
                  var3.loadLocal(var26, var15 + 2);
                  var3.binaryop(14);
                  var3.storeLocal(var26, var15);
                  var3.addBranch(var26, 1, var26 + 1 + var18);
                  break;
               case 34:
                  var3.loadLocal(var26, var15);
                  var3.loadLocal(var26, var15 + 1);
                  var3.loadLocal(var26, var15 + 2);
                  var3.invoke(2);

                  for (int var29 = 1; var29 <= var19; var29++) {
                     if (var29 < var19) {
                        var3.dup();
                     }

                     var3.arg(var29);
                     var3.storeLocal(var26, var15 + 2 + var29);
                  }
                  break;
               case 35:
                  var3.loadLocal(var26, var15 + 1);
                  var3.dup();
                  var3.storeLocal(var26, var15);
                  var3.isNil();
                  var3.addBranch(var26, 3, var26 + 1 + var18);
                  break;
               case 36:
                  int var20 = (var19 - 1) * 50 + 1;
                  var3.loadLocal(var26, var15);
                  if (var16 == 0) {
                     int var35 = var5 - (var15 + 1);
                     if (var35 > 0) {
                        var3.setlistStack(var26, var15 + 1, var20, var35);
                        var20 += var35;
                     }

                     var3.setlistVarargs(var20, var5);
                  } else {
                     var3.setlistStack(var26, var15 + 1, var20, var16);
                     var3.pop();
                  }
                  break;
               case 37:
                  Prototype var34 = var4.p[var17];
                  int var22 = var34.upvalues.length;
                  String var23 = var1.subprotos[var17].name;
                  var3.closureCreate(var23);
                  if (var22 > 0) {
                     var3.dup();
                  }

                  var3.storeLocal(var26, var15);

                  for (int var24 = 0; var24 < var22; var24++) {
                     if (var24 + 1 < var22) {
                        var3.dup();
                     }

                     Upvaldesc var25 = var34.upvalues[var24];
                     if (var25.instack) {
                        var3.closureInitUpvalueFromLocal(var23, var24, var26, var25.idx);
                     } else {
                        var3.closureInitUpvalueFromUpvalue(var23, var24, var25.idx);
                     }
                  }
                  break;
               case 38:
                  if (var16 == 0) {
                     var3.loadVarargs();
                     var3.storeVarresult();
                     var5 = var15;
                  } else {
                     for (int var21 = 1; var21 < var16; var21++) {
                        var3.loadVarargs(var21);
                        var3.storeLocal(var26, var15);
                        var15++;
                     }
                  }
            }

            var3.onEndOfLuaInstruction(var27, var13);
         }
      }
   }

   private void loadVarargResults(JavaBuilder var1, int var2, int var3, int var4) {
      if (var4 <= var3) {
         var1.loadVarresult();
         var1.subargs(var3 + 1 - var4);
      } else if (var4 == var3) {
         var1.loadVarresult();
      } else {
         var1.newVarargsVarresult(var2, var3, var4 - var3);
      }
   }

   private void loadLocalOrConstant(Prototype var1, JavaBuilder var2, int var3, int var4) {
      if (var4 <= 255) {
         var2.loadLocal(var3, var4);
      } else {
         var2.loadConstant(var1.k[var4 & 0xFF]);
      }
   }
}
