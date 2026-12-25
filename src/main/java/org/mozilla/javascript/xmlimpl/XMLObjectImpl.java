package org.mozilla.javascript.xmlimpl;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.NativeWith;
import org.mozilla.javascript.Ref;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Undefined;
import org.mozilla.javascript.xml.XMLObject;

abstract class XMLObjectImpl extends XMLObject {
   private static final long serialVersionUID = -2553684605738101761L;
   private static final Object XMLOBJECT_TAG = "XMLObject";
   private XMLLibImpl lib;
   private boolean prototypeFlag;
   private static final int Id_constructor = 1;
   private static final int Id_addNamespace = 2;
   private static final int Id_appendChild = 3;
   private static final int Id_attribute = 4;
   private static final int Id_attributes = 5;
   private static final int Id_child = 6;
   private static final int Id_childIndex = 7;
   private static final int Id_children = 8;
   private static final int Id_comments = 9;
   private static final int Id_contains = 10;
   private static final int Id_copy = 11;
   private static final int Id_descendants = 12;
   private static final int Id_elements = 13;
   private static final int Id_inScopeNamespaces = 14;
   private static final int Id_insertChildAfter = 15;
   private static final int Id_insertChildBefore = 16;
   private static final int Id_hasOwnProperty = 17;
   private static final int Id_hasComplexContent = 18;
   private static final int Id_hasSimpleContent = 19;
   private static final int Id_length = 20;
   private static final int Id_localName = 21;
   private static final int Id_name = 22;
   private static final int Id_namespace = 23;
   private static final int Id_namespaceDeclarations = 24;
   private static final int Id_nodeKind = 25;
   private static final int Id_normalize = 26;
   private static final int Id_parent = 27;
   private static final int Id_prependChild = 28;
   private static final int Id_processingInstructions = 29;
   private static final int Id_propertyIsEnumerable = 30;
   private static final int Id_removeNamespace = 31;
   private static final int Id_replace = 32;
   private static final int Id_setChildren = 33;
   private static final int Id_setLocalName = 34;
   private static final int Id_setName = 35;
   private static final int Id_setNamespace = 36;
   private static final int Id_text = 37;
   private static final int Id_toString = 38;
   private static final int Id_toSource = 39;
   private static final int Id_toXMLString = 40;
   private static final int Id_valueOf = 41;
   private static final int MAX_PROTOTYPE_ID = 41;

   protected XMLObjectImpl(XMLLibImpl var1, Scriptable var2, XMLObject var3) {
      this.initialize(var1, var2, var3);
   }

   final void initialize(XMLLibImpl var1, Scriptable var2, XMLObject var3) {
      this.setParentScope(var2);
      this.setPrototype(var3);
      this.prototypeFlag = var3 == null;
      this.lib = var1;
   }

   final boolean isPrototype() {
      return this.prototypeFlag;
   }

   XMLLibImpl getLib() {
      return this.lib;
   }

   final XML newXML(XmlNode var1) {
      return this.lib.newXML(var1);
   }

   XML xmlFromNode(XmlNode var1) {
      if (var1.getXml() == null) {
         var1.setXml(this.newXML(var1));
      }

      return var1.getXml();
   }

   final XMLList newXMLList() {
      return this.lib.newXMLList();
   }

   final XMLList newXMLListFrom(Object var1) {
      return this.lib.newXMLListFrom(var1);
   }

   final XmlProcessor getProcessor() {
      return this.lib.getProcessor();
   }

   final QName newQName(String var1, String var2, String var3) {
      return this.lib.newQName(var1, var2, var3);
   }

   final QName newQName(XmlNode.QName var1) {
      return this.lib.newQName(var1);
   }

   final Namespace createNamespace(XmlNode.Namespace var1) {
      return var1 == null ? null : this.lib.createNamespaces(new XmlNode.Namespace[]{var1})[0];
   }

   final Namespace[] createNamespaces(XmlNode.Namespace[] var1) {
      return this.lib.createNamespaces(var1);
   }

   @Override
   public final Scriptable getPrototype() {
      return super.getPrototype();
   }

   @Override
   public final void setPrototype(Scriptable var1) {
      super.setPrototype(var1);
   }

   @Override
   public final Scriptable getParentScope() {
      return super.getParentScope();
   }

   @Override
   public final void setParentScope(Scriptable var1) {
      super.setParentScope(var1);
   }

   @Override
   public final Object getDefaultValue(Class<?> var1) {
      return this.toString();
   }

   @Override
   public final boolean hasInstance(Scriptable var1) {
      return super.hasInstance(var1);
   }

   abstract boolean hasXMLProperty(XMLName var1);

   abstract Object getXMLProperty(XMLName var1);

   abstract void putXMLProperty(XMLName var1, Object var2);

   abstract void deleteXMLProperty(XMLName var1);

   abstract boolean equivalentXml(Object var1);

   abstract void addMatches(XMLList var1, XMLName var2);

   private XMLList getMatches(XMLName var1) {
      XMLList var2 = this.newXMLList();
      this.addMatches(var2, var1);
      return var2;
   }

   abstract XML getXML();

   abstract XMLList child(int var1);

   abstract XMLList child(XMLName var1);

   abstract XMLList children();

   abstract XMLList comments();

   abstract boolean contains(Object var1);

   abstract XMLObjectImpl copy();

   abstract XMLList elements(XMLName var1);

   abstract boolean hasOwnProperty(XMLName var1);

   abstract boolean hasComplexContent();

   abstract boolean hasSimpleContent();

   abstract int length();

   abstract void normalize();

   abstract Object parent();

   abstract XMLList processingInstructions(XMLName var1);

   abstract boolean propertyIsEnumerable(Object var1);

   abstract XMLList text();

   @Override
   public abstract String toString();

   abstract String toSource(int var1);

   abstract String toXMLString();

   abstract Object valueOf();

   protected abstract Object jsConstructor(Context var1, boolean var2, Object[] var3);

   @Override
   protected final Object equivalentValues(Object var1) {
      boolean var2 = this.equivalentXml(var1);
      return var2 ? Boolean.TRUE : Boolean.FALSE;
   }

   @Override
   public final boolean has(Context var1, Object var2) {
      if (var1 == null) {
         var1 = Context.getCurrentContext();
      }

      XMLName var3 = this.lib.toXMLNameOrIndex(var1, var2);
      if (var3 == null) {
         long var4 = ScriptRuntime.lastUint32Result(var1);
         return this.has((int)var4, this);
      } else {
         return this.hasXMLProperty(var3);
      }
   }

   @Override
   public boolean has(String var1, Scriptable var2) {
      Context var3 = Context.getCurrentContext();
      return this.hasXMLProperty(this.lib.toXMLNameFromString(var3, var1));
   }

   @Override
   public final Object get(Context var1, Object var2) {
      if (var1 == null) {
         var1 = Context.getCurrentContext();
      }

      XMLName var3 = this.lib.toXMLNameOrIndex(var1, var2);
      if (var3 == null) {
         long var4 = ScriptRuntime.lastUint32Result(var1);
         Object var6 = this.get((int)var4, this);
         if (var6 == Scriptable.NOT_FOUND) {
            var6 = Undefined.instance;
         }

         return var6;
      } else {
         return this.getXMLProperty(var3);
      }
   }

   @Override
   public Object get(String var1, Scriptable var2) {
      Context var3 = Context.getCurrentContext();
      return this.getXMLProperty(this.lib.toXMLNameFromString(var3, var1));
   }

   @Override
   public final void put(Context var1, Object var2, Object var3) {
      if (var1 == null) {
         var1 = Context.getCurrentContext();
      }

      XMLName var4 = this.lib.toXMLNameOrIndex(var1, var2);
      if (var4 == null) {
         long var5 = ScriptRuntime.lastUint32Result(var1);
         this.put((int)var5, this, var3);
      } else {
         this.putXMLProperty(var4, var3);
      }
   }

   @Override
   public void put(String var1, Scriptable var2, Object var3) {
      Context var4 = Context.getCurrentContext();
      this.putXMLProperty(this.lib.toXMLNameFromString(var4, var1), var3);
   }

   @Override
   public final boolean delete(Context var1, Object var2) {
      if (var1 == null) {
         var1 = Context.getCurrentContext();
      }

      XMLName var3 = this.lib.toXMLNameOrIndex(var1, var2);
      if (var3 == null) {
         long var4 = ScriptRuntime.lastUint32Result(var1);
         this.delete((int)var4);
         return true;
      } else {
         this.deleteXMLProperty(var3);
         return true;
      }
   }

   @Override
   public void delete(String var1) {
      Context var2 = Context.getCurrentContext();
      this.deleteXMLProperty(this.lib.toXMLNameFromString(var2, var1));
   }

   @Override
   public Object getFunctionProperty(Context var1, int var2) {
      if (this.isPrototype()) {
         return super.get(var2, this);
      }

      Scriptable var3 = this.getPrototype();
      return var3 instanceof XMLObject ? ((XMLObject)var3).getFunctionProperty(var1, var2) : NOT_FOUND;
   }

   @Override
   public Object getFunctionProperty(Context var1, String var2) {
      if (this.isPrototype()) {
         return super.get(var2, this);
      }

      Scriptable var3 = this.getPrototype();
      return var3 instanceof XMLObject ? ((XMLObject)var3).getFunctionProperty(var1, var2) : NOT_FOUND;
   }

   @Override
   public Ref memberRef(Context var1, Object var2, int var3) {
      boolean var4 = (var3 & 2) != 0;
      boolean var5 = (var3 & 4) != 0;
      if (!var4 && !var5) {
         throw Kit.codeBug();
      }

      XmlNode.QName var6 = this.lib.toNodeQName(var1, var2, var4);
      XMLName var7 = XMLName.create(var6, var4, var5);
      var7.initXMLObject(this);
      return var7;
   }

   @Override
   public Ref memberRef(Context var1, Object var2, Object var3, int var4) {
      boolean var5 = (var4 & 2) != 0;
      boolean var6 = (var4 & 4) != 0;
      XMLName var7 = XMLName.create(this.lib.toNodeQName(var1, var2, var3), var5, var6);
      var7.initXMLObject(this);
      return var7;
   }

   @Override
   public NativeWith enterWith(Scriptable var1) {
      return new XMLWithScope(this.lib, var1, this);
   }

   @Override
   public NativeWith enterDotQuery(Scriptable var1) {
      XMLWithScope var2 = new XMLWithScope(this.lib, var1, this);
      var2.initAsDotQuery();
      return var2;
   }

   @Override
   public final Object addValues(Context var1, boolean var2, Object var3) {
      if (var3 instanceof XMLObject) {
         XMLObject var4;
         XMLObject var5;
         if (var2) {
            var4 = this;
            var5 = (XMLObject)var3;
         } else {
            var4 = (XMLObject)var3;
            var5 = this;
         }

         return this.lib.addXMLObjects(var1, var4, var5);
      } else {
         return var3 == Undefined.instance ? ScriptRuntime.toString(this) : super.addValues(var1, var2, var3);
      }
   }

   final void exportAsJSClass(boolean var1) {
      this.prototypeFlag = true;
      this.exportAsJSClass(41, this.getParentScope(), var1);
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2;
      String var3;
      var2 = 0;
      var3 = null;
      label111:
      switch (var1.length()) {
         case 4:
            char var12 = var1.charAt(0);
            if (var12 == 'c') {
               var3 = "copy";
               var2 = 11;
            } else if (var12 == 'n') {
               var3 = "name";
               var2 = 22;
            } else if (var12 == 't') {
               var3 = "text";
               var2 = 37;
            }
            break;
         case 5:
            var3 = "child";
            var2 = 6;
            break;
         case 6:
            char var11 = var1.charAt(0);
            if (var11 == 'l') {
               var3 = "length";
               var2 = 20;
            } else if (var11 == 'p') {
               var3 = "parent";
               var2 = 27;
            }
            break;
         case 7:
            char var10 = var1.charAt(0);
            if (var10 == 'r') {
               var3 = "replace";
               var2 = 32;
            } else if (var10 == 's') {
               var3 = "setName";
               var2 = 35;
            } else if (var10 == 'v') {
               var3 = "valueOf";
               var2 = 41;
            }
            break;
         case 8:
            switch (var1.charAt(2)) {
               case 'S':
                  char var9 = var1.charAt(7);
                  if (var9 == 'e') {
                     var3 = "toSource";
                     var2 = 39;
                  } else if (var9 == 'g') {
                     var3 = "toString";
                     var2 = 38;
                  }
                  break label111;
               case 'd':
                  var3 = "nodeKind";
                  var2 = 25;
                  break label111;
               case 'e':
                  var3 = "elements";
                  var2 = 13;
                  break label111;
               case 'i':
                  var3 = "children";
                  var2 = 8;
                  break label111;
               case 'm':
                  var3 = "comments";
                  var2 = 9;
                  break label111;
               case 'n':
                  var3 = "contains";
                  var2 = 10;
               default:
                  break label111;
            }
         case 9:
            switch (var1.charAt(2)) {
               case 'c':
                  var3 = "localName";
                  var2 = 21;
                  break label111;
               case 'm':
                  var3 = "namespace";
                  var2 = 23;
                  break label111;
               case 'r':
                  var3 = "normalize";
                  var2 = 26;
                  break label111;
               case 't':
                  var3 = "attribute";
                  var2 = 4;
               default:
                  break label111;
            }
         case 10:
            char var8 = var1.charAt(0);
            if (var8 == 'a') {
               var3 = "attributes";
               var2 = 5;
            } else if (var8 == 'c') {
               var3 = "childIndex";
               var2 = 7;
            }
            break;
         case 11:
            switch (var1.charAt(0)) {
               case 'a':
                  var3 = "appendChild";
                  var2 = 3;
                  break label111;
               case 'c':
                  var3 = "constructor";
                  var2 = 1;
                  break label111;
               case 'd':
                  var3 = "descendants";
                  var2 = 12;
                  break label111;
               case 's':
                  var3 = "setChildren";
                  var2 = 33;
                  break label111;
               case 't':
                  var3 = "toXMLString";
                  var2 = 40;
               default:
                  break label111;
            }
         case 12:
            char var6 = var1.charAt(0);
            if (var6 == 'a') {
               var3 = "addNamespace";
               var2 = 2;
            } else if (var6 == 'p') {
               var3 = "prependChild";
               var2 = 28;
            } else if (var6 == 's') {
               var6 = var1.charAt(3);
               if (var6 == 'L') {
                  var3 = "setLocalName";
                  var2 = 34;
               } else if (var6 == 'N') {
                  var3 = "setNamespace";
                  var2 = 36;
               }
            }
         case 13:
         case 18:
         case 19:
         default:
            break;
         case 14:
            var3 = "hasOwnProperty";
            var2 = 17;
            break;
         case 15:
            var3 = "removeNamespace";
            var2 = 31;
            break;
         case 16:
            char var5 = var1.charAt(0);
            if (var5 == 'h') {
               var3 = "hasSimpleContent";
               var2 = 19;
            } else if (var5 == 'i') {
               var3 = "insertChildAfter";
               var2 = 15;
            }
            break;
         case 17:
            char var4 = var1.charAt(3);
            if (var4 == 'C') {
               var3 = "hasComplexContent";
               var2 = 18;
            } else if (var4 == 'c') {
               var3 = "inScopeNamespaces";
               var2 = 14;
            } else if (var4 == 'e') {
               var3 = "insertChildBefore";
               var2 = 16;
            }
            break;
         case 20:
            var3 = "propertyIsEnumerable";
            var2 = 30;
            break;
         case 21:
            var3 = "namespaceDeclarations";
            var2 = 24;
            break;
         case 22:
            var3 = "processingInstructions";
            var2 = 29;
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
            IdFunctionObject var4;
            if (this instanceof XML) {
               var4 = new XMLCtor((XML)this, XMLOBJECT_TAG, var1, 1);
            } else {
               var4 = new IdFunctionObject(this, XMLOBJECT_TAG, var1, 1);
            }

            this.initPrototypeConstructor(var4);
            return;
         case 2:
            var3 = 1;
            var2 = "addNamespace";
            break;
         case 3:
            var3 = 1;
            var2 = "appendChild";
            break;
         case 4:
            var3 = 1;
            var2 = "attribute";
            break;
         case 5:
            var3 = 0;
            var2 = "attributes";
            break;
         case 6:
            var3 = 1;
            var2 = "child";
            break;
         case 7:
            var3 = 0;
            var2 = "childIndex";
            break;
         case 8:
            var3 = 0;
            var2 = "children";
            break;
         case 9:
            var3 = 0;
            var2 = "comments";
            break;
         case 10:
            var3 = 1;
            var2 = "contains";
            break;
         case 11:
            var3 = 0;
            var2 = "copy";
            break;
         case 12:
            var3 = 1;
            var2 = "descendants";
            break;
         case 13:
            var3 = 1;
            var2 = "elements";
            break;
         case 14:
            var3 = 0;
            var2 = "inScopeNamespaces";
            break;
         case 15:
            var3 = 2;
            var2 = "insertChildAfter";
            break;
         case 16:
            var3 = 2;
            var2 = "insertChildBefore";
            break;
         case 17:
            var3 = 1;
            var2 = "hasOwnProperty";
            break;
         case 18:
            var3 = 0;
            var2 = "hasComplexContent";
            break;
         case 19:
            var3 = 0;
            var2 = "hasSimpleContent";
            break;
         case 20:
            var3 = 0;
            var2 = "length";
            break;
         case 21:
            var3 = 0;
            var2 = "localName";
            break;
         case 22:
            var3 = 0;
            var2 = "name";
            break;
         case 23:
            var3 = 1;
            var2 = "namespace";
            break;
         case 24:
            var3 = 0;
            var2 = "namespaceDeclarations";
            break;
         case 25:
            var3 = 0;
            var2 = "nodeKind";
            break;
         case 26:
            var3 = 0;
            var2 = "normalize";
            break;
         case 27:
            var3 = 0;
            var2 = "parent";
            break;
         case 28:
            var3 = 1;
            var2 = "prependChild";
            break;
         case 29:
            var3 = 1;
            var2 = "processingInstructions";
            break;
         case 30:
            var3 = 1;
            var2 = "propertyIsEnumerable";
            break;
         case 31:
            var3 = 1;
            var2 = "removeNamespace";
            break;
         case 32:
            var3 = 2;
            var2 = "replace";
            break;
         case 33:
            var3 = 1;
            var2 = "setChildren";
            break;
         case 34:
            var3 = 1;
            var2 = "setLocalName";
            break;
         case 35:
            var3 = 1;
            var2 = "setName";
            break;
         case 36:
            var3 = 1;
            var2 = "setNamespace";
            break;
         case 37:
            var3 = 0;
            var2 = "text";
            break;
         case 38:
            var3 = 0;
            var2 = "toString";
            break;
         case 39:
            var3 = 1;
            var2 = "toSource";
            break;
         case 40:
            var3 = 1;
            var2 = "toXMLString";
            break;
         case 41:
            var3 = 0;
            var2 = "valueOf";
            break;
         default:
            throw new IllegalArgumentException(String.valueOf(var1));
      }

      this.initPrototypeMethod(XMLOBJECT_TAG, var1, var2, var3);
   }

   private Object[] toObjectArray(Object[] var1) {
      Object[] var2 = new Object[var1.length];

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = var1[var3];
      }

      return var2;
   }

   private void xmlMethodNotFound(Object var1, String var2) {
      throw ScriptRuntime.notFunctionError(var1, var2);
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(XMLOBJECT_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      if (var6 == 1) {
         return this.jsConstructor(var2, var4 == null, var5);
      }

      XMLObjectImpl var7 = ensureType(var4, XMLObjectImpl.class, var1);
      XML var8 = var7.getXML();
      switch (var6) {
         case 2:
            if (var8 == null) {
               this.xmlMethodNotFound(var7, "addNamespace");
            }

            Namespace var27 = this.lib.castToNamespace(var2, arg(var5, 0));
            return var8.addNamespace(var27);
         case 3:
            if (var8 == null) {
               this.xmlMethodNotFound(var7, "appendChild");
            }

            return var8.appendChild(arg(var5, 0));
         case 4:
            XMLName var26 = XMLName.create(this.lib.toNodeQName(var2, arg(var5, 0), true), true, false);
            return var7.getMatches(var26);
         case 5:
            return var7.getMatches(XMLName.create(XmlNode.QName.create(null, null), true, false));
         case 6:
            XMLName var25 = this.lib.toXMLNameOrIndex(var2, arg(var5, 0));
            if (var25 == null) {
               int var31 = (int)ScriptRuntime.lastUint32Result(var2);
               return var7.child(var31);
            }

            return var7.child(var25);
         case 7:
            if (var8 == null) {
               this.xmlMethodNotFound(var7, "childIndex");
            }

            return ScriptRuntime.wrapInt(var8.childIndex());
         case 8:
            return var7.children();
         case 9:
            return var7.comments();
         case 10:
            return ScriptRuntime.wrapBoolean(var7.contains(arg(var5, 0)));
         case 11:
            return var7.copy();
         case 12:
            XmlNode.QName var24 = var5.length == 0 ? XmlNode.QName.create(null, null) : this.lib.toNodeQName(var2, var5[0], false);
            return var7.getMatches(XMLName.create(var24, false, true));
         case 13:
            XMLName var23 = var5.length == 0 ? XMLName.formStar() : this.lib.toXMLName(var2, var5[0]);
            return var7.elements(var23);
         case 14:
            if (var8 == null) {
               this.xmlMethodNotFound(var7, "inScopeNamespaces");
            }

            return var2.newArray(var3, this.toObjectArray(var8.inScopeNamespaces()));
         case 15:
            if (var8 == null) {
               this.xmlMethodNotFound(var7, "insertChildAfter");
            }

            Object var22 = arg(var5, 0);
            if (var22 != null && !(var22 instanceof XML)) {
               return Undefined.instance;
            }

            return var8.insertChildAfter((XML)var22, arg(var5, 1));
         case 16:
            if (var8 == null) {
               this.xmlMethodNotFound(var7, "insertChildBefore");
            }

            Object var21 = arg(var5, 0);
            if (var21 != null && !(var21 instanceof XML)) {
               return Undefined.instance;
            }

            return var8.insertChildBefore((XML)var21, arg(var5, 1));
         case 17:
            XMLName var20 = this.lib.toXMLName(var2, arg(var5, 0));
            return ScriptRuntime.wrapBoolean(var7.hasOwnProperty(var20));
         case 18:
            return ScriptRuntime.wrapBoolean(var7.hasComplexContent());
         case 19:
            return ScriptRuntime.wrapBoolean(var7.hasSimpleContent());
         case 20:
            return ScriptRuntime.wrapInt(var7.length());
         case 21:
            if (var8 == null) {
               this.xmlMethodNotFound(var7, "localName");
            }

            return var8.localName();
         case 22:
            if (var8 == null) {
               this.xmlMethodNotFound(var7, "name");
            }

            return var8.name();
         case 23:
            if (var8 == null) {
               this.xmlMethodNotFound(var7, "namespace");
            }

            String var19 = var5.length > 0 ? ScriptRuntime.toString(var5[0]) : null;
            Namespace var30 = var8.namespace(var19);
            if (var30 == null) {
               return Undefined.instance;
            }

            return var30;
         case 24:
            if (var8 == null) {
               this.xmlMethodNotFound(var7, "namespaceDeclarations");
            }

            Namespace[] var18 = var8.namespaceDeclarations();
            return var2.newArray(var3, this.toObjectArray(var18));
         case 25:
            if (var8 == null) {
               this.xmlMethodNotFound(var7, "nodeKind");
            }

            return var8.nodeKind();
         case 26:
            var7.normalize();
            return Undefined.instance;
         case 27:
            return var7.parent();
         case 28:
            if (var8 == null) {
               this.xmlMethodNotFound(var7, "prependChild");
            }

            return var8.prependChild(arg(var5, 0));
         case 29:
            XMLName var17 = var5.length > 0 ? this.lib.toXMLName(var2, var5[0]) : XMLName.formStar();
            return var7.processingInstructions(var17);
         case 30:
            return ScriptRuntime.wrapBoolean(var7.propertyIsEnumerable(arg(var5, 0)));
         case 31:
            if (var8 == null) {
               this.xmlMethodNotFound(var7, "removeNamespace");
            }

            Namespace var16 = this.lib.castToNamespace(var2, arg(var5, 0));
            return var8.removeNamespace(var16);
         case 32:
            if (var8 == null) {
               this.xmlMethodNotFound(var7, "replace");
            }

            XMLName var15 = this.lib.toXMLNameOrIndex(var2, arg(var5, 0));
            Object var29 = arg(var5, 1);
            if (var15 == null) {
               int var11 = (int)ScriptRuntime.lastUint32Result(var2);
               return var8.replace(var11, var29);
            }

            return var8.replace(var15, var29);
         case 33:
            if (var8 == null) {
               this.xmlMethodNotFound(var7, "setChildren");
            }

            return var8.setChildren(arg(var5, 0));
         case 34:
            if (var8 == null) {
               this.xmlMethodNotFound(var7, "setLocalName");
            }

            Object var28 = arg(var5, 0);
            String var14;
            if (var28 instanceof QName) {
               var14 = ((QName)var28).localName();
            } else {
               var14 = ScriptRuntime.toString(var28);
            }

            var8.setLocalName(var14);
            return Undefined.instance;
         case 35:
            if (var8 == null) {
               this.xmlMethodNotFound(var7, "setName");
            }

            Object var13 = var5.length != 0 ? var5[0] : Undefined.instance;
            QName var10 = this.lib.constructQName(var2, var13);
            var8.setName(var10);
            return Undefined.instance;
         case 36:
            if (var8 == null) {
               this.xmlMethodNotFound(var7, "setNamespace");
            }

            Namespace var12 = this.lib.castToNamespace(var2, arg(var5, 0));
            var8.setNamespace(var12);
            return Undefined.instance;
         case 37:
            return var7.text();
         case 38:
            return var7.toString();
         case 39:
            int var9 = ScriptRuntime.toInt32(var5, 0);
            return var7.toSource(var9);
         case 40:
            return var7.toXMLString();
         case 41:
            return var7.valueOf();
         default:
            throw new IllegalArgumentException(String.valueOf(var6));
      }
   }

   private static Object arg(Object[] var0, int var1) {
      return var1 < var0.length ? var0[var1] : Undefined.instance;
   }

   final XML newTextElementXML(XmlNode var1, XmlNode.QName var2, String var3) {
      return this.lib.newTextElementXML(var1, var2, var3);
   }

   final XML newXMLFromJs(Object var1) {
      return this.lib.newXMLFromJs(var1);
   }

   final XML ecmaToXml(Object var1) {
      return this.lib.ecmaToXml(var1);
   }

   final String ecmaEscapeAttributeValue(String var1) {
      String var2 = this.lib.escapeAttributeValue(var1);
      return var2.substring(1, var2.length() - 1);
   }

   final XML createEmptyXML() {
      return this.newXML(XmlNode.createEmpty(this.getProcessor()));
   }
}
