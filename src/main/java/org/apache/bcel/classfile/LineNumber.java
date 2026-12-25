package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public final class LineNumber implements Cloneable, Node {
   private short startPc;
   private short lineNumber;

   LineNumber(DataInput var1) throws IOException {
      this(var1.readUnsignedShort(), var1.readUnsignedShort());
   }

   public LineNumber(int var1, int var2) {
      this.startPc = (short)var1;
      this.lineNumber = (short)var2;
   }

   public LineNumber(LineNumber var1) {
      this(var1.getStartPC(), var1.getLineNumber());
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitLineNumber(this);
   }

   public LineNumber copy() {
      try {
         return (LineNumber)this.clone();
      } catch (CloneNotSupportedException var2) {
         return null;
      }
   }

   public void dump(DataOutputStream var1) throws IOException {
      var1.writeShort(this.startPc);
      var1.writeShort(this.lineNumber);
   }

   public int getLineNumber() {
      return this.lineNumber & 65535;
   }

   public int getStartPC() {
      return this.startPc & 65535;
   }

   public void setLineNumber(int var1) {
      this.lineNumber = (short)var1;
   }

   public void setStartPC(int var1) {
      this.startPc = (short)var1;
   }

   @Override
   public String toString() {
      return "LineNumber(" + this.getStartPC() + ", " + this.getLineNumber() + ")";
   }
}
