package org.apache.bcel.util;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.apache.bcel.Const;
import org.apache.bcel.classfile.ClassParser;
import org.apache.bcel.classfile.ConstantValue;
import org.apache.bcel.classfile.EmptyVisitor;
import org.apache.bcel.classfile.Field;
import org.apache.bcel.classfile.JavaClass;
import org.apache.bcel.classfile.Method;
import org.apache.bcel.classfile.Utility;
import org.apache.bcel.generic.ArrayType;
import org.apache.bcel.generic.ConstantPoolGen;
import org.apache.bcel.generic.MethodGen;
import org.apache.bcel.generic.Type;
import org.apache.commons.lang3.StringUtils;

public class BCELifier extends EmptyVisitor {
   private static final String BASE_PACKAGE = Const.class.getPackage().getName();
   private static final String CONSTANT_PREFIX = Const.class.getSimpleName() + ".";
   private final JavaClass clazz;
   private final PrintWriter printWriter;
   private final ConstantPoolGen constantPoolGen;

   static JavaClass getJavaClass(String var0) throws ClassNotFoundException, IOException {
      JavaClass var1;
      if ((var1 = org.apache.bcel.Repository.lookupClass(var0)) == null) {
         var1 = new ClassParser(var0).parse();
      }

      return var1;
   }

   public static void main(String[] var0) throws Exception {
      if (var0.length != 1) {
         System.out.println("Usage: BCELifier className");
         System.out.println("\tThe class must exist on the classpath");
      } else {
         BCELifier var1 = new BCELifier(getJavaClass(var0[0]), System.out);
         var1.start();
      }
   }

   static String printArgumentTypes(Type[] var0) {
      if (var0.length == 0) {
         return "Type.NO_ARGS";
      }

      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1.append(printType(var0[var2]));
         if (var2 < var0.length - 1) {
            var1.append(", ");
         }
      }

      return "new Type[] { " + var1.toString() + " }";
   }

   static String printFlags(int var0) {
      return printFlags(var0, BCELifier.FLAGS.UNKNOWN);
   }

   public static String printFlags(int var0, BCELifier.FLAGS var1) {
      if (var0 == 0) {
         return "0";
      }

      StringBuilder var2 = new StringBuilder();
      int var3 = 0;

      for (byte var4 = 1; var4 <= '耀'; var3++) {
         if ((var0 & var4) != 0) {
            if (var4 == 32 && var1 == BCELifier.FLAGS.CLASS) {
               var2.append(CONSTANT_PREFIX).append("ACC_SUPER | ");
            } else if (var4 == 64 && var1 == BCELifier.FLAGS.METHOD) {
               var2.append(CONSTANT_PREFIX).append("ACC_BRIDGE | ");
            } else if (var4 == 128 && var1 == BCELifier.FLAGS.METHOD) {
               var2.append(CONSTANT_PREFIX).append("ACC_VARARGS | ");
            } else if (var3 < Const.ACCESS_NAMES_LENGTH) {
               var2.append(CONSTANT_PREFIX).append("ACC_").append(Const.getAccessName(var3).toUpperCase(Locale.ENGLISH)).append(" | ");
            } else {
               var2.append(String.format(CONSTANT_PREFIX + "ACC_BIT %x | ", Integer.valueOf(var4)));
            }
         }

         var4 <<= 1;
      }

      String var5 = var2.toString();
      return var5.substring(0, var5.length() - 3);
   }

   static String printType(String var0) {
      Type var1 = Type.getType(var0);
      byte var2 = var1.getType();
      if (var2 <= 12) {
         return "Type." + Const.getTypeName(var2).toUpperCase(Locale.ENGLISH);
      } else if (var1.toString().equals("java.lang.String")) {
         return "Type.STRING";
      } else if (var1.toString().equals("java.lang.Object")) {
         return "Type.OBJECT";
      } else if (var1.toString().equals("java.lang.StringBuffer")) {
         return "Type.STRINGBUFFER";
      } else if (var1 instanceof ArrayType) {
         ArrayType var3 = (ArrayType)var1;
         return "new ArrayType(" + printType(var3.getBasicType()) + ", " + var3.getDimensions() + ")";
      } else {
         return "new ObjectType(\"" + Utility.signatureToString(var0, false) + "\")";
      }
   }

   static String printType(Type var0) {
      return printType(var0.getSignature());
   }

   public BCELifier(JavaClass var1, OutputStream var2) {
      this.clazz = var1;
      this.printWriter = new PrintWriter(new OutputStreamWriter(var2, StandardCharsets.UTF_8), false);
      this.constantPoolGen = new ConstantPoolGen(this.clazz.getConstantPool());
   }

   private void printCreate() {
      this.printWriter.println("  public void create(OutputStream out) throws IOException {");
      Field[] var1 = this.clazz.getFields();
      if (var1.length > 0) {
         this.printWriter.println("    createFields();");
      }

      Method[] var2 = this.clazz.getMethods();

      for (int var3 = 0; var3 < var2.length; var3++) {
         this.printWriter.println("    createMethod_" + var3 + "();");
      }

      this.printWriter.println("    _cg.getJavaClass().dump(out);");
      this.printWriter.println("  }");
      this.printWriter.println();
   }

   private void printMain() {
      String var1 = this.clazz.getClassName();
      this.printWriter.println("  public static void main(String[] args) throws Exception {");
      this.printWriter.println("    " + var1 + "Creator creator = new " + var1 + "Creator();");
      this.printWriter.println("    creator.create(new FileOutputStream(\"" + var1 + ".class\"));");
      this.printWriter.println("  }");
   }

   public void start() {
      this.visitJavaClass(this.clazz);
      this.printWriter.flush();
   }

   @Override
   public void visitField(Field var1) {
      this.printWriter.println();
      this.printWriter
         .println(
            "    field = new FieldGen(" + printFlags(var1.getAccessFlags()) + ", " + printType(var1.getSignature()) + ", \"" + var1.getName() + "\", _cp);"
         );
      ConstantValue var2 = var1.getConstantValue();
      if (var2 != null) {
         this.printWriter.println("    field.setInitValue(" + var2 + ")");
      }

      this.printWriter.println("    _cg.addField(field.getField());");
   }

   @Override
   public void visitJavaClass(JavaClass var1) {
      String var2 = var1.getClassName();
      String var3 = var1.getSuperclassName();
      String var4 = var1.getPackageName();
      String var5 = Utility.printArray(var1.getInterfaceNames(), false, true);
      if (StringUtils.isNotEmpty(var5)) {
         var2 = var2.substring(var4.length() + 1);
         this.printWriter.println("package " + var4 + ";");
         this.printWriter.println();
      }

      this.printWriter.println("import " + BASE_PACKAGE + ".generic.*;");
      this.printWriter.println("import " + BASE_PACKAGE + ".classfile.*;");
      this.printWriter.println("import " + BASE_PACKAGE + ".*;");
      this.printWriter.println("import java.io.*;");
      this.printWriter.println();
      this.printWriter.println("public class " + var2 + "Creator {");
      this.printWriter.println("  private InstructionFactory _factory;");
      this.printWriter.println("  private ConstantPoolGen    _cp;");
      this.printWriter.println("  private ClassGen           _cg;");
      this.printWriter.println();
      this.printWriter.println("  public " + var2 + "Creator() {");
      this.printWriter
         .println(
            "    _cg = new ClassGen(\""
               + (var4.isEmpty() ? var2 : var4 + "." + var2)
               + "\", \""
               + var3
               + "\", \""
               + var1.getSourceFileName()
               + "\", "
               + printFlags(var1.getAccessFlags(), BCELifier.FLAGS.CLASS)
               + ", new String[] { "
               + var5
               + " });"
         );
      this.printWriter.println("    _cg.setMajor(" + var1.getMajor() + ");");
      this.printWriter.println("    _cg.setMinor(" + var1.getMinor() + ");");
      this.printWriter.println();
      this.printWriter.println("    _cp = _cg.getConstantPool();");
      this.printWriter.println("    _factory = new InstructionFactory(_cg, _cp);");
      this.printWriter.println("  }");
      this.printWriter.println();
      this.printCreate();
      Field[] var6 = var1.getFields();
      if (var6.length > 0) {
         this.printWriter.println("  private void createFields() {");
         this.printWriter.println("    FieldGen field;");

         for (Field var10 : var6) {
            var10.accept(this);
         }

         this.printWriter.println("  }");
         this.printWriter.println();
      }

      Method[] var11 = var1.getMethods();

      for (int var12 = 0; var12 < var11.length; var12++) {
         this.printWriter.println("  private void createMethod_" + var12 + "() {");
         var11[var12].accept(this);
         this.printWriter.println("  }");
         this.printWriter.println();
      }

      this.printMain();
      this.printWriter.println("}");
   }

   @Override
   public void visitMethod(Method var1) {
      MethodGen var2 = new MethodGen(var1, this.clazz.getClassName(), this.constantPoolGen);
      this.printWriter.println("    InstructionList il = new InstructionList();");
      this.printWriter
         .println(
            "    MethodGen method = new MethodGen("
               + printFlags(var1.getAccessFlags(), BCELifier.FLAGS.METHOD)
               + ", "
               + printType(var2.getReturnType())
               + ", "
               + printArgumentTypes(var2.getArgumentTypes())
               + ", new String[] { "
               + Utility.printArray(var2.getArgumentNames(), false, true)
               + " }, \""
               + var1.getName()
               + "\", \""
               + this.clazz.getClassName()
               + "\", il, _cp);"
         );
      this.printWriter.println();
      BCELFactory var3 = new BCELFactory(var2, this.printWriter);
      var3.start();
      this.printWriter.println("    method.setMaxStack();");
      this.printWriter.println("    method.setMaxLocals();");
      this.printWriter.println("    _cg.addMethod(method.getMethod());");
      this.printWriter.println("    il.dispose();");
   }

   public enum FLAGS {
      UNKNOWN,
      CLASS,
      METHOD;
   }
}
