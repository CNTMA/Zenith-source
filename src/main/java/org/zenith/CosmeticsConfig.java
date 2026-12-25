package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import com.google.gson.JsonObject;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;

public final class CosmeticsConfig {
   private static final String Il11Illl11Il1I = "view.json";
   public final BooleanSetting lI11lIl11Il11111llll = new BooleanSetting("cosmetics.renderSelf", "cosmetics.renderSelf.desc", true);
   public final BooleanSetting lll11111llI1lI11I = new BooleanSetting("cosmetics.renderOthers", "cosmetics.renderOthers.desc", true);
   public final NumberSetting lI1Illll1IIIIIl1l111llllI1lI1 = new NumberSetting(
      "cosmetics.petScale", 1.35F, 0.4F, 4.0F, 0.05F, "cosmetics.petScale.desc", "x", null, null
   );
   private final CosmeticsLoader l11lIII1I1lll11Il1;
   private final Path lIlII1IlIllIll1lll11lIIII1IIl1;
   private String lastSignature = "";
   private static final int __avt = 23070;

   private static CosmeticsConfig ll1l1l1I1I() {
      II1Il11l111II11IIl var0 = II1Il11l111II11IIl.l1I1IlllIlI();
      return var0 == null ? null : var0.CloudSocial();
   }

   private void load() {
      JsonObject var1 = lllllll1II111IlII1.l1IIl11lI(this.lIlII1IlIllIll1lll11lIIII1IIl1);
      if (var1 == null) {
         this.lI1Illll1IIIIIl1l111llllI1lI1.IllIIlIlllIIIIl1lIIl(this.l11lIII1I1lll11Il1.l1I1ll1IIl1l1());
      } else {
         if (var1.has("renderSelf")) {
            this.lI11lIl11Il11111llll.setEnabled(var1.get("renderSelf").getAsBoolean());
         }

         if (var1.has("renderOthers")) {
            this.lll11111llI1lI11I.setEnabled(var1.get("renderOthers").getAsBoolean());
         }

         this.lI1Illll1IIIIIl1l111llllI1lI1
            .IllIIlIlllIIIIl1lIIl(var1.has("petScale") ? var1.get("petScale").getAsFloat() : this.l11lIII1I1lll11Il1.l1I1ll1IIl1l1());
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static boolean l1l11l1llIIllIIII1lIl() {
      CosmeticsConfig var0 = ll1l1l1I1I();
      return var0 == null || var0.lll11111llI1lI11I.isEnabled();
   }

   public List<Setting> I1Illl111l11Illl1Il111() {
      if (__avt == 23070) {
         return List.of(this.lI11lIl11Il11111llll, this.lll11111llI1lI11I, this.lI1Illll1IIIIIl1l111llllI1lI1);
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      float var2 = this.lI1Illll1IIIIIl1l111llllI1lI1.IlIIl1IIl1IlI1IIl1Il1();
      if (Math.abs(var2 - this.l11lIII1I1lll11Il1.l1I1ll1IIl1l1()) > 0.001F) {
         this.l11lIII1I1lll11Il1.Animation(var2);
      }

      String var3 = this.llIllIlIIIlIl1I1l1l();
      if (!var3.equals(this.lastSignature)) {
         this.lastSignature = var3;
         this.save();
      }
   }

   private void save() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("renderSelf", this.lI11lIl11Il11111llll.isEnabled());
      var1.addProperty("renderOthers", this.lll11111llI1lI11I.isEnabled());
      var1.addProperty("petScale", this.lI1Illll1IIIIIl1l111llllI1lI1.IlIIl1IIl1IlI1IIl1Il1());
      lllllll1II111IlII1.II1Il11l111II11IIl(this.lIlII1IlIllIll1lll11lIIII1IIl1, var1);
   }

   public static boolean ll1l1I1ll111lll1l() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      CosmeticsConfig var0 = ll1l1l1I1I();
      return var0 == null || var0.lI11lIl11Il11111llll.isEnabled();
   }

   private String llIllIlIIIlIl1I1l1l() {
      return this.lI11lIl11Il11111llll.isEnabled()
         + "|"
         + this.lll11111llI1lI11I.isEnabled()
         + "|"
         + this.lI1Illll1IIIIIl1l111llllI1lI1.IlIIl1IIl1IlI1IIl1Il1();
   }

   public CosmeticsConfig(CosmeticsLoader var1, Path var2) {
      this.l11lIII1I1lll11Il1 = Objects.requireNonNull(var1, "manager");
      this.lIlII1IlIllIll1lll11lIIII1IIl1 = var2.resolve("cosmetics").resolve("view.json");
      this.load();
      this.lastSignature = this.llIllIlIIIlIl1I1l1l();
      EventManager.register(this);
   }
}
