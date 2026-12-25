package org.mozilla.javascript.serialize;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Undefined;
import org.mozilla.javascript.UniqueTag;

public class ScriptableInputStream extends ObjectInputStream {
   private Scriptable scope;
   private ClassLoader classLoader;

   public ScriptableInputStream(InputStream var1, Scriptable var2) throws IOException {
      super(var1);
      this.scope = var2;
      this.enableResolveObject(true);
      Context var3 = Context.getCurrentContext();
      if (var3 != null) {
         this.classLoader = var3.getApplicationClassLoader();
      }
   }

   @Override
   protected Class<?> resolveClass(ObjectStreamClass var1) throws IOException, ClassNotFoundException {
      String var2 = var1.getName();
      if (this.classLoader != null) {
         try {
            return this.classLoader.loadClass(var2);
         } catch (ClassNotFoundException var4) {
         }
      }

      return super.resolveClass(var1);
   }

   @Override
   protected Object resolveObject(Object var1) throws IOException {
      if (var1 instanceof ScriptableOutputStream.PendingLookup) {
         String var2 = ((ScriptableOutputStream.PendingLookup)var1).getName();
         var1 = ScriptableOutputStream.lookupQualifiedName(this.scope, var2);
         if (var1 == Scriptable.NOT_FOUND) {
            throw new IOException("Object " + var2 + " not found upon deserialization.");
         }
      } else if (var1 instanceof UniqueTag) {
         var1 = ((UniqueTag)var1).readResolve();
      } else if (var1 instanceof Undefined) {
         var1 = ((Undefined)var1).readResolve();
      }

      return var1;
   }
}
