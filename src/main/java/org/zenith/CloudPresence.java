package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.network.ServerInfo.ServerType;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.zenith.client.modules.impl.render.PartyMarks;
import org.zenith.client.screens.nlgui.chat.ChatCompose;

public final class CloudPresence implements Globals {
   private static final Logger lIlI1IIl1lI1II = LoggerFactory.getLogger("Zenith/Cloud");
   private static final long I111I1111l1Il11l = 1500L;
   private static final long ll11lII1Il11ll1l = 15000L;
   private static final long llllI1l11IlI11II11l11lI1l = 6000L;
   private static final long I11lllll1 = 60000L;
   private static final long I111lIlI1llIlIIl1I1l1l11lI = 4000L;
   private static final long lIII1llIlIl1ll11lIl1I1Ill1 = 90000L;
   private static final long lll1l1II1Illl1lIII1ll = 10000L;
   private final CloudManager Il11I1IIIlI1111IIIIl;
   private final l1I1lI1I11 I11Il1I1IIl1IIll1l1I1;
   private long llI11lllIII1llI1lI11IllllI1I = System.currentTimeMillis();
   private double lllllIIll1Ill11l1111l1l11;
   private double I1Ill1Il1I1lIlIIIl11llI;
   private double lII1IIIIllI1lIlIllllIIII1I;
   private float I1II1lIl1I1Il1;
   private float l111l1IllIlI1l1;
   private long IlII111Il1Il;
   private String IlIIIII1lI1ll = "";
   private long I1llI111I1IlIIlIlIII1lI1;
   private long Ill1I1IIl1l1lIIIlll11I1I1lll1 = System.currentTimeMillis();
   private String lastStatus = "";
   private int l1II1ll1II1 = -1;
   private final Map<Integer, Long> lIlIlIlI111IlII1lI1I11 = new HashMap<>();
   private final Map<Long, Long> IIIII1lIIII11llI = new HashMap<>();
   private List<CloudSocial.l1I1IlllIlI> IlI1I11Ill1lI1Il11IllII1ll = List.of();
   private long lIIl1I1IIl1lIl1l;
   private boolean IllI1llIlI11I11II1Ill1I;
   private long lllII1l1I1ll11IlII1lIlll1l1l;
   private int ll1l1IIlIIIIl1l11lll;
   private int l1IlIIllI1lllIIIIII1ll;
   private long l1lIlI1I1IIIIIlIIIlII11II = System.currentTimeMillis();
   private int l11I111Il11I = -1;
   private int l111lll1lIlIIIIll1Il1IlIl1 = -1;
   private String l1IllIIlIIl11l1I1IlI1IIl11Il1l = "";
   private String lI11lllIl1l1Il1IlI111lll1lI = "";
   private long lll1lll1l1I1llII11lll;
   private CloudSocial.Animation IlI1lIl1lIlII1lIlI1I1l1Ill;
   private CloudPresence.II1Il11l111II11IIl IlIIlI11IllI11;
   private String Il1l1I11l111Ill1lI11ll1 = "";
   private boolean I1II1I1llIl11;
   private int IIlII1llIllllI1lI;
   private static final int __avt = __aetherealVaultGate();

   public void JsonFileUtils(long var1) {
      String var3 = this.II111I1llI1l1();
      if (!var3.isEmpty()) {
         String var4 = GC.world == null ? "" : ChatCompose.mode();
         this.social().II1Il11l111II11IIl(var1, var3, var4, this.Il11I1IIIlI1111IIIIl.IllllI1lIIIIl1I1lll111(), "");
         Il11lIIlI111Il(String.format(t("cloud.join.toast.sent"), this.social().IIIlll111l111(var1)));
      }
   }

   public static String IIIl1llll1lIIlI1lIlII1l1lI1III(String var0) {
      return t("cloud.presence." + (var0 != null && !var0.isEmpty() ? var0 : "online"));
   }

   private void Il1lll1IlI11III1() {
      long var1 = System.currentTimeMillis();
      if (GC.player != null && var1 - this.lllII1l1I1ll11IlII1lIlll1l1l >= 3000L) {
         this.lllII1l1I1ll11IlII1lIlll1l1l = var1;
         this.l1IlIIllI1lllIIIIII1ll++;
         this.IlIIlI11IllI11 = new CloudPresence.II1Il11l111II11IIl(
            this.Il11I1IIIlI1111IIIIl.IllllI1lIIIIl1I1lll111(),
            this.Il11I1IIIlI1111IIIIl.IIIlIIllI1I1lI111I11lIl1lIIl(),
            GC.player.getX(),
            GC.player.getY(),
            GC.player.getZ(),
            this.IlI1I11Ill1lI1Il11IllII1ll,
            GC.player.experienceLevel,
            var1
         );
      }
   }

   private void WardrobeShotsManager() {
      org.zenith.base.cloud.site.MojangApi.lll11I11I1IIIlIIIlI1IlIl().I1lll11Il1l1lIllIll(60000L);
      if (this.I11Il1I1IIl1IIll1l1I1.lIIIllIIIlIl1l1I1111lI1II11.isEnabled()) {
         org.zenith.base.cloud.site.I1lIIII1III1lIlIl1l.ll1lI111IIIIIIIlIl11I11II().lIllII11I1111llllIl11I();
      } else {
         org.zenith.base.cloud.site.I1lIIII1III1lIlIl1l.ll1lI111IIIIIIIlIl11I11II().I1lll11Il1l1lIllIll(60000L);
      }
   }

   public void FriendPreferences(long var1) {
      CloudSocial.I1l11IIlIIIll1l1lI1II var3 = this.social().IIl1IlII1III1IIl1IIl(var1);
      if (!var3.IlllI11IlII1llIllll1().isEmpty()) {
         this.IllI1l1l1(var3.IlllI11IlII1llIllll1(), var3.server(), var3.mode());
      }
   }

   public boolean WardrobeRepository() {
      return "dnd".equals(this.l11llIlIl1());
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void l1I1IlllIlI(CloudSocial.l1lll11l1l var1) {
      this.social().II1Il11l111II11IIl(var1);
      if (!var1.IlllI11IlII1llIllll1().isEmpty()) {
         this.IllI1l1l1(var1.IlllI11IlII1llIllll1(), var1.server(), var1.mode());
      }
   }

   public static CloudPresence III1II11I111() {
      if (__avt == 23070) {
         org.zenith.II1Il11l111II11IIl var0 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
         return var0 == null ? null : var0.JsonFileUtils();
      } else {
         throw new IllegalStateException();
      }
   }

   private void IlllIlllllllIIlI1lI11I11lIll(long var1) {
      if (!this.l1IllIIlIIl11l1I1IlI1IIl11Il1l.isEmpty() && GC.world != null && GC.player != null) {
         if (var1 - this.lll1lll1l1I1llII11lll > 90000L) {
            this.l1IllIIlIIl11l1I1IlI1IIl11Il1l = "";
         } else if (var1 - this.lll1lll1l1I1llII11lll >= 4000L
            && this.l1IllIIlIIl11l1I1IlI1IIl11Il1l.equals(this.Il11I1IIIlI1111IIIIl.IllllI1lIIIIl1I1lll111())) {
            String var3 = this.lI11lllIl1l1Il1IlI111lll1lI;
            String var4 = this.l1IllIIlIIl11l1I1IlI1IIl11Il1l;
            this.l1IllIIlIIl11l1I1IlI1IIl11Il1l = "";
            if (!var3.isEmpty()) {
               String var5 = ChatCompose.mode();
               if (var5.isEmpty()
                  || !org.zenith.base.cloud.site.IllI1l1l1.I1IlII1l1l1lll(var5).equalsIgnoreCase(org.zenith.base.cloud.site.IllI1l1l1.I1IlII1l1l1lll(var3))) {
                  String var6 = org.zenith.base.cloud.site.IllI1l1l1.I1I1lI111lII1(var4, var3);
                  if (var6.isEmpty()) {
                     Il11lIIlI111Il(String.format(t("cloud.join.toast.mode"), org.zenith.base.cloud.site.IllI1l1l1.I1IlII1l1l1lll(var3)));
                  } else {
                     Il11lIIlI111Il(String.format(t("cloud.join.toast.command"), org.zenith.base.cloud.site.IllI1l1l1.I1IlII1l1l1lll(var3), var6));
                     if (GC.currentScreen == null) {
                        GC.setScreen(new ChatScreen(var6, false));
                     }
                  }
               }
            }
         }
      }
   }

   public boolean WardrobeSlot(long var1, Long var3) {
      return false;
   }

   @EventTarget
   private void onTick(ClientTickEvent var1) {
      long var2 = System.currentTimeMillis();
      this.lI1lIl1I111II1l1II();
      this.CaptchaLogger(var2);
      this.CloudAvatarApi(var2);
      this.WardrobeItem();
      this.WardrobeManager();
      this.l1I1lI1I11(var2);
      this.lIlIlIlI111IlII1lI1I11.values().removeIf(var2x -> var2 - var2x > 6000L);
      if (this.Il11I1IIIlI1111IIIIl.RenderScreenEvent()) {
         CloudSocial var4 = this.social();
         if (var4.version() != this.l1II1ll1II1) {
            this.l1II1ll1II1 = var4.version();
            this.II1Il11l111II11IIl(var4);
         }

         this.NetRegionManager(var2);
         this.WardrobeSlot();
         this.lIIll1llIll11I11Il(var2);
         this.IlllIlllllllIIlI1lI11I11lIll(var2);
      }
   }

   public String l11llIlIl1() {
      long var1 = System.currentTimeMillis();
      String var3 = this.I11Il1I1IIl1IIll1l1I1.l11llIlIl1();
      if ("dnd".equals(var3)) {
         return "dnd";
      } else {
         float var4 = this.I11Il1I1IIl1IIll1l1I1.ll1lI111IIIIIIIlIl11I11II.IlIIl1IIl1IlI1IIl1Il1();
         if (var4 > 0.0F && (float)(var1 - this.llI11lllIII1llI1lI11IllllI1I) > var4 * 60000.0F) {
            return "afk";
         } else if (this.I11Il1I1IIl1IIll1l1I1.lll111ll1I1l11l1.isEnabled() && var1 - this.IlII111Il1Il < 15000L) {
            return "pvp";
         } else if (!"auto".equals(var3)) {
            return var3;
         } else {
            return GC.world == null ? "menu" : "online";
         }
      }
   }

   private static boolean l1IIl11lI(int var0) {
      return var0 == 41 || var0 == 46 || var0 == 21;
   }

   public static Color lI1lIIlIIll1(String var0) {
      return switch (var0 == null ? "" : var0) {
         case "pvp" -> new Color(-495247);
         case "farm" -> new Color(-11870592);
         case "build" -> new Color(-278748);
         case "trade" -> new Color(-13058568);
         case "afk" -> new Color(-7035976);
         case "dnd" -> new Color(-1096636);
         case "menu" -> new Color(-5796870);
         default -> new Color(-14498466);
      };
   }

   private void lI1lIl1I111II1l1II() {
      if (++this.IIlII1llIllllI1lI >= 40) {
         this.IIlII1llIllllI1lI = 0;
         this.WardrobeShotsManager();
         JsonObject var1 = new JsonObject();

         for (Setting var3 : this.I11Il1I1IIl1IIll1l1I1.I1Illl111l11Illl1Il111()) {
            var3.safe(var1);
         }

         String var4 = var1.toString();
         if (!this.Il1l1I11l111Ill1lI11ll1.isEmpty() && !var4.equals(this.Il1l1I11l111Ill1lI11ll1)) {
            this.I11Il1I1IIl1IIll1l1I1.save();
         }

         this.Il1l1I11l111Ill1lI11ll1 = var4;
      }
   }

   @EventTarget
   private void II1Il11l111II11IIl(AttackEntityEvent var1) {
      if (var1.l1I1l11llIIlIIl111l1lllI1I() == AttackEntityEvent.II1Il11l111II11IIl.I1l111l1ll11lIl1lIl) {
         Entity var2 = var1.I1l1lII1ll11II1lll11l1l1I();
         if (var2 instanceof PlayerEntity && var2 != GC.player) {
            long var3 = System.currentTimeMillis();
            this.IlII111Il1Il = var3;
            this.llI11lllIII1llI1lI11IllllI1I = var3;
            this.lIlIlIlI111IlII1lI1I11.put(var2.getId(), var3);
         }
      }
   }

   public CloudPresence(CloudManager var1, l1I1lI1I11 var2) {
      this.Il11I1IIIlI1111IIIIl = var1;
      this.I11Il1I1IIl1IIll1l1I1 = var2;
      EventManager.register(this);
   }

   private void CaptchaLogger(long var1) {
      if (GC.player != null) {
         double var3 = GC.player.getX() - this.lllllIIll1Ill11l1111l1l11;
         double var5 = GC.player.getZ() - this.lII1IIIIllI1lIlIllllIIII1I;
         double var7 = GC.player.getY() - this.I1Ill1Il1I1lIlIIIl11llI;
         if (var3 * var3 + var7 * var7 + var5 * var5 > 0.01
            || Math.abs(GC.player.getYaw() - this.I1II1lIl1I1Il1) > 1.0F
            || Math.abs(GC.player.getPitch() - this.l111l1IllIlI1l1) > 1.0F) {
            this.llI11lllIII1llI1lI11IllllI1I = var1;
         }

         this.lllllIIll1Ill11l1111l1l11 = GC.player.getX();
         this.I1Ill1Il1I1lIlIIIl11llI = GC.player.getY();
         this.lII1IIIIllI1lIlIllllIIII1I = GC.player.getZ();
         this.I1II1lIl1I1Il1 = GC.player.getYaw();
         this.l111l1IllIlI1l1 = GC.player.getPitch();
      }
   }

   public String II111I1llI1l1() {
      if (this.I11Il1I1IIl1IIll1l1I1.NumberSetting.isEnabled() && this.I11Il1I1IIl1IIll1l1I1.Il1Ill11IllII1.isEnabled()) {
         ServerInfo var1 = GC.getCurrentServerEntry();
         return var1 != null && !var1.isRealm() && var1.address != null && !GC.isInSingleplayer() ? var1.address.trim() : "";
      } else {
         return "";
      }
   }

   private void WardrobeManager() {
      if (GC.player == null) {
         this.IllI1llIlI11I11II1Ill1I = false;
      } else {
         boolean var1 = GC.player.isDead() || GC.player.getHealth() <= 0.0F || GC.currentScreen instanceof DeathScreen;
         if (var1 && !this.IllI1llIlI11I11II1Ill1I) {
            this.Il1lll1IlI11III1();
         }

         this.IllI1llIlI11I11II1Ill1I = var1;
      }
   }

   public boolean UserSearchApi(long var1) {
      CloudSocial.I1l11IIlIIIll1l1lI1II var3 = this.social().IIl1IlII1III1IIl1IIl(var1);
      return !var3.IlllI11IlII1llIllll1().isEmpty();
   }

   private static boolean WardrobeItem(long var0) {
      return false;
   }

   private void CloudAvatarApi(long var1) {
      if (GC.player != null && GC.player.hurtTime > 0) {
         DamageSource var3 = GC.player.getRecentDamageSource();
         if (var3 != null && var3.getAttacker() instanceof PlayerEntity var4 && var4 != GC.player) {
            this.IlII111Il1Il = var1;
         }
      }
   }

   @EventTarget
   private void II1Il11l111II11IIl(I1IlII1l1l1lll var1) {
      I111IIll11l.l1I1IlllIlI var2 = var1.l1Il1lIlIlI1I11I1IlI1();
      if (!var1.l1lIlIl1I1()
         && var2.I1I1lll1lIII1Il1llll1() == 1
         && this.I11Il1I1IIl1IIll1l1I1.lIIIllIIIlIl1l1I1111lI1II11.isEnabled()
         && !this.WardrobeRepository()
         && !this.Il11I1IIIlI1111IIIIl.prefs().CloudPresence(var2.username())) {
         String var3 = var2.text().length() > 60 ? var2.text().substring(0, 60) + "…" : var2.text();
         Il11lIIlI111Il(var2.username() + ": " + var3);
      }
   }

   @EventTarget
   private void II1Il11l111II11IIl(KeyEvent var1) {
      this.llI11lllIII1llI1lI11IllllI1I = System.currentTimeMillis();
   }

   @EventTarget
   private void II1Il11l111II11IIl(lII1llllIIIl111IllIlI var1) {
      if (GC.isOnThread()) {
         if (var1.ll1l111lI1IIll() == GC.player) {
            this.Il1lll1IlI11III1();
         }
      }
   }

   private void l1I1lI1I11(long var1) {
      CloudPresence.II1Il11l111II11IIl var3 = this.IlIIlI11IllI11;
      if (var3 != null) {
         String var4 = "";
         if (GC.currentScreen instanceof DeathScreen var5 && var5.message != null) {
            var4 = var5.message.getString();
         } else if (var1 - var3.time() < 1500L) {
            return;
         }

         this.IlIIlI11IllI11 = null;
         if (!this.I1II1I1llIl11) {
            this.I1II1I1llIl11 = true;
            PartyMarks.jn.setToggled(true);
         }

         if (this.I11Il1I1IIl1IIll1l1I1.StringSetting.isEnabled() && this.Il11I1IIIlI1111IIIIl.ll1l1111ll1llII11llI11llIIII1()) {
            this.social()
               .II1Il11l111II11IIl(
                  var3.server(),
                  var3.dimension(),
                  var3.ll1I1I1Il1l111l1I11Ill11I11l1(),
                  var3.ll1II11l1lI1llI(),
                  var3.l11I1l1l11l111IIl1(),
                  var4,
                  var3.IIlI1lIlI1I1l1I11l1lII1IIlI(),
                  var3.ll1IlIIIII11l()
               );
         } else {
            this.social()
               .l1I1IlllIlI(
                  var3.server(),
                  var3.dimension(),
                  var3.ll1I1I1Il1l111l1I11Ill11I11l1(),
                  var3.ll1II11l1lI1llI(),
                  var3.l11I1l1l11l111IIl1(),
                  var4,
                  var3.IIlI1lIlI1I1l1I11l1lII1IIlI(),
                  var3.ll1IlIIIII11l()
               );
         }
      }
   }

   private CloudSocial social() {
      if (__avt == 23070) {
         return this.Il11I1IIIlI1111IIIIl.social();
      } else {
         throw new IllegalStateException();
      }
   }

   public void IllI1l1l1(String var1, String var2, String var3) {
      String var4 = var1.trim();
      if (!var4.isEmpty()) {
         String var5 = this.Il11I1IIIlI1111IIIIl.IllllI1lIIIIl1I1lll111();
         String var6 = var2.isEmpty() ? CloudManager.IlII1lII1lIIIll(var4.toLowerCase(Locale.ROOT)) : var2;
         this.l1IllIIlIIl11l1I1IlI1IIl11Il1l = var6;
         this.lI11lllIl1l1Il1IlI111lll1lI = var3;
         this.lll1lll1l1I1llII11lll = System.currentTimeMillis();
         if (var5.isEmpty() || !var5.equals(var6) || GC.world == null) {
            GC.execute(() -> {
               if (GC.world != null) {
                  GC.disconnect(ClientWorld.QUITTING_MULTIPLAYER_TEXT);
               }

               ServerInfo var2x = new ServerInfo(org.zenith.base.cloud.site.IllI1l1l1.display(var6), var4, ServerType.OTHER);
               ConnectScreen.connect(new MultiplayerScreen(new TitleScreen()), GC, ServerAddress.parse(var4), var2x, false, null);
            });
         }
      }
   }

   private void WardrobeSlot() {
      WardrobeManager var1 = WardrobeManager.l1llI1II111();
      if (var1 != null && this.Il11I1IIIlI1111IIIIl.ll1l1111ll1llII11llI11llIIII1()) {
         int var2 = this.I11Il1I1IIl1IIll1l1I1.Il111IlI1lI1I1IIIl11lll11l1I.getIndex();
         if (var1.version() != this.l11I111Il11I || var2 != this.l111lll1lIlIIIIll1Il1IlIl1) {
            this.l11I111Il11I = var1.version();
            this.l111lll1lIlIIIIll1Il1IlIl1 = var2;
            ArrayList var3 = new ArrayList();
            if (!this.I11Il1I1IIl1IIll1l1I1.IIIII1111111I11l1l1I1l1I1lI1l()) {
               Map var4 = var1.l1IlllIlI1IIIlll1llI11I1IIII();
               var3.addAll(var4.values());
            }

            this.social().IllI1l1l1(var3);
            lIlI1IIl1lI1II.info(
               "Гардероб: образ отправлен узлу — {} вещей, ник {}{}",
               new Object[]{
                  var3.size(),
                  this.Il11I1IIIlI1111IIIIl.CosmeticsCatalog(),
                  this.I11Il1I1IIl1IIll1l1I1.IIIII1111111I11l1l1I1l1I1lI1l() ? " (скрыт настройкой видимости косметики)" : ""
               }
            );
         }
      }
   }

   private boolean IllI1l1l1(I111IIll11l.lIll1Il1lll111l11l1I1llllI var1) {
      long var2 = System.currentTimeMillis();
      this.IIIII1lIIII11llI.values().removeIf(var2x -> var2 - var2x > 10000L);
      return this.IIIII1lIIII11llI.putIfAbsent(var1.uid() * 64L + var1.kind(), var2) == null;
   }

   public boolean II1Il11l111II11IIl(String var1, String var2, int var3) {
      if (GC.player != null && this.social().MotorRotationConfig()) {
         this.social()
            .II1Il11l111II11IIl(
               0L,
               this.Il11I1IIIlI1111IIIIl.IllllI1lIIIIl1I1lll111(),
               this.Il11I1IIIlI1111IIIIl.IIIlIIllI1I1lI111I11lIl1lIIl(),
               Math.floor(GC.player.getX()) + 0.5,
               Math.floor(GC.player.getY()),
               Math.floor(GC.player.getZ()) + 0.5,
               var1,
               var2,
               var3
            );
         return true;
      } else {
         return false;
      }
   }

   private void II1Il11l111II11IIl(CloudSocial var1) {
      CloudSocial.Animation var2 = var1.MotorClaudeRotationConfig();
      CloudSocial.Animation var3 = this.IlI1lIl1lIlII1lIlI1I1l1Ill;
      this.IlI1lIl1lIlII1lIlI1I1l1Ill = var2;
      if (var2 != null && var3 == null && !this.I1II1I1llIl11) {
         this.I1II1I1llIl11 = true;
         PartyMarks.jn.setToggled(true);
      }

      if (var3 != null && var2 != null && var3.lIllIIIll11llIlll1ll1l() == var2.lIllIIIll11llIlll1ll1l() && !this.WardrobeRepository()) {
         for (CloudSocial.I1lIIII1III1lIlIl1l var5 : var2.ll11IIll1l11l1l1111I1()) {
            if (var5.uid() != this.Il11I1IIIlI1111IIIIl.llIll1lIlIIlIlII()) {
               CloudSocial.I1lIIII1III1lIlIl1l var6 = var3.I1l1llll1llIlIl1II11II(var5.uid());
               if (var6 == null) {
                  Il11lIIlI111Il(String.format(t("cloud.party.toast.joined"), var5.username()));
               } else if (var6.I1IIl1lllI1111I1ll() != var5.I1IIl1lllI1111I1ll()
                  && !this.Il11I1IIIlI1111IIIIl.prefs().CloudSocial(var5.username())) {
                  Il11lIIlI111Il(String.format(t(var5.I1IIl1lllI1111I1ll() ? "cloud.party.toast.online" : "cloud.party.toast.offline"), var5.username()));
               }
            }
         }

         for (CloudSocial.I1lIIII1III1lIlIl1l var8 : var3.ll11IIll1l11l1l1111I1()) {
            if (var8.uid() != this.Il11I1IIIlI1111IIIIl.llIll1lIlIIlIlII() && var2.I1l1llll1llIlIl1II11II(var8.uid()) == null) {
               Il11lIIlI111Il(String.format(t("cloud.party.toast.left"), var8.username()));
            }
         }
      }
   }

   private void lIIll1llIll11I11Il(long var1) {
      if (var1 - this.l1lIlI1I1IIIIIlIIIlII11II >= 60000L && this.Il11I1IIIlI1111IIIIl.ll1l1111ll1llII11llI11llIIII1()) {
         this.l1lIlI1I1IIIIIlIIIlII11II = var1;
         if (!this.I11Il1I1IIl1IIll1l1I1.GroupSetting.isEnabled()) {
            this.ll1l1IIlIIIIl1l11lll = 0;
            this.l1IlIIllI1lllIIIIII1ll = 0;
         } else {
            if (this.ll1l1IIlIIIIl1l11lll > 0 || this.l1IlIIllI1lllIIIIII1ll > 0) {
               this.social().l1I1IlllIlI(Math.min(this.ll1l1IIlIIIIl1l11lll, 20), Math.min(this.l1IlIIllI1lllIIIIII1ll, 10));
               this.ll1l1IIlIIIIl1l11lll = Math.max(0, this.ll1l1IIlIIIIl1l11lll - 20);
               this.l1IlIIllI1lllIIIIII1ll = Math.max(0, this.l1IlIIllI1lllIIIIII1ll - 10);
            }
         }
      }
   }

   public boolean I1IIIIlI1I1l11IlIIII11Il1l() {
      return !this.II111I1llI1l1().isEmpty() && this.Il11I1IIIlI1111IIIIl.ll1l1111ll1llII11llI11llIIII1();
   }

   private void WardrobeItem() {
      if (GC.player != null && !GC.player.isDead() && !(GC.player.getHealth() <= 0.0F)) {
         PlayerInventory var1 = GC.player.getInventory();
         int var2 = Math.min(var1.size(), 64);
         long var3 = 1469598103934665603L;

         for (int var5 = 0; var5 < var2; var5++) {
            ItemStack var6 = var1.getStack(var5);
            var3 = (var3 ^ (var6.isEmpty() ? 0 : System.identityHashCode(var6.getItem()))) * 1099511628211L;
            var3 = (var3 ^ var6.getCount()) * 1099511628211L;
            var3 = (var3 ^ var6.getDamage()) * 1099511628211L;
         }

         if (var3 != this.lIIl1I1IIl1lIl1l) {
            this.lIIl1I1IIl1lIl1l = var3;
            ArrayList var10 = new ArrayList();

            for (int var11 = 0; var11 < var2; var11++) {
               ItemStack var7 = var1.getStack(var11);
               if (!var7.isEmpty()) {
                  var10.add(
                     new CloudSocial.l1I1IlllIlI(
                        Registries.ITEM.getId(var7.getItem()).toString(), Math.min(var7.getCount(), 127), Math.max(0, var7.getDamage()), var11, var7.hasGlint()
                     )
                  );
               }
            }

            this.IlI1I11Ill1lI1Il11IllII1ll = List.copyOf(var10);
         }
      }
   }

   @EventTarget
   private void II1Il11l111II11IIl(IlI11I1Il11 var1) {
      if (var1.II1I1IIlII().getStatus() == 3 && GC.world != null && !this.lIlIlIlI111IlII1lI1I11.isEmpty()) {
         if (var1.II1I1IIlII().getEntity(GC.world) instanceof PlayerEntity var2 && var2 != GC.player) {
            Long var4 = this.lIlIlIlI111IlII1lI1I11.remove(var2.getId());
            if (var4 != null && System.currentTimeMillis() - var4 < 6000L) {
               this.ll1l1IIlIIIIl1l11lll++;
            }
         }
      }
   }

   public static String l1I1IlllIlI(CloudSocial.I1l11IIlIIIll1l1lI1II var0) {
      String var1 = IIIl1llll1lIIlI1lIlII1l1lI1III(var0.l1II1IlIlIlIlI11I1());
      return var0.text().isEmpty() ? var1 : var1 + " · " + var0.text();
   }

   private static void Il11lIIlI111Il(String var0) {
      CloudManager.IIIl1lIl1I1111llIlI1IIlIlI(var0);
   }

   static String t(String var0) {
      org.zenith.II1Il11l111II11IIl var1 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
      return var1 == null ? var0 : var1.lIIl11l111lIIl1ll().translate(var0);
   }

   private void NetRegionManager(long var1) {
      String var3 = this.l11llIlIl1();
      if (!var3.equals(this.lastStatus)) {
         this.lastStatus = var3;
         this.Ill1I1IIl1l1lIIIlll11I1I1lll1 = var1;
      }

      String var4 = this.I11Il1I1IIl1IIll1l1I1.Il1Ill11IllII1.isEnabled() ? this.Il11I1IIIlI1111IIIIl.IllllI1lIIIIl1I1lll111() : "";
      String var5 = this.I11Il1I1IIl1IIll1l1I1.Il1Ill11IllII1.isEnabled() && GC.world != null ? ChatCompose.mode() : "";
      String var6 = this.I11Il1I1IIl1IIll1l1I1.I1II1lIIl11ll1.getValue() == null ? "" : this.I11Il1I1IIl1IIll1l1I1.I1II1lIIl11ll1.getValue().strip();
      String var7 = this.II111I1llI1l1();
      String var8 = var3 + "|" + var6 + "|" + var7 + "|" + var5 + "|" + var4;
      if (!var8.equals(this.IlIIIII1lI1ll) && var1 - this.I1llI111I1IlIIlIlIII1lI1 >= 1500L && this.Il11I1IIIlI1111IIIIl.ll1l1111ll1llII11llI11llIIII1()) {
         this.IlIIIII1lI1ll = var8;
         this.I1llI111I1IlIIlIlIII1lI1 = var1;
         this.social()
            .II1Il11l111II11IIl(new CloudSocial.I1l11IIlIIIll1l1lI1II(var3, var6, var7, var5, var4, this.Ill1I1IIl1l1lIIIlll11I1I1lll1));
      }
   }

   @EventTarget
   private void II1Il11l111II11IIl(lI1II1ll1IIlI1l1lIl1 var1) {
      if (var1.RenderScreenEvent()) {
         this.IlIIIII1lI1ll = "";
         this.l11I111Il11I = -1;
         this.l111lll1lIlIIIIll1Il1IlIl1 = -1;
         this.IlI1lIl1lIlII1lIlI1I1l1Ill = null;
      }
   }

   @EventTarget
   private void II1Il11l111II11IIl(lIllll1l1II1Il1Il var1) {
      I111IIll11l.lIll1Il1lll111l11l1I1llllI var2 = var1.lllIII1IIl111l111lI();
      boolean var3 = this.WardrobeRepository() || !this.I11Il1I1IIl1IIll1l1I1.l1Il1l1l11l.isEnabled();
      if (!var3 && l1IIl11lI(var2.kind()) && !this.IllI1l1l1(var2)) {
         var3 = true;
      }

      switch (var2.kind()) {
         case 12:
            long var8 = var2.lIll1II1l111IIIIII1l().has("uid") ? var2.lIll1II1l111IIIIII1l().get("uid").getAsLong() : 0L;
            if (var8 != 0L
               && var8 != this.Il11I1IIIlI1111IIIIl.llIll1lIlIIlIlII()
               && !this.WardrobeRepository()
               && !this.Il11I1IIIlI1111IIIIl.prefs().CloudPresence(var2.username())) {
               Il11lIIlI111Il(
                  String.format(
                     t("cloud.death.toast.mate"),
                     var2.username(),
                     (int)Math.floor(var2.lIll1II1l111IIIIII1l().get("x").getAsDouble()),
                     (int)Math.floor(var2.lIll1II1l111IIIIII1l().get("y").getAsDouble()),
                     (int)Math.floor(var2.lIll1II1l111IIIIII1l().get("z").getAsDouble())
                  )
               );
            }
            break;
         case 21:
            if (!var3 && !this.Il11I1IIIlI1111IIIIl.prefs().CloudPresence(var2.username())) {
               String var7 = org.zenith.base.cloud.site.IllI1l1l1.lIll1Il1lll111l11l1I1llllI(
                  CloudSocial.l1I1IlllIlI(var2.lIll1II1l111IIIIII1l(), "server"),
                  CloudSocial.l1I1IlllIlI(var2.lIll1II1l111IIIIII1l(), "mode")
               );
               Il11lIIlI111Il(
                  String.format(
                     t("cloud.join.toast.invited"),
                     var2.username(),
                     var7.isEmpty() ? CloudSocial.l1I1IlllIlI(var2.lIll1II1l111IIIIII1l(), "join") : var7
                  )
               );
            }
            break;
         case 41:
            if (!var3 && !this.Il11I1IIIlI1111IIIIl.prefs().CloudPresence(var2.username())) {
               Il11lIIlI111Il(
                  String.format(t("cloud.party.toast.invited"), var2.username(), CloudSocial.l1I1IlllIlI(var2.lIll1II1l111IIIIII1l(), "name"))
               );
            }
            break;
         case 46:
            if (!var3 && !this.Il11I1IIIlI1111IIIIl.prefs().CloudPresence(var2.username())) {
               Il11lIIlI111Il(
                  String.format(t("cloud.room.toast.invited"), var2.username(), CloudSocial.l1I1IlllIlI(var2.lIll1II1l111IIIIII1l(), "name"))
               );
            }
            break;
         case 49:
            String var6 = CloudSocial.l1I1IlllIlI(var2.lIll1II1l111IIIIII1l(), "code");
            if (!var6.isEmpty() && !"mate_gone".equals(var6)) {
               Il11lIIlI111Il(t("cloud.notice." + var6));
            }
            break;
         case 51:
            if (this.I11Il1I1IIl1IIll1l1I1.lIIIllIIIlIl1l1I1111lI1II11.isEnabled()
               && !this.WardrobeRepository()
               && !this.Il11I1IIIlI1111IIIIl.prefs().CloudPresence(var2.username())) {
               String var4 = CloudSocial.l1I1IlllIlI(var2.lIll1II1l111IIIIII1l(), "text");
               Il11lIIlI111Il(String.format(t("cloud.dm.toast"), var2.username(), var4.length() > 60 ? var4.substring(0, 60) + "…" : var4));
            }
      }
   }

   public static final class II1Il11l111II11IIl {
      private final String l111lIII11I11l1II;
      private final String lIIIlIlll1l1l1IIll1IlI1;
      private final double I1IIIIllll;
      private final double ll1lllllllII1Il1l1;
      private final double IIIlIIlII;
      private final List<CloudSocial.l1I1IlllIlI> I11111lIIll11Il1;
      private final int Il11I1Il1lI11lllll1I1I1l;
      private final long IlII1IIll1;
      private static final int __avt = 23070;

      private II1Il11l111II11IIl(
         String var1, String var2, double var3, double var5, double var7, List<CloudSocial.l1I1IlllIlI> var9, int var10, long var11
      ) {
         this.l111lIII11I11l1II = var1;
         this.lIIIlIlll1l1l1IIll1IlI1 = var2;
         this.I1IIIIllll = var3;
         this.ll1lllllllII1Il1l1 = var5;
         this.IIIlIIlII = var7;
         this.I11111lIIll11Il1 = var9;
         this.Il11I1Il1lI11lllll1I1I1l = var10;
         this.IlII1IIll1 = var11;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public long time() {
         return this.IlII1IIll1;
      }

      public double ll1II11l1lI1llI() {
         return this.ll1lllllllII1Il1l1;
      }

      public double ll1I1I1Il1l111l1I11Ill11I11l1() {
         return this.I1IIIIllll;
      }

      public String dimension() {
         return this.lIIIlIlll1l1l1IIll1IlI1;
      }

      public List<CloudSocial.l1I1IlllIlI> IIlI1lIlI1I1l1I11l1lII1IIlI() {
         return this.I11111lIIll11Il1;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "server=" + this.l111lIII11I11l1II + ", " + "dimension=" + this.lIIIlIlll1l1l1IIll1IlI1 + ", " + "x=" + this.I1IIIIllll + ", " + "y=" + this.ll1lllllllII1Il1l1 + ", " + "z=" + this.IIIlIIlII + ", " + "items=" + this.I11111lIIll11Il1 + ", " + "xp=" + this.Il11I1Il1lI11lllll1I1I1l + ", " + "time=" + this.IlII1IIll1 + "]";
      }

      public String server() {
         return this.l111lIII11I11l1II;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.l111lIII11I11l1II, this.lIIIlIlll1l1l1IIll1IlI1, this.I1IIIIllll, this.ll1lllllllII1Il1l1, this.IIIlIIlII, this.I11111lIIll11Il1, this.Il11I1Il1lI11lllll1I1I1l, this.IlII1IIll1);
      }

      public int ll1IlIIIII11l() {
         return this.Il11I1Il1lI11lllll1I1I1l;
      }

      public double l11I1l1l11l111IIl1() {
         return this.IIIlIIlII;
      }
   }
}
