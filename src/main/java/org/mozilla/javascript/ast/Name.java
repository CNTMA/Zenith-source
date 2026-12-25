package org.mozilla.javascript.ast;

public class Name extends AstNode {
   private String identifier;
   private Scope scope;

   public Name() {
      this.type = 39;
   }

   public Name(int var1) {
      super(var1);
      this.type = 39;
   }

   public Name(int var1, int var2) {
      super(var1, var2);
      this.type = 39;
   }

   public Name(int var1, int var2, String var3) {
      super(var1, var2);
      this.type = 39;
      this.setIdentifier(var3);
   }

   public Name(int var1, String var2) {
      super(var1);
      this.type = 39;
      this.setIdentifier(var2);
      this.setLength(var2.length());
   }

   public String getIdentifier() {
      return this.identifier;
   }

   public void setIdentifier(String var1) {
      this.assertNotNull(var1);
      this.identifier = var1;
      this.setLength(var1.length());
   }

   @Override
   public void setScope(Scope var1) {
      this.scope = var1;
   }

   @Override
   public Scope getScope() {
      return this.scope;
   }

   public Scope getDefiningScope() {
      Scope var1 = this.getEnclosingScope();
      String var2 = this.getIdentifier();
      return var1 == null ? null : var1.getDefiningScope(var2);
   }

   public boolean isLocalName() {
      Scope var1 = this.getDefiningScope();
      return var1 != null && var1.getParentScope() != null;
   }

   public int length() {
      return this.identifier == null ? 0 : this.identifier.length();
   }

   @Override
   public String toSource(int var1) {
      return this.makeIndent(var1) + (this.identifier == null ? "<null>" : this.identifier);
   }

   @Override
   public void visit(NodeVisitor var1) {
      var1.visit(this);
   }
}
