package org.mozilla.javascript;

public interface Function extends Callable, Constructable, Scriptable {
   @Override
   Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4);

   @Override
   Scriptable construct(Context var1, Scriptable var2, Object[] var3);
}
