package org.mozilla.javascript.tools.shell;

import java.io.IOException;
import java.nio.charset.Charset;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.NativeConsole;
import org.mozilla.javascript.ScriptStackElement;
import org.mozilla.javascript.Scriptable;

class ShellConsolePrinter implements NativeConsole.ConsolePrinter {
   private static final long serialVersionUID = 5869832740127501857L;

   @Override
   public void print(Context var1, Scriptable var2, NativeConsole.Level var3, Object[] var4, ScriptStackElement[] var5) {
      if (var4.length != 0) {
         String var6 = NativeConsole.format(var1, var2, var4);
         ShellConsole var7 = Main.getGlobal().getConsole(Charset.defaultCharset());

         try {
            var7.println(var3 + " " + var6);
            if (var5 != null) {
               for (ScriptStackElement var11 : var5) {
                  var7.println(var11.toString());
               }
            }
         } catch (IOException var12) {
            throw Context.reportRuntimeError(var12.getMessage());
         }
      }
   }
}
