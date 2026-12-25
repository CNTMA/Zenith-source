package org.mozilla.javascript;

public class IdFunctionObjectES6 extends IdFunctionObject {
   private static final long serialVersionUID = -8023088662589035261L;
   private static final int Id_length = 1;
   private static final int Id_name = 3;
   private boolean myLength = true;
   private boolean myName = true;

   public IdFunctionObjectES6(IdFunctionCall var1, Object var2, int var3, String var4, int var5, Scriptable var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   @Override
   protected int findInstanceIdInfo(String var1) {
      if (var1.equals("length")) {
         return instanceIdInfo(3, 1);
      } else {
         return var1.equals("name") ? instanceIdInfo(3, 3) : super.findInstanceIdInfo(var1);
      }
   }

   @Override
   protected Object getInstanceIdValue(int var1) {
      if (var1 == 1 && !this.myLength) {
         return NOT_FOUND;
      } else {
         return var1 == 3 && !this.myName ? NOT_FOUND : super.getInstanceIdValue(var1);
      }
   }

   @Override
   protected void setInstanceIdValue(int var1, Object var2) {
      if (var1 == 1 && var2 == NOT_FOUND) {
         this.myLength = false;
      } else if (var1 == 3 && var2 == NOT_FOUND) {
         this.myName = false;
      } else {
         super.setInstanceIdValue(var1, var2);
      }
   }
}
