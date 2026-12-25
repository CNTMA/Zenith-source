package org.apache.bcel.util;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;
import org.apache.bcel.Constants;
import org.apache.bcel.classfile.Attribute;
import org.apache.bcel.classfile.ClassParser;
import org.apache.bcel.classfile.ConstantPool;
import org.apache.bcel.classfile.JavaClass;
import org.apache.bcel.classfile.Method;
import org.apache.bcel.classfile.Utility;

public class Class2HTML implements Constants {
   private static String classPackage;
   private static String className;
   private static ConstantPool constantPool;
   private static final Set<String> basicTypes = new HashSet<>();
   private final JavaClass javaClass;
   private final String dir;

   public static void main(String[] var0) throws IOException {
      String[] var1 = new String[var0.length];
      int var2 = 0;
      ClassParser var3 = null;
      JavaClass var4 = null;
      String var5 = null;
      char var6 = File.separatorChar;
      String var7 = "." + var6;

      for (int var8 = 0; var8 < var0.length; var8++) {
         if (var0[var8].charAt(0) == '-') {
            if (var0[var8].equals("-d")) {
               var7 = var0[++var8];
               if (!var7.endsWith("" + var6)) {
                  var7 = var7 + var6;
               }

               File var9 = new File(var7);
               if (!var9.isDirectory()) {
                  boolean var10 = var9.mkdirs();
                  if (!var10 && !var9.isDirectory()) {
                     System.out.println("Tried to create the directory " + var7 + " but failed");
                  }
               }
            } else if (var0[var8].equals("-zip")) {
               var5 = var0[++var8];
            } else {
               System.out.println("Unknown option " + var0[var8]);
            }
         } else {
            var1[var2++] = var0[var8];
         }
      }

      if (var2 == 0) {
         System.err.println("Class2HTML: No input files specified.");
      } else {
         for (int var13 = 0; var13 < var2; var13++) {
            System.out.print("Processing " + var1[var13] + "...");
            if (var5 == null) {
               var3 = new ClassParser(var1[var13]);
            } else {
               var3 = new ClassParser(var5, var1[var13]);
            }

            var4 = var3.parse();
            new Class2HTML(var4, var7);
            System.out.println("Done.");
         }
      }
   }

   static String referenceClass(int var0) {
      String var1 = constantPool.getConstantString(var0, (byte)7);
      var1 = Utility.compactClassName(var1);
      var1 = Utility.compactClassName(var1, classPackage + ".", true);
      return "<A HREF=\"" + className + "_cp.html#cp" + var0 + "\" TARGET=ConstantPool>" + var1 + "</A>";
   }

   static String referenceType(String var0) {
      String var1 = Utility.compactClassName(var0);
      var1 = Utility.compactClassName(var1, classPackage + ".", true);
      int var2 = var0.indexOf(91);
      String var3 = var0;
      if (var2 > -1) {
         var3 = var0.substring(0, var2);
      }

      return basicTypes.contains(var3) ? "<FONT COLOR=\"#00FF00\">" + var0 + "</FONT>" : "<A HREF=\"" + var3 + ".html\" TARGET=_top>" + var1 + "</A>";
   }

   static String toHTML(String var0) {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3;
         switch (var3 = var0.charAt(var2)) {
            case '\n':
               var1.append("\\n");
               break;
            case '\r':
               var1.append("\\r");
               break;
            case '<':
               var1.append("&lt;");
               break;
            case '>':
               var1.append("&gt;");
               break;
            default:
               var1.append(var3);
         }
      }

      return var1.toString();
   }

   public Class2HTML(JavaClass var1, String var2) throws IOException {
      this(var1, var2, StandardCharsets.UTF_8);
   }

   private Class2HTML(JavaClass var1, String var2, Charset var3) throws IOException {
      Method[] var4 = var1.getMethods();
      this.javaClass = var1;
      this.dir = var2;
      className = var1.getClassName();
      constantPool = var1.getConstantPool();
      int var5 = className.lastIndexOf(46);
      if (var5 > -1) {
         classPackage = className.substring(0, var5);
      } else {
         classPackage = "";
      }

      ConstantHTML var6 = new ConstantHTML(var2, className, classPackage, var4, constantPool, var3);

      try (AttributeHTML var7 = new AttributeHTML(var2, className, constantPool, var6, var3)) {
         new MethodHTML(var2, className, var4, var1.getFields(), var6, var7, var3);
         this.writeMainHTML(var7, var3);
         new CodeHTML(var2, className, var4, constantPool, var6, var3);
      }
   }

   private void writeMainHTML(AttributeHTML var1, Charset var2) throws FileNotFoundException, UnsupportedEncodingException {
      try (PrintWriter var3 = new PrintWriter(this.dir + className + ".html", var2.name())) {
         var3.println(
            "<HTML>\n<HEAD><TITLE>Documentation for "
               + className
               + "</TITLE></HEAD>\n<FRAMESET BORDER=1 cols=\"30%,*\">\n<FRAMESET BORDER=1 rows=\"80%,*\">\n<FRAME NAME=\"ConstantPool\" SRC=\""
               + className
               + "_cp.html\"\n MARGINWIDTH=\"0\" MARGINHEIGHT=\"0\" FRAMEBORDER=\"1\" SCROLLING=\"AUTO\">\n<FRAME NAME=\"Attributes\" SRC=\""
               + className
               + "_attributes.html\"\n MARGINWIDTH=\"0\" MARGINHEIGHT=\"0\" FRAMEBORDER=\"1\" SCROLLING=\"AUTO\">\n</FRAMESET>\n<FRAMESET BORDER=1 rows=\"80%,*\">\n<FRAME NAME=\"Code\" SRC=\""
               + className
               + "_code.html\"\n MARGINWIDTH=0 MARGINHEIGHT=0 FRAMEBORDER=1 SCROLLING=\"AUTO\">\n<FRAME NAME=\"Methods\" SRC=\""
               + className
               + "_methods.html\"\n MARGINWIDTH=0 MARGINHEIGHT=0 FRAMEBORDER=1 SCROLLING=\"AUTO\">\n</FRAMESET></FRAMESET></HTML>"
         );
      }

      Attribute[] var15 = this.javaClass.getAttributes();

      for (int var16 = 0; var16 < var15.length; var16++) {
         var1.writeAttribute(var15[var16], "class" + var16);
      }
   }

   static {
      basicTypes.add("int");
      basicTypes.add("short");
      basicTypes.add("boolean");
      basicTypes.add("void");
      basicTypes.add("char");
      basicTypes.add("byte");
      basicTypes.add("long");
      basicTypes.add("double");
      basicTypes.add("float");
   }
}
