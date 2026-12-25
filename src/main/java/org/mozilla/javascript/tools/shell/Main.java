package org.mozilla.javascript.tools.shell;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.reflect.InvocationTargetException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ContextAction;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.GeneratedClassLoader;
import org.mozilla.javascript.JavaScriptException;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.NativeArray;
import org.mozilla.javascript.RhinoException;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.SecurityController;
import org.mozilla.javascript.commonjs.module.ModuleScope;
import org.mozilla.javascript.commonjs.module.Require;
import org.mozilla.javascript.tools.SourceReader;
import org.mozilla.javascript.tools.ToolErrorReporter;

public class Main {
   public static ShellContextFactory shellContextFactory = new ShellContextFactory();
   public static Global global = new Global();
   protected static ToolErrorReporter errorReporter;
   protected static int exitCode = 0;
   private static final int EXITCODE_RUNTIME_ERROR = 3;
   private static final int EXITCODE_FILE_NOT_FOUND = 4;
   static boolean processStdin = true;
   static List<String> fileList = new ArrayList<>();
   static List<String> modulePath;
   static String mainModule;
   static boolean sandboxed = false;
   static boolean useRequire = false;
   static Require require;
   private static SecurityProxy securityImpl;
   private static final Main.ScriptCache scriptCache = new Main.ScriptCache(32);

   public static void main(String[] var0) {
      try {
         if (Boolean.getBoolean("rhino.use_java_policy_security")) {
            initJavaPolicySecuritySupport();
         }
      } catch (SecurityException var2) {
         var2.printStackTrace(System.err);
      }

      int var1 = exec(var0);
      if (var1 != 0) {
         System.exit(var1);
      }
   }

   public static int exec(String[] var0) {
      errorReporter = new ToolErrorReporter(false, global.getErr());
      shellContextFactory.setErrorReporter(errorReporter);
      String[] var1 = processOptions(var0);
      if (exitCode > 0) {
         return exitCode;
      }

      if (processStdin) {
         fileList.add(null);
      }

      if (!global.initialized) {
         global.init(shellContextFactory);
      }

      Main.IProxy var2 = new Main.IProxy(1);
      var2.args = var1;
      shellContextFactory.call(var2);
      return exitCode;
   }

   static void processFiles(Context var0, String[] var1) {
      Object[] var2 = new Object[var1.length];
      System.arraycopy(var1, 0, var2, 0, var1.length);
      Scriptable var3 = var0.newArray(global, var2);
      global.defineProperty("arguments", var3, 2);

      for (String var5 : fileList) {
         try {
            processSource(var0, var5);
         } catch (IOException var8) {
            Context.reportError(ToolErrorReporter.getMessage("msg.couldnt.read.source", var5, var8.getMessage()));
            exitCode = 4;
         } catch (RhinoException var9) {
            ToolErrorReporter.reportException(var0.getErrorReporter(), var9);
            exitCode = 3;
         } catch (VirtualMachineError var10) {
            var10.printStackTrace();
            String var7 = ToolErrorReporter.getMessage("msg.uncaughtJSException", var10.toString());
            Context.reportError(var7);
            exitCode = 3;
         }
      }
   }

   static void evalInlineScript(Context var0, String var1) {
      try {
         Script var2 = var0.compileString(var1, "<command>", 1, null);
         if (var2 != null) {
            var2.exec(var0, getShellScope());
         }
      } catch (RhinoException var4) {
         ToolErrorReporter.reportException(var0.getErrorReporter(), var4);
         exitCode = 3;
      } catch (VirtualMachineError var5) {
         var5.printStackTrace();
         String var3 = ToolErrorReporter.getMessage("msg.uncaughtJSException", var5.toString());
         Context.reportError(var3);
         exitCode = 3;
      }
   }

   public static Global getGlobal() {
      return global;
   }

   static Scriptable getShellScope() {
      return getScope(null);
   }

   static Scriptable getScope(String var0) {
      if (useRequire) {
         URI var1;
         if (var0 == null) {
            var1 = new File(System.getProperty("user.dir")).toURI();
         } else if (SourceReader.toUrl(var0) != null) {
            try {
               var1 = new URI(var0);
            } catch (URISyntaxException var3) {
               var1 = new File(var0).toURI();
            }
         } else {
            var1 = new File(var0).toURI();
         }

         return new ModuleScope(global, var1, null);
      } else {
         return global;
      }
   }

   public static String[] processOptions(String[] var0) {
      for (int var2 = 0; var2 != var0.length; var2++) {
         String var3 = var0[var2];
         if (!var3.startsWith("-")) {
            processStdin = false;
            fileList.add(var3);
            mainModule = var3;
            String[] var11 = new String[var0.length - var2 - 1];
            System.arraycopy(var0, var2 + 1, var11, 0, var0.length - var2 - 1);
            return var11;
         }

         int var9;
         label153: {
            String var1;
            if (var3.equals("-version")) {
               if (++var2 == var0.length) {
                  var1 = var3;
               } else {
                  label147: {
                     try {
                        var9 = Integer.parseInt(var0[var2]);
                     } catch (NumberFormatException var6) {
                        var1 = var0[var2];
                        break label147;
                     }

                     if (Context.isValidLanguageVersion(var9)) {
                        shellContextFactory.setLanguageVersion(var9);
                        continue;
                     }

                     var1 = var0[var2];
                  }
               }
            } else if (var3.equals("-opt") || var3.equals("-O")) {
               if (++var2 == var0.length) {
                  var1 = var3;
               } else {
                  label152: {
                     try {
                        var9 = Integer.parseInt(var0[var2]);
                     } catch (NumberFormatException var7) {
                        var1 = var0[var2];
                        break label152;
                     }

                     if (var9 == -2) {
                        var9 = -1;
                        break label153;
                     }

                     if (Context.isValidOptimizationLevel(var9)) {
                        break label153;
                     }

                     var1 = var0[var2];
                  }
               }
            } else if (var3.equals("-encoding")) {
               if (++var2 != var0.length) {
                  String var4 = var0[var2];
                  shellContextFactory.setCharacterEncoding(var4);
                  continue;
               }

               var1 = var3;
            } else {
               if (var3.equals("-strict")) {
                  shellContextFactory.setStrictMode(true);
                  shellContextFactory.setAllowReservedKeywords(false);
                  errorReporter.setIsReportingWarnings(true);
                  continue;
               }

               if (var3.equals("-fatal-warnings")) {
                  shellContextFactory.setWarningAsError(true);
                  continue;
               }

               if (var3.equals("-e")) {
                  processStdin = false;
                  if (++var2 != var0.length) {
                     if (!global.initialized) {
                        global.init(shellContextFactory);
                     }

                     Main.IProxy var8 = new Main.IProxy(2);
                     var8.scriptText = var0[var2];
                     shellContextFactory.call(var8);
                     continue;
                  }

                  var1 = var3;
               } else {
                  if (var3.equals("-require")) {
                     useRequire = true;
                     continue;
                  }

                  if (var3.equals("-sandbox")) {
                     sandboxed = true;
                     useRequire = true;
                     continue;
                  }

                  if (var3.equals("-modules")) {
                     if (++var2 != var0.length) {
                        if (modulePath == null) {
                           modulePath = new ArrayList<>();
                        }

                        modulePath.add(var0[var2]);
                        useRequire = true;
                        continue;
                     }

                     var1 = var3;
                  } else {
                     if (var3.equals("-w")) {
                        errorReporter.setIsReportingWarnings(true);
                        continue;
                     }

                     if (var3.equals("-f")) {
                        processStdin = false;
                        if (++var2 != var0.length) {
                           if (var0[var2].equals("-")) {
                              fileList.add(null);
                           } else {
                              fileList.add(var0[var2]);
                              mainModule = var0[var2];
                           }
                           continue;
                        }

                        var1 = var3;
                     } else {
                        if (var3.equals("-sealedlib")) {
                           global.setSealedStdLib(true);
                           continue;
                        }

                        if (var3.equals("-debug")) {
                           shellContextFactory.setGeneratingDebug(true);
                           continue;
                        }

                        if (var3.equals("-?") || var3.equals("-help")) {
                           global.getOut().println(ToolErrorReporter.getMessage("msg.shell.usage", Main.class.getName()));
                           exitCode = 1;
                           return null;
                        }

                        var1 = var3;
                     }
                  }
               }
            }

            global.getOut().println(ToolErrorReporter.getMessage("msg.shell.invalid", var1));
            global.getOut().println(ToolErrorReporter.getMessage("msg.shell.usage", Main.class.getName()));
            exitCode = 1;
            return null;
         }

         shellContextFactory.setOptimizationLevel(var9);
      }

      return new String[0];
   }

   private static void initJavaPolicySecuritySupport() {
      try {
         Class var1 = Class.forName("org.mozilla.javascript.tools.shell.JavaPolicySecurity");
         securityImpl = (SecurityProxy)var1.getDeclaredConstructor().newInstance();
         SecurityController.initGlobal(securityImpl);
      } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | LinkageError | NoSuchMethodException | InvocationTargetException var2) {
         throw new IllegalStateException("Can not load security support: " + var2, var2);
      }
   }

   public static void processSource(Context var0, String var1) throws IOException {
      if (var1 == null || var1.equals("-")) {
         Scriptable var2 = getShellScope();
         String var4 = shellContextFactory.getCharacterEncoding();
         Charset var3;
         if (var4 != null) {
            var3 = Charset.forName(var4);
         } else {
            var3 = Charset.defaultCharset();
         }

         ShellConsole var5 = global.getConsole(var3);
         if (var1 == null) {
            var5.println(var0.getImplementationVersion());
         }

         int var6 = 1;
         boolean var7 = false;

         while (!var7) {
            String[] var8 = global.getPrompts(var0);
            String var9 = null;
            if (var1 == null) {
               var9 = var8[0];
            }

            var5.flush();
            StringBuilder var10 = new StringBuilder();

            while (true) {
               String var11;
               try {
                  var11 = var5.readLine(var9);
               } catch (IOException var16) {
                  var5.println(var16.toString());
                  break;
               }

               if (var11 == null) {
                  var7 = true;
                  break;
               }

               var10.append(var11).append('\n');
               var6++;
               if (var0.stringIsCompilableUnit(var10.toString())) {
                  break;
               }

               var9 = var8[1];
            }

            try {
               String var19 = var10.toString();
               Script var20 = var0.compileString(var19, "<stdin>", var6, null);
               if (var20 != null) {
                  Object var13 = var20.exec(var0, var2);
                  if (var13 != Context.getUndefinedValue() && (!(var13 instanceof Function) || !var19.trim().startsWith("function"))) {
                     try {
                        var5.println(Context.toString(var13));
                     } catch (RhinoException var15) {
                        ToolErrorReporter.reportException(var0.getErrorReporter(), var15);
                     }
                  }

                  NativeArray var14 = global.history;
                  var14.put((int)var14.getLength(), var14, var10);
               }

               printPromiseWarnings(var0);
            } catch (RhinoException var17) {
               ToolErrorReporter.reportException(var0.getErrorReporter(), var17);
               exitCode = 3;
            } catch (VirtualMachineError var18) {
               var18.printStackTrace();
               String var12 = ToolErrorReporter.getMessage("msg.uncaughtJSException", var18.toString());
               Context.reportError(var12);
               exitCode = 3;
            }
         }

         var5.println();
         var5.flush();
      } else if (useRequire && var1.equals(mainModule)) {
         require.requireMain(var0, var1);
      } else {
         processFile(var0, getScope(var1), var1);
      }
   }

   public static void processFileNoThrow(Context var0, Scriptable var1, String var2) {
      try {
         processFile(var0, var1, var2);
      } catch (IOException var5) {
         Context.reportError(ToolErrorReporter.getMessage("msg.couldnt.read.source", var2, var5.getMessage()));
         exitCode = 4;
      } catch (RhinoException var6) {
         ToolErrorReporter.reportException(var0.getErrorReporter(), var6);
         exitCode = 3;
      } catch (VirtualMachineError var7) {
         var7.printStackTrace();
         String var4 = ToolErrorReporter.getMessage("msg.uncaughtJSException", var7.toString());
         Context.reportError(var4);
         exitCode = 3;
      }
   }

   public static void processFile(Context var0, Scriptable var1, String var2) throws IOException {
      if (securityImpl == null) {
         processFileSecure(var0, var1, var2, null);
      } else {
         securityImpl.callProcessFileSecure(var0, var1, var2);
      }
   }

   static void processFileSecure(Context var0, Scriptable var1, String var2, Object var3) throws IOException {
      boolean var4 = var2.endsWith(".class");
      Object var5 = readFileOrUrl(var2, !var4);
      byte[] var6 = getDigest(var5);
      String var7 = var2 + "_" + var0.getOptimizationLevel();
      Main.ScriptReference var8 = scriptCache.get(var7, var6);
      Script var9 = var8 != null ? var8.get() : null;
      if (var9 == null) {
         if (var4) {
            var9 = loadCompiledScript(var0, var2, (byte[])var5, var3);
         } else {
            String var10 = (String)var5;
            if (var10.length() > 0 && var10.charAt(0) == '#') {
               for (int var11 = 1; var11 != var10.length(); var11++) {
                  char var12 = var10.charAt(var11);
                  if (var12 == '\n' || var12 == '\r') {
                     var10 = var10.substring(var11);
                     break;
                  }
               }
            }

            var9 = var0.compileString(var10, var2, 1, var3);
         }

         scriptCache.put(var7, var6, var9);
      }

      if (var9 != null) {
         var9.exec(var0, var1);
      }
   }

   private static byte[] getDigest(Object var0) {
      byte[] var2 = null;
      if (var0 != null) {
         byte[] var1;
         if (var0 instanceof String) {
            var1 = ((String)var0).getBytes(StandardCharsets.UTF_8);
         } else {
            var1 = (byte[])var0;
         }

         try {
            MessageDigest var3 = MessageDigest.getInstance("MD5");
            var2 = var3.digest(var1);
         } catch (NoSuchAlgorithmException var4) {
            throw new RuntimeException(var4);
         }
      }

      return var2;
   }

   private static Script loadCompiledScript(Context var0, String var1, byte[] var2, Object var3) throws FileNotFoundException {
      if (var2 == null) {
         throw new FileNotFoundException(var1);
      }

      int var4 = var1.lastIndexOf(47);
      if (var4 < 0) {
         var4 = 0;
      } else {
         var4++;
      }

      int var5 = var1.lastIndexOf(46);
      if (var5 < var4) {
         var5 = var1.length();
      }

      String var6 = var1.substring(var4, var5);

      try {
         GeneratedClassLoader var7 = SecurityController.createLoader(var0.getApplicationClassLoader(), var3);
         Class var8 = var7.defineClass(var6, var2);
         var7.linkClass(var8);
         if (!Script.class.isAssignableFrom(var8)) {
            throw Context.reportRuntimeError("msg.must.implement.Script");
         } else {
            return (Script)var8.getDeclaredConstructor().newInstance();
         }
      } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException var9) {
         Context.reportError(var9.toString());
         throw new RuntimeException(var9);
      }
   }

   private static void printPromiseWarnings(Context var0) {
      List var1 = var0.getUnhandledPromiseTracker().enumerate();
      if (!var1.isEmpty()) {
         Object var2 = var1.get(0);
         String var3 = "Unhandled rejected promise: " + Context.toString(var2);
         if (var2 instanceof Scriptable) {
            Object var4 = ScriptableObject.getProperty((Scriptable)var2, "stack");
            if (var4 != null && var4 != Scriptable.NOT_FOUND) {
               var3 = var3 + '\n' + Context.toString(var4);
            }
         }

         System.out.println(var3);
         if (var1.size() > 1) {
            System.out.println("  and " + (var1.size() - 1) + " other unhandled rejected promises");
         }
      }
   }

   public static InputStream getIn() {
      return getGlobal().getIn();
   }

   public static void setIn(InputStream var0) {
      getGlobal().setIn(var0);
   }

   public static PrintStream getOut() {
      return getGlobal().getOut();
   }

   public static void setOut(PrintStream var0) {
      getGlobal().setOut(var0);
   }

   public static PrintStream getErr() {
      return getGlobal().getErr();
   }

   public static void setErr(PrintStream var0) {
      getGlobal().setErr(var0);
   }

   private static Object readFileOrUrl(String var0, boolean var1) throws IOException {
      return SourceReader.readFileOrUrl(var0, var1, shellContextFactory.getCharacterEncoding());
   }

   static {
      global.initQuitAction(new Main.IProxy(3));
   }

   private static class IProxy implements ContextAction<Object>, QuitAction {
      private static final int PROCESS_FILES = 1;
      private static final int EVAL_INLINE_SCRIPT = 2;
      private static final int SYSTEM_EXIT = 3;
      private int type;
      String[] args;
      String scriptText;
      private final Timers timers = new Timers();

      IProxy(int var1) {
         this.type = var1;
      }

      @Override
      public Object run(Context var1) {
         var1.setTrackUnhandledPromiseRejections(true);
         this.timers.install(Main.global);
         if (Main.useRequire) {
            Main.require = Main.global.installRequire(var1, Main.modulePath, Main.sandboxed);
         }

         if (this.type == 1) {
            Main.processFiles(var1, this.args);
            Main.printPromiseWarnings(var1);
         } else {
            if (this.type != 2) {
               throw Kit.codeBug();
            }

            Main.evalInlineScript(var1, this.scriptText);
         }

         try {
            this.timers.runAllTimers(var1, Main.global);
         } catch (JavaScriptException var3) {
            ToolErrorReporter.reportException(var1.getErrorReporter(), var3);
            Main.exitCode = 3;
         } catch (InterruptedException var4) {
         }

         return null;
      }

      @Override
      public void quit(Context var1, int var2) {
         if (this.type == 3) {
            System.exit(var2);
         } else {
            throw Kit.codeBug();
         }
      }
   }

   static class ScriptCache extends LinkedHashMap<String, Main.ScriptReference> {
      private static final long serialVersionUID = -6866856136258508615L;
      ReferenceQueue<Script> queue;
      int capacity;

      ScriptCache(int var1) {
         super(var1 + 1, 2.0F, true);
         this.capacity = var1;
         this.queue = new ReferenceQueue<>();
      }

      @Override
      protected boolean removeEldestEntry(Entry<String, Main.ScriptReference> var1) {
         return this.size() > this.capacity;
      }

      Main.ScriptReference get(String var1, byte[] var2) {
         Main.ScriptReference var3;
         while ((var3 = (Main.ScriptReference)this.queue.poll()) != null) {
            this.remove(var3.path);
         }

         var3 = this.get(var1);
         if (var3 != null && !Arrays.equals(var2, var3.digest)) {
            this.remove(var3.path);
            var3 = null;
         }

         return var3;
      }

      void put(String var1, byte[] var2, Script var3) {
         this.put(var1, new Main.ScriptReference(var1, var2, var3, this.queue));
      }
   }

   static class ScriptReference extends SoftReference<Script> {
      String path;
      byte[] digest;

      ScriptReference(String var1, byte[] var2, Script var3, ReferenceQueue<Script> var4) {
         super(var3, var4);
         this.path = var1;
         this.digest = var2;
      }
   }
}
