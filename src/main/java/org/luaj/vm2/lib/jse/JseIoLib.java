package org.luaj.vm2.lib.jse;

import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.RandomAccessFile;
import org.luaj.vm2.LuaError;
import org.luaj.vm2.LuaString;
import org.luaj.vm2.lib.IoLib;

public class JseIoLib extends IoLib {
   @Override
   protected IoLib.File wrapStdin() throws IOException {
      return new JseIoLib.StdinFile();
   }

   @Override
   protected IoLib.File wrapStdout() throws IOException {
      return new JseIoLib.StdoutFile(1);
   }

   @Override
   protected IoLib.File wrapStderr() throws IOException {
      return new JseIoLib.StdoutFile(2);
   }

   @Override
   protected IoLib.File openFile(String var1, boolean var2, boolean var3, boolean var4, boolean var5) throws IOException {
      RandomAccessFile var6 = new RandomAccessFile(var1, var2 ? "r" : "rw");
      if (var3) {
         var6.seek(var6.length());
      } else if (!var2) {
         var6.setLength(0L);
      }

      return new JseIoLib.FileImpl(var6);
   }

   @Override
   protected IoLib.File openProgram(String var1, String var2) throws IOException {
      Process var3 = Runtime.getRuntime().exec(var1);
      return "w".equals(var2) ? new JseIoLib.FileImpl(var3.getOutputStream()) : new JseIoLib.FileImpl(var3.getInputStream());
   }

   @Override
   protected IoLib.File tmpFile() throws IOException {
      java.io.File var1 = java.io.File.createTempFile(".luaj", "bin");
      var1.deleteOnExit();
      return new JseIoLib.FileImpl(new RandomAccessFile(var1, "rw"));
   }

   private static void notimplemented() {
      throw new LuaError("not implemented");
   }

   final class FileImpl extends IoLib.File {
      private final RandomAccessFile file;
      private final InputStream is;
      private final OutputStream os;
      private boolean closed = false;
      private boolean nobuffer = false;

      private FileImpl(RandomAccessFile var2, InputStream var3, OutputStream var4) {
         this.file = var2;
         this.is = var3 != null ? (var3.markSupported() ? var3 : new BufferedInputStream(var3)) : null;
         this.os = var4;
      }

      private FileImpl(RandomAccessFile var2) {
         this(var2, null, null);
      }

      private FileImpl(InputStream var2) {
         this(null, var2, null);
      }

      private FileImpl(OutputStream var2) {
         this(null, null, var2);
      }

      @Override
      public String tojstring() {
         return "file (" + (this.closed ? "closed" : String.valueOf(this.hashCode())) + ")";
      }

      @Override
      public boolean isstdfile() {
         return this.file == null;
      }

      @Override
      public void close() throws IOException {
         this.closed = true;
         if (this.file != null) {
            this.file.close();
         }
      }

      @Override
      public void flush() throws IOException {
         if (this.os != null) {
            this.os.flush();
         }
      }

      @Override
      public void write(LuaString var1) throws IOException {
         if (this.os != null) {
            this.os.write(var1.m_bytes, var1.m_offset, var1.m_length);
         } else if (this.file != null) {
            this.file.write(var1.m_bytes, var1.m_offset, var1.m_length);
         } else {
            JseIoLib.notimplemented();
         }

         if (this.nobuffer) {
            this.flush();
         }
      }

      @Override
      public boolean isclosed() {
         return this.closed;
      }

      @Override
      public int seek(String var1, int var2) throws IOException {
         if (this.file != null) {
            if ("set".equals(var1)) {
               this.file.seek(var2);
            } else if ("end".equals(var1)) {
               this.file.seek(this.file.length() + var2);
            } else {
               this.file.seek(this.file.getFilePointer() + var2);
            }

            return (int)this.file.getFilePointer();
         } else {
            JseIoLib.notimplemented();
            return 0;
         }
      }

      @Override
      public void setvbuf(String var1, int var2) {
         this.nobuffer = "no".equals(var1);
      }

      @Override
      public int remaining() throws IOException {
         return this.file != null ? (int)(this.file.length() - this.file.getFilePointer()) : -1;
      }

      @Override
      public int peek() throws IOException {
         if (this.is != null) {
            this.is.mark(1);
            int var4 = this.is.read();
            this.is.reset();
            return var4;
         } else if (this.file != null) {
            long var1 = this.file.getFilePointer();
            int var3 = this.file.read();
            this.file.seek(var1);
            return var3;
         } else {
            JseIoLib.notimplemented();
            return 0;
         }
      }

      @Override
      public int read() throws IOException {
         if (this.is != null) {
            return this.is.read();
         }

         if (this.file != null) {
            return this.file.read();
         }

         JseIoLib.notimplemented();
         return 0;
      }

      @Override
      public int read(byte[] var1, int var2, int var3) throws IOException {
         if (this.file != null) {
            return this.file.read(var1, var2, var3);
         }

         if (this.is != null) {
            return this.is.read(var1, var2, var3);
         }

         JseIoLib.notimplemented();
         return var3;
      }
   }

   final class StdinFile extends IoLib.File {
      private StdinFile() {
      }

      @Override
      public String tojstring() {
         return "file (" + this.hashCode() + ")";
      }

      @Override
      public void write(LuaString var1) throws IOException {
      }

      @Override
      public void flush() throws IOException {
      }

      @Override
      public boolean isstdfile() {
         return true;
      }

      @Override
      public void close() throws IOException {
      }

      @Override
      public boolean isclosed() {
         return false;
      }

      @Override
      public int seek(String var1, int var2) throws IOException {
         return 0;
      }

      @Override
      public void setvbuf(String var1, int var2) {
      }

      @Override
      public int remaining() throws IOException {
         return -1;
      }

      @Override
      public int peek() throws IOException, EOFException {
         JseIoLib.this.globals.STDIN.mark(1);
         int var1 = JseIoLib.this.globals.STDIN.read();
         JseIoLib.this.globals.STDIN.reset();
         return var1;
      }

      @Override
      public int read() throws IOException, EOFException {
         return JseIoLib.this.globals.STDIN.read();
      }

      @Override
      public int read(byte[] var1, int var2, int var3) throws IOException {
         return JseIoLib.this.globals.STDIN.read(var1, var2, var3);
      }
   }

   final class StdoutFile extends IoLib.File {
      private final int file_type;

      private StdoutFile(int var2) {
         this.file_type = var2;
      }

      @Override
      public String tojstring() {
         return "file (" + this.hashCode() + ")";
      }

      private PrintStream getPrintStream() {
         return this.file_type == 2 ? JseIoLib.this.globals.STDERR : JseIoLib.this.globals.STDOUT;
      }

      @Override
      public void write(LuaString var1) throws IOException {
         this.getPrintStream().write(var1.m_bytes, var1.m_offset, var1.m_length);
      }

      @Override
      public void flush() throws IOException {
         this.getPrintStream().flush();
      }

      @Override
      public boolean isstdfile() {
         return true;
      }

      @Override
      public void close() throws IOException {
      }

      @Override
      public boolean isclosed() {
         return false;
      }

      @Override
      public int seek(String var1, int var2) throws IOException {
         return 0;
      }

      @Override
      public void setvbuf(String var1, int var2) {
      }

      @Override
      public int remaining() throws IOException {
         return 0;
      }

      @Override
      public int peek() throws IOException, EOFException {
         return 0;
      }

      @Override
      public int read() throws IOException, EOFException {
         return 0;
      }

      @Override
      public int read(byte[] var1, int var2, int var3) throws IOException {
         return 0;
      }
   }
}
