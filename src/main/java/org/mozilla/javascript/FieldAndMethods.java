package org.mozilla.javascript;

import java.lang.reflect.Field;

class FieldAndMethods extends NativeJavaMethod {
   private static final long serialVersionUID = -9222428244284796755L;
   Field field;
   Object javaObject;

   FieldAndMethods(Scriptable var1, MemberBox[] var2, Field var3) {
      super(var2);
      this.field = var3;
      this.setParentScope(var1);
      this.setPrototype(ScriptableObject.getFunctionPrototype(var1));
   }

   @Override
   public Object getDefaultValue(Class<?> var1) {
      if (var1 == ScriptRuntime.FunctionClass) {
         return this;
      }

      Object var2;
      Class var3;
      try {
         var2 = this.field.get(this.javaObject);
         var3 = this.field.getType();
      } catch (IllegalAccessException var5) {
         throw Context.reportRuntimeErrorById("msg.java.internal.private", this.field.getName());
      }

      Context var4 = Context.getContext();
      var2 = var4.getWrapFactory().wrap(var4, this, var2, var3);
      if (var2 instanceof Scriptable) {
         var2 = ((Scriptable)var2).getDefaultValue(var1);
      }

      return var2;
   }
}
