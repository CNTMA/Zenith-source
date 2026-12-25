package org.zenith.client.screens.nlgui.panel;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.zenith.Color;
import org.zenith.I1lIl1lIIl1l111lllIlIIlIIlI1;
import org.zenith.II11IlIlIlI1ll1;
import org.zenith.CloudManager;
import org.zenith.CloudPresence;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.CloudAvatarApi;
import org.zenith.Globals;
import org.zenith.CloudSocial;
import org.zenith.base.cloud.site.IllI1l1l1;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.render.CloudWaypoints;
import org.zenith.client.modules.impl.render.PartyMarks;
import org.zenith.client.screens.nlgui.HoverInfo;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.II1Il11l111II11IIl;
import org.zenith.utility.render.display.base.MojangApi;

final class PartyBlock implements Globals {
   private static final float INSET = 8.0F;
   private static final float HEADER = 24.0F;
   private static final float SMALL_CHIP = 16.0F;
   private static final float AVATAR = 14.0F;
   private static final float ITEM = 16.0F;
   private static final long DEATH_WINDOW_MS = 1800000L;
   private static final Color DANGER = new Color(-495247);
   private static final Color LEADER = new Color(-278748);
   private static final Color DEATH = new Color(-1096636);
   private final FriendsSectionPanel host;
   private final Map<String, Animation> hover = new HashMap<>();
   private final Map<String, Integer> hovered = new HashMap<>();
   private final Map<Long, Animation> avatarFade = new HashMap<>();
   private final Animation appear = new Animation(420L, 1.0F, Ill111IlI11l.ll1I1II1Il);
   private long member;
   private long mark;
   private long death;
   private boolean inviteOpen;
   private static final int __avt = __aetherealVaultGate();

   private void startCard(CloudManager var1, List<I1lIl1lIIl1l111lllIlIIlIIlI1> var2) {
      String var3 = "party:start";
      List var4 = var2.subList(0, Math.min(5, var2.size()));
      this.host
         .custom(
            36.0F,
            (var3x, var4x, var5, var6, var7, var8, var9, var10) -> {
               var9 *= this.appear.II1Il11l111II11IIl(1.0F);
               float var11 = var6 + 8.0F;
               float var12 = var8 - 16.0F;
               float var13 = var7 + 2.0F;
               float var14 = 32.0F;
               plate(var3x, var11, var13, var12, var14, 0.0F, var9, var10);
               var3x.drawRoundedRect(
                  var11, var13, var12, var14, II1Il11l111II11IIl.RenderScreenEvent(4.0F), var10.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var9 * 0.05F)
               );
               float var15 = 18.0F;
               float var16 = 4.0F;
               float var17 = var4.size() * (var15 + var16) - var16;
               float var18 = var11 + var12 - 8.0F - var17;
               int var19 = -1;

               for (int var20 = 0; var20 < var4.size(); var20++) {
                  I1lIl1lIIl1l111lllIlIIlIIlI1 var21 = (I1lIl1lIIl1l111lllIlIIlIIlI1)var4.get(var20);
                  float var22 = var18 + var20 * (var15 + var16);
                  float var23 = var13 + (var14 - var15) / 2.0F;
                  boolean var24 = new MojangApi(var22 - 1.0F, var23 - 1.0F, var15 + 2.0F, var15 + 2.0F).contains(var4x, var5);
                  if (var24) {
                     var19 = var20;
                     HoverInfo.request(var21.username(), t("gui.party.start.invite").replace("{n}", var21.username()));
                  }

                  float var25 = this.hover(var3 + var20, var24);
                  float var26 = var25 * 1.5F;
                  this.avatar(var3x, var21.username(), var21.uid(), var22, var23 - var26, var15, var9, var10);
                  float var27 = 7.0F;
                  var3x.drawRoundedRect(
                     var22 + var15 - var27 + 1.0F,
                     var23 + var15 - var27 + 1.0F - var26,
                     var27,
                     var27,
                     II1Il11l111II11IIl.RenderScreenEvent(var27 / 2.0F),
                     var10.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var9 * (0.75F + 0.25F * var25))
                  );
                  var3x.drawRect(
                     var22 + var15 - var27 / 2.0F + 1.0F - 0.5F,
                     var23 + var15 - var27 + 2.5F - var26,
                     1.0F,
                     var27 - 3.0F,
                     new Color(255, 255, 255).I1lllIIlIlll(var9)
                  );
                  var3x.drawRect(
                     var22 + var15 - var27 + 2.5F,
                     var23 + var15 - var27 / 2.0F + 1.0F - 0.5F - var26,
                     var27 - 3.0F,
                     1.0F,
                     new Color(255, 255, 255).I1lllIIlIlll(var9)
                  );
               }

               this.hovered.put(var3, var19);
               Font var29 = Fonts.NEW_MEDIUM.getFont(5.6F);
               Font var30 = Fonts.NEW_REGULAR.getFont(4.8F);
               float var31 = var11 + 8.0F;
               float var32 = var18 - 8.0F - var31;
               float var33 = var13 + (var14 - var29.height() - 3.0F - var30.height()) / 2.0F;
               float var34 = 10.0F;
               MenuGlyph.MULTIPLAYER
                  .draw(var3x, var31, var33 + (var29.height() - 6.0F) / 2.0F, var10.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var9));
               var3x.drawText(
                  var29,
                  fit(var29, t("gui.party.start.title"), var32 - var34),
                  var31 + var34,
                  var33,
                  var10.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var9)
               );
               var3x.drawText(
                  var30,
                  fit(var30, t("gui.party.start.note"), var32),
                  var31,
                  var33 + var29.height() + 3.0F,
                  var10.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var9)
               );
            },
            () -> {
               int var4x = this.hovered.getOrDefault(var3, -1);
               if (var4x >= 0 && var4x < var4.size()) {
                  I1lIl1lIIl1l111lllIlIIlIIlI1 var5 = (I1lIl1lIIl1l111lllIlIIlIIlI1)var4.get(var4x);
                  var1.social().lI1IlIl1I11II111l11l(var5.uid());
                  this.host.partyNotice(t("gui.friends.party.invited").replace("{n}", var5.username()));
                  this.host.invalidate();
               }
            },
            null
         );
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void deathRow(CloudManager var1, CloudSocial.II1Il11l111II11IIl var2) {
      String var3 = "party:death";
      boolean var4 = var2.uid() == var1.llIll1lIlIIlIlII() || var2.lIllIIIll11llIlll1ll1l() < 0L;
      this.host
         .custom(
            24.0F,
            (var5, var6, var7, var8, var9, var10, var11, var12) -> {
               var11 *= this.appear.II1Il11l111II11IIl(1.0F);
               float var13 = var8 + 8.0F;
               float var14 = var10 - 16.0F;
               MojangApi var15 = new MojangApi(var13, var9 + 3.0F, var14, 18.0F);
               boolean var16 = var15.contains(var6, var7);
               this.hovered.put(var3, var16 ? 0 : -1);
               float var17 = this.hover(var3, var16);
               var5.drawRoundedRect(
                  var15.WeatherRenderer(),
                  var15.WeatherPresets(),
                  var15.width(),
                  var15.height(),
                  II1Il11l111II11IIl.RenderScreenEvent(4.0F),
                  DEATH.I1lllIIlIlll(var11 * (0.08F + 0.08F * var17 + (this.death == var2.lIllIIIll11llIlll1ll1l() ? 0.08F : 0.0F)))
               );
               float var18 = 10.0F;
               var5.drawRoundedRect(
                  var15.WeatherRenderer() + 4.0F,
                  var15.WeatherPresets() + (var15.height() - var18) / 2.0F,
                  var18,
                  var18,
                  II1Il11l111II11IIl.RenderScreenEvent(var18 / 2.0F),
                  DEATH.I1lllIIlIlll(var11)
               );
               MenuGlyph.CLOSE
                  .draw(
                     var5,
                     var15.WeatherRenderer() + 4.0F + (var18 - 6.0F) / 2.0F,
                     var15.WeatherPresets() + (var15.height() - 6.0F) / 2.0F,
                     new Color(255, 255, 255).I1lllIIlIlll(var11)
                  );
               Font var19 = Fonts.NEW_MEDIUM.getFont(4.8F);
               Font var20 = Fonts.NEW_REGULAR.getFont(4.8F);
               String var21 = var2.IIlI1lIlI1I1l1I11l1lII1IIlI().size()
                  + " "
                  + t("gui.party.deaths.items")
                  + " · "
                  + (
                     sameWorld(var1, var2.server(), var2.dimension())
                        ? meters(distance(var2.ll1I1I1Il1l111l1I11Ill11I11l1(), var2.ll1II11l1lI1llI(), var2.l11I1l1l11l111IIl1()))
                        : IllI1l1l1.display(var2.server())
                  );
               float var22 = var20.width(var21);
               var5.drawText(
                  var20,
                  var21,
                  var15.WeatherRenderer() + var15.width() - 6.0F - var22,
                  var15.WeatherPresets() + (var15.height() - var20.height()) / 2.0F,
                  var12.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var11)
               );
               String var23 = (var4 ? t("gui.party.death.yours") : t("gui.party.death.mate").replace("{n}", var2.name())) + " · " + ago(var2.time());
               var5.drawText(
                  var19,
                  fit(var19, var23, var15.width() - 30.0F - var22),
                  var15.WeatherRenderer() + 18.0F,
                  var15.WeatherPresets() + (var15.height() - var19.height()) / 2.0F,
                  var12.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var11)
               );
               if (var16) {
                  HoverInfo.request(t("gui.party.death.row"), var2.l1l1Il1Il1l11II().isEmpty() ? t("gui.party.death.row.desc") : var2.l1l1Il1Il1l11II());
               }
            },
            () -> {
               if (this.hovered.getOrDefault(var3, -1) == 0) {
                  boolean var3x = this.death == var2.lIllIIIll11llIlll1ll1l();
                  this.clearSelection();
                  this.death = var3x ? 0L : var2.lIllIIIll11llIlll1ll1l();
                  this.host.partySelectionChanged();
                  this.host.invalidate();
               }
            },
            null
         );
   }

   private void pill(
      org.zenith.utility.render.display.base.Animation var1,
      String var2,
      MojangApi var3,
      String var4,
      boolean var5,
      boolean var6,
      float var7,
      ZenithStyle var8,
      Color var9,
      float var10
   ) {
      float var11 = this.hover(var2, var6);
      II1Il11l111II11IIl var12 = II1Il11l111II11IIl.RenderScreenEvent(var3.height() / 2.0F);
      if (var5) {
         var1.drawRoundedRect(
            var3.WeatherRenderer(),
            var3.WeatherPresets(),
            var3.width(),
            var3.height(),
            var12,
            var8.getPrimaryColor().lI11lIl11Il11111llll().CosmeticsCatalog(0.75F + var11 * 0.25F).I1lllIIlIlll(var7)
         );
      } else if (var9 != null) {
         var1.drawRoundedRect(
            var3.WeatherRenderer(),
            var3.WeatherPresets(),
            var3.width(),
            var3.height(),
            var12,
            var9.CosmeticsCatalog(0.1F + var11 * 0.2F).I1lllIIlIlll(var7)
         );
      } else {
         var1.drawRoundedRect(
            var3.WeatherRenderer(),
            var3.WeatherPresets(),
            var3.width(),
            var3.height(),
            var12,
            var8.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * (0.8F + var11 * 0.6F))
         );
      }

      Font var13 = Fonts.NEW_MEDIUM.getFont(5.0F);
      Color var14 = var5
         ? new Color(255, 255, 255).I1lllIIlIlll(var7)
         : (
            var9 != null
               ? var9.IllI1l1l1(new Color(255, 255, 255), var11 * 0.4F).I1lllIIlIlll(var7)
               : var8.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(var8.getTextEnable().lI11lIl11Il11111llll(), var11).I1lllIIlIlll(var7)
         );
      float var15 = var10 > 0.0F ? var3.WeatherRenderer() + var10 : var3.WeatherRenderer() + (var3.width() - var13.width(var4)) / 2.0F;
      var1.drawText(var13, var4, var15, var3.WeatherPresets() + (var3.height() - var13.height()) / 2.0F, var14);
   }

   private static String ago(long var0) {
      long var2 = Math.max(0L, (System.currentTimeMillis() - var0) / 1000L);
      if (var2 < 60L) {
         return t("gui.party.ago.now");
      } else if (var2 < 3600L) {
         return t("gui.party.ago.min").replace("{n}", String.valueOf(var2 / 60L));
      } else {
         return var2 < 86400L
            ? t("gui.party.ago.hour").replace("{n}", String.valueOf(var2 / 3600L))
            : t("gui.party.ago.day").replace("{n}", String.valueOf(var2 / 86400L));
      }
   }

   private void markChip(
      org.zenith.utility.render.display.base.Animation var1,
      CloudSocial.l1IIl11lI var2,
      MojangApi var3,
      Font var4,
      float var5,
      boolean var6,
      float var7,
      ZenithStyle var8
   ) {
      boolean var9 = PartyMarks.jn.llI1111ll1I1I11I1() == var2.lIllIIIll11llIlll1ll1l() || this.mark == var2.lIllIIIll11llIlll1ll1l();
      PartyMarks.l1I1IlllIlI var10 = PartyMarks.IlII11Il1lIllI1II(var2.I1IlII1l1II1lI());
      Color var11 = new Color(var2.color() == -1 ? var10.color() : var2.color());
      var1.drawRoundedRect(
         var3.WeatherRenderer(),
         var3.WeatherPresets(),
         var3.width(),
         var3.height(),
         II1Il11l111II11IIl.RenderScreenEvent(var3.height() / 2.0F),
         var8.getDisableActiveBg().lI11lIl11Il11111llll().IllI1l1l1(var11, var9 ? 0.3F : var5 * 0.15F).I1lllIIlIlll(var7 * 0.9F)
      );
      var1.drawRoundedRect(
         var3.WeatherRenderer() + 4.0F,
         var3.WeatherPresets() + (var3.height() - 6.0F) / 2.0F,
         6.0F,
         6.0F,
         II1Il11l111II11IIl.RenderScreenEvent(3.0F),
         var11.I1lllIIlIlll(var7)
      );
      String var12 = var2.name() + " · " + meters(distance(var2.ll1I1I1Il1l111l1I11Ill11I11l1(), var2.ll1II11l1lI1llI(), var2.l11I1l1l11l111IIl1()));
      var1.drawText(
         var4,
         fit(var4, var12, var3.width() - 19.0F),
         var3.WeatherRenderer() + 13.0F,
         var3.WeatherPresets() + (var3.height() - var4.height()) / 2.0F,
         var8.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(var8.getTextEnable().lI11lIl11Il11111llll(), var5).I1lllIIlIlll(var7)
      );
      if (var6) {
         HoverInfo.request(var2.name(), t("gui.party.mark.chip.desc"));
      }
   }

   void build(CloudManager var1) {
      if (var1 != null && var1.ll1l1111ll1llII11llI11llIIII1()) {
         CloudSocial var2 = var1.social();
         CloudSocial.Animation var3 = var2.MotorClaudeRotationConfig();
         if (var3 == null) {
            List var4 = this.invitable(var1, null);
            if (!var4.isEmpty()) {
               this.startCard(var1, var4);
            }
         } else {
            this.partyCard(var1, var3);
         }

         CloudSocial.II1Il11l111II11IIl var5 = this.recentDeath(var1);
         if (var5 != null) {
            this.deathRow(var1, var5);
         }
      }
   }

   String signature(CloudManager var1) {
      CloudSocial.II1Il11l111II11IIl var2 = this.recentDeath(var1);
      return this.inviteOpen + "|" + this.member + "|" + this.mark + "|" + this.death + "|" + (var2 == null ? 0L : var2.lIllIIIll11llIlll1ll1l());
   }

   private static String markHint() {
      int var0 = CloudWaypoints.ch.I11ll11I111llllIlI1II11l1lIl().getKeyCode();
      return var0 > 0 ? t("gui.party.marks.hint").replace("{k}", II11IlIlIlI1ll1.II1Il11l111II11IIl(CloudWaypoints.ch.I11ll11I111llllIlI1II11l1lIl())) : "";
   }

   private static void cross(
      org.zenith.utility.render.display.base.Animation var0, float var1, float var2, float var3, float var4, Color var5
   ) {
      var0.pushMatrix();
      var0.getMatrices().translate(var1, var2);
      var0.getMatrices().rotate((float)Math.toRadians(var4));
      var0.drawRect(-var3 / 2.0F, -0.5F, var3, 1.0F, var5);
      var0.drawRect(-0.5F, -var3 / 2.0F, 1.0F, var3, var5);
      var0.popMatrix();
   }

   boolean hasSelection() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return this.member != 0L || this.mark != 0L || this.death != 0L;
      }
   }

   private List<I1lIl1lIIl1l111lllIlIIlIIlI1> invitable(CloudManager var1, CloudSocial.Animation var2) {
      ArrayList var3 = new ArrayList();
      Iterator var4 = var1.state().l111lIIIIIll11lI1l1lI1llIII().iterator();

      while (true) {
         I1lIl1lIIl1l111lllIlIIlIIlI1 var5;
         while (true) {
            if (!var4.hasNext()) {
               var3.sort(
                  (var1x, var2x) -> Boolean.compare(var1.prefs().I1lll11Il1l1lIllIll(var2x.username()), var1.prefs().I1lll11Il1l1lIllIll(var1x.username()))
               );
               return var3;
            }

            var5 = (I1lIl1lIIl1l111lllIlIIlIIlI1)var4.next();
            if (!var1.prefs().CloudPresence(var5.username())) {
               if (var2 == null) {
                  break;
               }

               if (var2.I1l1llll1llIlIl1II11II(var5.uid()) == null) {
                  boolean var6 = false;

                  for (CloudSocial.IllI1l1l1 var8 : var2.I11IIll1llI1lI11Il1IllI1()) {
                     var6 |= var8.uid() == var5.uid();
                  }

                  if (!var6) {
                     break;
                  }
               }
            }
         }

         var3.add(var5);
      }
   }

   private static String meters(double var0) {
      if (var0 < 0.0) {
         return "—";
      } else {
         return var0 >= 1000.0 ? String.format(Locale.ROOT, "%.1f", var0 / 1000.0) + " " + t("gui.unit.km") : Math.round(var0) + " " + t("gui.unit.meter");
      }
   }

   private static void plate(
      org.zenith.utility.render.display.base.Animation var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      ZenithStyle var7
   ) {
      var0.drawRoundedRect(
         var1,
         var2,
         var3,
         var4,
         II1Il11l111II11IIl.RenderScreenEvent(4.0F),
         var7.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var6 * (0.5F + 0.25F * var5))
      );
   }

   private void memberPill(
      org.zenith.utility.render.display.base.Animation var1,
      CloudManager var2,
      CloudSocial.Animation var3,
      CloudSocial.I1lIIII1III1lIlIl1l var4,
      MojangApi var5,
      float var6,
      boolean var7,
      float var8,
      ZenithStyle var9
   ) {
      boolean var10 = this.member == var4.uid() || var4.username().equals(this.host.selectedFriendName());
      float var11 = var4.I1IIl1lllI1111I1ll() ? 1.0F : 0.5F;
      var1.drawRoundedRect(
         var5.WeatherRenderer(),
         var5.WeatherPresets(),
         var5.width(),
         var5.height(),
         II1Il11l111II11IIl.RenderScreenEvent(var5.height() / 2.0F),
         var9.getDisableActiveBg()
            .lI11lIl11Il11111llll()
            .IllI1l1l1(var9.getPrimaryColor().lI11lIl11Il11111llll(), var10 ? 0.3F : var6 * 0.12F)
            .I1lllIIlIlll(var8 * (0.85F + 0.15F * var6))
      );
      I1lIl1lIIl1l111lllIlIIlIIlI1 var12 = var4.I1IIl1lllI1111I1ll() ? var2.state().I1lIl1lIIl1l111lllIlIIlIIlI1(var4.uid()) : null;
      II11IlIlIlI1ll1 var13 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().I1lIl1lIIl1l111lllIlIIlIIlI1();
      boolean var14 = var13 != null && var13.lIIl111Ill11lIlI11IlIl1lIIIl().llI1l111111I1lll1IIl11lllIIl1(var4.uid());
      float var15 = 12.0F;
      float var16 = var5.WeatherRenderer() + 3.0F;
      float var17 = var5.WeatherPresets() + (var5.height() - var15) / 2.0F;
      if (var14) {
         var1.drawRoundedRect(
            var16 - 1.5F,
            var17 - 1.5F,
            var15 + 3.0F,
            var15 + 3.0F,
            II1Il11l111II11IIl.RenderScreenEvent((var15 + 3.0F) / 2.0F),
            var9.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var8)
         );
      }

      this.avatar(var1, var4.username(), var4.uid(), var16, var17, var15, var8 * var11, var9);
      String var18 = var2.social().IIl1IlII1III1IIl1IIl(var4.uid()).l1II1IlIlIlIlI11I1();
      float var19 = 3.5F;
      var1.drawRoundedRect(
         var16 + var15 - var19 + 1.0F,
         var17 + var15 - var19 + 1.0F,
         var19,
         var19,
         II1Il11l111II11IIl.RenderScreenEvent(var19 / 2.0F),
         (var4.I1IIl1lllI1111I1ll() ? CloudPresence.lI1lIIlIIll1(var18) : var9.getTextTertiary().lI11lIl11Il11111llll()).I1lllIIlIlll(var8)
      );
      Font var20 = Fonts.NEW_MEDIUM.getFont(4.8F);
      Font var21 = Fonts.NEW_REGULAR.getFont(4.7F);
      float var22 = var16 + var15 + 4.0F;
      float var23 = var5.WeatherPresets() + (var5.height() - var20.height()) / 2.0F - (var12 != null ? 1.0F : 0.0F);
      Color var24 = var3.SkullItemFilter(var4.uid()) ? LEADER : var9.getTextEnable().lI11lIl11Il11111llll();
      var1.drawText(var20, var4.username(), var22, var23, var24.I1lllIIlIlll(var8 * var11));
      String var25 = var12 != null ? where(var2, var12) : (var4.I1IIl1lllI1111I1ll() ? "" : t("hud.party.offline"));
      if (!var25.isEmpty()) {
         var1.drawText(
            var21,
            var25,
            var5.WeatherRenderer() + var5.width() - 7.0F - var21.width(var25),
            var5.WeatherPresets() + (var5.height() - var21.height()) / 2.0F - (var12 != null ? 1.0F : 0.0F),
            var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var8)
         );
      }

      if (var12 != null) {
         float var26 = var22;
         float var27 = var5.WeatherRenderer() + var5.width() - 7.0F - var26;
         float var28 = MathHelper.clamp(var12.I111II1l11() / Math.max(1.0F, var12.l1Illl1lllllll1l1l1l1IlI11l1()), 0.0F, 1.0F);
         float var29 = var5.WeatherPresets() + var5.height() - 4.5F;
         var1.drawRoundedRect(
            var26, var29, var27, 1.5F, II1Il11l111II11IIl.RenderScreenEvent(0.75F), var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var8 * 0.25F)
         );
         var1.drawRoundedRect(var26, var29, var27 * var28, 1.5F, II1Il11l111II11IIl.RenderScreenEvent(0.75F), DANGER.I1lllIIlIlll(var8));
      }

      if (var7) {
         String var30 = var4.I1IIl1lllI1111I1ll()
            ? CloudPresence.l1I1IlllIlI(var2.social().IIl1IlII1III1IIl1IIl(var4.uid()))
            : t("gui.friends.status.offline");
         HoverInfo.request(var4.username() + (var3.SkullItemFilter(var4.uid()) ? " · " + t("gui.party.role.leader") : ""), var30);
      }
   }

   void buildAside(CloudManager var1) {
      if (var1 != null) {
         CloudSocial var2 = var1.social();
         if (this.member != 0L) {
            CloudSocial.Animation var8 = var2.MotorClaudeRotationConfig();
            CloudSocial.I1lIIII1III1lIlIl1l var11 = var8 == null ? null : var8.I1l1llll1llIlIl1II11II(this.member);
            if (var11 == null) {
               this.member = 0L;
            } else {
               I1lIl1lIIl1l111lllIlIIlIIlI1 var14 = var11.I1IIl1lllI1111I1ll() ? var1.state().I1lIl1lIIl1l111lllIlIIlIIlI1(var11.uid()) : null;
               this.host.asideCaption(var11.username(), MenuGlyph.PROFILE);
               this.host
                  .asideInfo(
                     "gui.friends.status",
                     MenuGlyph.NETWORK,
                     () -> !var11.I1IIl1lllI1111I1ll()
                        ? t("gui.friends.status.offline")
                        : CloudPresence.l1I1IlllIlI(var2.IIl1IlII1III1IIl1IIl(var11.uid())),
                     "gui.friends.presence.desc"
                  );
               if (var14 != null) {
                  this.host.asideInfo("gui.friends.playingOn", MenuGlyph.SERVER, () -> {
                     String var3x = IllI1l1l1.lIll1Il1lll111l11l1I1llllI(var14.server(), var2.IIl1IlII1III1IIl1IIl(var11.uid()).mode());
                     return var3x.isEmpty() ? "-" : var3x;
                  }, "gui.friends.playingOn.desc");
                  this.host
                     .asideInfo(
                        "gui.friends.health",
                        MenuGlyph.HEART,
                        () -> Math.round(var14.I111II1l11() + var14.IIlI1IIllllIIIl()) + " / " + Math.round(var14.l1Illl1lllllll1l1l1l1IlI11l1()),
                        "gui.party.hp.desc"
                     );
                  if (var14.I1lIIII1III1lIlIl1l(var1.IllllI1lIIIIl1I1lll111(), var1.IIIlIIllI1I1lI111I11lIl1lIIl())) {
                     this.host
                        .asideInfo(
                           "gui.friends.distance",
                           MenuGlyph.DISTANCE,
                           () -> meters(distance(var14.ll1I1I1Il1l111l1I11Ill11I11l1(), var14.ll1II11l1lI1llI(), var14.l11I1l1l11l111IIl1())),
                           "gui.friends.distance.desc"
                        );
                  }
               }

               this.host.asideInfo("gui.friends.mcName", MenuGlyph.ACCOUNTS, var11::CosmeticsCatalog, "gui.friends.mcName.desc");
               this.host.asideHint(t("gui.party.notFriend"), MenuGlyph.FRIENDS);
               this.leaderActions(var1, var11.uid());
            }
         } else if (this.mark != 0L) {
            CloudSocial.l1IIl11lI var7 = null;

            for (CloudSocial.l1IIl11lI var12 : var2.IIlIIIIl1llI()) {
               if (var12.lIllIIIll11llIlll1ll1l() == this.mark) {
                  var7 = var12;
               }
            }

            if (var7 == null) {
               this.mark = 0L;
            } else {
               CloudSocial.l1IIl11lI var10 = var7;
               this.host.asideCaption(var10.name(), MenuGlyph.PIN);
               this.host
                  .asideInfo(
                     "gui.party.mark.coords",
                     MenuGlyph.COMPASS,
                     () -> coords(var10.ll1I1I1Il1l111l1I11Ill11I11l1(), var10.ll1II11l1lI1llI(), var10.l11I1l1l11l111IIl1()),
                     "gui.party.mark.coords.desc"
                  );
               this.host.asideInfo("gui.party.mark.dim", MenuGlyph.WORLD, () -> dimension(var10.dimension()), "gui.party.mark.dim.desc");
               this.host.asideInfo("gui.party.mark.author", MenuGlyph.PROFILE, var10::I1lIlIIIII11IllIl, "gui.party.mark.author.desc");
               this.host.asideInfo("gui.party.mark.time", MenuGlyph.TIMER, () -> ago(var10.time()), "gui.party.mark.time.desc");
               boolean var13 = PartyMarks.jn.llI1111ll1I1I11I1() == var10.lIllIIIll11llIlll1ll1l();
               this.host.asideAction(var13 ? "gui.party.unfocus" : "gui.party.focus", MenuGlyph.GPS, () -> "", () -> {
                  if (PartyMarks.jn.llI1111ll1I1I11I1() == var10.lIllIIIll11llIlll1ll1l()) {
                     PartyMarks.jn.clearFocus();
                  } else {
                     PartyMarks.jn.I1llIIIll1Il1l1lIlII1lIIl(var10.lIllIIIll11llIlll1ll1l());
                  }

                  this.host.invalidate();
               }, "gui.party.focus.desc");
               this.host.asideAction("gui.party.copyCoords", MenuGlyph.COPY, () -> "", () -> {
                  copy(coords(var10.ll1I1I1Il1l111l1I11Ill11I11l1(), var10.ll1II11l1lI1llI(), var10.l11I1l1l11l111IIl1()));
                  this.host.partyNotice(t("gui.friends.copied"));
               }, "gui.party.copyCoords.desc");
               CloudSocial.Animation var6 = var2.MotorClaudeRotationConfig();
               if (var10.I1llI11ll1() == var1.llIll1lIlIIlIlII() || var6 != null && var6.SkullItemFilter(var1.llIll1lIlIIlIlII())) {
                  this.host.asideAction("gui.party.removeMark", MenuGlyph.CLOSE, () -> "", () -> {
                     var2.ItemFilter(var10.lIllIIIll11llIlll1ll1l());
                     this.mark = 0L;
                     this.host.invalidate();
                  }, "gui.party.removeMark.desc");
               }
            }
         } else {
            if (this.death != 0L) {
               CloudSocial.II1Il11l111II11IIl var3 = var2.lIIIlI1III1(this.death);
               if (var3 == null) {
                  this.death = 0L;
                  return;
               }

               boolean var4 = var3.uid() == var1.llIll1lIlIIlIlII() || var3.lIllIIIll11llIlll1ll1l() < 0L;
               this.host.asideCaption(var4 ? t("cloud.death.mine") : var3.name(), MenuGlyph.SKULL);
               this.host
                  .asideInfo(
                     "gui.party.death.cause",
                     MenuGlyph.CRIT,
                     () -> var3.l1l1Il1Il1l11II().isEmpty() ? "-" : var3.l1l1Il1Il1l11II(),
                     "gui.party.death.cause.desc"
                  );
               this.host.asideInfo("gui.party.death.when", MenuGlyph.TIMER, () -> ago(var3.time()), "gui.party.death.when.desc");
               this.host
                  .asideInfo(
                     "gui.party.mark.coords",
                     MenuGlyph.COMPASS,
                     () -> coords(var3.ll1I1I1Il1l111l1I11Ill11I11l1(), var3.ll1II11l1lI1llI(), var3.l11I1l1l11l111IIl1()),
                     "gui.party.mark.coords.desc"
                  );
               this.host
                  .asideInfo(
                     "gui.party.mark.server",
                     MenuGlyph.SERVER,
                     () -> IllI1l1l1.display(var3.server()) + " · " + dimension(var3.dimension()),
                     "gui.party.mark.server.desc"
                  );
               if (!var3.IIlI1lIlI1I1l1I11l1lII1IIlI().isEmpty()) {
                  this.host.asideCaption(t("gui.party.death.loot") + " · " + var3.IIlI1lIlI1I1l1I11l1lII1IIlI().size(), MenuGlyph.STORAGE);
                  this.itemGrid(var3.IIlI1lIlI1I1l1I11l1lII1IIlI());
               }

               boolean var5 = PartyMarks.jn.I1l1l1IIl1l11lII1111() == var3.lIllIIIll11llIlll1ll1l();
               this.host.asideAction(var5 ? "gui.party.unfocus" : "gui.party.focus", MenuGlyph.GPS, () -> "", () -> {
                  if (PartyMarks.jn.I1l1l1IIl1l11lII1111() == var3.lIllIIIll11llIlll1ll1l()) {
                     PartyMarks.jn.clearFocus();
                  } else {
                     PartyMarks.jn.ll11l1I1l1II(var3.lIllIIIll11llIlll1ll1l());
                  }

                  this.host.invalidate();
               }, "gui.party.focus.desc");
               this.host.asideAction("gui.party.copyCoords", MenuGlyph.COPY, () -> "", () -> {
                  copy(coords(var3.ll1I1I1Il1l111l1I11Ill11I11l1(), var3.ll1II11l1lI1llI(), var3.l11I1l1l11l111IIl1()));
                  this.host.partyNotice(t("gui.friends.copied"));
               }, "gui.party.copyCoords.desc");
               this.host.asideAction("gui.party.forgetDeath", MenuGlyph.CLOSE, () -> "", () -> {
                  var2.Illll1l1l1Il(var3.lIllIIIll11llIlll1ll1l());
                  this.death = 0L;
                  this.host.invalidate();
               }, "gui.party.forgetDeath.desc");
            }
         }
      }
   }

   PartyBlock(FriendsSectionPanel var1) {
      this.host = var1;
   }

   private static String coords(double var0, double var2, double var4) {
      return (int)Math.floor(var0) + " " + (int)Math.floor(var2) + " " + (int)Math.floor(var4);
   }

   private static String t(String var0) {
      return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var0);
   }

   void leaderActions(CloudManager var1, long var2) {
      CloudSocial.Animation var4 = var1.social().MotorClaudeRotationConfig();
      if (var4 != null && var4.I1l1llll1llIlIl1II11II(var2) != null && var2 != var1.llIll1lIlIIlIlII()) {
         this.host.asideCaption("gui.party.aside.caption", MenuGlyph.MULTIPLAYER);
         if (var4.SkullItemFilter(var1.llIll1lIlIIlIlII())) {
            this.host.asideAction("gui.party.promote", MenuGlyph.CROWN, () -> "", () -> {
               var1.social().l11IllI1I11(var2);
               this.host.invalidate();
            }, "gui.party.promote.desc");
            this.host.asideAction("gui.party.kick", MenuGlyph.CLOSE, () -> "", () -> {
               var1.social().l1IIIIl1lII1IlIIIll1(var2);
               this.member = 0L;
               this.host.invalidate();
            }, "gui.party.kick.desc");
         } else {
            this.host
               .asideInfo(
                  "gui.party.role",
                  MenuGlyph.ROLE,
                  () -> t(var4.SkullItemFilter(var2) ? "gui.party.role.leader" : "gui.party.role.member"),
                  "gui.party.role.desc"
               );
         }
      }
   }

   private static double distance(double var0, double var2, double var4) {
      if (GC.player == null) {
         return -1.0;
      }

      double var6 = var0 - GC.player.getX();
      double var8 = var2 - GC.player.getY();
      double var10 = var4 - GC.player.getZ();
      return Math.sqrt(var6 * var6 + var8 * var8 + var10 * var10);
   }

   private void invitedPill(
      org.zenith.utility.render.display.base.Animation var1,
      CloudManager var2,
      CloudSocial.IllI1l1l1 var3,
      MojangApi var4,
      float var5,
      ZenithStyle var6
   ) {
      String var7 = var3.name().isEmpty() ? var2.social().IIIlll111l111(var3.uid()) : var3.name();
      float var8 = 0.55F + 0.45F * (float)Math.sin(System.currentTimeMillis() / 380.0);
      var1.drawRoundedRect(
         var4.WeatherRenderer(),
         var4.WeatherPresets(),
         var4.width(),
         var4.height(),
         II1Il11l111II11IIl.RenderScreenEvent(var4.height() / 2.0F),
         var6.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var5 * 0.5F)
      );
      var1.drawRoundedBorder(
         var4.WeatherRenderer(),
         var4.WeatherPresets(),
         var4.width(),
         var4.height(),
         0.5F,
         II1Il11l111II11IIl.RenderScreenEvent(var4.height() / 2.0F),
         var6.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var5 * 0.5F * var8)
      );
      float var9 = 12.0F;
      this.avatar(var1, var7, var3.uid(), var4.WeatherRenderer() + 3.0F, var4.WeatherPresets() + (var4.height() - var9) / 2.0F, var9, var5 * 0.5F, var6);
      Font var10 = Fonts.NEW_MEDIUM.getFont(4.8F);
      Font var11 = Fonts.NEW_REGULAR.getFont(4.7F);
      var1.drawText(
         var10,
         var7,
         var4.WeatherRenderer() + 3.0F + var9 + 4.0F,
         var4.WeatherPresets() + (var4.height() - var10.height()) / 2.0F,
         var6.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var5 * 0.8F)
      );
      var1.drawText(
         var11,
         "…",
         var4.WeatherRenderer() + var4.width() - 7.0F - var11.width("…"),
         var4.WeatherPresets() + (var4.height() - var11.height()) / 2.0F,
         var6.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var5 * var8)
      );
   }

   private void itemGrid(List<CloudSocial.l1I1IlllIlI> var1) {
      float var2 = this.host.asideWidth() - 16.0F;
      int var3 = Math.max(1, (int)((var2 + 2.0F) / 19.0F));
      int var4 = (var1.size() + var3 - 1) / var3;
      ArrayList var5 = new ArrayList(var1.size());

      for (CloudSocial.l1I1IlllIlI var7 : var1) {
         Identifier var8 = Identifier.tryParse(var7.RotationManager());
         ItemStack var9 = var8 == null ? ItemStack.EMPTY : new ItemStack((ItemConvertible)Registries.ITEM.get(var8), Math.max(1, var7.count()));
         if (!var9.isEmpty() && var9.isDamageable()) {
            var9.setDamage(Math.min(var7.IlI1111II1l1lI(), var9.getMaxDamage()));
         }

         if (!var9.isEmpty() && var7.Il11II1lIl1II1l1IIlI()) {
            var9.set(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, true);
         }

         var5.add(var9);
      }

      this.host
         .asideCustom(
            var4 * 19.0F + 4.0F,
            (var2x, var3x, var4x, var5x, var6, var7x, var8x, var9x) -> {
               for (int var10 = 0; var10 < var5.size(); var10++) {
                  float var11 = var5x + 8.0F + var10 % var3 * 19.0F;
                  float var12 = var6 + 2.0F + var10 / var3 * 19.0F;
                  var2x.drawRoundedRect(
                     var11 - 1.0F,
                     var12 - 1.0F,
                     18.0F,
                     18.0F,
                     II1Il11l111II11IIl.RenderScreenEvent(3.0F),
                     var9x.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var8x * 0.6F)
                  );
                  ItemStack var13 = (ItemStack)var5.get(var10);
                  if (!var13.isEmpty()) {
                     var2x.getMatrices().pushMatrix();
                     var2x.getMatrices().translate(var11, var12);
                     var2x.drawItem(var13, 0, 0);
                     var2x.drawItemBar(var13, 0, 0);
                     if (var13.getCount() > 1) {
                        Font var14 = Fonts.NEW_MEDIUM.getFont(5.0F);
                        String var15 = String.valueOf(var13.getCount());
                        var2x.drawText(
                           var14, var15, 16.0F - var14.width(var15), 16.0F - var14.height(), new Color(255, 255, 255).I1lllIIlIlll(var8x)
                        );
                     }

                     var2x.getMatrices().popMatrix();
                     if (new MojangApi(var11, var12, 16.0F, 16.0F).contains(var3x, var4x)) {
                        HoverInfo.request(var13.getName().getString(), var13.getCount() + " ×");
                     }
                  }
               }
            }
         );
   }

   private static void copy(String var0) {
      if (GC.keyboard != null) {
         GC.keyboard.setClipboard(var0);
      }
   }

   private static String fit(Font var0, String var1, float var2) {
      if (!(var2 <= 0.0F) && var1 != null) {
         if (var0.width(var1) <= var2) {
            return var1;
         }

         int var3 = var1.length();

         while (var3 > 0 && var0.width(var1.substring(0, var3) + "…") > var2) {
            var3--;
         }

         return var3 == 0 ? "" : var1.substring(0, var3) + "…";
      } else {
         return "";
      }
   }

   private static String where(CloudManager var0, I1lIl1lIIl1l111lllIlIIlIIlI1 var1) {
      if (var1.I1lIIII1III1lIlIl1l(var0.IllllI1lIIIIl1I1lll111(), var0.IIIlIIllI1I1lI111I11lIl1lIIl())) {
         return meters(distance(var1.ll1I1I1Il1l111l1I11Ill11I11l1(), var1.ll1II11l1lI1llI(), var1.l11I1l1l11l111IIl1()));
      }

      String var2 = var1.server();
      if (var2.isEmpty()) {
         return t("cloud.presence.menu");
      }

      String var3 = IllI1l1l1.display(var2);
      return var3.length() > 12 ? var3.substring(0, 12) : var3;
   }

   private static boolean sameWorld(CloudManager var0, String var1, String var2) {
      return GC.player != null && var1.equals(var0.IllllI1lIIIIl1I1lll111()) && var2.equals(var0.IIIlIIllI1I1lI111I11lIl1lIIl());
   }

   private static void diamond(
      org.zenith.utility.render.display.base.Animation var0, float var1, float var2, float var3, Color var4
   ) {
      var0.pushMatrix();
      var0.getMatrices().translate(var1, var2);
      var0.getMatrices().rotate((float)Math.toRadians(45.0));
      var0.drawRect(-var3 / 2.0F, -var3 / 2.0F, var3, var3, var4);
      var0.popMatrix();
   }

   private void avatar(
      org.zenith.utility.render.display.base.Animation var1,
      String var2,
      long var3,
      float var5,
      float var6,
      float var7,
      float var8,
      ZenithStyle var9
   ) {
      Identifier var10 = var3 > 0L ? CloudAvatarApi.get(Long.toString(var3)) : null;
      II1Il11l111II11IIl var11 = II1Il11l111II11IIl.RenderScreenEvent(var7 / 2.0F);
      if (var10 != null) {
         float var14 = this.avatarFade
            .computeIfAbsent(var3, var0 -> new Animation(220L, 0.0F, Ill111IlI11l.ll1I1II1Il))
            .II1Il11l111II11IIl(1.0F);
         var1.drawRoundedTexture(var10, var5, var6, var7, var7, var11, Color.Sa.I1lllIIlIlll(var8 * var14));
      } else {
         var1.drawRoundedRect(var5, var6, var7, var7, var11, var9.getSurfaceEnableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var8 * 2.4F));
         String var12 = var2 != null && !var2.isEmpty() ? var2.substring(0, 1).toUpperCase(Locale.ROOT) : "?";
         Font var13 = Fonts.NEW_MEDIUM.getFont(var7 * 0.5F);
         var1.drawText(
            var13,
            var12,
            var5 + (var7 - var13.width(var12)) / 2.0F,
            var6 + (var7 - var13.height()) / 2.0F,
            var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var8)
         );
      }
   }

   private CloudSocial.II1Il11l111II11IIl recentDeath(CloudManager var1) {
      if (var1 == null) {
         return null;
      }

      long var2 = System.currentTimeMillis() - 1800000L;

      for (CloudSocial.II1Il11l111II11IIl var5 : var1.social().TokenRotationConfig()) {
         if (var5.time() >= var2) {
            return var5;
         }
      }

      return null;
   }

   private void toggleVoice() {
      II11IlIlIlI1ll1 var1 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().I1lIl1lIIl1l111lllIlIIlIIlI1();
      if (var1 != null) {
         boolean var2 = var1.isEnabled() && var1.defaultChannel.getIndex() == 1;
         if (!var1.isEnabled()) {
            var1.setEnabled(true);
         }

         var1.defaultChannel.getValues().get(var2 ? 0 : 1).IIllI1lIlI11II1IllI();
         this.host.partyNotice(t(var2 ? "gui.party.voice.nowNear" : "gui.party.voice.nowParty"));
      }
   }

   void clearSelection() {
      if (__avt == 23070) {
         this.member = 0L;
         this.mark = 0L;
         this.death = 0L;
      } else {
         throw new IllegalStateException();
      }
   }

   private float hover(String var1, boolean var2) {
      return this.hover
         .computeIfAbsent(var1, var0 -> new Animation(120L, 0.0F, Ill111IlI11l.ll1I1II1Il))
         .II1Il11l111II11IIl(var2 ? 1.0F : 0.0F);
   }

   private static String dimension(String var0) {
      return switch (var0) {
         case "minecraft:overworld" -> t("gui.party.dim.overworld");
         case "minecraft:the_nether" -> t("gui.party.dim.nether");
         case "minecraft:the_end" -> t("gui.party.dim.end");
         default -> var0.contains(":") ? var0.substring(var0.indexOf(58) + 1) : var0;
      };
   }

   private void partyCard(CloudManager var1, CloudSocial.Animation var2) {
      Font var3 = Fonts.NEW_MEDIUM.getFont(4.8F);
      Font var4 = Fonts.NEW_REGULAR.getFont(4.7F);
      float var5 = this.host.mainWidth() - 16.0F;
      float var6 = 7.0F;
      float var7 = var5 - var6 * 2.0F;
      ArrayList var8 = new ArrayList();
      ArrayList var9 = new ArrayList();

      for (CloudSocial.I1lIIII1III1lIlIl1l var11 : var2.ll11IIll1l11l1l1111I1()) {
         if (var11.uid() != var1.llIll1lIlIIlIlII()) {
            var9.add(var11);
         }
      }

      var9.sort((var0, var1x) -> Boolean.compare(var1x.I1IIl1lllI1111I1ll(), var0.I1IIl1lllI1111I1ll()));
      float var25 = 0.0F;
      float var31 = 20.0F;
      float var12 = 4.0F;
      float var13 = 18.0F;
      float var14 = var4.width("9999 м") + 6.0F;

      for (CloudSocial.I1lIIII1III1lIlIl1l var16 : var9) {
         float var17 = 20.0F + var3.width(var16.username()) + 4.0F + var14;
         if (var25 > 0.0F && var25 + var17 > var7) {
            var25 = 0.0F;
            var31 += var13 + var12;
         }

         var8.add(new PartyBlock.Item(PartyBlock.Kind.MEMBER, new MojangApi(var25, var31, var17, var13), var16));
         var25 += var17 + var12;
      }

      for (CloudSocial.IllI1l1l1 var40 : var2.I11IIll1llI1lI11Il1IllI1()) {
         String var43 = var40.name().isEmpty() ? var1.social().IIIlll111l111(var40.uid()) : var40.name();
         float var18 = 20.0F + var3.width(var43) + 4.0F + var4.width("…") + 6.0F;
         if (var25 > 0.0F && var25 + var18 > var7) {
            var25 = 0.0F;
            var31 += var13 + var12;
         }

         var8.add(new PartyBlock.Item(PartyBlock.Kind.INVITED, new MojangApi(var25, var31, var18, var13), var40));
         var25 += var18 + var12;
      }

      if (var2.ll11IIll1l11l1l1111I1().size() < 6) {
         if (var9.isEmpty() && var2.I11IIll1llI1lI11Il1IllI1().isEmpty()) {
            float var37 = 18.0F + var3.width(t("gui.party.chip.inviteFriends")) + 8.0F;
            var8.add(new PartyBlock.Item(PartyBlock.Kind.INVITE_ALL, new MojangApi(var25, var31, var37, var13), null));
            var25 += var37 + var12;
         } else {
            if (var25 > 0.0F && var25 + var13 > var7) {
               var25 = 0.0F;
               var31 += var13 + var12;
            }

            var8.add(new PartyBlock.Item(PartyBlock.Kind.PLUS, new MojangApi(var25, var31, var13, var13), null));
            var25 += var13 + var12;
         }
      }

      var31 += var13;
      if (this.inviteOpen) {
         List var38 = this.invitable(var1, var2);
         var31 += 5.0F;
         var25 = 0.0F;
         if (var38.isEmpty()) {
            var8.add(new PartyBlock.Item(PartyBlock.Kind.HINT, new MojangApi(0.0F, var31, var7, 14.0F), t("gui.party.noFriendsOnline")));
            var31 += 14.0F;
         } else {
            for (I1lIl1lIIl1l111lllIlIIlIIlI1 var44 : var38) {
               float var46 = 17.0F + var3.width(var44.username()) + 12.0F;
               if (var25 > 0.0F && var25 + var46 > var7) {
                  var25 = 0.0F;
                  var31 += 16.0F + var12;
               }

               var8.add(new PartyBlock.Item(PartyBlock.Kind.CANDIDATE, new MojangApi(var25, var31, var46, 16.0F), var44));
               var25 += var46 + var12;
            }

            var31 += 16.0F;
         }
      }

      var31 += 7.0F;
      float var39 = var31;
      var25 = 0.0F;
      float var42 = 14.0F;
      String var45 = t("gui.party.marks.here");
      float var47 = 12.0F + var4.width(var45) + 6.0F;
      var8.add(new PartyBlock.Item(PartyBlock.Kind.HERE, new MojangApi(var25, var31, var47, var42), null));
      var25 += var47 + var12;
      ArrayList var19 = new ArrayList();
      String var20 = var1.IllllI1lIIIIl1I1lll111();

      for (CloudSocial.l1IIl11lI var22 : var1.social().IIlIIIIl1llI()) {
         if (var22.server().equals(var20)) {
            var19.add(var22);
         }
      }

      var19.sort(
         (var0, var1x) -> Double.compare(
            distance(var0.ll1I1I1Il1l111l1I11Ill11I11l1(), var0.ll1II11l1lI1llI(), var0.l11I1l1l11l111IIl1()),
            distance(var1x.ll1I1I1Il1l111l1I11Ill11I11l1(), var1x.ll1II11l1lI1llI(), var1x.l11I1l1l11l111IIl1())
         )
      );
      int var48 = 1;

      for (CloudSocial.l1IIl11lI var23 : var19) {
         float var24 = 13.0F + var4.width(var23.name() + " · 9999 м") + 6.0F;
         if (var25 + var24 > var7) {
            if (var48 >= 2) {
               break;
            }

            var48++;
            var25 = 0.0F;
            var31 += var42 + var12;
         }

         var8.add(new PartyBlock.Item(PartyBlock.Kind.MARK, new MojangApi(var25, var31, var24, var42), var23));
         var25 += var24 + var12;
      }

      if (var19.isEmpty()) {
         String var50 = markHint();
         if (!var50.isEmpty()) {
            var8.add(new PartyBlock.Item(PartyBlock.Kind.HINT, new MojangApi(var25, var31, var7 - var25, var42), var50));
         }
      }

      var31 += var42;
      float var51 = var31 + var6;
      float var52 = var39;
      String var53 = "party:card";
      this.host
         .custom(
            var51 + 6.0F,
            (var11x, var12x, var13x, var14x, var15, var16x, var17x, var18x) -> {
               var17x *= this.appear.II1Il11l111II11IIl(1.0F);
               float var19x = var14x + 8.0F;
               float var20x = var15 + 3.0F;
               float var21 = var16x - 16.0F;
               var11x.drawRoundedRect(
                  var19x,
                  var20x,
                  var21,
                  var51,
                  II1Il11l111II11IIl.RenderScreenEvent(6.0F),
                  var18x.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var17x * 0.5F)
               );
               float var22x = var19x + var6;
               float var23x = var20x + var6 - 3.0F;
               Font var24x = Fonts.NEW_MEDIUM.getFont(5.6F);
               float var25x = var23x + 8.0F;
               MenuGlyph.FRIENDS.draw(var11x, var22x, var25x - 3.0F, var18x.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var17x));
               String var26x = t("gui.party.strip.title");
               var11x.drawText(
                  var24x, var26x, var22x + 11.0F, var25x - var24x.height() / 2.0F, var18x.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var17x)
               );
               var11x.drawText(
                  var4,
                  var2.BcTestNerv2RotationConfig() + "/" + var2.ll11IIll1l11l1l1111I1().size(),
                  var22x + 11.0F + var24x.width(var26x) + 4.0F,
                  var25x - var4.height() / 2.0F,
                  var18x.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var17x)
               );
               II11IlIlIlI1ll1 var27x = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().I1lIl1lIIl1l111lllIlIIlIIlI1();
               boolean var28x = var27x != null && var27x.isEnabled() && var27x.defaultChannel.getIndex() == 1;
               String var29x = t(var28x ? "gui.party.voice.on" : "gui.party.voice.off");
               String var30x = t("gui.party.leaveShort");
               Font var31x = Fonts.NEW_MEDIUM.getFont(5.0F);
               float var32x = 12.0F;
               float var33x = var19x + var21 - var6;
               float var34x = var31x.width(var30x) + 12.0F + 6.0F + 3.0F;
               MojangApi var35x = new MojangApi(var33x - var34x, var25x - var32x / 2.0F, var34x, var32x);
               MojangApi var36 = new MojangApi(
                  var35x.WeatherRenderer() - 4.0F - (var31x.width(var29x) + 20.0F), var35x.WeatherPresets(), var31x.width(var29x) + 20.0F, var32x
               );
               int var37x = -1;
               if (var36.contains(var12x, var13x)) {
                  var37x = 1001;
                  HoverInfo.request(t("gui.party.voice"), t("gui.party.voice.desc"));
               } else if (var35x.contains(var12x, var13x)) {
                  var37x = 1002;
                  HoverInfo.request(t("gui.party.leave"), t("gui.party.leave.desc"));
               }

               this.pill(var11x, var53 + ":v", var36, var29x, var28x, var37x == 1001, var17x, var18x, null, 15.0F);
               MenuGlyph.MIC
                  .draw(
                     var11x,
                     var36.WeatherRenderer() + 5.0F,
                     var36.WeatherPresets() + (var32x - 6.0F) / 2.0F,
                     (var28x ? new Color(255, 255, 255) : var18x.getTextSecondary().lI11lIl11Il11111llll()).I1lllIIlIlll(var17x)
                  );
               this.pill(var11x, var53 + ":tracers", var35x, var30x, false, var37x == 1002, var17x, var18x, DANGER, 15.0F);
               MenuGlyph.EXIT
                  .draw(var11x, var35x.WeatherRenderer() + 6.0F, var35x.WeatherPresets() + (var32x - 6.0F) / 2.0F, DANGER.I1lllIIlIlll(var17x));
               var11x.drawRect(
                  var22x, var23x + var52 - 4.0F, var21 - var6 * 2.0F, 0.5F, var18x.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var17x * 0.18F)
               );

               for (int var38x = 0; var38x < var8.size(); var38x++) {
                  PartyBlock.Item var39x = (PartyBlock.Item)var8.get(var38x);
                  MojangApi var40x = new MojangApi(
                     var22x + var39x.area().WeatherRenderer(), var23x + var39x.area().WeatherPresets(), var39x.area().width(), var39x.area().height()
                  );
                  boolean var41 = var40x.contains(var12x, var13x) && var39x.kind() != PartyBlock.Kind.HINT;
                  if (var41) {
                     var37x = var38x;
                  }

                  float var42x = this.hover(var53 + var38x + var39x.kind(), var41);
                  switch (var39x.kind()) {
                     case MEMBER:
                        this.memberPill(
                           var11x, var1, var2, (CloudSocial.I1lIIII1III1lIlIl1l)var39x.value(), var40x, var42x, var41, var17x, var18x
                        );
                        break;
                     case INVITED:
                        this.invitedPill(var11x, var1, (CloudSocial.IllI1l1l1)var39x.value(), var40x, var17x, var18x);
                        break;
                     case PLUS:
                        var11x.drawRoundedRect(
                           var40x.WeatherRenderer(),
                           var40x.WeatherPresets(),
                           var40x.width(),
                           var40x.height(),
                           II1Il11l111II11IIl.RenderScreenEvent(var40x.height() / 2.0F),
                           var18x.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var17x * (0.15F + 0.3F * var42x + (this.inviteOpen ? 0.25F : 0.0F)))
                        );
                        cross(
                           var11x,
                           var40x.WeatherRenderer() + var40x.width() / 2.0F,
                           var40x.WeatherPresets() + var40x.height() / 2.0F,
                           7.0F,
                           this.inviteOpen ? 45.0F : 0.0F,
                           var18x.getPrimaryColor()
                              .lI11lIl11Il11111llll()
                              .IllI1l1l1(new Color(255, 255, 255), var42x)
                              .I1lllIIlIlll(var17x)
                        );
                        if (var41) {
                           HoverInfo.request(t("gui.party.chip.invite"), t("gui.party.chip.invite.desc"));
                        }
                        break;
                     case INVITE_ALL:
                        var11x.drawRoundedRect(
                           var40x.WeatherRenderer(),
                           var40x.WeatherPresets(),
                           var40x.width(),
                           var40x.height(),
                           II1Il11l111II11IIl.RenderScreenEvent(var40x.height() / 2.0F),
                           var18x.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var17x * (0.18F + 0.3F * var42x + (this.inviteOpen ? 0.2F : 0.0F)))
                        );
                        cross(
                           var11x,
                           var40x.WeatherRenderer() + 9.0F,
                           var40x.WeatherPresets() + var40x.height() / 2.0F,
                           6.0F,
                           this.inviteOpen ? 45.0F : 0.0F,
                           var18x.getPrimaryColor()
                              .lI11lIl11Il11111llll()
                              .IllI1l1l1(new Color(255, 255, 255), var42x)
                              .I1lllIIlIlll(var17x)
                        );
                        var11x.drawText(
                           var3,
                           t("gui.party.chip.inviteFriends"),
                           var40x.WeatherRenderer() + 18.0F,
                           var40x.WeatherPresets() + (var40x.height() - var3.height()) / 2.0F,
                           var18x.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var17x)
                        );
                        break;
                     case CANDIDATE:
                        I1lIl1lIIl1l111lllIlIIlIIlI1 var43x = (I1lIl1lIIl1l111lllIlIIlIIlI1)var39x.value();
                        var11x.drawRoundedRect(
                           var40x.WeatherRenderer(),
                           var40x.WeatherPresets(),
                           var40x.width(),
                           var40x.height(),
                           II1Il11l111II11IIl.RenderScreenEvent(var40x.height() / 2.0F),
                           var18x.getDisableActiveBg()
                              .lI11lIl11Il11111llll()
                              .IllI1l1l1(var18x.getPrimaryColor().lI11lIl11Il11111llll(), var42x * 0.5F)
                              .I1lllIIlIlll(var17x * (0.8F + 0.2F * var42x))
                        );
                        this.avatar(
                           var11x,
                           var43x.username(),
                           var43x.uid(),
                           var40x.WeatherRenderer() + 3.0F,
                           var40x.WeatherPresets() + 3.0F,
                           10.0F,
                           var17x,
                           var18x
                        );
                        var11x.drawText(
                           var3,
                           var43x.username(),
                           var40x.WeatherRenderer() + 17.0F,
                           var40x.WeatherPresets() + (var40x.height() - var3.height()) / 2.0F,
                           var18x.getTextSecondary()
                              .lI11lIl11Il11111llll()
                              .IllI1l1l1(var18x.getTextEnable().lI11lIl11Il11111llll(), var42x)
                              .I1lllIIlIlll(var17x)
                        );
                        cross(
                           var11x,
                           var40x.WeatherRenderer() + var40x.width() - 6.0F,
                           var40x.WeatherPresets() + var40x.height() / 2.0F,
                           5.0F,
                           0.0F,
                           var18x.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var17x)
                        );
                        if (var41) {
                           HoverInfo.request(var43x.username(), t("gui.party.start.invite").replace("{n}", var43x.username()));
                        }
                        break;
                     case HERE:
                        var11x.drawRoundedRect(
                           var40x.WeatherRenderer(),
                           var40x.WeatherPresets(),
                           var40x.width(),
                           var40x.height(),
                           II1Il11l111II11IIl.RenderScreenEvent(var40x.height() / 2.0F),
                           var18x.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var17x * (0.2F + 0.4F * var42x))
                        );
                        MenuGlyph.GPS
                           .draw(
                              var11x,
                              var40x.WeatherRenderer() + 3.0F,
                              var40x.WeatherPresets() + (var40x.height() - 6.0F) / 2.0F,
                              new Color(255, 255, 255).I1lllIIlIlll(var17x)
                           );
                        var11x.drawText(
                           var4,
                           var45,
                           var40x.WeatherRenderer() + 3.0F + 6.0F + 3.0F,
                           var40x.WeatherPresets() + (var40x.height() - var4.height()) / 2.0F,
                           new Color(255, 255, 255).I1lllIIlIlll(var17x)
                        );
                        if (var41) {
                           HoverInfo.request(t("gui.party.marks.here"), t("gui.party.marks.here.desc"));
                        }
                        break;
                     case MARK:
                        this.markChip(var11x, (CloudSocial.l1IIl11lI)var39x.value(), var40x, var4, var42x, var41, var17x, var18x);
                        break;
                     case HINT:
                        var11x.drawText(
                           var4,
                           fit(var4, (String)var39x.value(), var40x.width()),
                           var40x.WeatherRenderer(),
                           var40x.WeatherPresets() + (var40x.height() - var4.height()) / 2.0F,
                           var18x.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var17x * 0.8F)
                        );
                  }
               }

               this.hovered.put(var53, var37x);
            },
            () -> {
               int var4x = this.hovered.getOrDefault(var53, -1);
               if (var4x == 1001) {
                  this.toggleVoice();
               } else if (var4x == 1002) {
                  var1.social().lIIlIIl11Ill1l1l1IIIIII();
                  this.clearSelection();
                  this.inviteOpen = false;
               } else if (var4x >= 0 && var4x < var8.size()) {
                  PartyBlock.Item var5x = (PartyBlock.Item)var8.get(var4x);
                  switch (var5x.kind()) {
                     case MEMBER:
                        CloudSocial.I1lIIII1III1lIlIl1l var9x = (CloudSocial.I1lIIII1III1lIlIl1l)var5x.value();
                        this.clearSelection();
                        if (var1.Render3DEvent().l1l1I1I1II1Il1l1lI(var9x.username())) {
                           this.host.selectFriendFromParty(var9x.username());
                        } else {
                           this.member = var9x.uid();
                           this.host.partySelectionChanged();
                        }
                     case INVITED:
                     default:
                        break;
                     case PLUS:
                     case INVITE_ALL:
                        this.inviteOpen = !this.inviteOpen;
                        break;
                     case CANDIDATE:
                        I1lIl1lIIl1l111lllIlIIlIIlI1 var8x = (I1lIl1lIIl1l111lllIlIIlIIlI1)var5x.value();
                        var1.social().lI1IlIl1I11II111l11l(var8x.uid());
                        this.host.partyNotice(t("gui.friends.party.invited").replace("{n}", var8x.username()));
                        break;
                     case HERE:
                        if (PartyMarks.jn.l1IlIll11lIll()) {
                           PartyMarks.jn.setToggled(true);
                           this.host.partyNotice(t("gui.party.markPlacedShort"));
                        }
                        break;
                     case MARK:
                        CloudSocial.l1IIl11lI var6x = (CloudSocial.l1IIl11lI)var5x.value();
                        boolean var7x = this.mark == var6x.lIllIIIll11llIlll1ll1l();
                        this.clearSelection();
                        this.mark = var7x ? 0L : var6x.lIllIIIll11llIlll1ll1l();
                        this.host.partySelectionChanged();
                  }
               }

               this.host.invalidate();
            },
            null,
            () -> {
               int var3x = this.hovered.getOrDefault(var53, -1);
               if (var3x >= 0 && var3x < var8.size() && ((PartyBlock.Item)var8.get(var3x)).kind() == PartyBlock.Kind.MARK) {
                  CloudSocial.l1IIl11lI var4x = (CloudSocial.l1IIl11lI)((PartyBlock.Item)var8.get(var3x)).value();
                  if (PartyMarks.jn.llI1111ll1I1I11I1() == var4x.lIllIIIll11llIlll1ll1l()) {
                     PartyMarks.jn.clearFocus();
                  } else {
                     PartyMarks.jn.I1llIIIll1Il1l1lIlII1lIIl(var4x.lIllIIIll11llIlll1ll1l());
                  }

                  this.host.invalidate();
               }
            }
         );
   }

   private static void lambda$buildAside$15(
      float var0,
      float var1,
      Font var2,
      CloudSocial.Animation var3,
      String var4,
      float var5,
      List var6,
      CloudManager var7,
      Font var8,
      String var9,
      org.zenith.utility.render.display.base.Animation var10,
      int var11,
      int var12,
      float var13,
      float var14,
      float var15,
      float var16,
      ZenithStyle var17
   ) {
   }

   public static final class Item {
      private final PartyBlock.Kind kind;
      private final MojangApi area;
      private final Object value;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.kind, this.area, this.value);
      }

      @Override
      public final String toString() {
         return "Item[" + "kind=" + this.kind + ", " + "area=" + this.area + ", " + "value=" + this.value + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private Item(PartyBlock.Kind var1, MojangApi var2, Object var3) {
         this.kind = var1;
         this.area = var2;
         this.value = var3;
      }
   }

   enum Kind {
      MEMBER,
      INVITED,
      PLUS,
      INVITE_ALL,
      CANDIDATE,
      HERE,
      MARK,
      HINT,
      VOICE,
      LEAVE;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
