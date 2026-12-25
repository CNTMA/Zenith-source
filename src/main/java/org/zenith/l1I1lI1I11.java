package org.zenith;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;

public final class l1I1lI1I11 {
   private static final Gson ColorSetting = new GsonBuilder().setPrettyPrinting().create();
   private static final File lIIlIlll1IlIl1 = new File(II1Il11l111II11IIl.lIIl11l111lIIl1ll, "cloud-share.json");
   public final ModeSetting Il111IlI1lI1I1IIIl11lll11l1I = new ModeSetting(
      "cloud.share.cosmeticsVisibility",
      "cloud.share.cosmeticsVisibility.desc",
      "cloud.share.cosmeticsVisibility.everyone",
      "cloud.share.cosmeticsVisibility.friends",
      "cloud.share.cosmeticsVisibility.nobody"
   );
   public final BooleanSetting KeybindSetting = new BooleanSetting("cloud.share.position", "cloud.share.position.desc", true);
   public final BooleanSetting ModeSetting = new BooleanSetting("cloud.share.health", "cloud.share.health.desc", true);
   public final BooleanSetting l1l1I1Ill1ll = new BooleanSetting("cloud.share.inventory", "cloud.share.inventory.desc", true);
   public final BooleanSetting Il1Ill11IllII1 = new BooleanSetting("cloud.share.server", "cloud.share.server.desc", true);
   public final ColorSetting ListSetting = new ColorSetting(
      "cloud.share.cosmeticAccent", "cloud.share.cosmeticAccent.desc", new Color(-7643914)
   );
   public final BooleanSetting NumberSetting = new BooleanSetting("cloud.share.allowJoin", "cloud.share.allowJoin.desc", true);
   public final BooleanSetting StringSetting = new BooleanSetting("cloud.share.deaths", "cloud.share.deaths.desc", true);
   public final BooleanSetting GroupSetting = new BooleanSetting("cloud.share.stats", "cloud.share.stats.desc", true);
   public final BooleanSetting lIIIllIIIlIl1l1I1111lI1II11 = new BooleanSetting("cloud.share.notifyMessages", "cloud.share.notifyMessages.desc", true);
   public final BooleanSetting l1Il1l1l11l = new BooleanSetting("cloud.share.notifyInvites", "cloud.share.notifyInvites.desc", true);
   public final ModeSetting I11ll1I1lI = new ModeSetting(
      "cloud.presence.status",
      "cloud.presence.status.desc",
      "cloud.presence.auto",
      "cloud.presence.online",
      "cloud.presence.pvp",
      "cloud.presence.farm",
      "cloud.presence.build",
      "cloud.presence.trade",
      "cloud.presence.afk",
      "cloud.presence.dnd"
   );
   public final StringSetting I1II1lIIl11ll1 = new StringSetting(
      "cloud.presence.text", "cloud.presence.text.desc", "", "cloud.presence.text.empty", StringSetting.II1Il11l111II11IIl.lIIl1llIlI1I11Il1I1Illll(48)
   );
   public final BooleanSetting lll111ll1I1l11l1 = new BooleanSetting("cloud.presence.autoPvp", "cloud.presence.autoPvp.desc", true);
   public final NumberSetting ll1lI111IIIIIIIlIl11I11II = new NumberSetting(
      "cloud.presence.autoAfk", 5.0F, 0.0F, 30.0F, 1.0F, "cloud.presence.autoAfk.desc", " min", null, null
   );
   private boolean loaded;
   public static final String[] I1Il1lIll = new String[]{"auto", "online", "pvp", "farm", "build", "trade", "afk", "dnd"};
   private static final int __avt = __aetherealVaultGate();

   public boolean IIIII1111111I11l1l1I1l1I1lI1l() {
      return this.Il111IlI1lI1I1IIIl11lll11l1I.lI1IlIl1I11II111l11l(2);
   }

   public synchronized void save() {
      try {
         JsonObject var1 = new JsonObject();

         for (Setting var3 : this.I1Illl111l11Illl1Il111()) {
            var3.safe(var1);
         }

         lIIlIlll1IlIl1.getParentFile().mkdirs();
         Path var7 = lIIlIlll1IlIl1.toPath();
         Path var8 = var7.resolveSibling(var7.getFileName() + ".tmp");
         Files.writeString(var8, ColorSetting.toJson(var1), StandardCharsets.UTF_8);

         try {
            Files.move(var8, var7, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (AtomicMoveNotSupportedException var5) {
            Files.move(var8, var7, StandardCopyOption.REPLACE_EXISTING);
         }
      } catch (Exception var6) {
         var6.printStackTrace();
      }
   }

   public String l11llIlIl1() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      int var1 = this.I11ll1I1lI.getIndex();
      return var1 >= 0 && var1 < I1Il1lIll.length ? I1Il1lIll[var1] : "auto";
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public List<Setting> I1Illl111l11Illl1Il111() {
      if (__avt == 23070) {
         return List.of(
            this.Il111IlI1lI1I1IIIl11lll11l1I,
            this.KeybindSetting,
            this.ModeSetting,
            this.l1l1I1Ill1ll,
            this.Il1Ill11IllII1,
            this.ListSetting,
            this.NumberSetting,
            this.StringSetting,
            this.GroupSetting,
            this.lIIIllIIIlIl1l1I1111lI1II11,
            this.l1Il1l1l11l,
            this.I11ll1I1lI,
            this.I1II1lIIl11ll1,
            this.lll111ll1I1l11l1,
            this.ll1lI111IIIIIIIlIl11I11II
         );
      } else {
         throw new IllegalStateException();
      }
   }

   public void CloudAvatarApi(String var1) {
      for (int var2 = 0; var2 < I1Il1lIll.length; var2++) {
         if (I1Il1lIll[var2].equals(var1)) {
            this.I11ll1I1lI.getValues().get(var2).IIllI1lIlI11II1IllI();
            return;
         }
      }
   }

   public void load() {
      if (!this.loaded) {
         this.loaded = true;
         if (lIIlIlll1IlIl1.exists()) {
            try {
               JsonObject var1 = JsonParser.parseString(Files.readString(lIIlIlll1IlIl1.toPath(), StandardCharsets.UTF_8)).getAsJsonObject();

               for (Setting var3 : this.I1Illl111l11Illl1Il111()) {
                  if (var1.has(var3.getKey())) {
                     try {
                        var3.load(var1);
                     } catch (Exception var5) {
                     }
                  }
               }
            } catch (Exception var6) {
            }
         }
      }
   }
}
