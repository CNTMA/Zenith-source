package org.mozilla.javascript.ast;

public class Label extends Jump {
   private String name;

   public Label() {
      this.type = 134;
   }

   public Label(int var1) {
      this(var1, -1);
   }

   public Label(int var1, int var2) {
      this.type = 134;
      this.position = var1;
      this.length = var2;
   }

   public Label(int var1, int var2, String var3) {
      this(var1, var2);
      this.setName(var3);
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      var1 = var1 == null ? null : var1.trim();
      if (var1 != null && !"".equals(var1)) {
         this.name = var1;
      } else {
         throw new IllegalArgumentException("invalid label name");
      }
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.makeIndent(var1));
      var2.append(this.name);
      var2.append(":\n");
      return var2.toString();
   }

   @Override
   public void visit(NodeVisitor var1) {
      var1.visit(this);
   }
}
