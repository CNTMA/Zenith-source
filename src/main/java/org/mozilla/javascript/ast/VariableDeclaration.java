package org.mozilla.javascript.ast;

import java.util.ArrayList;
import java.util.List;
import org.mozilla.javascript.Node;
import org.mozilla.javascript.Token;

public class VariableDeclaration extends AstNode {
   private List<VariableInitializer> variables = new ArrayList<>();
   private boolean isStatement;

   public VariableDeclaration() {
      this.type = 126;
   }

   public VariableDeclaration(int var1) {
      super(var1);
      this.type = 126;
   }

   public VariableDeclaration(int var1, int var2) {
      super(var1, var2);
      this.type = 126;
   }

   public List<VariableInitializer> getVariables() {
      return this.variables;
   }

   public void setVariables(List<VariableInitializer> var1) {
      this.assertNotNull(var1);
      this.variables.clear();

      for (VariableInitializer var3 : var1) {
         this.addVariable(var3);
      }
   }

   public void addVariable(VariableInitializer var1) {
      this.assertNotNull(var1);
      this.variables.add(var1);
      var1.setParent(this);
   }

   @Override
   public Node setType(int var1) {
      if (var1 != 126 && var1 != 158 && var1 != 157) {
         throw new IllegalArgumentException("invalid decl type: " + var1);
      } else {
         return super.setType(var1);
      }
   }

   public boolean isVar() {
      return this.type == 126;
   }

   public boolean isConst() {
      return this.type == 158;
   }

   public boolean isLet() {
      return this.type == 157;
   }

   public boolean isStatement() {
      return this.isStatement;
   }

   public void setIsStatement(boolean var1) {
      this.isStatement = var1;
   }

   private String declTypeName() {
      return Token.typeToName(this.type).toLowerCase();
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      var2.append(this.declTypeName());
      var2.append(" ");
      this.printList(this.variables, var2);
      if (this.isStatement()) {
         var2.append(";");
      }

      if (this.getInlineComment() != null) {
         var2.append(this.getInlineComment().toSource(var1)).append("\n");
      } else if (this.isStatement()) {
         var2.append("\n");
      }

      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         for (AstNode var3 : this.variables) {
            var3.visit(var1);
         }
      }
   }
}
