package org.luaj.vm2.lib.jse;

import org.luaj.vm2.lib.StringLib;

public class JseStringLib extends StringLib {
   @Override
   protected String format(String var1, double var2) {
      String var4;
      try {
         var4 = String.format(var1, var2);
      } catch (Throwable var6) {
         var4 = super.format(var1, var2);
      }

      return var4;
   }
}
