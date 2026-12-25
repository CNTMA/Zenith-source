package org.apache.bcel.verifier.structurals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.bcel.generic.ATHROW;
import org.apache.bcel.generic.BranchInstruction;
import org.apache.bcel.generic.GotoInstruction;
import org.apache.bcel.generic.Instruction;
import org.apache.bcel.generic.InstructionHandle;
import org.apache.bcel.generic.JsrInstruction;
import org.apache.bcel.generic.MethodGen;
import org.apache.bcel.generic.RET;
import org.apache.bcel.generic.ReturnInstruction;
import org.apache.bcel.generic.Select;
import org.apache.bcel.verifier.exc.AssertionViolatedException;
import org.apache.bcel.verifier.exc.StructuralCodeConstraintException;

public class ControlFlowGraph {
   private final Subroutines subroutines;
   private final ExceptionHandlers exceptionhandlers;
   private final Map<InstructionHandle, InstructionContext> instructionContexts = new HashMap<>();

   public ControlFlowGraph(MethodGen var1) {
      this(var1, true);
   }

   public ControlFlowGraph(MethodGen var1, boolean var2) {
      this.subroutines = new Subroutines(var1, var2);
      this.exceptionhandlers = new ExceptionHandlers(var1);
      InstructionHandle[] var3 = var1.getInstructionList().getInstructionHandles();

      for (InstructionHandle var7 : var3) {
         this.instructionContexts.put(var7, new ControlFlowGraph.InstructionContextImpl(var7));
      }
   }

   public InstructionContext contextOf(InstructionHandle var1) {
      InstructionContext var2 = this.instructionContexts.get(var1);
      if (var2 == null) {
         throw new AssertionViolatedException("InstructionContext requested for an InstructionHandle that's not known!");
      } else {
         return var2;
      }
   }

   public InstructionContext[] contextsOf(InstructionHandle[] var1) {
      InstructionContext[] var2 = new InstructionContext[var1.length];
      Arrays.setAll(var2, var2x -> this.contextOf(var1[var2x]));
      return var2;
   }

   public InstructionContext[] getInstructionContexts() {
      InstructionContext[] var1 = new InstructionContext[this.instructionContexts.size()];
      return this.instructionContexts.values().toArray(var1);
   }

   public boolean isDead(InstructionHandle var1) {
      return this.subroutines.subroutineOf(var1) == null;
   }

   private class InstructionContextImpl implements InstructionContext {
      private int TAG;
      private final InstructionHandle instruction;
      private final Map<InstructionContext, Frame> inFrames;
      private final Map<InstructionContext, Frame> outFrames;
      private List<InstructionContext> executionPredecessors;

      public InstructionContextImpl(InstructionHandle var2) {
         if (var2 == null) {
            throw new AssertionViolatedException("Cannot instantiate InstructionContextImpl from NULL.");
         }

         this.instruction = var2;
         this.inFrames = new HashMap<>();
         this.outFrames = new HashMap<>();
      }

      private InstructionHandle[] _getSuccessors() {
         InstructionHandle[] var1 = new InstructionHandle[1];
         Instruction var2 = this.getInstruction().getInstruction();
         if (var2 instanceof RET) {
            Subroutine var6 = ControlFlowGraph.this.subroutines.subroutineOf(this.getInstruction());
            if (var6 == null) {
               throw new AssertionViolatedException("Asking for successors of a RET in dead code?!");
            }

            InstructionHandle[] var7 = var6.getEnteringJsrInstructions();
            InstructionHandle[] var5 = new InstructionHandle[var7.length];
            Arrays.setAll(var5, var1x -> var7[var1x].getNext());
            return var5;
         } else if (var2 instanceof ReturnInstruction || var2 instanceof ATHROW) {
            return InstructionHandle.EMPTY_ARRAY;
         } else if (var2 instanceof JsrInstruction) {
            var1[0] = ((JsrInstruction)var2).getTarget();
            return var1;
         } else if (var2 instanceof GotoInstruction) {
            var1[0] = ((GotoInstruction)var2).getTarget();
            return var1;
         } else if (!(var2 instanceof BranchInstruction)) {
            var1[0] = this.getInstruction().getNext();
            return var1;
         } else if (var2 instanceof Select) {
            InstructionHandle[] var3 = ((Select)var2).getTargets();
            InstructionHandle[] var4 = new InstructionHandle[var3.length + 1];
            var4[0] = ((Select)var2).getTarget();
            System.arraycopy(var3, 0, var4, 1, var3.length);
            return var4;
         } else {
            return new InstructionHandle[]{this.getInstruction().getNext(), ((BranchInstruction)var2).getTarget()};
         }
      }

      @Override
      public boolean execute(Frame var1, ArrayList<InstructionContext> var2, InstConstraintVisitor var3, ExecutionVisitor var4) {
         List var5 = (List)var2.clone();
         this.executionPredecessors = var5;
         if ((
               this.lastExecutionJSR() != null
                  || ControlFlowGraph.this.subroutines.subroutineOf(this.getInstruction()) == ControlFlowGraph.this.subroutines.getTopLevel()
            )
            && (
               this.lastExecutionJSR() == null
                  || ControlFlowGraph.this.subroutines.subroutineOf(this.getInstruction()) != ControlFlowGraph.this.subroutines.getTopLevel()
            )) {
            Frame var6 = this.inFrames.get(this.lastExecutionJSR());
            if (var6 == null) {
               this.inFrames.put(this.lastExecutionJSR(), var1);
               var6 = var1;
            } else if (var6.equals(var1) || !this.mergeInFrames(var1)) {
               return false;
            }

            Frame var7 = var6.getClone();

            try {
               var3.setFrame(var7);
               this.getInstruction().accept(var3);
            } catch (StructuralCodeConstraintException var9) {
               var9.extendMessage("", "\nInstructionHandle: " + this.getInstruction() + "\n");
               var9.extendMessage("", "\nExecution Frame:\n" + var7);
               this.extendMessageWithFlow(var9);
               throw var9;
            }

            var4.setFrame(var7);
            this.getInstruction().accept(var4);
            this.outFrames.put(this.lastExecutionJSR(), var7);
            return true;
         } else {
            throw new AssertionViolatedException("Huh?! Am I '" + this + "' part of a subroutine or not?");
         }
      }

      private void extendMessageWithFlow(StructuralCodeConstraintException var1) {
         String var2 = "Execution flow:\n";
         var1.extendMessage("", "Execution flow:\n" + this.getExecutionChain());
      }

      @Override
      public ExceptionHandler[] getExceptionHandlers() {
         return ControlFlowGraph.this.exceptionhandlers.getExceptionHandlers(this.getInstruction());
      }

      private String getExecutionChain() {
         StringBuilder var1 = new StringBuilder(this.toString());

         for (int var2 = this.executionPredecessors.size() - 1; var2 >= 0; var2--) {
            var1.insert(0, this.executionPredecessors.get(var2) + "\n");
         }

         return var1.toString();
      }

      @Override
      public Frame getInFrame() {
         ControlFlowGraph.InstructionContextImpl var2 = this.lastExecutionJSR();
         Frame var1 = this.inFrames.get(var2);
         if (var1 == null) {
            throw new AssertionViolatedException("inFrame not set! This:\n" + this + "\nInFrames: '" + this.inFrames + "'.");
         } else {
            return var1.getClone();
         }
      }

      @Override
      public InstructionHandle getInstruction() {
         return this.instruction;
      }

      @Override
      public Frame getOutFrame(ArrayList<InstructionContext> var1) {
         this.executionPredecessors = var1;
         ControlFlowGraph.InstructionContextImpl var3 = this.lastExecutionJSR();
         Frame var2 = this.outFrames.get(var3);
         if (var2 == null) {
            throw new AssertionViolatedException(
               "outFrame not set! This:\n" + this + "\nExecutionChain: " + this.getExecutionChain() + "\nOutFrames: '" + this.outFrames + "'."
            );
         } else {
            return var2.getClone();
         }
      }

      @Override
      public InstructionContext[] getSuccessors() {
         return ControlFlowGraph.this.contextsOf(this._getSuccessors());
      }

      @Override
      public int getTag() {
         return this.TAG;
      }

      private ControlFlowGraph.InstructionContextImpl lastExecutionJSR() {
         int var1 = this.executionPredecessors.size();
         int var2 = 0;

         for (int var3 = var1 - 1; var3 >= 0; var3--) {
            ControlFlowGraph.InstructionContextImpl var4 = (ControlFlowGraph.InstructionContextImpl)this.executionPredecessors.get(var3);
            Instruction var5 = var4.getInstruction().getInstruction();
            if (var5 instanceof RET) {
               var2++;
            }

            if (var5 instanceof JsrInstruction) {
               if (--var2 == -1) {
                  return var4;
               }
            }
         }

         return null;
      }

      private boolean mergeInFrames(Frame var1) {
         Frame var2 = this.inFrames.get(this.lastExecutionJSR());
         OperandStack var3 = var2.getStack().getClone();
         LocalVariables var4 = var2.getLocals().getClone();

         try {
            var2.getStack().merge(var1.getStack());
            var2.getLocals().merge(var1.getLocals());
         } catch (StructuralCodeConstraintException var6) {
            this.extendMessageWithFlow(var6);
            throw var6;
         }

         return !var3.equals(var2.getStack()) || !var4.equals(var2.getLocals());
      }

      @Override
      public void setTag(int var1) {
         this.TAG = var1;
      }

      @Override
      public String toString() {
         return this.getInstruction().toString(false) + "\t[InstructionContext]";
      }
   }
}
