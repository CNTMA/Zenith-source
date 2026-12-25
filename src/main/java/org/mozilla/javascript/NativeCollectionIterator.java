package org.mozilla.javascript;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collections;
import java.util.Iterator;

public class NativeCollectionIterator extends ES6Iterator {
   private static final long serialVersionUID = 7094840979404373443L;
   private String className;
   private NativeCollectionIterator.Type type;
   private transient Iterator<Hashtable.Entry> iterator = Collections.emptyIterator();

   static void init(ScriptableObject var0, String var1, boolean var2) {
      ES6Iterator.init(var0, var2, new NativeCollectionIterator(var1), var1);
   }

   public NativeCollectionIterator(String var1) {
      this.className = var1;
      this.iterator = Collections.emptyIterator();
      this.type = NativeCollectionIterator.Type.BOTH;
   }

   public NativeCollectionIterator(Scriptable var1, String var2, NativeCollectionIterator.Type var3, Iterator<Hashtable.Entry> var4) {
      super(var1, var2);
      this.className = var2;
      this.iterator = var4;
      this.type = var3;
   }

   @Override
   public String getClassName() {
      return this.className;
   }

   @Override
   protected boolean isDone(Context var1, Scriptable var2) {
      return !this.iterator.hasNext();
   }

   @Override
   protected Object nextValue(Context var1, Scriptable var2) {
      Hashtable.Entry var3 = this.iterator.next();
      switch (this.type) {
         case KEYS:
            return var3.key;
         case VALUES:
            return var3.value;
         case BOTH:
            return var1.newArray(var2, new Object[]{var3.key, var3.value});
         default:
            throw new AssertionError();
      }
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      this.className = (String)var1.readObject();
      this.type = (NativeCollectionIterator.Type)var1.readObject();
      this.iterator = Collections.emptyIterator();
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      var1.writeObject(this.className);
      var1.writeObject(this.type);
   }

   enum Type {
      KEYS,
      VALUES,
      BOTH;
   }
}
