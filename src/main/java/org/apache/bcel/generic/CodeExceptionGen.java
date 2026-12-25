package org.apache.bcel.generic;

import org.apache.bcel.classfile.CodeException;

public final class CodeExceptionGen implements Cloneable, InstructionTargeter {
   static final CodeExceptionGen[] EMPTY_ARRAY = new CodeExceptionGen[0];
   private InstructionHandle startPc;
   private InstructionHandle endPc;
   private InstructionHandle handlerPc;
   private ObjectType catchType;

   public CodeExceptionGen(InstructionHandle var1, InstructionHandle var2, InstructionHandle var3, ObjectType var4) {
      this.setStartPC(var1);
      this.setEndPC(var2);
      this.setHandlerPC(var3);
      this.catchType = var4;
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
      return this.startPc == var1 || this.endPc == var1 || this.handlerPc == var1;
   }

   public ObjectType getCatchType() {
      return this.catchType;
   }

   public CodeException getCodeException(ConstantPoolGen var1) {
      return new CodeException(
         this.startPc.getPosition(),
         this.endPc.getPosition() + this.endPc.getInstruction().getLength(),
         this.handlerPc.getPosition(),
         this.catchType == null ? 0 : var1.addClass(this.catchType)
      );
   }

   public InstructionHandle getEndPC() {
      return this.endPc;
   }

   public InstructionHandle getHandlerPC() {
      return this.handlerPc;
   }

   public InstructionHandle getStartPC() {
      return this.startPc;
   }

   public void setCatchType(ObjectType var1) {
      this.catchType = var1;
   }

   public void setEndPC(InstructionHandle var1) {
      BranchInstruction.notifyTarget(this.endPc, var1, this);
      this.endPc = var1;
   }

   public void setHandlerPC(InstructionHandle var1) {
      BranchInstruction.notifyTarget(this.handlerPc, var1, this);
      this.handlerPc = var1;
   }

   public void setStartPC(InstructionHandle var1) {
      BranchInstruction.notifyTarget(this.startPc, var1, this);
      this.startPc = var1;
   }

   @Override
   public String toString() {
      return "CodeExceptionGen(" + this.startPc + ", " + this.endPc + ", " + this.handlerPc + ")";
   }

   @Override
   public void updateTarget(InstructionHandle var1, InstructionHandle var2) {
      boolean var3 = false;
      if (this.startPc == var1) {
         var3 = true;
         this.setStartPC(var2);
      }

      if (this.endPc == var1) {
         var3 = true;
         this.setEndPC(var2);
      }

      if (this.handlerPc == var1) {
         var3 = true;
         this.setHandlerPC(var2);
      }

      if (!var3) {
         throw new ClassGenException("Not targeting " + var1 + ", but {" + this.startPc + ", " + this.endPc + ", " + this.handlerPc + "}");
      }
   }
}
