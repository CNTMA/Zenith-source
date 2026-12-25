package org.luaj.vm2.parser.lua52;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;

public class SimpleCharStream extends AbstractCharStream {
   private Reader m_aIS;

   public SimpleCharStream(Reader var1, int var2, int var3, int var4) {
      super(var2, var3, var4);
      this.m_aIS = var1;
   }

   public SimpleCharStream(Reader var1, int var2, int var3) {
      this(var1, var2, var3, 4096);
   }

   public SimpleCharStream(Reader var1) {
      this(var1, 1, 1, 4096);
   }

   public void reInit(Reader var1, int var2, int var3, int var4) {
      this.m_aIS = var1;
      super.reInit(var2, var3, var4);
   }

   public void reInit(Reader var1, int var2, int var3) {
      this.reInit(var1, var2, var3, 4096);
   }

   public void reInit(Reader var1) {
      this.reInit(var1, 1, 1, 4096);
   }

   public SimpleCharStream(InputStream var1, Charset var2, int var3, int var4, int var5) {
      this(new InputStreamReader(var1, var2), var3, var4, var5);
   }

   public SimpleCharStream(InputStream var1, Charset var2, int var3, int var4) {
      this(var1, var2, var3, var4, 4096);
   }

   public SimpleCharStream(InputStream var1, Charset var2) {
      this(var1, var2, 1, 1, 4096);
   }

   public void reInit(InputStream var1, Charset var2) {
      this.reInit(var1, var2, 1, 1, 4096);
   }

   public void reInit(InputStream var1, Charset var2, int var3, int var4) {
      this.reInit(var1, var2, var3, var4, 4096);
   }

   public void reInit(InputStream var1, Charset var2, int var3, int var4, int var5) {
      this.reInit(new InputStreamReader(var1, var2), var3, var4, var5);
   }

   @Override
   protected int streamRead(char[] var1, int var2, int var3) throws IOException {
      return this.m_aIS.read(var1, var2, var3);
   }

   @Override
   protected void streamClose() throws IOException {
      if (this.m_aIS != null) {
         this.m_aIS.close();
      }
   }
}
