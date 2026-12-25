package org.mozilla.javascript.ast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TryStatement extends AstNode {
   private static final List<CatchClause> NO_CATCHES = Collections.unmodifiableList(new ArrayList<>());
   private AstNode tryBlock;
   private List<CatchClause> catchClauses;
   private AstNode finallyBlock;
   private int finallyPosition = -1;

   public TryStatement() {
      this.type = 84;
   }

   public TryStatement(int var1) {
      super(var1);
      this.type = 84;
   }

   public TryStatement(int var1, int var2) {
      super(var1, var2);
      this.type = 84;
   }

   public AstNode getTryBlock() {
      return this.tryBlock;
   }

   public void setTryBlock(AstNode var1) {
      this.assertNotNull(var1);
      this.tryBlock = var1;
      var1.setParent(this);
   }

   public List<CatchClause> getCatchClauses() {
      return this.catchClauses != null ? this.catchClauses : NO_CATCHES;
   }

   public void setCatchClauses(List<CatchClause> var1) {
      if (var1 == null) {
         this.catchClauses = null;
      } else {
         if (this.catchClauses != null) {
            this.catchClauses.clear();
         }

         for (CatchClause var3 : var1) {
            this.addCatchClause(var3);
         }
      }
   }

   public void addCatchClause(CatchClause var1) {
      this.assertNotNull(var1);
      if (this.catchClauses == null) {
         this.catchClauses = new ArrayList<>();
      }

      this.catchClauses.add(var1);
      var1.setParent(this);
   }

   public AstNode getFinallyBlock() {
      return this.finallyBlock;
   }

   public void setFinallyBlock(AstNode var1) {
      this.finallyBlock = var1;
      if (var1 != null) {
         var1.setParent(this);
      }
   }

   public int getFinallyPosition() {
      return this.finallyPosition;
   }

   public void setFinallyPosition(int var1) {
      this.finallyPosition = var1;
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder(250);
      var2.append(this.makeIndent(var1));
      var2.append("try ");
      if (this.getInlineComment() != null) {
         var2.append(this.getInlineComment().toSource(var1 + 1)).append("\n");
      }

      var2.append(this.tryBlock.toSource(var1).trim());

      for (CatchClause var4 : this.getCatchClauses()) {
         var2.append(var4.toSource(var1));
      }

      if (this.finallyBlock != null) {
         var2.append(" finally ");
         var2.append(this.finallyBlock.toSource(var1));
      }

      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         this.tryBlock.visit(var1);

         for (CatchClause var3 : this.getCatchClauses()) {
            var3.visit(var1);
         }

         if (this.finallyBlock != null) {
            this.finallyBlock.visit(var1);
         }
      }
   }
}
