package org.mozilla.javascript.ast;

public class ArrayComprehensionLoop extends ForInLoop {
   public ArrayComprehensionLoop() {
   }

   public ArrayComprehensionLoop(int var1) {
      super(var1);
   }

   public ArrayComprehensionLoop(int var1, int var2) {
      super(var1, var2);
   }

   @Override
   public AstNode getBody() {
      return null;
   }

   @Override
   public void setBody(AstNode var1) {
      throw new UnsupportedOperationException("this node type has no body");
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
