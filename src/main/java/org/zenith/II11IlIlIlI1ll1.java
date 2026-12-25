package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Util;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;

public final class II11IlIlIlI1ll1 implements Globals {
   private static final Logger IlllI11II1 = LoggerFactory.getLogger("Zenith/Voice");
   private static final Gson lI1Il1IIlIlIlII1I1II11Il1Il1 = new GsonBuilder().setPrettyPrinting().create();
   private static final double I1lll11lI1ll1IIllIIl1111 = 4.0;
   private static final double l11I11II1lIl1IIllI1I1l111 = 32.0;
   private static final double I1lIIllI1l11I1 = 1.62;
   private static final int[] ll1II1IlII1 = new int[]{16, 48, 96};
   public final BooleanSetting enabled = new BooleanSetting("gui.voice.enabled", "gui.voice.enabled.desc", false);
   public final ModeSetting activation = new ModeSetting(
      "gui.voice.activation", "gui.voice.activation.desc", "gui.voice.activation.ptt", "gui.voice.activation.voice"
   );
   public final KeybindSetting talkKey = new KeybindSetting(
      "gui.voice.talkKey", "gui.voice.talkKey.desc", 86, () -> this.activation.lI1IlIl1I11II111l11l(0)
   );
   public final KeybindSetting radioKey = new KeybindSetting("gui.voice.radioKey", "gui.voice.radioKey.desc", -1);
   public final NumberSetting sensitivity = new NumberSetting(
      "gui.voice.sensitivity", 60.0F, 0.0F, 100.0F, 5.0F, "gui.voice.sensitivity.desc", " %", null
   );
   public final NumberSetting volume = new NumberSetting(
      "gui.voice.volume", 100.0F, 0.0F, 200.0F, 5.0F, "gui.voice.volume.desc", " %", null
   );
   public final NumberSetting radioVolume = new NumberSetting(
      "gui.voice.radioVolume", 80.0F, 0.0F, 200.0F, 5.0F, "gui.voice.radioVolume.desc", " %", null
   );
   public final ModeSetting range = new ModeSetting(
      "gui.voice.range", "gui.voice.range.desc", "gui.voice.range.whisper", "gui.voice.range.normal", "gui.voice.range.loud"
   );
   public final NumberSetting micGain = new NumberSetting(
      "gui.voice.micGain", 100.0F, 0.0F, 300.0F, 5.0F, "gui.voice.micGain.desc", " %", null
   );
   public final lIIlIlll1IlIl1 input = new lIIlIlll1IlIl1(
      "gui.voice.input", "gui.voice.input.desc", "gui.voice.device.default", I11lI1lI1llI1ll1Il11111::display
   );
   public final lIIlIlll1IlIl1 output = new lIIlIlll1IlIl1(
      "gui.voice.output", "gui.voice.output.desc", "gui.voice.device.default", I11lI1lI1llI1ll1Il11111::display
   );
   public final BooleanSetting denoise = new BooleanSetting("gui.voice.denoise", "gui.voice.denoise.desc", true);
   public final BooleanSetting acceptRadio = new BooleanSetting("gui.voice.acceptRadio", "gui.voice.acceptRadio.desc", true);
   public final BooleanSetting spatial = new BooleanSetting("gui.voice.spatial", "gui.voice.spatial.desc", true);
   public final BooleanSetting hrtf = new BooleanSetting(
      "gui.voice.hrtf", "gui.voice.hrtf.desc", false, this.spatial::isEnabled
   );
   public final ModeSetting quality = new ModeSetting(
      "gui.voice.quality", "gui.voice.quality.desc", "gui.voice.quality.low", "gui.voice.quality.normal", "gui.voice.quality.high"
   );
   public final BooleanSetting overlay = new BooleanSetting("gui.voice.overlay", "gui.voice.overlay.desc", true);
   public final BooleanSetting heads = new BooleanSetting("gui.voice.heads", "gui.voice.heads.desc", true);
   public final KeybindSetting muteKey = new KeybindSetting("gui.voice.muteKey", "gui.voice.muteKey.desc", -1);
   public final KeybindSetting deafenKey = new KeybindSetting("gui.voice.deafenKey", "gui.voice.deafenKey.desc", -1);
   public final KeybindSetting partyKey = new KeybindSetting("gui.voice.partyKey", "gui.voice.partyKey.desc", -1);
   public final KeybindSetting roomKey = new KeybindSetting("gui.voice.roomKey", "gui.voice.roomKey.desc", -1);
   public final KeybindSetting whisperKey = new KeybindSetting("gui.voice.whisperKey", "gui.voice.whisperKey.desc", -1);
   public final ModeSetting defaultChannel = new ModeSetting(
      "gui.voice.defaultChannel", "gui.voice.defaultChannel.desc", "gui.voice.channel.near", "gui.voice.channel.party", "gui.voice.channel.room"
   );
   public final BooleanSetting rnnoise = new BooleanSetting("gui.voice.rnnoise", "gui.voice.rnnoise.desc", true, this.denoise::isEnabled);
   public final BooleanSetting muffle = new BooleanSetting("gui.voice.muffle", "gui.voice.muffle.desc", true);
   public final NumberSetting channelVolume = new NumberSetting(
      "gui.voice.channelVolume", 100.0F, 0.0F, 200.0F, 5.0F, "gui.voice.channelVolume.desc", " %", null
   );
   private final Map<Long, II11IlIlIlI1ll1.II1Il11l111II11IIl> I11I11lI1111ll111 = new HashMap<>();
   private Map<Long, Float> l11lIl1lllIlI1lII1lI;
   private final File Ill1111llIl = new File(org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll, "voice.json");
   private String llll111llIIII111 = "";
   private int I1Il1IIIIllII1l11I1lIIIIlIlIl;
   private final II1lIIllI1l1IIlIIII ll1IlIlll111I1lll1IlI1lIlIl = new II1lIIllI1l1IIlIIII(new II1lIIllI1l1IIlIIII.IllI1l1l1() {
      private static final int __avt = 23070;

      @Override
      public boolean I1l1I111Il1l1111IIl1Il() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         CloudManager var1 = II11IlIlIlI1ll1.cloud();
         return II11IlIlIlI1ll1.this.enabled.isEnabled() && var1 != null && var1.ChatReceiveEvent();
      }

      @Override
      public void l1lll11l1l(int var1, int var2, int var3, byte[] var4, int var5) {
         if (__avt == 23070) {
            CloudManager var6 = II11IlIlIlI1ll1.cloud();
            if (var6 != null) {
               var6.II1Il11l111II11IIl(var1, var2, var3, var4, var5);
            }
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   });
   private int I11lI1lIIl1lllIIll = -1;
   private boolean IIlllIlIIl1I1IIllll1II11;
   private boolean lIl1Ill11II;
   private boolean I1I1llIIIII1ll1IlI1l;
   private long I1II1II1Ill1lII11lll1lI;
   private static final long IIl1I1IllI = 1500L;
   private String l1lI11l1lIlIII11l1 = "";
   private String Illl11I1II1lI1I11II = "";
   public static final int I1ll1IlI11lII11 = 124;
   private static final int __avt = __aetherealVaultGate();

   public void II1Il11l111II11IIl(Render2DEvent var1) {
   }

   private void l1lI1l1111II111I11l() {
      JsonObject var1 = this.II1l11Il1I1I();
      this.llll111llIIII111 = var1.toString();
      this.write(lI1Il1IIlIlIlII1I1II11Il1Il1.toJson(var1));
   }

   private int l111111ll1I1IIllIlIII111I11I1() {
      CloudManager var1 = cloud();
      CloudSocial var2 = var1 == null ? null : var1.social();
      if (var2 != null && var2.I1llI1lI1II1l1lI1IlIl() != 0L && IllIlII1l1IIII11lllll1III1.IllI1l1l1(this.whisperKey)) {
         return 16;
      } else if (var2 != null && var2.l1I1llll1llIIl11llll() != null && IllIlII1l1IIII11lllll1III1.IllI1l1l1(this.roomKey)) {
         return 8;
      } else if (var2 != null && var2.MotorRotationConfig() && IllIlII1l1IIII11lllll1III1.IllI1l1l1(this.partyKey)) {
         return 4;
      } else {
         return IllIlII1l1IIII11lllll1III1.IllI1l1l1(this.radioKey) ? 1 : 0;
      }
   }

   public int PacketEvent() {
      CloudManager var1 = cloud();
      return var1 == null ? -1 : var1.PacketEvent();
   }

   public void setEnabled(boolean var1) {
      if (this.enabled.isEnabled() != var1) {
         this.enabled.setEnabled(var1);
      }

      this.apply();
   }

   public String lIlIl1l1ll1111lIllIl1lII1l() {
      II11IlIlIlI1ll1.IllI1l1l1 var1 = this.l1lI1I11II11l1111111lIII();
      String var2 = t("gui.voice.status." + var1.name().toLowerCase(Locale.ROOT));
      if (var1 == II11IlIlIlI1ll1.IllI1l1l1.Il1II1I11IIlIII1I1IIIllII) {
         return var2 + ": " + this.ll1IlIlll111I1lll1IlI1lIlIl.IIIIll111IlI1I1I1I11I();
      } else {
         return var1 == II11IlIlIlI1ll1.IllI1l1l1.I1lI1lI1l1111llI1IIlI1l1I
            ? var2 + ": " + this.ll1IlIlll111I1lll1IlI1lIlIl.lIl11l11l11l1ll1l1IIIIl1llllII()
            : var2;
      }
   }

   public int I11lI1llIIlI1l11I1II() {
      return this.llI1I1Il1IlIIll1IIl111ll111I().llIIlII1l() / 1000;
   }

   private void lI1lI1I11lIIlII111l111ll() {
      boolean var1 = this.activation.lI1IlIl1I11II111l11l(0) && IllIlII1l1IIII11lllll1III1.IllI1l1l1(this.talkKey);
      this.ll1IlIlll111I1lll1IlI1lIlIl.II1Il11l111II11IIl(var1, this.l111111ll1I1IIllIlIII111I11I1());
   }

   public boolean lIIIllll1IllI111I1III() {
      return this.I1I1llIIIII1ll1IlI1l;
   }

   public void shutdown() {
      this.I1I1llIIIII1ll1IlI1l = false;
      this.l1lI1l1111II111I11l();
      if (this.ll1IlIlll111I1lll1IlI1lIlIl.l1lllI11l1Ill111I1llllI1ll1l1()) {
         this.ll1IlIlll111I1lll1IlI1lIlIl.stop();
      }
   }

   private void Il1I11lIll1I1lI11lIlII1ll() {
      if (++this.I1Il1IIIIllII1l11I1lIIIIlIlIl % 20 == 0) {
         JsonObject var1 = this.II1l11Il1I1I();
         String var2 = var1.toString();
         if (!var2.equals(this.llll111llIIII111)) {
            this.llll111llIIII111 = var2;
            String var3 = lI1Il1IIlIlIlII1I1II11Il1Il1.toJson(var1);
            Util.getIoWorkerExecutor().execute(() -> this.write(var3));
         }
      }
   }

   public void l1Il11l1l1() {
      this.input.NetRegionManager(I11lI1lI1llI1ll1Il11111.ll1ll1I1l1I1II1l1111l());
      this.output.NetRegionManager(I11lI1lI1llI1ll1Il11111.Il1Il1lI1l1llI11l1());
      this.l1lI11l1lIlIII11l1 = I11lI1lI1llI1ll1Il11111.l1lIIlI1IIlI1l();
      this.Illl11I1II1lI1I11II = I11lI1lI1llI1ll1Il11111.l11ll11IllllI1lIlll();
      this.IIlllIlIIl1I1IIllll1II11 = true;
   }

   private PlayerEntity II11IlIlIlI1ll1(String var1) {
      if (GC.world != null && var1 != null && !var1.isEmpty()) {
         for (PlayerEntity var3 : GC.world.getPlayers()) {
            if (var3 != GC.player && var1.equalsIgnoreCase(var3.getGameProfile().name())) {
               return var3;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static CloudManager cloud() {
      if (__avt == 23070) {
         org.zenith.II1Il11l111II11IIl var0 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
         return var0 == null ? null : var0.FriendPreferences();
      } else {
         throw new IllegalStateException();
      }
   }

   public void l111IlI1IIIl11I1II1l1l() {
      CloudManager var1 = cloud();
      if (var1 != null) {
         var1.l111IlI1IIIl11I1II1l1l();
      }
   }

   public String inputName() {
      String var1 = l1lI1l11Il1lI1lII(this.ll1IlIlll111I1lll1IlI1lIlIl.II11llII1l11lllIIl1I1l1());
      String var2 = this.input.I11l1llII1Il();
      return I11lI1lI1llI1ll1Il11111.display(!var1.isEmpty() ? var1 : (!var2.isEmpty() ? var2 : this.l1lI11l1lIlIII11l1));
   }

   @EventTarget
   public void onRender2D(Render2DEvent var1) {
      if (this.ll1IlIlll111I1lll1IlI1lIlIl.l1lllI11l1Ill111I1llllI1ll1l1()) {
         this.lI1lI1I11lIIlII111l111ll();
         this.IlII1lII1lIIIll(var1.getTickDelta());
         ZenithStyle var2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
         if (var2 != null) {
            if (this.heads.isEnabled()) {
               this.II1Il11l111II11IIl(var1.l1llII1IIlIlIIlI1(), var2, var1.getTickDelta());
            }

            if (this.overlay.isEnabled()) {
               this.II1Il11l111II11IIl(var1.l1llII1IIlIlIIlI1(), var2);
            }
         }
      }
   }

   public II11IlIlIlI1ll1.IllI1l1l1 l1lI1I11II11l1111111lIII() {
      if (this.I1I1llIIIII1ll1IlI1l) {
         return II11IlIlIlI1ll1.IllI1l1l1.III1IIl1ll1II1IIllllI11IIll11l;
      }

      if (!this.ll1IlIlll111I1lll1IlI1lIlIl.l1lllI11l1Ill111I1llllI1ll1l1()) {
         return II11IlIlIlI1ll1.IllI1l1l1.l111llllllI1;
      }

      CloudManager var1 = cloud();
      if (!this.ll1IlIlll111I1lll1IlI1lIlIl.IIIIll111IlI1I1I1I11I().isEmpty()) {
         return II11IlIlIlI1ll1.IllI1l1l1.Il1II1I11IIlIII1I1IIIllII;
      }

      if (!this.ll1IlIlll111I1lll1IlI1lIlIl.lIl11l11l11l1ll1l1IIIIl1llllII().isEmpty()) {
         return II11IlIlIlI1ll1.IllI1l1l1.I1lI1lI1l1111llI1IIlI1l1I;
      }

      if (var1 == null || !var1.RenderScreenEvent()) {
         return II11IlIlIlI1ll1.IllI1l1l1.lI1Ill11lIIlI11II1l11l1I11llll;
      }

      if (!var1.ChatReceiveEvent()) {
         return II11IlIlIlI1ll1.IllI1l1l1.lII11lIIlI1l111IlIlI1llllI;
      }

      if (this.ll1IlIlll111I1lll1IlI1lIlIl.Ill11ll11lll1Il11lIllll1lI1l1()) {
         return II11IlIlIlI1ll1.IllI1l1l1.lIllI11Ill111Il111I1lll;
      }

      if (this.ll1IlIlll111I1lll1IlI1lIlIl.lI1IlI111IIlIIIIlIlI1lIl()) {
         return II11IlIlIlI1ll1.IllI1l1l1.I1I1llIlIll11II;
      }

      if (this.ll1IlIlll111I1lll1IlI1lIlIl.lII1III1IlIl1l1lI1l11I()) {
         int var3 = this.ll1IlIlll111I1lll1IlI1lIlIl.l1l1l11lllII1l1IlII1ll() != 0
            ? this.ll1IlIlll111I1lll1IlI1lIlIl.l1l1l11lllII1l1IlII1ll()
            : this.llIIIIIlIll11IlI1lIll11II();
         if ((var3 & 16) != 0) {
            return II11IlIlIlI1ll1.IllI1l1l1.l111I1I1lI1111l1lI111;
         } else if ((var3 & 8) != 0) {
            return II11IlIlIlI1ll1.IllI1l1l1.I1I111lIlIIl1;
         } else if ((var3 & 4) != 0) {
            return II11IlIlIlI1ll1.IllI1l1l1.lIlIII11l1l1lllI111;
         } else {
            return (var3 & 1) != 0 ? II11IlIlIlI1ll1.IllI1l1l1.I11lIIIIlIll11IlIIlll : II11IlIlIlI1ll1.IllI1l1l1.lI1IlI11IIll111Ill;
         }
      } else {
         l1I1lI1I11 var2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().CloudPresence();
         return var2 == null || var2.KeybindSetting.isEnabled() && var2.Il1Ill11IllII1.isEnabled()
            ? II11IlIlIlI1ll1.IllI1l1l1.I11IlIl11IllIIIll1
            : II11IlIlIlI1ll1.IllI1l1l1.l1ll1IIl1II1I1ll1I1Ill111;
      }
   }

   private float II1Il11l111II11IIl(long var1, Vec3d var3, Vec3d var4) {
      II11IlIlIlI1ll1.II1Il11l111II11IIl var5 = this.I11I11lI1111ll111.computeIfAbsent(var1, var0 -> new II11IlIlIlI1ll1.II1Il11l111II11IIl());
      long var6 = System.currentTimeMillis();
      if (var6 - var5.at > 150L) {
         var5.target = this.l1I1IlllIlI(var3, var4);
         var5.at = var6;
      }

      var5.value = var5.value + (var5.target - var5.value) * 0.25F;
      return var5.value;
   }

   public String llllIll11l1I111III() {
      String var1 = l1lI1l11Il1lI1lII(this.ll1IlIlll111I1lll1IlI1lIlIl.lll11l1llI11llllI1I1II());
      String var2 = this.output.I11l1llII1Il();
      return I11lI1lI1llI1ll1Il11111.display(!var1.isEmpty() ? var1 : (!var2.isEmpty() ? var2 : this.Illl11I1II1lI1I11II));
   }

   private void Il1IlI1ll1I1() {
      CloudManager var1 = cloud();
      if (var1 != null && var1.ChatReceiveEvent()) {
         int var2 = this.ll1IlIlll111I1lll1IlI1lIlIl.Ill11ll11lll1Il11lIllll1lI1l1() ? 0 : 1 | (this.acceptRadio.isEnabled() ? 2 : 0);
         if (var2 != this.I11lI1lIIl1lllIIll) {
            var1.IllI1l1l1(var2);
            this.I11lI1lIIl1lllIIll = var2;
         }
      }
   }

   public String llII1lI1I1l(long var1) {
      CloudManager var3 = cloud();
      if (var3 == null) {
         return "#" + var1;
      }

      I1lIl1lIIl1l111lllIlIIlIIlI1 var4 = var3.state().I1lIl1lIIl1l111lllIlIIlIIlI1(var1);
      if (var4 != null) {
         return l1I1IlllIlI(var4);
      }

      CloudSocial.I1I1lI111lII1 var5 = var3.social().l1I1llll1llIIl11llll();
      if (var5 != null) {
         for (CloudSocial.I1lIIII1III1lIlIl1l var7 : var5.ll11IIll1l11l1l1111I1()) {
            if (var7.uid() == var1) {
               return var7.CosmeticsCatalog().isEmpty() ? var7.username() : var7.CosmeticsCatalog();
            }
         }
      }

      return var3.social().IIIlll111l111(var1);
   }

   public float II11IlllI1111Ill11II() {
      return -10.0F - this.sensitivity.IlIIl1IIl1IlI1IIl1Il1() * 0.6F;
   }

   public II1lIIllI1l1IIlIIII lIIl111Ill11lIlI11IlIl1lIIIl() {
      if (__avt == 23070) {
         return this.ll1IlIlll111I1lll1IlI1lIlIl;
      } else {
         throw new IllegalStateException();
      }
   }

   private static String t(String var0) {
      return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var0);
   }

   public static void II1Il11l111II11IIl(CustomDrawContext var0, float var1, float var2, float var3, Color var4) {
      float var5 = MathHelper.clamp((var3 + 60.0F) / 45.0F, 0.0F, 1.0F);
      long var6 = System.currentTimeMillis();

      for (int var8 = 0; var8 < 3; var8++) {
         float var9 = 0.55F + 0.45F * (float)Math.sin(var6 / 90.0 + var8 * 1.7);
         float var10 = 2.0F + 6.0F * var5 * (var8 == 1 ? 1.0F : 0.7F) * (var5 > 0.0F ? var9 : 0.0F);
         var0.drawRoundedRect(
            var1 + var8 * 4.0F,
            var2 - var10 / 2.0F,
            2.5F,
            var10,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.2F),
            var4.I1lllIIlIlll(var5 > 0.0F ? 1.0F : 0.35F)
         );
      }
   }

   private void apply() {
      boolean var1 = this.enabled.isEnabled() || this.I1I1llIIIII1ll1IlI1l;
      if (var1 && !this.ll1IlIlll111I1lll1IlI1lIlIl.l1lllI11l1Ill111I1llllI1ll1l1()) {
         if (!this.IIlllIlIIl1I1IIllll1II11) {
            this.l1Il11l1l1();
         }

         this.ll1IlIlll111I1lll1IlI1lIlIl.l1I1IlllIlI(this.llI1I1Il1IlIIll1IIl111ll111I());
      }

      CloudManager var2 = cloud();
      if (this.enabled.isEnabled() && this.ll1IlIlll111I1lll1IlI1lIlIl.l1lllI11l1Ill111I1llllI1ll1l1() && !this.lIl1Ill11II) {
         if (var2 != null) {
            var2.II1Il11l111II11IIl(this.ll1IlIlll111I1lll1IlI1lIlIl::l1I1IlllIlI);
         }

         this.lIl1Ill11II = true;
         this.I11lI1lIIl1lllIIll = -1;
         this.Il1IlI1ll1I1();
      } else if (!this.enabled.isEnabled() && this.lIl1Ill11II) {
         if (var2 != null) {
            var2.II1Il11l111II11IIl(null);
            var2.IllI1l1l1(0);
         }

         this.lIl1Ill11II = false;
         this.I11lI1lIIl1lllIIll = -1;
      }

      if (!var1 && this.ll1IlIlll111I1lll1IlI1lIlIl.l1lllI11l1Ill111I1llllI1ll1l1()) {
         this.ll1IlIlll111I1lll1IlI1lIlIl.stop();
      }
   }

   private void IlII1lII1lIIIll(float var1) {
      Set var2 = this.ll1IlIlll111I1lll1IlI1lIlIl.IIllI1lllI1IlII11l111l();
      if (var2.isEmpty()) {
         this.ll1IlIlll111I1lll1IlI1lIlIl.l1lll11l1l(Map.of());
      } else {
         CloudManager var3 = cloud();
         Map var4 = this.l11lIl1lllIlI1lII1lI != null ? this.l11lIl1lllIlI1lII1lI : this.ll1lI1lIlIIl();
         float var5 = this.volume.IlIIl1IIl1IlI1IIl1Il1() / 100.0F;
         float var6 = this.radioVolume.IlIIl1IIl1IlI1IIl1Il1() / 100.0F;
         HashMap var7 = new HashMap();
         Camera var8 = GC.gameRenderer == null ? null : GC.gameRenderer.getCamera();
         Vec3d var9 = var8 == null ? null : var8.getCameraPos();
         Vec3d var10 = GC.player == null ? null : GC.player.getCameraPosVec(var1);
         double var11 = var8 == null ? 0.0 : Math.toRadians(var8.getYaw());
         double var13 = var8 == null ? 0.0 : Math.toRadians(var8.getPitch());
         Vec3d var15 = new Vec3d(-Math.sin(var11) * Math.cos(var13), -Math.sin(var13), Math.cos(var11) * Math.cos(var13));
         Vec3d var16 = new Vec3d(-Math.cos(var11), 0.0, -Math.sin(var11));
         Vec3d var17 = var16.crossProduct(var15);

         for (long var19 : var2) {
            Float var21 = (Float)var4.get(var19);
            if (var21 != null && var3 != null) {
               int var22 = this.ll1IlIlll111I1lll1IlI1lIlIl.lI1lIIlIIll1(var19);
               if ((var22 & 1) != 0) {
                  var7.put(var19, new II1lIIllI1l1IIlIIII.l1I1IlllIlI(0.0F, 0.0F, 0.0F, var6 * var21));
               } else if ((var22 & 28) != 0) {
                  float var29 = (var22 & 16) != 0 ? 1.1F : 1.0F;
                  var7.put(
                     var19,
                     new II1lIIllI1l1IIlIIII.l1I1IlllIlI(0.0F, 0.0F, 0.0F, var5 * var21 * var29 * this.channelVolume.IlIIl1IIl1IlI1IIl1Il1() / 100.0F)
                  );
               } else {
                  I1lIl1lIIl1l111lllIlIIlIIlI1 var23 = var3.state().I1lIl1lIIl1l111lllIlIIlIIlI1(var19);
                  Vec3d var24 = var23 != null && var10 != null ? this.II1Il11l111II11IIl(var23, var10, var1, var3) : null;
                  if (var24 != null && var9 != null) {
                     float var25 = l1I1IlllIlI(var24.distanceTo(var10), this.ll1IlIlll111I1lll1IlI1lIlIl.ll1lII1l1I1IlIl1II1(var19));
                     if (!(var25 <= 0.0F)) {
                        float var26 = var5 * var21 * var25;
                        float var27 = this.muffle.isEnabled() ? this.II1Il11l111II11IIl(var19, var10, var24) : 0.0F;
                        if (!this.spatial.isEnabled()) {
                           var7.put(var19, new II1lIIllI1l1IIlIIII.l1I1IlllIlI(0.0F, 0.0F, 0.0F, var26, var27));
                        } else {
                           Vec3d var28 = var24.subtract(var9);
                           var7.put(
                              var19,
                              new II1lIIllI1l1IIlIIII.l1I1IlllIlI(
                                 (float)var28.dotProduct(var16), (float)var28.dotProduct(var17), (float)(-var28.dotProduct(var15)), var26, var27
                              )
                           );
                        }
                     }
                  }
               }
            }
         }

         this.ll1IlIlll111I1lll1IlI1lIlIl.l1lll11l1l(var7);
      }
   }

   public static String l1I1IlllIlI(I1lIl1lIIl1l111lllIlIIlIIlI1 var0) {
      return var0.CosmeticsCatalog() != null && !var0.CosmeticsCatalog().isEmpty() ? var0.CosmeticsCatalog() : var0.username();
   }

   public int l1Il11l1l1_R1() {
      return 0;
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, ZenithStyle var2) {
      ArrayList var3 = new ArrayList();
      II11IlIlIlI1ll1.IllI1l1l1 var4 = this.l1lI1I11II11l1111111lIII();
      if (var4 != II11IlIlIlI1ll1.IllI1l1l1.I11IlIl11IllIIIll1) {
         boolean var5 = var4 == II11IlIlIlI1ll1.IllI1l1l1.lI1IlI11IIll111Ill
            || var4 == II11IlIlIlI1ll1.IllI1l1l1.I11lIIIIlIll11IlIIlll
            || var4 == II11IlIlIlI1ll1.IllI1l1l1.III1IIl1ll1II1IIllllI11IIll11l
            || var4 == II11IlIlIlI1ll1.IllI1l1l1.lIlIII11l1l1lllI111
            || var4 == II11IlIlIlI1ll1.IllI1l1l1.I1I111lIlIIl1
            || var4 == II11IlIlIlI1ll1.IllI1l1l1.l111I1I1lI1111l1lI111;
         var3.add(
            new II11IlIlIlI1ll1.l1I1IlllIlI(
               this.lIlIl1l1ll1111lIllIl1lII1l(),
               this.lIIl1lI1I11II11IIIIlllII1Il1ll(),
               var5 ? this.ll1IlIlll111I1lll1IlI1lIlIl.lIII1I11Il1IlIIlll11llIIlll1l() : -100.0F,
               false,
               true
            )
         );
      }

      CloudManager var17 = cloud();
      if (var17 != null) {
         for (long var7 : this.ll1IlIlll111I1lll1IlI1lIlIl.IIllI1lllI1IlII11l111l()) {
            if (this.ll1IlIlll111I1lll1IlI1lIlIl.llI1l111111I1lll1IIl11lllIIl1(var7) && var7 != -1L) {
               boolean var9 = this.ll1IlIlll111I1lll1IlI1lIlIl.Il11lIIlI111Il(var7);
               String var10 = this.llII1lI1I1l(var7);
               int var11 = this.ll1IlIlll111I1lll1IlI1lIlIl.lI1lIIlIIll1(var7);
               if ((var11 & 16) != 0) {
                  var10 = var10 + " · " + t("gui.voice.tag.whisper");
               } else if ((var11 & 4) != 0) {
                  var10 = var10 + " · " + t("gui.voice.tag.party");
               } else if ((var11 & 8) != 0) {
                  var10 = var10 + " · " + t("gui.voice.tag.room");
               }

               var3.add(
                  new II11IlIlIlI1ll1.l1I1IlllIlI(
                     var10,
                     var9 ? new Color(-10443270) : var2.getPrimaryColor().lI11lIl11Il11111llll(),
                     this.ll1IlIlll111I1lll1IlI1lIlIl.IlI11II1l1Ill1lllIl1(var7),
                     var9,
                     false
                  )
               );
            }
         }
      }

      if (l1IIlllI1II11l.ll1llllllI11ll1IlIl1III()) {
         this.II1Il11l111II11IIl(var4, var3);
      } else if (!var3.isEmpty()) {
         Font var18 = Fonts.NEW_MEDIUM.getFont(7.0F);
         float var19 = GuiStyle.PADDING.intValue();
         float var8 = var18.height() + var19;
         float var20 = 6.0F;
         float var21 = GC.getWindow().getScaledHeight() * 0.38F;
         org.zenith.utility.render.display.base.II1Il11l111II11IIl var22 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
            Interface.IlIll1l111II1I() * 0.6F
         );

         for (II11IlIlIlI1ll1.l1I1IlllIlI var13 : var3) {
            String var14 = var13.Il111Ill1IIIl ? var13.IlIIIl1I111III + " · " + t("gui.voice.radioTag") : var13.IlIIIl1I111III;
            float var15 = var19 + 8.0F + var18.width(var14) + 5.0F + 12.0F + var19;
            var1.drawRoundedRect(var20, var21, var15, var8, var22, var2.getHudBackground().lI11lIl11Il11111llll());
            var1.drawRoundedRect(
               var20 + var19,
               var21 + (var8 - 4.0F) / 2.0F,
               4.0F,
               4.0F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.0F),
               var13.IIl11l11IIl1l11III11
            );
            float var16 = var20 + var19 + 8.0F;
            var1.drawText(var18, var14, var16, var21 + (var8 - var18.height()) / 2.0F, var2.getTextEnable().lI11lIl11Il11111llll());
            II1Il11l111II11IIl(var1, var16 + var18.width(var14) + 5.0F, var21 + var8 / 2.0F, var13.lll111Il1IIIl, var13.IIl11l11IIl1l11III11);
            var21 += var8 + 2.0F;
         }
      }
   }

   public String III1lIIllIl1lI1lIll11I1l() {
      return I11lI1lI1llI1ll1Il11111.display(this.Illl11I1II1lI1I11II);
   }

   public int latencyMs() {
      int var1 = this.PacketEvent();
      return var1 < 0 ? -1 : var1 + 124;
   }

   private Map<Long, Float> ll1lI1lIlIIl() {
      CloudManager var1 = cloud();
      if (var1 == null) {
         return Map.of();
      }

      FriendPreferences var2 = var1.prefs();
      HashMap var3 = new HashMap();

      for (I1lIl1lIIl1l111lllIlIIlIIlI1 var5 : var1.state().l111lIIIIIll11lI1l1lI1llIII()) {
         if (!var2.II1Il11I11lIlII1I1l11lIlIIl1l(var5.username()) && !var2.CloudPresence(var5.username())) {
            var3.put(var5.uid(), var2.StoreManager(var5.username()) / 100.0F);
         }
      }

      for (I1lIl1lIIl1l111lllIlIIlIIlI1 var9 : var1.state().l1Ill111l1ll1IlllIl11()) {
         if (!var3.containsKey(var9.uid()) && !var2.II1Il11I11lIlII1I1l11lIlIIl1l(var9.username()) && !var2.CloudPresence(var9.username())) {
            var3.put(var9.uid(), var2.StoreManager(var9.username()) / 100.0F);
         }
      }

      CloudSocial.I1I1lI111lII1 var8 = var1.social().l1I1llll1llIIl11llll();
      if (var8 != null) {
         for (CloudSocial.I1lIIII1III1lIlIl1l var6 : var8.ll11IIll1l11l1l1111I1()) {
            if (var6.uid() != var1.llIll1lIlIIlIlII()
               && !var3.containsKey(var6.uid())
               && !var2.II1Il11I11lIlII1I1l11lIlIIl1l(var6.username())
               && !var2.CloudPresence(var6.username())) {
               var3.put(var6.uid(), var2.StoreManager(var6.username()) / 100.0F);
            }
         }
      }

      return var3;
   }

   private II1lIIllI1l1IIlIIII.II1Il11l111II11IIl llI1I1Il1IlIIll1IIl111ll111I() {
      char var1 = switch (this.quality.getIndex()) {
         case 0 -> '丠';
         case 2 -> '뮀';
         default -> '紀';
      };
      this.input.IIIIlIIl11I1lll11();
      this.output.IIIIlIIl11I1lll11();
      return new II1lIIllI1l1IIlIIII.II1Il11l111II11IIl(
         this.activation.lI1IlIl1I11II111l11l(0),
         this.II11IlllI1111Ill11II(),
         this.micGain.IlIIl1IIl1IlI1IIl1Il1() / 100.0F,
         var1,
         this.IlI1lI1I1II(),
         this.spatial.isEnabled() && this.hrtf.isEnabled(),
         this.input.I11l1llII1Il(),
         this.output.I11l1llII1Il(),
         this.denoise.isEnabled(),
         this.rnnoise.isEnabled(),
         this.llIIIIIlIll11IlI1lIll11II()
      );
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public String II1Il11l111II11IIl(I1lIl1lIIl1l111lllIlIIlIIlI1 var1) {
      CloudManager var2 = cloud();
      if (var2 == null || !var1.I1lIIII1III1lIlIl1l(var2.IllllI1lIIIIl1I1lll111(), var2.IIIlIIllI1I1lI111I11lIl1lIIl())) {
         return t("gui.voice.friend.elsewhere");
      } else if (GC.player != null && var1.I1I1l111lI()) {
         double var3 = var1.lII1lll1l1lI1II1IIIllII().distanceTo(GC.player.getEntityPos());
         return var3 <= this.IlI1lI1I1II() ? t("gui.voice.friend.near") : t("gui.voice.friend.far");
      } else {
         return t("gui.voice.friend.sameServer");
      }
   }

   public int IlI1lI1I1II() {
      int var1 = this.range.getIndex();
      return ll1II1IlII1[var1 >= 0 && var1 < ll1II1IlII1.length ? var1 : 1];
   }

   private void II1Il11l111II11IIl(II11IlIlIlI1ll1.IllI1l1l1 var1, List<II11IlIlIlI1ll1.l1I1IlllIlI> var2) {
      ArrayList var3 = new ArrayList();
      II11IlIlIlI1ll1.l1I1IlllIlI var4 = null;

      for (II11IlIlIlI1ll1.l1I1IlllIlI var6 : var2) {
         if (var6.I111l1IlIII1IIlIl1ll1I1Il11l) {
            var4 = var6;
         } else {
            var3.add(var6);
         }
      }

      if (!var3.isEmpty()) {
         StringBuilder var11 = new StringBuilder();
         float var12 = -100.0F;
         boolean var7 = false;

         for (II11IlIlIlI1ll1.l1I1IlllIlI var9 : var3) {
            if (!var11.isEmpty()) {
               var11.append(", ");
            }

            var11.append(var9.IlIIIl1I111III);
            var12 = Math.max(var12, var9.lll111Il1IIIl);
            var7 |= var9.Il111Ill1IIIl;
         }

         String var13 = var7 ? var11 + " · " + t("gui.voice.radioTag") : var11.toString();
         llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl("voice", var13, ((II11IlIlIlI1ll1.l1I1IlllIlI)var3.get(0)).IIl11l11IIl1l11III11, 75, var12);
      } else if (var4 == null) {
         llIllll1I1I11IIII1II11Il.drop("voice");
      } else {
         boolean var10 = var1 == II11IlIlIlI1ll1.IllI1l1l1.lI1IlI11IIll111Ill
            || var1 == II11IlIlIlI1ll1.IllI1l1l1.I11lIIIIlIll11IlIIlll
            || var1 == II11IlIlIlI1ll1.IllI1l1l1.III1IIl1ll1II1IIllllI11IIll11l;
         llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl(
            "voice", var4.IlIIIl1I111III, var4.IIl11l11IIl1l11III11, var10 ? 75 : 35, var10 ? var4.lll111Il1IIIl : Float.NaN
         );
      }
   }

   public static String II1Il11l111II11IIl(KeybindSetting var0) {
      int var1 = var0.getKeyCode();
      if (var1 < 0) {
         return "—";
      }

      String var2 = I1llIl11Il.IIlI1I11II1l1l11Il(var1);
      return var2 != null && !var2.isEmpty() ? var2 : String.valueOf(var1);
   }

   private synchronized void write(String var1) {
      try {
         this.Ill1111llIl.getParentFile().mkdirs();
         Files.writeString(this.Ill1111llIl.toPath(), var1, StandardCharsets.UTF_8);
      } catch (Exception var3) {
         IlllI11II1.warn("Голос: настройки не записаны: {}", var3.toString());
      }
   }

   public void I1lIl1lIIl1l111lllIlIIlIIlI1(boolean var1) {
      if (var1 != this.I1I1llIIIII1ll1IlI1l) {
         this.I1I1llIIIII1ll1IlI1l = var1;
         this.I1II1II1Ill1lII11lll1lI = System.currentTimeMillis();
         if (var1) {
            this.apply();
            this.ll1IlIlll111I1lll1IlI1lIlIl.JsonFileUtils(true);
         } else {
            this.ll1IlIlll111I1lll1IlI1lIlIl.JsonFileUtils(false);
            this.apply();
         }
      }
   }

   static float l1I1IlllIlI(double var0, int var2) {
      if (var0 <= 4.0) {
         return 1.0F;
      }

      double var3 = (var0 - 4.0) / Math.max(1.0, var2 - 4.0);
      return var3 >= 1.0 ? 0.0F : (float)Math.pow(1.0 - var3, 1.6);
   }

   public List<I1lIl1lIIl1l111lllIlIIlIIlI1> Ill1Il1II1I11ll1111I1ll1lIllI() {
      CloudManager var1 = cloud();
      ArrayList var2 = new ArrayList();
      if (var1 != null) {
         for (I1lIl1lIIl1l111lllIlIIlIIlI1 var4 : var1.state().l111lIIIIIll11lI1l1lI1llIII()) {
            if (var4.ll1111II11lIlIlI1l1ll1l11II1()) {
               var2.add(var4);
            }
         }

         for (I1lIl1lIIl1l111lllIlIIlIIlI1 var6 : var1.state().l1Ill111l1ll1IlllIl11()) {
            if (var6.ll1111II11lIlIlI1l1ll1l11II1() && var1.state().CloudManager(var6.uid()) == null) {
               var2.add(var6);
            }
         }
      }

      var2.sort((var0, var1x) -> l1I1IlllIlI(var0).compareToIgnoreCase(l1I1IlllIlI(var1x)));
      return var2;
   }

   public void l11l1IlI1IIl1I1l11111l1llI1I() {
      this.I1II1II1Ill1lII11lll1lI = System.currentTimeMillis();
   }

   public boolean IIll11l1l1Il1I1IlllII11Il111() {
      return this.IIlllIlIIl1I1IIllll1II11;
   }

   public Color lIIl1lI1I11II11IIIIlllII1Il1ll() {
      return switch (this.l1lI1I11II11l1111111lIII()) {
         case l111llllllI1, lIllI11Ill111Il111I1lll, I1I1llIlIll11II -> new Color(-495247);
         case III1IIl1ll1II1IIllllI11IIll11l, I11lIIIIlIll11IlIIlll, lI1IlI11IIll111Ill, lIlIII11l1l1lllI111, I1I111lIlIIl1, l111I1I1lI1111l1lI111 -> new Color(
            -11870592
         );
         default -> new Color(-680437);
         case I11IlIl11IllIIIll1 -> new Color(-10443270);
      };
   }

   private JsonObject II1l11Il1I1I() {
      JsonObject var1 = new JsonObject();

      for (Setting var3 : this.I1Illl111l11Illl1Il111()) {
         var3.safe(var1);
      }

      return var1;
   }

   public List<Setting> I1Illl111l11Illl1Il111() {
      return List.of(
         this.enabled,
         this.activation,
         this.talkKey,
         this.radioKey,
         this.sensitivity,
         this.volume,
         this.radioVolume,
         this.range,
         this.micGain,
         this.input,
         this.output,
         this.denoise,
         this.acceptRadio,
         this.spatial,
         this.hrtf,
         this.quality,
         this.overlay,
         this.heads,
         this.muteKey,
         this.deafenKey,
         this.partyKey,
         this.roomKey,
         this.whisperKey,
         this.defaultChannel,
         this.rnnoise,
         this.muffle,
         this.channelVolume
      );
   }

   private Vec3d II1Il11l111II11IIl(I1lIl1lIIl1l111lllIlIIlIIlI1 var1, Vec3d var2, float var3, CloudManager var4) {
      PlayerEntity var5 = this.II11IlIlIlI1ll1(var1.CosmeticsCatalog());
      if (var5 != null) {
         return var5.getCameraPosVec(var3);
      } else if (var1.I1lIIII1III1lIlIl1l(var4.IllllI1lIIIIl1I1lll111(), var4.IIIlIIllI1I1lI111I11lIl1lIIl()) && var1.I1I1l111lI()) {
         Vec3d var6 = var1.lII1lll1l1lI1II1IIIllII().add(0.0, 1.62, 0.0);
         return var6.distanceTo(var2) < 32.0 ? null : var6;
      } else {
         return null;
      }
   }

   public II11IlIlIlI1ll1() {
      this.range.set("gui.voice.range.normal");
      this.quality.set("gui.voice.quality.normal");
      this.load();
      this.llll111llIIII111 = this.II1l11Il1I1I().toString();
      EventManager.register(this);
   }

   @EventTarget
   public void onClientTick(ClientTickEvent var1) {
      this.Il1I11lIll1I1lI11lIlII1ll();
      if (this.I1I1llIIIII1ll1IlI1l && System.currentTimeMillis() - this.I1II1II1Ill1lII11lll1lI > 1500L) {
         this.I1lIl1lIIl1l111lllIlIIlIIlI1(false);
      }

      this.apply();
      if (!this.ll1IlIlll111I1lll1IlI1lIlIl.l1lllI11l1Ill111I1llllI1ll1l1()) {
         this.l11lIl1lllIlI1lII1lI = null;
      } else {
         II1lIIllI1l1IIlIIII.II1Il11l111II11IIl var2 = this.llI1I1Il1IlIIll1IIl111ll111I();
         if (!var2.equals(this.ll1IlIlll111I1lll1IlI1lIlIl.ll1I1Ill1I())) {
            this.ll1IlIlll111I1lll1IlI1lIlIl.IllI1l1l1(var2);
         }

         this.ll1IlIlll111I1lll1IlI1lIlIl.I1Il11IlI(this.volume.IlIIl1IIl1IlI1IIl1Il1() / 100.0F);
         this.ll1IlIlll111I1lll1IlI1lIlIl.IlllIlllllllIIlI1lI11I11lIll(this.acceptRadio.isEnabled());
         this.l11lIl1lllIlI1lII1lI = this.ll1lI1lIlIIl();
         this.ll1IlIlll111I1lll1IlI1lIlIl.IllI1l1l1(this.l11lIl1lllIlI1lII1lI);
         this.lI1lI1I11lIIlII111l111ll();
         this.Il1IlI1ll1I1();
      }
   }

   private void load() {
      if (this.Ill1111llIl.exists()) {
         try {
            JsonObject var1 = JsonParser.parseString(Files.readString(this.Ill1111llIl.toPath(), StandardCharsets.UTF_8)).getAsJsonObject();

            for (Setting var3 : this.I1Illl111l11Illl1Il111()) {
               if (var1.has(var3.getKey())) {
                  var3.load(var1);
               }
            }
         } catch (Exception var4) {
            IlllI11II1.warn("Голос: voice.json не прочитан: {}", var4.toString());
         }
      }
   }

   public boolean IlllI11III1llllllll1I111lII1() {
      if (!this.isEnabled()) {
         return false;
      }

      if (this.ll1IlIlll111I1lll1IlI1lIlIl.lII1III1IlIl1l1lI1l11I()) {
         return true;
      }

      for (long var2 : this.ll1IlIlll111I1lll1IlI1lIlIl.IIllI1lllI1IlII11l111l()) {
         if (var2 != -1L && this.ll1IlIlll111I1lll1IlI1lIlIl.llI1l111111I1lll1IIl11lllIIl1(var2)) {
            return true;
         }
      }

      return false;
   }

   @EventTarget
   public void onKey(KeyEvent var1) {
      if (this.ll1IlIlll111I1lll1IlI1lIlIl.l1lllI11l1Ill111I1llllI1ll1l1()) {
         if (this.muteKey.getKeyCode() > 0 && var1.l1IIIIl1lII1IlIIIll1(this.muteKey.getKeyCode())) {
            this.ll1IlIlll111I1lll1IlI1lIlIl.UserSearchApi(!this.ll1IlIlll111I1lll1IlI1lIlIl.lI1IlI111IIlIIIIlIlI1lIl());
         }

         if (this.deafenKey.getKeyCode() > 0 && var1.l1IIIIl1lII1IlIIIll1(this.deafenKey.getKeyCode())) {
            boolean var2 = !this.ll1IlIlll111I1lll1IlI1lIlIl.Ill11ll11lll1Il11lIllll1lI1l1();
            this.ll1IlIlll111I1lll1IlI1lIlIl.FriendPreferences(var2);
            this.ll1IlIlll111I1lll1IlI1lIlIl.UserSearchApi(var2);
            this.I11lI1lIIl1lllIIll = -1;
         }
      }
   }

   public boolean isEnabled() {
      return this.enabled.isEnabled();
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, ZenithStyle var2, float var3) {
      CloudManager var4 = cloud();
      if (var4 != null && GC.world != null) {
         for (long var6 : this.ll1IlIlll111I1lll1IlI1lIlIl.IIllI1lllI1IlII11l111l()) {
            if (var6 != -1L && this.ll1IlIlll111I1lll1IlI1lIlIl.llI1l111111I1lll1IIl11lllIIl1(var6)) {
               I1lIl1lIIl1l111lllIlIIlIIlI1 var8 = var4.state().I1lIl1lIIl1l111lllIlIIlIIlI1(var6);
               PlayerEntity var9 = var8 == null ? null : this.II11IlIlIlI1ll1(var8.CosmeticsCatalog());
               if (var9 != null) {
                  Vec3d var10 = var9.getLerpedPos(var3).add(0.0, var9.getHeight() + 0.75, 0.0);
                  if (ll1IIIII1I11l11.lllIlIIIII1l(var10)) {
                     Vec3d var11 = ll1IIIII1I11l11.lllI1l1lllIl1l1(var10);
                     float var12 = 22.0F;
                     float var13 = 11.0F;
                     float var14 = (float)var11.x - var12 / 2.0F;
                     float var15 = (float)var11.y - var13;
                     Color var16 = this.ll1IlIlll111I1lll1IlI1lIlIl.IIIl1llll1lIIlI1lIlII1l1lI1III(var6)
                        ? new Color(-10443270)
                        : var2.getPrimaryColor().lI11lIl11Il11111llll();
                     var1.drawRoundedRect(
                        var14,
                        var15,
                        var12,
                        var13,
                        org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var13 / 2.0F),
                        var2.getHudBackground().lI11lIl11Il11111llll()
                     );
                     II1Il11l111II11IIl(var1, var14 + 6.0F, var15 + var13 / 2.0F, this.ll1IlIlll111I1lll1IlI1lIlIl.IlI11II1l1Ill1lllIl1(var6), var16);
                  }
               }
            }
         }
      }
   }

   public int llIIIIIlIll11IlI1lIll11II() {
      CloudManager var1 = cloud();
      CloudSocial var2 = var1 == null ? null : var1.social();
      if (var2 == null) {
         return 0;
      }

      return switch (this.defaultChannel.getIndex()) {
         case 1 -> var2.MotorRotationConfig() ? 4 : 0;
         case 2 -> var2.l1I1llll1llIIl11llll() != null ? 8 : 0;
         default -> 0;
      };
   }

   public String l1Illl1llI1IIl1ll1lIIlIllll11I() {
      return I11lI1lI1llI1ll1Il11111.display(this.l1lI11l1lIlIII11l1);
   }

   private static String l1lI1l11Il1lI1lII(String var0) {
      return var0 != null && !var0.equals("OpenAL Soft") ? var0 : "";
   }

   private float l1I1IlllIlI(Vec3d var1, Vec3d var2) {
      if (GC.world != null && GC.player != null) {
         RaycastContext var3 = new RaycastContext(var1, var2, ShapeType.COLLIDER, FluidHandling.NONE, GC.player);
         BlockHitResult var4 = GC.world.raycast(var3);
         if (var4 != null && var4.getType() != Type.MISS) {
            RaycastContext var5 = new RaycastContext(var2, var1, ShapeType.COLLIDER, FluidHandling.NONE, GC.player);
            BlockHitResult var6 = GC.world.raycast(var5);
            double var7 = var6 != null && var6.getType() != Type.MISS ? Math.max(1.0, var4.getPos().distanceTo(var6.getPos())) : 1.0;
            return (float)Math.min(1.0, 0.55 + var7 * 0.12);
         } else {
            return 0.0F;
         }
      } else {
         return 0.0F;
      }
   }

   @EventTarget
   public void l1I1IlllIlI(lI1II1ll1IIlI1l1lIl1 var1) {
      this.I11lI1lIIl1lllIIll = -1;
      if (var1.RenderScreenEvent() && this.ll1IlIlll111I1lll1IlI1lIlIl.l1lllI11l1Ill111I1llllI1ll1l1()) {
         this.Il1IlI1ll1I1();
      }
   }

   public static final class II1Il11l111II11IIl {
      float value;
      float target;
      long at;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      private void ItilIn() {
      }
   }

   public enum IllI1l1l1 {
      l111llllllI1,
      III1IIl1ll1II1IIllllI11IIll11l,
      Il1II1I11IIlIII1I1IIIllII,
      I1lI1lI1l1111llI1IIlI1l1I,
      lI1Ill11lIIlI11II1l11l1I11llll,
      lII11lIIlI1l111IlIlI1llllI,
      lIllI11Ill111Il111I1lll,
      I1I1llIlIll11II,
      I11lIIIIlIll11IlIIlll,
      lI1IlI11IIll111Ill,
      lIlIII11l1l1lllI111,
      I1I111lIlIIl1,
      l111I1I1lI1111l1lI111,
      l1ll1IIl1II1I1ll1I1Ill111,
      I11IlIl11IllIIIll1;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1I1IlllIlI {
      private final String IlIIIl1I111III;
      private final Color IIl11l11IIl1l11III11;
      private final float lll111Il1IIIl;
      private final boolean Il111Ill1IIIl;
      private final boolean I111l1IlIII1IIlIl1ll1I1Il11l;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "text=" + this.IlIIIl1I111III + ", " + "dot=" + this.IIl11l11IIl1l11III11 + ", " + "level=" + this.lll111Il1IIIl + ", " + "radio=" + this.Il111Ill1IIIl + ", " + "self=" + this.I111l1IlIII1IIlIl1ll1I1Il11l + "]";
      }

      public Color IIll1I11II1I11I1Il1() {
         return this.IIl11l11IIl1l11III11;
      }

      public boolean lIlIl1I111ll111lI11l1l1() {
         return this.Il111Ill1IIIl;
      }

      public float lIlll11I1I1I() {
         return this.lll111Il1IIIl;
      }

      public String text() {
         return this.IlIIIl1I111III;
      }

      private l1I1IlllIlI(String var1, Color var2, float var3, boolean var4, boolean var5) {
         this.IlIIIl1I111III = var1;
         this.IIl11l11IIl1l11III11 = var2;
         this.lll111Il1IIIl = var3;
         this.Il111Ill1IIIl = var4;
         this.I111l1IlIII1IIlIl1ll1I1Il11l = var5;
      }

      public boolean IllIllIlIIIIl1() {
         return this.I111l1IlIII1IIlIl1ll1I1Il11l;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.IlIIIl1I111III, this.IIl11l11IIl1l11III11, this.lll111Il1IIIl, this.Il111Ill1IIIl, this.I111l1IlIII1IIlIl1ll1I1Il11l);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
