package org.mozilla.javascript.tools.shell;

import java.io.InputStream;
import java.nio.charset.Charset;
import org.mozilla.javascript.Scriptable;

@Deprecated
public class ShellLine {
   @Deprecated
   public static InputStream getStream(Scriptable var0) {
      ShellConsole var1 = ShellConsole.getConsole(var0, Charset.defaultCharset());
      return var1 != null ? var1.getIn() : null;
   }
}
