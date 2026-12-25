package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.apache.bcel.Const;

public abstract class Attribute implements Cloneable, Node {
   private static final boolean debug = Boolean.getBoolean(Attribute.class.getCanonicalName() + ".debug");
   private static final Map<String, Object> READERS = new HashMap<>();
   public static final Attribute[] EMPTY_ARRAY = new Attribute[0];
   @java.lang.Deprecated
   protected int name_index;
   @java.lang.Deprecated
   protected int length;
   @java.lang.Deprecated
   protected byte tag;
   @java.lang.Deprecated
   protected ConstantPool constant_pool;

   @java.lang.Deprecated
   public static void addAttributeReader(String var0, AttributeReader var1) {
      READERS.put(var0, var1);
   }

   public static void addAttributeReader(String var0, UnknownAttributeReader var1) {
      READERS.put(var0, var1);
   }

   protected static void println(String var0) {
      if (debug) {
         System.err.println(var0);
      }
   }

   public static Attribute readAttribute(DataInput var0, ConstantPool var1) throws IOException {
      byte var2 = -1;
      int var3 = var0.readUnsignedShort();
      String var4 = var1.getConstantUtf8(var3).getBytes();
      int var5 = var0.readInt();

      for (byte var6 = 0; var6 < 27; var6++) {
         if (var4.equals(Const.getAttributeName(var6))) {
            var2 = var6;
            break;
         }
      }

      switch (var2) {
         case -1:
            Object var7 = READERS.get(var4);
            if (var7 instanceof UnknownAttributeReader) {
               return ((UnknownAttributeReader)var7).createAttribute(var3, var5, var0, var1);
            }

            return new Unknown(var3, var5, var0, var1);
         case 0:
            return new SourceFile(var3, var5, var0, var1);
         case 1:
            return new ConstantValue(var3, var5, var0, var1);
         case 2:
            return new Code(var3, var5, var0, var1);
         case 3:
            return new ExceptionTable(var3, var5, var0, var1);
         case 4:
            return new LineNumberTable(var3, var5, var0, var1);
         case 5:
            return new LocalVariableTable(var3, var5, var0, var1);
         case 6:
            return new InnerClasses(var3, var5, var0, var1);
         case 7:
            return new Synthetic(var3, var5, var0, var1);
         case 8:
            return new Deprecated(var3, var5, var0, var1);
         case 9:
            return new PMGClass(var3, var5, var0, var1);
         case 10:
            return new Signature(var3, var5, var0, var1);
         case 11:
            println("Warning: Obsolete StackMap attribute ignored.");
            return new Unknown(var3, var5, var0, var1);
         case 12:
            return new RuntimeVisibleAnnotations(var3, var5, var0, var1);
         case 13:
            return new RuntimeInvisibleAnnotations(var3, var5, var0, var1);
         case 14:
            return new RuntimeVisibleParameterAnnotations(var3, var5, var0, var1);
         case 15:
            return new RuntimeInvisibleParameterAnnotations(var3, var5, var0, var1);
         case 16:
            return new AnnotationDefault(var3, var5, var0, var1);
         case 17:
            return new LocalVariableTypeTable(var3, var5, var0, var1);
         case 18:
            return new EnclosingMethod(var3, var5, var0, var1);
         case 19:
            return new StackMap(var3, var5, var0, var1);
         case 20:
            return new BootstrapMethods(var3, var5, var0, var1);
         case 21:
            return new MethodParameters(var3, var5, var0, var1);
         case 22:
            return new Module(var3, var5, var0, var1);
         case 23:
            return new ModulePackages(var3, var5, var0, var1);
         case 24:
            return new ModuleMainClass(var3, var5, var0, var1);
         case 25:
            return new NestHost(var3, var5, var0, var1);
         case 26:
            return new NestMembers(var3, var5, var0, var1);
         default:
            throw new IllegalStateException("Unrecognized attribute type tag parsed: " + var2);
      }
   }

   public static Attribute readAttribute(DataInputStream var0, ConstantPool var1) throws IOException {
      return readAttribute((DataInput)var0, var1);
   }

   public static void removeAttributeReader(String var0) {
      READERS.remove(var0);
   }

   protected Attribute(byte var1, int var2, int var3, ConstantPool var4) {
      this.tag = var1;
      this.name_index = var2;
      this.length = var3;
      this.constant_pool = var4;
   }

   @Override
   public abstract void accept(Visitor var1);

   @Override
   public Object clone() {
      Object var1 = null;

      try {
         return (Attribute)super.clone();
      } catch (CloneNotSupportedException var3) {
         throw new Error("Clone Not Supported");
      }
   }

   public abstract Attribute copy(ConstantPool var1);

   public void dump(DataOutputStream var1) throws IOException {
      var1.writeShort(this.name_index);
      var1.writeInt(this.length);
   }

   public final ConstantPool getConstantPool() {
      return this.constant_pool;
   }

   public final int getLength() {
      return this.length;
   }

   public String getName() {
      return this.constant_pool.getConstantUtf8(this.name_index).getBytes();
   }

   public final int getNameIndex() {
      return this.name_index;
   }

   public final byte getTag() {
      return this.tag;
   }

   public final void setConstantPool(ConstantPool var1) {
      this.constant_pool = var1;
   }

   public final void setLength(int var1) {
      this.length = var1;
   }

   public final void setNameIndex(int var1) {
      this.name_index = var1;
   }

   @Override
   public String toString() {
      return Const.getAttributeName(this.tag);
   }
}
