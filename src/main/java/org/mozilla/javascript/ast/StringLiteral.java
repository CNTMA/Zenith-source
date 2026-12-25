package org.mozilla.javascript.ast;

import org.mozilla.javascript.ScriptRuntime;

public class StringLiteral extends AstNode {
   private String value;
   private char quoteChar;

   public StringLiteral() {
      this.type = 41;
   }

   public StringLiteral(int var1) {
      super(var1);
      this.type = 41;
   }

   public StringLiteral(int var1, int var2) {
      super(var1, var2);
      this.type = 41;
   }

   public String getValue() {
      return this.value;
   }

   public String getValue(boolean var1) {
      return !var1 ? this.value : this.quoteChar + this.value + this.quoteChar;
   }

   public void setValue(String var1) {
      this.assertNotNull(var1);
      this.value = var1;
   }

   public char getQuoteCharacter() {
      return this.quoteChar;
   }

   public void setQuoteCharacter(char var1) {
      this.quoteChar = var1;
   }

   @Override
   public String toSource(int var1) {
      return this.makeIndent(var1) + this.quoteChar + ScriptRuntime.escapeString(this.value, this.quoteChar) + this.quoteChar;
   }

   @Override
   public void visit(NodeVisitor var1) {
      var1.visit(this);
   }
}
