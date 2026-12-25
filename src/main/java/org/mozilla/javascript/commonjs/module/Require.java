package org.mozilla.javascript.commonjs.module;

import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.mozilla.javascript.BaseFunction;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;

public class Require extends BaseFunction {
   private static final long serialVersionUID = 1L;
   private final ModuleScriptProvider moduleScriptProvider;
   private final Scriptable nativeScope;
   private final Scriptable paths;
   private final boolean sandboxed;
   private final Script preExec;
   private final Script postExec;
   private String mainModuleId = null;
   private Scriptable mainExports;
   private final Map<String, Scriptable> exportedModuleInterfaces = new ConcurrentHashMap<>();
   private final Object loadLock = new Object();
   private static final ThreadLocal<Map<String, Scriptable>> loadingModuleInterfaces = new ThreadLocal<>();

   public Require(Context var1, Scriptable var2, ModuleScriptProvider var3, Script var4, Script var5, boolean var6) {
      this.moduleScriptProvider = var3;
      this.nativeScope = var2;
      this.sandboxed = var6;
      this.preExec = var4;
      this.postExec = var5;
      this.setPrototype(ScriptableObject.getFunctionPrototype(var2));
      if (!var6) {
         this.paths = var1.newArray(var2, 0);
         defineReadOnlyProperty(this, "paths", this.paths);
      } else {
         this.paths = null;
      }
   }

   public Scriptable requireMain(Context var1, String var2) {
      if (this.mainModuleId != null) {
         if (!this.mainModuleId.equals(var2)) {
            throw new IllegalStateException("Main module already set to " + this.mainModuleId);
         } else {
            return this.mainExports;
         }
      } else {
         ModuleScript var3;
         try {
            var3 = this.moduleScriptProvider.getModuleScript(var1, var2, null, null, this.paths);
         } catch (RuntimeException var7) {
            throw var7;
         } catch (Exception var8) {
            throw new RuntimeException(var8);
         }

         if (var3 != null) {
            this.mainExports = this.getExportedModuleInterface(var1, var2, null, null, true);
         } else if (!this.sandboxed) {
            URI var4 = null;

            try {
               var4 = new URI(var2);
            } catch (URISyntaxException var6) {
            }

            if (var4 == null || !var4.isAbsolute()) {
               File var5 = new File(var2);
               if (!var5.isFile()) {
                  throw ScriptRuntime.throwError(var1, this.nativeScope, "Module \"" + var2 + "\" not found.");
               }

               var4 = var5.toURI();
            }

            this.mainExports = this.getExportedModuleInterface(var1, var4.toString(), var4, null, true);
         }

         this.mainModuleId = var2;
         return this.mainExports;
      }
   }

   public void install(Scriptable var1) {
      ScriptableObject.putProperty(var1, "require", this);
   }

   @Override
   public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      if (var4 != null && var4.length >= 1) {
         String var5 = (String)Context.jsToJava(var4[0], String.class);
         URI var6 = null;
         URI var7 = null;
         if (var5.startsWith("./") || var5.startsWith("../")) {
            if (!(var3 instanceof ModuleScope)) {
               throw ScriptRuntime.throwError(var1, var2, "Can't resolve relative module ID \"" + var5 + "\" when require() is used outside of a module");
            }

            ModuleScope var8 = (ModuleScope)var3;
            var7 = var8.getBase();
            URI var9 = var8.getUri();
            var6 = var9.resolve(var5);
            if (var7 == null) {
               var5 = var6.toString();
            } else {
               var5 = var7.relativize(var9).resolve(var5).toString();
               if (var5.charAt(0) == '.') {
                  if (this.sandboxed) {
                     throw ScriptRuntime.throwError(var1, var2, "Module \"" + var5 + "\" is not contained in sandbox.");
                  }

                  var5 = var6.toString();
               }
            }
         }

         return this.getExportedModuleInterface(var1, var5, var6, var7, false);
      } else {
         throw ScriptRuntime.throwError(var1, var2, "require() needs one argument");
      }
   }

   @Override
   public Scriptable construct(Context var1, Scriptable var2, Object[] var3) {
      throw ScriptRuntime.throwError(var1, var2, "require() can not be invoked as a constructor");
   }

   private Scriptable getExportedModuleInterface(Context var1, String var2, URI var3, URI var4, boolean var5) {
      Scriptable var6 = this.exportedModuleInterfaces.get(var2);
      if (var6 != null) {
         if (var5) {
            throw new IllegalStateException("Attempt to set main module after it was loaded");
         } else {
            return var6;
         }
      } else {
         Map var7 = loadingModuleInterfaces.get();
         if (var7 != null) {
            var6 = (Scriptable)var7.get(var2);
            if (var6 != null) {
               return var6;
            }
         }

         synchronized (this.loadLock) {
            var6 = this.exportedModuleInterfaces.get(var2);
            if (var6 != null) {
               return var6;
            }

            ModuleScript var9 = this.getModule(var1, var2, var3, var4);
            if (this.sandboxed && !var9.isSandboxed()) {
               throw ScriptRuntime.throwError(var1, this.nativeScope, "Module \"" + var2 + "\" is not contained in sandbox.");
            }

            var6 = var1.newObject(this.nativeScope);
            boolean var10 = var7 == null;
            if (var10) {
               var7 = new HashMap();
               loadingModuleInterfaces.set(var7);
            }

            var7.put(var2, var6);

            try {
               Scriptable var11 = this.executeModuleScript(var1, var2, var6, var9, var5);
               if (var6 != var11) {
                  var7.put(var2, var11);
                  var6 = var11;
               }
            } catch (RuntimeException var17) {
               var7.remove(var2);
               throw var17;
            } finally {
               if (var10) {
                  this.exportedModuleInterfaces.putAll(var7);
                  loadingModuleInterfaces.set(null);
               }
            }

            return var6;
         }
      }
   }

   private Scriptable executeModuleScript(Context var1, String var2, Scriptable var3, ModuleScript var4, boolean var5) {
      ScriptableObject var6 = (ScriptableObject)var1.newObject(this.nativeScope);
      URI var7 = var4.getUri();
      URI var8 = var4.getBase();
      defineReadOnlyProperty(var6, "id", var2);
      if (!this.sandboxed) {
         defineReadOnlyProperty(var6, "uri", var7.toString());
      }

      ModuleScope var9 = new ModuleScope(this.nativeScope, var7, var8);
      var9.put("exports", var9, var3);
      var9.put("module", var9, var6);
      var6.put("exports", var6, var3);
      this.install(var9);
      if (var5) {
         defineReadOnlyProperty(this, "main", var6);
      }

      executeOptionalScript(this.preExec, var1, var9);
      var4.getScript().exec(var1, var9);
      executeOptionalScript(this.postExec, var1, var9);
      return ScriptRuntime.toObject(var1, this.nativeScope, ScriptableObject.getProperty(var6, "exports"));
   }

   private static void executeOptionalScript(Script var0, Context var1, Scriptable var2) {
      if (var0 != null) {
         var0.exec(var1, var2);
      }
   }

   private static void defineReadOnlyProperty(ScriptableObject var0, String var1, Object var2) {
      ScriptableObject.putProperty(var0, var1, var2);
      var0.setAttributes(var1, 5);
   }

   private ModuleScript getModule(Context var1, String var2, URI var3, URI var4) {
      try {
         ModuleScript var5 = this.moduleScriptProvider.getModuleScript(var1, var2, var3, var4, this.paths);
         if (var5 == null) {
            throw ScriptRuntime.throwError(var1, this.nativeScope, "Module \"" + var2 + "\" not found.");
         } else {
            return var5;
         }
      } catch (RuntimeException var6) {
         throw var6;
      } catch (Exception var7) {
         throw Context.throwAsScriptRuntimeEx(var7);
      }
   }

   @Override
   public String getFunctionName() {
      return "require";
   }

   @Override
   public int getArity() {
      return 1;
   }

   @Override
   public int getLength() {
      return 1;
   }
}
