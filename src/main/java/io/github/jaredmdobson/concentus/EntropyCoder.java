package io.github.jaredmdobson.concentus;

class EntropyCoder {
   private final int EC_WINDOW_SIZE = 32;
   private final int EC_UINT_BITS = 8;
   static final int BITRES = 3;
   private final int EC_SYM_BITS = 8;
   private final int EC_CODE_BITS = 32;
   private final long EC_SYM_MAX = 255L;
   private final int EC_CODE_SHIFT = 23;
   private final long EC_CODE_TOP = 2147483648L;
   private final long EC_CODE_BOT = 8388608L;
   private final int EC_CODE_EXTRA = 7;
   private byte[] buf;
   private int buf_ptr;
   int storage;
   int end_offs;
   long end_window;
   int nend_bits;
   int nbits_total;
   int offs;
   long rng;
   long val;
   long ext;
   int rem;
   int error;
   private static final int[] correction = new int[]{35733, 38967, 42495, 46340, 50535, 55109, 60097, 65535};

   EntropyCoder() {
      this.Reset();
   }

   void Reset() {
      this.buf = null;
      this.buf_ptr = 0;
      this.storage = 0;
      this.end_offs = 0;
      this.end_window = 0L;
      this.nend_bits = 0;
      this.offs = 0;
      this.rng = 0L;
      this.val = 0L;
      this.ext = 0L;
      this.rem = 0;
      this.error = 0;
   }

   void Assign(EntropyCoder var1) {
      this.buf = var1.buf;
      this.buf_ptr = var1.buf_ptr;
      this.storage = var1.storage;
      this.end_offs = var1.end_offs;
      this.end_window = var1.end_window;
      this.nend_bits = var1.nend_bits;
      this.nbits_total = var1.nbits_total;
      this.offs = var1.offs;
      this.rng = var1.rng;
      this.val = var1.val;
      this.ext = var1.ext;
      this.rem = var1.rem;
      this.error = var1.error;
   }

   byte[] get_buffer() {
      byte[] var1 = new byte[this.storage];
      System.arraycopy(this.buf, this.buf_ptr, var1, 0, this.storage);
      return var1;
   }

   void write_buffer(byte[] var1, int var2, int var3, int var4) {
      System.arraycopy(var1, var2, this.buf, this.buf_ptr + var3, var4);
   }

   int read_byte() {
      return this.offs < this.storage ? Inlines.SignedByteToUnsignedInt(this.buf[this.buf_ptr + this.offs++]) : 0;
   }

   int read_byte_from_end() {
      return this.end_offs < this.storage ? Inlines.SignedByteToUnsignedInt(this.buf[this.buf_ptr + (this.storage - ++this.end_offs)]) : 0;
   }

   int write_byte(long var1) {
      if (this.offs + this.end_offs >= this.storage) {
         return -1;
      }

      this.buf[this.buf_ptr + this.offs++] = (byte)(var1 & 255L);
      return 0;
   }

   int write_byte_at_end(long var1) {
      if (this.offs + this.end_offs >= this.storage) {
         return -1;
      }

      this.buf[this.buf_ptr + (this.storage - ++this.end_offs)] = (byte)(var1 & 255L);
      return 0;
   }

   void dec_normalize() {
      while (this.rng <= 8388608L) {
         this.nbits_total += 8;
         this.rng = Inlines.CapToUInt32(this.rng << 8);
         int var1 = this.rem;
         this.rem = this.read_byte();
         var1 = (var1 << 8 | this.rem) >> 1;
         this.val = Inlines.CapToUInt32((this.val << 8) + (255L & ~var1) & 2147483647L);
      }
   }

   void dec_init(byte[] var1, int var2, int var3) {
      this.buf = var1;
      this.buf_ptr = var2;
      this.storage = var3;
      this.end_offs = 0;
      this.end_window = 0L;
      this.nend_bits = 0;
      this.nbits_total = 9;
      this.offs = 0;
      this.rng = 128L;
      this.rem = this.read_byte();
      this.val = Inlines.CapToUInt32(this.rng - 1L - (this.rem >> 1));
      this.error = 0;
      this.dec_normalize();
   }

   long decode(long var1) {
      var1 = Inlines.CapToUInt32(var1);
      this.ext = Inlines.CapToUInt32(this.rng / var1);
      long var3 = Inlines.CapToUInt32(this.val / this.ext);
      return Inlines.CapToUInt32(var1 - Inlines.EC_MINI(Inlines.CapToUInt32(var3 + 1L), var1));
   }

   long decode_bin(int var1) {
      this.ext = this.rng >> var1;
      long var2 = Inlines.CapToUInt32(this.val / this.ext);
      return Inlines.CapToUInt32(Inlines.CapToUInt32(1L << var1) - Inlines.EC_MINI(Inlines.CapToUInt32(var2 + 1L), 1L << var1));
   }

   void dec_update(long var1, long var3, long var5) {
      var1 = Inlines.CapToUInt32(var1);
      var3 = Inlines.CapToUInt32(var3);
      var5 = Inlines.CapToUInt32(var5);
      long var7 = Inlines.CapToUInt32(this.ext * (var5 - var3));
      this.val -= var7;
      this.rng = var1 > 0L ? Inlines.CapToUInt32(this.ext * (var3 - var1)) : this.rng - var7;
      this.dec_normalize();
   }

   int dec_bit_logp(long var1) {
      long var3 = this.rng;
      long var5 = this.val;
      long var7 = var3 >> (int)var1;
      int var9 = var5 < var7 ? 1 : 0;
      if (var9 == 0) {
         this.val = Inlines.CapToUInt32(var5 - var7);
      }

      this.rng = var9 != 0 ? var7 : var3 - var7;
      this.dec_normalize();
      return var9;
   }

   int dec_icdf(short[] var1, int var2) {
      long var5 = this.rng;
      long var7 = this.val;
      long var9 = var5 >> var2;
      int var11 = -1;

      long var3;
      do {
         var3 = var5;
         var5 = Inlines.CapToUInt32(var9 * var1[++var11]);
      } while (var7 < var5);

      this.val = Inlines.CapToUInt32(var7 - var5);
      this.rng = Inlines.CapToUInt32(var3 - var5);
      this.dec_normalize();
      return var11;
   }

   int dec_icdf(short[] var1, int var2, int var3) {
      long var6 = this.rng;
      long var8 = this.val;
      long var10 = var6 >> var3;
      int var12 = var2 - 1;

      long var4;
      do {
         var4 = var6;
         var6 = Inlines.CapToUInt32(var10 * var1[++var12]);
      } while (var8 < var6);

      this.val = Inlines.CapToUInt32(var8 - var6);
      this.rng = Inlines.CapToUInt32(var4 - var6);
      this.dec_normalize();
      return var12 - var2;
   }

   long dec_uint(long var1) {
      var1 = Inlines.CapToUInt32(var1);
      Inlines.OpusAssert(var1 > 1L);
      int var7 = Inlines.EC_ILOG(--var1);
      if (var7 > 8) {
         var7 -= 8;
         long var3 = Inlines.CapToUInt32((var1 >> var7) + 1L);
         long var13 = Inlines.CapToUInt32(this.decode(var3));
         this.dec_update(var13, var13 + 1L, var3);
         long var8 = Inlines.CapToUInt32(var13 << var7 | this.dec_bits(var7));
         if (var8 <= var1) {
            return var8;
         }

         this.error = 1;
         return var1;
      } else {
         long var5 = Inlines.CapToUInt32(this.decode(++var1));
         this.dec_update(var5, var5 + 1L, var1);
         return var5;
      }
   }

   int dec_bits(int var1) {
      long var2 = this.end_window;
      int var4 = this.nend_bits;
      if (var4 < var1) {
         do {
            var2 = Inlines.CapToUInt32(var2 | this.read_byte_from_end() << var4);
            var4 += 8;
         } while (var4 <= 24);
      }

      int var5 = (int)(-1L & var2 & (1 << var1) - 1);
      var2 >>= var1;
      var4 -= var1;
      this.end_window = Inlines.CapToUInt32(var2);
      this.nend_bits = var4;
      this.nbits_total += var1;
      return var5;
   }

   void enc_carry_out(int var1) {
      if (var1 != 255L) {
         int var2 = var1 >> 8;
         if (this.rem >= 0) {
            this.error = this.error | this.write_byte(Inlines.CapToUInt32(this.rem + var2));
         }

         if (this.ext > 0L) {
            long var3 = 255L + var2 & 255L;

            do {
               this.error = this.error | this.write_byte(var3);
            } while (--this.ext > 0L);
         }

         this.rem = (int)(var1 & 255L);
      } else {
         this.ext++;
      }
   }

   void enc_normalize() {
      while (this.rng <= 8388608L) {
         this.enc_carry_out((int)(this.val >> 23));
         this.val = Inlines.CapToUInt32(this.val << 8 & 2147483647L);
         this.rng = Inlines.CapToUInt32(this.rng << 8);
         this.nbits_total += 8;
      }
   }

   void enc_init(byte[] var1, int var2, int var3) {
      this.buf = var1;
      this.buf_ptr = var2;
      this.end_offs = 0;
      this.end_window = 0L;
      this.nend_bits = 0;
      this.nbits_total = 33;
      this.offs = 0;
      this.rng = Inlines.CapToUInt32(2147483648L);
      this.rem = -1;
      this.val = 0L;
      this.ext = 0L;
      this.storage = var3;
      this.error = 0;
   }

   void encode(long var1, long var3, long var5) {
      var1 = Inlines.CapToUInt32(var1);
      var3 = Inlines.CapToUInt32(var3);
      var5 = Inlines.CapToUInt32(var5);
      long var7 = Inlines.CapToUInt32(this.rng / var5);
      if (var1 > 0L) {
         this.val = this.val + Inlines.CapToUInt32(this.rng - var7 * (var5 - var1));
         this.rng = Inlines.CapToUInt32(var7 * (var3 - var1));
      } else {
         this.rng = Inlines.CapToUInt32(this.rng - var7 * (var5 - var3));
      }

      this.enc_normalize();
   }

   void encode_bin(long var1, long var3, int var5) {
      var1 = Inlines.CapToUInt32(var1);
      var3 = Inlines.CapToUInt32(var3);
      long var6 = Inlines.CapToUInt32(this.rng >> var5);
      if (var1 > 0L) {
         this.val = Inlines.CapToUInt32(this.val + Inlines.CapToUInt32(this.rng - var6 * ((1 << var5) - var1)));
         this.rng = Inlines.CapToUInt32(var6 * (var3 - var1));
      } else {
         this.rng = Inlines.CapToUInt32(this.rng - var6 * ((1 << var5) - var3));
      }

      this.enc_normalize();
   }

   void enc_bit_logp(int var1, int var2) {
      long var3 = this.rng;
      long var5 = this.val;
      long var7 = var3 >> var2;
      var3 -= var7;
      if (var1 != 0) {
         this.val = Inlines.CapToUInt32(var5 + var3);
      }

      this.rng = var1 != 0 ? var7 : var3;
      this.enc_normalize();
   }

   void enc_icdf(int var1, short[] var2, int var3) {
      long var4 = Inlines.CapToUInt32(this.rng >> var3);
      if (var1 > 0) {
         this.val = this.val + Inlines.CapToUInt32(this.rng - Inlines.CapToUInt32(var4 * var2[var1 - 1]));
         this.rng = var4 * Inlines.CapToUInt32(var2[var1 - 1] - var2[var1]);
      } else {
         this.rng = Inlines.CapToUInt32(this.rng - var4 * var2[var1]);
      }

      this.enc_normalize();
   }

   void enc_icdf(int var1, short[] var2, int var3, int var4) {
      long var5 = Inlines.CapToUInt32(this.rng >> var4);
      if (var1 > 0) {
         this.val = this.val + Inlines.CapToUInt32(this.rng - Inlines.CapToUInt32(var5 * var2[var3 + var1 - 1]));
         this.rng = Inlines.CapToUInt32(var5 * Inlines.CapToUInt32(var2[var3 + var1 - 1] - var2[var3 + var1]));
      } else {
         this.rng = Inlines.CapToUInt32(this.rng - var5 * var2[var3 + var1]);
      }

      this.enc_normalize();
   }

   void enc_uint(long var1, long var3) {
      var1 = Inlines.CapToUInt32(var1);
      var3 = Inlines.CapToUInt32(var3);
      Inlines.OpusAssert(var3 > 1L);
      int var9 = Inlines.EC_ILOG(--var3);
      if (var9 > 8) {
         var9 -= 8;
         long var5 = Inlines.CapToUInt32((var3 >> var9) + 1L);
         long var7 = Inlines.CapToUInt32(var1 >> var9);
         this.encode(var7, var7 + 1L, var5);
         this.enc_bits(var1 & Inlines.CapToUInt32((1 << var9) - 1), var9);
      } else {
         this.encode(var1, var1 + 1L, var3 + 1L);
      }
   }

   void enc_bits(long var1, int var3) {
      var1 = Inlines.CapToUInt32(var1);
      long var4 = this.end_window;
      int var6 = this.nend_bits;
      Inlines.OpusAssert(var3 > 0);
      if (var6 + var3 > 32) {
         do {
            this.error = this.error | this.write_byte_at_end(var4 & 255L);
            var4 >>= 8;
            var6 -= 8;
         } while (var6 >= 8);
      }

      var4 |= Inlines.CapToUInt32(var1 << var6);
      var6 += var3;
      this.end_window = var4;
      this.nend_bits = var6;
      this.nbits_total += var3;
   }

   void enc_patch_initial_bits(long var1, int var3) {
      Inlines.OpusAssert(var3 <= 8);
      int var4 = 8 - var3;
      long var5 = (1 << var3) - 1 << var4;
      if (this.offs > 0) {
         this.buf[this.buf_ptr] = (byte)(this.buf[this.buf_ptr] & ~var5 | Inlines.CapToUInt32(var1 << var4));
      } else if (this.rem >= 0) {
         this.rem = (int)Inlines.CapToUInt32(Inlines.CapToUInt32(this.rem & ~var5 | var1) << var4);
      } else if (this.rng <= 2147483648L >> var3) {
         this.val = Inlines.CapToUInt32(this.val & ~(var5 << 23) | Inlines.CapToUInt32(Inlines.CapToUInt32(var1) << 23 + var4));
      } else {
         this.error = -1;
      }
   }

   void enc_shrink(int var1) {
      Inlines.OpusAssert(this.offs + this.end_offs <= var1);
      Arrays.MemMove(this.buf, this.buf_ptr + var1 - this.end_offs, this.buf_ptr + this.storage - this.end_offs, this.end_offs);
      this.storage = var1;
   }

   int range_bytes() {
      return this.offs;
   }

   int get_error() {
      return this.error;
   }

   int tell() {
      return this.nbits_total - Inlines.EC_ILOG(this.rng);
   }

   int tell_frac() {
      int var1 = this.nbits_total << 3;
      int var3 = Inlines.EC_ILOG(this.rng);
      int var2 = (int)(this.rng >> var3 - 16);
      long var4 = Inlines.CapToUInt32((var2 >> 12) - 8);
      var4 = Inlines.CapToUInt32(var4 + (var2 > correction[(int)var4] ? 1 : 0));
      var3 = (int)((var3 << 3) + var4);
      return var1 - var3;
   }

   void enc_done() {
      int var8 = 32 - Inlines.EC_ILOG(this.rng);
      long var4 = Inlines.CapToUInt32(2147483647L >>> var8);
      long var6 = Inlines.CapToUInt32(Inlines.CapToUInt32(this.val + var4) & ~var4);
      if ((var6 | var4) >= this.val + this.rng) {
         var8++;
         var4 >>= 1;
         var6 = Inlines.CapToUInt32(Inlines.CapToUInt32(this.val + var4) & ~var4);
      }

      while (var8 > 0) {
         this.enc_carry_out((int)(var6 >> 23));
         var6 = Inlines.CapToUInt32(var6 << 8 & 2147483647L);
         var8 -= 8;
      }

      if (this.rem >= 0 || this.ext > 0L) {
         this.enc_carry_out(0);
      }

      long var1 = this.end_window;

      int var3;
      for (var3 = this.nend_bits; var3 >= 8; var3 -= 8) {
         this.error = this.error | this.write_byte_at_end(var1 & 255L);
         var1 >>= 8;
      }

      if (this.error == 0) {
         Arrays.MemSetWithOffset(this.buf, (byte)0, this.buf_ptr + this.offs, this.storage - this.offs - this.end_offs);
         if (var3 > 0) {
            if (this.end_offs >= this.storage) {
               this.error = -1;
            } else {
               var8 = -var8;
               if (this.offs + this.end_offs >= this.storage && var8 < var3) {
                  var1 = Inlines.CapToUInt32(var1 & (1 << var8) - 1);
                  this.error = -1;
               }

               int var9 = this.buf_ptr + this.storage - this.end_offs - 1;
               this.buf[var9] = (byte)(this.buf[var9] | (byte)(var1 & 255L));
            }
         }
      }
   }
}
