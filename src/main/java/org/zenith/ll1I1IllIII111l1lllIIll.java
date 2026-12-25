package org.zenith;

import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.util.Language;
import net.minecraft.util.math.MathHelper;
import org.zenith.utility.render.display.base.CustomDrawContext;

final class ll1I1IllIII111l1lllIIll implements l1IIl1III.II1Il11l111II11IIl {
   private final Animation IIIIII1IlI1IlllI1111 = new Animation(150L, 0.01F, Ill111IlI11l.ClientTickEvent);
   private final Animation II1I1llII1IIIIlllI1I11 = new Animation(200L, 1.0F, Ill111IlI11l.I1I11lIII111lIll1);
   private final Set<String> lI1Il1l111111ll1l1I1lllI1Il;
   private final Supplier<LivingEntity> ll1ll1111IlI1I1111I11Ill1l1II;
   private StatusEffectInstance lll1I1IllllIIll;
   private int IIlI1lIl1111;
   private final String lI1l1l1IIIlll1IlIl1llIIIl;
   private Object l1lllI1l1lIllIII11IIl1l;
   private String IllIllIIII1ll1l1l1ll;
   private int l11I11IlI1lI1Il1l1Ill;
   private String lllIlIl1IlIllI1lII1;
   private static final int __avt = 23070;

   private String l1111IlIlIII1ll1I() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      Language var1 = Language.getInstance();
      if (this.IllIllIIII1ll1l1l1ll == null || var1 != this.l1lllI1l1lIllIII11IIl1l) {
         this.l1lllI1l1lIllIII11IIl1l = var1;
         this.IllIllIIII1ll1l1l1ll = I18n.translate(((StatusEffect)this.lll1I1IllllIIll.getEffectType().value()).getTranslationKey(), new Object[0])
            + " "
            + (this.lll1I1IllllIIll.getAmplifier() + 1);
      }

      return this.IllIllIIII1ll1l1l1ll;
   }

   @Override
   public float width() {
      return II1l11Il1IIlIlIIl.StoreManager(this.l1111IlIlIII1ll1I(), this.lI1IlI1lllIllllIlII11());
   }

   @Override
   public void IllI1l1l1(CustomDrawContext var1, float var2, float var3, float var4) {
      LivingEntity var5 = this.ll1ll1111IlI1I1111I11Ill1l1II.get();
      if (var5 != null) {
         StatusEffectInstance var6 = var5.getStatusEffect(this.lll1I1IllllIIll.getEffectType());
         if (var6 != null && var6.getAmplifier() == this.lll1I1IllllIIll.getAmplifier()) {
            this.lll1I1IllllIIll = var6;
         }
      }

      boolean var14 = this.lI1Il1l111111ll1l1I1lllI1Il.contains(this.lI1l1l1IIIlll1IlIl1llIIIl);
      this.IIIIII1IlI1IlllI1111.II1Il11l111II11IIl(var14 ? 1.0F : 0.0F);
      String var7 = this.l1111IlIlIII1ll1I();
      String var8 = this.lI1IlI1lllIllllIlII11();
      int var9 = Math.max(0, this.lll1I1IllllIIll.getDuration());
      if (var14) {
         this.IIlI1lIl1111 = Math.max(this.IIlI1lIl1111, Math.max(1, var9));
      }

      float var10 = this.IIlI1lIl1111 <= 0 ? 0.0F : MathHelper.clamp((float)var9 / this.IIlI1lIl1111, 0.0F, 1.0F);
      float var11 = MathHelper.clamp(this.II1I1llII1IIIIlllI1I11.II1Il11l111II11IIl(var10), 0.0F, 1.0F);
      var1.pushMatrix();
      l1IIl1III.l1I1IlllIlI(var1, var2, var3, var4, this.IIIIII1IlI1IlllI1111.I1IlII1l1l1lll());
      float var12 = II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, var2, var3);
      float var13 = 8.0F;
      var1.pushMatrix();
      var1.getMatrices()
         .translate(II1l11Il1IIlIlIIl.lI1lIIlIIll1(var2) + (10.0F - var13) / 2.0F, II1l11Il1IIlIlIIl.Il11lIIlI111Il(var3) + (10.0F - var13) / 2.0F);
      var1.drawGuiTexture(RenderPipelines.GUI_TEXTURED, InGameHud.getEffectTexture(this.lll1I1IllllIIll.getEffectType()), 0, 0, (int)var13, (int)var13);
      var1.popMatrix();
      II1l11Il1IIlIlIIl.l1I1IlllIlI(var1, var12, var3, var7);
      II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, var2, var3, var4, var8, var11);
      var1.popMatrix();
   }

   private String lI1IlI1lllIllllIlII11() {
      int var1 = this.lll1I1IllllIIll.getDuration() / 20;
      if (this.lllIlIl1IlIllI1lII1 == null || var1 != this.l11I11IlI1lI1Il1l1Ill) {
         this.l11I11IlI1lI1Il1l1Ill = var1;
         this.lllIlIl1IlIllI1lII1 = String.format("%02d:%02d", var1 / 60, var1 % 60);
      }

      return this.lllIlIl1IlIllI1lII1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   ll1I1IllIII111l1lllIIll(StatusEffectInstance var1, Set<String> var2, Supplier<LivingEntity> var3) {
      this.lll1I1IllllIIll = var1;
      this.lI1Il1l111111ll1l1I1lllI1Il = var2;
      this.ll1ll1111IlI1I1111I11Ill1l1II = var3;
      this.IIlI1lIl1111 = Math.max(1, var1.getDuration());
      this.lI1l1l1IIIlll1IlIl1llIIIl = II1Il11l111II11IIl(var1);
   }

   boolean I11llI1Ill() {
      return this.IIIIII1IlI1IlllI1111.I1IlII1l1l1lll() == 0.0F;
   }

   static String II1Il11l111II11IIl(StatusEffectInstance var0) {
      if (__avt == 23070) {
         return ((StatusEffect)var0.getEffectType().value()).getTranslationKey() + var0.getAmplifier();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public float l11lI1111I1IIIll11llIII1() {
      return this.IIIIII1IlI1IlllI1111.I1IlII1l1l1lll();
   }
}
