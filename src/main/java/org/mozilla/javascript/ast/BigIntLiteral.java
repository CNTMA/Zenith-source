package org.mozilla.javascript.ast;

import java.math.BigInteger;

public class BigIntLiteral extends AstNode {
   private String value;
   private BigInteger bigInt;

   public BigIntLiteral() {
      this.type = 83;
   }

   public BigIntLiteral(int var1) {
      super(var1);
      this.type = 83;
   }

   public BigIntLiteral(int var1, int var2) {
      super(var1, var2);
      this.type = 83;
   }

   public BigIntLiteral(int var1, String var2) {
      super(var1);
      this.type = 83;
      this.setValue(var2);
      this.setLength(var2.length());
   }

   public BigIntLiteral(int var1, String var2, BigInteger var3) {
      this(var1, var2);
      this.setBigInt(var3);
   }

   public String getValue() {
      return this.value;
   }

   public void setValue(String var1) {
      this.assertNotNull(var1);
      this.value = var1;
   }

   @Override
   public BigInteger getBigInt() {
      return this.bigInt;
   }

   @Override
   public void setBigInt(BigInteger var1) {
      this.bigInt = var1;
   }

   @Override
   public String toSource(int var1) {
      return this.makeIndent(var1) + (this.bigInt == null ? "<null>" : this.bigInt.toString() + "n");
   }

   @Override
   public void visit(NodeVisitor var1) {
      var1.visit(this);
   }
}
