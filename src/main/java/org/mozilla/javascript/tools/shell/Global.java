package org.mozilla.javascript.tools.shell;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.Reader;
import java.lang.reflect.InvocationTargetException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ContextFactory;
import org.mozilla.javascript.ErrorReporter;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.ImporterTopLevel;
import org.mozilla.javascript.NativeArray;
import org.mozilla.javascript.NativeConsole;
import org.mozilla.javascript.RhinoException;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Synchronizer;
import org.mozilla.javascript.Undefined;
import org.mozilla.javascript.Wrapper;
import org.mozilla.javascript.commonjs.module.Require;
import org.mozilla.javascript.commonjs.module.RequireBuilder;
import org.mozilla.javascript.commonjs.module.provider.SoftCachingModuleScriptProvider;
import org.mozilla.javascript.commonjs.module.provider.UrlModuleSourceProvider;
import org.mozilla.javascript.serialize.ScriptableInputStream;
import org.mozilla.javascript.serialize.ScriptableOutputStream;
import org.mozilla.javascript.tools.ToolErrorReporter;

public class Global extends ImporterTopLevel {
   static final long serialVersionUID = 4029130780977538005L;
   NativeArray history;
   boolean attemptedJLineLoad;
   private ShellConsole console;
   private InputStream inStream;
   private PrintStream outStream;
   private PrintStream errStream;
   private boolean sealedStdLib = false;
   boolean initialized;
   private QuitAction quitAction;
   private String[] prompts = new String[]{"js> ", "  > "};
   private HashMap<String, String> doctestCanonicalizations;

   public Global() {
   }

   public Global(Context var1) {
      this.init(var1);
   }

   public boolean isInitialized() {
      return this.initialized;
   }

   public void initQuitAction(QuitAction var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("quitAction is null");
      }

      if (this.quitAction != null) {
         throw new IllegalArgumentException("The method is once-call.");
      }

      this.quitAction = var1;
   }

   public void init(ContextFactory var1) {
      var1.call(var1x -> {
         this.init(var1x);
         return null;
      });
   }

   public void init(Context var1) {
      this.initStandardObjects(var1, this.sealedStdLib);
      NativeConsole.init(this, this.sealedStdLib, new ShellConsolePrinter());
      String[] var2 = new String[]{
         "defineClass",
         "deserialize",
         "doctest",
         "gc",
         "help",
         "load",
         "loadClass",
         "print",
         "quit",
         "readline",
         "readFile",
         "readUrl",
         "runCommand",
         "seal",
         "serialize",
         "spawn",
         "sync",
         "toint32",
         "version",
         "write"
      };
      this.defineFunctionProperties(var2, Global.class, 2);
      Environment.defineClass(this);
      Environment var3 = new Environment(this);
      this.defineProperty("environment", var3, 2);
      this.history = (NativeArray)var1.newArray(this, 0);
      this.defineProperty("history", this.history, 2);
      this.initialized = true;
   }

   public Require installRequire(Context var1, List<String> var2, boolean var3) {
      RequireBuilder var4 = new RequireBuilder();
      var4.setSandboxed(var3);
      ArrayList var5 = new ArrayList();
      if (var2 != null) {
         for (String var7 : var2) {
            try {
               URI var8 = new URI(var7);
               if (!var8.isAbsolute()) {
                  var8 = new File(var7).toURI().resolve("");
               }

               if (!var8.toString().endsWith("/")) {
                  var8 = new URI(var8 + "/");
               }

               var5.add(var8);
            } catch (URISyntaxException var9) {
               throw new RuntimeException(var9);
            }
         }
      }

      var4.setModuleScriptProvider(new SoftCachingModuleScriptProvider(new UrlModuleSourceProvider(var5, null)));
      Require var10 = var4.createRequire(var1, this);
      var10.install(this);
      return var10;
   }

   public static void help(Context var0, Scriptable var1, Object[] var2, Function var3) {
      PrintStream var4 = getInstance(var3).getOut();
      var4.println(ToolErrorReporter.getMessage("msg.help"));
   }

   public static void gc(Context var0, Scriptable var1, Object[] var2, Function var3) {
      System.gc();
   }

   public static Object print(Context var0, Scriptable var1, Object[] var2, Function var3) {
      return doPrint(var2, var3, true);
   }

   public static Object write(Context var0, Scriptable var1, Object[] var2, Function var3) {
      return doPrint(var2, var3, false);
   }

   private static Object doPrint(Object[] var0, Function var1, boolean var2) {
      PrintStream var3 = getInstance(var1).getOut();

      for (int var4 = 0; var4 < var0.length; var4++) {
         if (var4 > 0) {
            var3.print(" ");
         }

         String var5 = Context.toString(var0[var4]);
         var3.print(var5);
      }

      if (var2) {
         var3.println();
      }

      return Context.getUndefinedValue();
   }

   public static void quit(Context var0, Scriptable var1, Object[] var2, Function var3) {
      Global var4 = getInstance(var3);
      if (var4.quitAction != null) {
         int var5 = var2.length == 0 ? 0 : ScriptRuntime.toInt32(var2[0]);
         var4.quitAction.quit(var0, var5);
      }
   }

   public static double version(Context var0, Scriptable var1, Object[] var2, Function var3) {
      if (var2.length > 0) {
         double var4 = Context.toNumber(var2[0]);
         var0.setLanguageVersion((int)var4);
      }

      return var0.getLanguageVersion();
   }

   public static void load(Context var0, Scriptable var1, Object[] var2, Function var3) {
      for (Object var7 : var2) {
         String var8 = Context.toString(var7);

         try {
            Main.processFile(var0, var1, var8);
         } catch (IOException var11) {
            String var13 = ToolErrorReporter.getMessage("msg.couldnt.read.source", var8, var11.getMessage());
            throw Context.reportRuntimeError(var13);
         } catch (VirtualMachineError var12) {
            var12.printStackTrace();
            String var10 = ToolErrorReporter.getMessage("msg.uncaughtJSException", var12.toString());
            throw Context.reportRuntimeError(var10);
         }
      }
   }

   public static void defineClass(Context var0, Scriptable var1, Object[] var2, Function var3) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      Class var4 = getClass(var2);
      if (!Scriptable.class.isAssignableFrom(var4)) {
         throw reportRuntimeError("msg.must.implement.Scriptable");
      }

      ScriptableObject.defineClass(var1, var4);
   }

   public static void loadClass(Context var0, Scriptable var1, Object[] var2, Function var3) throws IllegalAccessException, InstantiationException, NoSuchMethodException, InvocationTargetException {
      Class var4 = getClass(var2);
      if (!Script.class.isAssignableFrom(var4)) {
         throw reportRuntimeError("msg.must.implement.Script");
      }

      Script var5 = (Script)var4.getDeclaredConstructor().newInstance();
      var5.exec(var0, var1);
   }

   private static Class<?> getClass(Object[] var0) {
      if (var0.length == 0) {
         throw reportRuntimeError("msg.expected.string.arg");
      }

      Object var1 = var0[0];
      if (var1 instanceof Wrapper) {
         Object var2 = ((Wrapper)var1).unwrap();
         if (var2 instanceof Class) {
            return (Class<?>)var2;
         }
      }

      String var5 = Context.toString(var0[0]);

      try {
         return Class.forName(var5);
      } catch (ClassNotFoundException var4) {
         throw reportRuntimeError("msg.class.not.found", var5);
      }
   }

   public static void serialize(Context var0, Scriptable var1, Object[] var2, Function var3) throws IOException {
      if (var2.length < 2) {
         throw Context.reportRuntimeError("Expected an object to serialize and a filename to write the serialization to");
      }

      Object var4 = var2[0];
      String var5 = Context.toString(var2[1]);
      FileOutputStream var6 = new FileOutputStream(var5);
      Scriptable var7 = ScriptableObject.getTopLevelScope(var1);

      try (ScriptableOutputStream var8 = new ScriptableOutputStream(var6, var7)) {
         var8.writeObject(var4);
      }
   }

   public static Object deserialize(Context var0, Scriptable var1, Object[] var2, Function var3) throws IOException, ClassNotFoundException {
      if (var2.length < 1) {
         throw Context.reportRuntimeError("Expected a filename to read the serialization from");
      }

      String var4 = Context.toString(var2[0]);

      try (FileInputStream var5 = new FileInputStream(var4)) {
         Scriptable var7 = ScriptableObject.getTopLevelScope(var1);

         try (ScriptableInputStream var8 = new ScriptableInputStream(var5, var7)) {
            Object var10 = var8.readObject();
            return Context.toObject(var10, var7);
         }
      }
   }

   public String[] getPrompts(Context var1) {
      if (ScriptableObject.hasProperty(this, "prompts")) {
         Object var2 = ScriptableObject.getProperty(this, "prompts");
         if (var2 instanceof Scriptable) {
            Scriptable var3 = (Scriptable)var2;
            if (ScriptableObject.hasProperty(var3, 0) && ScriptableObject.hasProperty(var3, 1)) {
               Object var4 = ScriptableObject.getProperty(var3, 0);
               if (var4 instanceof Function) {
                  var4 = ((Function)var4).call(var1, this, var3, new Object[0]);
               }

               this.prompts[0] = Context.toString(var4);
               Object var5 = ScriptableObject.getProperty(var3, 1);
               if (var5 instanceof Function) {
                  var5 = ((Function)var5).call(var1, this, var3, new Object[0]);
               }

               this.prompts[1] = Context.toString(var5);
            }
         }
      }

      return this.prompts;
   }

   public static Object doctest(Context var0, Scriptable var1, Object[] var2, Function var3) {
      if (var2.length == 0) {
         return Boolean.FALSE;
      }

      String var4 = Context.toString(var2[0]);
      Global var5 = getInstance(var3);
      return var5.runDoctest(var0, var5, var4, null, 0);
   }

   public int runDoctest(Context var1, Scriptable var2, String var3, String var4, int var5) {
      this.doctestCanonicalizations = new HashMap<>();
      String[] var6 = var3.split("\r\n?|\n");
      String var7 = this.prompts[0].trim();
      String var8 = this.prompts[1].trim();
      int var9 = 0;
      int var10 = 0;

      while (var10 < var6.length && !var6[var10].trim().startsWith(var7)) {
         var10++;
      }

      while (var10 < var6.length) {
         StringBuilder var11 = new StringBuilder(var6[var10].trim().substring(var7.length()));
         var11.append('\n');
         var10++;

         while (var10 < var6.length && var6[var10].trim().startsWith(var8)) {
            var11.append(var6[var10].trim().substring(var8.length()));
            var11.append('\n');
            var10++;
         }

         StringBuilder var12 = new StringBuilder();

         while (var10 < var6.length && !var6[var10].trim().startsWith(var7)) {
            var12.append(var6[var10]).append('\n');
            var10++;
         }

         PrintStream var13 = this.getOut();
         PrintStream var14 = this.getErr();
         ByteArrayOutputStream var15 = new ByteArrayOutputStream();
         ByteArrayOutputStream var16 = new ByteArrayOutputStream();
         this.setOut(new PrintStream(var15));
         this.setErr(new PrintStream(var16));
         String var17 = "";
         ErrorReporter var18 = var1.getErrorReporter();
         var1.setErrorReporter(new ToolErrorReporter(false, this.getErr()));

         try {
            var9++;
            String var19 = var11.toString();
            Object var20 = var1.evaluateString(var2, var19, "doctest input", 1, null);
            if (var20 != Context.getUndefinedValue() && (!(var20 instanceof Function) || !var19.trim().startsWith("function"))) {
               var17 = Context.toString(var20);
            }
         } catch (RhinoException var24) {
            ToolErrorReporter.reportException(var1.getErrorReporter(), var24);
         } finally {
            this.setOut(var13);
            this.setErr(var14);
            var1.setErrorReporter(var18);
            var17 = var17 + var16.toString() + var15.toString();
         }

         if (!this.doctestOutputMatches(var12.toString(), var17)) {
            String var27 = "doctest failure running:\n" + var11 + "expected: " + var12 + "actual: " + var17 + "\n";
            if (var4 != null) {
               throw Context.reportRuntimeError(var27, var4, var5 + var10 - 1, null, 0);
            }

            throw Context.reportRuntimeError(var27);
         }
      }

      return var9;
   }

   private boolean doctestOutputMatches(String var1, String var2) {
      var1 = var1.trim();
      var2 = var2.trim().replace("\r\n", "\n");
      if (var1.equals(var2)) {
         return true;
      }

      for (Entry var4 : this.doctestCanonicalizations.entrySet()) {
         var1 = var1.replace((CharSequence)var4.getKey(), (CharSequence)var4.getValue());
      }

      if (var1.equals(var2)) {
         return true;
      }

      Pattern var12 = Pattern.compile("@[0-9a-fA-F]+");
      Matcher var13 = var12.matcher(var1);
      Matcher var5 = var12.matcher(var2);

      while (var13.find()) {
         if (!var5.find()) {
            return false;
         }

         if (var5.start() != var13.start()) {
            return false;
         }

         int var6 = var13.start();
         if (!var1.substring(0, var6).equals(var2.substring(0, var6))) {
            return false;
         }

         String var7 = var13.group();
         String var8 = var5.group();
         String var9 = this.doctestCanonicalizations.get(var7);
         if (var9 == null) {
            this.doctestCanonicalizations.put(var7, var8);
            var1 = var1.replace(var7, var8);
         } else if (!var8.equals(var9)) {
            return false;
         }

         if (var1.equals(var2)) {
            return true;
         }
      }

      return false;
   }

   public static Object spawn(Context var0, Scriptable var1, Object[] var2, Function var3) {
      Scriptable var4 = var3.getParentScope();
      Runner var5;
      if (var2.length != 0 && var2[0] instanceof Function) {
         Object[] var6 = null;
         if (var2.length > 1 && var2[1] instanceof Scriptable) {
            var6 = var0.getElements((Scriptable)var2[1]);
         }

         if (var6 == null) {
            var6 = ScriptRuntime.emptyArgs;
         }

         var5 = new Runner(var4, (Function)var2[0], var6);
      } else {
         if (var2.length == 0 || !(var2[0] instanceof Script)) {
            throw reportRuntimeError("msg.spawn.args");
         }

         var5 = new Runner(var4, (Script)var2[0]);
      }

      var5.factory = var0.getFactory();
      Thread var7 = new Thread(var5);
      var7.start();
      return var7;
   }

   public static Object sync(Context var0, Scriptable var1, Object[] var2, Function var3) {
      if (var2.length >= 1 && var2.length <= 2 && var2[0] instanceof Function) {
         Object var4 = null;
         if (var2.length == 2 && var2[1] != Undefined.instance) {
            var4 = var2[1];
         }

         return new Synchronizer((Function)var2[0], var4);
      } else {
         throw reportRuntimeError("msg.sync.args");
      }
   }

   public static Object runCommand(Context var0, Scriptable var1, Object[] var2, Function var3) throws IOException {
      int var4 = var2.length;
      if (var4 != 0 && (var4 != 1 || !(var2[0] instanceof Scriptable))) {
         File var5 = null;
         InputStream var6 = null;
         OutputStream var7 = null;
         OutputStream var8 = null;
         ByteArrayOutputStream var9 = null;
         ByteArrayOutputStream var10 = null;
         Object var11 = null;
         Object var12 = null;
         String[] var13 = null;
         Scriptable var14 = null;
         Object[] var15 = null;
         if (var2[var4 - 1] instanceof Scriptable) {
            var14 = (Scriptable)var2[var4 - 1];
            var4--;
            Object var16 = ScriptableObject.getProperty(var14, "env");
            if (var16 != Scriptable.NOT_FOUND) {
               if (var16 == null) {
                  var13 = new String[0];
               } else {
                  if (!(var16 instanceof Scriptable)) {
                     throw reportRuntimeError("msg.runCommand.bad.env");
                  }

                  Scriptable var17 = (Scriptable)var16;
                  Object[] var18 = ScriptableObject.getPropertyIds(var17);
                  var13 = new String[var18.length];

                  for (int var19 = 0; var19 != var18.length; var19++) {
                     Object var20 = var18[var19];
                     Object var21;
                     String var22;
                     if (var20 instanceof String) {
                        var22 = (String)var20;
                        var21 = ScriptableObject.getProperty(var17, var22);
                     } else {
                        int var23 = ((Number)var20).intValue();
                        var22 = Integer.toString(var23);
                        var21 = ScriptableObject.getProperty(var17, var23);
                     }

                     if (var21 == ScriptableObject.NOT_FOUND) {
                        var21 = Undefined.instance;
                     }

                     var13[var19] = var22 + '=' + ScriptRuntime.toString(var21);
                  }
               }
            }

            Object var25 = ScriptableObject.getProperty(var14, "dir");
            if (var25 != Scriptable.NOT_FOUND) {
               var5 = new File(ScriptRuntime.toString(var25));
            }

            Object var27 = ScriptableObject.getProperty(var14, "input");
            if (var27 != Scriptable.NOT_FOUND) {
               var6 = toInputStream(var27);
            }

            var11 = ScriptableObject.getProperty(var14, "output");
            if (var11 != Scriptable.NOT_FOUND) {
               var7 = toOutputStream(var11);
               if (var7 == null) {
                  var9 = new ByteArrayOutputStream();
                  var7 = var9;
               }
            }

            var12 = ScriptableObject.getProperty(var14, "err");
            if (var12 != Scriptable.NOT_FOUND) {
               var8 = toOutputStream(var12);
               if (var8 == null) {
                  var10 = new ByteArrayOutputStream();
                  var8 = var10;
               }
            }

            Object var31 = ScriptableObject.getProperty(var14, "args");
            if (var31 != Scriptable.NOT_FOUND) {
               Scriptable var34 = Context.toObject(var31, getTopLevelScope(var1));
               var15 = var0.getElements(var34);
            }
         }

         Global var24 = getInstance(var3);
         if (var7 == null) {
            var7 = var24.getOut();
         }

         if (var8 == null) {
            var8 = var24.getErr();
         }

         String[] var26 = new String[var15 == null ? var4 : var4 + var15.length];

         for (int var28 = 0; var28 != var4; var28++) {
            var26[var28] = ScriptRuntime.toString(var2[var28]);
         }

         if (var15 != null) {
            for (int var29 = 0; var29 != var15.length; var29++) {
               var26[var4 + var29] = ScriptRuntime.toString(var15[var29]);
            }
         }

         int var30 = runProcess(var26, var13, var5, var6, var7, var8);
         if (var9 != null) {
            String var32 = ScriptRuntime.toString(var11) + var9.toString();
            ScriptableObject.putProperty(var14, "output", var32);
         }

         if (var10 != null) {
            String var33 = ScriptRuntime.toString(var12) + var10.toString();
            ScriptableObject.putProperty(var14, "err", var33);
         }

         return var30;
      } else {
         throw reportRuntimeError("msg.runCommand.bad.args");
      }
   }

   public static void seal(Context var0, Scriptable var1, Object[] var2, Function var3) {
      for (int var4 = 0; var4 != var2.length; var4++) {
         Object var5 = var2[var4];
         if (!(var5 instanceof ScriptableObject) || var5 == Undefined.instance) {
            if (var5 instanceof Scriptable && var5 != Undefined.instance) {
               throw reportRuntimeError("msg.shell.seal.not.scriptable");
            } else {
               throw reportRuntimeError("msg.shell.seal.not.object");
            }
         }
      }

      for (int var6 = 0; var6 != var2.length; var6++) {
         Object var7 = var2[var6];
         ((ScriptableObject)var7).sealObject();
      }
   }

   public static Object readFile(Context var0, Scriptable var1, Object[] var2, Function var3) throws IOException {
      if (var2.length == 0) {
         throw reportRuntimeError("msg.shell.readFile.bad.args");
      }

      String var4 = ScriptRuntime.toString(var2[0]);
      String var5 = null;
      if (var2.length >= 2) {
         var5 = ScriptRuntime.toString(var2[1]);
      }

      return readUrl(var4, var5, true);
   }

   public static Object readUrl(Context var0, Scriptable var1, Object[] var2, Function var3) throws IOException {
      if (var2.length == 0) {
         throw reportRuntimeError("msg.shell.readUrl.bad.args");
      }

      String var4 = ScriptRuntime.toString(var2[0]);
      String var5 = null;
      if (var2.length >= 2) {
         var5 = ScriptRuntime.toString(var2[1]);
      }

      return readUrl(var4, var5, false);
   }

   public static Object toint32(Context var0, Scriptable var1, Object[] var2, Function var3) {
      Object var4 = var2.length != 0 ? var2[0] : Undefined.instance;
      return var4 instanceof Integer ? var4 : ScriptRuntime.wrapInt(ScriptRuntime.toInt32(var4));
   }

   private boolean loadJLine(Charset var1) {
      if (!this.attemptedJLineLoad) {
         this.attemptedJLineLoad = true;
         this.console = ShellConsole.getConsole(this, var1);
      }

      return this.console != null;
   }

   public ShellConsole getConsole(Charset var1) {
      if (!this.loadJLine(var1)) {
         this.console = ShellConsole.getConsole(this.getIn(), this.getErr(), var1);
      }

      return this.console;
   }

   public InputStream getIn() {
      if (this.inStream == null && !this.attemptedJLineLoad && this.loadJLine(Charset.defaultCharset())) {
         this.inStream = this.console.getIn();
      }

      return this.inStream == null ? System.in : this.inStream;
   }

   public void setIn(InputStream var1) {
      this.inStream = var1;
   }

   public PrintStream getOut() {
      return this.outStream == null ? System.out : this.outStream;
   }

   public void setOut(PrintStream var1) {
      this.outStream = var1;
   }

   public PrintStream getErr() {
      return this.errStream == null ? System.err : this.errStream;
   }

   public void setErr(PrintStream var1) {
      this.errStream = var1;
   }

   public void setSealedStdLib(boolean var1) {
      this.sealedStdLib = var1;
   }

   private static Global getInstance(Function var0) {
      Scriptable var1 = var0.getParentScope();
      if (!(var1 instanceof Global)) {
         throw reportRuntimeError("msg.bad.shell.function.scope", String.valueOf(var1));
      } else {
         return (Global)var1;
      }
   }

   private static int runProcess(String[] var0, String[] var1, File var2, InputStream var3, OutputStream var4, OutputStream var5) throws IOException {
      Process var6;
      if (var1 == null) {
         var6 = Runtime.getRuntime().exec(var0, null, var2);
      } else {
         var6 = Runtime.getRuntime().exec(var0, var1, var2);
      }

      try {
         PipeThread var7 = null;
         if (var3 != null) {
            var7 = new PipeThread(false, var3, var6.getOutputStream());
            var7.start();
         } else {
            var6.getOutputStream().close();
         }

         PipeThread var8 = null;
         if (var4 != null) {
            var8 = new PipeThread(true, var6.getInputStream(), var4);
            var8.start();
         } else {
            var6.getInputStream().close();
         }

         PipeThread var9 = null;
         if (var5 != null) {
            var9 = new PipeThread(true, var6.getErrorStream(), var5);
            var9.start();
         } else {
            var6.getErrorStream().close();
         }

         while (true) {
            try {
               var6.waitFor();
               if (var8 != null) {
                  var8.join();
               }

               if (var7 != null) {
                  var7.join();
               }

               if (var9 != null) {
                  var9.join();
               }
               break;
            } catch (InterruptedException var14) {
            }
         }

         return var6.exitValue();
      } finally {
         var6.destroy();
      }
   }

   static void pipe(boolean var0, InputStream var1, OutputStream var2) throws IOException {
      try {
         short var3 = 4096;
         byte[] var4 = new byte[4096];

         while (true) {
            int var5;
            if (!var0) {
               var5 = var1.read(var4, 0, 4096);
            } else {
               try {
                  var5 = var1.read(var4, 0, 4096);
               } catch (IOException var16) {
                  break;
               }
            }

            if (var5 < 0) {
               break;
            }

            if (var0) {
               var2.write(var4, 0, var5);
               var2.flush();
            } else {
               try {
                  var2.write(var4, 0, var5);
                  var2.flush();
               } catch (IOException var15) {
                  break;
               }
            }
         }
      } finally {
         try {
            if (var0) {
               var1.close();
            } else {
               var2.close();
            }
         } catch (IOException var14) {
         }
      }
   }

   private static InputStream toInputStream(Object var0) throws IOException {
      InputStream var1 = null;
      String var2 = null;
      if (var0 instanceof Wrapper) {
         Object var3 = ((Wrapper)var0).unwrap();
         if (var3 instanceof InputStream) {
            var1 = (InputStream)var3;
         } else if (var3 instanceof byte[]) {
            var1 = new ByteArrayInputStream((byte[])var3);
         } else if (var3 instanceof Reader) {
            var2 = readReader((Reader)var3);
         } else if (var3 instanceof char[]) {
            var2 = new String((char[])var3);
         }
      }

      if (var1 == null) {
         if (var2 == null) {
            var2 = ScriptRuntime.toString(var0);
         }

         var1 = new ByteArrayInputStream(var2.getBytes());
      }

      return var1;
   }

   private static OutputStream toOutputStream(Object var0) {
      OutputStream var1 = null;
      if (var0 instanceof Wrapper) {
         Object var2 = ((Wrapper)var0).unwrap();
         if (var2 instanceof OutputStream) {
            var1 = (OutputStream)var2;
         }
      }

      return var1;
   }

   private static String readUrl(String var0, String var1, boolean var2) throws IOException {
      InputStream var4 = null;

      try {
         int var3;
         if (!var2) {
            URL var5 = new URL(var0);
            URLConnection var6 = var5.openConnection();
            var4 = var6.getInputStream();
            var3 = var6.getContentLength();
            if (var3 <= 0) {
               var3 = 1024;
            }

            if (var1 == null) {
               String var7 = var6.getContentType();
               if (var7 != null) {
                  var1 = getCharCodingFromType(var7);
               }
            }
         } else {
            File var26 = new File(var0);
            if (!var26.exists()) {
               throw new FileNotFoundException("File not found: " + var0);
            }

            if (!var26.canRead()) {
               throw new IOException("Cannot read file: " + var0);
            }

            long var28 = var26.length();
            var3 = (int)var28;
            if (var3 != var28) {
               throw new IOException("Too big file size: " + var28);
            }

            if (var3 == 0) {
               return "";
            }

            var4 = new FileInputStream(var26);
         }

         try (InputStreamReader var27 = new InputStreamReader(var4, var1 == null ? Charset.defaultCharset().name() : var1)) {
            return readReader(var27, var3);
         }
      } finally {
         if (var4 != null) {
            var4.close();
         }
      }
   }

   public static Object readline(Context var0, Scriptable var1, Object[] var2, Function var3) throws IOException {
      Global var4 = getInstance(var3);
      return var2.length > 0 ? var4.console.readLine(Context.toString(var2[0])) : var4.console.readLine();
   }

   private static String getCharCodingFromType(String var0) {
      int var1 = var0.indexOf(59);
      if (var1 >= 0) {
         int var2 = var0.length();
         var1++;

         while (var1 != var2 && var0.charAt(var1) <= ' ') {
            var1++;
         }

         String var3 = "charset";
         if (var3.regionMatches(true, 0, var0, var1, var3.length())) {
            var1 += var3.length();

            while (var1 != var2 && var0.charAt(var1) <= ' ') {
               var1++;
            }

            if (var1 != var2 && var0.charAt(var1) == '=') {
               var1++;

               while (var1 != var2 && var0.charAt(var1) <= ' ') {
                  var1++;
               }

               if (var1 != var2) {
                  while (var0.charAt(var2 - 1) <= ' ') {
                     var2--;
                  }

                  return var0.substring(var1, var2);
               }
            }
         }
      }

      return null;
   }

   private static String readReader(Reader var0) throws IOException {
      return readReader(var0, 4096);
   }

   private static String readReader(Reader var0, int var1) throws IOException {
      char[] var2 = new char[var1];
      int var3 = 0;

      while (true) {
         int var4 = var0.read(var2, var3, var2.length - var3);
         if (var4 < 0) {
            return new String(var2, 0, var3);
         }

         var3 += var4;
         if (var3 == var2.length) {
            char[] var5 = new char[var2.length * 2];
            System.arraycopy(var2, 0, var5, 0, var3);
            var2 = var5;
         }
      }
   }

   static RuntimeException reportRuntimeError(String var0) {
      String var1 = ToolErrorReporter.getMessage(var0);
      return Context.reportRuntimeError(var1);
   }

   static RuntimeException reportRuntimeError(String var0, String var1) {
      String var2 = ToolErrorReporter.getMessage(var0, var1);
      return Context.reportRuntimeError(var2);
   }
}
