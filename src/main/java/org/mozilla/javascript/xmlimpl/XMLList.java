package org.mozilla.javascript.xmlimpl;

import java.util.ArrayList;
import org.mozilla.javascript.Callable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Undefined;
import org.mozilla.javascript.xml.XMLObject;

class XMLList extends XMLObjectImpl implements Function {
   static final long serialVersionUID = -4543618751670781135L;
   private XmlNode.InternalList _annos;
   private XMLObjectImpl targetObject = null;
   private XmlNode.QName targetProperty = null;

   XMLList(XMLLibImpl var1, Scriptable var2, XMLObject var3) {
      super(var1, var2, var3);
      this._annos = new XmlNode.InternalList();
   }

   XmlNode.InternalList getNodeList() {
      return this._annos;
   }

   void setTargets(XMLObjectImpl var1, XmlNode.QName var2) {
      this.targetObject = var1;
      this.targetProperty = var2;
   }

   private XML getXmlFromAnnotation(int var1) {
      return this.getXML(this._annos, var1);
   }

   @Override
   XML getXML() {
      return this.length() == 1 ? this.getXmlFromAnnotation(0) : null;
   }

   private void internalRemoveFromList(int var1) {
      this._annos.remove(var1);
   }

   void replace(int var1, XML var2) {
      if (var1 < this.length()) {
         XmlNode.InternalList var3 = new XmlNode.InternalList();
         var3.add(this._annos, 0, var1);
         var3.add(var2);
         var3.add(this._annos, var1 + 1, this.length());
         this._annos = var3;
      }
   }

   private void insert(int var1, XML var2) {
      if (var1 < this.length()) {
         XmlNode.InternalList var3 = new XmlNode.InternalList();
         var3.add(this._annos, 0, var1);
         var3.add(var2);
         var3.add(this._annos, var1, this.length());
         this._annos = var3;
      }
   }

   @Override
   public String getClassName() {
      return "XMLList";
   }

   @Override
   public Object get(int var1, Scriptable var2) {
      return var1 >= 0 && var1 < this.length() ? this.getXmlFromAnnotation(var1) : Scriptable.NOT_FOUND;
   }

   @Override
   boolean hasXMLProperty(XMLName var1) {
      return this.getPropertyList(var1).length() > 0;
   }

   @Override
   public boolean has(int var1, Scriptable var2) {
      return 0 <= var1 && var1 < this.length();
   }

   @Override
   void putXMLProperty(XMLName var1, Object var2) {
      if (var2 == null) {
         var2 = "null";
      } else if (var2 instanceof Undefined) {
         var2 = "undefined";
      }

      if (this.length() > 1) {
         throw ScriptRuntime.typeError("Assignment to lists with more than one item is not supported");
      }

      if (this.length() == 0) {
         if (this.targetObject == null
            || this.targetProperty == null
            || this.targetProperty.getLocalName() == null
            || this.targetProperty.getLocalName().length() <= 0) {
            throw ScriptRuntime.typeError("Assignment to empty XMLList without targets not supported");
         }

         XML var3 = this.newTextElementXML(null, this.targetProperty, null);
         this.addToList(var3);
         if (var1.isAttributeName()) {
            this.setAttribute(var1, var2);
         } else {
            XML var4 = this.item(0);
            var4.putXMLProperty(var1, var2);
            this.replace(0, this.item(0));
         }

         XMLName var6 = XMLName.formProperty(this.targetProperty.getNamespace().getUri(), this.targetProperty.getLocalName());
         this.targetObject.putXMLProperty(var6, this);
         this.replace(0, this.targetObject.getXML().getLastXmlChild());
      } else if (var1.isAttributeName()) {
         this.setAttribute(var1, var2);
      } else {
         XML var5 = this.item(0);
         var5.putXMLProperty(var1, var2);
         this.replace(0, this.item(0));
      }
   }

   @Override
   Object getXMLProperty(XMLName var1) {
      return this.getPropertyList(var1);
   }

   private void replaceNode(XML var1, XML var2) {
      var1.replaceWith(var2);
   }

   @Override
   public void put(int var1, Scriptable var2, Object var3) {
      Object var4 = Undefined.instance;
      if (var3 == null) {
         var3 = "null";
      } else if (var3 instanceof Undefined) {
         var3 = "undefined";
      }

      XMLObject var5;
      if (var3 instanceof XMLObject) {
         var5 = (XMLObject)var3;
      } else if (this.targetProperty == null) {
         var5 = this.newXMLFromJs(var3.toString());
      } else {
         var5 = this.item(var1);
         if (var5 == null) {
            XML var6 = this.item(0);
            var5 = var6 == null ? this.newTextElementXML(null, this.targetProperty, null) : var6.copy();
         }

         ((XML)var5).setChildren(var3);
      }

      if (var1 < this.length()) {
         var4 = this.item(var1).parent();
      } else if (this.length() == 0) {
         var4 = this.targetObject != null ? this.targetObject.getXML() : this.parent();
      } else {
         var4 = this.parent();
      }

      if (var4 instanceof XML) {
         XML var12 = (XML)var4;
         if (var1 < this.length()) {
            XML var7 = this.getXmlFromAnnotation(var1);
            if (var5 instanceof XML) {
               this.replaceNode(var7, (XML)var5);
               this.replace(var1, var7);
            } else if (var5 instanceof XMLList) {
               XMLList var8 = (XMLList)var5;
               if (var8.length() > 0) {
                  int var9 = var7.childIndex();
                  this.replaceNode(var7, var8.item(0));
                  this.replace(var1, var8.item(0));

                  for (int var10 = 1; var10 < var8.length(); var10++) {
                     var12.insertChildAfter(var12.getXmlChild(var9), var8.item(var10));
                     var9++;
                     this.insert(var1 + var10, var8.item(var10));
                  }
               }
            }
         } else {
            var12.appendChild(var5);
            this.addToList(var12.getLastXmlChild());
         }
      } else if (var1 < this.length()) {
         XML var13 = this.getXML(this._annos, var1);
         if (var5 instanceof XML) {
            this.replaceNode(var13, (XML)var5);
            this.replace(var1, var13);
         } else if (var5 instanceof XMLList) {
            XMLList var14 = (XMLList)var5;
            if (var14.length() > 0) {
               this.replaceNode(var13, var14.item(0));
               this.replace(var1, var14.item(0));

               for (int var15 = 1; var15 < var14.length(); var15++) {
                  this.insert(var1 + var15, var14.item(var15));
               }
            }
         }
      } else {
         this.addToList(var5);
      }
   }

   private XML getXML(XmlNode.InternalList var1, int var2) {
      return var2 >= 0 && var2 < this.length() ? this.xmlFromNode(var1.item(var2)) : null;
   }

   @Override
   void deleteXMLProperty(XMLName var1) {
      for (int var2 = 0; var2 < this.length(); var2++) {
         XML var3 = this.getXmlFromAnnotation(var2);
         if (var3.isElement()) {
            var3.deleteXMLProperty(var1);
         }
      }
   }

   @Override
   public void delete(int var1) {
      if (var1 >= 0 && var1 < this.length()) {
         XML var2 = this.getXmlFromAnnotation(var1);
         var2.remove();
         this.internalRemoveFromList(var1);
      }
   }

   @Override
   public Object[] getIds() {
      Object[] var1;
      if (this.isPrototype()) {
         var1 = new Object[0];
      } else {
         var1 = new Object[this.length()];

         for (int var2 = 0; var2 < var1.length; var2++) {
            var1[var2] = var2;
         }
      }

      return var1;
   }

   public Object[] getIdsForDebug() {
      return this.getIds();
   }

   void remove() {
      int var1 = this.length();

      for (int var2 = var1 - 1; var2 >= 0; var2--) {
         XML var3 = this.getXmlFromAnnotation(var2);
         if (var3 != null) {
            var3.remove();
            this.internalRemoveFromList(var2);
         }
      }
   }

   XML item(int var1) {
      return this._annos != null ? this.getXmlFromAnnotation(var1) : this.createEmptyXML();
   }

   private void setAttribute(XMLName var1, Object var2) {
      for (int var3 = 0; var3 < this.length(); var3++) {
         XML var4 = this.getXmlFromAnnotation(var3);
         var4.setAttribute(var1, var2);
      }
   }

   void addToList(Object var1) {
      this._annos.addToList(var1);
   }

   @Override
   XMLList child(int var1) {
      XMLList var2 = this.newXMLList();

      for (int var3 = 0; var3 < this.length(); var3++) {
         var2.addToList(this.getXmlFromAnnotation(var3).child(var1));
      }

      return var2;
   }

   @Override
   XMLList child(XMLName var1) {
      XMLList var2 = this.newXMLList();

      for (int var3 = 0; var3 < this.length(); var3++) {
         var2.addToList(this.getXmlFromAnnotation(var3).child(var1));
      }

      return var2;
   }

   @Override
   void addMatches(XMLList var1, XMLName var2) {
      for (int var3 = 0; var3 < this.length(); var3++) {
         this.getXmlFromAnnotation(var3).addMatches(var1, var2);
      }
   }

   @Override
   XMLList children() {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < this.length(); var2++) {
         XML var3 = this.getXmlFromAnnotation(var2);
         if (var3 != null) {
            XMLList var4 = var3.children();
            int var5 = var4.length();

            for (int var6 = 0; var6 < var5; var6++) {
               var1.add(var4.item(var6));
            }
         }
      }

      XMLList var7 = this.newXMLList();
      int var8 = var1.size();

      for (int var9 = 0; var9 < var8; var9++) {
         var7.addToList(var1.get(var9));
      }

      return var7;
   }

   @Override
   XMLList comments() {
      XMLList var1 = this.newXMLList();

      for (int var2 = 0; var2 < this.length(); var2++) {
         XML var3 = this.getXmlFromAnnotation(var2);
         var1.addToList(var3.comments());
      }

      return var1;
   }

   @Override
   XMLList elements(XMLName var1) {
      XMLList var2 = this.newXMLList();

      for (int var3 = 0; var3 < this.length(); var3++) {
         XML var4 = this.getXmlFromAnnotation(var3);
         var2.addToList(var4.elements(var1));
      }

      return var2;
   }

   @Override
   boolean contains(Object var1) {
      boolean var2 = false;

      for (int var3 = 0; var3 < this.length(); var3++) {
         XML var4 = this.getXmlFromAnnotation(var3);
         if (var4.equivalentXml(var1)) {
            var2 = true;
            break;
         }
      }

      return var2;
   }

   @Override
   XMLObjectImpl copy() {
      XMLList var1 = this.newXMLList();

      for (int var2 = 0; var2 < this.length(); var2++) {
         XML var3 = this.getXmlFromAnnotation(var2);
         var1.addToList(var3.copy());
      }

      return var1;
   }

   @Override
   boolean hasOwnProperty(XMLName var1) {
      if (this.isPrototype()) {
         String var2 = var1.localName();
         return this.findPrototypeId(var2) != 0;
      } else {
         return this.getPropertyList(var1).length() > 0;
      }
   }

   @Override
   boolean hasComplexContent() {
      int var2 = this.length();
      boolean var1;
      if (var2 == 0) {
         var1 = false;
      } else if (var2 == 1) {
         var1 = this.getXmlFromAnnotation(0).hasComplexContent();
      } else {
         var1 = false;

         for (int var3 = 0; var3 < var2; var3++) {
            XML var4 = this.getXmlFromAnnotation(var3);
            if (var4.isElement()) {
               var1 = true;
               break;
            }
         }
      }

      return var1;
   }

   @Override
   boolean hasSimpleContent() {
      if (this.length() == 0) {
         return true;
      }

      if (this.length() == 1) {
         return this.getXmlFromAnnotation(0).hasSimpleContent();
      }

      for (int var1 = 0; var1 < this.length(); var1++) {
         XML var2 = this.getXmlFromAnnotation(var1);
         if (var2.isElement()) {
            return false;
         }
      }

      return true;
   }

   @Override
   int length() {
      int var1 = 0;
      if (this._annos != null) {
         var1 = this._annos.length();
      }

      return var1;
   }

   @Override
   void normalize() {
      for (int var1 = 0; var1 < this.length(); var1++) {
         this.getXmlFromAnnotation(var1).normalize();
      }
   }

   @Override
   Object parent() {
      if (this.length() == 0) {
         return Undefined.instance;
      }

      XML var1 = null;

      for (int var2 = 0; var2 < this.length(); var2++) {
         Object var3 = this.getXmlFromAnnotation(var2).parent();
         if (!(var3 instanceof XML)) {
            return Undefined.instance;
         }

         XML var4 = (XML)var3;
         if (var2 == 0) {
            var1 = var4;
         } else if (!var1.is(var4)) {
            return Undefined.instance;
         }
      }

      return var1;
   }

   @Override
   XMLList processingInstructions(XMLName var1) {
      XMLList var2 = this.newXMLList();

      for (int var3 = 0; var3 < this.length(); var3++) {
         XML var4 = this.getXmlFromAnnotation(var3);
         var2.addToList(var4.processingInstructions(var1));
      }

      return var2;
   }

   @Override
   boolean propertyIsEnumerable(Object var1) {
      long var2;
      if (var1 instanceof Integer) {
         var2 = ((Integer)var1).intValue();
      } else if (var1 instanceof Number) {
         double var4 = ((Number)var1).doubleValue();
         var2 = (long)var4;
         if (var2 != var4) {
            return false;
         }

         if (var2 == 0L && 1.0 / var4 < 0.0) {
            return false;
         }
      } else {
         String var6 = ScriptRuntime.toString(var1);
         var2 = ScriptRuntime.testUint32String(var6);
      }

      return 0L <= var2 && var2 < this.length();
   }

   @Override
   XMLList text() {
      XMLList var1 = this.newXMLList();

      for (int var2 = 0; var2 < this.length(); var2++) {
         var1.addToList(this.getXmlFromAnnotation(var2).text());
      }

      return var1;
   }

   @Override
   public String toString() {
      if (this.hasSimpleContent()) {
         StringBuilder var1 = new StringBuilder();

         for (int var2 = 0; var2 < this.length(); var2++) {
            XML var3 = this.getXmlFromAnnotation(var2);
            if (!var3.isComment() && !var3.isProcessingInstruction()) {
               var1.append(var3.toString());
            }
         }

         return var1.toString();
      } else {
         return this.toXMLString();
      }
   }

   @Override
   String toSource(int var1) {
      return this.toXMLString();
   }

   @Override
   String toXMLString() {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 0; var2 < this.length(); var2++) {
         if (this.getProcessor().isPrettyPrinting() && var2 != 0) {
            var1.append('\n');
         }

         var1.append(this.getXmlFromAnnotation(var2).toXMLString());
      }

      return var1.toString();
   }

   @Override
   Object valueOf() {
      return this;
   }

   @Override
   boolean equivalentXml(Object var1) {
      boolean var2 = false;
      if (var1 instanceof Undefined && this.length() == 0) {
         var2 = true;
      } else if (this.length() == 1) {
         var2 = this.getXmlFromAnnotation(0).equivalentXml(var1);
      } else if (var1 instanceof XMLList) {
         XMLList var3 = (XMLList)var1;
         if (var3.length() == this.length()) {
            var2 = true;

            for (int var4 = 0; var4 < this.length(); var4++) {
               if (!this.getXmlFromAnnotation(var4).equivalentXml(var3.getXmlFromAnnotation(var4))) {
                  var2 = false;
                  break;
               }
            }
         }
      }

      return var2;
   }

   private XMLList getPropertyList(XMLName var1) {
      XMLList var2 = this.newXMLList();
      XmlNode.QName var3 = null;
      if (!var1.isDescendants() && !var1.isAttributeName()) {
         var3 = var1.toQname();
      }

      var2.setTargets(this, var3);

      for (int var4 = 0; var4 < this.length(); var4++) {
         var2.addToList(this.getXmlFromAnnotation(var4).getPropertyList(var1));
      }

      return var2;
   }

   private Object applyOrCall(boolean var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      String var6 = var1 ? "apply" : "call";
      if (var4 instanceof XMLList && ((XMLList)var4).targetProperty != null) {
         return ScriptRuntime.applyOrCall(var1, var2, var3, var4, var5);
      } else {
         throw ScriptRuntime.typeErrorById("msg.isnt.function", var6);
      }
   }

   @Override
   protected Object jsConstructor(Context var1, boolean var2, Object[] var3) {
      if (var3.length == 0) {
         return this.newXMLList();
      }

      Object var4 = var3[0];
      return !var2 && var4 instanceof XMLList ? var4 : this.newXMLListFrom(var4);
   }

   @Override
   public Scriptable getExtraMethodSource(Context var1) {
      return this.length() == 1 ? this.getXmlFromAnnotation(0) : null;
   }

   @Override
   public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      if (this.targetProperty == null) {
         throw ScriptRuntime.notFunctionError(this);
      }

      String var5 = this.targetProperty.getLocalName();
      boolean var6 = var5.equals("apply");
      if (var6 || var5.equals("call")) {
         return this.applyOrCall(var6, var1, var2, var3, var4);
      }

      if (!(var3 instanceof XMLObject)) {
         throw ScriptRuntime.typeErrorById("msg.incompat.call", var5);
      }

      Object var7 = null;
      Scriptable var8 = var3;

      while (var8 instanceof XMLObject) {
         XMLObject var9 = (XMLObject)var8;
         var7 = var9.getFunctionProperty(var1, var5);
         if (var7 != Scriptable.NOT_FOUND) {
            break;
         }

         var8 = var9.getExtraMethodSource(var1);
         if (var8 != null) {
            var3 = var8;
            if (!(var8 instanceof XMLObject)) {
               var7 = ScriptableObject.getProperty(var8, var5);
            }
         }
      }

      if (!(var7 instanceof Callable)) {
         throw ScriptRuntime.notFunctionError(var3, var7, var5);
      } else {
         return ((Callable)var7).call(var1, var2, var3, var4);
      }
   }

   @Override
   public Scriptable construct(Context var1, Scriptable var2, Object[] var3) {
      throw ScriptRuntime.typeErrorById("msg.not.ctor", "XMLList");
   }
}
