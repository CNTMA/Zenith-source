package org.mozilla.javascript.ast;

import org.mozilla.javascript.Token;

public class Comment extends AstNode {
   private String value;
   private Token.CommentType commentType;

   public Comment(int var1, int var2, Token.CommentType var3, String var4) {
      super(var1, var2);
      this.type = 165;
      this.commentType = var3;
      this.value = var4;
   }

   public Token.CommentType getCommentType() {
      return this.commentType;
   }

   public void setCommentType(Token.CommentType var1) {
      this.commentType = var1;
   }

   public String getValue() {
      return this.value;
   }

   public void setValue(String var1) {
      this.value = var1;
      this.setLength(this.value.length());
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder(this.getLength() + 10);
      var2.append(this.makeIndent(var1));
      var2.append(this.value);
      if (Token.CommentType.BLOCK_COMMENT == this.getCommentType()) {
         var2.append("\n");
      }

      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      var1.visit(this);
   }
}
