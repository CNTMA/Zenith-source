package org.zenith.client.screens.nlgui.panel.tools;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.zenith.Color;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Il1III11llIlIlIl1l1IlI1IIlI;
import org.zenith.Il1ll111lIIlI1ll11lIIl;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.base.font.MsdfRenderer;
import org.zenith.client.modules.impl.misc.AutoBuy;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.Animation;

public final class AutoBuyAuctionOverlay {
   private static final float WIDTH = 112.0F;
   private static final float GAP = 6.0F;
   private static final float HEADER = 17.0F;
   private static final float ROW = 21.0F;
   private static final float FOOTER = 14.0F;
   private static final int ROWS = 8;
   private static final long HISTORY_REFRESH_MS = 400L;
   private static final long FADE_MS = 240L;
   private static final Color OK = new Color(96, 214, 128);
   private static HandledScreen<?> lastScreen;
   private static long openedAt;
   private static long lastFrameAt;
   private static List<Il1ll111lIIlI1ll11lIIl.II1Il11l111II11IIl> purchases = List.of();
   private static long historyAt;
   private static final int __avt = __aetherealVaultGate();

   private static List<Text> tooltip(Il1ll111lIIlI1ll11lIIl.II1Il11l111II11IIl var0, long var1) {
      ArrayList var3 = new ArrayList();
      String var4 = var0.name() + (var0.count() > 1 ? " ×" + var0.count() : "");
      var3.add(Text.literal(var4).formatted(Formatting.WHITE));
      var3.add(
         Text.literal(t("gui.tools.autobuy.tooltip.price") + ": ")
            .formatted(Formatting.GRAY)
            .append(Text.literal(AutoBuyToolPanel.full(var0.Ill1I11IIIlI1111lIll())).formatted(Formatting.WHITE))
      );
      if (var0.count() > 1 && var0.IIIlIllllI1IlIll() > 0L) {
         var3.add(
            Text.literal(t("gui.tools.autobuy.tooltip.unit") + ": ")
               .formatted(Formatting.GRAY)
               .append(Text.literal(AutoBuyToolPanel.full(var0.IIIlIllllI1IlIll())).formatted(Formatting.WHITE))
         );
      }

      if (var0.lI1111l1lIll1lll11I1ll1l() > 0L) {
         var3.add(
            Text.literal(t("gui.tools.autobuy.market") + ": ")
               .formatted(Formatting.GRAY)
               .append(Text.literal(AutoBuyToolPanel.full(var0.lI1111l1lIll1lll11I1ll1l())).formatted(Formatting.WHITE))
         );
      }

      int var5 = AutoBuyToolPanel.discountPercent(var0);
      var3.add(Text.literal(AutoBuyToolPanel.discountText(var0)).formatted(var5 > 0 ? Formatting.GREEN : Formatting.GRAY));
      if (var0.II1I1l11Ill1lll11ll() > 0L) {
         var3.add(
            Text.literal(t("gui.tools.autobuy.history.profit") + ": ")
               .formatted(Formatting.GRAY)
               .append(Text.literal("+" + AutoBuyToolPanel.full(var0.II1I1l11Ill1lll11ll())).formatted(Formatting.GREEN))
         );
      }

      var3.add(Text.literal(AutoBuyToolPanel.ago(var1, var0.time())).formatted(Formatting.DARK_GRAY));
      return var3;
   }

   private static String t(String var0) {
      if (__avt == 23070) {
         return AutoBuyToolPanel.translate(var0);
      } else {
         throw new IllegalStateException();
      }
   }

   private AutoBuyAuctionOverlay() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void render(DrawContext var0, HandledScreen<?> var1, int var2, int var3, int var4, int var5, float var6) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      AutoBuy var7 = AutoBuy.l1IllIlllIlI11l11;
      if (var7.isEnabled() && var1 instanceof GenericContainerScreen var8 && ((GenericContainerScreenHandler)var8.getScreenHandler()).getRows() == 6) {
         ZenithStyle var9 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
         if (var9 != null) {
            float var10 = var2 - 6.0F - 112.0F;
            if (!(var10 < 3.0F)) {
               long var11 = System.currentTimeMillis();
               if (var1 != lastScreen) {
                  if (lastScreen == null || var11 - lastFrameAt > 400L) {
                     openedAt = var11;
                  }

                  lastScreen = var1;
               }

               lastFrameAt = var11;
               if (var11 - historyAt > 400L) {
                  historyAt = var11;
                  purchases = var7.l1l11IIll1I111().Il11l1ll1IIlI1Il1lll1();
               }

               float var13 = Math.min(1.0F, (float)(var11 - openedAt) / 240.0F);
               float var14 = 1.0F - (1.0F - var13) * (1.0F - var13) * (1.0F - var13);
               float var15 = (1.0F - var14) * 6.0F;
               List var16 = purchases.size() > 8 ? purchases.subList(0, 8) : purchases;
               int var17 = Math.max(1, var16.size());
               float var18 = 17.0F + var17 * 21.0F + 14.0F + 4.0F;
               float var19 = var3;
               float var20 = var10 - var15;
               Il1III11llIlIlIl1l1IlI1IIlI.flush();
               Animation var21 = Animation.of(var0, var4, var5, var6);
               Color var22 = var9.getPrimaryColor().lI11lIl11Il11111llll();
               org.zenith.utility.render.display.base.II1Il11l111II11IIl var23 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
                  GuiStyle.ROUND.intValue() * 0.8F
               );
               var21.drawRoundedRect(
                  var20 - 1.0F, var19 + 1.5F, 114.0F, var18 + 1.5F, var23, Color.Sb.CosmeticsCatalog(0.28F).I1lllIIlIlll(var14)
               );
               var21.drawRoundedRect(
                  var20, var19, 112.0F, var18, var23, var9.getRightBackground().lI11lIl11Il11111llll().CosmeticsCatalog(0.94F).I1lllIIlIlll(var14)
               );
               var21.drawRoundedRect(var20, var19, 112.0F, var18, var23, ToolTab.cardFill(var9, 0.0F).I1lllIIlIlll(var14));
               var21.drawRoundedBorder(
                  var20, var19, 112.0F, var18, 0.25F, var23, var9.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(3.0F).I1lllIIlIlll(var14)
               );
               Font var24 = Fonts.NEW_MEDIUM.getFont(5.6F);
               Font var25 = Fonts.NEW_REGULAR.getFont(4.6F);
               Color var26 = AutoBuyToolPanel.statusColor(var9);
               float var27 = var19 + 8.5F + 1.0F;
               boolean var28 = var7.isEnabled() || var7.II1l1II1111Il1Il();
               float var29 = var28 ? 0.5F + 0.5F * (float)Math.sin(var11 / 1000.0 * 1.1 * Math.PI * 2.0) : 0.0F;
               if (var28) {
                  float var30 = 4.0F + 3.0F * var29;
                  var21.drawRoundedRect(
                     var20 + 8.0F - var30 / 2.0F,
                     var27 - var30 / 2.0F,
                     var30,
                     var30,
                     org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var30 / 2.0F),
                     var26.CosmeticsCatalog(0.25F * (1.0F - var29)).I1lllIIlIlll(var14)
                  );
               }

               var21.drawRoundedRect(
                  var20 + 6.0F,
                  var27 - 2.0F,
                  4.0F,
                  4.0F,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.0F),
                  var26.I1lllIIlIlll(var14)
               );
               MenuGlyph.COINS.draw(var21, var20 + 13.0F, var27 - 3.0F, var22.I1lllIIlIlll(var14));
               var21.drawText(
                  var24, "AutoBuy", var20 + 13.0F + 6.0F + 3.0F, var27 - var24.height() / 2.0F, var9.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var14)
               );
               String var57 = String.valueOf(Math.max(0, var7.IIIlI1ll1Illl1ll1I1I1I()));
               float var31 = var20 + 112.0F - 6.0F - var25.width(var57);
               var21.drawText(var25, var57, var31, var27 - var25.height() / 2.0F, var9.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var14));
               MenuGlyph.CHECK.draw(var21, var31 - 2.5F - 6.0F, var27 - 3.0F, var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var14));
               var21.drawRect(var20 + 6.0F, var19 + 17.0F + 1.0F, 100.0F, 1.0F, var9.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(2.0F * var14));
               float var32 = var19 + 17.0F + 3.0F;
               Font var33 = Fonts.NEW_MEDIUM.getFont(5.0F);
               Font var34 = Fonts.NEW_REGULAR.getFont(4.4F);
               Font var35 = Fonts.NEW_MEDIUM.getFont(4.4F);
               Il1ll111lIIlI1ll11lIIl.II1Il11l111II11IIl var36 = null;
               ArrayList var37 = new ArrayList();
               if (var16.isEmpty()) {
                  String var38 = t("gui.tools.autobuy.history.empty");
                  MenuGlyph.PLAYTIME.draw(var21, var20 + 7.0F, var32 + 7.5F, var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var14));
                  float var39 = var20 + 7.0F + 6.0F + 4.0F;
                  var21.drawText(
                     var25,
                     var25.clip(var38, var20 + 112.0F - 6.0F - var39),
                     var39,
                     var32 + (21.0F - var25.height()) / 2.0F,
                     var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var14)
                  );
               }

               for (int var58 = 0; var58 < var16.size(); var58++) {
                  Il1ll111lIIlI1ll11lIIl.II1Il11l111II11IIl var60 = (Il1ll111lIIlI1ll11lIIl.II1Il11l111II11IIl)var16.get(var58);
                  float var40 = var32 + var58 * 21.0F;
                  float var41 = Math.min(1.0F, (float)(var11 - var60.time()) / 700.0F);
                  float var42 = var14 * (0.35F + 0.65F * Math.min(1.0F, var41 * 2.0F));
                  boolean var43 = var4 >= var20 + 2.0F && var4 <= var20 + 112.0F - 2.0F && var5 >= var40 && var5 < var40 + 21.0F;
                  if (var43) {
                     var36 = var60;
                  }

                  if (var43 || var41 < 1.0F) {
                     Color var44 = var9.getDisableActiveBg()
                        .lI11lIl11Il11111llll()
                        .I1lllIIlIlll(var43 ? 1.0F : 0.0F)
                        .IllI1l1l1(var22.CosmeticsCatalog(0.22F), 1.0F - var41);
                     var21.drawRoundedRect(
                        var20 + 3.0F,
                        var40 + 0.5F,
                        106.0F,
                        20.0F,
                        org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() * 0.6F),
                        var44.I1lllIIlIlll(var14)
                     );
                  }

                  float var66 = 16.0F;
                  var21.drawRoundedRect(
                     var20 + 5.0F,
                     var40 + 2.5F,
                     var66,
                     var66,
                     org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var66 * 0.28F),
                     var9.getPanelLeftBackground().lI11lIl11Il11111llll().IllI1l1l1(var22.CosmeticsCatalog(0.3F), 0.35F).I1lllIIlIlll(var42)
                  );
                  var37.add(new float[]{var20 + 5.0F + 1.5F, var40 + 2.5F + 1.5F, var66 - 3.0F, var42, var58});
                  float var45 = var20 + 5.0F + var66 + 5.0F;
                  String var46 = AutoBuyToolPanel.compact(var60.Ill1I11IIIlI1111lIll());
                  String var47 = var60.count() > 1 ? " ×" + var60.count() : "";
                  float var48 = var33.height() + 1.5F + var34.height();
                  float var49 = var40 + (21.0F - var48) / 2.0F;
                  var21.drawText(var33, var46, var45, var49, var9.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var42));
                  if (!var47.isEmpty()) {
                     var21.drawText(
                        var34,
                        var47,
                        var45 + var33.width(var46) + 1.0F,
                        var49 + (var33.height() - var34.height()) / 2.0F,
                        var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var42)
                     );
                  }

                  var21.drawText(
                     var34,
                     var34.clip(AutoBuyToolPanel.ago(var11, var60.time()), var20 + 112.0F - 6.0F - var45 - 26.0F),
                     var45,
                     var49 + var33.height() + 1.5F,
                     var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var42)
                  );
                  int var50 = AutoBuyToolPanel.discountPercent(var60);
                  if (var50 != Integer.MIN_VALUE) {
                     String var51 = var50 >= 0 ? "−" + var50 + "%" : "+" + -var50 + "%";
                     Color var52 = var50 > 0 ? OK : var9.getTextTertiary().lI11lIl11Il11111llll();
                     float var53 = var35.width(var51) + 6.0F;
                     float var54 = var35.height() + 3.4F;
                     float var55 = var20 + 112.0F - 5.0F - var53;
                     float var56 = var40 + (21.0F - var54) / 2.0F;
                     var21.drawRoundedRect(
                        var55,
                        var56,
                        var53,
                        var54,
                        org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var54 / 2.0F),
                        var52.CosmeticsCatalog(0.16F).I1lllIIlIlll(var42)
                     );
                     var21.drawText(var35, var51, var55 + 3.0F, var56 + 1.7F, var52.I1lllIIlIlll(var42));
                  }
               }

               float var59 = var19 + var18 - 14.0F - 1.0F;
               var21.drawRect(var20 + 6.0F, var59, 100.0F, 1.0F, var9.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(2.0F * var14));
               String var61 = t("gui.tools.autobuy.overlay.session");
               String var62 = "+" + AutoBuyToolPanel.compact(var7.l1Il1l1lllllll1I1III1Il1I1());
               MenuGlyph.PULSE
                  .draw(var21, var20 + 6.0F, var59 + 4.0F + 0.5F, OK.IllI1l1l1(var9.getTextTertiary().lI11lIl11Il11111llll(), 0.4F).I1lllIIlIlll(var14));
               float var63 = var20 + 6.0F + 6.0F + 3.0F;
               var21.drawText(
                  var25,
                  var25.clip(var61, var20 + 112.0F - 10.0F - var33.width(var62) - var63),
                  var63,
                  var59 + (14.0F - var25.height()) / 2.0F + 0.5F,
                  var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var14)
               );
               var21.drawText(var33, var62, var20 + 112.0F - 6.0F - var33.width(var62), var59 + (14.0F - var33.height()) / 2.0F + 0.5F, OK.I1lllIIlIlll(var14));
               MsdfRenderer.flushBatch();

               for (float[] var65 : var37) {
                  ItemStack var67 = AutoBuyToolPanel.iconFor((Il1ll111lIIlI1ll11lIIl.II1Il11l111II11IIl)var16.get((int)var65[4]));
                  var0.getMatrices().pushMatrix();
                  var0.getMatrices().translate(var65[0], var65[1]);
                  float var68 = var65[2] / 16.0F;
                  var0.getMatrices().scale(var68, var68);
                  var0.drawItem(var67, 0, 0);
                  var0.getMatrices().popMatrix();
               }

               if (var36 != null) {
                  var0.drawTooltip(MinecraftClient.getInstance().textRenderer, tooltip(var36, var11), Optional.empty(), var4, var5);
               }
            }
         }
      } else {
         lastScreen = null;
      }
   }
}
