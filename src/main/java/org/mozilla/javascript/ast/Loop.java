package org.mozilla.javascript.ast;

public abstract class Loop extends Scope {
   protected AstNode body;
   protected int lp = -1;
   protected int rp = -1;

   public Loop() {
   }

   public Loop(int var1) {
      super(var1);
   }

   public Loop(int var1, int var2) {
      super(var1, var2);
   }

   public AstNode getBody() {
      return this.body;
   }

   public void setBody(AstNode var1) {
      this.body = var1;
      int var2 = var1.getPosition() + var1.getLength();
      this.setLength(var2 - this.getPosition());
      var1.setParent(this);
   }

   public int getLp() {
      return this.lp;
   }

   public void setLp(int var1) {
      this.lp = var1;
   }

   public int getRp() {
      return this.rp;
   }

   public void setRp(int var1) {
      this.rp = var1;
   }

   public void setParens(int var1, int var2) {
      this.lp = var1;
      this.rp = var2;
   }
}
