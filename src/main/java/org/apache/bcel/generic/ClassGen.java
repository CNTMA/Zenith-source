package org.apache.bcel.generic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.apache.bcel.classfile.AccessFlags;
import org.apache.bcel.classfile.Annotations;
import org.apache.bcel.classfile.Attribute;
import org.apache.bcel.classfile.ConstantPool;
import org.apache.bcel.classfile.Field;
import org.apache.bcel.classfile.JavaClass;
import org.apache.bcel.classfile.Method;
import org.apache.bcel.classfile.RuntimeInvisibleAnnotations;
import org.apache.bcel.classfile.RuntimeVisibleAnnotations;
import org.apache.bcel.classfile.SourceFile;
import org.apache.bcel.classfile.Utility;
import org.apache.bcel.util.BCELComparator;
import org.apache.commons.lang3.ArrayUtils;

public class ClassGen extends AccessFlags implements Cloneable {
   private static BCELComparator bcelComparator = new BCELComparator() {
      @Override
      public boolean equals(Object var1, Object var2) {
         ClassGen var3 = (ClassGen)var1;
         ClassGen var4 = (ClassGen)var2;
         return Objects.equals(var3.getClassName(), var4.getClassName());
      }

      @Override
      public int hashCode(Object var1) {
         ClassGen var2 = (ClassGen)var1;
         return var2.getClassName().hashCode();
      }
   };
   private String className;
   private String superClassName;
   private final String fileName;
   private int classNameIndex = -1;
   private int superclassNameIndex = -1;
   private int major = 45;
   private int minor = 3;
   private ConstantPoolGen cp;
   private final List<Field> fieldList = new ArrayList<>();
   private final List<Method> methodList = new ArrayList<>();
   private final List<Attribute> attributeList = new ArrayList<>();
   private final List<String> interfaceList = new ArrayList<>();
   private final List<AnnotationEntryGen> annotationList = new ArrayList<>();
   private List<ClassObserver> observers;

   public static BCELComparator getComparator() {
      return bcelComparator;
   }

   public static void setComparator(BCELComparator var0) {
      bcelComparator = var0;
   }

   public ClassGen(JavaClass var1) {
      super(var1.getAccessFlags());
      this.classNameIndex = var1.getClassNameIndex();
      this.superclassNameIndex = var1.getSuperclassNameIndex();
      this.className = var1.getClassName();
      this.superClassName = var1.getSuperclassName();
      this.fileName = var1.getSourceFileName();
      this.cp = new ConstantPoolGen(var1.getConstantPool());
      this.major = var1.getMajor();
      this.minor = var1.getMinor();
      Attribute[] var2 = var1.getAttributes();
      AnnotationEntryGen[] var3 = this.unpackAnnotations(var2);
      Collections.addAll(this.interfaceList, var1.getInterfaceNames());

      for (Attribute var7 : var2) {
         if (!(var7 instanceof Annotations)) {
            this.addAttribute(var7);
         }
      }

      Collections.addAll(this.annotationList, var3);
      Collections.addAll(this.methodList, var1.getMethods());
      Collections.addAll(this.fieldList, var1.getFields());
   }

   public ClassGen(String var1, String var2, String var3, int var4, String[] var5) {
      this(var1, var2, var3, var4, var5, new ConstantPoolGen());
   }

   public ClassGen(String var1, String var2, String var3, int var4, String[] var5, ConstantPoolGen var6) {
      super(var4);
      this.className = var1;
      this.superClassName = var2;
      this.fileName = var3;
      this.cp = var6;
      if (var3 != null) {
         this.addAttribute(new SourceFile(var6.addUtf8("SourceFile"), 2, var6.addUtf8(var3), var6.getConstantPool()));
      }

      this.classNameIndex = var6.addClass(var1);
      this.superclassNameIndex = var6.addClass(var2);
      if (var5 != null) {
         Collections.addAll(this.interfaceList, var5);
      }
   }

   public void addAnnotationEntry(AnnotationEntryGen var1) {
      this.annotationList.add(var1);
   }

   public void addAttribute(Attribute var1) {
      this.attributeList.add(var1);
   }

   public void addEmptyConstructor(int var1) {
      InstructionList var2 = new InstructionList();
      var2.append(InstructionConst.THIS);
      var2.append(new INVOKESPECIAL(this.cp.addMethodref(this.superClassName, "<init>", "()V")));
      var2.append(InstructionConst.RETURN);
      MethodGen var3 = new MethodGen(var1, Type.VOID, Type.NO_ARGS, null, "<init>", this.className, var2, this.cp);
      var3.setMaxStack(1);
      this.addMethod(var3.getMethod());
   }

   public void addField(Field var1) {
      this.fieldList.add(var1);
   }

   public void addInterface(String var1) {
      this.interfaceList.add(var1);
   }

   public void addMethod(Method var1) {
      this.methodList.add(var1);
   }

   public void addObserver(ClassObserver var1) {
      if (this.observers == null) {
         this.observers = new ArrayList<>();
      }

      this.observers.add(var1);
   }

   @Override
   public Object clone() {
      try {
         return super.clone();
      } catch (CloneNotSupportedException var2) {
         throw new Error("Clone Not Supported");
      }
   }

   public boolean containsField(Field var1) {
      return this.fieldList.contains(var1);
   }

   public Field containsField(String var1) {
      for (Field var3 : this.fieldList) {
         if (var3.getName().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   public Method containsMethod(String var1, String var2) {
      for (Method var4 : this.methodList) {
         if (var4.getName().equals(var1) && var4.getSignature().equals(var2)) {
            return var4;
         }
      }

      return null;
   }

   @Override
   public boolean equals(Object var1) {
      return bcelComparator.equals(this, var1);
   }

   public AnnotationEntryGen[] getAnnotationEntries() {
      return this.annotationList.toArray(AnnotationEntryGen.EMPTY_ARRAY);
   }

   public Attribute[] getAttributes() {
      return this.attributeList.toArray(Attribute.EMPTY_ARRAY);
   }

   public String getClassName() {
      return this.className;
   }

   public int getClassNameIndex() {
      return this.classNameIndex;
   }

   public ConstantPoolGen getConstantPool() {
      return this.cp;
   }

   public Field[] getFields() {
      return this.fieldList.toArray(Field.EMPTY_ARRAY);
   }

   public String getFileName() {
      return this.fileName;
   }

   public String[] getInterfaceNames() {
      return this.interfaceList.toArray(ArrayUtils.EMPTY_STRING_ARRAY);
   }

   public int[] getInterfaces() {
      int var1 = this.interfaceList.size();
      int[] var2 = new int[var1];
      Arrays.setAll(var2, var1x -> this.cp.addClass(this.interfaceList.get(var1x)));
      return var2;
   }

   public JavaClass getJavaClass() {
      int[] var1 = this.getInterfaces();
      Field[] var2 = this.getFields();
      Method[] var3 = this.getMethods();
      Attribute[] var4 = null;
      if (this.annotationList.isEmpty()) {
         var4 = this.getAttributes();
      } else {
         Attribute[] var5 = AnnotationEntryGen.getAnnotationAttributes(this.cp, this.getAnnotationEntries());
         var4 = new Attribute[this.attributeList.size() + var5.length];
         this.attributeList.toArray(var4);
         System.arraycopy(var5, 0, var4, this.attributeList.size(), var5.length);
      }

      ConstantPool var7 = this.cp.getFinalConstantPool();
      return new JavaClass(
         this.classNameIndex, this.superclassNameIndex, this.fileName, this.major, this.minor, super.getAccessFlags(), var7, var1, var2, var3, var4
      );
   }

   public int getMajor() {
      return this.major;
   }

   public Method getMethodAt(int var1) {
      return this.methodList.get(var1);
   }

   public Method[] getMethods() {
      return this.methodList.toArray(Method.EMPTY_ARRAY);
   }

   public int getMinor() {
      return this.minor;
   }

   public String getSuperclassName() {
      return this.superClassName;
   }

   public int getSuperclassNameIndex() {
      return this.superclassNameIndex;
   }

   @Override
   public int hashCode() {
      return bcelComparator.hashCode(this);
   }

   public void removeAttribute(Attribute var1) {
      this.attributeList.remove(var1);
   }

   public void removeField(Field var1) {
      this.fieldList.remove(var1);
   }

   public void removeInterface(String var1) {
      this.interfaceList.remove(var1);
   }

   public void removeMethod(Method var1) {
      this.methodList.remove(var1);
   }

   public void removeObserver(ClassObserver var1) {
      if (this.observers != null) {
         this.observers.remove(var1);
      }
   }

   public void replaceField(Field var1, Field var2) {
      if (var2 == null) {
         throw new ClassGenException("Replacement method must not be null");
      }

      int var3 = this.fieldList.indexOf(var1);
      if (var3 < 0) {
         this.fieldList.add(var2);
      } else {
         this.fieldList.set(var3, var2);
      }
   }

   public void replaceMethod(Method var1, Method var2) {
      if (var2 == null) {
         throw new ClassGenException("Replacement method must not be null");
      }

      int var3 = this.methodList.indexOf(var1);
      if (var3 < 0) {
         this.methodList.add(var2);
      } else {
         this.methodList.set(var3, var2);
      }
   }

   public void setClassName(String var1) {
      this.className = Utility.pathToPackage(var1);
      this.classNameIndex = this.cp.addClass(var1);
   }

   public void setClassNameIndex(int var1) {
      this.classNameIndex = var1;
      this.className = Utility.pathToPackage(this.cp.getConstantPool().getConstantString(var1, (byte)7));
   }

   public void setConstantPool(ConstantPoolGen var1) {
      this.cp = var1;
   }

   public void setMajor(int var1) {
      this.major = var1;
   }

   public void setMethodAt(Method var1, int var2) {
      this.methodList.set(var2, var1);
   }

   public void setMethods(Method[] var1) {
      this.methodList.clear();
      Collections.addAll(this.methodList, var1);
   }

   public void setMinor(int var1) {
      this.minor = var1;
   }

   public void setSuperclassName(String var1) {
      this.superClassName = Utility.pathToPackage(var1);
      this.superclassNameIndex = this.cp.addClass(var1);
   }

   public void setSuperclassNameIndex(int var1) {
      this.superclassNameIndex = var1;
      this.superClassName = Utility.pathToPackage(this.cp.getConstantPool().getConstantString(var1, (byte)7));
   }

   private AnnotationEntryGen[] unpackAnnotations(Attribute[] var1) {
      ArrayList var2 = new ArrayList();

      for (Attribute var6 : var1) {
         if (var6 instanceof RuntimeVisibleAnnotations) {
            RuntimeVisibleAnnotations var7 = (RuntimeVisibleAnnotations)var6;
            var7.forEach(var2x -> var2.add(new AnnotationEntryGen(var2x, this.getConstantPool(), false)));
         } else if (var6 instanceof RuntimeInvisibleAnnotations) {
            RuntimeInvisibleAnnotations var8 = (RuntimeInvisibleAnnotations)var6;
            var8.forEach(var2x -> var2.add(new AnnotationEntryGen(var2x, this.getConstantPool(), false)));
         }
      }

      return var2.toArray(AnnotationEntryGen.EMPTY_ARRAY);
   }

   public void update() {
      if (this.observers != null) {
         for (ClassObserver var2 : this.observers) {
            var2.notify(this);
         }
      }
   }
}
