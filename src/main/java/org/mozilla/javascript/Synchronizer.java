package org.mozilla.javascript;

public class Synchronizer extends Delegator {
   private Object syncObject;

   public Synchronizer(Scriptable var1) {
      super(var1);
   }

   public Synchronizer(Scriptable var1, Object var2) {
      super(var1);
      this.syncObject = var2;
   }

   @Override
   public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      Object var5 = this.syncObject != null ? this.syncObject : var3;
      synchronized (var5 instanceof Wrapper ? ((Wrapper)var5).unwrap() : var5) {
         return ((Function)this.obj).call(var1, var2, var3, var4);
      }
   }
}
