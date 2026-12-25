package org.mozilla.javascript.xmlimpl;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.IdScriptableObject;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Undefined;

class Namespace extends IdScriptableObject {
   static final long serialVersionUID = -5765755238131301744L;
   private static final Object NAMESPACE_TAG = "Namespace";
   private Namespace prototype;
   private XmlNode.Namespace ns;
   private static final int Id_prefix = 1;
   private static final int Id_uri = 2;
   private static final int MAX_INSTANCE_ID = 2;
   private static final int Id_constructor = 1;
   private static final int Id_toString = 2;
   private static final int Id_toSource = 3;
   private static final int MAX_PROTOTYPE_ID = 3;

   private Namespace() {
   }

   static Namespace create(Scriptable var0, Namespace var1, XmlNode.Namespace var2) {
      Namespace var3 = new Namespace();
      var3.setParentScope(var0);
      var3.prototype = var1;
      var3.setPrototype(var1);
      var3.ns = var2;
      return var3;
   }

   final XmlNode.Namespace getDelegate() {
      return this.ns;
   }

   public void exportAsJSClass(boolean var1) {
      this.exportAsJSClass(3, this.getParentScope(), var1);
   }

   public String uri() {
      return this.ns.getUri();
   }

   public String prefix() {
      return this.ns.getPrefix();
   }

   @Override
   public String toString() {
      return this.uri();
   }

   public String toLocaleString() {
      return this.toString();
   }

   private boolean equals(Namespace var1) {
      return this.uri().equals(var1.uri());
   }

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof Namespace) ? false : this.equals((Namespace)var1);
   }

   @Override
   public int hashCode() {
      return this.uri().hashCode();
   }

   @Override
   protected Object equivalentValues(Object var1) {
      if (!(var1 instanceof Namespace)) {
         return Scriptable.NOT_FOUND;
      }

      boolean var2 = this.equals((Namespace)var1);
      return var2 ? Boolean.TRUE : Boolean.FALSE;
   }

   @Override
   public String getClassName() {
      return "Namespace";
   }

   @Override
   public Object getDefaultValue(Class<?> var1) {
      return this.uri();
   }

   @Override
   protected int getMaxInstanceId() {
      return super.getMaxInstanceId() + 2;
   }

   @Override
   protected int findInstanceIdInfo(String var1) {
      byte var2 = 0;
      String var3 = null;
      int var4 = var1.length();
      if (var4 == 3) {
         var3 = "uri";
         var2 = 2;
      } else if (var4 == 6) {
         var3 = "prefix";
         var2 = 1;
      }

      if (var3 != null && var3 != var1 && !var3.equals(var1)) {
         var2 = 0;
      }

      if (var2 == 0) {
         return super.findInstanceIdInfo(var1);
      }

      switch (var2) {
         case 1:
         case 2:
            byte var5 = 5;
            return instanceIdInfo(var5, super.getMaxInstanceId() + var2);
         default:
            throw new IllegalStateException();
      }
   }

   @Override
   protected String getInstanceIdName(int var1) {
      switch (var1 - super.getMaxInstanceId()) {
         case 1:
            return "prefix";
         case 2:
            return "uri";
         default:
            return super.getInstanceIdName(var1);
      }
   }

   @Override
   protected Object getInstanceIdValue(int var1) {
      switch (var1 - super.getMaxInstanceId()) {
         case 1:
            if (this.ns.getPrefix() == null) {
               return Undefined.instance;
            }

            return this.ns.getPrefix();
         case 2:
            return this.ns.getUri();
         default:
            return super.getInstanceIdValue(var1);
      }
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2 = 0;
      String var3 = null;
      int var5 = var1.length();
      if (var5 == 8) {
         char var4 = var1.charAt(3);
         if (var4 == 'o') {
            var3 = "toSource";
            var2 = 3;
         } else if (var4 == 't') {
            var3 = "toString";
            var2 = 2;
         }
      } else if (var5 == 11) {
         var3 = "constructor";
         var2 = 1;
      }

      if (var3 != null && var3 != var1 && !var3.equals(var1)) {
         var2 = 0;
      }

      return var2;
   }

   @Override
   protected void initPrototypeId(int var1) {
      String var2;
      byte var3;
      switch (var1) {
         case 1:
            var3 = 2;
            var2 = "constructor";
            break;
         case 2:
            var3 = 0;
            var2 = "toString";
            break;
         case 3:
            var3 = 0;
            var2 = "toSource";
            break;
         default:
            throw new IllegalArgumentException(String.valueOf(var1));
      }

      this.initPrototypeMethod(NAMESPACE_TAG, var1, var2, var3);
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(NAMESPACE_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      switch (var6) {
         case 1:
            return this.jsConstructor(var2, var4 == null, var5);
         case 2:
            return this.realThis(var4, var1).toString();
         case 3:
            return this.realThis(var4, var1).js_toSource();
         default:
            throw new IllegalArgumentException(String.valueOf(var6));
      }
   }

   private Namespace realThis(Scriptable var1, IdFunctionObject var2) {
      return ensureType(var1, Namespace.class, var2);
   }

   Namespace newNamespace(String var1) {
      Namespace var2 = this.prototype == null ? this : this.prototype;
      return create(this.getParentScope(), var2, XmlNode.Namespace.create(var1));
   }

   Namespace newNamespace(String var1, String var2) {
      if (var1 == null) {
         return this.newNamespace(var2);
      }

      Namespace var3 = this.prototype == null ? this : this.prototype;
      return create(this.getParentScope(), var3, XmlNode.Namespace.create(var1, var2));
   }

   Namespace constructNamespace(Object var1) {
      String var2;
      String var3;
      if (var1 instanceof Namespace) {
         Namespace var4 = (Namespace)var1;
         var2 = var4.prefix();
         var3 = var4.uri();
      } else if (var1 instanceof QName) {
         QName var5 = (QName)var1;
         var3 = var5.uri();
         if (var3 != null) {
            var2 = var5.prefix();
         } else {
            var3 = var5.toString();
            var2 = null;
         }
      } else {
         var3 = ScriptRuntime.toString(var1);
         var2 = var3.length() == 0 ? "" : null;
      }

      return this.newNamespace(var2, var3);
   }

   Namespace castToNamespace(Object var1) {
      return var1 instanceof Namespace ? (Namespace)var1 : this.constructNamespace(var1);
   }

   private Namespace constructNamespace(Object var1, Object var2) {
      String var4;
      if (var2 instanceof QName) {
         QName var5 = (QName)var2;
         var4 = var5.uri();
         if (var4 == null) {
            var4 = var5.toString();
         }
      } else {
         var4 = ScriptRuntime.toString(var2);
      }

      String var3;
      if (var4.length() == 0) {
         if (var1 == Undefined.instance) {
            var3 = "";
         } else {
            var3 = ScriptRuntime.toString(var1);
            if (var3.length() != 0) {
               throw ScriptRuntime.typeError("Illegal prefix '" + var3 + "' for 'no namespace'.");
            }
         }
      } else if (var1 == Undefined.instance) {
         var3 = "";
      } else if (!XMLName.accept(var1)) {
         var3 = "";
      } else {
         var3 = ScriptRuntime.toString(var1);
      }

      return this.newNamespace(var3, var4);
   }

   private Namespace constructNamespace() {
      return this.newNamespace("", "");
   }

   private Object jsConstructor(Context var1, boolean var2, Object[] var3) {
      if (!var2 && var3.length == 1) {
         return this.castToNamespace(var3[0]);
      } else if (var3.length == 0) {
         return this.constructNamespace();
      } else {
         return var3.length == 1 ? this.constructNamespace(var3[0]) : this.constructNamespace(var3[0], var3[1]);
      }
   }

   private String js_toSource() {
      StringBuilder var1 = new StringBuilder();
      var1.append('(');
      toSourceImpl(this.ns.getPrefix(), this.ns.getUri(), var1);
      var1.append(')');
      return var1.toString();
   }

   static void toSourceImpl(String var0, String var1, StringBuilder var2) {
      var2.append("new Namespace(");
      if (var1.length() == 0) {
         if (!"".equals(var0)) {
            throw new IllegalArgumentException(var0);
         }
      } else {
         var2.append('\'');
         if (var0 != null) {
            var2.append(ScriptRuntime.escapeString(var0, '\''));
            var2.append("', '");
         }

         var2.append(ScriptRuntime.escapeString(var1, '\''));
         var2.append('\'');
      }

      var2.append(')');
   }
}
