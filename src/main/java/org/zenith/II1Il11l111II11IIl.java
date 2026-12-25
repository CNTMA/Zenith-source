package org.zenith;

import java.io.File;
import java.lang.runtime.ObjectMethods;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import lombok.Generated;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.util.Identifier;
import org.zenith.base.bot.client.HeadlessBots;
import org.zenith.base.comand.CommandManager;
import org.zenith.base.filemanager.impl.way.WayManager;
import org.zenith.client.screens.nlgui.NLMenuScreen;
import org.zenith.client.screens.nlgui.style.StyleManager;
import org.zenith.client.screens.override.main.MainMenuScreen;
import org.zenith.client.screens.override.onboarding.OnboardingScreen;
import org.zenith.client.screens.override.particle.MenuParticleRenderer;
import org.zenith.client.screens.proxy.FreeProxyButton;
import org.zenith.utility.discord.DiscordManager;
import project.weye.Session;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.RAW, ignoreVirtualization = false)
public final class II1Il11l111II11IIl {
   public static II1Il11l111II11IIl II1Il11l111II11IIl = null;
   public static final String l1I1IlllIlI = "Zenith";
   public static final String IllI1l1l1 = "3.5";
   private static final String l1lll11l1l = "Zenith".toLowerCase();
   public static final File lIIl11l111lIIl1ll = new File(MinecraftClient.getInstance().runDirectory, "Zenith");
   private lI1llIl1lllIl111Il11l l1IIl11lI;
   private l11I1l1l11l111IIl1 I1lIIII1III1lIlIl1l;
   private I1IIIIl1lIIlI1Il1lIl1lIII1lI MojangApi;
   private lll1I1IIlllI11lI11IIlllI sortManager;
   private StyleManager Ill111IlI11l;
   private ll1I1l1IlIl1111l111l1111lIl I1l11IIlIIIll1l1lI1II;
   private llIll1lIlIIlIlII I1I1lI111lII1;
   private I1lIl1II11ll111l1lI1Il lIll1Il1lll111l11l1I1llllI;
   private lIl1lIll1IllIllllIl lIIIlI1III1;
   private NLMenuScreen IIl1IlII1III1IIl1IIl;
   private DiscordManager l11II1IIl1IIlIll1IIl;
   private MainMenuScreen l1I1IIl111Il1l1l;
   private MenuParticleRenderer IIIlll111l111;
   private I1I1lll1lIII1Il1llll1 lI1IlIl1I11II111l11l;
   private org.zenith.base.scripting.lIIl11l111lIIl1ll l1IIIIl1lII1IlIIIll1;
   private l1l1IIIIlI11llI l11IllI1I11;
   private IIIIlIllI1111I1lIl ItemFilter;
   private l11I11IIlIlI Illll1l1l1Il;
   private WayManager IlIlII1l1lI1I1l1III1llllI1111;
   private III1lII1lI1llIlllIl11lI1I1I1l1 NbtItemFilter;
   private II1lllIl11I1 PotionItemFilter;
   private llIl1I1l1Il1IlIlI SkullItemFilter;
   private RotationManager I1l1llll1llIlIl1II11II;
   private lI11II1Ill111l11llI1Il11I1lIll CaptchaLogger;
   private IIl1IlII1III1IIl1IIl CloudAvatarApi;
   private Il1II1lIlll11II1111II1 l1I1lI1I11;
   private CommandManager NetRegionManager;
   private llI11Il1II1ll1I1IIIII11 lIIll1llIll11I11Il;
   private I1l1llll1llIlIl1II11II UserSearchApi;
   private ConfigManager FriendPreferences;
   private l1ll111IIIl IlllIlllllllIIlI1lI11I11lIll;
   private IlllIlllllllIIlI1lI11I11lIll JsonFileUtils;
   private CloudManager CloudManager;
   private IIlIlll11I1III1IIlIl111111ll I1lIl1lIIl1l111lllIlIIlIIlI1;
   private CloudPresence I111IIll11l;
   private StoreManager IIlIlll11I1III1IIlIl111111ll;
   private II11IlIlIlI1ll1 CloudSocial;
   private CosmeticsLoader CloudPresence;
   private WardrobeManager I1lll11Il1l1lIllIll;
   private CosmeticsConfig II1Il11I11lIlII1I1l11lIlIIl1l;
   private l1I1lI1I11 StoreManager;
   private lII1lll1l1lI1II1IIIllII lI11II1lI11llI1I1lIIl;
   private l1I1IlllIlI l1l1I1I1II1Il1l1lI;
   private lII1l1l11IllII1lIllIIlIlIIl111 Il1lI1l1I1II1I1IIIllI;
   private final II1Il11l111II11IIl.II1Il11l111II11IIl_1 ConfigManager;
   private lI1IlI1I1I11I11ll1II1 Il11I1lI1llll1I1111ll;
   private static final int __avt = __aetherealVaultGate();

   @Generated
   public org.zenith.base.scripting.lIIl11l111lIIl1ll IIIlll111l111() {
      return this.l1IIIIl1lII1IlIIIll1;
   }

   @Generated
   public I1I1lll1lIII1Il1llll1 l1I1IIl111Il1l1l() {
      return this.lI1IlIl1I11II111l11l;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public IlllIlllllllIIlI1lI11I11lIll UserSearchApi() {
      return this.JsonFileUtils;
   }

   @Generated
   public lII1lll1l1lI1II1IIIllII I1lll11Il1l1lIllIll() {
      return this.lI11II1lI11llI1I1lIIl;
   }

   @Generated
   public lI1IlI1I1I11I11ll1II1 l1l1I1I1II1Il1l1lI() {
      return this.Il11I1lI1llll1I1111ll;
   }

   @Generated
   public WayManager ItemFilter() {
      return this.IlIlII1l1lI1I1l1III1llllI1111;
   }

   public static II1Il11l111II11IIl l1I1IlllIlI() {
      return II1Il11l111II11IIl;
   }

   @Generated
   public llIl1I1l1Il1IlIlI NbtItemFilter() {
      return this.SkullItemFilter;
   }

   @Generated
   public ll1I1l1IlIl1111l111l1111lIl sortManager() {
      return this.I1l11IIlIIIll1l1lI1II;
   }

   @Generated
   public lI11II1Ill111l11llI1Il11I1lIll SkullItemFilter() {
      return this.CaptchaLogger;
   }

   public static Identifier II1Il11l111II11IIl(String var0) {
      return Identifier.of(l1lll11l1l, var0);
   }

   @Generated
   public Il1II1lIlll11II1111II1 CaptchaLogger() {
      return this.l1I1lI1I11;
   }

   @Generated
   public DiscordManager lIIIlI1III1() {
      return this.l11II1IIl1IIlIll1IIl;
   }

   @Generated
   public IIIIlIllI1111I1lIl l1IIIIl1lII1IlIIIll1() {
      return this.ItemFilter;
   }

   @Generated
   public II1Il11l111II11IIl.II1Il11l111II11IIl_1 lI11II1lI11llI1I1lIIl() {
      return this.ConfigManager;
   }

   @Generated
   public CosmeticsConfig CloudSocial() {
      return this.II1Il11I11lIlII1I1l11lIlIIl1l;
   }

   @Generated
   public II1lllIl11I1 IlIlII1l1lI1I1l1III1llllI1111() {
      return this.PotionItemFilter;
   }

   @Generated
   public l1I1lI1I11 CloudPresence() {
      return this.StoreManager;
   }

   @Allow2Generation(level = GenerationLevel.BALANCED, ignoreVirtualization = false)
   public void init() {
      if (__avt == 23070) {
         org.zenith.NetRegionManager.lIIl11l111lIIl1ll(lIIl11l111lIIl1ll.toPath());
         this.l1IIl11lI = new lI1llIl1lllIl111Il11l();
         this.IlIlII1l1lI1I1l1III1llllI1111 = new WayManager();
         this.NbtItemFilter = new III1lII1lI1llIlllIl11lI1I1I1l1();
         this.ItemFilter = new IIIIlIllI1111I1lIl();
         this.MojangApi = new I1IIIIl1lIIlI1Il1lIl1lIII1lI();
         this.sortManager = new lll1I1IIlllI11lI11IIlllI();
         this.Illll1l1l1Il = new l11I11IIlIlI();
         this.l1I1lI1I11 = new Il1II1lIlll11II1111II1();
         this.l11IllI1I11 = new l1l1IIIIlI11llI();
         this.IlllIlllllllIIlI1lI11I11lIll = new l1ll111IIIl();
         this.Ill111IlI11l = new StyleManager();
         this.I1lIIII1III1lIlIl1l = new l11I1l1l11l111IIl1();
         this.SkullItemFilter = new llIl1I1l1Il1IlIlI();
         this.I1l1llll1llIlIl1II11II = new RotationManager();
         this.CaptchaLogger = new lI11II1Ill111l11llI1Il11I1lIll();
         this.CloudAvatarApi = new IIl1IlII1III1IIl1IIl();
         this.NetRegionManager = new CommandManager();
         this.PotionItemFilter = new II1lllIl11I1();
         this.lI1IlIl1I11II111l11l = new I1I1lll1lIII1Il1llll1();
         this.lIll1Il1lll111l11l1I1llllI = new I1lIl1II11ll111l1lI1Il();
         this.I1I1lI111lII1 = new llIll1lIlIIlIlII();
         this.lIIIlI1III1 = new lIl1lIll1IllIllllIl();
         this.IIl1IlII1III1IIl1IIl = new NLMenuScreen();
         this.l1I1IIl111Il1l1l = new MainMenuScreen();
         this.IIIlll111l111 = new MenuParticleRenderer();
         this.I1l11IIlIIIll1l1lI1II = new ll1I1l1IlIl1111l111l1111lIl();
         this.StoreManager = new l1I1lI1I11();
         this.StoreManager.load();
         this.lI11II1lI11llI1I1lIIl = new lII1lll1l1lI1II1IIIllII();
         this.lI11II1lI11llI1I1lIIl.l11II11I1111I1l1IllII1l().Il11IlIII1I1I1Il();
         FreeProxyButton.install();
         this.l1l1I1I1II1Il1l1lI = new l1I1IlllIlI();
         this.Il1lI1l1I1II1I1IIIllI = new lII1l1l11IllII1lIllIIlIlIIl111();
         this.lIIll1llIll11I11Il = new llI11Il1II1ll1I1IIIII11();
         this.UserSearchApi = new I1l1llll1llIlIl1II11II();
         this.FriendPreferences = new ConfigManager();

         try {
            this.l1IIIIl1lII1IlIIIll1 = new org.zenith.base.scripting.lIIl11l111lIIl1ll();
         } catch (Throwable var2) {
            var2.printStackTrace();
         }

         HeadlessBots.loadPersistentState();
         this.Il11I1lI1llll1I1111ll = new lI1IlI1I1I11I11ll1II1();
         this.IIl1IlII1III1IIl1IIl.initialize();
         this.JsonFileUtils = new IlllIlllllllIIlI1lI11I11lIll(lIIl11l111lIIl1ll.toPath());
         this.CloudManager = new CloudManager(lIIl11l111lIIl1ll.toPath(), this.JsonFileUtils);
         this.IIlIlll11I1III1IIlIl111111ll = new StoreManager(this.CloudManager);
         this.CloudManager.IIIIlIllI1111I1lIl();
         org.zenith.base.cloud.site.sortManager.start();
         org.zenith.base.cloud.site.I1I1lI111lII1.start();
         this.CloudPresence = new CosmeticsLoader(lIIl11l111lIIl1ll.toPath());
         this.CloudPresence.IIll1ll1I111lI();
         this.II1Il11I11lIlII1I1l11lIlIIl1l = new CosmeticsConfig(this.CloudPresence, lIIl11l111lIIl1ll.toPath());
         this.I1lIl1lIIl1l111lllIlIIlIIlI1 = new IIlIlll11I1III1IIlIl111111ll(
            this.CloudManager, this.CloudPresence, this.StoreManager
         );
         this.I111IIll11l = new CloudPresence(this.CloudManager, this.StoreManager);
         this.CloudSocial = new II11IlIlIlI1ll1();
         this.I1lll11Il1l1lIllIll = new WardrobeManager(lIIl11l111lIIl1ll.toPath());
         new llllII11l1111IlI1l();
         new l1II111lII11lIlIllI11Illl();
         new lIll1l1lllIlIlIl1I();
         new lllIlIlI1lI1111l();
         WardrobeShotsManager.lllI1IIllI1II1(lIIl11l111lIIl1ll.toPath());
         this.l11II1IIl1IIlIll1IIl = new DiscordManager();
         this.l11II1IIl1IIlIll1IIl.init();
      } else {
         throw new IllegalStateException();
      }
   }

   public static void I1l1llll1llIlIl1II11II() {
   }

   @Generated
   public II11IlIlIlI1ll1 I1lIl1lIIl1l111lllIlIIlIIlI1() {
      return this.CloudSocial;
   }

   @Generated
   public I1IIIIl1lIIlI1Il1lIl1lIII1lI I1lIIII1III1lIlIl1l() {
      return this.MojangApi;
   }

   public Screen IllI1l1l1() {
      return org.zenith.Il11I1lI1llll1I1111ll.IlI1I11lIlll1111Il() ? this.l1I1IIl111Il1l1l : new OnboardingScreen();
   }

   @Generated
   public l11I1l1l11l111IIl1 l1IIl11lI() {
      return this.I1lIIII1III1lIlIl1l;
   }

   @Generated
   public CommandManager CloudAvatarApi() {
      return this.NetRegionManager;
   }

   @Generated
   public lI1llIl1lllIl111Il11l lIIl11l111lIIl1ll() {
      return this.l1IIl11lI;
   }

   public l1ll111IIIl l1lll11l1l() {
      return this.IlllIlllllllIIlI1lI11I11lIll;
   }

   @Generated
   public StoreManager CloudManager() {
      return this.IIlIlll11I1III1IIlIl111111ll;
   }

   private static void II1Il11l111II11IIl(String var0, Throwable var1) {
      System.err.println("[Zenith] shutdown: " + var0 + " failed");
      var1.printStackTrace();
   }

   @Generated
   public I1lIl1II11ll111l1lI1Il I1l11IIlIIIll1l1lI1II() {
      return this.lIll1Il1lll111l11l1I1llllI;
   }

   @Generated
   public lII1l1l11IllII1lIllIIlIlIIl111 StoreManager() {
      return this.Il1lI1l1I1II1I1IIIllI;
   }

   public static boolean II1Il11l111II11IIl() {
      return System.getProperty("DevMode") != null;
   }

   @Generated
   public l11I11IIlIlI l11IllI1I11() {
      return this.Illll1l1l1Il;
   }

   @Generated
   public l1I1IlllIlI II1Il11I11lIlII1I1l11lIlIIl1l() {
      return this.l1l1I1I1II1Il1l1lI;
   }

   @Generated
   public llIll1lIlIIlIlII Ill111IlI11l() {
      return this.I1I1lI111lII1;
   }

   @Generated
   public lIl1lIll1IllIllllIl I1I1lI111lII1() {
      return this.lIIIlI1III1;
   }

   @Generated
   public IIlIlll11I1III1IIlIl111111ll IlllIlllllllIIlI1lI11I11lIll() {
      return this.I1lIl1lIIl1l111lllIlIIlIIlI1;
   }

   @Generated
   public llI11Il1II1ll1I1IIIII11 l1I1lI1I11() {
      return this.lIIll1llIll11I11Il;
   }

   @Generated
   public RotationManager PotionItemFilter() {
      return this.I1l1llll1llIlIl1II11II;
   }

   @Generated
   public CosmeticsLoader I111IIll11l() {
      return this.CloudPresence;
   }

   @Generated
   public MenuParticleRenderer l11II1IIl1IIlIll1IIl() {
      return this.IIIlll111l111;
   }

   @Generated
   public IIl1IlII1III1IIl1IIl I1l1llll1llIlIl1II11II_R1() {
      return this.CloudAvatarApi;
   }

   @Generated
   public lll1I1IIlllI11lI11IIlllI getSortManager() {
      return this.sortManager;
   }

   public llIl1I1l1Il1IlIlI IIlIlll11I1III1IIlIl111111ll() {
      return null;
   }

   @Generated
   public CloudPresence JsonFileUtils() {
      return this.I111IIll11l;
   }

   @Generated
   public NLMenuScreen lIll1Il1lll111l11l1I1llllI() {
      return this.IIl1IlII1III1IIl1IIl;
   }

   @Generated
   public ConfigManager lIIll1llIll11I11Il() {
      return this.FriendPreferences;
   }

   @Generated
   public III1lII1lI1llIlllIl11lI1I1I1l1 Illll1l1l1Il() {
      return this.NbtItemFilter;
   }

   @Generated
   public StyleManager MojangApi() {
      return this.Ill111IlI11l;
   }

   @Generated
   public WardrobeManager IIlIlll11I1III1IIlIl111111ll_R1() {
      return this.I1lll11Il1l1lIllIll;
   }

   @Allow2Generation(level = GenerationLevel.BALANCED)
   public void shutdown() {
      if (__avt == 23070) {
         if (this.l1IIIIl1lII1IlIIIll1 != null) {
            try {
               this.l1IIIIl1lII1IlIIIll1.shutdown();
            } catch (Throwable var16) {
            }
         }

         if (this.CloudPresence != null) {
            try {
               this.CloudPresence.shutdown();
            } catch (Throwable var15) {
               II1Il11l111II11IIl("cosmeticManager", var15);
            }
         }

         if (this.CloudSocial != null) {
            try {
               this.CloudSocial.shutdown();
            } catch (Throwable var14) {
               II1Il11l111II11IIl("voiceManager", var14);
            }
         }

         if (this.CloudManager != null) {
            try {
               this.CloudManager.shutdown();
            } catch (Throwable var13) {
               II1Il11l111II11IIl("cloudManager", var13);
            }
         }

         if (this.JsonFileUtils != null) {
            try {
               this.JsonFileUtils.save();
            } catch (Throwable var12) {
               II1Il11l111II11IIl("cloudFriends", var12);
            }
         }

         if (this.lIll1Il1lll111l11l1I1llllI != null) {
            try {
               this.lIll1Il1lll111l11l1I1llllI.close();
            } catch (Throwable var11) {
               II1Il11l111II11IIl("emoteManager", var11);
            }
         }

         try {
            this.ItemFilter.save();
         } catch (Throwable var10) {
            II1Il11l111II11IIl("friendManager", var10);
         }

         try {
            this.IlIlII1l1lI1I1l1III1llllI1111.save();
         } catch (Throwable var9) {
            II1Il11l111II11IIl("wayManager", var9);
         }

         try {
            this.Illll1l1l1Il.save();
         } catch (Throwable var8) {
            II1Il11l111II11IIl("staffManager", var8);
         }

         try {
            this.Ill111IlI11l.save();
         } catch (Throwable var7) {
            II1Il11l111II11IIl("styleManager", var7);
         }

         try {
            this.Il1lI1l1I1II1I1IIIllI.save();
         } catch (Throwable var6) {
            II1Il11l111II11IIl("playTimeManager", var6);
         }

         try {
            this.NbtItemFilter.save();
         } catch (Throwable var5) {
            II1Il11l111II11IIl("macroManager", var5);
         }

         try {
            this.FriendPreferences.save();
         } catch (Throwable var4) {
            II1Il11l111II11IIl("configManager", var4);
         }

         try {
            HeadlessBots.savePersistentState();
         } catch (Throwable var3) {
            II1Il11l111II11IIl("bots state", var3);
         }

         try {
            HeadlessBots.disconnectAll();
         } catch (Throwable var2) {
            II1Il11l111II11IIl("bots disconnect", var2);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public II1Il11l111II11IIl() {
      II1Il11l111II11IIl = this;
      this.ConfigManager = new II1Il11l111II11IIl.II1Il11l111II11IIl_1();
      lI111l1I1IlI111111ll1IIII1.ll11lIllIlI1IlI1I111111IlIlIll(this.ConfigManager.getUsername());
   }

   @Generated
   public l1l1IIIIlI11llI lI1IlIl1I11II111l11l() {
      return this.l11IllI1I11;
   }

   @Generated
   public MainMenuScreen IIl1IlII1III1IIl1IIl() {
      return this.l1I1IIl111Il1l1l;
   }

   @Generated
   public CloudManager FriendPreferences() {
      return this.CloudManager;
   }

   @Generated
   public I1l1llll1llIlIl1II11II NetRegionManager() {
      return this.UserSearchApi;
   }

   @Allow2Generation(level = GenerationLevel.FAST)
   public static class II1Il11l111II11IIl_1 {
      public static final long l11Il1Il1IIl = -1L;
      public static final long Il1II11Ill1Il11l1llIl11lIIIIl = Long.MAX_VALUE;
      private static final long I1II1Il1I1ll11Il1I1llI11 = 10L;
      private static final long CosmeticsLoader = 1825L;
      private static final DateTimeFormatter I1Il11IlI = DateTimeFormatter.ofPattern("dd.MM.yyyy");
      private static final DateTimeFormatter[] lllI1IIllI1II1 = new DateTimeFormatter[]{
         DateTimeFormatter.ofPattern("dd.MM.yyyy"),
         DateTimeFormatter.ofPattern("range.M.yyyy"),
         DateTimeFormatter.ISO_LOCAL_DATE,
         DateTimeFormatter.ofPattern("dd/MM/yyyy")
      };
      private final String username;
      private final String IIIl1lIl1I1111llIlI1IIlIlI;
      private final String CosmeticsConfig;
      private final II1Il11l111II11IIl.II1Il11l111II11IIl_1.II1Il11l111II11IIl_2 CosmeticsAssets;
      private volatile II1Il11l111II11IIl.II1Il11l111II11IIl_1.IllI1l1l1 Ill1lI1III11I111IlIIl;
      private volatile II1Il11l111II11IIl.II1Il11l111II11IIl_1.l1I1IlllIlI lIl1IllIII1lI;
      private volatile int lIl11I1111lIll1lIll;
      private static final int __avt = __aetherealVaultGate();

      public long Il1II11Ill1Il11l1llIl11lIIIIl(LocalDate var1, LocalDate var2) {
         return 0L;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Generated
      public String getUsername() {
         return this.username;
      }

      public long ConfigManager() {
         return this.CosmeticsLoader().CosmeticsAssets();
      }

      public II1Il11l111II11IIl.II1Il11l111II11IIl_1.II1Il11l111II11IIl_2 Il1lI1l1I1II1I1IIIllI() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            II1Il11l111II11IIl.II1Il11l111II11IIl_1.IllI1l1l1 var1 = this.Ill1lI1III11I111IlIIl;
            if (this.CosmeticsAssets != II1Il11l111II11IIl.II1Il11l111II11IIl_1.II1Il11l111II11IIl_2.lll11lIl1IlllI11lIlI1IlIlIIIIl
               && (var1 == null || !var1.lll11lIl1IlllI11lIlI1IlIlIIIIl())) {
               return var1 != null && var1.lIl1IllIII1lI() != null ? var1.lIl1IllIII1lI() : this.CosmeticsAssets;
            } else {
               return II1Il11l111II11IIl.II1Il11l111II11IIl_1.II1Il11l111II11IIl_2.lll11lIl1IlllI11lIlI1IlIlIIIIl;
            }
         }
      }

      private II1Il11l111II11IIl.II1Il11l111II11IIl_1.l1I1IlllIlI CosmeticsLoader() {
         II1Il11l111II11IIl.II1Il11l111II11IIl_1.IllI1l1l1 var1 = this.Ill1lI1III11I111IlIIl;
         LocalDate var2 = LocalDate.now();
         long var3 = var2.toEpochDay();
         II1Il11l111II11IIl.II1Il11l111II11IIl_1.l1I1IlllIlI var5 = this.lIl1IllIII1lI;
         if (var5 != null && var5.CosmeticsConfig() == var3 && var5.IIIl1lIl1I1111llIlI1IIlIlI() == var1) {
            return var5;
         }

         LocalDate var6;
         long var7;
         if (var1 == null || var1.lIl1IllIII1lI() == null || var1.CosmeticsAssets() < 0L) {
            var6 = l1I1IlllIlI(this.CosmeticsConfig);
            var7 = var6 == null ? -1L : (var6.isAfter(var2.plusYears(10L)) ? Long.MAX_VALUE : II1Il11l111II11IIl(var2, var6));
         } else if (var1.CosmeticsAssets() > 1825L) {
            var6 = null;
            var7 = Long.MAX_VALUE;
         } else {
            var6 = var1.lIl11I1111lIll1lIll().plusDays(var1.CosmeticsAssets());
            var7 = II1Il11l111II11IIl(var2, var6);
         }

         II1Il11l111II11IIl.II1Il11l111II11IIl_1.l1I1IlllIlI var9 = new II1Il11l111II11IIl.II1Il11l111II11IIl_1.l1I1IlllIlI(
            var1, var3, var7, var7 == Long.MAX_VALUE ? null : var6
         );
         this.lIl1IllIII1lI = var9;
         return var9;
      }

      public boolean l11Il1Il1IIl() {
         return this.ConfigManager() == 0L;
      }

      public void II1Il11l111II11IIl(II1Il11l111II11IIl.II1Il11l111II11IIl_1.II1Il11l111II11IIl_2 var1, long var2, boolean var4) {
         if (__avt == 23070) {
            this.Ill1lI1III11I111IlIIl = new II1Il11l111II11IIl.II1Il11l111II11IIl_1.IllI1l1l1(var1, var2, LocalDate.now(), var4);
            this.lIl11I1111lIll1lIll++;
         } else {
            throw new IllegalStateException();
         }
      }

      public II1Il11l111II11IIl_1() {
         if (System.getProperty("DevMode") == null) {
            Session.loadWEye();

            II1Il11l111II11IIl.II1Il11l111II11IIl_1.II1Il11l111II11IIl_2 var1;
            boolean var2;
            try {
               String var3 = Session.getRole();
               var2 = var3 == null || var3.isBlank();
               var1 = II1Il11l111II11IIl.II1Il11l111II11IIl_1.II1Il11l111II11IIl_2.IllI1l1l1(var3);
            } catch (Exception var4) {
               var1 = II1Il11l111II11IIl.II1Il11l111II11IIl_1.II1Il11l111II11IIl_2.IllI1l1l1(null);
               var2 = true;
            }

            IllI1I1IIIllllI.lllIlIIIII1l(var2);
            this.CosmeticsAssets = var1;
            this.username = Session.getUsername();
            this.IIIl1lIl1I1111llIlI1IIlIlI = Session.getUid();
            this.CosmeticsConfig = Session.getExpirationDate();
         } else {
            this.CosmeticsAssets = II1Il11l111II11IIl.II1Il11l111II11IIl_1.II1Il11l111II11IIl_2.IllI1l1l1(System.getProperty("DevRole", "Opus/Private"));
            this.username = System.getProperty("DevName", "Bogdan");
            this.CosmeticsConfig = "01.01.2048";
            this.IIIl1lIl1I1111llIlI1IIlIlI = System.getProperty("DevUid", "332");
         }
      }

      @Generated
      public String lllI1IIllI1II1() {
         return this.CosmeticsConfig;
      }

      public String Il1II11Ill1Il11l1llIl11lIIIIl() {
         LocalDate var1 = this.CosmeticsLoader().Ill1lI1III11I111IlIIl();
         return var1 == null ? "-" : I1Il11IlI.format(var1);
      }

      @Generated
      public String I1Il11IlI() {
         return this.IIIl1lIl1I1111llIlI1IIlIlI;
      }

      private static long II1Il11l111II11IIl(LocalDate var0, LocalDate var1) {
         return var0.isAfter(var1) ? 0L : ChronoUnit.DAYS.between(var0, var1) + 1L;
      }

      public long I1II1Il1I1ll11Il1I1llI11() {
         return this.lIl11I1111lIll1lIll;
      }

      static LocalDate l1I1IlllIlI(String var0) {
         if (var0 == null) {
            return null;
         }

         String var1 = var0.trim();
         if (var1.isEmpty()) {
            return null;
         }

         if (var1.chars().allMatch(Character::isDigit)) {
            try {
               long var10 = Long.parseLong(var1);
               long var11 = var1.length() > 11 ? var10 : var10 * 1000L;
               return Instant.ofEpochMilli(var11).atZone(ZoneId.systemDefault()).toLocalDate();
            } catch (RuntimeException var8) {
               return null;
            }
         } else {
            int var2 = var1.indexOf(84);
            if (var2 < 0 && var1.length() > 10 && var1.charAt(4) == '-' && var1.charAt(10) == ' ') {
               var2 = 10;
            }

            if (var2 > 0) {
               var1 = var1.substring(0, var2);
            }

            for (DateTimeFormatter var6 : lllI1IIllI1II1) {
               try {
                  return LocalDate.parse(var1, var6);
               } catch (DateTimeParseException var9) {
               }
            }

            return null;
         }
      }

      public boolean Il11I1lI1llll1I1111ll() {
         return this.ConfigManager() == Long.MAX_VALUE;
      }

      public enum II1Il11l111II11IIl_2 {
         lll11lIl1IlllI11lIlI1IlIlIIIIl("Admin"),
         II1IIlI11I1IlIllIIIIII111lll1I("Private"),
         llI1l111111I1lll1IIl11lllIIl1("Opus"),
         IlI11II1l1Ill1lllIl1("Opus/Private"),
         IIIl1llll1lIIlI1lIlII1l1lI1III("User");

         final String name;
         private static final int __avt = __aetherealVaultGate();

         @Generated
         public String getName() {
            return this.name;
         }

         public static II1Il11l111II11IIl.II1Il11l111II11IIl_1.II1Il11l111II11IIl_2 IllI1l1l1(String var0) {
            if (var0 == null) {
               return IlI11II1l1Ill1lllIl1;
            }

            String var1 = var0.trim().toLowerCase(Locale.ROOT);
            if (var1.isEmpty()) {
               return IlI11II1l1Ill1lllIl1;
            }

            switch (var1) {
               case "admin":
               case "administrator":
                  return lll11lIl1IlllI11lIlI1IlIlIIIIl;
               case "user":
                  return IIIl1llll1lIIlI1lIlII1l1lI1III;
               case "opus":
               case "zenith opus":
               case "recode":
               case "zenith recode":
                  return llI1l111111I1lll1IIl11lllIIl1;
               case "private":
               case "zenith private":
               case "zenith recode 1.21.11":
                  return II1IIlI11I1IlIllIIIIII111lll1I;
               default:
                  return !var1.startsWith("3.0") && !var1.contains("beta") ? IlI11II1l1Ill1lllIl1 : II1IIlI11I1IlIllIIIIII111lll1I;
            }
         }

         @Generated
         II1Il11l111II11IIl_2(String var3) {
            this.name = var3;
         }

         private static int __aetherealVaultGate() {
            return 23070;
         }
      }

      public static final class IllI1l1l1 {
         private final II1Il11l111II11IIl.II1Il11l111II11IIl_1.II1Il11l111II11IIl_2 lllI1l1lllIl1l1;
         private final long lllIlIIIII1l;
         private final LocalDate I1IIIlll11l1llIl1ll;
         private final boolean lI1ll11IlIl1II1lIlll1I;
         private static final int __avt = 23070;

         public II1Il11l111II11IIl.II1Il11l111II11IIl_1.II1Il11l111II11IIl_2 lIl1IllIII1lI() {
            return this.lllI1l1lllIl1l1;
         }

         private static int __aetherealVaultGate() {
            return 23070;
         }

         public long CosmeticsAssets() {
            return this.lllIlIIIII1l;
         }

         @Override
         public final String toString() {
            return "IllI1l1l1[" + "tier=" + this.lllI1l1lllIl1l1 + ", " + "days=" + this.lllIlIIIII1l + ", " + "on=" + this.I1IIIlll11l1llIl1ll + ", " + "admin=" + this.lI1ll11IlIl1II1lIlll1I + "]";
         }

         public LocalDate lIl11I1111lIll1lIll() {
            return this.I1IIIlll11l1llIl1ll;
         }

         public boolean lll11lIl1IlllI11lIlI1IlIlIIIIl() {
            return this.lI1ll11IlIl1II1lIlll1I;
         }

         @Override
         public final int hashCode() {
            return java.util.Objects.hash(this.lllI1l1lllIl1l1, this.lllIlIIIII1l, this.I1IIIlll11l1llIl1ll, this.lI1ll11IlIl1II1lIlll1I);
         }

         private IllI1l1l1(II1Il11l111II11IIl.II1Il11l111II11IIl_1.II1Il11l111II11IIl_2 var1, long var2, LocalDate var4, boolean var5) {
            this.lllI1l1lllIl1l1 = var1;
            this.lllIlIIIII1l = var2;
            this.I1IIIlll11l1llIl1ll = var4;
            this.lI1ll11IlIl1II1lIlll1I = var5;
         }
      }

      public static final class l1I1IlllIlI {
         private final II1Il11l111II11IIl.II1Il11l111II11IIl_1.IllI1l1l1 ll1lII1l1I1IlIl1II1;
         private final long llI1lIII;
         private final long llII1lI1I1l;
         private final LocalDate lllllll1II111IlII1;
         private static final int __avt = 23070;

         public II1Il11l111II11IIl.II1Il11l111II11IIl_1.IllI1l1l1 IIIl1lIl1I1111llIlI1IIlIlI() {
            return this.ll1lII1l1I1IlIl1II1;
         }

         private static int __aetherealVaultGate() {
            return 23070;
         }

         @Override
         public final String toString() {
            return "l1I1IlllIlI[" + "site=" + this.ll1lII1l1I1IlIl1II1 + ", " + "epochDay=" + this.llI1lIII + ", " + "days=" + this.llII1lI1I1l + ", " + "till=" + this.lllllll1II111IlII1 + "]";
         }

         private l1I1IlllIlI(II1Il11l111II11IIl.II1Il11l111II11IIl_1.IllI1l1l1 var1, long var2, long var4, LocalDate var6) {
            this.ll1lII1l1I1IlIl1II1 = var1;
            this.llI1lIII = var2;
            this.llII1lI1I1l = var4;
            this.lllllll1II111IlII1 = var6;
         }

         public LocalDate Ill1lI1III11I111IlIIl() {
            return this.lllllll1II111IlII1;
         }

         @Override
         public final int hashCode() {
            return java.util.Objects.hash(this.ll1lII1l1I1IlIl1II1, this.llI1lIII, this.llII1lI1I1l, this.lllllll1II111IlII1);
         }

         public long CosmeticsAssets() {
            return this.llII1lI1I1l;
         }

         public long CosmeticsConfig() {
            return this.llI1lIII;
         }
      }
   }
}
