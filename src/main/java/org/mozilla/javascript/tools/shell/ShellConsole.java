package org.mozilla.javascript.tools.shell;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.charset.Charset;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.Scriptable;

public abstract class ShellConsole {
   private static final Class[] NO_ARG = new Class[0];
   private static final Class[] BOOLEAN_ARG = new Class[]{boolean.class};
   private static final Class[] STRING_ARG = new Class[]{String.class};
   private static final Class[] CHARSEQ_ARG = new Class[]{CharSequence.class};

   protected ShellConsole() {
   }

   public abstract InputStream getIn();

   public abstract String readLine() throws IOException;

   public abstract String readLine(String var1) throws IOException;

   public abstract void flush() throws IOException;

   public abstract void print(String var1) throws IOException;

   public abstract void println() throws IOException;

   public abstract void println(String var1) throws IOException;

   private static Object tryInvoke(Object var0, String var1, Class[] var2, Object... var3) {
      try {
         Method var4 = var0.getClass().getDeclaredMethod(var1, var2);
         if (var4 != null) {
            return var4.invoke(var0, var3);
         }
      } catch (NoSuchMethodException var5) {
      } catch (IllegalArgumentException var6) {
      } catch (IllegalAccessException var7) {
      } catch (InvocationTargetException var8) {
      }

      return null;
   }

   public static ShellConsole getConsole(InputStream var0, PrintStream var1, Charset var2) {
      return new ShellConsole.SimpleShellConsole(var0, var1, var2);
   }

   public static ShellConsole getConsole(Scriptable var0, Charset var1) {
      ClassLoader var2 = ShellConsole.class.getClassLoader();
      if (var2 == null) {
         var2 = ClassLoader.getSystemClassLoader();
      }

      if (var2 == null) {
         return null;
      }

      try {
         Class var3 = Kit.classOrNull(var2, "jline.console.ConsoleReader");
         if (var3 != null) {
            return getJLineShellConsoleV2(var2, var3, var0, var1);
         }

         var3 = Kit.classOrNull(var2, "jline.ConsoleReader");
         if (var3 != null) {
            return getJLineShellConsoleV1(var2, var3, var0, var1);
         }
      } catch (NoSuchMethodException var4) {
      } catch (IllegalAccessException var5) {
      } catch (InstantiationException var6) {
      } catch (InvocationTargetException var7) {
      }

      return null;
   }

   private static ShellConsole.JLineShellConsoleV1 getJLineShellConsoleV1(ClassLoader var0, Class<?> var1, Scriptable var2, Charset var3) throws NoSuchMethodException, InstantiationException, IllegalAccessException, InvocationTargetException {
      Constructor var4 = var1.getConstructor();
      Object var5 = var4.newInstance();
      tryInvoke(var5, "setBellEnabled", BOOLEAN_ARG, Boolean.FALSE);
      Class var6 = Kit.classOrNull(var0, "jline.Completor");
      Object var7 = Proxy.newProxyInstance(var0, new Class[]{var6}, new FlexibleCompletor(var6, var2));
      tryInvoke(var5, "addCompletor", new Class[]{var6}, var7);
      return new ShellConsole.JLineShellConsoleV1(var5, var3);
   }

   private static ShellConsole.JLineShellConsoleV2 getJLineShellConsoleV2(ClassLoader var0, Class<?> var1, Scriptable var2, Charset var3) throws NoSuchMethodException, InstantiationException, IllegalAccessException, InvocationTargetException {
      Constructor var4 = var1.getConstructor();
      Object var5 = var4.newInstance();
      tryInvoke(var5, "setBellEnabled", BOOLEAN_ARG, Boolean.FALSE);
      Class var6 = Kit.classOrNull(var0, "jline.console.completer.Completer");
      Object var7 = Proxy.newProxyInstance(var0, new Class[]{var6}, new FlexibleCompletor(var6, var2));
      tryInvoke(var5, "addCompleter", new Class[]{var6}, var7);
      return new ShellConsole.JLineShellConsoleV2(var5, var3);
   }

   private static class ConsoleInputStream extends InputStream {
      private static final byte[] EMPTY = new byte[0];
      private final ShellConsole console;
      private final Charset cs;
      private byte[] buffer = EMPTY;
      private int cursor = -1;
      private boolean atEOF = false;

      public ConsoleInputStream(ShellConsole var1, Charset var2) {
         this.console = var1;
         this.cs = var2;
      }

      @Override
      public synchronized int read(byte[] var1, int var2, int var3) throws IOException {
         if (var1 == null) {
            throw new NullPointerException();
         }

         if (var2 < 0 || var3 < 0 || var3 > var1.length - var2) {
            throw new IndexOutOfBoundsException();
         }

         if (var3 == 0) {
            return 0;
         }

         if (!this.ensureInput()) {
            return -1;
         }

         int var4 = Math.min(var3, this.buffer.length - this.cursor);

         for (int var5 = 0; var5 < var4; var5++) {
            var1[var2 + var5] = this.buffer[this.cursor + var5];
         }

         if (var4 < var3) {
            var1[var2 + var4++] = 10;
         }

         this.cursor += var4;
         return var4;
      }

      @Override
      public synchronized int read() throws IOException {
         if (!this.ensureInput()) {
            return -1;
         } else if (this.cursor == this.buffer.length) {
            this.cursor++;
            return 10;
         } else {
            return this.buffer[this.cursor++];
         }
      }

      private boolean ensureInput() throws IOException {
         if (this.atEOF) {
            return false;
         }

         if (this.cursor < 0 || this.cursor > this.buffer.length) {
            if (this.readNextLine() == -1) {
               this.atEOF = true;
               return false;
            }

            this.cursor = 0;
         }

         return true;
      }

      private int readNextLine() throws IOException {
         String var1 = this.console.readLine(null);
         if (var1 != null) {
            this.buffer = var1.getBytes(this.cs);
            return this.buffer.length;
         } else {
            this.buffer = EMPTY;
            return -1;
         }
      }
   }

   private static class JLineShellConsoleV1 extends ShellConsole {
      private final Object reader;
      private final InputStream in;

      JLineShellConsoleV1(Object var1, Charset var2) {
         this.reader = var1;
         this.in = new ShellConsole.ConsoleInputStream(this, var2);
      }

      @Override
      public InputStream getIn() {
         return this.in;
      }

      @Override
      public String readLine() throws IOException {
         return (String)ShellConsole.tryInvoke(this.reader, "readLine", ShellConsole.NO_ARG);
      }

      @Override
      public String readLine(String var1) throws IOException {
         return (String)ShellConsole.tryInvoke(this.reader, "readLine", ShellConsole.STRING_ARG, var1);
      }

      @Override
      public void flush() throws IOException {
         ShellConsole.tryInvoke(this.reader, "flushConsole", ShellConsole.NO_ARG);
      }

      @Override
      public void print(String var1) throws IOException {
         ShellConsole.tryInvoke(this.reader, "printString", ShellConsole.STRING_ARG, var1);
      }

      @Override
      public void println() throws IOException {
         ShellConsole.tryInvoke(this.reader, "printNewline", ShellConsole.NO_ARG);
      }

      @Override
      public void println(String var1) throws IOException {
         ShellConsole.tryInvoke(this.reader, "printString", ShellConsole.STRING_ARG, var1);
         ShellConsole.tryInvoke(this.reader, "printNewline", ShellConsole.NO_ARG);
      }
   }

   private static class JLineShellConsoleV2 extends ShellConsole {
      private final Object reader;
      private final InputStream in;

      JLineShellConsoleV2(Object var1, Charset var2) {
         this.reader = var1;
         this.in = new ShellConsole.ConsoleInputStream(this, var2);
      }

      @Override
      public InputStream getIn() {
         return this.in;
      }

      @Override
      public String readLine() throws IOException {
         return (String)ShellConsole.tryInvoke(this.reader, "readLine", ShellConsole.NO_ARG);
      }

      @Override
      public String readLine(String var1) throws IOException {
         return (String)ShellConsole.tryInvoke(this.reader, "readLine", ShellConsole.STRING_ARG, var1);
      }

      @Override
      public void flush() throws IOException {
         ShellConsole.tryInvoke(this.reader, "flush", ShellConsole.NO_ARG);
      }

      @Override
      public void print(String var1) throws IOException {
         ShellConsole.tryInvoke(this.reader, "print", ShellConsole.CHARSEQ_ARG, var1);
      }

      @Override
      public void println() throws IOException {
         ShellConsole.tryInvoke(this.reader, "println", ShellConsole.NO_ARG);
      }

      @Override
      public void println(String var1) throws IOException {
         ShellConsole.tryInvoke(this.reader, "println", ShellConsole.CHARSEQ_ARG, var1);
      }
   }

   private static class SimpleShellConsole extends ShellConsole {
      private final InputStream in;
      private final PrintWriter out;
      private final BufferedReader reader;

      SimpleShellConsole(InputStream var1, PrintStream var2, Charset var3) {
         this.in = var1;
         this.out = new PrintWriter(var2);
         this.reader = new BufferedReader(new InputStreamReader(var1, var3));
      }

      @Override
      public InputStream getIn() {
         return this.in;
      }

      @Override
      public String readLine() throws IOException {
         return this.reader.readLine();
      }

      @Override
      public String readLine(String var1) throws IOException {
         if (var1 != null) {
            this.out.write(var1);
            this.out.flush();
         }

         return this.reader.readLine();
      }

      @Override
      public void flush() throws IOException {
         this.out.flush();
      }

      @Override
      public void print(String var1) throws IOException {
         this.out.print(var1);
      }

      @Override
      public void println() throws IOException {
         this.out.println();
      }

      @Override
      public void println(String var1) throws IOException {
         this.out.println(var1);
      }
   }
}
