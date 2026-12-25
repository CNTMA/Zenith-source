package org.apache.bcel.generic;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.bcel.classfile.AnnotationEntry;
import org.apache.bcel.classfile.Attribute;
import org.apache.bcel.classfile.ConstantUtf8;
import org.apache.bcel.classfile.ElementValuePair;
import org.apache.bcel.classfile.RuntimeInvisibleAnnotations;
import org.apache.bcel.classfile.RuntimeInvisibleParameterAnnotations;
import org.apache.bcel.classfile.RuntimeVisibleAnnotations;
import org.apache.bcel.classfile.RuntimeVisibleParameterAnnotations;

public class AnnotationEntryGen {
   static final AnnotationEntryGen[] EMPTY_ARRAY = new AnnotationEntryGen[0];
   private int typeIndex;
   private List<ElementValuePairGen> evs;
   private final ConstantPoolGen cpool;
   private boolean isRuntimeVisible;

   static Attribute[] getAnnotationAttributes(ConstantPoolGen var0, AnnotationEntryGen[] var1) {
      if (var1.length == 0) {
         return Attribute.EMPTY_ARRAY;
      }

      try {
         int var2 = 0;
         int var3 = 0;

         for (AnnotationEntryGen var7 : var1) {
            if (var7.isRuntimeVisible()) {
               var2++;
            } else {
               var3++;
            }
         }

         ByteArrayOutputStream var42 = new ByteArrayOutputStream();
         ByteArrayOutputStream var43 = new ByteArrayOutputStream();

         try (
            DataOutputStream var44 = new DataOutputStream(var42);
            DataOutputStream var8 = new DataOutputStream(var43);
         ) {
            var44.writeShort(var2);
            var8.writeShort(var3);

            for (AnnotationEntryGen var13 : var1) {
               if (var13.isRuntimeVisible()) {
                  var13.dump(var44);
               } else {
                  var13.dump(var8);
               }
            }
         }

         byte[] var45 = var42.toByteArray();
         byte[] var47 = var43.toByteArray();
         int var48 = -1;
         int var49 = -1;
         if (var45.length > 2) {
            var48 = var0.addUtf8("RuntimeVisibleAnnotations");
         }

         if (var47.length > 2) {
            var49 = var0.addUtf8("RuntimeInvisibleAnnotations");
         }

         ArrayList var50 = new ArrayList();
         if (var45.length > 2) {
            var50.add(new RuntimeVisibleAnnotations(var48, var45.length, new DataInputStream(new ByteArrayInputStream(var45)), var0.getConstantPool()));
         }

         if (var47.length > 2) {
            var50.add(new RuntimeInvisibleAnnotations(var49, var47.length, new DataInputStream(new ByteArrayInputStream(var47)), var0.getConstantPool()));
         }

         return var50.toArray(Attribute.EMPTY_ARRAY);
      } catch (IOException var41) {
         System.err.println("IOException whilst processing annotations");
         var41.printStackTrace();
         return null;
      }
   }

   static Attribute[] getParameterAnnotationAttributes(ConstantPoolGen var0, List<AnnotationEntryGen>[] var1) {
      int[] var2 = new int[var1.length];
      int var3 = 0;
      int[] var4 = new int[var1.length];
      int var5 = 0;

      try {
         for (int var6 = 0; var6 < var1.length; var6++) {
            if (var1[var6] != null) {
               for (AnnotationEntryGen var8 : var1[var6]) {
                  if (var8.isRuntimeVisible()) {
                     var2[var6]++;
                     var3++;
                  } else {
                     var4[var6]++;
                     var5++;
                  }
               }
            }
         }

         ByteArrayOutputStream var40 = new ByteArrayOutputStream();

         try (DataOutputStream var41 = new DataOutputStream(var40)) {
            var41.writeByte(var1.length);

            for (int var9 = 0; var9 < var1.length; var9++) {
               var41.writeShort(var2[var9]);
               if (var2[var9] > 0) {
                  for (AnnotationEntryGen var11 : var1[var9]) {
                     if (var11.isRuntimeVisible()) {
                        var11.dump(var41);
                     }
                  }
               }
            }
         }

         ByteArrayOutputStream var42 = new ByteArrayOutputStream();

         try (DataOutputStream var44 = new DataOutputStream(var42)) {
            var44.writeByte(var1.length);

            for (int var48 = 0; var48 < var1.length; var48++) {
               var44.writeShort(var4[var48]);
               if (var4[var48] > 0) {
                  for (AnnotationEntryGen var12 : var1[var48]) {
                     if (!var12.isRuntimeVisible()) {
                        var12.dump(var44);
                     }
                  }
               }
            }
         }

         byte[] var45 = var40.toByteArray();
         byte[] var47 = var42.toByteArray();
         int var49 = -1;
         int var51 = -1;
         if (var3 > 0) {
            var49 = var0.addUtf8("RuntimeVisibleParameterAnnotations");
         }

         if (var5 > 0) {
            var51 = var0.addUtf8("RuntimeInvisibleParameterAnnotations");
         }

         ArrayList var52 = new ArrayList();
         if (var3 > 0) {
            var52.add(new RuntimeVisibleParameterAnnotations(var49, var45.length, new DataInputStream(new ByteArrayInputStream(var45)), var0.getConstantPool()));
         }

         if (var5 > 0) {
            var52.add(
               new RuntimeInvisibleParameterAnnotations(var51, var47.length, new DataInputStream(new ByteArrayInputStream(var47)), var0.getConstantPool())
            );
         }

         return var52.toArray(Attribute.EMPTY_ARRAY);
      } catch (IOException var39) {
         System.err.println("IOException whilst processing parameter annotations");
         var39.printStackTrace();
         return null;
      }
   }

   public static AnnotationEntryGen read(DataInput var0, ConstantPoolGen var1, boolean var2) throws IOException {
      AnnotationEntryGen var3 = new AnnotationEntryGen(var1);
      var3.typeIndex = var0.readUnsignedShort();
      int var4 = var0.readUnsignedShort();

      for (int var5 = 0; var5 < var4; var5++) {
         int var6 = var0.readUnsignedShort();
         var3.addElementNameValuePair(new ElementValuePairGen(var6, ElementValueGen.readElementValue(var0, var1), var1));
      }

      var3.isRuntimeVisible(var2);
      return var3;
   }

   public AnnotationEntryGen(AnnotationEntry var1, ConstantPoolGen var2, boolean var3) {
      this.cpool = var2;
      if (var3) {
         this.typeIndex = var2.addUtf8(var1.getAnnotationType());
      } else {
         this.typeIndex = var1.getAnnotationTypeIndex();
      }

      this.isRuntimeVisible = var1.isRuntimeVisible();
      this.evs = this.copyValues(var1.getElementValuePairs(), var2, var3);
   }

   private AnnotationEntryGen(ConstantPoolGen var1) {
      this.cpool = var1;
   }

   public AnnotationEntryGen(ObjectType var1, List<ElementValuePairGen> var2, boolean var3, ConstantPoolGen var4) {
      this.cpool = var4;
      this.typeIndex = var4.addUtf8(var1.getSignature());
      this.evs = var2;
      this.isRuntimeVisible = var3;
   }

   public void addElementNameValuePair(ElementValuePairGen var1) {
      if (this.evs == null) {
         this.evs = new ArrayList<>();
      }

      this.evs.add(var1);
   }

   private List<ElementValuePairGen> copyValues(ElementValuePair[] var1, ConstantPoolGen var2, boolean var3) {
      ArrayList var4 = new ArrayList();

      for (ElementValuePair var8 : var1) {
         var4.add(new ElementValuePairGen(var8, var2, var3));
      }

      return var4;
   }

   public void dump(DataOutputStream var1) throws IOException {
      var1.writeShort(this.typeIndex);
      var1.writeShort(this.evs.size());

      for (ElementValuePairGen var3 : this.evs) {
         var3.dump(var1);
      }
   }

   public AnnotationEntry getAnnotation() {
      AnnotationEntry var1 = new AnnotationEntry(this.typeIndex, this.cpool.getConstantPool(), this.isRuntimeVisible);

      for (ElementValuePairGen var3 : this.evs) {
         var1.addElementNameValuePair(var3.getElementNameValuePair());
      }

      return var1;
   }

   public int getTypeIndex() {
      return this.typeIndex;
   }

   public final String getTypeName() {
      return this.getTypeSignature();
   }

   public final String getTypeSignature() {
      ConstantUtf8 var1 = (ConstantUtf8)this.cpool.getConstant(this.typeIndex);
      return var1.getBytes();
   }

   public List<ElementValuePairGen> getValues() {
      return this.evs;
   }

   public boolean isRuntimeVisible() {
      return this.isRuntimeVisible;
   }

   private void isRuntimeVisible(boolean var1) {
      this.isRuntimeVisible = var1;
   }

   public String toShortString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("@").append(this.getTypeName()).append("(");

      for (int var2 = 0; var2 < this.evs.size(); var2++) {
         var1.append(this.evs.get(var2));
         if (var2 + 1 < this.evs.size()) {
            var1.append(",");
         }
      }

      var1.append(")");
      return var1.toString();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder(32);
      var1.append("AnnotationGen:[").append(this.getTypeName()).append(" #").append(this.evs.size()).append(" {");

      for (int var2 = 0; var2 < this.evs.size(); var2++) {
         var1.append(this.evs.get(var2));
         if (var2 + 1 < this.evs.size()) {
            var1.append(",");
         }
      }

      var1.append("}]");
      return var1.toString();
   }
}
