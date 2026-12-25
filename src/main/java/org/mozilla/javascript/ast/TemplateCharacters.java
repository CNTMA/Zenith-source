package org.mozilla.javascript.ast;

public class TemplateCharacters extends AstNode {
   private String value;
   private String rawValue;

   public TemplateCharacters() {
      this.type = 171;
   }

   public TemplateCharacters(int var1) {
      super(var1);
      this.type = 171;
   }

   public TemplateCharacters(int var1, int var2) {
      super(var1, var2);
      this.type = 171;
   }

   public String getValue() {
      return this.value;
   }

   public void setValue(String var1) {
      this.value = var1;
   }

   public String getRawValue() {
      return this.rawValue;
   }

   public void setRawValue(String var1) {
      this.assertNotNull(var1);
      this.rawValue = var1;
   }

   @Override
   public String toSource(int var1) {
      return this.makeIndent(var1) + this.rawValue;
   }

   @Override
   public void visit(NodeVisitor var1) {
      var1.visit(this);
   }
}
