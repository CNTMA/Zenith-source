package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.stream.Stream;

public class MethodParameters extends Attribute implements Iterable<MethodParameter> {
   private static final MethodParameter[] EMPTY_METHOD_PARAMETER_ARRAY = new MethodParameter[0];
   private MethodParameter[] parameters = EMPTY_METHOD_PARAMETER_ARRAY;

   MethodParameters(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      super((byte)21, var1, var2, var4);
      int var5 = var3.readUnsignedByte();
      this.parameters = new MethodParameter[var5];

      for (int var6 = 0; var6 < var5; var6++) {
         this.parameters[var6] = new MethodParameter(var3);
      }
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitMethodParameters(this);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      MethodParameters var2 = (MethodParameters)this.clone();
      var2.parameters = new MethodParameter[this.parameters.length];
      Arrays.setAll(var2.parameters, var1x -> this.parameters[var1x].copy());
      var2.setConstantPool(var1);
      return var2;
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeByte(this.parameters.length);

      for (MethodParameter var5 : this.parameters) {
         var5.dump(var1);
      }
   }

   public MethodParameter[] getParameters() {
      return this.parameters;
   }

   @Override
   public Iterator<MethodParameter> iterator() {
      return Stream.of(this.parameters).iterator();
   }

   public void setParameters(MethodParameter[] var1) {
      this.parameters = var1;
   }
}
