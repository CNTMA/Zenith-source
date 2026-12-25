package org.mozilla.javascript;

public class ImporterTopLevel extends TopLevel {
   private static final long serialVersionUID = -9095380847465315412L;
   private static final Object IMPORTER_TAG = "Importer";
   private static final int Id_constructor = 1;
   private static final int Id_importClass = 2;
   private static final int Id_importPackage = 3;
   private static final int MAX_PROTOTYPE_ID = 3;
   private static final String AKEY = "importedPackages";
   private boolean topScopeFlag;

   public ImporterTopLevel() {
   }

   public ImporterTopLevel(Context var1) {
      this(var1, false);
   }

   public ImporterTopLevel(Context var1, boolean var2) {
      this.initStandardObjects(var1, var2);
   }

   @Override
   public String getClassName() {
      return this.topScopeFlag ? "global" : "JavaImporter";
   }

   public static void init(Context var0, Scriptable var1, boolean var2) {
      ImporterTopLevel var3 = new ImporterTopLevel();
      var3.exportAsJSClass(3, var1, var2);
   }

   public void initStandardObjects(Context var1, boolean var2) {
      var1.initStandardObjects(this, var2);
      this.topScopeFlag = true;
      IdFunctionObject var3 = this.exportAsJSClass(3, this, false);
      if (var2) {
         var3.sealObject();
      }

      this.delete("constructor");
   }

   @Override
   public boolean has(String var1, Scriptable var2) {
      return super.has(var1, var2) || this.getPackageProperty(var1, var2) != NOT_FOUND;
   }

   @Override
   public Object get(String var1, Scriptable var2) {
      Object var3 = super.get(var1, var2);
      return var3 != NOT_FOUND ? var3 : this.getPackageProperty(var1, var2);
   }

   private Object getPackageProperty(String var1, Scriptable var2) {
      Object var3 = NOT_FOUND;
      Scriptable var4 = var2;
      if (this.topScopeFlag) {
         var4 = ScriptableObject.getTopLevelScope(var4);
      }

      Object[] var5 = getNativeJavaPackages(var4);
      if (var5 == null) {
         return var3;
      }

      for (Object var9 : var5) {
         NativeJavaPackage var10 = (NativeJavaPackage)var9;
         Object var11 = var10.getPkgProperty(var1, var2, false);
         if (var11 != null && !(var11 instanceof NativeJavaPackage)) {
            if (var3 != NOT_FOUND) {
               throw Context.reportRuntimeErrorById("msg.ambig.import", var3.toString(), var11.toString());
            }

            var3 = var11;
         }
      }

      return var3;
   }

   private static Object[] getNativeJavaPackages(Scriptable var0) {
      synchronized (var0) {
         if (var0 instanceof ScriptableObject) {
            ScriptableObject var2 = (ScriptableObject)var0;
            ObjArray var3 = (ObjArray)var2.getAssociatedValue("importedPackages");
            if (var3 != null) {
               return var3.toArray();
            }
         }

         return null;
      }
   }

   @Deprecated
   public void importPackage(Context var1, Scriptable var2, Object[] var3, Function var4) {
      js_importPackage(this, var3);
   }

   private Object js_construct(Scriptable var1, Object[] var2) {
      ImporterTopLevel var3 = new ImporterTopLevel();

      for (int var4 = 0; var4 != var2.length; var4++) {
         Object var5 = var2[var4];
         if (var5 instanceof NativeJavaClass) {
            importClass(var3, (NativeJavaClass)var5);
         } else {
            if (!(var5 instanceof NativeJavaPackage)) {
               throw Context.reportRuntimeErrorById("msg.not.class.not.pkg", Context.toString(var5));
            }

            importPackage(var3, (NativeJavaPackage)var5);
         }
      }

      var3.setParentScope(var1);
      var3.setPrototype(this);
      return var3;
   }

   private static Object js_importClass(Scriptable var0, Object[] var1) {
      for (int var2 = 0; var2 != var1.length; var2++) {
         Object var3 = var1[var2];
         if (!(var3 instanceof NativeJavaClass)) {
            throw Context.reportRuntimeErrorById("msg.not.class", Context.toString(var3));
         }

         importClass(var0, (NativeJavaClass)var3);
      }

      return Undefined.instance;
   }

   private static Object js_importPackage(ScriptableObject var0, Object[] var1) {
      for (int var2 = 0; var2 != var1.length; var2++) {
         Object var3 = var1[var2];
         if (!(var3 instanceof NativeJavaPackage)) {
            throw Context.reportRuntimeErrorById("msg.not.pkg", Context.toString(var3));
         }

         importPackage(var0, (NativeJavaPackage)var3);
      }

      return Undefined.instance;
   }

   private static void importPackage(ScriptableObject var0, NativeJavaPackage var1) {
      if (var1 != null) {
         synchronized (var0) {
            ObjArray var3 = (ObjArray)var0.getAssociatedValue("importedPackages");
            if (var3 == null) {
               var3 = new ObjArray();
               var0.associateValue("importedPackages", var3);
            }

            for (int var4 = 0; var4 != var3.size(); var4++) {
               if (var1.equals(var3.get(var4))) {
                  return;
               }
            }

            var3.add(var1);
         }
      }
   }

   private static void importClass(Scriptable var0, NativeJavaClass var1) {
      String var2 = var1.getClassObject().getName();
      String var3 = var2.substring(var2.lastIndexOf(46) + 1);
      Object var4 = var0.get(var3, var0);
      if (var4 != NOT_FOUND && var4 != var1) {
         throw Context.reportRuntimeErrorById("msg.prop.defined", var3);
      }

      var0.put(var3, var0, var1);
   }

   @Override
   protected void initPrototypeId(int var1) {
      String var2;
      byte var3;
      switch (var1) {
         case 1:
            var3 = 0;
            var2 = "constructor";
            break;
         case 2:
            var3 = 1;
            var2 = "importClass";
            break;
         case 3:
            var3 = 1;
            var2 = "importPackage";
            break;
         default:
            throw new IllegalArgumentException(String.valueOf(var1));
      }

      this.initPrototypeMethod(IMPORTER_TAG, var1, var2, var3);
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(IMPORTER_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      switch (var6) {
         case 1:
            return this.js_construct(var3, var5);
         case 2:
            return js_importClass(this.realScope(var3, var4, var1), var5);
         case 3:
            return js_importPackage(this.realScope(var3, var4, var1), var5);
         default:
            throw new IllegalArgumentException(String.valueOf(var6));
      }
   }

   private ScriptableObject realScope(Scriptable var1, Scriptable var2, IdFunctionObject var3) {
      if (this.topScopeFlag) {
         var2 = ScriptableObject.getTopLevelScope(var1);
      }

      return ensureType(var2, ScriptableObject.class, var3);
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2;
      switch (var1) {
         case "constructor":
            var2 = 1;
            break;
         case "importClass":
            var2 = 2;
            break;
         case "importPackage":
            var2 = 3;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }
}
