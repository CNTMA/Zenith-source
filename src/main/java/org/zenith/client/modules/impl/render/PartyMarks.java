package org.zenith.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.Color;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Rotation;
import org.zenith.CloudManager;
import org.zenith.NumberSetting;
import org.zenith.KeybindSetting;
import org.zenith.Module;
import org.zenith.KeyEvent;
import org.zenith.StringSetting;
import org.zenith.BooleanSetting;
import org.zenith.lIIII11lIIl1;
import org.zenith.Render2DEvent;
import org.zenith.ll1IIIII1I11l11;
import org.zenith.CloudSocial;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;
import org.zenith.utility.render.display.base.Animation;

@ModuleInfo(name = "PartyMarks", category = ModuleCategory.RENDER, description = "module.partymarks.description")
public final class PartyMarks extends Module {
   public static final PartyMarks jn = new PartyMarks();
   public static final List<PartyMarks.l1I1IlllIlI> jo = List.of(
      new PartyMarks.l1I1IlllIlI("base", MenuGlyph.STORAGE, -10443270),
      new PartyMarks.l1I1IlllIlI("spawner", MenuGlyph.PARTICLES, -757066),
      new PartyMarks.l1I1IlllIlI("mine", MenuGlyph.CRAFT, -6052957),
      new PartyMarks.l1I1IlllIlI("farm", MenuGlyph.HAND, -11870592),
      new PartyMarks.l1I1IlllIlI("portal", MenuGlyph.WORLD, -5796870),
      new PartyMarks.l1I1IlllIlI("loot", MenuGlyph.CHESTPLATE, -278748),
      new PartyMarks.l1I1IlllIlI("danger", MenuGlyph.CRIT, -495247),
      new PartyMarks.l1I1IlllIlI("pin", MenuGlyph.PIN, -13058568)
   );
   private static final Color jp = new Color(-1096636);
   private final BooleanSetting showMarks = new BooleanSetting("module.partyMarks.showMarks", "module.partyMarks.showMarks.desc", true);
   private final BooleanSetting showDeaths = new BooleanSetting("module.partyMarks.showDeaths", "module.partyMarks.showDeaths.desc", true);
   private final NumberSetting deathMinutes = new NumberSetting(
      "module.partyMarks.deathMinutes", 30.0F, 0.0F, 240.0F, 5.0F, "module.partyMarks.deathMinutes.desc", " min", null, null
   );
   private final NumberSetting maxDistance = new NumberSetting(
      "module.partyMarks.maxDistance", 2000.0F, 50.0F, 10000.0F, 50.0F, "module.partyMarks.maxDistance.desc", " m", null, null
   );
   private final NumberSetting scale2 = new NumberSetting(
      "module.partyMarks.scale", 100.0F, 50.0F, 200.0F, 5.0F, "module.partyMarks.scale.desc", " %", null, null
   );
   private final BooleanSetting compass = new BooleanSetting("module.partyMarks.compass", "module.partyMarks.compass.desc", true);
   private final NumberSetting compassRadius = new NumberSetting(
      "module.partyMarks.compassRadius", 46.0F, 16.0F, 140.0F, 2.0F, "module.partyMarks.compassRadius.desc", " px", null, null
   );
   public final KeybindSetting markKey = new KeybindSetting("module.partyMarks.markKey", "module.partyMarks.markKey.desc", -1);
   public final StringSetting markName = new StringSetting(
      "module.partyMarks.markName",
      "module.partyMarks.markName.desc",
      "",
      "module.partyMarks.markName.empty",
      StringSetting.II1Il11l111II11IIl.lIIl1llIlI1I11Il1I1Illll(32)
   );
   private volatile long jz;
   private volatile long jA;
   private long jB;
   private static final int __avt = __aetherealVaultGate();

   private void II1Il11l111II11IIl(
      Animation var1,
      ZenithStyle var2,
      float var3,
      float var4,
      MenuGlyph var5,
      String var6,
      String var7,
      Color var8,
      double var9,
      float var11
   ) {
      Font var12 = Fonts.NEW_MEDIUM.getFont(6.5F);
      float var13 = MathHelper.clamp((float)((var9 - 8.0) / 200.0), 0.0F, 1.0F);
      float var14 = (1.0F - 0.25F * var13) * var11;
      float var15 = GuiStyle.PADDING.intValue();
      float var16 = 9.0F;
      float var17 = Math.max(var12.height() + var15, var16 + 3.0F);
      float var18 = var15 + var16 + 3.0F + var12.width(var6) + var15;
      float var19 = var15 + var12.width(var7) + var15;
      float var20 = var18 + var19;
      float var21 = 9.0F;
      float var22 = var3 - var20 / 2.0F;
      float var23 = var4 - var21 - var17;
      var1.pushMatrix();
      var1.getMatrices().translate(var3, var4);
      var1.getMatrices().scale(var14, var14);
      var1.getMatrices().translate(-var3, -var4);
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var24 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var17 / 2.0F);
      var1.drawRoundedRect(var22, var23, var20, var17, var24, var2.getHudBackground().lI11lIl11Il11111llll());
      var1.drawRoundedRect(
         var22 + 1.5F,
         var23 + (var17 - var16) / 2.0F,
         var16,
         var16,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var16 / 2.0F),
         var8.I1lllIIlIlll(0.9F)
      );
      var5.draw(var1, var22 + 1.5F + (var16 - 6.0F) / 2.0F, var23 + (var17 - 6.0F) / 2.0F, new Color(255, 255, 255));
      float var25 = var23 + (var17 - var12.height()) / 2.0F;
      var1.drawText(var12, var6, var22 + 1.5F + var16 + 4.0F, var25, var2.getTextEnable().lI11lIl11Il11111llll());
      var1.drawText(var12, var7, var22 + var18 + var15 * 0.5F, var25, var2.getTextTertiary().lI11lIl11Il11111llll());
      var1.drawRect(var3 - 0.5F, var23 + var17, 1.0F, var21 - 2.0F, var8.I1lllIIlIlll(0.8F));
      var1.drawRoundedRect(var3 - 1.5F, var4 - 1.5F, 3.0F, 3.0F, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5F), var8);
      var1.popMatrix();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void onRender2D(Render2DEvent var1) {
      CloudManager var2 = cloud();
      if (var2 != null && GC.world != null && GC.player != null) {
         ZenithStyle var3 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
         if (var3 != null) {
            CustomDrawContext var4 = var1.l1llII1IIlIlIIlI1();
            Animation var5 = Animation.of(var4, 0, 0, var1.getTickDelta());
            String var6 = var2.IllllI1lIIIIl1I1lll111();
            String var7 = var2.IIIlIIllI1I1lI111I11lIl1lIIl();
            Vec3d var8 = GC.getEntityRenderDispatcher().camera.getCameraPos();
            float var9 = this.scale2.IlIIl1IIl1IlI1IIl1Il1() / 100.0F;
            double var10 = this.maxDistance.IlIIl1IIl1IlI1IIl1Il1();
            CloudSocial var12 = var2.social();
            if (this.showMarks.isEnabled()) {
               for (CloudSocial.l1IIl11lI var14 : var12.IIlIIIIl1llI()) {
                  if (var14.server().equals(var6)
                     && var14.dimension().equals(var7)
                     && IIIlll111l111(var14.ll1I1I1Il1l111l1I11Ill11I11l1(), var14.ll1II11l1lI1llI(), var14.l11I1l1l11l111IIl1())) {
                     Vec3d var15 = new Vec3d(var14.ll1I1I1Il1l111l1I11Ill11I11l1(), var14.ll1II11l1lI1llI() + 0.5, var14.l11I1l1l11l111IIl1());
                     double var16 = var8.distanceTo(var15);
                     boolean var18 = var14.lIllIIIll11llIlll1ll1l() == this.jz;
                     if (!(var16 > var10) || var18) {
                        PartyMarks.l1I1IlllIlI var19 = IlII11Il1lIllI1II(var14.I1IlII1l1II1lI());
                        Color var20 = new Color(var14.color() == -1 ? var19.color() : var14.color());
                        this.II1Il11l111II11IIl(
                           var5, var3, var15, var8, var19.glyph(), I1lIIIll1lIIl1IllllIlIll11(var14.name()), meters(var16), var20, var16, var9, var18
                        );
                     }
                  }
               }
            }

            if (this.showDeaths.isEnabled()) {
               long var22 = this.deathMinutes.IlIIl1IIl1IlI1IIl1Il1() <= 0.0F ? 0L : System.currentTimeMillis() - (long)this.deathMinutes.IlIIl1IIl1IlI1IIl1Il1() * 60000L;

               for (CloudSocial.II1Il11l111II11IIl var24 : var12.TokenRotationConfig()) {
                  boolean var17 = var24.lIllIIIll11llIlll1ll1l() == this.jA;
                  if (var24.server().equals(var6)
                     && var24.dimension().equals(var7)
                     && (var24.time() >= var22 || var17)
                     && IIIlll111l111(var24.ll1I1I1Il1l111l1I11Ill11I11l1(), var24.ll1II11l1lI1llI(), var24.l11I1l1l11l111IIl1())) {
                     Vec3d var25 = new Vec3d(var24.ll1I1I1Il1l111l1I11Ill11I11l1(), var24.ll1II11l1lI1llI() + 0.5, var24.l11I1l1l11l111IIl1());
                     double var26 = var8.distanceTo(var25);
                     if (!(var26 > var10) || var17) {
                        String var21 = (var24.uid() == var2.llIll1lIlIIlIlII() ? t("cloud.death.mine") : I1lIIIll1lIIl1IllllIlIll11(var24.name()))
                           + " · "
                           + var24.IIlI1lIlI1I1l1I11l1lII1IIlI().size();
                        this.II1Il11l111II11IIl(
                           var5,
                           var3,
                           var25,
                           var8,
                           MenuGlyph.CLOSE,
                           var21,
                           meters(var26),
                           jp,
                           var26,
                           var9,
                           var17 || var24.uid() == var2.llIll1lIlIIlIlII() && System.currentTimeMillis() - var24.time() < 600000L
                        );
                     }
                  }
               }
            }
         }
      }
   }

   public boolean l1IlIll11lIll() {
      CloudManager var1 = cloud();
      if (var1 != null && GC.player != null && GC.world != null && var1.social().MotorRotationConfig()) {
         Vec3d var2 = GC.player.getEyePos();
         Rotation var3 = new Rotation(GC.player.getYaw(), GC.player.getPitch());
         BlockHitResult var4 = lIIII11lIIl1.II1Il11l111II11IIl(var2, 256.0, var3, false);
         Vec3d var5 = var4 != null && var4.getType() != Type.MISS ? Vec3d.ofBottomCenter(var4.getBlockPos().up()) : GC.player.getEntityPos();
         PartyMarks.II1Il11l111II11IIl var6 = this.I1l11IIlIIIll1l1lI1II(var4);
         PartyMarks.l1I1IlllIlI var7 = IlII11Il1lIllI1II(var6.I1IlII1l1II1lI());
         String var8 = this.markName.getValue() != null && !this.markName.getValue().isBlank() ? this.markName.getValue().strip() : var6.name();
         var1.social()
            .II1Il11l111II11IIl(0L, var1.IllllI1lIIIIl1I1lll111(), var1.IIIlIIllI1I1lI111I11lIl1lIIl(), var5.x, var5.y, var5.z, var8, var7.key(), var7.color());
         if (GC.player != null) {
            GC.player.playSound((SoundEvent)SoundEvents.BLOCK_NOTE_BLOCK_BELL.value(), 0.6F, 1.4F);
         }

         return true;
      } else {
         return false;
      }
   }

   public long I1l1l1IIl1l11lII1111() {
      return this.jA;
   }

   private void II1Il11l111II11IIl(
      Animation var1,
      ZenithStyle var2,
      Vec3d var3,
      Vec3d var4,
      MenuGlyph var5,
      String var6,
      String var7,
      Color var8,
      double var9,
      float var11,
      boolean var12
   ) {
      if (ll1IIIII1I11l11.lllIlIIIII1l(var3)) {
         Vec3d var13 = ll1IIIII1I11l11.lllI1l1lllIl1l1(var3);
         this.II1Il11l111II11IIl(var1, var2, (float)var13.x, (float)var13.y, var5, var6, var7, var8, var9, var11);
      } else if (var12 && this.compass.isEnabled()) {
         this.II1Il11l111II11IIl(var1, var2, var3, var4, var5, var7, var8, var11);
      }
   }

   private static String I1lIIIll1lIIl1IllllIlIll11(String var0) {
      return var0 == null ? "" : (var0.length() > 32 ? var0.substring(0, 32) : var0);
   }

   private static String t(String var0) {
      return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var0);
   }

   public static PartyMarks.l1I1IlllIlI IlII11Il1lIllI1II(String var0) {
      if (__avt == 23070) {
         for (PartyMarks.l1I1IlllIlI var2 : jo) {
            if (var2.key().equals(var0)) {
               return var2;
            }
         }

         return jo.get(jo.size() - 1);
      } else {
         throw new IllegalStateException();
      }
   }

   private static CloudManager cloud() {
      return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI() == null ? null : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().FriendPreferences();
   }

   public void clearFocus() {
      this.jz = 0L;
      this.jA = 0L;
   }

   public String rlInIIln(double var1) {
      return null;
   }

   @EventTarget
   public void onKey(KeyEvent var1) {
      if (this.markKey.getKeyCode() > 0 && var1.l1IIIIl1lII1IlIIIll1(this.markKey.getKeyCode())) {
         this.l1IlIll11lIll();
      } else {
         int var2 = CloudWaypoints.ch.I11ll11I111llllIlI1II11l1lIl().getKeyCode();
         if (var2 > 0 && var1.l1IIIIl1lII1IlIIIll1(var2)) {
            long var3 = System.currentTimeMillis();
            if (var3 - this.jB < 350L) {
               this.jB = 0L;
               this.l1IlIll11lIll();
            } else {
               this.jB = var3;
            }
         }
      }
   }

   private PartyMarks() {
   }

   private void II1Il11l111II11IIl(
      Animation var1, ZenithStyle var2, Vec3d var3, Vec3d var4, MenuGlyph var5, String var6, Color var7, float var8
   ) {
      double var9 = var3.x - var4.x;
      double var11 = var3.z - var4.z;
      float var13 = (float)Math.toDegrees(Math.atan2(var11, var9)) - 90.0F;
      float var14 = MathHelper.wrapDegrees(var13 - GC.getEntityRenderDispatcher().camera.getYaw());
      double var15 = Math.toRadians(var14);
      float var17 = this.compassRadius.IlIIl1IIl1IlI1IIl1Il1() * var8;
      float var18 = GC.getWindow().getScaledWidth() / 2.0F + (float)Math.sin(var15) * var17;
      float var19 = GC.getWindow().getScaledHeight() / 2.0F - (float)Math.cos(var15) * var17;
      Font var20 = Fonts.NEW_REGULAR.getFont(6.0F);
      float var21 = 8.0F;
      float var22 = var21 + 3.0F;
      float var23 = 1.5F + var21 + 3.0F + var20.width(var6) + 4.0F;
      float var24 = var18 - var23 / 2.0F;
      float var25 = var19 - var22 / 2.0F;
      var1.drawRoundedRect(
         var24,
         var25,
         var23,
         var22,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var22 / 2.0F),
         var2.getHudBackground().lI11lIl11Il11111llll()
      );
      var1.drawRoundedRect(var24 + 1.5F, var25 + 1.5F, var21, var21, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var21 / 2.0F), var7);
      var5.draw(var1, var24 + 1.5F + (var21 - 6.0F) / 2.0F, var25 + 1.5F + (var21 - 6.0F) / 2.0F, new Color(255, 255, 255));
      var1.drawText(var20, var6, var24 + 1.5F + var21 + 3.0F, var25 + (var22 - var20.height()) / 2.0F, var2.getTextSecondary().lI11lIl11Il11111llll());
   }

   private static String meters(double var0) {
      return var0 >= 1000.0 ? Math.round(var0 / 100.0) / 10.0 + "k" : Math.round(var0) + "m";
   }

   public PartyMarks.II1Il11l111II11IIl I1l11IIlIIIll1l1lI1II(BlockHitResult var1) {
      if (var1 != null && var1.getType() != Type.MISS && GC.world != null) {
         Block var2 = GC.world.getBlockState(var1.getBlockPos()).getBlock();
         String var3 = Registries.BLOCK.getId(var2).getPath();
         String var4;
         if (var3.contains("spawner")) {
            var4 = "spawner";
         } else if (var3.contains("chest") || var3.equals("barrel") || var3.contains("shulker_box") || var3.equals("hopper")) {
            var4 = "loot";
         } else if (var3.contains("portal") || var3.equals("end_gateway") || var3.contains("obsidian")) {
            var4 = "portal";
         } else if (var3.endsWith("_ore") || var3.equals("ancient_debris") || var3.contains("amethyst")) {
            var4 = "mine";
         } else if (var3.equals("farmland")
            || var3.equals("wheat")
            || var3.equals("carrots")
            || var3.equals("potatoes")
            || var3.equals("beetroots")
            || var3.contains("melon")
            || var3.contains("pumpkin")
            || var3.equals("sugar_cane")
            || var3.equals("nether_wart")
            || var3.equals("cactus")
            || var3.equals("bamboo")) {
            var4 = "farm";
         } else if (var3.endsWith("_bed")
            || var3.equals("crafting_table")
            || var3.contains("furnace")
            || var3.equals("enchanting_table")
            || var3.equals("anvil")
            || var3.equals("respawn_anchor")) {
            var4 = "base";
         } else if (!var3.equals("lava") && !var3.equals("magma_block") && !var3.equals("tnt") && !var3.contains("sculk")) {
            var4 = "pin";
         } else {
            var4 = "danger";
         }

         String var5 = var4.equals("pin") ? var2.getName().getString() : t("cloud.mark.icon." + var4);
         return new PartyMarks.II1Il11l111II11IIl(var4, var5.length() > 32 ? var5.substring(0, 32) : var5);
      } else {
         return new PartyMarks.II1Il11l111II11IIl("pin", t("cloud.mark.icon.pin"));
      }
   }

   public void ll11l1I1l1II(long var1) {
      this.jA = var1;
      this.jz = 0L;
      this.setToggled(true);
   }

   public long llI1111ll1I1I11I1() {
      return this.jz;
   }

   public void I1llIIIll1Il1l1lIlII1lIIl(long var1) {
      if (__avt == 23070) {
         this.jz = var1;
         this.jA = 0L;
         this.setToggled(true);
      } else {
         throw new IllegalStateException();
      }
   }

   private static boolean IIIlll111l111(double var0, double var2, double var4) {
      return Double.isFinite(var0)
         && Double.isFinite(var2)
         && Double.isFinite(var4)
         && Math.abs(var0) <= 3.0E7
         && Math.abs(var4) <= 3.0E7
         && Math.abs(var2) <= 100000.0;
   }

   public static final class II1Il11l111II11IIl {
      private final String jC;
      private final String jD;
      private static final int __avt = 23070;

      public String I1IlII1l1II1lI() {
         return this.jC;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.jC, this.jD);
      }

      public II1Il11l111II11IIl(String var1, String var2) {
         this.jC = var1;
         this.jD = var2;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public int I1IlII1l1II1lI_R1() {
         return 0;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "icon=" + this.jC + ", " + "name=" + this.jD + "]";
      }

      public String name() {
         return this.jD;
      }
   }

   public static final class l1I1IlllIlI {
      private final String jE;
      private final MenuGlyph jF;
      private final int jG;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.jE, this.jF, this.jG);
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "key=" + this.jE + ", " + "glyph=" + this.jF + ", " + "color=" + this.jG + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String key() {
         return this.jE;
      }

      public MenuGlyph glyph() {
         return this.jF;
      }

      public l1I1IlllIlI(String var1, MenuGlyph var2, int var3) {
         this.jE = var1;
         this.jF = var2;
         this.jG = var3;
      }

      public int color() {
         return this.jG;
      }
   }
}
