package org.zenith;

import java.util.List;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.combat.AimAssist;
import org.zenith.client.modules.impl.combat.Aura;
import org.zenith.client.modules.impl.misc.NameProtect;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class I1111lIlll1lI11IIl extends ll1lIl1II1IIl1l {
   private static final float ll1IlI111l = 7.0F;
   private static final float I1IlI1I1IllI1l = 1.0F;
   private static final float IlIllIIl1ll = 49.0F;
   private static final float IllI1lII1II1IIlIl1lIlIll = 10.0F;
   private static final Color lIllIII1l11IIIlIIllII1lIl = new Color(255, 104, 119);
   private static final Color l1II1I1l1lIIlIll11llIlI11 = new Color(245, 201, 112);
   private static final Color lIllI11l1Il1I1l1IlI = new Color(255, 125, 135);
   private final Animation I1Illl1llI11l1II1lI1I = new Animation(200L, Ill111IlI11l.I1I11lIII111lIll1);
   private final Animation II11I11II11lI1l1I1IlI1II1I11 = new Animation(200L, Ill111IlI11l.I1I11lIII111lIll1);
   private final Animation IIl1ll1IllIl1II1IIIIl1I1I = new Animation(200L, Ill111IlI11l.ClientTickEvent);
   private final Animation l1IllI111IlI = new Animation(150L, Ill111IlI11l.PlayerInputEvent);
   private LivingEntity IllIlllII1II1111Ill1l1I;
   private org.zenith.utility.render.display.base.MojangApi bounds;
   private String IlIIllII11l1III = "";
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void l11II1IIl1IIlIll1IIl(LivingEntity var1) {
      if (var1 != null && var1 == this.IllIlllII1II1111Ill1l1I) {
         this.IIl1ll1IllIl1II1IIIIl1I1I.II1Il11l111II11IIl(1.0F);
      } else {
         this.IIl1ll1IllIl1II1IIIIl1I1I.II1Il11l111II11IIl(0.0F);
         if (this.IIl1ll1IllIl1II1IIIIl1I1I.I1IlII1l1l1lll() == 0.0F) {
            this.IllIlllII1II1111Ill1l1I = var1;
         }
      }
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, PlayerEntity var2, float var3, float var4, float var5) {
      List var6 = l1l11l1I1l1II1llII1I11.lIIll1llIll11I11Il(var2);
      ItemStack[] var7 = new ItemStack[]{
         var2.getMainHandStack(), var2.getOffHandStack(), (ItemStack)var6.get(3), (ItemStack)var6.get(2), (ItemStack)var6.get(1), (ItemStack)var6.get(0)
      };
      Color var8 = II1l11Il1IIlIlIIl.style().getTextTertiary().lI11lIl11Il11111llll();
      float var9 = var3 + (var5 - 49.0F) / 2.0F;
      float var10 = var4 + 1.5F;
      Font var11 = Fonts.ICONS.getFont(4.5F);
      boolean var12 = IIlIIllIIlIIlIIIl.UserSearchApi(var2);

      for (int var13 = 0; var13 < var7.length; var13++) {
         if (var13 == 2) {
            var1.drawRect(var9 + 0.5F, var10 + 2.0F, 0.5F, 3.0F, var8.I1lllIIlIlll(0.22F));
            var9 += 2.0F;
         }

         ItemStack var14 = var7[var13];
         if (var14.isEmpty()) {
            var1.drawText(var11, "M", var9 + (7.0F - var11.width("M")) / 2.0F, var10 + (7.0F - var11.height()) / 2.0F, var8);
         } else {
            var1.pushMatrix();

            try {
               var1.getMatrices().translate(var9, var10);
               var1.getMatrices().scale(0.4375F, 0.4375F);
               var1.drawItem(var14, 0, 0);
               if (var12) {
                  var1.drawItemBar(var14, 0, 0);
               }

               var1.drawCooldownProgress(var14, 0, 0);
            } finally {
               var1.popMatrix();
            }
         }

         var9 += 8.0F;
      }
   }

   @Override
   protected float l1l11I11l11l1Il11I1l() {
      return this.IIl1ll1IllIl1II1IIIIl1I1I.I1IlII1l1l1lll();
   }

   @Override
   public boolean l1I1IlllIlI(IllIl11l111Il11IlI1Il var1) {
      if (__avt == 23070) {
         Vector2f var2 = this.I1lIIl1111lIIIl1II();
         if (this.bounds != null && this.bounds.contains(var2.x(), var2.y()) && GC.player != null) {
            GC.keyboard.setClipboard(GC.player.getGameProfile().name());
            return true;
         } else {
            return super.l1I1IlllIlI(var1);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public I1111lIlll1lI11IIl(String var1, float var2, float var3, float var4, float var5, float var6, float var7, ll1lIl1II1IIl1l.II1Il11l111II11IIl var8) {
      super(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   @Override
   public void l1IIl11lI(CustomDrawContext var1) {
      if (__avt == 23070) {
         Aura var2 = Aura.lIII11IlIIIlIIl1llllI11I;
         Object var3 = this.IlII11IIl1Ill11I1Ill1ll()
            ? GC.player
            : (var2.l1IlI11ll1l11II11() == null ? AimAssist.Ill1II11IIlI1I1I1l.l1IlI11ll1l11II11() : var2.l1IlI11ll1l11II11());
         this.l11II1IIl1IIlIll1IIl((LivingEntity)var3);
         if (this.IIl1ll1IllIl1II1IIIIl1I1I.I1IlII1l1l1lll() != 0.0F && this.IllIlllII1II1111Ill1l1I != null) {
            this.II1Il11l111II11IIl(var1, this.IllIlllII1II1111Ill1l1I, this.IIl1ll1IllIl1II1IIIIl1I1I.I1IlII1l1l1lll());
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, LivingEntity var2, float var3) {
      ZenithStyle var4 = II1l11Il1IIlIlIIl.style();
      boolean var5 = var2 instanceof PlayerEntity;
      float var6 = MathHelper.clamp(IllIlII1l1IIII11lllll1III1.IlllIlllllllIIlI1lI11I11lIll(var2), 0.0F, 999.0F);
      float var7 = Math.max(1.0F, var2.getMaxHealth());
      float var8 = MathHelper.clamp(var6 / var7, 0.0F, 1.0F);
      float var9 = MathHelper.clamp(this.I1Illl1llI11l1II1lI1I.II1Il11l111II11IIl(var8), 0.0F, 1.0F);
      float var10 = Math.max(0.0F, var6 - var7);
      float var11 = MathHelper.clamp(this.II11I11II11lI1l1I1IlI1II1I11.II1Il11l111II11IIl(var10 / var7), 0.0F, 1.0F);
      String var12 = String.valueOf(Math.round(var6));
      Font var13 = II1l11Il1IIlIlIIl.nameFont();
      Font var14 = Fonts.NEW_SEMIBOLD.getFont(7.5F);
      Font var15 = Fonts.NEW_MEDIUM.getFont(5.0F);
      String var16 = NameProtect.NumberSetting(var2.getName().getString());
      float var17 = Math.max(49.0F, Math.min(70.0F, var13.width(var16)));
      float var18 = Math.max(18.0F, var14.width("999") + 4.0F);
      float var19 = 27.0F + var17 + 4.0F + var18 + 4.0F;
      float var20 = 26.0F;
      this.width = var19;
      this.height = var20;
      float var21 = this.x;
      float var22 = this.y;
      float var23 = var21 + 27.0F;
      float var24 = var5 ? var22 + 4.0F : var22 + (var20 - var13.height()) / 2.0F;
      this.bounds = new org.zenith.utility.render.display.base.MojangApi(var23, var24 - 1.0F, var17, var13.height() + 2.0F);
      Vector2f var25 = this.I1lIIl1111lIIIl1II();
      boolean var26 = Interface.hr.lIIl11l111lIIl1ll(this);
      boolean var27 = !var26 && this.IlII11IIl1Ill11I1Ill1ll() && this.bounds.contains(var25.x(), var25.y());
      if (var26 || !var16.equals(this.IlIIllII11l1III)) {
         this.l1IllI111IlI.l1I1IlllIlI(0.0F);
         this.IlIIllII11l1III = var16;
      }

      float var28 = this.l1IllI111IlI.II1Il11l111II11IIl(var27 ? 1.0F : 0.0F);
      String var29 = var13.clip(var16, var17);
      String var30 = var13.clip(lI11lIlllIIlIIl1IlIll1II1.t("hud.target.copy"), var17);
      Color var31 = var4.getPrimaryColor().lI11lIl11Il11111llll();
      Color var32 = var4.getTextEnable().lI11lIl11Il11111llll();
      Color var33 = var4.getTextTertiary().lI11lIl11Il11111llll();
      float var34 = MathHelper.clamp((0.35F - var9) / 0.35F, 0.0F, 1.0F);
      Color var35 = var31.IllI1l1l1(lIllIII1l11IIIlIIllII1lIl, var34);
      var1.pushMatrix();

      try {
         II1l11Il1IIlIlIIl.l1I1IlllIlI(var1, var21 + var19 / 2.0F, var22 + var20 / 2.0F, var3);
         II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, var21, var22, var19, var20);
         float var36 = var21 + 4.0F;
         float var37 = var22 + 4.0F;
         float var38 = 18.0F;
         float var39 = 13.0F;
         float var40 = (var38 - var39) / 2.0F;
         float var41 = MathHelper.clamp(var2.hurtTime / 10.0F, 0.0F, 1.0F);
         Color var42 = var35.IllI1l1l1(lIllIII1l11IIIlIIllII1lIl, var41 * 0.6F);
         var1.drawRoundedRect(
            var36 + 1.5F,
            var37 + 1.5F,
            var38 - 3.0F,
            var38 - 3.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(7.5F),
            var31.I1lllIIlIlll(0.08F)
         );
         var1.drawArcBorder(var36, var37, var38, var38, 1.1F, 360.0F, 0.5F, var33.I1lllIIlIlll(0.2F));
         if (var9 > 0.002F) {
            var1.drawArcBorder(var36, var37, var38, var38, 1.1F, 360.0F * var9, 0.5F, var42);
         }

         if (var11 > 0.002F) {
            var1.drawArcBorder(var36 - 1.5F, var37 - 1.5F, var38 + 3.0F, var38 + 3.0F, 0.8F, 360.0F * var11, 0.5F, l1II1I1l1lIIlIll11llIlI11);
         }

         org.zenith.utility.render.display.base.II1Il11l111II11IIl var43 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0F);
         if (var2 instanceof AbstractClientPlayerEntity var44) {
            var1.drawPlayerHeadWithRoundedShader(
               var44.getSkin().body().texturePath(),
               var36 + var40,
               var37 + var40,
               var39,
               var43,
               Color.Sa.IllI1l1l1(lIllI11l1Il1I1l1IlI, var41 * 0.65F)
            );
         } else {
            var1.drawRoundedRect(var36 + var40, var37 + var40, var39, var39, var43, var31.I1lllIIlIlll(0.25F));
            var1.drawText(var13, "?", var36 + (var38 - var13.width("?")) / 2.0F, var37 + (var38 - var13.height()) / 2.0F, var32);
         }

         float var50 = var5 ? var23 : var23 + (var17 - var13.width(var29)) / 2.0F;
         if (var28 < 0.999F) {
            var1.drawText(var13, var29, var50, var24 - var28 * 2.0F, var32.I1lllIIlIlll(1.0F - var28));
         }

         if (var28 > 0.001F) {
            float var45 = var5 ? var23 : var23 + (var17 - var13.width(var30)) / 2.0F;
            var1.drawText(var13, var30, var45, var24 + (1.0F - var28) * 2.0F, var31.I1lllIIlIlll(var28));
         }

         float var51 = var21 + var19 - 4.0F - var18;
         var1.drawRect(var51 - 2.0F, var22 + 6.0F, 0.5F, var20 - 12.0F, var33.I1lllIIlIlll(0.2F));
         var1.drawText(var14, var12, var51 + (var18 - var14.width(var12)) / 2.0F, var22 + 5.0F, var35.IllI1l1l1(var32, 0.3F));
         String var46 = var10 > 0.0F ? "+" + Math.round(var10) : "HP";
         var1.drawText(var15, var46, var51 + (var18 - var15.width(var46)) / 2.0F, var22 + 16.0F, var10 > 0.0F ? l1II1I1l1lIIlIll11llIlI11 : var33);
         if (var5) {
            this.II1Il11l111II11IIl(var1, (PlayerEntity)var2, var23, var22 + 12.0F, var17);
         }
      } finally {
         var1.popMatrix();
      }
   }
}
