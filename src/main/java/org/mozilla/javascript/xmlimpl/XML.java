package org.mozilla.javascript.xmlimpl;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Undefined;
import org.mozilla.javascript.xml.XMLObject;
import org.w3c.dom.Node;

class XML extends XMLObjectImpl {
   static final long serialVersionUID = -630969919086449092L;
   private XmlNode node;

   XML(XMLLibImpl var1, Scriptable var2, XMLObject var3, XmlNode var4) {
      super(var1, var2, var3);
      this.initialize(var4);
   }

   void initialize(XmlNode var1) {
      this.node = var1;
      this.node.setXml(this);
   }

   @Override
   final XML getXML() {
      return this;
   }

   void replaceWith(XML var1) {
      if (this.node.parent() != null) {
         this.node.replaceWith(var1.node);
      } else {
         this.initialize(var1.node);
      }
   }

   XML makeXmlFromString(XMLName var1, String var2) {
      try {
         return this.newTextElementXML(this.node, var1.toQname(), var2);
      } catch (Exception var4) {
         throw ScriptRuntime.typeError(var4.getMessage());
      }
   }

   XmlNode getAnnotation() {
      return this.node;
   }

   @Override
   public Object get(int var1, Scriptable var2) {
      return var1 == 0 ? this : Scriptable.NOT_FOUND;
   }

   @Override
   public boolean has(int var1, Scriptable var2) {
      return var1 == 0;
   }

   @Override
   public void put(int var1, Scriptable var2, Object var3) {
      throw ScriptRuntime.typeError("Assignment to indexed XML is not allowed");
   }

   @Override
   public Object[] getIds() {
      return this.isPrototype() ? new Object[0] : new Object[]{0};
   }

   @Override
   public void delete(int var1) {
      if (var1 == 0) {
         this.remove();
      }
   }

   @Override
   boolean hasXMLProperty(XMLName var1) {
      return this.getPropertyList(var1).length() > 0;
   }

   @Override
   Object getXMLProperty(XMLName var1) {
      return this.getPropertyList(var1);
   }

   XmlNode.QName getNodeQname() {
      return this.node.getQname();
   }

   XML[] getChildren() {
      if (!this.isElement()) {
         return null;
      }

      XmlNode[] var1 = this.node.getMatchingChildren(XmlNode.Filter.TRUE);
      XML[] var2 = new XML[var1.length];

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = this.toXML(var1[var3]);
      }

      return var2;
   }

   XML[] getAttributes() {
      XmlNode[] var1 = this.node.getAttributes();
      XML[] var2 = new XML[var1.length];

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = this.toXML(var1[var3]);
      }

      return var2;
   }

   XMLList getPropertyList(XMLName var1) {
      return var1.getMyValueOn(this);
   }

   @Override
   void deleteXMLProperty(XMLName var1) {
      XMLList var2 = this.getPropertyList(var1);

      for (int var3 = 0; var3 < var2.length(); var3++) {
         var2.item(var3).node.deleteMe();
      }
   }

   @Override
   void putXMLProperty(XMLName var1, Object var2) {
      if (!this.isPrototype()) {
         var1.setMyValueOn(this, var2);
      }
   }

   @Override
   boolean hasOwnProperty(XMLName var1) {
      boolean var2 = false;
      if (this.isPrototype()) {
         String var3 = var1.localName();
         var2 = 0 != this.findPrototypeId(var3);
      } else {
         var2 = this.getPropertyList(var1).length() > 0;
      }

      return var2;
   }

   @Override
   protected Object jsConstructor(Context var1, boolean var2, Object[] var3) {
      if (var3.length == 0 || var3[0] == null || var3[0] == Undefined.instance) {
         var3 = new Object[]{""};
      }

      XML var4 = this.ecmaToXml(var3[0]);
      return var2 ? var4.copy() : var4;
   }

   @Override
   public Scriptable getExtraMethodSource(Context var1) {
      if (this.hasSimpleContent()) {
         String var2 = this.toString();
         return ScriptRuntime.toObjectOrNull(var1, var2);
      } else {
         return null;
      }
   }

   void removeChild(int var1) {
      this.node.removeChild(var1);
   }

   @Override
   void normalize() {
      this.node.normalize();
   }

   private XML toXML(XmlNode var1) {
      if (var1.getXml() == null) {
         var1.setXml(this.newXML(var1));
      }

      return var1.getXml();
   }

   void setAttribute(XMLName var1, Object var2) {
      if (!this.isElement()) {
         throw new IllegalStateException("Can only set attributes on elements.");
      }

      if (var1.uri() == null && var1.localName().equals("*")) {
         throw ScriptRuntime.typeError("@* assignment not supported.");
      }

      this.node.setAttribute(var1.toQname(), ScriptRuntime.toString(var2));
   }

   void remove() {
      this.node.deleteMe();
   }

   @Override
   void addMatches(XMLList var1, XMLName var2) {
      var2.addMatches(var1, this);
   }

   @Override
   XMLList elements(XMLName var1) {
      XMLList var2 = this.newXMLList();
      var2.setTargets(this, var1.toQname());
      XmlNode[] var3 = this.node.getMatchingChildren(XmlNode.Filter.ELEMENT);

      for (int var4 = 0; var4 < var3.length; var4++) {
         if (var1.matches(this.toXML(var3[var4]))) {
            var2.addToList(this.toXML(var3[var4]));
         }
      }

      return var2;
   }

   @Override
   XMLList child(XMLName var1) {
      XMLList var2 = this.newXMLList();
      XmlNode[] var3 = this.node.getMatchingChildren(XmlNode.Filter.ELEMENT);

      for (int var4 = 0; var4 < var3.length; var4++) {
         if (var1.matchesElement(var3[var4].getQname())) {
            var2.addToList(this.toXML(var3[var4]));
         }
      }

      var2.setTargets(this, var1.toQname());
      return var2;
   }

   XML replace(XMLName var1, Object var2) {
      this.putXMLProperty(var1, var2);
      return this;
   }

   @Override
   XMLList children() {
      XMLList var1 = this.newXMLList();
      XMLName var2 = XMLName.formStar();
      var1.setTargets(this, var2.toQname());
      XmlNode[] var3 = this.node.getMatchingChildren(XmlNode.Filter.TRUE);

      for (int var4 = 0; var4 < var3.length; var4++) {
         var1.addToList(this.toXML(var3[var4]));
      }

      return var1;
   }

   @Override
   XMLList child(int var1) {
      XMLList var2 = this.newXMLList();
      var2.setTargets(this, null);
      if (var1 >= 0 && var1 < this.node.getChildCount()) {
         var2.addToList(this.getXmlChild(var1));
      }

      return var2;
   }

   XML getXmlChild(int var1) {
      XmlNode var2 = this.node.getChild(var1);
      if (var2.getXml() == null) {
         var2.setXml(this.newXML(var2));
      }

      return var2.getXml();
   }

   XML getLastXmlChild() {
      int var1 = this.node.getChildCount() - 1;
      return var1 < 0 ? null : this.getXmlChild(var1);
   }

   int childIndex() {
      return this.node.getChildIndex();
   }

   @Override
   boolean contains(Object var1) {
      return var1 instanceof XML ? this.equivalentXml(var1) : false;
   }

   @Override
   boolean equivalentXml(Object var1) {
      boolean var2 = false;
      if (var1 instanceof XML) {
         return this.node.toXmlString(this.getProcessor()).equals(((XML)var1).node.toXmlString(this.getProcessor()));
      }

      if (var1 instanceof XMLList) {
         XMLList var3 = (XMLList)var1;
         if (var3.length() == 1) {
            var2 = this.equivalentXml(var3.getXML());
         }
      } else if (this.hasSimpleContent()) {
         String var4 = ScriptRuntime.toString(var1);
         var2 = this.toString().equals(var4);
      }

      return var2;
   }

   @Override
   XMLObjectImpl copy() {
      return this.newXML(this.node.copy());
   }

   @Override
   boolean hasSimpleContent() {
      if (this.isComment() || this.isProcessingInstruction()) {
         return false;
      } else {
         return !this.isText() && !this.node.isAttributeType() ? !this.node.hasChildElement() : true;
      }
   }

   @Override
   boolean hasComplexContent() {
      return !this.hasSimpleContent();
   }

   @Override
   int length() {
      return 1;
   }

   boolean is(XML var1) {
      return this.node.isSameNode(var1.node);
   }

   Object nodeKind() {
      return this.ecmaClass();
   }

   @Override
   Object parent() {
      XmlNode var1 = this.node.parent();
      return var1 == null ? null : this.newXML(this.node.parent());
   }

   @Override
   boolean propertyIsEnumerable(Object var1) {
      boolean var2;
      if (var1 instanceof Integer) {
         var2 = (Integer)var1 == 0;
      } else if (var1 instanceof Number) {
         double var3 = ((Number)var1).doubleValue();
         var2 = var3 == 0.0 && 1.0 / var3 > 0.0;
      } else {
         var2 = ScriptRuntime.toString(var1).equals("0");
      }

      return var2;
   }

   @Override
   Object valueOf() {
      return this;
   }

   @Override
   XMLList comments() {
      XMLList var1 = this.newXMLList();
      this.node.addMatchingChildren(var1, XmlNode.Filter.COMMENT);
      return var1;
   }

   @Override
   XMLList text() {
      XMLList var1 = this.newXMLList();
      this.node.addMatchingChildren(var1, XmlNode.Filter.TEXT);
      return var1;
   }

   @Override
   XMLList processingInstructions(XMLName var1) {
      XMLList var2 = this.newXMLList();
      this.node.addMatchingChildren(var2, XmlNode.Filter.PROCESSING_INSTRUCTION(var1));
      return var2;
   }

   private XmlNode[] getNodesForInsert(Object var1) {
      if (var1 instanceof XML) {
         return new XmlNode[]{((XML)var1).node};
      }

      if (!(var1 instanceof XMLList)) {
         return new XmlNode[]{XmlNode.createText(this.getProcessor(), ScriptRuntime.toString(var1))};
      }

      XMLList var2 = (XMLList)var1;
      XmlNode[] var3 = new XmlNode[var2.length()];

      for (int var4 = 0; var4 < var2.length(); var4++) {
         var3[var4] = var2.item(var4).node;
      }

      return var3;
   }

   XML replace(int var1, Object var2) {
      XMLList var3 = this.child(var1);
      if (var3.length() > 0) {
         XML var4 = var3.item(0);
         this.insertChildAfter(var4, var2);
         this.removeChild(var1);
      }

      return this;
   }

   XML prependChild(Object var1) {
      if (this.node.isParentType()) {
         this.node.insertChildrenAt(0, this.getNodesForInsert(var1));
      }

      return this;
   }

   XML appendChild(Object var1) {
      if (this.node.isParentType()) {
         XmlNode[] var2 = this.getNodesForInsert(var1);
         this.node.insertChildrenAt(this.node.getChildCount(), var2);
      }

      return this;
   }

   private int getChildIndexOf(XML var1) {
      for (int var2 = 0; var2 < this.node.getChildCount(); var2++) {
         if (this.node.getChild(var2).isSameNode(var1.node)) {
            return var2;
         }
      }

      return -1;
   }

   XML insertChildBefore(XML var1, Object var2) {
      if (var1 == null) {
         this.appendChild(var2);
      } else {
         XmlNode[] var3 = this.getNodesForInsert(var2);
         int var4 = this.getChildIndexOf(var1);
         if (var4 != -1) {
            this.node.insertChildrenAt(var4, var3);
         }
      }

      return this;
   }

   XML insertChildAfter(XML var1, Object var2) {
      if (var1 == null) {
         this.prependChild(var2);
      } else {
         XmlNode[] var3 = this.getNodesForInsert(var2);
         int var4 = this.getChildIndexOf(var1);
         if (var4 != -1) {
            this.node.insertChildrenAt(var4 + 1, var3);
         }
      }

      return this;
   }

   XML setChildren(Object var1) {
      if (!this.isElement()) {
         return this;
      }

      while (this.node.getChildCount() > 0) {
         this.node.removeChild(0);
      }

      XmlNode[] var2 = this.getNodesForInsert(var1);
      this.node.insertChildrenAt(0, var2);
      return this;
   }

   private void addInScopeNamespace(Namespace var1) {
      if (this.isElement()) {
         if (var1.prefix() != null) {
            if (var1.prefix().length() != 0 || var1.uri().length() != 0) {
               if (this.node.getQname().getNamespace().getPrefix().equals(var1.prefix())) {
                  this.node.invalidateNamespacePrefix();
               }

               this.node.declareNamespace(var1.prefix(), var1.uri());
            }
         }
      }
   }

   Namespace[] inScopeNamespaces() {
      XmlNode.Namespace[] var1 = this.node.getInScopeNamespaces();
      return this.createNamespaces(var1);
   }

   private XmlNode.Namespace adapt(Namespace var1) {
      return var1.prefix() == null ? XmlNode.Namespace.create(var1.uri()) : XmlNode.Namespace.create(var1.prefix(), var1.uri());
   }

   XML removeNamespace(Namespace var1) {
      if (!this.isElement()) {
         return this;
      }

      this.node.removeNamespace(this.adapt(var1));
      return this;
   }

   XML addNamespace(Namespace var1) {
      this.addInScopeNamespace(var1);
      return this;
   }

   QName name() {
      if (this.isText() || this.isComment()) {
         return null;
      } else {
         return this.isProcessingInstruction() ? this.newQName("", this.node.getQname().getLocalName(), null) : this.newQName(this.node.getQname());
      }
   }

   Namespace[] namespaceDeclarations() {
      XmlNode.Namespace[] var1 = this.node.getNamespaceDeclarations();
      return this.createNamespaces(var1);
   }

   Namespace namespace(String var1) {
      return var1 == null ? this.createNamespace(this.node.getNamespaceDeclaration()) : this.createNamespace(this.node.getNamespaceDeclaration(var1));
   }

   String localName() {
      return this.name() == null ? null : this.name().localName();
   }

   void setLocalName(String var1) {
      if (!this.isText() && !this.isComment()) {
         this.node.setLocalName(var1);
      }
   }

   void setName(QName var1) {
      if (!this.isText() && !this.isComment()) {
         if (this.isProcessingInstruction()) {
            this.node.setLocalName(var1.localName());
         } else {
            this.node.renameNode(var1.getDelegate());
         }
      }
   }

   void setNamespace(Namespace var1) {
      if (!this.isText() && !this.isComment() && !this.isProcessingInstruction()) {
         this.setName(this.newQName(var1.uri(), this.localName(), var1.prefix()));
      }
   }

   final String ecmaClass() {
      if (this.node.isTextType()) {
         return "text";
      } else if (this.node.isAttributeType()) {
         return "attribute";
      } else if (this.node.isCommentType()) {
         return "comment";
      } else if (this.node.isProcessingInstructionType()) {
         return "processing-instruction";
      } else if (this.node.isElementType()) {
         return "element";
      } else {
         throw new RuntimeException("Unrecognized type: " + this.node);
      }
   }

   @Override
   public String getClassName() {
      return "XML";
   }

   private String ecmaValue() {
      return this.node.ecmaValue();
   }

   private String ecmaToString() {
      if (!this.isAttribute() && !this.isText()) {
         if (this.hasSimpleContent()) {
            StringBuilder var1 = new StringBuilder();

            for (int var2 = 0; var2 < this.node.getChildCount(); var2++) {
               XmlNode var3 = this.node.getChild(var2);
               if (!var3.isProcessingInstructionType() && !var3.isCommentType()) {
                  XML var4 = new XML(this.getLib(), this.getParentScope(), (XMLObject)this.getPrototype(), var3);
                  var1.append(var4.toString());
               }
            }

            return var1.toString();
         } else {
            return this.toXMLString();
         }
      } else {
         return this.ecmaValue();
      }
   }

   @Override
   public String toString() {
      return this.ecmaToString();
   }

   @Override
   String toSource(int var1) {
      return this.toXMLString();
   }

   @Override
   String toXMLString() {
      return this.node.ecmaToXMLString(this.getProcessor());
   }

   final boolean isAttribute() {
      return this.node.isAttributeType();
   }

   final boolean isComment() {
      return this.node.isCommentType();
   }

   final boolean isText() {
      return this.node.isTextType();
   }

   final boolean isElement() {
      return this.node.isElementType();
   }

   final boolean isProcessingInstruction() {
      return this.node.isProcessingInstructionType();
   }

   Node toDomNode() {
      return this.node.toDomNode();
   }
}
