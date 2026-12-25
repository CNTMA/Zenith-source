package org.apache.bcel.verifier.structurals;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Vector;
import org.apache.bcel.Repository;
import org.apache.bcel.classfile.JavaClass;
import org.apache.bcel.classfile.Method;
import org.apache.bcel.generic.ConstantPoolGen;
import org.apache.bcel.generic.InstructionHandle;
import org.apache.bcel.generic.JsrInstruction;
import org.apache.bcel.generic.MethodGen;
import org.apache.bcel.generic.ObjectType;
import org.apache.bcel.generic.RET;
import org.apache.bcel.generic.ReferenceType;
import org.apache.bcel.generic.ReturnInstruction;
import org.apache.bcel.generic.ReturnaddressType;
import org.apache.bcel.generic.Type;
import org.apache.bcel.verifier.PassVerifier;
import org.apache.bcel.verifier.VerificationResult;
import org.apache.bcel.verifier.Verifier;
import org.apache.bcel.verifier.exc.AssertionViolatedException;
import org.apache.bcel.verifier.exc.StructuralCodeConstraintException;
import org.apache.bcel.verifier.exc.VerifierConstraintViolatedException;

public final class Pass3bVerifier extends PassVerifier {
   private static final boolean DEBUG = true;
   private final Verifier myOwner;
   private final int methodNo;

   public Pass3bVerifier(Verifier var1, int var2) {
      this.myOwner = var1;
      this.methodNo = var2;
   }

   private void circulationPump(MethodGen var1, ControlFlowGraph var2, InstructionContext var3, Frame var4, InstConstraintVisitor var5, ExecutionVisitor var6) {
      new Random();
      Pass3bVerifier.InstructionContextQueue var8 = new Pass3bVerifier.InstructionContextQueue();
      var3.execute(var4, new ArrayList<>(), var5, var6);
      var8.add(var3, new ArrayList<>());

      while (!var8.isEmpty()) {
         InstructionContext var9 = var8.getIC(0);
         ArrayList var10 = var8.getEC(0);
         var8.remove(0);
         ArrayList var11 = (ArrayList)var10.clone();
         ArrayList var12 = (ArrayList)var10.clone();
         var12.add(var9);
         if (!(var9.getInstruction().getInstruction() instanceof RET)) {
            InstructionContext[] var25 = var9.getSuccessors();

            for (InstructionContext var39 : var25) {
               if (var39.execute(var9.getOutFrame(var11), var12, var5, var6)) {
                  ArrayList var42 = (ArrayList)var12.clone();
                  var8.add(var39, var42);
               }
            }
         } else {
            RET var13 = (RET)var9.getInstruction().getInstruction();
            ReturnaddressType var14 = (ReturnaddressType)var9.getOutFrame(var11).getLocals().get(var13.getIndex());
            InstructionContext var15 = var2.contextOf(var14.getTarget());
            InstructionContext var16 = null;
            int var17 = 0;

            for (int var18 = var11.size() - 1; var18 >= 0; var18--) {
               if (var17 < 0) {
                  throw new AssertionViolatedException("More RET than JSR in execution chain?!");
               }

               if (((InstructionContext)var11.get(var18)).getInstruction().getInstruction() instanceof JsrInstruction) {
                  if (var17 == 0) {
                     var16 = (InstructionContext)var11.get(var18);
                     break;
                  }

                  var17--;
               }

               if (((InstructionContext)var11.get(var18)).getInstruction().getInstruction() instanceof RET) {
                  var17++;
               }
            }

            if (var16 == null) {
               throw new AssertionViolatedException("RET without a JSR before in ExecutionChain?! EC: '" + var11 + "'.");
            }

            JsrInstruction var41 = (JsrInstruction)var16.getInstruction().getInstruction();
            if (var15 != var2.contextOf(var41.physicalSuccessor())) {
               throw new AssertionViolatedException(
                  "RET '" + var9.getInstruction() + "' info inconsistent: jump back to '" + var15 + "' or '" + var2.contextOf(var41.physicalSuccessor()) + "'?"
               );
            }

            if (var15.execute(var9.getOutFrame(var11), var12, var5, var6)) {
               ArrayList var19 = (ArrayList)var12.clone();
               var8.add(var15, var19);
            }
         }

         ExceptionHandler[] var26 = var9.getExceptionHandlers();

         for (ExceptionHandler var40 : var26) {
            InstructionContext var43 = var2.contextOf(var40.getHandlerStart());
            if (var43.execute(
               new Frame(
                  var9.getOutFrame(var11).getLocals(),
                  new OperandStack(var9.getOutFrame(var11).getStack().maxStack(), var40.getExceptionType() == null ? Type.THROWABLE : var40.getExceptionType())
               ),
               new ArrayList<>(),
               var5,
               var6
            )) {
               var8.add(var43, new ArrayList<>());
            }
         }
      }

      InstructionHandle var21 = var3.getInstruction();

      do {
         if (var21.getInstruction() instanceof ReturnInstruction && !var2.isDead(var21)) {
            InstructionContext var22 = var2.contextOf(var21);
            Frame var23 = var22.getOutFrame(new ArrayList<>());
            LocalVariables var24 = var23.getLocals();

            for (int var27 = 0; var27 < var24.maxLocals(); var27++) {
               if (var24.get(var27) instanceof UninitializedObjectType) {
                  this.addMessage(
                     "Warning: ReturnInstruction '" + var22 + "' may leave method with an uninitialized object in the local variables array '" + var24 + "'."
                  );
               }
            }

            OperandStack var28 = var23.getStack();

            for (int var31 = 0; var31 < var28.size(); var31++) {
               if (var28.peek(var31) instanceof UninitializedObjectType) {
                  this.addMessage(
                     "Warning: ReturnInstruction '" + var22 + "' may leave method with an uninitialized object on the operand stack '" + var28 + "'."
                  );
               }
            }

            ReferenceType var32 = null;
            OperandStack var36 = var22.getInFrame().getStack();
            if (var36.size() >= 1) {
               var32 = var36.peek();
            } else {
               var32 = Type.VOID;
            }

            if (var32 != null) {
               if (var32 instanceof ReferenceType) {
                  try {
                     if (!var32.isCastableTo(var1.getReturnType())) {
                        this.invalidReturnTypeError(var32, var1);
                     }
                  } catch (ClassNotFoundException var20) {
                     throw new IllegalArgumentException(var20);
                  }
               } else if (!var32.equals(var1.getReturnType().normalizeForStackOrLocal())) {
                  this.invalidReturnTypeError(var32, var1);
               }
            }
         }
      } while ((var21 = var21.getNext()) != null);
   }

   @Override
   public VerificationResult do_verify() {
      if (!this.myOwner.doPass3a(this.methodNo).equals(VerificationResult.VR_OK)) {
         return VerificationResult.VR_NOTYET;
      }

      JavaClass var1;
      try {
         var1 = Repository.lookupClass(this.myOwner.getClassName());
      } catch (ClassNotFoundException var12) {
         throw new AssertionViolatedException("Missing class: " + var12, var12);
      }

      ConstantPoolGen var2 = new ConstantPoolGen(var1.getConstantPool());
      InstConstraintVisitor var3 = new InstConstraintVisitor();
      var3.setConstantPoolGen(var2);
      ExecutionVisitor var4 = new ExecutionVisitor();
      var4.setConstantPoolGen(var2);
      Method[] var5 = var1.getMethods();

      try {
         MethodGen var6 = new MethodGen(var5[this.methodNo], this.myOwner.getClassName(), var2);
         var3.setMethodGen(var6);
         if (!var6.isAbstract() && !var6.isNative()) {
            ControlFlowGraph var15 = new ControlFlowGraph(var6);
            Frame var16 = new Frame(var6.getMaxLocals(), var6.getMaxStack());
            if (!var6.isStatic()) {
               if (var6.getName().equals("<init>")) {
                  Frame.setThis(new UninitializedObjectType(ObjectType.getInstance(var1.getClassName())));
                  var16.getLocals().set(0, Frame.getThis());
               } else {
                  Frame.setThis(null);
                  var16.getLocals().set(0, ObjectType.getInstance(var1.getClassName()));
               }
            }

            Type[] var9 = var6.getArgumentTypes();
            int var10 = 0;

            for (int var11 = 0; var11 < var9.length; var11++) {
               if (var9[var11] == Type.SHORT || var9[var11] == Type.BYTE || var9[var11] == Type.CHAR || var9[var11] == Type.BOOLEAN) {
                  var9[var11] = Type.INT;
               }

               var16.getLocals().set(var10 + var11 + (var6.isStatic() ? 0 : 1), var9[var11]);
               if (var9[var11].getSize() == 2) {
                  var16.getLocals().set(++var10 + var11 + (var6.isStatic() ? 0 : 1), Type.UNKNOWN);
               }
            }

            this.circulationPump(var6, var15, var15.contextOf(var6.getInstructionList().getStart()), var16, var3, var4);
         }
      } catch (VerifierConstraintViolatedException var13) {
         var13.extendMessage("Constraint violated in method '" + var5[this.methodNo] + "':\n", "");
         return new VerificationResult(2, var13.getMessage());
      } catch (RuntimeException var14) {
         StringWriter var7 = new StringWriter();
         PrintWriter var8 = new PrintWriter(var7);
         var14.printStackTrace(var8);
         throw new AssertionViolatedException(
            "Some RuntimeException occurred while verify()ing class '"
               + var1.getClassName()
               + "', method '"
               + var5[this.methodNo]
               + "'. Original RuntimeException's stack trace:\n---\n"
               + var7
               + "---\n",
            var14
         );
      }

      return VerificationResult.VR_OK;
   }

   public int getMethodNo() {
      return this.methodNo;
   }

   public void invalidReturnTypeError(Type var1, MethodGen var2) {
      throw new StructuralCodeConstraintException("Returned type " + var1 + " does not match Method's return type " + var2.getReturnType());
   }

   private static final class InstructionContextQueue {
      private final List<InstructionContext> ics = new Vector<>();
      private final List<ArrayList<InstructionContext>> ecs = new Vector<>();

      private InstructionContextQueue() {
      }

      public void add(InstructionContext var1, ArrayList<InstructionContext> var2) {
         this.ics.add(var1);
         this.ecs.add(var2);
      }

      public ArrayList<InstructionContext> getEC(int var1) {
         return this.ecs.get(var1);
      }

      public InstructionContext getIC(int var1) {
         return this.ics.get(var1);
      }

      public boolean isEmpty() {
         return this.ics.isEmpty();
      }

      public void remove(int var1) {
         this.ics.remove(var1);
         this.ecs.remove(var1);
      }

      public int size() {
         return this.ics.size();
      }
   }
}
