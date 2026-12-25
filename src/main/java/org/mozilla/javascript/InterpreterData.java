package org.mozilla.javascript;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Arrays;
import org.mozilla.javascript.debug.DebuggableScript;

final class InterpreterData implements Serializable, DebuggableScript {
   private static final long serialVersionUID = 5067677351589230234L;
   static final int INITIAL_MAX_ICODE_LENGTH = 1024;
   static final int INITIAL_STRINGTABLE_SIZE = 64;
   static final int INITIAL_NUMBERTABLE_SIZE = 64;
   static final int INITIAL_BIGINTTABLE_SIZE = 64;
   String itsName;
   String itsSourceFile;
   boolean itsNeedsActivation;
   int itsFunctionType;
   String[] itsStringTable;
   double[] itsDoubleTable;
   BigInteger[] itsBigIntTable;
   InterpreterData[] itsNestedFunctions;
   Object[] itsRegExpLiterals;
   Object[] itsTemplateLiterals;
   byte[] itsICode;
   int[] itsExceptionTable;
   int itsMaxVars;
   int itsMaxLocals;
   int itsMaxStack;
   int itsMaxFrameArray;
   String[] argNames;
   boolean[] argIsConst;
   int argCount;
   boolean argsHasRest;
   int itsMaxCalleeArgs;
   String encodedSource;
   int encodedSourceStart;
   int encodedSourceEnd;
   int languageVersion;
   boolean isStrict;
   boolean topLevel;
   boolean isES6Generator;
   Object[] literalIds;
   UintMap longJumps;
   int firstLinePC = -1;
   InterpreterData parentData;
   boolean evalScriptFlag;
   private int icodeHashCode = 0;
   boolean declaredAsVar;
   boolean declaredAsFunctionExpression;

   InterpreterData(int var1, String var2, String var3, boolean var4) {
      this.languageVersion = var1;
      this.itsSourceFile = var2;
      this.encodedSource = var3;
      this.isStrict = var4;
      this.init();
   }

   InterpreterData(InterpreterData var1) {
      this.parentData = var1;
      this.languageVersion = var1.languageVersion;
      this.itsSourceFile = var1.itsSourceFile;
      this.encodedSource = var1.encodedSource;
      this.isStrict = var1.isStrict;
      this.init();
   }

   private void init() {
      this.itsICode = new byte[1024];
      this.itsStringTable = new String[64];
      this.itsBigIntTable = new BigInteger[64];
   }

   @Override
   public boolean isTopLevel() {
      return this.topLevel;
   }

   @Override
   public boolean isFunction() {
      return this.itsFunctionType != 0;
   }

   @Override
   public String getFunctionName() {
      return this.itsName;
   }

   @Override
   public int getParamCount() {
      return this.argCount;
   }

   @Override
   public int getParamAndVarCount() {
      return this.argNames.length;
   }

   @Override
   public String getParamOrVarName(int var1) {
      return this.argNames[var1];
   }

   public boolean getParamOrVarConst(int var1) {
      return this.argIsConst[var1];
   }

   @Override
   public String getSourceName() {
      return this.itsSourceFile;
   }

   @Override
   public boolean isGeneratedScript() {
      return ScriptRuntime.isGeneratedScript(this.itsSourceFile);
   }

   @Override
   public int[] getLineNumbers() {
      return Interpreter.getLineNumbers(this);
   }

   @Override
   public int getFunctionCount() {
      return this.itsNestedFunctions == null ? 0 : this.itsNestedFunctions.length;
   }

   @Override
   public DebuggableScript getFunction(int var1) {
      return this.itsNestedFunctions[var1];
   }

   @Override
   public DebuggableScript getParent() {
      return this.parentData;
   }

   public int icodeHashCode() {
      int var1 = this.icodeHashCode;
      if (var1 == 0) {
         this.icodeHashCode = var1 = Arrays.hashCode(this.itsICode);
      }

      return var1;
   }
}
