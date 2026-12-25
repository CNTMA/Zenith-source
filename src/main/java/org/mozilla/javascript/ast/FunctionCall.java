package org.mozilla.javascript.ast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FunctionCall extends AstNode {
   protected static final List<AstNode> NO_ARGS = Collections.unmodifiableList(new ArrayList<>());
   protected AstNode target;
   protected List<AstNode> arguments;
   protected int lp = -1;
   protected int rp = -1;

   public FunctionCall() {
      this.type = 38;
   }

   public FunctionCall(int var1) {
      super(var1);
      this.type = 38;
   }

   public FunctionCall(int var1, int var2) {
      super(var1, var2);
      this.type = 38;
   }

   public AstNode getTarget() {
      return this.target;
   }

   public void setTarget(AstNode var1) {
      this.assertNotNull(var1);
      this.target = var1;
      var1.setParent(this);
   }

   public List<AstNode> getArguments() {
      return this.arguments != null ? this.arguments : NO_ARGS;
   }

   public void setArguments(List<AstNode> var1) {
      if (var1 == null) {
         this.arguments = null;
      } else {
         if (this.arguments != null) {
            this.arguments.clear();
         }

         for (AstNode var3 : var1) {
            this.addArgument(var3);
         }
      }
   }

   public void addArgument(AstNode var1) {
      this.assertNotNull(var1);
      if (this.arguments == null) {
         this.arguments = new ArrayList<>();
      }

      this.arguments.add(var1);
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
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      var2.append(this.target.toSource(0));
      var2.append("(");
      if (this.arguments != null) {
         this.printList(this.arguments, var2);
      }

      var2.append(")");
      if (this.getInlineComment() != null) {
         var2.append(this.getInlineComment().toSource(var1)).append("\n");
      }

      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      if (var1.visit(this)) {
         this.target.visit(var1);

         for (AstNode var3 : this.getArguments()) {
            var3.visit(var1);
         }
      }
   }
}
