package org.mozilla.javascript.tools.shell;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;

class FlexibleCompletor implements InvocationHandler {
   private Method completeMethod;
   private Scriptable global;

   FlexibleCompletor(Class<?> var1, Scriptable var2) throws NoSuchMethodException {
      this.global = var2;
      this.completeMethod = var1.getMethod("complete", String.class, int.class, List.class);
   }

   @Override
   public Object invoke(Object var1, Method var2, Object[] var3) {
      if (var2.equals(this.completeMethod)) {
         int var4 = this.complete((String)var3[0], (Integer)var3[1], (List<String>)var3[2]);
         return var4;
      } else {
         throw new NoSuchMethodError(var2.toString());
      }
   }

   public int complete(String var1, int var2, List<String> var3) {
      int var4;
      for (var4 = var2 - 1; var4 >= 0; var4--) {
         char var5 = var1.charAt(var4);
         if (!Character.isJavaIdentifierPart(var5) && var5 != '.') {
            break;
         }
      }

      String var12 = var1.substring(var4 + 1, var2);
      String[] var6 = var12.split("\\.", -1);
      Scriptable var7 = this.global;

      for (int var8 = 0; var8 < var6.length - 1; var8++) {
         Object var9 = var7.get(var6[var8], this.global);
         if (!(var9 instanceof Scriptable)) {
            return var1.length();
         }

         var7 = (Scriptable)var9;
      }

      Object[] var13 = var7 instanceof ScriptableObject ? ((ScriptableObject)var7).getAllIds() : var7.getIds();
      String var14 = var6[var6.length - 1];

      for (int var10 = 0; var10 < var13.length; var10++) {
         if (var13[var10] instanceof String) {
            String var11 = (String)var13[var10];
            if (var11.startsWith(var14)) {
               if (var7.get(var11, var7) instanceof Function) {
                  var11 = var11 + "(";
               }

               var3.add(var11);
            }
         }
      }

      return var1.length() - var14.length();
   }
}
