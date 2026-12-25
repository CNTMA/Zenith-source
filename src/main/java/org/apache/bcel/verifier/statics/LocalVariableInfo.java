package org.apache.bcel.verifier.statics;

import java.util.Hashtable;
import org.apache.bcel.generic.Type;
import org.apache.bcel.verifier.exc.LocalVariableInfoInconsistentException;

public class LocalVariableInfo {
   private final Hashtable<String, Type> types = new Hashtable<>();
   private final Hashtable<String, String> names = new Hashtable<>();

   private void add(int var1, String var2, Type var3) throws LocalVariableInfoInconsistentException {
      if (this.getName(var1) != null && !this.getName(var1).equals(var2)) {
         throw new LocalVariableInfoInconsistentException(
            "At bytecode offset '" + var1 + "' a local variable has two different names: '" + this.getName(var1) + "' and '" + var2 + "'."
         );
      }

      if (this.getType(var1) != null && !this.getType(var1).equals(var3)) {
         throw new LocalVariableInfoInconsistentException(
            "At bytecode offset '" + var1 + "' a local variable has two different types: '" + this.getType(var1) + "' and '" + var3 + "'."
         );
      }

      this.setName(var1, var2);
      this.setType(var1, var3);
   }

   public void add(String var1, int var2, int var3, Type var4) throws LocalVariableInfoInconsistentException {
      for (int var5 = var2; var5 <= var2 + var3; var5++) {
         this.add(var5, var1, var4);
      }
   }

   public String getName(int var1) {
      return this.names.get(Integer.toString(var1));
   }

   public Type getType(int var1) {
      return this.types.get(Integer.toString(var1));
   }

   private void setName(int var1, String var2) {
      this.names.put(Integer.toString(var1), var2);
   }

   private void setType(int var1, Type var2) {
      this.types.put(Integer.toString(var1), var2);
   }
}
