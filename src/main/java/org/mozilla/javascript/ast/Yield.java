package org.mozilla.javascript.ast;

public class Yield extends AstNode {
   private AstNode value;

   public Yield() {
      this.type = 73;
   }

   public Yield(int var1) {
      super(var1);
      this.type = 73;
   }

   public Yield(int var1, int var2) {
      super(var1, var2);
      this.type = 73;
   }

   public Yield(int var1, int var2, AstNode var3, boolean var4) {
      super(var1, var2);
      this.type = var4 ? 169 : 73;
      this.setValue(var3);
   }

   public AstNode getValue() {
      return this.value;
   }

   public void setValue(AstNode var1) {
      this.value = var1;
      if (var1 != null) {
         var1.setParent(this);
      }
   }

   @Override
   public String toSource(int var1) {
      return this.value == null ? "yield" : "yield " + this.value.toSource(0);
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this) && this.value != null) {
         this.value.visit(var1);
      }
   }
}
