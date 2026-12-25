package org.mozilla.javascript.ast;

import java.util.ArrayList;
import java.util.List;
import org.mozilla.javascript.Token;

public class SwitchCase extends AstNode {
   private AstNode expression;
   private List<AstNode> statements;

   public SwitchCase() {
      this.type = 119;
   }

   public SwitchCase(int var1) {
      super(var1);
      this.type = 119;
   }

   public SwitchCase(int var1, int var2) {
      super(var1, var2);
      this.type = 119;
   }

   public AstNode getExpression() {
      return this.expression;
   }

   public void setExpression(AstNode var1) {
      this.expression = var1;
      if (var1 != null) {
         var1.setParent(this);
      }
   }

   public boolean isDefault() {
      return this.expression == null;
   }

   public List<AstNode> getStatements() {
      return this.statements;
   }

   public void setStatements(List<AstNode> var1) {
      if (this.statements != null) {
         this.statements.clear();
      }

      for (AstNode var3 : var1) {
         this.addStatement(var3);
      }
   }

   public void addStatement(AstNode var1) {
      this.assertNotNull(var1);
      if (this.statements == null) {
         this.statements = new ArrayList<>();
      }

      int var2 = var1.getPosition() + var1.getLength();
      this.setLength(var2 - this.getPosition());
      this.statements.add(var1);
      var1.setParent(this);
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      if (this.expression == null) {
         var2.append("default:\n");
      } else {
         var2.append("case ");
         var2.append(this.expression.toSource(0));
         var2.append(":");
         if (this.getInlineComment() != null) {
            var2.append(this.getInlineComment().toSource(var1 + 1));
         }

         var2.append("\n");
      }

      if (this.statements != null) {
         for (AstNode var4 : this.statements) {
            var2.append(var4.toSource(var1 + 1));
            if (var4.getType() == 165 && ((Comment)var4).getCommentType() == Token.CommentType.LINE) {
               var2.append("\n");
            }
         }
      }

      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         if (this.expression != null) {
            this.expression.visit(var1);
         }

         if (this.statements != null) {
            for (AstNode var3 : this.statements) {
               var3.visit(var1);
            }
         }
      }
   }
}
