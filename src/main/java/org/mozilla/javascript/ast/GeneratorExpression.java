package org.mozilla.javascript.ast;

import java.util.ArrayList;
import java.util.List;

public class GeneratorExpression extends Scope {
   private AstNode result;
   private List<GeneratorExpressionLoop> loops = new ArrayList<>();
   private AstNode filter;
   private int ifPosition = -1;
   private int lp = -1;
   private int rp = -1;

   public GeneratorExpression() {
      this.type = 166;
   }

   public GeneratorExpression(int var1) {
      super(var1);
      this.type = 166;
   }

   public GeneratorExpression(int var1, int var2) {
      super(var1, var2);
      this.type = 166;
   }

   public AstNode getResult() {
      return this.result;
   }

   public void setResult(AstNode var1) {
      this.assertNotNull(var1);
      this.result = var1;
      var1.setParent(this);
   }

   public List<GeneratorExpressionLoop> getLoops() {
      return this.loops;
   }

   public void setLoops(List<GeneratorExpressionLoop> var1) {
      this.assertNotNull(var1);
      this.loops.clear();

      for (GeneratorExpressionLoop var3 : var1) {
         this.addLoop(var3);
      }
   }

   public void addLoop(GeneratorExpressionLoop var1) {
      this.assertNotNull(var1);
      this.loops.add(var1);
      var1.setParent(this);
   }

   public AstNode getFilter() {
      return this.filter;
   }

   public void setFilter(AstNode var1) {
      this.filter = var1;
      if (var1 != null) {
         var1.setParent(this);
      }
   }

   public int getIfPosition() {
      return this.ifPosition;
   }

   public void setIfPosition(int var1) {
      this.ifPosition = var1;
   }

   public int getFilterLp() {
      return this.lp;
   }

   public void setFilterLp(int var1) {
      this.lp = var1;
   }

   public int getFilterRp() {
      return this.rp;
   }

   public void setFilterRp(int var1) {
      this.rp = var1;
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder(250);
      var2.append("(");
      var2.append(this.result.toSource(0));

      for (GeneratorExpressionLoop var4 : this.loops) {
         var2.append(var4.toSource(0));
      }

      if (this.filter != null) {
         var2.append(" if (");
         var2.append(this.filter.toSource(0));
         var2.append(")");
      }

      var2.append(")");
      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         this.result.visit(var1);

         for (GeneratorExpressionLoop var3 : this.loops) {
            var3.visit(var1);
         }

         if (this.filter != null) {
            this.filter.visit(var1);
         }
      }
   }
}
