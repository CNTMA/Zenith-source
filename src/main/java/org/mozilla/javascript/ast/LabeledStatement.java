package org.mozilla.javascript.ast;

import java.util.ArrayList;
import java.util.List;

public class LabeledStatement extends AstNode {
   private List<Label> labels = new ArrayList<>();
   private AstNode statement;

   public LabeledStatement() {
      this.type = 137;
   }

   public LabeledStatement(int var1) {
      super(var1);
      this.type = 137;
   }

   public LabeledStatement(int var1, int var2) {
      super(var1, var2);
      this.type = 137;
   }

   public List<Label> getLabels() {
      return this.labels;
   }

   public void setLabels(List<Label> var1) {
      this.assertNotNull(var1);
      if (this.labels != null) {
         this.labels.clear();
      }

      for (Label var3 : var1) {
         this.addLabel(var3);
      }
   }

   public void addLabel(Label var1) {
      this.assertNotNull(var1);
      this.labels.add(var1);
      var1.setParent(this);
   }

   public AstNode getStatement() {
      return this.statement;
   }

   public Label getLabelByName(String var1) {
      for (Label var3 : this.labels) {
         if (var1.equals(var3.getName())) {
            return var3;
         }
      }

      return null;
   }

   public void setStatement(AstNode var1) {
      this.assertNotNull(var1);
      this.statement = var1;
      var1.setParent(this);
   }

   public Label getFirstLabel() {
      return this.labels.get(0);
   }

   @Override
   public boolean hasSideEffects() {
      return true;
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();

      for (Label var4 : this.labels) {
         var2.append(var4.toSource(var1));
      }

      var2.append(this.statement.toSource(var1 + 1));
      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         for (AstNode var3 : this.labels) {
            var3.visit(var1);
         }

         this.statement.visit(var1);
      }
   }
}
