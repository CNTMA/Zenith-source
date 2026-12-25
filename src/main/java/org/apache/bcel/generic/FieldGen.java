package org.apache.bcel.generic;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import org.apache.bcel.classfile.Annotations;
import org.apache.bcel.classfile.Attribute;
import org.apache.bcel.classfile.Constant;
import org.apache.bcel.classfile.ConstantObject;
import org.apache.bcel.classfile.ConstantPool;
import org.apache.bcel.classfile.ConstantValue;
import org.apache.bcel.classfile.Field;
import org.apache.bcel.classfile.Utility;
import org.apache.bcel.util.BCELComparator;

public class FieldGen extends FieldGenOrMethodGen {
   private static BCELComparator bcelComparator = new BCELComparator() {
      @Override
      public boolean equals(Object var1, Object var2) {
         FieldGen var3 = (FieldGen)var1;
         FieldGen var4 = (FieldGen)var2;
         return Objects.equals(var3.getName(), var4.getName()) && Objects.equals(var3.getSignature(), var4.getSignature());
      }

      @Override
      public int hashCode(Object var1) {
         FieldGen var2 = (FieldGen)var1;
         return var2.getSignature().hashCode() ^ var2.getName().hashCode();
      }
   };
   private Object value;
   private List<FieldObserver> observers;

   public static BCELComparator getComparator() {
      return bcelComparator;
   }

   public static void setComparator(BCELComparator var0) {
      bcelComparator = var0;
   }

   public FieldGen(Field var1, ConstantPoolGen var2) {
      this(var1.getAccessFlags(), Type.getType(var1.getSignature()), var1.getName(), var2);
      Attribute[] var3 = var1.getAttributes();

      for (Attribute var7 : var3) {
         if (var7 instanceof ConstantValue) {
            this.setValue(((ConstantValue)var7).getConstantValueIndex());
         } else if (var7 instanceof Annotations) {
            Annotations var8 = (Annotations)var7;
            var8.forEach(var2x -> this.addAnnotationEntry(new AnnotationEntryGen(var2x, var2, false)));
         } else {
            this.addAttribute(var7);
         }
      }
   }

   public FieldGen(int var1, Type var2, String var3, ConstantPoolGen var4) {
      super(var1);
      this.setType(var2);
      this.setName(var3);
      this.setConstantPool(var4);
   }

   private void addAnnotationsAsAttribute(ConstantPoolGen var1) {
      Stream.of(AnnotationEntryGen.getAnnotationAttributes(var1, super.getAnnotationEntries())).forEach(this::addAttribute);
   }

   private int addConstant() {
      switch (super.getType().getType()) {
         case 4:
         case 5:
         case 8:
         case 9:
         case 10:
            return super.getConstantPool().addInteger((Integer)this.value);
         case 6:
            return super.getConstantPool().addFloat((Float)this.value);
         case 7:
            return super.getConstantPool().addDouble((Double)this.value);
         case 11:
            return super.getConstantPool().addLong((Long)this.value);
         case 12:
         case 13:
         default:
            throw new IllegalStateException("Unhandled : " + super.getType().getType());
         case 14:
            return super.getConstantPool().addString((String)this.value);
      }
   }

   public void addObserver(FieldObserver var1) {
      if (this.observers == null) {
         this.observers = new ArrayList<>();
      }

      this.observers.add(var1);
   }

   public void cancelInitValue() {
      this.value = null;
   }

   private void checkType(Type var1) {
      Type var2 = super.getType();
      if (var2 == null) {
         throw new ClassGenException("You haven't defined the type of the field yet");
      }

      if (!this.isFinal()) {
         throw new ClassGenException("Only final fields may have an initial value!");
      }

      if (!var2.equals(var1)) {
         throw new ClassGenException("Types are not compatible: " + var2 + " vs. " + var1);
      }
   }

   public FieldGen copy(ConstantPoolGen var1) {
      FieldGen var2 = (FieldGen)this.clone();
      var2.setConstantPool(var1);
      return var2;
   }

   @Override
   public boolean equals(Object var1) {
      return bcelComparator.equals(this, var1);
   }

   public Field getField() {
      String var1 = this.getSignature();
      int var2 = super.getConstantPool().addUtf8(super.getName());
      int var3 = super.getConstantPool().addUtf8(var1);
      if (this.value != null) {
         this.checkType(super.getType());
         int var4 = this.addConstant();
         this.addAttribute(new ConstantValue(super.getConstantPool().addUtf8("ConstantValue"), 2, var4, super.getConstantPool().getConstantPool()));
      }

      this.addAnnotationsAsAttribute(super.getConstantPool());
      return new Field(super.getAccessFlags(), var2, var3, this.getAttributes(), super.getConstantPool().getConstantPool());
   }

   public String getInitValue() {
      return this.value != null ? this.value.toString() : null;
   }

   @Override
   public String getSignature() {
      return super.getType().getSignature();
   }

   @Override
   public int hashCode() {
      return bcelComparator.hashCode(this);
   }

   public void removeObserver(FieldObserver var1) {
      if (this.observers != null) {
         this.observers.remove(var1);
      }
   }

   public void setInitValue(boolean var1) {
      this.checkType(Type.BOOLEAN);
      if (var1) {
         this.value = 1;
      }
   }

   public void setInitValue(byte var1) {
      this.checkType(Type.BYTE);
      if (var1 != 0) {
         this.value = Integer.valueOf(var1);
      }
   }

   public void setInitValue(char var1) {
      this.checkType(Type.CHAR);
      if (var1 != 0) {
         this.value = Integer.valueOf(var1);
      }
   }

   public void setInitValue(double var1) {
      this.checkType(Type.DOUBLE);
      if (var1 != 0.0) {
         this.value = var1;
      }
   }

   public void setInitValue(float var1) {
      this.checkType(Type.FLOAT);
      if (var1 != 0.0) {
         this.value = var1;
      }
   }

   public void setInitValue(int var1) {
      this.checkType(Type.INT);
      if (var1 != 0) {
         this.value = var1;
      }
   }

   public void setInitValue(long var1) {
      this.checkType(Type.LONG);
      if (var1 != 0L) {
         this.value = var1;
      }
   }

   public void setInitValue(short var1) {
      this.checkType(Type.SHORT);
      if (var1 != 0) {
         this.value = Integer.valueOf(var1);
      }
   }

   public void setInitValue(String var1) {
      this.checkType(ObjectType.getInstance("java.lang.String"));
      if (var1 != null) {
         this.value = var1;
      }
   }

   private void setValue(int var1) {
      ConstantPool var2 = super.getConstantPool().getConstantPool();
      Constant var3 = var2.getConstant(var1);
      this.value = ((ConstantObject)var3).getConstantValue(var2);
   }

   @Override
   public final String toString() {
      String var3 = Utility.accessToString(super.getAccessFlags());
      var3 = var3.isEmpty() ? "" : var3 + " ";
      String var2 = super.getType().toString();
      String var1 = this.getName();
      StringBuilder var4 = new StringBuilder(32);
      var4.append(var3).append(var2).append(" ").append(var1);
      String var5 = this.getInitValue();
      if (var5 != null) {
         var4.append(" = ").append(var5);
      }

      return var4.toString();
   }

   public void update() {
      if (this.observers != null) {
         for (FieldObserver var2 : this.observers) {
            var2.notify(this);
         }
      }
   }
}
