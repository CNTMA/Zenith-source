package org.zenith.client.screens.nlgui.panel;

import java.lang.runtime.ObjectMethods;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.util.Identifier;
import org.zenith.Color;
import org.zenith.I111IIll11l;
import org.zenith.I1lIl1lIIl1l111lllIlIIlIIlI1;
import org.zenith.II1Il11I11lIlII1I1l11lIlIIl1l;
import org.zenith.CloudManager;
import org.zenith.Il1III11llIlIlIl1l1IlI1IIlI;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.TextBox;
import org.zenith.CloudAvatarApi;
import org.zenith.StoreManager;
import org.zenith.UserSearchApi;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.base.cloud.site.I1lIIII1III1lIlIl1l;
import org.zenith.base.cloud.site.IllI1l1l1;
import org.zenith.base.cloud.site.l1I1IlllIlI;
import org.zenith.base.cloud.site.l1lll11l1l;
import org.zenith.base.cloud.site.lIIl11l111lIIl1ll;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.render.CloudWaypoints;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.chat.ChatCards;
import org.zenith.client.screens.nlgui.chat.ChatCompose;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.II1Il11l111II11IIl;
import org.zenith.utility.render.display.base.MojangApi;

public class CloudChatSectionPanel extends SectionPanel {
   private static final int TAB_GLOBAL = 0;
   private static final int TAB_DIRECT = 1;
   private static final float INPUT_HEIGHT = 20.0F;
   private static final float ERROR_ROW = 7.0F;
   private static final float BUBBLE_PAD_X = 7.0F;
   private static final float BUBBLE_PAD_Y = 5.0F;
   private static final float BUBBLE_GAP = 3.0F;
   private static final float BUBBLE_ROUND = 5.0F;
   private static final float BUBBLE_TAIL = 1.5F;
   private static final float TIME_GAP = 6.0F;
   private static final float CONTACT_HEIGHT = 24.0F;
   private static final float ASIDE_WIDTH = 138.0F;
   private static final float AVATAR = 16.0F;
   private static final float PEER_BAR = 24.0F;
   private static final SimpleDateFormat TIME = new SimpleDateFormat("HH:mm", Locale.ROOT);
   private static final Color ERROR_COLOR = new Color(232, 120, 108);
   private static final Map<String, SimpleDateFormat> DAY = new HashMap<>();
   private static final long ROSTER_MS = 5000L;
   private static final long POLL_MS = 2000L;
   private static final int MAX_PREVIEWS = 64;
   private static final int TAG_RESERVE = 120;
   private TextBox input;
   private int lastCount = -1;
   private int lastTab = -1;
   private int lastColumn = -1;
   private String lastStatus = "";
   private String lastQuery = "";
   private boolean stickToEnd = true;
   private final Animation messageArrival = new Animation(200L, 1.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation focusAnimation = new Animation(160L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation listReveal = new Animation(320L, 1.0F, Ill111IlI11l.ll1I1II1Il);
   private final Map<Long, Animation> selectFade = new ConcurrentHashMap<>();
   private final Map<Long, Animation> avatarFade = new ConcurrentHashMap<>();
   private final Map<Long, String> avatarPaths = new ConcurrentHashMap<>();
   private final Map<Long, String> knownRoles = new ConcurrentHashMap<>();
   private final Animation cardReveal = new Animation(240L, 1.0F, Ill111IlI11l.ll1I1II1Il);
   private boolean cardClosing;
   private final Map<Long, Animation> contactHover = new ConcurrentHashMap<>();
   private final Map<Long, Animation> unreadPop = new ConcurrentHashMap<>();
   private final Map<Long, Animation> onlineFade = new ConcurrentHashMap<>();
   private final Map<String, Animation> glyphHover = new ConcurrentHashMap<>();
   private final Map<String, Animation> cellHover = new ConcurrentHashMap<>();
   private final Map<String, Animation> stickerFade = new ConcurrentHashMap<>();
   private final Animation pickerAnimation = new Animation(220L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation packPlateX = new Animation(180L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation packPlateWidth = new Animation(180L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private boolean packPlateReady;
   private final Animation pendingAnimation = new Animation(200L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation peerBarAnimation = new Animation(220L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private long barUid;
   private String barName = "";
   private final Animation noticeAnimation = new Animation(200L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation errorAnimation = new Animation(200L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private String shownNotice = "";
   private String shownError = "";
   private String shownLabel = "";
   private boolean wantFocus;
   private boolean blurred;
   private long peerUid;
   private String peerName = "";
   private long selectedUid;
   private String selectedName = "";
   private String selectedMcName = "";
   private String draft = "";
   private String draftTag = "";
   private String pendingTag = "";
   private String pendingLabel = "";
   private boolean pickerOpen;
   private int pickerPack;
   private MojangApi pickerBounds;
   private MojangApi pickerAt;
   private MojangApi coordsButton;
   private MojangApi inventoryButton;
   private MojangApi stickerButton;
   private MojangApi pendingButton;
   private long deleteMenuMessage;
   private long deleteMenuPeer;
   private MojangApi deleteMenuBounds;
   private float deleteMenuAnchorTop = Float.NaN;
   private final Animation deleteMenuAnimation = new Animation(160L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation deleteMenuHover = new Animation(120L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private static final long DYING_MS = 240L;
   private static final int DYING_MAX = 4;
   private static final int FEED_NODE_GLOBAL = 0;
   private static final int FEED_NODE_DIRECT = 1;
   private static final int FEED_SITE_GLOBAL = 2;
   private final List<CloudChatSectionPanel.Ghost> ghosts = new ArrayList<>();
   private final Map<Long, I111IIll11l.l1I1IlllIlI> knownNodeGlobal = new LinkedHashMap<>();
   private final Map<Long, StoreManager.l1I1IlllIlI> knownNodeDirect = new LinkedHashMap<>();
   private final Map<Long, org.zenith.base.cloud.site.MojangApi.l1I1IlllIlI> knownSiteGlobal = new LinkedHashMap<>();
   private long knownDirectPeer = -1L;
   private volatile List<StoreManager.l1IIl11lI> online = List.of();
   private volatile List<StoreManager.l1I1IlllIlI> conversation = List.of();
   private final Object conversationLock = new Object();
   private final Map<Long, String> previews = new ConcurrentHashMap<>();
   private volatile long lastPoll;
   private int seenDirectSeq;
   private volatile long lastRoster;
   private volatile long polledPeer = -1L;
   private boolean dayBroke;
   private long peerUnderFor = -1L;
   private int peerUnderStamp = -1;
   private String peerUnderText = "";
   private volatile String error = "";
   private volatile String notice = "";
   private volatile long noticeAt;
   private volatile int revision;
   private int seenRevision;
   private int stickersPrepared = -1;
   private int seenSiteRevision;
   private final Animation globalPick = new Animation(160L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation globalHover = new Animation(130L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Map<CloudChatSectionPanel.BubbleKey, CloudChatSectionPanel.BubbleLayout> bubbleLayouts = new LinkedHashMap<CloudChatSectionPanel.BubbleKey, CloudChatSectionPanel.BubbleLayout>(
      256, 0.75F, true
   ) {
      private static final int __avt = 23070;

      @Override
      protected boolean removeEldestEntry(Entry<CloudChatSectionPanel.BubbleKey, CloudChatSectionPanel.BubbleLayout> var1) {
         if (__avt == 23070) {
            return this.size() > 768;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   };
   private static final Color ROLE_ADMIN = new Color(255, 98, 98);
   private static final Color ROLE_SUPPORT = new Color(92, 196, 255);
   private static final Color ROLE_MEDIA = new Color(190, 140, 255);
   private static final Color ROLE_PRIVATE = new Color(255, 204, 84);
   private static final Color ROLE_OPUS = new Color(88, 224, 160);
   private static final Color ROLE_AUTOBUY = new Color(255, 160, 80);
   private static final Color ROLE_ALPHA = new Color(110, 168, 255);
   private static final Color ROLE_LEGACY = new Color(165, 176, 194);
   private static final float ROLE_FONT = 4.4F;
   private static final float ROLE_PAD_X = 2.2F;
   private static final float ROLE_PAD_Y = 0.6F;
   private static final float ROLE_GAP = 3.0F;
   private static final Map<CloudChatSectionPanel.ClipKey, String> CLIPS = new LinkedHashMap<CloudChatSectionPanel.ClipKey, String>(64, 0.75F, true) {
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      protected boolean removeEldestEntry(Entry<CloudChatSectionPanel.ClipKey, String> var1) {
         if (__avt == 23070) {
            return this.size() > 256;
         } else {
            throw new IllegalStateException();
         }
      }
   };
   private static final int __avt = __aetherealVaultGate();

   private void renderDeleteMenu(org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, ZenithStyle var5) {
      float var6 = this.deleteMenuAnimation.II1Il11l111II11IIl(this.deleteMenuMessage != 0L ? 1.0F : 0.0F);
      MojangApi var7 = this.mainViewport();
      if (!(var6 <= 0.01F) && var7 != null) {
         Il1III11llIlIlIl1l1IlI1IIlI.flush();
         Font var8 = Fonts.NEW_MEDIUM.getFont(5.0F);
         String var9 = t("gui.chat.delete");
         float var10 = 9.0F;
         float var11 = var8.width(var9) + var10 + 16.0F;
         float var12 = 15.0F;
         float var13 = var7.WeatherRenderer() + var7.width() - var11 - 7.0F;
         float var14 = Float.isNaN(this.deleteMenuAnchorTop)
            ? var7.WeatherPresets() + 4.0F
            : Math.max(var7.WeatherPresets() + 4.0F, this.deleteMenuAnchorTop - var12 - 2.0F);
         float var15 = var14 - (1.0F - var6) * 5.0F;
         float var16 = var4 * var6;
         this.deleteMenuBounds = new MojangApi(var13, var15, var11, var12);
         var1.drawRoundedRect(
            var13,
            var15,
            var11,
            var12,
            II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() * 0.6F),
            var5.getPanelLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var16)
         );
         var1.drawRoundedBorder(
            var13,
            var15,
            var11,
            var12,
            0.5F,
            II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() * 0.6F),
            var5.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var16 * 2.5F)
         );
         boolean var17 = this.deleteMenuBounds.contains(var2, var3);
         float var18 = this.deleteMenuHover.II1Il11l111II11IIl(var17 ? 1.0F : 0.0F);
         if (var18 > 0.01F) {
            var1.drawRoundedRect(
               var13 + 1.0F,
               var15 + 1.0F,
               var11 - 2.0F,
               var12 - 2.0F,
               II1Il11l111II11IIl.RenderScreenEvent(Math.max(1.0F, GuiStyle.ROUND.intValue() * 0.6F - 1.0F)),
               var5.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var16 * var18)
            );
         }

         Color var19 = ERROR_COLOR.IllI1l1l1(Color.Sa, var18 * 0.2F).I1lllIIlIlll(var16);
         MenuGlyph.CLOSE.draw(var1, var13 + 8.0F, var15 + (var12 - 6.0F) / 2.0F, var19);
         var1.drawText(var8, var9, var13 + 8.0F + var10, var15 + (var12 - var8.height()) / 2.0F, var19);
      } else {
         this.deleteMenuBounds = null;
      }
   }

   private String labelOfTag(String var1) {
      lIIl11l111lIIl1ll var2 = lIIl11l111lIIl1ll.I1lllII11Il(var1).GroupSetting().stream().findFirst().orElse(null);
      if (var2 == null) {
         return "";
      }

      return switch (var2.kind()) {
         case "coord" -> t("gui.chat.attach.coords");
         case "inv" -> t("gui.chat.attach.inventory");
         default -> "";
      };
   }

   private static String roleLabel(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         return switch (var0) {
            case "Administrator" -> t("gui.chat.role.admin");
            case "Support" -> t("gui.chat.role.support");
            case "Media" -> t("gui.chat.role.media");
            case "Opus", "Recode" -> "OPUS";
            case "User" -> "";
            default -> var0.toUpperCase(Locale.ROOT);
         };
      } else {
         return "";
      }
   }

   private static int fitting(String var0, Font var1, float var2) {
      int var3 = 1;

      while (var3 < var0.length() && var1.width(var0.substring(0, var3 + 1)) <= var2) {
         var3++;
      }

      return var3;
   }

   private static String previewOf(String var0) {
      lIIl11l111lIIl1ll.l1I1IlllIlI var1 = lIIl11l111lIIl1ll.I1lllII11Il(var0);
      if (!var1.text().isEmpty()) {
         return var1.text().replace('\r', ' ').replace('\n', ' ');
      } else if (var1.lIIIllIIIlIl1l1I1111lI1II11()) {
         return t("gui.chat.attachBroken");
      } else if (var1.KeyEvent("st")) {
         return t("gui.chat.attach.sticker");
      } else if (var1.KeyEvent("coord")) {
         return t("gui.chat.attach.coords");
      } else {
         return var1.KeyEvent("inv") ? t("gui.chat.attach.inventory") : "";
      }
   }

   @Override
   protected float mainWidth() {
      return 242.0F;
   }

   private boolean sendBody(String var1) {
      boolean var2 = this.getActiveTab() == 1;
      int var3 = !siteMode() ? 256 : (var2 ? 1000 : 500);
      String var4 = var1;
      if (siteMode()) {
         String var5 = ChatCompose.whereTag();
         if (!var5.isEmpty() && var4.length() + var5.length() + 1 <= var3) {
            var4 = var4 + " " + var5;
         }
      }

      String var11 = lIIl11l111lIIl1ll.l1IIl11lI(var4, var3);
      if (!var11.isBlank()
         && (
            var11.length() >= var4.length()
               || lIIl11l111lIIl1ll.I1lllII11Il(var11).GroupSetting().size() >= lIIl11l111lIIl1ll.I1lllII11Il(var4).GroupSetting().size()
         )) {
         var4 = var11;
         this.stickToEnd = true;
         if (var2) {
            long var12 = this.openPeerUid();
            if (var12 == 0L) {
               this.error = t("gui.chat.pickPeer");
               this.revision++;
               return false;
            } else if (siteMode()) {
               direct().IllI1l1l1(var12, var4).whenComplete((var3x, var4x) -> {
                  if (var4x != null) {
                     if (this.openPeerUid() == var12) {
                        this.restoreDraft(var4x, true);
                     } else {
                        this.error = siteError(var4x);
                        this.revision++;
                     }
                  } else {
                     this.error = "";
                     this.revision++;
                  }
               });
               return true;
            } else {
               StoreManager var8 = store();
               if (var8 == null) {
                  this.error = t("gui.chat.storeUnavailable");
                  this.revision++;
                  return false;
               } else {
                  String var9 = var4;
                  var8.II1Il11l111II11IIl(var12, var4).whenComplete((var4x, var5x) -> {
                     boolean var6x = this.openPeerUid() != var12;
                     if (var5x != null) {
                        if (var6x) {
                           this.error = shortError(var5x);
                           this.revision++;
                        } else {
                           this.restoreDraft(var5x, false);
                        }
                     } else {
                        if (!var6x) {
                           synchronized (this.conversationLock) {
                              ArrayList var8x = new ArrayList<>(this.conversation);
                              var8x.add(var4x);
                              this.conversation = Collections.unmodifiableList(var8x);
                           }
                        }

                        this.rememberPreview(var12, var9);
                        this.error = "";
                        this.revision++;
                     }
                  });
                  return true;
               }
            }
         } else {
            if (siteMode()) {
               global().EventSetScreen(var4).whenComplete((var1x, var2x) -> {
                  if (var2x != null) {
                     this.restoreDraft(var2x, true);
                  } else {
                     this.error = "";
                     this.revision++;
                  }
               });
               return true;
            }

            CloudManager var6 = cloud();
            if (var6 != null && var6.l1I1IlllIlI(0, var4)) {
               return true;
            }

            II1Il11I11lIlII1I1l11lIlIIl1l var7 = state();
            this.error = var7 != null && !var7.RenderScreenEvent() ? var7.IllIl1Illl1Il().label() : t("gui.chat.sendFailed");
            this.revision++;
            return false;
         }
      } else {
         this.error = t("gui.chat.tooLong");
         this.revision++;
         return false;
      }
   }

   @Override
   protected String sectionDescription() {
      return "gui.chat.desc";
   }

   private static String clip(String var0, Font var1, float var2) {
      if (var0 != null && !(var1.width(var0) <= var2)) {
         CloudChatSectionPanel.ClipKey var3 = new CloudChatSectionPanel.ClipKey(var0, var1, var2);
         String var4 = CLIPS.get(var3);
         if (var4 != null) {
            return var4;
         }

         String var5 = var1.clip(var0, var2);
         CLIPS.put(var3, var5);
         return var5;
      } else {
         return var0 == null ? "" : var0;
      }
   }

   private static Font whereFont() {
      return Fonts.NEW_REGULAR.getFont(4.4F);
   }

   private void buildSiteGlobal() {
      org.zenith.base.cloud.site.MojangApi var1 = global();
      long var2 = var1.lI1lIIlIIll11llllll11();
      List var4 = var1.Il1ll111lIIlI1ll11lIIl();
      org.zenith.base.cloud.site.MojangApi.l1I1IlllIlI var5 = var1.I1lIl1l1lllIlll1lIlI1l1lIl1I1();
      if (var5 != null) {
         this.pinnedBar(var5);
      }

      org.zenith.base.cloud.site.MojangApi.l1I1IlllIlI var6 = var4.isEmpty()
         ? null
         : (org.zenith.base.cloud.site.MojangApi.l1I1IlllIlI)var4.get(var4.size() - 1);
      LinkedHashMap var7 = new LinkedHashMap();

      for (org.zenith.base.cloud.site.MojangApi.l1I1IlllIlI var9 : var4) {
         if (var9.lIllIIIll11llIlll1ll1l() > 0L) {
            var7.put(var9.lIllIIIll11llIlll1ll1l(), var9);
         }
      }

      int var24 = this.ghosts.size();
      this.knownSiteGlobal
         .forEach(
            (var4x, var5x) -> {
               if (!var7.containsKey(var4x)) {
                  this.ghosts
                     .add(
                        new CloudChatSectionPanel.Ghost(
                           2, var5x.name(), var5x.role(), var5x.body(), var5x.Ill11lI1lIlllIl(), var2 != 0L && var5x.Il1111IIl1I1lll1I11IlI() == var2
                        )
                     );
               }
            }
         );
      this.forgetGone(var24);
      this.knownSiteGlobal.clear();
      this.knownSiteGlobal.putAll(var7);
      String var25 = null;
      boolean var10 = false;
      long var11 = 0L;

      for (Object var14 : this.mergeWithGhosts(var4, 2)) {
         if (var14 instanceof CloudChatSectionPanel.Ghost var26) {
            boolean var27 = startsRun(var26.author, var26.mine, var25, var10);
            var11 = this.daySeparator(var11, var26.time);
            var27 = var27 || this.dayBroke;
            this.dayBroke = false;
            var25 = var26.author;
            var10 = var26.mine;
            this.ghostBubble(var26, var27);
         } else {
            org.zenith.base.cloud.site.MojangApi.l1I1IlllIlI var15 = (org.zenith.base.cloud.site.MojangApi.l1I1IlllIlI)var14;
            boolean var16 = var2 != 0L && var15.Il1111IIl1I1lll1I11IlI() == var2;
            this.rememberAvatar(var15.Il1111IIl1I1lll1I11IlI(), var15.l1l11lII1I());
            this.rememberRole(var15.Il1111IIl1I1lll1I11IlI(), var15.role());
            boolean var17 = startsRun(var15.name(), var16, var25, var10);
            var11 = this.daySeparator(var11, var15.Ill11lI1lIlllIl());
            var17 = var17 || this.dayBroke;
            this.dayBroke = false;
            var25 = var15.name();
            var10 = var16;
            long var18 = var15.Il1111IIl1I1lll1I11IlI();
            String var20 = var15.name();
            long var21 = var15.lIllIIIll11llIlll1ll1l();
            boolean var23 = var16 || global().I1lIl1llIIllI1llI1l();
            this.bubble(
               var20,
               var18,
               var15.role(),
               var15.body(),
               var15.Ill11lI1lIlllIl(),
               var16,
               var17,
               var15 == var6,
               false,
               var16 ? null : () -> this.selectFromChat(var18, var20),
               var23 ? () -> this.openDeleteMenu(var21) : null
            );
         }
      }
   }

   private static String fitRole(String var0, float var1) {
      if (var0 != null && !var0.isEmpty()) {
         String var2 = roleFont().clip(var0, var1 - 4.4F);
         return var2 == null ? "" : var2;
      } else {
         return "";
      }
   }

   private float reveal(int var1) {
      float var2 = this.listReveal.II1Il11l111II11IIl(1.0F);
      float var3 = Math.min(0.5F, var1 * 0.06F);
      return var2 <= var3 ? 0.0F : Math.min(1.0F, (var2 - var3) / Math.max(0.05F, 1.0F - var3));
   }

   private MenuGlyph peerUnderIcon(long var1, String var3) {
      if (siteMode()) {
         return var3.equals(t("gui.chat.peer.site")) ? MenuGlyph.CLOUD : MenuGlyph.SERVER;
      } else {
         II1Il11I11lIlII1I1l11lIlIIl1l var4 = state();
         I1lIl1lIIl1l111lllIlIIlIIlI1 var5 = var4 == null ? null : var4.CloudManager(var1);
         if (var5 == null) {
            return MenuGlyph.SLEEP;
         } else {
            return var5.CosmeticsCatalog().isEmpty() ? MenuGlyph.NETWORK : MenuGlyph.MULTIPLAYER;
         }
      }
   }

   private static float roleHeight() {
      return roleFont().height() + 1.2F;
   }

   private void restoreDraft(Throwable var1, boolean var2) {
      String var3 = var2 ? siteError(var1) : shortError(var1);
      MinecraftClient.getInstance().execute(() -> {
         this.error = var3;
         if (this.input != null && this.input.getText().isEmpty() && !this.draft.isEmpty()) {
            this.input.setText(this.draft);
            this.input.llIl1l1lII1IllIIlI1(this.draft.length());
         }

         if (this.pendingTag.isEmpty() && !this.draftTag.isEmpty()) {
            this.pendingTag = this.draftTag;
            this.pendingLabel = this.labelOfTag(this.draftTag);
         }

         this.revision++;
      });
   }

   private void buildGlobal() {
      if (siteMode()) {
         this.buildSiteGlobal();
      } else {
         II1Il11I11lIlII1I1l11lIlIIl1l var1 = state();
         CloudManager var2 = cloud();
         if (var1 != null && var2 != null) {
            long var3 = var2.llIll1lIlIIlIlII();
            List var5 = this.globalMessages(var1);
            I111IIll11l.l1I1IlllIlI var6 = var5.isEmpty() ? null : (I111IIll11l.l1I1IlllIlI)var5.get(var5.size() - 1);
            LinkedHashMap var7 = new LinkedHashMap();

            for (I111IIll11l.l1I1IlllIlI var9 : var5) {
               if (var9.lIllIIIll11llIlll1ll1l() > 0L) {
                  var7.put(var9.lIllIIIll11llIlll1ll1l(), var9);
               }
            }

            int var23 = this.ghosts.size();
            this.knownNodeGlobal.forEach((var4, var5x) -> {
               if (!var7.containsKey(var4)) {
                  this.ghosts.add(new CloudChatSectionPanel.Ghost(0, var5x.username(), "", var5x.text(), var5x.time(), var3 != 0L && var5x.uid() == var3));
               }
            });
            this.forgetGone(var23);
            this.knownNodeGlobal.clear();
            this.knownNodeGlobal.putAll(var7);
            String var24 = null;
            boolean var10 = false;
            long var11 = 0L;

            for (Object var14 : this.mergeWithGhosts(var5, 0)) {
               if (var14 instanceof CloudChatSectionPanel.Ghost var25) {
                  boolean var26 = startsRun(var25.author, var25.mine, var24, var10);
                  var11 = this.daySeparator(var11, var25.time);
                  var26 = var26 || this.dayBroke;
                  this.dayBroke = false;
                  var24 = var25.author;
                  var10 = var25.mine;
                  this.ghostBubble(var25, var26);
               } else {
                  I111IIll11l.l1I1IlllIlI var15 = (I111IIll11l.l1I1IlllIlI)var14;
                  boolean var16 = var3 != 0L && var15.uid() == var3;
                  String var17 = var15.username();
                  boolean var18 = startsRun(var17, var16, var24, var10);
                  var11 = this.daySeparator(var11, var15.time());
                  var18 = var18 || this.dayBroke;
                  this.dayBroke = false;
                  var24 = var17;
                  var10 = var16;
                  long var19 = var15.uid();
                  long var21 = var15.lIllIIIll11llIlll1ll1l();
                  this.bubble(
                     var17,
                     var19,
                     "",
                     var15.text(),
                     var15.time(),
                     var16,
                     var18,
                     var15 == var6,
                     false,
                     var16 ? null : () -> this.selectFromChat(var19, var17),
                     var16 && var21 > 0L ? () -> this.openDeleteMenu(var21) : null
                  );
               }
            }
         } else {
            this.knownNodeGlobal.clear();
         }
      }
   }

   private void copyCoords(lIIl11l111lIIl1ll var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.keyboard != null) {
         var2.keyboard.setClipboard(ChatCards.coordText(var1));
         this.notice = t("gui.chat.coordsCopied");
         this.noticeAt = System.currentTimeMillis();
      }
   }

   private static String clipText(String var0) {
      return var0 != null && var0.length() > 40 ? var0.substring(0, 39) + "…" : var0;
   }

   private void buildDirect() {
      if (!this.hasPeer()) {
         this.knownNodeDirect.clear();
         this.knownDirectPeer = -1L;
         this.ghosts.removeIf(var0 -> var0.feed == 1);
      } else if (siteMode()) {
         this.buildSiteConversation();
      } else {
         if (this.peerUid != this.knownDirectPeer) {
            this.knownDirectPeer = this.peerUid;
            this.knownNodeDirect.clear();
            this.ghosts.removeIf(var0 -> var0.feed == 1);
         }

         CloudManager var1 = cloud();
         long var2 = var1 == null ? 0L : var1.llIll1lIlIIlIlII();
         List var4 = this.conversation;
         StoreManager.l1I1IlllIlI var5 = var4.isEmpty() ? null : (StoreManager.l1I1IlllIlI)var4.get(var4.size() - 1);
         LinkedHashMap var6 = new LinkedHashMap();

         for (StoreManager.l1I1IlllIlI var8 : var4) {
            if (var8.lIllIIIll11llIlll1ll1l_R1() > 0L) {
               var6.put(var8.lIllIIIll11llIlll1ll1l_R1(), var8);
            }
         }

         int var20 = this.ghosts.size();
         this.knownNodeDirect
            .forEach(
               (var4x, var5x) -> {
                  if (!var6.containsKey(var4x)) {
                     this.ghosts
                        .add(
                           new CloudChatSectionPanel.Ghost(
                              1, var5x.IIlI1I11II1l1l11Il(), "", var5x.text(), var5x.time(), var5x.l1Ill1lI1Il1IllIIIIllI1() == var2
                           )
                        );
                  }
               }
            );
         this.forgetGone(var20);
         this.knownNodeDirect.clear();
         this.knownNodeDirect.putAll(var6);
         String var21 = null;
         boolean var9 = false;
         long var10 = 0L;

         for (Object var13 : this.mergeWithGhosts(var4, 1)) {
            if (var13 instanceof CloudChatSectionPanel.Ghost var22) {
               boolean var23 = !var22.mine && (!var22.author.equals(var21) || var9);
               var10 = this.daySeparator(var10, var22.time);
               var23 = var23 || this.dayBroke && !var22.mine;
               this.dayBroke = false;
               var21 = var22.author;
               var9 = var22.mine;
               this.ghostBubble(var22, var23);
            } else {
               StoreManager.l1I1IlllIlI var14 = (StoreManager.l1I1IlllIlI)var13;
               boolean var15 = var14.l1Ill1lI1Il1IllIIIIllI1() == var2;
               String var16 = var14.IIlI1I11II1l1l11Il();
               boolean var17 = !var15 && (!var16.equals(var21) || var9);
               var10 = this.daySeparator(var10, var14.time());
               var17 = var17 || this.dayBroke && !var15;
               this.dayBroke = false;
               var21 = var16;
               var9 = var15;
               long var18 = var14.lIllIIIll11llIlll1ll1l_R1();
               this.bubble(
                  var16,
                  var15 ? 0L : this.peerUid,
                  "",
                  var14.text(),
                  var14.time(),
                  var15,
                  var17,
                  var14 == var5,
                  false,
                  null,
                  var15 && var18 > 0L ? () -> this.openDeleteMenu(var18, this.peerUid) : null
               );
            }
         }
      }
   }

   private static I1lIIII1III1lIlIl1l direct() {
      return I1lIIII1III1lIlIl1l.ll1lI111IIIIIIIlIl11I11II();
   }

   private void buildNodeOnlineAside() {
      II1Il11I11lIlII1I1l11lIlIIl1l var1 = state();
      List var2 = this.online;
      this.asideCaption(t("gui.chat.caption.online") + " · " + var2.size(), MenuGlyph.NETWORK);
      if (!this.error.isEmpty()) {
         this.asideInfo("gui.chat.error", MenuGlyph.WARNING, () -> this.error, "gui.chat.error.list.desc");
      }

      if (!var2.isEmpty()) {
         CloudManager var11 = cloud();
         long var4 = var11 == null ? 0L : var11.llIll1lIlIIlIlII();
         int var6 = 0;

         for (StoreManager.l1IIl11lI var8 : var2) {
            boolean var9 = var8.uid() == var4;
            int var10 = var6++;
            this.asideCustom(24.0F, (var4x, var5, var6x, var7, var8x, var9x, var10x, var11x) -> {
               float var12 = this.reveal(var10);
               this.renderOnlineRow(var4x, var7 + (1.0F - var12) * 8.0F, var8x, var9x, var10x * var12, var11x, var8, var9);
            }, () -> this.selectFromChat(var8.uid(), var8.username()), () -> false);
         }
      } else {
         boolean var3 = var1 != null && var1.RenderScreenEvent();
         this.asideInfo(var3 ? "gui.chat.listEmpty" : "gui.chat.noLink", var3 ? MenuGlyph.MINUS : MenuGlyph.WARNING, () -> "", "gui.chat.listEmpty.desc");
      }
   }

   private void bubble(
      String var1, long var2, String var4, String var5, long var6, boolean var8, boolean var9, boolean var10, boolean var11, Runnable var12, Runnable var13
   ) {
      this.bubble(var1, var2, var4, var5, var6, var8, var9, var10, var11, var12, var13, 1.0F);
   }

   private void buildSelectedAside() {
      CloudManager var1 = cloud();
      II1Il11I11lIlII1I1l11lIlIIl1l var2 = state();
      boolean var3 = var1 != null && var1.Render3DEvent().l1l1I1I1II1Il1l1lI(this.selectedName);
      boolean var4 = var2 != null && var2.I1I1lI1Illl1I1Il(this.selectedName);
      this.asideCustom(24.0F + GuiStyle.PADDING.intValue(), (var1x, var2x, var3x, var4x, var5, var6, var7, var8) -> {
         float var9 = this.cardReveal.II1Il11l111II11IIl(this.cardClosing ? 0.0F : 1.0F);
         float var10 = (1.0F - var9) * 10.0F;
         float var11 = var7 * var9;
         this.avatar(var1x, this.selectedUid, this.selectedName, var4x + 8.0F + var10, var5, 24.0F, var11, var8);
         Font var12 = Fonts.NEW_MEDIUM.getFont(5.6F);
         Font var13 = Fonts.NEW_REGULAR.getFont(4.8F);
         float var14 = var4x + 8.0F + 24.0F + 5.0F + var10;
         float var15 = var6 - 16.0F - 24.0F - 5.0F;
         String var16 = this.knownRoles.get(this.selectedUid);
         String var17 = fitRole(roleLabel(var16), var15 * 0.5F);
         float var18 = var17.isEmpty() ? 0.0F : 3.0F + roleWidth(var17);
         String var19 = clip(this.selectedName, var12, var15 - var18);
         var1x.drawText(var12, var19, var14, var5 + 2.0F, var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var11));
         if (!var17.isEmpty()) {
            drawRole(var1x, var17, var16, var14 + var12.width(var19) + 3.0F, var5 + 2.0F + (var12.height() - roleHeight()) / 2.0F, var11, var8);
         }

         String var20 = this.selectedMcName.isEmpty() ? t("gui.chat.mcUnknown") : this.selectedMcName;
         float var21 = var5 + 2.0F + var12.height() + 3.0F;
         Color var22 = var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var11);
         MenuGlyph.MULTIPLAYER.draw(var1x, var14, var21 + (var13.height() - 6.0F) / 2.0F, var22);
         float var23 = 9.0F;
         var1x.drawText(var13, clip(var20, var13, var15 - var23), var14 + var23, var21, var22);
      });
      if (siteMode() || var3 && !var4) {
         this.asideAction("gui.friends.write", MenuGlyph.CHAT, () -> t("gui.chat.write.direct"), () -> {
            this.openPeer(this.selectedUid, this.selectedName);
            this.selectTab(1);
         }, "gui.chat.write.desc");
      }

      if (var4) {
         this.asideInfo("gui.chat.request", MenuGlyph.TIMER, () -> t("gui.chat.request.sent"), "gui.chat.request.desc");
      } else if (!var3) {
         this.asideAction("gui.chat.addFriend", MenuGlyph.FRIENDS, () -> t("gui.chat.addFriend.value"), () -> {
            CloudManager var1x = cloud();
            boolean var2x = var1x != null && var1x.II1Il11l111II11IIl(0, this.selectedName);
            this.notice = t(var2x ? "gui.chat.addFriend.sent" : "gui.chat.addFriend.already");
            this.noticeAt = System.currentTimeMillis();
            this.invalidate();
         }, "gui.chat.addFriend.desc");
      }

      this.asideAction("gui.chat.close", MenuGlyph.CLOSE, () -> t("gui.chat.close.value"), this::closeCard, "gui.chat.close.desc");
   }

   private static Font roleFont() {
      return Fonts.NEW_MEDIUM.getFont(4.4F);
   }

   private void rememberAvatar(long var1, String var3) {
      if (var1 > 0L && var3 != null && !var3.isBlank()) {
         this.avatarPaths.put(var1, var3);
      }
   }

   private String statusForChange() {
      if (siteMode()) {
         return (global().isLive() ? "live" : "poll") + (direct().isLive() ? "+" : "-") + (this.hasPeer() ? this.openPeerUid() : 0L);
      }

      II1Il11I11lIlII1I1l11lIlIIl1l var1 = state();
      return var1 == null ? "none" : var1.IllIl1Illl1Il().name();
   }

   private void selectFromChat(long var1, String var3) {
      CloudManager var4 = cloud();
      if (var4 == null || var1 != var4.llIll1lIlIIlIlII()) {
         if (!siteMode() || var1 != global().lI1lIIlIIll11llllll11()) {
            if (var1 != this.selectedUid || this.cardClosing) {
               this.cardReveal.reset(0.0F);
               this.cardReveal.IllI1l1l1(1.0F);
            }

            this.cardClosing = false;
            this.selectedUid = var1;
            this.selectedName = var3;
            II1Il11I11lIlII1I1l11lIlIIl1l var5 = state();
            I1lIl1lIIl1l111lllIlIIlIIlI1 var6 = var5 == null ? null : var5.CloudManager(var1);
            this.selectedMcName = var6 == null ? "" : var6.CosmeticsCatalog();

            for (StoreManager.l1IIl11lI var8 : this.online) {
               if (var8.uid() == var1) {
                  this.selectedMcName = var8.CosmeticsCatalog();
                  break;
               }
            }

            this.invalidate();
         }
      }
   }

   private void rememberPreview(long var1, String var3) {
      if (this.previews.size() >= 64 && !this.previews.containsKey(var1)) {
         this.previews.keySet().stream().findFirst().ifPresent(this.previews::remove);
      }

      this.previews.put(var1, var3);
   }

   private void renderPicker(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8,
      float var9
   ) {
      l1lll11l1l var10 = l1lll11l1l.Il111IlI1lI1I1IIIl11lll11l1I();
      var10.ll1IlIIl1l1lI11lI111l();
      float var11 = (1.0F - var9) * 10.0F;
      var7 *= var9;
      float var12 = 26.0F;
      int var13 = Math.max(1, (int)((var6 - 16.0F - 6.0F) / var12));
      List var14 = var10.KeybindSetting();
      Font var15 = Fonts.NEW_REGULAR.getFont(4.7F);
      if (var14.isEmpty()) {
         float var37 = 26.0F;
         float var38 = var5 - var37 - 4.0F + var11;
         var1.drawRoundedRect(
            var4 + 8.0F,
            var38,
            var6 - 16.0F,
            var37,
            II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() * 0.6F),
            var8.getPanelLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
         );
         String var39 = t("gui.chat.stickers.none");
         Color var40 = var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7);
         float var41 = 9.0F + var15.width(var39);
         float var43 = var4 + 8.0F + (var6 - 16.0F - var41) / 2.0F;
         MenuGlyph.STICKER.draw(var1, var43, var38 + (var37 - 6.0F) / 2.0F, var40);
         var1.drawText(var15, var39, var43 + 6.0F + 3.0F, var38 + (var37 - var15.height()) / 2.0F, var40);
         this.pickerBounds = new MojangApi(var4 + 8.0F, var38, var6 - 16.0F, var37);
      } else {
         int var16 = Math.floorMod(this.pickerPack, var14.size());
         l1lll11l1l.II1Il11l111II11IIl var17 = (l1lll11l1l.II1Il11l111II11IIl)var14.get(var16);
         int var18 = Math.min(4, (var17.IIlI1lIlI1I1l1I11l1lII1IIlI().size() + var13 - 1) / var13);
         float var19 = 14.0F + var18 * var12;
         float var20 = var5 - var19 - 4.0F + var11;
         var1.drawRoundedRect(
            var4 + 8.0F,
            var20,
            var6 - 16.0F,
            var19,
            II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() * 0.6F),
            var8.getPanelLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
         );
         this.pickerBounds = new MojangApi(var4 + 8.0F, var20, var6 - 16.0F, var19);
         float var21 = var4 + 8.0F + 4.0F;
         float var22 = var21;
         float var23 = 0.0F;

         for (int var24 = 0; var24 < var14.size(); var24++) {
            float var25 = var15.width(((l1lll11l1l.II1Il11l111II11IIl)var14.get(var24)).name()) + 8.0F;
            if (var24 == var16) {
               var22 = var21;
               var23 = var25;
            }

            var21 += var25 + 3.0F;
         }

         if (!this.packPlateReady) {
            this.packPlateX.l1I1IlllIlI(var22 - var4);
            this.packPlateWidth.l1I1IlllIlI(var23);
            this.packPlateReady = true;
         }

         var1.drawRoundedRect(
            var4 + this.packPlateX.II1Il11l111II11IIl(var22 - var4),
            var20 + 2.0F,
            this.packPlateWidth.II1Il11l111II11IIl(var23),
            10.0F,
            II1Il11l111II11IIl.RenderScreenEvent(5.0F),
            var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.3F)
         );
         var21 = var4 + 8.0F + 4.0F;

         for (int var44 = 0; var44 < var14.size(); var44++) {
            String var46 = ((l1lll11l1l.II1Il11l111II11IIl)var14.get(var44)).name();
            float var26 = var15.width(var46) + 8.0F;
            boolean var27 = var44 == var16;
            boolean var28 = !var27 && var2 >= var21 && var2 <= var21 + var26 && var3 >= var20 + 2.0F && var3 <= var20 + 12.0F;
            float var29 = this.cellHover
               .computeIfAbsent("pack:" + var44, var0 -> new Animation(130L, 0.0F, Ill111IlI11l.ll1I1II1Il))
               .II1Il11l111II11IIl(var28 ? 1.0F : 0.0F);
            Color var30 = var27
               ? var8.getTextEnable().lI11lIl11Il11111llll()
               : var8.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var8.getTextSecondary().lI11lIl11Il11111llll(), var29);
            var1.drawText(var15, var46, var21 + 4.0F, var20 + 2.0F + (10.0F - var15.height()) / 2.0F, var30.I1lllIIlIlll(var7));
            var21 += var26 + 3.0F;
         }

         float var45 = var20 + 14.0F;

         for (int var47 = 0; var47 < var17.IIlI1lIlI1I1l1I11l1lII1IIlI().size() && var47 < var18 * var13; var47++) {
            int var48 = var47 / var13;
            int var49 = var47 % var13;
            float var50 = var4 + 8.0F + 3.0F + var49 * var12;
            float var51 = var45 + var48 * var12;
            String var52 = var10.lIIIlI1III1(var17.RotationManager(), var17.IIlI1lIlI1I1l1I11l1lII1IIlI().get(var47));
            Identifier var31 = l1I1IlllIlI.get(var52);
            if (var31 == null) {
               var1.drawRoundedRect(
                  var50 + 2.0F,
                  var51 + 2.0F,
                  var12 - 4.0F,
                  var12 - 4.0F,
                  II1Il11l111II11IIl.RenderScreenEvent(3.0F),
                  var8.getSurfaceEnableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 1.4F)
               );
            } else {
               boolean var32 = var2 >= var50 && var2 <= var50 + var12 && var3 >= var51 && var3 <= var51 + var12;
               float var33 = this.cellHover
                  .computeIfAbsent(var52, var0 -> new Animation(120L, 0.0F, Ill111IlI11l.ll1I1II1Il))
                  .II1Il11l111II11IIl(var32 ? 1.0F : 0.0F);
               if (var33 > 0.01F) {
                  var1.drawRoundedRect(
                     var50,
                     var51,
                     var12,
                     var12,
                     II1Il11l111II11IIl.RenderScreenEvent(4.0F),
                     var8.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * var33)
                  );
               }

               float var34 = this.stickerFade
                  .computeIfAbsent(var52, var0 -> new Animation(220L, 0.0F, Ill111IlI11l.ll1I1II1Il))
                  .II1Il11l111II11IIl(1.0F);
               float var35 = (var12 - 4.0F) * (1.0F + var33 * 0.1F);
               ChatCards.drawSticker(
                  var1,
                  var17.IIlI1lIlI1I1l1I11l1lII1IIlI().get(var47),
                  var31,
                  var50 + (var12 - var35) / 2.0F,
                  var51 + (var12 - var35) / 2.0F,
                  var35,
                  II1Il11l111II11IIl.RenderScreenEvent(3.0F),
                  Color.Sa.I1lllIIlIlll(var7 * var34)
               );
            }
         }
      }
   }

   private void markCoords(lIIl11l111lIIl1ll var1, String var2) {
      String var3 = CloudWaypoints.ch
         .II1Il11l111II11IIl(
            var1.l1lll11l1l("x", 0) + 0.5,
            var1.l1lll11l1l("y", 0) + 0.5,
            var1.l1lll11l1l("z", 0) + 0.5,
            var2,
            var1.l11II1IIl1IIlIll1IIl("n", ""),
            var1.l11II1IIl1IIlIll1IIl("s", ""),
            var1.l11II1IIl1IIlIll1IIl("range", "")
         );
      this.notice = t(var3.isEmpty() ? "gui.chat.marked" : var3);
      this.noticeAt = System.currentTimeMillis();
   }

   private float errorRoom() {
      return this.error.isEmpty() && this.errorAnimation.I1IlII1l1l1lll() <= 0.01F ? 0.0F : 7.0F;
   }

   @Override
   public boolean charTyped(char var1, int var2) {
      if (this.input != null && this.input.isSelected() && this.input.charTyped(var1, var2)) {
         if (!this.error.isEmpty()) {
            this.error = "";
            this.revision++;
         }

         return true;
      } else {
         return super.charTyped(var1, var2);
      }
   }

   private void ghostBubble(CloudChatSectionPanel.Ghost var1, boolean var2) {
      this.bubble(var1.author, 0L, var1.role, var1.body, var1.time, var1.mine, var2, false, false, null, null, var1.factor());
   }

   @Override
   protected void renderFloating(org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, ZenithStyle var5) {
      if (var5 != null) {
         MojangApi var6 = this.pickerAt;
         float var7 = this.pickerAnimation.II1Il11l111II11IIl(this.pickerOpen ? 1.0F : 0.0F);
         if (var6 != null && !(var7 <= 0.01F)) {
            Il1III11llIlIlIl1l1IlI1IIlI.flush();
            this.renderPicker(var1, var2, var3, var6.WeatherRenderer(), var6.WeatherPresets(), var6.width(), var6.height(), var5, var7);
         } else {
            this.pickerBounds = null;
         }

         if (!this.ghosts.isEmpty()) {
            long var8 = System.currentTimeMillis();
            this.ghosts.removeIf(var2x -> var8 - var2x.startedAt >= 240L);
            this.invalidate();
         }

         this.renderDeleteMenu(var1, var2, var3, var4, var5);
      }
   }

   public boolean openDirectWith(String var1) {
      if (var1 != null && !var1.isBlank()) {
         II1Il11I11lIlII1I1l11lIlIIl1l var2 = state();
         long var3 = var2 == null ? 0L : var2.uidOf(var1);
         if (var3 <= 0L) {
            CloudManager var5 = cloud();
            var3 = var5 != null && var5.prefs() != null ? var5.prefs().I111IIll11l(var1) : 0L;
         }

         if (var3 <= 0L) {
            return false;
         }

         this.openPeer(var3, var1);
         this.selectTab(1);
         return true;
      } else {
         return false;
      }
   }

   private void deleteOwnMessage(long var1) {
      if (siteMode() && var1 > 0L) {
         global().lI11II1lI11llI1I1lIIl(var1).whenComplete((var1x, var2) -> {
            this.error = var2 == null ? "" : siteError(var2);
            this.revision++;
         });
      }
   }

   private void buildConversationsAside() {
      if (siteMode()) {
         this.buildSiteThreads();
      } else {
         this.buildNodeContacts();
      }

      if (this.getActiveTab() == 0) {
         if (siteMode()) {
            this.buildSiteOnlineAside();
         } else {
            this.buildNodeOnlineAside();
         }
      }
   }

   @Override
   protected int stripTabCount() {
      return 0;
   }

   private String openPeerName() {
      return siteMode() ? direct().lI1l11l1IIIl1l1lIIllIIII() : this.peerName;
   }

   @Override
   protected String headerTitle() {
      return t("gui.cloud.tab.chat");
   }

   private void buildSiteOnlineAside() {
      org.zenith.base.cloud.site.MojangApi var1 = global();
      List var2 = var1.IlIIlI1llIII1I1Il1IIlIl1lIl1lI();
      List var3 = this.cloudOnlyOnline(var2);
      this.asideCaption(t("gui.chat.caption.online") + " · " + (var2.size() + var3.size()), MenuGlyph.NETWORK);
      if (!var1.error().isEmpty()) {
         this.asideInfo("gui.chat.error", MenuGlyph.WARNING, () -> clipText(global().error()), "gui.chat.error.site.desc");
      }

      int var4 = 0;

      for (org.zenith.base.cloud.site.MojangApi.II1Il11l111II11IIl var6 : var2) {
         int var7 = var4++;
         long var8 = var6.Il1111IIl1I1lll1I11IlI();
         String var10 = var6.name();
         this.rememberAvatar(var8, var6.l1l11lII1I());
         this.rememberRole(var8, var6.role());
         this.asideCustom(24.0F, (var6x, var7x, var8x, var9x, var10x, var11x, var12x, var13x) -> {
            float var14 = this.reveal(var7);
            this.renderMemberRow(var6x, var9x + (1.0F - var14) * 8.0F, var10x, var11x, var12x * var14, var13x, var8, var10, var6.role());
         }, () -> this.selectFromChat(var8, var10), () -> var8 == this.selectedUid);
      }

      CloudManager var12 = cloud();
      long var13 = var12 == null ? 0L : var12.llIll1lIlIIlIlII();

      for (StoreManager.l1IIl11lI var9 : var3) {
         boolean var15 = var9.uid() == var13;
         int var11;
         int var16 = var11 = var4++;
         this.asideCustom(24.0F, (var4x, var5, var6x, var7x, var8x, var9x, var10x, var11x) -> {
            float var12x = this.reveal(var11);
            this.renderOnlineRow(var4x, var7x + (1.0F - var12x) * 8.0F, var8x, var9x, var10x * var12x, var11x, var9, var15);
         }, () -> this.selectFromChat(var9.uid(), var9.username()), () -> var9.uid() == this.selectedUid);
      }

      if (var2.isEmpty() && var3.isEmpty()) {
         this.asideInfo("gui.chat.listEmpty", MenuGlyph.MINUS, () -> "", "gui.chat.listEmpty.site.desc");
      }
   }

   private static float whereRow() {
      return Math.max(whereFont().height(), 6.0F);
   }

   private static List<String> wrap(String var0, Font var1, float var2) {
      ArrayList var3 = new ArrayList();
      if (var0 == null) {
         return var3;
      }

      boolean var4 = false;

      for (String var8 : var0.replace("\r", "").split("\n", -1)) {
         if (var8.isBlank()) {
            if (!var4 && !var3.isEmpty()) {
               var3.add("");
            }

            var4 = true;
         } else {
            var4 = false;
            wrapParagraph(var8, var1, var2, var3);
         }
      }

      while (!var3.isEmpty() && ((String)var3.get(var3.size() - 1)).isEmpty()) {
         var3.remove(var3.size() - 1);
      }

      if (var3.isEmpty()) {
         var3.add("");
      }

      return var3;
   }

   private void prepareStickers() {
      l1lll11l1l var1 = l1lll11l1l.Il111IlI1lI1I1IIIl11lll11l1I();
      var1.ll1IlIIl1l1lI11lI111l();
      if (var1.ModeSetting() && var1.revision() != this.stickersPrepared) {
         this.stickersPrepared = var1.revision();
         List var2 = var1.KeybindSetting();

         for (l1lll11l1l.II1Il11l111II11IIl var4 : var2) {
            l1I1IlllIlI.get(var1.lIIIlI1III1(var4.RotationManager(), var4.l1l1I1Ill1ll()));
         }

         l1lll11l1l.II1Il11l111II11IIl var6 = (l1lll11l1l.II1Il11l111II11IIl)var2.get(0);

         for (String var5 : var6.IIlI1lIlI1I1l1I11l1lII1IIlI()) {
            l1I1IlllIlI.get(var1.lIIIlI1III1(var6.RotationManager(), var5));
         }
      }
   }

   private static String shortError(Throwable var0) {
      Throwable var1 = var0;

      while (var1.getCause() != null && var1.getCause() != var1) {
         var1 = var1.getCause();
      }

      String var2 = var1.getMessage();
      if (var2 == null || var2.isBlank()) {
         var2 = var1.getClass().getSimpleName();
      }

      return clipText(var2);
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      this.stickToEnd = false;
      this.deleteMenuMessage = 0L;
      return super.mouseScrolled(var1, var3, var5, var7);
   }

   private static String siteError(Throwable var0) {
      return !org.zenith.base.cloud.site.Ill111IlI11l.llIII11l1lllIl() ? t("gui.chat.site.needLogin") : shortError(var0);
   }

   private void openPeer(long var1, String var3) {
      if (siteMode()) {
         direct().l1I1IlllIlI(var1, var3);
      } else {
         if (this.peerUid == var1) {
            return;
         }

         this.peerUid = var1;
         this.peerName = var3;
         this.clearConversation();
         this.polledPeer = -1L;
      }

      this.stickToEnd = true;
      this.pickerOpen = false;
      this.focusInput();
      this.invalidate();
   }

   private void fetchConversation(long var1) {
      StoreManager var3 = store();
      if (var3 != null) {
         var3.II1Il11l111II11IIl(var1, 200).whenComplete((var3x, var4) -> {
            if (var4 == null) {
               if (!var3x.isEmpty()) {
                  this.rememberPreview(var1, var3x.get(var3x.size() - 1).text());
               }

               if (var1 != this.peerUid) {
                  return;
               }

               synchronized (this.conversationLock) {
                  this.conversation = Collections.unmodifiableList(new ArrayList<>((Collection<? extends StoreManager.l1I1IlllIlI>)var3x));
               }

               this.error = "";
            } else {
               if (var1 != this.peerUid) {
                  return;
               }

               this.error = shortError(var4);
            }

            this.revision++;
         });
      }
   }

   private boolean clickPicker(double var1, double var3) {
      if (this.pickerOpen && this.pickerBounds != null && this.pickerBounds.contains(var1, var3)) {
         List var5 = l1lll11l1l.Il111IlI1lI1I1IIIl11lll11l1I().KeybindSetting();
         if (var5.isEmpty()) {
            return true;
         }

         Font var6 = Fonts.NEW_REGULAR.getFont(4.7F);
         float var7 = this.pickerBounds.WeatherPresets();
         if (var3 <= var7 + 12.0F) {
            float var14 = this.pickerBounds.WeatherRenderer() + 4.0F;

            for (int var15 = 0; var15 < var5.size(); var15++) {
               float var16 = var6.width(((l1lll11l1l.II1Il11l111II11IIl)var5.get(var15)).name()) + 8.0F;
               if (var1 >= var14 && var1 <= var14 + var16) {
                  this.pickerPack = var15;
                  return true;
               }

               var14 += var16 + 3.0F;
            }

            return true;
         } else {
            float var8 = 26.0F;
            int var9 = Math.max(1, (int)((this.pickerBounds.width() - 6.0F) / var8));
            int var10 = (int)((var1 - this.pickerBounds.WeatherRenderer() - 3.0) / var8);
            int var11 = (int)((var3 - var7 - 14.0) / var8);
            if (var10 >= 0 && var10 < var9 && var11 >= 0) {
               l1lll11l1l.II1Il11l111II11IIl var12 = (l1lll11l1l.II1Il11l111II11IIl)var5.get(Math.floorMod(this.pickerPack, var5.size()));
               int var13 = var11 * var9 + var10;
               if (var13 >= 0 && var13 < var12.IIlI1lIlI1I1l1I11l1lII1IIlI().size()) {
                  this.sendBody(l1lll11l1l.IIl1IlII1III1IIl1IIl(var12.RotationManager(), var12.IIlI1lIlI1I1l1I11l1lII1IIlI().get(var13)));
                  this.pickerOpen = false;
               }

               return true;
            } else {
               return true;
            }
         }
      } else {
         return false;
      }
   }

   private void buildNodeContacts() {
      CloudManager var1 = cloud();
      II1Il11I11lIlII1I1l11lIlIIl1l var2 = state();
      if (var1 != null && var2 != null) {
         this.asideCaption("gui.chat.caption.contacts", MenuGlyph.FRIENDS);
         this.globalRow();
         if (!this.error.isEmpty()) {
            this.asideInfo("gui.chat.error", MenuGlyph.WARNING, () -> this.error, "gui.chat.error.list.desc");
         }

         boolean var3 = false;
         int var4 = 0;

         for (String var6 : var1.Render3DEvent().all()) {
            if (!var2.I1I1lI1Illl1I1Il(var6)) {
               long var7 = var2.uidOf(var6);
               if (var7 <= 0L && var1.prefs() != null) {
                  var7 = var1.prefs().I111IIll11l(var6);
               }

               if (var7 > 0L) {
                  long var9 = var7;
                  var3 = true;
                  I1lIl1lIIl1l111lllIlIIlIIlI1 var11 = var2.lllIlIIIII1l(var6);
                  String var12 = var11 == null ? var6 : var11.username();
                  boolean var13 = var11 != null;
                  int var14 = var4++;
                  this.asideCustom(
                     24.0F,
                     (var6x, var7x, var8, var9x, var10, var11x, var12x, var13x) -> {
                        float var14x = this.reveal(var14);
                        this.renderContact(
                           var6x,
                           var7x,
                           var8,
                           var9x + (1.0F - var14x) * 8.0F,
                           var10,
                           var11x,
                           var12x * var14x,
                           var13x,
                           var9,
                           var12,
                           var13,
                           this.getActiveTab() == 1 && var9 == this.peerUid
                        );
                     },
                     () -> this.openDirect(var9, var12),
                     () -> this.getActiveTab() == 1 && var9 == this.peerUid
                  );
               }
            }
         }

         if (!var3) {
            this.asideInfo("gui.chat.emptyContacts", MenuGlyph.FRIENDS, () -> "", "gui.chat.emptyContacts.desc");
         }
      }
   }

   private static boolean startsRun(String var0, boolean var1, String var2, boolean var3) {
      return var1 != var3 || var0 == null || !var0.equals(var2);
   }

   private static StoreManager store() {
      return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI() == null ? null : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().CloudManager();
   }

   @Override
   protected void renderFooter(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8
   ) {
      if (this.input == null) {
         this.input = new TextBox(new Vector2f(0.0F, 0.0F), Fonts.NEW_MEDIUM.getFont(5.0F), t("gui.chat.inputHint"), var6);
      }

      int var9 = siteMode() ? (this.getActiveTab() == 1 ? 1000 : 500) : 256;
      int var10 = siteMode() ? 120 : 0;
      int var11 = var9 - var10 - (this.pendingTag.isEmpty() ? 0 : this.pendingTag.length() + 1);
      this.input.setMaxLength(siteMode() ? Math.max(64, var11) : Math.max(1, var11));
      float var12 = this.errorRoom();
      float var13 = var5 + GuiStyle.PADDING.intValue() + var12 + 7.0F;
      var1.drawRect(var4 + 8.0F, var5, var6 - 16.0F, 1.0F, var8.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 2.0F));
      if (!this.error.isEmpty()) {
         this.shownError = this.error;
      }

      float var14 = this.errorAnimation.II1Il11l111II11IIl(this.error.isEmpty() ? 0.0F : 1.0F);
      if (var14 > 0.01F && !this.shownError.isEmpty()) {
         Font var15 = Fonts.NEW_REGULAR.getFont(4.7F);
         float var16 = var5 + GuiStyle.PADDING.intValue() + (1.0F - var14) * 3.0F;
         Color var17 = ERROR_COLOR.I1lllIIlIlll(var7 * var14);
         MenuGlyph.WARNING.draw(var1, var4 + 8.0F, var16 + (var15.height() - 6.0F) / 2.0F, var17);
         float var18 = 9.0F;
         var1.drawText(var15, clip(this.shownError, var15, var6 - 16.0F - var18), var4 + 8.0F + var18, var16, var17);
      }

      if (this.wantFocus) {
         this.wantFocus = false;
         this.blurred = false;
         this.input.I1lIl1II11ll111l1lI1Il(true);
      }

      if (!this.blurred && !this.input.isSelected()) {
         this.input.I1lIl1II11ll111l1lI1Il(true);
      }

      float var34 = this.focusAnimation.II1Il11l111II11IIl(this.input.isSelected() ? 1.0F : 0.0F);
      var1.drawRoundedRectBatched(
         var4 + 8.0F,
         var13 + 2.0F,
         var6 - 16.0F,
         16.0F,
         II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() / 2.0F),
         var8.getPanelLeftBackground().lI11lIl11Il11111llll().IllI1l1l1(var8.getPrimaryColor().lI11lIl11Il11111llll(), var34 * 0.18F).I1lllIIlIlll(var7)
      );
      var1.flushRoundedRects();
      float var35 = var13 + 7.0F;
      float var36 = var4 + 8.0F + 4.0F;
      this.coordsButton = this.glyphButton(var1, "coords", MenuGlyph.GPS, var36, var35, var2, var3, false, var7, var8);
      var36 += 11.0F;
      this.inventoryButton = this.glyphButton(var1, "inventory", MenuGlyph.CHESTPLATE, var36, var35, var2, var3, false, var7, var8);
      var36 += 11.0F;
      this.stickerButton = this.glyphButton(var1, "stickers", MenuGlyph.STICKER, var36, var35, var2, var3, this.pickerOpen, var7, var8);
      var36 += 12.0F;
      Font var40 = Fonts.NEW_MEDIUM.getFont(5.0F);
      String var19 = this.getActiveTab() == 1 ? (this.hasPeer() ? this.openPeerName() : t("gui.chat.toWhom")) : t("gui.chat.toAll");
      if (!this.notice.isEmpty() && System.currentTimeMillis() - this.noticeAt > 2000L) {
         this.notice = "";
      }

      if (!this.notice.isEmpty()) {
         this.shownNotice = this.notice;
      }

      float var20 = this.noticeAnimation.II1Il11l111II11IIl(this.notice.isEmpty() ? 0.0F : 1.0F);
      Font var21 = Fonts.NEW_REGULAR.getFont(4.8F);
      MenuGlyph var22 = this.getActiveTab() == 1 ? MenuGlyph.PROFILE : MenuGlyph.CLOUD;
      float var23 = 9.0F;
      float var24 = Math.max(var21.width(var19) + var23, this.shownNotice.isEmpty() ? 0.0F : var21.width(this.shownNotice) * var20);
      float var25 = var4 + var6 - 8.0F - 4.0F;
      float var26 = var36;
      if (!this.pendingTag.isEmpty()) {
         this.shownLabel = this.pendingLabel;
      }

      float var27 = this.pendingAnimation.II1Il11l111II11IIl(this.pendingTag.isEmpty() ? 0.0F : 1.0F);
      if (var27 > 0.01F && !this.shownLabel.isEmpty()) {
         Font var28 = Fonts.NEW_REGULAR.getFont(4.5F);
         MenuGlyph var29 = this.shownLabel.equals(t("gui.chat.attach.coords")) ? MenuGlyph.GPS : MenuGlyph.CHESTPLATE;
         float var30 = 9.0F;
         float var31 = var28.width(this.shownLabel) + var30 + 6.0F + 9.0F;
         var1.drawRoundedRect(
            var26,
            var13 + 5.0F,
            var31 * var27,
            10.0F,
            II1Il11l111II11IIl.RenderScreenEvent(5.0F),
            var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.28F * var27)
         );
         float var32 = var27 * var27;
         Color var33 = var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * var32);
         var29.draw(var1, var26 + 4.0F, var13 + 7.0F, var33);
         var1.drawText(var28, this.shownLabel, var26 + 4.0F + var30, var13 + (20.0F - var28.height()) / 2.0F, var33);
         MenuGlyph.CLOSE
            .draw(var1, var26 + var31 * var27 - 6.0F - 3.0F, var13 + 7.0F, var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * var32));
         this.pendingButton = this.pendingTag.isEmpty() ? null : new MojangApi(var26, var13, var31, 20.0F);
         var26 += (var31 + 4.0F) * var27;
      } else {
         this.pendingButton = null;
      }

      this.input.II1Il11l111II11IIl(var40);
      float var41 = var26;
      float var42 = Math.max(var26, var25 - var24 - 6.0F);
      this.input.setWidth(Math.max(20.0F, var42 - var41));
      var1.enableScissor(var41, var13 + 2.0F, var42, var13 + 20.0F - 2.0F);
      this.input
         .II1Il11l111II11IIl(
            var1,
            var26,
            var13 + (20.0F - var40.height()) / 2.0F,
            var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7),
            var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
         );
      var1.disableScissor();
      float var43 = var13 + (20.0F - var21.height()) / 2.0F;
      if (var20 < 0.99F) {
         Color var44 = var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * (1.0F - var20));
         float var45 = var25 - var21.width(var19);
         float var46 = var20 * 3.0F;
         var22.draw(var1, var45 - var23, var13 + 7.0F + var46, var44);
         var1.drawText(var21, var19, var45, var43 + var46, var44);
      }

      if (var20 > 0.01F && !this.shownNotice.isEmpty()) {
         var1.drawText(
            var21,
            this.shownNotice,
            var25 - var21.width(this.shownNotice),
            var43 - (1.0F - var20) * 3.0F,
            var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * var20)
         );
      }

      this.pickerAt = new MojangApi(var4, var13, var6, var7);
   }

   private CloudChatSectionPanel.BubbleLayout layoutBubble(
      String var1,
      long var2,
      String var4,
      String var5,
      long var6,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      float var12,
      Font var13,
      Font var14,
      Font var15
   ) {
      lIIl11l111lIIl1ll.l1I1IlllIlI var16 = lIIl11l111lIIl1ll.I1lllII11Il(var5);
      ArrayList var17 = new ArrayList();

      for (lIIl11l111lIIl1ll var19 : var16.GroupSetting()) {
         if (ChatCards.isCard(var19)) {
            var17.add(var19);
         }
      }

      lIIl11l111lIIl1ll var34 = var16.IlllI1l1llII1II1II1llllII1I1l("at");
      String var35 = var34 == null ? "" : IllI1l1l1.lIll1Il1lll111l11l1I1llllI(var34.l11II1IIl1IIlIll1IIl("s", ""), var34.l11II1IIl1IIlIll1IIl("m", ""));
      String var20 = roleLabel(var4);
      float var21 = var8 ? 0.0F : 20.0F;
      float var22 = Math.max(40.0F, (var12 - 16.0F - var21) * 0.78F);
      List var23 = var16.text().isEmpty() ? new ArrayList() : wrap(var16.text(), var14, var22 - 14.0F);
      if (var16.lIIIllIIIlIl1l1I1111lI1II11()) {
         var23.add(t("gui.chat.attachBroken"));
      }

      String var24 = var6 > 0L ? TIME.format(new Date(var6)) : "";
      float var25 = var15.width(var24) + (var11 ? 8.0F : 0.0F);
      if (!var23.isEmpty() && !var24.isEmpty() && var14.width((String)var23.get(var23.size() - 1)) + 6.0F + var25 > var22 - 14.0F) {
         var23.add("");
      }

      float var26 = 0.0F;

      for (int var27 = 0; var27 < var23.size(); var27++) {
         float var28 = var14.width((String)var23.get(var27));
         if (var27 == var23.size() - 1) {
            var28 += 6.0F + var25;
         }

         var26 = Math.max(var26, var28);
      }

      if (var23.isEmpty()) {
         var26 = Math.max(var26, var25);
      }

      for (lIIl11l111lIIl1ll var39 : var17) {
         var26 = Math.max(var26, ChatCards.width(var39));
      }

      float var38 = 0.0F;
      if (var9) {
         var38 = var13.width(var1);
         if (!var20.isEmpty()) {
            var38 += 3.0F + roleWidth(var20);
         }
      }

      if (!var35.isEmpty()) {
         var38 = Math.max(var38, whereFont().width(var35) + 6.0F + 2.0F);
      }

      var26 = Math.max(var26, var38);
      float var40 = var22;

      for (lIIl11l111lIIl1ll var30 : var17) {
         var40 = Math.max(var40, ChatCards.width(var30) + 14.0F);
      }

      boolean var41 = var23.isEmpty() && var17.size() == 1 && var35.isEmpty() && ((lIIl11l111lIIl1ll)var17.get(0)).kind().equals("st");
      float var42 = var41 ? Math.max(ChatCards.width((lIIl11l111lIIl1ll)var17.get(0)), var38) : Math.min(var40, var26 + 14.0F);
      float var31 = 0.0F;

      for (lIIl11l111lIIl1ll var33 : var17) {
         var31 += ChatCards.height(var33) + 2.0F;
      }

      float var43 = var41
         ? (var9 ? nameRow(var13, var20) + 2.0F : 0.0F) + var31 + var15.height() + 1.0F
         : 10.0F
            + (var9 ? nameRow(var13, var20) + 2.0F : 0.0F)
            + (var35.isEmpty() ? 0.0F : whereRow() + 2.0F)
            + (var23.isEmpty() ? 0.0F : var23.size() * (var14.height() + 1.5F) - 1.5F)
            + var31;
      if (!var41 && var23.isEmpty() && var17.isEmpty()) {
         var43 += var14.height();
      }

      CloudChatSectionPanel.Bubble var44 = new CloudChatSectionPanel.Bubble(
         var1, var2, var20, var4, var35, var23, var17, var24, var11, var8, var9, var10, var41, var42, var43, var13, var14, var15
      );
      return new CloudChatSectionPanel.BubbleLayout(var44, var16.IlllI1l1llII1II1II1llllII1I1l("coord"));
   }

   private void attachCoords() {
      String var1 = ChatCompose.inWorld() ? ChatCompose.coordsHere("") : "";
      if (var1.isEmpty()) {
         this.error = t("gui.chat.notInWorld");
         this.revision++;
      } else {
         this.pendingTag = var1;
         this.pendingLabel = t("gui.chat.attach.coords");
         this.focusInput();
      }
   }

   @Override
   protected String emptyText() {
      if (this.getActiveTab() == 1) {
         if (!siteMode()) {
            II1Il11I11lIlII1I1l11lIlIIl1l var4 = state();
            if (var4 == null) {
               return "gui.friends.reason.down";
            }
         }

         if (!this.hasPeer()) {
            return "gui.chat.empty.pick";
         } else {
            return siteMode() && direct().ll1lIlI11I1l11lll1ll() ? "gui.chat.loading" : "gui.chat.empty.first";
         }
      } else if (siteMode()) {
         if (global().ModeSetting()) {
            return "gui.chat.empty.global";
         }

         String var3 = global().error();
         return var3 != null && !var3.isEmpty() ? clipText(var3) : "gui.chat.loading";
      } else {
         II1Il11I11lIlII1I1l11lIlIIl1l var1 = state();
         if (var1 == null) {
            return "gui.friends.reason.down";
         }

         if (var1.RenderScreenEvent()) {
            return "gui.chat.empty.global";
         }

         String var2 = var1.note();
         if (var2 == null || var2.isBlank()) {
            var2 = var1.lIll1l1lllIlIlIl1I();
         }

         return var2 != null && !var2.isBlank() ? var1.IllIl1Illl1Il().label() + " — " + var2 : var1.IllIl1Illl1Il().label();
      }
   }

   private void forgetGone(int var1) {
      if (this.ghosts.size() - var1 > 4) {
         this.ghosts.subList(var1, this.ghosts.size()).clear();
      }
   }

   @Override
   protected float mainHeaderHeight() {
      boolean var1 = this.getActiveTab() == 1 && this.hasPeer();
      if (var1) {
         this.barUid = this.openPeerUid();
         this.barName = this.openPeerName();
      }

      return 24.0F * this.peerBarAnimation.II1Il11l111II11IIl(var1 ? 1.0F : 0.0F);
   }

   private long openPeerUid() {
      return siteMode() ? direct().l11llI1Ill1IllIIlI1lllIIlIII() : this.peerUid;
   }

   private void deleteNodeMessage(long var1) {
      CloudManager var3 = cloud();
      if (var3 != null && var1 > 0L) {
         var3.Ill111IlI11l(var1);
      }
   }

   @Override
   protected float asideWidth() {
      return 138.0F;
   }

   private void attachInventory() {
      if (!ChatCompose.inWorld()) {
         this.error = t("gui.chat.notInWorld");
         this.revision++;
      } else if (!ChatCompose.hasItems()) {
         this.error = t("gui.chat.emptyInventory");
         this.revision++;
      } else {
         String var1 = ChatCompose.inventory(this.getActiveTab() == 1, siteMode());
         if (var1.isEmpty()) {
            this.error = t("gui.chat.inventoryTooBig");
            this.revision++;
         } else {
            this.pendingTag = var1;
            this.pendingLabel = t("gui.chat.attach.inventory");
            this.focusInput();
         }
      }
   }

   private boolean hasPeer() {
      return siteMode() ? direct().hasPeer() : this.peerUid != 0L;
   }

   private long daySeparator(long var1, long var3) {
      long var5 = dayOf(var3);
      if (var5 != var1 && var3 > 0L) {
         this.dayBroke = true;
         String var7 = this.dayLabel(var3);
         Font var8 = Fonts.NEW_REGULAR.getFont(4.7F);
         float var9 = Math.max(var8.height(), 6.0F);
         this.custom(var9 + 7.0F, (var3x, var4, var5x, var6, var7x, var8x, var9x, var10) -> {
            Color var11 = var10.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var9x * 0.8F);
            float var12 = 9.0F + var8.width(var7);
            float var13 = var6 + (var8x - var12) / 2.0F;
            MenuGlyph.TIMER.draw(var3x, var13, var7x + 3.0F + (var9 - 6.0F) / 2.0F, var11);
            var3x.drawText(var8, var7, var13 + 6.0F + 3.0F, var7x + 3.0F + (var9 - var8.height()) / 2.0F, var11);
         });
         return var5;
      } else {
         return var1 == 0L ? var5 : var1;
      }
   }

   private void pinnedBar(org.zenith.base.cloud.site.MojangApi.l1I1IlllIlI var1) {
      Font var2 = Fonts.NEW_REGULAR.getFont(4.8F);
      List var3 = wrap(var1.name() + ": " + lIIl11l111lIIl1ll.I1lllII11Il(var1.body()).text(), var2, this.mainWidth() - 16.0F - 6.0F - 8.0F);
      float var4 = 6.0F + Math.min(2, var3.size()) * (var2.height() + 1.0F);
      this.custom(
         var4 + 3.0F,
         (var3x, var4x, var5, var6, var7, var8, var9, var10) -> {
            var3x.drawRoundedRect(
               var6 + 8.0F,
               var7,
               var8 - 16.0F,
               var4,
               II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() * 0.5F),
               var10.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var9 * 0.16F)
            );
            MenuGlyph.PIN
               .draw(var3x, var6 + 8.0F + 3.0F, var7 + 3.0F + (var2.height() - 6.0F) / 2.0F, var10.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var9));
            float var11 = var7 + 3.0F;

            for (int var12 = 0; var12 < var3.size() && var12 < 2; var12++) {
               var3x.drawText(
                  var2, (String)var3.get(var12), var6 + 8.0F + 3.0F + 6.0F + 4.0F, var11, var10.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var9)
               );
               var11 += var2.height() + 1.0F;
            }
         }
      );
   }

   private void openDirect(long var1, String var3) {
      this.openPeer(var1, var3);
      this.selectTab(1);
   }

   private void closePeer() {
      if (siteMode()) {
         direct().close();
      } else {
         this.peerUid = 0L;
         this.peerName = "";
         this.clearConversation();
      }

      this.invalidate();
   }

   private void renderContact(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8,
      long var9,
      String var11,
      boolean var12,
      boolean var13
   ) {
      float var14 = this.selectFade
         .computeIfAbsent(var9, var0 -> new Animation(160L, 0.0F, Ill111IlI11l.ll1I1II1Il))
         .II1Il11l111II11IIl(var13 ? 1.0F : 0.0F);
      float var15 = this.contactHover
         .computeIfAbsent(var9, var0 -> new Animation(130L, 0.0F, Ill111IlI11l.ll1I1II1Il))
         .II1Il11l111II11IIl(new MojangApi(var4, var5, var6, 24.0F).contains(var2, var3) ? 1.0F : 0.0F);
      float var16 = Math.max(var14, var15 * 0.45F);
      if (var16 > 0.002F) {
         var1.drawRoundedRect(
            var4 + 8.0F - 2.0F,
            var5 + 1.0F,
            var6 - 16.0F + 4.0F,
            22.0F,
            II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() * 0.5F),
            var8.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * var16)
         );
      }

      float var17 = var4 + 8.0F;
      this.avatar(var1, var9, var11, var17, var5 + 4.0F, 16.0F, var7, var8);
      float var18 = this.onlineFade
         .computeIfAbsent(var9, var0 -> new Animation(300L, 0.0F, Ill111IlI11l.ClientTickEvent))
         .II1Il11l111II11IIl(var12 ? 1.0F : 0.0F);
      if (var18 > 0.01F) {
         float var19 = 4.0F * var18;
         float var20 = var17 + 16.0F - 4.0F + (4.0F - var19) / 2.0F;
         float var21 = var5 + 20.0F - 4.0F + (4.0F - var19) / 2.0F;
         var1.drawRoundedRect(
            var20, var21, var19, var19, II1Il11l111II11IIl.RenderScreenEvent(var19 / 2.0F), var8.getFriendColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * var18)
         );
      }

      Font var25 = Fonts.NEW_MEDIUM.getFont(5.0F);
      Font var26 = Fonts.NEW_REGULAR.getFont(4.7F);
      float var27 = var17 + 16.0F + 4.0F;
      float var22 = var6 - 16.0F - 16.0F - 4.0F;
      float var23 = var5 + (24.0F - var25.height() - var26.height() - 1.0F) / 2.0F;
      var1.drawText(var25, clip(var11, var25, var22), var27, var23, var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
      String var24 = this.previews.getOrDefault(var9, t(var12 ? "gui.friends.status.online" : "gui.friends.status.offline"));
      var1.drawText(
         var26, clip(previewOf(var24), var26, var22), var27, var23 + var25.height() + 1.0F, var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
      );
   }

   private static boolean siteMode() {
      return org.zenith.base.cloud.site.Ill111IlI11l.llIII11l1lllIl();
   }

   private static void drawRole(
      org.zenith.utility.render.display.base.Animation var0, String var1, String var2, float var3, float var4, float var5, ZenithStyle var6
   ) {
      if (var1 != null && !var1.isEmpty()) {
         Font var7 = roleFont();
         float var8 = var7.width(var1) + 4.4F;
         float var9 = var7.height() + 1.2F;
         Color var10 = roleColor(var2, var6);
         var0.drawRoundedRect(var3, var4, var8, var9, II1Il11l111II11IIl.RenderScreenEvent(var9 / 2.0F), var10.I1lllIIlIlll(var5 * 0.18F));
         var0.drawText(var7, var1, var3 + 2.2F, var4 + 0.6F, var10.I1lllIIlIlll(var5));
      }
   }

   @Override
   protected float footerHeight() {
      return 34.0F + GuiStyle.PADDING.intValue() + this.errorRoom();
   }

   private void send() {
      String var1 = this.input == null ? "" : this.input.getText();
      String var2 = this.pendingTag;
      if (var1 != null && !var1.isBlank() || !var2.isEmpty()) {
         StringBuilder var3 = new StringBuilder(var1 == null ? "" : var1.strip());
         if (!var2.isEmpty()) {
            if (var3.length() > 0) {
               var3.append(' ');
            }

            var3.append(var2);
         }

         this.draft = var1 == null ? "" : var1;
         this.draftTag = var2;
         if (this.sendBody(var3.toString())) {
            this.input.setText("");
            this.input.llIl1l1lII1IllIIlI1(0);
            this.pendingTag = "";
            this.pendingLabel = "";
         }
      }
   }

   private static org.zenith.base.cloud.site.MojangApi global() {
      return org.zenith.base.cloud.site.MojangApi.lll11I11I1IIIlIIIlI1IlIl();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void rememberRole(long var1, String var3) {
      if (var1 > 0L && var3 != null && !var3.isBlank()) {
         this.knownRoles.put(var1, var3);
      }
   }

   private void avatar(
      org.zenith.utility.render.display.base.Animation var1,
      long var2,
      String var4,
      float var5,
      float var6,
      float var7,
      float var8,
      ZenithStyle var9
   ) {
      Identifier var10 = var2 > 0L ? CloudAvatarApi.l1I1IlllIlI(Long.toString(var2), this.avatarPaths.get(var2), var4) : null;
      II1Il11l111II11IIl var11 = II1Il11l111II11IIl.RenderScreenEvent(var7 / 2.0F);
      if (var10 != null) {
         float var14 = this.avatarFade
            .computeIfAbsent(var2, var0 -> new Animation(220L, 0.0F, Ill111IlI11l.ll1I1II1Il))
            .II1Il11l111II11IIl(1.0F);
         if (var14 < 1.0F) {
            var1.drawRoundedRect(
               var5, var6, var7, var7, var11, var9.getSurfaceEnableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var8 * 2.4F * (1.0F - var14))
            );
         }

         var1.drawRoundedTexture(var10, var5, var6, var7, var7, var11, Color.Sa.I1lllIIlIlll(var8 * var14));
      } else {
         var1.drawRoundedRect(var5, var6, var7, var7, var11, var9.getSurfaceEnableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var8 * 2.4F));
         String var12 = var4 != null && !var4.isEmpty() ? var4.substring(0, 1).toUpperCase(Locale.ROOT) : "?";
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

   private void closeCard() {
      if (this.selectedUid != 0L && !this.cardClosing) {
         this.cardClosing = true;
         this.cardReveal.IllI1l1l1(0.0F);
      }
   }

   private boolean clickDeleteMenu(double var1, double var3) {
      if (this.deleteMenuMessage != 0L && this.deleteMenuBounds != null && this.deleteMenuBounds.contains(var1, var3)) {
         long var5 = this.deleteMenuMessage;
         long var7 = this.deleteMenuPeer;
         this.deleteMenuMessage = 0L;
         this.deleteMenuPeer = 0L;
         if (siteMode()) {
            this.deleteOwnMessage(var5);
         } else if (var7 != 0L) {
            this.deleteNodeDirect(var7, var5);
         } else {
            this.deleteNodeMessage(var5);
         }

         return true;
      } else {
         return false;
      }
   }

   private List<I111IIll11l.l1I1IlllIlI> globalMessages(II1Il11I11lIlII1I1l11lIlIIl1l var1) {
      CloudManager var2 = cloud();
      ArrayList var3 = new ArrayList();

      for (I111IIll11l.l1I1IlllIlI var5 : var1.l1II1IIlII1I11lIll1lll()) {
         if (var5.I1I1lll1lIII1Il1llll1() == 0 && (var2 == null || !var2.prefs().CloudPresence(var5.username()))) {
            var3.add(var5);
         }
      }

      return var3;
   }

   private static float nameRow(Font var0, String var1) {
      return var1 != null && !var1.isEmpty() ? Math.max(var0.height(), roleHeight()) : var0.height();
   }

   private void renderMemberRow(
      org.zenith.utility.render.display.base.Animation var1,
      float var2,
      float var3,
      float var4,
      float var5,
      ZenithStyle var6,
      long var7,
      String var9,
      String var10
   ) {
      float var11 = var2 + 8.0F;
      this.avatar(var1, var7, var9, var11, var3 + 4.0F, 16.0F, var5, var6);
      Font var12 = Fonts.NEW_MEDIUM.getFont(5.0F);
      float var13 = var11 + 16.0F + 4.0F;
      float var14 = var4 - 16.0F - 16.0F - 4.0F;
      String var15 = fitRole(roleLabel(var10), var14);
      float var16 = var15.isEmpty() ? 0.0F : roleHeight() + 1.0F;
      float var17 = var3 + (24.0F - var12.height() - var16) / 2.0F;
      var1.drawText(var12, clip(var9, var12, var14), var13, var17, var6.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var5));
      if (!var15.isEmpty()) {
         drawRole(var1, var15, var10, var13, var17 + var12.height() + 1.0F, var5, var6);
      }
   }

   private void globalRow() {
      String var1 = "";
      long var2 = 0L;
      if (siteMode()) {
         List var4 = global().Il1ll111lIIlI1ll11lIIl();
         if (!var4.isEmpty()) {
            org.zenith.base.cloud.site.MojangApi.l1I1IlllIlI var5 = (org.zenith.base.cloud.site.MojangApi.l1I1IlllIlI)var4.get(var4.size() - 1);
            var1 = var5.name() + ": " + previewOf(var5.body());
            var2 = var5.Ill11lI1lIlllIl();
         }
      } else {
         II1Il11I11lIlII1I1l11lIlIIl1l var7 = state();
         if (var7 != null) {
            List var9 = this.globalMessages(var7);
            if (!var9.isEmpty()) {
               I111IIll11l.l1I1IlllIlI var6 = (I111IIll11l.l1I1IlllIlI)var9.get(var9.size() - 1);
               var1 = var6.username() + ": " + previewOf(var6.text());
               var2 = var6.time();
            }
         }
      }

      String var8 = var1.isEmpty() ? t("gui.chat.empty.global") : var1;
      String var10 = var2 > 0L ? TIME.format(new Date(var2)) : null;
      this.asideCustom(
         24.0F,
         (var3, var4x, var5x, var6x, var7x, var8x, var9x, var10x) -> this.renderGlobalRow(var3, var4x, var5x, var6x, var7x, var8x, var9x, var10x, var8, var10),
         () -> {
            this.selectTab(0);
            this.focusInput();
         },
         () -> this.getActiveTab() == 0
      );
   }

   private void fetchRoster() {
      StoreManager var1 = store();
      if (var1 != null) {
         var1.llll1Il1lII1().whenComplete((var1x, var2) -> {
            if (var2 == null) {
               this.online = Collections.unmodifiableList(new ArrayList<>((Collection<? extends StoreManager.l1IIl11lI>)var1x));
               if (!siteMode()) {
                  this.error = "";
               }
            } else if (!siteMode()) {
               this.error = shortError(var2);
            }

            this.revision++;
         });
      }
   }

   private void openDeleteMenu(long var1, long var3) {
      if (var1 > 0L) {
         this.deleteMenuMessage = var1;
         this.deleteMenuPeer = var3;
         MojangApi var5 = this.lastRightClickBounds();
         this.deleteMenuAnchorTop = var5 == null ? Float.NaN : var5.WeatherPresets();
      }
   }

   private int countForChange() {
      if (this.getActiveTab() == 1) {
         return siteMode() ? direct().Il1ll111lIIlI1ll11lIIl().size() * 131 + direct().I1Il1lIll().size() : this.conversation.size();
      }

      if (siteMode()) {
         return global().Il1ll111lIIlI1ll11lIIl().size() * 131 + global().IlIIlI1llIII1I1Il1IIlIl1lIl1lI().size() + this.online.size() * 7;
      }

      II1Il11I11lIlII1I1l11lIlIIl1l var1 = state();
      return var1 == null ? 0 : this.countGlobal(var1);
   }

   @Override
   protected MenuGlyph headerIcon() {
      return MenuGlyph.CHAT;
   }

   private void deleteNodeDirect(long var1, long var3) {
      StoreManager var5 = store();
      if (var5 != null && var3 > 0L) {
         var5.II1Il11l111II11IIl(var1, var3).whenComplete((var3x, var4) -> {
            if (var4 == null) {
               synchronized (this.conversationLock) {
                  ArrayList var6 = new ArrayList<>(this.conversation);
                  var6.removeIf(var2 -> var2.lIllIIIll11llIlll1ll1l_R1() == var3);
                  this.conversation = Collections.unmodifiableList(var6);
               }
            }

            this.error = var4 == null ? "" : shortError(var4);
            this.revision++;
         });
      }
   }

   private static long timeOf(Object var0) {
      if (var0 instanceof CloudChatSectionPanel.Ghost var4) {
         return var4.time;
      } else if (var0 instanceof I111IIll11l.l1I1IlllIlI var3) {
         return var3.time();
      } else if (var0 instanceof org.zenith.base.cloud.site.MojangApi.l1I1IlllIlI var2) {
         return var2.Ill11lI1lIlllIl();
      } else {
         return var0 instanceof StoreManager.l1I1IlllIlI var1 ? var1.time() : 0L;
      }
   }

   @Override
   protected float asideAlpha() {
      return this.selectedUid == 0L ? 1.0F : this.cardReveal.I1IlII1l1l1lll();
   }

   private void openDeleteMenu(long var1) {
      this.openDeleteMenu(var1, 0L);
   }

   private void renderThreadRow(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8,
      long var9,
      String var11,
      String var12,
      int var13,
      String var14
   ) {
      float var15 = this.selectFade
         .computeIfAbsent(var9, var0 -> new Animation(160L, 0.0F, Ill111IlI11l.ll1I1II1Il))
         .II1Il11l111II11IIl(this.getActiveTab() == 1 && var9 == this.openPeerUid() ? 1.0F : 0.0F);
      float var16 = this.contactHover
         .computeIfAbsent(var9, var0 -> new Animation(130L, 0.0F, Ill111IlI11l.ll1I1II1Il))
         .II1Il11l111II11IIl(new MojangApi(var4, var5, var6, 24.0F).contains(var2, var3) ? 1.0F : 0.0F);
      float var17 = Math.max(var15, var16 * 0.45F);
      if (var17 > 0.002F) {
         var1.drawRoundedRect(
            var4 + 8.0F - 2.0F,
            var5 + 1.0F,
            var6 - 16.0F + 4.0F,
            22.0F,
            II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() * 0.5F),
            var8.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * var17)
         );
      }

      float var18 = var4 + 8.0F;
      this.avatar(var1, var9, var11, var18, var5 + 4.0F, 16.0F, var7, var8);
      Font var19 = Fonts.NEW_MEDIUM.getFont(5.0F);
      Font var20 = Fonts.NEW_REGULAR.getFont(4.7F);
      Font var21 = Fonts.NEW_REGULAR.getFont(4.4F);
      float var22 = var18 + 16.0F + 4.0F;
      float var23 = var4 + var6 - 8.0F;
      float var24 = var5 + (24.0F - var19.height() - var20.height() - 1.0F) / 2.0F;
      float var25 = var23 - var22;
      if (var14 != null) {
         float var26 = var21.width(var14);
         var1.drawText(
            var21, var14, var23 - var26, var24 + var19.height() - var21.height(), var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.8F)
         );
         var25 -= var26 + 3.0F;
      }

      var1.drawText(var19, clip(var11, var19, var25), var22, var24, var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
      float var34 = var23 - var22;
      float var27 = this.unreadPop
         .computeIfAbsent(var9, var0 -> new Animation(220L, 0.0F, Ill111IlI11l.ll1I1II1Il))
         .II1Il11l111II11IIl(var13 > 0 ? 1.0F : 0.0F);
      if (var27 > 0.01F) {
         Font var28 = Fonts.NEW_MEDIUM.getFont(4.7F);
         String var29 = var13 > 99 ? "99+" : String.valueOf(var13);
         float var30 = Math.max(8.5F, var28.width(var29) + 5.0F);
         float var31 = 7.5F;
         float var32 = var24 + var19.height() + 1.0F;
         float var33 = 0.6F + 0.4F * var27;
         var1.pushMatrix();
         var1.getMatrices().translate(var23 - var30 / 2.0F, var32 + var31 / 2.0F);
         var1.getMatrices().scale(var33, var33);
         var1.drawRoundedRect(
            -var30 / 2.0F,
            -var31 / 2.0F,
            var30,
            var31,
            II1Il11l111II11IIl.RenderScreenEvent(var31 / 2.0F),
            var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * var27)
         );
         var1.drawText(
            var28, var29, -var28.width(var29) / 2.0F, -var28.height() / 2.0F, new Color(255, 255, 255).I1lllIIlIlll(var7 * var27)
         );
         var1.popMatrix();
         var34 -= var30 * var27 + 3.0F;
      }

      var1.drawText(
         var20,
         clip(var12, var20, var34),
         var22,
         var24 + var19.height() + 1.0F,
         var8.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var8.getTextSecondary().lI11lIl11Il11111llll(), var27).I1lllIIlIlll(var7)
      );
   }

   private static String lambda$renderContact$60() {
      return null;
   }

   @Override
   protected void renderMainHeader(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8
   ) {
      long var9 = this.barUid;
      String var11 = this.barName;
      float var12 = this.peerBarAnimation.I1IlII1l1l1lll();
      var7 *= var12;
      var5 -= (1.0F - var12) * 4.0F;
      this.avatar(var1, var9, var11, var4 + 8.0F, var5 + 4.0F, 16.0F, var7, var8);
      Font var13 = Fonts.NEW_MEDIUM.getFont(5.4F);
      Font var14 = Fonts.NEW_REGULAR.getFont(4.7F);
      float var15 = var4 + 8.0F + 16.0F + 5.0F;
      float var16 = var5 + (24.0F - var13.height() - var14.height() - 1.0F) / 2.0F;
      float var17 = var6 - 16.0F - 16.0F - 5.0F - 12.0F;
      var1.drawText(var13, clip(var11, var13, var17), var15, var16, var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
      String var18 = this.peerUnder(var9);
      float var19 = var16 + var13.height() + 1.0F;
      Color var20 = var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7);
      this.peerUnderIcon(var9, var18).draw(var1, var15, var19 + (var14.height() - 6.0F) / 2.0F, var20);
      float var21 = 9.0F;
      var1.drawText(var14, clip(var18, var14, var17 - var21), var15 + var21, var19, var20);
      float var22 = var4 + var6 - 8.0F - 6.0F;
      float var23 = var5 + 9.0F;
      float var24 = this.glyphHover
         .computeIfAbsent("peerClose", var0 -> new Animation(130L, 0.0F, Ill111IlI11l.ll1I1II1Il))
         .II1Il11l111II11IIl(new MojangApi(var22 - 3.0F, var23 - 3.0F, 12.0F, 12.0F).contains(var2, var3) ? 1.0F : 0.0F);
      MenuGlyph.CLOSE
         .draw(
            var1, var22, var23, var8.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var8.getTextEnable().lI11lIl11Il11111llll(), var24).I1lllIIlIlll(var7)
         );
      var1.drawRect(var4 + 8.0F, var5 + 24.0F - 1.0F, var6 - 16.0F, 1.0F, var8.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 2.0F));
   }

   @Override
   protected float captionFontSize() {
      return 4.6F;
   }

   private static Color roleColor(String var0, ZenithStyle var1) {
      if (var0 == null) {
         return var1.getTextTertiary().lI11lIl11Il11111llll();
      }

      return switch (var0) {
         case "Administrator" -> ROLE_ADMIN;
         case "Support" -> ROLE_SUPPORT;
         case "Media" -> ROLE_MEDIA;
         case "Private" -> ROLE_PRIVATE;
         case "Opus", "Recode" -> ROLE_OPUS;
         case "AutoBuy" -> ROLE_AUTOBUY;
         case "Alpha" -> ROLE_ALPHA;
         case "Legacy" -> ROLE_LEGACY;
         default -> var1.getTextTertiary().lI11lIl11Il11111llll();
      };
   }

   private void bubble(
      String var1,
      long var2,
      String var4,
      String var5,
      long var6,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      Runnable var12,
      Runnable var13,
      float var14
   ) {
      Font var15 = Fonts.NEW_MEDIUM.getFont(5.0F);
      Font var16 = Fonts.NEW_MEDIUM.getFont(5.0F);
      Font var17 = Fonts.NEW_REGULAR.getFont(4.7F);
      float var18 = this.mainWidth();
      CloudChatSectionPanel.BubbleKey var19 = new CloudChatSectionPanel.BubbleKey(
         var1,
         var2,
         var4,
         var5,
         var6,
         var8,
         var9,
         var10,
         var11,
         var18,
         org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().getLanguageName(),
         var15,
         var16,
         var17
      );
      CloudChatSectionPanel.BubbleLayout var20 = this.bubbleLayouts.get(var19);
      if (var20 == null) {
         var20 = this.layoutBubble(var1, var2, var4, var5, var6, var8, var9, var10, var11, var18, var15, var16, var17);
         this.bubbleLayouts.put(var19, var20);
      }

      CloudChatSectionPanel.Bubble var21 = var20.shape();
      float var22 = var21.height();
      SectionPanel.AsideRenderer var23 = (var3, var4x, var5x, var6x, var7, var8x, var9x, var10x) -> this.renderBubble(
         var3, var6x, var7, var8x, var9x * var14, var10x, var21
      );
      float var24 = (var22 + 3.0F) * var14;
      if (var14 < 0.999F) {
         this.custom(var24, var23);
      } else {
         lIIl11l111lIIl1ll var25 = var20.coord();
         if (var25 != null) {
            this.custom(var24, var23, () -> this.markCoords(var25, var1), () -> var2 == this.selectedUid, var13 != null ? var13 : () -> this.copyCoords(var25));
         } else {
            if (var12 == null && var13 == null) {
               this.custom(var24, var23);
            } else {
               this.custom(var24, var23, var12, () -> var2 == this.selectedUid, var13);
            }
         }
      }
   }

   private List<Object> mergeWithGhosts(List<? extends Object> var1, int var2) {
      boolean var3 = false;

      for (CloudChatSectionPanel.Ghost var5 : this.ghosts) {
         if (var5.feed == var2) {
            var3 = true;
            break;
         }
      }

      if (!var3) {
         return new ArrayList<>(var1);
      }

      ArrayList var7 = new ArrayList(var1);

      for (CloudChatSectionPanel.Ghost var6 : this.ghosts) {
         if (var6.feed == var2) {
            var7.add(var6);
         }
      }

      var7.sort(Comparator.comparingLong(CloudChatSectionPanel::timeOf));
      return var7;
   }

   private void buildSiteThreads() {
      I1lIIII1III1lIlIl1l var1 = direct();
      String var2 = this.searchQuery() == null ? "" : this.searchQuery().trim();
      if (var2.length() >= 2) {
         List var3 = UserSearchApi.lIIll1llIll11I11Il(var2);
         if (var3 != null && !var3.isEmpty()) {
            this.asideCaption("gui.chat.caption.firstMessage", MenuGlyph.SEND);
            int var4 = 0;

            for (UserSearchApi.II1Il11l111II11IIl var6 : var3) {
               int var7 = var4++;
               long var8 = var6.uid();
               String var10 = var6.name();
               this.asideCustom(
                  24.0F,
                  (var5, var6x, var7x, var8x, var9x, var10x, var11x, var12x) -> {
                     float var13 = this.reveal(var7);
                     this.renderThreadRow(
                        var5, var6x, var7x, var8x + (1.0F - var13) * 8.0F, var9x, var10x, var11x * var13, var12x, var8, var10, t("gui.chat.startNew"), 0, null
                     );
                  },
                  () -> this.openDirect(var8, var10),
                  () -> this.getActiveTab() == 1 && var8 == direct().l11llI1Ill1IllIIlI1lllIIlIII()
               );
            }
         } else if (UserSearchApi.UserSearchApi(var2)) {
            this.asideInfo("gui.chat.search", MenuGlyph.SEARCH, () -> t("gui.chat.search.short"), "gui.chat.search.desc");
         } else if (var3 == null) {
            this.asideInfo("gui.chat.search", MenuGlyph.SEARCH, () -> t("gui.chat.search.wait"), "gui.chat.search.desc");
         } else {
            this.asideInfo("gui.chat.search", MenuGlyph.SEARCH, () -> t("gui.chat.search.none"), "gui.chat.search.desc");
         }
      }

      this.asideCaption("gui.chat.caption.threads", MenuGlyph.CHAT);
      this.globalRow();
      if (!var1.error().isEmpty()) {
         this.asideInfo("gui.chat.error", MenuGlyph.WARNING, () -> clipText(direct().error()), "gui.chat.error.site.desc");
      }

      int var16 = 0;
      boolean var17 = false;

      for (I1lIIII1III1lIlIl1l.l1I1IlllIlI var19 : var1.I1Il1lIll()) {
         if (var2.isEmpty() || var19.lI1l11l1IIIl1l1lIIllIIII().toLowerCase(Locale.ROOT).contains(var2.toLowerCase(Locale.ROOT))) {
            var17 = true;
            long var20 = var19.l11llI1Ill1IllIIlI1lllIIlIII();
            String var9 = var19.lI1l11l1IIIl1l1lIIllIIII();
            this.rememberAvatar(var20, var19.l1l11lII1I());
            String var21 = var19.ll1I1Il1111lIIIl()
               ? t("gui.chat.mePrefix") + " " + previewOf(var19.I1llIIl1l11lIIl1IlIIl1())
               : previewOf(var19.I1llIIl1l11lIIl1IlIIl1());
            int var11 = var19.IIII11ll111l1llIlll1l1IllIl11();
            long var12 = var19.I1lIIIl1l11II1l1l11lIIIIl11ll();
            String var14 = var12 > 0L ? TIME.format(new Date(var12)) : null;
            int var15;
            int var22 = var15 = var16++;
            this.asideCustom(
               24.0F,
               (var8x, var9x, var10x, var11x, var12x, var13, var14x, var15x) -> {
                  float var16x = this.reveal(var15);
                  this.renderThreadRow(
                     var8x, var9x, var10x, var11x + (1.0F - var16x) * 8.0F, var12x, var13, var14x * var16x, var15x, var20, var9, var21, var11, var14
                  );
               },
               () -> this.openDirect(var20, var9),
               () -> this.getActiveTab() == 1 && var20 == direct().l11llI1Ill1IllIIlI1lllIIlIII()
            );
         }
      }

      if (!var17 && var2.isEmpty()) {
         this.asideInfo("gui.chat.emptyThreads", MenuGlyph.CHAT, () -> "", "gui.chat.emptyThreads.desc");
      }
   }

   private String dayLabel(long var1) {
      long var3 = dayOf(System.currentTimeMillis());
      long var5 = dayOf(var1);
      if (var5 == var3) {
         return t("gui.chat.today");
      }

      if (var5 == var3 - 1L) {
         return t("gui.chat.yesterday");
      }

      String var7 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().getLanguageName();
      return DAY.computeIfAbsent(var7, var0 -> new SimpleDateFormat("range MMMM", Locale.forLanguageTag(var0))).format(new Date(var1));
   }

   @Override
   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (this.clickDeleteMenu(var1, var3)) {
         return true;
      }

      if (this.deleteMenuMessage != 0L) {
         this.deleteMenuMessage = 0L;
      }

      if (this.clickPicker(var1, var3)) {
         return true;
      }

      if (this.pickerOpen) {
         MojangApi var6 = this.footerBounds();
         if (var6 == null || !var6.contains(var1, var3)) {
            this.pickerOpen = false;
         }
      }

      MojangApi var8 = this.mainHeaderBounds();
      if (var8 != null && this.hasPeer() && var8.contains(var1, var3)) {
         if (var1 >= var8.WeatherRenderer() + var8.width() - 8.0F - 6.0F - 3.0F) {
            this.closePeer();
            this.selectTab(0);
         }

         return true;
      } else {
         boolean var7 = super.onMouseClicked(var1, var3, var5);
         this.focusInput();
         return var7;
      }
   }

   private static II1Il11I11lIlII1I1l11lIlIIl1l state() {
      if (__avt == 23070) {
         CloudManager var0 = cloud();
         return var0 == null ? null : var0.state();
      } else {
         throw new IllegalStateException();
      }
   }

   private static long dayOf(long var0) {
      if (var0 <= 0L) {
         return 0L;
      }

      LocalDate var2 = LocalDate.ofInstant(Instant.ofEpochMilli(var0), ZoneId.systemDefault());
      return var2.toEpochDay();
   }

   private static float roleWidth(String var0) {
      return var0 != null && !var0.isEmpty() ? roleFont().width(var0) + 4.4F : 0.0F;
   }

   private void renderBubble(
      org.zenith.utility.render.display.base.Animation var1,
      float var2,
      float var3,
      float var4,
      float var5,
      ZenithStyle var6,
      CloudChatSectionPanel.Bubble var7
   ) {
      float var8 = var7.newest() ? this.messageArrival.II1Il11l111II11IIl(1.0F) : 1.0F;
      float var9 = (1.0F - var8) * (var7.mine() ? 12.0F : -12.0F);
      var5 *= 0.25F + 0.75F * var8;
      float var10 = var7.mine() ? 0.0F : 20.0F;
      float var11 = (var7.mine() ? var2 + var4 - 8.0F - var7.width() : var2 + 8.0F + var10) + var9;
      if (!var7.mine() && var7.showName() && var7.authorUid() > 0L) {
         this.avatar(var1, var7.authorUid(), var7.author(), var2 + 8.0F + var9, var3, 16.0F, var5, var6);
      }

      II1Il11l111II11IIl var12 = var7.mine() ? new II1Il11l111II11IIl(5.0F, 5.0F, 1.5F, 5.0F) : new II1Il11l111II11IIl(5.0F, 5.0F, 5.0F, 1.5F);
      Color var13 = var7.mine()
         ? var6.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var5 * 0.3F)
         : var6.getSurfaceEnableBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var5 * 2.2F);
      if (!var7.bare()) {
         var1.drawRoundedRectBatched(var11, var3, var7.width(), var7.height(), var12, var13);
         var1.flushRoundedRects();
      }

      float var14 = var7.bare() ? var3 : var3 + 5.0F;
      float var15 = var11 + (var7.bare() ? 0.0F : 7.0F);
      if (var7.showName()) {
         float var16 = nameRow(var7.nameFont(), var7.badge());
         var1.drawText(
            var7.nameFont(),
            var7.author(),
            var15,
            var14 + (var16 - var7.nameFont().height()) / 2.0F,
            var6.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var5)
         );
         if (!var7.badge().isEmpty()) {
            drawRole(var1, var7.badge(), var7.role(), var15 + var7.nameFont().width(var7.author()) + 3.0F, var14 + (var16 - roleHeight()) / 2.0F, var5, var6);
         }

         var14 += var16 + 2.0F;
      }

      if (!var7.where().isEmpty()) {
         Font var19 = whereFont();
         float var17 = whereRow();
         MenuGlyph.WORLD.draw(var1, var11 + 7.0F, var14 + (var17 - 6.0F) / 2.0F, var6.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var5 * 0.8F));
         var1.drawText(
            var19,
            var7.where(),
            var11 + 7.0F + 6.0F + 2.0F,
            var14 + (var17 - var19.height()) / 2.0F,
            var6.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var5 * 0.9F)
         );
         var14 += var17 + 2.0F;
      }

      for (String var23 : var7.lines()) {
         var1.drawText(var7.textFont(), var23, var11 + 7.0F, var14, var6.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var5 * 0.92F));
         var14 += var7.textFont().height() + 1.5F;
      }

      for (lIIl11l111lIIl1ll var24 : var7.cards()) {
         ChatCards.render(var1, var24, var11 + (var7.bare() ? 0.0F : 7.0F), var14, var5, var6);
         var14 += ChatCards.height(var24) + 2.0F;
      }

      if (!var7.time().isEmpty()) {
         float var22 = var11 + var7.width() - (var7.bare() ? 0.0F : 7.0F) - var7.timeFont().width(var7.time());
         if (var7.read()) {
            MenuGlyph.CHECK
               .draw(
                  var1,
                  var22 - 6.0F - 1.0F,
                  var3 + var7.height() - (var7.bare() ? 0.0F : 5.0F) - 6.0F,
                  var6.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var5)
               );
         }

         var1.drawText(
            var7.timeFont(),
            var7.time(),
            var22,
            var3 + var7.height() - (var7.bare() ? 0.0F : 5.0F) - var7.timeFont().height() + 0.5F,
            var6.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var5)
         );
      }
   }

   @Override
   protected boolean onFooterClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (this.pendingButton != null && this.pendingButton.contains(var1, var3)) {
         this.pendingTag = "";
         this.pendingLabel = "";
         return true;
      }

      if (this.coordsButton != null && this.coordsButton.contains(var1, var3)) {
         this.attachCoords();
         return true;
      }

      if (this.inventoryButton != null && this.inventoryButton.contains(var1, var3)) {
         this.attachInventory();
         return true;
      }

      if (this.stickerButton != null && this.stickerButton.contains(var1, var3)) {
         this.pickerOpen = !this.pickerOpen;
         if (this.pickerOpen) {
            l1lll11l1l.Il111IlI1lI1I1IIIl11lll11l1I().ll1IlIIl1l1lI11lI111l();
         }

         return true;
      } else {
         this.focusInput();
         return true;
      }
   }

   private void renderGlobalRow(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8,
      String var9,
      String var10
   ) {
      float var11 = this.globalPick.II1Il11l111II11IIl(this.getActiveTab() == 0 ? 1.0F : 0.0F);
      float var12 = this.globalHover.II1Il11l111II11IIl(new MojangApi(var4, var5, var6, 24.0F).contains(var2, var3) ? 1.0F : 0.0F);
      float var13 = Math.max(var11, var12 * 0.45F);
      if (var13 > 0.002F) {
         var1.drawRoundedRect(
            var4 + 8.0F - 2.0F,
            var5 + 1.0F,
            var6 - 16.0F + 4.0F,
            22.0F,
            II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() * 0.5F),
            var8.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * var13)
         );
      }

      float var14 = var4 + 8.0F;
      float var15 = var5 + 4.0F;
      var1.drawRoundedRect(
         var14, var15, 16.0F, 16.0F, II1Il11l111II11IIl.RenderScreenEvent(8.0F), var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.2F)
      );
      MenuGlyph.CLOUD.draw(var1, var14 + 5.0F, var15 + 5.0F, var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
      Font var16 = Fonts.NEW_MEDIUM.getFont(5.0F);
      Font var17 = Fonts.NEW_REGULAR.getFont(4.7F);
      Font var18 = Fonts.NEW_REGULAR.getFont(4.4F);
      float var19 = var14 + 16.0F + 4.0F;
      float var20 = var4 + var6 - 8.0F;
      float var21 = var5 + (24.0F - var16.height() - var17.height() - 1.0F) / 2.0F;
      float var22 = var20 - var19;
      if (var10 != null) {
         float var23 = var18.width(var10);
         var1.drawText(
            var18, var10, var20 - var23, var21 + var16.height() - var18.height(), var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * 0.8F)
         );
         var22 -= var23 + 3.0F;
      }

      String var24 = t("gui.chat.tab.global");
      var1.drawText(var16, clip(var24, var16, var22), var19, var21, var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7));
      var1.drawText(
         var17, clip(var9, var17, var20 - var19), var19, var21 + var16.height() + 1.0F, var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
      );
   }

   private boolean lambda$buildNodeContacts$51() {
      return false;
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      if (this.input != null && this.input.isSelected()) {
         if (var1 == 257 || var1 == 335) {
            this.send();
            return true;
         }

         if (var1 == 256) {
            if (this.deleteMenuMessage != 0L) {
               this.deleteMenuMessage = 0L;
               return true;
            }

            if (this.pickerOpen) {
               this.pickerOpen = false;
               return true;
            }

            this.input.I1lIl1II11ll111l1lI1Il(false);
            this.blurred = true;
            return true;
         }

         if (this.input.keyPressed(var1, var2, var3)) {
            return true;
         }
      }

      return super.keyPressed(var1, var2, var3);
   }

   private List<StoreManager.l1IIl11lI> cloudOnlyOnline(List<org.zenith.base.cloud.site.MojangApi.II1Il11l111II11IIl> var1) {
      HashSet var2 = new HashSet();

      for (org.zenith.base.cloud.site.MojangApi.II1Il11l111II11IIl var4 : var1) {
         var2.add(var4.Il1111IIl1I1lll1I11IlI());
      }

      ArrayList var6 = new ArrayList();

      for (StoreManager.l1IIl11lI var5 : this.online) {
         if (var5.uid() > 0L && var2.add(var5.uid())) {
            var6.add(var5);
         }
      }

      return var6;
   }

   private void focusInput() {
      this.blurred = false;
      if (this.input != null) {
         this.input.I1lIl1II11ll111l1lI1Il(true);
      } else {
         this.wantFocus = true;
      }
   }

   private void bubble(String var1, long var2, String var4, String var5, long var6, boolean var8, boolean var9, boolean var10, boolean var11, Runnable var12) {
      this.bubble(var1, var2, var4, var5, var6, var8, var9, var10, var11, var12, null);
   }

   private static void wrapParagraph(String var0, Font var1, float var2, List<String> var3) {
      StringBuilder var4 = new StringBuilder();

      for (String var8 : var0.split(" ")) {
         while (var1.width(var8) > var2) {
            if (!var4.isEmpty()) {
               var3.add(var4.toString());
               var4 = new StringBuilder();
            }

            int var9 = fitting(var8, var1, var2);
            var3.add(var8.substring(0, var9));
            var8 = var8.substring(var9);
         }

         String var10 = var4.isEmpty() ? var8 : var4 + " " + var8;
         if (var1.width(var10) > var2 && !var4.isEmpty()) {
            var3.add(var4.toString());
            var4 = new StringBuilder(var8);
         } else {
            var4 = new StringBuilder(var10);
         }
      }

      if (!var4.isEmpty()) {
         var3.add(var4.toString());
      }
   }

   private void renderOnlineRow(
      org.zenith.utility.render.display.base.Animation var1,
      float var2,
      float var3,
      float var4,
      float var5,
      ZenithStyle var6,
      StoreManager.l1IIl11lI var7,
      boolean var8
   ) {
      float var9 = var2 + 8.0F;
      this.avatar(var1, var7.uid(), var7.username(), var9, var3 + 4.0F, 16.0F, var5, var6);
      Font var10 = Fonts.NEW_MEDIUM.getFont(5.0F);
      Font var11 = Fonts.NEW_REGULAR.getFont(4.7F);
      float var12 = var9 + 16.0F + 4.0F;
      float var13 = var4 - 16.0F - 16.0F - 4.0F;
      String var14 = this.knownRoles.get(var7.uid());
      String var15 = fitRole(roleLabel(var14), var13);
      String var16 = var8 ? t("gui.chat.you") : var7.CosmeticsCatalog();
      boolean var17 = var16 != null && !var16.isEmpty();
      float var18 = Math.max(var15.isEmpty() ? 0.0F : roleHeight(), var17 ? var11.height() : 0.0F);
      float var19 = var3 + (24.0F - var10.height() - (var18 > 0.0F ? var18 + 1.0F : 0.0F)) / 2.0F;
      var1.drawText(
         var10,
         clip(var7.username(), var10, var13),
         var12,
         var19,
         (var8 ? var6.getPrimaryColor().lI11lIl11Il11111llll() : var6.getTextEnable().lI11lIl11Il11111llll()).I1lllIIlIlll(var5)
      );
      float var20 = var19 + var10.height() + 1.0F;
      float var21 = var12;
      if (!var15.isEmpty()) {
         drawRole(var1, var15, var14, var12, var20 + (var18 - roleHeight()) / 2.0F, var5, var6);
         var21 += roleWidth(var15) + 3.0F;
      }

      float var22 = var12 + var13 - var21;
      if (var17 && var22 > 0.0F) {
         var1.drawText(
            var11, clip(var16, var11, var22), var21, var20 + (var18 - var11.height()) / 2.0F, var6.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var5)
         );
      }
   }

   @Override
   protected void build() {
      this.dayBroke = false;
      this.tabs("gui.chat.tab.global", "gui.chat.tab.direct");
      this.tabIcons(MenuGlyph.CLOUD, MenuGlyph.FRIENDS);
      if (this.getActiveTab() == 1) {
         this.buildDirect();
      } else {
         this.buildGlobal();
      }

      if (this.getActiveTab() == 0 && this.selectedUid != 0L) {
         this.buildSelectedAside();
      } else {
         this.buildConversationsAside();
      }
   }

   @Override
   public void tick() {
      this.prepareStickers();
      if (this.cardClosing) {
         this.cardReveal.II1Il11l111II11IIl(0.0F);
      }

      if (this.cardClosing && this.cardReveal.I1IlII1l1l1lll() <= 0.01F) {
         this.cardClosing = false;
         this.selectedUid = 0L;
         this.selectedName = "";
         this.selectedMcName = "";
         this.invalidate();
      }

      if (this.revision != this.seenRevision) {
         this.seenRevision = this.revision;
         this.invalidate();
      }

      long var1 = System.currentTimeMillis();
      if (siteMode()) {
         if (this.getActiveTab() == 0) {
            global().llll1lI1lIll1Il11IIII11I1l();
            if (var1 - this.lastRoster > 5000L) {
               this.lastRoster = var1;
               this.fetchRoster();
            }
         }

         direct().llll1lI1lIll1Il11IIII11I1l();
         int var3 = global().revision() * 31 + direct().revision();
         if (var3 != this.seenSiteRevision) {
            this.seenSiteRevision = var3;
            this.revision++;
         }
      } else {
         if (this.getActiveTab() == 0 && var1 - this.lastRoster > 5000L) {
            this.lastRoster = var1;
            this.fetchRoster();
         }

         CloudManager var11 = cloud();
         if (var11 != null && var11.social().l11l1111lll() != this.seenDirectSeq) {
            this.seenDirectSeq = var11.social().l11l1111lll();
            if (var11.social().llI1lI1I11lllIIllll() == this.peerUid) {
               this.lastPoll = 0L;
            }
         }

         if (this.getActiveTab() == 1 && this.hasPeer() && (this.peerUid != this.polledPeer || var1 - this.lastPoll > 2000L)) {
            this.lastPoll = var1;
            this.polledPeer = this.peerUid;
            this.fetchConversation(this.peerUid);
         }
      }

      int var12 = this.countForChange();
      String var4 = this.statusForChange();
      int var5 = Math.round(this.mainWidth());
      boolean var6 = this.getActiveTab() != this.lastTab;
      boolean var7 = !var4.equals(this.lastStatus);
      String var8 = this.searchQuery() == null ? "" : this.searchQuery();
      boolean var9 = !var8.equals(this.lastQuery);
      if (var12 != this.lastCount || var6 || var5 != this.lastColumn || var7 || var9) {
         boolean var10 = var12 > this.lastCount && this.lastCount >= 0 && !var6;
         this.lastCount = var12;
         this.lastTab = this.getActiveTab();
         this.lastColumn = var5;
         this.lastStatus = var4;
         this.lastQuery = var8;
         if (var10) {
            this.messageArrival.reset(0.0F);
            this.messageArrival.IllI1l1l1(1.0F);
         }

         if (var6) {
            this.focusInput();
            this.listReveal.reset(0.0F);
            this.listReveal.IllI1l1l1(1.0F);
            this.pickerOpen = false;
         }

         if (var6 || var7) {
            this.ghosts.clear();
            this.knownNodeGlobal.clear();
            this.knownNodeDirect.clear();
            this.knownSiteGlobal.clear();
         }

         if (var9 && var8.length() >= 2) {
            UserSearchApi.II1Il11l111II11IIl(var8, 8).whenComplete((var1x, var2) -> this.revision++);
         }

         this.deleteMenuMessage = 0L;
         this.invalidate();
         if (this.stickToEnd || var6) {
            this.stickToEnd = true;
            this.scrollToEnd();
         }
      }
   }

   private MojangApi glyphButton(
      org.zenith.utility.render.display.base.Animation var1,
      String var2,
      MenuGlyph var3,
      float var4,
      float var5,
      int var6,
      int var7,
      boolean var8,
      float var9,
      ZenithStyle var10
   ) {
      MojangApi var11 = new MojangApi(var4 - 2.0F, var5 - 3.0F, 10.0F, 12.0F);
      boolean var12 = var11.contains(var6, var7);
      float var13 = this.glyphHover
         .computeIfAbsent(var2, var0 -> new Animation(130L, 0.0F, Ill111IlI11l.ll1I1II1Il))
         .II1Il11l111II11IIl(!var12 && !var8 ? 0.0F : 1.0F);
      if (var13 > 0.01F) {
         var1.drawRoundedRect(
            var11.WeatherRenderer(),
            var11.WeatherPresets(),
            var11.width(),
            var11.height(),
            II1Il11l111II11IIl.RenderScreenEvent(var11.width() / 2.0F),
            var10.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var9 * var13 * 0.55F)
         );
      }

      var3.draw(
         var1, var4, var5, var10.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var10.getTextEnable().lI11lIl11Il11111llll(), var13).I1lllIIlIlll(var9)
      );
      return var11;
   }

   private int countGlobal(II1Il11I11lIlII1I1l11lIlIIl1l var1) {
      CloudManager var2 = cloud();
      int var3 = 0;

      for (I111IIll11l.l1I1IlllIlI var5 : var1.l1II1IIlII1I11lIll1lll()) {
         if (var5.I1I1lll1lIII1Il1llll1() == 0 && (var2 == null || !var2.prefs().CloudPresence(var5.username()))) {
            var3++;
         }
      }

      return var3;
   }

   private void clearConversation() {
      synchronized (this.conversationLock) {
         this.conversation = List.of();
      }
   }

   private static CloudManager cloud() {
      if (__avt == 23070) {
         return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI() == null ? null : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().FriendPreferences();
      } else {
         throw new IllegalStateException();
      }
   }

   private String peerUnder(long var1) {
      if (siteMode()) {
         List var9 = direct().Il1ll111lIIlI1ll11lIIl();
         int var10 = var9.size() * 31
            + (var9.isEmpty() ? 0 : (int)((I1lIIII1III1lIlIl1l.II1Il11l111II11IIl)var9.get(var9.size() - 1)).lIllIIIll11llIlll1ll1l());
         if (var1 != this.peerUnderFor || var10 != this.peerUnderStamp) {
            this.peerUnderFor = var1;
            this.peerUnderStamp = var10;
            this.peerUnderText = t("gui.chat.peer.site");

            for (int var11 = var9.size() - 1; var11 >= 0; var11--) {
               I1lIIII1III1lIlIl1l.II1Il11l111II11IIl var6 = (I1lIIII1III1lIlIl1l.II1Il11l111II11IIl)var9.get(var11);
               if (var6.l11Il1IlIl1l() == var1) {
                  lIIl11l111lIIl1ll var7 = lIIl11l111lIIl1ll.I1lllII11Il(var6.body()).IlllI1l1llII1II1II1llllII1I1l("at");
                  if (var7 != null) {
                     String var8 = IllI1l1l1.lIll1Il1lll111l11l1I1llllI(var7.l11II1IIl1IIlIll1IIl("s", ""), var7.l11II1IIl1IIlIll1IIl("m", ""));
                     if (!var8.isEmpty()) {
                        this.peerUnderText = var8;
                     }
                  }
                  break;
               }
            }
         }

         return this.peerUnderText;
      } else {
         II1Il11I11lIlII1I1l11lIlIIl1l var3 = state();
         I1lIl1lIIl1l111lllIlIIlIIlI1 var4 = var3 == null ? null : var3.CloudManager(var1);
         if (var4 == null) {
            return t("gui.friends.status.offline");
         }

         String var5 = var4.CosmeticsCatalog();
         return var5.isEmpty() ? t("gui.friends.status.online") : var5;
      }
   }

   private void buildSiteConversation() {
      I1lIIII1III1lIlIl1l var1 = direct();
      long var2 = var1.l11llI1Ill1IllIIlI1lllIIlIII();
      List var4 = var1.Il1ll111lIIlI1ll11lIIl();
      I1lIIII1III1lIlIl1l.II1Il11l111II11IIl var5 = var4.isEmpty() ? null : (I1lIIII1III1lIlIl1l.II1Il11l111II11IIl)var4.get(var4.size() - 1);
      long var6 = 0L;
      boolean var8 = false;
      String var9 = null;

      for (I1lIIII1III1lIlIl1l.II1Il11l111II11IIl var11 : var4) {
         boolean var12 = var11.l11Il1IlIl1l() != var2;
         String var13 = var12 ? "" : var1.lI1l11l1IIIl1l1lIIllIIII();
         boolean var14 = !var12 && (!var13.equals(var9) || var8);
         var6 = this.daySeparator(var6, var11.Ill11lI1lIlllIl());
         var14 = var14 || this.dayBroke && !var12;
         this.dayBroke = false;
         var9 = var13;
         var8 = var12;
         this.bubble(var13, var12 ? 0L : var2, "", var11.body(), var11.Ill11lI1lIlllIl(), var12, var14, var11 == var5, var12 && var11.read(), null);
      }
   }

   public static final class Bubble {
      private final String author;
      private final long authorUid;
      private final String badge;
      private final String role;
      private final String where;
      private final List<String> lines;
      private final List<lIIl11l111lIIl1ll> cards;
      private final String time;
      private final boolean read;
      private final boolean mine;
      private final boolean showName;
      private final boolean newest;
      private final boolean bare;
      private final float width;
      private final float height;
      private final Font nameFont;
      private final Font textFont;
      private final Font timeFont;
      private static final int __avt = 23070;

      private Bubble(
         String var1,
         long var2,
         String var4,
         String var5,
         String var6,
         List<String> var7,
         List<lIIl11l111lIIl1ll> var8,
         String var9,
         boolean var10,
         boolean var11,
         boolean var12,
         boolean var13,
         boolean var14,
         float var15,
         float var16,
         Font var17,
         Font var18,
         Font var19
      ) {
         this.author = var1;
         this.authorUid = var2;
         this.badge = var4;
         this.role = var5;
         this.where = var6;
         this.lines = var7;
         this.cards = var8;
         this.time = var9;
         this.read = var10;
         this.mine = var11;
         this.showName = var12;
         this.newest = var13;
         this.bare = var14;
         this.width = var15;
         this.height = var16;
         this.nameFont = var17;
         this.textFont = var18;
         this.timeFont = var19;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.author, this.authorUid, this.badge, this.role, this.where, this.lines, this.cards, this.time, this.read, this.mine, this.showName, this.newest, this.bare, this.width, this.height, this.nameFont, this.textFont, this.timeFont);
      }

      @Override
      public final String toString() {
         return "Bubble[" + "author=" + this.author + ", " + "authorUid=" + this.authorUid + ", " + "badge=" + this.badge + ", " + "role=" + this.role + ", " + "where=" + this.where + ", " + "lines=" + this.lines + ", " + "cards=" + this.cards + ", " + "time=" + this.time + ", " + "read=" + this.read + ", " + "mine=" + this.mine + ", " + "showName=" + this.showName + ", " + "newest=" + this.newest + ", " + "bare=" + this.bare + ", " + "width=" + this.width + ", " + "height=" + this.height + ", " + "nameFont=" + this.nameFont + ", " + "textFont=" + this.textFont + ", " + "timeFont=" + this.timeFont + "]";
      }

      public List timeFont_R1() {
         return null;
      }
   }

   public static final class BubbleKey {
      private final String author;
      private final long authorUid;
      private final String role;
      private final String body;
      private final long time;
      private final boolean mine;
      private final boolean showName;
      private final boolean newest;
      private final boolean read;
      private final float column;
      private final String language;
      private final Font nameFont;
      private final Font textFont;
      private final Font timeFont;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.author, this.authorUid, this.role, this.body, this.time, this.mine, this.showName, this.newest, this.read, this.column, this.language, this.nameFont, this.textFont, this.timeFont);
      }

      private BubbleKey(
         String var1,
         long var2,
         String var4,
         String var5,
         long var6,
         boolean var8,
         boolean var9,
         boolean var10,
         boolean var11,
         float var12,
         String var13,
         Font var14,
         Font var15,
         Font var16
      ) {
         this.author = var1;
         this.authorUid = var2;
         this.role = var4;
         this.body = var5;
         this.time = var6;
         this.mine = var8;
         this.showName = var9;
         this.newest = var10;
         this.read = var11;
         this.column = var12;
         this.language = var13;
         this.nameFont = var14;
         this.textFont = var15;
         this.timeFont = var16;
      }

      @Override
      public final String toString() {
         return "BubbleKey[" + "author=" + this.author + ", " + "authorUid=" + this.authorUid + ", " + "role=" + this.role + ", " + "body=" + this.body + ", " + "time=" + this.time + ", " + "mine=" + this.mine + ", " + "showName=" + this.showName + ", " + "newest=" + this.newest + ", " + "read=" + this.read + ", " + "column=" + this.column + ", " + "language=" + this.language + ", " + "nameFont=" + this.nameFont + ", " + "textFont=" + this.textFont + ", " + "timeFont=" + this.timeFont + "]";
      }

      public int equals() {
         return 0;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class BubbleLayout {
      private final CloudChatSectionPanel.Bubble shape;
      private final lIIl11l111lIIl1ll coord;
      private static final int __avt = 23070;

      private BubbleLayout(CloudChatSectionPanel.Bubble var1, lIIl11l111lIIl1ll var2) {
         this.shape = var1;
         this.coord = var2;
      }

      @Override
      public final String toString() {
         return "BubbleLayout[" + "shape=" + this.shape + ", " + "coord=" + this.coord + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.shape, this.coord);
      }
   }

   public static final class ClipKey {
      private final String text;
      private final Font font;
      private final float maxWidth;
      private static final int __avt = 23070;

      private ClipKey(String var1, Font var2, float var3) {
         this.text = var1;
         this.font = var2;
         this.maxWidth = var3;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.text, this.font, this.maxWidth);
      }

      @Override
      public final String toString() {
         return "ClipKey[" + "text=" + this.text + ", " + "font=" + this.font + ", " + "maxWidth=" + this.maxWidth + "]";
      }
   }

   public static final class Ghost {
      private final int feed;
      private final String author;
      private final String role;
      private final String body;
      private final long time;
      private final boolean mine;
      private final long startedAt = System.currentTimeMillis();
      private static final int __avt = 23070;

      private float factor() {
         if (__avt == 23070) {
            float var1 = 1.0F - (float)(System.currentTimeMillis() - this.startedAt) / 240.0F;
            var1 = Math.max(0.0F, Math.min(1.0F, var1));
            return var1 * var1;
         } else {
            throw new IllegalStateException();
         }
      }

      private Ghost(int var1, String var2, String var3, String var4, long var5, boolean var7) {
         this.feed = var1;
         this.author = var2;
         this.role = var3;
         this.body = var4;
         this.time = var5;
         this.mine = var7;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
