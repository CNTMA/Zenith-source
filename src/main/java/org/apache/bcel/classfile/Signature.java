package org.apache.bcel.classfile;

import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public final class Signature extends Attribute {
   private int signatureIndex;

   private static boolean identStart(int var0) {
      return var0 == 84 || var0 == 76;
   }

   public static boolean isActualParameterList(String var0) {
      return var0.startsWith("L") && var0.endsWith(">;");
   }

   public static boolean isFormalParameterList(String var0) {
      return var0.startsWith("<") && var0.indexOf(58) > 0;
   }

   private static void matchGJIdent(Signature.MyByteArrayInputStream var0, StringBuilder var1) {
      matchIdent(var0, var1);
      int var2 = var0.read();
      if (var2 != 60 && var2 != 40) {
         var0.unread();
      } else {
         var1.append((char)var2);
         matchGJIdent(var0, var1);

         while ((var2 = var0.read()) != 62 && var2 != 41) {
            if (var2 == -1) {
               throw new IllegalArgumentException("Illegal signature: " + var0.getData() + " reaching EOF");
            }

            var1.append(", ");
            var0.unread();
            matchGJIdent(var0, var1);
         }

         var1.append((char)var2);
      }

      var2 = var0.read();
      if (identStart(var2)) {
         var0.unread();
         matchGJIdent(var0, var1);
      } else if (var2 == 41) {
         var0.unread();
      } else if (var2 != 59) {
         throw new IllegalArgumentException("Illegal signature: " + var0.getData() + " read " + (char)var2);
      }
   }

   private static void matchIdent(Signature.MyByteArrayInputStream var0, StringBuilder var1) {
      int var2;
      if ((var2 = var0.read()) == -1) {
         throw new IllegalArgumentException("Illegal signature: " + var0.getData() + " no ident, reaching EOF");
      }

      if (!identStart(var2)) {
         StringBuilder var10 = new StringBuilder();
         int var4 = 1;

         while (Character.isJavaIdentifierPart((char)var2)) {
            var10.append((char)var2);
            var4++;
            var2 = var0.read();
         }

         if (var2 == 58) {
            int var5 = "Ljava/lang/Object".length();
            long var6 = var0.skip(var5);
            if (var6 != var5) {
               throw new IllegalStateException(String.format("Unexpected skip: expected=%,d, actual=%,d", var5, var6));
            }

            var1.append(var10);
            var2 = var0.read();
            var0.unread();
         } else {
            for (int var11 = 0; var11 < var4; var11++) {
               var0.unread();
            }
         }
      } else {
         StringBuilder var3 = new StringBuilder();
         var2 = var0.read();

         do {
            var3.append((char)var2);
            var2 = var0.read();
         } while (var2 != -1 && (Character.isJavaIdentifierPart((char)var2) || var2 == 47));

         var1.append(Utility.pathToPackage(var3.toString()));
         if (var2 != -1) {
            var0.unread();
         }
      }
   }

   public static String translate(String var0) {
      StringBuilder var1 = new StringBuilder();
      matchGJIdent(new Signature.MyByteArrayInputStream(var0), var1);
      return var1.toString();
   }

   Signature(int var1, int var2, DataInput var3, ConstantPool var4) throws IOException {
      this(var1, var2, var3.readUnsignedShort(), var4);
   }

   public Signature(int var1, int var2, int var3, ConstantPool var4) {
      super((byte)10, var1, var2, var4);
      this.signatureIndex = var3;
   }

   public Signature(Signature var1) {
      this(var1.getNameIndex(), var1.getLength(), var1.getSignatureIndex(), var1.getConstantPool());
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitSignature(this);
   }

   @Override
   public Attribute copy(ConstantPool var1) {
      return (Attribute)this.clone();
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      super.dump(var1);
      var1.writeShort(this.signatureIndex);
   }

   public String getSignature() {
      return super.getConstantPool().getConstantUtf8(this.signatureIndex).getBytes();
   }

   public int getSignatureIndex() {
      return this.signatureIndex;
   }

   public void setSignatureIndex(int var1) {
      this.signatureIndex = var1;
   }

   @Override
   public String toString() {
      String var1 = this.getSignature();
      return "Signature: " + var1;
   }

   private static final class MyByteArrayInputStream extends ByteArrayInputStream {
      MyByteArrayInputStream(String var1) {
         super(var1.getBytes(StandardCharsets.UTF_8));
      }

      String getData() {
         return new String(this.buf, StandardCharsets.UTF_8);
      }

      void unread() {
         if (this.pos > 0) {
            this.pos--;
         }
      }
   }
}
