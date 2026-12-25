package org.apache.bcel.verifier.structurals;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.apache.bcel.generic.ASTORE;
import org.apache.bcel.generic.ATHROW;
import org.apache.bcel.generic.BranchInstruction;
import org.apache.bcel.generic.CodeExceptionGen;
import org.apache.bcel.generic.GotoInstruction;
import org.apache.bcel.generic.IndexedInstruction;
import org.apache.bcel.generic.Instruction;
import org.apache.bcel.generic.InstructionHandle;
import org.apache.bcel.generic.JsrInstruction;
import org.apache.bcel.generic.LocalVariableInstruction;
import org.apache.bcel.generic.MethodGen;
import org.apache.bcel.generic.RET;
import org.apache.bcel.generic.ReturnInstruction;
import org.apache.bcel.generic.Select;
import org.apache.bcel.verifier.exc.AssertionViolatedException;
import org.apache.bcel.verifier.exc.StructuralCodeConstraintException;

public class Subroutines {
   private final Map<InstructionHandle, Subroutine> subroutines = new HashMap<>();
   public final Subroutine TOPLEVEL;

   private static InstructionHandle[] getSuccessors(InstructionHandle var0) {
      InstructionHandle[] var1 = new InstructionHandle[1];
      Instruction var2 = var0.getInstruction();
      if (var2 instanceof RET || var2 instanceof ReturnInstruction || var2 instanceof ATHROW) {
         return InstructionHandle.EMPTY_ARRAY;
      } else if (var2 instanceof JsrInstruction) {
         var1[0] = var0.getNext();
         return var1;
      } else if (var2 instanceof GotoInstruction) {
         var1[0] = ((GotoInstruction)var2).getTarget();
         return var1;
      } else if (!(var2 instanceof BranchInstruction)) {
         var1[0] = var0.getNext();
         return var1;
      } else if (var2 instanceof Select) {
         InstructionHandle[] var3 = ((Select)var2).getTargets();
         InstructionHandle[] var4 = new InstructionHandle[var3.length + 1];
         var4[0] = ((Select)var2).getTarget();
         System.arraycopy(var3, 0, var4, 1, var3.length);
         return var4;
      } else {
         return new InstructionHandle[]{var0.getNext(), ((BranchInstruction)var2).getTarget()};
      }
   }

   public Subroutines(MethodGen var1) {
      this(var1, true);
   }

   public Subroutines(MethodGen var1, boolean var2) {
      InstructionHandle[] var3 = var1.getInstructionList().getInstructionHandles();
      CodeExceptionGen[] var4 = var1.getExceptionHandlers();
      this.TOPLEVEL = new Subroutines.SubroutineImpl();
      HashSet var5 = new HashSet();

      for (InstructionHandle var9 : var3) {
         Instruction var10 = var9.getInstruction();
         if (var10 instanceof JsrInstruction) {
            var5.add(((JsrInstruction)var10).getTarget());
         }
      }

      for (InstructionHandle var20 : var5) {
         Subroutines.SubroutineImpl var23 = new Subroutines.SubroutineImpl();
         var23.setLocalVariable(((ASTORE)var20.getInstruction()).getIndex());
         this.subroutines.put(var20, var23);
      }

      this.subroutines.put(var3[0], this.TOPLEVEL);
      var5.add(var3[0]);

      for (InstructionHandle var26 : var3) {
         Instruction var29 = var26.getInstruction();
         if (var29 instanceof JsrInstruction) {
            InstructionHandle var11 = ((JsrInstruction)var29).getTarget();
            ((Subroutines.SubroutineImpl)this.getSubroutine(var11)).addEnteringJsrInstruction(var26);
         }
      }

      HashSet var19 = new HashSet();
      HashMap var22 = new HashMap();
      ArrayList var25 = new ArrayList();

      for (InstructionHandle var30 : var5) {
         for (InstructionHandle var14 : var3) {
            var22.put(var14, Subroutines.ColourConstants.WHITE);
         }

         var22.put(var30, Subroutines.ColourConstants.GRAY);
         var25.clear();
         var25.add(var30);
         if (var30 == var3[0]) {
            for (CodeExceptionGen var45 : var4) {
               var22.put(var45.getHandlerPC(), Subroutines.ColourConstants.GRAY);
               var25.add(var45.getHandlerPC());
            }
         }

         while (!var25.isEmpty()) {
            InstructionHandle var34 = (InstructionHandle)var25.remove(0);
            InstructionHandle[] var38 = getSuccessors(var34);

            for (InstructionHandle var16 : var38) {
               if (var22.get(var16) == Subroutines.ColourConstants.WHITE) {
                  var22.put(var16, Subroutines.ColourConstants.GRAY);
                  var25.add(var16);
               }
            }

            var22.put(var34, Subroutines.ColourConstants.BLACK);
         }

         for (InstructionHandle var47 : var3) {
            if (var22.get(var47) == Subroutines.ColourConstants.BLACK) {
               ((Subroutines.SubroutineImpl)(var30 == var3[0] ? this.getTopLevel() : this.getSubroutine(var30))).addInstruction(var47);
               if (var19.contains(var47)) {
                  throw new StructuralCodeConstraintException(
                     "Instruction '" + var47 + "' is part of more than one subroutine (or of the top level and a subroutine)."
                  );
               }

               var19.add(var47);
            }
         }

         if (var30 != var3[0]) {
            ((Subroutines.SubroutineImpl)this.getSubroutine(var30)).setLeavingRET();
         }
      }

      if (var2) {
         for (CodeExceptionGen var40 : var4) {
            for (InstructionHandle var44 = var40.getStartPC(); var44 != var40.getEndPC().getNext(); var44 = var44.getNext()) {
               for (Subroutine var49 : this.subroutines.values()) {
                  if (var49 != this.subroutines.get(var3[0]) && var49.contains(var44)) {
                     throw new StructuralCodeConstraintException(
                        "Subroutine instruction '"
                           + var44
                           + "' is protected by an exception handler, '"
                           + var40
                           + "'. This is forbidden by the JustIce verifier due to its clear definition of subroutines."
                     );
                  }
               }
            }
         }
      }

      this.noRecursiveCalls(this.getTopLevel(), new HashSet<>());
   }

   public Subroutine getSubroutine(InstructionHandle var1) {
      Subroutine var2 = this.subroutines.get(var1);
      if (var2 == null) {
         throw new AssertionViolatedException("Subroutine requested for an InstructionHandle that is not a leader of a subroutine.");
      } else if (var2 == this.TOPLEVEL) {
         throw new AssertionViolatedException("TOPLEVEL special subroutine requested; use getTopLevel().");
      } else {
         return var2;
      }
   }

   public Subroutine getTopLevel() {
      return this.TOPLEVEL;
   }

   private void noRecursiveCalls(Subroutine var1, Set<Integer> var2) {
      Subroutine[] var3 = var1.subSubs();

      for (Subroutine var7 : var3) {
         int var8 = ((RET)var7.getLeavingRET().getInstruction()).getIndex();
         if (!var2.add(var8)) {
            Subroutines.SubroutineImpl var9 = (Subroutines.SubroutineImpl)var7;
            throw new StructuralCodeConstraintException(
               "Subroutine with local variable '"
                  + var9.localVariable
                  + "', JSRs '"
                  + var9.theJSRs
                  + "', RET '"
                  + var9.theRET
                  + "' is called by a subroutine which uses the same local variable index as itself; maybe even a recursive call? JustIce's clean definition of a subroutine forbids both."
            );
         }

         this.noRecursiveCalls(var7, var2);
         var2.remove(var8);
      }
   }

   public Subroutine subroutineOf(InstructionHandle var1) {
      for (Subroutine var3 : this.subroutines.values()) {
         if (var3.contains(var1)) {
            return var3;
         }
      }

      System.err.println("DEBUG: Please verify '" + var1.toString(true) + "' lies in dead code.");
      return null;
   }

   @Override
   public String toString() {
      return "---\n" + this.subroutines + "\n---\n";
   }

   private enum ColourConstants {
      WHITE,
      GRAY,
      BLACK;
   }

   private class SubroutineImpl implements Subroutine {
      private static final int UNSET = -1;
      private final Subroutines.SubroutineImpl[] EMPTY_ARRAY = new Subroutines.SubroutineImpl[0];
      private int localVariable = -1;
      private final Set<InstructionHandle> instructions = new HashSet<>();
      private final Set<InstructionHandle> theJSRs = new HashSet<>();
      private InstructionHandle theRET;

      public SubroutineImpl() {
      }

      private void _getRecursivelyAccessedLocalsIndicesHelper(Set<Integer> var1, Subroutine[] var2) {
         for (Subroutine var6 : var2) {
            int[] var7 = var6.getAccessedLocalsIndices();

            for (int var11 : var7) {
               var1.add(var11);
            }

            if (var6.subSubs().length != 0) {
               this._getRecursivelyAccessedLocalsIndicesHelper(var1, var6.subSubs());
            }
         }
      }

      public void addEnteringJsrInstruction(InstructionHandle var1) {
         if (var1 == null || !(var1.getInstruction() instanceof JsrInstruction)) {
            throw new AssertionViolatedException("Expecting JsrInstruction InstructionHandle.");
         }

         if (this.localVariable == -1) {
            throw new AssertionViolatedException("Set the localVariable first!");
         }

         if (this.localVariable != ((ASTORE)((JsrInstruction)var1.getInstruction()).getTarget().getInstruction()).getIndex()) {
            throw new AssertionViolatedException("Setting a wrong JsrInstruction.");
         }

         this.theJSRs.add(var1);
      }

      void addInstruction(InstructionHandle var1) {
         if (this.theRET != null) {
            throw new AssertionViolatedException("All instructions must have been added before invoking setLeavingRET().");
         }

         this.instructions.add(var1);
      }

      @Override
      public boolean contains(InstructionHandle var1) {
         return this.instructions.contains(var1);
      }

      @Override
      public int[] getAccessedLocalsIndices() {
         HashSet var1 = new HashSet();
         if (this.theRET == null && this != Subroutines.this.getTopLevel()) {
            throw new AssertionViolatedException("This subroutine object must be built up completely before calculating accessed locals.");
         }

         for (InstructionHandle var3 : this.instructions) {
            if (var3.getInstruction() instanceof LocalVariableInstruction || var3.getInstruction() instanceof RET) {
               int var4 = ((IndexedInstruction)var3.getInstruction()).getIndex();
               var1.add(var4);

               try {
                  if (var3.getInstruction() instanceof LocalVariableInstruction) {
                     int var5 = ((LocalVariableInstruction)var3.getInstruction()).getType(null).getSize();
                     if (var5 == 2) {
                        var1.add(var4 + 1);
                     }
                  }
               } catch (RuntimeException var6) {
                  throw new AssertionViolatedException("BCEL did not like NULL as a ConstantPoolGen object.", var6);
               }
            }
         }

         int[] var7 = new int[var1.size()];
         int var8 = -1;

         for (Integer var10 : var1) {
            var7[++var8] = var10;
         }

         return var7;
      }

      @Override
      public InstructionHandle[] getEnteringJsrInstructions() {
         if (this == Subroutines.this.getTopLevel()) {
            throw new AssertionViolatedException("getLeavingRET() called on top level pseudo-subroutine.");
         } else {
            return this.theJSRs.toArray(InstructionHandle.EMPTY_ARRAY);
         }
      }

      @Override
      public InstructionHandle[] getInstructions() {
         return this.instructions.toArray(InstructionHandle.EMPTY_ARRAY);
      }

      @Override
      public InstructionHandle getLeavingRET() {
         if (this == Subroutines.this.getTopLevel()) {
            throw new AssertionViolatedException("getLeavingRET() called on top level pseudo-subroutine.");
         } else {
            return this.theRET;
         }
      }

      @Override
      public int[] getRecursivelyAccessedLocalsIndices() {
         HashSet var1 = new HashSet();
         int[] var2 = this.getAccessedLocalsIndices();

         for (int var6 : var2) {
            var1.add(var6);
         }

         this._getRecursivelyAccessedLocalsIndicesHelper(var1, this.subSubs());
         int[] var7 = new int[var1.size()];
         int var8 = -1;

         for (Integer var10 : var1) {
            var7[++var8] = var10;
         }

         return var7;
      }

      void setLeavingRET() {
         if (this.localVariable == -1) {
            throw new AssertionViolatedException("setLeavingRET() called for top-level 'subroutine' or forgot to set local variable first.");
         }

         InstructionHandle var1 = null;

         for (InstructionHandle var3 : this.instructions) {
            if (var3.getInstruction() instanceof RET) {
               if (var1 != null) {
                  throw new StructuralCodeConstraintException("Subroutine with more then one RET detected: '" + var1 + "' and '" + var3 + "'.");
               }

               var1 = var3;
            }
         }

         if (var1 == null) {
            throw new StructuralCodeConstraintException("Subroutine without a RET detected.");
         }

         if (((RET)var1.getInstruction()).getIndex() != this.localVariable) {
            throw new StructuralCodeConstraintException(
               "Subroutine uses '" + var1 + "' which does not match the correct local variable '" + this.localVariable + "'."
            );
         }

         this.theRET = var1;
      }

      void setLocalVariable(int var1) {
         if (this.localVariable != -1) {
            throw new AssertionViolatedException("localVariable set twice.");
         }

         this.localVariable = var1;
      }

      @Override
      public Subroutine[] subSubs() {
         HashSet var1 = new HashSet();

         for (InstructionHandle var3 : this.instructions) {
            Instruction var4 = var3.getInstruction();
            if (var4 instanceof JsrInstruction) {
               InstructionHandle var5 = ((JsrInstruction)var4).getTarget();
               var1.add(Subroutines.this.getSubroutine(var5));
            }
         }

         return var1.toArray(this.EMPTY_ARRAY);
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Subroutine: Local variable is '").append(this.localVariable);
         var1.append("', JSRs are '").append(this.theJSRs);
         var1.append("', RET is '").append(this.theRET);
         var1.append("', Instructions: '").append(this.instructions).append("'.");
         var1.append(" Accessed local variable slots: '");
         int[] var2 = this.getAccessedLocalsIndices();

         for (int var6 : var2) {
            var1.append(var6);
            var1.append(" ");
         }

         var1.append("'.");
         var1.append(" Recursively (via subsub...routines) accessed local variable slots: '");
         var2 = this.getRecursivelyAccessedLocalsIndices();

         for (int var11 : var2) {
            var1.append(var11);
            var1.append(" ");
         }

         var1.append("'.");
         return var1.toString();
      }
   }
}
