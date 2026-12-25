package org.luaj.vm2.ast;

import java.util.List;
import org.luaj.vm2.LuaValue;

public class NameResolver extends Visitor {
   private NameScope scope = null;

   private void pushScope() {
      this.scope = new NameScope(this.scope);
   }

   private void popScope() {
      this.scope = this.scope.outerScope;
   }

   @Override
   public void visit(NameScope var1) {
   }

   @Override
   public void visit(Block var1) {
      this.pushScope();
      var1.scope = this.scope;
      super.visit(var1);
      this.popScope();
   }

   @Override
   public void visit(FuncBody var1) {
      this.pushScope();
      this.scope.functionNestingCount++;
      var1.scope = this.scope;
      super.visit(var1);
      this.popScope();
   }

   @Override
   public void visit(Stat.LocalFuncDef var1) {
      this.defineLocalVar(var1.name);
      super.visit(var1);
   }

   @Override
   public void visit(Stat.NumericFor var1) {
      this.pushScope();
      var1.scope = this.scope;
      this.defineLocalVar(var1.name);
      super.visit(var1);
      this.popScope();
   }

   @Override
   public void visit(Stat.GenericFor var1) {
      this.pushScope();
      var1.scope = this.scope;
      this.defineLocalVars(var1.names);
      super.visit(var1);
      this.popScope();
   }

   @Override
   public void visit(Exp.NameExp var1) {
      var1.name.variable = this.resolveNameReference(var1.name);
      super.visit(var1);
   }

   @Override
   public void visit(Stat.FuncDef var1) {
      var1.name.name.variable = this.resolveNameReference(var1.name.name);
      var1.name.name.variable.hasassignments = true;
      super.visit(var1);
   }

   @Override
   public void visit(Stat.Assign var1) {
      super.visit(var1);

      for (Exp.VarExp var3 : var1.vars) {
         Exp.VarExp var4 = var3;
         var4.markHasAssignment();
      }
   }

   @Override
   public void visit(Stat.LocalAssign var1) {
      this.visitExps(var1.values);
      this.defineLocalVars(var1.names);
      int var2 = var1.names.size();
      int var3 = var1.values != null ? var1.values.size() : 0;
      boolean var4 = var3 > 0 && var3 < var2 && var1.values.get(var3 - 1).isvarargexp();

      for (int var5 = 0; var5 < var2 && var5 < (var4 ? var3 - 1 : var3); var5++) {
         if (var1.values.get(var5) instanceof Exp.Constant) {
            var1.names.get(var5).variable.initialValue = ((Exp.Constant)var1.values.get(var5)).value;
         }
      }

      if (!var4) {
         for (int var6 = var3; var6 < var2; var6++) {
            var1.names.get(var6).variable.initialValue = LuaValue.NIL;
         }
      }
   }

   @Override
   public void visit(ParList var1) {
      if (var1.names != null) {
         this.defineLocalVars(var1.names);
      }

      if (var1.isvararg) {
         this.scope.define("arg");
      }

      super.visit(var1);
   }

   protected void defineLocalVars(List<Name> var1) {
      for (Name var3 : var1) {
         this.defineLocalVar(var3);
      }
   }

   protected void defineLocalVar(Name var1) {
      var1.variable = this.scope.define(var1.name);
   }

   protected Variable resolveNameReference(Name var1) {
      Variable var2 = this.scope.find(var1.name);
      if (var2.isLocal() && this.scope.functionNestingCount != var2.definingScope.functionNestingCount) {
         var2.isupvalue = true;
      }

      return var2;
   }
}
