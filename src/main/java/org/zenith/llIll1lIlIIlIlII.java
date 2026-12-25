package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import lombok.Generated;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import org.zenith.base.figura.avatar.AvatarLayer;
import org.zenith.base.figura.avatar.AvatarManager;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public class llIll1lIlIIlIlII implements Globals {
   private Path IIlI1l1l1Il1 = null;
   private Path I11l1llII1Il = null;
   private Path IIIIlIIl11I1lll11 = null;
   private Path lIIIIIIll1l = null;
   private static final long l11I11l1l1IlI1l1l11I1lllll1 = 1000L;
   private final Map<llIll1lIlIIlIlII.IllI1l1l1, llIll1lIlIIlIlII.II1Il11l111II11IIl> l1l1Il1I11IlI1I1l1IIl1l1111lIl = new HashMap<>();
   private boolean lI1IlIlIl111;
   private final Map<UUID, llIll1lIlIIlIlII.l1I1IlllIlI> ll1l1l1I1l1II111l1IIllIl1lI1I = new HashMap<>();
   private final ListSetting I1llII111llllllI1l1 = new ListSetting("cosmetics.figura.render");
   private static final int __avt = 23070;

   public boolean Il1I1IlIllIllI1lIlIl1l1llIIIIl() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return !this.I1llII111llllllI1l1.Il11llII1l1("cosmetics.figura.render.self").isEnabled()
            && !this.I1llII111llllllI1l1.Il11llII1l1("cosmetics.figura.render.friends").isEnabled();
      }
   }

   @Allow2Generation(level = GenerationLevel.FAST)
   public void l1I1IIl111Il1l1l(Path var1) {
      if (!II1Il11l111II11IIl(this.IIlI1l1l1Il1, var1)) {
         this.IIlI1l1l1Il1 = var1;
         this.I11l1llII1Il = null;
         if (GC.player != null) {
            llll1Il1lII1.IlIlII1l1lI1I1l1III1llllI1111(GC.player.getUuid());
            this.l1l1Il1I11IlI1I1l1IIl1l1111lIl.remove(new llIll1lIlIIlIlII.IllI1l1l1(GC.player.getUuid(), AvatarLayer.BODY));
            if (var1 == null) {
               llll1Il1lII1.ItemFilter(GC.player.getUuid());
            }
         }
      }
   }

   @Generated
   public Path l1l1Il1l1lII1II111Ill() {
      return this.lIIIIIIll1l;
   }

   @Generated
   public Path IlI1l111l1IIlII1II1() {
      return this.I11l1llII1Il;
   }

   private void IllI1l1l1(Set<UUID> var1) {
      Iterator var2 = this.ll1l1l1I1l1II111l1IIllIl1lI1I.entrySet().iterator();

      while (var2.hasNext()) {
         UUID var3 = (UUID)((Entry)var2.next()).getKey();
         if (var1 == null || !var1.contains(var3)) {
            llll1Il1lII1.l11IllI1I11(var3);
            this.l11II1IIl1IIlIll1IIl(var3);
            var2.remove();
         }
      }
   }

   private static boolean II1Il11l111II11IIl(Path var0, Path var1) {
      return var0 != null && var1 != null ? var0.toAbsolutePath().normalize().equals(var1.toAbsolutePath().normalize()) : var0 == var1;
   }

   private static void II1Il11l111II11IIl(UUID var0, AvatarLayer var1) {
      if (var1 == AvatarLayer.WEAPON) {
         llll1Il1lII1.Illll1l1l1Il(var0);
      } else {
         llll1Il1lII1.ItemFilter(var0);
      }
   }

   private void II1Il11l111II11IIl(UUID var1, AvatarLayer var2, String var3, String var4) {
      boolean var5 = var2 == AvatarLayer.WEAPON;
      boolean var6 = var5 ? llll1Il1lII1.l1IIIIl1lII1IlIIIll1(var1) : llll1Il1lII1.lI1IlIl1I11II111l11l(var1);
      if (var3.isEmpty()) {
         if (!var4.isEmpty() && var6) {
            II1Il11l111II11IIl(var1, var2);
         }
      } else if (!var6 || !var3.equals(var4)) {
         if (this.II1Il11l111II11IIl(var1, var2, var3)) {
            if (var5) {
               llll1Il1lII1.l1lll11l1l(var1, var3);
            } else {
               llll1Il1lII1.IllI1l1l1(var1, var3);
            }
         }
      }
   }

   public boolean lI1l1lIl1I1111l1llIl1() {
      return this.I1llII111llllllI1l1.Il11llII1l1("cosmetics.figura.render.friends").isEnabled();
   }

   public String I1llI1lIlI1Ill11I() {
      return this.lI1IlIl1I11II111l11l(this.IIlI1l1l1Il1) ? llll1Il1lII1.IIIl1lIl1I1111llIlI1IIlIlI(this.IIlI1l1l1Il1) : "";
   }

   public llIll1lIlIIlIlII() {
      new ListSetting.II1Il11l111II11IIl(this.I1llII111llllllI1l1, "cosmetics.figura.render.self", true);
      new ListSetting.II1Il11l111II11IIl(this.I1llII111llllllI1l1, "cosmetics.figura.render.friends", true);
      EventManager.register(this);
   }

   private boolean II1Il11l111II11IIl(UUID var1, AvatarLayer var2, Object var3) {
      long var4 = System.currentTimeMillis();
      llIll1lIlIIlIlII.IllI1l1l1 var6 = new llIll1lIlIIlIlII.IllI1l1l1(var1, var2);
      llIll1lIlIIlIlII.II1Il11l111II11IIl var7 = this.l1l1Il1I11IlI1I1l1IIl1l1111lIl.get(var6);
      if (var7 != null && var7.lIl1III1llI1l1l1IlIlll().equals(var3) && var4 - var7.at() < 1000L) {
         return false;
      }

      this.l1l1Il1I11IlI1I1l1IIl1l1111lIl.put(var6, new llIll1lIlIIlIlII.II1Il11l111II11IIl(var3, var4));
      return true;
   }

   private static UUID II1Il11l111II11IIl(MinecraftClient var0, String var1) {
      if (var1 != null && !var1.isBlank()) {
         for (AbstractClientPlayerEntity var3 : var0.world.getPlayers()) {
            if (var3 != var0.player && var1.equalsIgnoreCase(var3.getGameProfile().name())) {
               return var3.getUuid();
            }
         }

         return null;
      } else {
         return null;
      }
   }

   @Generated
   public Path l11IllIlI1II1lllI11l11() {
      return this.IIlI1l1l1Il1;
   }

   @Allow2Generation(level = GenerationLevel.FAST)
   private void l1II1IIIl1I11() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.world != null && var1.player != null) {
         if (!this.lI1l1lIl1I1111l1llIl1()) {
            if (!this.lI1IlIlIl111) {
               this.lI1IlIlIl111 = true;
               this.IllI1l1l1(null);
            }
         } else {
            if (this.lI1IlIlIl111) {
               this.lI1IlIlIl111 = false;
               this.l1l1Il1I11IlI1I1l1IIl1l1111lIl.clear();
            }

            org.zenith.II1Il11l111II11IIl var2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
            CloudManager var3 = var2 == null ? null : var2.FriendPreferences();
            String var4 = var3 != null && var3.RenderScreenEvent() ? var3.IllllI1lIIIIl1I1lll111() : "";
            HashSet var5 = new HashSet();
            HashSet var6 = new HashSet();
            if (!var4.isEmpty()) {
               for (I1lIl1lIIl1l111lllIlIIlIIlI1 var8 : var3.state().l111lIIIIIll11lI1l1lI1llIII()) {
                  var6.add(var8.uid());
                  if (!var3.prefs().CloudPresence(var8.username()) && var4.equals(var8.server())) {
                     IllIII11lll1lIl11I.l1I1IlllIlI var9 = IllIII11lll1lIl11I.II1Il11l111II11IIl(var8.uid(), var8.II1lllIl11I1());
                     if (!var9.body().isEmpty() || !var9.IIIlIIIl1lII1IIIIII1ll1IIIl().isEmpty()) {
                        UUID var10 = II1Il11l111II11IIl(var1, var8.CosmeticsCatalog());
                        if (var10 != null) {
                           var5.add(var10);
                           llIll1lIlIIlIlII.l1I1IlllIlI var11 = this.ll1l1l1I1l1II111l1IIllIl1lI1I
                              .getOrDefault(var10, new llIll1lIlIIlIlII.l1I1IlllIlI("", ""));
                           this.II1Il11l111II11IIl(var10, AvatarLayer.BODY, var9.body(), var11.body());
                           this.II1Il11l111II11IIl(var10, AvatarLayer.WEAPON, var9.IIIlIIIl1lII1IIIIII1ll1IIIl(), var11.IIIlIIIl1lII1IIIIII1ll1IIIl());
                           this.ll1l1l1I1l1II111l1IIllIl1lI1I.put(var10, new llIll1lIlIIlIlII.l1I1IlllIlI(var9.body(), var9.IIIlIIIl1lII1IIIIII1ll1IIIl()));
                        }
                     }
                  }
               }
            }

            IllIII11lll1lIl11I.l1I1IlllIlI(var6);
            this.IllI1l1l1(var5);
         }
      }
   }

   @Generated
   public Path I111llIIlIllI11I1IlI1111IIl() {
      return this.IIIIlIIl11I1lll11;
   }

   @Allow2Generation(level = GenerationLevel.FAST)
   private Path II1Il11l111II11IIl(UUID var1, AvatarLayer var2, Path var3, Path var4) {
      boolean var5 = var2 == AvatarLayer.WEAPON;
      boolean var6 = var5 ? llll1Il1lII1.l1IIIIl1lII1IlIIIll1(var1) : llll1Il1lII1.lI1IlIl1I11II111l11l(var1);
      if (this.II1IIlIlIllIl1lI1() && var3 != null && this.lI1IlIl1I11II111l11l(var3)) {
         if (var6 && II1Il11l111II11IIl(var3, var4)) {
            return var4;
         }

         if (!var6 && !this.II1Il11l111II11IIl(var1, var2, var3)) {
            return var3;
         }

         if (var5) {
            llll1Il1lII1.l1lll11l1l(var1, var3);
         } else {
            llll1Il1lII1.IllI1l1l1(var1, var3);
         }

         return var3;
      } else {
         if (var6) {
            II1Il11l111II11IIl(var1, var2);
         }

         return null;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void l11II1IIl1IIlIll1IIl(UUID var1) {
      if (var1 != null && !this.l1l1Il1I11IlI1I1l1IIl1l1111lIl.isEmpty()) {
         this.l1l1Il1I11IlI1I1l1IIl1l1111lIl.remove(new llIll1lIlIIlIlII.IllI1l1l1(var1, AvatarLayer.BODY));
         this.l1l1Il1I11IlI1I1l1IIl1l1111lIl.remove(new llIll1lIlIIlIlII.IllI1l1l1(var1, AvatarLayer.WEAPON));
      }
   }

   @Generated
   public ListSetting lll11l111111IllI1lllI1Illl() {
      return this.I1llII111llllllI1l1;
   }

   private void I1Il1I1l1lIllIII1I111lI() {
      UUID var1 = GC.player.getUuid();
      this.I11l1llII1Il = this.II1Il11l111II11IIl(var1, AvatarLayer.BODY, this.IIlI1l1l1Il1, this.I11l1llII1Il);
      this.lIIIIIIll1l = this.II1Il11l111II11IIl(var1, AvatarLayer.WEAPON, this.IIIIlIIl11I1lll11, this.lIIIIIIll1l);
   }

   public List<Setting> getSettings() {
      if (__avt == 23070) {
         return Arrays.stream(this.getClass().getDeclaredFields()).map(var1 -> {
            try {
               var1.setAccessible(true);
               return var1.get(this);
            } catch (Exception var3) {
               return null;
            }
         }).filter(var0 -> var0 instanceof Setting).map(var0 -> (Setting)var0).collect(Collectors.toList());
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onClientTick(ClientTickEvent var1) {
      if (GC.player == null) {
         this.I11l1llII1Il = null;
         this.lIIIIIIll1l = null;
         this.l1l1Il1I11IlI1I1l1IIl1l1111lIl.clear();
         if (!this.ll1l1l1I1l1II111l1IIllIl1lI1I.isEmpty()) {
            this.IllI1l1l1(null);
         }
      } else {
         this.l1II1IIIl1I11();
         this.I1Il1I1l1lIllIII1I111lI();
         AvatarManager.tick();
      }
   }

   public boolean lI1IlIl1I11II111l11l(Path var1) {
      return var1 != null && !llll1Il1lII1.IIIl1lIl1I1111llIlI1IIlIlI(var1).isBlank();
   }

   @Allow2Generation(level = GenerationLevel.FAST)
   public void IIIlll111l111(Path var1) {
      if (!II1Il11l111II11IIl(this.IIIIlIIl11I1lll11, var1)) {
         this.IIIIlIIl11I1lll11 = var1;
         this.lIIIIIIll1l = null;
         if (GC.player != null) {
            llll1Il1lII1.NbtItemFilter(GC.player.getUuid());
            this.l1l1Il1I11IlI1I1l1IIl1l1111lIl.remove(new llIll1lIlIIlIlII.IllI1l1l1(GC.player.getUuid(), AvatarLayer.WEAPON));
            if (var1 == null) {
               llll1Il1lII1.Illll1l1l1Il(GC.player.getUuid());
            }
         }
      }
   }

   public String l11lIl1l1l() {
      return this.lI1IlIl1I11II111l11l(this.IIIIlIIl11I1lll11) ? llll1Il1lII1.IIIl1lIl1I1111llIlI1IIlIlI(this.IIIIlIIl11I1lll11) : "";
   }

   public boolean II1IIlIlIllIl1lI1() {
      return this.I1llII111llllllI1l1.Il11llII1l1("cosmetics.figura.render.self").isEnabled();
   }

   public static final class II1Il11l111II11IIl {
      private final Object l11IIIl1ll1II1I1I;
      private final long I11lI1II1;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "model=" + this.l11IIIl1ll1II1I1I + ", " + "at=" + this.I11lI1II1 + "]";
      }

      public Object lIl1III1llI1l1l1IlIlll() {
         return this.l11IIIl1ll1II1I1I;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.l11IIIl1ll1II1I1I, this.I11lI1II1);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private II1Il11l111II11IIl(Object var1, long var2) {
         this.l11IIIl1ll1II1I1I = var1;
         this.I11lI1II1 = var2;
      }

      public long at() {
         return this.I11lI1II1;
      }
   }

   public static final class IllI1l1l1 {
      private final UUID IIllI1lIlI11II1IllI;
      private final AvatarLayer ll1llIllIl1llll1IlIIl1ll;
      private static final int __avt = 23070;

      public AvatarLayer toString() {
         return null;
      }

      public final String toString_R1() {
         return "IllI1l1l1[" + "player=" + this.IIllI1lIlI11II1IllI + ", " + "layer=" + this.ll1llIllIl1llll1IlIIl1ll + "]";
      }

      public AvatarLayer I11l1llIllll1lI1lll1II1I() {
         return this.ll1llIllIl1llll1IlIIl1ll;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.IIllI1lIlI11II1IllI, this.ll1llIllIl1llll1IlIIl1ll);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private IllI1l1l1(UUID var1, AvatarLayer var2) {
         this.IIllI1lIlI11II1IllI = var1;
         this.ll1llIllIl1llll1IlIIl1ll = var2;
      }

      public UUID Il1llllll1() {
         return this.IIllI1lIlI11II1IllI;
      }
   }

   public static final class l1I1IlllIlI {
      private final String I11Il11I11llI1111l1I1ll1l;
      private final String IlI1ll1lIIl1;
      private static final int __avt = 23070;

      public String body() {
         return this.I11Il11I11llI1111l1I1ll1l;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I11Il11I11llI1111l1I1ll1l, this.IlI1ll1lIIl1);
      }

      public String IIIlIIIl1lII1IIIIII1ll1IIIl() {
         return this.IlI1ll1lIIl1;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "body=" + this.I11Il11I11llI1111l1I1ll1l + ", " + "weapon=" + this.IlI1ll1lIIl1 + "]";
      }

      private l1I1IlllIlI(String var1, String var2) {
         this.I11Il11I11llI1111l1I1ll1l = var1;
         this.IlI1ll1lIIl1 = var2;
      }
   }
}
