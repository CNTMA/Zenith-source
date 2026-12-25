package org.mozilla.javascript;

public class RhinoSecurityManager extends SecurityManager {
   protected Class<?> getCurrentScriptClass() {
      Class[] var1 = this.getClassContext();

      for (Class var5 : var1) {
         if (var5 != InterpretedFunction.class && NativeFunction.class.isAssignableFrom(var5)
            || PolicySecurityController.SecureCaller.class.isAssignableFrom(var5)) {
            return var5;
         }
      }

      return null;
   }
}
