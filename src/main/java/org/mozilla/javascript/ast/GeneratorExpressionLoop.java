package org.mozilla.javascript.ast;

public class GeneratorExpressionLoop extends ForInLoop {
   public GeneratorExpressionLoop() {
   }

   public GeneratorExpressionLoop(int var1) {
      super(var1);
   }

   public GeneratorExpressionLoop(int var1, int var2) {
      super(var1, var2);
   }

   @Override
   public boolean isForEach() {
      return false;
   }

   @Override
   public void setIsForEach(boolean var1) {
      throw new UnsupportedOperationException("this node type does not support for each");
   }

   @Override
   public String toSource(int var1) {
      return this.makeIndent(var1)
         + " for "
         + (this.isForEach() ? "each " : "")
         + "("
         + this.iterator.toSource(0)
         + (this.isForOf() ? " of " : " in ")
         + this.iteratedObject.toSource(0)
         + ")";
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         this.iterator.visit(var1);
         this.iteratedObject.visit(var1);
      }
   }
}
