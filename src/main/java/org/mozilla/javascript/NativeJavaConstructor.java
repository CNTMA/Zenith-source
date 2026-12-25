package org.mozilla.javascript;

public class NativeJavaConstructor extends BaseFunction {
   private static final long serialVersionUID = -8149253217482668463L;
   MemberBox ctor;

   public NativeJavaConstructor(MemberBox var1) {
      this.ctor = var1;
   }

   @Override
   public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      return NativeJavaClass.constructSpecific(var1, var2, var4, this.ctor);
   }

   @Override
   public String getFunctionName() {
      String var1 = JavaMembers.liveConnectSignature(this.ctor.argTypes);
      return "<init>".concat(var1);
   }

   @Override
   public String toString() {
      return "[JavaConstructor " + this.ctor.getName() + "]";
   }
}
