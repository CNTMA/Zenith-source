package org.luaj.vm2.luajc;

import org.luaj.vm2.Lua;

public class UpvalInfo {
   ProtoInfo pi;
   int slot;
   int nvars;
   VarInfo[] var;
   boolean rw;

   public UpvalInfo(ProtoInfo var1) {
      this.pi = var1;
      this.slot = 0;
      this.nvars = 1;
      this.var = new VarInfo[]{VarInfo.PARAM(0)};
      this.rw = false;
   }

   public UpvalInfo(ProtoInfo var1, int var2, int var3) {
      this.pi = var1;
      this.slot = var3;
      this.nvars = 0;
      this.var = null;
      this.includeVarAndPosteriorVars(var1.vars[var3][var2]);

      for (int var4 = 0; var4 < this.nvars; var4++) {
         this.var[var4].allocupvalue = this.testIsAllocUpvalue(this.var[var4]);
      }

      this.rw = this.nvars > 1;
   }

   private boolean includeVarAndPosteriorVars(VarInfo var1) {
      if (var1 == null || var1 == VarInfo.INVALID) {
         return false;
      }

      if (var1.upvalue == this) {
         return true;
      }

      var1.upvalue = this;
      this.appendVar(var1);
      if (this.isLoopVariable(var1)) {
         return false;
      }

      boolean var2 = this.includePosteriorVarsCheckLoops(var1);
      if (var2) {
         this.includePriorVarsIgnoreLoops(var1);
      }

      return var2;
   }

   private boolean isLoopVariable(VarInfo var1) {
      if (var1.pc >= 0) {
         switch (Lua.GET_OPCODE(this.pi.prototype.code[var1.pc])) {
            case 32:
            case 35:
               return true;
         }
      }

      return false;
   }

   private boolean includePosteriorVarsCheckLoops(VarInfo var1) {
      boolean var2 = false;

      for (BasicBlock var6 : this.pi.blocklist) {
         VarInfo var7 = this.pi.vars[this.slot][var6.pc1];
         if (var7 == var1) {
            int var12 = 0;

            for (int var9 = var6.next != null ? var6.next.length : 0; var12 < var9; var12++) {
               BasicBlock var10 = var6.next[var12];
               VarInfo var11 = this.pi.vars[this.slot][var10.pc0];
               if (var11 != var1) {
                  var2 |= this.includeVarAndPosteriorVars(var11);
                  if (var11.isPhiVar()) {
                     this.includePriorVarsIgnoreLoops(var11);
                  }
               }
            }
         } else {
            for (int var8 = var6.pc1 - 1; var8 >= var6.pc0; var8--) {
               if (this.pi.vars[this.slot][var8] == var1) {
                  var2 |= this.includeVarAndPosteriorVars(this.pi.vars[this.slot][var8 + 1]);
                  break;
               }
            }
         }
      }

      return var2;
   }

   private void includePriorVarsIgnoreLoops(VarInfo var1) {
      for (BasicBlock var5 : this.pi.blocklist) {
         VarInfo var6 = this.pi.vars[this.slot][var5.pc0];
         if (var6 == var1) {
            int var11 = 0;

            for (int var8 = var5.prev != null ? var5.prev.length : 0; var11 < var8; var11++) {
               BasicBlock var9 = var5.prev[var11];
               VarInfo var10 = this.pi.vars[this.slot][var9.pc1];
               if (var10 != var1) {
                  this.includeVarAndPosteriorVars(var10);
               }
            }
         } else {
            for (int var7 = var5.pc0 + 1; var7 <= var5.pc1; var7++) {
               if (this.pi.vars[this.slot][var7] == var1) {
                  this.includeVarAndPosteriorVars(this.pi.vars[this.slot][var7 - 1]);
                  break;
               }
            }
         }
      }
   }

   private void appendVar(VarInfo var1) {
      if (this.nvars == 0) {
         this.var = new VarInfo[1];
      } else if (this.nvars + 1 >= this.var.length) {
         VarInfo[] var2 = this.var;
         this.var = new VarInfo[this.nvars * 2 + 1];
         System.arraycopy(var2, 0, this.var, 0, this.nvars);
      }

      this.var[this.nvars++] = var1;
   }

   @Override
   public String toString() {
      StringBuffer var1 = new StringBuffer();
      var1.append(this.pi.name);

      for (int var2 = 0; var2 < this.nvars; var2++) {
         var1.append(var2 > 0 ? "," : " ");
         var1.append(String.valueOf(this.var[var2]));
      }

      if (this.rw) {
         var1.append("(rw)");
      }

      return var1.toString();
   }

   private boolean testIsAllocUpvalue(VarInfo var1) {
      if (var1.pc < 0) {
         return true;
      }

      BasicBlock var2 = this.pi.blocks[var1.pc];
      if (var1.pc > var2.pc0) {
         return this.pi.vars[this.slot][var1.pc - 1].upvalue != this;
      }

      if (var2.prev == null) {
         var1 = this.pi.params[this.slot];
         if (var1 != null && var1.upvalue != this) {
            return true;
         }
      } else {
         for (BasicBlock var6 : var2.prev) {
            var1 = this.pi.vars[this.slot][var6.pc1];
            if (var1 != null && var1.upvalue != this) {
               return true;
            }
         }
      }

      return false;
   }
}
