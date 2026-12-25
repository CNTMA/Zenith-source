package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BundleContentsComponent;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Hand;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.opengl.GL11;
import org.zenith.Color;
import org.zenith.I111Ill1lIllIIIl;
import org.zenith.I111lIlIIll1III1IIII1;
import org.zenith.ModuleInfo;
import org.zenith.I1I1lll1lIII1Il1llll1;
import org.zenith.ModuleCategory;
import org.zenith.RenderState;
import org.zenith.Il1II11111lIl1l1lllllllI11I;
import org.zenith.Il1III11llIlIlIl1l1IlI1IIlI;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.KeybindSetting;
import org.zenith.IllIl11l111Il11IlI1Il;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.KeyEvent;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.l1I1IlIlI11III1l111IllI11llIll;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.l1lII1IIl1lllll1II11l11IIl;
import org.zenith.l1lII1IllIII;
import org.zenith.BooleanSetting;
import org.zenith.Setting;
import org.zenith.lIlIIlI1IlllI11;
import org.zenith.RenderScreenEvent;
import org.zenith.ModeSetting;
import org.zenith.Render3DEvent;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "PotionThrower", category = ModuleCategory.MISC, description = "module.potionThrower.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class PotionThrower extends Module {
   private static final PotionThrower.II1Il11l111II11IIl[] llIl1lII1IlI1l1lII = PotionThrower.II1Il11l111II11IIl.values();
   public static final PotionThrower llI1l1I1Il1I1 = new PotionThrower();
   private static final float I1I1I1lIIIIl1l1 = 62.0F;
   private static final float lI1I1IllIlIlIll1II1lI11lIlIIII = 98.0F;
   private static final float IIl111I1I1l1Il1lI1lI1 = 0.35F;
   private static final float I1lI1l111I1II11l = 2.4F;
   private final ModeSetting mode = new ModeSetting(
      "module.potionThrower.mode", "module.potionThrower.mode.desc", "module.potionThrower.modeWheel", "module.potionThrower.modeKeys"
   );
   private final KeybindSetting wheelBind = new KeybindSetting(
      "module.potionThrower.wheelBind", "module.potionThrower.wheelBind.desc", -1, () -> this.mode.lI1IlIl1I11II111l11l(0)
   );
   private final BooleanSetting drawRadius = new BooleanSetting("module.potionThrower.drawRadius", "module.potionThrower.drawRadius.desc", true);
   private final List<PotionThrower.l1I1IlllIlI> ll1I1IlIlI = new ArrayList<>();
   private final Animation I1l11IIIll1Il111IllI = new Animation(280L, Ill111IlI11l.I1llIIIll1Il1l1lIlII1lIIl);
   private final Animation[] IlIlIl1l1llII1ll1Ill1I = new Animation[llIl1lII1IlI1l1lII.length];
   private final ItemStack[] IllllI11l1IllI1IlIlIIl1l11 = new ItemStack[llIl1lII1IlI1l1lII.length];
   private final int[] IllI11llIll1ll1Il1lllIIl = new int[llIl1lII1IlI1l1lII.length];
   private boolean IlIllIll1lIlIlI1IlII11;
   private boolean lI111lIlII1II1lI1I11l;
   private int Il111I1Illl111I = -1;
   private static final int __avt = __aetherealVaultGate();

   private void I1Il11I1111I1I1ll111IIIlIll() {
      this.IlIllIll1lIlIlI1IlII11 = false;
      this.Il111I1Illl111I = -1;
      this.lllI1IIllI1II1(false);
   }

   private void II1Il11l111II11IIl(MatrixStack var1, ZenithStyle var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      float var9 = 360.0F / llIl1lII1IlI1l1lII.length;
      float var10 = var9 - 2.4F;

      for (int var11 = 0; var11 < llIl1lII1IlI1l1lII.length; var11++) {
         float var12 = this.IlIlIl1l1llII1ll1Ill1I[var11].II1Il11l111II11IIl(var11 == var8 ? 1.0F : 0.0F);
         boolean var13 = this.IllllI11l1IllI1IlIlIIl1l11[var11] == null;
         float var14 = var6 + var12 * 6.0F;
         Color var15;
         Color var16;
         if (var13) {
            var15 = var2.getDisableActiveBg()
               .lI11lIl11Il11111llll()
               .I1lllIIlIlll(var7)
               .IllI1l1l1(var2.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7), var12 * 0.45F);
            var16 = var2.getRightBackground()
               .lI11lIl11Il11111llll()
               .I1lllIIlIlll(var7 * 0.9F)
               .IllI1l1l1(var2.getPrimaryColor().lI11lIl11Il11111llll().IIIIlIllI1111I1lIl(0.55F).I1lllIIlIlll(var7), var12 * 0.4F);
         } else {
            var15 = var2.getSurfaceDisableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var7);
            var16 = var2.getRightBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.92F);
            if (var12 > 0.001F) {
               Color var17 = var2.getSurfaceEnableBackground()
                  .lI11lIl11Il11111llll()
                  .I1lllIIlIlll(var7)
                  .IllI1l1l1(var2.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7), var12 * 0.65F);
               Color var18 = var2.getPrimaryColor().lI11lIl11Il11111llll().IIIIlIllI1111I1lIl(0.48F).I1lllIIlIlll(var7);
               var15 = var15.IllI1l1l1(var17, var12);
               var16 = var16.IllI1l1l1(var18, var12);
            }
         }

         var1.push();
         var1.translate(var3, var4, 0.0F);
         var1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var11 * var9 + 1.2F));
         var1.translate(-var3, -var4, 0.0F);
         IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(
            var1.peek().getPositionMatrix(), var3 - var14, var4 - var14, var14 * 2.0F, var14 * 2.0F, var14 - var5, var10, 0.0F, var15, var16, var16, var15
         );
         if (var12 > 0.01F) {
            IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(
               var1.peek().getPositionMatrix(),
               var3 - var14,
               var4 - var14,
               var14 * 2.0F,
               var14 * 2.0F,
               1.35F + var12,
               var10,
               0.0F,
               var2.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * var12 * 0.8F)
            );
         }

         var1.pop();
      }
   }

   static String l1lll11l1l() {
      return null;
   }

   @EventTarget
   public void onKey(KeyEvent var1) {
      if (GC.player != null && GC.player.currentScreenHandler instanceof PlayerScreenHandler) {
         if (this.mode.lI1IlIl1I11II111l11l(0)) {
            this.l1I1IlllIlI(var1);
         } else if (GC.currentScreen == null) {
            for (PotionThrower.l1I1IlllIlI var3 : this.ll1I1IlIlI) {
               if (var3.l1I1I1ll1lI1I1llIl1I1l.getKeyCode() != -1) {
                  if (var1.l1IIIIl1lII1IlIIIll1(var3.l1I1I1ll1lI1I1llIl1I1l.getKeyCode())) {
                     var3.lIlIl11ll1I = true;
                  }

                  if (var1.l11IllI1I11(var3.l1I1I1ll1lI1I1llIl1I1l.getKeyCode())) {
                     var3.lIlIl11ll1I = false;
                     this.II1Il11l111II11IIl(var3.lllII11IIIIl);
                  }
               }
            }
         }
      }
   }

   private void I111I1Il1I11() {
      Arrays.fill(this.IllllI11l1IllI1IlIlIIl1l11, null);
      Arrays.fill(this.IllI11llIll1ll1Il1lllIIl, 0);

      for (Slot var2 : GC.player.currentScreenHandler.slots) {
         ItemStack var3 = var2.getStack();
         if (!var3.isEmpty()) {
            boolean var4 = var2.id != 46;
            this.II1Il11l111II11IIl(var3, var4, false);
            BundleContentsComponent var5 = (BundleContentsComponent)var3.get(DataComponentTypes.BUNDLE_CONTENTS);
            if (var5 != null) {
               for (ItemStack var7 : var5.iterate()) {
                  this.II1Il11l111II11IIl(var7, var4, true);
               }
            }
         }
      }
   }

   private void II1Il11l111II11IIl(
      org.zenith.utility.render.display.base.Animation var1, ZenithStyle var2, float var3, float var4, float var5, float var6, float var7
   ) {
      for (int var8 = 0; var8 < 2; var8++) {
         if (var8 == 1) {
            Il1III11llIlIlIl1l1IlI1IIlI.flush();
         }

         for (int var9 = 0; var9 < llIl1lII1IlI1l1lII.length; var9++) {
            PotionThrower.II1Il11l111II11IIl var10 = llIl1lII1IlI1l1lII[var9];
            float var11 = this.IlIlIl1l1llII1ll1Ill1I[var9].I1IlII1l1l1lll();
            float var12 = (float)((-Math.PI / 2) + (Math.PI * 2) * ((var9 + 0.5) / llIl1lII1IlI1l1lII.length));
            float var13 = (var5 + var6) / 2.0F + var11 * 4.0F;
            float var14 = var3 + (float)Math.cos(var12) * var13;
            float var15 = var4 + (float)Math.sin(var12) * var13;
            if (var8 == 0) {
               ItemStack var16 = this.IllllI11l1IllI1IlIlIIl1l11[var9];
               boolean var17 = var16 == null;
               this.II1Il11l111II11IIl(var1, var17 ? var10.icon() : var16, var14 - 8.0F, var15 - 8.0F, var17 ? var7 * 0.45F : var7);
            } else {
               int var21 = this.IllI11llIll1ll1Il1lllIIl[var9];
               if (var21 > 1) {
                  Font var22 = Fonts.NEW_SEMIBOLD.getFont(6.0F);
                  String var18 = String.valueOf(var21);
                  float var19 = var14 + 8.0F - var22.width(var18);
                  float var20 = var15 + 5.5F;
                  var1.drawText(var22, var18, var19 + 0.5F, var20 + 0.5F, var2.getRightBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
                  var1.drawText(var22, var18, var19, var20, var2.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
               }
            }
         }
      }
   }

   @Override
   public List<Setting> getSettings() {
      if (__avt == 23070) {
         ArrayList var1 = new ArrayList<>(List.of(this.mode, this.wheelBind, this.drawRadius));
         this.ll1I1IlIlI.forEach(var1x -> var1.add(var1x.l1I1I1ll1lI1I1llIl1I1l));
         return var1;
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(PotionThrower.II1Il11l111II11IIl var1, l1lII1IllIII.II1Il11l111II11IIl var2) {
      Slot var3 = var2.III1llIIlI11I1IIIl11l1l11l11();
      if (l1lII1IllIII.II1Il11l111II11IIl(var3, var2.ll11III1lll1II(), Hand.MAIN_HAND, false)
         && l1lII1IllIII.lIIl11l111lIIl1ll(GC.player.getMainHandStack(), var1.l111IIlII1llIl1lIl)) {
         org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
            .l1I1IIl111Il1l1l()
            .II1Il11l111II11IIl(new I1I1lll1lIII1Il1llll1.l1I1IlllIlI(PotionThrower.class).II1Il11l111II11IIl(Il1II11111lIl1l1lllllllI11I.class, var0 -> {
               if (var0.isCancelled()) {
                  return false;
               }

               IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
               var0.cancel();
               return true;
            }).II1Il11l111II11IIl(I111lIlIIll1III1IIII1.class, var1x -> {
               I111Ill1lIllIIIl.II1Il11l111II11IIl(PotionThrower.class, () -> l1lII1IllIII.II1Il11l111II11IIl(var3, 0, Hand.MAIN_HAND, false));
               return true;
            }));
      } else {
         l1lII1IllIII.l1I1IlllIlI(Items.SPLASH_POTION, var1.Il1llI11II1l());
      }
   }

   private void lllI1IIllI1II1(boolean var1) {
      if (GC != null && GC.mouse != null) {
         if (var1) {
            if (!this.lI111lIlII1II1lI1I11l) {
               GC.mouse.unlockCursor();
               this.lI111lIlII1II1lI1I11l = true;
            }
         } else {
            if (this.lI111lIlII1II1lI1I11l) {
               if (GC.currentScreen == null) {
                  GC.mouse.lockCursor();
               }

               this.lI111lIlII1II1lI1I11l = false;
            }
         }
      }
   }

   private void II1Il11l111II11IIl(MatrixStack var1, float var2, float var3, float var4, float var5) {
      float var6 = Gy.lIll1Il1lll111l11l1I1llllI().getBlurPower();
      if (!(var6 <= 0.0F)) {
         float var7 = var4 + 7.0F;
         IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(
            var1.peek().getPositionMatrix(),
            var2 - var7,
            var3 - var7,
            var7 * 2.0F,
            var7 * 2.0F,
            var6,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var7),
            Color.Sa.I1lllIIlIlll(var5 * 0.92F),
            true,
            false
         );
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.I1Il11I1111I1I1ll111IIIlIll();
         this.ll1I1IlIlI.forEach(var0 -> var0.lIlIl11ll1I = false);
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private int IllI1l1l1(float var1, float var2, float var3, float var4, float var5) {
      float var6 = var1 - var3;
      float var7 = var2 - var4;
      if (Math.sqrt(var6 * var6 + var7 * var7) < var5 * 0.35F) {
         return -1;
      }

      double var8 = Math.atan2(var7, var6) + (Math.PI / 2);
      if (var8 < 0.0) {
         var8 += Math.PI * 2;
      }

      int var10 = (int)Math.floor(var8 / (Math.PI * 2) * llIl1lII1IlI1l1lII.length);
      return var10 >= 0 && var10 < llIl1lII1IlI1l1lII.length ? var10 : -1;
   }

   private void II1Il11l111II11IIl(
      org.zenith.utility.render.display.base.Animation var1, ZenithStyle var2, float var3, float var4, float var5, float var6
   ) {
      float var7 = 32.0F * var6;
      var1.drawRoundedRect(
         var3 - var7,
         var4 - var7,
         var7 * 2.0F,
         var7 * 2.0F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var7),
         var2.getLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var5 * 0.97F)
      );
      ItemStack var8 = GC.player.getMainHandStack();
      if (!var8.isEmpty() && var8.getItem() != Items.AIR) {
         this.II1Il11l111II11IIl(var1, var8, var3 - 8.0F, var4 - 8.0F, var5);
      }
   }

   private void l1I1IlllIlI(org.zenith.utility.render.display.base.Animation var1) {
      float var2 = this.I1l11IIIll1Il111IllI.II1Il11l111II11IIl(this.IlIllIll1lIlIlI1IlII11 ? 1.0F : 0.0F);
      if (var2 <= 0.005F && !this.IlIllIll1lIlIlI1IlII11) {
         for (Animation var14 : this.IlIlIl1l1llII1ll1Ill1I) {
            var14.l1I1IlllIlI(0.0F);
         }

         this.Il111I1Illl111I = -1;
      } else {
         if (this.IlIllIll1lIlIlI1IlII11) {
            this.lllI1IIllI1II1(true);
         }

         ZenithStyle var3 = Gy.MojangApi().getCurrentStyle();
         if (var3 != null) {
            float var4 = GC.getWindow().getScaledWidth() / 2.0F;
            float var5 = GC.getWindow().getScaledHeight() / 2.0F;
            float var6 = 0.85F + 0.15F * var2;
            float var7 = 62.0F * var6;
            float var8 = 98.0F * var6;
            int var9 = this.IlIllIll1lIlIlI1IlII11 ? this.IllI1l1l1(var1.getMouseX(), var1.getMouseY(), var4, var5, var7) : -1;
            this.Il111I1Illl111I = this.IlIllIll1lIlIlI1IlII11 ? var9 : -1;
            this.I111I1Il1I11();
            MatrixStack var10 = l11llIIll11l11I1IIllIll1.l1I1IlllIlI(var1.getMatrices());
            this.II1Il11l111II11IIl(var10, var4, var5, var8, var2);
            this.II1Il11l111II11IIl(var10, var3, var4, var5, var7, var8, var2, var9);
            this.II1Il11l111II11IIl(var1, var3, var4, var5, var7, var8, var2);
            this.II1Il11l111II11IIl(var1, var3, var4, var5, var2, var6);
            this.II1Il11l111II11IIl(var1, var10, var3, var4, var5, var8, var2, var9);
         }
      }
   }

   private void II1Il11l111II11IIl(ItemStack var1, boolean var2, boolean var3) {
      NbtComponent var4 = (NbtComponent)var1.get(DataComponentTypes.CUSTOM_DATA);
      if (var4 != null) {
         String var5 = var4.copyNbt().toString();
         boolean var6 = var1.getItem().equals(Items.SPLASH_POTION);

         for (int var7 = 0; var7 < llIl1lII1IlI1l1lII.length; var7++) {
            if (var5.contains(llIl1lII1IlI1l1lII[var7].l111IIlII1llIl1lIl)) {
               if (var2) {
                  this.IllI11llIll1ll1Il1lllIIl[var7] = this.IllI11llIll1ll1Il1lllIIl[var7] + var1.getCount();
               }

               if (var6 && (!var3 || this.IllllI11l1IllI1IlIlIIl1l11[var7] == null)) {
                  this.IllllI11l1IllI1IlIlIIl1l11[var7] = var1;
               }
            }
         }
      }
   }

   private void l1I1IlllIlI(PotionThrower.II1Il11l111II11IIl var1) {
      if (I111Ill1lIllIIIl.IllI1l1l1(PotionThrower.class)) {
         I111Ill1lIllIIIl.II1Il11l111II11IIl(PotionThrower.class, () -> {
            l1lII1IllIII.II1Il11l111II11IIl var2 = var1.IIllI11llIl1l1l1l1Il1lIlll1lI();
            if (var2 != null) {
               if (l1lII1IllIII.II1Il11l111II11IIl(var2)) {
                  l1lII1IllIII.l1I1IlllIlI(Items.SPLASH_POTION, var1.Il1llI11II1l());
               } else {
                  this.II1Il11l111II11IIl(var1, var2);
               }
            }
         });
      }
   }

   private void II1Il11l111II11IIl(org.zenith.utility.render.display.base.Animation var1, ItemStack var2, float var3, float var4, float var5) {
      RenderState.lllllll1ll11I();
      RenderState.Il1IIlI1II1lIl11();
      RenderState.IIlIlll11I1III1IIlIl111111ll(1.0F, 1.0F, 1.0F, Math.clamp(var5, 0.0F, 1.0F));

      try {
         var1.drawItem(var2, (int)var3, (int)var4);
      } finally {
         RenderState.IIlIlll11I1III1IIlIl111111ll(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private PotionThrower() {
      for (PotionThrower.II1Il11l111II11IIl var4 : llIl1lII1IlI1l1lII) {
         this.ll1I1IlIlI
            .add(
               new PotionThrower.l1I1IlllIlI(
                  var4, new KeybindSetting(var4.lIl11l1llIII1lllI, var4.lIl11l1llIII1lllI + ".desc", -1, () -> this.mode.lI1IlIl1I11II111l11l(1))
               )
            );
      }

      for (int var5 = 0; var5 < this.IlIlIl1l1llII1ll1Ill1I.length; var5++) {
         this.IlIlIl1l1llII1ll1Ill1I[var5] = new Animation(160L, Ill111IlI11l.I1II11IlIl1Il1II);
      }
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      if (this.drawRadius.isEnabled() && GC.player != null && GC.world != null) {
         if (this.mode.lI1IlIl1I11II111l11l(0)) {
            if (this.IlIllIll1lIlIlI1IlII11 && this.Il111I1Illl111I != -1) {
               this.II1Il11l111II11IIl(var1.IIlIIl1I111lIl11l(), llIl1lII1IlI1l1lII[this.Il111I1Illl111I]);
            }
         } else {
            for (PotionThrower.l1I1IlllIlI var3 : this.ll1I1IlIlI) {
               if (var3.lIlIl11ll1I) {
                  this.II1Il11l111II11IIl(var1.IIlIIl1I111lIl11l(), var3.lllII11IIIIl);
               }
            }
         }
      }
   }

   private void II1Il11l111II11IIl(PotionThrower.II1Il11l111II11IIl var1) {
      if (GC.player != null && this.l1II1IlIlIlIlI11I1(var1.lI11ll1I1lIIIIIll1I1I1lllI)) {
         if (var1.Ill1llII11111() == null
            && GC.player.getItemCooldownManager().getCooldownProgress(Items.SPLASH_POTION.getDefaultStack(), 0.0F) <= 0.0F
            && var1.IIllI11llIl1l1l1l1Il1lIlll1lI() != null) {
            this.l1I1IlllIlI(var1);
         } else {
            l1lII1IllIII.l1I1IlllIlI(Items.SPLASH_POTION, var1.Il1llI11II1l());
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void II1Il11l111II11IIl(
      org.zenith.utility.render.display.base.Animation var1,
      MatrixStack var2,
      ZenithStyle var3,
      float var4,
      float var5,
      float var6,
      float var7,
      int var8
   ) {
      if (!(var7 <= 0.5F)) {
         String var9;
         String var10;
         if (var8 != -1) {
            PotionThrower.II1Il11l111II11IIl var11 = llIl1lII1IlI1l1lII[var8];
            var9 = var11.ll11III11I11l1Il1l1IIllI();
            if (this.IllllI11l1IllI1IlIlIIl1l11[var8] == null) {
               var10 = translate("module.potionThrower.missing");
            } else if (!this.l1II1IlIlIlIlI11I1(var11.lI11ll1I1lIIIIIll1I1I1lllI)) {
               var10 = translate("module.potionThrower.noTarget");
            } else {
               var10 = translate("module.potionThrower.release");
            }
         } else {
            var9 = translate("module.potionThrower.title");
            var10 = translate("module.potionThrower.hint");
         }

         Font var17 = Fonts.NEW_SEMIBOLD.getFont(7.5F);
         Font var12 = Fonts.NEW_MEDIUM.getFont(5.5F);
         float var13 = Math.max(var17.width(var9), var12.width(var10)) + 20.0F;
         float var14 = var4 - var13 / 2.0F;
         float var15 = var5 - var6 - 38.0F;
         float var16 = Gy.lIll1Il1lll111l11l1I1llllI().getBlurPower();
         if (var16 > 0.0F) {
            IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(
               var2.peek().getPositionMatrix(),
               var14,
               var15,
               var13,
               27.0F,
               var16,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(7.0F),
               Color.Sa.I1lllIIlIlll(var7),
               true,
               false
            );
         }

         var1.drawRoundedRect(
            var14,
            var15,
            var13,
            27.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(7.0F),
            var3.getLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.92F)
         );
         var1.drawText(var17, var9, var4 - var17.width(var9) / 2.0F, var15 + 5.0F, var3.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
         var1.drawText(var12, var10, var4 - var12.width(var10) / 2.0F, var15 + 16.0F, var3.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
      }
   }

   private float Il1II1lI() {
      return (float)(GC.mouse.getY() * GC.getWindow().getScaledHeight() / GC.getWindow().getHeight());
   }

   @EventTarget(4)
   public void onRenderScreen(RenderScreenEvent var1) {
      if (GC.player != null && GC.world != null) {
         if (this.mode.lI1IlIl1I11II111l11l(0)) {
            if (GC.currentScreen == null) {
               this.l1I1IlllIlI(var1.II1IlI1l11I1llI11IllI1lI1l());
            }
         } else {
            if (this.IlIllIll1lIlIlI1IlII11 || this.lI111lIlII1II1lI1I11l) {
               this.I1Il11I1111I1I1ll111IIIlIll();
            }
         }
      }
   }

   private void II1Il11l111II11IIl(MatrixStack var1, float var2, int var3) {
      float var4 = GC.player.getWidth() / 2.0F;
      int var5 = this.l1II1IlIlIlIlI11I1(var2)
         ? org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
            .MojangApi()
            .getCurrentStyle()
            .getPrimaryColor()
            .lI11lIl11Il11111llll()
            .II11IllIIll1Ill1llIIlllIlI()
         : var3;
      Vec3d var6 = lIlIIlI1IlllI11.StoreManager(GC.player).add(var4, 0.02, var4);
      Vec3d var7 = var6.subtract(GC.getEntityRenderDispatcher().camera.getCameraPos());
      GL11.glEnable(2881);
      RenderState.lllllll1ll11I();
      RenderState.II1Il1ll1I1I11I1IIl1I();
      RenderState.I11ll1111lIl11I(false);
      RenderState.IlI1I1llIIlI();
      RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_CONSTANT_ALPHA);
      RenderState.Il11l1Il11("core/position_color");
      BufferBuilder var8 = Tessellator.getInstance().begin(DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);
      int var9 = 0;

      for (byte var10 = 90; var9 <= var10; var9++) {
         Vec3d var11 = lIlIIlI1IlllI11.II1Il11l111II11IIl(var9, var10, var2);
         Vec3d var12 = lIlIIlI1IlllI11.II1Il11l111II11IIl(var9 + 1, var10, var2);
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
            var1,
            var8,
            var7.add(var11),
            var7.add(var11.x, var11.y + 2.0, var11.z),
            l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var5, 0.2F),
            l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var5, 0.0F)
         );
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var6.add(var11), var6.add(var12), var5, 2.0F, true);
      }

      var9 = 0;

      for (byte var14 = 90; var9 <= var14; var9++) {
         Vec3d var15 = lIlIIlI1IlllI11.II1Il11l111II11IIl(var9, var14, var2);
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
            var1,
            var8,
            var7.add(var15),
            var7.add(var15.x, var15.y - 2.0, var15.z),
            l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var5, 0.2F),
            l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var5, 0.0F)
         );
      }

      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var8.end());
      RenderState.I11lI1lII1ll1IIlIIllI11l1l111();
      RenderState.I11ll1111lIl11I(true);
      RenderState.III11lIlI();
      GL11.glDisable(2881);
   }

   private static String translate(String var0) {
      return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var0);
   }

   private boolean l1II1IlIlIlIlI11I1(float var1) {
      return var1 == 0.0F
         ? true
         : GC.world != null
            && GC.world
               .getPlayers()
               .stream()
               .anyMatch(
                  var1x -> var1x != GC.player
                     && !org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1l1I1I1II1Il1l1lI(var1x.getGameProfile().name())
                     && GC.player.distanceTo(var1x) <= var1
               );
   }

   private void II1Il11l111II11IIl(MatrixStack var1, PotionThrower.II1Il11l111II11IIl var2) {
      if (!(var2.lI11ll1I1lIIIIIll1I1I1lllI <= 0.0F)) {
         this.II1Il11l111II11IIl(var1, var2.lI11ll1I1lIIIIIll1I1I1lllI, l1lII1IIl1lllll1II11l11IIl.Sp);
      }
   }

   private float IIl11ll11IIIllI1I11111l1I() {
      return (float)(GC.mouse.getX() * GC.getWindow().getScaledWidth() / GC.getWindow().getWidth());
   }

   @EventTarget
   public void IllI1l1l1(IllIl11l111Il11IlI1Il var1) {
      if (this.mode.lI1IlIl1I11II111l11l(0) && this.IlIllIll1lIlIlI1IlII11 && GC.player != null && GC.currentScreen == null) {
         if (var1.I1IlllII1ll1() == 1 && var1.l11I1I11I1() == 0) {
            int var2 = this.IllI1l1l1(
               this.IIl11ll11IIIllI1I11111l1I(), this.Il1II1lI(), GC.getWindow().getScaledWidth() / 2.0F, GC.getWindow().getScaledHeight() / 2.0F, 62.0F
            );
            if (var2 != -1) {
               this.I1Il11I1111I1I1ll111IIIlIll();
               this.II1Il11l111II11IIl(llIl1lII1IlI1l1lII[var2]);
            }
         }
      }
   }

   private void l1I1IlllIlI(KeyEvent var1) {
      if (this.wheelBind.getKeyCode() != -1 && var1.lI1IlIl1I11II111l11l(this.wheelBind.getKeyCode())) {
         if (var1.I1IlllII1ll1() == 1) {
            if (GC.currentScreen == null) {
               this.IlIllIll1lIlIlI1IlII11 = true;
               this.lllI1IIllI1II1(true);
            }
         } else {
            if (var1.I1IlllII1ll1() == 0) {
               int var2 = this.Il111I1Illl111I;
               this.I1Il11I1111I1I1ll111IIIlIll();
               if (var2 != -1) {
                  this.II1Il11l111II11IIl(llIl1lII1IlI1l1lII[var2]);
               }
            }
         }
      }
   }

   enum II1Il11l111II11IIl {
      I1l1l11lll111IlII11Ill1lI111l("module.potionThrower.radiation", "potion-radiation", 10.0F, 3329330),
      l1I1ll1111l1II("module.potionThrower.drowsiness", "potion-drowsiness", 10.0F, 4737096),
      lIll111lIlllI1Ill1("module.potionThrower.popper", "potion-popper", 10.0F, 16711680),
      l1lIlI11IlIIll1("module.potionThrower.assassin", "potion-assassin", 0.0F, 3355443),
      ll11lI111I1111("module.potionThrower.paladin", "potion-paladin", 0.0F, 65535),
      l1111lllI1lllII1I1lllllll("module.potionThrower.rage", "potion-rage", 0.0F, 10040115),
      ll1I1lll1llII1111lI11II11("module.potionThrower.holyWater", "potion-holy-water", 0.0F, 16777215);

      private final String lIl11l1llIII1lllI;
      private final String l111IIlII1llIl1lIl;
      private final float lI11ll1I1lIIIIIll1I1I1lllI;
      private final int llIIII1I1ll1l;
      private ItemStack II111IIllllllIl11IIll1IlIll;
      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }

      II1Il11l111II11IIl(String var3, String var4, float var5, int var6) {
         this.lIl11l1llIII1lllI = var3;
         this.l111IIlII1llIl1lIl = var4;
         this.lI11ll1I1lIIIIIll1I1I1lllI = var5;
         this.llIIII1I1ll1l = var6;
      }

      private int count() {
         return l1lII1IllIII.II1Il11l111II11IIl(var1 -> l1lII1IllIII.lIIl11l111lIIl1ll(var1, this.l111IIlII1llIl1lIl), var0 -> var0.id != 46);
      }

      private Predicate<Slot> Il1llI11II1l() {
         return var1 -> l1lII1IllIII.lIIl11l111lIIl1ll(var1.getStack(), this.l111IIlII1llIl1lIl);
      }

      private l1lII1IllIII.II1Il11l111II11IIl IIllI11llIl1l1l1l1Il1lIlll1lI() {
         return l1lII1IllIII.II1Il11l111II11IIl(
            var1 -> var1.getItem().equals(Items.SPLASH_POTION) && l1lII1IllIII.lIIl11l111lIIl1ll(var1, this.l111IIlII1llIl1lIl),
            (var0, var1) -> 0,
            var0 -> true
         );
      }

      private ItemStack icon() {
         if (this.II111IIllllllIl11IIll1IlIll == null) {
            ItemStack var1 = new ItemStack(Items.SPLASH_POTION);
            var1.set(
               DataComponentTypes.POTION_CONTENTS, new PotionContentsComponent(Optional.empty(), Optional.of(this.llIIII1I1ll1l), List.of(), Optional.empty())
            );
            this.II111IIllllllIl11IIll1IlIll = var1;
         }

         return this.II111IIllllllIl11IIll1IlIll;
      }

      private String ll11III11I11l1Il1l1IIllI() {
         return PotionThrower.translate(this.lIl11l1llIII1lllI);
      }

      private Slot Ill1llII11111() {
         return l1lII1IllIII.II1Il11l111II11IIl(Items.SPLASH_POTION, this.Il1llI11II1l());
      }
   }

   public static final class l1I1IlllIlI {
      private final PotionThrower.II1Il11l111II11IIl lllII11IIIIl;
      private final KeybindSetting l1I1I1ll1lI1I1llIl1I1l;
      private boolean lIlIl11ll1I;
      private static final int __avt = 0;

      private l1I1IlllIlI(PotionThrower.II1Il11l111II11IIl var1, KeybindSetting var2) {
         this.lllII11IIIIl = var1;
         this.l1I1I1ll1lI1I1llIl1I1l = var2;
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
