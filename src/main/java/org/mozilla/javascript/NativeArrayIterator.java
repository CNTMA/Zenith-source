package org.mozilla.javascript;

public final class NativeArrayIterator extends ES6Iterator {
   private static final long serialVersionUID = 1L;
   private static final String ITERATOR_TAG = "ArrayIterator";
   private NativeArrayIterator.ARRAY_ITERATOR_TYPE type;
   private Scriptable arrayLike;
   private int index;

   static void init(ScriptableObject var0, boolean var1) {
      ES6Iterator.init(var0, var1, new NativeArrayIterator(), "ArrayIterator");
   }

   private NativeArrayIterator() {
   }

   public NativeArrayIterator(Scriptable var1, Scriptable var2, NativeArrayIterator.ARRAY_ITERATOR_TYPE var3) {
      super(var1, "ArrayIterator");
      this.index = 0;
      this.arrayLike = var2;
      this.type = var3;
   }

   @Override
   public String getClassName() {
      return "Array Iterator";
   }

   @Override
   protected boolean isDone(Context var1, Scriptable var2) {
      return this.index >= NativeArray.getLengthProperty(var1, this.arrayLike);
   }

   @Override
   protected Object nextValue(Context var1, Scriptable var2) {
      if (this.type == NativeArrayIterator.ARRAY_ITERATOR_TYPE.KEYS) {
         return this.index++;
      }

      Object var3 = this.arrayLike.get(this.index, this.arrayLike);
      if (var3 == Scriptable.NOT_FOUND) {
         var3 = Undefined.instance;
      }

      if (this.type == NativeArrayIterator.ARRAY_ITERATOR_TYPE.ENTRIES) {
         var3 = var1.newArray(var2, new Object[]{this.index, var3});
      }

      this.index++;
      return var3;
   }

   @Override
   protected String getTag() {
      return "ArrayIterator";
   }

   public enum ARRAY_ITERATOR_TYPE {
      ENTRIES,
      KEYS,
      VALUES;
   }
}
