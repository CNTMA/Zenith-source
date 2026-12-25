package org.zenith.client.modules.impl.misc;

import java.util.ArrayList;
import java.util.List;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.ButtonSetting;
import org.zenith.Module;
import org.zenith.StringSetting;
import org.zenith.lllIlIIIII1l;

@ModuleInfo(name = "DualClient", category = ModuleCategory.MISC, description = "module.dualclient.description")
public final class DualClient extends Module {
   public static final DualClient l1lllllIlllIl1I1 = new DualClient();
   private final StringSetting domains = new StringSetting("module.dualClient.domains", "", "module.dualClient.domains.hint");
   private final StringSetting remoteIp = new StringSetting("module.dualClient.remoteIp", "127.0.0.2", "127.0.0.2");
   private final StringSetting exeDir = new StringSetting("module.dualClient.exeDir", "", "module.dualClient.exeDir.hint");
   private final StringSetting exeName = new StringSetting("module.dualClient.exeName", "", "Sota VPN.exe");
   private final ButtonSetting add2 = new ButtonSetting("module.dualClient.add", "t", () -> I1I1lI111lII1(() -> {
      lllIlIIIII1l var1 = lllIlIIIII1l.Ill1lIll111();
      var1.PotionItemFilter(this.exeDir.getValue(), this.exeName.getValue());
      var1.RenderScreenEvent(this.remoteIp.getValue());
      var1.Illll1l1l1Il(this.llII11l111l1lI1lll1());
   }));
   private final ButtonSetting remove = new ButtonSetting("module.dualClient.remove", "t", () -> I1I1lI111lII1(() -> {
      lllIlIIIII1l var1 = lllIlIIIII1l.Ill1lIll111();
      var1.PotionItemFilter(this.exeDir.getValue(), this.exeName.getValue());
      var1.Il11l1I1Ill1IIIIl();
   }));
   private static final int __avt = __aetherealVaultGate();

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         I1I1lI111lII1(() -> lllIlIIIII1l.Ill1lIll111().stop());
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private DualClient() {
   }

   private List<String> llII11l111l1lI1lll1() {
      ArrayList var1 = new ArrayList();
      String var2 = this.domains.getValue();
      if (var2 == null) {
         return var1;
      }

      for (String var6 : var2.split("[,;\\s]+")) {
         String var7 = var6.trim();
         if (!var7.isEmpty()) {
            var1.add(var7);
         }
      }

      return var1;
   }

   private void II1Il11l111II11IIl() {
   }

   private static void I1I1lI111lII1(Runnable var0) {
      Thread var1 = new Thread(var0, "dualclient-hosts");
      var1.setDaemon(true);
      var1.start();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();
         List var1 = this.llII11l111l1lI1lll1();
         String var2 = this.remoteIp.getValue();
         String var3 = this.exeDir.getValue();
         String var4 = this.exeName.getValue();
         I1I1lI111lII1(() -> {
            lllIlIIIII1l var4x = lllIlIIIII1l.Ill1lIll111();
            var4x.PotionItemFilter(var3, var4);
            var4x.RenderScreenEvent(var2);
            var4x.ItemFilter(var1);
         });
      } else {
         throw new IllegalStateException();
      }
   }
}
