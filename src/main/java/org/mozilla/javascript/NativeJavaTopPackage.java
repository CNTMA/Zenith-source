package org.mozilla.javascript;

public class NativeJavaTopPackage extends NativeJavaPackage implements Function, IdFunctionCall {
   private static final long serialVersionUID = -1455787259477709999L;
   private static final String[][] commonPackages = new String[][]{
      {"java", "lang", "reflect"},
      {"java", "io"},
      {"java", "math"},
      {"java", "net"},
      {"java", "util", "zip"},
      {"java", "text", "resources"},
      {"java", "applet"},
      {"javax", "swing"}
   };
   private static final Object FTAG = "JavaTopPackage";
   private static final int Id_getClass = 1;

   NativeJavaTopPackage(ClassLoader var1) {
      super(true, "", var1);
   }

   @Override
   public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      return this.construct(var1, var2, var4);
   }

   @Override
   public Scriptable construct(Context var1, Scriptable var2, Object[] var3) {
      ClassLoader var4 = null;
      if (var3.length != 0) {
         Object var5 = var3[0];
         if (var5 instanceof Wrapper) {
            var5 = ((Wrapper)var5).unwrap();
         }

         if (var5 instanceof ClassLoader) {
            var4 = (ClassLoader)var5;
         }
      }

      if (var4 == null) {
         Context.reportRuntimeErrorById("msg.not.classloader");
         return null;
      } else {
         NativeJavaPackage var6 = new NativeJavaPackage(true, "", var4);
         ScriptRuntime.setObjectProtoAndParent(var6, var2);
         return var6;
      }
   }

   public static void init(Context var0, Scriptable var1, boolean var2) {
      ClassLoader var3 = var0.getApplicationClassLoader();
      NativeJavaTopPackage var4 = new NativeJavaTopPackage(var3);
      var4.setPrototype(getObjectPrototype(var1));
      var4.setParentScope(var1);

      for (int var5 = 0; var5 != commonPackages.length; var5++) {
         NativeJavaPackage var6 = var4;

         for (int var7 = 0; var7 != commonPackages[var5].length; var7++) {
            var6 = var6.forcePackage(commonPackages[var5][var7], var1);
         }
      }

      IdFunctionObject var10 = new IdFunctionObject(var4, FTAG, 1, "getClass", 1, var1);
      String[] var11 = ScriptRuntime.getTopPackageNames();
      NativeJavaPackage[] var12 = new NativeJavaPackage[var11.length];

      for (int var8 = 0; var8 < var11.length; var8++) {
         var12[var8] = (NativeJavaPackage)var4.get(var11[var8], var4);
      }

      ScriptableObject var13 = (ScriptableObject)var1;
      if (var2) {
         var10.sealObject();
      }

      var10.exportAsScopeProperty();
      var13.defineProperty("Packages", var4, 2);

      for (int var9 = 0; var9 < var11.length; var9++) {
         var13.defineProperty(var11[var9], var12[var9], 2);
      }
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (var1.hasTag(FTAG) && var1.methodId() == 1) {
         return this.js_getClass(var2, var3, var5);
      } else {
         throw var1.unknown();
      }
   }

   private Scriptable js_getClass(Context var1, Scriptable var2, Object[] var3) {
      if (var3.length > 0 && var3[0] instanceof Wrapper) {
         Scriptable var4 = this;
         Class var5 = ((Wrapper)var3[0]).unwrap().getClass();
         String var6 = var5.getName();
         int var7 = 0;

         while (true) {
            int var8 = var6.indexOf(46, var7);
            String var9 = var8 == -1 ? var6.substring(var7) : var6.substring(var7, var8);
            Object var10 = var4.get(var9, var4);
            if (!(var10 instanceof Scriptable)) {
               break;
            }

            var4 = (Scriptable)var10;
            if (var8 == -1) {
               return var4;
            }

            var7 = var8 + 1;
         }
      }

      throw Context.reportRuntimeErrorById("msg.not.java.obj");
   }
}
