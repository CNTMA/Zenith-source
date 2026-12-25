package org.zenith;

import dev.kosmx.playerAnim.api.IPlayer;
import dev.kosmx.playerAnim.api.layered.AnimationContainer;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;

public final class I1lIl1II11ll111l1lI1Il {
   private static final int lI1lllIIl1l1I111IllIlII1l1lI = 1000;
   private static final long ll1llI11I1lI11lIl1Il = 30000000000L;
   private final EmoteManager ll11II1111ll11I1llI = new EmoteManager();
   private final AtomicLong IIIIlI1Il1llIl1I1ll1llI1l = new AtomicLong();
   private final Map<UUID, I1lIl1II11ll111l1lI1Il.l1I1IlllIlI> IIII1I1I1IllllIIlIlIII11 = new ConcurrentHashMap<>();
   private final Map<UUID, I1lIl1II11ll111l1lI1Il.II1Il11l111II11IIl> l1lllllII11I1I1III1II = new ConcurrentHashMap<>();
   private ClientWorld lIl1ll11llIIIIIlIIlII1Ill1l1;
   private final ListSetting IlI1I11I1111I1I1Illl1lIIl1Il = new ListSetting("cosmetics.emotes.render");
   private static final int __avt = 23070;

   private void II1Il11l111II11IIl(UUID var1, I1I1lI1Illl1I1Il var2, int var3, I1lIl1II11ll111l1lI1Il.IllI1l1l1 var4) {
      MinecraftClient var5 = MinecraftClient.getInstance();
      if (var5.world != this.lIl1ll11llIIIIIlIIlII1Ill1l1) {
         this.Ill111II1lI11IlII1llI111I1();
         this.lIl1ll11llIIIIIlIIlII1Ill1l1 = var5.world;
      }

      if (this.II1Il11l111II11IIl(var5, var1, var4)) {
         this.lIIIlI1III1(var1);
      } else {
         I1lIl1II11ll111l1lI1Il.l1I1IlllIlI var6 = new I1lIl1II11ll111l1lI1Il.l1I1IlllIlI(
            var2, Math.max(0, var3), System.nanoTime(), this.IIIIlI1Il1llIl1I1ll1llI1l.incrementAndGet(), var4
         );
         this.IIII1I1I1IllllIIlIlIII11.put(var1, var6);
         this.II1Il11l111II11IIl(var5, var1, var6);
      }
   }

   private void lIIIlI1III1(UUID var1) {
      this.IIII1I1I1IllllIIlIlIII11.remove(var1);
      I1lIl1II11ll111l1lI1Il.II1Il11l111II11IIl var2 = this.l1lllllII11I1I1III1II.remove(var1);
      if (var2 != null) {
         II1Il11l111II11IIl(var2);
      }
   }

   public boolean II1Il11l111II11IIl(UUID var1, String var2, int var3, I1lIl1II11ll111l1lI1Il.IllI1l1l1 var4) {
      if (var1 != null && var4 != null) {
         I1I1lI1Illl1I1Il var5 = this.ll11II1111ll11I1llI.lIllI1llllIII1(var2).orElse(null);
         if (var5 == null) {
            return false;
         }

         Animation(() -> this.II1Il11l111II11IIl(var1, var5, var3, var4));
         return true;
      } else {
         return false;
      }
   }

   public List<Setting> getSettings() {
      if (__avt == 23070) {
         return Arrays.stream(this.getClass().getDeclaredFields()).map(var1 -> {
            try {
               var1.setAccessible(true);
               return var1.get(this);
            } catch (ReflectiveOperationException var3) {
               return null;
            }
         }).filter(Setting.class::isInstance).map(Setting.class::cast).collect(Collectors.toList());
      } else {
         throw new IllegalStateException();
      }
   }

   public void close() {
      this.lIllI1I1I1();
   }

   public boolean I1I1lI111lII1(UUID var1) {
      I1lIl1II11ll111l1lI1Il.II1Il11l111II11IIl var2 = this.l1lllllII11I1I1III1II.get(var1);
      return var2 != null && var2.IIl111I1I11Il().isActive();
   }

   public boolean I1lllIIlIlll(String var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      return var2.player != null && this.II1Il11l111II11IIl(var2.player.getUuid(), var1, 0, I1lIl1II11ll111l1lI1Il.IllI1l1l1.I1l1l1I1l11Il11IlI1);
   }

   private boolean II1Il11l111II11IIl(MinecraftClient var1, UUID var2, I1lIl1II11ll111l1lI1Il.IllI1l1l1 var3) {
      if (var3 == I1lIl1II11ll111l1lI1Il.IllI1l1l1.I1IIl1IIlllI1Il11lI1I1I) {
         return !this.IlI1I11I1111I1I1Illl1lIIl1Il.Il11llII1l1("cosmetics.emotes.render.friends").isEnabled();
      }

      boolean var4 = var1.player != null && var1.player.getUuid().equals(var2);
      return var4 && !this.IlI1I11I1111I1I1Illl1lIIl1Il.Il11llII1l1("cosmetics.emotes.render.self").isEnabled();
   }

   public I1lIl1II11ll111l1lI1Il() {
      new ListSetting.II1Il11l111II11IIl(this.IlI1I11I1111I1I1Illl1lIIl1Il, "cosmetics.emotes.render.self", true);
      new ListSetting.II1Il11l111II11IIl(this.IlI1I11I1111I1I1Illl1lIIl1Il, "cosmetics.emotes.render.friends", true);
      ClientTickEvents.END_CLIENT_TICK.register(this::IllI1l1l1);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void Ill111II1lI11IlII1llI111I1() {
      for (I1lIl1II11ll111l1lI1Il.II1Il11l111II11IIl var2 : this.l1lllllII11I1I1III1II.values()) {
         II1Il11l111II11IIl(var2);
      }

      this.l1lllllII11I1I1III1II.clear();
      this.IIII1I1I1IllllIIlIlIII11.clear();
   }

   public void I1l11IIlIIIll1l1lI1II(UUID var1) {
      if (var1 != null) {
         Animation(() -> this.lIIIlI1III1(var1));
      }
   }

   private static void II1Il11l111II11IIl(I1lIl1II11ll111l1lI1Il.II1Il11l111II11IIl var0) {
      var0.IIl111I1I11Il().stop();
      var0.I1IIl11I11l().setAnim(null);
      ((IPlayer)var0.lI11ll11ll1l11II1l111()).playerAnimator$getAnimationStack().removeLayer(var0.I1IIl11I11l());
   }

   public EmoteManager lIlII1II11II() {
      if (__avt == 23070) {
         return this.ll11II1111ll11I1llI;
      } else {
         throw new IllegalStateException();
      }
   }

   private void IllI1l1l1(MinecraftClient var1) {
      if (var1.world != this.lIl1ll11llIIIIIlIIlII1Ill1l1) {
         this.Ill111II1lI11IlII1llI111I1();
         this.lIl1ll11llIIIIIlIIlII1Ill1l1 = var1.world;
      }

      if (var1.world != null) {
         long var2 = System.nanoTime();

         for (Entry var5 : new ArrayList<>(this.IIII1I1I1IllllIIlIlIII11.entrySet())) {
            UUID var6 = (UUID)var5.getKey();
            I1lIl1II11ll111l1lI1Il.l1I1IlllIlI var7 = (I1lIl1II11ll111l1lI1Il.l1I1IlllIlI)var5.getValue();
            if (this.II1Il11l111II11IIl(var1, var6, var7.Il1l1I1111II1IlllIIl1lIlIll11())) {
               this.lIIIlI1III1(var6);
            } else {
               AbstractClientPlayerEntity var8 = II1Il11l111II11IIl(var1.world, var6);
               if (var8 == null) {
                  if (var2 - var7.I1IIII11I1IlI1lIlI1() > 30000000000L) {
                     this.lIIIlI1III1(var6);
                  }
               } else {
                  this.II1Il11l111II11IIl(var8, var7, var2);
                  I1lIl1II11ll111l1lI1Il.II1Il11l111II11IIl var9 = this.l1lllllII11I1I1III1II.get(var6);
                  if (var9 != null && var9.ll1llIllIl11() == var7.ll1llIllIl11() && !var9.IIl111I1I11Il().isActive()) {
                     this.lIIIlI1III1(var6);
                  }
               }
            }
         }
      }
   }

   private static void Animation(Runnable var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (!var1.isOnThread()) {
         var1.execute(var0);
      } else {
         var0.run();
      }
   }

   public String lIll1Il1lll111l11l1I1llllI(UUID var1) {
      I1lIl1II11ll111l1lI1Il.l1I1IlllIlI var2 = this.IIII1I1I1IllllIIlIlIII11.get(var1);
      return var2 == null ? "" : var2.llII1I11ll1I1lI1IIIll1l1I1lI1().RotationManager();
   }

   public void lIllI1I1I1() {
      Animation(this::Ill111II1lI11IlII1llI111I1);
   }

   private static int II1Il11l111II11IIl() {
      return 0;
   }

   private void II1Il11l111II11IIl(AbstractClientPlayerEntity var1, I1lIl1II11ll111l1lI1Il.l1I1IlllIlI var2, long var3) {
      UUID var5 = var1.getUuid();
      I1lIl1II11ll111l1lI1Il.II1Il11l111II11IIl var6 = this.l1lllllII11I1I1III1II.get(var5);
      if (var6 == null || var6.lI11ll11ll1l11II1l111() != var1 || var6.ll1llIllIl11() != var2.ll1llIllIl11()) {
         if (var6 != null) {
            II1Il11l111II11IIl(var6);
         }

         AnimationContainer var7 = new AnimationContainer(null);
         ((IPlayer)var1).playerAnimator$getAnimationStack().addAnimLayer(1000, var7);
         long var8 = Math.max(0L, (var3 - var2.I1IIII11I1IlI1lIlI1()) / 50000000L);
         int var10 = (int)Math.min(2147483647L, var2.I1ll1llllI1ll() + var8);
         lIIl1llIlI1I11Il1I1Illll var11 = new lIIl1llIlI1I11Il1I1Illll(var2.llII1I11ll1I1lI1IIIll1l1I1lI1(), var10);
         var7.setAnim(var11);
         this.l1lllllII11I1I1III1II.put(var5, new I1lIl1II11ll111l1lI1Il.II1Il11l111II11IIl(var1, var7, var11, var2.ll1llIllIl11()));
      }
   }

   private void II1Il11l111II11IIl(MinecraftClient var1, UUID var2, I1lIl1II11ll111l1lI1Il.l1I1IlllIlI var3) {
      if (var1.world != null) {
         AbstractClientPlayerEntity var4 = II1Il11l111II11IIl(var1.world, var2);
         if (var4 != null) {
            this.II1Il11l111II11IIl(var4, var3, System.nanoTime());
         }
      }
   }

   private static AbstractClientPlayerEntity II1Il11l111II11IIl(ClientWorld var0, UUID var1) {
      return var0.getPlayerByUuid(var1) instanceof AbstractClientPlayerEntity var3 ? var3 : null;
   }

   public static final class II1Il11l111II11IIl {
      private final AbstractClientPlayerEntity I11II1ll1II1IllI;
      private final AnimationContainer<lIIl1llIlI1I11Il1I1Illll> lI1IIllllIIl1lllll1IIl1lI1;
      private final lIIl1llIlI1I11Il1I1Illll llll11ll1I1lll;
      private final long I1l1I1I1l1;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I11II1ll1II1IllI, this.lI1IIllllIIl1lllll1IIl1lI1, this.llll11ll1I1lll, this.I1l1I1I1l1);
      }

      public lIIl1llIlI1I11Il1I1Illll IIl111I1I11Il() {
         return this.llll11ll1I1lll;
      }

      public AnimationContainer<lIIl1llIlI1I11Il1I1Illll> I1IIl11I11l() {
         return this.lI1IIllllIIl1lllll1IIl1lI1;
      }

      public long ll1llIllIl11() {
         return this.I1l1I1I1l1;
      }

      public AbstractClientPlayerEntity lI11ll11ll1l11II1l111() {
         return this.I11II1ll1II1IllI;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "entity=" + this.I11II1ll1II1IllI + ", " + "container=" + this.lI1IIllllIIl1lllll1IIl1lI1 + ", " + "player=" + this.llll11ll1I1lll + ", " + "generation=" + this.I1l1I1I1l1 + "]";
      }

      private II1Il11l111II11IIl(AbstractClientPlayerEntity var1, AnimationContainer<lIIl1llIlI1I11Il1I1Illll> var2, lIIl1llIlI1I11Il1I1Illll var3, long var4) {
         this.I11II1ll1II1IllI = var1;
         this.lI1IIllllIIl1lllll1IIl1lI1 = var2;
         this.llll11ll1I1lll = var3;
         this.I1l1I1I1l1 = var4;
      }
   }

   public enum IllI1l1l1 {
      I1l1l1I1l11Il11IlI1,
      I1IIl1IIlllI1Il11lI1I1I;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1I1IlllIlI {
      private final I1I1lI1Illl1I1Il I1lIllII1lI;
      private final int l1I1I1l1lI11l111I1lI111llll1l;
      private final long Il1I11lll1I1IlI1lIl1;
      private final long lI1IlllllIIl1l1II;
      private final I1lIl1II11ll111l1lI1Il.IllI1l1l1 II11l11Ill1;
      private static final int __avt = 23070;

      public long I1IIII11I1IlI1lIlI1() {
         return this.Il1I11lll1I1IlI1lIl1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public long ll1llIllIl11() {
         return this.lI1IlllllIIl1l1II;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I1lIllII1lI, this.l1I1I1l1lI11l111I1lI111llll1l, this.Il1I11lll1I1IlI1lIl1, this.lI1IlllllIIl1l1II, this.II11l11Ill1);
      }

      public I1I1lI1Illl1I1Il llII1I11ll1I1lI1IIIll1l1I1lI1() {
         return this.I1lIllII1lI;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "definition=" + this.I1lIllII1lI + ", " + "startTick=" + this.l1I1I1l1lI11l111I1lI111llll1l + ", " + "requestedAtNanos=" + this.Il1I11lll1I1IlI1lIl1 + ", " + "generation=" + this.lI1IlllllIIl1l1II + ", " + "source=" + this.II11l11Ill1 + "]";
      }

      private l1I1IlllIlI(I1I1lI1Illl1I1Il var1, int var2, long var3, long var5, I1lIl1II11ll111l1lI1Il.IllI1l1l1 var7) {
         this.I1lIllII1lI = var1;
         this.l1I1I1l1lI11l111I1lI111llll1l = var2;
         this.Il1I11lll1I1IlI1lIl1 = var3;
         this.lI1IlllllIIl1l1II = var5;
         this.II11l11Ill1 = var7;
      }

      public I1lIl1II11ll111l1lI1Il.IllI1l1l1 Il1l1I1111II1IlllIIl1lIlIll11() {
         return this.II11l11Ill1;
      }

      public int I1ll1llllI1ll() {
         return this.l1I1I1l1lI11l111I1lI111llll1l;
      }
   }
}
