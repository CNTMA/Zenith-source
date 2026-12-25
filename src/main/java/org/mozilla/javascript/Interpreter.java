package org.mozilla.javascript;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import org.mozilla.javascript.ast.ScriptNode;
import org.mozilla.javascript.debug.DebugFrame;

public final class Interpreter extends Icode implements Evaluator {
   InterpreterData itsData;
   static final int EXCEPTION_TRY_START_SLOT = 0;
   static final int EXCEPTION_TRY_END_SLOT = 1;
   static final int EXCEPTION_HANDLER_SLOT = 2;
   static final int EXCEPTION_TYPE_SLOT = 3;
   static final int EXCEPTION_LOCAL_SLOT = 4;
   static final int EXCEPTION_SCOPE_SLOT = 5;
   static final int EXCEPTION_SLOT_SIZE = 6;

   private static boolean compareIdata(InterpreterData var0, InterpreterData var1) {
      return var0 == var1 || Objects.equals(getEncodedSource(var0), getEncodedSource(var1));
   }

   private static Interpreter.CallFrame captureFrameForGenerator(Interpreter.CallFrame var0) {
      var0.frozen = true;
      Interpreter.CallFrame var1 = var0.cloneFrozen();
      var0.frozen = false;
      var1.parentFrame = null;
      var1.frameIndex = 0;
      return var1;
   }

   @Override
   public Object compile(CompilerEnvirons var1, ScriptNode var2, String var3, boolean var4) {
      CodeGenerator var5 = new CodeGenerator();
      this.itsData = var5.compile(var1, var2, var3, var4);
      return this.itsData;
   }

   @Override
   public Script createScriptObject(Object var1, Object var2) {
      if (var1 != this.itsData) {
         Kit.codeBug();
      }

      return InterpretedFunction.createScript(this.itsData, var2);
   }

   @Override
   public void setEvalScriptFlag(Script var1) {
      ((InterpretedFunction)var1).idata.evalScriptFlag = true;
   }

   @Override
   public Function createFunctionObject(Context var1, Scriptable var2, Object var3, Object var4) {
      if (var3 != this.itsData) {
         Kit.codeBug();
      }

      return InterpretedFunction.createFunction(var1, var2, this.itsData, var4);
   }

   private static int getShort(byte[] var0, int var1) {
      return var0[var1] << 8 | var0[var1 + 1] & 0xFF;
   }

   private static int getIndex(byte[] var0, int var1) {
      return (var0[var1] & 0xFF) << 8 | var0[var1 + 1] & 0xFF;
   }

   private static int getInt(byte[] var0, int var1) {
      return var0[var1] << 24 | (var0[var1 + 1] & 0xFF) << 16 | (var0[var1 + 2] & 0xFF) << 8 | var0[var1 + 3] & 0xFF;
   }

   private static int getExceptionHandler(Interpreter.CallFrame var0, boolean var1) {
      int[] var2 = var0.idata.itsExceptionTable;
      if (var2 == null) {
         return -1;
      }

      int var3 = var0.pc - 1;
      byte var4 = -1;
      int var5 = 0;
      int var6 = 0;

      for (byte var7 = 0; var7 != var2.length; var7 += 6) {
         int var8 = var2[var7 + 0];
         int var9 = var2[var7 + 1];
         if (var8 <= var3 && var3 < var9 && (!var1 || var2[var7 + 3] == 1)) {
            if (var4 >= 0) {
               if (var6 < var9) {
                  continue;
               }

               if (var5 > var8) {
                  Kit.codeBug();
               }

               if (var6 == var9) {
                  Kit.codeBug();
               }
            }

            var4 = var7;
            var5 = var8;
            var6 = var9;
         }
      }

      return var4;
   }

   static void dumpICode(InterpreterData var0) {
   }

   private static int bytecodeSpan(int var0) {
      switch (var0) {
         case -66:
         case -65:
         case -63:
         case -62:
         case 50:
         case 73:
            return 3;
         case -64:
         case -60:
         case -59:
         case -58:
         case -57:
         case -56:
         case -55:
         case -53:
         case -52:
         case -51:
         case -50:
         case -44:
         case -43:
         case -42:
         case -41:
         case -37:
         case -36:
         case -35:
         case -34:
         case -33:
         case -32:
         case -31:
         case -30:
         case -29:
         case -25:
         case -24:
         case -22:
         case -20:
         case -19:
         case -18:
         case -17:
         case -16:
         case -15:
         case -14:
         case -13:
         case -12:
         case -5:
         case -4:
         case -3:
         case -2:
         case -1:
         case 0:
         case 1:
         case 2:
         case 3:
         case 4:
         case 8:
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
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 42:
         case 43:
         case 44:
         case 45:
         case 46:
         case 47:
         case 48:
         case 49:
         case 51:
         case 52:
         case 53:
         case 54:
         case 55:
         case 56:
         case 58:
         case 59:
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 65:
         case 66:
         case 67:
         case 68:
         case 69:
         case 70:
         case 71:
         case 72:
         default:
            if (!validBytecode(var0)) {
               throw Kit.codeBug();
            }

            return 1;
         case -61:
         case -49:
         case -48:
            return 2;
         case -54:
         case -23:
         case -6:
         case 5:
         case 6:
         case 7:
            return 3;
         case -47:
            return 5;
         case -46:
            return 3;
         case -45:
            return 2;
         case -40:
            return 5;
         case -39:
            return 3;
         case -38:
            return 2;
         case -28:
            return 5;
         case -27:
            return 3;
         case -26:
            return 3;
         case -21:
            return 5;
         case -11:
         case -10:
         case -9:
         case -8:
         case -7:
            return 2;
         case 57:
            return 2;
      }
   }

   static int[] getLineNumbers(InterpreterData var0) {
      UintMap var1 = new UintMap();
      byte[] var2 = var0.itsICode;
      int var3 = var2.length;
      int var4 = 0;

      while (var4 != var3) {
         byte var5 = var2[var4];
         int var6 = bytecodeSpan(var5);
         if (var5 == -26) {
            if (var6 != 3) {
               Kit.codeBug();
            }

            int var7 = getIndex(var2, var4 + 1);
            var1.put(var7, 0);
         }

         var4 += var6;
      }

      return var1.getKeys();
   }

   @Override
   public void captureStackInfo(RhinoException var1) {
      Context var2 = Context.getCurrentContext();
      if (var2 != null && var2.lastInterpreterFrame != null) {
         Interpreter.CallFrame[] var3;
         if (var2.previousInterpreterInvocations != null && var2.previousInterpreterInvocations.size() != 0) {
            int var4 = var2.previousInterpreterInvocations.size();
            if (var2.previousInterpreterInvocations.peek() == var2.lastInterpreterFrame) {
               var4--;
            }

            var3 = new Interpreter.CallFrame[var4 + 1];
            var2.previousInterpreterInvocations.toArray(var3);
         } else {
            var3 = new Interpreter.CallFrame[1];
         }

         var3[var3.length - 1] = (Interpreter.CallFrame)var2.lastInterpreterFrame;
         int var9 = 0;

         for (int var5 = 0; var5 != var3.length; var5++) {
            var9 += 1 + var3[var5].frameIndex;
         }

         int[] var10 = new int[var9];
         int var6 = var9;
         int var7 = var3.length;

         while (var7 != 0) {
            for (Interpreter.CallFrame var8 = var3[--var7]; var8 != null; var8 = var8.parentFrame) {
               var10[--var6] = var8.pcSourceLineStart;
            }
         }

         if (var6 != 0) {
            Kit.codeBug();
         }

         var1.interpreterStackInfo = var3;
         var1.interpreterLineData = var10;
      } else {
         var1.interpreterStackInfo = null;
         var1.interpreterLineData = null;
      }
   }

   @Override
   public String getSourcePositionFromStack(Context var1, int[] var2) {
      Interpreter.CallFrame var3 = (Interpreter.CallFrame)var1.lastInterpreterFrame;
      InterpreterData var4 = var3.idata;
      if (var3.pcSourceLineStart >= 0) {
         var2[0] = getIndex(var4.itsICode, var3.pcSourceLineStart);
      } else {
         var2[0] = 0;
      }

      return var4.itsSourceFile;
   }

   @Override
   public String getPatchedStack(RhinoException var1, String var2) {
      String var3 = "org.mozilla.javascript.Interpreter.interpretLoop";
      StringBuilder var4 = new StringBuilder(var2.length() + 1000);
      String var5 = SecurityUtilities.getSystemProperty("line.separator");
      Interpreter.CallFrame[] var6 = (Interpreter.CallFrame[])var1.interpreterStackInfo;
      int[] var7 = var1.interpreterLineData;
      int var8 = var6.length;
      int var9 = var7.length;
      int var10 = 0;

      while (var8 != 0) {
         var8--;
         int var11 = var2.indexOf(var3, var10);
         if (var11 < 0) {
            break;
         }

         for (var11 += var3.length(); var11 != var2.length(); var11++) {
            char var12 = var2.charAt(var11);
            if (var12 == '\n' || var12 == '\r') {
               break;
            }
         }

         var4.append(var2, var10, var11);
         var10 = var11;

         for (Interpreter.CallFrame var16 = var6[var8]; var16 != null; var16 = var16.parentFrame) {
            if (var9 == 0) {
               Kit.codeBug();
            }

            var9--;
            InterpreterData var13 = var16.idata;
            var4.append(var5);
            var4.append("\tat script");
            if (var13.itsName != null && var13.itsName.length() != 0) {
               var4.append('.');
               var4.append(var13.itsName);
            }

            var4.append('(');
            var4.append(var13.itsSourceFile);
            int var14 = var7[var9];
            if (var14 >= 0) {
               var4.append(':');
               var4.append(getIndex(var13.itsICode, var14));
            }

            var4.append(')');
         }
      }

      var4.append(var2.substring(var10));
      return var4.toString();
   }

   @Override
   public List<String> getScriptStack(RhinoException var1) {
      ScriptStackElement[][] var2 = this.getScriptStackElements(var1);
      ArrayList var3 = new ArrayList(var2.length);
      String var4 = SecurityUtilities.getSystemProperty("line.separator");

      for (ScriptStackElement[] var8 : var2) {
         StringBuilder var9 = new StringBuilder();

         for (ScriptStackElement var13 : var8) {
            var13.renderJavaStyle(var9);
            var9.append(var4);
         }

         var3.add(var9.toString());
      }

      return var3;
   }

   public ScriptStackElement[][] getScriptStackElements(RhinoException var1) {
      if (var1.interpreterStackInfo == null) {
         return (ScriptStackElement[][])null;
      }

      ArrayList var2 = new ArrayList();
      Interpreter.CallFrame[] var3 = (Interpreter.CallFrame[])var1.interpreterStackInfo;
      int[] var4 = var1.interpreterLineData;
      int var5 = var3.length;
      int var6 = var4.length;

      while (var5 != 0) {
         Interpreter.CallFrame var7 = var3[--var5];
         ArrayList var8 = new ArrayList();

         while (var7 != null) {
            if (var6 == 0) {
               Kit.codeBug();
            }

            var6--;
            InterpreterData var9 = var7.idata;
            String var10 = var9.itsSourceFile;
            String var11 = null;
            int var12 = -1;
            int var13 = var4[var6];
            if (var13 >= 0) {
               var12 = getIndex(var9.itsICode, var13);
            }

            if (var9.itsName != null && var9.itsName.length() != 0) {
               var11 = var9.itsName;
            }

            var7 = var7.parentFrame;
            var8.add(new ScriptStackElement(var10, var11, var12));
         }

         var2.add(var8.toArray(new ScriptStackElement[0]));
      }

      return var2.toArray(new ScriptStackElement[var2.size()][]);
   }

   static String getEncodedSource(InterpreterData var0) {
      return var0.encodedSource == null ? null : var0.encodedSource.substring(var0.encodedSourceStart, var0.encodedSourceEnd);
   }

   private static void initFunction(Context var0, Scriptable var1, InterpretedFunction var2, int var3) {
      InterpretedFunction var4 = InterpretedFunction.createFunction(var0, var1, var2, var3);
      ScriptRuntime.initFunction(var0, var1, var4, var4.idata.itsFunctionType, var2.idata.evalScriptFlag);
   }

   static Object interpret(InterpretedFunction var0, Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      if (!ScriptRuntime.hasTopCall(var1)) {
         Kit.codeBug();
      }

      if (var1.interpreterSecurityDomain != var0.securityDomain) {
         Object var10 = var1.interpreterSecurityDomain;
         var1.interpreterSecurityDomain = var0.securityDomain;

         try {
            return var0.securityController.callWithDomain(var0.securityDomain, var1, var0, var2, var3, var4);
         } finally {
            var1.interpreterSecurityDomain = var10;
         }
      } else {
         Interpreter.CallFrame var5 = initFrame(var1, var2, var3, var4, null, 0, var4.length, var0, null);
         var5.isContinuationsTopFrame = var1.isContinuationsTopCall;
         var1.isContinuationsTopCall = false;
         return interpretLoop(var1, var5, null);
      }
   }

   public static Object resumeGenerator(Context var0, Scriptable var1, int var2, Object var3, Object var4) {
      Interpreter.CallFrame var5 = (Interpreter.CallFrame)var3;
      Interpreter.GeneratorState var6 = new Interpreter.GeneratorState(var2, var4);
      if (var2 == 2) {
         try {
            return interpretLoop(var0, var5, var6);
         } catch (RuntimeException var8) {
            if (var8 != var4) {
               throw var8;
            } else {
               return Undefined.instance;
            }
         }
      } else {
         Object var7 = interpretLoop(var0, var5, var6);
         if (var6.returnedException != null) {
            throw var6.returnedException;
         } else {
            return var7;
         }
      }
   }

   public static Object restartContinuation(NativeContinuation var0, Context var1, Scriptable var2, Object[] var3) {
      if (!ScriptRuntime.hasTopCall(var1)) {
         return ScriptRuntime.doTopCall(var0, var1, var2, null, var3, var1.isTopLevelStrict);
      }

      Object var4;
      if (var3.length == 0) {
         var4 = Undefined.instance;
      } else {
         var4 = var3[0];
      }

      Interpreter.CallFrame var5 = (Interpreter.CallFrame)var0.getImplementation();
      if (var5 == null) {
         return var4;
      }

      Interpreter.ContinuationJump var6 = new Interpreter.ContinuationJump(var0, null);
      var6.result = var4;
      return interpretLoop(var1, null, var6);
   }

   private static Object interpretLoop(Context var0, Interpreter.CallFrame var1, Object var2) {
      UniqueTag var3 = UniqueTag.DOUBLE_MARK;
      Object var4 = Undefined.instance;
      boolean var5 = var0.instructionThreshold != 0;
      byte var6 = 100;
      byte var7 = 100;
      String var8 = null;
      BigInteger var9 = null;
      int var10 = -1;
      if (var0.lastInterpreterFrame != null) {
         if (var0.previousInterpreterInvocations == null) {
            var0.previousInterpreterInvocations = new ObjArray();
         }

         var0.previousInterpreterInvocations.push(var0.lastInterpreterFrame);
      }

      Interpreter.GeneratorState var11 = null;
      if (var2 != null) {
         if (var2 instanceof Interpreter.GeneratorState) {
            var11 = (Interpreter.GeneratorState)var2;
            enterFrame(var0, var1, ScriptRuntime.emptyArgs, true);
            var2 = null;
         } else if (!(var2 instanceof Interpreter.ContinuationJump)) {
            Kit.codeBug();
         }
      }

      Object var12 = null;
      double var13 = 0.0;

      label1124:
      while (true) {
         label1303: {
            try {
               if (var2 != null) {
                  var1 = processThrowable(var0, var2, var1, var10, var5);
                  var2 = var1.throwable;
                  var1.throwable = null;
               } else if (var11 == null && var1.frozen) {
                  Kit.codeBug();
               }

               Object[] var15 = var1.stack;
               double[] var16 = var1.sDbl;
               Object[] var17 = var1.varSource.stack;
               double[] var18 = var1.varSource.sDbl;
               int[] var19 = var1.varSource.stackAttributes;
               byte[] var20 = var1.idata.itsICode;
               String[] var21 = var1.idata.itsStringTable;
               BigInteger[] var22 = var1.idata.itsBigIntTable;
               int var23 = var1.savedStackTop;
               var0.lastInterpreterFrame = var1;

               label1107:
               while (true) {
                  label1041:
                  while (true) {
                     label1039:
                     while (true) {
                        label1037:
                        while (true) {
                           label946:
                           while (true) {
                              short var24 = var20[var1.pc++];
                              switch (var24) {
                                 case -74:
                                    Object[] var106 = var1.idata.itsTemplateLiterals;
                                    var15[++var23] = ScriptRuntime.getTemplateLiteralCallSite(var0, var1.scope, var106, var10);
                                    continue;
                                 case -73:
                                    var9 = var22[getInt(var20, var1.pc)];
                                    var1.pc += 4;
                                    continue;
                                 case -72:
                                    var9 = var22[getIndex(var20, var1.pc)];
                                    var1.pc += 2;
                                    continue;
                                 case -71:
                                    var9 = var22[0xFF & var20[var1.pc]];
                                    var1.pc++;
                                    continue;
                                 case -70:
                                    var9 = var22[3];
                                    continue;
                                 case -69:
                                    var9 = var22[2];
                                    continue;
                                 case -68:
                                    var9 = var22[1];
                                    continue;
                                 case -67:
                                    var9 = var22[0];
                                    continue;
                                 case -65:
                                    var1.frozen = true;
                                    var1.result = var15[var23];
                                    var1.resultDbl = var16[var23];
                                    var23--;
                                    NativeIterator.StopIteration var85 = new NativeIterator.StopIteration(
                                       var1.result == UniqueTag.DOUBLE_MARK ? var1.resultDbl : var1.result
                                    );
                                    int var99 = getIndex(var20, var1.pc);
                                    var11.returnedException = new JavaScriptException(var85, var1.idata.itsSourceFile, var99);
                                    break;
                                 case -64:
                                    if (var1.debuggerFrame != null) {
                                       var1.debuggerFrame.onDebuggerStatement(var0);
                                    }
                                    continue;
                                 case -63:
                                    var1.frozen = true;
                                    int var84 = getIndex(var20, var1.pc);
                                    var11.returnedException = new JavaScriptException(
                                       NativeIterator.getStopIterationObject(var1.scope), var1.idata.itsSourceFile, var84
                                    );
                                    break;
                                 case -62:
                                    if (!var1.frozen) {
                                       var1.pc--;
                                       Interpreter.CallFrame var83 = captureFrameForGenerator(var1);
                                       var83.frozen = true;
                                       if (var0.getLanguageVersion() >= 200) {
                                          var1.result = new ES6Generator(var1.scope, var83.fnOrScript, var83);
                                       } else {
                                          var1.result = new NativeGenerator(var1.scope, var83.fnOrScript, var83);
                                       }
                                       break;
                                    }
                                 case -66:
                                 case 73:
                                    if (!var1.frozen) {
                                       return freezeGenerator(var0, var1, var23, var11, var24 == -66);
                                    }

                                    Object var82 = thawGenerator(var1, var23, var11, var24);
                                    if (var82 != Scriptable.NOT_FOUND) {
                                       var2 = var82;
                                       break label1107;
                                    }
                                    continue;
                                 case -61:
                                    var10 = var20[var1.pc++];
                                    break label1041;
                                 case -60:
                                 case 1:
                                 case 84:
                                 case 85:
                                 case 86:
                                 case 87:
                                 case 88:
                                 case 89:
                                 case 90:
                                 case 91:
                                 case 92:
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
                                 case 106:
                                 case 107:
                                 case 108:
                                 case 109:
                                 case 110:
                                 case 111:
                                 case 112:
                                 case 113:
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
                                 case 130:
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
                                 case 141:
                                 case 142:
                                 case 143:
                                 case 144:
                                 case 145:
                                 case 146:
                                 case 147:
                                 case 148:
                                 case 149:
                                 case 150:
                                 case 151:
                                 case 152:
                                 case 153:
                                 case 154:
                                 case 155:
                                 case 156:
                                 case 157:
                                 case 158:
                                 case 159:
                                 default:
                                    dumpICode(var1.idata);
                                    throw new RuntimeException("Unknown icode : " + var24 + " @ pc : " + (var1.pc - 1));
                                 case -59:
                                    Object var81 = var15[var23];
                                    if (var81 == var3) {
                                       var81 = ScriptRuntime.wrapNumber(var16[var23]);
                                    }

                                    Scriptable var98 = (Scriptable)var15[--var23];
                                    var15[var23] = ScriptRuntime.setConst(var98, var81, var0, var8);
                                    continue;
                                 case -58:
                                    Object var120 = var15[var23];
                                    int var127 = (int)var16[--var23];
                                    ((Object[])var15[var23])[var127] = var120;
                                    ((int[])var15[var23 - 1])[var127] = 1;
                                    var16[var23] = var127 + 1;
                                    continue;
                                 case -57:
                                    Object var119 = var15[var23];
                                    int var126 = (int)var16[--var23];
                                    ((Object[])var15[var23])[var126] = var119;
                                    ((int[])var15[var23 - 1])[var126] = -1;
                                    var16[var23] = var126 + 1;
                                    continue;
                                 case -56:
                                    var10 += var1.localShift;
                                    var15[var10] = null;
                                    continue;
                                 case -55:
                                 case 38:
                                 case 71:
                                    if (var5) {
                                       var0.instructionCount += 100;
                                    }

                                    var23 -= 1 + var10;
                                    Callable var80 = (Callable)var15[var23];
                                    Scriptable var97 = (Scriptable)var15[var23 + 1];
                                    if (var24 == 71) {
                                       Object[] var105 = getArgsArray(var15, var16, var23 + 2, var10);
                                       var15[var23] = ScriptRuntime.callRef(var80, var97, var105, var0);
                                    } else {
                                       Scriptable var104 = var1.scope;
                                       if (var1.useActivation) {
                                          var104 = ScriptableObject.getTopLevelScope(var1.scope);
                                       }

                                       if (var80 instanceof InterpretedFunction) {
                                          InterpretedFunction var115 = (InterpretedFunction)var80;
                                          if (var1.fnOrScript.securityDomain == var115.securityDomain) {
                                             Interpreter.CallFrame var125 = var1;
                                             if (var24 == -55) {
                                                var125 = var1.parentFrame;
                                                exitFrame(var0, var1, null);
                                             }

                                             Interpreter.CallFrame var130 = initFrame(var0, var104, var97, var15, var16, var23 + 2, var10, var115, var125);
                                             if (var24 != -55) {
                                                var1.savedStackTop = var23;
                                                var1.savedCallOp = var24;
                                             }

                                             var1 = var130;
                                             continue label1124;
                                          }
                                       }

                                       if (var80 instanceof NativeContinuation) {
                                          Interpreter.ContinuationJump var118 = new Interpreter.ContinuationJump((NativeContinuation)var80, var1);
                                          if (var10 == 0) {
                                             var118.result = var4;
                                          } else {
                                             var118.result = var15[var23 + 2];
                                             var118.resultDbl = var16[var23 + 2];
                                          }

                                          var2 = var118;
                                          break label1107;
                                       }

                                       if (var80 instanceof IdFunctionObject) {
                                          IdFunctionObject var116 = (IdFunctionObject)var80;
                                          if (NativeContinuation.isContinuationConstructor(var116)) {
                                             var1.stack[var23] = captureContinuation(var0, var1.parentFrame, false);
                                             continue;
                                          }

                                          if (BaseFunction.isApplyOrCall(var116)) {
                                             Callable var123 = ScriptRuntime.getCallable(var97);
                                             if (var123 instanceof InterpretedFunction) {
                                                InterpretedFunction var128 = (InterpretedFunction)var123;
                                                if (var1.fnOrScript.securityDomain == var128.securityDomain) {
                                                   var1 = initFrameForApplyOrCall(var0, var1, var10, var15, var16, var23, var24, var104, var116, var128);
                                                   continue label1124;
                                                }
                                             }
                                          }
                                       }

                                       if (var80 instanceof ScriptRuntime.NoSuchMethodShim) {
                                          ScriptRuntime.NoSuchMethodShim var117 = (ScriptRuntime.NoSuchMethodShim)var80;
                                          Callable var124 = var117.noSuchMethodMethod;
                                          if (var124 instanceof InterpretedFunction) {
                                             InterpretedFunction var129 = (InterpretedFunction)var124;
                                             if (var1.fnOrScript.securityDomain == var129.securityDomain) {
                                                var1 = initFrameForNoSuchMethod(var0, var1, var10, var15, var16, var23, var24, var97, var104, var117, var129);
                                                continue label1124;
                                             }
                                          }
                                       }

                                       var0.lastInterpreterFrame = var1;
                                       var1.savedCallOp = var24;
                                       var1.savedStackTop = var23;
                                       var15[var23] = var80.call(var0, var104, var97, getArgsArray(var15, var16, var23 + 2, var10));
                                    }
                                    continue;
                                 case -54:
                                    boolean var114 = stack_boolean(var1, var23);
                                    Object var122 = ScriptRuntime.updateDotQuery(var114, var1.scope);
                                    if (var122 != null) {
                                       var15[var23] = var122;
                                       var1.scope = ScriptRuntime.leaveDotQuery(var1.scope);
                                       var1.pc += 2;
                                       continue;
                                    } else {
                                       var23--;
                                       break label946;
                                    }
                                 case -53:
                                    Object var113 = var15[var23];
                                    if (var113 == var3) {
                                       var113 = ScriptRuntime.wrapNumber(var16[var23]);
                                    }

                                    var23--;
                                    var1.scope = ScriptRuntime.enterDotQuery(var113, var1.scope);
                                    continue;
                                 case -52:
                                    var15[++var23] = var3;
                                    var16[var23] = 1.0;
                                    continue;
                                 case -51:
                                    var15[++var23] = var3;
                                    var16[var23] = 0.0;
                                    continue;
                                 case -50:
                                    var15[++var23] = var4;
                                    continue;
                                 case -49:
                                    var10 = var20[var1.pc++];
                                    break label1039;
                                 case -48:
                                    var10 = var20[var1.pc++];
                                    break label1037;
                                 case -47:
                                    var8 = var21[getInt(var20, var1.pc)];
                                    var1.pc += 4;
                                    continue;
                                 case -46:
                                    var8 = var21[getIndex(var20, var1.pc)];
                                    var1.pc += 2;
                                    continue;
                                 case -45:
                                    var8 = var21[0xFF & var20[var1.pc]];
                                    var1.pc++;
                                    continue;
                                 case -44:
                                    var8 = var21[3];
                                    continue;
                                 case -43:
                                    var8 = var21[2];
                                    continue;
                                 case -42:
                                    var8 = var21[1];
                                    continue;
                                 case -41:
                                    var8 = var21[0];
                                    continue;
                                 case -40:
                                    var10 = getInt(var20, var1.pc);
                                    var1.pc += 4;
                                    continue;
                                 case -39:
                                    var10 = getIndex(var20, var1.pc);
                                    var1.pc += 2;
                                    continue;
                                 case -38:
                                    var10 = 255 & var20[var1.pc];
                                    var1.pc++;
                                    continue;
                                 case -37:
                                    var10 = 5;
                                    continue;
                                 case -36:
                                    var10 = 4;
                                    continue;
                                 case -35:
                                    var10 = 3;
                                    continue;
                                 case -34:
                                    var10 = 2;
                                    continue;
                                 case -33:
                                    var10 = 1;
                                    continue;
                                 case -32:
                                    var10 = 0;
                                    continue;
                                 case -31:
                                 case 66:
                                 case 67:
                                    Object[] var112 = (Object[])var15[var23];
                                    int[] var121 = (int[])var15[--var23];
                                    Scriptable var30;
                                    if (var24 == 67) {
                                       Object[] var31 = (Object[])var1.idata.literalIds[var10];
                                       var30 = ScriptRuntime.newObjectLiteral(var31, var112, var121, var0, var1.scope);
                                    } else {
                                       int[] var131 = null;
                                       if (var24 == -31) {
                                          var131 = (int[])var1.idata.literalIds[var10];
                                       }

                                       var30 = ScriptRuntime.newArrayLiteral(var112, var131, var0, var1.scope);
                                    }

                                    var15[var23] = var30;
                                    continue;
                                 case -30:
                                    Object var111 = var15[var23];
                                    if (var111 == var3) {
                                       var111 = ScriptRuntime.wrapNumber(var16[var23]);
                                    }

                                    int var29 = (int)var16[--var23];
                                    ((Object[])var15[var23])[var29] = var111;
                                    var16[var23] = var29 + 1;
                                    continue;
                                 case -29:
                                    var15[++var23] = new int[var10];
                                    var15[++var23] = new Object[var10];
                                    var16[var23] = 0.0;
                                    continue;
                                 case -28:
                                    var15[++var23] = var3;
                                    var16[var23] = getInt(var20, var1.pc);
                                    var1.pc += 4;
                                    continue;
                                 case -27:
                                    var15[++var23] = var3;
                                    var16[var23] = getShort(var20, var1.pc);
                                    var1.pc += 2;
                                    continue;
                                 case -26:
                                    var1.pcSourceLineStart = var1.pc;
                                    if (var1.debuggerFrame != null) {
                                       int var110 = getIndex(var20, var1.pc);
                                       var1.debuggerFrame.onLineChange(var0, var110);
                                    }

                                    var1.pc += 2;
                                    continue;
                                 case -25:
                                    if (var5) {
                                       addInstructionCount(var0, var1, 0);
                                    }

                                    var10 += var1.localShift;
                                    Object var78 = var15[var10];
                                    if (var78 != var3) {
                                       var2 = var78;
                                       break label1107;
                                    }

                                    var1.pc = (int)var16[var10];
                                    if (var5) {
                                       var1.pcPrevBranch = var1.pc;
                                    }
                                    continue;
                                 case -24:
                                    if (var23 == var1.emptyStackTop + 1) {
                                       var10 += var1.localShift;
                                       var15[var10] = var15[var23];
                                       var16[var10] = var16[var23];
                                       var23--;
                                    } else if (var23 != var1.emptyStackTop) {
                                       Kit.codeBug();
                                    }
                                    continue;
                                 case -23:
                                    var15[++var23] = var3;
                                    var16[var23] = var1.pc + 2;
                                    break label946;
                                 case -22:
                                    var1.result = var4;
                                    break;
                                 case -21:
                                    if (var5) {
                                       var0.instructionCount += 100;
                                    }

                                    var23 = doCallSpecial(var0, var1, var15, var16, var23, var20, var10);
                                    continue;
                                 case -20:
                                    initFunction(var0, var1.scope, var1.fnOrScript, var10);
                                    continue;
                                 case -19:
                                    InterpretedFunction var77 = InterpretedFunction.createFunction(var0, var1.scope, var1.fnOrScript, var10);
                                    if (var77.idata.itsFunctionType == 4) {
                                       var15[++var23] = new ArrowFunction(var0, var1.scope, var77, var1.thisObj);
                                    } else {
                                       var15[++var23] = var77;
                                    }
                                    continue;
                                 case -18:
                                    Object var76 = var15[var23];
                                    if (var76 == var3) {
                                       var76 = ScriptRuntime.wrapNumber(var16[var23]);
                                    }

                                    var15[var23] = ScriptRuntime.getValueFunctionAndThis(var76, var0);
                                    var15[++var23] = ScriptRuntime.lastStoredScriptable(var0);
                                    continue;
                                 case -17:
                                    Object var75 = var15[var23 - 1];
                                    if (var75 == var3) {
                                       var75 = ScriptRuntime.wrapNumber(var16[var23 - 1]);
                                    }

                                    Object var96 = var15[var23];
                                    if (var96 == var3) {
                                       var96 = ScriptRuntime.wrapNumber(var16[var23]);
                                    }

                                    var15[var23 - 1] = ScriptRuntime.getElemFunctionAndThis(var75, var96, var0, var1.scope);
                                    var15[var23] = ScriptRuntime.lastStoredScriptable(var0);
                                    continue;
                                 case -16:
                                    Object var74 = var15[var23];
                                    if (var74 == var3) {
                                       var74 = ScriptRuntime.wrapNumber(var16[var23]);
                                    }

                                    var15[var23] = ScriptRuntime.getPropFunctionAndThis(var74, var8, var0, var1.scope);
                                    var15[++var23] = ScriptRuntime.lastStoredScriptable(var0);
                                    continue;
                                 case -15:
                                    var15[++var23] = ScriptRuntime.getNameFunctionAndThis(var8, var0, var1.scope);
                                    var15[++var23] = ScriptRuntime.lastStoredScriptable(var0);
                                    continue;
                                 case -14:
                                    var15[++var23] = ScriptRuntime.typeofName(var1.scope, var8);
                                    continue;
                                 case -13:
                                    var10 += var1.localShift;
                                    var15[var10] = var1.scope;
                                    continue;
                                 case -12:
                                    var10 += var1.localShift;
                                    var1.scope = (Scriptable)var15[var10];
                                    continue;
                                 case -11:
                                    Ref var73 = (Ref)var15[var23];
                                    var15[var23] = ScriptRuntime.refIncrDecr(var73, var0, var1.scope, var20[var1.pc]);
                                    var1.pc++;
                                    continue;
                                 case -10:
                                    var23 = doElemIncDec(var0, var1, var20, var15, var16, var23);
                                    continue;
                                 case -9:
                                    Object var72 = var15[var23];
                                    if (var72 == var3) {
                                       var72 = ScriptRuntime.wrapNumber(var16[var23]);
                                    }

                                    var15[var23] = ScriptRuntime.propIncrDecr(var72, var8, var0, var1.scope, var20[var1.pc]);
                                    var1.pc++;
                                    continue;
                                 case -8:
                                    var15[++var23] = ScriptRuntime.nameIncrDecr(var1.scope, var8, var0, var20[var1.pc]);
                                    var1.pc++;
                                    continue;
                                 case -7:
                                    var23 = doVarIncDec(var0, var1, var15, var16, var23, var17, var18, var19, var10);
                                    continue;
                                 case -6:
                                    if (!stack_boolean(var1, var23--)) {
                                       var1.pc += 2;
                                       continue;
                                    } else {
                                       var15[var23--] = null;
                                       break label946;
                                    }
                                 case -5:
                                    var1.result = var15[var23];
                                    var1.resultDbl = var16[var23];
                                    var15[var23] = null;
                                    var23--;
                                    continue;
                                 case -4:
                                    var15[var23] = null;
                                    var23--;
                                    continue;
                                 case -3:
                                    Object var71 = var15[var23];
                                    var15[var23] = var15[var23 - 1];
                                    var15[var23 - 1] = var71;
                                    double var95 = var16[var23];
                                    var16[var23] = var16[var23 - 1];
                                    var16[var23 - 1] = var95;
                                    continue;
                                 case -2:
                                    var15[var23 + 1] = var15[var23 - 1];
                                    var16[var23 + 1] = var16[var23 - 1];
                                    var15[var23 + 2] = var15[var23];
                                    var16[var23 + 2] = var16[var23];
                                    var23 += 2;
                                    continue;
                                 case -1:
                                    var15[var23 + 1] = var15[var23];
                                    var16[var23 + 1] = var16[var23];
                                    var23++;
                                    continue;
                                 case 0:
                                 case 31:
                                    var23 = doDelName(var0, var1, var24, var15, var16, var23);
                                    continue;
                                 case 2:
                                    Object var70 = var15[var23];
                                    if (var70 == var3) {
                                       var70 = ScriptRuntime.wrapNumber(var16[var23]);
                                    }

                                    var23--;
                                    var1.scope = ScriptRuntime.enterWith(var70, var0, var1.scope);
                                    continue;
                                 case 3:
                                    var1.scope = ScriptRuntime.leaveWith(var1.scope);
                                    continue;
                                 case 4:
                                    var1.result = var15[var23];
                                    var1.resultDbl = var16[var23];
                                    var23--;
                                    break;
                                 case 5:
                                    break label946;
                                 case 6:
                                    if (!stack_boolean(var1, var23--)) {
                                       var1.pc += 2;
                                       continue;
                                    }
                                    break label946;
                                 case 7:
                                    if (stack_boolean(var1, var23--)) {
                                       var1.pc += 2;
                                       continue;
                                    }
                                    break label946;
                                 case 8:
                                 case 74:
                                    Object var69 = var15[var23];
                                    if (var69 == var3) {
                                       var69 = ScriptRuntime.wrapNumber(var16[var23]);
                                    }

                                    Scriptable var94 = (Scriptable)var15[--var23];
                                    var15[var23] = var24 == 8
                                       ? ScriptRuntime.setName(var94, var69, var0, var1.scope, var8)
                                       : ScriptRuntime.strictSetName(var94, var69, var0, var1.scope, var8);
                                    continue;
                                 case 9:
                                 case 10:
                                 case 11:
                                 case 18:
                                 case 19:
                                    var23 = doBitOp(var1, var24, var15, var16, var23);
                                    continue;
                                 case 12:
                                 case 13:
                                    boolean var67 = doEquals(var15, var16, --var23);
                                    var67 ^= var24 == 13;
                                    var15[var23] = ScriptRuntime.wrapBoolean(var67);
                                    continue;
                                 case 14:
                                 case 15:
                                 case 16:
                                 case 17:
                                    var23 = doCompare(var1, var24, var15, var16, var23);
                                    continue;
                                 case 20:
                                    double var66 = stack_double(var1, var23 - 1);
                                    int var103 = stack_int32(var1, var23) & 31;
                                    var15[--var23] = var3;
                                    var16[var23] = ScriptRuntime.toUint32(var66) >>> var103;
                                    continue;
                                 case 21:
                                    doAdd(var15, var16, --var23, var0);
                                    continue;
                                 case 22:
                                 case 23:
                                 case 24:
                                 case 25:
                                 case 75:
                                    var23 = doArithmetic(var1, var24, var15, var16, var23);
                                    continue;
                                 case 26:
                                    var15[var23] = ScriptRuntime.wrapBoolean(!stack_boolean(var1, var23));
                                    continue;
                                 case 27:
                                    var23 = doBitNOT(var1, var15, var16, var23);
                                    continue;
                                 case 28:
                                    double var65 = stack_double(var1, var23);
                                    var15[var23] = var3;
                                    var16[var23] = var65;
                                    continue;
                                 case 29:
                                    Number var64 = stack_numeric(var1, var23);
                                    Number var93 = ScriptRuntime.negate(var64);
                                    if (var93 instanceof BigInteger) {
                                       var15[var23] = var93;
                                    } else {
                                       var15[var23] = var3;
                                       var16[var23] = var93.doubleValue();
                                    }
                                    continue;
                                 case 30:
                                    if (var5) {
                                       var0.instructionCount += 100;
                                    }

                                    var23 -= var10;
                                    Object var63 = var15[var23];
                                    if (var63 instanceof InterpretedFunction) {
                                       InterpretedFunction var91 = (InterpretedFunction)var63;
                                       if (var1.fnOrScript.securityDomain == var91.securityDomain) {
                                          Scriptable var102 = var91.createObject(var0, var1.scope);
                                          Interpreter.CallFrame var109 = initFrame(var0, var1.scope, var102, var15, var16, var23 + 1, var10, var91, var1);
                                          var15[var23] = var102;
                                          var1.savedStackTop = var23;
                                          var1.savedCallOp = var24;
                                          var1 = var109;
                                          continue label1124;
                                       }
                                    }

                                    if (!(var63 instanceof Function)) {
                                       if (var63 == var3) {
                                          var63 = ScriptRuntime.wrapNumber(var16[var23]);
                                       }

                                       throw ScriptRuntime.notFunctionError(var63);
                                    }

                                    Function var92 = (Function)var63;
                                    if (var92 instanceof IdFunctionObject) {
                                       IdFunctionObject var100 = (IdFunctionObject)var92;
                                       if (NativeContinuation.isContinuationConstructor(var100)) {
                                          var1.stack[var23] = captureContinuation(var0, var1.parentFrame, false);
                                          continue;
                                       }
                                    }

                                    Object[] var101 = getArgsArray(var15, var16, var23 + 1, var10);
                                    var15[var23] = var92.construct(var0, var1.scope, var101);
                                    continue;
                                 case 32:
                                    Object var62 = var15[var23];
                                    if (var62 == var3) {
                                       var62 = ScriptRuntime.wrapNumber(var16[var23]);
                                    }

                                    var15[var23] = ScriptRuntime.typeof(var62);
                                    continue;
                                 case 33:
                                    Object var61 = var15[var23];
                                    if (var61 == var3) {
                                       var61 = ScriptRuntime.wrapNumber(var16[var23]);
                                    }

                                    var15[var23] = ScriptRuntime.getObjectProp(var61, var8, var0, var1.scope);
                                    continue;
                                 case 34:
                                    Object var60 = var15[var23];
                                    if (var60 == var3) {
                                       var60 = ScriptRuntime.wrapNumber(var16[var23]);
                                    }

                                    var15[var23] = ScriptRuntime.getObjectPropNoWarn(var60, var8, var0, var1.scope);
                                    continue;
                                 case 35:
                                    Object var59 = var15[var23];
                                    if (var59 == var3) {
                                       var59 = ScriptRuntime.wrapNumber(var16[var23]);
                                    }

                                    Object var90 = var15[--var23];
                                    if (var90 == var3) {
                                       var90 = ScriptRuntime.wrapNumber(var16[var23]);
                                    }

                                    var15[var23] = ScriptRuntime.setObjectProp(var90, var8, var59, var0, var1.scope);
                                    continue;
                                 case 36:
                                    var23 = doGetElem(var0, var1, var15, var16, var23);
                                    continue;
                                 case 37:
                                    var23 = doSetElem(var0, var1, var15, var16, var23);
                                    continue;
                                 case 39:
                                    var15[++var23] = ScriptRuntime.name(var0, var1.scope, var8);
                                    continue;
                                 case 40:
                                    var15[++var23] = var3;
                                    var16[var23] = var1.idata.itsDoubleTable[var10];
                                    continue;
                                 case 41:
                                    var15[++var23] = var8;
                                    continue;
                                 case 42:
                                    var15[++var23] = null;
                                    continue;
                                 case 43:
                                    var15[++var23] = var1.thisObj;
                                    continue;
                                 case 44:
                                    var15[++var23] = Boolean.FALSE;
                                    continue;
                                 case 45:
                                    var15[++var23] = Boolean.TRUE;
                                    continue;
                                 case 46:
                                 case 47:
                                    boolean var57 = doShallowEquals(var15, var16, --var23);
                                    var57 ^= var24 == 47;
                                    var15[var23] = ScriptRuntime.wrapBoolean(var57);
                                    continue;
                                 case 48:
                                    Object var89 = var1.idata.itsRegExpLiterals[var10];
                                    var15[++var23] = ScriptRuntime.wrapRegExp(var0, var1.scope, var89);
                                    continue;
                                 case 49:
                                    var15[++var23] = ScriptRuntime.bind(var0, var1.scope, var8);
                                    continue;
                                 case 50:
                                    Object var56 = var15[var23];
                                    if (var56 == var3) {
                                       var56 = ScriptRuntime.wrapNumber(var16[var23]);
                                    }

                                    var23--;
                                    int var88 = getIndex(var20, var1.pc);
                                    var2 = new JavaScriptException(var56, var1.idata.itsSourceFile, var88);
                                    break label1107;
                                 case 51:
                                    var10 += var1.localShift;
                                    var2 = var15[var10];
                                    break label1107;
                                 case 52:
                                 case 53:
                                    var23 = doInOrInstanceof(var0, var24, var15, var16, var23);
                                    continue;
                                 case 54:
                                    var23++;
                                    var10 += var1.localShift;
                                    var15[var23] = var15[var10];
                                    var16[var23] = var16[var10];
                                    continue;
                                 case 55:
                                    break label1037;
                                 case 56:
                                    break label1039;
                                 case 57:
                                    var23--;
                                    var10 += var1.localShift;
                                    boolean var55 = var1.idata.itsICode[var1.pc] != 0;
                                    Throwable var87 = (Throwable)var15[var23 + 1];
                                    Scriptable var27;
                                    if (!var55) {
                                       var27 = null;
                                    } else {
                                       var27 = (Scriptable)var15[var10];
                                    }

                                    var15[var10] = ScriptRuntime.newCatchScope(var87, var27, var8, var0, var1.scope);
                                    var1.pc++;
                                    continue;
                                 case 58:
                                 case 59:
                                 case 60:
                                 case 61:
                                    Object var54 = var15[var23];
                                    if (var54 == var3) {
                                       var54 = ScriptRuntime.wrapNumber(var16[var23]);
                                    }

                                    var23--;
                                    var10 += var1.localShift;
                                    int var86 = var24 == 58 ? 0 : (var24 == 59 ? 1 : (var24 == 61 ? 6 : 2));
                                    var15[var10] = ScriptRuntime.enumInit(var54, var0, var1.scope, var86);
                                    continue;
                                 case 62:
                                 case 63:
                                    var10 += var1.localShift;
                                    Object var53 = var15[var10];
                                    var15[++var23] = var24 == 62 ? ScriptRuntime.enumNext(var53, var0) : ScriptRuntime.enumId(var53, var0);
                                    continue;
                                 case 64:
                                    var15[++var23] = var1.fnOrScript;
                                    continue;
                                 case 65:
                                    break;
                                 case 68:
                                    Ref var52 = (Ref)var15[var23];
                                    var15[var23] = ScriptRuntime.refGet(var52, var0);
                                    continue;
                                 case 69:
                                    Object var51 = var15[var23];
                                    if (var51 == var3) {
                                       var51 = ScriptRuntime.wrapNumber(var16[var23]);
                                    }

                                    Ref var26 = (Ref)var15[--var23];
                                    var15[var23] = ScriptRuntime.refSet(var26, var51, var0, var1.scope);
                                    continue;
                                 case 70:
                                    Ref var50 = (Ref)var15[var23];
                                    var15[var23] = ScriptRuntime.refDel(var50, var0);
                                    continue;
                                 case 72:
                                    Object var49 = var15[var23];
                                    if (var49 == var3) {
                                       var49 = ScriptRuntime.wrapNumber(var16[var23]);
                                    }

                                    var15[var23] = ScriptRuntime.specialRef(var49, var8, var0, var1.scope);
                                    continue;
                                 case 76:
                                    Object var108 = var15[var23];
                                    if (var108 == var3) {
                                       var108 = ScriptRuntime.wrapNumber(var16[var23]);
                                    }

                                    var15[var23] = ScriptRuntime.setDefaultNamespace(var108, var0);
                                    continue;
                                 case 77:
                                    Object var107 = var15[var23];
                                    if (var107 != var3) {
                                       var15[var23] = ScriptRuntime.escapeAttributeValue(var107, var0);
                                    }
                                    continue;
                                 case 78:
                                    Object var28 = var15[var23];
                                    if (var28 != var3) {
                                       var15[var23] = ScriptRuntime.escapeTextValue(var28, var0);
                                    }
                                    continue;
                                 case 79:
                                    var23 = doRefMember(var0, var15, var16, var23, var10);
                                    continue;
                                 case 80:
                                    var23 = doRefNsMember(var0, var15, var16, var23, var10);
                                    continue;
                                 case 81:
                                    Object var25 = var15[var23];
                                    if (var25 == var3) {
                                       var25 = ScriptRuntime.wrapNumber(var16[var23]);
                                    }

                                    var15[var23] = ScriptRuntime.nameRef(var25, var0, var1.scope, var10);
                                    continue;
                                 case 82:
                                    var23 = doRefNsName(var0, var1, var15, var16, var23, var10);
                                    continue;
                                 case 83:
                                    var15[++var23] = var9;
                                    continue;
                                 case 160:
                                    break label1041;
                              }

                              exitFrame(var0, var1, null);
                              var12 = var1.result;
                              var13 = var1.resultDbl;
                              if (var1.parentFrame != null) {
                                 var1 = var1.parentFrame;
                                 if (var1.frozen) {
                                    var1 = var1.cloneFrozen();
                                 }

                                 setCallResult(var1, var12, var13);
                                 var12 = null;
                                 continue label1124;
                              }
                              break label1303;
                           }

                           if (var5) {
                              addInstructionCount(var0, var1, 2);
                           }

                           int var79 = getShort(var20, var1.pc);
                           if (var79 != 0) {
                              var1.pc += var79 - 1;
                           } else {
                              var1.pc = var1.idata.longJumps.getExistingInt(var1.pc);
                           }

                           if (var5) {
                              var1.pcPrevBranch = var1.pc;
                           }
                        }

                        var23 = doGetVar(var1, var15, var16, var23, var17, var18, var10);
                     }

                     var23 = doSetVar(var1, var15, var16, var23, var17, var18, var19, var10);
                  }

                  var23 = doSetConstVar(var1, var15, var16, var23, var17, var18, var19, var10);
               }
            } catch (Throwable var35) {
               if (var2 != null) {
                  var35.printStackTrace(System.err);
                  throw new IllegalStateException();
               }

               var2 = var35;
            }

            if (var2 == null) {
               Kit.codeBug();
            }

            byte var37 = 2;
            boolean var38 = true;
            boolean var39 = false;
            Interpreter.ContinuationJump var41 = null;
            byte var40;
            if (var11 != null && var11.operation == 2 && var2 == var11.value) {
               var40 = 1;
            } else if (var2 instanceof JavaScriptException) {
               var40 = 2;
            } else if (var2 instanceof EcmaError) {
               var40 = 2;
            } else if (var2 instanceof EvaluatorException) {
               var40 = 2;
            } else if (var2 instanceof ContinuationPending) {
               var40 = 0;
            } else if (var2 instanceof RuntimeException) {
               var40 = (byte)(var0.hasFeature(13) ? 2 : 1);
            } else if (var2 instanceof Error) {
               var40 = (byte)(var0.hasFeature(13) ? 2 : 0);
            } else if (var2 instanceof Interpreter.ContinuationJump) {
               var40 = 1;
               var41 = (Interpreter.ContinuationJump)var2;
            } else {
               var40 = (byte)(var0.hasFeature(13) ? 2 : 1);
            }

            if (var5) {
               try {
                  addInstructionCount(var0, var1, 100);
               } catch (RuntimeException var33) {
                  var2 = var33;
                  var40 = 1;
               } catch (Error var34) {
                  var2 = var34;
                  var41 = null;
                  var40 = 0;
               }
            }

            if (var1.debuggerFrame != null && var2 instanceof RuntimeException) {
               RuntimeException var42 = (RuntimeException)var2;

               try {
                  var1.debuggerFrame.onExceptionThrown(var0, var42);
               } catch (Throwable var32) {
                  var2 = var32;
                  var41 = null;
                  var40 = 0;
               }
            }

            do {
               if (var40 != 0) {
                  boolean var43 = var40 != 2;
                  var10 = getExceptionHandler(var1, var43);
                  if (var10 >= 0) {
                     continue label1124;
                  }
               }

               exitFrame(var0, var1, var2);
               var1 = var1.parentFrame;
               if (var1 == null) {
                  if (var41 == null) {
                     break label1303;
                  }

                  if (var41.branchFrame != null) {
                     Kit.codeBug();
                  }

                  if (var41.capturedFrame != null) {
                     var10 = -1;
                     continue label1124;
                  } else {
                     var12 = var41.result;
                     var13 = var41.resultDbl;
                     var2 = null;
                     break label1303;
                  }
               }
            } while (var41 == null || var41.branchFrame != var1);

            var10 = -1;
            continue;
         }

         if (var0.previousInterpreterInvocations != null && var0.previousInterpreterInvocations.size() != 0) {
            var0.lastInterpreterFrame = var0.previousInterpreterInvocations.pop();
         } else {
            var0.lastInterpreterFrame = null;
            var0.previousInterpreterInvocations = null;
         }

         if (var2 != null) {
            if (var2 instanceof RuntimeException) {
               throw (RuntimeException)var2;
            }

            throw (Error)var2;
         }

         return var12 != var3 ? var12 : ScriptRuntime.wrapNumber(var13);
      }
   }

   private static int doInOrInstanceof(Context var0, int var1, Object[] var2, double[] var3, int var4) {
      Object var5 = var2[var4];
      if (var5 == UniqueTag.DOUBLE_MARK) {
         var5 = ScriptRuntime.wrapNumber(var3[var4]);
      }

      Object var6 = var2[--var4];
      if (var6 == UniqueTag.DOUBLE_MARK) {
         var6 = ScriptRuntime.wrapNumber(var3[var4]);
      }

      boolean var7;
      if (var1 == 52) {
         var7 = ScriptRuntime.in(var6, var5, var0);
      } else {
         var7 = ScriptRuntime.instanceOf(var6, var5, var0);
      }

      var2[var4] = ScriptRuntime.wrapBoolean(var7);
      return var4;
   }

   private static int doCompare(Interpreter.CallFrame var0, int var1, Object[] var2, double[] var3, int var4) {
      boolean var7;
      label15: {
         Object var5 = var2[--var4 + 1];
         Object var6 = var2[var4];
         Number var8;
         Number var9;
         if (var5 == UniqueTag.DOUBLE_MARK) {
            var8 = var3[var4 + 1];
            var9 = stack_numeric(var0, var4);
         } else {
            if (var6 != UniqueTag.DOUBLE_MARK) {
               var7 = ScriptRuntime.compare(var6, var5, var1);
               break label15;
            }

            var8 = ScriptRuntime.toNumeric(var5);
            var9 = var3[var4];
         }

         var7 = ScriptRuntime.compare(var9, var8, var1);
      }

      var2[var4] = ScriptRuntime.wrapBoolean(var7);
      return var4;
   }

   private static int doBitOp(Interpreter.CallFrame var0, int var1, Object[] var2, double[] var3, int var4) {
      Number var5 = stack_numeric(var0, var4 - 1);
      Number var6 = stack_numeric(var0, var4);
      var4--;
      Number var7 = null;
      switch (var1) {
         case 9:
            var7 = ScriptRuntime.bitwiseOR(var5, var6);
            break;
         case 10:
            var7 = ScriptRuntime.bitwiseXOR(var5, var6);
            break;
         case 11:
            var7 = ScriptRuntime.bitwiseAND(var5, var6);
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         default:
            break;
         case 18:
            var7 = ScriptRuntime.leftShift(var5, var6);
            break;
         case 19:
            var7 = ScriptRuntime.signedRightShift(var5, var6);
      }

      if (var7 instanceof BigInteger) {
         var2[var4] = var7;
      } else {
         var2[var4] = UniqueTag.DOUBLE_MARK;
         var3[var4] = var7.doubleValue();
      }

      return var4;
   }

   private static int doBitNOT(Interpreter.CallFrame var0, Object[] var1, double[] var2, int var3) {
      Number var4 = stack_numeric(var0, var3);
      Number var5 = ScriptRuntime.bitwiseNOT(var4);
      if (var5 instanceof BigInteger) {
         var1[var3] = var5;
      } else {
         var1[var3] = UniqueTag.DOUBLE_MARK;
         var2[var3] = var5.doubleValue();
      }

      return var3;
   }

   private static int doDelName(Context var0, Interpreter.CallFrame var1, int var2, Object[] var3, double[] var4, int var5) {
      Object var6 = var3[var5];
      if (var6 == UniqueTag.DOUBLE_MARK) {
         var6 = ScriptRuntime.wrapNumber(var4[var5]);
      }

      Object var7 = var3[--var5];
      if (var7 == UniqueTag.DOUBLE_MARK) {
         var7 = ScriptRuntime.wrapNumber(var4[var5]);
      }

      var3[var5] = ScriptRuntime.delete(var7, var6, var0, var1.scope, var2 == 0);
      return var5;
   }

   private static int doGetElem(Context var0, Interpreter.CallFrame var1, Object[] var2, double[] var3, int var4) {
      Object var5 = var2[--var4];
      if (var5 == UniqueTag.DOUBLE_MARK) {
         var5 = ScriptRuntime.wrapNumber(var3[var4]);
      }

      Object var7 = var2[var4 + 1];
      Object var6;
      if (var7 != UniqueTag.DOUBLE_MARK) {
         var6 = ScriptRuntime.getObjectElem(var5, var7, var0, var1.scope);
      } else {
         double var8 = var3[var4 + 1];
         var6 = ScriptRuntime.getObjectIndex(var5, var8, var0, var1.scope);
      }

      var2[var4] = var6;
      return var4;
   }

   private static int doSetElem(Context var0, Interpreter.CallFrame var1, Object[] var2, double[] var3, int var4) {
      var4 -= 2;
      Object var5 = var2[var4 + 2];
      if (var5 == UniqueTag.DOUBLE_MARK) {
         var5 = ScriptRuntime.wrapNumber(var3[var4 + 2]);
      }

      Object var6 = var2[var4];
      if (var6 == UniqueTag.DOUBLE_MARK) {
         var6 = ScriptRuntime.wrapNumber(var3[var4]);
      }

      Object var8 = var2[var4 + 1];
      Object var7;
      if (var8 != UniqueTag.DOUBLE_MARK) {
         var7 = ScriptRuntime.setObjectElem(var6, var8, var5, var0, var1.scope);
      } else {
         double var9 = var3[var4 + 1];
         var7 = ScriptRuntime.setObjectIndex(var6, var9, var5, var0, var1.scope);
      }

      var2[var4] = var7;
      return var4;
   }

   private static int doElemIncDec(Context var0, Interpreter.CallFrame var1, byte[] var2, Object[] var3, double[] var4, int var5) {
      Object var6 = var3[var5];
      if (var6 == UniqueTag.DOUBLE_MARK) {
         var6 = ScriptRuntime.wrapNumber(var4[var5]);
      }

      Object var7 = var3[--var5];
      if (var7 == UniqueTag.DOUBLE_MARK) {
         var7 = ScriptRuntime.wrapNumber(var4[var5]);
      }

      var3[var5] = ScriptRuntime.elemIncrDecr(var7, var6, var0, var1.scope, var2[var1.pc]);
      var1.pc++;
      return var5;
   }

   private static int doCallSpecial(Context var0, Interpreter.CallFrame var1, Object[] var2, double[] var3, int var4, byte[] var5, int var6) {
      int var7 = var5[var1.pc] & 255;
      boolean var8 = var5[var1.pc + 1] != 0;
      int var9 = getIndex(var5, var1.pc + 2);
      if (var8) {
         var4 -= var6;
         Object var10 = var2[var4];
         if (var10 == UniqueTag.DOUBLE_MARK) {
            var10 = ScriptRuntime.wrapNumber(var3[var4]);
         }

         Object[] var11 = getArgsArray(var2, var3, var4 + 1, var6);
         var2[var4] = ScriptRuntime.newSpecial(var0, var10, var11, var1.scope, var7);
      } else {
         var4 -= 1 + var6;
         Scriptable var14 = (Scriptable)var2[var4 + 1];
         Callable var15 = (Callable)var2[var4];
         Object[] var12 = getArgsArray(var2, var3, var4 + 2, var6);
         var2[var4] = ScriptRuntime.callSpecial(var0, var15, var14, var12, var1.scope, var1.thisObj, var7, var1.idata.itsSourceFile, var9);
      }

      var1.pc += 4;
      return var4;
   }

   private static int doSetConstVar(Interpreter.CallFrame var0, Object[] var1, double[] var2, int var3, Object[] var4, double[] var5, int[] var6, int var7) {
      if (!var0.useActivation) {
         if ((var6[var7] & 1) == 0) {
            throw Context.reportRuntimeErrorById("msg.var.redecl", var0.idata.argNames[var7]);
         }

         if ((var6[var7] & 8) != 0) {
            var4[var7] = var1[var3];
            var6[var7] &= -9;
            var5[var7] = var2[var3];
         }
      } else {
         Object var8 = var1[var3];
         if (var8 == UniqueTag.DOUBLE_MARK) {
            var8 = ScriptRuntime.wrapNumber(var2[var3]);
         }

         String var9 = var0.idata.argNames[var7];
         if (!(var0.scope instanceof ConstProperties)) {
            throw Kit.codeBug();
         }

         ConstProperties var10 = (ConstProperties)var0.scope;
         var10.putConst(var9, var0.scope, var8);
      }

      return var3;
   }

   private static int doSetVar(Interpreter.CallFrame var0, Object[] var1, double[] var2, int var3, Object[] var4, double[] var5, int[] var6, int var7) {
      if (!var0.useActivation) {
         if ((var6[var7] & 1) == 0) {
            var4[var7] = var1[var3];
            var5[var7] = var2[var3];
         }
      } else {
         Object var8 = var1[var3];
         if (var8 == UniqueTag.DOUBLE_MARK) {
            var8 = ScriptRuntime.wrapNumber(var2[var3]);
         }

         String var9 = var0.idata.argNames[var7];
         var0.scope.put(var9, var0.scope, var8);
      }

      return var3;
   }

   private static int doGetVar(Interpreter.CallFrame var0, Object[] var1, double[] var2, int var3, Object[] var4, double[] var5, int var6) {
      var3++;
      if (!var0.useActivation) {
         var1[var3] = var4[var6];
         var2[var3] = var5[var6];
      } else {
         String var7 = var0.idata.argNames[var6];
         var1[var3] = var0.scope.get(var7, var0.scope);
      }

      return var3;
   }

   private static int doVarIncDec(
      Context var0, Interpreter.CallFrame var1, Object[] var2, double[] var3, int var4, Object[] var5, double[] var6, int[] var7, int var8
   ) {
      var4++;
      byte var9 = var1.idata.itsICode[var1.pc];
      if (!var1.useActivation) {
         Object var10 = var5[var8];
         double var11 = 0.0;
         BigInteger var13 = null;
         if (var10 == UniqueTag.DOUBLE_MARK) {
            var11 = var6[var8];
         } else {
            Number var14 = ScriptRuntime.toNumeric(var10);
            if (var14 instanceof BigInteger) {
               var13 = (BigInteger)var14;
            } else {
               var11 = var14.doubleValue();
            }
         }

         if (var13 == null) {
            double var19 = (var9 & 1) == 0 ? var11 + 1.0 : var11 - 1.0;
            boolean var16 = (var9 & 2) != 0;
            if ((var7[var8] & 1) == 0) {
               if (var10 != UniqueTag.DOUBLE_MARK) {
                  var5[var8] = UniqueTag.DOUBLE_MARK;
               }

               var6[var8] = var19;
               var2[var4] = UniqueTag.DOUBLE_MARK;
               var3[var4] = var16 ? var11 : var19;
            } else if (var16 && var10 != UniqueTag.DOUBLE_MARK) {
               var2[var4] = var10;
            } else {
               var2[var4] = UniqueTag.DOUBLE_MARK;
               var3[var4] = var16 ? var11 : var19;
            }
         } else {
            BigInteger var20;
            if ((var9 & 1) == 0) {
               var20 = var13.add(BigInteger.ONE);
            } else {
               var20 = var13.subtract(BigInteger.ONE);
            }

            boolean var15 = (var9 & 2) != 0;
            if ((var7[var8] & 1) == 0) {
               var5[var8] = var20;
               var2[var4] = var15 ? var13 : var20;
            } else if (var15 && var10 != UniqueTag.DOUBLE_MARK) {
               var2[var4] = var10;
            } else {
               var2[var4] = var15 ? var13 : var20;
            }
         }
      } else {
         String var18 = var1.idata.argNames[var8];
         var2[var4] = ScriptRuntime.nameIncrDecr(var1.scope, var18, var0, var9);
      }

      var1.pc++;
      return var4;
   }

   private static int doRefMember(Context var0, Object[] var1, double[] var2, int var3, int var4) {
      Object var5 = var1[var3];
      if (var5 == UniqueTag.DOUBLE_MARK) {
         var5 = ScriptRuntime.wrapNumber(var2[var3]);
      }

      Object var6 = var1[--var3];
      if (var6 == UniqueTag.DOUBLE_MARK) {
         var6 = ScriptRuntime.wrapNumber(var2[var3]);
      }

      var1[var3] = ScriptRuntime.memberRef(var6, var5, var0, var4);
      return var3;
   }

   private static int doRefNsMember(Context var0, Object[] var1, double[] var2, int var3, int var4) {
      Object var5 = var1[var3];
      if (var5 == UniqueTag.DOUBLE_MARK) {
         var5 = ScriptRuntime.wrapNumber(var2[var3]);
      }

      Object var6 = var1[--var3];
      if (var6 == UniqueTag.DOUBLE_MARK) {
         var6 = ScriptRuntime.wrapNumber(var2[var3]);
      }

      Object var7 = var1[--var3];
      if (var7 == UniqueTag.DOUBLE_MARK) {
         var7 = ScriptRuntime.wrapNumber(var2[var3]);
      }

      var1[var3] = ScriptRuntime.memberRef(var7, var6, var5, var0, var4);
      return var3;
   }

   private static int doRefNsName(Context var0, Interpreter.CallFrame var1, Object[] var2, double[] var3, int var4, int var5) {
      Object var6 = var2[var4];
      if (var6 == UniqueTag.DOUBLE_MARK) {
         var6 = ScriptRuntime.wrapNumber(var3[var4]);
      }

      Object var7 = var2[--var4];
      if (var7 == UniqueTag.DOUBLE_MARK) {
         var7 = ScriptRuntime.wrapNumber(var3[var4]);
      }

      var2[var4] = ScriptRuntime.nameRef(var7, var6, var0, var1.scope, var5);
      return var4;
   }

   private static Interpreter.CallFrame initFrameForNoSuchMethod(
      Context var0,
      Interpreter.CallFrame var1,
      int var2,
      Object[] var3,
      double[] var4,
      int var5,
      int var6,
      Scriptable var7,
      Scriptable var8,
      ScriptRuntime.NoSuchMethodShim var9,
      InterpretedFunction var10
   ) {
      Object[] var11 = null;
      int var12 = var5 + 2;
      Object[] var13 = new Object[var2];

      for (int var14 = 0; var14 < var2; var12++) {
         Object var15 = var3[var12];
         if (var15 == UniqueTag.DOUBLE_MARK) {
            var15 = ScriptRuntime.wrapNumber(var4[var12]);
         }

         var13[var14] = var15;
         var14++;
      }

      var11 = new Object[]{var9.methodName, var0.newArray(var8, var13)};
      Interpreter.CallFrame var17 = var1;
      if (var6 == -55) {
         var17 = var1.parentFrame;
         exitFrame(var0, var1, null);
      }

      Interpreter.CallFrame var18 = initFrame(var0, var8, var7, var11, null, 0, 2, var10, var17);
      if (var6 != -55) {
         var1.savedStackTop = var5;
         var1.savedCallOp = var6;
      }

      return var18;
   }

   private static boolean doEquals(Object[] var0, double[] var1, int var2) {
      Object var3 = var0[var2 + 1];
      Object var4 = var0[var2];
      if (var3 == UniqueTag.DOUBLE_MARK) {
         return var4 == UniqueTag.DOUBLE_MARK ? var1[var2] == var1[var2 + 1] : ScriptRuntime.eqNumber(var1[var2 + 1], var4);
      } else {
         return var4 == UniqueTag.DOUBLE_MARK ? ScriptRuntime.eqNumber(var1[var2], var3) : ScriptRuntime.eq(var4, var3);
      }
   }

   private static boolean doShallowEquals(Object[] var0, double[] var1, int var2) {
      Object var3 = var0[var2 + 1];
      Object var4 = var0[var2];
      UniqueTag var5 = UniqueTag.DOUBLE_MARK;
      double var6;
      double var8;
      if (var3 == var5) {
         var6 = var1[var2 + 1];
         if (var4 == var5) {
            var8 = var1[var2];
         } else {
            if (!(var4 instanceof Number) || var4 instanceof BigInteger) {
               return false;
            }

            var8 = ((Number)var4).doubleValue();
         }
      } else {
         if (var4 != var5) {
            return ScriptRuntime.shallowEq(var4, var3);
         }

         var8 = var1[var2];
         if (!(var3 instanceof Number) || var3 instanceof BigInteger) {
            return false;
         }

         var6 = ((Number)var3).doubleValue();
      }

      return var8 == var6;
   }

   private static Interpreter.CallFrame processThrowable(Context var0, Object var1, Interpreter.CallFrame var2, int var3, boolean var4) {
      if (var3 >= 0) {
         if (var2.frozen) {
            var2 = var2.cloneFrozen();
         }

         int[] var5 = var2.idata.itsExceptionTable;
         var2.pc = var5[var3 + 2];
         if (var4) {
            var2.pcPrevBranch = var2.pc;
         }

         var2.savedStackTop = var2.emptyStackTop;
         int var6 = var2.localShift + var5[var3 + 5];
         int var7 = var2.localShift + var5[var3 + 4];
         var2.scope = (Scriptable)var2.stack[var6];
         var2.stack[var7] = var1;
         var1 = null;
      } else {
         Interpreter.ContinuationJump var12 = (Interpreter.ContinuationJump)var1;
         var1 = null;
         if (var12.branchFrame != var2) {
            Kit.codeBug();
         }

         if (var12.capturedFrame == null) {
            Kit.codeBug();
         }

         int var13 = var12.capturedFrame.frameIndex + 1;
         if (var12.branchFrame != null) {
            var13 -= var12.branchFrame.frameIndex;
         }

         int var14 = 0;
         Interpreter.CallFrame[] var8 = null;
         Interpreter.CallFrame var9 = var12.capturedFrame;

         for (int var10 = 0; var10 != var13; var10++) {
            if (!var9.frozen) {
               Kit.codeBug();
            }

            if (var9.useActivation) {
               if (var8 == null) {
                  var8 = new Interpreter.CallFrame[var13 - var10];
               }

               var8[var14] = var9;
               var14++;
            }

            var9 = var9.parentFrame;
         }

         while (var14 != 0) {
            var9 = var8[--var14];
            enterFrame(var0, var9, ScriptRuntime.emptyArgs, true);
         }

         var2 = var12.capturedFrame.cloneFrozen();
         setCallResult(var2, var12.result, var12.resultDbl);
      }

      var2.throwable = var1;
      return var2;
   }

   private static Object freezeGenerator(Context var0, Interpreter.CallFrame var1, int var2, Interpreter.GeneratorState var3, boolean var4) {
      if (var3.operation == 2) {
         throw ScriptRuntime.typeErrorById("msg.yield.closing");
      }

      var1.frozen = true;
      var1.result = var1.stack[var2];
      var1.resultDbl = var1.sDbl[var2];
      var1.savedStackTop = var2;
      var1.pc--;
      ScriptRuntime.exitActivationFunction(var0);
      Object var5 = var1.result != UniqueTag.DOUBLE_MARK ? var1.result : ScriptRuntime.wrapNumber(var1.resultDbl);
      return var4 ? new ES6Generator.YieldStarResult(var5) : var5;
   }

   private static Object thawGenerator(Interpreter.CallFrame var0, int var1, Interpreter.GeneratorState var2, int var3) {
      var0.frozen = false;
      int var4 = getIndex(var0.idata.itsICode, var0.pc);
      var0.pc += 2;
      if (var2.operation == 1) {
         return new JavaScriptException(var2.value, var0.idata.itsSourceFile, var4);
      }

      if (var2.operation == 2) {
         return var2.value;
      }

      if (var2.operation != 0) {
         throw Kit.codeBug();
      }

      if (var3 == 73 || var3 == -66) {
         var0.stack[var1] = var2.value;
      }

      return Scriptable.NOT_FOUND;
   }

   private static Interpreter.CallFrame initFrameForApplyOrCall(
      Context var0,
      Interpreter.CallFrame var1,
      int var2,
      Object[] var3,
      double[] var4,
      int var5,
      int var6,
      Scriptable var7,
      IdFunctionObject var8,
      InterpretedFunction var9
   ) {
      Scriptable var10;
      if (var2 != 0) {
         Object var11 = var3[var5 + 2];
         if (var11 == UniqueTag.DOUBLE_MARK) {
            var11 = ScriptRuntime.wrapNumber(var4[var5 + 2]);
         }

         var10 = ScriptRuntime.toObjectOrNull(var0, var11, var1.scope);
      } else {
         var10 = null;
      }

      if (var10 == null) {
         var10 = ScriptRuntime.getTopCallScope(var0);
      }

      if (var6 == -55) {
         exitFrame(var0, var1, null);
         var1 = var1.parentFrame;
      } else {
         var1.savedStackTop = var5;
         var1.savedCallOp = var6;
      }

      Interpreter.CallFrame var13;
      if (BaseFunction.isApply(var8)) {
         Object[] var12 = var2 < 2 ? ScriptRuntime.emptyArgs : ScriptRuntime.getApplyArguments(var0, var3[var5 + 3]);
         var13 = initFrame(var0, var7, var10, var12, null, 0, var12.length, var9, var1);
      } else {
         for (int var14 = 1; var14 < var2; var14++) {
            var3[var5 + 1 + var14] = var3[var5 + 2 + var14];
            var4[var5 + 1 + var14] = var4[var5 + 2 + var14];
         }

         int var15 = var2 < 2 ? 0 : var2 - 1;
         var13 = initFrame(var0, var7, var10, var3, var4, var5 + 2, var15, var9, var1);
      }

      return var13;
   }

   private static Interpreter.CallFrame initFrame(
      Context var0, Scriptable var1, Scriptable var2, Object[] var3, double[] var4, int var5, int var6, InterpretedFunction var7, Interpreter.CallFrame var8
   ) {
      Interpreter.CallFrame var9 = new Interpreter.CallFrame(var0, var2, var7, var8);
      var9.initializeArgs(var0, var1, var3, var4, var5, var6);
      enterFrame(var0, var9, var3, false);
      return var9;
   }

   private static void enterFrame(Context var0, Interpreter.CallFrame var1, Object[] var2, boolean var3) {
      boolean var4 = var1.idata.itsNeedsActivation;
      boolean var5 = var1.debuggerFrame != null;
      if (var4 || var5) {
         Scriptable var6 = var1.scope;
         if (var6 == null) {
            Kit.codeBug();
         } else if (var3) {
            while (var6 instanceof NativeWith) {
               var6 = var6.getParentScope();
               if (var6 == null || var1.parentFrame != null && var1.parentFrame.scope == var6) {
                  Kit.codeBug();
                  break;
               }
            }
         }

         if (var5) {
            var1.debuggerFrame.onEnter(var0, var6, var1.thisObj, var2);
         }

         if (var4) {
            ScriptRuntime.enterActivationFunction(var0, var6);
         }
      }
   }

   private static void exitFrame(Context var0, Interpreter.CallFrame var1, Object var2) {
      if (var1.idata.itsNeedsActivation) {
         ScriptRuntime.exitActivationFunction(var0);
      }

      if (var1.debuggerFrame != null) {
         try {
            if (var2 instanceof Throwable) {
               var1.debuggerFrame.onExit(var0, true, var2);
            } else {
               Interpreter.ContinuationJump var4 = (Interpreter.ContinuationJump)var2;
               Object var3;
               if (var4 == null) {
                  var3 = var1.result;
               } else {
                  var3 = var4.result;
               }

               if (var3 == UniqueTag.DOUBLE_MARK) {
                  double var5;
                  if (var4 == null) {
                     var5 = var1.resultDbl;
                  } else {
                     var5 = var4.resultDbl;
                  }

                  var3 = ScriptRuntime.wrapNumber(var5);
               }

               var1.debuggerFrame.onExit(var0, false, var3);
            }
         } catch (Throwable var7) {
            System.err.println("RHINO USAGE WARNING: onExit terminated with exception");
            var7.printStackTrace(System.err);
         }
      }
   }

   private static void setCallResult(Interpreter.CallFrame var0, Object var1, double var2) {
      if (var0.savedCallOp == 38) {
         var0.stack[var0.savedStackTop] = var1;
         var0.sDbl[var0.savedStackTop] = var2;
      } else if (var0.savedCallOp == 30) {
         if (var1 instanceof Scriptable) {
            var0.stack[var0.savedStackTop] = var1;
         }
      } else {
         Kit.codeBug();
      }

      var0.savedCallOp = 0;
   }

   public static NativeContinuation captureContinuation(Context var0) {
      if (var0.lastInterpreterFrame != null && var0.lastInterpreterFrame instanceof Interpreter.CallFrame) {
         return captureContinuation(var0, (Interpreter.CallFrame)var0.lastInterpreterFrame, true);
      } else {
         throw new IllegalStateException("Interpreter frames not found");
      }
   }

   private static NativeContinuation captureContinuation(Context var0, Interpreter.CallFrame var1, boolean var2) {
      NativeContinuation var3 = new NativeContinuation();
      ScriptRuntime.setObjectProtoAndParent(var3, ScriptRuntime.getTopCallScope(var0));
      Interpreter.CallFrame var4 = var1;
      Interpreter.CallFrame var5 = var1;

      while (var4 != null && !var4.frozen) {
         var4.frozen = true;

         for (int var6 = var4.savedStackTop + 1; var6 != var4.stack.length; var6++) {
            var4.stack[var6] = null;
            var4.stackAttributes[var6] = 0;
         }

         if (var4.savedCallOp == 38) {
            var4.stack[var4.savedStackTop] = null;
         } else if (var4.savedCallOp != 30) {
            Kit.codeBug();
         }

         var5 = var4;
         var4 = var4.parentFrame;
      }

      if (var2) {
         while (var5.parentFrame != null) {
            var5 = var5.parentFrame;
         }

         if (!var5.isContinuationsTopFrame) {
            throw new IllegalStateException(
               "Cannot capture continuation from JavaScript code not called directly by executeScriptWithContinuations or callFunctionWithContinuations"
            );
         }
      }

      var3.initImplementation(var1);
      return var3;
   }

   private static int stack_int32(Interpreter.CallFrame var0, int var1) {
      Object var2 = var0.stack[var1];
      return var2 == UniqueTag.DOUBLE_MARK ? ScriptRuntime.toInt32(var0.sDbl[var1]) : ScriptRuntime.toInt32(var2);
   }

   private static double stack_double(Interpreter.CallFrame var0, int var1) {
      Object var2 = var0.stack[var1];
      return var2 != UniqueTag.DOUBLE_MARK ? ScriptRuntime.toNumber(var2) : var0.sDbl[var1];
   }

   private static Number stack_numeric(Interpreter.CallFrame var0, int var1) {
      Object var2 = var0.stack[var1];
      return var2 != UniqueTag.DOUBLE_MARK ? ScriptRuntime.toNumeric(var2) : var0.sDbl[var1];
   }

   private static boolean stack_boolean(Interpreter.CallFrame var0, int var1) {
      Object var2 = var0.stack[var1];
      if (Boolean.TRUE.equals(var2)) {
         return true;
      }

      if (Boolean.FALSE.equals(var2)) {
         return false;
      }

      if (var2 == UniqueTag.DOUBLE_MARK) {
         double var5 = var0.sDbl[var1];
         return !Double.isNaN(var5) && var5 != 0.0;
      }

      if (var2 == null || var2 == Undefined.instance) {
         return false;
      }

      if (var2 instanceof BigInteger) {
         return !var2.equals(BigInteger.ZERO);
      }

      if (!(var2 instanceof Number)) {
         return ScriptRuntime.toBoolean(var2);
      }

      double var3 = ((Number)var2).doubleValue();
      return !Double.isNaN(var3) && var3 != 0.0;
   }

   private static void doAdd(Object[] var0, double[] var1, int var2, Context var3) {
      Object var4 = var0[var2 + 1];
      Object var5 = var0[var2];
      double var6;
      boolean var8;
      if (var4 == UniqueTag.DOUBLE_MARK) {
         var6 = var1[var2 + 1];
         if (var5 == UniqueTag.DOUBLE_MARK) {
            var1[var2] += var6;
            return;
         }

         var8 = true;
      } else {
         if (var5 != UniqueTag.DOUBLE_MARK) {
            if (var5 instanceof Scriptable || var4 instanceof Scriptable) {
               var0[var2] = ScriptRuntime.add(var5, var4, var3);
            } else if (var5 instanceof CharSequence) {
               if (var4 instanceof CharSequence) {
                  var0[var2] = new ConsString((CharSequence)var5, (CharSequence)var4);
               } else {
                  var0[var2] = new ConsString((CharSequence)var5, ScriptRuntime.toCharSequence(var4));
               }
            } else if (var4 instanceof CharSequence) {
               var0[var2] = new ConsString(ScriptRuntime.toCharSequence(var5), (CharSequence)var4);
            } else {
               Number var14 = var5 instanceof Number ? (Number)var5 : ScriptRuntime.toNumeric(var5);
               Number var10 = var4 instanceof Number ? (Number)var4 : ScriptRuntime.toNumeric(var4);
               if (var14 instanceof BigInteger && var10 instanceof BigInteger) {
                  var0[var2] = ((BigInteger)var14).add((BigInteger)var10);
               } else {
                  if (var14 instanceof BigInteger || var10 instanceof BigInteger) {
                     throw ScriptRuntime.typeErrorById("msg.cant.convert.to.number", "BigInt");
                  }

                  var0[var2] = UniqueTag.DOUBLE_MARK;
                  var1[var2] = var14.doubleValue() + var10.doubleValue();
               }
            }

            return;
         }

         var6 = var1[var2];
         var5 = var4;
         var8 = false;
      }

      if (var5 instanceof Scriptable) {
         var4 = ScriptRuntime.wrapNumber(var6);
         if (!var8) {
            Object var9 = var5;
            var5 = var4;
            var4 = var9;
         }

         var0[var2] = ScriptRuntime.add(var5, var4, var3);
      } else if (var5 instanceof CharSequence) {
         String var12 = ScriptRuntime.numberToString(var6, 10);
         if (var8) {
            var0[var2] = new ConsString((CharSequence)var5, var12);
         } else {
            var0[var2] = new ConsString(var12, (CharSequence)var5);
         }
      } else {
         Number var13 = var5 instanceof Number ? (Number)var5 : ScriptRuntime.toNumeric(var5);
         if (var13 instanceof BigInteger) {
            throw ScriptRuntime.typeErrorById("msg.cant.convert.to.number", "BigInt");
         }

         var0[var2] = UniqueTag.DOUBLE_MARK;
         var1[var2] = var13.doubleValue() + var6;
      }
   }

   private static int doArithmetic(Interpreter.CallFrame var0, int var1, Object[] var2, double[] var3, int var4) {
      Number var5 = stack_numeric(var0, var4 - 1);
      Number var6 = stack_numeric(var0, var4);
      var4--;
      Number var7 = null;
      switch (var1) {
         case 22:
            var7 = ScriptRuntime.subtract(var5, var6);
            break;
         case 23:
            var7 = ScriptRuntime.multiply(var5, var6);
            break;
         case 24:
            var7 = ScriptRuntime.divide(var5, var6);
            break;
         case 25:
            var7 = ScriptRuntime.remainder(var5, var6);
            break;
         case 75:
            var7 = ScriptRuntime.exponentiate(var5, var6);
      }

      if (var7 instanceof BigInteger) {
         var2[var4] = var7;
      } else {
         var2[var4] = UniqueTag.DOUBLE_MARK;
         var3[var4] = var7.doubleValue();
      }

      return var4;
   }

   private static Object[] getArgsArray(Object[] var0, double[] var1, int var2, int var3) {
      if (var3 == 0) {
         return ScriptRuntime.emptyArgs;
      }

      Object[] var4 = new Object[var3];
      int var5 = 0;

      while (var5 != var3) {
         Object var6 = var0[var2];
         if (var6 == UniqueTag.DOUBLE_MARK) {
            var6 = ScriptRuntime.wrapNumber(var1[var2]);
         }

         var4[var5] = var6;
         var5++;
         var2++;
      }

      return var4;
   }

   private static void addInstructionCount(Context var0, Interpreter.CallFrame var1, int var2) {
      var0.instructionCount = var0.instructionCount + var1.pc - var1.pcPrevBranch + var2;
      if (var0.instructionCount > var0.instructionThreshold) {
         var0.observeInstructionCount(var0.instructionCount);
         var0.instructionCount = 0;
      }
   }

   private static class CallFrame implements Serializable, Cloneable {
      private static final long serialVersionUID = -2843792508994958978L;
      Interpreter.CallFrame parentFrame;
      int frameIndex;
      boolean frozen;
      final InterpretedFunction fnOrScript;
      final InterpreterData idata;
      Object[] stack;
      int[] stackAttributes;
      double[] sDbl;
      final Interpreter.CallFrame varSource;
      final int localShift;
      final int emptyStackTop;
      final DebugFrame debuggerFrame;
      final boolean useActivation;
      boolean isContinuationsTopFrame;
      final Scriptable thisObj;
      Object result;
      double resultDbl;
      int pc;
      int pcPrevBranch;
      int pcSourceLineStart;
      Scriptable scope;
      int savedStackTop;
      int savedCallOp;
      Object throwable;

      CallFrame(Context var1, Scriptable var2, InterpretedFunction var3, Interpreter.CallFrame var4) {
         this.idata = var3.idata;
         this.debuggerFrame = var1.debugger != null ? var1.debugger.getFrame(var1, this.idata) : null;
         this.useActivation = this.debuggerFrame != null || this.idata.itsNeedsActivation;
         this.emptyStackTop = this.idata.itsMaxVars + this.idata.itsMaxLocals - 1;
         this.fnOrScript = var3;
         this.varSource = this;
         this.localShift = this.idata.itsMaxVars;
         this.thisObj = var2;
         this.parentFrame = var4;
         this.frameIndex = var4 == null ? 0 : var4.frameIndex + 1;
         if (this.frameIndex > var1.getMaximumInterpreterStackDepth()) {
            throw Context.reportRuntimeError("Exceeded maximum stack depth");
         }

         this.result = Undefined.instance;
         this.pcSourceLineStart = this.idata.firstLinePC;
         this.savedStackTop = this.emptyStackTop;
      }

      void initializeArgs(Context var1, Scriptable var2, Object[] var3, double[] var4, int var5, int var6) {
         if (this.useActivation) {
            if (var4 != null) {
               var3 = Interpreter.getArgsArray(var3, var4, var5, var6);
            }

            var5 = 0;
            var4 = null;
         }

         if (this.idata.itsFunctionType != 0) {
            this.scope = this.fnOrScript.getParentScope();
            if (this.useActivation) {
               if (this.idata.itsFunctionType == 4) {
                  this.scope = ScriptRuntime.createArrowFunctionActivation(this.fnOrScript, var1, this.scope, var3, this.idata.isStrict, this.idata.argsHasRest);
               } else {
                  this.scope = ScriptRuntime.createFunctionActivation(this.fnOrScript, var1, this.scope, var3, this.idata.isStrict, this.idata.argsHasRest);
               }
            }
         } else {
            this.scope = var2;
            ScriptRuntime.initScript(this.fnOrScript, this.thisObj, var1, this.scope, this.fnOrScript.idata.evalScriptFlag);
         }

         if (this.idata.itsNestedFunctions != null) {
            if (this.idata.itsFunctionType != 0 && !this.idata.itsNeedsActivation) {
               Kit.codeBug();
            }

            for (int var7 = 0; var7 < this.idata.itsNestedFunctions.length; var7++) {
               InterpreterData var8 = this.idata.itsNestedFunctions[var7];
               if (var8.itsFunctionType == 1) {
                  Interpreter.initFunction(var1, this.scope, this.fnOrScript, var7);
               }
            }
         }

         int var15 = this.idata.itsMaxFrameArray;
         if (var15 != this.emptyStackTop + this.idata.itsMaxStack + 1) {
            Kit.codeBug();
         }

         this.stack = new Object[var15];
         this.stackAttributes = new int[var15];
         this.sDbl = new double[var15];
         int var16 = this.idata.getParamAndVarCount();

         for (int var9 = 0; var9 < var16; var9++) {
            if (this.idata.getParamOrVarConst(var9)) {
               this.stackAttributes[var9] = 13;
            }
         }

         int var17 = this.idata.argCount;
         if (var17 > var6) {
            var17 = var6;
         }

         System.arraycopy(var3, var5, this.stack, 0, var17);
         if (var4 != null) {
            System.arraycopy(var4, var5, this.sDbl, 0, var17);
         }

         for (int var10 = var17; var10 != this.idata.itsMaxVars; var10++) {
            this.stack[var10] = Undefined.instance;
         }

         if (this.idata.argsHasRest) {
            int var11 = this.idata.argCount - 1;
            Object[] var18;
            if (var6 >= this.idata.argCount) {
               var18 = new Object[var6 - var11];
               var5 += var11;

               for (int var12 = 0; var12 != var18.length; var12++) {
                  Object var13 = var3[var5];
                  if (var13 == UniqueTag.DOUBLE_MARK) {
                     var13 = ScriptRuntime.wrapNumber(var4[var5]);
                  }

                  var18[var12] = var13;
                  var5++;
               }
            } else {
               var18 = ScriptRuntime.emptyArgs;
            }

            this.stack[var11] = var1.newArray(this.scope, var18);
         }
      }

      Interpreter.CallFrame cloneFrozen() {
         if (!this.frozen) {
            Kit.codeBug();
         }

         Interpreter.CallFrame var1;
         try {
            var1 = (Interpreter.CallFrame)this.clone();
         } catch (CloneNotSupportedException var3) {
            throw new IllegalStateException();
         }

         var1.stack = (Object[])this.stack.clone();
         var1.stackAttributes = (int[])this.stackAttributes.clone();
         var1.sDbl = (double[])this.sDbl.clone();
         var1.frozen = false;
         return var1;
      }

      @Override
      public boolean equals(Object var1) {
         if (var1 instanceof Interpreter.CallFrame) {
            try (Context var2 = Context.enter()) {
               if (ScriptRuntime.hasTopCall(var2)) {
                  return this.equalsInTopScope(var1);
               }

               Scriptable var4 = ScriptableObject.getTopLevelScope(this.scope);
               return (Boolean)ScriptRuntime.doTopCall(
                  (var2x, var3, var4x, var5) -> this.equalsInTopScope(var1), var2, var4, var4, ScriptRuntime.emptyArgs, this.isStrictTopFrame()
               );
            }
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         int var1 = 0;
         Interpreter.CallFrame var2 = this;
         int var3 = 0;

         do {
            var3 = 31 * (31 * var3 + var2.pc) + var2.idata.icodeHashCode();
            var2 = var2.parentFrame;
         } while (var2 != null && var1++ < 8);

         return var3;
      }

      private Boolean equalsInTopScope(Object var1) {
         return EqualObjectGraphs.withThreadLocal(var2 -> equals(this, (Interpreter.CallFrame)var1, var2));
      }

      private boolean isStrictTopFrame() {
         Interpreter.CallFrame var1 = this;

         while (true) {
            Interpreter.CallFrame var2 = var1.parentFrame;
            if (var2 == null) {
               return var1.idata.isStrict;
            }

            var1 = var2;
         }
      }

      private static Boolean equals(Interpreter.CallFrame var0, Interpreter.CallFrame var1, EqualObjectGraphs var2) {
         while (var0 != var1) {
            if (var0 == null || var1 == null) {
               return Boolean.FALSE;
            }

            if (!var0.fieldsEqual(var1, var2)) {
               return Boolean.FALSE;
            }

            var0 = var0.parentFrame;
            var1 = var1.parentFrame;
         }

         return Boolean.TRUE;
      }

      private boolean fieldsEqual(Interpreter.CallFrame var1, EqualObjectGraphs var2) {
         return this.frameIndex == var1.frameIndex
            && this.pc == var1.pc
            && Interpreter.compareIdata(this.idata, var1.idata)
            && var2.equalGraphs(this.varSource.stack, var1.varSource.stack)
            && Arrays.equals(this.varSource.sDbl, var1.varSource.sDbl)
            && var2.equalGraphs(this.thisObj, var1.thisObj)
            && var2.equalGraphs(this.fnOrScript, var1.fnOrScript)
            && var2.equalGraphs(this.scope, var1.scope);
      }
   }

   private static final class ContinuationJump implements Serializable {
      private static final long serialVersionUID = 7687739156004308247L;
      Interpreter.CallFrame capturedFrame;
      Interpreter.CallFrame branchFrame;
      Object result;
      double resultDbl;

      ContinuationJump(NativeContinuation var1, Interpreter.CallFrame var2) {
         this.capturedFrame = (Interpreter.CallFrame)var1.getImplementation();
         if (this.capturedFrame != null && var2 != null) {
            Interpreter.CallFrame var3 = this.capturedFrame;
            Interpreter.CallFrame var4 = var2;
            int var5 = var3.frameIndex - var4.frameIndex;
            if (var5 != 0) {
               if (var5 < 0) {
                  var3 = var2;
                  var4 = this.capturedFrame;
                  var5 = -var5;
               }

               do {
                  var3 = var3.parentFrame;
               } while (--var5 != 0);

               if (var3.frameIndex != var4.frameIndex) {
                  Kit.codeBug();
               }
            }

            while (var3 != var4 && var3 != null) {
               var3 = var3.parentFrame;
               var4 = var4.parentFrame;
            }

            this.branchFrame = var3;
            if (this.branchFrame != null && !this.branchFrame.frozen) {
               Kit.codeBug();
            }
         } else {
            this.branchFrame = null;
         }
      }
   }

   static class GeneratorState {
      int operation;
      Object value;
      RuntimeException returnedException;

      GeneratorState(int var1, Object var2) {
         this.operation = var1;
         this.value = var2;
      }
   }
}
