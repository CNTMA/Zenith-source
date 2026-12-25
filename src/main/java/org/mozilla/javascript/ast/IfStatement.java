package org.mozilla.javascript.ast;

public class IfStatement extends AstNode {
   private AstNode condition;
   private AstNode thenPart;
   private int elsePosition = -1;
   private AstNode elsePart;
   private AstNode elseKeyWordInlineComment;
   private int lp = -1;
   private int rp = -1;

   public IfStatement() {
      this.type = 116;
   }

   public IfStatement(int var1) {
      super(var1);
      this.type = 116;
   }

   public IfStatement(int var1, int var2) {
      super(var1, var2);
      this.type = 116;
   }

   public AstNode getCondition() {
      return this.condition;
   }

   public void setCondition(AstNode var1) {
      this.assertNotNull(var1);
      this.condition = var1;
      var1.setParent(this);
   }

   public AstNode getThenPart() {
      return this.thenPart;
   }

   public void setThenPart(AstNode var1) {
      this.assertNotNull(var1);
      this.thenPart = var1;
      var1.setParent(this);
   }

   public AstNode getElsePart() {
      return this.elsePart;
   }

   public void setElsePart(AstNode var1) {
      this.elsePart = var1;
      if (var1 != null) {
         var1.setParent(this);
      }
   }

   public int getElsePosition() {
      return this.elsePosition;
   }

   public void setElsePosition(int var1) {
      this.elsePosition = var1;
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

   @Override
   public String toSource(int var1) {
      String var2 = this.makeIndent(var1);
      StringBuilder var3 = new StringBuilder(32);
      var3.append(var2);
      var3.append("if (");
      var3.append(this.condition.toSource(0));
      var3.append(") ");
      if (this.getInlineComment() != null) {
         var3.append("    ").append(this.getInlineComment().toSource()).append("\n");
      }

      if (this.thenPart.getType() != 133) {
         if (this.getInlineComment() == null) {
            var3.append("\n");
         }

         var3.append(this.makeIndent(var1 + 1));
      }

      var3.append(this.thenPart.toSource(var1).trim());
      if (this.elsePart != null) {
         if (this.thenPart.getType() != 133) {
            var3.append("\n").append(var2).append("else ");
         } else {
            var3.append(" else ");
         }

         if (this.getElseKeyWordInlineComment() != null) {
            var3.append("    ").append(this.getElseKeyWordInlineComment().toSource()).append("\n");
         }

         if (this.elsePart.getType() != 133 && this.elsePart.getType() != 116) {
            if (this.getElseKeyWordInlineComment() == null) {
               var3.append("\n");
            }

            var3.append(this.makeIndent(var1 + 1));
         }

         var3.append(this.elsePart.toSource(var1).trim());
      }

      var3.append("\n");
      return var3.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         this.condition.visit(var1);
         this.thenPart.visit(var1);
         if (this.elsePart != null) {
            this.elsePart.visit(var1);
         }
      }
   }

   public AstNode getElseKeyWordInlineComment() {
      return this.elseKeyWordInlineComment;
   }

   public void setElseKeyWordInlineComment(AstNode var1) {
      this.elseKeyWordInlineComment = var1;
   }
}
