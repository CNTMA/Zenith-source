package org.apache.bcel.generic;

import java.util.Objects;
import org.apache.bcel.classfile.LineNumber;

public class LineNumberGen implements Cloneable, InstructionTargeter {
   static final LineNumberGen[] EMPTY_ARRAY = new LineNumberGen[0];
   private InstructionHandle ih;
   private int srcLine;

   public LineNumberGen(InstructionHandle var1, int var2) {
      this.setInstruction(var1);
      this.setSourceLine(var2);
   }

   @Override
   public Object clone() {
      try {
         return super.clone();
      } catch (CloneNotSupportedException var2) {
         throw new Error("Clone Not Supported");
      }
   }

   @Override
   public boolean containsTarget(InstructionHandle var1) {
      return this.ih == var1;
   }

   public InstructionHandle getInstruction() {
      return this.ih;
   }

   public LineNumber getLineNumber() {
      return new LineNumber(this.ih.getPosition(), this.srcLine);
   }

   public int getSourceLine() {
      return this.srcLine;
   }

   public void setInstruction(InstructionHandle var1) {
      Objects.requireNonNull(var1, "instructionHandle");
      BranchInstruction.notifyTarget(this.ih, var1, this);
      this.ih = var1;
   }

   public void setSourceLine(int var1) {
      this.srcLine = var1;
   }

   @Override
   public void updateTarget(InstructionHandle var1, InstructionHandle var2) {
      if (var1 != this.ih) {
         throw new ClassGenException("Not targeting " + var1 + ", but " + this.ih + "}");
      }

      this.setInstruction(var2);
   }
}
