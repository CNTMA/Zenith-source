package org.apache.bcel.classfile;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.StringTokenizer;
import java.util.TreeSet;
import org.apache.bcel.generic.Type;
import org.apache.bcel.util.BCELComparator;
import org.apache.bcel.util.ClassQueue;
import org.apache.bcel.util.Repository;
import org.apache.bcel.util.SyntheticRepository;
import org.apache.commons.lang3.ArrayUtils;

public class JavaClass extends AccessFlags implements Cloneable, Comparable<JavaClass>, Node {
   public static final JavaClass[] EMPTY_ARRAY = new JavaClass[0];
   public static final byte HEAP = 1;
   public static final byte FILE = 2;
   public static final byte ZIP = 3;
   private static final boolean debug = Boolean.getBoolean("JavaClass.debug");
   private static BCELComparator bcelComparator = new BCELComparator() {
      @Override
      public boolean equals(Object var1, Object var2) {
         JavaClass var3 = (JavaClass)var1;
         JavaClass var4 = (JavaClass)var2;
         return Objects.equals(var3.getClassName(), var4.getClassName());
      }

      @Override
      public int hashCode(Object var1) {
         JavaClass var2 = (JavaClass)var1;
         return var2.getClassName().hashCode();
      }
   };
   private String fileName;
   private final String packageName;
   private String sourceFileName = "<Unknown>";
   private int classNameIndex;
   private int superclassNameIndex;
   private String className;
   private String superclassName;
   private int major;
   private int minor;
   private ConstantPool constantPool;
   private int[] interfaces;
   private String[] interfaceNames;
   private Field[] fields;
   private Method[] methods;
   private Attribute[] attributes;
   private AnnotationEntry[] annotations;
   private byte source = 1;
   private boolean isAnonymous;
   private boolean isNested;
   private boolean computedNestedTypeStatus;
   private transient Repository repository = SyntheticRepository.getInstance();

   static void Debug(String var0) {
      if (debug) {
         System.out.println(var0);
      }
   }

   public static BCELComparator getComparator() {
      return bcelComparator;
   }

   private static String indent(Object var0) {
      StringTokenizer var1 = new StringTokenizer(var0.toString(), "\n");
      StringBuilder var2 = new StringBuilder();

      while (var1.hasMoreTokens()) {
         var2.append("\t").append(var1.nextToken()).append("\n");
      }

      return var2.toString();
   }

   public static void setComparator(BCELComparator var0) {
      bcelComparator = var0;
   }

   public JavaClass(
      int var1, int var2, String var3, int var4, int var5, int var6, ConstantPool var7, int[] var8, Field[] var9, Method[] var10, Attribute[] var11
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, (byte)1);
   }

   public JavaClass(
      int var1, int var2, String var3, int var4, int var5, int var6, ConstantPool var7, int[] var8, Field[] var9, Method[] var10, Attribute[] var11, byte var12
   ) {
      super(var6);
      if (var8 == null) {
         var8 = ArrayUtils.EMPTY_INT_ARRAY;
      }

      if (var11 == null) {
         var11 = Attribute.EMPTY_ARRAY;
      }

      if (var9 == null) {
         var9 = Field.EMPTY_FIELD_ARRAY;
      }

      if (var10 == null) {
         var10 = Method.EMPTY_METHOD_ARRAY;
      }

      this.classNameIndex = var1;
      this.superclassNameIndex = var2;
      this.fileName = var3;
      this.major = var4;
      this.minor = var5;
      this.constantPool = var7;
      this.interfaces = var8;
      this.fields = var9;
      this.methods = var10;
      this.attributes = var11;
      this.source = var12;

      for (Attribute var16 : var11) {
         if (var16 instanceof SourceFile) {
            this.sourceFileName = ((SourceFile)var16).getSourceFileName();
            break;
         }
      }

      this.className = var7.getConstantString(var1, (byte)7);
      this.className = Utility.compactClassName(this.className, false);
      int var17 = this.className.lastIndexOf(46);
      if (var17 < 0) {
         this.packageName = "";
      } else {
         this.packageName = this.className.substring(0, var17);
      }

      if (var2 > 0) {
         this.superclassName = var7.getConstantString(var2, (byte)7);
         this.superclassName = Utility.compactClassName(this.superclassName, false);
      } else {
         this.superclassName = "java.lang.Object";
      }

      this.interfaceNames = new String[var8.length];

      for (int var18 = 0; var18 < var8.length; var18++) {
         String var19 = var7.getConstantString(var8[var18], (byte)7);
         this.interfaceNames[var18] = Utility.compactClassName(var19, false);
      }
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitJavaClass(this);
   }

   public int compareTo(JavaClass var1) {
      return this.getClassName().compareTo(var1.getClassName());
   }

   private void computeNestedTypeStatus() {
      if (!this.computedNestedTypeStatus) {
         for (Attribute var4 : this.attributes) {
            if (var4 instanceof InnerClasses) {
               ((InnerClasses)var4).forEach(var1 -> {
                  boolean var2 = false;
                  String var3 = this.constantPool.getConstantString(var1.getInnerClassIndex(), (byte)7);
                  var3 = Utility.compactClassName(var3, false);
                  if (var3.equals(this.getClassName())) {
                     var2 = true;
                  }

                  if (var2) {
                     this.isNested = true;
                     if (var1.getInnerNameIndex() == 0) {
                        this.isAnonymous = true;
                     }
                  }
               });
            }
         }

         this.computedNestedTypeStatus = true;
      }
   }

   public JavaClass copy() {
      try {
         JavaClass var1 = (JavaClass)this.clone();
         var1.constantPool = this.constantPool.copy();
         var1.interfaces = (int[])this.interfaces.clone();
         var1.interfaceNames = (String[])this.interfaceNames.clone();
         var1.fields = new Field[this.fields.length];
         Arrays.setAll(var1.fields, var2x -> this.fields[var2x].copy(var1.constantPool));
         var1.methods = new Method[this.methods.length];
         Arrays.setAll(var1.methods, var2x -> this.methods[var2x].copy(var1.constantPool));
         var1.attributes = new Attribute[this.attributes.length];
         Arrays.setAll(var1.attributes, var2x -> this.attributes[var2x].copy(var1.constantPool));
         return var1;
      } catch (CloneNotSupportedException var2) {
         return null;
      }
   }

   public void dump(DataOutputStream var1) throws IOException {
      var1.writeInt(-889275714);
      var1.writeShort(this.minor);
      var1.writeShort(this.major);
      this.constantPool.dump(var1);
      var1.writeShort(super.getAccessFlags());
      var1.writeShort(this.classNameIndex);
      var1.writeShort(this.superclassNameIndex);
      var1.writeShort(this.interfaces.length);

      for (int var5 : this.interfaces) {
         var1.writeShort(var5);
      }

      var1.writeShort(this.fields.length);

      for (Field var15 : this.fields) {
         var15.dump(var1);
      }

      var1.writeShort(this.methods.length);

      for (Method var16 : this.methods) {
         var16.dump(var1);
      }

      if (this.attributes != null) {
         var1.writeShort(this.attributes.length);

         for (Attribute var17 : this.attributes) {
            var17.dump(var1);
         }
      } else {
         var1.writeShort(0);
      }

      var1.flush();
   }

   public void dump(File var1) throws IOException {
      String var2 = var1.getParent();
      if (var2 != null) {
         File var3 = new File(var2);
         if (!var3.mkdirs() && !var3.isDirectory()) {
            throw new IOException("Could not create the directory " + var3);
         }
      }

      try (DataOutputStream var15 = new DataOutputStream(new FileOutputStream(var1))) {
         this.dump(var15);
      }
   }

   public void dump(OutputStream var1) throws IOException {
      this.dump(new DataOutputStream(var1));
   }

   public void dump(String var1) throws IOException {
      this.dump(new File(var1));
   }

   @Override
   public boolean equals(Object var1) {
      return bcelComparator.equals(this, var1);
   }

   public JavaClass[] getAllInterfaces() throws ClassNotFoundException {
      ClassQueue var1 = new ClassQueue();
      TreeSet var2 = new TreeSet();
      var1.enqueue(this);

      while (!var1.empty()) {
         JavaClass var3 = var1.dequeue();
         JavaClass var4 = var3.getSuperClass();
         JavaClass[] var5 = var3.getInterfaces();
         if (var3.isInterface()) {
            var2.add(var3);
         } else if (var4 != null) {
            var1.enqueue(var4);
         }

         for (JavaClass var9 : var5) {
            var1.enqueue(var9);
         }
      }

      return var2.toArray(EMPTY_ARRAY);
   }

   public AnnotationEntry[] getAnnotationEntries() {
      if (this.annotations == null) {
         this.annotations = AnnotationEntry.createAnnotationEntries(this.getAttributes());
      }

      return this.annotations;
   }

   public Attribute[] getAttributes() {
      return this.attributes;
   }

   public byte[] getBytes() {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();

      try (DataOutputStream var2 = new DataOutputStream(var1)) {
         this.dump(var2);
      } catch (IOException var15) {
         var15.printStackTrace();
      }

      return var1.toByteArray();
   }

   public String getClassName() {
      return this.className;
   }

   public int getClassNameIndex() {
      return this.classNameIndex;
   }

   public ConstantPool getConstantPool() {
      return this.constantPool;
   }

   public Field[] getFields() {
      return this.fields;
   }

   public String getFileName() {
      return this.fileName;
   }

   public int[] getInterfaceIndices() {
      return this.interfaces;
   }

   public String[] getInterfaceNames() {
      return this.interfaceNames;
   }

   public JavaClass[] getInterfaces() throws ClassNotFoundException {
      String[] var1 = this.getInterfaceNames();
      JavaClass[] var2 = new JavaClass[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = this.repository.loadClass(var1[var3]);
      }

      return var2;
   }

   public int getMajor() {
      return this.major;
   }

   public Method getMethod(java.lang.reflect.Method var1) {
      for (Method var5 : this.methods) {
         if (var1.getName().equals(var5.getName()) && var1.getModifiers() == var5.getModifiers() && Type.getSignature(var1).equals(var5.getSignature())) {
            return var5;
         }
      }

      return null;
   }

   public Method[] getMethods() {
      return this.methods;
   }

   public int getMinor() {
      return this.minor;
   }

   public String getPackageName() {
      return this.packageName;
   }

   public Repository getRepository() {
      return this.repository;
   }

   public final byte getSource() {
      return this.source;
   }

   public String getSourceFileName() {
      return this.sourceFileName;
   }

   public JavaClass getSuperClass() throws ClassNotFoundException {
      return "java.lang.Object".equals(this.getClassName()) ? null : this.repository.loadClass(this.getSuperclassName());
   }

   public JavaClass[] getSuperClasses() throws ClassNotFoundException {
      JavaClass var1 = this;
      ArrayList var2 = new ArrayList();

      for (JavaClass var3 = var1.getSuperClass(); var3 != null; var3 = var3.getSuperClass()) {
         var2.add(var3);
      }

      return var2.toArray(EMPTY_ARRAY);
   }

   public String getSuperclassName() {
      return this.superclassName;
   }

   public int getSuperclassNameIndex() {
      return this.superclassNameIndex;
   }

   @Override
   public int hashCode() {
      return bcelComparator.hashCode(this);
   }

   public boolean implementationOf(JavaClass var1) throws ClassNotFoundException {
      if (!var1.isInterface()) {
         throw new IllegalArgumentException(var1.getClassName() + " is no interface");
      }

      if (this.equals(var1)) {
         return true;
      }

      JavaClass[] var2 = this.getAllInterfaces();

      for (JavaClass var6 : var2) {
         if (var6.equals(var1)) {
            return true;
         }
      }

      return false;
   }

   public final boolean instanceOf(JavaClass var1) throws ClassNotFoundException {
      if (this.equals(var1)) {
         return true;
      }

      for (JavaClass var5 : this.getSuperClasses()) {
         if (var5.equals(var1)) {
            return true;
         }
      }

      return var1.isInterface() ? this.implementationOf(var1) : false;
   }

   public final boolean isAnonymous() {
      this.computeNestedTypeStatus();
      return this.isAnonymous;
   }

   public final boolean isClass() {
      return (super.getAccessFlags() & 512) == 0;
   }

   public final boolean isNested() {
      this.computeNestedTypeStatus();
      return this.isNested;
   }

   public final boolean isSuper() {
      return (super.getAccessFlags() & 32) != 0;
   }

   public void setAttributes(Attribute[] var1) {
      this.attributes = var1;
   }

   public void setClassName(String var1) {
      this.className = var1;
   }

   public void setClassNameIndex(int var1) {
      this.classNameIndex = var1;
   }

   public void setConstantPool(ConstantPool var1) {
      this.constantPool = var1;
   }

   public void setFields(Field[] var1) {
      this.fields = var1;
   }

   public void setFileName(String var1) {
      this.fileName = var1;
   }

   public void setInterfaceNames(String[] var1) {
      this.interfaceNames = var1;
   }

   public void setInterfaces(int[] var1) {
      this.interfaces = var1;
   }

   public void setMajor(int var1) {
      this.major = var1;
   }

   public void setMethods(Method[] var1) {
      this.methods = var1;
   }

   public void setMinor(int var1) {
      this.minor = var1;
   }

   public void setRepository(Repository var1) {
      this.repository = var1;
   }

   public void setSourceFileName(String var1) {
      this.sourceFileName = var1;
   }

   public void setSuperclassName(String var1) {
      this.superclassName = var1;
   }

   public void setSuperclassNameIndex(int var1) {
      this.superclassNameIndex = var1;
   }

   @Override
   public String toString() {
      String var1 = Utility.accessToString(super.getAccessFlags(), true);
      var1 = var1.isEmpty() ? "" : var1 + " ";
      StringBuilder var2 = new StringBuilder(128);
      var2.append(var1)
         .append(Utility.classOrInterface(super.getAccessFlags()))
         .append(" ")
         .append(this.className)
         .append(" extends ")
         .append(Utility.compactClassName(this.superclassName, false))
         .append('\n');
      int var3 = this.interfaces.length;
      if (var3 > 0) {
         var2.append("implements\t\t");

         for (int var4 = 0; var4 < var3; var4++) {
            var2.append(this.interfaceNames[var4]);
            if (var4 < var3 - 1) {
               var2.append(", ");
            }
         }

         var2.append('\n');
      }

      var2.append("file name\t\t").append(this.fileName).append('\n');
      var2.append("compiled from\t\t").append(this.sourceFileName).append('\n');
      var2.append("compiler version\t").append(this.major).append(".").append(this.minor).append('\n');
      var2.append("access flags\t\t").append(super.getAccessFlags()).append('\n');
      var2.append("constant pool\t\t").append(this.constantPool.getLength()).append(" entries\n");
      var2.append("ACC_SUPER flag\t\t").append(this.isSuper()).append("\n");
      if (this.attributes.length > 0) {
         var2.append("\nAttribute(s):\n");

         for (Attribute var7 : this.attributes) {
            var2.append(indent(var7));
         }
      }

      AnnotationEntry[] var11 = this.getAnnotationEntries();
      if (var11 != null && var11.length > 0) {
         var2.append("\nAnnotation(s):\n");

         for (AnnotationEntry var8 : var11) {
            var2.append(indent(var8));
         }
      }

      if (this.fields.length > 0) {
         var2.append("\n").append(this.fields.length).append(" fields:\n");

         for (Field var21 : this.fields) {
            var2.append("\t").append(var21).append('\n');
         }
      }

      if (this.methods.length > 0) {
         var2.append("\n").append(this.methods.length).append(" methods:\n");

         for (Method var22 : this.methods) {
            var2.append("\t").append(var22).append('\n');
         }
      }

      return var2.toString();
   }
}
