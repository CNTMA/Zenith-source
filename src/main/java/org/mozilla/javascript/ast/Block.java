package org.mozilla.javascript.ast;

import org.mozilla.javascript.Node;

public class Block extends AstNode {
   public Block() {
      this.type = 133;
   }

   public Block(int var1) {
      super(var1);
      this.type = 133;
   }

   public Block(int var1, int var2) {
      super(var1, var2);
      this.type = 133;
   }

   public void addStatement(AstNode var1) {
      this.addChild(var1);
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      var2.append("{\n");

      for (Node var4 : this) {
         AstNode var5 = (AstNode)var4;
         var2.append(var5.toSource(var1 + 1));
         if (var5.getType() == 165) {
            var2.append("\n");
         }
      }

      var2.append(this.makeIndent(var1));
      var2.append("}");
      if (this.getInlineComment() != null) {
         var2.append(this.getInlineComment().toSource(var1));
      }

      var2.append("\n");
      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         for (Node var3 : this) {
            ((AstNode)var3).visit(var1);
         }
      }
   }
}
