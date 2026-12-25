package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.Constants;

public final class CodeException implements Cloneable, Constants, Node {
   static final CodeException[] EMPTY_CODE_EXCEPTION_ARRAY = new CodeException[0];
   private int startPc;
   private int endPc;
   private int handlerPc;
   private int catchType;

   public CodeException(CodeException var1) {
      this(var1.getStartPC(), var1.getEndPC(), var1.getHandlerPC(), var1.getCatchType());
   }

   CodeException(DataInput var1) throws IOException {
      this(var1.readUnsignedShort(), var1.readUnsignedShort(), var1.readUnsignedShort(), var1.readUnsignedShort());
   }

   public CodeException(int var1, int var2, int var3, int var4) {
      this.startPc = var1;
      this.endPc = var2;
      this.handlerPc = var3;
      this.catchType = var4;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitCodeException(this);
   }

   public CodeException copy() {
      try {
         return (CodeException)this.clone();
      } catch (CloneNotSupportedException var2) {
         return null;
      }
   }

   public void dump(DataOutputStream var1) throws IOException {
      var1.writeShort(this.startPc);
      var1.writeShort(this.endPc);
      var1.writeShort(this.handlerPc);
      var1.writeShort(this.catchType);
   }

   public int getCatchType() {
      return this.catchType;
   }

   public int getEndPC() {
      return this.endPc;
   }

   public int getHandlerPC() {
      return this.handlerPc;
   }

   public int getStartPC() {
      return this.startPc;
   }

   public void setCatchType(int var1) {
      this.catchType = var1;
   }

   public void setEndPC(int var1) {
      this.endPc = var1;
   }

   public void setHandlerPC(int var1) {
      this.handlerPc = var1;
   }

   public void setStartPC(int var1) {
      this.startPc = var1;
   }

   @Override
   public String toString() {
      return "CodeException(startPc = "
         + this.startPc
         + ", endPc = "
         + this.endPc
         + ", handlerPc = "
         + this.handlerPc
         + ", catchType = "
         + this.catchType
         + ")";
   }

   public String toString(ConstantPool var1) {
      return this.toString(var1, true);
   }

   public String toString(ConstantPool var1, boolean var2) {
      String var3;
      if (this.catchType == 0) {
         var3 = "<Any exception>(0)";
      } else {
         var3 = Utility.compactClassName(var1.getConstantString(this.catchType, (byte)7), false) + (var2 ? "(" + this.catchType + ")" : "");
      }

      return this.startPc + "\t" + this.endPc + "\t" + this.handlerPc + "\t" + var3;
   }
}
