package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;

public final class StackMapEntry implements Cloneable, Node {
   private static final StackMapType[] EMPTY_STACK_MAP_TYPE_ARRAY = new StackMapType[0];
   private int frameType;
   private int byteCodeOffset;
   private StackMapType[] typesOfLocals;
   private StackMapType[] typesOfStackItems;
   private ConstantPool constantPool;

   StackMapEntry(DataInput var1, ConstantPool var2) throws IOException {
      this(var1.readByte() & 255, -1, null, null, var2);
      if (this.frameType >= 0 && this.frameType <= 63) {
         this.byteCodeOffset = this.frameType - 0;
      } else if (this.frameType >= 64 && this.frameType <= 127) {
         this.byteCodeOffset = this.frameType - 64;
         this.typesOfStackItems = new StackMapType[1];
         this.typesOfStackItems[0] = new StackMapType(var1, var2);
      } else if (this.frameType == 247) {
         this.byteCodeOffset = var1.readShort();
         this.typesOfStackItems = new StackMapType[1];
         this.typesOfStackItems[0] = new StackMapType(var1, var2);
      } else if (this.frameType >= 248 && this.frameType <= 250) {
         this.byteCodeOffset = var1.readShort();
      } else if (this.frameType == 251) {
         this.byteCodeOffset = var1.readShort();
      } else if (this.frameType >= 252 && this.frameType <= 254) {
         this.byteCodeOffset = var1.readShort();
         int var6 = this.frameType - 251;
         this.typesOfLocals = new StackMapType[var6];

         for (int var8 = 0; var8 < var6; var8++) {
            this.typesOfLocals[var8] = new StackMapType(var1, var2);
         }
      } else {
         if (this.frameType != 255) {
            throw new ClassFormatException("Invalid frame type found while parsing stack map table: " + this.frameType);
         }

         this.byteCodeOffset = var1.readShort();
         short var3 = var1.readShort();
         this.typesOfLocals = new StackMapType[var3];

         for (int var4 = 0; var4 < var3; var4++) {
            this.typesOfLocals[var4] = new StackMapType(var1, var2);
         }

         short var7 = var1.readShort();
         this.typesOfStackItems = new StackMapType[var7];

         for (int var5 = 0; var5 < var7; var5++) {
            this.typesOfStackItems[var5] = new StackMapType(var1, var2);
         }
      }
   }

   @java.lang.Deprecated
   public StackMapEntry(int var1, int var2, StackMapType[] var3, int var4, StackMapType[] var5, ConstantPool var6) {
      this.byteCodeOffset = var1;
      this.typesOfLocals = var3 != null ? var3 : EMPTY_STACK_MAP_TYPE_ARRAY;
      this.typesOfStackItems = var5 != null ? var5 : EMPTY_STACK_MAP_TYPE_ARRAY;
      this.constantPool = var6;
      if (var2 < 0) {
         throw new IllegalArgumentException("numberOfLocals < 0");
      }

      if (var4 < 0) {
         throw new IllegalArgumentException("numberOfStackItems < 0");
      }
   }

   public StackMapEntry(int var1, int var2, StackMapType[] var3, StackMapType[] var4, ConstantPool var5) {
      this.frameType = var1;
      this.byteCodeOffset = var2;
      this.typesOfLocals = var3 != null ? var3 : EMPTY_STACK_MAP_TYPE_ARRAY;
      this.typesOfStackItems = var4 != null ? var4 : EMPTY_STACK_MAP_TYPE_ARRAY;
      this.constantPool = var5;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitStackMapEntry(this);
   }

   public StackMapEntry copy() {
      StackMapEntry var1;
      try {
         var1 = (StackMapEntry)this.clone();
      } catch (CloneNotSupportedException var3) {
         throw new Error("Clone Not Supported");
      }

      var1.typesOfLocals = new StackMapType[this.typesOfLocals.length];
      Arrays.setAll(var1.typesOfLocals, var1x -> this.typesOfLocals[var1x].copy());
      var1.typesOfStackItems = new StackMapType[this.typesOfStackItems.length];
      Arrays.setAll(var1.typesOfStackItems, var1x -> this.typesOfStackItems[var1x].copy());
      return var1;
   }

   public void dump(DataOutputStream var1) throws IOException {
      var1.write(this.frameType);
      if (this.frameType >= 64 && this.frameType <= 127) {
         this.typesOfStackItems[0].dump(var1);
      } else if (this.frameType == 247) {
         var1.writeShort(this.byteCodeOffset);
         this.typesOfStackItems[0].dump(var1);
      } else if (this.frameType >= 248 && this.frameType <= 250) {
         var1.writeShort(this.byteCodeOffset);
      } else if (this.frameType == 251) {
         var1.writeShort(this.byteCodeOffset);
      } else if (this.frameType >= 252 && this.frameType <= 254) {
         var1.writeShort(this.byteCodeOffset);

         for (StackMapType var13 : this.typesOfLocals) {
            var13.dump(var1);
         }
      } else if (this.frameType == 255) {
         var1.writeShort(this.byteCodeOffset);
         var1.writeShort(this.typesOfLocals.length);

         for (StackMapType var5 : this.typesOfLocals) {
            var5.dump(var1);
         }

         var1.writeShort(this.typesOfStackItems.length);

         for (StackMapType var12 : this.typesOfStackItems) {
            var12.dump(var1);
         }
      } else if (this.frameType < 0 || this.frameType > 63) {
         throw new ClassFormatException("Invalid Stack map table tag: " + this.frameType);
      }
   }

   public int getByteCodeOffset() {
      return this.byteCodeOffset;
   }

   public ConstantPool getConstantPool() {
      return this.constantPool;
   }

   public int getFrameType() {
      return this.frameType;
   }

   int getMapEntrySize() {
      if (this.frameType >= 0 && this.frameType <= 63) {
         return 1;
      }

      if (this.frameType >= 64 && this.frameType <= 127) {
         return 1 + (this.typesOfStackItems[0].hasIndex() ? 3 : 1);
      }

      if (this.frameType == 247) {
         return 3 + (this.typesOfStackItems[0].hasIndex() ? 3 : 1);
      }

      if ((this.frameType < 248 || this.frameType > 250) && this.frameType != 251) {
         if (this.frameType >= 252 && this.frameType <= 254) {
            byte var6 = 3;

            for (StackMapType var14 : this.typesOfLocals) {
               var6 += var14.hasIndex() ? 3 : 1;
            }

            return var6;
         } else {
            if (this.frameType != 255) {
               throw new IllegalStateException("Invalid StackMap frameType: " + this.frameType);
            }

            byte var1 = 7;

            for (StackMapType var5 : this.typesOfLocals) {
               var1 += var5.hasIndex() ? 3 : 1;
            }

            for (StackMapType var13 : this.typesOfStackItems) {
               var1 += var13.hasIndex() ? 3 : 1;
            }

            return var1;
         }
      } else {
         return 3;
      }
   }

   public int getNumberOfLocals() {
      return this.typesOfLocals.length;
   }

   public int getNumberOfStackItems() {
      return this.typesOfStackItems.length;
   }

   public StackMapType[] getTypesOfLocals() {
      return this.typesOfLocals;
   }

   public StackMapType[] getTypesOfStackItems() {
      return this.typesOfStackItems;
   }

   private boolean invalidFrameType(int var1) {
      return var1 != 247 && (var1 < 248 || var1 > 250) && var1 != 251 && (var1 < 252 || var1 > 254) && var1 != 255;
   }

   public void setByteCodeOffset(int var1) {
      if (var1 >= 0 && var1 <= 32767) {
         if (this.frameType >= 0 && this.frameType <= 63) {
            if (var1 > 63) {
               this.frameType = 251;
            } else {
               this.frameType = var1;
            }
         } else if (this.frameType >= 64 && this.frameType <= 127) {
            if (var1 > 63) {
               this.frameType = 247;
            } else {
               this.frameType = 64 + var1;
            }
         } else if (this.invalidFrameType(this.frameType)) {
            throw new IllegalStateException("Invalid StackMap frameType: " + this.frameType);
         }

         this.byteCodeOffset = var1;
      } else {
         throw new IllegalArgumentException("Invalid StackMap offset: " + var1);
      }
   }

   public void setConstantPool(ConstantPool var1) {
      this.constantPool = var1;
   }

   public void setFrameType(int var1) {
      if (var1 >= 0 && var1 <= 63) {
         this.byteCodeOffset = var1 - 0;
      } else if (var1 >= 64 && var1 <= 127) {
         this.byteCodeOffset = var1 - 64;
      } else if (this.invalidFrameType(var1)) {
         throw new IllegalArgumentException("Invalid StackMap frameType");
      }

      this.frameType = var1;
   }

   @java.lang.Deprecated
   public void setNumberOfLocals(int var1) {
   }

   @java.lang.Deprecated
   public void setNumberOfStackItems(int var1) {
   }

   public void setTypesOfLocals(StackMapType[] var1) {
      this.typesOfLocals = var1 != null ? var1 : EMPTY_STACK_MAP_TYPE_ARRAY;
   }

   public void setTypesOfStackItems(StackMapType[] var1) {
      this.typesOfStackItems = var1 != null ? var1 : EMPTY_STACK_MAP_TYPE_ARRAY;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder(64);
      var1.append("(");
      if (this.frameType >= 0 && this.frameType <= 63) {
         var1.append("SAME");
      } else if (this.frameType >= 64 && this.frameType <= 127) {
         var1.append("SAME_LOCALS_1_STACK");
      } else if (this.frameType == 247) {
         var1.append("SAME_LOCALS_1_STACK_EXTENDED");
      } else if (this.frameType >= 248 && this.frameType <= 250) {
         var1.append("CHOP ").append(String.valueOf(251 - this.frameType));
      } else if (this.frameType == 251) {
         var1.append("SAME_EXTENDED");
      } else if (this.frameType >= 252 && this.frameType <= 254) {
         var1.append("APPEND ").append(String.valueOf(this.frameType - 251));
      } else if (this.frameType == 255) {
         var1.append("FULL");
      } else {
         var1.append("UNKNOWN (").append(this.frameType).append(")");
      }

      var1.append(", offset delta=").append(this.byteCodeOffset);
      if (this.typesOfLocals.length > 0) {
         var1.append(", locals={");

         for (int var2 = 0; var2 < this.typesOfLocals.length; var2++) {
            var1.append(this.typesOfLocals[var2]);
            if (var2 < this.typesOfLocals.length - 1) {
               var1.append(", ");
            }
         }

         var1.append("}");
      }

      if (this.typesOfStackItems.length > 0) {
         var1.append(", stack items={");

         for (int var3 = 0; var3 < this.typesOfStackItems.length; var3++) {
            var1.append(this.typesOfStackItems[var3]);
            if (var3 < this.typesOfStackItems.length - 1) {
               var1.append(", ");
            }
         }

         var1.append("}");
      }

      var1.append(")");
      return var1.toString();
   }

   public void updateByteCodeOffset(int var1) {
      this.setByteCodeOffset(this.byteCodeOffset + var1);
   }
}
