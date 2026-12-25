package org.mozilla.javascript.xmlimpl;

import org.mozilla.javascript.NativeWith;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.xml.XMLObject;

final class XMLWithScope extends NativeWith {
   private static final long serialVersionUID = -696429282095170887L;
   private XMLLibImpl lib;
   private int _currIndex;
   private XMLList _xmlList;
   private XMLObject _dqPrototype;

   XMLWithScope(XMLLibImpl var1, Scriptable var2, XMLObject var3) {
      super(var2, var3);
      this.lib = var1;
   }

   void initAsDotQuery() {
      XMLObject var1 = (XMLObject)this.getPrototype();
      this._currIndex = 0;
      this._dqPrototype = var1;
      if (var1 instanceof XMLList) {
         XMLList var2 = (XMLList)var1;
         if (var2.length() > 0) {
            this.setPrototype((Scriptable & Scriptable)var2.get(0, null));
         }
      }

      this._xmlList = this.lib.newXMLList();
   }

   @Override
   protected Object updateDotQuery(boolean var1) {
      XMLObject var2 = this._dqPrototype;
      XMLList var3 = this._xmlList;
      if (var2 instanceof XMLList) {
         XMLList var4 = (XMLList)var2;
         int var5 = this._currIndex;
         if (var1) {
            var3.addToList(var4.get(var5, null));
         }

         if (++var5 < var4.length()) {
            this._currIndex = var5;
            this.setPrototype((Scriptable & Scriptable)var4.get(var5, null));
            return null;
         }
      } else if (var1) {
         var3.addToList(var2);
      }

      return var3;
   }
}
