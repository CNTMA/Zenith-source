package org.apache.bcel.generic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.bcel.classfile.AccessFlags;
import org.apache.bcel.classfile.Attribute;

public abstract class FieldGenOrMethodGen extends AccessFlags implements Cloneable, NamedAndTyped {
   @Deprecated
   protected String name;
   @Deprecated
   protected Type type;
   @Deprecated
   protected ConstantPoolGen cp;
   private final List<Attribute> attributeList = new ArrayList<>();
   private final List<AnnotationEntryGen> annotationList = new ArrayList<>();

   protected FieldGenOrMethodGen() {
   }

   protected FieldGenOrMethodGen(int var1) {
      super(var1);
   }

   protected void addAll(Attribute[] var1) {
      Collections.addAll(this.attributeList, var1);
   }

   public void addAnnotationEntry(AnnotationEntryGen var1) {
      this.annotationList.add(var1);
   }

   public void addAttribute(Attribute var1) {
      this.attributeList.add(var1);
   }

   @Override
   public Object clone() {
      try {
         return super.clone();
      } catch (CloneNotSupportedException var2) {
         throw new Error("Clone Not Supported");
      }
   }

   public AnnotationEntryGen[] getAnnotationEntries() {
      return this.annotationList.toArray(AnnotationEntryGen.EMPTY_ARRAY);
   }

   public Attribute[] getAttributes() {
      return this.attributeList.toArray(Attribute.EMPTY_ARRAY);
   }

   public ConstantPoolGen getConstantPool() {
      return this.cp;
   }

   @Override
   public String getName() {
      return this.name;
   }

   public abstract String getSignature();

   @Override
   public Type getType() {
      return this.type;
   }

   public void removeAnnotationEntries() {
      this.annotationList.clear();
   }

   public void removeAnnotationEntry(AnnotationEntryGen var1) {
      this.annotationList.remove(var1);
   }

   public void removeAttribute(Attribute var1) {
      this.attributeList.remove(var1);
   }

   public void removeAttributes() {
      this.attributeList.clear();
   }

   public void setConstantPool(ConstantPoolGen var1) {
      this.cp = var1;
   }

   @Override
   public void setName(String var1) {
      this.name = var1;
   }

   @Override
   public void setType(Type var1) {
      if (var1.getType() == 16) {
         throw new IllegalArgumentException("Type can not be " + var1);
      }

      this.type = var1;
   }
}
