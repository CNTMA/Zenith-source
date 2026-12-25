package org.zenith.base.scripting;

import com.darkmagician6.eventapi.EventManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.mozilla.javascript.Function;
import org.zenith.ModuleCategory;
import org.zenith.Module;
import org.zenith.Setting;
import org.zenith.ll1l11l11l1llI1;

public final class ScriptModule extends Module {
   private final IllI1l1l1 script;
   private final List<Setting> l11IIll11IIll = new ArrayList<>();
   private Function IIl1l1ll1I11IIlII1lIllIl;
   private Function III1l1I1I1IIlIlll111Il1;
   private boolean IIIIIlIl111I1lIl;
   boolean III1l1ll1ll11I1I11l1l;
   boolean hidden;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void ItemFilter(boolean var1) {
      this.III1l1ll1ll11I1I11l1l = var1;
   }

   public void II1Il11l111II11IIl(Setting var1) {
      this.l11IIll11IIll.add(var1);
   }

   public IllI1l1l1 lll1I1lIl1l1III11l1IIII() {
      return this.script;
   }

   ScriptModule(IllI1l1l1 var1, String var2, String var3, ModuleCategory var4) {
      super(I1l11IIlIIIll1l1lI1II(var1, var2), var2, var3, var4);
      this.script = var1;
   }

   @Override
   public List<Setting> getSettings() {
      return Collections.unmodifiableList(this.l11IIll11IIll);
   }

   @Override
   public void onDisable() {
      if (!this.hidden) {
         EventManager.call(new ll1l11l11l1llI1(this, false));
      }

      if (!this.IIIIIlIl111I1lIl && this.III1l1I1I1IIlIlll111Il1 != null) {
         this.script.l11llI1l1l11I1I11I().II1Il11l111II11IIl(this.script, this.III1l1I1I1IIlIlll111Il1);
      }
   }

   @Override
   public String toString() {
      return this.getId();
   }

   @Override
   public void onEnable() {
      if (!this.hidden) {
         EventManager.call(new ll1l11l11l1llI1(this, true));
      }

      if (!this.IIIIIlIl111I1lIl && this.IIl1l1ll1I11IIlII1lIllIl != null) {
         this.script.l11llI1l1l11I1I11I().II1Il11l111II11IIl(this.script, this.IIl1l1ll1I11IIlII1lIllIl);
      }
   }

   public static ScriptModule Ill111IlI11l(IllI1l1l1 var0, String var1) {
      if (__avt == 23070) {
         ScriptModule var2 = new ScriptModule(var0, "__" + var1, "", ModuleCategory.MISC);
         var2.hidden = true;
         return var2;
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public int hashCode() {
      return System.identityHashCode(this);
   }

   @Override
   public String getDescription() {
      String var1 = super.getDescription();
      return var1.isBlank() ? "Скрипт " + this.script.PreRenderTickEvent() : var1;
   }

   @Override
   public boolean equals(Object var1) {
      return this == var1;
   }

   void release() {
      this.IIIIIlIl111I1lIl = true;
   }

   public void II1Il11l111II11IIl(Function var1) {
      this.IIl1l1ll1I11IIlII1lIllIl = var1;
   }

   public static ScriptModule II1Il11l111II11IIl(IllI1l1l1 var0, String var1, String var2, ModuleCategory var3) {
      if (__avt == 23070) {
         return new ScriptModule(var0, var1, var2, var3);
      } else {
         throw new IllegalStateException();
      }
   }

   public static String I1l11IIlIIIll1l1lI1II(IllI1l1l1 var0, String var1) {
      return "script:" + var0.getId() + ":" + var1.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9а-яё_-]", "_");
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && this.script.isRunning();
   }

   public void l1I1IlllIlI(Function var1) {
      this.III1l1I1I1IIlIlll111Il1 = var1;
   }

   @Override
   public boolean isHidden() {
      return this.hidden;
   }
}
