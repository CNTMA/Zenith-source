package org.zenith.client.screens.nlgui.panel;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.zenith.Color;
import org.zenith.I111IIll11l;
import org.zenith.I1lIl1lIIl1l111lllIlIIlIIlI1;
import org.zenith.II11IlIlIlI1ll1;
import org.zenith.II1Il11I11lIlII1I1l11lIlIIl1l;
import org.zenith.CloudManager;
import org.zenith.CloudPresence;
import org.zenith.NumberSetting;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.CloudAvatarApi;
import org.zenith.l1I1lI1I11;
import org.zenith.StringSetting;
import org.zenith.BooleanSetting;
import org.zenith.UserSearchApi;
import org.zenith.FriendPreferences;
import org.zenith.CloudSocial;
import org.zenith.base.cloud.site.IllI1l1l1;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.render.CloudWaypoints;
import org.zenith.client.screens.nlgui.HoverInfo;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.elements.InspectorRow;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.II1Il11l111II11IIl;
import org.zenith.utility.render.display.base.MojangApi;

public class FriendsSectionPanel extends SectionPanel {
   private static final int TAB_FRIENDS = 0;
   private static final int TAB_WEEK = 1;
   private static final int TAB_SHARING = 2;
   private static final int FILTER_ALL = 0;
   private static final int FILTER_ONLINE = 1;
   private static final int FILTER_NEAR = 2;
   private static final int FILTER_OFFLINE = 3;
   private static final int SLOT_OFFHAND = 40;
   private static final int SLOT_ARMOR_FIRST = 36;
   private static final int SLOT_ARMOR_LAST = 39;
   private static final float HERO_HEIGHT = 40.0F;
   private static final float TILE_PAD = 5.0F;
   private static final float HEAD_SIZE = 26.0F;
   private static final float BAR_HEIGHT = 3.0F;
   private static final float ITEM_SIZE = 16.0F;
   private static final float BUTTON_HEIGHT = 15.0F;
   private static final float CARD_HEIGHT = 26.0F;
   private static final float CARD_AVATAR = 16.0F;
   private static final float STATUS_DOT = 4.0F;
   private static final float SMALL_BUTTON = 12.0F;
   private static final float CHIP_HEIGHT = 18.0F;
   private static final float ADD_FIELD_HEIGHT = 22.0F;
   private static final float SHARE_CARD_HEIGHT = 28.0F;
   private static final float ICON_ROOM = 9.0F;
   private static final long REOPEN_GAP_MS = 400L;
   private static final long FLASH_MS = 2600L;
   private static final Color FAVORITE = new Color(-278748);
   private static final Color DANGER = new Color(-495247);
   private static final long TYPING_PAUSE_MS = 260L;
   private static final int SUGGEST_LIMIT = 6;
   private static final int ADD_LOCAL = -1;
   private static final float NOTICE_PAD_X = 7.0F;
   private static final float NOTICE_PAD_Y = 5.0F;
   private final StringSetting nick = new StringSetting("gui.friends.nick", "gui.friends.nick.desc", "", "gui.friends.nick.hint")
      .I1II1ll1Il();
   private final InspectorRow addRow = new InspectorRow(this.nick, 0);
   private String selected;
   private boolean selectedLocal;
   private final PartyBlock party = new PartyBlock(this);
   private final WeekBlock week = new WeekBlock(this);
   private int filter = 0;
   private final Animation cardReveal = new Animation(220L, 1.0F, Ill111IlI11l.ll1I1II1Il);
   private Predicate<String> openChatWith;
   private final Map<Long, Animation> avatarFade = new ConcurrentHashMap<>();
   private final Map<String, Animation> buttonHover = new HashMap<>();
   private final Map<String, Animation> barFill = new HashMap<>();
   private final Animation noticeAppear = new Animation(220L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private String noticeAnimatedFor = "";
   private String noticeText = "";
   private String noticeTarget = "";
   private boolean offerOffline;
   private boolean addOpen;
   private final Map<String, Integer> hoveredButton = new HashMap<>();
   private final Map<String, Animation> cardSelect = new HashMap<>();
   private String typed = "";
   private long typedAt;
   private boolean searching;
   private String suggestFor = "";
   private boolean directoryAnswered;
   private List<UserSearchApi.II1Il11l111II11IIl> suggestions = List.of();
   private final Animation suggestWave = new Animation(460L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation listWave = new Animation(560L, 1.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation asideWave = new Animation(480L, 1.0F, Ill111IlI11l.ll1I1II1Il);
   private final Map<String, Long> pressedAt = new HashMap<>();
   private boolean submitWhenReady;
   private String flashText = "";
   private long flashAt;
   private String lastSignature = "";
   private String lastQuery = "";
   private String lastShareSignature = "";
   private long lastTickAt;
   private NumberSetting voiceVolume;
   private String voiceVolumeFor;
   private int order;
   private int asideOrder;
   private final TreeSet<String> nearbyNames = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
   private Object nearbyWorld;
   private int nearbyCount = -1;
   private long nearbyAt;
   private static final int __avt = __aetherealVaultGate();

   private static II1Il11I11lIlII1I1l11lIlIIl1l state() {
      if (__avt == 23070) {
         CloudManager var0 = cloud();
         return var0 == null ? null : var0.state();
      } else {
         throw new IllegalStateException();
      }
   }

   private void emptyState(String var1) {
      int var2 = this.order++;
      String var3 = var1.isEmpty() ? t("gui.friends.empty.text") : t("gui.friends.emptyQuery").replace("{q}", var1);
      Font var4 = Fonts.NEW_REGULAR.getFont(4.8F);
      List var5 = wrapText(var3, var4, this.mainWidth() - 16.0F - 30.0F, 4);
      float var6 = var4.height() + 2.0F;
      float var7 = Math.max(48.0F, 30.0F + var5.size() * var6);
      this.custom(var7, (var6x, var7x, var8, var9, var10, var11, var12, var13) -> {
         float var14 = wave(this.listWave, var2);
         if (!(var14 <= 0.002F)) {
            var12 *= var14;
            float var15 = var9 + var11 / 2.0F;
            float var16 = (float)Math.sin(System.currentTimeMillis() / 700.0) * 1.2F;
            bigGlyph(var6x, MenuGlyph.FRIENDS, var15 - 6.0F, var10 + 6.0F + var16, var13.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var12 * 0.8F));
            Font var17 = Fonts.NEW_MEDIUM.getFont(5.4F);
            String var18 = t(var1.isEmpty() ? "gui.friends.empty.title" : "gui.friends.filter.empty");
            var6x.drawText(var17, var18, var15 - var17.width(var18) / 2.0F, var10 + 22.0F, var13.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var12));
            float var19 = var10 + 22.0F + var17.height() + 3.0F;

            for (String var21 : var5) {
               var6x.drawText(var4, var21, var15 - var4.width(var21) / 2.0F, var19, var13.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var12));
               var19 += var6;
            }
         }
      });
   }

   private void bar(
      String var1, String var2, MenuGlyph var3, Supplier<Float> var4, Supplier<Float> var5, Function<ZenithStyle, Color> var6
   ) {
      Font var7 = Fonts.NEW_REGULAR.getFont(5.0F);
      this.asideCustom(
         var7.height() + 3.0F + 7.0F,
         (var8, var9, var10, var11, var12, var13, var14, var15) -> {
            float var16 = (Float)var4.get();
            if (!Float.isFinite(var16)) {
               var16 = 0.0F;
            }

            float var17 = (Float)var5.get();
            var17 = Float.isFinite(var17) ? Math.max(0.001F, var17) : 20.0F;
            float var18 = this.barFill
               .computeIfAbsent("bar:" + var1 + ":" + var2, var0 -> new Animation(260L, 0.0F, Ill111IlI11l.ll1I1II1Il))
               .II1Il11l111II11IIl(Math.max(0.0F, Math.min(1.0F, var16 / var17)));
            String var19 = String.valueOf(Math.round(var16));
            var3.draw(var8, var11 + 8.0F, var12 + (var7.height() - 6.0F) / 2.0F, ((Color)var6.apply(var15)).I1lllIIlIlll(var14));
            var8.drawText(var7, var2, var11 + 8.0F + 9.0F, var12, var15.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var14));
            var8.drawText(var7, var19, var11 + var13 - 8.0F - var7.width(var19), var12, var15.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var14));
            float var20 = var12 + var7.height() + 3.0F;
            float var21 = var13 - 16.0F;
            var8.drawRoundedRect(
               var11 + 8.0F, var20, var21, 3.0F, II1Il11l111II11IIl.RenderScreenEvent(1.5F), var15.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var14)
            );
            if (var18 > 0.0F) {
               var8.drawRoundedRect(
                  var11 + 8.0F,
                  var20,
                  var21 * var18,
                  3.0F,
                  II1Il11l111II11IIl.RenderScreenEvent(1.5F),
                  ((Color)var6.apply(var15)).I1lllIIlIlll(var14)
               );
            }
         }
      );
   }

   private void copy(String var1) {
      if (var1 != null && !var1.isBlank()) {
         GC.keyboard.setClipboard(var1);
         this.flashMessage(t("gui.friends.copied"));
      }
   }

   private void completeToSuggestion() {
      String var1 = this.typedName();

      for (FriendsSectionPanel.Hint var3 : this.ordered(var1)) {
         if (!var3.name().equalsIgnoreCase(var1)) {
            this.nick.setValue(var3.name());
            this.addRow.endEdit();
            this.addRow.beginEdit();
            this.invalidate();
            return;
         }
      }
   }

   private void shareHero(l1I1lI1I11 var1) {
      int var2 = this.order++;
      this.custom(
         40.0F,
         (var3, var4, var5, var6, var7, var8, var9, var10) -> {
            float var11 = wave(this.listWave, var2);
            if (!(var11 <= 0.002F)) {
               var9 *= var11;
               var6 += (1.0F - var11) * 8.0F;
               float var12 = var6 + 8.0F;
               float var13 = var6 + var8 - 8.0F;
               float var14 = var7 + 3.0F;
               float var15 = 34.0F;
               plate(var3, var12, var14, var13 - var12, var15, 0.0F, 0.0F, var9, var10);
               bigGlyph(var3, MenuGlyph.SHIELD, var12 + 8.0F, var14 + (var15 - 12.0F) / 2.0F, var10.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var9));
               Font var16 = Fonts.NEW_MEDIUM.getFont(6.0F);
               Font var17 = Fonts.NEW_REGULAR.getFont(5.0F);
               float var18 = var12 + 8.0F + 12.0F + 8.0F;
               float var19 = var14 + (var15 - var16.height() - 3.0F - var17.height()) / 2.0F;
               var3.drawText(var16, t("gui.friends.share.title"), var18, var19, var10.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var9));
               var3.drawText(
                  var17,
                  fit(var17, shareSummary(var1), var13 - 8.0F - var18),
                  var18,
                  var19 + var16.height() + 3.0F,
                  var10.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var9)
               );
            }
         }
      );
   }

   private void toggleTab(int var1) {
      this.selectTab(this.getActiveTab() == var1 ? 0 : var1);
   }

   private int buildInvites(CloudManager var1) {
      if (var1 == null) {
         return 0;
      }

      CloudSocial var2 = var1.social();
      List var3 = var2.Illl11Illl1ll();
      List var4 = var2.I11IIllll1l1IllII1l();
      List var5 = var2.lIIIIIll1IIlIllIIl11IlllI1ll();
      int var6 = var3.size() + var4.size() + var5.size();
      if (var6 == 0) {
         return 0;
      }

      this.caption(t("gui.friends.caption.invites") + " · " + var6, MenuGlyph.SEND);

      for (CloudSocial.l1lll11l1l var8 : var5) {
         String var9 = IllI1l1l1.lIll1Il1lll111l11l1I1llllI(var8.server(), var8.mode());
         this.inviteCard(
            "join:" + var8.l1Ill1lI1Il1IllIIIIllI1(),
            var8.IIlI1I11II1l1l11Il(),
            var8.l1Ill1lI1Il1IllIIIIllI1(),
            t("gui.friends.invite.join").replace("{w}", var9.isEmpty() ? var8.IlllI11IlII1llIllll1() : var9),
            t("gui.friends.invite.go"),
            MenuGlyph.PLAY,
            () -> {
               CloudPresence var1x = CloudPresence.III1II11I111();
               if (var1x != null) {
                  var1x.l1I1IlllIlI(var8);
               }
            },
            () -> var2.II1Il11l111II11IIl(var8)
         );
      }

      for (CloudSocial.Ill111IlI11l var12 : var3) {
         this.inviteCard(
            "party:" + var12.lIllIIIll11llIlll1ll1l(),
            var12.IIlI1I11II1l1l11Il(),
            var12.l1Ill1lI1Il1IllIIIIllI1(),
            t("gui.friends.invite.party").replace("{p}", var12.name()).replace("{n}", String.valueOf(var12.ll11IIll1l11l1l1111I1().size())),
            t("gui.friends.invite.accept"),
            MenuGlyph.CHECK,
            () -> var2.II1Il11l111II11IIl(var12),
            () -> var2.l1I1IlllIlI(var12)
         );
      }

      for (CloudSocial.lIll1Il1lll111l11l1I1llllI var13 : var4) {
         this.inviteCard(
            "room:" + var13.Ill1lI1l1IlI1ll1llll(),
            var13.IIlI1I11II1l1l11Il(),
            var13.l1Ill1lI1Il1IllIIIIllI1(),
            t("gui.friends.invite.room").replace("{r}", var13.name()),
            t("gui.friends.invite.enter"),
            MenuGlyph.CHAT,
            () -> var2.IlI11II1l1Ill1lllIl1(var13.Ill1lI1l1IlI1ll1llll()),
            () -> var2.II1Il11l111II11IIl(var13)
         );
      }

      return var6;
   }

   private float pick(String var1, boolean var2) {
      return this.cardSelect
         .computeIfAbsent("pick:" + var1, var0 -> new Animation(180L, 0.0F, Ill111IlI11l.ll1I1II1Il))
         .II1Il11l111II11IIl(var2 ? 1.0F : 0.0F);
   }

   private String cardNote(String var1, boolean var2) {
      if (var2) {
         return t(this.isNearby(var1) ? "gui.friends.nearbyWorld" : "gui.friends.localFriend");
      } else {
         II1Il11I11lIlII1I1l11lIlIIl1l var3 = state();
         I1lIl1lIIl1l111lllIlIIlIIlI1 var4 = peer(var1);
         if (var4 != null) {
            String var5 = presenceNote(var4.uid());
            return var5.isEmpty() ? whereLine(var1) : var5 + " · " + whereLine(var1);
         } else {
            return var3 != null && var3.I1I1lI1Illl1I1Il(var1) ? t("gui.friends.status.pendingLong") : lastSeen(var1);
         }
      }
   }

   private Set<String> onlineNames() {
      LinkedHashSet var1 = new LinkedHashSet();
      II1Il11I11lIlII1I1l11lIlIIl1l var2 = state();
      if (var2 != null) {
         for (I1lIl1lIIl1l111lllIlIIlIIlI1 var4 : var2.l111lIIIIIll11lI1l1lI1llIII()) {
            if (var4.username() != null) {
               var1.add(var4.username().toLowerCase(Locale.ROOT));
            }
         }
      }

      for (String var6 : this.serverPlayers()) {
         var1.add(var6.toLowerCase(Locale.ROOT));
      }

      return var1;
   }

   private void buildMeAside() {
      int var1 = this.asideOrder++;
      String var2 = "reset";
      float var3 = 6.0F;
      this.asideCustom(
         var3 + 26.0F + 6.0F + 14.0F + var3 + 4.0F,
         (var4x, var5, var6, var7, var8, var9, var10, var11) -> {
            float var12 = wave(this.asideWave, var1);
            if (!(var12 <= 0.002F)) {
               var10 *= var12;
               var7 += (1.0F - var12) * 6.0F;
               String var13 = accountName();
               String var14 = GC.getSession() == null ? "" : GC.getSession().getUsername();
               long var15 = accountUid();
               float var17 = var7 + 8.0F;
               float var18 = var9 - 16.0F;
               plate(var4x, var17, var8 + 1.0F, var18, var3 + 26.0F + 6.0F + 14.0F + var3, 0.0F, 0.0F, var10, var11);
               float var19 = var17 + var3;
               float var20 = var8 + 1.0F + var3;
               this.avatar(var4x, var13.isEmpty() ? var14 : var13, var15, var19, var20, 26.0F, var10, var11);
               Font var21 = Fonts.NEW_MEDIUM.getFont(6.0F);
               Font var22 = Fonts.NEW_REGULAR.getFont(5.0F);
               float var23 = var19 + 26.0F + 6.0F;
               float var24 = var17 + var18 - var3 - var23;
               float var25 = var20 + (26.0F - var21.height() - 3.0F - var22.height()) / 2.0F;
               var4x.drawText(
                  var21, fit(var21, var13.isEmpty() ? var14 : var13, var24), var23, var25, var11.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var10)
               );
               float var26 = var25 + var21.height() + 3.0F;
               MenuGlyph.ACCOUNTS
                  .draw(var4x, var23, var26 + (var22.height() - 6.0F) / 2.0F, var11.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var10));
               var4x.drawText(
                  var22,
                  fit(var22, t("gui.friends.reset.mc") + ": " + blankToDash(var14), var24 - 9.0F),
                  var23 + 9.0F,
                  var26,
                  var11.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var10)
               );
               boolean var27 = this.flashing() && this.flashText.equals(t("gui.friends.copied"));
               String var28 = t(var27 ? "gui.friends.copied" : "gui.friends.reset.copy");
               MojangApi var29 = new MojangApi(var19, var20 + 26.0F + 6.0F, var18 - var3 * 2.0F, 14.0F);
               boolean var30 = var29.contains(var5, var6);
               this.hoveredButton.put(var2, var30 ? 0 : -1);
               if (var30) {
                  HoverInfo.request(t("gui.friends.reset.copy"), t("gui.friends.reset.hint"));
               }

               this.pillButton(var4x, var2, var29, var28, var27 ? MenuGlyph.CHECK : MenuGlyph.COPY, true, var30, var10, var11);
            }
         },
         () -> {
            if (this.hoveredButton.getOrDefault("reset", -1) == 0) {
               String var1x = accountName();
               this.copy(var1x.isEmpty() ? (GC.getSession() == null ? "" : GC.getSession().getUsername()) : var1x);
            }
         },
         null
      );
      l1I1lI1I11 var4 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().CloudPresence();
      this.asideCaption("gui.friends.caption.presence", MenuGlyph.PULSE);
      this.asideInfo("gui.friends.presence.now", MenuGlyph.NETWORK, () -> {
         CloudPresence var0 = CloudPresence.III1II11I111();
         return var0 == null ? "-" : CloudPresence.IIIl1llll1lIIlI1lIlII1l1lI1III(var0.l11llIlIl1());
      }, "gui.friends.presence.now.desc");
      this.asideSetting(var4.I11ll1I1lI);
      this.asideSetting(var4.I1II1lIIl11ll1);
   }

   private void addCloud(UserSearchApi.II1Il11l111II11IIl var1) {
      CloudManager var2 = cloud();
      if (var2 != null) {
         var2.II1Il11l111II11IIl(0, var1.name());
         if (var2.prefs() != null) {
            var2.prefs().II1Il11l111II11IIl(var1.name(), var1.uid());
         }
      }

      this.setNotice(
         (var2 != null && var2.RenderScreenEvent() ? t("gui.friends.notice.sent") : t("gui.friends.notice.queued")).replace("{n}", var1.name()), "", false
      );
      this.clearInput();
      UserSearchApi.ll1lI1l111lllllI1();
      this.invalidate();
   }

   private float appear(String var1) {
      return this.buttonHover
         .computeIfAbsent("appear:" + var1, var0 -> new Animation(240L, 0.0F, Ill111IlI11l.ll1I1II1Il))
         .II1Il11l111II11IIl(1.0F);
   }

   private float hover(String var1, boolean var2) {
      return this.buttonHover
         .computeIfAbsent("hover:" + var1, var0 -> new Animation(120L, 0.0F, Ill111IlI11l.ll1I1II1Il))
         .II1Il11l111II11IIl(var2 ? 1.0F : 0.0F);
   }

   private void pollTyping() {
      String var1 = this.typedName();
      if (!var1.equals(this.typed)) {
         this.typed = var1;
         this.typedAt = System.currentTimeMillis();
         if (var1.isEmpty()) {
            this.suggestions = List.of();
            this.suggestFor = "";
            this.invalidate();
         }
      } else if (!var1.isEmpty()
         && !this.searching
         && !UserSearchApi.UserSearchApi(var1)
         && !var1.equalsIgnoreCase(this.suggestFor)
         && System.currentTimeMillis() - this.typedAt >= 260L) {
         this.askDirectory(var1);
      }
   }

   @Override
   protected float captionFontSize() {
      return 4.6F;
   }

   private void filterChips(int[] var1) {
      int var2 = this.order++;
      String var3 = "filter";
      String[] var4 = new String[]{"gui.friends.filter.all", "gui.friends.filter.online", "gui.friends.filter.near", "gui.friends.filter.offline"};
      float var5 = 14.0F;
      this.custom(
         var5 + 4.0F,
         (var6, var7, var8, var9, var10, var11, var12, var13) -> {
            float var14 = wave(this.listWave, var2);
            if (!(var14 <= 0.002F)) {
               var12 *= var14;
               var9 += (1.0F - var14) * 8.0F;
               Font var15 = Fonts.NEW_MEDIUM.getFont(4.8F);
               Font var16 = Fonts.NEW_REGULAR.getFont(4.6F);
               float var17 = var9 + 8.0F - 2.0F;
               float var18 = var10 + 2.0F;
               int var19 = -1;

               for (int var20 = 0; var20 < var4.length; var20++) {
                  String var21 = t(var4[var20]);
                  String var22 = String.valueOf(var1[var20]);
                  float var23 = 7.0F + var15.width(var21) + 3.0F + var16.width(var22) + 7.0F;
                  MojangApi var24 = new MojangApi(var17, var18, var23, var5);
                  boolean var25 = var24.contains(var7, var8);
                  if (var25) {
                     var19 = var20;
                     HoverInfo.request(var21, t("gui.friends.filter.desc"));
                  }

                  float var26 = this.hover(var3 + var20, var25);
                  float var27 = this.pick(var3 + var20, this.filter == var20);
                  float var28 = Math.max(var27, var26 * 0.5F);
                  if (var28 > 0.002F) {
                     var6.drawRoundedRect(
                        var24.WeatherRenderer(),
                        var24.WeatherPresets(),
                        var24.width(),
                        var24.height(),
                        II1Il11l111II11IIl.RenderScreenEvent(var24.height() / 2.0F),
                        var13.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var12 * var28 * 1.4F)
                     );
                  }

                  Color var29 = var13.getTextTertiary()
                     .lI11lIl11Il11111llll()
                     .IllI1l1l1(var13.getTextEnable().lI11lIl11Il11111llll(), Math.max(var27, var26 * 0.6F));
                  var6.drawText(
                     var15,
                     var21,
                     var24.WeatherRenderer() + 7.0F,
                     var24.WeatherPresets() + (var24.height() - var15.height()) / 2.0F,
                     var29.I1lllIIlIlll(var12)
                  );
                  var6.drawText(
                     var16,
                     var22,
                     var24.WeatherRenderer() + 7.0F + var15.width(var21) + 3.0F,
                     var24.WeatherPresets() + (var24.height() - var16.height()) / 2.0F,
                     var13.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var12)
                  );
                  var17 += var23 + 2.0F;
               }

               this.hoveredButton.put(var3, var19);
            }
         },
         () -> {
            int var2x = this.hoveredButton.getOrDefault(var3, -1);
            if (var2x >= 0 && var2x != this.filter) {
               this.filter = var2x;
               this.startListWave();
               this.invalidate();
            }
         },
         null
      );
   }

   private float lambda$buildCloudFriendAside$53(String var1, boolean var2) {
      return 0.0F;
   }

   private static List<ItemStack> equipment(I1lIl1lIIl1l111lllIlIIlIIlI1 var0) {
      I111IIll11l.Animation[] var1 = var0.lllIIlI1l1II11I1lII1();
      if (var1.length <= 40) {
         return List.of();
      }

      ArrayList var2 = new ArrayList(5);

      for (int var3 = 39; var3 >= 36; var3--) {
         ItemStack var4 = stackOf(var1[var3]);
         if (!var4.isEmpty()) {
            var2.add(var4);
         }
      }

      ItemStack var5 = stackOf(var1[40]);
      if (!var5.isEmpty()) {
         var2.add(var5);
      }

      return var2;
   }

   private static float wave(Animation var0, int var1) {
      float var2 = var0.II1Il11l111II11IIl(1.0F);
      return MathHelper.clamp((var2 - Math.min(var1, 12) * 0.06F) / 0.5F, 0.0F, 1.0F);
   }

   private void submitAdd() {
      String var1 = this.typedName();
      if (var1.isEmpty()) {
         this.setNotice(t("gui.friends.notice.empty"), "", false);
      } else if (this.isAlreadyFriend(var1)) {
         this.setNotice(t("gui.friends.notice.already").replace("{n}", var1), "", false);
      } else {
         UserSearchApi.II1Il11l111II11IIl var2 = this.exactMatch(var1);
         if (var2 != null) {
            this.addCloud(var2);
         } else if (UserSearchApi.UserSearchApi(var1)) {
            this.setNotice(t("gui.friends.notice.short"), "", false);
         } else if (!this.searching && var1.equalsIgnoreCase(this.suggestFor)) {
            this.setNotice(t("gui.friends.notice.notFound").replace("{n}", var1), var1, true);
         } else {
            this.submitWhenReady = true;
            this.setNotice(t("gui.friends.notice.searching").replace("{n}", var1), "", false);
            this.askDirectory(var1);
         }
      }
   }

   private void clearInput() {
      this.nick.setValue("");
      this.typed = "";
      this.suggestFor = "";
      this.suggestions = List.of();
      this.submitWhenReady = false;
   }

   private void press(String var1) {
      this.pressedAt.put(var1, System.currentTimeMillis());
   }

   public void lambda$shareTiles$35(CloudManager var1, I1lIl1lIIl1l111lllIlIIlIIlI1 var2) {
   }

   private static String shareSummary(l1I1lI1I11 var0) {
      ArrayList var1 = new ArrayList();
      if (var0.KeybindSetting.isEnabled()) {
         var1.add(t("cloud.share.position").toLowerCase(Locale.ROOT));
      }

      if (var0.Il1Ill11IllII1.isEnabled()) {
         var1.add(t("cloud.share.server").toLowerCase(Locale.ROOT));
      }

      if (var0.ModeSetting.isEnabled()) {
         var1.add(t("cloud.share.health").toLowerCase(Locale.ROOT));
      }

      if (var0.l1l1I1Ill1ll.isEnabled()) {
         var1.add(t("cloud.share.inventory").toLowerCase(Locale.ROOT));
      }

      return var1.isEmpty() ? t("gui.friends.share.summary.none") : t("gui.friends.share.summary").replace("{list}", String.join(", ", var1));
   }

   @Override
   protected String emptyText() {
      return "";
   }

   private void applyDirectory(String var1, List<UserSearchApi.II1Il11l111II11IIl> var2, Throwable var3) {
      this.searching = false;
      this.suggestFor = var1;
      this.directoryAnswered = var3 == null;
      boolean var4 = !sameNames(this.suggestions, var2);
      this.suggestions = var2 == null ? List.of() : var2;
      if (var4) {
         restart(this.suggestWave);
      }

      if (var3 != null) {
         this.suggestions = List.of();
         if (this.submitWhenReady) {
            this.setNotice(t("gui.friends.notice.searchFailed"), var1, true);
         }

         this.submitWhenReady = false;
         this.invalidate();
      } else {
         if (this.submitWhenReady) {
            this.submitWhenReady = false;
            UserSearchApi.II1Il11l111II11IIl var5 = this.exactMatch(var1);
            if (var5 != null) {
               this.addCloud(var5);
               return;
            }

            this.setNotice(t("gui.friends.notice.notFound").replace("{n}", var1), var1, true);
         }

         this.invalidate();
      }
   }

   private void openChat(String var1) {
      if (this.openChatWith != null) {
         if (!this.openChatWith.test(var1)) {
            this.flashMessage(t("gui.friends.notice.noChat").replace("{n}", displayName(var1)));
            if (this.selected == null) {
               this.setNotice(t("gui.friends.notice.noChat").replace("{n}", displayName(var1)), "", false);
            }
         }
      }
   }

   private void closeAdd() {
      this.addOpen = false;
      this.startListWave();
      this.addRow.endEdit();
      this.clearInput();
      this.setNotice("", "", false);
   }

   private static String lastSeen(String var0) {
      FriendPreferences var1 = prefs();
      long var2 = var1 == null ? 0L : var1.I1lIl1lIIl1l111lllIlIIlIIlI1(var0);
      return var2 <= 0L ? t("gui.friends.neverSeen") : t("gui.friends.ago").replace("{t}", duration(System.currentTimeMillis() - var2));
   }

   @Override
   protected void selectTab(int var1) {
      if (var1 != this.getActiveTab()) {
         this.startListWave();
         restart(this.asideWave);
         if (var1 == 1) {
            this.week.opened(cloud());
         }
      }

      super.selectTab(var1);
   }

   private void buttonsRow(String var1, String var2, MenuGlyph var3, Runnable var4, String var5, MenuGlyph var6, Runnable var7) {
      this.buttonsRow(var1, var2, var3, var4, var5, var6, var7, false);
   }

   private void setNotice(String var1, String var2, boolean var3) {
      this.noticeText = var1;
      this.noticeTarget = var2;
      this.offerOffline = var3 && !var2.isEmpty();
      this.invalidate();
   }

   private void startListWave() {
      restart(this.listWave);
   }

   private static String distanceTo(String var0) {
      I1lIl1lIIl1l111lllIlIIlIIlI1 var1 = peer(var0);
      CloudManager var2 = cloud();
      if (var1 != null && var2 != null && GC.player != null) {
         if (!var1.I1lIIII1III1lIlIl1l(var2.IllllI1lIIIIl1I1lll111(), var2.IIIlIIllI1I1lI111I11lIl1lIIl())) {
            return "-";
         }

         double var3 = var1.ll1I1I1Il1l111l1I11Ill11I11l1() - GC.player.getX();
         double var5 = var1.ll1II11l1lI1llI() - GC.player.getY();
         double var7 = var1.l11I1l1l11l111IIl1() - GC.player.getZ();
         double var9 = Math.sqrt(var3 * var3 + var5 * var5 + var7 * var7);
         return Double.isFinite(var9) && !(var9 >= 1.0E8) ? Math.round(var9) + " " + t("gui.unit.meter") : "-";
      } else {
         return "-";
      }
   }

   private void dangerButton(String var1, MenuGlyph var2, String var3, Runnable var4) {
      String var5 = "danger:" + var1;
      this.asideCustom(
         21.0F,
         (var5x, var6, var7, var8, var9, var10, var11, var12) -> {
            MojangApi var13 = new MojangApi(var8 + 8.0F, var9 + 3.0F, var10 - 16.0F, 15.0F);
            boolean var14 = var13.contains(var6, var7);
            this.hoveredButton.put(var5, var14 ? 0 : -1);
            if (var14) {
               HoverInfo.request(t(var1), t(var3));
            }

            float var15 = this.hover(var5, var14);
            var5x.drawRoundedRect(
               var13.WeatherRenderer(),
               var13.WeatherPresets(),
               var13.width(),
               var13.height(),
               II1Il11l111II11IIl.RenderScreenEvent(var13.height() / 2.0F),
               DANGER.CosmeticsCatalog(0.1F + var15 * 0.18F).I1lllIIlIlll(var11)
            );
            Font var16 = Fonts.NEW_MEDIUM.getFont(4.8F);
            String var17 = t(var1);
            Color var18 = DANGER.IllI1l1l1(new Color(255, 255, 255), var15 * 0.4F).I1lllIIlIlll(var11);
            float var19 = var13.WeatherRenderer() + (var13.width() - 9.0F - var16.width(var17)) / 2.0F;
            var2.draw(var5x, var19, var13.WeatherPresets() + (var13.height() - 6.0F) / 2.0F, var18);
            var5x.drawText(var16, var17, var19 + 9.0F, var13.WeatherPresets() + (var13.height() - var16.height()) / 2.0F, var18);
         },
         () -> {
            if (this.hoveredButton.getOrDefault(var5, -1) == 0) {
               var4.run();
            }
         },
         null
      );
   }

   private void voiceRows(String var1, I1lIl1lIIl1l111lllIlIIlIIlI1 var2) {
      FriendPreferences var3 = prefs();
      if (var3 != null) {
         this.asideCaption("gui.friends.caption.voice", MenuGlyph.MIC);
         if (var2 != null) {
            this.asideInfo(
               "gui.friends.voiceStatus",
               MenuGlyph.SOUND,
               () -> t(var2.ll1111II11lIlIlI1l1ll1l11II1() ? "gui.friends.voiceStatus.on" : "gui.friends.voiceStatus.off"),
               "gui.friends.voiceStatus.desc"
            );
         }

         this.asideAction(
            "gui.friends.voiceMute",
            MenuGlyph.MIC,
            () -> t(var3.II1Il11I11lIlII1I1l11lIlIIl1l(var1) ? "gui.friends.voiceMute.on" : "gui.friends.voiceMute.off"),
            () -> {
               var3.l1lll11l1l(var1, !var3.II1Il11I11lIlII1I1l11lIlIIl1l(var1));
               this.invalidate();
            },
            "gui.friends.voiceMute.desc"
         );
         CloudManager var4 = cloud();
         if (var2 != null && var2.ll1111II11lIlIlI1l1ll1l11II1() && var4 != null && var4.ll1l1111ll1llII11llI11llIIII1()) {
            this.asideAction(
               "gui.friends.quick.whisper",
               MenuGlyph.SOUND,
               () -> t(var4.social().I1llI1lI1II1l1lI1IlIl() == var2.uid() ? "gui.value.enabled" : "gui.value.disabled"),
               () -> {
                  boolean var3x = var4.social().I1llI1lI1II1l1lI1IlIl() == var2.uid();
                  var4.social().NbtItemFilter(var3x ? 0L : var2.uid());
                  this.invalidate();
               },
               "gui.friends.quick.whisper.desc"
            );
         }

         this.voiceVolume = new NumberSetting(
            "gui.friends.voiceVolume", var3.StoreManager(var1), 0.0F, 200.0F, 5.0F, "gui.friends.voiceVolume.desc", " %", null
         );
         this.voiceVolumeFor = var1;
         this.asideSetting(this.voiceVolume);
      }
   }

   @Override
   public void tick() {
      long var1 = System.currentTimeMillis();
      if (var1 - this.lastTickAt > 400L) {
         this.startListWave();
         restart(this.asideWave);
      }

      this.lastTickAt = var1;
      this.pollTyping();
      StringBuilder var3 = new StringBuilder();
      CloudManager var4 = cloud();
      II1Il11I11lIlII1I1l11lIlIIl1l var5 = state();
      if (var4 != null && var5 != null) {
         var3.append(var5.IllIl1Illl1Il()).append(';');
         String var6 = var4.IllllI1lIIIIl1I1lll111();
         String var7 = var4.IIIlIIllI1I1lI111I11lIl1lIIl();

         for (String var9 : var4.Render3DEvent().all()) {
            I1lIl1lIIl1l111lllIlIIlIIlI1 var10 = var5.lllIlIIIII1l(var9);
            var3.append(var9)
               .append(':')
               .append(var10 == null ? 45L : var10.uid())
               .append((char)(var5.I1I1lI1Illl1I1Il(var9) ? '?' : '.'))
               .append((char)(var10 != null && var10.ll1111II11lIlIlI1l1ll1l11II1() ? 'v' : '.'))
               .append((char)(var4.prefs().I1lll11Il1l1lIllIll(var9) ? '*' : '.'))
               .append((char)(var10 != null && var10.I1lIIII1III1lIlIl1l(var6, var7) ? 'w' : '.'))
               .append(';');
         }

         if (this.voiceVolume != null && this.voiceVolumeFor != null) {
            var4.prefs().l1I1IlllIlI(this.voiceVolumeFor, Math.round(this.voiceVolume.IlIIl1IIl1IlI1IIl1Il1()));
         }

         for (I111IIll11l.Ill111IlI11l var18 : var5.I1l1II1IIl111IIlI1ll1l111II()) {
            var3.append('R').append(var18.username()).append(';');
         }

         CloudSocial var15 = var4.social();
         var3.append('S')
            .append(var15.version())
            .append(var15.I1llll1l111IlI11l11IIIl1I1I11I_R1())
            .append(var15.MotorRotationConfig())
            .append(var15.I1llI1lI1II1l1lI1IlIl())
            .append('P')
            .append(this.party.signature(var4))
            .append('freeLookSetting')
            .append(this.week.signature(var4));
         this.week.tick(var4, this.getActiveTab() == 1);
      }

      Collection var11 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().getItems();
      if (var11 != null) {
         for (String var16 : List.copyOf(var11)) {
            var3.append('L').append(var16).append((char)(this.isNearby(var16) ? '+' : '-')).append(';');
         }
      }

      var3.append('N').append(this.noticeText).append('|').append(this.searching).append(this.addOpen).append('|').append(this.flashing());
      String var13 = shareSignature();
      if (!var13.equals(this.lastShareSignature)) {
         if (!this.lastShareSignature.isEmpty()) {
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().CloudPresence().save();
         }

         this.lastShareSignature = var13;
      }

      String var17 = this.searchQuery();
      if (!var3.toString().equals(this.lastSignature) || !var17.equals(this.lastQuery)) {
         this.lastSignature = var3.toString();
         this.lastQuery = var17;
         this.invalidate();
      }
   }

   private void inviteCard(String var1, String var2, long var3, String var5, String var6, MenuGlyph var7, Runnable var8, Runnable var9) {
      int var10 = this.order++;
      this.custom(
         26.0F,
         (var9x, var10x, var11, var12, var13, var14, var15, var16) -> {
            float var17 = this.appear(var1) * wave(this.listWave, var10);
            if (!(var17 <= 0.002F)) {
               var15 *= var17;
               var12 += (1.0F - var17) * 8.0F;
               float var18 = var12 + 8.0F;
               float var19 = var14 - 16.0F;
               float var20 = var13 + 1.5F;
               float var21 = 23.0F;
               boolean var22 = new MojangApi(var18, var20, var19, var21).contains(var10x, var11);
               plate(var9x, var18, var20, var19, var21, this.hover(var1, var22), 0.0F, var15, var16);
               float var23 = 0.6F + 0.4F * (float)(0.5 + 0.5 * Math.sin(System.currentTimeMillis() / 420.0));
               var9x.drawRoundedRect(
                  var18, var20, var19, var21, II1Il11l111II11IIl.RenderScreenEvent(4.0F), var16.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var15 * 0.07F)
               );
               var9x.drawRoundedRect(
                  var18 + 1.5F,
                  var20 + 4.0F,
                  2.0F,
                  var21 - 8.0F,
                  II1Il11l111II11IIl.RenderScreenEvent(1.0F),
                  var16.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var15 * var23)
               );
               float var24 = var20 + var21 / 2.0F;
               this.avatar(var9x, var2, var3, var18 + 7.0F, var24 - 8.0F, 16.0F, var15, var16);
               Font var25 = Fonts.NEW_MEDIUM.getFont(4.8F);
               String var26 = t("gui.friends.invite.hide");
               float var27 = var25.width(var26) + 12.0F + 9.0F;
               float var28 = var25.width(var6) + 12.0F + 9.0F;
               float var29 = var24 - 6.0F;
               MojangApi var30 = new MojangApi(var18 + var19 - 6.0F - var27, var29, var27, 12.0F);
               MojangApi var31 = new MojangApi(var30.WeatherRenderer() - 4.0F - var28, var29, var28, 12.0F);
               int var32 = var31.contains(var10x, var11) ? 0 : (var30.contains(var10x, var11) ? 1 : -1);
               this.hoveredButton.put(var1, var32);
               Font var33 = Fonts.NEW_MEDIUM.getFont(5.2F);
               Font var34 = Fonts.NEW_REGULAR.getFont(4.8F);
               float var35 = var18 + 7.0F + 16.0F + 6.0F;
               float var36 = var24 - (var33.height() + 2.0F + var34.height()) / 2.0F;
               float var37 = var31.WeatherRenderer() - 4.0F - var35;
               var9x.drawText(var33, fit(var33, var2, var37), var35, var36, var16.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var15));
               var9x.drawText(
                  var34, fit(var34, var5, var37), var35, var36 + var33.height() + 2.0F, var16.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var15)
               );
               this.pillButton(var9x, var1 + ":yes", var31, var6, var7, true, var32 == 0, var15, var16);
               this.pillButton(var9x, var1 + ":no", var30, var26, MenuGlyph.EYE_OFF, false, var32 == 1, var15, var16);
            }
         },
         () -> {
            int var4 = this.hoveredButton.getOrDefault(var1, -1);
            if (var4 >= 0) {
               this.press(var1 + (var4 == 0 ? ":yes" : ":no"));
               (var4 == 0 ? var8 : var9).run();
               this.invalidate();
            }
         },
         null
      );
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      if (this.getActiveTab() == 0 && this.addOpen && this.addRow.isEditing()) {
         switch (var1) {
            case 256:
               this.closeAdd();
               return true;
            case 257:
            case 335:
               if (!this.typedName().isEmpty()) {
                  this.submitAdd();
               }

               return true;
            case 258:
               this.completeToSuggestion();
               return true;
            default:
               this.addRow.keyPressed(var1, var2, var3);
               this.pollTyping();
               this.invalidate();
               return true;
         }
      } else {
         return super.keyPressed(var1, var2, var3);
      }
   }

   private void hint(String var1, MenuGlyph var2) {
      Font var3 = Fonts.NEW_REGULAR.getFont(4.8F);
      float var4 = var2 == null ? 0.0F : 9.0F;
      List var5 = wrapText(var1, var3, this.mainWidth() - 16.0F - var4, 4);
      float var6 = var3.height() + 2.0F;
      int var7 = this.order++;
      this.custom(var5.size() * var6 + GuiStyle.PADDING.intValue(), (var7x, var8, var9, var10, var11, var12, var13, var14) -> {
         float var15 = wave(this.listWave, var7);
         float var16 = var11 + 2.0F;
         float var17 = var10 + 8.0F + (1.0F - var15) * 8.0F;
         Color var18 = var14.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var13 * var15);
         if (var2 != null) {
            var2.draw(var7x, var17, var16 + (var3.height() - 6.0F) / 2.0F, var18);
         }

         for (String var20 : var5) {
            var7x.drawText(var3, var20, var17 + var4, var16, var18);
            var16 += var6;
         }
      });
   }

   private void offer(FriendsSectionPanel.Hint var1, String var2, Set<String> var3, List<FriendsSectionPanel.Hint> var4, List<FriendsSectionPanel.Hint> var5) {
      String var6 = var1.name();
      if (var6 != null && !var6.isBlank() && !this.isAlreadyFriend(var6)) {
         String var7 = var6.toLowerCase(Locale.ROOT);
         if (!this.isSelf(var6) && var3.add(var7)) {
            if (var7.startsWith(var2)) {
               var4.add(var1);
            } else if (var7.contains(var2)) {
               var5.add(var1);
            }
         }
      }
   }

   private UserSearchApi.II1Il11l111II11IIl exactMatch(String var1) {
      for (UserSearchApi.II1Il11l111II11IIl var3 : this.suggestions) {
         if (var3.name().equalsIgnoreCase(var1)) {
            return var3;
         }
      }

      return null;
   }

   private static CloudManager cloud() {
      if (__avt == 23070) {
         return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI() == null ? null : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().FriendPreferences();
      } else {
         throw new IllegalStateException();
      }
   }

   private boolean isNearby(String var1) {
      if (GC.world != null && var1 != null) {
         List var2 = GC.world.getPlayers();
         long var3 = System.nanoTime();
         if (this.nearbyWorld != GC.world || this.nearbyCount != var2.size() || var3 - this.nearbyAt > 4000000L) {
            this.nearbyNames.clear();

            for (AbstractClientPlayerEntity var6 : var2) {
               this.nearbyNames.add(var6.getName().getString());
            }

            this.nearbyWorld = GC.world;
            this.nearbyCount = var2.size();
            this.nearbyAt = var3;
         }

         return this.nearbyNames.contains(var1);
      } else {
         return false;
      }
   }

   private void requestCard(I111IIll11l.Ill111IlI11l var1, int var2) {
      String var3 = var1.username();
      String var4 = "request:" + var3;
      String var5 = blankToDash(var1.CosmeticsCatalog());
      this.custom(
         26.0F,
         (var5x, var6, var7, var8, var9, var10, var11, var12) -> {
            float var13 = this.appear(var4) * wave(this.listWave, var2);
            if (!(var13 <= 0.002F)) {
               var11 *= var13;
               var8 += (1.0F - var13) * 8.0F;
               float var14 = var8 + 8.0F;
               float var15 = var10 - 16.0F;
               float var16 = var9 + 1.5F;
               float var17 = 23.0F;
               boolean var18 = new MojangApi(var14, var16, var15, var17).contains(var6, var7);
               float var19 = this.hover(var4, var18);
               plate(var5x, var14, var16, var15, var17, var19, 0.0F, var11, var12);
               float var20 = 0.6F + 0.4F * (float)(0.5 + 0.5 * Math.sin(System.currentTimeMillis() / 420.0));
               var5x.drawRoundedRect(
                  var14, var16, var15, var17, II1Il11l111II11IIl.RenderScreenEvent(4.0F), var12.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var11 * 0.07F)
               );
               var5x.drawRoundedRect(
                  var14 + 1.5F,
                  var16 + 4.0F,
                  2.0F,
                  var17 - 8.0F,
                  II1Il11l111II11IIl.RenderScreenEvent(1.0F),
                  var12.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var11 * var20)
               );
               if (var18) {
                  HoverInfo.request(var3, t("gui.friends.request.desc").replace("{n}", var5));
               }

               float var21 = var16 + var17 / 2.0F;
               this.avatar(var5x, var3, var14 + 7.0F, var21 - 8.0F, 16.0F, var11, var12);
               Font var22 = Fonts.NEW_MEDIUM.getFont(4.8F);
               String var23 = t("gui.friends.accept.button");
               String var24 = t("gui.friends.decline");
               float var25 = var22.width(var24) + 12.0F + 9.0F;
               float var26 = var22.width(var23) + 12.0F + 9.0F;
               float var27 = var21 - 6.0F;
               MojangApi var28 = new MojangApi(var14 + var15 - 6.0F - var25, var27, var25, 12.0F);
               MojangApi var29 = new MojangApi(var28.WeatherRenderer() - 4.0F - var26, var27, var26, 12.0F);
               int var30 = var29.contains(var6, var7) ? 0 : (var28.contains(var6, var7) ? 1 : -1);
               this.hoveredButton.put(var4, var30);
               Font var31 = Fonts.NEW_MEDIUM.getFont(5.2F);
               Font var32 = Fonts.NEW_REGULAR.getFont(4.8F);
               float var33 = var14 + 7.0F + 16.0F + 6.0F;
               float var34 = var21 - (var31.height() + 2.0F + var32.height()) / 2.0F;
               float var35 = var29.WeatherRenderer() - 4.0F - var33;
               var5x.drawText(var31, fit(var31, var3, var35), var33, var34, var12.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var11));
               String var36 = t("gui.friends.request.want") + ("-".equals(var5) ? "" : " · " + var5);
               var5x.drawText(
                  var32, fit(var32, var36, var35), var33, var34 + var31.height() + 2.0F, var12.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var11)
               );
               this.pillButton(var5x, var4 + ":yes", var29, var23, MenuGlyph.CHECK, true, var30 == 0, var11, var12);
               this.pillButton(var5x, var4 + ":no", var28, var24, MenuGlyph.CLOSE, false, var30 == 1, var11, var12);
            }
         },
         () -> {
            int var3x = this.hoveredButton.getOrDefault(var4, -1);
            CloudManager var4x = cloud();
            if (var4x != null && var3x >= 0) {
               this.press(var4 + (var3x == 0 ? ":yes" : ":no"));
               if (var3x == 1) {
                  var4x.I1Il11IlI(var3);
               } else {
                  var4x.CosmeticsLoader(var3);
               }

               this.invalidate();
            }
         },
         null
      );
   }

   private static boolean sameNames(List<UserSearchApi.II1Il11l111II11IIl> var0, List<UserSearchApi.II1Il11l111II11IIl> var1) {
      List var2 = var1 == null ? List.of() : var1;
      if (var0.size() != var2.size()) {
         return false;
      }

      for (int var3 = 0; var3 < var2.size(); var3++) {
         if (!((UserSearchApi.II1Il11l111II11IIl)var0.get(var3))
            .name()
            .equals(((UserSearchApi.II1Il11l111II11IIl)var2.get(var3)).name())) {
            return false;
         }
      }

      return true;
   }

   private boolean isSelf(Object var1) {
      return false;
   }

   @Override
   protected int stripTabCount() {
      return 0;
   }

   private void buildCloudAside() {
      this.asideCaption("gui.friends.caption.cloud", MenuGlyph.CLOUD);
      this.asideInfo("gui.friends.link", MenuGlyph.NETWORK, () -> {
         II1Il11I11lIlII1I1l11lIlIIl1l var0 = state();
         return var0 == null ? t("gui.cloud.state.missing") : var0.IllIl1Illl1Il().label();
      }, "gui.friends.link.desc");
      this.asideInfo("gui.friends.onlineCount", MenuGlyph.FRIENDS, () -> {
         II1Il11I11lIlII1I1l11lIlIIl1l var0 = state();
         return var0 != null && var0.RenderScreenEvent() ? var0.l1111l1llIlllllllIllI1I() + " / " + var0.BcTestNerv2RotationConfig() : "-";
      }, "gui.friends.onlineCount.desc");
      II1Il11I11lIlII1I1l11lIlIIl1l var1 = state();
      if (var1 == null || !var1.RenderScreenEvent()) {
         this.asideInfo("gui.friends.reason", MenuGlyph.WARNING, () -> {
            II1Il11I11lIlII1I1l11lIlIIl1l var0 = state();
            if (var0 == null) {
               return t("gui.friends.reason.down");
            }

            if (var0.RenderScreenEvent()) {
               return "-";
            }

            String var1x = var0.note();
            if (var1x == null || var1x.isBlank()) {
               var1x = var0.lIll1l1lllIlIlIl1I();
            }

            return var1x != null && !var1x.isBlank() ? var1x : var0.IllIl1Illl1Il().label();
         }, "gui.friends.reason.desc");
         this.asideAction("gui.friends.reconnect", MenuGlyph.REFRESH, () -> t("gui.friends.reconnect.value"), () -> {
            CloudManager var0 = cloud();
            if (var0 != null) {
               var0.connect();
            }
         }, "gui.friends.reconnect.desc");
      }
   }

   private static String shortWorld(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.trim();
         int var2 = var1.indexOf(58);
         return var2 > 0 && var2 + 1 < var1.length() ? var1.substring(var2 + 1) : var1;
      } else {
         return "";
      }
   }

   private static String shareSignature() {
      l1I1lI1I11 var0 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().CloudPresence();
      return var0 == null
         ? ""
         : var0.Il111IlI1lI1I1IIIl11lll11l1I.getIndex()
            + "|"
            + var0.KeybindSetting.isEnabled()
            + "|"
            + var0.ModeSetting.isEnabled()
            + "|"
            + var0.l1l1I1Ill1ll.isEnabled()
            + "|"
            + var0.Il1Ill11IllII1.isEnabled()
            + "|"
            + var0.ListSetting.IIlI1l1l1Il1();
   }

   private void flashRow() {
      if (this.flashing()) {
         String var1 = this.flashText;
         Font var2 = Fonts.NEW_REGULAR.getFont(5.0F);
         this.asideCustom(
            var2.height() + 6.0F,
            (var3, var4, var5, var6, var7, var8, var9, var10) -> {
               long var11 = System.currentTimeMillis() - this.flashAt;
               float var13 = var11 < 180L ? (float)var11 / 180.0F : (var11 > 2200L ? Math.max(0.0F, (float)(2600L - var11) / 400.0F) : 1.0F);
               MenuGlyph.CHECK
                  .draw(
                     var3, var6 + 8.0F, var7 + 2.0F + (var2.height() - 6.0F) / 2.0F, var10.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var9 * var13)
                  );
               var3.drawText(
                  var2,
                  fit(var2, var1, var8 - 16.0F - 9.0F),
                  var6 + 8.0F + 9.0F,
                  var7 + 2.0F,
                  var10.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var9 * var13)
               );
            }
         );
      }
   }

   private static String accountName() {
      org.zenith.II1Il11l111II11IIl var0 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
      return var0 != null && var0.lI11II1lI11llI1I1lIIl() != null && var0.lI11II1lI11llI1I1lIIl().getUsername() != null
         ? var0.lI11II1lI11llI1I1lIIl().getUsername()
         : "";
   }

   private List<FriendsSectionPanel.Hint> ordered(String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();
      LinkedHashSet var5 = new LinkedHashSet();
      Set var6 = this.onlineNames();

      for (UserSearchApi.II1Il11l111II11IIl var8 : this.suggestions) {
         boolean var9 = !var6.contains(var8.name().toLowerCase(Locale.ROOT));
         this.offer(new FriendsSectionPanel.Hint(var8.name(), var9 ? "gui.friends.hint.offline" : "", var8.uid(), 0), var2, var5, var3, var4);
      }

      II1Il11I11lIlII1I1l11lIlIIl1l var11 = state();
      if (var11 != null) {
         for (I1lIl1lIIl1l111lllIlIIlIIlI1 var15 : var11.l111lIIIIIll11lI1l1lI1llIII()) {
            this.offer(new FriendsSectionPanel.Hint(var15.username(), "", var15.uid(), 0), var2, var5, var3, var4);
         }
      }

      for (String var16 : this.serverPlayers()) {
         this.offer(new FriendsSectionPanel.Hint(var16, "", 0L, 1), var2, var5, var3, var4);
      }

      var3.addAll(var4);
      List var14 = var3.size() > 6 ? var3.subList(0, 6) : var3;
      FriendsSectionPanel.Hint var17 = this.localHint(var1, var5);
      if (var17 == null) {
         return var14;
      }

      ArrayList var10 = new ArrayList(var14);
      var10.add(var17);
      return var10;
   }

   private void toggleAdd() {
      if (this.getActiveTab() != 0) {
         this.selectTab(0);
         if (!this.addOpen) {
            this.openAdd();
         }
      } else {
         if (this.addOpen) {
            this.closeAdd();
            this.invalidate();
         } else {
            this.openAdd();
         }
      }
   }

   private void suggestionCard(FriendsSectionPanel.Hint var1, String var2, int var3) {
      String var4 = "suggest:" + var1.name();
      this.custom(
         26.0F,
         (var5, var6, var7, var8, var9, var10, var11, var12) -> {
            float var13 = wave(this.suggestWave, var3);
            if (!(var13 <= 0.002F)) {
               float var14 = var11 * var13;
               float var15 = var8 + 8.0F + (1.0F - var13) * 6.0F;
               float var16 = var10 - 16.0F - (1.0F - var13) * 6.0F;
               float var17 = var9 + 1.5F;
               float var18 = 23.0F;
               boolean var19 = new MojangApi(var15, var17, var16, var18).contains(var6, var7);
               plate(var5, var15, var17, var16, var18, this.hover(var4, var19), 0.0F, var14, var12);
               if (var19) {
                  HoverInfo.request(
                     var1.name(), t(var1.addKind() == -1 ? "gui.friends.suggest.descLocal" : "gui.friends.suggest.desc").replace("{n}", var1.name())
                  );
               }

               float var20 = var17 + var18 / 2.0F;
               float var21 = var15 + 7.0F;
               this.avatar(var5, var1.name(), var1.uid(), var21, var20 - 8.0F, 16.0F, var14, var12);
               Font var22 = Fonts.NEW_MEDIUM.getFont(5.2F);
               Font var23 = Fonts.NEW_MEDIUM.getFont(4.8F);
               String var24 = t(var1.addKind() == -1 ? "gui.friends.suggest.addLocal" : "gui.friends.suggest.add");
               float var25 = var23.width(var24) + 11.0F + 9.0F;
               float var26 = 12.0F;
               MojangApi var27 = new MojangApi(var15 + var16 - 6.0F - var25, var20 - var26 / 2.0F, var25, var26);
               float var28 = this.hover(var4 + ":pill", var19);
               Color var29 = var12.getPrimaryColor().lI11lIl11Il11111llll();
               var5.drawRoundedRect(
                  var27.WeatherRenderer(),
                  var27.WeatherPresets(),
                  var27.width(),
                  var27.height(),
                  II1Il11l111II11IIl.RenderScreenEvent(var26 / 2.0F),
                  var29.CosmeticsCatalog(0.12F + var28 * 0.7F).I1lllIIlIlll(var14)
               );
               Color var30 = var29.IllI1l1l1(new Color(255, 255, 255), var28).I1lllIIlIlll(var14);
               float var31 = var27.WeatherRenderer() + (var27.width() - 9.0F - var23.width(var24)) / 2.0F;
               MenuGlyph.PLUS.draw(var5, var31, var27.WeatherPresets() + (var26 - 6.0F) / 2.0F, var30);
               var5.drawText(var23, var24, var31 + 9.0F, var27.WeatherPresets() + (var26 - var23.height()) / 2.0F, var30);
               Font var32 = Fonts.NEW_REGULAR.getFont(4.7F);
               String var33 = var1.source().isEmpty() ? "" : t(var1.source());
               float var34 = var33.isEmpty() ? 0.0F : var32.width(var33);
               if (!var33.isEmpty()) {
                  var5.drawText(
                     var32,
                     var33,
                     var27.WeatherRenderer() - 5.0F - var34,
                     var20 - var32.height() / 2.0F,
                     var12.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var14 * 0.8F)
                  );
               }

               float var35 = var21 + 16.0F + 6.0F;
               float var36 = var27.WeatherRenderer() - 9.0F - var34 - var35;
               this.drawMatchedName(var5, var22, var1.name(), var2, var35, var20 - var22.height() / 2.0F, var36, var14, var12);
            }
         },
         () -> {
            this.press(var4 + ":pill");
            this.addHint(var1);
         },
         null
      );
   }

   private void shareToggle(BooleanSetting var1, MenuGlyph var2) {
      int var3 = this.order++;
      String var4 = "share:" + var1.getKey();
      this.custom(
         28.0F,
         (var5, var6, var7, var8, var9, var10, var11, var12) -> {
            float var13 = wave(this.listWave, var3);
            if (!(var13 <= 0.002F)) {
               var11 *= var13;
               var8 += (1.0F - var13) * 8.0F;
               float var14 = var8 + 8.0F;
               float var15 = var10 - 16.0F;
               float var16 = var9 + 1.5F;
               float var17 = 25.0F;
               boolean var18 = new MojangApi(var14, var16, var15, var17).contains(var6, var7);
               float var19 = this.pick(var4, var1.isEnabled());
               plate(var5, var14, var16, var15, var17, this.hover(var4, var18), 0.0F, var11, var12);
               if (var18) {
                  HoverInfo.request(t(var1.getKey()), t(var1.getKey() + ".desc"));
               }

               float var20 = 14.0F;
               float var21 = var14 + 7.0F;
               float var22 = var16 + (var17 - var20) / 2.0F;
               var5.drawRoundedRect(
                  var21,
                  var22,
                  var20,
                  var20,
                  II1Il11l111II11IIl.RenderScreenEvent(4.0F),
                  var12.getTextTertiary()
                     .lI11lIl11Il11111llll()
                     .I1lllIIlIlll(0.18F)
                     .IllI1l1l1(var12.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(0.25F), var19)
                     .I1lllIIlIlll(var11)
               );
               var2.draw(
                  var5,
                  var21 + (var20 - 6.0F) / 2.0F,
                  var22 + (var20 - 6.0F) / 2.0F,
                  var12.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var12.getPrimaryColor().lI11lIl11Il11111llll(), var19).I1lllIIlIlll(var11)
               );
               Font var23 = Fonts.NEW_MEDIUM.getFont(5.2F);
               Font var24 = Fonts.NEW_REGULAR.getFont(4.7F);
               float var25 = var21 + var20 + 6.0F;
               float var26 = 18.0F;
               float var27 = var14 + var15 - 8.0F - var26 - 6.0F - var25;
               float var28 = var16 + (var17 - var23.height() - 2.0F - var24.height()) / 2.0F;
               var5.drawText(var23, fit(var23, t(var1.getKey()), var27), var25, var28, var12.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var11));
               var5.drawText(
                  var24,
                  fit(var24, t(var1.getKey() + ".desc"), var27),
                  var25,
                  var28 + var23.height() + 2.0F,
                  var12.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var11)
               );
               this.drawToggle(var5, var14 + var15 - 8.0F - var26, var16 + (var17 - 9.0F) / 2.0F, var26, 9.0F, var19, var11, var12);
            }
         },
         () -> {
            var1.setEnabled(!var1.isEnabled());
            this.invalidate();
         },
         null
      );
   }

   private void avatar(
      org.zenith.utility.render.display.base.Animation var1, String var2, float var3, float var4, float var5, float var6, ZenithStyle var7
   ) {
      this.avatar(var1, var2, 0L, var3, var4, var5, var6, var7);
   }

   private static void bigGlyph(
      org.zenith.utility.render.display.base.Animation var0, MenuGlyph var1, float var2, float var3, Color var4
   ) {
      var0.pushMatrix();
      var0.getMatrices().translate(var2, var3);
      var0.getMatrices().scale(2.0F, 2.0F);
      var1.draw(var0, 0.0F, 0.0F, var4);
      var0.popMatrix();
   }

   private static String blankToDash(String var0) {
      return var0 != null && !var0.isBlank() ? var0 : "-";
   }

   private void buttonsRow(String var1, String var2, MenuGlyph var3, Runnable var4, String var5, MenuGlyph var6, Runnable var7, boolean var8) {
      this.custom(19.0F, (var7x, var8x, var9, var10, var11, var12, var13, var14) -> {
         float var15 = (var12 - 16.0F - 4.0F) / 2.0F;
         MojangApi var16 = new MojangApi(var10 + 8.0F, var11 + 2.0F, var15, 15.0F);
         MojangApi var17 = new MojangApi(var10 + 8.0F + var15 + 4.0F, var11 + 2.0F, var15, 15.0F);
         int var18 = var16.contains(var8x, var9) ? 0 : (var17.contains(var8x, var9) ? 1 : -1);
         this.hoveredButton.put(var1, var18);
         float var19 = var8 ? 0.6F + 0.4F * (float)(0.5 + 0.5 * Math.sin(System.currentTimeMillis() / 300.0)) : 1.0F;
         this.pillButton(var7x, var1 + ":0", var16, t(var2), var3, false, var18 == 0, var13, var14);
         this.pillButton(var7x, var1 + ":1", var17, t(var5), var6, true, var18 == 1 && !var8, var13 * var19, var14);
      }, () -> {
         int var5x = this.hoveredButton.getOrDefault(var1, -1);
         if (var5x == 0) {
            this.press(var1 + ":0");
            var4.run();
         } else if (var5x == 1 && !var8) {
            this.press(var1 + ":1");
            var7.run();
         }
      }, null);
   }

   private FriendsSectionPanel.Hint localHint(String var1, Set<String> var2) {
      String var3 = var1.strip();
      if (!var3.isEmpty() && !this.isSelf(var3) && !this.isAlreadyFriend(var3) && !var2.contains(var3.toLowerCase(Locale.ROOT))) {
         boolean var4 = this.directoryAnswered && !this.searching && var3.equalsIgnoreCase(this.suggestFor);
         return new FriendsSectionPanel.Hint(var3, var4 ? "gui.friends.hint.local" : "gui.friends.hint.unchecked", 0L, -1);
      } else {
         return null;
      }
   }

   private float flash(String var1) {
      long var2 = this.pressedAt.getOrDefault(var1, 0L);
      if (var2 == 0L) {
         return 0.0F;
      }

      float var4 = (float)(System.currentTimeMillis() - var2) / 220.0F;
      return var4 >= 1.0F ? 0.0F : 1.0F - var4;
   }

   private void buildAddBlock() {
      if (this.addOpen || !this.noticeText.isEmpty()) {
         if (this.addOpen) {
            this.addInputField();
            this.buildSuggestions();
         }

         this.buildNotice();
         this.gap(GuiStyle.PADDING.intValue());
      }
   }

   private void askDirectory(String var1) {
      List var2 = UserSearchApi.lIIll1llIll11I11Il(var1);
      if (var2 != null) {
         this.applyDirectory(var1, var2, null);
      } else {
         this.searching = true;
         UserSearchApi.II1Il11l111II11IIl(var1, 6)
            .whenComplete((var2x, var3) -> GC.execute(() -> this.applyDirectory(var1, (List<UserSearchApi.II1Il11l111II11IIl>)var2x, var3)));
      }
   }

   private void pillButton(
      org.zenith.utility.render.display.base.Animation var1,
      String var2,
      MojangApi var3,
      String var4,
      MenuGlyph var5,
      boolean var6,
      boolean var7,
      float var8,
      ZenithStyle var9
   ) {
      float var10 = Math.min(1.0F, this.hover(var2 + ":btn", var7) + this.flash(var2) * 0.8F);
      II1Il11l111II11IIl var11 = II1Il11l111II11IIl.RenderScreenEvent(var3.height() / 2.0F);
      Color var12 = var9.getPrimaryColor().lI11lIl11Il11111llll();
      if (var6) {
         var1.drawRoundedRect(
            var3.WeatherRenderer(),
            var3.WeatherPresets(),
            var3.width(),
            var3.height(),
            var11,
            var12.CosmeticsCatalog(0.16F + var10 * 0.74F).I1lllIIlIlll(var8)
         );
      } else {
         var1.drawRoundedRect(
            var3.WeatherRenderer(),
            var3.WeatherPresets(),
            var3.width(),
            var3.height(),
            var11,
            var9.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var8 * (0.8F + var10 * 0.6F))
         );
      }

      Font var13 = Fonts.NEW_MEDIUM.getFont(4.8F);
      Color var14 = var6
         ? var12.IllI1l1l1(new Color(255, 255, 255), var10).I1lllIIlIlll(var8)
         : var9.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(var9.getTextEnable().lI11lIl11Il11111llll(), var10).I1lllIIlIlll(var8);
      float var15 = var5 == null ? 0.0F : 9.0F;
      float var16 = var3.WeatherRenderer() + (var3.width() - var15 - var13.width(var4)) / 2.0F;
      if (var5 != null) {
         var5.draw(var1, var16, var3.WeatherPresets() + (var3.height() - 6.0F) / 2.0F, var14);
      }

      var1.drawText(var13, var4, var16 + var15, var3.WeatherPresets() + (var3.height() - var13.height()) / 2.0F, var14);
   }

   String selectedFriendName() {
      return this.selectedLocal ? null : this.selected;
   }

   private void flashMessage(String var1) {
      this.flashText = var1;
      this.flashAt = System.currentTimeMillis();
      this.invalidate();
   }

   @Override
   protected List<SectionPanel.HeaderAction> headerActions() {
      return List.of(
         new SectionPanel.HeaderAction(
            "week", MenuGlyph.TIMER, null, false, () -> this.getActiveTab() == 1, () -> this.toggleTab(1), "gui.friends.tab.week", "gui.friends.week.desc"
         ),
         new SectionPanel.HeaderAction(
            "share", MenuGlyph.SHIELD, null, false, () -> this.getActiveTab() == 2, () -> this.toggleTab(2), "gui.friends.tab.share", "gui.friends.share.desc"
         ),
         new SectionPanel.HeaderAction(
            "add",
            this.addOpen ? MenuGlyph.CLOSE : MenuGlyph.PLUS,
            t(this.addOpen ? "gui.friends.hero.hide" : "gui.friends.hero.add"),
            true,
            () -> this.addOpen,
            this::toggleAdd,
            "gui.friends.caption.add",
            "gui.friends.add.desc"
         )
      );
   }

   private static float statusLit(String var0) {
      II1Il11I11lIlII1I1l11lIlIIl1l var1 = state();
      if (var1 == null) {
         return 0.0F;
      } else {
         return var1.lllIlIIIII1l(var0) == null && !var1.I1I1lI1Illl1I1Il(var0) ? 0.0F : 1.0F;
      }
   }

   private List<FriendsSectionPanel.Tile> friendTiles(String var1, I1lIl1lIIl1l111lllIlIIlIIlI1 var2) {
      CloudManager var3 = cloud();
      CloudPresence var4 = CloudPresence.III1II11I111();
      ArrayList var5 = new ArrayList();
      if (!isPendingName(var1)) {
         var5.add(
            new FriendsSectionPanel.Tile("chat", MenuGlyph.CHAT, "gui.friends.quick.chat", "gui.friends.quick.chat.desc", false, () -> this.openChat(var1))
         );
      }

      if (var2 != null && var4 != null && var4.UserSearchApi(var2.uid())) {
         var5.add(new FriendsSectionPanel.Tile("join", MenuGlyph.WORLD, "gui.friends.quick.join", "gui.friends.quick.join.desc", false, () -> {
            this.flashMessage(t("gui.friends.join.going").replace("{n}", displayName(var1)));
            var4.FriendPreferences(var2.uid());
         }));
      }

      if (var2 != null && var3 != null && var3.ll1l1111ll1llII11llI11llIIII1()) {
         CloudSocial var6 = var3.social();
         boolean var7 = var6.lIll1Il1lll111l11l1I1llllI(var2.uid());
         boolean var8 = var6.MotorClaudeRotationConfig() != null && var6.MotorClaudeRotationConfig().ll11IIll1l11l1l1111I1().size() >= 6;
         if (var7 || !var8) {
            var5.add(
               new FriendsSectionPanel.Tile(
                  "party", MenuGlyph.FRIENDS, var7 ? "gui.friends.quick.inParty" : "gui.friends.quick.party", "gui.friends.quick.party.desc", var7, () -> {
                     if (!var6.lIll1Il1lll111l11l1I1llllI(var2.uid())) {
                        var6.lI1IlIl1I11II111l11l(var2.uid());
                        this.flashMessage(t("gui.friends.party.invited").replace("{n}", displayName(var1)));
                     }
                  }
               )
            );
         }
      }

      if (var2 != null && var2.I1I1l111lI()) {
         var5.add(
            new FriendsSectionPanel.Tile("mark", MenuGlyph.GPS, "gui.friends.quick.mark", "gui.friends.quick.mark.desc", false, () -> this.markFriend(var1))
         );
      }

      return var5;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private float select(String var1, boolean var2) {
      return this.cardSelect
         .computeIfAbsent(var1, var0 -> new Animation(160L, 0.0F, Ill111IlI11l.ll1I1II1Il))
         .II1Il11l111II11IIl(var2 ? 1.0F : 0.0F);
   }

   private void drawMatchedName(
      org.zenith.utility.render.display.base.Animation var1,
      Font var2,
      String var3,
      String var4,
      float var5,
      float var6,
      float var7,
      float var8,
      ZenithStyle var9
   ) {
      Color var10 = var9.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var8);
      String var11 = fit(var2, var3, var7);
      int var12 = !var4.isEmpty() && var11.toLowerCase(Locale.ROOT).startsWith(var4.toLowerCase(Locale.ROOT)) ? var4.length() : 0;
      if (var12 != 0 && var12 <= var11.length()) {
         String var13 = var11.substring(0, var12);
         var1.drawText(var2, var13, var5, var6, var9.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var8));
         var1.drawText(var2, var11.substring(var12), var5 + var2.width(var13), var6, var10);
      } else {
         var1.drawText(var2, var11, var5, var6, var10);
      }
   }

   @Override
   protected String headerTitle() {
      return "Friends";
   }

   private void buildNotice() {
      if (!this.noticeText.isEmpty()) {
         this.noticeBox(this.noticeText);
         if (this.offerOffline) {
            String var1 = this.noticeTarget;
            this.buttonsRow(
               "notice.actions",
               "gui.friends.notice.addLocal",
               MenuGlyph.PLUS,
               () -> this.addLocal(var1),
               "gui.friends.notice.sendCloud",
               MenuGlyph.SEND,
               () -> this.addBlind(var1)
            );
         }
      }
   }

   private void drawToggle(
      org.zenith.utility.render.display.base.Animation var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8
   ) {
      Color var9 = var8.getTextTertiary()
         .lI11lIl11Il11111llll()
         .I1lllIIlIlll(0.35F)
         .IllI1l1l1(var8.getPrimaryColor().lI11lIl11Il11111llll(), var6);
      var1.drawRoundedRect(var2, var3, var4, var5, II1Il11l111II11IIl.RenderScreenEvent(var5 / 2.0F), var9.I1lllIIlIlll(var7));
      float var10 = var5 - 3.0F;
      float var11 = var2 + 1.5F + (var4 - var10 - 3.0F) * var6;
      var1.drawRoundedRect(
         var11, var3 + 1.5F, var10, var10, II1Il11l111II11IIl.RenderScreenEvent(var10 / 2.0F), new Color(255, 255, 255).I1lllIIlIlll(var7)
      );
   }

   @Override
   public boolean charTyped(char var1, int var2) {
      if (this.getActiveTab() == 0 && this.addOpen && this.addRow.isEditing()) {
         this.addRow.charTyped(var1, var2);
         this.pollTyping();
         this.invalidate();
         return true;
      } else {
         return super.charTyped(var1, var2);
      }
   }

   private void buildCloudFriendAside(String var1) {
      I1lIl1lIIl1l111lllIlIIlIIlI1 var2 = peer(var1);
      CloudManager var3 = cloud();
      this.profileCard(var1, whereLine(var1), false, this.friendTiles(var1, var2));
      this.flashRow();
      if (var2 != null && var3 != null) {
         this.party.leaderActions(var3, var2.uid());
      }

      this.asideCaption("gui.friends.caption.now", MenuGlyph.PULSE);
      this.asideInfo("gui.friends.status", MenuGlyph.NETWORK, () -> statusValue(var1, var2), "gui.friends.status.desc");
      if (var2 != null) {
         this.asideInfo("gui.friends.playingOn", MenuGlyph.SERVER, () -> {
            CloudManager var1x = cloud();
            String var2x = var1x == null ? "" : var1x.social().IIl1IlII1III1IIl1IIl(var2.uid()).mode();
            return blankToDash(IllI1l1l1.lIll1Il1lll111l11l1I1llllI(var2.server(), var2x));
         }, "gui.friends.playingOn.desc");
         this.asideInfo("gui.friends.onlineFor", MenuGlyph.PLAYTIME, () -> onlineFor(var1), "gui.friends.onlineFor.desc");
         if (var3 != null && var2.I1lIIII1III1lIlIl1l(var3.IllllI1lIIIIl1I1lll111(), var3.IIIlIIllI1I1lI111I11lIl1lIIl())) {
            this.asideInfo("gui.friends.distance", MenuGlyph.DISTANCE, () -> distanceTo(var1), "gui.friends.distance.desc");
         }
      } else {
         this.asideInfo("gui.friends.lastSeen", MenuGlyph.TIMER, () -> lastSeen(var1), "gui.friends.lastSeen.desc");
      }

      String var4 = rememberedMcName(var1);
      if (!var4.isEmpty()) {
         this.asideInfo("gui.friends.mcName", MenuGlyph.ACCOUNTS, () -> var4, "gui.friends.mcName.desc");
      }

      if (var2 != null) {
         this.asideCaption("gui.friends.caption.state", MenuGlyph.HEART);
         this.bar(
            var1, t("gui.friends.health"), MenuGlyph.HEART, () -> var2.I111II1l11(), () -> Math.max(1.0F, var2.l1Illl1lllllll1l1l1l1IlI11l1()), var0 -> DANGER
         );
         this.bar(
            var1,
            t("gui.friends.food"),
            MenuGlyph.FOOD,
            () -> (float)var2.IlII1lIIlllIlll11IIl11lIl1ll(),
            () -> 20.0F,
            var0 -> new Color(-680437)
         );
         List var5 = equipment(var2);
         if (!var5.isEmpty()) {
            this.asideCaption("gui.friends.caption.gear", MenuGlyph.CHESTPLATE);
            this.asideCustom(
               16.0F + GuiStyle.PADDING.intValue() + 2.0F,
               (var1x, var2x, var3x, var4x, var5x, var6, var7, var8) -> {
                  float var9 = var4x + 8.0F;

                  for (ItemStack var11 : var5) {
                     var1x.drawRoundedRect(
                        var9 - 1.0F,
                        var5x - 1.0F,
                        18.0F,
                        18.0F,
                        II1Il11l111II11IIl.RenderScreenEvent(3.0F),
                        var8.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.6F)
                     );
                     var1x.getMatrices().pushMatrix();
                     var1x.getMatrices().translate(var9, var5x);
                     var1x.drawItem(var11, 0, 0);
                     var1x.drawItemBar(var11, 0, 0);
                     var1x.getMatrices().popMatrix();
                     var9 += 20.0F;
                  }
               }
            );
         }

         if (!var2.II1lllIl11I1().isEmpty()) {
            this.asideInfo(
               "gui.friends.cosmetics",
               MenuGlyph.COSMETICS,
               () -> var2.II1lllIl11I1().size() + " " + t("gui.friends.cosmetics.items"),
               "gui.friends.cosmetics.desc"
            );
         }
      }

      this.voiceRows(var1, var2);
      this.friendActions(var1);
   }

   private void friendCard(String var1, boolean var2, int var3) {
      String var4 = (var2 ? "local:" : "cloud:") + var1;
      String var5 = var2 ? var1 : displayName(var1);
      String var6 = var2 ? "gui.friends.row.local.desc" : "gui.friends.row.desc";
      this.custom(
         26.0F,
         (var7, var8, var9, var10, var11, var12, var13, var14) -> {
            float var15 = this.appear(var4) * wave(this.listWave, var3);
            if (!(var15 <= 0.002F)) {
               var13 *= var15;
               var10 += (1.0F - var15) * 8.0F;
               float var16 = var10 + 8.0F;
               float var17 = var12 - 16.0F;
               float var18 = var11 + 1.5F;
               float var19 = 23.0F;
               boolean var20 = this.selectedLocal == var2 && var1.equals(this.selected);
               boolean var21 = new MojangApi(var16, var18, var17, var19).contains(var8, var9);
               float var22 = this.hover(var4, var21);
               float var23 = this.select(var4, var20);
               plate(var7, var16, var18, var17, var19, var22, 0.0F, var13, var14);
               if (var23 > 0.002F) {
                  var7.drawRoundedRect(
                     var16,
                     var18,
                     var17,
                     var19,
                     II1Il11l111II11IIl.RenderScreenEvent(4.0F),
                     var14.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var13 * 0.08F * var23)
                  );
                  float var24 = (var19 - 8.0F) * var23;
                  var7.drawRoundedRect(
                     var16 + 1.5F,
                     var18 + (var19 - var24) / 2.0F,
                     2.0F,
                     var24,
                     II1Il11l111II11IIl.RenderScreenEvent(1.0F),
                     var14.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var13)
                  );
               }

               I1lIl1lIIl1l111lllIlIIlIIlI1 var45 = var2 ? null : peer(var1);
               boolean var25 = !var2 && !isPendingName(var1);
               MojangApi var26 = new MojangApi(var16 + var17 - 6.0F - 12.0F - 4.0F, var18 + (var19 - 12.0F) / 2.0F, 16.0F, 12.0F);
               boolean var27 = var25 && var21 && var26.contains(var8, var9);
               this.hoveredButton.put(var4, var27 ? 1 : -1);
               if (var21) {
                  HoverInfo.request(var5, t(var27 ? "gui.friends.quick.chat.desc" : var6));
               }

               float var28 = var22 * 1.5F;
               float var29 = var18 + var19 / 2.0F;
               float var30 = var16 + 7.0F + var28;
               float var31 = var29 - 8.0F;
               this.avatar(var7, var1, var30, var31, 16.0F, var13, var14);
               this.drawStatusDot(var7, var4, var1, var2, var30 + 16.0F - 4.0F + 0.5F, var31 + 16.0F - 4.0F + 0.5F, var13, var14);
               float var32 = var16 + var17 - 6.0F;
               float var33 = this.hover(var4 + ":chat", var25 && var21);
               if (var33 > 0.01F) {
                  var7.drawRoundedRect(
                     var26.WeatherRenderer(),
                     var26.WeatherPresets(),
                     var26.width(),
                     var26.height(),
                     II1Il11l111II11IIl.RenderScreenEvent(var26.height() / 2.0F),
                     var14.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var13 * var33 * (var27 ? 0.95F : 0.25F))
                  );
                  MenuGlyph.CHAT
                     .draw(
                        var7,
                        var26.WeatherRenderer() + (var26.width() - 6.0F) / 2.0F,
                        var26.WeatherPresets() + (var26.height() - 6.0F) / 2.0F,
                        (var27 ? new Color(255, 255, 255) : var14.getPrimaryColor().lI11lIl11Il11111llll()).I1lllIIlIlll(var13 * var33)
                     );
                  var32 = var26.WeatherRenderer() - 4.0F;
               }

               Font var34 = Fonts.NEW_REGULAR.getFont(4.8F);
               String var35 = var2 ? "" : sideNote(var1);
               if (!var35.isEmpty() && var33 < 0.99F) {
                  var7.drawText(
                     var34,
                     var35,
                     var32 - var34.width(var35),
                     var29 - var34.height() / 2.0F,
                     var14.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var13 * (1.0F - var33))
                  );
                  var32 -= (var34.width(var35) + 5.0F) * (1.0F - var33);
               }

               if (var45 != null && var45.ll1111II11lIlIlI1l1ll1l11II1()) {
                  II11IlIlIlI1ll1 var36 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().I1lIl1lIIl1l111lllIlIIlIIlI1();
                  boolean var37 = var36 != null && var36.lIIl111Ill11lIlI11IlIl1lIIIl().llI1l111111I1lll1IIl11lllIIl1(var45.uid());
                  if (var37) {
                     II11IlIlIlI1ll1.II1Il11l111II11IIl(
                        var7,
                        var32 - 11.0F,
                        var29,
                        var36.lIIl111Ill11lIlI11IlIl1lIIIl().IlI11II1l1Ill1lllIl1(var45.uid()),
                        var14.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var13)
                     );
                     var32 -= 15.0F;
                  } else {
                     MenuGlyph.MIC.draw(var7, var32 - 6.0F, var29 - 3.0F, var14.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var13 * 0.8F));
                     var32 -= 11.0F;
                  }
               }

               Font var46 = Fonts.NEW_MEDIUM.getFont(5.2F);
               float var47 = var30 + 16.0F + 6.0F;
               float var38 = var32 - 4.0F - var47;
               float var39 = var29 - (var46.height() + 2.0F + var34.height()) / 2.0F;
               FriendPreferences var40 = prefs();
               boolean var41 = !var2 && var40 != null && var40.I1lll11Il1l1lIllIll(var1);
               float var42 = var47;
               if (var41) {
                  diamond(var7, var47 + 1.5F, var39 + var46.height() / 2.0F, 3.0F, FAVORITE.I1lllIIlIlll(var13));
                  var42 += 6.0F;
               }

               var7.drawText(
                  var46,
                  fit(var46, var5, var38 - (var42 - var47)),
                  var42,
                  var39,
                  var14.getTextSecondary()
                     .lI11lIl11Il11111llll()
                     .IllI1l1l1(var14.getTextEnable().lI11lIl11Il11111llll(), Math.max(0.55F, Math.max(var23, var22)))
                     .I1lllIIlIlll(var13)
               );
               var7.drawText(
                  var34,
                  fit(var34, this.cardNote(var1, var2), var38),
                  var47,
                  var39 + var46.height() + 2.0F,
                  var14.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var13)
               );
            }
         },
         () -> {
            if (this.hoveredButton.getOrDefault(var4, -1) == 1) {
               this.openChat(var1);
            } else {
               if (!var1.equals(this.selected) || var2 != this.selectedLocal) {
                  restart(this.cardReveal);
                  restart(this.asideWave);
               }

               this.party.clearSelection();
               this.selected = var1;
               this.selectedLocal = var2;
               this.resetAsideScroll();
               this.invalidate();
            }
         },
         null
      );
   }

   private void buildSuggestions() {
      String var1 = this.typedName();
      if (!var1.isEmpty() && !UserSearchApi.UserSearchApi(var1)) {
         List var2 = this.ordered(var1);
         if (var2.isEmpty()) {
            if (this.searching) {
               this.searchingRow();
            }
         } else {
            int var3 = 0;

            for (FriendsSectionPanel.Hint var5 : var2) {
               this.suggestionCard(var5, var1, var3++);
            }

            if (this.searching) {
               this.searchingRow();
            }
         }
      }
   }

   private static String rememberedMcName(String var0) {
      I1lIl1lIIl1l111lllIlIIlIIlI1 var1 = peer(var0);
      if (var1 != null && !var1.CosmeticsCatalog().isBlank()) {
         return var1.CosmeticsCatalog();
      }

      FriendPreferences var2 = prefs();
      return var2 == null ? "" : var2.IIlIlll11I1III1IIlIl111111ll(var0);
   }

   private void markFriend(String var1) {
      I1lIl1lIIl1l111lllIlIIlIIlI1 var2 = peer(var1);
      if (var2 != null && var2.I1I1l111lI()) {
         String var3 = CloudWaypoints.ch
            .II1Il11l111II11IIl(
               var2.ll1I1I1Il1l111l1I11Ill11I11l1(),
               var2.ll1II11l1lI1llI() + 1.0,
               var2.l11I1l1l11l111IIl1(),
               displayName(var1),
               "",
               var2.server(),
               var2.dimension()
            );
         this.flashMessage(var3.isEmpty() ? t("gui.friends.mark.done").replace("{n}", displayName(var1)) : t(var3));
      } else {
         this.flashMessage(t("gui.friends.mark.noPosition").replace("{n}", displayName(var1)));
      }
   }

   private void addHint(FriendsSectionPanel.Hint var1) {
      if (var1.addKind() == -1) {
         this.addLocal(var1.name());
      } else {
         CloudManager var2 = cloud();
         if (var2 != null) {
            if (var1.addKind() == 0) {
               if (var1.uid() > 0L && var2.prefs() != null) {
                  var2.prefs().II1Il11l111II11IIl(var1.name(), var1.uid());
               }

               this.addBlind(var1.name());
               UserSearchApi.ll1lI1l111lllllI1();
            } else if (!var2.II1Il11l111II11IIl(1, var1.name())) {
               this.setNotice(t("gui.friends.notice.offlineCloud"), var1.name(), true);
            } else {
               this.setNotice(t("gui.friends.notice.sent").replace("{n}", var1.name()), "", false);
               this.clearInput();
               this.invalidate();
            }
         }
      }
   }

   private void noticeBox(String var1) {
      Font var2 = Fonts.NEW_REGULAR.getFont(4.8F);
      List var3 = wrapText(var1, var2, this.mainWidth() - 16.0F - 14.0F, 4);
      float var4 = var2.height() + 1.5F;
      float var5 = var3.size() * var4 + 10.0F;
      if (!var1.equals(this.noticeAnimatedFor)) {
         this.noticeAnimatedFor = var1;
         restart(this.noticeAppear);
      }

      this.custom(
         var5 + GuiStyle.PADDING.intValue(),
         (var5x, var6, var7, var8, var9, var10, var11, var12) -> {
            float var13 = this.noticeAppear.II1Il11l111II11IIl(1.0F);
            float var14 = var8 + 8.0F;
            float var15 = var10 - 16.0F;
            var5x.drawRoundedRect(
               var14,
               var9,
               var15,
               var5,
               II1Il11l111II11IIl.RenderScreenEvent(4.0F),
               var12.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var11 * 0.7F * var13)
            );
            float var16 = (var5 - 6.0F) * var13;
            var5x.drawRoundedRect(
               var14 + 1.5F,
               var9 + 3.0F + (var5 - 6.0F - var16) / 2.0F,
               2.0F,
               var16,
               II1Il11l111II11IIl.RenderScreenEvent(1.0F),
               var12.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var11)
            );
            float var17 = var9 + 5.0F + (1.0F - var13) * 2.0F;

            for (String var19 : var3) {
               var5x.drawText(var2, var19, var14 + 7.0F, var17, var12.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var11 * var13));
               var17 += var4;
            }
         }
      );
   }

   private void addBlind(String var1) {
      CloudManager var2 = cloud();
      if (var2 != null && var2.II1Il11l111II11IIl(0, var1)) {
         this.setNotice((var2.RenderScreenEvent() ? t("gui.friends.notice.sent") : t("gui.friends.notice.queued")).replace("{n}", var1), "", false);
         this.clearInput();
         this.invalidate();
      } else {
         this.setNotice(t("gui.friends.notice.already").replace("{n}", var1), "", false);
      }
   }

   private boolean isSelf(String var1) {
      return GC.getSession() != null && var1.equalsIgnoreCase(GC.getSession().getUsername());
   }

   private void drawStatusDot(
      org.zenith.utility.render.display.base.Animation var1,
      String var2,
      String var3,
      boolean var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8
   ) {
      float var9 = this.barFill
         .computeIfAbsent("dot:" + var2, var0 -> new Animation(320L, 0.0F, Ill111IlI11l.ClientTickEvent))
         .II1Il11l111II11IIl(var4 ? (this.isNearby(var3) ? 1.0F : 0.0F) : statusLit(var3));
      Color var10 = var4 ? var8.getFriendColor().lI11lIl11Il11111llll() : statusColor(var3, var8);
      II1Il11I11lIlII1I1l11lIlIIl1l var11 = state();
      if (!var4 && var11 != null && var11.I1I1lI1Illl1I1Il(var3) && peer(var3) == null) {
         var9 *= 0.45F + 0.55F * (float)(0.5 + 0.5 * Math.sin(System.currentTimeMillis() / 420.0));
      }

      float var12 = 6.0F;
      var1.drawRoundedRect(
         var5 - 1.0F,
         var6 - 1.0F,
         var12,
         var12,
         II1Il11l111II11IIl.RenderScreenEvent(var12 / 2.0F),
         var8.getRightBackground().lI11lIl11Il11111llll().CosmeticsCatalog(1.0F).I1lllIIlIlll(var7)
      );
      var1.drawRoundedRect(
         var5, var6, 4.0F, 4.0F, II1Il11l111II11IIl.RenderScreenEvent(2.0F), var8.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var10, var9).I1lllIIlIlll(var7)
      );
   }

   private static void plusGlyph(
      org.zenith.utility.render.display.base.Animation var0, float var1, float var2, float var3, Color var4
   ) {
      var0.pushMatrix();
      var0.getMatrices().translate(var1, var2);
      var0.getMatrices().rotate((float)((Math.PI / 4) * var3));
      var0.drawRect(-2.5F, -0.5F, 5.0F, 1.0F, var4);
      var0.drawRect(-0.5F, -2.5F, 1.0F, 5.0F, var4);
      var0.popMatrix();
   }

   private static long uidOf(String var0) {
      II1Il11I11lIlII1I1l11lIlIIl1l var1 = state();
      long var2 = var1 == null ? 0L : var1.uidOf(displayName(var0));
      if (var2 > 0L) {
         return var2;
      }

      FriendPreferences var4 = prefs();
      return var4 == null ? 0L : var4.I111IIll11l(var0);
   }

   @Override
   protected MenuGlyph headerIcon() {
      return MenuGlyph.FRIENDS;
   }

   public void openChatWith(Predicate<String> var1) {
      this.openChatWith = var1;
   }

   private static String duration(long var0) {
      long var2 = var0 / 60000L;
      if (var2 < 1L) {
         return t("gui.time.lessMinute");
      } else if (var2 < 60L) {
         return var2 + " " + t("gui.time.min");
      } else {
         long var4 = var2 / 60L;
         if (var4 < 24L) {
            long var8 = var2 % 60L;
            return var8 == 0L ? var4 + " " + t("gui.time.hour") : var4 + " " + t("gui.time.hour") + " " + var8 + " " + t("gui.time.min");
         } else {
            long var6 = var4 / 24L;
            return var6 + " " + t("gui.time.day");
         }
      }
   }

   private String typedName() {
      String var1 = this.nick.getValue();
      return var1 == null ? "" : var1.strip();
   }

   private void addLocal(String var1) {
      org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().add(var1);
      org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().save();
      this.setNotice(t("gui.friends.notice.addedLocal").replace("{n}", var1), "", false);
      this.clearInput();
      this.invalidate();
   }

   private static FriendPreferences prefs() {
      CloudManager var0 = cloud();
      return var0 == null ? null : var0.prefs();
   }

   void selectFriendFromParty(String var1) {
      if (!var1.equals(this.selected) || this.selectedLocal) {
         restart(this.cardReveal);
         restart(this.asideWave);
      }

      this.selected = var1;
      this.selectedLocal = false;
      this.resetAsideScroll();
      this.invalidate();
   }

   void partySelectionChanged() {
      this.selected = null;
      restart(this.asideWave);
      this.resetAsideScroll();
   }

   void asideHint(String var1, MenuGlyph var2) {
      Font var3 = Fonts.NEW_REGULAR.getFont(5.0F);
      float var4 = var2 == null ? 0.0F : 9.0F;
      List var5 = wrapText(var1, var3, this.asideWidth() - 16.0F - var4, 4);
      float var6 = var3.height() + 2.0F;
      int var7 = this.asideOrder++;
      this.asideCustom(var5.size() * var6 + GuiStyle.PADDING.intValue() * 2.0F, (var7x, var8, var9, var10, var11, var12, var13, var14) -> {
         float var15 = wave(this.asideWave, var7);
         float var16 = var11 + GuiStyle.PADDING.intValue();
         float var17 = var10 + 8.0F + (1.0F - var15) * 6.0F;
         Color var18 = var14.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var13 * var15);
         if (var2 != null) {
            var2.draw(var7x, var17, var16 + (var3.height() - 6.0F) / 2.0F, var18);
         }

         for (String var20 : var5) {
            var7x.drawText(var3, var20, var17 + var4, var16, var18);
            var16 += var6;
         }
      });
   }

   private static String presenceNote(long var0) {
      CloudManager var2 = cloud();
      if (var2 != null && var2.social().l11II1IIl1IIlIll1IIl(var0)) {
         CloudSocial.I1l11IIlIIIll1l1lI1II var3 = var2.social().IIl1IlII1III1IIl1IIl(var0);
         boolean var4 = "online".equals(var3.l1II1IlIlIlIlI11I1()) || "menu".equals(var3.l1II1IlIlIlIlI11I1());
         if (var4 && var3.text().isEmpty()) {
            return "";
         } else {
            return var4 ? var3.text() : CloudPresence.l1I1IlllIlI(var3);
         }
      } else {
         return "";
      }
   }

   private static boolean matches(String var0, String var1) {
      return var1.isEmpty() || var0 != null && var0.toLowerCase(Locale.ROOT).contains(var1);
   }

   private static boolean isPendingName(String var0) {
      II1Il11I11lIlII1I1l11lIlIIl1l var1 = state();
      return var1 != null && var1.I1I1lI1Illl1I1Il(var0) && var1.lllIlIIIII1l(var0) == null;
   }

   private void buildFriendAside() {
      if (this.party.hasSelection()) {
         this.flashRow();
         this.party.buildAside(cloud());
      } else if (this.selected == null) {
         this.flashRow();
         this.buildMeAside();
         this.buildCloudAside();
         this.asideHint(t("gui.friends.aside.pick"), MenuGlyph.CHEVRON_LEFT);
      } else {
         if (this.selectedLocal) {
            this.buildLocalAside(this.selected);
         } else {
            this.buildCloudFriendAside(this.selected);
         }
      }
   }

   private static String whereLine(String var0) {
      I1lIl1lIIl1l111lllIlIIlIIlI1 var1 = peer(var0);
      II1Il11I11lIlII1I1l11lIlIIl1l var2 = state();
      if (var1 == null) {
         return t(var2 != null && var2.I1I1lI1Illl1I1Il(var0) ? "gui.friends.status.pendingLong" : "gui.friends.status.offline");
      } else {
         String var3 = blankToDash(var1.Il1ll1Il1I1IlII1());
         String var4 = shortWorld(var1.dimension());
         if ("-".equals(var3)) {
            return t("gui.friends.inMenu");
         } else {
            return !var4.isEmpty() && !"-".equals(var4) ? var3 + " · " + var4 : var3;
         }
      }
   }

   private static void diamond(
      org.zenith.utility.render.display.base.Animation var0, float var1, float var2, float var3, Color var4
   ) {
      var0.pushMatrix();
      var0.getMatrices().translate(var1, var2);
      var0.getMatrices().rotate((float)Math.toRadians(45.0));
      var0.drawRoundedRect(-var3 / 2.0F, -var3 / 2.0F, var3, var3, II1Il11l111II11IIl.RenderScreenEvent(0.6F), var4);
      var0.popMatrix();
   }

   private List<String> serverPlayers() {
      if (GC.getNetworkHandler() == null) {
         return List.of();
      }

      ArrayList var1 = new ArrayList();

      for (PlayerListEntry var3 : GC.getNetworkHandler().getPlayerList()) {
         String var4 = var3.getProfile() == null ? null : var3.getProfile().name();
         if (var4 != null && !var4.isBlank()) {
            var1.add(var4);
         }
      }

      return var1;
   }

   private void buildFriends() {
      String var1 = this.searchQuery();
      CloudManager var2 = cloud();
      II1Il11I11lIlII1I1l11lIlIIl1l var3 = state();
      FriendPreferences var4 = prefs();
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();
      ArrayList var7 = new ArrayList();
      ArrayList var8 = new ArrayList();
      if (var2 != null) {
         for (String var10 : var2.Render3DEvent().all()) {
            if (matches(var10, var1)) {
               I1lIl1lIIl1l111lllIlIIlIIlI1 var11 = peer(var10);
               if (var11 != null) {
                  var5.add(var10);
                  if (var11.I1lIIII1III1lIlIl1l(var2.IllllI1lIIIIl1I1lll111(), var2.IIIlIIllI1I1lI111I11lIl1lIIl())) {
                     var6.add(var10);
                  }
               } else if (var3 != null && var3.I1I1lI1Illl1I1Il(var10)) {
                  var7.add(var10);
               } else {
                  var8.add(var10);
               }
            }
         }
      }

      ArrayList var17 = new ArrayList();
      ArrayList var18 = new ArrayList();
      Collection var19 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().getItems();
      if (var19 != null) {
         for (String var13 : new LinkedHashSet(List.copyOf(var19))) {
            if (matches(var13, var1)) {
               (this.isNearby(var13) ? var17 : var18).add(var13);
            }
         }
      }

      if (var4 != null) {
         Comparator var20 = (var1x, var2x) -> Boolean.compare(var4.I1lll11Il1l1lIllIll(var2x), var4.I1lll11Il1l1lIllIll(var1x));
         var5.sort(var20);
         var6.sort(var20);
         var7.sort(var20);
         var8.sort(var20);
      }

      int var21 = var5.size() + var7.size() + var8.size() + var17.size() + var18.size();
      List var22 = var3 == null ? List.of() : new ArrayList<>(var3.I1l1II1IIl111IIlI1ll1l111II());
      this.linkNotice();
      this.party.build(var2);
      this.buildAddBlock();
      if (!var22.isEmpty()) {
         this.caption(t("gui.friends.caption.requests") + " · " + var22.size(), MenuGlyph.PLUS);

         for (I111IIll11l.Ill111IlI11l var15 : var22) {
            this.requestCard(var15, this.order++);
         }
      }

      int var23 = this.buildInvites(var2);
      if (var21 == 0) {
         if (var22.isEmpty() && var23 == 0) {
            this.emptyState(var1);
         }

         this.buildFriendAside();
      } else {
         int[] var24 = new int[]{var21, var5.size() + var17.size(), var6.size() + var17.size(), var7.size() + var8.size() + var18.size()};
         this.filterChips(var24);
         int var16 = 0;
         if (this.filter == 0 || this.filter == 1) {
            var16 += this.section("gui.friends.caption.online", MenuGlyph.NETWORK, var5, var17);
         }

         if (this.filter == 2) {
            var16 += this.section("gui.friends.caption.near", MenuGlyph.RADAR, var6, var17);
         }

         if (this.filter == 0 || this.filter == 3) {
            var16 += this.section("gui.friends.caption.pending", MenuGlyph.TIMER, var7, List.of());
            var16 += this.section("gui.friends.caption.offline", MenuGlyph.SLEEP, var8, var18);
         }

         if (var16 == 0) {
            this.hint(t("gui.friends.filter.empty"), MenuGlyph.FILTER);
         }

         this.buildFriendAside();
      }
   }

   private static String displayName(String var0) {
      I1lIl1lIIl1l111lllIlIIlIIlI1 var1 = peer(var0);
      return var1 == null ? var0 : var1.username();
   }

   private static String fit(Font var0, String var1, float var2) {
      return var1 != null && !var1.isEmpty() && !(var2 <= 0.0F) ? var0.clip(var1, var2) : "";
   }

   @Override
   protected void build() {
      this.tabs("gui.friends.tab.list", "gui.friends.tab.week", "gui.friends.tab.share");
      this.tabIcons(MenuGlyph.FRIENDS, MenuGlyph.TIMER, MenuGlyph.SHIELD);
      this.order = 0;
      this.asideOrder = 0;
      switch (this.getActiveTab()) {
         case 1:
            this.week.build(cloud());
            break;
         case 2:
            this.buildSharing();
            break;
         default:
            this.buildFriends();
      }
   }

   private void openAdd() {
      this.addOpen = true;
      this.addRow.beginEdit();
      this.startListWave();
      this.invalidate();
   }

   private void friendActions(String var1) {
      FriendPreferences var2 = prefs();
      if (var2 != null) {
         II1Il11I11lIlII1I1l11lIlIIl1l var3 = state();
         boolean var4 = var3 != null && var3.I1I1lI1Illl1I1Il(var1);
         this.asideCaption("gui.friends.caption.actions", MenuGlyph.ACTION);
         CloudPresence var5 = CloudPresence.III1II11I111();
         I1lIl1lIIl1l111lllIlIIlIIlI1 var6 = peer(var1);
         if (var5 != null && var6 != null && var5.I1IIIIlI1I1l11IlIIII11Il1l()) {
            this.asideAction(
               "gui.friends.quick.invite",
               MenuGlyph.SEND,
               () -> t("gui.friends.inviteHere.value"),
               () -> var5.JsonFileUtils(var6.uid()),
               "gui.friends.quick.invite.desc"
            );
         }

         this.asideAction(
            "gui.friends.favorite", MenuGlyph.PIN, () -> t(var2.I1lll11Il1l1lIllIll(var1) ? "gui.friends.favorite.on" : "gui.friends.favorite.off"), () -> {
               var2.IllI1l1l1(var1, !var2.I1lll11Il1l1lIllIll(var1));
               this.invalidate();
            }, "gui.friends.favorite.desc"
         );
         this.asideAction(
            "gui.friends.notify", MenuGlyph.MODE, () -> t(var2.CloudSocial(var1) ? "gui.value.disabled" : "gui.value.enabled"), () -> {
               var2.II1Il11l111II11IIl(var1, !var2.CloudSocial(var1));
               this.invalidate();
            }, "gui.friends.notify.desc"
         );
         String var7 = rememberedMcName(var1);
         this.asideAction(
            "gui.friends.copyNick",
            MenuGlyph.COPY,
            () -> t("gui.friends.copyNick.value"),
            () -> this.copy(var7.isEmpty() ? displayName(var1) : var7),
            "gui.friends.copyNick.desc"
         );
         this.asideAction(
            "gui.friends.block", MenuGlyph.CLOSE, () -> t(var2.CloudPresence(var1) ? "gui.friends.block.on" : "gui.value.no"), () -> {
               var2.l1I1IlllIlI(var1, !var2.CloudPresence(var1));
               this.invalidate();
            }, "gui.friends.block.desc"
         );
         this.dangerButton(
            var4 ? "gui.friends.cancelRequest" : "gui.friends.remove",
            var4 ? MenuGlyph.CLOSE : MenuGlyph.MINUS,
            var4 ? "gui.friends.cancelRequest.desc" : "gui.friends.remove.desc",
            () -> {
               CloudManager var2x = cloud();
               if (var2x != null) {
                  var2x.lllI1IIllI1II1(var1);
               }

               this.selected = null;
               this.invalidate();
            }
         );
      }
   }

   private static Color statusColor(String var0, ZenithStyle var1) {
      II1Il11I11lIlII1I1l11lIlIIl1l var2 = state();
      I1lIl1lIIl1l111lllIlIIlIIlI1 var3 = var2 == null ? null : var2.lllIlIIIII1l(var0);
      if (var3 != null) {
         CloudManager var4 = cloud();
         if (var4 != null && var4.social().l11II1IIl1IIlIll1IIl(var3.uid())) {
            String var5 = var4.social().IIl1IlII1III1IIl1IIl(var3.uid()).l1II1IlIlIlIlI11I1();
            if (!"online".equals(var5) && !var5.isEmpty()) {
               return CloudPresence.lI1lIIlIIll1(var5);
            }
         }

         return var1.getFriendColor().lI11lIl11Il11111llll();
      } else {
         return var2 != null && var2.I1I1lI1Illl1I1Il(var0) ? var1.getPrimaryColor().lI11lIl11Il11111llll() : var1.getTextTertiary().lI11lIl11Il11111llll();
      }
   }

   private static String sideNote(String var0) {
      I1lIl1lIIl1l111lllIlIIlIIlI1 var1 = peer(var0);
      CloudManager var2 = cloud();
      if (var1 != null && var2 != null) {
         return var1.I1lIIII1III1lIlIl1l(var2.IllllI1lIIIIl1I1lll111(), var2.IIIlIIllI1I1lI111I11lIl1lIIl()) ? distanceTo(var0) : "";
      } else {
         return "";
      }
   }

   private boolean flashing() {
      return !this.flashText.isEmpty() && System.currentTimeMillis() - this.flashAt < 2600L;
   }

   private void profileCard(String var1, String var2, boolean var3, List<FriendsSectionPanel.Tile> var4) {
      int var5 = this.asideOrder++;
      String var6 = (var3 ? "local:" : "cloud:") + var1;
      String var7 = "tiles:" + var1;
      float var8 = 6.0F;
      float var9 = 14.0F;
      float var10 = var8 + 26.0F + (var4.isEmpty() ? 0.0F : 6.0F + var9) + var8 + 4.0F;
      this.asideCustom(
         var10,
         (var11, var12, var13, var14, var15, var16, var17, var18) -> {
            float var19 = wave(this.asideWave, var5);
            if (!(var19 <= 0.002F)) {
               var17 *= var19;
               var14 += (1.0F - var19) * 6.0F;
               float var20 = var14 + 8.0F;
               float var21 = var16 - 16.0F;
               float var22 = var15 + 1.0F;
               plate(var11, var20, var22, var21, var10 - 4.0F, 0.0F, 0.0F, var17, var18);
               float var23 = var20 + var8;
               float var24 = var22 + var8;
               this.avatar(var11, var1, var23, var24, 26.0F, var17, var18);
               this.drawStatusDot(var11, "head:" + var6, var1, var3, var23 + 26.0F - 4.0F - 0.5F, var24 + 26.0F - 4.0F - 0.5F, var17, var18);
               float var25 = var23 + 26.0F + 6.0F;
               Font var26 = Fonts.NEW_MEDIUM.getFont(6.4F);
               Font var27 = Fonts.NEW_REGULAR.getFont(5.0F);
               float var28 = var20 + var21 - var8 - var25;
               FriendPreferences var29 = prefs();
               boolean var30 = !var3 && var29 != null && var29.I1lll11Il1l1lIllIll(var1);
               float var31 = var25;
               float var32 = var24 + (26.0F - var26.height() - 3.0F - var27.height()) / 2.0F;
               if (var30) {
                  diamond(var11, var25 + 2.0F, var32 + var26.height() / 2.0F, 3.5F, FAVORITE.I1lllIIlIlll(var17));
                  var31 += 7.0F;
               }

               var11.drawText(
                  var26,
                  fit(var26, var3 ? var1 : displayName(var1), var28 - (var31 - var25)),
                  var31,
                  var32,
                  var18.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var17)
               );
               var11.drawText(
                  var27, fit(var27, var2, var28), var25, var32 + var26.height() + 3.0F, var18.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var17)
               );
               if (!var4.isEmpty()) {
                  float var33 = var24 + 26.0F + 6.0F;
                  float var34 = var20 + var8;
                  float var35 = var20 + var21 - var8;
                  float var36 = 3.0F;
                  int var37 = -1;
                  float var38 = var35;
                  MojangApi[] var39 = new MojangApi[var4.size()];

                  for (int var40 = var4.size() - 1; var40 >= 1; var40--) {
                     var38 -= var9;
                     var39[var40] = new MojangApi(var38, var33, var9, var9);
                     var38 -= var36;
                  }

                  var39[0] = new MojangApi(var34, var33, Math.max(var9, var38 - var34), var9);
                  Font var54 = Fonts.NEW_MEDIUM.getFont(4.8F);

                  for (int var41 = 0; var41 < var4.size(); var41++) {
                     FriendsSectionPanel.Tile var42 = (FriendsSectionPanel.Tile)var4.get(var41);
                     MojangApi var43 = var39[var41];
                     boolean var44 = var43.contains(var12, var13);
                     if (var44) {
                        var37 = var41;
                        HoverInfo.request(t(var42.label()), t(var42.note()));
                     }

                     float var45 = this.hover(var7 + var42.key(), var44);
                     float var46 = this.flash(var7 + var42.key());
                     II1Il11l111II11IIl var47 = II1Il11l111II11IIl.RenderScreenEvent(var43.height() / 2.0F);
                     Color var48;
                     if (var41 == 0) {
                        var11.drawRoundedRect(
                           var43.WeatherRenderer(),
                           var43.WeatherPresets(),
                           var43.width(),
                           var43.height(),
                           var47,
                           var18.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var17 * (0.82F + 0.18F * Math.max(var45, var46)))
                        );
                        var48 = new Color(255, 255, 255).I1lllIIlIlll(var17);
                     } else {
                        var11.drawRoundedRect(
                           var43.WeatherRenderer(),
                           var43.WeatherPresets(),
                           var43.width(),
                           var43.height(),
                           var47,
                           var18.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var17 * (1.0F + 0.8F * var45 + 0.6F * var46))
                        );
                        if (var42.active()) {
                           var11.drawRoundedRect(
                              var43.WeatherRenderer(),
                              var43.WeatherPresets(),
                              var43.width(),
                              var43.height(),
                              var47,
                              var18.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var17 * 0.18F)
                           );
                        }

                        var48 = var18.getTextSecondary()
                           .lI11lIl11Il11111llll()
                           .IllI1l1l1(var18.getPrimaryColor().lI11lIl11Il11111llll(), Math.max(var45, var42.active() ? 1.0F : 0.0F))
                           .I1lllIIlIlll(var17);
                     }

                     if (var41 == 0 && var43.width() > var9 + 4.0F) {
                        String var49 = fit(var54, t(var42.label()), var43.width() - 9.0F - 10.0F);
                        float var50 = var43.WeatherRenderer() + (var43.width() - 9.0F - var54.width(var49)) / 2.0F;
                        var42.icon().draw(var11, var50, var43.WeatherPresets() + (var43.height() - 6.0F) / 2.0F, var48);
                        var11.drawText(var54, var49, var50 + 9.0F, var43.WeatherPresets() + (var43.height() - var54.height()) / 2.0F, var48);
                     } else {
                        var42.icon()
                           .draw(
                              var11,
                              var43.WeatherRenderer() + (var43.width() - 6.0F) / 2.0F,
                              var43.WeatherPresets() + (var43.height() - 6.0F) / 2.0F,
                              var48
                           );
                     }
                  }

                  this.hoveredButton.put(var7, var37);
               }
            }
         },
         () -> {
            int var3x = this.hoveredButton.getOrDefault(var7, -1);
            if (var3x >= 0 && var3x < var4.size()) {
               this.press(var7 + ((FriendsSectionPanel.Tile)var4.get(var3x)).key());
               ((FriendsSectionPanel.Tile)var4.get(var3x)).action().run();
               this.invalidate();
            }
         },
         null
      );
   }

   public void devOpenAdd(String var1) {
      this.selectTab(0);
      this.openAdd();
      if (var1 != null && !var1.isEmpty()) {
         this.nick.setValue(var1);
         this.pollTyping();
      }

      this.invalidate();
   }

   private boolean isAlreadyFriend(String var1) {
      CloudManager var2 = cloud();
      if (var2 != null && var2.Render3DEvent().l1l1I1I1II1Il1l1lI(var1)) {
         return true;
      }

      Collection var3 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().getItems();
      if (var3 == null) {
         return false;
      }

      for (String var5 : List.copyOf(var3)) {
         if (var5.equalsIgnoreCase(var1)) {
            return true;
         }
      }

      return false;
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
      long var10 = var3 > 0L ? var3 : uidOf(var2);
      Identifier var12 = var10 > 0L ? CloudAvatarApi.get(Long.toString(var10)) : null;
      II1Il11l111II11IIl var13 = II1Il11l111II11IIl.RenderScreenEvent(var7 / 2.0F);
      if (var12 != null) {
         float var16 = this.avatarFade
            .computeIfAbsent(var10, var0 -> new Animation(220L, 0.0F, Ill111IlI11l.ll1I1II1Il))
            .II1Il11l111II11IIl(1.0F);
         if (var16 < 1.0F) {
            var1.drawRoundedRect(
               var5, var6, var7, var7, var13, var9.getSurfaceEnableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var8 * 2.4F * (1.0F - var16))
            );
         }

         var1.drawRoundedTexture(var12, var5, var6, var7, var7, var13, Color.Sa.I1lllIIlIlll(var8 * var16));
      } else {
         var1.drawRoundedRect(var5, var6, var7, var7, var13, var9.getSurfaceEnableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var8 * 2.4F));
         String var14 = var2 != null && !var2.isEmpty() ? var2.substring(0, 1).toUpperCase(Locale.ROOT) : "?";
         Font var15 = Fonts.NEW_MEDIUM.getFont(var7 * 0.5F);
         var1.drawText(
            var15,
            var14,
            var5 + (var7 - var15.width(var14)) / 2.0F,
            var6 + (var7 - var15.height()) / 2.0F,
            var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var8)
         );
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
      float var7,
      ZenithStyle var8
   ) {
      var0.drawRoundedRect(
         var1,
         var2,
         var3,
         var4,
         II1Il11l111II11IIl.RenderScreenEvent(4.0F),
         var8.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * (0.45F + 0.25F * var5 + 0.3F * var6))
      );
      if (var6 > 0.002F) {
         float var9 = (var3 - 10.0F) * var6;
         var0.drawRoundedRect(
            var1 + (var3 - var9) / 2.0F,
            var2 + var4 - 2.0F,
            var9,
            1.5F,
            II1Il11l111II11IIl.RenderScreenEvent(0.75F),
            var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * var6)
         );
      }
   }

   @Override
   protected float asideAlpha() {
      return this.selected == null ? 1.0F : this.cardReveal.II1Il11l111II11IIl(1.0F);
   }

   @Override
   protected String sectionDescription() {
      return "gui.friends.desc";
   }

   private static String lambda$buildCloudFriendAside$50() {
      return null;
   }

   void partyNotice(String var1) {
      this.flashMessage(var1);
   }

   private static String statusValue(String var0, I1lIl1lIIl1l111lllIlIIlIIlI1 var1) {
      if (var1 == null) {
         return t(isPendingName(var0) ? "gui.friends.status.pending" : "gui.friends.status.offline");
      }

      String var2 = presenceNote(var1.uid());
      return var2.isEmpty() ? t("gui.friends.status.online") : var2;
   }

   private static I1lIl1lIIl1l111lllIlIIlIIlI1 peer(String var0) {
      II1Il11I11lIlII1I1l11lIlIIl1l var1 = state();
      return var1 == null ? null : var1.lllIlIIIII1l(var0);
   }

   private void linkNotice() {
      II1Il11I11lIlII1I1l11lIlIIl1l var1 = state();
      if (var1 == null || !var1.RenderScreenEvent()) {
         int var2 = this.order++;
         Font var3 = Fonts.NEW_REGULAR.getFont(4.8F);
         float var4 = var3.height() + 10.0F;
         this.custom(
            var4,
            (var4x, var5, var6, var7, var8, var9, var10, var11) -> {
               float var12 = wave(this.listWave, var2);
               if (!(var12 <= 0.002F)) {
                  var10 *= var12;
                  var7 += (1.0F - var12) * 8.0F;
                  II1Il11I11lIlII1I1l11lIlIIl1l var13 = state();
                  float var16 = 1.0F;
                  String var14;
                  Color var15;
                  if (var13 == null) {
                     var14 = t("gui.cloud.state.missing");
                     var15 = DANGER;
                  } else {
                     if (var13.RenderScreenEvent()) {
                        return;
                     }

                     if (var13.IllIl1Illl1Il() == II1Il11I11lIlII1I1l11lIlIIl1l.II1Il11l111II11IIl.lIIll1l1IlIlII1Il) {
                        var14 = var13.IllIl1Illl1Il().label();
                        var15 = new Color(-680437);
                        var16 = 0.45F + 0.55F * (float)(0.5 + 0.5 * Math.sin(System.currentTimeMillis() / 220.0));
                     } else {
                        String var17 = var13.note();
                        if (var17 == null || var17.isBlank()) {
                           var17 = var13.lIll1l1lllIlIlIl1I();
                        }

                        var14 = var17 != null && !var17.isBlank() ? var17 : var13.IllIl1Illl1Il().label();
                        var15 = DANGER;
                     }
                  }

                  float var23 = var7 + 8.0F;
                  float var18 = var8 + 2.0F;
                  float var19 = var4 - 4.0F;
                  var4x.drawRoundedRect(
                     var23, var18, var9 - 16.0F, var19, II1Il11l111II11IIl.RenderScreenEvent(4.0F), var15.CosmeticsCatalog(0.08F).I1lllIIlIlll(var10)
                  );
                  float var20 = 3.0F;
                  var4x.drawRoundedRect(
                     var23 + 6.0F,
                     var18 + (var19 - var20) / 2.0F,
                     var20,
                     var20,
                     II1Il11l111II11IIl.RenderScreenEvent(var20 / 2.0F),
                     var15.I1lllIIlIlll(var10 * var16)
                  );
                  var4x.drawText(
                     var3,
                     fit(var3, var14, var9 - 16.0F - 18.0F),
                     var23 + 6.0F + var20 + 4.0F,
                     var18 + (var19 - var3.height()) / 2.0F,
                     var11.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var10)
                  );
               }
            }
         );
      }
   }

   private static ItemStack stackOf(I111IIll11l.Animation var0) {
      if (var0 != null && !var0.isEmpty()) {
         Identifier var1 = Identifier.tryParse(var0.RotationManager());
         if (var1 != null && Registries.ITEM.containsId(var1)) {
            Item var2 = (Item)Registries.ITEM.get(var1);
            if (var2 == Items.AIR) {
               return ItemStack.EMPTY;
            }

            ItemStack var3 = new ItemStack(var2, Math.max(1, Math.min(127, var0.count())));
            if (var0.IlI1111II1l1lI() > 0) {
               var3.setDamage(var0.IlI1111II1l1lI());
            }

            return var3;
         } else {
            return ItemStack.EMPTY;
         }
      } else {
         return ItemStack.EMPTY;
      }
   }

   private void buildSharing() {
      l1I1lI1I11 var1 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().CloudPresence();
      this.shareHero(var1);
      this.caption("gui.friends.caption.cosmetics", MenuGlyph.COSMETICS);
      this.shareTiles(var1);
      this.caption("gui.friends.caption.shareWhat", MenuGlyph.EYE_OFF);
      this.shareToggle(var1.KeybindSetting, MenuGlyph.GPS);
      this.shareToggle(var1.Il1Ill11IllII1, MenuGlyph.WORLD);
      this.shareToggle(var1.ModeSetting, MenuGlyph.HEART);
      this.shareToggle(var1.l1l1I1Ill1ll, MenuGlyph.CHESTPLATE);
      this.caption("gui.friends.caption.social", MenuGlyph.FRIENDS);
      this.shareToggle(var1.NumberSetting, MenuGlyph.WORLD);
      this.shareToggle(var1.StringSetting, MenuGlyph.PIN);
      this.shareToggle(var1.GroupSetting, MenuGlyph.TIMER);
      this.caption("gui.friends.caption.presence", MenuGlyph.PULSE);
      this.shareToggle(var1.lll111ll1I1l11l1, MenuGlyph.COMBAT);
      this.setting(var1.ll1lI111IIIIIIIlIl11I11II);
      this.caption("gui.friends.caption.notify", MenuGlyph.WARNING);
      this.shareToggle(var1.lIIIllIIIlIl1l1I1111lI1II11, MenuGlyph.CHAT);
      this.shareToggle(var1.l1Il1l1l11l, MenuGlyph.FRIENDS);
      this.caption("gui.friends.caption.accent", MenuGlyph.COLOR);
      this.setting(var1.ListSetting);
      this.hint(t("gui.friends.share.hint"), MenuGlyph.SPARKLE);
      this.buildCloudAside();
      this.asideHint(t("gui.friends.share.private"), MenuGlyph.LOCK);
   }

   private static void restart(Animation var0) {
      var0.reset(0.0F);
      var0.IllI1l1l1(1.0F);
   }

   private void shareTiles(l1I1lI1I11 var1) {
      int var2 = this.order++;
      String var3 = "cosmetics";
      String[][] var4 = new String[][]{
         {"cloud.share.cosmeticsVisibility.everyone", "gui.friends.share.everyone.note"},
         {"cloud.share.cosmeticsVisibility.friends", "gui.friends.share.friends.note"},
         {"cloud.share.cosmeticsVisibility.nobody", "gui.friends.share.nobody.note"}
      };
      MenuGlyph[] var5 = new MenuGlyph[]{MenuGlyph.WORLD, MenuGlyph.FRIENDS, MenuGlyph.LOCK};
      float var6 = 28.0F;
      this.custom(
         var6,
         (var7, var8, var9, var10, var11, var12, var13, var14) -> {
            float var15 = wave(this.listWave, var2);
            if (!(var15 <= 0.002F)) {
               var13 *= var15;
               var10 += (1.0F - var15) * 8.0F;
               float var16 = 4.0F;
               float var17 = var10 + 8.0F;
               float var18 = (var12 - 16.0F - var16 * 2.0F) / 3.0F;
               int var19 = -1;

               for (int var20 = 0; var20 < 3; var20++) {
                  float var21 = var17 + var20 * (var18 + var16);
                  float var22 = var11 + 2.0F;
                  float var23 = var6 - 4.0F;
                  boolean var24 = new MojangApi(var21, var22, var18, var23).contains(var8, var9);
                  if (var24) {
                     var19 = var20;
                     HoverInfo.request(t("cloud.share.cosmeticsVisibility"), t(var4[var20][1]));
                  }

                  float var25 = this.pick(var3 + var20, var1.Il111IlI1lI1I1IIIl11lll11l1I.getIndex() == var20);
                  plate(var7, var21, var22, var18, var23, this.hover(var3 + var20, var24), var25, var13, var14);
                  Font var26 = Fonts.NEW_MEDIUM.getFont(5.2F);
                  Font var27 = Fonts.NEW_REGULAR.getFont(4.7F);
                  String var28 = t(var4[var20][0]);
                  var28 = var28.isEmpty() ? var28 : var28.substring(0, 1).toUpperCase(Locale.ROOT) + var28.substring(1);
                  Color var29 = var14.getTextSecondary()
                     .lI11lIl11Il11111llll()
                     .IllI1l1l1(var14.getTextEnable().lI11lIl11Il11111llll(), var25);
                  var5[var20]
                     .draw(
                        var7,
                        var21 + 5.0F,
                        var22 + 4.0F + (var26.height() - 6.0F) / 2.0F,
                        var14.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var14.getPrimaryColor().lI11lIl11Il11111llll(), var25).I1lllIIlIlll(var13)
                     );
                  var7.drawText(var26, fit(var26, var28, var18 - 10.0F - 9.0F), var21 + 5.0F + 9.0F, var22 + 4.0F, var29.I1lllIIlIlll(var13));
                  var7.drawText(
                     var27,
                     fit(var27, t(var4[var20][1]), var18 - 10.0F),
                     var21 + 5.0F,
                     var22 + 4.0F + var26.height() + 2.0F,
                     var14.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var13)
                  );
               }

               this.hoveredButton.put(var3, var19);
            }
         },
         () -> {
            int var3x = this.hoveredButton.getOrDefault(var3, -1);
            if (var3x >= 0) {
               var1.Il111IlI1lI1I1IIIl11lll11l1I.getValues().get(var3x).IIllI1lIlI11II1IllI();
               this.invalidate();
            }
         },
         null
      );
   }

   private int section(String var1, MenuGlyph var2, List<String> var3, List<String> var4) {
      int var5 = var3.size() + var4.size();
      if (var5 == 0) {
         return 0;
      }

      this.caption(t(var1) + " · " + var5, var2);

      for (String var7 : var3) {
         this.friendCard(var7, false, this.order++);
      }

      for (String var9 : var4) {
         this.friendCard(var9, true, this.order++);
      }

      return var5;
   }

   private static String onlineFor(String var0) {
      FriendPreferences var1 = prefs();
      long var2 = var1 == null ? 0L : var1.CloudManager(var0);
      return var2 <= 0L ? t("gui.friends.justJoined") : duration(var2);
   }

   private void searchingRow() {
      this.custom(
         16.0F,
         (var0, var1, var2, var3, var4, var5, var6, var7) -> {
            Font var8 = Fonts.NEW_REGULAR.getFont(4.8F);
            String var9 = t("gui.friends.suggest.searching");
            float var10 = 0.55F + 0.45F * (float)(0.5 + 0.5 * Math.sin(System.currentTimeMillis() / 260.0));
            MenuGlyph.SEARCH.draw(var0, var3 + 8.0F, var4 + 5.0F, var7.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var6 * var10));
            var0.drawText(
               var8, var9, var3 + 8.0F + 9.0F, var4 + (16.0F - var8.height()) / 2.0F, var7.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var6 * var10)
            );
            float var11 = 3.0F;
            float var12 = var3 + 8.0F + 9.0F + var8.width(var9) + 4.0F;

            for (int var13 = 0; var13 < 3; var13++) {
               float var14 = (float)(0.5 + 0.5 * Math.sin(System.currentTimeMillis() / 220.0 - var13 * 0.7));
               var0.drawRoundedRect(
                  var12 + var13 * (var11 + 2.0F),
                  var4 + (16.0F - var11) / 2.0F,
                  var11,
                  var11,
                  II1Il11l111II11IIl.RenderScreenEvent(var11 / 2.0F),
                  var7.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var6 * (0.25F + 0.55F * var14))
               );
            }
         }
      );
   }

   private static long accountUid() {
      org.zenith.II1Il11l111II11IIl var0 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
      if (var0 != null && var0.lI11II1lI11llI1I1lIIl() != null && var0.lI11II1lI11llI1I1lIIl().I1Il11IlI() != null) {
         try {
            return Long.parseLong(var0.lI11II1lI11llI1I1lIIl().I1Il11IlI().trim());
         } catch (NumberFormatException var2) {
            return 0L;
         }
      } else {
         return 0L;
      }
   }

   private void addInputField() {
      int var1 = this.order++;
      String var2 = "add.field";
      this.custom(
         26.0F,
         (var3, var4, var5, var6, var7, var8, var9, var10) -> {
            float var11 = wave(this.listWave, var1);
            if (!(var11 <= 0.002F)) {
               var9 *= var11;
               float var12 = var6 + 8.0F + (1.0F - var11) * 8.0F;
               float var13 = var8 - 16.0F;
               float var14 = var7 + 2.0F;
               float var15 = 22.0F;
               boolean var16 = this.addRow.isEditing();
               float var17 = this.hover(var2 + ":focus", var16);
               MojangApi var18 = new MojangApi(var12, var14, var13, var15);
               boolean var19 = var18.contains(var4, var5);
               var3.drawRoundedRect(
                  var12,
                  var14,
                  var13,
                  var15,
                  II1Il11l111II11IIl.RenderScreenEvent(var15 / 2.0F),
                  var10.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var9 * (2.0F + this.hover(var2 + ":hot", var19) * 0.8F))
               );
               var3.drawRoundedBorder(
                  var12,
                  var14,
                  var13,
                  var15,
                  0.15F,
                  II1Il11l111II11IIl.RenderScreenEvent(var15 / 2.0F),
                  var10.getFieldBorder()
                     .lI11lIl11Il11111llll()
                     .IllI1l1l1(var10.getPrimaryColor().lI11lIl11Il11111llll(), var17)
                     .I1lllIIlIlll(var9 * (1.4F + var17))
               );
               float var20 = var12 + 9.0F;
               MenuGlyph.SEARCH
                  .draw(
                     var3,
                     var20,
                     var14 + (var15 - 6.0F) / 2.0F,
                     var10.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var10.getPrimaryColor().lI11lIl11Il11111llll(), var17).I1lllIIlIlll(var9)
                  );
               String var21 = this.typedName();
               boolean var22 = !var21.isEmpty();
               Font var23 = Fonts.NEW_MEDIUM.getFont(5.2F);
               String var24 = t(this.searching ? "gui.friends.add.wait" : "gui.friends.add");
               MenuGlyph var25 = this.searching ? MenuGlyph.SEARCH : MenuGlyph.PLUS;
               float var26 = Fonts.NEW_MEDIUM.getFont(4.8F).width(var24) + 20.0F + 9.0F;
               float var27 = var15 - 5.0F;
               MojangApi var28 = new MojangApi(var12 + var13 - 3.0F - var26, var14 + 2.5F, var26, var27);
               float var29 = 11.0F;
               MojangApi var30 = new MojangApi(var28.WeatherRenderer() - 4.0F - var29, var14 + (var15 - var29) / 2.0F, var29, var29);
               float var31 = var20 + 6.0F + 6.0F;
               float var32 = (var22 ? var30.WeatherRenderer() : var28.WeatherRenderer()) - 6.0F;
               float var33 = var14 + (var15 - var23.height()) / 2.0F;
               if (var22) {
                  String var34 = fit(var23, var21, var32 - var31);
                  float var35 = var31 + var23.width(var34);
                  var3.drawText(var23, var34, var31, var33, var10.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var9));
                  if (var16 && System.currentTimeMillis() % 1000L < 550L) {
                     var3.drawRoundedRect(
                        var35 + 0.5F,
                        var33 - 0.5F,
                        1.0F,
                        var23.height() + 1.0F,
                        II1Il11l111II11IIl.RenderScreenEvent(0.5F),
                        var10.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var9)
                     );
                  }
               } else {
                  float var43 = var16 && System.currentTimeMillis() % 1000L < 550L ? 1.0F : 0.0F;
                  if (var43 > 0.0F) {
                     var3.drawRoundedRect(
                        var31 + 0.5F,
                        var33 - 0.5F,
                        1.0F,
                        var23.height() + 1.0F,
                        II1Il11l111II11IIl.RenderScreenEvent(0.5F),
                        var10.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var9)
                     );
                  }

                  var3.drawText(
                     var23, t("gui.friends.nick.hint"), var31 + var43 + 2.0F, var33, var10.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var9 * 0.8F)
                  );
               }

               byte var44 = -1;
               if (var22) {
                  boolean var45 = var30.contains(var4, var5);
                  if (var45) {
                     var44 = 1;
                  }

                  float var36 = this.hover(var2 + ":clear", var45);
                  var3.drawRoundedRect(
                     var30.WeatherRenderer(),
                     var30.WeatherPresets(),
                     var30.width(),
                     var30.height(),
                     II1Il11l111II11IIl.RenderScreenEvent(var29 / 2.0F),
                     var10.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var9 * (0.4F + var36 * 0.5F))
                  );
                  plusGlyph(
                     var3,
                     var30.WeatherRenderer() + var29 / 2.0F,
                     var30.WeatherPresets() + var29 / 2.0F,
                     1.0F,
                     var10.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(var10.getTextEnable().lI11lIl11Il11111llll(), var36).I1lllIIlIlll(var9)
                  );
                  boolean var37 = var28.contains(var4, var5);
                  if (var37 && !this.searching) {
                     var44 = 0;
                  }

                  float var38 = this.hover(var2 + ":pill", var37 && !this.searching);
                  float var39 = this.searching ? 0.6F + 0.4F * (float)(0.5 + 0.5 * Math.sin(System.currentTimeMillis() / 300.0)) : 1.0F;
                  var3.drawRoundedRect(
                     var28.WeatherRenderer(),
                     var28.WeatherPresets(),
                     var28.width(),
                     var28.height(),
                     II1Il11l111II11IIl.RenderScreenEvent(var27 / 2.0F),
                     var10.getPrimaryColor()
                        .lI11lIl11Il11111llll()
                        .IllI1l1l1(new Color(255, 255, 255), var38 * 0.15F)
                        .I1lllIIlIlll(var9 * var39)
                  );
                  Font var40 = Fonts.NEW_MEDIUM.getFont(4.8F);
                  float var41 = var28.WeatherRenderer() + (var28.width() - 9.0F - var40.width(var24)) / 2.0F;
                  var25.draw(
                     var3,
                     var41,
                     var28.WeatherPresets() + (var28.height() - 6.0F) / 2.0F,
                     new Color(255, 255, 255).I1lllIIlIlll(var9 * var39)
                  );
                  var3.drawText(
                     var40,
                     var24,
                     var41 + 9.0F,
                     var28.WeatherPresets() + (var28.height() - var40.height()) / 2.0F,
                     new Color(255, 255, 255).I1lllIIlIlll(var9 * var39)
                  );
               }

               this.hoveredButton.put(var2, Integer.valueOf(var44));
               if (var19 && var44 < 0) {
                  HoverInfo.request(t("gui.friends.caption.add"), t("gui.friends.add.desc"));
               }
            }
         },
         () -> {
            int var2x = this.hoveredButton.getOrDefault(var2, -1);
            if (var2x == 0) {
               this.press(var2 + ":pill");
               this.submitAdd();
            } else if (var2x == 1) {
               this.press(var2 + ":clear");
               this.clearInput();
               if (!this.addRow.isEditing()) {
                  this.addRow.beginEdit();
               }

               this.invalidate();
            } else if (!this.addRow.isEditing()) {
               this.addRow.beginEdit();
               this.invalidate();
            }
         },
         null
      );
   }

   private void buildLocalAside(String var1) {
      this.profileCard(var1, t(this.isNearby(var1) ? "gui.friends.nearbyWorld" : "gui.friends.localFriend"), true, List.of());
      this.flashRow();
      this.asideCaption("gui.friends.caption.now", MenuGlyph.PULSE);
      this.asideInfo("gui.friends.storedIn", MenuGlyph.STORAGE, () -> t("gui.friends.storedIn.value"), "gui.friends.storedIn.desc");
      this.asideInfo("gui.friends.near", MenuGlyph.RADAR, () -> t(this.isNearby(var1) ? "gui.value.yes" : "gui.value.no"), "gui.friends.near.desc");
      this.asideCaption("gui.friends.caption.actions", MenuGlyph.ACTION);
      this.asideAction("gui.friends.invite", MenuGlyph.SEND, () -> t("gui.friends.invite.value"), () -> {
         CloudManager var2 = cloud();
         if (var2 != null) {
            var2.II1Il11l111II11IIl(0, var1);
         }

         this.flashMessage(t("gui.friends.notice.queued").replace("{n}", var1));
      }, "gui.friends.invite.desc");
      this.asideAction("gui.friends.copyNick", MenuGlyph.COPY, () -> t("gui.friends.copyNick.value"), () -> this.copy(var1), "gui.friends.copyNick.desc");
      this.dangerButton("gui.friends.remove", MenuGlyph.MINUS, "gui.friends.remove.local.desc", () -> {
         org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().llI11Il1II1ll1I1IIIII11(var1);
         org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().save();
         this.selected = null;
         this.invalidate();
      });
   }

   public static final class Hint {
      private final String name;
      private final String source;
      private final long uid;
      private final int addKind;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private Hint(String var1, String var2, long var3, int var5) {
         this.name = var1;
         this.source = var2;
         this.uid = var3;
         this.addKind = var5;
      }

      @Override
      public final String toString() {
         return "Hint[" + "name=" + this.name + ", " + "source=" + this.source + ", " + "uid=" + this.uid + ", " + "addKind=" + this.addKind + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.name, this.source, this.uid, this.addKind);
      }
   }

   public static final class Tile {
      private final String key;
      private final MenuGlyph icon;
      private final String label;
      private final String note;
      private final boolean active;
      private final Runnable action;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private Tile(String var1, MenuGlyph var2, String var3, String var4, boolean var5, Runnable var6) {
         this.key = var1;
         this.icon = var2;
         this.label = var3;
         this.note = var4;
         this.active = var5;
         this.action = var6;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.key, this.icon, this.label, this.note, this.active, this.action);
      }

      @Override
      public final String toString() {
         return "Tile[" + "key=" + this.key + ", " + "icon=" + this.icon + ", " + "label=" + this.label + ", " + "note=" + this.note + ", " + "active=" + this.active + ", " + "action=" + this.action + "]";
      }
   }
}
