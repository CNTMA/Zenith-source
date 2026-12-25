package de.maxhenkel.rnnoise4j;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class Denoiser implements AutoCloseable {
   public static final String WEIGHTS_PATH = "/rnnoise/weights_blob.bin";
   private static IOException loadError;
   private static byte[] weights;
   private long pointer;

   public Denoiser() throws IOException, UnknownPlatformException {
      synchronized (Denoiser.class) {
         if (loadError != null) {
            throw new IOException(loadError.getMessage());
         }

         NativeInitializer.load("librnnoise4j");
         if (weights == null) {
            try {
               InputStream var2 = Denoiser.class.getResourceAsStream("/rnnoise/weights_blob.bin");

               try {
                  if (var2 == null) {
                     throw new IOException("Could not find weights");
                  }

                  weights = readAllBytes(var2);
               } catch (Throwable var7) {
                  if (var2 != null) {
                     try {
                        var2.close();
                     } catch (Throwable var6) {
                        var7.addSuppressed(var6);
                     }
                  }

                  throw var7;
               }

               if (var2 != null) {
                  var2.close();
               }
            } catch (IOException var8) {
               loadError = var8;
               throw var8;
            }
         }

         this.pointer = createDenoiser0(weights);
      }
   }

   private static byte[] readAllBytes(InputStream var0) throws IOException {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      byte[] var2 = new byte[8192];

      int var3;
      while ((var3 = var0.read(var2)) != -1) {
         var1.write(var2, 0, var3);
      }

      return var1.toByteArray();
   }

   private static native long createDenoiser0(byte[] var0);

   private static native int getFrameSize0();

   public int getFrameSize() {
      synchronized (this) {
         return getFrameSize0();
      }
   }

   private native short[] denoise0(long var1, short[] var3);

   public short[] denoise(short[] var1) {
      synchronized (this) {
         return this.denoise0(this.pointer, var1);
      }
   }

   private native float denoiseInPlace0(long var1, short[] var3);

   public float denoiseInPlace(short[] var1) {
      synchronized (this) {
         return this.denoiseInPlace0(this.pointer, var1);
      }
   }

   private native float getSpeechProbability0(long var1, short[] var3);

   public float getSpeechProbability(short[] var1) {
      synchronized (this) {
         return this.getSpeechProbability0(this.pointer, var1);
      }
   }

   private native void destroyDenoiser0(long var1);

   @Override
   public void close() {
      synchronized (this) {
         this.destroyDenoiser0(this.pointer);
         this.pointer = 0L;
      }
   }

   public boolean isClosed() {
      synchronized (this) {
         return this.pointer == 0L;
      }
   }
}
