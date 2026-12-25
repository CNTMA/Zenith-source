package org.zenith.client.screens.nlgui.panel.support;

import java.util.List;
import net.minecraft.client.MinecraftClient;
import org.zenith.Color;
import org.zenith.base.cloud.site.I1I1lI111lII1;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.HoverInfo;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.panel.SectionPanel;
import org.zenith.client.screens.nlgui.panel.tools.ToolTab;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.II1Il11l111II11IIl;
import org.zenith.utility.render.display.base.Animation;
import org.zenith.utility.render.display.base.MojangApi;

final class BugPassTab extends ToolTab {
   private static final float HERO_HEIGHT = 40.0F;
   private static final long NOTICE_MS = 3500L;
   private final Runnable openReport;
   private int builtRevision = -1;
   private MojangApi heroBounds;
   private String notice = "";
   private long noticeAt;
   private static final int __avt = 23070;

   BugPassTab(Runnable var1) {
      this.openReport = var1;
   }

   private void renderHero(Animation var1, int var2, int var3, float var4, float var5, float var6, float var7, ZenithStyle var8) {
      I1I1lI111lII1 var9 = I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1();
      I1I1lI111lII1.l1lll11l1l var10 = var9.I11IlIlI1II111IIIlIIlI1l();
      if (var10 != null) {
         float var11 = var4 + 8.0F;
         float var12 = var4 + var6 - 8.0F;
         float var13 = var5 + 3.0F;
         float var14 = 34.0F;
         this.heroBounds = new MojangApi(var11, var13, var12 - var11, var14);
         int var15 = var10.lIIlIllIIll1();
         boolean var16 = var15 > 0 && this.heroBounds.contains(var2, var3);
         float var17 = this.hot("hero", var16);
         var1.drawRoundedRect(
            var11,
            var13,
            var12 - var11,
            var14,
            II1Il11l111II11IIl.RenderScreenEvent(4.0F),
            var8.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * (0.45F + 0.25F * var17))
         );
         float var18 = this.hot("hero:ready", var15 > 0);
         if (var18 > 0.01F) {
            var1.drawRoundedRect(
               var11,
               var13,
               var12 - var11,
               var14,
               II1Il11l111II11IIl.RenderScreenEvent(4.0F),
               var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.07F * var18)
            );
         }

         Color var19 = var8.getTextTertiary()
            .lI11lIl11Il11111llll()
            .IllI1l1l1(var8.getPrimaryColor().lI11lIl11Il11111llll(), 0.6F + 0.4F * var18);
         float var20 = var11 + 8.0F;
         float var21 = var13 + (var14 - 12.0F) / 2.0F;
         bigGlyph(var1, MenuGlyph.COINS, var20 + 6.0F, var21 + 6.0F, 2.0F, var19.I1lllIIlIlll(var7));
         Font var22 = Fonts.NEW_MEDIUM.getFont(6.0F);
         Font var23 = Fonts.NEW_REGULAR.getFont(4.6F);
         float var24 = var20 + 12.0F + 8.0F;
         float var25 = var13 + (var14 - var22.height() - 3.0F - var23.height()) / 2.0F;
         String var26 = var10.IIl1Ill1lIII1I11lIl1l1IIIl() + " " + t("gui.support.coins");
         var1.drawText(var22, var26, var24, var25, var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
         String var27 = var15 > 0 ? t("gui.support.pass.row.claim") + " · " + var15 : "";
         float var28 = var27.isEmpty() ? 0.0F : var23.width(var27) + 8.0F;
         Color var30 = var8.getTextTertiary().lI11lIl11Il11111llll();
         boolean var31 = !this.notice.isEmpty() && System.currentTimeMillis() - this.noticeAt < 3500L;
         String var29;
         if (var31) {
            var29 = this.notice;
            var30 = var8.getPrimaryColor().lI11lIl11Il11111llll();
         } else {
            String var32 = t("gui.support.pass.level")
               .replace("{n}", String.valueOf(var10.IIl11I11lI1lI()))
               .replace("{max}", String.valueOf(var10.Il11lII1II1I()));
            String var33 = var10.lIlll11l11l1l11lll111I1IllI() > 0
               ? t("gui.support.pass.toNext").replace("{n}", String.valueOf(var10.lIlll11l11l1l11lll111I1IllI() - var10.IIl1Ill1lIII1I11lIl1l1IIIl()))
               : t("gui.support.pass.done");
            var29 = var32 + " · " + var33;
         }

         float var36 = 3.0F;
         float var37 = var25 + var22.height() + 3.0F;
         var1.drawRoundedRect(
            var24,
            var37 + var23.height() / 2.0F - var36 / 2.0F,
            var36,
            var36,
            II1Il11l111II11IIl.RenderScreenEvent(var36 / 2.0F),
            (var15 > 0
                  ? var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(0.55F + 0.45F * pulse(0.8F))
                  : var8.getTextTertiary().lI11lIl11Il11111llll())
               .I1lllIIlIlll(var7)
         );
         float var34 = var12 - 8.0F - var28 - (var24 + var36 + 4.0F);
         var1.drawText(var23, fit(var23, var29, var34), var24 + var36 + 4.0F, var37, var30.I1lllIIlIlll(var7));
         if (!var27.isEmpty()) {
            Font var35 = Fonts.NEW_MEDIUM.getFont(4.8F);
            var1.drawText(
               var35,
               var27,
               var12 - 8.0F - var35.width(var27) - var17 * 1.5F,
               var13 + (var14 - var35.height()) / 2.0F,
               var8.getPrimaryColor().lI11lIl11Il11111llll().IllI1l1l1(var8.getTextEnable().lI11lIl11Il11111llll(), var17 * 0.4F).I1lllIIlIlll(var7)
            );
         }

         if (this.heroBounds.contains(var2, var3)) {
            HoverInfo.request(var26, t(var15 > 0 ? "gui.support.pass.claimAllHint" : "gui.support.pass.desc"));
         }
      }
   }

   private void levelRow(I1I1lI111lII1.l1lll11l1l var1, I1I1lI111lII1.l1I1IlllIlI var2) {
      boolean var3 = "days".equals(var2.kind());
      String var4 = t(var3 ? "gui.support.pass.reward.days" : "gui.support.pass.reward.case")
         .replace("{n}", String.valueOf(var2.I1l1I1IIIIl111I1Ill1ll1lI111I()));
      String var5 = t("gui.support.pass.levelShort").replace("{n}", String.valueOf(var2.IIl11I11lI1lI())) + " · " + var4;
      MenuGlyph var6 = var2.IIlI1lI1lI1Il1l111lIl111IIlll() ? MenuGlyph.CHECK : (var3 ? MenuGlyph.CROWN : MenuGlyph.STORAGE);
      SectionPanel.RowBuilder var7 = this.row(var5).icon(var6).value(() -> this.levelValue(var1, var2));
      if (var2.Rotation()) {
         var7.accent().onClick(() -> this.claim(var2.IIl11I11lI1lI()));
      }

      String var8;
      if (var2.IIlI1lI1lI1Il1l111lIl111IIlll()) {
         var8 = t("gui.support.pass.row.desc.claimed");
      } else if (var2.Rotation()) {
         var8 = t("gui.support.pass.row.desc.claimable");
      } else {
         var8 = t("gui.support.pass.row.desc.locked")
            .replace("{n}", String.valueOf(var2.SimulatedPlayerInput()))
            .replace("{left}", String.valueOf(Math.max(0, var2.SimulatedPlayerInput() - var1.IIl1Ill1lIII1I11lIl1l1IIIl())));
      }

      if (var3) {
         var8 = var8 + " " + this.daysNote(var1);
      }

      if (var2.I1111lII1IIl1Il1I1lIIIlI11llI()) {
         var8 = t("gui.support.pass.row.milestone") + " " + var8;
      }

      var7.description(var8).add();
   }

   private void claimAllFromHero() {
      I1I1lI111lII1.l1lll11l1l var1 = I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1().I11IlIlI1II111IIIlIIlI1l();
      if (var1 != null && var1.lIIlIllIIll1() > 0) {
         this.claim(null);
      }
   }

   @Override
   protected String headerTitle() {
      if (__avt == 23070) {
         return t("gui.support.tab.pass");
      } else {
         throw new IllegalStateException();
      }
   }

   public void notice(I1I1lI111lII1.l1lll11l1l var1, I1I1lI111lII1.l1I1IlllIlI var2) {
   }

   private void notice(String var1) {
      this.notice = var1 == null ? "" : var1;
      this.noticeAt = System.currentTimeMillis();
   }

   private void buildAside(I1I1lI111lII1.l1lll11l1l var1) {
      this.asideCaption("gui.support.pass.how");
      this.asideInfo("gui.support.severity.normal", () -> "+" + rate(var1, "normal", 10), "gui.support.severity.normal.desc");
      this.asideInfo("gui.support.severity.major", () -> "+" + rate(var1, "major", 20), "gui.support.severity.major.desc");
      this.asideInfo("gui.support.severity.critical", () -> "+" + rate(var1, "critical", 30), "gui.support.severity.critical.desc");
      this.asideInfo("gui.support.severity.none", () -> "0", "gui.support.severity.none.desc");
      I1I1lI111lII1.l1IIl11lI var2 = var1.l1IIIllI1Ill11111l11l1I();
      this.asideCaption("gui.support.pass.mine");
      this.asideInfo("gui.support.status.accepted", () -> String.valueOf(var2.IIIll1lIIllllIl11I1lllI1I1l()), "gui.support.pass.stat.accepted.desc");
      this.asideInfo("gui.support.status.pending", () -> String.valueOf(var2.llIIII1Il1IIIIlI111ll1lIIlll()), "gui.support.pass.stat.pending.desc");
      this.asideInfo(
         "gui.support.status.rejected",
         () -> String.valueOf(var2.Il1Il1lIIl11I1lIlIlI1llll() + var2.l1l11lll1IIIlll11I1IIlI()),
         "gui.support.pass.stat.rejected.desc"
      );
      this.asideCaption("gui.support.pass.caption.actions");
      int var3 = var1.lIIlIllIIll1();
      if (var3 > 0) {
         this.asideAction(
            "gui.support.pass.claimAllShort", MenuGlyph.SPARKLE, () -> String.valueOf(var3), () -> this.claim(null), "gui.support.pass.claimAllHint"
         );
      }

      this.asideAction("gui.support.pass.report", MenuGlyph.WARNING, () -> "→", this.openReport, "gui.support.newHint");
   }

   @Override
   protected String sectionDescription() {
      return "gui.support.pass.desc";
   }

   private String daysNote(I1I1lI111lII1.l1lll11l1l var1) {
      return var1.AutoWardenManager()
         ? t("gui.support.pass.note.lifetime").replace("{n}", String.valueOf(var1.IIIIIIlIll1I1II1lIlI()))
         : t("gui.support.pass.note.days").replace("{target}", var1.llI11lIll1I11ll1lII() == null ? "—" : var1.llI11lIll1I11ll1lII());
   }

   @Override
   protected void build() {
      I1I1lI111lII1 var1 = I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1();
      this.builtRevision = var1.revision();
      I1I1lI111lII1.l1lll11l1l var2 = var1.I11IlIlI1II111IIIlIIlI1l();
      if (!var1.ll11lIllIlI1IlI1I111111IlIlIll()) {
         this.hint(t("gui.support.nosession.title") + ". " + t("gui.support.nosession.hint"));
      } else if (var2 == null) {
         this.hint(var1.ll1111Il1l1l1lII111().isEmpty() ? t("gui.support.pass.loading") : t("gui.support.pass.error") + ": " + var1.ll1111Il1l1l1lII111());
      } else {
         this.custom(40.0F, this::renderHero, this::claimAllFromHero, null);
         this.hint(t("gui.support.pass.hint"));
         this.caption(t("gui.support.pass.caption.rewards") + " · " + this.seasonTitle(var2));

         for (I1I1lI111lII1.l1I1IlllIlI var4 : var2.IIIlIl1l1IlIl()) {
            this.levelRow(var2, var4);
         }

         this.gap(4.0F);
         this.hint(this.daysNote(var2) + " " + t("gui.support.pass.note.cases"));
         this.buildAside(var2);
      }
   }

   @Override
   public void shown() {
      if (__avt == 23070) {
         super.shown();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   protected MenuGlyph headerIcon() {
      return MenuGlyph.SPARKLE;
   }

   @Override
   public void tick() {
      if (I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1().revision() != this.builtRevision) {
         this.invalidate();
      }
   }

   private void claim(Integer var1) {
      if (!I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1().l1l1I1I1lIIlIl()) {
         I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1().II1Il11l111II11IIl(var1).whenComplete((var1x, var2) -> MinecraftClient.getInstance().execute(() -> {
            if (var2 == null) {
               org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().Animation().lIIIII1IIlIll1Il11();
               this.notice(var1x != null && !var1x.isBlank() ? var1x : t("gui.support.pass.claimedToast"));
            } else {
               this.notice(I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1().ll1111Il1l1l1lII111());
            }

            this.invalidate();
         }));
         this.invalidate();
      }
   }

   private String seasonTitle(I1I1lI111lII1.l1lll11l1l var1) {
      return var1.IIlI11l1lll1l1II1().isEmpty() ? t("gui.support.pass.season") : var1.IIlI11l1lll1l1II1();
   }

   private void hint(String var1) {
      Font var2 = Fonts.NEW_REGULAR.getFont(4.6F);
      List var3 = wrapText(var1, var2, this.mainWidth() - 16.0F, 4);
      float var4 = var2.height() + 2.0F;
      this.custom(var3.size() * var4 + GuiStyle.PADDING.intValue(), (var3x, var4x, var5, var6, var7, var8, var9, var10) -> {
         float var11 = var7 + 2.0F;

         for (String var13 : var3) {
            var3x.drawText(var2, var13, var6 + 8.0F, var11, var10.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var9));
            var11 += var4;
         }
      });
   }

   private static int rate(I1I1lI111lII1.l1lll11l1l var0, String var1, int var2) {
      return var0.l1l1IIIIlI11llI().getOrDefault(var1, var2);
   }

   private String levelValue(I1I1lI111lII1.l1lll11l1l var1, I1I1lI111lII1.l1I1IlllIlI var2) {
      if (var2.IIlI1lI1lI1Il1l111lIl111IIlll()) {
         return t("gui.support.pass.row.claimed");
      } else if (var2.Rotation()) {
         return I1I1lI111lII1.l11IlII1111I1IlIll11llll11lI1().l1l1I1I1lIIlIl() ? "…" : t("gui.support.pass.row.claim");
      } else {
         return t("gui.support.pass.row.need").replace("{n}", String.valueOf(var2.SimulatedPlayerInput()));
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
