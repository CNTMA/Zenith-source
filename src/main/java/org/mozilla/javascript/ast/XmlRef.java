package org.mozilla.javascript.ast;

public abstract class XmlRef extends AstNode {
   protected Name namespace;
   protected int atPos = -1;
   protected int colonPos = -1;

   public XmlRef() {
   }

   public XmlRef(int var1) {
      super(var1);
   }

   public XmlRef(int var1, int var2) {
      super(var1, var2);
   }

   public Name getNamespace() {
      return this.namespace;
   }

   public void setNamespace(Name var1) {
      this.namespace = var1;
      if (var1 != null) {
         var1.setParent(this);
      }
   }

   public boolean isAttributeAccess() {
      return this.atPos >= 0;
   }

   public int getAtPos() {
      return this.atPos;
   }

   public void setAtPos(int var1) {
      this.atPos = var1;
   }

   public int getColonPos() {
      return this.colonPos;
   }

   public void setColonPos(int var1) {
      this.colonPos = var1;
   }
}
