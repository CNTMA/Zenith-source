package org.mozilla.javascript.tools.debugger;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.mozilla.javascript.Callable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ContextAction;
import org.mozilla.javascript.ContextFactory;
import org.mozilla.javascript.ImporterTopLevel;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.NativeCall;
import org.mozilla.javascript.ObjArray;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.SecurityUtilities;
import org.mozilla.javascript.Undefined;
import org.mozilla.javascript.debug.DebugFrame;
import org.mozilla.javascript.debug.DebuggableObject;
import org.mozilla.javascript.debug.DebuggableScript;
import org.mozilla.javascript.debug.Debugger;

public class Dim {
   public static final int STEP_OVER = 0;
   public static final int STEP_INTO = 1;
   public static final int STEP_OUT = 2;
   public static final int GO = 3;
   public static final int BREAK = 4;
   public static final int EXIT = 5;
   private static final int IPROXY_DEBUG = 0;
   private static final int IPROXY_LISTEN = 1;
   private static final int IPROXY_COMPILE_SCRIPT = 2;
   private static final int IPROXY_EVAL_SCRIPT = 3;
   private static final int IPROXY_STRING_IS_COMPILABLE = 4;
   private static final int IPROXY_OBJECT_TO_STRING = 5;
   private static final int IPROXY_OBJECT_PROPERTY = 6;
   private static final int IPROXY_OBJECT_IDS = 7;
   private GuiCallback callback;
   private boolean breakFlag;
   private ScopeProvider scopeProvider;
   private SourceProvider sourceProvider;
   private int frameIndex = -1;
   private volatile Dim.ContextData interruptedContextData;
   private ContextFactory contextFactory;
   private Object monitor = new Object();
   private Object eventThreadMonitor = new Object();
   private volatile int returnValue = -1;
   private boolean insideInterruptLoop;
   private String evalRequest;
   private Dim.StackFrame evalFrame;
   private String evalResult;
   private boolean breakOnExceptions;
   private boolean breakOnEnter;
   private boolean breakOnReturn;
   private final Map<String, Dim.SourceInfo> urlToSourceInfo = Collections.synchronizedMap(new HashMap<>());
   private final Map<String, Dim.FunctionSource> functionNames = Collections.synchronizedMap(new HashMap<>());
   private final Map<DebuggableScript, Dim.FunctionSource> functionToSource = Collections.synchronizedMap(new HashMap<>());
   private Dim.DimIProxy listener;

   public void setGuiCallback(GuiCallback var1) {
      this.callback = var1;
   }

   public void setBreak() {
      this.breakFlag = true;
   }

   public void setScopeProvider(ScopeProvider var1) {
      this.scopeProvider = var1;
   }

   public void setSourceProvider(SourceProvider var1) {
      this.sourceProvider = var1;
   }

   public void contextSwitch(int var1) {
      this.frameIndex = var1;
   }

   public void setBreakOnExceptions(boolean var1) {
      this.breakOnExceptions = var1;
   }

   public void setBreakOnEnter(boolean var1) {
      this.breakOnEnter = var1;
   }

   public void setBreakOnReturn(boolean var1) {
      this.breakOnReturn = var1;
   }

   public void attachTo(ContextFactory var1) {
      this.detach();
      this.contextFactory = var1;
      this.listener = new Dim.DimIProxy(this, 1);
      var1.addListener(this.listener);
   }

   public void detach() {
      if (this.listener != null) {
         this.contextFactory.removeListener(this.listener);
         this.contextFactory = null;
         this.listener = null;
      }
   }

   public void dispose() {
      this.detach();
   }

   private Dim.FunctionSource getFunctionSource(DebuggableScript var1) {
      Dim.FunctionSource var2 = this.functionSource(var1);
      if (var2 == null) {
         String var3 = this.getNormalizedUrl(var1);
         Dim.SourceInfo var4 = this.sourceInfo(var3);
         if (var4 == null && !var1.isGeneratedScript()) {
            String var5 = this.loadSource(var3);
            if (var5 != null) {
               DebuggableScript var6 = var1;

               while (true) {
                  DebuggableScript var7 = var6.getParent();
                  if (var7 == null) {
                     this.registerTopScript(var6, var5);
                     var2 = this.functionSource(var1);
                     break;
                  }

                  var6 = var7;
               }
            }
         }
      }

      return var2;
   }

   private String loadSource(String var1) {
      String var2 = null;
      int var3 = var1.indexOf(35);
      if (var3 >= 0) {
         var1 = var1.substring(0, var3);
      }

      try {
         InputStream var4;
         label72: {
            if (var1.indexOf(58) < 0) {
               try {
                  if (var1.startsWith("~/")) {
                     String var5 = SecurityUtilities.getSystemProperty("user.home");
                     if (var5 != null) {
                        String var6 = var1.substring(2);
                        File var7 = new File(new File(var5), var6);
                        if (var7.exists()) {
                           var4 = new FileInputStream(var7);
                           break label72;
                        }
                     }
                  }

                  File var15 = new File(var1);
                  if (var15.exists()) {
                     var4 = new FileInputStream(var15);
                     break label72;
                  }
               } catch (SecurityException var13) {
               }

               if (var1.startsWith("//")) {
                  var1 = "http:" + var1;
               } else if (var1.startsWith("/")) {
                  var1 = "http://127.0.0.1" + var1;
               } else {
                  var1 = "http://" + var1;
               }
            }

            var4 = new URL(var1).openStream();
         }

         try {
            var2 = Kit.readReader(new InputStreamReader(var4));
         } finally {
            var4.close();
         }
      } catch (IOException var14) {
         System.err.println("Failed to load source from " + var1 + ": " + var14);
      }

      return var2;
   }

   private void registerTopScript(DebuggableScript var1, String var2) {
      if (!var1.isTopLevel()) {
         throw new IllegalArgumentException();
      }

      String var3 = this.getNormalizedUrl(var1);
      DebuggableScript[] var4 = getAllFunctions(var1);
      if (this.sourceProvider != null) {
         String var5 = this.sourceProvider.getSource(var1);
         if (var5 != null) {
            var2 = var5;
         }
      }

      Dim.SourceInfo var15 = new Dim.SourceInfo(var2, var4, var3);
      synchronized (this.urlToSourceInfo) {
         Dim.SourceInfo var7 = this.urlToSourceInfo.get(var3);
         if (var7 != null) {
            var15.copyBreakpointsFrom(var7);
         }

         this.urlToSourceInfo.put(var3, var15);

         for (int var8 = 0; var8 != var15.functionSourcesTop(); var8++) {
            Dim.FunctionSource var9 = var15.functionSource(var8);
            String var10 = var9.name();
            if (var10.length() != 0) {
               this.functionNames.put(var10, var9);
            }
         }
      }

      synchronized (this.functionToSource) {
         for (int var17 = 0; var17 != var4.length; var17++) {
            Dim.FunctionSource var18 = var15.functionSource(var17);
            this.functionToSource.put(var4[var17], var18);
         }
      }

      this.callback.updateSourceText(var15);
   }

   private Dim.FunctionSource functionSource(DebuggableScript var1) {
      return this.functionToSource.get(var1);
   }

   public String[] functionNames() {
      synchronized (this.urlToSourceInfo) {
         return this.functionNames.keySet().toArray(new String[this.functionNames.size()]);
      }
   }

   public Dim.FunctionSource functionSourceByName(String var1) {
      return this.functionNames.get(var1);
   }

   public Dim.SourceInfo sourceInfo(String var1) {
      return this.urlToSourceInfo.get(var1);
   }

   private String getNormalizedUrl(DebuggableScript var1) {
      String var2 = var1.getSourceName();
      if (var2 == null) {
         var2 = "<stdin>";
      } else {
         byte var3 = 35;
         StringBuilder var4 = null;
         int var5 = var2.length();
         int var6 = 0;

         while (true) {
            int var7 = var2.indexOf(var3, var6);
            if (var7 < 0) {
               break;
            }

            String var8 = null;

            int var9;
            for (var9 = var7 + 1; var9 != var5; var9++) {
               char var10 = var2.charAt(var9);
               if ('0' > var10 || var10 > '9') {
                  break;
               }
            }

            if (var9 != var7 + 1 && "(eval)".regionMatches(0, var2, var9, 6)) {
               var6 = var9 + 6;
               var8 = "(eval)";
            }

            if (var8 == null) {
               break;
            }

            if (var4 == null) {
               var4 = new StringBuilder();
               var4.append(var2.substring(0, var7));
            }

            var4.append(var8);
         }

         if (var4 != null) {
            if (var6 != var5) {
               var4.append(var2.substring(var6));
            }

            var2 = var4.toString();
         }
      }

      return var2;
   }

   private static DebuggableScript[] getAllFunctions(DebuggableScript var0) {
      ObjArray var1 = new ObjArray();
      collectFunctions_r(var0, var1);
      DebuggableScript[] var2 = new DebuggableScript[var1.size()];
      var1.toArray(var2);
      return var2;
   }

   private static void collectFunctions_r(DebuggableScript var0, ObjArray var1) {
      var1.add(var0);

      for (int var2 = 0; var2 != var0.getFunctionCount(); var2++) {
         collectFunctions_r(var0.getFunction(var2), var1);
      }
   }

   public void clearAllBreakpoints() {
      for (Dim.SourceInfo var2 : this.urlToSourceInfo.values()) {
         var2.removeAllBreakpoints();
      }
   }

   private void handleBreakpointHit(Dim.StackFrame var1, Context var2) {
      this.breakFlag = false;
      this.interrupted(var2, var1, null);
   }

   private void handleExceptionThrown(Context var1, Throwable var2, Dim.StackFrame var3) {
      if (this.breakOnExceptions) {
         Dim.ContextData var4 = var3.contextData();
         if (var4.lastProcessedException != var2) {
            this.interrupted(var1, var3, var2);
            var4.lastProcessedException = var2;
         }
      }
   }

   public Dim.ContextData currentContextData() {
      return this.interruptedContextData;
   }

   public void setReturnValue(int var1) {
      synchronized (this.monitor) {
         this.returnValue = var1;
         this.monitor.notify();
      }
   }

   public void go() {
      synchronized (this.monitor) {
         this.returnValue = 3;
         this.monitor.notifyAll();
      }
   }

   public String eval(String var1) {
      String var2 = "undefined";
      if (var1 == null) {
         return var2;
      }

      Dim.ContextData var3 = this.currentContextData();
      if (var3 != null && this.frameIndex < var3.frameCount()) {
         Dim.StackFrame var4 = var3.getFrame(this.frameIndex);
         if (var3.eventThreadFlag) {
            Context var5 = Context.getCurrentContext();
            var2 = do_eval(var5, var4, var1);
         } else {
            synchronized (this.monitor) {
               if (this.insideInterruptLoop) {
                  this.evalRequest = var1;
                  this.evalFrame = var4;
                  this.monitor.notify();

                  do {
                     try {
                        this.monitor.wait();
                     } catch (InterruptedException var8) {
                        Thread.currentThread().interrupt();
                        break;
                     }
                  } while (this.evalRequest != null);

                  var2 = this.evalResult;
               }
            }
         }

         return var2;
      } else {
         return var2;
      }
   }

   public void compileScript(String var1, String var2) {
      Dim.DimIProxy var3 = new Dim.DimIProxy(this, 2);
      var3.url = var1;
      var3.text = var2;
      var3.withContext();
   }

   public void evalScript(String var1, String var2) {
      Dim.DimIProxy var3 = new Dim.DimIProxy(this, 3);
      var3.url = var1;
      var3.text = var2;
      var3.withContext();
   }

   public String objectToString(Object var1) {
      Dim.DimIProxy var2 = new Dim.DimIProxy(this, 5);
      var2.object = var1;
      var2.withContext();
      return var2.stringResult;
   }

   public boolean stringIsCompilableUnit(String var1) {
      Dim.DimIProxy var2 = new Dim.DimIProxy(this, 4);
      var2.text = var1;
      var2.withContext();
      return var2.booleanResult;
   }

   public Object getObjectProperty(Object var1, Object var2) {
      Dim.DimIProxy var3 = new Dim.DimIProxy(this, 6);
      var3.object = var1;
      var3.id = var2;
      var3.withContext();
      return var3.objectResult;
   }

   public Object[] getObjectIds(Object var1) {
      Dim.DimIProxy var2 = new Dim.DimIProxy(this, 7);
      var2.object = var1;
      var2.withContext();
      return var2.objectArrayResult;
   }

   private Object getObjectPropertyImpl(Context var1, Object var2, Object var3) {
      Scriptable var4 = (Scriptable)var2;
      Object var5;
      if (var3 instanceof String) {
         String var6 = (String)var3;
         if (var6.equals("this")) {
            var5 = var4;
         } else if (var6.equals("__proto__")) {
            var5 = var4.getPrototype();
         } else if (var6.equals("__parent__")) {
            var5 = var4.getParentScope();
         } else {
            var5 = ScriptableObject.getProperty(var4, var6);
            if (var5 == ScriptableObject.NOT_FOUND) {
               var5 = Undefined.instance;
            }
         }
      } else {
         int var7 = (Integer)var3;
         var5 = ScriptableObject.getProperty(var4, var7);
         if (var5 == ScriptableObject.NOT_FOUND) {
            var5 = Undefined.instance;
         }
      }

      return var5;
   }

   private Object[] getObjectIdsImpl(Context var1, Object var2) {
      if (var2 instanceof Scriptable && var2 != Undefined.instance) {
         Scriptable var4 = (Scriptable)var2;
         Object[] var3;
         if (var4 instanceof DebuggableObject) {
            var3 = ((DebuggableObject)var4).getAllIds();
         } else {
            var3 = var4.getIds();
         }

         Scriptable var5 = var4.getPrototype();
         Scriptable var6 = var4.getParentScope();
         int var7 = 0;
         if (var5 != null) {
            var7++;
         }

         if (var6 != null) {
            var7++;
         }

         if (var7 != 0) {
            Object[] var8 = new Object[var7 + var3.length];
            System.arraycopy(var3, 0, var8, var7, var3.length);
            var3 = var8;
            var7 = 0;
            if (var5 != null) {
               var3[var7++] = "__proto__";
            }

            if (var6 != null) {
               var3[var7++] = "__parent__";
            }
         }

         return var3;
      } else {
         return Context.emptyArgs;
      }
   }

   private void interrupted(Context var1, Dim.StackFrame var2, Throwable var3) {
      Dim.ContextData var4 = var2.contextData();
      boolean var5 = this.callback.isGuiEventThread();
      var4.eventThreadFlag = var5;
      boolean var6 = false;
      synchronized (this.eventThreadMonitor) {
         label359: {
            if (var5) {
               if (this.interruptedContextData != null) {
                  var6 = true;
                  break label359;
               }
            } else {
               while (this.interruptedContextData != null) {
                  try {
                     this.eventThreadMonitor.wait();
                  } catch (InterruptedException var51) {
                     return;
                  }
               }
            }

            this.interruptedContextData = var4;
         }
      }

      if (!var6) {
         if (this.interruptedContextData == null) {
            Kit.codeBug();
         }

         try {
            int var57 = var4.frameCount();
            this.frameIndex = var57 - 1;
            String var8 = Thread.currentThread().toString();
            String var9;
            if (var3 == null) {
               var9 = null;
            } else {
               var9 = var3.toString();
            }

            int var10 = -1;
            if (!var5) {
               synchronized (this.monitor) {
                  if (this.insideInterruptLoop) {
                     Kit.codeBug();
                  }

                  this.insideInterruptLoop = true;
                  this.evalRequest = null;
                  this.returnValue = -1;
                  this.callback.enterInterrupt(var2, var8, var9);

                  try {
                     while (true) {
                        try {
                           this.monitor.wait();
                        } catch (InterruptedException var52) {
                           Thread.currentThread().interrupt();
                           break;
                        }

                        if (this.evalRequest != null) {
                           this.evalResult = null;

                           try {
                              this.evalResult = do_eval(var1, this.evalFrame, this.evalRequest);
                           } finally {
                              this.evalRequest = null;
                              this.evalFrame = null;
                              this.monitor.notify();
                           }
                        } else if (this.returnValue != -1) {
                           var10 = this.returnValue;
                           break;
                        }
                     }
                  } finally {
                     this.insideInterruptLoop = false;
                  }
               }
            } else {
               this.returnValue = -1;
               this.callback.enterInterrupt(var2, var8, var9);

               while (this.returnValue == -1) {
                  try {
                     this.callback.dispatchNextGuiEvent();
                  } catch (InterruptedException var50) {
                  }
               }

               var10 = this.returnValue;
            }

            switch (var10) {
               case 0:
                  var4.breakNextLine = true;
                  var4.stopAtFrameDepth = var4.frameCount();
                  break;
               case 1:
                  var4.breakNextLine = true;
                  var4.stopAtFrameDepth = -1;
                  break;
               case 2:
                  if (var4.frameCount() > 1) {
                     var4.breakNextLine = true;
                     var4.stopAtFrameDepth = var4.frameCount() - 1;
                  }
            }
         } finally {
            synchronized (this.eventThreadMonitor) {
               this.interruptedContextData = null;
               this.eventThreadMonitor.notifyAll();
            }
         }
      }
   }

   private static String do_eval(Context var0, Dim.StackFrame var1, String var2) {
      Debugger var4 = var0.getDebugger();
      Object var5 = var0.getDebuggerContextData();
      int var6 = var0.getOptimizationLevel();
      var0.setDebugger(null, null);
      var0.setOptimizationLevel(-1);
      var0.setGeneratingDebug(false);

      String var3;
      try {
         Callable var7 = (Callable)var0.compileString(var2, "", 0, null);
         Object var8 = var7.call(var0, var1.scope, var1.thisObj, ScriptRuntime.emptyArgs);
         if (var8 == Undefined.instance) {
            var3 = "";
         } else {
            var3 = ScriptRuntime.toString(var8);
         }
      } catch (Exception var12) {
         var3 = var12.getMessage();
      } finally {
         var0.setGeneratingDebug(true);
         var0.setOptimizationLevel(var6);
         var0.setDebugger(var4, var5);
      }

      if (var3 == null) {
         var3 = "null";
      }

      return var3;
   }

   public static class ContextData {
      private ObjArray frameStack = new ObjArray();
      private boolean breakNextLine;
      private int stopAtFrameDepth = -1;
      private boolean eventThreadFlag;
      private Throwable lastProcessedException;

      public static Dim.ContextData get(Context var0) {
         return (Dim.ContextData)var0.getDebuggerContextData();
      }

      public int frameCount() {
         return this.frameStack.size();
      }

      public Dim.StackFrame getFrame(int var1) {
         int var2 = this.frameStack.size() - var1 - 1;
         return (Dim.StackFrame)this.frameStack.get(var2);
      }

      private void pushFrame(Dim.StackFrame var1) {
         this.frameStack.push(var1);
      }

      private void popFrame() {
         this.frameStack.pop();
      }
   }

   private static class DimIProxy implements ContextAction, ContextFactory.Listener, Debugger {
      private Dim dim;
      private int type;
      private String url;
      private String text;
      private Object object;
      private Object id;
      private boolean booleanResult;
      private String stringResult;
      private Object objectResult;
      private Object[] objectArrayResult;

      private DimIProxy(Dim var1, int var2) {
         this.dim = var1;
         this.type = var2;
      }

      @Override
      public Object run(Context var1) {
         switch (this.type) {
            case 2:
               var1.compileString(this.text, this.url, 1, null);
               break;
            case 3:
               Scriptable var2 = null;
               if (this.dim.scopeProvider != null) {
                  var2 = this.dim.scopeProvider.getScope();
               }

               if (var2 == null) {
                  var2 = new ImporterTopLevel(var1);
               }

               var1.evaluateString(var2, this.text, this.url, 1, null);
               break;
            case 4:
               this.booleanResult = var1.stringIsCompilableUnit(this.text);
               break;
            case 5:
               if (this.object == Undefined.instance) {
                  this.stringResult = "undefined";
               } else if (this.object == null) {
                  this.stringResult = "null";
               } else if (this.object instanceof NativeCall) {
                  this.stringResult = "[object Call]";
               } else {
                  this.stringResult = Context.toString(this.object);
               }
               break;
            case 6:
               this.objectResult = this.dim.getObjectPropertyImpl(var1, this.object, this.id);
               break;
            case 7:
               this.objectArrayResult = this.dim.getObjectIdsImpl(var1, this.object);
               break;
            default:
               throw Kit.codeBug();
         }

         return null;
      }

      private void withContext() {
         this.dim.contextFactory.call(this);
      }

      @Override
      public void contextCreated(Context var1) {
         if (this.type != 1) {
            Kit.codeBug();
         }

         Dim.ContextData var2 = new Dim.ContextData();
         Dim.DimIProxy var3 = new Dim.DimIProxy(this.dim, 0);
         var1.setDebugger(var3, var2);
         var1.setGeneratingDebug(true);
         var1.setOptimizationLevel(-1);
      }

      @Override
      public void contextReleased(Context var1) {
         if (this.type != 1) {
            Kit.codeBug();
         }
      }

      @Override
      public DebugFrame getFrame(Context var1, DebuggableScript var2) {
         if (this.type != 0) {
            Kit.codeBug();
         }

         Dim.FunctionSource var3 = this.dim.getFunctionSource(var2);
         return var3 == null ? null : new Dim.StackFrame(var1, this.dim, var3);
      }

      @Override
      public void handleCompilationDone(Context var1, DebuggableScript var2, String var3) {
         if (this.type != 0) {
            Kit.codeBug();
         }

         if (var2.isTopLevel()) {
            this.dim.registerTopScript(var2, var3);
         }
      }
   }

   public static class FunctionSource {
      private Dim.SourceInfo sourceInfo;
      private int firstLine;
      private String name;

      private FunctionSource(Dim.SourceInfo var1, int var2, String var3) {
         if (var3 == null) {
            throw new IllegalArgumentException();
         }

         this.sourceInfo = var1;
         this.firstLine = var2;
         this.name = var3;
      }

      public Dim.SourceInfo sourceInfo() {
         return this.sourceInfo;
      }

      public int firstLine() {
         return this.firstLine;
      }

      public String name() {
         return this.name;
      }
   }

   public static class SourceInfo {
      private static final boolean[] EMPTY_BOOLEAN_ARRAY = new boolean[0];
      private String source;
      private String url;
      private boolean[] breakableLines;
      private boolean[] breakpoints;
      private Dim.FunctionSource[] functionSources;

      private SourceInfo(String var1, DebuggableScript[] var2, String var3) {
         this.source = var1;
         this.url = var3;
         int var4 = var2.length;
         int[][] var5 = new int[var4][];

         for (int var6 = 0; var6 != var4; var6++) {
            var5[var6] = var2[var6].getLineNumbers();
         }

         int var15 = 0;
         int var7 = -1;
         int[] var8 = new int[var4];

         for (int var9 = 0; var9 != var4; var9++) {
            int[] var10 = var5[var9];
            if (var10 != null && var10.length != 0) {
               int var12;
               int var11 = var12 = var10[0];

               for (int var13 = 1; var13 != var10.length; var13++) {
                  int var14 = var10[var13];
                  if (var14 < var11) {
                     var11 = var14;
                  } else if (var14 > var12) {
                     var12 = var14;
                  }
               }

               var8[var9] = var11;
               if (var15 > var7) {
                  var15 = var11;
                  var7 = var12;
               } else {
                  if (var11 < var15) {
                     var15 = var11;
                  }

                  if (var12 > var7) {
                     var7 = var12;
                  }
               }
            } else {
               var8[var9] = -1;
            }
         }

         if (var15 > var7) {
            this.breakableLines = EMPTY_BOOLEAN_ARRAY;
            this.breakpoints = EMPTY_BOOLEAN_ARRAY;
         } else {
            if (var15 < 0) {
               throw new IllegalStateException(String.valueOf(var15));
            }

            int var16 = var7 + 1;
            this.breakableLines = new boolean[var16];
            this.breakpoints = new boolean[var16];

            for (int var18 = 0; var18 != var4; var18++) {
               int[] var20 = var5[var18];
               if (var20 != null && var20.length != 0) {
                  for (int var21 = 0; var21 != var20.length; var21++) {
                     int var22 = var20[var21];
                     this.breakableLines[var22] = true;
                  }
               }
            }
         }

         this.functionSources = new Dim.FunctionSource[var4];

         for (int var17 = 0; var17 != var4; var17++) {
            String var19 = var2[var17].getFunctionName();
            if (var19 == null) {
               var19 = "";
            }

            this.functionSources[var17] = new Dim.FunctionSource(this, var8[var17], var19);
         }
      }

      public String source() {
         return this.source;
      }

      public String url() {
         return this.url;
      }

      public int functionSourcesTop() {
         return this.functionSources.length;
      }

      public Dim.FunctionSource functionSource(int var1) {
         return this.functionSources[var1];
      }

      private void copyBreakpointsFrom(Dim.SourceInfo var1) {
         int var2 = var1.breakpoints.length;
         if (var2 > this.breakpoints.length) {
            var2 = this.breakpoints.length;
         }

         for (int var3 = 0; var3 != var2; var3++) {
            if (var1.breakpoints[var3]) {
               this.breakpoints[var3] = true;
            }
         }
      }

      public boolean breakableLine(int var1) {
         return var1 < this.breakableLines.length && this.breakableLines[var1];
      }

      public boolean breakpoint(int var1) {
         if (!this.breakableLine(var1)) {
            throw new IllegalArgumentException(String.valueOf(var1));
         } else {
            return var1 < this.breakpoints.length && this.breakpoints[var1];
         }
      }

      public boolean breakpoint(int var1, boolean var2) {
         if (!this.breakableLine(var1)) {
            throw new IllegalArgumentException(String.valueOf(var1));
         }

         synchronized (this.breakpoints) {
            boolean var3;
            if (this.breakpoints[var1] != var2) {
               this.breakpoints[var1] = var2;
               var3 = true;
            } else {
               var3 = false;
            }

            return var3;
         }
      }

      public void removeAllBreakpoints() {
         synchronized (this.breakpoints) {
            for (int var2 = 0; var2 != this.breakpoints.length; var2++) {
               this.breakpoints[var2] = false;
            }
         }
      }
   }

   public static class StackFrame implements DebugFrame {
      private Dim dim;
      private Dim.ContextData contextData;
      private Scriptable scope;
      private Scriptable thisObj;
      private Dim.FunctionSource fsource;
      private boolean[] breakpoints;
      private int lineNumber;

      private StackFrame(Context var1, Dim var2, Dim.FunctionSource var3) {
         this.dim = var2;
         this.contextData = Dim.ContextData.get(var1);
         this.fsource = var3;
         this.breakpoints = var3.sourceInfo().breakpoints;
         this.lineNumber = var3.firstLine();
      }

      @Override
      public void onEnter(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
         this.contextData.pushFrame(this);
         this.scope = var2;
         this.thisObj = var3;
         if (this.dim.breakOnEnter) {
            this.dim.handleBreakpointHit(this, var1);
         }
      }

      @Override
      public void onLineChange(Context var1, int var2) {
         this.lineNumber = var2;
         if (!this.breakpoints[var2] && !this.dim.breakFlag) {
            boolean var3 = this.contextData.breakNextLine;
            if (var3 && this.contextData.stopAtFrameDepth >= 0) {
               var3 = this.contextData.frameCount() <= this.contextData.stopAtFrameDepth;
            }

            if (!var3) {
               return;
            }

            this.contextData.stopAtFrameDepth = -1;
            this.contextData.breakNextLine = false;
         }

         this.dim.handleBreakpointHit(this, var1);
      }

      @Override
      public void onExceptionThrown(Context var1, Throwable var2) {
         this.dim.handleExceptionThrown(var1, var2, this);
      }

      @Override
      public void onExit(Context var1, boolean var2, Object var3) {
         if (this.dim.breakOnReturn && !var2) {
            this.dim.handleBreakpointHit(this, var1);
         }

         this.contextData.popFrame();
      }

      @Override
      public void onDebuggerStatement(Context var1) {
         this.dim.handleBreakpointHit(this, var1);
      }

      public Dim.SourceInfo sourceInfo() {
         return this.fsource.sourceInfo();
      }

      public Dim.ContextData contextData() {
         return this.contextData;
      }

      public Object scope() {
         return this.scope;
      }

      public Object thisObj() {
         return this.thisObj;
      }

      public String getUrl() {
         return this.fsource.sourceInfo().url();
      }

      public int getLineNumber() {
         return this.lineNumber;
      }

      public String getFunctionName() {
         return this.fsource.name();
      }
   }
}
