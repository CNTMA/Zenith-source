package org.mozilla.javascript.ast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SwitchStatement extends Jump {
   private static final List<SwitchCase> NO_CASES = Collections.unmodifiableList(new ArrayList<>());
   private AstNode expression;
   private List<SwitchCase> cases;
   private int lp = -1;
   private int rp = -1;

   public SwitchStatement() {
      this.type = 118;
   }

   public SwitchStatement(int var1) {
      this.type = 118;
      this.position = var1;
   }

   public SwitchStatement(int var1, int var2) {
      this.type = 118;
      this.position = var1;
      this.length = var2;
   }

   public AstNode getExpression() {
      return this.expression;
   }

   public void setExpression(AstNode var1) {
      this.assertNotNull(var1);
      this.expression = var1;
      var1.setParent(this);
   }

   public List<SwitchCase> getCases() {
      return this.cases != null ? this.cases : NO_CASES;
   }

   public void setCases(List<SwitchCase> var1) {
      if (var1 == null) {
         this.cases = null;
      } else {
         if (this.cases != null) {
            this.cases.clear();
         }

         for (SwitchCase var3 : var1) {
            this.addCase(var3);
         }
      }
   }

   public void addCase(SwitchCase var1) {
      this.assertNotNull(var1);
      if (this.cases == null) {
         this.cases = new ArrayList<>();
      }

      this.cases.add(var1);
      var1.setParent(this);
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
      StringBuilder var3 = new StringBuilder();
      var3.append(var2);
      var3.append("switch (");
      var3.append(this.expression.toSource(0));
      var3.append(") {\n");
      if (this.cases != null) {
         for (SwitchCase var5 : this.cases) {
            var3.append(var5.toSource(var1 + 1));
         }
      }

      var3.append(var2);
      var3.append("}\n");
      return var3.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         this.expression.visit(var1);

         for (SwitchCase var3 : this.getCases()) {
            var3.visit(var1);
         }
      }
   }
}
