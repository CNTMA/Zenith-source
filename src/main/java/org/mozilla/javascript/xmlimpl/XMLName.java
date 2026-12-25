package org.mozilla.javascript.xmlimpl;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.EcmaError;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.Ref;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Undefined;

class XMLName extends Ref {
   static final long serialVersionUID = 3832176310755686977L;
   private XmlNode.QName qname;
   private boolean isAttributeName;
   private boolean isDescendants;
   private XMLObjectImpl xmlObject;

   private static boolean isNCNameStartChar(int var0) {
      if ((var0 & -128) == 0) {
         if (var0 >= 97) {
            return var0 <= 122;
         }

         if (var0 >= 65) {
            if (var0 <= 90) {
               return true;
            }

            return var0 == 95;
         }
      } else if ((var0 & -8192) == 0) {
         return 192 <= var0 && var0 <= 214 || 216 <= var0 && var0 <= 246 || 248 <= var0 && var0 <= 767 || 880 <= var0 && var0 <= 893 || 895 <= var0;
      }

      return 8204 <= var0 && var0 <= 8205
         || 8304 <= var0 && var0 <= 8591
         || 11264 <= var0 && var0 <= 12271
         || 12289 <= var0 && var0 <= 55295
         || 63744 <= var0 && var0 <= 64975
         || 65008 <= var0 && var0 <= 65533
         || 65536 <= var0 && var0 <= 983039;
   }

   private static boolean isNCNameChar(int var0) {
      if ((var0 & -128) == 0) {
         if (var0 >= 97) {
            return var0 <= 122;
         } else if (var0 >= 65) {
            return var0 <= 90 ? true : var0 == 95;
         } else {
            return var0 >= 48 ? var0 <= 57 : var0 == 45 || var0 == 46;
         }
      } else {
         return (var0 & -8192) == 0
            ? isNCNameStartChar(var0) || var0 == 183 || 768 <= var0 && var0 <= 879
            : isNCNameStartChar(var0) || 8255 <= var0 && var0 <= 8256;
      }
   }

   static boolean accept(Object var0) {
      String var1;
      try {
         var1 = ScriptRuntime.toString(var0);
      } catch (EcmaError var4) {
         if ("TypeError".equals(var4.getName())) {
            return false;
         }

         throw var4;
      }

      int var2 = var1.length();
      if (var2 != 0 && isNCNameStartChar(var1.charAt(0))) {
         for (int var3 = 1; var3 != var2; var3++) {
            if (!isNCNameChar(var1.charAt(var3))) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private XMLName() {
   }

   static XMLName formStar() {
      XMLName var0 = new XMLName();
      var0.qname = XmlNode.QName.create(null, null);
      return var0;
   }

   @Deprecated
   static XMLName formProperty(XmlNode.Namespace var0, String var1) {
      if (var1 != null && var1.equals("*")) {
         var1 = null;
      }

      XMLName var2 = new XMLName();
      var2.qname = XmlNode.QName.create(var0, var1);
      return var2;
   }

   static XMLName formProperty(String var0, String var1) {
      return formProperty(XmlNode.Namespace.create(var0), var1);
   }

   static XMLName create(String var0, String var1) {
      if (var1 == null) {
         throw new IllegalArgumentException();
      }

      int var2 = var1.length();
      if (var2 != 0) {
         char var3 = var1.charAt(0);
         if (var3 == '*') {
            if (var2 == 1) {
               return formStar();
            }
         } else if (var3 == '@') {
            XMLName var4 = formProperty("", var1.substring(1));
            var4.setAttributeName();
            return var4;
         }
      }

      return formProperty(var0, var1);
   }

   static XMLName create(XmlNode.QName var0, boolean var1, boolean var2) {
      XMLName var3 = new XMLName();
      var3.qname = var0;
      var3.isAttributeName = var1;
      var3.isDescendants = var2;
      return var3;
   }

   @Deprecated
   static XMLName create(XmlNode.QName var0) {
      return create(var0, false, false);
   }

   void initXMLObject(XMLObjectImpl var1) {
      if (var1 == null) {
         throw new IllegalArgumentException();
      }

      if (this.xmlObject != null) {
         throw new IllegalStateException();
      }

      this.xmlObject = var1;
   }

   String uri() {
      return this.qname.getNamespace() == null ? null : this.qname.getNamespace().getUri();
   }

   String localName() {
      return this.qname.getLocalName() == null ? "*" : this.qname.getLocalName();
   }

   private void addDescendantChildren(XMLList var1, XML var2) {
      XMLName var3 = this;
      if (var2.isElement()) {
         XML[] var4 = var2.getChildren();

         for (int var5 = 0; var5 < var4.length; var5++) {
            if (var3.matches(var4[var5])) {
               var1.addToList(var4[var5]);
            }

            this.addDescendantChildren(var1, var4[var5]);
         }
      }
   }

   void addMatchingAttributes(XMLList var1, XML var2) {
      XMLName var3 = this;
      if (var2.isElement()) {
         XML[] var4 = var2.getAttributes();

         for (int var5 = 0; var5 < var4.length; var5++) {
            if (var3.matches(var4[var5])) {
               var1.addToList(var4[var5]);
            }
         }
      }
   }

   private void addDescendantAttributes(XMLList var1, XML var2) {
      if (var2.isElement()) {
         this.addMatchingAttributes(var1, var2);
         XML[] var3 = var2.getChildren();

         for (int var4 = 0; var4 < var3.length; var4++) {
            this.addDescendantAttributes(var1, var3[var4]);
         }
      }
   }

   XMLList matchDescendantAttributes(XMLList var1, XML var2) {
      var1.setTargets(var2, null);
      this.addDescendantAttributes(var1, var2);
      return var1;
   }

   XMLList matchDescendantChildren(XMLList var1, XML var2) {
      var1.setTargets(var2, null);
      this.addDescendantChildren(var1, var2);
      return var1;
   }

   void addDescendants(XMLList var1, XML var2) {
      XMLName var3 = this;
      if (var3.isAttributeName()) {
         this.matchDescendantAttributes(var1, var2);
      } else {
         this.matchDescendantChildren(var1, var2);
      }
   }

   private void addAttributes(XMLList var1, XML var2) {
      this.addMatchingAttributes(var1, var2);
   }

   void addMatches(XMLList var1, XML var2) {
      if (this.isDescendants()) {
         this.addDescendants(var1, var2);
      } else if (this.isAttributeName()) {
         this.addAttributes(var1, var2);
      } else {
         XML[] var3 = var2.getChildren();
         if (var3 != null) {
            for (int var4 = 0; var4 < var3.length; var4++) {
               if (this.matches(var3[var4])) {
                  var1.addToList(var3[var4]);
               }
            }
         }

         var1.setTargets(var2, this.toQname());
      }
   }

   XMLList getMyValueOn(XML var1) {
      XMLList var2 = var1.newXMLList();
      this.addMatches(var2, var1);
      return var2;
   }

   void setMyValueOn(XML var1, Object var2) {
      if (var2 == null) {
         var2 = "null";
      } else if (var2 instanceof Undefined) {
         var2 = "undefined";
      }

      XMLName var3 = this;
      if (var3.isAttributeName()) {
         var1.setAttribute(var3, var2);
      } else if (var3.uri() == null && var3.localName().equals("*")) {
         var1.setChildren(var2);
      } else {
         Object var4 = null;
         XMLObjectImpl var7;
         if (var2 instanceof XMLObjectImpl) {
            var7 = (XMLObjectImpl)var2;
            if (var7 instanceof XML && ((XML)var7).isAttribute()) {
               var7 = var1.makeXmlFromString(var3, var7.toString());
            }

            if (var7 instanceof XMLList) {
               for (int var5 = 0; var5 < var7.length(); var5++) {
                  XML var6 = ((XMLList)var7).item(var5);
                  if (var6.isAttribute()) {
                     ((XMLList)var7).replace(var5, var1.makeXmlFromString(var3, var6.toString()));
                  }
               }
            }
         } else {
            var7 = var1.makeXmlFromString(var3, ScriptRuntime.toString(var2));
         }

         XMLList var8 = var1.getPropertyList(var3);
         if (var8.length() == 0) {
            var1.appendChild(var7);
         } else {
            for (int var9 = 1; var9 < var8.length(); var9++) {
               var1.removeChild(var8.item(var9).childIndex());
            }

            XML var10 = var8.item(0);
            var1.replace(var10.childIndex(), var7);
         }
      }
   }

   @Override
   public boolean has(Context var1) {
      return this.xmlObject == null ? false : this.xmlObject.hasXMLProperty(this);
   }

   @Override
   public Object get(Context var1) {
      if (this.xmlObject == null) {
         throw ScriptRuntime.undefReadError(Undefined.instance, this.toString());
      } else {
         return this.xmlObject.getXMLProperty(this);
      }
   }

   @Override
   public Object set(Context var1, Object var2) {
      if (this.xmlObject == null) {
         throw ScriptRuntime.undefWriteError(Undefined.instance, this.toString(), var2);
      }

      if (this.isDescendants) {
         throw Kit.codeBug();
      }

      this.xmlObject.putXMLProperty(this, var2);
      return var2;
   }

   @Override
   public boolean delete(Context var1) {
      if (this.xmlObject == null) {
         return true;
      }

      this.xmlObject.deleteXMLProperty(this);
      return !this.xmlObject.hasXMLProperty(this);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      if (this.isDescendants) {
         var1.append("..");
      }

      if (this.isAttributeName) {
         var1.append('@');
      }

      if (this.uri() == null) {
         var1.append('*');
         if (this.localName().equals("*")) {
            return var1.toString();
         }
      } else {
         var1.append('"').append(this.uri()).append('"');
      }

      var1.append(':').append(this.localName());
      return var1.toString();
   }

   final XmlNode.QName toQname() {
      return this.qname;
   }

   final boolean matchesLocalName(String var1) {
      return this.localName().equals("*") || this.localName().equals(var1);
   }

   final boolean matchesElement(XmlNode.QName var1) {
      return (this.uri() == null || this.uri().equals(var1.getNamespace().getUri()))
         && (this.localName().equals("*") || this.localName().equals(var1.getLocalName()));
   }

   final boolean matches(XML var1) {
      XmlNode.QName var2 = var1.getNodeQname();
      String var3 = null;
      if (var2.getNamespace() != null) {
         var3 = var2.getNamespace().getUri();
      }

      if (this.isAttributeName) {
         return !var1.isAttribute()
            ? false
            : (this.uri() == null || this.uri().equals(var3)) && (this.localName().equals("*") || this.localName().equals(var2.getLocalName()));
      }

      if (this.uri() == null || var1.isElement() && this.uri().equals(var3)) {
         if (this.localName().equals("*")) {
            return true;
         }

         if (var1.isElement() && this.localName().equals(var2.getLocalName())) {
            return true;
         }
      }

      return false;
   }

   boolean isAttributeName() {
      return this.isAttributeName;
   }

   void setAttributeName() {
      this.isAttributeName = true;
   }

   boolean isDescendants() {
      return this.isDescendants;
   }

   @Deprecated
   void setIsDescendants() {
      this.isDescendants = true;
   }
}
