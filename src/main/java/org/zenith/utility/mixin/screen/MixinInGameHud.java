package org.zenith.utility.mixin.screen;

import com.darkmagician6.eventapi.EventManager;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.hud.bar.Bar;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Text;
import net.minecraft.util.Language;
import net.minecraft.world.GameMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.I1IlII1l1II1lI;
import org.zenith.I1lII1l11IIIlI;
import org.zenith.I1lIIIll1lIIl1IllllIlIll11;
import org.zenith.IIl1111llIIIl1lII1lIlI;
import org.zenith.Ill11lI1lIlllIl;
import org.zenith.Render2DEvent;
import org.zenith.Globals;
import org.zenith.client.modules.impl.misc.NameProtect;
import org.zenith.client.modules.impl.render.Crosshair;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.client.modules.impl.render.NoRender;
import org.zenith.utility.render.display.base.CustomDrawContext;

@Mixin(InGameHud.class)
public abstract class MixinInGameHud {
   @Unique
   private final Map<Text, Text> zenith$protectedRows = new HashMap<>();
   @Unique
   private String zenith$protectedRowsSelf;
   @Unique
   private String zenith$protectedRowsName;
   @Unique
   private Text zenith$protectedRowsPrefix;
   @Unique
   private Language zenith$protectedRowsLanguage;

   @Inject(
      method = "renderStatusEffectOverlay(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)zoomSetting",
      at = @At("HEAD"),
      cancellable = true
   )
   public void onRenderStatusEffectOverlay(DrawContext var1, RenderTickCounter var2, CallbackInfo var3) {
      if (Interface.hr.isEnabled() && Interface.hr.IlIIl1llll1ll11llIIl1lIl1I()) {
         var3.cancel();
      }
   }

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)zoomSetting", at = @At("TAIL"))
   public void onRender(DrawContext var1, RenderTickCounter var2, CallbackInfo var3) {
      CustomDrawContext var4 = new CustomDrawContext(var1);
      var1.getMatrices().pushMatrix();

      try {
         EventManager.call(new Render2DEvent(var4, var2.getTickProgress(false)));
      } catch (Exception var6) {
         var6.printStackTrace();
      }

      var1.getMatrices().popMatrix();
   }

   @ModifyExpressionValue(
      method = "renderMiscOverlays(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/network/ClientPlayerEntity;getEffectFadeFactor(Lnet/minecraft/registry/entry/RegistryEntry;F)F"
      )
   )
   private float zenith$nauseaOverlay(float var1) {
      return var1 > 0.0F ? (float)IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl(IIl1111llIIIl1lII1lIlI.II1I11lIl1l, var1) : var1;
   }

   @Inject(
      method = "renderCrosshair(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)zoomSetting",
      at = @At("HEAD"),
      cancellable = true
   )
   private void removeVanillaCrosshair(DrawContext var1, RenderTickCounter var2, CallbackInfo var3) {
      if (I1IlII1l1II1lI.IlllIlIIlI111Il1IIlIl()) {
         var3.cancel();
      } else {
         try {
            Crosshair var4 = Crosshair.cO;
            if (var4.isEnabled()) {
               var1.getMatrices().translate(0.0F, 0.0F);
               var3.cancel();
            }
         } catch (Exception var5) {
            var5.printStackTrace();
         }
      }
   }

   @Inject(
      method = "renderMainHud(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)zoomSetting",
      at = @At("HEAD"),
      cancellable = true
   )
   private void renderMainHud(DrawContext var1, RenderTickCounter var2, CallbackInfo var3) {
      if (Globals.GC.interactionManager.getCurrentGameMode() != GameMode.SPECTATOR) {
         Interface var4 = Interface.hr;
         if (var4.isEnabled() && var4.llI1l111l11IIII1llI11llII()) {
            var3.cancel();
         }
      }
   }

   @Redirect(
      method = "renderMainHud(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/hud/bar/Bar;drawExperienceLevel(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/font/TextRenderer;I)zoomSetting"
      )
   )
   private void zenith$skipExperienceLevel(DrawContext var1, TextRenderer var2, int var3) {
      Interface var4 = Interface.hr;
      if (Globals.GC.interactionManager.getCurrentGameMode() == GameMode.SPECTATOR
         || !var4.isEnabled()
         || !var4.llI1l111l11IIII1llI11llII()) {
         Bar.drawExperienceLevel(var1, var2, var3);
      }
   }

   @Inject(
      method = "renderPlayerList(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)zoomSetting",
      at = @At("HEAD"),
      cancellable = true
   )
   private void inject(DrawContext var1, RenderTickCounter var2, CallbackInfo var3) {
      Interface var4 = Interface.hr;
      if (var4.isEnabled() && var4.Il11lllIlllllI()) {
         var3.cancel();
      }
   }

   @Inject(
      method = "renderOverlayMessage(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)zoomSetting",
      at = @At("HEAD"),
      cancellable = true
   )
   private void injectRenderOverlayMessage(DrawContext var1, RenderTickCounter var2, CallbackInfo var3) {
      if (Globals.GC.interactionManager.getCurrentGameMode() != GameMode.SPECTATOR) {
         Interface var4 = Interface.hr;
         if (var4.isEnabled() && var4.llI1l111l11IIII1llI11llII()) {
            var3.cancel();
         }
      }
   }

   @Inject(
      method = "renderScoreboardSidebar*(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)zoomSetting",
      at = @At("HEAD"),
      cancellable = true
   )
   private void injectRenderScoreboardSidebar(DrawContext var1, RenderTickCounter var2, CallbackInfo var3) {
      Interface var4 = Interface.hr;
      if (NoRender.iP.lII11lI1Ill1I() || var4.isEnabled() && var4.I1II1I11lI1ll1lIl111ll1lI()) {
         var3.cancel();
      }
   }

   @ModifyArg(
      method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/scoreboard/ScoreboardObjective;)zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/DrawContext;drawText(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;IIIZ)zoomSetting"
      ),
      index = 1
   )
   private Text zenith$modifyScoreboardName(Text var1) {
      Text var2 = I1lIIIll1lIIl1IllllIlIll11.I1I1lI111lII1(var1);
      if (var2 == null) {
         return Text.empty();
      }

      var1 = var2;
      if (NameProtect.IIIlIlIl11I1lllIIlIIIIII.isEnabled() && Globals.GC.player != null) {
         String var3 = Globals.GC.player.getNameForScoreboard();
         Text var4 = NameProtect.IIIlIlIl11I1lllIIlIIIIII.IlIl1llIlI1I1I1I1();
         String var5 = var1.getString();
         boolean var6 = var5.contains(var3);
         String var7 = null;
         if (!var6 && var4 != null) {
            if (var5.contains("Группа:")) {
               var7 = "Группа:";
            } else if (var5.contains("Ранг:")) {
               var7 = "Ранг:";
            }
         }

         if (var6 || var7 != null) {
            String var8 = NameProtect.l11l1IllI111IIIII();
            this.zenith$validateProtectedRows(var3, var8, var4);
            Object var9 = this.zenith$protectedRows.get(var1);
            if (var9 == null) {
               var9 = var6 ? I1lII1l11IIIlI.IllI1l1l1(var1, var3, var8) : I1lII1l11IIIlI.IllI1l1l1(var1, var7, var4);
               if (this.zenith$protectedRows.size() >= 32) {
                  this.zenith$protectedRows.clear();
               }

               this.zenith$protectedRows.put(var1, (Text)var9);
            }

            return (Text)var9;
         }
      }

      return var1;
   }

   @Unique
   private void zenith$validateProtectedRows(String var1, String var2, Text var3) {
      Language var4 = Language.getInstance();
      if (!var1.equals(this.zenith$protectedRowsSelf)
         || !Objects.equals(var2, this.zenith$protectedRowsName)
         || var3 != this.zenith$protectedRowsPrefix
         || var4 != this.zenith$protectedRowsLanguage) {
         this.zenith$protectedRows.clear();
         this.zenith$protectedRowsSelf = var1;
         this.zenith$protectedRowsName = var2;
         this.zenith$protectedRowsPrefix = var3;
         this.zenith$protectedRowsLanguage = var4;
      }
   }

   @Inject(method = "renderStatusBars(Lnet/minecraft/client/gui/DrawContext;)zoomSetting", at = @At("TAIL"))
   private void zenith$saturation(DrawContext var1, CallbackInfo var2) {
      if (Globals.GC.player != null
         && Globals.GC.interactionManager != null
         && Globals.GC.interactionManager.getCurrentGameMode() != GameMode.SPECTATOR) {
         Interface var3 = Interface.hr;
         if (!var3.isEnabled() || !var3.llI1l111l11IIII1llI11llII()) {
            int var4 = var1.getScaledWindowWidth() / 2 + 91;
            int var5 = var1.getScaledWindowHeight() - 39;
            Ill11lI1lIlllIl.II1Il11l111II11IIl(var1, Globals.GC.player, var5, var4);
         }
      }
   }

   @ModifyVariable(method = "renderStatusBars(Lnet/minecraft/client/gui/DrawContext;)zoomSetting", at = @At("STORE"), ordinal = 3)
   private int modifyM(int var1, DrawContext var2) {
      if (Globals.GC.interactionManager.getCurrentGameMode() != GameMode.SPECTATOR) {
         Interface var3 = Interface.hr;
         if (var3.isEnabled() && var3.llI1l111l11IIII1llI11llII()) {
            return var2.getScaledWindowWidth() / 2 + 90 + 36;
         }
      }

      return var1;
   }
}
