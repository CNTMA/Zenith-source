package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;

public abstract class FieldOrMethod extends AccessFlags implements Cloneable, Node {
   @java.lang.Deprecated
   protected int name_index;
   @java.lang.Deprecated
   protected int signature_index;
   @java.lang.Deprecated
   protected Attribute[] attributes;
   @java.lang.Deprecated
   protected int attributes_count;
   private AnnotationEntry[] annotationEntries;
   @java.lang.Deprecated
   protected ConstantPool constant_pool;
   private String signatureAttributeString;
   private boolean searchedForSignatureAttribute;

   FieldOrMethod() {
   }

   protected FieldOrMethod(DataInput var1, ConstantPool var2) throws IOException {
      this(var1.readUnsignedShort(), var1.readUnsignedShort(), var1.readUnsignedShort(), null, var2);
      int var3 = var1.readUnsignedShort();
      this.attributes = new Attribute[var3];

      for (int var4 = 0; var4 < var3; var4++) {
         this.attributes[var4] = Attribute.readAttribute(var1, var2);
      }

      this.attributes_count = var3;
   }

   @java.lang.Deprecated
   protected FieldOrMethod(DataInputStream var1, ConstantPool var2) throws IOException {
      this((DataInput)var1, var2);
   }

   protected FieldOrMethod(FieldOrMethod var1) {
      this(var1.getAccessFlags(), var1.getNameIndex(), var1.getSignatureIndex(), var1.getAttributes(), var1.getConstantPool());
   }

   protected FieldOrMethod(int var1, int var2, int var3, Attribute[] var4, ConstantPool var5) {
      super(var1);
      this.name_index = var2;
      this.signature_index = var3;
      this.constant_pool = var5;
      this.setAttributes(var4);
   }

   protected FieldOrMethod copy_(ConstantPool var1) {
      try {
         FieldOrMethod var2 = (FieldOrMethod)this.clone();
         var2.constant_pool = var1;
         var2.attributes = new Attribute[this.attributes.length];
         var2.attributes_count = this.attributes_count;
         Arrays.setAll(var2.attributes, var2x -> this.attributes[var2x].copy(var1));
         return var2;
      } catch (CloneNotSupportedException var3) {
         throw new IllegalStateException(var3);
      }
   }

   public final void dump(DataOutputStream var1) throws IOException {
      var1.writeShort(super.getAccessFlags());
      var1.writeShort(this.name_index);
      var1.writeShort(this.signature_index);
      var1.writeShort(this.attributes_count);
      if (this.attributes != null) {
         for (Attribute var5 : this.attributes) {
            var5.dump(var1);
         }
      }
   }

   public AnnotationEntry[] getAnnotationEntries() {
      if (this.annotationEntries == null) {
         this.annotationEntries = AnnotationEntry.createAnnotationEntries(this.getAttributes());
      }

      return this.annotationEntries;
   }

   public final Attribute[] getAttributes() {
      return this.attributes;
   }

   public final ConstantPool getConstantPool() {
      return this.constant_pool;
   }

   public final String getGenericSignature() {
      if (!this.searchedForSignatureAttribute) {
         boolean var1 = false;

         for (int var2 = 0; !var1 && var2 < this.attributes.length; var2++) {
            if (this.attributes[var2] instanceof Signature) {
               this.signatureAttributeString = ((Signature)this.attributes[var2]).getSignature();
               var1 = true;
            }
         }

         this.searchedForSignatureAttribute = true;
      }

      return this.signatureAttributeString;
   }

   public final String getName() {
      return this.constant_pool.getConstantUtf8(this.name_index).getBytes();
   }

   public final int getNameIndex() {
      return this.name_index;
   }

   public final String getSignature() {
      return this.constant_pool.getConstantUtf8(this.signature_index).getBytes();
   }

   public final int getSignatureIndex() {
      return this.signature_index;
   }

   public final void setAttributes(Attribute[] var1) {
      this.attributes = var1;
      this.attributes_count = var1 != null ? var1.length : 0;
   }

   public final void setConstantPool(ConstantPool var1) {
      this.constant_pool = var1;
   }

   public final void setNameIndex(int var1) {
      this.name_index = var1;
   }

   public final void setSignatureIndex(int var1) {
      this.signature_index = var1;
   }
}
