package org.mozilla.javascript.ast;

public class ObjectProperty extends InfixExpression {
   public void setNodeType(int var1) {
      if (var1 != 107 && var1 != 155 && var1 != 156 && var1 != 167) {
         throw new IllegalArgumentException("invalid node type: " + var1);
      }

      this.setType(var1);
   }

   public ObjectProperty() {
      this.type = 107;
   }

   public ObjectProperty(int var1) {
      super(var1);
      this.type = 107;
   }

   public ObjectProperty(int var1, int var2) {
      super(var1, var2);
      this.type = 107;
   }

   public void setIsGetterMethod() {
      this.type = 155;
   }

   public boolean isGetterMethod() {
      return this.type == 155;
   }

   public void setIsSetterMethod() {
      this.type = 156;
   }

   public boolean isSetterMethod() {
      return this.type == 156;
   }

   public void setIsNormalMethod() {
      this.type = 167;
   }

   public boolean isNormalMethod() {
      return this.type == 167;
   }

   public boolean isMethod() {
      return this.isGetterMethod() || this.isSetterMethod() || this.isNormalMethod();
   }

   @Override
   public String toSource(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("\n");
      var2.append(this.makeIndent(var1 + 1));
      if (this.isGetterMethod()) {
         var2.append("get ");
      } else if (this.isSetterMethod()) {
         var2.append("set ");
      }

      var2.append(this.left.toSource(this.getType() == 107 ? 0 : var1));
      if (this.type == 107) {
         var2.append(": ");
      }

      var2.append(this.right.toSource(this.getType() == 107 ? 0 : var1 + 1));
      return var2.toString();
   }
}
