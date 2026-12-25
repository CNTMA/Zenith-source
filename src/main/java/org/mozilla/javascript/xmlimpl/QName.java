package org.mozilla.javascript.xmlimpl;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.IdScriptableObject;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Undefined;

final class QName extends IdScriptableObject {
   static final long serialVersionUID = 416745167693026750L;
   private static final Object QNAME_TAG = "QName";
   private XMLLibImpl lib;
   private QName prototype;
   private XmlNode.QName delegate;
   private static final int Id_localName = 1;
   private static final int Id_uri = 2;
   private static final int MAX_INSTANCE_ID = 2;
   private static final int Id_constructor = 1;
   private static final int Id_toString = 2;
   private static final int Id_toSource = 3;
   private static final int MAX_PROTOTYPE_ID = 3;

   private QName() {
   }

   static QName create(XMLLibImpl var0, Scriptable var1, QName var2, XmlNode.QName var3) {
      QName var4 = new QName();
      var4.lib = var0;
      var4.setParentScope(var1);
      var4.prototype = var2;
      var4.setPrototype(var2);
      var4.delegate = var3;
      return var4;
   }

   void exportAsJSClass(boolean var1) {
      this.exportAsJSClass(3, this.getParentScope(), var1);
   }

   @Override
   public String toString() {
      if (this.delegate.getNamespace() == null) {
         return "*::" + this.localName();
      } else {
         return this.delegate.getNamespace().isGlobal() ? this.localName() : this.uri() + "::" + this.localName();
      }
   }

   public String localName() {
      return this.delegate.getLocalName() == null ? "*" : this.delegate.getLocalName();
   }

   String prefix() {
      return this.delegate.getNamespace() == null ? null : this.delegate.getNamespace().getPrefix();
   }

   String uri() {
      return this.delegate.getNamespace() == null ? null : this.delegate.getNamespace().getUri();
   }

   @Deprecated
   final XmlNode.QName toNodeQname() {
      return this.delegate;
   }

   final XmlNode.QName getDelegate() {
      return this.delegate;
   }

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof QName) ? false : this.equals((QName)var1);
   }

   @Override
   public int hashCode() {
      return this.delegate.hashCode();
   }

   @Override
   protected Object equivalentValues(Object var1) {
      if (!(var1 instanceof QName)) {
         return Scriptable.NOT_FOUND;
      }

      boolean var2 = this.equals((QName)var1);
      return var2 ? Boolean.TRUE : Boolean.FALSE;
   }

   private boolean equals(QName var1) {
      return this.delegate.equals(var1.delegate);
   }

   @Override
   public String getClassName() {
      return "QName";
   }

   @Override
   public Object getDefaultValue(Class<?> var1) {
      return this.toString();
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
      } else if (var4 == 9) {
         var3 = "localName";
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
            return "localName";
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
            return this.localName();
         case 2:
            return this.uri();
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

      this.initPrototypeMethod(QNAME_TAG, var1, var2, var3);
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(QNAME_TAG)) {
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

   private QName realThis(Scriptable var1, IdFunctionObject var2) {
      return ensureType(var1, QName.class, var2);
   }

   QName newQName(XMLLibImpl var1, String var2, String var3, String var4) {
      QName var5 = this.prototype;
      if (var5 == null) {
         var5 = this;
      }

      XmlNode.Namespace var6 = null;
      if (var4 != null) {
         var6 = XmlNode.Namespace.create(var4, var2);
      } else if (var2 != null) {
         var6 = XmlNode.Namespace.create(var2);
      }

      if (var3 != null && var3.equals("*")) {
         var3 = null;
      }

      return create(var1, this.getParentScope(), var5, XmlNode.QName.create(var6, var3));
   }

   QName constructQName(XMLLibImpl var1, Context var2, Object var3, Object var4) {
      Object var5 = null;
      if (var4 instanceof QName) {
         if (var3 == Undefined.instance) {
            return (QName)var4;
         }

         var5 = ((QName)var4).localName();
      }

      if (var4 == Undefined.instance) {
         var5 = "";
      } else {
         var5 = ScriptRuntime.toString(var4);
      }

      if (var3 == Undefined.instance) {
         if ("*".equals(var5)) {
            var3 = null;
         } else {
            var3 = var1.getDefaultNamespace(var2);
         }
      }

      Namespace var6 = null;
      if (var3 != null) {
         if (var3 instanceof Namespace) {
            var6 = (Namespace)var3;
         } else {
            var6 = var1.newNamespace(ScriptRuntime.toString(var3));
         }
      }

      String var7 = (String)var5;
      String var8;
      String var9;
      if (var3 == null) {
         var8 = null;
         var9 = null;
      } else {
         var8 = var6.uri();
         var9 = var6.prefix();
      }

      return this.newQName(var1, var8, var7, var9);
   }

   QName constructQName(XMLLibImpl var1, Context var2, Object var3) {
      return this.constructQName(var1, var2, Undefined.instance, var3);
   }

   QName castToQName(XMLLibImpl var1, Context var2, Object var3) {
      return var3 instanceof QName ? (QName)var3 : this.constructQName(var1, var2, var3);
   }

   private Object jsConstructor(Context var1, boolean var2, Object[] var3) {
      if (!var2 && var3.length == 1) {
         return this.castToQName(this.lib, var1, var3[0]);
      } else if (var3.length == 0) {
         return this.constructQName(this.lib, var1, Undefined.instance);
      } else {
         return var3.length == 1 ? this.constructQName(this.lib, var1, var3[0]) : this.constructQName(this.lib, var1, var3[0], var3[1]);
      }
   }

   private String js_toSource() {
      StringBuilder var1 = new StringBuilder();
      var1.append('(');
      toSourceImpl(this.uri(), this.localName(), this.prefix(), var1);
      var1.append(')');
      return var1.toString();
   }

   private static void toSourceImpl(String var0, String var1, String var2, StringBuilder var3) {
      var3.append("new QName(");
      if (var0 == null && var2 == null) {
         if (!"*".equals(var1)) {
            var3.append("null, ");
         }
      } else if (var0 != null) {
         Namespace.toSourceImpl(var2, var0, var3);
         var3.append(", ");
      }

      var3.append('\'');
      var3.append(ScriptRuntime.escapeString(var1, '\''));
      var3.append("')");
   }
}
