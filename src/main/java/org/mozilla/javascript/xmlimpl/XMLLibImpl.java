package org.mozilla.javascript.xmlimpl;

import java.io.Serializable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.Ref;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Undefined;
import org.mozilla.javascript.Wrapper;
import org.mozilla.javascript.xml.XMLLib;
import org.mozilla.javascript.xml.XMLObject;
import org.w3c.dom.Node;
import org.xml.sax.SAXException;

public final class XMLLibImpl extends XMLLib implements Serializable {
   private static final long serialVersionUID = 1L;
   private Scriptable globalScope;
   private XML xmlPrototype;
   private XMLList xmlListPrototype;
   private Namespace namespacePrototype;
   private QName qnamePrototype;
   private XmlProcessor options = new XmlProcessor();

   public static Node toDomNode(Object var0) {
      if (var0 instanceof XML) {
         return ((XML)var0).toDomNode();
      } else {
         throw new IllegalArgumentException("xmlObject is not an XML object in JavaScript.");
      }
   }

   public static void init(Context var0, Scriptable var1, boolean var2) {
      XMLLibImpl var3 = new XMLLibImpl(var1);
      XMLLib var4 = var3.bindToScope(var1);
      if (var4 == var3) {
         var3.exportToScope(var2);
      }
   }

   @Override
   public void setIgnoreComments(boolean var1) {
      this.options.setIgnoreComments(var1);
   }

   @Override
   public void setIgnoreWhitespace(boolean var1) {
      this.options.setIgnoreWhitespace(var1);
   }

   @Override
   public void setIgnoreProcessingInstructions(boolean var1) {
      this.options.setIgnoreProcessingInstructions(var1);
   }

   @Override
   public void setPrettyPrinting(boolean var1) {
      this.options.setPrettyPrinting(var1);
   }

   @Override
   public void setPrettyIndent(int var1) {
      this.options.setPrettyIndent(var1);
   }

   @Override
   public boolean isIgnoreComments() {
      return this.options.isIgnoreComments();
   }

   @Override
   public boolean isIgnoreProcessingInstructions() {
      return this.options.isIgnoreProcessingInstructions();
   }

   @Override
   public boolean isIgnoreWhitespace() {
      return this.options.isIgnoreWhitespace();
   }

   @Override
   public boolean isPrettyPrinting() {
      return this.options.isPrettyPrinting();
   }

   @Override
   public int getPrettyIndent() {
      return this.options.getPrettyIndent();
   }

   private XMLLibImpl(Scriptable var1) {
      this.globalScope = var1;
   }

   @Deprecated
   QName qnamePrototype() {
      return this.qnamePrototype;
   }

   @Deprecated
   Scriptable globalScope() {
      return this.globalScope;
   }

   XmlProcessor getProcessor() {
      return this.options;
   }

   private void exportToScope(boolean var1) {
      this.xmlPrototype = this.newXML(XmlNode.createText(this.options, ""));
      this.xmlListPrototype = this.newXMLList();
      this.namespacePrototype = Namespace.create(this.globalScope, null, XmlNode.Namespace.GLOBAL);
      this.qnamePrototype = QName.create(this, this.globalScope, null, XmlNode.QName.create(XmlNode.Namespace.create(""), ""));
      this.xmlPrototype.exportAsJSClass(var1);
      this.xmlListPrototype.exportAsJSClass(var1);
      this.namespacePrototype.exportAsJSClass(var1);
      this.qnamePrototype.exportAsJSClass(var1);
   }

   @Deprecated
   XMLName toAttributeName(Context var1, Object var2) {
      if (var2 instanceof XMLName) {
         return (XMLName)var2;
      }

      if (var2 instanceof QName) {
         return XMLName.create(((QName)var2).getDelegate(), true, false);
      }

      if (!(var2 instanceof Boolean) && !(var2 instanceof Number) && var2 != Undefined.instance && var2 != null) {
         String var3 = null;
         if (var2 instanceof String) {
            var3 = (String)var2;
         } else {
            var3 = ScriptRuntime.toString(var2);
         }

         if (var3 != null && var3.equals("*")) {
            var3 = null;
         }

         return XMLName.create(XmlNode.QName.create(XmlNode.Namespace.create(""), var3), true, false);
      } else {
         throw badXMLName(var2);
      }
   }

   private static RuntimeException badXMLName(Object var0) {
      String var1;
      if (var0 instanceof Number) {
         var1 = "Can not construct XML name from number: ";
      } else if (var0 instanceof Boolean) {
         var1 = "Can not construct XML name from boolean: ";
      } else {
         if (var0 != Undefined.instance && var0 != null) {
            throw new IllegalArgumentException(var0.toString());
         }

         var1 = "Can not construct XML name from ";
      }

      return ScriptRuntime.typeError(var1 + ScriptRuntime.toString(var0));
   }

   XMLName toXMLNameFromString(Context var1, String var2) {
      return XMLName.create(this.getDefaultNamespaceURI(var1), var2);
   }

   XMLName toXMLName(Context var1, Object var2) {
      XMLName var3;
      if (var2 instanceof XMLName) {
         var3 = (XMLName)var2;
      } else if (var2 instanceof QName) {
         QName var4 = (QName)var2;
         var3 = XMLName.formProperty(var4.uri(), var4.localName());
      } else if (var2 instanceof String) {
         var3 = this.toXMLNameFromString(var1, (String)var2);
      } else {
         if (var2 instanceof Boolean || var2 instanceof Number || var2 == Undefined.instance || var2 == null) {
            throw badXMLName(var2);
         }

         String var5 = ScriptRuntime.toString(var2);
         var3 = this.toXMLNameFromString(var1, var5);
      }

      return var3;
   }

   XMLName toXMLNameOrIndex(Context var1, Object var2) {
      XMLName var3;
      if (var2 instanceof XMLName) {
         var3 = (XMLName)var2;
      } else if (var2 instanceof String) {
         String var4 = (String)var2;
         long var5 = ScriptRuntime.testUint32String(var4);
         if (var5 >= 0L) {
            ScriptRuntime.storeUint32Result(var1, var5);
            var3 = null;
         } else {
            var3 = this.toXMLNameFromString(var1, var4);
         }
      } else if (var2 instanceof Number) {
         double var9 = ((Number)var2).doubleValue();
         long var6 = (long)var9;
         if (var6 != var9 || 0L > var6 || var6 > 4294967295L) {
            throw badXMLName(var2);
         }

         ScriptRuntime.storeUint32Result(var1, var6);
         var3 = null;
      } else if (var2 instanceof QName) {
         QName var10 = (QName)var2;
         String var12 = var10.uri();
         boolean var14 = false;
         var3 = null;
         if (var12 != null && var12.length() == 0) {
            long var7 = ScriptRuntime.testUint32String(var12);
            if (var7 >= 0L) {
               ScriptRuntime.storeUint32Result(var1, var7);
               var14 = true;
            }
         }

         if (!var14) {
            var3 = XMLName.formProperty(var12, var10.localName());
         }
      } else {
         if (var2 instanceof Boolean || var2 == Undefined.instance || var2 == null) {
            throw badXMLName(var2);
         }

         String var11 = ScriptRuntime.toString(var2);
         long var13 = ScriptRuntime.testUint32String(var11);
         if (var13 >= 0L) {
            ScriptRuntime.storeUint32Result(var1, var13);
            var3 = null;
         } else {
            var3 = this.toXMLNameFromString(var1, var11);
         }
      }

      return var3;
   }

   Object addXMLObjects(Context var1, XMLObject var2, XMLObject var3) {
      XMLList var4 = this.newXMLList();
      if (var2 instanceof XMLList) {
         XMLList var5 = (XMLList)var2;
         if (var5.length() == 1) {
            var4.addToList(var5.item(0));
         } else {
            var4 = this.newXMLListFrom(var2);
         }
      } else {
         var4.addToList(var2);
      }

      if (var3 instanceof XMLList) {
         XMLList var7 = (XMLList)var3;

         for (int var6 = 0; var6 < var7.length(); var6++) {
            var4.addToList(var7.item(var6));
         }
      } else if (var3 instanceof XML) {
         var4.addToList(var3);
      }

      return var4;
   }

   private Ref xmlPrimaryReference(Context var1, XMLName var2, Scriptable var3) {
      XMLObjectImpl var5 = null;

      XMLObjectImpl var4;
      while (true) {
         if (var3 instanceof XMLWithScope) {
            var4 = (XMLObjectImpl)var3.getPrototype();
            if (var4.hasXMLProperty(var2)) {
               break;
            }

            if (var5 == null) {
               var5 = var4;
            }
         }

         var3 = var3.getParentScope();
         if (var3 == null) {
            var4 = var5;
            break;
         }
      }

      if (var4 != null) {
         var2.initXMLObject(var4);
      }

      return var2;
   }

   Namespace castToNamespace(Context var1, Object var2) {
      return this.namespacePrototype.castToNamespace(var2);
   }

   private String getDefaultNamespaceURI(Context var1) {
      return this.getDefaultNamespace(var1).uri();
   }

   Namespace newNamespace(String var1) {
      return this.namespacePrototype.newNamespace(var1);
   }

   Namespace getDefaultNamespace(Context var1) {
      if (var1 == null) {
         var1 = Context.getCurrentContext();
         if (var1 == null) {
            return this.namespacePrototype;
         }
      }

      Object var2 = ScriptRuntime.searchDefaultNamespace(var1);
      if (var2 == null) {
         return this.namespacePrototype;
      } else {
         return var2 instanceof Namespace ? (Namespace)var2 : this.namespacePrototype;
      }
   }

   Namespace[] createNamespaces(XmlNode.Namespace[] var1) {
      Namespace[] var2 = new Namespace[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = this.namespacePrototype.newNamespace(var1[var3].getPrefix(), var1[var3].getUri());
      }

      return var2;
   }

   QName constructQName(Context var1, Object var2, Object var3) {
      return this.qnamePrototype.constructQName(this, var1, var2, var3);
   }

   QName newQName(String var1, String var2, String var3) {
      return this.qnamePrototype.newQName(this, var1, var2, var3);
   }

   QName constructQName(Context var1, Object var2) {
      return this.qnamePrototype.constructQName(this, var1, var2);
   }

   QName castToQName(Context var1, Object var2) {
      return this.qnamePrototype.castToQName(this, var1, var2);
   }

   QName newQName(XmlNode.QName var1) {
      return QName.create(this, this.globalScope, this.qnamePrototype, var1);
   }

   XML newXML(XmlNode var1) {
      return new XML(this, this.globalScope, this.xmlPrototype, var1);
   }

   final XML newXMLFromJs(Object var1) {
      String var2;
      if (var1 == null || var1 == Undefined.instance) {
         var2 = "";
      } else if (var1 instanceof XMLObjectImpl) {
         var2 = ((XMLObjectImpl)var1).toXMLString();
      } else {
         var2 = ScriptRuntime.toString(var1);
      }

      if (var2.trim().startsWith("<>")) {
         throw ScriptRuntime.typeError("Invalid use of XML object anonymous tags <></>.");
      } else {
         return var2.indexOf("<") == -1 ? this.newXML(XmlNode.createText(this.options, var2)) : this.parse(var2);
      }
   }

   private XML parse(String var1) {
      try {
         return this.newXML(XmlNode.createElement(this.options, this.getDefaultNamespaceURI(Context.getCurrentContext()), var1));
      } catch (SAXException var3) {
         throw ScriptRuntime.typeError("Cannot parse XML: " + var3.getMessage());
      }
   }

   final XML ecmaToXml(Object var1) {
      if (var1 == null || var1 == Undefined.instance) {
         throw ScriptRuntime.typeError("Cannot convert " + var1 + " to XML");
      }

      if (var1 instanceof XML) {
         return (XML)var1;
      }

      if (var1 instanceof XMLList) {
         XMLList var4 = (XMLList)var1;
         if (var4.getXML() != null) {
            return var4.getXML();
         } else {
            throw ScriptRuntime.typeError("Cannot convert list of >1 element to XML");
         }
      } else {
         if (var1 instanceof Wrapper) {
            var1 = ((Wrapper)var1).unwrap();
         }

         if (var1 instanceof Node) {
            Node var3 = (Node)var1;
            return this.newXML(XmlNode.createElementFromNode(var3));
         } else {
            String var2 = ScriptRuntime.toString(var1);
            return var2.length() > 0 && var2.charAt(0) == '<' ? this.parse(var2) : this.newXML(XmlNode.createText(this.options, var2));
         }
      }
   }

   final XML newTextElementXML(XmlNode var1, XmlNode.QName var2, String var3) {
      return this.newXML(XmlNode.newElementWithText(this.options, var1, var2, var3));
   }

   XMLList newXMLList() {
      return new XMLList(this, this.globalScope, this.xmlListPrototype);
   }

   final XMLList newXMLListFrom(Object var1) {
      XMLList var2 = this.newXMLList();
      if (var1 == null || var1 instanceof Undefined) {
         return var2;
      }

      if (var1 instanceof XML) {
         XML var10 = (XML)var1;
         var2.getNodeList().add(var10);
         return var2;
      }

      if (var1 instanceof XMLList) {
         XMLList var9 = (XMLList)var1;
         var2.getNodeList().add(var9.getNodeList());
         return var2;
      }

      String var3 = ScriptRuntime.toString(var1).trim();
      if (!var3.startsWith("<>")) {
         var3 = "<>" + var3 + "</>";
      }

      var3 = "<fragment>" + var3.substring(2);
      if (!var3.endsWith("</>")) {
         throw ScriptRuntime.typeError("XML with anonymous tag missing end anonymous tag");
      }

      var3 = var3.substring(0, var3.length() - 3) + "</fragment>";
      XML var4 = this.newXMLFromJs(var3);
      XMLList var5 = var4.children();

      for (int var6 = 0; var6 < var5.getNodeList().length(); var6++) {
         var2.getNodeList().add((XML)var5.item(var6).copy());
      }

      return var2;
   }

   XmlNode.QName toNodeQName(Context var1, Object var2, Object var3) {
      String var4;
      if (var3 instanceof QName) {
         QName var5 = (QName)var3;
         var4 = var5.localName();
      } else {
         var4 = ScriptRuntime.toString(var3);
      }

      XmlNode.Namespace var6;
      if (var2 == Undefined.instance) {
         if ("*".equals(var4)) {
            var6 = null;
         } else {
            var6 = this.getDefaultNamespace(var1).getDelegate();
         }
      } else if (var2 == null) {
         var6 = null;
      } else if (var2 instanceof Namespace) {
         var6 = ((Namespace)var2).getDelegate();
      } else {
         var6 = this.namespacePrototype.constructNamespace(var2).getDelegate();
      }

      if (var4 != null && var4.equals("*")) {
         var4 = null;
      }

      return XmlNode.QName.create(var6, var4);
   }

   XmlNode.QName toNodeQName(Context var1, String var2, boolean var3) {
      XmlNode.Namespace var4 = this.getDefaultNamespace(var1).getDelegate();
      if (var2 != null && var2.equals("*")) {
         return XmlNode.QName.create(null, null);
      } else {
         return var3 ? XmlNode.QName.create(XmlNode.Namespace.GLOBAL, var2) : XmlNode.QName.create(var4, var2);
      }
   }

   XmlNode.QName toNodeQName(Context var1, Object var2, boolean var3) {
      if (var2 instanceof XMLName) {
         return ((XMLName)var2).toQname();
      }

      if (var2 instanceof QName) {
         QName var6 = (QName)var2;
         return var6.getDelegate();
      }

      if (!(var2 instanceof Boolean) && !(var2 instanceof Number) && var2 != Undefined.instance && var2 != null) {
         String var4 = null;
         if (var2 instanceof String) {
            var4 = (String)var2;
         } else {
            var4 = ScriptRuntime.toString(var2);
         }

         return this.toNodeQName(var1, var4, var3);
      } else {
         throw badXMLName(var2);
      }
   }

   @Override
   public boolean isXMLName(Context var1, Object var2) {
      return XMLName.accept(var2);
   }

   @Override
   public Object toDefaultXmlNamespace(Context var1, Object var2) {
      return this.namespacePrototype.constructNamespace(var2);
   }

   @Override
   public String escapeTextValue(Object var1) {
      return this.options.escapeTextValue(var1);
   }

   @Override
   public String escapeAttributeValue(Object var1) {
      return this.options.escapeAttributeValue(var1);
   }

   @Override
   public Ref nameRef(Context var1, Object var2, Scriptable var3, int var4) {
      if ((var4 & 2) == 0) {
         throw Kit.codeBug();
      }

      XMLName var5 = this.toAttributeName(var1, var2);
      return this.xmlPrimaryReference(var1, var5, var3);
   }

   @Override
   public Ref nameRef(Context var1, Object var2, Object var3, Scriptable var4, int var5) {
      XMLName var6 = XMLName.create(this.toNodeQName(var1, var2, var3), false, false);
      if ((var5 & 2) != 0 && !var6.isAttributeName()) {
         var6.setAttributeName();
      }

      return this.xmlPrimaryReference(var1, var6, var4);
   }
}
