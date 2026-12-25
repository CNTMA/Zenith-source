package org.mozilla.javascript.xmlimpl;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.mozilla.javascript.Undefined;
import org.w3c.dom.Attr;
import org.w3c.dom.Comment;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.ProcessingInstruction;
import org.w3c.dom.Text;
import org.w3c.dom.UserDataHandler;
import org.xml.sax.SAXException;

class XmlNode implements Serializable {
   private static final long serialVersionUID = 1L;
   private static final String XML_NAMESPACES_NAMESPACE_URI = "http://www.w3.org/2000/xmlns/";
   private static final String USER_DATA_XMLNODE_KEY = XmlNode.class.getName();
   private static final boolean DOM_LEVEL_3 = true;
   private UserDataHandler events = new XmlNode.XmlNodeUserDataHandler();
   private Node dom;
   private XML xml;

   private static XmlNode getUserData(Node var0) {
      return (XmlNode)var0.getUserData(USER_DATA_XMLNODE_KEY);
   }

   private static void setUserData(Node var0, XmlNode var1) {
      var0.setUserData(USER_DATA_XMLNODE_KEY, var1, var1.events);
   }

   private static XmlNode createImpl(Node var0) {
      if (var0 instanceof Document) {
         throw new IllegalArgumentException();
      }

      XmlNode var1 = null;
      if (getUserData(var0) == null) {
         var1 = new XmlNode();
         var1.dom = var0;
         setUserData(var0, var1);
      } else {
         var1 = getUserData(var0);
      }

      return var1;
   }

   static XmlNode newElementWithText(XmlProcessor var0, XmlNode var1, XmlNode.QName var2, String var3) {
      if (var1 instanceof Document) {
         throw new IllegalArgumentException("Cannot use Document node as reference");
      }

      Document var4 = null;
      if (var1 != null) {
         var4 = var1.dom.getOwnerDocument();
      } else {
         var4 = var0.newDocument();
      }

      Node var5 = var1 != null ? var1.dom : null;
      XmlNode.Namespace var6 = var2.getNamespace();
      Element var7 = var6 != null && var6.getUri().length() != 0
         ? var4.createElementNS(var6.getUri(), var2.qualify(var5))
         : var4.createElementNS(null, var2.getLocalName());
      if (var3 != null) {
         var7.appendChild(var4.createTextNode(var3));
      }

      return createImpl(var7);
   }

   static XmlNode createText(XmlProcessor var0, String var1) {
      return createImpl(var0.newDocument().createTextNode(var1));
   }

   static XmlNode createElementFromNode(Node var0) {
      if (var0 instanceof Document) {
         var0 = ((Document)var0).getDocumentElement();
      }

      return createImpl(var0);
   }

   static XmlNode createElement(XmlProcessor var0, String var1, String var2) throws SAXException {
      return createImpl(var0.toXml(var1, var2));
   }

   static XmlNode createEmpty(XmlProcessor var0) {
      return createText(var0, "");
   }

   private static XmlNode copy(XmlNode var0) {
      return createImpl(var0.dom.cloneNode(true));
   }

   private XmlNode() {
   }

   String debug() {
      XmlProcessor var1 = new XmlProcessor();
      var1.setIgnoreComments(false);
      var1.setIgnoreProcessingInstructions(false);
      var1.setIgnoreWhitespace(false);
      var1.setPrettyPrinting(false);
      return var1.ecmaToXmlString(this.dom);
   }

   @Override
   public String toString() {
      return "XmlNode: type=" + this.dom.getNodeType() + " dom=" + this.dom.toString();
   }

   XML getXml() {
      return this.xml;
   }

   void setXml(XML var1) {
      this.xml = var1;
   }

   int getChildCount() {
      return this.dom.getChildNodes().getLength();
   }

   XmlNode parent() {
      Node var1 = this.dom.getParentNode();
      if (var1 instanceof Document) {
         return null;
      } else {
         return var1 == null ? null : createImpl(var1);
      }
   }

   int getChildIndex() {
      if (this.isAttributeType()) {
         return -1;
      }

      if (this.parent() == null) {
         return -1;
      }

      NodeList var1 = this.dom.getParentNode().getChildNodes();

      for (int var2 = 0; var2 < var1.getLength(); var2++) {
         if (var1.item(var2) == this.dom) {
            return var2;
         }
      }

      throw new RuntimeException("Unreachable.");
   }

   void removeChild(int var1) {
      this.dom.removeChild(this.dom.getChildNodes().item(var1));
   }

   String toXmlString(XmlProcessor var1) {
      return var1.ecmaToXmlString(this.dom);
   }

   String ecmaValue() {
      if (this.isTextType()) {
         return ((Text)this.dom).getData();
      } else if (this.isAttributeType()) {
         return ((Attr)this.dom).getValue();
      } else if (this.isProcessingInstructionType()) {
         return ((ProcessingInstruction)this.dom).getData();
      } else if (this.isCommentType()) {
         return ((Comment)this.dom).getNodeValue();
      } else if (this.isElementType()) {
         throw new RuntimeException("Unimplemented ecmaValue() for elements.");
      } else {
         throw new RuntimeException("Unimplemented for node " + this.dom);
      }
   }

   void deleteMe() {
      if (this.dom instanceof Attr) {
         Attr var1 = (Attr)this.dom;
         var1.getOwnerElement().getAttributes().removeNamedItemNS(var1.getNamespaceURI(), var1.getLocalName());
      } else if (this.dom.getParentNode() != null) {
         this.dom.getParentNode().removeChild(this.dom);
      }
   }

   void normalize() {
      this.dom.normalize();
   }

   void insertChildAt(int var1, XmlNode var2) {
      Node var3 = this.dom;
      Node var4 = var3.getOwnerDocument().importNode(var2.dom, true);
      if (var3.getChildNodes().getLength() < var1) {
         throw new IllegalArgumentException("index=" + var1 + " length=" + var3.getChildNodes().getLength());
      }

      if (var3.getChildNodes().getLength() == var1) {
         var3.appendChild(var4);
      } else {
         var3.insertBefore(var4, var3.getChildNodes().item(var1));
      }
   }

   void insertChildrenAt(int var1, XmlNode[] var2) {
      for (int var3 = 0; var3 < var2.length; var3++) {
         this.insertChildAt(var1 + var3, var2[var3]);
      }
   }

   XmlNode getChild(int var1) {
      Node var2 = this.dom.getChildNodes().item(var1);
      return createImpl(var2);
   }

   boolean hasChildElement() {
      NodeList var1 = this.dom.getChildNodes();

      for (int var2 = 0; var2 < var1.getLength(); var2++) {
         if (var1.item(var2).getNodeType() == 1) {
            return true;
         }
      }

      return false;
   }

   boolean isSameNode(XmlNode var1) {
      return this.dom == var1.dom;
   }

   private String toUri(String var1) {
      return var1 == null ? "" : var1;
   }

   private void addNamespaces(XmlNode.Namespaces var1, Element var2) {
      if (var2 == null) {
         throw new RuntimeException("element must not be null");
      }

      String var3 = this.toUri(var2.lookupNamespaceURI(null));
      String var4 = "";
      if (var2.getParentNode() != null) {
         var4 = this.toUri(var2.getParentNode().lookupNamespaceURI(null));
      }

      if (!var3.equals(var4) || !(var2.getParentNode() instanceof Element)) {
         var1.declare(XmlNode.Namespace.create("", var3));
      }

      NamedNodeMap var5 = var2.getAttributes();

      for (int var6 = 0; var6 < var5.getLength(); var6++) {
         Attr var7 = (Attr)var5.item(var6);
         if (var7.getPrefix() != null && var7.getPrefix().equals("xmlns")) {
            var1.declare(XmlNode.Namespace.create(var7.getLocalName(), var7.getValue()));
         }
      }
   }

   private XmlNode.Namespaces getAllNamespaces() {
      XmlNode.Namespaces var1 = new XmlNode.Namespaces();
      Node var2 = this.dom;
      if (var2 instanceof Attr) {
         var2 = ((Attr)var2).getOwnerElement();
      }

      for (; var2 != null; var2 = var2.getParentNode()) {
         if (var2 instanceof Element) {
            this.addNamespaces(var1, (Element)var2);
         }
      }

      var1.declare(XmlNode.Namespace.create("", ""));
      return var1;
   }

   XmlNode.Namespace[] getInScopeNamespaces() {
      XmlNode.Namespaces var1 = this.getAllNamespaces();
      return var1.getNamespaces();
   }

   XmlNode.Namespace[] getNamespaceDeclarations() {
      if (this.dom instanceof Element) {
         XmlNode.Namespaces var1 = new XmlNode.Namespaces();
         this.addNamespaces(var1, (Element)this.dom);
         return var1.getNamespaces();
      } else {
         return new XmlNode.Namespace[0];
      }
   }

   XmlNode.Namespace getNamespaceDeclaration(String var1) {
      if (var1.equals("") && this.dom instanceof Attr) {
         return XmlNode.Namespace.create("", "");
      }

      XmlNode.Namespaces var2 = this.getAllNamespaces();
      return var2.getNamespace(var1);
   }

   XmlNode.Namespace getNamespaceDeclaration() {
      return this.dom.getPrefix() == null ? this.getNamespaceDeclaration("") : this.getNamespaceDeclaration(this.dom.getPrefix());
   }

   final XmlNode copy() {
      return copy(this);
   }

   final boolean isParentType() {
      return this.isElementType();
   }

   final boolean isTextType() {
      return this.dom.getNodeType() == 3 || this.dom.getNodeType() == 4;
   }

   final boolean isAttributeType() {
      return this.dom.getNodeType() == 2;
   }

   final boolean isProcessingInstructionType() {
      return this.dom.getNodeType() == 7;
   }

   final boolean isCommentType() {
      return this.dom.getNodeType() == 8;
   }

   final boolean isElementType() {
      return this.dom.getNodeType() == 1;
   }

   final void renameNode(XmlNode.QName var1) {
      this.dom = this.dom.getOwnerDocument().renameNode(this.dom, var1.getNamespace().getUri(), var1.qualify(this.dom));
   }

   void invalidateNamespacePrefix() {
      if (!(this.dom instanceof Element)) {
         throw new IllegalStateException();
      }

      String var1 = this.dom.getPrefix();
      XmlNode.QName var2 = XmlNode.QName.create(this.dom.getNamespaceURI(), this.dom.getLocalName(), null);
      this.renameNode(var2);
      NamedNodeMap var3 = this.dom.getAttributes();

      for (int var4 = 0; var4 < var3.getLength(); var4++) {
         if (var3.item(var4).getPrefix().equals(var1)) {
            createImpl(var3.item(var4)).renameNode(XmlNode.QName.create(var3.item(var4).getNamespaceURI(), var3.item(var4).getLocalName(), null));
         }
      }
   }

   private void declareNamespace(Element var1, String var2, String var3) {
      if (var2.length() > 0) {
         var1.setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns:" + var2, var3);
      } else {
         var1.setAttribute("xmlns", var3);
      }
   }

   void declareNamespace(String var1, String var2) {
      if (!(this.dom instanceof Element)) {
         throw new IllegalStateException();
      }

      if (this.dom.lookupNamespaceURI(var2) == null || !this.dom.lookupNamespaceURI(var2).equals(var1)) {
         Element var3 = (Element)this.dom;
         this.declareNamespace(var3, var1, var2);
      }
   }

   private XmlNode.Namespace getDefaultNamespace() {
      String var1 = "";
      String var2 = this.dom.lookupNamespaceURI(null) == null ? "" : this.dom.lookupNamespaceURI(null);
      return XmlNode.Namespace.create(var1, var2);
   }

   private String getExistingPrefixFor(XmlNode.Namespace var1) {
      return this.getDefaultNamespace().getUri().equals(var1.getUri()) ? "" : this.dom.lookupPrefix(var1.getUri());
   }

   private XmlNode.Namespace getNodeNamespace() {
      String var1 = this.dom.getNamespaceURI();
      String var2 = this.dom.getPrefix();
      if (var1 == null) {
         var1 = "";
      }

      if (var2 == null) {
         var2 = "";
      }

      return XmlNode.Namespace.create(var2, var1);
   }

   XmlNode.Namespace getNamespace() {
      return this.getNodeNamespace();
   }

   void removeNamespace(XmlNode.Namespace var1) {
      XmlNode.Namespace var2 = this.getNodeNamespace();
      if (!var1.is(var2)) {
         NamedNodeMap var3 = this.dom.getAttributes();

         for (int var4 = 0; var4 < var3.getLength(); var4++) {
            XmlNode var5 = createImpl(var3.item(var4));
            if (var1.is(var5.getNodeNamespace())) {
               return;
            }
         }

         String var6 = this.getExistingPrefixFor(var1);
         if (var6 != null) {
            if (var1.isUnspecifiedPrefix()) {
               this.declareNamespace(var6, this.getDefaultNamespace().getUri());
            } else if (var6.equals(var1.getPrefix())) {
               this.declareNamespace(var6, this.getDefaultNamespace().getUri());
            }
         }
      }
   }

   private void setProcessingInstructionName(String var1) {
      ProcessingInstruction var2 = (ProcessingInstruction)this.dom;
      var2.getParentNode().replaceChild(var2, var2.getOwnerDocument().createProcessingInstruction(var1, var2.getData()));
   }

   final void setLocalName(String var1) {
      if (this.dom instanceof ProcessingInstruction) {
         this.setProcessingInstructionName(var1);
      } else {
         String var2 = this.dom.getPrefix();
         if (var2 == null) {
            var2 = "";
         }

         this.dom = this.dom.getOwnerDocument().renameNode(this.dom, this.dom.getNamespaceURI(), XmlNode.QName.qualify(var2, var1));
      }
   }

   final XmlNode.QName getQname() {
      String var1 = this.dom.getNamespaceURI() == null ? "" : this.dom.getNamespaceURI();
      String var2 = this.dom.getPrefix() == null ? "" : this.dom.getPrefix();
      return XmlNode.QName.create(var1, this.dom.getLocalName(), var2);
   }

   void addMatchingChildren(XMLList var1, XmlNode.Filter var2) {
      Node var3 = this.dom;
      NodeList var4 = var3.getChildNodes();

      for (int var5 = 0; var5 < var4.getLength(); var5++) {
         Node var6 = var4.item(var5);
         XmlNode var7 = createImpl(var6);
         if (var2.accept(var6)) {
            var1.addToList(var7);
         }
      }
   }

   XmlNode[] getMatchingChildren(XmlNode.Filter var1) {
      ArrayList var2 = new ArrayList();
      NodeList var3 = this.dom.getChildNodes();

      for (int var4 = 0; var4 < var3.getLength(); var4++) {
         Node var5 = var3.item(var4);
         if (var1.accept(var5)) {
            var2.add(createImpl(var5));
         }
      }

      return var2.toArray(new XmlNode[var2.size()]);
   }

   XmlNode[] getAttributes() {
      NamedNodeMap var1 = this.dom.getAttributes();
      if (var1 == null) {
         throw new IllegalStateException("Must be element.");
      }

      XmlNode[] var2 = new XmlNode[var1.getLength()];

      for (int var3 = 0; var3 < var1.getLength(); var3++) {
         var2[var3] = createImpl(var1.item(var3));
      }

      return var2;
   }

   String getAttributeValue() {
      return ((Attr)this.dom).getValue();
   }

   void setAttribute(XmlNode.QName var1, String var2) {
      if (!(this.dom instanceof Element)) {
         throw new IllegalStateException("Can only set attribute on elements.");
      }

      var1.setAttribute((Element)this.dom, var2);
   }

   void replaceWith(XmlNode var1) {
      Node var2 = this.dom.getOwnerDocument().importNode(var1.dom, true);
      this.dom.getParentNode().replaceChild(var2, this.dom);
   }

   String ecmaToXMLString(XmlProcessor var1) {
      if (!this.isElementType()) {
         return var1.ecmaToXmlString(this.dom);
      }

      Element var2 = (Element)this.dom.cloneNode(true);
      XmlNode.Namespace[] var3 = this.getInScopeNamespaces();

      for (int var4 = 0; var4 < var3.length; var4++) {
         this.declareNamespace(var2, var3[var4].getPrefix(), var3[var4].getUri());
      }

      return var1.ecmaToXmlString(var2);
   }

   Node toDomNode() {
      return this.dom;
   }

   abstract static class Filter {
      static final XmlNode.Filter COMMENT = new XmlNode.Filter() {
         @Override
         boolean accept(Node var1) {
            return var1.getNodeType() == 8;
         }
      };
      static final XmlNode.Filter TEXT = new XmlNode.Filter() {
         @Override
         boolean accept(Node var1) {
            return var1.getNodeType() == 3;
         }
      };
      static XmlNode.Filter ELEMENT = new XmlNode.Filter() {
         @Override
         boolean accept(Node var1) {
            return var1.getNodeType() == 1;
         }
      };
      static XmlNode.Filter TRUE = new XmlNode.Filter() {
         @Override
         boolean accept(Node var1) {
            return true;
         }
      };

      static XmlNode.Filter PROCESSING_INSTRUCTION(final XMLName var0) {
         return new XmlNode.Filter() {
            @Override
            boolean accept(Node var1) {
               if (var1.getNodeType() == 7) {
                  ProcessingInstruction var2 = (ProcessingInstruction)var1;
                  return var0.matchesLocalName(var2.getTarget());
               } else {
                  return false;
               }
            }
         };
      }

      abstract boolean accept(Node var1);
   }

   static class InternalList implements Serializable {
      private static final long serialVersionUID = -3633151157292048978L;
      private List<XmlNode> list = new ArrayList<>();

      private void _add(XmlNode var1) {
         this.list.add(var1);
      }

      XmlNode item(int var1) {
         return this.list.get(var1);
      }

      void remove(int var1) {
         this.list.remove(var1);
      }

      void add(XmlNode.InternalList var1) {
         for (int var2 = 0; var2 < var1.length(); var2++) {
            this._add(var1.item(var2));
         }
      }

      void add(XmlNode.InternalList var1, int var2, int var3) {
         for (int var4 = var2; var4 < var3; var4++) {
            this._add(var1.item(var4));
         }
      }

      void add(XmlNode var1) {
         this._add(var1);
      }

      void add(XML var1) {
         this._add(var1.getAnnotation());
      }

      void addToList(Object var1) {
         if (!(var1 instanceof Undefined)) {
            if (var1 instanceof XMLList) {
               XMLList var2 = (XMLList)var1;

               for (int var3 = 0; var3 < var2.length(); var3++) {
                  this._add(var2.item(var3).getAnnotation());
               }
            } else if (var1 instanceof XML) {
               this._add(((XML)var1).getAnnotation());
            } else if (var1 instanceof XmlNode) {
               this._add((XmlNode)var1);
            }
         }
      }

      int length() {
         return this.list.size();
      }
   }

   static class Namespace implements Serializable {
      private static final long serialVersionUID = 4073904386884677090L;
      static final XmlNode.Namespace GLOBAL = create("", "");
      private String prefix;
      private String uri;

      static XmlNode.Namespace create(String var0, String var1) {
         if (var0 == null) {
            throw new IllegalArgumentException("Empty string represents default namespace prefix");
         }

         if (var1 == null) {
            throw new IllegalArgumentException("Namespace may not lack a URI");
         }

         XmlNode.Namespace var2 = new XmlNode.Namespace();
         var2.prefix = var0;
         var2.uri = var1;
         return var2;
      }

      static XmlNode.Namespace create(String var0) {
         XmlNode.Namespace var1 = new XmlNode.Namespace();
         var1.uri = var0;
         if (var0 == null || var0.length() == 0) {
            var1.prefix = "";
         }

         return var1;
      }

      private Namespace() {
      }

      @Override
      public String toString() {
         return this.prefix == null ? "XmlNode.Namespace [" + this.uri + "]" : "XmlNode.Namespace [" + this.prefix + "{" + this.uri + "}]";
      }

      boolean isUnspecifiedPrefix() {
         return this.prefix == null;
      }

      boolean is(XmlNode.Namespace var1) {
         return this.prefix != null && var1.prefix != null && this.prefix.equals(var1.prefix) && this.uri.equals(var1.uri);
      }

      boolean isEmpty() {
         return this.prefix != null && this.prefix.equals("") && this.uri.equals("");
      }

      boolean isDefault() {
         return this.prefix != null && this.prefix.equals("");
      }

      boolean isGlobal() {
         return this.uri != null && this.uri.equals("");
      }

      private void setPrefix(String var1) {
         if (var1 == null) {
            throw new IllegalArgumentException();
         }

         this.prefix = var1;
      }

      String getPrefix() {
         return this.prefix;
      }

      String getUri() {
         return this.uri;
      }
   }

   private static class Namespaces {
      private Map<String, String> map = new HashMap<>();
      private Map<String, String> uriToPrefix = new HashMap<>();

      Namespaces() {
      }

      void declare(XmlNode.Namespace var1) {
         if (this.map.get(var1.prefix) == null) {
            this.map.put(var1.prefix, var1.uri);
         }

         if (this.uriToPrefix.get(var1.uri) == null) {
            this.uriToPrefix.put(var1.uri, var1.prefix);
         }
      }

      XmlNode.Namespace getNamespaceByUri(String var1) {
         return this.uriToPrefix.get(var1) == null ? null : XmlNode.Namespace.create(var1, this.uriToPrefix.get(var1));
      }

      XmlNode.Namespace getNamespace(String var1) {
         return this.map.get(var1) == null ? null : XmlNode.Namespace.create(var1, this.map.get(var1));
      }

      XmlNode.Namespace[] getNamespaces() {
         ArrayList var1 = new ArrayList();

         for (Entry var3 : this.map.entrySet()) {
            XmlNode.Namespace var4 = XmlNode.Namespace.create((String)var3.getKey(), (String)var3.getValue());
            if (!var4.isEmpty()) {
               var1.add(var4);
            }
         }

         return var1.toArray(new XmlNode.Namespace[var1.size()]);
      }
   }

   static class QName implements Serializable {
      private static final long serialVersionUID = -6587069811691451077L;
      private XmlNode.Namespace namespace;
      private String localName;

      static XmlNode.QName create(XmlNode.Namespace var0, String var1) {
         if (var1 != null && var1.equals("*")) {
            throw new RuntimeException("* is not valid localName");
         }

         XmlNode.QName var2 = new XmlNode.QName();
         var2.namespace = var0;
         var2.localName = var1;
         return var2;
      }

      @Deprecated
      static XmlNode.QName create(String var0, String var1, String var2) {
         return create(XmlNode.Namespace.create(var2, var0), var1);
      }

      static String qualify(String var0, String var1) {
         if (var0 == null) {
            throw new IllegalArgumentException("prefix must not be null");
         } else {
            return var0.length() > 0 ? var0 + ":" + var1 : var1;
         }
      }

      private QName() {
      }

      @Override
      public String toString() {
         return "XmlNode.QName [" + this.localName + "," + this.namespace + "]";
      }

      private boolean equals(String var1, String var2) {
         if (var1 == null && var2 == null) {
            return true;
         } else {
            return var1 != null && var2 != null ? var1.equals(var2) : false;
         }
      }

      private boolean namespacesEqual(XmlNode.Namespace var1, XmlNode.Namespace var2) {
         if (var1 == null && var2 == null) {
            return true;
         } else {
            return var1 != null && var2 != null ? this.equals(var1.getUri(), var2.getUri()) : false;
         }
      }

      final boolean equals(XmlNode.QName var1) {
         return !this.namespacesEqual(this.namespace, var1.namespace) ? false : this.equals(this.localName, var1.localName);
      }

      @Override
      public boolean equals(Object var1) {
         return !(var1 instanceof XmlNode.QName) ? false : this.equals((XmlNode.QName)var1);
      }

      @Override
      public int hashCode() {
         return this.localName == null ? 0 : this.localName.hashCode();
      }

      void lookupPrefix(Node var1) {
         if (var1 == null) {
            throw new IllegalArgumentException("node must not be null");
         }

         String var2 = var1.lookupPrefix(this.namespace.getUri());
         if (var2 == null) {
            String var3 = var1.lookupNamespaceURI(null);
            if (var3 == null) {
               var3 = "";
            }

            String var4 = this.namespace.getUri();
            if (var4.equals(var3)) {
               var2 = "";
            }
         }

         int var7 = 0;

         while (var2 == null) {
            String var8 = "e4x_" + var7++;
            String var5 = var1.lookupNamespaceURI(var8);
            if (var5 == null) {
               var2 = var8;
               Node var6 = var1;

               while (var6.getParentNode() != null && var6.getParentNode() instanceof Element) {
                  var6 = var6.getParentNode();
               }

               ((Element)var6).setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns:" + var2, this.namespace.getUri());
            }
         }

         this.namespace.setPrefix(var2);
      }

      String qualify(Node var1) {
         if (this.namespace.getPrefix() == null) {
            if (var1 != null) {
               this.lookupPrefix(var1);
            } else {
               this.namespace.setPrefix("");
            }
         }

         return qualify(this.namespace.getPrefix(), this.localName);
      }

      void setAttribute(Element var1, String var2) {
         if (this.namespace.getPrefix() == null) {
            this.lookupPrefix(var1);
         }

         var1.setAttributeNS(this.namespace.getUri(), qualify(this.namespace.getPrefix(), this.localName), var2);
      }

      XmlNode.Namespace getNamespace() {
         return this.namespace;
      }

      String getLocalName() {
         return this.localName;
      }
   }

   static class XmlNodeUserDataHandler implements Serializable, UserDataHandler {
      private static final long serialVersionUID = 4666895518900769588L;

      @Override
      public void handle(short var1, String var2, Object var3, Node var4, Node var5) {
      }
   }
}
