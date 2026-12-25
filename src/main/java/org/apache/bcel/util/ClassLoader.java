package org.apache.bcel.util;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Hashtable;
import org.apache.bcel.classfile.ClassParser;
import org.apache.bcel.classfile.ConstantClass;
import org.apache.bcel.classfile.ConstantPool;
import org.apache.bcel.classfile.ConstantUtf8;
import org.apache.bcel.classfile.JavaClass;
import org.apache.bcel.classfile.Utility;

@Deprecated
public class ClassLoader extends java.lang.ClassLoader {
   private static final String BCEL_TOKEN = "$$BCEL$$";
   public static final String[] DEFAULT_IGNORED_PACKAGES = new String[]{"java.", "javax.", "sun."};
   private final Hashtable<String, Class<?>> classes = new Hashtable<>();
   private final String[] ignoredPackages;
   private Repository repository = SyntheticRepository.getInstance();

   public ClassLoader() {
      this(DEFAULT_IGNORED_PACKAGES);
   }

   public ClassLoader(java.lang.ClassLoader var1) {
      super(var1);
      this.ignoredPackages = DEFAULT_IGNORED_PACKAGES;
      this.repository = new ClassLoaderRepository(var1);
   }

   public ClassLoader(java.lang.ClassLoader var1, String[] var2) {
      this(var2);
      this.repository = new ClassLoaderRepository(var1);
   }

   public ClassLoader(String[] var1) {
      this.ignoredPackages = var1;
   }

   protected JavaClass createClass(String var1) {
      int var2 = var1.indexOf("$$BCEL$$");
      String var3 = var1.substring(var2 + "$$BCEL$$".length());
      JavaClass var4 = null;

      try {
         byte[] var5 = Utility.decode(var3, true);
         ClassParser var6 = new ClassParser(new ByteArrayInputStream(var5), "foo");
         var4 = var6.parse();
      } catch (IOException var8) {
         var8.printStackTrace();
         return null;
      }

      ConstantPool var10 = var4.getConstantPool();
      ConstantClass var11 = var10.getConstant(var4.getClassNameIndex(), (byte)7, ConstantClass.class);
      ConstantUtf8 var7 = var10.getConstantUtf8(var11.getNameIndex());
      var7.setBytes(var1.replace('.', '/'));
      return var4;
   }

   @Override
   protected Class<?> loadClass(String var1, boolean var2) throws ClassNotFoundException {
      Class var3 = null;
      if ((var3 = this.classes.get(var1)) == null) {
         for (String var7 : this.ignoredPackages) {
            if (var1.startsWith(var7)) {
               var3 = this.getParent().loadClass(var1);
               break;
            }
         }

         if (var3 == null) {
            JavaClass var9 = null;
            if (var1.contains("$$BCEL$$")) {
               var9 = this.createClass(var1);
            } else {
               if ((var9 = this.repository.loadClass(var1)) == null) {
                  throw new ClassNotFoundException(var1);
               }

               var9 = this.modifyClass(var9);
            }

            if (var9 != null) {
               byte[] var12 = var9.getBytes();
               var3 = this.defineClass(var1, var12, 0, var12.length);
            } else {
               var3 = Class.forName(var1);
            }
         }

         if (var2) {
            this.resolveClass(var3);
         }
      }

      this.classes.put(var1, var3);
      return var3;
   }

   protected JavaClass modifyClass(JavaClass var1) {
      return var1;
   }
}
