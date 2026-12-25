package org.mozilla.javascript;

public final class NativeStringIterator extends ES6Iterator {
   private static final long serialVersionUID = 1L;
   private static final String ITERATOR_TAG = "StringIterator";
   private String string;
   private int index;

   static void init(ScriptableObject var0, boolean var1) {
      ES6Iterator.init(var0, var1, new NativeStringIterator(), "StringIterator");
   }

   private NativeStringIterator() {
   }

   NativeStringIterator(Scriptable var1, Object var2) {
      super(var1, "StringIterator");
      this.index = 0;
      this.string = ScriptRuntime.toString(var2);
   }

   @Override
   public String getClassName() {
      return "String Iterator";
   }

   @Override
   protected boolean isDone(Context var1, Scriptable var2) {
      return this.index >= this.string.length();
   }

   @Override
   protected Object nextValue(Context var1, Scriptable var2) {
      int var3 = this.string.offsetByCodePoints(this.index, 1);
      String var4 = this.string.substring(this.index, var3);
      this.index = var3;
      return var4;
   }

   @Override
   protected String getTag() {
      return "StringIterator";
   }
}
