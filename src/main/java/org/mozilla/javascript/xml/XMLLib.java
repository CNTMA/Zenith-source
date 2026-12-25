package org.mozilla.javascript.xml;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.Ref;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;

public abstract class XMLLib {
   private static final Object XML_LIB_KEY = new Object();

   public static XMLLib extractFromScopeOrNull(Scriptable var0) {
      ScriptableObject var1 = ScriptRuntime.getLibraryScopeOrNull(var0);
      if (var1 == null) {
         return null;
      }

      ScriptableObject.getProperty(var1, "XML");
      return (XMLLib)var1.getAssociatedValue(XML_LIB_KEY);
   }

   public static XMLLib extractFromScope(Scriptable var0) {
      XMLLib var1 = extractFromScopeOrNull(var0);
      if (var1 != null) {
         return var1;
      }

      String var2 = ScriptRuntime.getMessageById("msg.XML.not.available");
      throw Context.reportRuntimeError(var2);
   }

   protected final XMLLib bindToScope(Scriptable var1) {
      ScriptableObject var2 = ScriptRuntime.getLibraryScopeOrNull(var1);
      if (var2 == null) {
         throw new IllegalStateException();
      } else {
         return (XMLLib)var2.associateValue(XML_LIB_KEY, this);
      }
   }

   public abstract boolean isXMLName(Context var1, Object var2);

   public abstract Ref nameRef(Context var1, Object var2, Scriptable var3, int var4);

   public abstract Ref nameRef(Context var1, Object var2, Object var3, Scriptable var4, int var5);

   public abstract String escapeAttributeValue(Object var1);

   public abstract String escapeTextValue(Object var1);

   public abstract Object toDefaultXmlNamespace(Context var1, Object var2);

   public void setIgnoreComments(boolean var1) {
      throw new UnsupportedOperationException();
   }

   public void setIgnoreWhitespace(boolean var1) {
      throw new UnsupportedOperationException();
   }

   public void setIgnoreProcessingInstructions(boolean var1) {
      throw new UnsupportedOperationException();
   }

   public void setPrettyPrinting(boolean var1) {
      throw new UnsupportedOperationException();
   }

   public void setPrettyIndent(int var1) {
      throw new UnsupportedOperationException();
   }

   public boolean isIgnoreComments() {
      throw new UnsupportedOperationException();
   }

   public boolean isIgnoreProcessingInstructions() {
      throw new UnsupportedOperationException();
   }

   public boolean isIgnoreWhitespace() {
      throw new UnsupportedOperationException();
   }

   public boolean isPrettyPrinting() {
      throw new UnsupportedOperationException();
   }

   public int getPrettyIndent() {
      throw new UnsupportedOperationException();
   }

   public abstract static class Factory {
      public static XMLLib.Factory create(final String var0) {
         return new XMLLib.Factory() {
            @Override
            public String getImplementationClassName() {
               return var0;
            }
         };
      }

      public abstract String getImplementationClassName();
   }
}
