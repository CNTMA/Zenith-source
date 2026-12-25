package org.luaj.vm2.lib.jse;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.BaseLib;

public class JseBaseLib extends BaseLib {
   @Override
   public LuaValue call(LuaValue var1, LuaValue var2) {
      super.call(var1, var2);
      var2.checkglobals().STDIN = System.in;
      return var2;
   }

   @Override
   public InputStream findResource(String var1) {
      File var2 = new File(var1);
      if (!var2.exists()) {
         return super.findResource(var1);
      }

      try {
         return new BufferedInputStream(new FileInputStream(var2));
      } catch (IOException var4) {
         return null;
      }
   }
}
