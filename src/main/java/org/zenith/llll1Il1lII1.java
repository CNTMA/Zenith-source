package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.client.MinecraftClient;
import org.zenith.base.figura.FiguraMod;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.avatar.AvatarLayer;
import org.zenith.base.figura.avatar.AvatarManager;
import org.zenith.base.figura.avatar.UserData;
import org.zenith.base.figura.avatar.local.LocalAvatarLoader;

public final class llll1Il1lII1 {
   private static final AtomicLong lIIIIIlllIll1l11II11I = new AtomicLong();
   private static final ConcurrentHashMap<llll1Il1lII1.l1I1IlllIlI, llll1Il1lII1.IllI1l1l1> I11llllI111ll1lIl11lIIlI = new ConcurrentHashMap<>();
   private static final Map<Path, Long> lll11lI1IlII1 = new ConcurrentHashMap<>();
   private static final long IIIlll1lIIl = 60000L;
   private static final ExecutorService IIllllllllI1lIIlIlIll1 = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "Zenith Figura Loader");
      var1.setDaemon(true);
      var1.setPriority(Math.max(1, 4));
      return var1;
   });
   private static final String lIlIll1I11II1I11l1l1I1 = "cosmetics/";
   private static final int __avt = __aetherealVaultGate();

   public static void IlIlII1l1lI1I1l1III1llllI1111(UUID var0) {
      IllI1l1l1(var0, AvatarLayer.BODY);
   }

   private static void II1Il11l111II11IIl(UUID var0, Path var1, AvatarLayer var2) {
      if (var0 != null) {
         Path var3 = CosmeticsConfig(var1);
         if (var3 != null) {
            II1Il11l111II11IIl(var0, var3, var2, llll1Il1lII1.II1Il11l111II11IIl.lI1Ill11I1II1Il1IlllIllI1I1);
         }
      }
   }

   private static void l1IIIIl1lII1IlIIIll1(UUID var0, AvatarLayer var1) {
   }

   public static void l1I1IlllIlI(UUID var0, Path var1) {
      if (var0 != null) {
         Path var2 = CosmeticsConfig(var1);
         if (var2 != null) {
            II1Il11l111II11IIl(var0, var2, AvatarLayer.BODY, llll1Il1lII1.II1Il11l111II11IIl.l1lI111IlI1l);
         }
      }
   }

   public static boolean l1IIIIl1lII1IlIIIll1(UUID var0) {
      return AvatarManager.contains(var0, AvatarLayer.WEAPON);
   }

   public static Path l111lIIIIIll11lI1l1lI1llIII(String var0) {
      if (var0 != null && !var0.isBlank()) {
         Path var1 = lIll1l111l1l11II11I1II11II1.IIIIlIllI1111I1lIl(var0);
         if (var1 != null) {
            return var1;
         } else {
            Path var2 = org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll.toPath().toAbsolutePath().normalize();
            Path var3 = var2.resolve(var0).normalize();
            if (!var3.startsWith(var2)) {
               return null;
            } else {
               return Files.isRegularFile(var3.resolve("avatar.json")) ? var3 : II1Il11l111II11IIl(var0, var3);
            }
         }
      } else {
         return null;
      }
   }

   public static boolean lI1IlIl1I11II111l11l(UUID var0) {
      return AvatarManager.contains(var0, AvatarLayer.BODY);
   }

   private static void II1Il11l111II11IIl(llll1Il1lII1.l1I1IlllIlI var0, llll1Il1lII1.IllI1l1l1 var1, UserData var2, boolean var3) {
      if (I11llllI111ll1lIl11lIIlI.get(var0) == var1 && var3) {
         if (var1.I11l1I1II() == llll1Il1lII1.II1Il11l111II11IIl.IlI1Il1I1Il1II1lI11ll1) {
            AvatarManager.clear(var0.I1Il1l1l1I1I1lIlII1III1lIIl());
         }

         UserData var4 = AvatarManager.getOrCreate(var0.I1Il1l1l1I1I1lIlII1III1lIIl());
         if (var1.I11l1I1II() == llll1Il1lII1.II1Il11l111II11IIl.lI1Ill11I1II1Il1IlllIllI1I1) {
            var4.clear(var0.I11l1llIllll1lI1lll1II1I());
         }

         lll11lI1IlII1.remove(var1.IllIIlIlllIIIIl1lIIl());
         Queue var5 = var2.getAvatars();

         Avatar var6;
         while ((var6 = (Avatar)var5.poll()) != null) {
            var4.getAvatars().offer(var6);
         }

         I11llllI111ll1lIl11lIIlI.remove(var0, var1);
      } else {
         I11llllI111ll1lIl11lIIlI.remove(var0, var1);
         var2.clear();
         if (!var3) {
            lll11lI1IlII1.put(var1.IllIIlIlllIIIIl1lIIl(), System.currentTimeMillis() + 60000L);
            FiguraMod.LOGGER.warn("Ignoring unusable local avatar {} for {}", var1.IllIIlIlllIIIIl1lIIl(), var0.I1Il1l1l1I1I1lIlII1III1lIIl());
         }
      }
   }

   public static void l1lll11l1l(UUID var0, Path var1) {
      II1Il11l111II11IIl(var0, var1, AvatarLayer.WEAPON);
   }

   public static boolean IIIlll111l111(UUID var0) {
      return AvatarManager.contains(var0);
   }

   public static void NbtItemFilter(UUID var0) {
      IllI1l1l1(var0, AvatarLayer.WEAPON);
   }

   public static void IllI1l1l1(UUID var0, String var1) {
      IllI1l1l1(var0, l111lIIIIIll11lI1l1lI1llIII(var1));
   }

   public static void II1Il11l111II11IIl(UUID var0, Path var1) {
      if (var0 != null) {
         Path var2 = CosmeticsConfig(var1);
         if (var2 != null) {
            PotionItemFilter(var0);
            II1Il11l111II11IIl(var0, var2, AvatarLayer.BODY, llll1Il1lII1.II1Il11l111II11IIl.IlI1Il1I1Il1II1lI11ll1);
         }
      }
   }

   public static void l11IllI1I11(UUID var0) {
      if (var0 != null) {
         PotionItemFilter(var0);
         Animation(() -> AvatarManager.clear(var0));
      }
   }

   private static void PotionItemFilter(UUID var0) {
      if (var0 != null) {
         IllI1l1l1(var0, AvatarLayer.BODY);
         IllI1l1l1(var0, AvatarLayer.WEAPON);
      }
   }

   private static void II1Il11l111II11IIl(UUID var0, Path var1, AvatarLayer var2, llll1Il1lII1.II1Il11l111II11IIl var3) {
      Long var4 = lll11lI1IlII1.get(var1);
      if (var4 == null || System.currentTimeMillis() >= var4) {
         llll1Il1lII1.l1I1IlllIlI var5 = new llll1Il1lII1.l1I1IlllIlI(var0, var2);
         llll1Il1lII1.IllI1l1l1 var6 = I11llllI111ll1lIl11lIIlI.get(var5);
         if (var6 == null || !var6.IllIIlIlllIIIIl1lIIl().equals(var1) || var6.I11l1I1II() != var3) {
            llll1Il1lII1.IllI1l1l1 var7 = new llll1Il1lII1.IllI1l1l1(var1, var3, lIIIIIlllIll1l11II11I.incrementAndGet());
            I11llllI111ll1lIl11lIIlI.put(var5, var7);
            IIllllllllI1lIIlIlIll1.execute(() -> II1Il11l111II11IIl(var5, var7));
         }
      }
   }

   private static void IllI1l1l1(UUID var0, AvatarLayer var1) {
      if (var0 != null) {
         I11llllI111ll1lIl11lIIlI.remove(new llll1Il1lII1.l1I1IlllIlI(var0, var1));
      }
   }

   public static void II1Il11l111II11IIl(UUID var0, String var1) {
      II1Il11l111II11IIl(var0, l111lIIIIIll11lI1l1lI1llIII(var1));
   }

   private static void Animation(Runnable var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && !var1.isOnThread()) {
         var1.execute(var0);
      } else {
         var0.run();
      }
   }

   public static void IlII1lII1lIIIll(Path var0) {
      if (__avt == 23070) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1 != null && var1.player != null) {
            II1Il11l111II11IIl(var1.player.getUuid(), var0);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static void l1I1IlllIlI(UUID var0, AvatarLayer var1) {
      if (var0 != null) {
         IllI1l1l1(var0, var1);
         Animation(() -> AvatarManager.clear(var0, var1));
      }
   }

   public static Path CosmeticsConfig(Path var0) {
      if (var0 == null) {
         return null;
      }

      Path var1 = var0.toAbsolutePath().normalize();
      return Files.isDirectory(var1) && Files.isRegularFile(var1.resolve("avatar.json")) ? var1 : null;
   }

   public static UserData II1Il11l111II11IIl(Path var0, UUID var1) {
      if (__avt == 23070) {
         Path var2 = CosmeticsConfig(var0);
         if (var2 != null && var1 != null) {
            UserData var3 = new UserData(var1);
            LocalAvatarLoader.loadAvatar(var2, var3);
            return var3.getAvatars().isEmpty() ? null : var3;
         } else {
            return null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static void IllI1l1l1(UUID var0, Path var1) {
      II1Il11l111II11IIl(var0, var1, AvatarLayer.BODY);
   }

   public static void ItemFilter(UUID var0) {
      l1I1IlllIlI(var0, AvatarLayer.BODY);
   }

   private static Path II1Il11l111II11IIl(String var0, Path var1) {
      String var2 = var0.startsWith("cosmetics/") ? var0.substring("cosmetics/".length()) : var0;
      Path var3 = lIll1l111l1l11II11I1II11II1.IIIIlIllI1111I1lIl("builtin/" + var2);
      return var3 != null && Files.isRegularFile(var3.resolve("avatar.json")) ? var3 : var1;
   }

   public static void l1I1IlllIlI(UUID var0, String var1) {
      l1I1IlllIlI(var0, l111lIIIIIll11lI1l1lI1llIII(var1));
   }

   public static String IIIl1lIl1I1111llIlI1IIlIlI(Path var0) {
      if (var0 == null) {
         return "";
      }

      String var1 = lIll1l111l1l11II11I1II11II1.IIl1IlII1III1IIl1IIl(var0);
      if (!var1.isEmpty()) {
         return var1;
      }

      Path var2 = org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll.toPath().toAbsolutePath().normalize();
      Path var3 = var0.toAbsolutePath().normalize();
      return var3.startsWith(var2) ? var2.relativize(var3).toString().replace('\\', '/') : "";
   }

   private static void II1Il11l111II11IIl(llll1Il1lII1.l1I1IlllIlI var0, llll1Il1lII1.IllI1l1l1 var1) {
      if (I11llllI111ll1lIl11lIIlI.get(var0) == var1) {
         UserData var2 = new UserData(var0.I1Il1l1l1I1I1lIlII1III1lIIl());

         try {
            LocalAvatarLoader.loadAvatar(var1.IllIIlIlllIIIIl1lIIl(), var2, var0.I11l1llIllll1lI1lll1II1I());
         } catch (Throwable var5) {
            FiguraMod.LOGGER
               .error("Failed to prepare local avatar {} for {}", new Object[]{var1.IllIIlIlllIIIIl1lIIl(), var0.I1Il1l1l1I1I1lIlII1III1lIIl(), var5});
         }

         boolean var3 = var2.getAvatars(var0.I11l1llIllll1lI1lll1II1I()).stream().anyMatch(var0x -> var0x.loaded && var0x.renderer != null);
         MinecraftClient var4 = MinecraftClient.getInstance();
         if (var4 == null) {
            I11llllI111ll1lIl11lIIlI.remove(var0, var1);
         } else {
            var4.execute(() -> II1Il11l111II11IIl(var0, var1, var2, var3));
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void l1I1IlllIlI() {
   }

   public static void Illll1l1l1Il(UUID var0) {
      l1I1IlllIlI(var0, AvatarLayer.WEAPON);
   }

   public static void l1lll11l1l(UUID var0, String var1) {
      l1lll11l1l(var0, l111lIIIIIll11lI1l1lI1llIII(var1));
   }

   private llll1Il1lII1() {
   }

   enum II1Il11l111II11IIl {
      IlI1Il1I1Il1II1lI11ll1,
      lI1Ill11I1II1Il1IlllIllI1I1,
      l1lI111IlI1l;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class IllI1l1l1 {
      private final Path l1II1l11l1IIlI111I1;
      private final llll1Il1lII1.II1Il11l111II11IIl llllII1lllII1;
      private final long llll11I11I1l1llI111l;
      private static final int __avt = 23070;

      private IllI1l1l1(Path var1, llll1Il1lII1.II1Il11l111II11IIl var2, long var3) {
         this.l1II1l11l1IIlI111I1 = var1;
         this.llllII1lllII1 = var2;
         this.llll11I11I1l1llI111l = var3;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.l1II1l11l1IIlI111I1, this.llllII1lllII1, this.llll11I11I1l1llI111l);
      }

      public long I1I111IIl111Il1l11IlIl1lll1() {
         return this.llll11I11I1l1llI111l;
      }

      @Override
      public final String toString() {
         return "IllI1l1l1[" + "path=" + this.l1II1l11l1IIlI111I1 + ", " + "mode=" + this.llllII1lllII1 + ", " + "sequence=" + this.llll11I11I1l1llI111l + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public Path IllIIlIlllIIIIl1lIIl() {
         return this.l1II1l11l1IIlI111I1;
      }

      public llll1Il1lII1.II1Il11l111II11IIl I11l1I1II() {
         return this.llllII1lllII1;
      }
   }

   public static final class l1I1IlllIlI {
      private final UUID lI1l111ll1Il1III1llllI1Il11ll;
      private final AvatarLayer l1I11I1II1I1I11llIl11l;
      private static final int __avt = 23070;

      public UUID I1Il1l1l1I1I1lIlII1III1lIIl() {
         return this.lI1l111ll1Il1III1llllI1Il11ll;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lI1l111ll1Il1III1llllI1Il11ll, this.l1I11I1II1I1I11llIl11l);
      }

      public AvatarLayer I11l1llIllll1lI1lll1II1I() {
         return this.l1I11I1II1I1I11llIl11l;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "playerId=" + this.lI1l111ll1Il1III1llllI1Il11ll + ", " + "layer=" + this.l1I11I1II1I1I11llIl11l + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private l1I1IlllIlI(UUID var1, AvatarLayer var2) {
         this.lI1l111ll1Il1III1llllI1Il11ll = var1;
         this.l1I11I1II1I1I11llIl11l = var2;
      }
   }
}
