package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import lombok.Generated;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.Module;
import org.zenith.StringSetting;
import org.zenith.lI1111l111111ll;
import org.zenith.PlayerTickEvent;

@ModuleInfo(name = "AutoPay", category = ModuleCategory.MISC, description = "module.autopay.description")
public final class AutoPay extends Module {
   public static final AutoPay lIIlIIIlIll11Ill1Ill1I = new AutoPay();
   private static final long II11III1IllI11IlIl1I1lIllllll = 5000L;
   private final StringSetting nick = new StringSetting(
      "autopay.nick", "", "autopay.nick.empty", StringSetting.II1Il11l111II11IIl.lIIl1llIlI1I11Il1I1Illll(16)
   );
   private final StringSetting maxAmount = new StringSetting(
      "autopay.maxAmount",
      "100000",
      "autopay.maxAmount.empty",
      StringSetting.II1Il11l111II11IIl.II1Il11l111II11IIl(12, var0 -> var0.isEmpty() || var0.chars().allMatch(Character::isDigit))
   );
   private final IlI11lIIlIl1Il1I1lI I1ll11lllII = new IlI11lIIlIl1Il1I1lI();
   private long I1lIIllI1IllI1Il1lI1111IllI11I = -1L;
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public long lllI1lI1Ill1II1IIIll1III1l1l() {
      return this.I1lIIllI1IllI1Il1lI1111IllI11I;
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt == 23070) {
         if (GC.player != null && GC.world != null) {
            long var2 = lI1111l111111ll.II1Il11l111II11IIl(GC.world.getScoreboard(), GC.player.getNameForScoreboard());
            if (var2 >= 0L) {
               this.I1lIIllI1IllI1Il1lI1111IllI11I = var2;
            }

            if (this.I1lIIllI1IllI1Il1lI1111IllI11I >= 0L) {
               String var4 = this.nick.getValue().trim();
               long var5 = l1lI1l1(this.maxAmount.getValue().trim());
               if (!var4.isEmpty() && var5 >= 0L) {
                  long var7 = this.I1lIIllI1IllI1Il1lI1111IllI11I - var5;
                  if (var7 > 0L && this.I1ll11lllII.IIIIlIllI1111I1lIl(5000L)) {
                     GC.player.networkHandler.sendChatCommand("pay " + var4 + " " + var7);
                     this.I1ll11lllII.reset();
                  }
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private AutoPay() {
   }

   private static long l1lI1l1(String var0) {
      if (var0.isEmpty()) {
         return -1L;
      }

      try {
         return Long.parseLong(var0);
      } catch (NumberFormatException var2) {
         return -1L;
      }
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.I1lIIllI1IllI1Il1lI1111IllI11I = -1L;
         this.I1ll11lllII.reset();
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }
}
