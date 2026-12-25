package org.mozilla.javascript.tools.shell;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.mozilla.javascript.Context;

class PipeThread extends Thread {
   private boolean fromProcess;
   private InputStream from;
   private OutputStream to;

   PipeThread(boolean var1, InputStream var2, OutputStream var3) {
      this.setDaemon(true);
      this.fromProcess = var1;
      this.from = var2;
      this.to = var3;
   }

   @Override
   public void run() {
      try {
         Global.pipe(this.fromProcess, this.from, this.to);
      } catch (IOException var2) {
         throw Context.throwAsScriptRuntimeEx(var2);
      }
   }
}
