package org.zenith.client.screens.nlgui.panel;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.util.math.MathHelper;
import org.zenith.Color;
import org.zenith.RenderState;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.CloudManager;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.l1I1lI1I11;
import org.zenith.CloudSocial;
import org.zenith.base.cloud.site.IllI1l1l1;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.utility.render.display.base.MojangApi;

final class WeekBlock {
   private static final float INSET = 8.0F;
   private static final long REFRESH_MS = 30000L;
   private static final Color UP = new Color(-11870592);
   private static final Color DOWN = new Color(-495247);
   private static final Color[] MEDALS = new Color[]{
      new Color(-278748), new Color(-3418655), new Color(-2525434)
   };
   private final FriendsSectionPanel host;
   private final Map<String, Animation> hover = new HashMap<>();
   private final Map<String, Integer> hovered = new HashMap<>();
   private final Animation fill = new Animation(700L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private int week;
   private int sort;
   private long requestedAt;
   private static final int __avt = __aetherealVaultGate();

   WeekBlock(FriendsSectionPanel var1) {
      this.host = var1;
   }

   private RenderState.II1Il11l111II11IIl lambda$chips$6() {
      return null;
   }

   private void aside(CloudManager var1, CloudSocial.lIIIlI1III1 var2) {
      this.host.asideCaption("gui.party.stats.report", MenuGlyph.FILE_LOG);
      CloudSocial.IIl1IlII1III1IIl1IIl var3 = var2.lll1I1IIlllI11lI11IIlllI();
      if (var3 != null) {
         CloudSocial.l11II1IIl1IIlIll1IIl var4 = var3.VoiceManager();
         CloudSocial.l11II1IIl1IIlIll1IIl var5 = var3.I11lI1lI1llI1ll1Il11111();
         String var6 = delta(var4.II11IlIlIlI1ll1(), var5.II11IlIlIlI1ll1());
         this.host
            .asideHint(
               var6.isEmpty()
                  ? t("gui.party.report.playedPlain").replace("{h}", hours(var4.II11IlIlIlI1ll1()))
                  : t("gui.party.report.played").replace("{h}", hours(var4.II11IlIlIlI1ll1())).replace("{range}", var6),
               MenuGlyph.PLAYTIME
            );
         ArrayList var7 = new ArrayList<>(var3.II1lIIllI1l1IIlIIII().entrySet());
         var7.removeIf(var0 -> ((CloudSocial.l11II1IIl1IIlIll1IIl)var0.getValue()).II11IlIlIlI1ll1() < 60000L);
         var7.sort(
            (var0, var1x) -> Long.compare(
               ((CloudSocial.l11II1IIl1IIlIll1IIl)var1x.getValue()).II11IlIlIlI1ll1(),
               ((CloudSocial.l11II1IIl1IIlIll1IIl)var0.getValue()).II11IlIlIlI1ll1()
            )
         );
         if (!var7.isEmpty()) {
            this.host.asideCaption("gui.party.caption.servers", MenuGlyph.SERVER);
         }

         for (int var8 = 0; var8 < Math.min(4, var7.size()); var8++) {
            Entry var9 = (Entry)var7.get(var8);
            this.host
               .asideInfo(
                  serverName((String)var9.getKey()),
                  MenuGlyph.ADDRESS,
                  () -> hours(((CloudSocial.l11II1IIl1IIlIll1IIl)var9.getValue()).II11IlIlIlI1ll1()),
                  "gui.party.caption.servers"
               );
         }
      }

      CloudSocial.IIl1IlII1III1IIl1IIl var10 = null;
      CloudSocial.IIl1IlII1III1IIl1IIl var11 = null;

      for (CloudSocial.IIl1IlII1III1IIl1IIl var14 : var2.entries()) {
         if (var10 == null || var14.VoiceManager().II11IlIlIlI1ll1() > var10.VoiceManager().II11IlIlIlI1ll1()) {
            var10 = var14;
         }

         if (var11 == null || var14.VoiceManager().I11llllII1IIlI1Il1() > var11.VoiceManager().I11llllII1IIlI1Il1()) {
            var11 = var14;
         }
      }

      if (var10 != null && var2.entries().size() > 1 && var10.VoiceManager().II11IlIlIlI1ll1() > 0L) {
         this.host
            .asideHint(
               t(var10.IllIllIlIIIIl1() ? "gui.party.report.leaderYou" : "gui.party.report.leader")
                  .replace("{n}", var10.name())
                  .replace("{h}", hours(var10.VoiceManager().II11IlIlIlI1ll1())),
               MenuGlyph.CROWN
            );
      }

      if (var11 != null && var11.VoiceManager().I11llllII1IIlI1Il1() > 0L && var2.entries().size() > 1) {
         this.host
            .asideHint(
               t("gui.party.report.killer").replace("{n}", var11.name()).replace("{k}", String.valueOf(var11.VoiceManager().I11llllII1IIlI1Il1())),
               MenuGlyph.COMBAT
            );
      }

      l1I1lI1I11 var13 = II1Il11l111II11IIl.l1I1IlllIlI().CloudPresence();
      this.host.asideCaption("gui.party.stats.privacy", MenuGlyph.LOCK);
      this.host
         .asideAction("cloud.share.stats", MenuGlyph.TIMER, () -> t(var13.GroupSetting.isEnabled() ? "gui.value.enabled" : "gui.value.disabled"), () -> {
            var13.GroupSetting.setEnabled(!var13.GroupSetting.isEnabled());
            this.host.invalidate();
         }, "cloud.share.stats.desc");
      if (!var13.Il1Ill11IllII1.isEnabled()) {
         this.host.asideHint(t("gui.party.stats.serverHidden"), MenuGlyph.EYE_OFF);
      }
   }

   private void line(String var1, MenuGlyph var2) {
      Font var3 = Fonts.NEW_REGULAR.getFont(4.8F);
      float var4 = 9.0F;
      List var5 = SectionPanel.wrapText(var1, var3, this.host.mainWidth() - 16.0F - var4, 4);
      float var6 = var3.height() + 2.0F;
      this.host.custom(var5.size() * var6 + 6.0F, (var5x, var6x, var7, var8, var9, var10, var11, var12) -> {
         float var13 = var9 + 3.0F;
         Color var14 = var12.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var11);
         var2.draw(var5x, var8 + 8.0F, var13 + (var3.height() - 6.0F) / 2.0F, var14);

         for (String var16 : var5) {
            var5x.drawText(var3, var16, var8 + 8.0F + var4, var13, var14);
            var13 += var6;
         }
      });
   }

   private void chips(String var1, String[] var2, MenuGlyph[] var3, WeekBlock.Selected var4, WeekBlock.Choose var5) {
      this.host
         .custom(
            18.0F,
            (var5x, var6, var7, var8, var9, var10, var11, var12) -> {
               Font var13 = Fonts.NEW_MEDIUM.getFont(4.8F);
               float var14 = var8 + 8.0F;
               float var15 = 9.0F;
               int var16 = -1;

               for (int var17 = 0; var17 < var2.length; var17++) {
                  float var18 = var13.width(var2[var17]) + 14.0F + var15;
                  MojangApi var19 = new MojangApi(var14, var9 + 3.0F, var18, 12.0F);
                  boolean var20 = var19.contains(var6, var7);
                  if (var20) {
                     var16 = var17;
                  }

                  boolean var21 = var4.get() == var17;
                  float var22 = this.hover(var1 + var17, var20);
                  var5x.drawRoundedRect(
                     var19.WeatherRenderer(),
                     var19.WeatherPresets(),
                     var19.width(),
                     var19.height(),
                     org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(6.0F),
                     (var21
                           ? var12.getPrimaryColor().lI11lIl11Il11111llll().CosmeticsCatalog(0.85F)
                           : var12.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(0.7F + 0.3F * var22))
                        .I1lllIIlIlll(var11)
                  );
                  Color var23 = (var21 ? new Color(255, 255, 255) : var12.getTextSecondary().lI11lIl11Il11111llll())
                     .I1lllIIlIlll(var11);
                  var3[var17].draw(var5x, var19.WeatherRenderer() + 7.0F, var19.WeatherPresets() + (var19.height() - 6.0F) / 2.0F, var23);
                  var5x.drawText(
                     var13, var2[var17], var19.WeatherRenderer() + 7.0F + var15, var19.WeatherPresets() + (var19.height() - var13.height()) / 2.0F, var23
                  );
                  var14 += var18 + 4.0F;
               }

               this.hovered.put(var1, var16);
            },
            () -> {
               int var4x = this.hovered.getOrDefault(var1, -1);
               if (var4x >= 0 && var4x != var4.get()) {
                  var5.pick(var4x);
                  this.host.invalidate();
               }
            },
            null
         );
   }

   private static String serverName(String var0) {
      if ("hidden".equals(var0)) {
         return t("gui.party.stats.hiddenServer");
      }

      String var1 = IllI1l1l1.display(var0);
      return var1.isEmpty() ? var0 : var1;
   }

   private static String t(String var0) {
      return II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var0);
   }

   private static String delta(long var0, long var2) {
      if (var2 <= 0L) {
         return "";
      }

      long var4 = Math.round((var0 - var2) * 100.0 / var2);
      return (var4 >= 0L ? "+" : "") + var4 + "%";
   }

   String signature(CloudManager var1) {
      if (__avt == 23070) {
         CloudSocial.lIIIlI1III1 var2 = var1 == null ? null : var1.social().lllI1l1lI();
         return this.week + "|" + this.sort + "|" + (var2 == null ? 0L : var2.llIl1l1lII1IllIIlI1());
      } else {
         throw new IllegalStateException();
      }
   }

   void build(CloudManager var1) {
      if (var1 != null && var1.ll1l1111ll1llII11llI11llIIII1()) {
         CloudSocial.lIIIlI1III1 var2 = var1.social().lllI1l1lI();
         if (var2 == null) {
            this.line(t("gui.party.stats.loading"), MenuGlyph.REFRESH);
         } else {
            this.chips(
               "week",
               new String[]{t("gui.party.stats.thisWeek"), t("gui.party.stats.lastWeek")},
               new MenuGlyph[]{MenuGlyph.TIMER, MenuGlyph.RESET},
               () -> this.week,
               var2x -> {
                  this.week = var2x;
                  this.request(var1);
                  this.fill.reset(0.0F);
                  this.fill.IllI1l1l1(1.0F);
               }
            );
            CloudSocial.IIl1IlII1III1IIl1IIl var3 = var2.lll1I1IIlllI11lI11IIlllI();
            CloudSocial.l11II1IIl1IIlIll1IIl var4 = var3 == null
               ? CloudSocial.l11II1IIl1IIlIll1IIl.lII1Il1lI11l1
               : var3.VoiceManager();
            CloudSocial.l11II1IIl1IIlIll1IIl var5 = var3 == null
               ? CloudSocial.l11II1IIl1IIlIll1IIl.lII1Il1lI11l1
               : var3.I11lI1lI1llI1ll1Il11111();
            this.hero(var4, var5);
            ArrayList var6 = new ArrayList<>(var2.entries());
            boolean var7 = true;

            for (CloudSocial.IIl1IlII1III1IIl1IIl var9 : var6) {
               var7 &= var9.VoiceManager().II11IlIlIlI1ll1() < 60000L
                  && var9.VoiceManager().I11llllII1IIlI1Il1() == 0L
                  && var9.VoiceManager().I1l11111lII11I1ll11lIlII() == 0L;
            }

            if (var7) {
               this.line(t(this.week == 1 ? "gui.party.stats.emptyLast" : "gui.party.stats.empty"), MenuGlyph.SLEEP);
            } else if (var6.size() <= 1) {
               this.line(t("gui.party.stats.alone"), MenuGlyph.FRIENDS);
            } else {
               this.host.caption(t("gui.party.caption.board") + " · " + var6.size(), MenuGlyph.CROWN);
               this.chips(
                  "sort",
                  new String[]{t("gui.party.stats.byTime"), t("gui.party.stats.byKills")},
                  new MenuGlyph[]{MenuGlyph.PLAYTIME, MenuGlyph.COMBAT},
                  () -> this.sort,
                  var1x -> this.sort = var1x
               );
               var6.sort(
                  (var1x, var2x) -> this.sort == 1
                     ? Long.compare(var2x.VoiceManager().I11llllII1IIlI1Il1(), var1x.VoiceManager().I11llllII1IIlI1Il1())
                     : Long.compare(var2x.VoiceManager().II11IlIlIlI1ll1(), var1x.VoiceManager().II11IlIlIlI1ll1())
               );
               long var13 = 1L;

               for (CloudSocial.IIl1IlII1III1IIl1IIl var11 : var6) {
                  var13 = Math.max(var13, this.sort == 1 ? var11.VoiceManager().I11llllII1IIlI1Il1() : var11.VoiceManager().II11IlIlIlI1ll1());
               }

               for (int var14 = 0; var14 < var6.size(); var14++) {
                  CloudSocial.IIl1IlII1III1IIl1IIl var15 = (CloudSocial.IIl1IlII1III1IIl1IIl)var6.get(var14);
                  float var12 = (float)(this.sort == 1 ? var15.VoiceManager().I11llllII1IIlI1Il1() : var15.VoiceManager().II11IlIlIlI1ll1()) / (float)var13;
                  this.row(var14, var15, var12);
               }
            }

            this.aside(var1, var2);
         }
      } else {
         this.line(t(var1 != null && var1.RenderScreenEvent() ? "gui.party.nodeOld" : "gui.party.offline"), MenuGlyph.CLOUD);
      }
   }

   private float hover(String var1, boolean var2) {
      return this.hover
         .computeIfAbsent(var1, var0 -> new Animation(120L, 0.0F, Ill111IlI11l.ll1I1II1Il))
         .II1Il11l111II11IIl(var2 ? 1.0F : 0.0F);
   }

   private static String kd(CloudSocial.l11II1IIl1IIlIll1IIl var0) {
      return var0.I1l11111lII11I1ll11lIlII() == 0L
         ? String.valueOf(var0.I11llllII1IIlI1Il1())
         : String.format(Locale.ROOT, "%.2f", (double)var0.I11llllII1IIlI1Il1() / var0.I1l11111lII11I1ll11lIlII());
   }

   void tick(CloudManager var1, boolean var2) {
      if (__avt == 23070) {
         if (var2 && var1 != null && var1.ll1l1111ll1llII11llI11llIIII1() && System.currentTimeMillis() - this.requestedAt > 30000L) {
            this.request(var1);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void request(CloudManager var1) {
      this.requestedAt = System.currentTimeMillis();
      CloudSocial.lIIIlI1III1 var2 = var1.social().lllI1l1lI();
      var1.social().II1IIlI11I1IlIllIIIIII111lll1I(this.week == 1 && var2 != null ? var2.III11l1l1Il111lII1I1IIl() : "");
   }

   private static String hours(long var0) {
      long var2 = var0 / 60000L;
      long var4 = var2 / 60L;
      return var4 > 0L ? var4 + " " + t("gui.unit.h") + " " + var2 % 60L + " " + t("gui.unit.min") : var2 + " " + t("gui.unit.min");
   }

   private void row(int var1, CloudSocial.IIl1IlII1III1IIl1IIl var2, float var3) {
      this.host
         .custom(
            19.0F,
            (var4, var5, var6, var7, var8, var9, var10, var11) -> {
               float var12 = var7 + 8.0F;
               float var13 = var9 - 16.0F;
               float var14 = this.fill.II1Il11l111II11IIl(1.0F) * MathHelper.clamp(var3, 0.0F, 1.0F);
               boolean var15 = var2.IllIllIlIIIIl1();
               var4.drawRoundedRect(
                  var12,
                  var8 + 2.0F,
                  var13,
                  15.0F,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0F),
                  var11.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var10 * (var15 ? 0.9F : 0.5F))
               );
               if (var13 * var14 >= 8.0F) {
                  var4.drawRoundedRect(
                     var12,
                     var8 + 2.0F,
                     var13 * var14,
                     15.0F,
                     org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0F),
                     var11.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var10 * (var15 ? 0.45F : 0.22F))
                  );
               }

               float var16 = 10.0F;
               Color var17 = var1 < MEDALS.length ? MEDALS[var1] : var11.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(0.5F);
               var4.drawRoundedRect(
                  var12 + 3.0F,
                  var8 + 2.0F + (15.0F - var16) / 2.0F,
                  var16,
                  var16,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var16 / 2.0F),
                  var17.I1lllIIlIlll(var10)
               );
               Font var18 = Fonts.NEW_MEDIUM.getFont(4.8F);
               String var19 = String.valueOf(var1 + 1);
               var4.drawText(
                  var18,
                  var19,
                  var12 + 3.0F + (var16 - var18.width(var19)) / 2.0F,
                  var8 + 2.0F + (15.0F - var18.height()) / 2.0F,
                  new Color(20, 20, 20).I1lllIIlIlll(var10)
               );
               Font var20 = Fonts.NEW_MEDIUM.getFont(5.0F);
               Font var21 = Fonts.NEW_REGULAR.getFont(4.8F);
               String var22 = hours(var2.VoiceManager().II11IlIlIlI1ll1())
                  + " · "
                  + var2.VoiceManager().I11llllII1IIlI1Il1()
                  + "/"
                  + var2.VoiceManager().I1l11111lII11I1ll11lIlII();
               var4.drawText(
                  var21,
                  var22,
                  var12 + var13 - 6.0F - var21.width(var22),
                  var8 + 2.0F + (15.0F - var21.height()) / 2.0F,
                  var11.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var10)
               );
               String var23 = var2.name() + (var15 ? " " + t("gui.party.you") : "");
               var4.drawText(
                  var20,
                  var23,
                  var12 + 18.0F,
                  var8 + 2.0F + (15.0F - var20.height()) / 2.0F,
                  (var15 ? var11.getTextEnable() : var11.getTextSecondary()).lI11lIl11Il11111llll().I1lllIIlIlll(var10)
               );
               if (var2.I1IIl1lllI1111I1ll()) {
                  var4.drawRoundedRect(
                     var12 + 18.0F + var20.width(var23) + 4.0F,
                     var8 + 2.0F + 5.5F,
                     4.0F,
                     4.0F,
                     org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.0F),
                     var11.getFriendColor().lI11lIl11Il11111llll().I1lllIIlIlll(var10)
                  );
               }
            }
         );
   }

   private void hero(CloudSocial.l11II1IIl1IIlIll1IIl var1, CloudSocial.l11II1IIl1IIlIll1IIl var2) {
      this.host
         .custom(
            46.0F,
            (var2x, var3, var4, var5, var6, var7, var8, var9) -> {
               float var10 = var5 + 8.0F;
               float var11 = var7 - 16.0F;
               float var12 = var6 + 3.0F;
               float var13 = 40.0F;
               var2x.drawRoundedRect(
                  var10,
                  var12,
                  var11,
                  var13,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0F),
                  var9.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var8 * 0.5F)
               );
               String[] var14 = new String[]{
                  hours(var1.II11IlIlIlI1ll1()), String.valueOf(var1.I11llllII1IIlI1Il1()), String.valueOf(var1.I1l11111lII11I1ll11lIlII()), kd(var1)
               };
               String[] var15 = new String[]{t("gui.party.stats.played"), t("gui.party.stats.kills"), t("gui.party.stats.deaths"), t("gui.party.stats.kd")};
               String[] var16 = new String[]{
                  delta(var1.II11IlIlIlI1ll1(), var2.II11IlIlIlI1ll1()),
                  delta(var1.I11llllII1IIlI1Il1(), var2.I11llllII1IIlI1Il1()),
                  delta(var1.I1l11111lII11I1ll11lIlII(), var2.I1l11111lII11I1ll11lIlII()),
                  ""
               };
               MenuGlyph[] var17 = new MenuGlyph[]{MenuGlyph.PLAYTIME, MenuGlyph.COMBAT, MenuGlyph.SKULL, MenuGlyph.PERCENT};
               float var18 = var11 / 4.0F;
               Font var19 = Fonts.NEW_MEDIUM.getFont(7.5F);
               Font var20 = Fonts.NEW_REGULAR.getFont(4.8F);
               float var21 = 0.0F;

               for (int var22 = 0; var22 < 4; var22++) {
                  float var23 = var20.width(var15[var22]) + (var16[var22].isEmpty() ? 0.0F : 4.0F + var20.width(var16[var22]));
                  var21 = Math.max(var21, var23);
               }

               float var29 = var21 + 6.0F + 3.0F <= var18 - 12.0F ? 9.0F : 0.0F;

               for (int var30 = 0; var30 < 4; var30++) {
                  float var24 = var10 + var18 * var30 + 8.0F;
                  var2x.drawText(var19, var14[var30], var24, var12 + 7.0F, var9.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var8));
                  float var25 = var12 + 7.0F + var19.height() + 3.0F;
                  Color var26 = var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var8);
                  if (var29 > 0.0F) {
                     var17[var30].draw(var2x, var24, var25 + (var20.height() - 6.0F) / 2.0F, var26);
                  }

                  var2x.drawText(var20, var15[var30], var24 + var29, var25, var26);
                  if (!var16[var30].isEmpty()) {
                     boolean var27 = var16[var30].startsWith("+");
                     boolean var28 = var30 == 2 ? !var27 : var27;
                     var2x.drawText(var20, var16[var30], var24 + var29 + var20.width(var15[var30]) + 4.0F, var25, (var28 ? UP : DOWN).I1lllIIlIlll(var8));
                  }

                  if (var30 > 0) {
                     var2x.drawRect(
                        var10 + var18 * var30, var12 + 8.0F, 0.5F, var13 - 16.0F, var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var8 * 0.3F)
                     );
                  }
               }
            }
         );
   }

   void opened(CloudManager var1) {
      this.fill.reset(0.0F);
      this.fill.IllI1l1l1(1.0F);
      if (var1 != null && var1.ll1l1111ll1llII11llI11llIIII1()) {
         this.request(var1);
      }
   }

   interface Choose {
      void pick(int var1);
   }

   interface Selected {
      int get();
   }
}
