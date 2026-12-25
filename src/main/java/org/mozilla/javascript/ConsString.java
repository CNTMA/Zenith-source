package org.mozilla.javascript;

import java.io.Serializable;
import java.util.ArrayDeque;

public class ConsString implements Serializable, CharSequence {
   private static final long serialVersionUID = -8432806714471372570L;
   private CharSequence left;
   private CharSequence right;
   private final int length;
   private boolean isFlat;

   public ConsString(CharSequence var1, CharSequence var2) {
      if (!(var1 instanceof String) && !(var1 instanceof ConsString)) {
         var1 = var1.toString();
      }

      if (!(var2 instanceof String) && !(var2 instanceof ConsString)) {
         var2 = var2.toString();
      }

      this.left = var1;
      this.right = var2;
      this.length = this.left.length() + this.right.length();
      this.isFlat = false;
   }

   private Object writeReplace() {
      return this.toString();
   }

   @Override
   public String toString() {
      return this.isFlat ? (String)this.left : this.flatten();
   }

   private synchronized String flatten() {
      if (!this.isFlat) {
         char[] var1 = new char[this.length];
         int var2 = this.length;
         ArrayDeque var3 = new ArrayDeque();
         var3.addFirst(this.left);
         CharSequence var4 = this.right;

         do {
            if (var4 instanceof ConsString) {
               ConsString var5 = (ConsString)var4;
               if (!var5.isFlat) {
                  var3.addFirst(var5.left);
                  var4 = var5.right;
                  continue;
               }

               var4 = var5.left;
            }

            String var6 = (String)var4;
            var2 -= var6.length();
            var6.getChars(0, var6.length(), var1, var2);
            var4 = var3.isEmpty() ? null : (CharSequence)var3.removeFirst();
         } while (var4 != null);

         this.left = new String(var1);
         this.right = "";
         this.isFlat = true;
      }

      return (String)this.left;
   }

   @Override
   public int length() {
      return this.length;
   }

   @Override
   public char charAt(int var1) {
      String var2 = this.isFlat ? (String)this.left : this.flatten();
      return var2.charAt(var1);
   }

   @Override
   public CharSequence subSequence(int var1, int var2) {
      String var3 = this.isFlat ? (String)this.left : this.flatten();
      return var3.substring(var1, var2);
   }
}
