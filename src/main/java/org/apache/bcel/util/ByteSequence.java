package org.apache.bcel.util;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;

public final class ByteSequence extends DataInputStream {
   private final ByteSequence.ByteArrayStream byteStream = (ByteSequence.ByteArrayStream)this.in;

   public ByteSequence(byte[] var1) {
      super(new ByteSequence.ByteArrayStream(var1));
   }

   public int getIndex() {
      return this.byteStream.getPosition();
   }

   void unreadByte() {
      this.byteStream.unreadByte();
   }

   private static final class ByteArrayStream extends ByteArrayInputStream {
      ByteArrayStream(byte[] var1) {
         super(var1);
      }

      int getPosition() {
         return this.pos;
      }

      void unreadByte() {
         if (this.pos > 0) {
            this.pos--;
         }
      }
   }
}
