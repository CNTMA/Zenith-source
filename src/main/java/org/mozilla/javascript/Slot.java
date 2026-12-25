package org.mozilla.javascript;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

public class Slot implements Serializable {
   private static final long serialVersionUID = -6090581677123995491L;
   Object name;
   int indexOrHash;
   private short attributes;
   Object value;
   transient Slot next;
   transient Slot orderedNext;

   Slot(Object var1, int var2, int var3) {
      this.name = var1;
      this.indexOrHash = var2;
      this.attributes = (short)var3;
   }

   boolean isValueSlot() {
      return true;
   }

   boolean isSetterSlot() {
      return false;
   }

   protected Slot(Slot var1) {
      this.name = var1.name;
      this.indexOrHash = var1.indexOrHash;
      this.attributes = var1.attributes;
      this.value = var1.value;
      this.next = var1.next;
      this.orderedNext = var1.orderedNext;
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      if (this.name != null) {
         this.indexOrHash = this.name.hashCode();
      }
   }

   public final boolean setValue(Object var1, Scriptable var2, Scriptable var3) {
      return this.setValue(var1, var2, var3, Context.isCurrentContextStrict());
   }

   public boolean setValue(Object var1, Scriptable var2, Scriptable var3, boolean var4) {
      if ((this.attributes & 1) != 0) {
         if (var4) {
            throw ScriptRuntime.typeErrorById("msg.modify.readonly", this.name);
         } else {
            return true;
         }
      } else if (var2 == var3) {
         this.value = var1;
         return true;
      } else {
         return false;
      }
   }

   public Object getValue(Scriptable var1) {
      return this.value;
   }

   int getAttributes() {
      return this.attributes;
   }

   synchronized void setAttributes(int var1) {
      ScriptableObject.checkValidAttributes(var1);
      this.attributes = (short)var1;
   }

   ScriptableObject getPropertyDescriptor(Context var1, Scriptable var2) {
      return ScriptableObject.buildDataDescriptor(var2, this.value, this.attributes);
   }

   protected void throwNoSetterException(Scriptable var1, Object var2) {
      Context var3 = Context.getContext();
      if (var3.isStrictMode() || var3.hasFeature(11)) {
         String var4 = "";
         if (this.name != null) {
            var4 = "[" + var1.getClassName() + "]." + this.name;
         }

         throw ScriptRuntime.typeErrorById("msg.set.prop.no.setter", var4, Context.toString(var2));
      }
   }

   Function getSetterFunction(String var1, Scriptable var2) {
      return null;
   }

   Function getGetterFunction(String var1, Scriptable var2) {
      return null;
   }
}
