package org.mozilla.javascript.serialize;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.UniqueTag;

public class ScriptableOutputStream extends ObjectOutputStream {
   private Scriptable scope;
   private Map<Object, String> table;

   public ScriptableOutputStream(OutputStream var1, Scriptable var2) throws IOException {
      super(var1);
      this.scope = var2;
      this.table = new HashMap<>();
      this.table.put(var2, "");
      this.enableReplaceObject(true);
      this.excludeStandardObjectNames();
   }

   public void excludeAllIds(Object[] var1) {
      for (Object var5 : var1) {
         if (var5 instanceof String && this.scope.get((String)var5, this.scope) instanceof Scriptable) {
            this.addExcludedName((String)var5);
         }
      }
   }

   public void addOptionalExcludedName(String var1) {
      Object var2 = lookupQualifiedName(this.scope, var1);
      if (var2 != null && var2 != UniqueTag.NOT_FOUND) {
         if (!(var2 instanceof Scriptable)) {
            throw new IllegalArgumentException("Object for excluded name " + var1 + " is not a Scriptable, it is " + var2.getClass().getName());
         }

         this.table.put(var2, var1);
      }
   }

   public void addExcludedName(String var1) {
      Object var2 = lookupQualifiedName(this.scope, var1);
      if (!(var2 instanceof Scriptable)) {
         throw new IllegalArgumentException("Object for excluded name " + var1 + " not found.");
      }

      this.table.put(var2, var1);
   }

   public boolean hasExcludedName(String var1) {
      return this.table.get(var1) != null;
   }

   public void removeExcludedName(String var1) {
      this.table.remove(var1);
   }

   public void excludeStandardObjectNames() {
      String[] var1 = new String[]{
         "Object",
         "Object.prototype",
         "Function",
         "Function.prototype",
         "String",
         "String.prototype",
         "Math",
         "Array",
         "Array.prototype",
         "Error",
         "Error.prototype",
         "Number",
         "Number.prototype",
         "Date",
         "Date.prototype",
         "RegExp",
         "RegExp.prototype",
         "Script",
         "Script.prototype",
         "Continuation",
         "Continuation.prototype"
      };

      for (String var5 : var1) {
         this.addExcludedName(var5);
      }

      String[] var7 = new String[]{"XML", "XML.prototype", "XMLList", "XMLList.prototype"};

      for (String var6 : var7) {
         this.addOptionalExcludedName(var6);
      }
   }

   static Object lookupQualifiedName(Scriptable var0, String var1) {
      StringTokenizer var2 = new StringTokenizer(var1, ".");
      Object var3 = var0;

      while (var2.hasMoreTokens()) {
         String var4 = var2.nextToken();
         var3 = ScriptableObject.getProperty((Scriptable)var3, var4);
         if (var3 == null || !(var3 instanceof Scriptable)) {
            break;
         }
      }

      return var3;
   }

   @Override
   protected Object replaceObject(Object var1) throws IOException {
      String var2 = this.table.get(var1);
      return var2 == null ? var1 : new ScriptableOutputStream.PendingLookup(var2);
   }

   static class PendingLookup implements Serializable {
      private static final long serialVersionUID = -2692990309789917727L;
      private String name;

      PendingLookup(String var1) {
         this.name = var1;
      }

      String getName() {
         return this.name;
      }
   }
}
