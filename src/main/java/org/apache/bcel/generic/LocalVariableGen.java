package org.apache.bcel.generic;

import org.apache.bcel.classfile.LocalVariable;

public class LocalVariableGen implements Cloneable, InstructionTargeter, NamedAndTyped {
   private int index;
   private String name;
   private Type type;
   private InstructionHandle start;
   private InstructionHandle end;
   private int origIndex;
   private boolean liveToEnd;

   public LocalVariableGen(int var1, String var2, Type var3, InstructionHandle var4, InstructionHandle var5) {
      if (var1 >= 0 && var1 <= 65535) {
         this.name = var2;
         this.type = var3;
         this.index = var1;
         this.setStart(var4);
         this.setEnd(var5);
         this.origIndex = var1;
         this.liveToEnd = var5 == null;
      } else {
         throw new ClassGenException("Invalid index: " + var1);
      }
   }

   public LocalVariableGen(int var1, String var2, Type var3, InstructionHandle var4, InstructionHandle var5, int var6) {
      this(var1, var2, var3, var4, var5);
      this.origIndex = var6;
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
      return this.start == var1 || this.end == var1;
   }

   void dispose() {
      this.setStart(null);
      this.setEnd(null);
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof LocalVariableGen)) {
         return false;
      }

      LocalVariableGen var2 = (LocalVariableGen)var1;
      return var2.index == this.index && var2.start == this.start && var2.end == this.end;
   }

   public InstructionHandle getEnd() {
      return this.end;
   }

   public int getIndex() {
      return this.index;
   }

   public boolean getLiveToEnd() {
      return this.liveToEnd;
   }

   public LocalVariable getLocalVariable(ConstantPoolGen var1) {
      int var2 = 0;
      int var3 = 0;
      if (this.start != null && this.end != null) {
         var2 = this.start.getPosition();
         var3 = this.end.getPosition() - var2;
         if (this.end.getNext() == null && this.liveToEnd) {
            var3 += this.end.getInstruction().getLength();
         }
      }

      int var4 = var1.addUtf8(this.name);
      int var5 = var1.addUtf8(this.type.getSignature());
      return new LocalVariable(var2, var3, var4, var5, this.index, var1.getConstantPool(), this.origIndex);
   }

   @Override
   public String getName() {
      return this.name;
   }

   public int getOrigIndex() {
      return this.origIndex;
   }

   public InstructionHandle getStart() {
      return this.start;
   }

   @Override
   public Type getType() {
      return this.type;
   }

   @Override
   public int hashCode() {
      return this.name.hashCode() ^ this.type.hashCode();
   }

   public void setEnd(InstructionHandle var1) {
      BranchInstruction.notifyTarget(this.end, var1, this);
      this.end = var1;
   }

   public void setIndex(int var1) {
      this.index = var1;
   }

   public void setLiveToEnd(boolean var1) {
      this.liveToEnd = var1;
   }

   @Override
   public void setName(String var1) {
      this.name = var1;
   }

   public void setStart(InstructionHandle var1) {
      BranchInstruction.notifyTarget(this.start, var1, this);
      this.start = var1;
   }

   @Override
   public void setType(Type var1) {
      this.type = var1;
   }

   @Override
   public String toString() {
      return "LocalVariableGen(" + this.name + ", " + this.type + ", " + this.start + ", " + this.end + ")";
   }

   @Override
   public void updateTarget(InstructionHandle var1, InstructionHandle var2) {
      boolean var3 = false;
      if (this.start == var1) {
         var3 = true;
         this.setStart(var2);
      }

      if (this.end == var1) {
         var3 = true;
         this.setEnd(var2);
      }

      if (!var3) {
         throw new ClassGenException("Not targeting " + var1 + ", but {" + this.start + ", " + this.end + "}");
      }
   }
}
