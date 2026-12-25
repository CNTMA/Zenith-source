package org.mozilla.javascript.ast;

public class ForInLoop extends Loop {
   protected AstNode iterator;
   protected AstNode iteratedObject;
   protected int inPosition = -1;
   protected int eachPosition = -1;
   protected boolean isForEach;
   protected boolean isForOf;

   public ForInLoop() {
      this.type = 123;
   }

   public ForInLoop(int var1) {
      super(var1);
      this.type = 123;
   }

   public ForInLoop(int var1, int var2) {
      super(var1, var2);
      this.type = 123;
   }

   public AstNode getIterator() {
      return this.iterator;
   }

   public void setIterator(AstNode var1) {
      this.assertNotNull(var1);
      this.iterator = var1;
      var1.setParent(this);
   }

   public AstNode getIteratedObject() {
      return this.iteratedObject;
   }

   public void setIteratedObject(AstNode var1) {
      this.assertNotNull(var1);
      this.iteratedObject = var1;
      var1.setParent(this);
   }

   public boolean isForEach() {
      return this.isForEach;
   }

   public void setIsForEach(boolean var1) {
      this.isForEach = var1;
   }

   public boolean isForOf() {
      return this.isForOf;
   }

   public void setIsForOf(boolean var1) {
      this.isForOf = var1;
   }

   public int getInPosition() {
      return this.inPosition;
   }

   public void setInPosition(int var1) {
      this.inPosition = var1;
   }

   public int getEachPosition() {
      return this.eachPosition;
   }

   public void setEachPosition(int var1) {
      this.eachPosition = var1;
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      var2.append("for ");
      if (this.isForEach()) {
         var2.append("each ");
      }

      var2.append("(");
      var2.append(this.iterator.toSource(0));
      if (this.isForOf) {
         var2.append(" of ");
      } else {
         var2.append(" in ");
      }

      var2.append(this.iteratedObject.toSource(0));
      var2.append(") ");
      if (this.body.getType() == 133) {
         var2.append(this.body.toSource(var1).trim()).append("\n");
      } else {
         var2.append("\n").append(this.body.toSource(var1 + 1));
      }

      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         this.iterator.visit(var1);
         this.iteratedObject.visit(var1);
         this.body.visit(var1);
      }
   }
}
