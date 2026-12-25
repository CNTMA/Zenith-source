package org.mozilla.javascript;

import java.math.BigInteger;
import java.util.List;
import org.mozilla.javascript.ast.AstNode;
import org.mozilla.javascript.ast.AstRoot;
import org.mozilla.javascript.ast.Block;
import org.mozilla.javascript.ast.FunctionNode;
import org.mozilla.javascript.ast.Jump;
import org.mozilla.javascript.ast.Scope;
import org.mozilla.javascript.ast.ScriptNode;
import org.mozilla.javascript.ast.TemplateCharacters;
import org.mozilla.javascript.ast.VariableInitializer;

class CodeGenerator extends Icode {
   private static final int MIN_LABEL_TABLE_SIZE = 32;
   private static final int MIN_FIXUP_TABLE_SIZE = 40;
   private CompilerEnvirons compilerEnv;
   private boolean itsInFunctionFlag;
   private boolean itsInTryFlag;
   private InterpreterData itsData;
   private ScriptNode scriptOrFn;
   private int iCodeTop;
   private int stackDepth;
   private int lineNumber;
   private int doubleTableTop;
   private ObjToIntMap strings = new ObjToIntMap(20);
   private ObjToIntMap bigInts = new ObjToIntMap(20);
   private int localTop;
   private int[] labelTable;
   private int labelTableTop;
   private long[] fixupTable;
   private int fixupTableTop;
   private ObjArray literalIds = new ObjArray();
   private int exceptionTableTop;
   private static final int ECF_TAIL = 1;

   public InterpreterData compile(CompilerEnvirons var1, ScriptNode var2, String var3, boolean var4) {
      this.compilerEnv = var1;
      new NodeTransformer().transform(var2, var1);
      if (var4) {
         this.scriptOrFn = var2.getFunctionNode(0);
      } else {
         this.scriptOrFn = var2;
      }

      this.itsData = new InterpreterData(var1.getLanguageVersion(), this.scriptOrFn.getSourceName(), var3, this.scriptOrFn.isInStrictMode());
      this.itsData.topLevel = true;
      if (var4) {
         this.generateFunctionICode();
      } else {
         this.generateICodeFromTree(this.scriptOrFn);
      }

      return this.itsData;
   }

   private void generateFunctionICode() {
      this.itsInFunctionFlag = true;
      FunctionNode var1 = (FunctionNode)this.scriptOrFn;
      this.itsData.itsFunctionType = var1.getFunctionType();
      this.itsData.itsNeedsActivation = var1.requiresActivation();
      if (var1.getFunctionName() != null) {
         this.itsData.itsName = var1.getName();
      }

      if (var1.isGenerator()) {
         this.addIcode(-62);
         this.addUint16(var1.getBaseLineno() & 65535);
      }

      if (var1.isInStrictMode()) {
         this.itsData.isStrict = true;
      }

      if (var1.isES6Generator()) {
         this.itsData.isES6Generator = true;
      }

      this.itsData.declaredAsVar = var1.getParent() instanceof VariableInitializer;
      this.generateICodeFromTree(var1.getLastChild());
   }

   private void generateICodeFromTree(Node var1) {
      this.generateNestedFunctions();
      this.generateRegExpLiterals();
      this.generateTemplateLiterals();
      this.visitStatement(var1, 0);
      this.fixLabelGotos();
      if (this.itsData.itsFunctionType == 0) {
         this.addToken(65);
      }

      if (this.itsData.itsICode.length != this.iCodeTop) {
         byte[] var2 = new byte[this.iCodeTop];
         System.arraycopy(this.itsData.itsICode, 0, var2, 0, this.iCodeTop);
         this.itsData.itsICode = var2;
      }

      if (this.strings.size() == 0) {
         this.itsData.itsStringTable = null;
      } else {
         this.itsData.itsStringTable = new String[this.strings.size()];
         ObjToIntMap.Iterator var5 = this.strings.newIterator();
         var5.start();

         while (!var5.done()) {
            String var3 = (String)var5.getKey();
            int var4 = var5.getValue();
            if (this.itsData.itsStringTable[var4] != null) {
               Kit.codeBug();
            }

            this.itsData.itsStringTable[var4] = var3;
            var5.next();
         }
      }

      if (this.doubleTableTop == 0) {
         this.itsData.itsDoubleTable = null;
      } else if (this.itsData.itsDoubleTable.length != this.doubleTableTop) {
         double[] var6 = new double[this.doubleTableTop];
         System.arraycopy(this.itsData.itsDoubleTable, 0, var6, 0, this.doubleTableTop);
         this.itsData.itsDoubleTable = var6;
      }

      if (this.bigInts.size() == 0) {
         this.itsData.itsBigIntTable = null;
      } else {
         this.itsData.itsBigIntTable = new BigInteger[this.bigInts.size()];
         ObjToIntMap.Iterator var7 = this.bigInts.newIterator();
         var7.start();

         while (!var7.done()) {
            BigInteger var9 = (BigInteger)var7.getKey();
            int var10 = var7.getValue();
            if (this.itsData.itsBigIntTable[var10] != null) {
               Kit.codeBug();
            }

            this.itsData.itsBigIntTable[var10] = var9;
            var7.next();
         }
      }

      if (this.exceptionTableTop != 0 && this.itsData.itsExceptionTable.length != this.exceptionTableTop) {
         int[] var8 = new int[this.exceptionTableTop];
         System.arraycopy(this.itsData.itsExceptionTable, 0, var8, 0, this.exceptionTableTop);
         this.itsData.itsExceptionTable = var8;
      }

      this.itsData.itsMaxVars = this.scriptOrFn.getParamAndVarCount();
      this.itsData.itsMaxFrameArray = this.itsData.itsMaxVars + this.itsData.itsMaxLocals + this.itsData.itsMaxStack;
      this.itsData.argNames = this.scriptOrFn.getParamAndVarNames();
      this.itsData.argIsConst = this.scriptOrFn.getParamAndVarConst();
      this.itsData.argCount = this.scriptOrFn.getParamCount();
      this.itsData.argsHasRest = this.scriptOrFn.hasRestParameter();
      this.itsData.encodedSourceStart = this.scriptOrFn.getEncodedSourceStart();
      this.itsData.encodedSourceEnd = this.scriptOrFn.getEncodedSourceEnd();
      if (this.literalIds.size() != 0) {
         this.itsData.literalIds = this.literalIds.toArray();
      }
   }

   private void generateNestedFunctions() {
      int var1 = this.scriptOrFn.getFunctionCount();
      if (var1 != 0) {
         InterpreterData[] var2 = new InterpreterData[var1];

         for (int var3 = 0; var3 != var1; var3++) {
            FunctionNode var4 = this.scriptOrFn.getFunctionNode(var3);
            CodeGenerator var5 = new CodeGenerator();
            var5.compilerEnv = this.compilerEnv;
            var5.scriptOrFn = var4;
            var5.itsData = new InterpreterData(this.itsData);
            var5.generateFunctionICode();
            var2[var3] = var5.itsData;
            AstNode var6 = var4.getParent();
            if (!(var6 instanceof AstRoot) && !(var6 instanceof Scope) && !(var6 instanceof Block)) {
               var5.itsData.declaredAsFunctionExpression = true;
            }
         }

         this.itsData.itsNestedFunctions = var2;
      }
   }

   private void generateRegExpLiterals() {
      int var1 = this.scriptOrFn.getRegexpCount();
      if (var1 != 0) {
         Context var2 = Context.getContext();
         RegExpProxy var3 = ScriptRuntime.checkRegExpProxy(var2);
         Object[] var4 = new Object[var1];

         for (int var5 = 0; var5 != var1; var5++) {
            String var6 = this.scriptOrFn.getRegexpString(var5);
            String var7 = this.scriptOrFn.getRegexpFlags(var5);
            var4[var5] = var3.compileRegExp(var2, var6, var7);
         }

         this.itsData.itsRegExpLiterals = var4;
      }
   }

   private void generateTemplateLiterals() {
      int var1 = this.scriptOrFn.getTemplateLiteralCount();
      if (var1 != 0) {
         Object[] var2 = new Object[var1];

         for (int var3 = 0; var3 != var1; var3++) {
            List var4 = this.scriptOrFn.getTemplateLiteralStrings(var3);
            int var5 = 0;
            String[] var6 = new String[var4.size() * 2];

            for (TemplateCharacters var8 : var4) {
               var6[var5++] = var8.getValue();
               var6[var5++] = var8.getRawValue();
            }

            var2[var3] = var6;
         }

         this.itsData.itsTemplateLiterals = var2;
      }
   }

   private void updateLineNumber(Node var1) {
      int var2 = var1.getLineno();
      if (var2 != this.lineNumber && var2 >= 0) {
         if (this.itsData.firstLinePC < 0) {
            this.itsData.firstLinePC = var2;
         }

         this.lineNumber = var2;
         this.addIcode(-26);
         this.addUint16(var2 & 65535);
      }
   }

   private static RuntimeException badTree(Node var0) {
      throw new RuntimeException(var0.toString());
   }

   private void visitStatement(Node var1, int var2) {
      int var3 = var1.getType();
      Node var4 = var1.getFirstChild();
      switch (var3) {
         case -62:
            break;
         case 2:
            this.visitExpression(var4, 0);
            this.addToken(2);
            this.stackChange(-1);
            break;
         case 3:
            this.addToken(3);
            break;
         case 4:
            this.updateLineNumber(var1);
            if (var1.getIntProp(20, 0) != 0) {
               if (var4 != null && this.compilerEnv.getLanguageVersion() >= 200) {
                  this.visitExpression(var4, 1);
                  this.addIcode(-65);
                  this.addUint16(this.lineNumber & 65535);
                  this.stackChange(-1);
               } else {
                  this.addIcode(-63);
                  this.addUint16(this.lineNumber & 65535);
               }
            } else if (var4 == null) {
               this.addIcode(-22);
            } else {
               this.visitExpression(var4, 1);
               this.addToken(4);
               this.stackChange(-1);
            }
            break;
         case 5:
            Node var21 = ((Jump)var1).target;
            this.addGoto(var21, var3);
            break;
         case 6:
         case 7:
            Node var20 = ((Jump)var1).target;
            this.visitExpression(var4, 0);
            this.addGoto(var20, var3);
            this.stackChange(-1);
            break;
         case 50:
            this.updateLineNumber(var1);
            this.visitExpression(var4, 0);
            this.addToken(50);
            this.addUint16(this.lineNumber & 65535);
            this.stackChange(-1);
            break;
         case 51:
            this.updateLineNumber(var1);
            this.addIndexOp(51, getLocalBlockRef(var1));
            break;
         case 57:
            int var19 = getLocalBlockRef(var1);
            int var24 = var1.getExistingIntProp(14);
            String var25 = var4.getType() == 39 ? var4.getString() : "";
            var4 = var4.getNext();
            this.visitExpression(var4, 0);
            this.addStringPrefix(var25);
            this.addIndexPrefix(var19);
            this.addToken(57);
            this.addUint8(var24 != 0 ? 1 : 0);
            this.stackChange(-1);
            break;
         case 58:
         case 59:
         case 60:
         case 61:
            this.visitExpression(var4, 0);
            this.addIndexOp(var3, getLocalBlockRef(var1));
            this.stackChange(-1);
            break;
         case 65:
            this.updateLineNumber(var1);
            this.addToken(65);
            break;
         case 84:
            Jump var18 = (Jump)var1;
            int var23 = getLocalBlockRef(var18);
            int var7 = this.allocLocal();
            this.addIndexOp(-13, var7);
            int var8 = this.iCodeTop;
            boolean var9 = this.itsInTryFlag;

            for (this.itsInTryFlag = true; var4 != null; var4 = var4.getNext()) {
               this.visitStatement(var4, var2);
            }

            this.itsInTryFlag = var9;
            Node var10 = var18.target;
            if (var10 != null) {
               int var11 = this.labelTable[this.getTargetLabel(var10)];
               this.addExceptionHandler(var8, var11, var11, false, var23, var7);
            }

            Node var26 = var18.getFinally();
            if (var26 != null) {
               int var12 = this.labelTable[this.getTargetLabel(var26)];
               this.addExceptionHandler(var8, var12, var12, true, var23, var7);
            }

            this.addIndexOp(-56, var7);
            this.releaseLocal(var7);
            break;
         case 113:
            int var17 = var1.getExistingIntProp(1);
            int var22 = this.scriptOrFn.getFunctionNode(var17).getFunctionType();
            if (var22 == 3) {
               this.addIndexOp(-20, var17);
            } else if (var22 != 1) {
               throw Kit.codeBug();
            }

            if (!this.itsInFunctionFlag) {
               this.addIndexOp(-19, var17);
               this.stackChange(1);
               this.addIcode(-5);
               this.stackChange(-1);
            }
            break;
         case 118:
            this.updateLineNumber(var1);
            this.visitExpression(var4, 0);

            for (Jump var16 = (Jump)var4.getNext(); var16 != null; var16 = (Jump)var16.getNext()) {
               if (var16.getType() != 119) {
                  throw badTree(var16);
               }

               Node var6 = var16.getFirstChild();
               this.addIcode(-1);
               this.stackChange(1);
               this.visitExpression(var6, 0);
               this.addToken(46);
               this.stackChange(-1);
               this.addGoto(var16.target, -6);
               this.stackChange(-1);
            }

            this.addIcode(-4);
            this.stackChange(-1);
            break;
         case 127:
         case 132:
         case 133:
         case 134:
         case 136:
            this.updateLineNumber(var1);
         case 140:
            while (var4 != null) {
               this.visitStatement(var4, var2);
               var4 = var4.getNext();
            }
            break;
         case 129:
            this.stackChange(1);
            int var15 = getLocalBlockRef(var1);
            this.addIndexOp(-24, var15);
            this.stackChange(-1);

            while (var4 != null) {
               this.visitStatement(var4, var2);
               var4 = var4.getNext();
            }

            this.addIndexOp(-25, var15);
            break;
         case 135:
            this.markTargetLabel(var1);
            break;
         case 137:
         case 138:
            this.updateLineNumber(var1);
            this.visitExpression(var4, 0);
            this.addIcode(var3 == 137 ? -4 : -5);
            this.stackChange(-1);
            break;
         case 139:
            Node var14 = ((Jump)var1).target;
            this.addGoto(var14, -23);
            break;
         case 145:
            int var5 = this.allocLocal();
            var1.putIntProp(2, var5);
            this.updateLineNumber(var1);

            while (var4 != null) {
               this.visitStatement(var4, var2);
               var4 = var4.getNext();
            }

            this.addIndexOp(-56, var5);
            this.releaseLocal(var5);
            break;
         case 164:
            this.addIcode(-64);
            break;
         default:
            throw badTree(var1);
      }

      if (this.stackDepth != var2) {
         throw Kit.codeBug();
      }
   }

   private void visitExpression(Node var1, int var2) {
      int var3 = var1.getType();
      Node var4 = var1.getFirstChild();
      int var5 = this.stackDepth;
      switch (var3) {
         case 8:
         case 74:
            String var44 = var4.getString();
            this.visitExpression(var4, 0);
            var4 = var4.getNext();
            this.visitExpression(var4, 0);
            this.addStringOp(var3, var44);
            this.stackChange(-1);
            break;
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 36:
         case 46:
         case 47:
         case 52:
         case 53:
         case 75:
            this.visitExpression(var4, 0);
            var4 = var4.getNext();
            this.visitExpression(var4, 0);
            this.addToken(var3);
            this.stackChange(-1);
            break;
         case 26:
         case 27:
         case 28:
         case 29:
         case 32:
         case 130:
            this.visitExpression(var4, 0);
            if (var3 == 130) {
               this.addIcode(-4);
               this.addIcode(-50);
            } else {
               this.addToken(var3);
            }
            break;
         case 30:
         case 38:
         case 71:
            if (var3 == 30) {
               this.visitExpression(var4, 0);
            } else {
               this.generateCallFunAndThis(var4);
            }

            int var29;
            for (var29 = 0; (var4 = var4.getNext()) != null; var29++) {
               this.visitExpression(var4, 0);
            }

            int var43 = var1.getIntProp(10, 0);
            if (var3 != 71 && var43 != 0) {
               this.addIndexOp(-21, var29);
               this.addUint8(var43);
               this.addUint8(var3 == 30 ? 1 : 0);
               this.addUint16(this.lineNumber & 65535);
            } else {
               if (var3 == 38 && (var2 & 1) != 0 && !this.compilerEnv.isGenerateDebugInfo() && !this.itsInTryFlag) {
                  var3 = -55;
               }

               this.addIndexOp(var3, var29);
            }

            if (var3 == 30) {
               this.stackChange(-var29);
            } else {
               this.stackChange(-1 - var29);
            }

            if (var29 > this.itsData.itsMaxCalleeArgs) {
               this.itsData.itsMaxCalleeArgs = var29;
            }
            break;
         case 31:
            boolean var28 = var4.getType() == 49;
            this.visitExpression(var4, 0);
            var4 = var4.getNext();
            this.visitExpression(var4, 0);
            if (var28) {
               this.addIcode(0);
            } else {
               this.addToken(31);
            }

            this.stackChange(-1);
            break;
         case 33:
         case 34:
            this.visitExpression(var4, 0);
            var4 = var4.getNext();
            this.addStringOp(var3, var4.getString());
            break;
         case 35:
         case 143:
            this.visitExpression(var4, 0);
            var4 = var4.getNext();
            String var42 = var4.getString();
            var4 = var4.getNext();
            if (var3 == 143) {
               this.addIcode(-1);
               this.stackChange(1);
               this.addStringOp(33, var42);
               this.stackChange(-1);
            }

            this.visitExpression(var4, 0);
            this.addStringOp(35, var42);
            this.stackChange(-1);
            break;
         case 37:
         case 144:
            this.visitExpression(var4, 0);
            var4 = var4.getNext();
            this.visitExpression(var4, 0);
            var4 = var4.getNext();
            if (var3 == 144) {
               this.addIcode(-2);
               this.stackChange(2);
               this.addToken(36);
               this.stackChange(-1);
               this.stackChange(-1);
            }

            this.visitExpression(var4, 0);
            this.addToken(37);
            this.stackChange(-2);
            break;
         case 39:
         case 41:
         case 49:
            this.addStringOp(var3, var1.getString());
            this.stackChange(1);
            break;
         case 40:
            double var41 = var1.getDouble();
            int var47 = (int)var41;
            if (var47 == var41) {
               if (var47 == 0) {
                  this.addIcode(-51);
                  if (1.0 / var41 < 0.0) {
                     this.addToken(29);
                  }
               } else if (var47 == 1) {
                  this.addIcode(-52);
               } else if ((short)var47 == var47) {
                  this.addIcode(-27);
                  this.addUint16(var47 & 65535);
               } else {
                  this.addIcode(-28);
                  this.addInt(var47);
               }
            } else {
               int var10 = this.getDoubleIndex(var41);
               this.addIndexOp(40, var10);
            }

            this.stackChange(1);
            break;
         case 42:
         case 43:
         case 44:
         case 45:
         case 64:
            this.addToken(var3);
            this.stackChange(1);
            break;
         case 48:
            int var40 = var1.getExistingIntProp(4);
            this.addIndexOp(48, var40);
            this.stackChange(1);
            break;
         case 50:
         case 51:
         case 57:
         case 58:
         case 59:
         case 60:
         case 61:
         case 65:
         case 84:
         case 85:
         case 86:
         case 87:
         case 88:
         case 89:
         case 90:
         case 91:
         case 93:
         case 94:
         case 95:
         case 96:
         case 97:
         case 98:
         case 99:
         case 100:
         case 101:
         case 102:
         case 103:
         case 104:
         case 105:
         case 107:
         case 112:
         case 114:
         case 115:
         case 116:
         case 117:
         case 118:
         case 119:
         case 120:
         case 121:
         case 122:
         case 123:
         case 124:
         case 125:
         case 126:
         case 127:
         case 128:
         case 129:
         case 131:
         case 132:
         case 133:
         case 134:
         case 135:
         case 136:
         case 137:
         case 138:
         case 139:
         case 140:
         case 145:
         case 147:
         case 148:
         case 149:
         case 151:
         case 152:
         case 153:
         case 154:
         case 155:
         case 156:
         case 157:
         case 158:
         case 162:
         case 164:
         case 165:
         case 166:
         case 167:
         case 168:
         default:
            throw badTree(var1);
         case 54:
            int var27 = getLocalBlockRef(var1);
            this.addIndexOp(54, var27);
            this.stackChange(1);
            break;
         case 55:
            if (this.itsData.itsNeedsActivation) {
               Kit.codeBug();
            }

            int var39 = this.scriptOrFn.getIndexForNameNode(var1);
            this.addVarOp(55, var39);
            this.stackChange(1);
            break;
         case 56:
            if (this.itsData.itsNeedsActivation) {
               Kit.codeBug();
            }

            int var38 = this.scriptOrFn.getIndexForNameNode(var4);
            var4 = var4.getNext();
            this.visitExpression(var4, 0);
            this.addVarOp(56, var38);
            break;
         case 62:
         case 63:
            this.addIndexOp(var3, getLocalBlockRef(var1));
            this.stackChange(1);
            break;
         case 66:
         case 67:
            this.visitLiteral(var1, var4);
            break;
         case 68:
         case 70:
            this.visitExpression(var4, 0);
            this.addToken(var3);
            break;
         case 69:
         case 146:
            this.visitExpression(var4, 0);
            var4 = var4.getNext();
            if (var3 == 146) {
               this.addIcode(-1);
               this.stackChange(1);
               this.addToken(68);
               this.stackChange(-1);
            }

            this.visitExpression(var4, 0);
            this.addToken(69);
            this.stackChange(-1);
            break;
         case 72:
            this.visitExpression(var4, 0);
            this.addStringOp(var3, (String)var1.getProp(17));
            break;
         case 73:
         case 169:
            if (var4 != null) {
               this.visitExpression(var4, 0);
            } else {
               this.addIcode(-50);
               this.stackChange(1);
            }

            if (var3 == 73) {
               this.addToken(73);
            } else {
               this.addIcode(-66);
            }

            this.addUint16(var1.getLineno() & 65535);
            break;
         case 76:
         case 77:
         case 78:
            this.visitExpression(var4, 0);
            this.addToken(var3);
            break;
         case 79:
         case 80:
         case 81:
         case 82:
            int var37 = var1.getIntProp(16, 0);
            int var46 = 0;

            do {
               this.visitExpression(var4, 0);
               var46++;
               var4 = var4.getNext();
            } while (var4 != null);

            this.addIndexOp(var3, var37);
            this.stackChange(1 - var46);
            break;
         case 83:
            this.addBigInt(var1.getBigInt());
            this.stackChange(1);
            break;
         case 92:
            for (Node var26 = var1.getLastChild(); var4 != var26; var4 = var4.getNext()) {
               this.visitExpression(var4, 0);
               this.addIcode(-4);
               this.stackChange(-1);
            }

            this.visitExpression(var4, var2 & 1);
            break;
         case 106:
            Node var25 = var4.getNext();
            Node var36 = var25.getNext();
            this.visitExpression(var4, 0);
            int var45 = this.iCodeTop;
            this.addGotoOp(7);
            this.stackChange(-1);
            this.visitExpression(var25, var2 & 1);
            int var9 = this.iCodeTop;
            this.addGotoOp(5);
            this.resolveForwardGoto(var45);
            this.stackDepth = var5;
            this.visitExpression(var36, var2 & 1);
            this.resolveForwardGoto(var9);
            break;
         case 108:
         case 109:
            this.visitExpression(var4, 0);
            this.addIcode(-1);
            this.stackChange(1);
            int var24 = this.iCodeTop;
            int var35 = var3 == 109 ? 7 : 6;
            this.addGotoOp(var35);
            this.stackChange(-1);
            this.addIcode(-4);
            this.stackChange(-1);
            var4 = var4.getNext();
            this.visitExpression(var4, var2 & 1);
            this.resolveForwardGoto(var24);
            break;
         case 110:
         case 111:
            this.visitIncDec(var1, var4);
            break;
         case 113:
            int var6 = var1.getExistingIntProp(1);
            FunctionNode var34 = this.scriptOrFn.getFunctionNode(var6);
            if (var34.getFunctionType() != 2 && var34.getFunctionType() != 4) {
               throw Kit.codeBug();
            }

            this.addIndexOp(-19, var6);
            this.stackChange(1);
            break;
         case 141:
            int var33 = -1;
            if (this.itsInFunctionFlag && !this.itsData.itsNeedsActivation) {
               var33 = this.scriptOrFn.getIndexForNameNode(var1);
            }

            if (var33 == -1) {
               this.addStringOp(-14, var1.getString());
               this.stackChange(1);
            } else {
               this.addVarOp(55, var33);
               this.stackChange(1);
               this.addToken(32);
            }
            break;
         case 142:
            this.stackChange(1);
            break;
         case 150:
            this.updateLineNumber(var1);
            this.visitExpression(var4, 0);
            this.addIcode(-53);
            this.stackChange(-1);
            int var32 = this.iCodeTop;
            this.visitExpression(var4.getNext(), 0);
            this.addBackwardGoto(-54, var32);
            break;
         case 159:
            String var31 = var4.getString();
            this.visitExpression(var4, 0);
            var4 = var4.getNext();
            this.visitExpression(var4, 0);
            this.addStringOp(-59, var31);
            this.stackChange(-1);
            break;
         case 160:
            if (this.itsData.itsNeedsActivation) {
               Kit.codeBug();
            }

            int var30 = this.scriptOrFn.getIndexForNameNode(var4);
            var4 = var4.getNext();
            this.visitExpression(var4, 0);
            this.addVarOp(160, var30);
            break;
         case 161:
            this.visitArrayComprehension(var1, var4, var4.getNext());
            break;
         case 163:
            Node var7 = var1.getFirstChild();
            Node var8 = var7.getNext();
            this.visitExpression(var7.getFirstChild(), 0);
            this.addToken(2);
            this.stackChange(-1);
            this.visitExpression(var8.getFirstChild(), 0);
            this.addToken(3);
            break;
         case 170:
            this.visitTemplateLiteral(var1);
      }

      if (var5 + 1 != this.stackDepth) {
         Kit.codeBug();
      }
   }

   private void generateCallFunAndThis(Node var1) {
      int var2 = var1.getType();
      switch (var2) {
         case 33:
         case 36:
            Node var6 = var1.getFirstChild();
            this.visitExpression(var6, 0);
            Node var4 = var6.getNext();
            if (var2 == 33) {
               String var5 = var4.getString();
               this.addStringOp(-16, var5);
               this.stackChange(1);
            } else {
               this.visitExpression(var4, 0);
               this.addIcode(-17);
            }
            break;
         case 39:
            String var3 = var1.getString();
            this.addStringOp(-15, var3);
            this.stackChange(2);
            break;
         default:
            this.visitExpression(var1, 0);
            this.addIcode(-18);
            this.stackChange(1);
      }
   }

   private void visitIncDec(Node var1, Node var2) {
      int var3 = var1.getExistingIntProp(13);
      int var4 = var2.getType();
      switch (var4) {
         case 33:
            Node var10 = var2.getFirstChild();
            this.visitExpression(var10, 0);
            String var11 = var10.getNext().getString();
            this.addStringOp(-9, var11);
            this.addUint8(var3);
            break;
         case 36:
            Node var9 = var2.getFirstChild();
            this.visitExpression(var9, 0);
            Node var6 = var9.getNext();
            this.visitExpression(var6, 0);
            this.addIcode(-10);
            this.addUint8(var3);
            this.stackChange(-1);
            break;
         case 39:
            String var8 = var2.getString();
            this.addStringOp(-8, var8);
            this.addUint8(var3);
            this.stackChange(1);
            break;
         case 55:
            if (this.itsData.itsNeedsActivation) {
               Kit.codeBug();
            }

            int var7 = this.scriptOrFn.getIndexForNameNode(var2);
            this.addVarOp(-7, var7);
            this.addUint8(var3);
            this.stackChange(1);
            break;
         case 68:
            Node var5 = var2.getFirstChild();
            this.visitExpression(var5, 0);
            this.addIcode(-11);
            this.addUint8(var3);
            break;
         default:
            throw badTree(var1);
      }
   }

   private void visitLiteral(Node var1, Node var2) {
      int var3 = var1.getType();
      Object[] var5 = null;
      int var4;
      if (var3 == 66) {
         var4 = 0;

         for (Node var6 = var2; var6 != null; var6 = var6.getNext()) {
            var4++;
         }
      } else {
         if (var3 != 67) {
            throw badTree(var1);
         }

         var5 = (Object[])var1.getProp(12);
         var4 = var5 == null ? 0 : var5.length;
      }

      this.addIndexOp(-29, var4);
      this.stackChange(2);

      while (var2 != null) {
         int var8 = var2.getType();
         if (var8 == 155) {
            this.visitExpression(var2.getFirstChild(), 0);
            this.addIcode(-57);
         } else if (var8 == 156) {
            this.visitExpression(var2.getFirstChild(), 0);
            this.addIcode(-58);
         } else if (var8 == 167) {
            this.visitExpression(var2.getFirstChild(), 0);
            this.addIcode(-30);
         } else {
            this.visitExpression(var2, 0);
            this.addIcode(-30);
         }

         this.stackChange(-1);
         var2 = var2.getNext();
      }

      if (var3 == 66) {
         int[] var9 = (int[])var1.getProp(11);
         if (var9 == null) {
            this.addToken(66);
         } else {
            int var7 = this.literalIds.size();
            this.literalIds.add(var9);
            this.addIndexOp(-31, var7);
         }
      } else {
         int var10 = this.literalIds.size();
         this.literalIds.add(var5);
         this.addIndexOp(67, var10);
      }

      this.stackChange(-1);
   }

   private void visitTemplateLiteral(Node var1) {
      int var2 = var1.getExistingIntProp(28);
      this.addIndexOp(-74, var2);
      this.stackChange(1);
   }

   private void visitArrayComprehension(Node var1, Node var2, Node var3) {
      this.visitStatement(var2, this.stackDepth);
      this.visitExpression(var3, 0);
   }

   private static int getLocalBlockRef(Node var0) {
      Node var1 = (Node)var0.getProp(3);
      return var1.getExistingIntProp(2);
   }

   private int getTargetLabel(Node var1) {
      int var2 = var1.labelId();
      if (var2 != -1) {
         return var2;
      }

      var2 = this.labelTableTop;
      if (this.labelTable == null || var2 == this.labelTable.length) {
         if (this.labelTable == null) {
            this.labelTable = new int[32];
         } else {
            int[] var3 = new int[this.labelTable.length * 2];
            System.arraycopy(this.labelTable, 0, var3, 0, var2);
            this.labelTable = var3;
         }
      }

      this.labelTableTop = var2 + 1;
      this.labelTable[var2] = -1;
      var1.labelId(var2);
      return var2;
   }

   private void markTargetLabel(Node var1) {
      int var2 = this.getTargetLabel(var1);
      if (this.labelTable[var2] != -1) {
         Kit.codeBug();
      }

      this.labelTable[var2] = this.iCodeTop;
   }

   private void addGoto(Node var1, int var2) {
      int var3 = this.getTargetLabel(var1);
      if (var3 >= this.labelTableTop) {
         Kit.codeBug();
      }

      int var4 = this.labelTable[var3];
      if (var4 != -1) {
         this.addBackwardGoto(var2, var4);
      } else {
         int var5 = this.iCodeTop;
         this.addGotoOp(var2);
         int var6 = this.fixupTableTop;
         if (this.fixupTable == null || var6 == this.fixupTable.length) {
            if (this.fixupTable == null) {
               this.fixupTable = new long[40];
            } else {
               long[] var7 = new long[this.fixupTable.length * 2];
               System.arraycopy(this.fixupTable, 0, var7, 0, var6);
               this.fixupTable = var7;
            }
         }

         this.fixupTableTop = var6 + 1;
         this.fixupTable[var6] = (long)var3 << 32 | var5;
      }
   }

   private void fixLabelGotos() {
      for (int var1 = 0; var1 < this.fixupTableTop; var1++) {
         long var2 = this.fixupTable[var1];
         int var4 = (int)(var2 >> 32);
         int var5 = (int)var2;
         int var6 = this.labelTable[var4];
         if (var6 == -1) {
            throw Kit.codeBug();
         }

         this.resolveGoto(var5, var6);
      }

      this.fixupTableTop = 0;
   }

   private void addBackwardGoto(int var1, int var2) {
      int var3 = this.iCodeTop;
      if (var3 <= var2) {
         throw Kit.codeBug();
      }

      this.addGotoOp(var1);
      this.resolveGoto(var3, var2);
   }

   private void resolveForwardGoto(int var1) {
      if (this.iCodeTop < var1 + 3) {
         throw Kit.codeBug();
      }

      this.resolveGoto(var1, this.iCodeTop);
   }

   private void resolveGoto(int var1, int var2) {
      int var3 = var2 - var1;
      if (0 <= var3 && var3 <= 2) {
         throw Kit.codeBug();
      }

      int var4 = var1 + 1;
      if (var3 != (short)var3) {
         if (this.itsData.longJumps == null) {
            this.itsData.longJumps = new UintMap();
         }

         this.itsData.longJumps.put(var4, var2);
         var3 = 0;
      }

      byte[] var5 = this.itsData.itsICode;
      var5[var4] = (byte)(var3 >> 8);
      var5[var4 + 1] = (byte)var3;
   }

   private void addToken(int var1) {
      if (!Icode.validTokenCode(var1)) {
         throw Kit.codeBug();
      }

      this.addUint8(var1);
   }

   private void addIcode(int var1) {
      if (!Icode.validIcode(var1)) {
         throw Kit.codeBug();
      }

      this.addUint8(var1 & 0xFF);
   }

   private void addUint8(int var1) {
      if ((var1 & -256) != 0) {
         throw Kit.codeBug();
      }

      byte[] var2 = this.itsData.itsICode;
      int var3 = this.iCodeTop;
      if (var3 == var2.length) {
         var2 = this.increaseICodeCapacity(1);
      }

      var2[var3] = (byte)var1;
      this.iCodeTop = var3 + 1;
   }

   private void addUint16(int var1) {
      if ((var1 & -65536) != 0) {
         throw Kit.codeBug();
      }

      byte[] var2 = this.itsData.itsICode;
      int var3 = this.iCodeTop;
      if (var3 + 2 > var2.length) {
         var2 = this.increaseICodeCapacity(2);
      }

      var2[var3] = (byte)(var1 >>> 8);
      var2[var3 + 1] = (byte)var1;
      this.iCodeTop = var3 + 2;
   }

   private void addInt(int var1) {
      byte[] var2 = this.itsData.itsICode;
      int var3 = this.iCodeTop;
      if (var3 + 4 > var2.length) {
         var2 = this.increaseICodeCapacity(4);
      }

      var2[var3] = (byte)(var1 >>> 24);
      var2[var3 + 1] = (byte)(var1 >>> 16);
      var2[var3 + 2] = (byte)(var1 >>> 8);
      var2[var3 + 3] = (byte)var1;
      this.iCodeTop = var3 + 4;
   }

   private int getDoubleIndex(double var1) {
      int var3 = this.doubleTableTop;
      if (var3 == 0) {
         this.itsData.itsDoubleTable = new double[64];
      } else if (this.itsData.itsDoubleTable.length == var3) {
         double[] var4 = new double[var3 * 2];
         System.arraycopy(this.itsData.itsDoubleTable, 0, var4, 0, var3);
         this.itsData.itsDoubleTable = var4;
      }

      this.itsData.itsDoubleTable[var3] = var1;
      this.doubleTableTop = var3 + 1;
      return var3;
   }

   private void addGotoOp(int var1) {
      byte[] var2 = this.itsData.itsICode;
      int var3 = this.iCodeTop;
      if (var3 + 3 > var2.length) {
         var2 = this.increaseICodeCapacity(3);
      }

      var2[var3] = (byte)var1;
      this.iCodeTop = var3 + 1 + 2;
   }

   private void addVarOp(int var1, int var2) {
      switch (var1) {
         case 55:
         case 56:
            if (var2 < 128) {
               this.addIcode(var1 == 55 ? -48 : -49);
               this.addUint8(var2);
               return;
            }
         case -7:
            this.addIndexOp(var1, var2);
            return;
         case 160:
            if (var2 < 128) {
               this.addIcode(-61);
               this.addUint8(var2);
               return;
            }

            this.addIndexOp(-60, var2);
            return;
         default:
            throw Kit.codeBug();
      }
   }

   private void addStringOp(int var1, String var2) {
      this.addStringPrefix(var2);
      if (Icode.validIcode(var1)) {
         this.addIcode(var1);
      } else {
         this.addToken(var1);
      }
   }

   private void addIndexOp(int var1, int var2) {
      this.addIndexPrefix(var2);
      if (Icode.validIcode(var1)) {
         this.addIcode(var1);
      } else {
         this.addToken(var1);
      }
   }

   private void addStringPrefix(String var1) {
      int var2 = this.strings.get(var1, -1);
      if (var2 == -1) {
         var2 = this.strings.size();
         this.strings.put(var1, var2);
      }

      if (var2 < 4) {
         this.addIcode(-41 - var2);
      } else if (var2 <= 255) {
         this.addIcode(-45);
         this.addUint8(var2);
      } else if (var2 <= 65535) {
         this.addIcode(-46);
         this.addUint16(var2);
      } else {
         this.addIcode(-47);
         this.addInt(var2);
      }
   }

   private void addBigInt(BigInteger var1) {
      int var2 = this.bigInts.get(var1, -1);
      if (var2 == -1) {
         var2 = this.bigInts.size();
         this.bigInts.put(var1, var2);
      }

      if (var2 < 4) {
         this.addIcode(-67 - var2);
      } else if (var2 <= 255) {
         this.addIcode(-71);
         this.addUint8(var2);
      } else if (var2 <= 65535) {
         this.addIcode(-72);
         this.addUint16(var2);
      } else {
         this.addIcode(-73);
         this.addInt(var2);
      }

      this.addToken(83);
   }

   private void addIndexPrefix(int var1) {
      if (var1 < 0) {
         Kit.codeBug();
      }

      if (var1 < 6) {
         this.addIcode(-32 - var1);
      } else if (var1 <= 255) {
         this.addIcode(-38);
         this.addUint8(var1);
      } else if (var1 <= 65535) {
         this.addIcode(-39);
         this.addUint16(var1);
      } else {
         this.addIcode(-40);
         this.addInt(var1);
      }
   }

   private void addExceptionHandler(int var1, int var2, int var3, boolean var4, int var5, int var6) {
      int var7 = this.exceptionTableTop;
      int[] var8 = this.itsData.itsExceptionTable;
      if (var8 == null) {
         if (var7 != 0) {
            Kit.codeBug();
         }

         var8 = new int[12];
         this.itsData.itsExceptionTable = var8;
      } else if (var8.length == var7) {
         var8 = new int[var8.length * 2];
         System.arraycopy(this.itsData.itsExceptionTable, 0, var8, 0, var7);
         this.itsData.itsExceptionTable = var8;
      }

      var8[var7 + 0] = var1;
      var8[var7 + 1] = var2;
      var8[var7 + 2] = var3;
      var8[var7 + 3] = var4 ? 1 : 0;
      var8[var7 + 4] = var5;
      var8[var7 + 5] = var6;
      this.exceptionTableTop = var7 + 6;
   }

   private byte[] increaseICodeCapacity(int var1) {
      int var2 = this.itsData.itsICode.length;
      int var3 = this.iCodeTop;
      if (var3 + var1 <= var2) {
         throw Kit.codeBug();
      }

      var2 *= 2;
      if (var3 + var1 > var2) {
         var2 = var3 + var1;
      }

      byte[] var4 = new byte[var2];
      System.arraycopy(this.itsData.itsICode, 0, var4, 0, var3);
      this.itsData.itsICode = var4;
      return var4;
   }

   private void stackChange(int var1) {
      if (var1 <= 0) {
         this.stackDepth += var1;
      } else {
         int var2 = this.stackDepth + var1;
         if (var2 > this.itsData.itsMaxStack) {
            this.itsData.itsMaxStack = var2;
         }

         this.stackDepth = var2;
      }
   }

   private int allocLocal() {
      int var1 = this.localTop++;
      if (this.localTop > this.itsData.itsMaxLocals) {
         this.itsData.itsMaxLocals = this.localTop;
      }

      return var1;
   }

   private void releaseLocal(int var1) {
      this.localTop--;
      if (var1 != this.localTop) {
         Kit.codeBug();
      }
   }
}
