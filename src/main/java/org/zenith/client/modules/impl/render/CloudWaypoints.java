package org.zenith.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.Color;
import org.zenith.I111IIll11l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Rotation;
import org.zenith.ColorSetting;
import org.zenith.CloudManager;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.NumberSetting;
import org.zenith.KeybindSetting;
import org.zenith.Module;
import org.zenith.KeyEvent;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.StringSetting;
import org.zenith.BooleanSetting;
import org.zenith.lIIII11lIIl1;
import org.zenith.Render2DEvent;
import org.zenith.ll1IIIII1I11l11;
import org.zenith.ll1lI11I11l1Il1II;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;

@ModuleInfo(name = "CloudWaypoints", category = ModuleCategory.RENDER, description = "module.cloudwaypoints.description")
public final class CloudWaypoints extends Module {
   public static final CloudWaypoints ch = new CloudWaypoints();
   private static final float ci = 3000.0F;
   private static final long cj = 280L;
   private static final int ck = 64;
   private static final int cm = 256;
   private final KeybindSetting markBind = new KeybindSetting("module.cloudWaypoints.markBind", "module.cloudWaypoints.markBind.desc", -1);
   private final StringSetting label2 = new StringSetting(
      "module.cloudWaypoints.label", "module.cloudWaypoints.label.desc", "", "module.cloudWaypoints.label.empty"
   );
   private final NumberSetting ttl = new NumberSetting(
      "module.cloudWaypoints.ttl", 30.0F, 5.0F, 300.0F, 5.0F, "module.cloudWaypoints.ttl.desc", " с"
   );
   private final NumberSetting range = new NumberSetting(
      "module.cloudWaypoints.range", 120.0F, 10.0F, 400.0F, 10.0F, "module.cloudWaypoints.range.desc", " м"
   );
   private final ColorSetting color = new ColorSetting(
      "module.cloudWaypoints.color", "module.cloudWaypoints.color.desc", new Color(-680437)
   );
   private final NumberSetting markerScale = new NumberSetting(
      "module.cloudWaypoints.markerScale", 100.0F, 50.0F, 200.0F, 5.0F, "module.cloudWaypoints.markerScale.desc", " %"
   );
   private final BooleanSetting compass = new BooleanSetting("module.cloudWaypoints.compass", "module.cloudWaypoints.compass.desc", true);
   private final NumberSetting compassRadius = new NumberSetting(
      "module.cloudWaypoints.compassRadius", 38.0F, 16.0F, 120.0F, 2.0F, "module.cloudWaypoints.compassRadius.desc", " px"
   );
   private final BooleanSetting follow = new BooleanSetting("module.cloudWaypoints.follow", "module.cloudWaypoints.follow.desc", true);
   private final BooleanSetting showOwn = new BooleanSetting("module.cloudWaypoints.showOwn", "module.cloudWaypoints.showOwn.desc", true);
   private final BooleanSetting sound2 = new BooleanSetting("module.cloudWaypoints.sound", "module.cloudWaypoints.sound.desc", true);
   private final List<CloudWaypoints.II1Il11l111II11IIl> cF = new ArrayList<>();
   private static final long cG = 50000000L;
   private static final int __avt = __aetherealVaultGate();

   private void II1Il11l111II11IIl(
      CustomDrawContext var1, ZenithStyle var2, float var3, float var4, Vec3d var5, Vec3d var6, String var7, Color var8, float var9
   ) {
      double var10 = var5.x - var6.x;
      double var12 = var5.z - var6.z;
      float var14 = (float)Math.toDegrees(Math.atan2(var12, var10)) - 90.0F;
      float var15 = MathHelper.wrapDegrees(var14 - GC.getEntityRenderDispatcher().camera.getYaw());
      double var16 = Math.toRadians(var15);
      float var18 = this.compassRadius.IlIIl1IIl1IlI1IIl1Il1();
      float var19 = var3 + (float)Math.sin(var16) * var18;
      float var20 = var4 - (float)Math.cos(var16) * var18;
      Font var21 = Fonts.NEW_REGULAR.getFont(6.0F);
      float var22 = var8.I1I111Il11l11lIlIll11I11l() / 255.0F;
      float var23 = GuiStyle.PADDING.intValue() * 0.75F;
      float var24 = 3.0F;
      float var25 = var21.height() + var23;
      float var26 = var23 + var24 + 3.0F + var21.width(var7) + var23;
      float var27 = var19 - var26 / 2.0F;
      float var28 = var20 - var25 / 2.0F;
      var1.drawRoundedRect(
         var27,
         var28,
         var26,
         var25,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var25 / 2.0F),
         var2.getHudBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var22)
      );
      var1.drawRoundedRect(
         var27 + var23, var28 + (var25 - var24) / 2.0F, var24, var24, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var24 / 2.0F), var8
      );
      var1.drawText(
         var21, var7, var27 + var23 + var24 + 3.0F, var28 + (var25 - var21.height()) / 2.0F, var2.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var22)
      );
   }

   private void II1Il11l111II11IIl(
      CustomDrawContext var1,
      ZenithStyle var2,
      float var3,
      float var4,
      String var5,
      String var6,
      Color var7,
      double var8,
      float var10,
      float var11,
      float var12
   ) {
      Font var13 = Fonts.NEW_MEDIUM.getFont(7.0F);
      float var14 = (1.0F - var12) * 6.0F;
      float var15 = var11 * (0.25F + 0.75F * var12);
      float var16 = MathHelper.clamp((float)((var8 - 6.0) / 140.0), 0.0F, 1.0F);
      float var17 = (1.0F - 0.18F * var16) * var10;
      float var18 = GuiStyle.PADDING.intValue();
      float var19 = 3.0F;
      float var20 = var13.height() + var18;
      float var21 = var18 + var19 + 3.0F + var13.width(var5) + var18;
      float var22 = var18 + var13.width(var6) + var18;
      float var23 = var21 + var22;
      float var24 = 10.0F * var17;
      float var25 = var3 - var23 / 2.0F;
      float var26 = var4 - var24 - var20 + var14;
      var1.pushMatrix();
      var1.getMatrices().translate(var3, var26 + var20 / 2.0F);
      var1.getMatrices().scale(var17, var17);
      var1.getMatrices().translate(-var3, -(var26 + var20 / 2.0F));
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var27 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
         Interface.IlIll1l111II1I() * 0.6F
      );
      IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(
         l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()),
         var25,
         var26,
         var23,
         var20,
         22.0F,
         var27,
         Color.Sa,
         EntityESP.dm.I11ll1IllI11Il1().isEnabled() && EntityESP.dm.I11ll1IllI11Il1().isVisible(),
         EntityESP.dm.lllIl1IIlI1I1lII().isEnabled() && EntityESP.dm.lllIl1IIlI1I1lII().isVisible()
      );
      var1.drawRoundedRect(var25, var26, var23, var20, var27, var2.getHudBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var15));
      var1.drawRoundedRect(var25, var26, var21, var20, var27, var2.getHudBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var15));
      float var28 = var26 + (var20 - var13.height()) / 2.0F;
      var1.drawRoundedRect(
         var25 + var18,
         var26 + (var20 - var19) / 2.0F,
         var19,
         var19,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var19 / 2.0F),
         var7.I1lllIIlIlll(var15)
      );
      var1.drawText(var13, var5, var25 + var18 + var19 + 3.0F, var28, var2.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var15));
      var1.drawText(var13, var6, var25 + var21 + var18, var28, var2.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var15));
      var1.drawRect(var3 - 0.5F, var26 + var20, 1.0F, var24 - 2.0F, var2.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var15 * 2.0F));
      float var29 = 3.0F;
      var1.drawRoundedRect(
         var3 - var29 / 2.0F,
         var4 - var29 / 2.0F + var14,
         var29,
         var29,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var29 / 2.0F),
         var7.I1lllIIlIlll(var15)
      );
      var1.popMatrix();
   }

   private CloudWaypoints() {
   }

   private static String lI1111l111111ll(String var0) {
      int var1 = var0.indexOf(58);
      return var1 < 0 ? var0 : var0.substring(var1 + 1);
   }

   @EventTarget
   public void onKey(KeyEvent var1) {
      if (this.markBind.getKeyCode() > 0 && var1.l1IIIIl1lII1IlIIIll1(this.markBind.getKeyCode())) {
         this.llI1l11III1IlII1l11Il1();
      }
   }

   private static boolean I1lIIII1III1lIlIl1l(String var0, String var1) {
      return var0.equalsIgnoreCase(var1) || var0.startsWith("singleplayer") && var1.startsWith("singleplayer");
   }

   private Vec3d II1Il11l111II11IIl(CloudWaypoints.II1Il11l111II11IIl var1, float var2) {
      String var3 = var1.cH.BcErrorRotationConfig();
      if (var3.isEmpty()) {
         return null;
      }

      if (var1.Illllll1lIllIIIII11I1l != null && (var1.Illllll1lIllIIIII11I1l.isRemoved() || var1.Illllll1lIllIIIII11I1l.getEntityWorld() != GC.world)) {
         var1.Illllll1lIllIIIII11I1l = null;
      }

      if (var1.Illllll1lIllIIIII11I1l == null) {
         if (!var1.cJ) {
            var1.cJ = true;

            try {
               var1.I1l1Ill1llllII1lI1l1lI1l11lIII = UUID.fromString(var3);
            } catch (IllegalArgumentException var9) {
               var1.I1l1Ill1llllII1lI1l1lI1l11lIII = null;
            }
         }

         UUID var4 = var1.I1l1Ill1llllII1lI1l1lI1l11lIII;
         if (var4 == null) {
            return null;
         }

         long var5 = System.nanoTime();
         if (var1.cK != 0L && var5 - var1.cK < 50000000L) {
            return null;
         }

         var1.cK = var5;

         for (Entity var8 : GC.world.getEntities()) {
            if (var8.getUuid().equals(var4)) {
               var1.Illllll1lIllIIIII11I1l = var8;
               break;
            }
         }
      }

      return var1.Illllll1lIllIIIII11I1l == null
         ? null
         : var1.Illllll1lIllIIIII11I1l.getLerpedPos(var2).add(0.0, var1.Illllll1lIllIIIII11I1l.getBoundingBox().getLengthY() * 0.5, 0.0);
   }

   private void llI1l11III1IlII1l11Il1() {
      CloudManager var1 = cloud();
      if (var1 != null && var1.RenderScreenEvent() && GC.player != null && GC.world != null) {
         double var2 = this.range.IlIIl1IIl1IlI1IIl1Il1();
         Vec3d var4 = GC.player.getEyePos();
         Rotation var5 = new Rotation(GC.player.getYaw(), GC.player.getPitch());
         BlockHitResult var6 = lIIII11lIIl1.II1Il11l111II11IIl(var4, var2, var5, false);
         double var7 = var6 != null && var6.getType() != Type.MISS ? var4.distanceTo(var6.getPos()) : var2;
         EntityHitResult var9 = lIIII11lIIl1.II1Il11l111II11IIl(var7, var5, var0 -> var0 != GC.player && var0.isAlive() && !var0.isInvisible());
         String var11 = "";
         Vec3d var10;
         if (var9 != null) {
            var10 = var9.getEntity().getBoundingBox().getCenter();
            var11 = var9.getEntity().getUuidAsString();
         } else if (var6 != null && var6.getType() != Type.MISS) {
            var10 = var6.getPos();
         } else {
            var10 = var4.add(var5.Il1I1llIIIlIlIllllllIIIlI1().multiply(var2));
         }

         String var12 = this.label2.getValue() == null ? "" : this.label2.getValue().strip();
         var1.II1Il11l111II11IIl(var10.x, var10.y, var10.z, var12, this.color.IIlI1l1l1Il1(), var11);
      }
   }

   public KeybindSetting I11ll11I111llllIlI1II11l1lIl() {
      if (__avt == 23070) {
         return this.markBind;
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(CloudWaypoints.II1Il11l111II11IIl var1) {
      String var2 = var1.cH.username();
      int var3 = 0;
      int var4 = -1;

      for (int var5 = 0; var5 < this.cF.size(); var5++) {
         if (this.cF.get(var5).cH.username().equalsIgnoreCase(var2)) {
            if (var4 < 0) {
               var4 = var5;
            }

            var3++;
         }
      }

      if (var3 >= 64 && var4 >= 0) {
         this.cF.remove(var4);
      }

      while (this.cF.size() >= 256) {
         this.cF.remove(0);
      }

      this.cF.add(var1);
   }

   private static CloudManager cloud() {
      if (__avt == 23070) {
         return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI() == null ? null : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().FriendPreferences();
      } else {
         throw new IllegalStateException();
      }
   }

   private static boolean CosmeticsConfig(String var0, String var1) {
      return lI1111l111111ll(var0).equalsIgnoreCase(lI1111l111111ll(var1));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void II1Il11l111II11IIl(ll1lI11I11l1Il1II var1) {
      if (!var1.l1lIlIl1I1() || this.showOwn.isEnabled()) {
         I111IIll11l.l11II1IIl1IIlIll1IIl var2 = var1.llIIl1ll1l1();
         CloudManager var3 = cloud();
         if (var3 != null && IIIlll111l111(var2.ll1I1I1Il1l111l1I11Ill11I11l1(), var2.ll1II11l1lI1llI(), var2.l11I1l1l11l111IIl1())) {
            if (!var3.prefs().CloudPresence(var2.username())) {
               if (IIIl1lIl1I1111llIlI1IIlIlI(var2.server(), var3.IllllI1lIIIIl1I1lll111())
                  && CosmeticsConfig(var2.dimension(), var3.IIIlIIllI1I1lI111I11lIl1lIIl())) {
                  long var4 = System.currentTimeMillis();
                  long var6 = var4 + (long)this.ttl.IlIIl1IIl1IlI1IIl1Il1() * 1000L;

                  for (CloudWaypoints.II1Il11l111II11IIl var9 : this.cF) {
                     if (var9.l1I1IlllIlI(var2)) {
                        var9.l1111II = var6;
                        return;
                     }
                  }

                  this.II1Il11l111II11IIl(new CloudWaypoints.II1Il11l111II11IIl(var2, var4, var6));
                  if (this.sound2.isEnabled() && GC.player != null) {
                     GC.player.playSound((SoundEvent)SoundEvents.BLOCK_NOTE_BLOCK_PLING.value(), 0.6F, var1.l1lIlIl1I1() ? 1.8F : 1.4F);
                  }
               }
            }
         }
      }
   }

   private static boolean IIIl1lIl1I1111llIlI1IIlIlI(String var0, String var1) {
      return !var1.isEmpty() && var0.equalsIgnoreCase(var1);
   }

   public String II1Il11l111II11IIl(double var1, double var3, double var5, String var7, String var8, String var9, String var10) {
      CloudManager var11 = cloud();
      if (var11 == null) {
         return "gui.chat.mark.noCloud";
      }

      if (GC.world == null || GC.player == null) {
         return "gui.chat.mark.notInWorld";
      }

      if (!IIIlll111l111(var1, var3, var5)) {
         return "gui.chat.attachBroken";
      }

      if (!var9.isEmpty() && !I1lIIII1III1lIlIl1l(var9, var11.IllllI1lIIIIl1I1lll111())) {
         return "gui.chat.mark.otherServer";
      }

      if (!var10.isEmpty() && !CosmeticsConfig(var10, var11.IIIlIIllI1I1lI111I11lIl1lIIl())) {
         return "gui.chat.mark.otherDimension";
      }

      this.setToggled(true);
      long var12 = System.currentTimeMillis();
      I111IIll11l.l11II1IIl1IIlIll1IIl var14 = new I111IIll11l.l11II1IIl1IIlIll1IIl(
         0L, var7, var11.IllllI1lIIIIl1I1lll111(), var11.IIIlIIllI1I1lI111I11lIl1lIIl(), var1, var3, var5, var8, this.color.IIlI1l1l1Il1(), ""
      );
      this.II1Il11l111II11IIl(new CloudWaypoints.II1Il11l111II11IIl(var14, var12, var12 + (long)this.ttl.IlIIl1IIl1IlI1IIl1Il1() * 1000L));
      if (this.sound2.isEnabled()) {
         GC.player.playSound((SoundEvent)SoundEvents.BLOCK_NOTE_BLOCK_PLING.value(), 0.6F, 1.6F);
      }

      return "";
   }

   private static boolean IIIlll111l111(double var0, double var2, double var4) {
      return Double.isFinite(var0)
         && Double.isFinite(var2)
         && Double.isFinite(var4)
         && Math.abs(var0) <= 3.0E7
         && Math.abs(var4) <= 3.0E7
         && Math.abs(var2) <= 100000.0;
   }

   @Override
   public void onDisable() {
      this.cF.clear();
      super.onDisable();
   }

   @EventTarget
   public void onRender2D(Render2DEvent var1) {
      if (!this.cF.isEmpty() && GC.world != null && GC.player != null) {
         CloudManager var2 = cloud();
         if (var2 != null) {
            long var3 = System.currentTimeMillis();
            String var5 = var2.IllllI1lIIIIl1I1lll111();
            String var6 = var2.IIIlIIllI1I1lI111I11lIl1lIIl();
            CustomDrawContext var7 = var1.l1llII1IIlIlIIlI1();
            ZenithStyle var8 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
            if (var8 != null) {
               Vec3d var9 = GC.getEntityRenderDispatcher().camera.getCameraPos();
               float var10 = this.markerScale.IlIIl1IIl1IlI1IIl1Il1() / 100.0F;
               float var11 = GC.getWindow().getScaledWidth() / 2.0F;
               float var12 = GC.getWindow().getScaledHeight() / 2.0F;

               for (int var13 = this.cF.size() - 1; var13 >= 0; var13--) {
                  CloudWaypoints.II1Il11l111II11IIl var14 = this.cF.get(var13);
                  if (var14.l1111II <= var3) {
                     this.cF.remove(var13);
                  } else {
                     I111IIll11l.l11II1IIl1IIlIll1IIl var15 = var14.cH;
                     boolean var16 = var15.server().equals(var5) || IIIl1lIl1I1111llIlI1IIlIlI(var15.server(), var5);
                     if (var16 && CosmeticsConfig(var15.dimension(), var6)) {
                        Vec3d var17 = this.follow.isEnabled() ? this.II1Il11l111II11IIl(var14, var1.getTickDelta()) : null;
                        Vec3d var18 = var17 == null
                           ? new Vec3d(var15.ll1I1I1Il1l111l1I11Ill11I11l1(), var15.ll1II11l1lI1llI(), var15.l11I1l1l11l111IIl1())
                           : var17;
                        float var19 = Math.min(1.0F, (float)(var14.l1111II - var3) / 3000.0F);
                        float var20 = Math.min(1.0F, (float)(var3 - var14.cI) / 280.0F);
                        double var21 = var9.distanceTo(var18);
                        String var23 = var14.cL;
                        String var24 = var14.meters(var21);
                        Color var25 = new Color(var15.I1lll11l()).I1lllIIlIlll(var19);
                        if (ll1IIIII1I11l11.lllIlIIIII1l(var18)) {
                           Vec3d var26 = ll1IIIII1I11l11.lllI1l1lllIl1l1(var18);
                           this.II1Il11l111II11IIl(var7, var8, (float)var26.x, (float)var26.y, var23, var24, var25, var21, var10, var19, var20);
                        } else if (this.compass.isEnabled()) {
                           this.II1Il11l111II11IIl(var7, var8, var11, var12, var18, var9, var24, var25, var10);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static final class II1Il11l111II11IIl {
      private final I111IIll11l.l11II1IIl1IIlIll1IIl cH;
      private final long cI;
      private long l1111II;
      private Entity Illllll1lIllIIIII11I1l;
      private UUID I1l1Ill1llllII1lI1l1lI1l11lIII;
      private boolean cJ;
      private long cK;
      private final String cL;
      private long cM = Long.MIN_VALUE;
      private String cN = "";
      private static final int __avt = 23070;

      private II1Il11l111II11IIl(I111IIll11l.l11II1IIl1IIlIll1IIl var1, long var2, long var4) {
         this.cH = var1;
         this.cI = var2;
         this.l1111II = var4;
         this.cL = var1.username() + (var1.label().isEmpty() ? "" : ": " + var1.label());
      }

      private String meters(double var1) {
         if (__avt == 23070) {
            long var3 = Math.round(var1);
            if (var3 != this.cM) {
               this.cM = var3;
               this.cN = var3 + " м";
            }

            return this.cN;
         } else {
            throw new IllegalStateException();
         }
      }

      private boolean l1I1IlllIlI(I111IIll11l.l11II1IIl1IIlIll1IIl var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return this.cH.username().equalsIgnoreCase(var1.username())
               && Math.floor(this.cH.ll1I1I1Il1l111l1I11Ill11I11l1()) == Math.floor(var1.ll1I1I1Il1l111l1I11Ill11I11l1())
               && Math.floor(this.cH.ll1II11l1lI1llI()) == Math.floor(var1.ll1II11l1lI1llI())
               && Math.floor(this.cH.l11I1l1l11l111IIl1()) == Math.floor(var1.l11I1l1l11l111IIl1());
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
