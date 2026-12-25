package org.zenith;

import com.google.gson.JsonObject;

public final class l1l1I1Ill1ll extends KeybindSetting {
   private final Module I11Il1I1Il1I1lI;
   private static final int __avt = 23070;

   @Override
   public void setBind(int var1, int var2) {
      this.I11Il1I1Il1I1lI.setKeyCode(var1);
      this.I11Il1I1Il1I1lI.setKeyModifiers(var1 == -1 ? 0 : I1llIl11Il.Il11II1lIl1II1l1IIlI(var2));
   }

   @Override
   public void load(JsonObject var1) {
   }

   @Override
   public int getModifiers() {
      if (__avt == 23070) {
         return this.I11Il1I1Il1I1lI.getKeyModifiers();
      } else {
         throw new IllegalStateException();
      }
   }

   public l1l1I1Ill1ll(Module var1) {
      super("gui.inspector.bind", "gui.inspector.bind.desc");
      this.I11Il1I1Il1I1lI = var1;
   }

   @Override
   public void safe(JsonObject var1) {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public int getKeyCode() {
      if (__avt == 23070) {
         return this.I11Il1I1Il1I1lI.getKeyCode();
      } else {
         throw new IllegalStateException();
      }
   }

   public String load() {
      return null;
   }

   @Override
   public String getNameKey() {
      return I1llIl11Il.lI1lIIlIIll1(this.I11Il1I1Il1I1lI.getKeyCode(), this.I11Il1I1Il1I1lI.getKeyModifiers());
   }
}
