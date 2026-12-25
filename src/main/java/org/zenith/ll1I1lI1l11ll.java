package org.zenith;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.hud.InGameHud.HeartType;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.HungerManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.profiler.Profilers;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.combat.PvpHelper;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class ll1I1lI1l11ll extends ll1lIl1II1IIl1l {
   private static final float IlIl1IlIIlII1II = 22.0F;
   private static final int ll1llII11II1 = 9;
   private final List<ll1I1lI1l11ll.II1Il11l111II11IIl> lII11111lIl1lll1l11I = new ArrayList<>();
   private final Animation l1IlIIllIlIII1I1llI11 = new Animation(200L, Ill111IlI11l.I1I11lIII111lIll1);
   private MutableText IIIlII1I111II1l11IIll1lll1I;
   private boolean l1IlIl1IllIIll;
   private static final int __avt = 23070;

   private static void II1Il11l111II11IIl(DrawContext var0, PlayerEntity var1, int var2, int var3, int var4, int var5) {
      int var6 = var1.getArmor();
      if (var6 > 0) {
         int var7 = var2 - (var3 - 1) * var4 - 10;

         for (int var8 = 0; var8 < 10; var8++) {
            int var9 = var5 + var8 * 8;
            if (var8 * 2 + 1 < var6) {
               var0.drawGuiTexture(RenderPipelines.GUI_TEXTURED, InGameHud.ARMOR_FULL_TEXTURE, var9, var7, 9, 9);
            }

            if (var8 * 2 + 1 == var6) {
               var0.drawGuiTexture(RenderPipelines.GUI_TEXTURED, InGameHud.ARMOR_HALF_TEXTURE, var9, var7, 9, 9);
            }

            if (var8 * 2 + 1 > var6) {
               var0.drawGuiTexture(RenderPipelines.GUI_TEXTURED, InGameHud.ARMOR_EMPTY_TEXTURE, var9, var7, 9, 9);
            }
         }
      }
   }

   private void II1Il11l111II11IIl(DrawContext var1, PlayerEntity var2, int var3, int var4, int var5) {
      int var6 = var2.getMaxAir();
      int var7 = Math.clamp(var2.getAir(), 0, var6);
      boolean var8 = var2.isSubmergedIn(FluidTags.WATER);
      if (var8 || var7 < var6) {
         var4 = this.SkullItemFilter(var3, var4);
         int var9 = l1lll11l1l(var7, var6, -2);
         int var10 = l1lll11l1l(var7, var6, 0);
         int var11 = 10 - l1lll11l1l(var7, var6, IllI1l1l1(var7, var8));
         boolean var12 = var9 != var10;
         if (!var8) {
            GC.inGameHud.lastBurstBubble = 0;
         }

         for (int var13 = 1; var13 <= 10; var13++) {
            int var14 = var5 - (var13 - 1) * 8 - 9;
            if (var13 <= var9) {
               var1.drawGuiTexture(RenderPipelines.GUI_TEXTURED, InGameHud.AIR_TEXTURE, var14, var4, 9, 9);
            } else if (var12 && var13 == var10 && var8) {
               var1.drawGuiTexture(RenderPipelines.GUI_TEXTURED, InGameHud.AIR_BURSTING_TEXTURE, var14, var4, 9, 9);
               GC.inGameHud.playBurstSound(var13, var2, var11);
            } else if (var13 > 10 - var11) {
               int var15 = var11 == 10 && GC.inGameHud.ticks % 2 == 0 ? GC.inGameHud.random.nextInt(2) : 0;
               var1.drawGuiTexture(RenderPipelines.GUI_TEXTURED, InGameHud.AIR_EMPTY_TEXTURE, var14, var4 + var15, 9, 9);
            }
         }
      }
   }

   public ll1I1lI1l11ll(String var1, float var2, float var3, float var4, float var5, float var6, float var7, ll1lIl1II1IIl1l.II1Il11l111II11IIl var8) {
      super(var1, var2, var3, var4, var5, var6, var7, var8);
      this.width = 198.0F;
      this.height = 22.0F;

      for (int var9 = 0; var9 < 9; var9++) {
         this.lII11111lIl1lll1l11I.add(new ll1I1lI1l11ll.II1Il11l111II11IIl(var9));
      }
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, MutableText var2, float var3) {
      Font var4 = II1l11Il1IIlIlIIl.nameFont();
      float var5 = (this.width - var4.width(var2)) / 2.0F;
      int var6 = (int)var3;
      if (!GC.interactionManager.hasStatusBars() || GC.interactionManager.getCurrentGameMode().isCreative()) {
         var6 += 14;
      }

      var1.getMatrices().pushMatrix();
      var1.getMatrices().translate(this.x + var5, var6);
      var1.drawText(var4, var2, 0.0F, 0.0F, ColorHelper.withAlpha((int)(255.0F * this.l1IlIIllIlIII1I1llI11.I1IlII1l1l1lll()), -1));
      var1.getMatrices().popMatrix();
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, float var2) {
      if (GC.inGameHud.heldItemTooltipFade > 0 && !GC.inGameHud.currentStack.isEmpty()) {
         this.l1IlIIllIlIII1I1llI11.II1Il11l111II11IIl(1.0F);
         this.IIIlII1I111II1l11IIll1lll1I = Text.empty()
            .append(GC.inGameHud.currentStack.getName())
            .formatted(GC.inGameHud.currentStack.getRarity().getFormatting());
         if (GC.inGameHud.currentStack.contains(DataComponentTypes.CUSTOM_NAME)) {
            this.IIIlII1I111II1l11IIll1lll1I.formatted(Formatting.ITALIC);
         }
      } else {
         this.l1IlIIllIlIII1I1llI11.II1Il11l111II11IIl(0.0F);
      }

      if (this.IIIlII1I111II1l11IIll1lll1I != null && this.l1IlIIllIlIII1I1llI11.I1IlII1l1l1lll() > 0.0F) {
         this.II1Il11l111II11IIl(var1, this.IIIlII1I111II1l11IIll1lll1I, var2);
      }
   }

   @Override
   protected void lIIll1llIll11I11Il(float var1, float var2) {
      if (!(var1 <= 0.0F) && !(var2 <= 0.0F)) {
         float var3 = this.I1IIIlll11l1llIl1ll(var1);
         float var4 = this.EmoteManager(var2);
         if (!(var3 <= 0.0F) && !(var4 <= 0.0F)) {
            this.I1lIlIlIl11llIIIIllI111111lll = (this.lIl11lIIIlI1lI1llll() - this.lI1ll11IlIl1II1lIlll1I(var2)) / var4;
         }
      }
   }

   private void l1I1IlllIlI(DrawContext var1) {
      ClientPlayerEntity var2 = GC.player;
      if (var2 != null) {
         int var3 = MathHelper.ceil(var2.getHealth());
         boolean var4 = GC.inGameHud.heartJumpEndTick > GC.inGameHud.ticks && (GC.inGameHud.heartJumpEndTick - GC.inGameHud.ticks) / 3L % 2L == 1L;
         long var5 = Util.getMeasuringTimeMs();
         if (var3 < GC.inGameHud.lastHealthValue && var2.timeUntilRegen > 0) {
            GC.inGameHud.lastHealthCheckTime = var5;
            GC.inGameHud.heartJumpEndTick = GC.inGameHud.ticks + 20;
         } else if (var3 > GC.inGameHud.lastHealthValue && var2.timeUntilRegen > 0) {
            GC.inGameHud.lastHealthCheckTime = var5;
            GC.inGameHud.heartJumpEndTick = GC.inGameHud.ticks + 10;
         }

         if (var5 - GC.inGameHud.lastHealthCheckTime > 1000L) {
            GC.inGameHud.renderHealthValue = var3;
            GC.inGameHud.lastHealthCheckTime = var5;
         }

         GC.inGameHud.lastHealthValue = var3;
         int var7 = GC.inGameHud.renderHealthValue;
         GC.inGameHud.random.setSeed(GC.inGameHud.ticks * 312871);
         int var8 = var1.getScaledWindowWidth() / 2 - 91;
         int var9 = var1.getScaledWindowWidth() / 2 + 90 + 36;
         int var10 = var1.getScaledWindowHeight() - 39;
         float var11 = Math.max((float)var2.getAttributeValue(EntityAttributes.MAX_HEALTH), Math.max(var7, var3));
         int var12 = MathHelper.ceil(var2.getAbsorptionAmount());
         int var13 = MathHelper.ceil((var11 + var12) / 2.0F / 10.0F);
         int var14 = Math.max(10 - (var13 - 2), 3);
         int var15 = var10 - 10;
         int var16 = -1;
         if (var2.hasStatusEffect(StatusEffects.REGENERATION)) {
            var16 = GC.inGameHud.ticks % MathHelper.ceil(var11 + 5.0F);
         }

         Profilers.get().push("armor");
         II1Il11l111II11IIl(var1, var2, var10, var13, var14, var8);
         Profilers.get().swap("health");
         this.II1Il11l111II11IIl(var1, var2, var8, var10, var14, var16, var11, var3, var7, var12, var4);
         LivingEntity var17 = GC.inGameHud.getRiddenEntity();
         int var18 = GC.inGameHud.getHeartCount(var17);
         if (var18 == 0) {
            Profilers.get().swap("food");
            this.l1I1IlllIlI(var1, var2, var10, var9);
            var15 -= 10;
         }

         Profilers.get().swap("air");
         this.II1Il11l111II11IIl(var1, var2, var18, var15, var9);
         Profilers.get().pop();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void II1Il11l111II11IIl(DrawContext var1, HeartType var2, int var3, int var4, boolean var5, boolean var6, boolean var7) {
      var1.drawGuiTexture(RenderPipelines.GUI_TEXTURED, var2.getTexture(var5, var7, var6), var3, var4, 9, 9);
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, float var2, float var3, ZenithStyle var4, float var5) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      this.II1Il11l111II11IIl(var1, var3 - 35.0F);
      this.II1Il11l111II11IIl(var1, GC.getRenderTickCounter(), var3 - 35.0F - 9.0F);
      Font var6 = Fonts.NEW_MEDIUM.getFont(6.0F);
      String var7 = String.valueOf(GC.player.experienceLevel);
      var1.drawText(var6, var7, var2 + this.width / 2.0F - var6.width(var7) / 2.0F, var3 - 15.0F + var6.height() / 2.0F, Color.Sc);
      II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, this.x, this.y, this.width, this.height);
      ItemStack var8 = GC.player.getOffHandStack();
      if (!var8.isEmpty()) {
         float var9 = var2 - this.height - 12.0F;
         II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, var9, var3, this.height, this.height);
         II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, var8, var9, var3);
         if (var8.getCount() > 1) {
            String var10 = "x" + var8.getCount();
            float var11 = var9 + 22.0F - var6.width(var10) - var5;
            float var12 = var3 + 22.0F - var6.height() - 3.0F;
            var1.drawText(var6, var10, var11, var12, var4.getTextTertiary().lI11lIl11Il11111llll());
         }
      }

      float var13 = var2;

      for (ll1I1lI1l11ll.II1Il11l111II11IIl var15 : this.lII11111lIl1lll1l11I) {
         var15.II1Il11l111II11IIl(var1, var13, var3, var4);
         var13 += this.height;
      }
   }

   private void II1Il11l111II11IIl(
      DrawContext var1, PlayerEntity var2, int var3, int var4, int var5, int var6, float var7, int var8, int var9, int var10, boolean var11
   ) {
      HeartType var12 = HeartType.fromPlayerState(var2);
      boolean var13 = var2.getEntityWorld().getLevelProperties_R1().isHardcore();
      int var14 = MathHelper.ceil(var7 / 2.0);
      int var15 = MathHelper.ceil(var10 / 2.0);
      int var16 = var14 * 2;

      for (int var17 = var14 + var15 - 1; var17 >= 0; var17--) {
         int var18 = var17 / 10;
         int var19 = var17 % 10;
         int var20 = var3 + var19 * 8;
         int var21 = var4 - var18 * var5;
         if (var8 + var10 <= 4) {
            var21 += GC.inGameHud.random.nextInt(2);
         }

         if (var17 < var14 && var17 == var6) {
            var21 -= 2;
         }

         this.II1Il11l111II11IIl(var1, HeartType.CONTAINER, var20, var21, var13, var11, false);
         int var22 = var17 * 2;
         boolean var23 = var17 >= var14;
         if (var23) {
            int var24 = var22 - var16;
            if (var24 < var10) {
               boolean var25 = var24 + 1 == var10;
               this.II1Il11l111II11IIl(var1, var12 == HeartType.WITHERED ? var12 : HeartType.ABSORBING, var20, var21, var13, false, var25);
            }
         }

         if (var11 && var22 < var9) {
            boolean var26 = var22 + 1 == var9;
            this.II1Il11l111II11IIl(var1, var12, var20, var21, var13, true, var26);
         }

         if (var22 < var8) {
            boolean var27 = var22 + 1 == var8;
            this.II1Il11l111II11IIl(var1, var12, var20, var21, var13, false, var27);
         }
      }
   }

   private void l1I1IlllIlI(DrawContext var1, PlayerEntity var2, int var3, int var4) {
      HungerManager var5 = var2.getHungerManager();
      int var6 = var5.getFoodLevel();

      for (int var7 = 0; var7 < 10; var7++) {
         int var8 = var3;
         Identifier var9;
         Identifier var10;
         Identifier var11;
         if (var2.hasStatusEffect(StatusEffects.HUNGER)) {
            var9 = InGameHud.FOOD_EMPTY_HUNGER_TEXTURE;
            var10 = InGameHud.FOOD_HALF_HUNGER_TEXTURE;
            var11 = InGameHud.FOOD_FULL_HUNGER_TEXTURE;
         } else {
            var9 = InGameHud.FOOD_EMPTY_TEXTURE;
            var10 = InGameHud.FOOD_HALF_TEXTURE;
            var11 = InGameHud.FOOD_FULL_TEXTURE;
         }

         if (var2.getHungerManager().getSaturationLevel() <= 0.0F && GC.inGameHud.ticks % (var6 * 3 + 1) == 0) {
            var8 = var3 + (GC.inGameHud.random.nextInt(3) - 1);
         }

         int var12 = var4 - var7 * 8 - 9;
         var1.drawGuiTexture(RenderPipelines.GUI_TEXTURED, var9, var12, var8, 9, 9);
         if (var7 * 2 + 1 < var6) {
            var1.drawGuiTexture(RenderPipelines.GUI_TEXTURED, var11, var12, var8, 9, 9);
         }

         if (var7 * 2 + 1 == var6) {
            var1.drawGuiTexture(RenderPipelines.GUI_TEXTURED, var10, var12, var8, 9, 9);
         }
      }

      Ill11lI1lIlllIl.II1Il11l111II11IIl(var1, var2, var3, var4);
   }

   @Override
   public void NetRegionManager(float var1, float var2) {
      if (!(var2 <= 0.0F) && !(var1 <= 0.0F)) {
         if (!this.I1l11I11IIIIl1I11l1llIIllII()) {
            float var3 = this.Il1111l1llI11l > 0.0F ? this.Il1111l1llI11l : var1;
            float var4 = this.IlIlI1II11lllIl1Il > 0.0F ? this.IlIlI1II11lllIl1Il : var2;
            this.lIIll1llIll11I11Il(var3, var4);
         }

         float var6 = (this.llI1I1l1III1III1l1() - this.width) / 2.0F;
         float var7 = this.llll1Il11Il1II11Ill1I1l1II();
         if (this.l1IlIl1IllIIll && this.Il1111l1llI11l > 0.0F && this.Il1111l1llI11l != var1) {
            float var5 = this.llll1Il11Il1II11Ill1I1l1II() + this.llI1I1l1III1III1l1() / 2.0F - this.Il1111l1llI11l / 2.0F;
            var7 = var1 / 2.0F + var5 - this.llI1I1l1III1III1l1() / 2.0F;
         }

         this.l1IlIl1IllIIll = true;
         this.Il1111l1llI11l = var1;
         this.IlIlI1II11lllIl1Il = var2;
         float var8 = this.lI1ll11IlIl1II1lIlll1I(var2) + this.I1lIlIlIl11llIIIIllI111111lll * this.EmoteManager(var2);
         this.x = this.IlllIlllllllIIlI1lI11I11lIll(var7, var1) + var6;
         this.y = this.JsonFileUtils(var8, var2) + this.l1IIllIIII1I1lll1lIl1IIIl();
      }
   }

   public final void II1Il11l111II11IIl(CustomDrawContext var1, RenderTickCounter var2, float var3) {
      if (GC.inGameHud.overlayMessage != null && GC.inGameHud.overlayRemaining > 0) {
         float var4 = GC.inGameHud.overlayRemaining - var2.getTickProgress(false);
         int var5 = Math.min(255, (int)(var4 * 255.0F / 20.0F));
         if (var5 > 8) {
            Font var6 = Fonts.NEW_MEDIUM.getFont(8.0F);
            int var7 = GC.inGameHud.overlayTinted ? MathHelper.hsvToArgb(var4 / 50.0F, 0.7F, 0.6F, var5) : ColorHelper.withAlpha(var5, -1);
            float var8 = var6.width(GC.inGameHud.overlayMessage);
            var1.getMatrices().pushMatrix();
            var1.getMatrices().translate(this.x + this.width / 2.0F, var3);
            var1.getMatrices().translate(-var8 / 2.0F, -var6.height() / 2.0F);
            var1.drawText(var6, GC.inGameHud.overlayMessage, 0.0F, 0.0F, var7);
            var1.getMatrices().popMatrix();
         }
      }
   }

   private static int l1lll11l1l(int var0, int var1, int var2) {
      return MathHelper.ceil((float)((var0 + var2) * 10) / var1);
   }

   @Override
   public void l1IIl11lI(CustomDrawContext var1) {
      if (__avt == 23070) {
         this.height = 22.0F;
         this.width = 198.0F;
         float var2 = this.getX();
         float var3 = this.getY();
         ZenithStyle var4 = II1l11Il1IIlIlIIl.style();
         if (GC.interactionManager.getCurrentGameMode().isCreative()) {
            this.II1Il11l111II11IIl(var1, var2, var3, var4, 1.0F);
         } else {
            if (GC.interactionManager.hasStatusBars()) {
               int var5 = var1.getScaledWindowWidth() / 2 - 91;
               int var6 = var1.getScaledWindowHeight() - 39;
               float var7 = 0.9F;
               var1.getMatrices().pushMatrix();
               var1.getMatrices().translate(var2, var3 - 12.0F);
               var1.getMatrices().scale(var7, var7);
               var1.getMatrices().translate(-var5, -var6);
               this.l1I1IlllIlI(var1);
               var1.getMatrices().popMatrix();
               this.II1Il11l111II11IIl(var1, var2, var3, var4, 3.0F);
            } else {
               this.width = 0.0F;
               this.height = 0.0F;
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private int SkullItemFilter(int var1, int var2) {
      int var3 = GC.inGameHud.getHeartRows(var1) - 1;
      return var2 - var3 * 10;
   }

   private static int IllI1l1l1(int var0, boolean var1) {
      return var0 != 0 && var1 ? 1 : 0;
   }

   @Override
   public void load(JsonObject var1) {
      this.l1IlIl1IllIIll = var1.has("windowWidth");
      super.load(var1);
   }

   public static final class II1Il11l111II11IIl {
      private final Animation llIllIIlIlll1l1Il1lIIl1111ll = new Animation(260L, 1.0F, Ill111IlI11l.I1I11lIII111lIll1);
      private final Animation I1III1IIIIIlI111ll1lIllll1III = new Animation(150L, 0.0F, Ill111IlI11l.ClientTickEvent);
      private final int IIl1l1lIlI11I;
      private boolean I11lIIlIlI1lI1lI11ll11III11I1;
      private static final int __avt = 23070;

      private II1Il11l111II11IIl(int var1) {
         this.IIl1l1lIlI11I = var1;
      }

      void II1Il11l111II11IIl(CustomDrawContext var1, float var2, float var3, ZenithStyle var4) {
         if (__avt == 23070) {
            float var5 = Interface.IlIll1l111II1I();
            org.zenith.utility.render.display.base.II1Il11l111II11IIl var6 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var5);
            Font var7 = Fonts.NEW_MEDIUM.getFont(5.4F);
            boolean var8 = this.IIl1l1lIlI11I == Globals.GC.player.getInventory().getSelectedSlot();
            if (var8 && !this.I11lIIlIlI1lI1lI11ll11III11I1) {
               this.llIllIIlIlll1l1Il1lIIl1111ll.l1I1IlllIlI(0.0F);
            }

            if (!var8) {
               this.llIllIIlIlll1l1Il1lIIl1111ll.l1I1IlllIlI(1.0F);
            }

            this.I11lIIlIlI1lI1lI11ll11III11I1 = var8;
            float var9 = var8 ? this.llIllIIlIlll1l1Il1lIIl1111ll.II1Il11l111II11IIl(1.0F) : 1.0F;
            Color var10 = var4.getHeaderHudBackground().l1111IlIlIII1ll1I(var8 ? 1.0F : 0.0F);
            Color var11 = var8 ? var4.getTextEnable().lI11lIl11Il11111llll() : var4.getTextSecondary().lI11lIl11Il11111llll();
            ItemStack var12 = (ItemStack)Globals.GC.player.getInventory().getMainStacks().get(this.IIl1l1lIlI11I);
            this.I1III1IIIIIlI111ll1lIllll1III.II1Il11l111II11IIl(var12.isEmpty());
            var1.drawRoundedRect(var2, var3, 22.0F, 22.0F, var6, var10);
            if (var8) {
               var1.drawRoundedRect(var2, var3, 22.0F, 22.0F, var6, var4.getPrimaryColor().lI11lIl11Il11111llll().IlI11I1llI1IIlIIIIlII1l1(100));
            }

            if (PvpHelper.I1IIl1I1111IlIllIlII1l1II111I1.l11Il1I1IIl1lll111l1111lllIIl(this.IIl1l1lIlI11I)) {
               var1.drawRoundedRect(var2, var3, 22.0F, 22.0F, var6, var4.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(0.45F));
            }

            if (var8 && var9 < 1.0F) {
               Color var13 = var4.getPrimaryColor().lI11lIl11Il11111llll().IllI1l1l1(Color.Sa, 0.55F);
               float var14 = 1.0F - (1.0F - var9) * (1.0F - var9) * (1.0F - var9);
               float var15 = 4.0F * (1.0F - var14);
               float var16 = 22.0F - var15 * 2.0F;
               var1.drawRoundedBorder(
                  var2 + var15,
                  var3 + var15,
                  var16,
                  var16,
                  1.2F,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(Math.max(0.0F, var5 - var15)),
                  var13.CosmeticsCatalog(0.8F * (1.0F - var9))
               );
            }

            II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, var12, var2, var3);
            String var17 = String.valueOf(this.IIl1l1lIlI11I + 1);
            var1.drawText(
               var7,
               var17,
               var2 + (22.0F - var7.width(var17)) / 2.0F,
               var3 + (22.0F - var7.height()) / 2.0F,
               var4.getTextTertiary().l1111IlIlIII1ll1I(this.I1III1IIIIIlI111ll1lIllll1III.I1IlII1l1l1lll())
            );
            if (var12.getCount() > 1) {
               String var18 = "x" + var12.getCount();
               float var19 = var2 + 22.0F - var7.width(var18) - 3.0F;
               float var20 = var3 + 22.0F - var7.height() - 3.0F;
               var1.drawText(var7, var18, var19, var20, var11);
            }
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
