package org.zenith.utility.mixin.render;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.zenith.I1lIIIll1lIIl1IllllIlIll11;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.client.modules.impl.misc.NameProtect;
import org.zenith.client.modules.impl.misc.StreamerMode;

@Mixin(PlayerListHud.class)
public abstract class MixinPlayerListHud {
   @Shadow
   public Text header;
   @Shadow
   public Text footer;
   @Unique
   private Text zenith$savedHeader;
   @Unique
   private Text zenith$savedFooter;

   @Shadow
   protected abstract Text applyGameModeFormatting(PlayerListEntry var1, MutableText var2);

   @Inject(
      method = "render(Lnet/minecraft/client/gui/DrawContext;ILnet/minecraft/scoreboard/Scoreboard;Lnet/minecraft/scoreboard/ScoreboardObjective;)zoomSetting",
      at = @At("HEAD")
   )
   private void zenith$streamerTabStart(DrawContext var1, int var2, Scoreboard var3, ScoreboardObjective var4, CallbackInfo var5) {
      if (I1lIIIll1lIIl1IllllIlIll11.isActive_R1()) {
         this.zenith$savedHeader = this.header;
         this.zenith$savedFooter = this.footer;
         this.header = I1lIIIll1lIIl1IllllIlIll11.Ill111IlI11l(this.header);
         this.footer = I1lIIIll1lIIl1IllllIlIll11.Ill111IlI11l(this.footer);
      }
   }

   @Inject(
      method = "render(Lnet/minecraft/client/gui/DrawContext;ILnet/minecraft/scoreboard/Scoreboard;Lnet/minecraft/scoreboard/ScoreboardObjective;)zoomSetting",
      at = @At("RETURN")
   )
   private void zenith$streamerTabEnd(DrawContext var1, int var2, Scoreboard var3, ScoreboardObjective var4, CallbackInfo var5) {
      if (this.zenith$savedHeader != null || this.zenith$savedFooter != null) {
         this.header = this.zenith$savedHeader;
         this.footer = this.zenith$savedFooter;
         this.zenith$savedHeader = null;
         this.zenith$savedFooter = null;
      }
   }

   @Inject(method = "getPlayerName(Lnet/minecraft/client/network/PlayerListEntry;)Lnet/minecraft/text/Text;", at = @At("HEAD"), cancellable = true)
   public void getPlayerName(PlayerListEntry var1, CallbackInfoReturnable<Text> var2) {
      if (NameProtect.IIIlIlIl11I1lllIIlIIIIII.isEnabled()) {
         MinecraftClient var3 = MinecraftClient.getInstance();
         boolean var4 = var3.player != null && var3.player.getUuid().equals(var1.getProfile().id());
         if (var4
            || NameProtect.IIIlIlIl11I1lllIIlIIIIII.lIlI11l11Il111IlIIll11()
               && II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1l1I1I1II1Il1l1lI(var1.getProfile().name())) {
            var2.setReturnValue(
               NameProtect.IIIlIlIl11I1lllIIlIIIIII
                  .IllI1l1l1(
                     var1.getDisplayName() != null
                        ? this.applyGameModeFormatting(var1, var1.getDisplayName().copy())
                        : this.applyGameModeFormatting(var1, Team.decorateName(var1.getScoreboardTeam(), Text.literal(var1.getProfile().name())))
                  )
            );
            return;
         }
      }

      Text var5 = StreamerMode.IlIII1IIlIlll.l1lll11l1l(var1);
      if (var5 != null) {
         var2.setReturnValue(var5);
      }
   }

   @Inject(method = "collectPlayerEntries()Ljava/util/List;", at = @At("RETURN"), cancellable = true)
   private void collectPlayerEntries(CallbackInfoReturnable<List<PlayerListEntry>> var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null) {
         List var3 = (List)var1.getReturnValue();
         if (var3 != null && !var3.isEmpty()) {
            if (StreamerMode.IlIII1IIlIlll.isEnabled()) {
               ArrayList var9 = new ArrayList();

               for (PlayerListEntry var11 : var3) {
                  if (!var11.getProfile().id().equals(var2.player.getUuid())) {
                     var9.add(var11);
                  }
               }

               StreamerMode.IlIII1IIlIlll.JsonFileUtils(var9);
               var1.setReturnValue(var9);
            } else if (NameProtect.IIIlIlIl11I1lllIIlIIIIII.isEnabled()) {
               int var4 = NameProtect.IIIlIlIl11I1lllIIlIIIIII.l1llI1I111IIIIlIIllllllI1I();
               if (var4 != Integer.MIN_VALUE) {
                  if (var3.size() >= 2) {
                     ArrayList var5 = new ArrayList(var3);
                     int var6 = -1;

                     for (int var7 = 0; var7 < var5.size(); var7++) {
                        if (((PlayerListEntry)var5.get(var7)).getProfile().id().equals(var2.player.getUuid())) {
                           var6 = var7;
                           break;
                        }
                     }

                     if (var6 != -1) {
                        int var12 = Math.max(0, Math.min(var5.size() - 1, var4));
                        if (var12 != var6) {
                           PlayerListEntry var8 = (PlayerListEntry)var5.remove(var6);
                           if (var12 > var6) {
                              var12--;
                           }

                           var5.add(Math.min(var5.size(), var12), var8);
                           var1.setReturnValue(var5);
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
