package org.mozilla.javascript;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.Closeable;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.function.UnaryOperator;
import org.mozilla.classfile.ClassFileWriter;
import org.mozilla.javascript.ast.AstRoot;
import org.mozilla.javascript.ast.ScriptNode;
import org.mozilla.javascript.debug.DebuggableScript;
import org.mozilla.javascript.debug.Debugger;
import org.mozilla.javascript.xml.XMLLib;

public class Context implements Closeable {
   public static final int VERSION_UNKNOWN = -1;
   public static final int VERSION_DEFAULT = 0;
   public static final int VERSION_1_0 = 100;
   public static final int VERSION_1_1 = 110;
   public static final int VERSION_1_2 = 120;
   public static final int VERSION_1_3 = 130;
   public static final int VERSION_1_4 = 140;
   public static final int VERSION_1_5 = 150;
   public static final int VERSION_1_6 = 160;
   public static final int VERSION_1_7 = 170;
   public static final int VERSION_1_8 = 180;
   public static final int VERSION_ES6 = 200;
   public static final int FEATURE_NON_ECMA_GET_YEAR = 1;
   public static final int FEATURE_MEMBER_EXPR_AS_FUNCTION_NAME = 2;
   public static final int FEATURE_RESERVED_KEYWORD_AS_IDENTIFIER = 3;
   public static final int FEATURE_TO_STRING_AS_SOURCE = 4;
   public static final int FEATURE_PARENT_PROTO_PROPERTIES = 5;
   @Deprecated
   public static final int FEATURE_PARENT_PROTO_PROPRTIES = 5;
   public static final int FEATURE_E4X = 6;
   public static final int FEATURE_DYNAMIC_SCOPE = 7;
   public static final int FEATURE_STRICT_VARS = 8;
   public static final int FEATURE_STRICT_EVAL = 9;
   public static final int FEATURE_LOCATION_INFORMATION_IN_ERROR = 10;
   public static final int FEATURE_STRICT_MODE = 11;
   public static final int FEATURE_WARNING_AS_ERROR = 12;
   public static final int FEATURE_ENHANCED_JAVA_ACCESS = 13;
   public static final int FEATURE_V8_EXTENSIONS = 14;
   public static final int FEATURE_OLD_UNDEF_NULL_THIS = 15;
   public static final int FEATURE_ENUMERATE_IDS_FIRST = 16;
   public static final int FEATURE_THREAD_SAFE_OBJECTS = 17;
   public static final int FEATURE_INTEGER_WITHOUT_DECIMAL_PLACE = 18;
   public static final int FEATURE_LITTLE_ENDIAN = 19;
   public static final int FEATURE_ENABLE_XML_SECURE_PARSING = 20;
   public static final int FEATURE_ENABLE_JAVA_MAP_ACCESS = 21;
   public static final int FEATURE_INTL_402 = 22;
   public static final String languageVersionProperty = "language version";
   public static final String errorReporterProperty = "error reporter";
   public static final Object[] emptyArgs = ScriptRuntime.emptyArgs;
   private static Class<?> codegenClass = Kit.classOrNull("org.mozilla.javascript.optimizer.Codegen");
   private static Class<?> interpreterClass = Kit.classOrNull("org.mozilla.javascript.Interpreter");
   private final ContextFactory factory;
   private boolean sealed;
   private Object sealKey;
   Scriptable topCallScope;
   boolean isContinuationsTopCall;
   NativeCall currentActivationCall;
   XMLLib cachedXMLLib;
   BaseFunction typeErrorThrower;
   ObjToIntMap iterating;
   Object interpreterSecurityDomain;
   int version;
   private SecurityController securityController;
   private boolean hasClassShutter;
   private ClassShutter classShutter;
   private ErrorReporter errorReporter;
   RegExpProxy regExpProxy;
   private Locale locale;
   private TimeZone timezone;
   private boolean generatingDebug;
   private boolean generatingDebugChanged;
   private boolean generatingSource = true;
   boolean useDynamicScope;
   private int optimizationLevel;
   private int maximumInterpreterStackDepth;
   private WrapFactory wrapFactory;
   Debugger debugger;
   private Object debuggerData;
   private int enterCount;
   private Object propertyListeners;
   private Map<Object, Object> threadLocalMap;
   private ClassLoader applicationClassLoader;
   private UnaryOperator<Object> javaToJSONConverter;
   private final ArrayDeque<Runnable> microtasks = new ArrayDeque<>();
   private final UnhandledRejectionTracker unhandledPromises = new UnhandledRejectionTracker();
   Set<String> activationNames;
   Object lastInterpreterFrame;
   ObjArray previousInterpreterInvocations;
   int instructionCount;
   int instructionThreshold;
   long scratchUint32;
   Scriptable scratchScriptable;
   public boolean generateObserverCount = false;
   boolean isTopLevelStrict;

   @Deprecated
   public Context() {
      this(ContextFactory.getGlobal());
   }

   protected Context(ContextFactory var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("factory == null");
      }

      this.factory = var1;
      this.version = 0;
      this.optimizationLevel = codegenClass != null ? 0 : -1;
      this.maximumInterpreterStackDepth = Integer.MAX_VALUE;
   }

   public static Context getCurrentContext() {
      Object var0 = VMBridge.instance.getThreadContextHelper();
      return VMBridge.instance.getContext(var0);
   }

   public static Context enter() {
      return enter(null, ContextFactory.getGlobal());
   }

   @Deprecated
   public static Context enter(Context var0) {
      return enter(var0, ContextFactory.getGlobal());
   }

   static final Context enter(Context var0, ContextFactory var1) {
      Object var2 = VMBridge.instance.getThreadContextHelper();
      Context var3 = VMBridge.instance.getContext(var2);
      if (var3 != null) {
         var0 = var3;
      } else {
         if (var0 == null) {
            var0 = var1.makeContext();
            if (var0.enterCount != 0) {
               throw new IllegalStateException("factory.makeContext() returned Context instance already associated with some thread");
            }

            var1.onContextCreated(var0);
            if (var1.isSealed() && !var0.isSealed()) {
               var0.seal(null);
            }
         } else if (var0.enterCount != 0) {
            throw new IllegalStateException("can not use Context instance already associated with some thread");
         }

         VMBridge.instance.setContext(var2, var0);
      }

      var0.enterCount++;
      return var0;
   }

   public static void exit() {
      Object var0 = VMBridge.instance.getThreadContextHelper();
      Context var1 = VMBridge.instance.getContext(var0);
      if (var1 == null) {
         throw new IllegalStateException("Calling Context.exit without previous Context.enter");
      }

      if (var1.enterCount < 1) {
         Kit.codeBug();
      }

      if (--var1.enterCount == 0) {
         VMBridge.instance.setContext(var0, null);
         var1.factory.onContextReleased(var1);
      }
   }

   @Override
   public void close() {
      if (this.enterCount < 1) {
         Kit.codeBug();
      }

      if (--this.enterCount == 0) {
         Object var1 = VMBridge.instance.getThreadContextHelper();
         VMBridge.instance.setContext(var1, null);
         this.factory.onContextReleased(this);
      }
   }

   @Deprecated
   public static <T> T call(ContextAction<T> var0) {
      return call(ContextFactory.getGlobal(), var0);
   }

   public static Object call(ContextFactory var0, Callable var1, Scriptable var2, Scriptable var3, Object[] var4) {
      if (var0 == null) {
         var0 = ContextFactory.getGlobal();
      }

      return call(var0, var4x -> var1.call(var4x, var2, var3, var4));
   }

   static <T> T call(ContextFactory var0, ContextAction<T> var1) {
      try (Context var2 = enter(null, var0)) {
         return (T)var1.run(var2);
      }
   }

   @Deprecated
   public static void addContextListener(ContextListener var0) {
      String var1 = "org.mozilla.javascript.tools.debugger.Main";
      if (var1.equals(var0.getClass().getName())) {
         Class var2 = var0.getClass();
         Class var3 = Kit.classOrNull("org.mozilla.javascript.ContextFactory");
         Class[] var4 = new Class[]{var3};
         Object[] var5 = new Object[]{ContextFactory.getGlobal()};

         try {
            Method var6 = var2.getMethod("attachTo", var4);
            var6.invoke(var0, var5);
         } catch (Exception var7) {
            throw new RuntimeException(var7);
         }
      } else {
         ContextFactory.getGlobal().addListener(var0);
      }
   }

   @Deprecated
   public static void removeContextListener(ContextListener var0) {
      ContextFactory.getGlobal().addListener(var0);
   }

   public final ContextFactory getFactory() {
      return this.factory;
   }

   public final boolean isSealed() {
      return this.sealed;
   }

   public final void seal(Object var1) {
      if (this.sealed) {
         onSealedMutation();
      }

      this.sealed = true;
      this.sealKey = var1;
   }

   public final void unseal(Object var1) {
      if (var1 == null) {
         throw new IllegalArgumentException();
      }

      if (this.sealKey != var1) {
         throw new IllegalArgumentException();
      }

      if (!this.sealed) {
         throw new IllegalStateException();
      }

      this.sealed = false;
      this.sealKey = null;
   }

   static void onSealedMutation() {
      throw new IllegalStateException();
   }

   public final int getLanguageVersion() {
      return this.version;
   }

   public void setLanguageVersion(int var1) {
      if (this.sealed) {
         onSealedMutation();
      }

      checkLanguageVersion(var1);
      Object var2 = this.propertyListeners;
      if (var2 != null && var1 != this.version) {
         this.firePropertyChangeImpl(var2, "language version", this.version, var1);
      }

      this.version = var1;
   }

   public static boolean isValidLanguageVersion(int var0) {
      switch (var0) {
         case 0:
         case 100:
         case 110:
         case 120:
         case 130:
         case 140:
         case 150:
         case 160:
         case 170:
         case 180:
         case 200:
            return true;
         default:
            return false;
      }
   }

   public static void checkLanguageVersion(int var0) {
      if (!isValidLanguageVersion(var0)) {
         throw new IllegalArgumentException("Bad language version: " + var0);
      }
   }

   public final String getImplementationVersion() {
      return ImplementationVersion.get();
   }

   public final ErrorReporter getErrorReporter() {
      return this.errorReporter == null ? DefaultErrorReporter.instance : this.errorReporter;
   }

   public final ErrorReporter setErrorReporter(ErrorReporter var1) {
      if (this.sealed) {
         onSealedMutation();
      }

      if (var1 == null) {
         throw new IllegalArgumentException();
      }

      ErrorReporter var2 = this.getErrorReporter();
      if (var1 == var2) {
         return var2;
      }

      Object var3 = this.propertyListeners;
      if (var3 != null) {
         this.firePropertyChangeImpl(var3, "error reporter", var2, var1);
      }

      this.errorReporter = var1;
      return var2;
   }

   public final Locale getLocale() {
      if (this.locale == null) {
         this.locale = Locale.getDefault();
      }

      return this.locale;
   }

   public final Locale setLocale(Locale var1) {
      if (this.sealed) {
         onSealedMutation();
      }

      Locale var2 = this.locale;
      this.locale = var1;
      return var2;
   }

   public final TimeZone getTimeZone() {
      if (this.timezone == null) {
         this.timezone = TimeZone.getDefault();
      }

      return this.timezone;
   }

   public final TimeZone setTimeZone(TimeZone var1) {
      if (this.sealed) {
         onSealedMutation();
      }

      TimeZone var2 = this.timezone;
      this.timezone = var1;
      return var2;
   }

   public final void addPropertyChangeListener(PropertyChangeListener var1) {
      if (this.sealed) {
         onSealedMutation();
      }

      this.propertyListeners = Kit.addListener(this.propertyListeners, var1);
   }

   public final void removePropertyChangeListener(PropertyChangeListener var1) {
      if (this.sealed) {
         onSealedMutation();
      }

      this.propertyListeners = Kit.removeListener(this.propertyListeners, var1);
   }

   final void firePropertyChange(String var1, Object var2, Object var3) {
      Object var4 = this.propertyListeners;
      if (var4 != null) {
         this.firePropertyChangeImpl(var4, var1, var2, var3);
      }
   }

   private void firePropertyChangeImpl(Object var1, String var2, Object var3, Object var4) {
      int var5 = 0;

      while (true) {
         Object var6 = Kit.getListener(var1, var5);
         if (var6 == null) {
            return;
         }

         if (var6 instanceof PropertyChangeListener) {
            PropertyChangeListener var7 = (PropertyChangeListener)var6;
            var7.propertyChange(new PropertyChangeEvent(this, var2, var3, var4));
         }

         var5++;
      }
   }

   public static void reportWarning(String var0, String var1, int var2, String var3, int var4) {
      Context var5 = getContext();
      if (var5.hasFeature(12)) {
         reportError(var0, var1, var2, var3, var4);
      } else {
         var5.getErrorReporter().warning(var0, var1, var2, var3, var4);
      }
   }

   public static void reportWarning(String var0) {
      int[] var1 = new int[]{0};
      String var2 = getSourcePositionFromStack(var1);
      reportWarning(var0, var2, var1[0], null, 0);
   }

   public static void reportWarning(String var0, Throwable var1) {
      int[] var2 = new int[]{0};
      String var3 = getSourcePositionFromStack(var2);
      StringWriter var4 = new StringWriter();
      PrintWriter var5 = new PrintWriter(var4);
      var5.println(var0);
      var1.printStackTrace(var5);
      var5.flush();
      reportWarning(var4.toString(), var3, var2[0], null, 0);
   }

   public static void reportError(String var0, String var1, int var2, String var3, int var4) {
      Context var5 = getCurrentContext();
      if (var5 != null) {
         var5.getErrorReporter().error(var0, var1, var2, var3, var4);
      } else {
         throw new EvaluatorException(var0, var1, var2, var3, var4);
      }
   }

   public static void reportError(String var0) {
      int[] var1 = new int[]{0};
      String var2 = getSourcePositionFromStack(var1);
      reportError(var0, var2, var1[0], null, 0);
   }

   public static EvaluatorException reportRuntimeError(String var0, String var1, int var2, String var3, int var4) {
      Context var5 = getCurrentContext();
      if (var5 != null) {
         return var5.getErrorReporter().runtimeError(var0, var1, var2, var3, var4);
      } else {
         throw new EvaluatorException(var0, var1, var2, var3, var4);
      }
   }

   static EvaluatorException reportRuntimeErrorById(String var0, Object... var1) {
      String var2 = ScriptRuntime.getMessageById(var0, var1);
      return reportRuntimeError(var2);
   }

   @Deprecated
   static EvaluatorException reportRuntimeError0(String var0) {
      String var1 = ScriptRuntime.getMessageById(var0);
      return reportRuntimeError(var1);
   }

   @Deprecated
   static EvaluatorException reportRuntimeError1(String var0, Object var1) {
      String var2 = ScriptRuntime.getMessageById(var0, var1);
      return reportRuntimeError(var2);
   }

   @Deprecated
   static EvaluatorException reportRuntimeError2(String var0, Object var1, Object var2) {
      String var3 = ScriptRuntime.getMessageById(var0, var1, var2);
      return reportRuntimeError(var3);
   }

   @Deprecated
   static EvaluatorException reportRuntimeError3(String var0, Object var1, Object var2, Object var3) {
      String var4 = ScriptRuntime.getMessageById(var0, var1, var2, var3);
      return reportRuntimeError(var4);
   }

   @Deprecated
   static EvaluatorException reportRuntimeError4(String var0, Object var1, Object var2, Object var3, Object var4) {
      String var5 = ScriptRuntime.getMessageById(var0, var1, var2, var3, var4);
      return reportRuntimeError(var5);
   }

   public static EvaluatorException reportRuntimeError(String var0) {
      int[] var1 = new int[]{0};
      String var2 = getSourcePositionFromStack(var1);
      return reportRuntimeError(var0, var2, var1[0], null, 0);
   }

   public final ScriptableObject initStandardObjects() {
      return this.initStandardObjects(null, false);
   }

   public final ScriptableObject initSafeStandardObjects() {
      return this.initSafeStandardObjects(null, false);
   }

   public final Scriptable initStandardObjects(ScriptableObject var1) {
      return this.initStandardObjects(var1, false);
   }

   public final Scriptable initSafeStandardObjects(ScriptableObject var1) {
      return this.initSafeStandardObjects(var1, false);
   }

   public ScriptableObject initStandardObjects(ScriptableObject var1, boolean var2) {
      return ScriptRuntime.initStandardObjects(this, var1, var2);
   }

   public ScriptableObject initSafeStandardObjects(ScriptableObject var1, boolean var2) {
      return ScriptRuntime.initSafeStandardObjects(this, var1, var2);
   }

   public static Object getUndefinedValue() {
      return Undefined.instance;
   }

   public final Object evaluateString(Scriptable var1, String var2, String var3, int var4, Object var5) {
      Script var6 = this.compileString(var2, var3, var4, var5);
      return var6 != null ? var6.exec(this, var1) : null;
   }

   public final Object evaluateReader(Scriptable var1, Reader var2, String var3, int var4, Object var5) throws IOException {
      Script var6 = this.compileReader(var2, var3, var4, var5);
      return var6 != null ? var6.exec(this, var1) : null;
   }

   public Object executeScriptWithContinuations(Script var1, Scriptable var2) throws ContinuationPending {
      if (var1 instanceof InterpretedFunction && ((InterpretedFunction)var1).isScript()) {
         return this.callFunctionWithContinuations((InterpretedFunction)var1, var2, ScriptRuntime.emptyArgs);
      } else {
         throw new IllegalArgumentException("Script argument was not a script or was not created by interpreted mode ");
      }
   }

   public Object callFunctionWithContinuations(Callable var1, Scriptable var2, Object[] var3) throws ContinuationPending {
      if (!(var1 instanceof InterpretedFunction)) {
         throw new IllegalArgumentException("Function argument was not created by interpreted mode ");
      }

      if (ScriptRuntime.hasTopCall(this)) {
         throw new IllegalStateException("Cannot have any pending top calls when executing a script with continuations");
      }

      this.isContinuationsTopCall = true;
      return ScriptRuntime.doTopCall(var1, this, var2, var2, var3, this.isTopLevelStrict);
   }

   public ContinuationPending captureContinuation() {
      return new ContinuationPending(Interpreter.captureContinuation(this));
   }

   public Object resumeContinuation(Object var1, Scriptable var2, Object var3) throws ContinuationPending {
      Object[] var4 = new Object[]{var3};
      return Interpreter.restartContinuation((NativeContinuation)var1, this, var2, var4);
   }

   public final boolean stringIsCompilableUnit(String var1) {
      boolean var2 = false;
      CompilerEnvirons var3 = new CompilerEnvirons();
      var3.initFromContext(this);
      var3.setGeneratingSource(false);
      Parser var4 = new Parser(var3, DefaultErrorReporter.instance);

      try {
         var4.parse(var1, null, 1);
      } catch (EvaluatorException var6) {
         var2 = true;
      }

      return !var2 || !var4.eof();
   }

   @Deprecated
   public final Script compileReader(Scriptable var1, Reader var2, String var3, int var4, Object var5) throws IOException {
      return this.compileReader(var2, var3, var4, var5);
   }

   public final Script compileReader(Reader var1, String var2, int var3, Object var4) throws IOException {
      if (var3 < 0) {
         var3 = 0;
      }

      return (Script)this.compileImpl(null, Kit.readReader(var1), var2, var3, var4, false, null, null);
   }

   public final Script compileString(String var1, String var2, int var3, Object var4) {
      if (var3 < 0) {
         var3 = 0;
      }

      return this.compileString(var1, null, null, var2, var3, var4);
   }

   final Script compileString(String var1, Evaluator var2, ErrorReporter var3, String var4, int var5, Object var6) {
      try {
         return (Script)this.compileImpl(null, var1, var4, var5, var6, false, var2, var3);
      } catch (IOException var8) {
         throw new RuntimeException(var8);
      }
   }

   public final Function compileFunction(Scriptable var1, String var2, String var3, int var4, Object var5) {
      return this.compileFunction(var1, var2, null, null, var3, var4, var5);
   }

   final Function compileFunction(Scriptable var1, String var2, Evaluator var3, ErrorReporter var4, String var5, int var6, Object var7) {
      try {
         return (Function)this.compileImpl(var1, var2, var5, var6, var7, true, var3, var4);
      } catch (IOException var9) {
         throw new RuntimeException(var9);
      }
   }

   public final String decompileScript(Script var1, int var2) {
      NativeFunction var3 = (NativeFunction)var1;
      return var3.decompile(var2, 0);
   }

   public final String decompileFunction(Function var1, int var2) {
      return var1 instanceof BaseFunction ? ((BaseFunction)var1).decompile(var2, 0) : "function " + var1.getClassName() + "() {\n\t[native code]\n}\n";
   }

   public final String decompileFunctionBody(Function var1, int var2) {
      if (var1 instanceof BaseFunction) {
         BaseFunction var3 = (BaseFunction)var1;
         return var3.decompile(var2, 1);
      } else {
         return "[native code]\n";
      }
   }

   public Scriptable newObject(Scriptable var1) {
      NativeObject var2 = new NativeObject();
      ScriptRuntime.setBuiltinProtoAndParent(var2, var1, TopLevel.Builtins.Object);
      return var2;
   }

   public Scriptable newObject(Scriptable var1, String var2) {
      return this.newObject(var1, var2, ScriptRuntime.emptyArgs);
   }

   public Scriptable newObject(Scriptable var1, String var2, Object[] var3) {
      return ScriptRuntime.newObject(this, var1, var2, var3);
   }

   public Scriptable newArray(Scriptable var1, int var2) {
      NativeArray var3 = new NativeArray(var2);
      ScriptRuntime.setBuiltinProtoAndParent(var3, var1, TopLevel.Builtins.Array);
      return var3;
   }

   public Scriptable newArray(Scriptable var1, Object[] var2) {
      if (var2.getClass().getComponentType() != ScriptRuntime.ObjectClass) {
         throw new IllegalArgumentException();
      }

      NativeArray var3 = new NativeArray(var2);
      ScriptRuntime.setBuiltinProtoAndParent(var3, var1, TopLevel.Builtins.Array);
      return var3;
   }

   public final Object[] getElements(Scriptable var1) {
      return ScriptRuntime.getArrayElements(var1);
   }

   public static boolean toBoolean(Object var0) {
      return ScriptRuntime.toBoolean(var0);
   }

   public static double toNumber(Object var0) {
      return ScriptRuntime.toNumber(var0);
   }

   public static String toString(Object var0) {
      return ScriptRuntime.toString(var0);
   }

   public static Scriptable toObject(Object var0, Scriptable var1) {
      return ScriptRuntime.toObject(var1, var0);
   }

   @Deprecated
   public static Scriptable toObject(Object var0, Scriptable var1, Class<?> var2) {
      return ScriptRuntime.toObject(var1, var0);
   }

   public static Object javaToJS(Object var0, Scriptable var1) {
      return javaToJS(var0, var1, null);
   }

   public static Object javaToJS(Object var0, Scriptable var1, Context var2) {
      if (var0 instanceof String || var0 instanceof Number || var0 instanceof Boolean || var0 instanceof Scriptable) {
         return var0;
      }

      if (var0 instanceof Character) {
         return String.valueOf(((Character)var0).charValue());
      }

      if (var2 == null) {
         var2 = getContext();
      }

      return var2.getWrapFactory().wrap(var2, var1, var0, null);
   }

   public static Object jsToJava(Object var0, Class<?> var1) throws EvaluatorException {
      return NativeJavaObject.coerceTypeImpl(var1, var0);
   }

   @Deprecated
   public static Object toType(Object var0, Class<?> var1) throws IllegalArgumentException {
      try {
         return jsToJava(var0, var1);
      } catch (EvaluatorException var3) {
         throw new IllegalArgumentException(var3.getMessage(), var3);
      }
   }

   public UnaryOperator<Object> getJavaToJSONConverter() {
      return this.javaToJSONConverter == null ? JavaToJSONConverters.STRING : this.javaToJSONConverter;
   }

   public void setJavaToJSONConverter(UnaryOperator<Object> var1) throws IllegalArgumentException {
      if (var1 == null) {
         throw new IllegalArgumentException("javaToJSONConverter == null");
      }

      this.javaToJSONConverter = var1;
   }

   public static RuntimeException throwAsScriptRuntimeEx(Throwable var0) {
      while (var0 instanceof InvocationTargetException) {
         var0 = ((InvocationTargetException)var0).getTargetException();
      }

      if (var0 instanceof Error) {
         Context var1 = getContext();
         if (var1 == null || !var1.hasFeature(13)) {
            throw (Error)var0;
         }
      }

      if (var0 instanceof RhinoException) {
         throw (RhinoException)var0;
      } else {
         throw new WrappedException(var0);
      }
   }

   public final boolean isGeneratingDebug() {
      return this.generatingDebug;
   }

   public final void setGeneratingDebug(boolean var1) {
      if (this.sealed) {
         onSealedMutation();
      }

      this.generatingDebugChanged = true;
      if (var1 && this.getOptimizationLevel() > 0) {
         this.setOptimizationLevel(0);
      }

      this.generatingDebug = var1;
   }

   public final boolean isGeneratingSource() {
      return this.generatingSource;
   }

   public final void setGeneratingSource(boolean var1) {
      if (this.sealed) {
         onSealedMutation();
      }

      this.generatingSource = var1;
   }

   public final int getOptimizationLevel() {
      return this.optimizationLevel;
   }

   public final void setOptimizationLevel(int var1) {
      if (this.sealed) {
         onSealedMutation();
      }

      if (var1 == -2) {
         var1 = -1;
      }

      checkOptimizationLevel(var1);
      if (codegenClass == null) {
         var1 = -1;
      }

      this.optimizationLevel = var1;
   }

   public static boolean isValidOptimizationLevel(int var0) {
      return -1 <= var0 && var0 <= 9;
   }

   public static void checkOptimizationLevel(int var0) {
      if (!isValidOptimizationLevel(var0)) {
         throw new IllegalArgumentException("Optimization level outside [-1..9]: " + var0);
      }
   }

   public final int getMaximumInterpreterStackDepth() {
      return this.maximumInterpreterStackDepth;
   }

   public final void setMaximumInterpreterStackDepth(int var1) {
      if (this.sealed) {
         onSealedMutation();
      }

      if (this.optimizationLevel != -1) {
         throw new IllegalStateException("Cannot set maximumInterpreterStackDepth when optimizationLevel != -1");
      }

      if (var1 < 1) {
         throw new IllegalArgumentException("Cannot set maximumInterpreterStackDepth to less than 1");
      }

      this.maximumInterpreterStackDepth = var1;
   }

   public final void setSecurityController(SecurityController var1) {
      if (this.sealed) {
         onSealedMutation();
      }

      if (var1 == null) {
         throw new IllegalArgumentException();
      }

      if (this.securityController != null) {
         throw new SecurityException("Can not overwrite existing SecurityController object");
      }

      if (SecurityController.hasGlobal()) {
         throw new SecurityException("Can not overwrite existing global SecurityController object");
      }

      this.securityController = var1;
   }

   public final synchronized void setClassShutter(ClassShutter var1) {
      if (this.sealed) {
         onSealedMutation();
      }

      if (var1 == null) {
         throw new IllegalArgumentException();
      }

      if (this.hasClassShutter) {
         throw new SecurityException("Cannot overwrite existing ClassShutter object");
      }

      this.classShutter = var1;
      this.hasClassShutter = true;
   }

   final synchronized ClassShutter getClassShutter() {
      return this.classShutter;
   }

   public final synchronized Context.ClassShutterSetter getClassShutterSetter() {
      if (this.hasClassShutter) {
         return null;
      }

      this.hasClassShutter = true;
      return new Context.ClassShutterSetter() {
         @Override
         public void setClassShutter(ClassShutter var1) {
            Context.this.classShutter = var1;
         }

         @Override
         public ClassShutter getClassShutter() {
            return Context.this.classShutter;
         }
      };
   }

   public final Object getThreadLocal(Object var1) {
      return this.threadLocalMap == null ? null : this.threadLocalMap.get(var1);
   }

   public final synchronized void putThreadLocal(Object var1, Object var2) {
      if (this.sealed) {
         onSealedMutation();
      }

      if (this.threadLocalMap == null) {
         this.threadLocalMap = new HashMap<>();
      }

      this.threadLocalMap.put(var1, var2);
   }

   public final void removeThreadLocal(Object var1) {
      if (this.sealed) {
         onSealedMutation();
      }

      if (this.threadLocalMap != null) {
         this.threadLocalMap.remove(var1);
      }
   }

   @Deprecated
   public static void setCachingEnabled(boolean var0) {
   }

   public final void setWrapFactory(WrapFactory var1) {
      if (this.sealed) {
         onSealedMutation();
      }

      if (var1 == null) {
         throw new IllegalArgumentException();
      }

      this.wrapFactory = var1;
   }

   public final WrapFactory getWrapFactory() {
      if (this.wrapFactory == null) {
         this.wrapFactory = new WrapFactory();
      }

      return this.wrapFactory;
   }

   public final Debugger getDebugger() {
      return this.debugger;
   }

   public final Object getDebuggerContextData() {
      return this.debuggerData;
   }

   public final void setDebugger(Debugger var1, Object var2) {
      if (this.sealed) {
         onSealedMutation();
      }

      this.debugger = var1;
      this.debuggerData = var2;
   }

   public static DebuggableScript getDebuggableView(Script var0) {
      return var0 instanceof NativeFunction ? ((NativeFunction)var0).getDebuggableView() : null;
   }

   public boolean hasFeature(int var1) {
      ContextFactory var2 = this.getFactory();
      return var2.hasFeature(this, var1);
   }

   public XMLLib.Factory getE4xImplementationFactory() {
      return this.getFactory().getE4xImplementationFactory();
   }

   public final int getInstructionObserverThreshold() {
      return this.instructionThreshold;
   }

   public final void setInstructionObserverThreshold(int var1) {
      if (this.sealed) {
         onSealedMutation();
      }

      if (var1 < 0) {
         throw new IllegalArgumentException();
      }

      this.instructionThreshold = var1;
      this.setGenerateObserverCount(var1 > 0);
   }

   public void setGenerateObserverCount(boolean var1) {
      this.generateObserverCount = var1;
   }

   protected void observeInstructionCount(int var1) {
      ContextFactory var2 = this.getFactory();
      var2.observeInstructionCount(this, var1);
   }

   public GeneratedClassLoader createClassLoader(ClassLoader var1) {
      ContextFactory var2 = this.getFactory();
      return var2.createClassLoader(var1);
   }

   public final ClassLoader getApplicationClassLoader() {
      if (this.applicationClassLoader == null) {
         ContextFactory var1 = this.getFactory();
         ClassLoader var2 = var1.getApplicationClassLoader();
         if (var2 == null) {
            ClassLoader var3 = Thread.currentThread().getContextClassLoader();
            if (var3 != null && Kit.testIfCanLoadRhinoClasses(var3)) {
               return var3;
            }

            Class var4 = var1.getClass();
            if (var4 != ScriptRuntime.ContextFactoryClass) {
               var2 = var4.getClassLoader();
            } else {
               var2 = this.getClass().getClassLoader();
            }
         }

         this.applicationClassLoader = var2;
      }

      return this.applicationClassLoader;
   }

   public final void setApplicationClassLoader(ClassLoader var1) {
      if (this.sealed) {
         onSealedMutation();
      }

      if (var1 == null) {
         this.applicationClassLoader = null;
      } else {
         if (!Kit.testIfCanLoadRhinoClasses(var1)) {
            throw new IllegalArgumentException("Loader can not resolve Rhino classes");
         }

         this.applicationClassLoader = var1;
      }
   }

   public void enqueueMicrotask(Runnable var1) {
      this.microtasks.add(var1);
   }

   public void processMicrotasks() {
      Runnable var1;
      do {
         var1 = this.microtasks.poll();
         if (var1 != null) {
            var1.run();
         }
      } while (var1 != null);
   }

   public void setTrackUnhandledPromiseRejections(boolean var1) {
      this.unhandledPromises.enable(var1);
   }

   public UnhandledRejectionTracker getUnhandledPromiseTracker() {
      return this.unhandledPromises;
   }

   static Context getContext() {
      Context var0 = getCurrentContext();
      if (var0 == null) {
         throw new RuntimeException("No Context associated with current Thread");
      } else {
         return var0;
      }
   }

   protected Object compileImpl(Scriptable var1, String var2, String var3, int var4, Object var5, boolean var6, Evaluator var7, ErrorReporter var8) throws IOException {
      if (var3 == null) {
         var3 = "unnamed script";
      }

      if (var5 != null && this.getSecurityController() == null) {
         throw new IllegalArgumentException("securityDomain should be null if setSecurityController() was never called");
      }

      if (!(var1 == null ^ var6)) {
         Kit.codeBug();
      }

      CompilerEnvirons var9 = new CompilerEnvirons();
      var9.initFromContext(this);
      if (var8 == null) {
         var8 = var9.getErrorReporter();
      }

      ScriptNode var10 = this.parse(var2, var3, var4, var9, var8, var6);

      Object var11;
      try {
         if (var7 == null) {
            var7 = this.createCompiler();
         }

         var11 = var7.compile(var9, var10, var10.getEncodedSource(), var6);
      } catch (ClassFileWriter.ClassFileFormatException var13) {
         var10 = this.parse(var2, var3, var4, var9, var8, var6);
         var7 = createInterpreter();
         var11 = var7.compile(var9, var10, var10.getEncodedSource(), var6);
      }

      if (this.debugger != null) {
         if (var2 == null) {
            Kit.codeBug();
         }

         if (!(var11 instanceof DebuggableScript)) {
            throw new RuntimeException("NOT SUPPORTED");
         }

         DebuggableScript var12 = (DebuggableScript)var11;
         notifyDebugger_r(this, var12, var2);
      }

      Object var15;
      if (var6) {
         var15 = var7.createFunctionObject(this, var1, var11, var5);
      } else {
         var15 = var7.createScriptObject(var11, var5);
      }

      return var15;
   }

   private ScriptNode parse(String var1, String var2, int var3, CompilerEnvirons var4, ErrorReporter var5, boolean var6) throws IOException {
      Parser var7 = new Parser(var4, var5);
      if (var6) {
         var7.calledByCompileFunction = true;
      }

      if (this.isStrictMode()) {
         var7.setDefaultUseStrictDirective(true);
      }

      AstRoot var8 = var7.parse(var1, var2, var3);
      if (!var6 || var8.getFirstChild() != null && var8.getFirstChild().getType() == 113) {
         IRFactory var9 = new IRFactory(var4, var5);
         return var9.transformTree(var8);
      } else {
         throw new IllegalArgumentException("compileFunction only accepts source with single JS function: " + var1);
      }
   }

   private static void notifyDebugger_r(Context var0, DebuggableScript var1, String var2) {
      var0.debugger.handleCompilationDone(var0, var1, var2);

      for (int var3 = 0; var3 != var1.getFunctionCount(); var3++) {
         notifyDebugger_r(var0, var1.getFunction(var3), var2);
      }
   }

   private Evaluator createCompiler() {
      Evaluator var1 = null;
      if (this.optimizationLevel >= 0 && codegenClass != null) {
         var1 = (Evaluator)Kit.newInstanceOrNull(codegenClass);
      }

      if (var1 == null) {
         var1 = createInterpreter();
      }

      return var1;
   }

   static Evaluator createInterpreter() {
      return (Evaluator)Kit.newInstanceOrNull(interpreterClass);
   }

   static String getSourcePositionFromStack(int[] var0) {
      Context var1 = getCurrentContext();
      if (var1 == null) {
         return null;
      }

      if (var1.lastInterpreterFrame != null) {
         Evaluator var2 = createInterpreter();
         if (var2 != null) {
            return var2.getSourcePositionFromStack(var1, var0);
         }
      }

      StackTraceElement[] var9 = new Throwable().getStackTrace();

      for (StackTraceElement var6 : var9) {
         String var7 = var6.getFileName();
         if (var7 != null && !var7.endsWith(".java")) {
            int var8 = var6.getLineNumber();
            if (var8 >= 0) {
               var0[0] = var8;
               return var7;
            }
         }
      }

      return null;
   }

   RegExpProxy getRegExpProxy() {
      if (this.regExpProxy == null) {
         Class var1 = Kit.classOrNull("org.mozilla.javascript.regexp.RegExpImpl");
         if (var1 != null) {
            this.regExpProxy = (RegExpProxy)Kit.newInstanceOrNull(var1);
         }
      }

      return this.regExpProxy;
   }

   final boolean isVersionECMA1() {
      return this.version == 0 || this.version >= 130;
   }

   SecurityController getSecurityController() {
      SecurityController var1 = SecurityController.global();
      return var1 != null ? var1 : this.securityController;
   }

   public final boolean isGeneratingDebugChanged() {
      return this.generatingDebugChanged;
   }

   public void addActivationName(String var1) {
      if (this.sealed) {
         onSealedMutation();
      }

      if (this.activationNames == null) {
         this.activationNames = new HashSet<>();
      }

      this.activationNames.add(var1);
   }

   public final boolean isActivationNeeded(String var1) {
      return this.activationNames != null && this.activationNames.contains(var1);
   }

   public void removeActivationName(String var1) {
      if (this.sealed) {
         onSealedMutation();
      }

      if (this.activationNames != null) {
         this.activationNames.remove(var1);
      }
   }

   public final boolean isStrictMode() {
      return this.isTopLevelStrict || this.currentActivationCall != null && this.currentActivationCall.isStrict;
   }

   public static boolean isCurrentContextStrict() {
      Context var0 = getCurrentContext();
      return var0 == null ? false : var0.isStrictMode();
   }

   public interface ClassShutterSetter {
      void setClassShutter(ClassShutter var1);

      ClassShutter getClassShutter();
   }
}
