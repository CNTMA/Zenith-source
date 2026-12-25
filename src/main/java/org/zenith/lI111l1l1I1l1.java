package org.zenith;

import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.gui.hud.PlayerListHud.ScoreDisplayEntry;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerModelPart;
import net.minecraft.scoreboard.ReadableScoreboardScore;
import net.minecraft.scoreboard.ScoreHolder;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.ScoreboardCriterion.RenderType;
import net.minecraft.scoreboard.number.NumberFormat;
import net.minecraft.scoreboard.number.StyledNumberFormat;
import net.minecraft.text.MutableText;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.world.GameMode;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2fStack;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class lI111l1l1I1l1 extends ll1lIl1II1IIl1l {
   private final Animation llII1I1Il1I11ll1l1Ill111ll = new Animation(250L, Ill111IlI11l.l1IlI1lll);
   private static final int __avt = 23070;

   @Override
   public float IllIIlllll1() {
      return 1.0F;
   }

   public lI111l1l1I1l1(String var1) {
      super(var1, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, null);
   }

   @Override
   public void release() {
   }

   @Override
   protected void l1I1IlllIlI(CustomDrawContext var1, ll1lIl1II1IIl1l.l1I1IlllIlI var2) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }
   }

   @Override
   public float llI1I1l1III1III1l1() {
      return 0.0F;
   }

   private static void load(float var0, float var1) {
   }

   @Override
   public void NetRegionManager(float var1, float var2) {
   }

   @Override
   public void II1Il11l111II11IIl(org.zenith.utility.render.display.base.Animation var1) {
      float var2 = this.IllIIlllll1();
      var1.pushMatrix();
      var1.getMatrices().translate(this.x + this.width / 2.0F, this.y);
      var1.getMatrices().scale(var2, var2);
      var1.getMatrices().translate(-this.x - this.width / 2.0F, -this.y);
      this.l1IIl11lI(var1);
      var1.popMatrix();
   }

   @Override
   protected void II1Il11l111II11IIl(CustomDrawContext var1, ll1lIl1II1IIl1l.l1I1IlllIlI var2) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }
   }

   public void II1Il11l111II11IIl(DrawContext var1, int var2, Scoreboard var3, @Nullable ScoreboardObjective var4) {
      float var5 = this.llII1I1Il1I11ll1l1Ill111ll.I1IlII1l1l1lll();
      List var6 = GC.inGameHud.getPlayerListHud().collectPlayerEntries();
      ArrayList var7 = new ArrayList(var6.size());
      int var8 = GC.textRenderer.getWidth(" ");
      int var9 = 0;
      int var10 = 0;

      for (PlayerListEntry var12 : var6) {
         Text var13 = GC.inGameHud.getPlayerListHud().getPlayerName(var12);
         var9 = Math.max(var9, GC.textRenderer.getWidth(var13));
         int var14 = 0;
         MutableText var15 = null;
         int var16 = 0;
         if (var4 != null) {
            ScoreHolder var17 = ScoreHolder.fromProfile(var12.getProfile());
            ReadableScoreboardScore var18 = var3.getScore(var17, var4);
            if (var18 != null) {
               var14 = var18.getScore();
            }

            if (var4.getRenderType() != RenderType.HEARTS) {
               NumberFormat var19 = var4.getNumberFormatOr(StyledNumberFormat.YELLOW);
               var15 = ReadableScoreboardScore.getFormattedScore(var18, var19);
               var16 = GC.textRenderer.getWidth(var15);
               var10 = Math.max(var10, var16 > 0 ? var8 + var16 : 0);
            }
         }

         var7.add(new ScoreDisplayEntry(var13, var14, var15, var16));
      }

      if (!GC.inGameHud.getPlayerListHud().hearts.isEmpty()) {
         Set var47 = var6.stream().map(var0 -> var0.getProfile().id()).collect(Collectors.toSet());
         GC.inGameHud.getPlayerListHud().hearts.keySet().removeIf(var1x -> !var47.contains(var1x));
      }

      int var48 = var6.size();
      int var49 = var48;

      int var50;
      for (var50 = 1; var49 > 20; var49 = (var48 + var50 - 1) / var50) {
         var50++;
      }

      byte var51 = 9;
      byte var52;
      if (var4 != null) {
         var52 = (byte)(var4.getRenderType() == RenderType.HEARTS ? 90 : var10);
      } else {
         var52 = 0;
      }

      int var53 = Math.min(var50 * (9 + var9 + var52 + 13), var2 - 50) / var50;
      int var54 = var2 / 2 - (var53 * var50 + (var50 - 1) * 5) / 2;
      this.x = var54;
      int var55 = 10;
      int var57 = var53 * var50 + (var50 - 1) * 5;
      this.y = var55;
      this.width = var57;
      List var20 = null;
      if (GC.inGameHud.getPlayerListHud().header != null) {
         Text var21 = I1lIIIll1lIIl1IllllIlIll11.Ill111IlI11l(GC.inGameHud.getPlayerListHud().header);
         var20 = GC.textRenderer.wrapLines(var21, var2 - 50);

         for (OrderedText var23 : var20) {
            var57 = Math.max(var57, GC.textRenderer.getWidth(var23));
         }
      }

      List var58 = null;
      if (GC.inGameHud.getPlayerListHud().footer != null) {
         Text var59 = I1lIIIll1lIIl1IllllIlIll11.Ill111IlI11l(GC.inGameHud.getPlayerListHud().footer);
         var58 = GC.textRenderer.wrapLines(var59, var2 - 50);

         for (OrderedText var24 : var58) {
            var57 = Math.max(var57, GC.textRenderer.getWidth(var24));
         }
      }

      int var60 = var20 != null ? var20.size() * 9 : 0;
      int var62 = var20 != null ? 1 : 0;
      int var63 = var49 * 9;
      int var25 = var58 != null ? 1 : 0;
      int var26 = var58 != null ? var58.size() * 9 : 0;
      int var27 = var60 + var62 + var63 + var25 + var26;
      this.height = var27;
      float var28 = var2 / 2 - 1;
      float var29 = 10.0F + var27 / 2.0F;
      float var30 = Math.max(1.0E-4F, var5);
      Matrix3x2fStack var31 = var1.getMatrices();
      var31.pushMatrix();
      var31.translate(var28, var29);
      var31.scale(var30, var30);
      var31.translate(-var28, -var29);
      if (var20 != null) {
         var1.fill(var2 / 2 - var57 / 2 - 1, var55 - 1, var2 / 2 + var57 / 2 + 1, var55 + var20.size() * 9, Integer.MIN_VALUE);

         for (OrderedText var33 : var20) {
            int var34 = GC.textRenderer.getWidth(var33);
            var1.drawTextWithShadow(GC.textRenderer, var33, var2 / 2 - var34 / 2, var55, -1);
            var55 += 9;
         }

         var55++;
      }

      var1.fill(var2 / 2 - var57 / 2 - 1, var55 - 1, var2 / 2 + var57 / 2 + 1, var55 + var49 * 9, Integer.MIN_VALUE);
      int var64 = GC.options.getTextBackgroundColor(553648127);

      for (int var65 = 0; var65 < var48; var65++) {
         int var67 = var65 / var49;
         int var35 = var65 % var49;
         int var36 = var54 + var67 * var53 + var67 * 5;
         int var37 = var55 + var35 * 9;
         var1.fill(var36, var37, var36 + var53, var37 + 8, var64);
         PlayerListEntry var38 = (PlayerListEntry)var6.get(var65);
         ScoreDisplayEntry var39 = (ScoreDisplayEntry)var7.get(var65);
         GameProfile var40 = var38.getProfile();
         PlayerEntity var41 = GC.world.getPlayerByUuid(var40.id());
         boolean var42 = var41 != null && lIIl11l111lIIl1ll(var41);
         PlayerSkinDrawer.draw(var1, var38.getSkinTextures().body().texturePath(), var36, var37, 8, var38.shouldShowHat(), var42, -1);
         int var43 = var36 + 9;
         int var44 = var38.getGameMode() == GameMode.SPECTATOR ? -1859310289 : -1;
         var1.drawTextWithShadow(GC.textRenderer, var39.name(), var43, var37, var44);
         if (var4 != null && var38.getGameMode() != GameMode.SPECTATOR) {
            int var45 = var43 + var9 + 1;
            int var46 = var45 + var52;
            if (var46 - var45 > 5) {
               GC.inGameHud.getPlayerListHud().renderScoreboardObjective(var4, var37, var39, var45, var46, var40.id(), var1);
            }
         }

         GC.inGameHud.getPlayerListHud().renderLatencyIcon(var1, var53, var36, var37, var38);
      }

      if (var58 != null) {
         var55 += var49 * 9 + 1;
         var1.fill(var2 / 2 - var57 / 2 - 1, var55 - 1, var2 / 2 + var57 / 2 + 1, var55 + var58.size() * 9, Integer.MIN_VALUE);

         for (OrderedText var68 : var58) {
            int var69 = GC.textRenderer.getWidth(var68);
            var1.drawTextWithShadow(GC.textRenderer, var68, var2 / 2 - var69 / 2, var55, -1);
            var55 += 9;
         }
      }

      var31.popMatrix();
   }

   @Override
   public float lIl1IlllI1I1l1I1l() {
      return 0.0F;
   }

   @Override
   public JsonObject save() {
      return new JsonObject();
   }

   @Override
   public void l1I1IlllIlI(float var1, float var2) {
   }

   @Override
   public void II1Il11l111II11IIl(CustomDrawContext var1, float var2, float var3, Interface var4, float var5, float var6) {
   }

   @Override
   public void l1IIl11lI(CustomDrawContext var1) {
      Scoreboard var2 = GC.world.getScoreboard();
      ScoreboardObjective var3 = var2.getObjectiveForSlot(ScoreboardDisplaySlot.LIST);
      boolean var4 = GC.isInSingleplayer() && GC.player.networkHandler.getListedPlayerListEntries().size() <= 1 && var3 == null;
      this.llII1I1Il1I11ll1l1Ill111ll.II1Il11l111II11IIl(GC.options.playerListKey.isPressed() && !var4);
      if (this.llII1I1Il1I11ll1l1Ill111ll.I1IlII1l1l1lll() != 0.0F) {
         this.II1Il11l111II11IIl(var1, var1.getScaledWindowWidth(), var2, var3);
      }
   }

   @Override
   public float llll1Il11Il1II11Ill1I1l1II() {
      return 0.0F;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void load(JsonObject var1) {
   }

   @Override
   public boolean l1I1IIl111Il1l1l(double var1, double var3) {
      return false;
   }

   private static boolean lIIl11l111lIIl1ll(PlayerEntity var0) {
      return PlayerEntityRenderer.shouldFlipUpsideDown(var0) && var0.isModelPartVisible(PlayerModelPart.CAPE);
   }

   @Override
   public float lIl11lIIIlI1lI1llll() {
      return 0.0F;
   }

   @Override
   public void update(float var1, float var2) {
   }
}
