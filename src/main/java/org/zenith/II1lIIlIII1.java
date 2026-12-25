package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.CooldownUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
import net.minecraft.potion.Potions;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class II1lIIlIII1 extends l1IIl1III {
   private final Map<String, II1lIIlIII1.II1Il11l111II11IIl> llll111Il1I11I = new LinkedHashMap<>();
   private final Map<String, II1lIIlIII1.IllI1l1l1> lIIIII1lI11Ill1Ill = new LinkedHashMap<>();
   private final Map<String, II1lIIlIII1.IllI1l1l1> II1I11lII11 = new LinkedHashMap<>();
   private static final int __avt = 23070;

   private void Ill111IlI11l(Runnable var1) {
      if (__avt == 23070) {
         if (GC.isOnThread()) {
            var1.run();
         } else {
            GC.execute(var1);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public void II1Il11l111II11IIl(String var1, String var2, ItemStack var3, long var4) {
      if (GC != null) {
         if (!GC.isOnThread()) {
            GC.execute(() -> this.II1Il11l111II11IIl(var1, var2, var3, var4));
         } else if (!this.llll111Il1I11I.containsKey(var1)) {
            long var6 = System.nanoTime();
            this.lIIIII1lI11Ill1Ill.put(var1, II1lIIlIII1.IllI1l1l1.l1I1IlllIlI(var1, var2, var3, var6, Math.max(1L, var4) * 1000000L));
         }
      }
   }

   public void II1Il11l111II11IIl(ItemStack var1, long var2) {
      String var4 = "custom:" + var1.getItem().getTranslationKey();
      this.II1Il11l111II11IIl(var4, var1.getItem().getName().getString(), var1, var2);
   }

   private void IlII1lIIlII1lIl() {
      long var1 = this.lI1I111II1I1I1ll1l11I1lI();

      for (II1lIIlIII1.IllI1l1l1 var4 : this.II1I11lII11.values()) {
         if (!var4.IIIlI11l111Il1ll1I1l1I1lllll(var1)) {
            this.llll111Il1I11I.computeIfAbsent(var4.IIlI1llI1llIII, var2 -> this.II1Il11l111II11IIl(var4));
         }
      }

      for (II1lIIlIII1.IllI1l1l1 var8 : this.lIIIII1lI11Ill1Ill.values()) {
         long var5 = this.II1Il11l111II11IIl(var8.l1I1IIllIll1);
         if (!var8.IIIlI11l111Il1ll1I1l1I1lllll(var5)) {
            this.llll111Il1I11I.computeIfAbsent(var8.IIlI1llI1llIII, var2 -> this.II1Il11l111II11IIl(var8));
         }
      }
   }

   private long lI1I111II1I1I1ll1l11I1lI() {
      return GC != null && GC.world != null ? GC.world.getTime() : 0L;
   }

   private void II1Il11l111II11IIl(CooldownUpdateS2CPacket var1) {
      if (GC.world != null) {
         Identifier var2 = var1.cooldownGroup();
         int var3 = var1.cooldown();
         String var4 = "vanilla:" + var2;
         if (var3 <= 0) {
            this.II1I11lII11.remove(var4);
            this.llll111Il1I11I.remove(var4);
         } else {
            String var5;
            ItemStack var6;
            if (Registries.ITEM.containsId(var2)) {
               Item var7 = (Item)Registries.ITEM.get(var2);
               var5 = var7.getName().getString();
               var6 = var7.getDefaultStack();
            } else {
               ItemStack var9 = this.lIIl11l111lIIl1ll(var2);
               if (var9 != null) {
                  var5 = var9.getName().getString();
                  var6 = var9.copyWithCount(1);
               } else {
                  var5 = var2.getPath();
                  var6 = ItemStack.EMPTY;
               }
            }

            long var10 = GC.world.getTime();
            this.II1I11lII11.put(var4, II1lIIlIII1.IllI1l1l1.II1Il11l111II11IIl(var4, var5, var6, var10, var3));
         }
      }
   }

   private II1lIIlIII1.II1Il11l111II11IIl II1Il11l111II11IIl(II1lIIlIII1.IllI1l1l1 var1) {
      long var2 = this.II1Il11l111II11IIl(var1.l1I1IIllIll1);
      return new II1lIIlIII1.II1Il11l111II11IIl(
         var1.II111IIllllllIl11IIll1IlIll,
         var1.l1111I1II1I1lllIl1l,
         var1.CancellableEvent(var2),
         () -> var1.CancellableEvent(this.II1Il11l111II11IIl(var1.l1I1IIllIll1)),
         () -> var1.IIIlI11l111Il1ll1I1l1I1lllll(this.II1Il11l111II11IIl(var1.l1I1IIllIll1)),
         () -> var1.l1lll1lllI1I11(this.II1Il11l111II11IIl(var1.l1I1IIllIll1))
      );
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (__avt == 23070) {
         if (GC != null && GC.world != null) {
            if (var1.lII11l1II11lllI111I1l1I1l1() instanceof CooldownUpdateS2CPacket var2) {
               this.Ill111IlI11l(() -> this.II1Il11l111II11IIl(var2));
            } else if (var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerRespawnS2CPacket) {
               this.Ill111IlI11l(() -> {
                  this.II1I11lII11.clear();
                  this.lIIIII1lI11Ill1Ill.clear();
                  this.llll111Il1I11I.clear();
               });
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private long II1Il11l111II11IIl(II1lIIlIII1.l1I1IlllIlI var1) {
      return var1 == II1lIIlIII1.l1I1IlllIlI.llIlI111IIl1IlII1IIII1lI1lIl1 ? this.lI1I111II1I1I1ll1l11I1lI() : 0L;
   }

   @Override
   public void l1IIl11lI(CustomDrawContext var1) {
      if (GC != null) {
         this.IlII1lIIlII1lIl();
         this.II1Il11l111II11IIl(var1, this.llll111Il1I11I.values());
         this.llll111Il1I11I.values().removeIf(II1lIIlIII1.II1Il11l111II11IIl::I11llI1Ill);
         this.IlIIII1lIl();
      }
   }

   @EventTarget
   public void onPacket2(PacketEvent var1) {
      if (GC != null && GC.player != null) {
         ItemStack var2 = GC.player.getActiveItem();
         if (var2 != null && !var2.isEmpty()) {
            if (GC.player.getItemUseTime() >= var2.getMaxUseTime(GC.player)) {
               PotionContentsComponent var3 = (PotionContentsComponent)var2.get(DataComponentTypes.POTION_CONTENTS);
               if (var3 != null && (var3.getColor() == 33461 || var3.getColor() == -515037)) {
                  ItemStack var4 = Items.POTION.getDefaultStack();
                  var4.set(
                     DataComponentTypes.POTION_CONTENTS,
                     new PotionContentsComponent(Optional.of(Potions.SWIFTNESS), Optional.of(var3.getColor()), List.of(), Optional.empty())
                  );
                  this.II1Il11l111II11IIl(var4, "Исцел", 10000L);
               }
            }
         }
      }
   }

   private void IlIIII1lIl() {
      long var1 = this.lI1I111II1I1I1ll1l11I1lI();
      this.II1I11lII11.entrySet().removeIf(var2 -> var2.getValue().IIIlI11l111Il1ll1I1l1I1lllll(var1));
      this.lIIIII1lI11Ill1Ill
         .entrySet()
         .removeIf(var1x -> var1x.getValue().IIIlI11l111Il1ll1I1l1I1lllll(this.II1Il11l111II11IIl(var1x.getValue().l1I1IIllIll1)));
   }

   public void II1Il11l111II11IIl(ItemStack var1, String var2, long var3) {
      this.II1Il11l111II11IIl("custom:" + var2, var2, var1, var3);
   }

   private ItemStack lIIl11l111lIIl1ll(Identifier var1) {
      if (GC.player == null) {
         return null;
      }

      PlayerInventory var2 = GC.player.getInventory();

      for (int var3 = 0; var3 < var2.size(); var3++) {
         ItemStack var4 = var2.getStack(var3);
         if (!var4.isEmpty() && var4.contains(DataComponentTypes.USE_COOLDOWN) && var1.equals(GC.player.getItemCooldownManager().getGroup(var4))) {
            return var4;
         }
      }

      return null;
   }

   public II1lIIlIII1(String var1, float var2, float var3, float var4, float var5, float var6, float var7, ll1lIl1II1IIl1l.II1Il11l111II11IIl var8) {
      super(var1, var2, var3, var4, var5, var6, var7, var8, "n", "Cooldown");
      EventManager.register(this);
   }

   public void l1I1IlllIlI(String var1, String var2, ItemStack var3, long var4) {
      if (GC != null) {
         if (!GC.isOnThread()) {
            GC.execute(() -> this.l1I1IlllIlI(var1, var2, var3, var4));
         } else if (GC.world != null && !this.llll111Il1I11I.containsKey(var1)) {
            long var6 = GC.world.getTime();
            this.lIIIII1lI11Ill1Ill.put(var1, II1lIIlIII1.IllI1l1l1.II1Il11l111II11IIl(var1, var2, var3, var6, Math.max(1L, var4)));
         }
      }
   }

   public static final class II1Il11l111II11IIl implements l1IIl1III.II1Il11l111II11IIl {
      private final Animation lIII1l111lII1I1ll = new Animation(150L, 0.01F, Ill111IlI11l.ClientTickEvent);
      private final Animation IIIII1llIIl;
      private final ItemStack IllI11IlIllIIII1lI11;
      private final String I1I1IlIl1Il1lI1III1I;
      private final Supplier<Float> II1I11IIl1;
      private final BooleanSupplier I1Ill11IIIIIIIIllll111;
      private final Supplier<Integer> l1lIlIl1llIl11l11I;
      private int l11llII1l1lllI1111ll;
      private String llllII1111I11III1llllIIlllII1;
      private static final int __avt = 23070;

      private float Illllll1lIllIIIII11I1l() {
         float var1 = MathHelper.clamp(this.II1I11IIl1.get(), 0.0F, 1.0F);
         this.IIIII1llIIl.II1Il11l111II11IIl(var1);
         return MathHelper.clamp(this.IIIII1llIIl.I1IlII1l1l1lll(), 0.0F, 1.0F);
      }

      public String l11lI1111I1IIIll11llIII1(int var1) {
         return null;
      }

      @Override
      public void IllI1l1l1(CustomDrawContext var1, float var2, float var3, float var4) {
         float var5 = this.Illllll1lIllIIIII11I1l();
         this.lIII1l111lII1I1ll.II1Il11l111II11IIl(var5 > 0.0F ? 1.0F : 0.0F);
         var1.pushMatrix();
         l1IIl1III.l1I1IlllIlI(var1, var2, var3, var4, this.lIII1l111lII1I1ll.I1IlII1l1l1lll());
         float var6 = II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, var2, var3);
         float var7 = 8.0F;
         float var8 = var7 / 16.0F;
         var1.pushMatrix();
         var1.getMatrices()
            .translate(II1l11Il1IIlIlIIl.lI1lIIlIIll1(var2) + (10.0F - var7) / 2.0F, II1l11Il1IIlIlIIl.Il11lIIlI111Il(var3) + (10.0F - var7) / 2.0F);
         var1.getMatrices().scale(var8, var8);
         var1.drawItem(this.IllI11IlIllIIII1lI11, 0, 0);
         var1.popMatrix();
         II1l11Il1IIlIlIIl.l1I1IlllIlI(var1, var6, var3, this.I1I1IlIl1Il1lI1III1I);
         II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, var2, var3, var4, this.II1l1lIlIll1l111IIlIIII1l1I(), var5);
         var1.popMatrix();
      }

      @Override
      public float width() {
         if (__avt == 23070) {
            return II1l11Il1IIlIlIIl.StoreManager(this.I1I1IlIl1Il1lI1III1I, this.II1l1lIlIll1l111IIlIIII1l1I());
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public float l11lI1111I1IIIll11llIII1() {
         if (__avt == 23070) {
            return this.lIII1l111lII1I1ll.I1IlII1l1l1lll();
         } else {
            throw new IllegalStateException();
         }
      }

      boolean I11llI1Ill() {
         return this.lIII1l111lII1I1ll.I1IlII1l1l1lll() == 0.0F && this.I1Ill11IIIIIIIIllll111.getAsBoolean();
      }

      II1Il11l111II11IIl(ItemStack var1, String var2, float var3, Supplier<Float> var4, BooleanSupplier var5, Supplier<Integer> var6) {
         this.IllI11IlIllIIII1lI11 = var1;
         this.I1I1IlIl1Il1lI1III1I = var2;
         this.II1I11IIl1 = var4;
         this.I1Ill11IIIIIIIIllll111 = var5;
         this.l1lIlIl1llIl11l11I = var6;
         this.IIIII1llIIl = new Animation(200L, var3, Ill111IlI11l.I1I11lIII111lIll1);
      }

      private String II1l1lIlIll1l111IIlIIII1l1I() {
         int var1 = this.l1lIlIl1llIl11l11I.get();
         if (this.llllII1111I11III1llllIIlllII1 == null || var1 != this.l11llII1l1lllI1111ll) {
            this.l11llII1l1lllI1111ll = var1;
            this.llllII1111I11III1llllIIlllII1 = I1IIIlll11l1llIl1ll(var1);
         }

         return this.llllII1111I11III1llllIIlllII1;
      }

      private static String I1IIIlll11l1llIl1ll(int var0) {
         int var1 = Math.max(0, var0);
         return String.format("%range:%02d", var1 / 60, var1 % 60);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static class IllI1l1l1 {
      final String IIlI1llI1llIII;
      final String l1111I1II1I1lllIl1l;
      final ItemStack II111IIllllllIl11IIll1IlIll;
      final II1lIIlIII1.l1I1IlllIlI l1I1IIllIll1;
      final long llIlIII11I111l1;
      final long I1IllIIII1llIIlI11;
      private static final int __avt = 23070;

      private long I1lIl1II11ll111l1lI1Il(long var1) {
         return this.l1I1IIllIll1 == II1lIIlIII1.l1I1IlllIlI.llIlI111IIl1IlII1IIII1lI1lIl1 ? var1 : System.nanoTime();
      }

      boolean IIIlI11l111Il1ll1I1l1I1lllll(long var1) {
         return this.I1lIl1II11ll111l1lI1Il(var1) >= this.llIlIII11I111l1 + this.I1IllIIII1llIIlI11;
      }

      private long lIIl1llIlI1I11Il1I1Illll(long var1) {
         return Math.max(0L, this.llIlIII11I111l1 + this.I1IllIIII1llIIlI11 - this.I1lIl1II11ll111l1lI1Il(var1));
      }

      static II1lIIlIII1.IllI1l1l1 l1I1IlllIlI(String var0, String var1, ItemStack var2, long var3, long var5) {
         if (__avt == 23070) {
            return new II1lIIlIII1.IllI1l1l1(var0, var1, var2, II1lIIlIII1.l1I1IlllIlI.II1111l1l1Illl1l11lIl, var3, var5);
         } else {
            throw new IllegalStateException();
         }
      }

      int l1lll1lllI1I11(long var1) {
         long var3 = this.lIIl1llIlI1I11Il1I1Illll(var1);
         return (int)(this.l1I1IIllIll1 == II1lIIlIII1.l1I1IlllIlI.llIlI111IIl1IlII1IIII1lI1lIl1 ? var3 / 20L : var3 / 1000000000L);
      }

      float CancellableEvent(long var1) {
         long var3 = this.lIIl1llIlI1I11Il1I1Illll(var1);
         return this.I1IllIIII1llIIlI11 <= 0L ? 0.0F : (float)var3 / (float)this.I1IllIIII1llIIlI11;
      }

      static II1lIIlIII1.IllI1l1l1 II1Il11l111II11IIl(String var0, String var1, ItemStack var2, long var3, long var5) {
         if (__avt == 23070) {
            return new II1lIIlIII1.IllI1l1l1(var0, var1, var2, II1lIIlIII1.l1I1IlllIlI.llIlI111IIl1IlII1IIII1lI1lIl1, var3, var5);
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private IllI1l1l1(String var1, String var2, ItemStack var3, II1lIIlIII1.l1I1IlllIlI var4, long var5, long var7) {
         this.IIlI1llI1llIII = var1;
         this.l1111I1II1I1lllIl1l = var2;
         this.II111IIllllllIl11IIll1IlIll = var3;
         this.l1I1IIllIll1 = var4;
         this.llIlIII11I111l1 = var5;
         this.I1IllIIII1llIIlI11 = var7;
      }
   }

   enum l1I1IlllIlI {
      llIlI111IIl1IlII1IIII1lI1lIl1,
      II1111l1l1Illl1l11lIl;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
