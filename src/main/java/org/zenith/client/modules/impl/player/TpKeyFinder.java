package org.zenith.client.modules.impl.player;

import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.block.BlockState;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.vehicle.ChestMinecartEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.WorldChunk;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.I1lllI1I1IIl1l1;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;
import org.zenith.Globals;
import org.zenith.PacketEvent;

@ModuleInfo(name = "TpKeyFinder", category = ModuleCategory.PLAYER, description = "module.tpkeyfinder.description")
public final class TpKeyFinder extends Module {
   public static final TpKeyFinder l1II111lll11I11I1IllIIl1I = new TpKeyFinder();
   private static final double l1I1lII1lIIlIlIlI11 = -266.0;
   private static final double I1I1IIlll1Illl1llII11lI111Il = 134.0;
   private static final double I11II11IlI1IlII = 80.0;
   private static final double l1lIl1111I = 36.0;
   private static final int II1I1lllII1l = 512;
   private static final int ll1IlIlll11 = 4096;
   private static final int I1l1IIl1ll1l1 = 60;
   private static final int IIlllI1I11l1I1lIl11ll11llIl = 2;
   private static final int I1ll1lIIl1lI = 40;
   private static final int Il11I11lI1 = 3;
   private static final int Il1l11llI1 = 40;
   private static final int I1lIll11I11l1l11ll = 3;
   private static final int I1lIIlIllI1IIIIl11l = 64;
   private static final int Il1lllllIIl = 256;
   private static final int lIlII1I1IlIl1l1lIIlIllIlI = 256;
   private static final int l11lll11Il1I1 = 10;
   private static final long lIll11l1Illllll1 = 1000L;
   private static final int[] l1lI111IllllIII1l1 = new int[]{1, 0, -1, 0};
   private static final int[] I1I1111ll1II1lI = new int[]{0, 1, 0, -1};
   private static final Pattern lI1ll11lIlI = Pattern.compile("лечен\\S{0,8}[^0-9]{0,40}(\\range+)\\s*сек");
   private final BooleanSetting autoHeal = new BooleanSetting("module.tpKeyFinder.autoHeal", "module.tpKeyFinder.autoHeal.desc", true);
   private final NumberSetting healHp = new NumberSetting(
      "module.tpKeyFinder.healHp", 10.0F, 0.0F, 20.0F, 1.0F, "module.tpKeyFinder.healHp.desc", "", this.autoHeal::isEnabled
   );
   private final NumberSetting healFood = new NumberSetting(
      "module.tpKeyFinder.healFood", 8.0F, 0.0F, 20.0F, 1.0F, "module.tpKeyFinder.healFood.desc", "", this.autoHeal::isEnabled
   );
   private final List<TpKeyFinder.II1Il11l111II11IIl> IIIlI1l1ll1l1I = new ArrayList<>();
   private final Set<BlockPos> lII11l1I1l1l1ll1Il11llIl1l1I = new HashSet<>();
   private final Set<UUID> lIlIIl1lll1Il1 = new HashSet<>();
   private final LinkedHashSet<BlockPos> II1l1IlI1IlIlIl1llll11IIII = new LinkedHashSet<>();
   private final LinkedHashSet<UUID> II1IlII1IIl11IIllIIll11l1II1I = new LinkedHashSet<>();
   private final LinkedHashMap<Object, Integer> llI1lIllIIll1I1 = new LinkedHashMap<>();
   private ClientWorld I11IIlIl1;
   private ClientPlayerEntity player;
   private int ticks;
   private TpKeyFinder.II1Il11l111II11IIl IlI1l1Il111lllIl1lI11lI;
   private Vec3d I111III1II1IIlllI1lIIlll;
   private boolean llIII1lI1lll;
   private boolean lIlIlll11IIIIllI1;
   private int I11I1l1lI1Il11I111lIIllIIIIl1;
   private int lIlII1IlIIl1lIllI1l;
   private GenericContainerScreenHandler IIlI11Illl1II1lllllllI;
   private int l1I11l1lI1IIIIlI1I1ll1;
   private ItemStack lII1I1IlIlI1I1lIll = ItemStack.EMPTY;
   private int Illl1lII11Il11l1lIl1lI = -1;
   private int llIIIIl11;
   private boolean IIlIl1ll111l11IlIIll1llIIlll;
   private int Il1IIIIlll111llIIl1l1IlIl1;
   private int I1I1lllIlI11IIl111I11IIIll;
   private int l1llI1I11IIIll1l1l11l1lllIl1I1 = -1;
   private int IlIIIllI1;
   private int I1IIlIIIIIlIll1IIII1;
   private boolean ll1llI1IIIIll111II1l1I;
   private Iterator<Entry<BlockPos, BlockEntity>> llIllllIlI1Ill11Il1I1I1Il1l1;
   private Iterator<Entity> II1111111l11II11l;
   private boolean II1Illll;
   private double lIIIlll1I11IlII1I1;
   private double lIIIIIl1I1l1lI1lllIlI1lI;
   private int IIII1lll1I1I1IIllII1l1Il1;
   private int Ill11lI1l1l1ll = 1;
   private int IlIlII1Il11II11IllI1I = 1;
   private int l11Il1lIlIll;
   private volatile long ll1IIl1IIllll1;
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (this.I11IIlIl1 != GC.world || this.player != GC.player) {
         this.resetAll();
         this.I11IIlIl1 = GC.world;
         this.player = GC.player;
      }

      if (GC.interactionManager != null && !GC.isPaused() && GC.player.isAlive()) {
         this.ticks++;
         if (!GC.player.getAbilities().flying) {
            this.llllI1IIl1lI111();
         } else {
            this.l11l11lI1lIlIl11II111I1IIlII();
            this.II11I1I1IIlIIIII1llll1();
            if (this.IIlI11Illl1II1lllllllI != null && !this.IlIlIl11ll1III1lI1lIllI111II()) {
               this.l1lll11l1l(false, false);
            }

            if (!this.I1l11l1I1I11I1I1IIll1Il1()) {
               this.llllI1IIl1lI111();
            } else if (this.I1l111Ill11I1() && GC.player.currentScreenHandler.getCursorStack().isEmpty()) {
               GC.player.setPitch(90.0F);
               GC.player.lastPitch = 90.0F;
               this.III1l1111lll1IIlllI1I();
               if (!I1lllI1I1IIl1l1.isActive()) {
                  if (this.llIII1lI1lll) {
                     this.l1IllIIllllI11l();
                  } else {
                     if (this.IlI1l1Il111lllIl1lI11lI == null) {
                        this.IlI1l1Il111lllIl1lI11lI = this.l111II1l1l1lll11II1lIl1lIlIl();
                     }

                     if (this.IlI1l1Il111lllIl1lI11lI != null) {
                        this.lll1llII1I11lll1I1lI11lI1();
                     } else if (this.ll1llI1IIIIll111II1l1I) {
                        this.l1lIIllIllIlIII1II11Ill1l();
                     }
                  }
               }
            }
         }
      }
   }

   private boolean I1l111Ill11I1() {
      if (this.I111III1II1IIlllI1lIIlll == null) {
         return true;
      }

      if (I1lllI1I1IIl1l1.isActive()) {
         if (I1lllI1I1IIl1l1.ItemFilter(this)) {
            return true;
         }

         this.ButtonSetting("маршрут перехватил другой модуль");
         return false;
      } else if (GC.player.squaredDistanceTo(this.I111III1II1IIlllI1lIIlll) > 1.0) {
         this.ButtonSetting("телепорт сорвался");
         return false;
      } else {
         this.I111III1II1IIlllI1lIIlll = null;
         return true;
      }
   }

   private void l1lll11l1l(boolean var1, boolean var2) {
      if (var2 && this.IlIlIl11ll1III1lI1lIllI111II() && this.IIlI11Illl1II1lllllllI.getCursorStack().isEmpty()) {
         this.IIlIl1ll111l11IlIIll1llIIlll = true;

         try {
            GC.player.closeHandledScreen();
         } finally {
            this.IIlIl1ll111l11IlIIll1llIIlll = false;
         }
      }

      if (this.IlI1l1Il111lllIl1lI11lI != null) {
         Object var3 = this.IlI1l1Il111lllIl1lI11lI.key();
         if (var1) {
            this.llI1lIllIIll1I1.remove(var3);
         } else {
            this.llI1lIllIIll1I1.put(var3, this.ticks + 60);
            if (this.llI1lIllIIll1I1.size() > 4096) {
               this.llI1lIllIIll1I1.remove(this.llI1lIllIIll1I1.keySet().iterator().next());
            }
         }

         if (this.IlI1l1Il111lllIl1lI11lI.IlllIlIIIIl1 != null) {
            if (var1) {
               II1Il11l111II11IIl(this.II1l1IlI1IlIlIl1llll11IIII, this.IlI1l1Il111lllIl1lI11lI.IlllIlIIIIl1);
            }

            this.lII11l1I1l1l1ll1Il11llIl1l1I.remove(this.IlI1l1Il111lllIl1lI11lI.IlllIlIIIIl1);
         } else {
            if (var1) {
               II1Il11l111II11IIl(this.II1IlII1IIl11IIllIIll11l1II1I, this.IlI1l1Il111lllIl1lI11lI.IlI1II11Il1I);
            }

            this.lIlIIl1lll1Il1.remove(this.IlI1l1Il111lllIl1lI11lI.IlI1II11Il1I);
         }
      }

      I1lllI1I1IIl1l1.Illll1l1l1Il(this);
      this.I111III1II1IIlllI1lIIlll = null;
      this.IlI1l1Il111lllIl1lI11lI = null;
      this.IIlI11Illl1II1lllllllI = null;
      this.llIII1lI1lll = this.lIlIlll11IIIIllI1 = false;
      this.I11I1l1lI1Il11I111lIIllIIIIl1 = this.l1I11l1lI1IIIIlI1I1ll1 = this.lIlII1IlIIl1lIllI1l = 0;
      this.Illl1lII11Il11l1lIl1lI = -1;
      this.lII1I1IlIlI1I1lIll = ItemStack.EMPTY;
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.resetAll();
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private void III1l1111lll1IIlllI1I() {
      int var1 = MathHelper.clamp(GC.options.getClampedViewDistance(), 2, 32);
      int var2 = MathHelper.floor(GC.player.getX()) >> 4;
      int var3 = MathHelper.floor(GC.player.getZ()) >> 4;
      if (var2 != this.Il1IIIIlll111llIIl1l1IlIl1 || var3 != this.I1I1lllIlI11IIl111I11IIIll || var1 != this.l1llI1I11IIIll1l1l11l1lllIl1I1) {
         this.Il1IIIIlll111llIIl1l1IlIl1 = var2;
         this.I1I1lllIlI11IIl111I11IIIll = var3;
         this.l1llI1I11IIIll1l1l11l1lllIl1I1 = var1;
         this.IlIIIllI1 = this.I1IIlIIIIIlIll1IIII1 = 0;
         this.ll1llI1IIIIll111II1l1I = false;
         this.llIllllIlI1Ill11Il1I1I1Il1l1 = null;
         this.II1111111l11II11l = null;
         double var4 = (var1 + 6) * 16;
         this.IIIlI1l1ll1l1I.removeIf(var2x -> {
            Vec3d var3x = var2x.Ill1l1lI11Ill();
            if (var3x != null && Math.abs(var3x.x - GC.player.getX()) <= var4 && Math.abs(var3x.z - GC.player.getZ()) <= var4) {
               return false;
            }

            var2x.ll1lI1l111lllllI1();
            return true;
         });
      }

      if (this.I1IIlIIIIIlIll1IIII1 <= 0 || --this.I1IIlIIIIIlIll1IIII1 <= 0) {
         int var13 = var1 * 2 + 1;
         int var5 = 0;
         int var6 = 0;

         while (var6 < 256 && var5 < 64 && this.IlIIIllI1 < var13 * var13) {
            int var7 = var2 - var1 + this.IlIIIllI1 % var13;
            int var8 = var3 - var1 + this.IlIIIllI1 / var13;
            WorldChunk var9 = GC.world.getChunkManager().getChunk(var7, var8, ChunkStatus.FULL, false);
            var5++;
            if (var9 == null) {
               this.llIllllIlI1Ill11Il1I1I1Il1l1 = null;
               this.IlIIIllI1++;
            } else {
               if (this.llIllllIlI1Ill11Il1I1I1Il1l1 == null) {
                  this.llIllllIlI1Ill11Il1I1I1Il1l1 = new ArrayList<>(var9.getBlockEntities().entrySet()).iterator();
               }

               while (this.llIllllIlI1Ill11Il1I1I1Il1l1.hasNext() && var6 < 256) {
                  Entry var10 = this.llIllllIlI1Ill11Il1I1I1Il1l1.next();
                  var6++;
                  BlockPos var11 = (BlockPos)var10.getKey();
                  if (var10.getValue() instanceof ChestBlockEntity
                     && IIIl1lIl1I1111llIlI1IIlIlI(var11.getY())
                     && this.IIIlI1l1ll1l1I.size() < 512
                     && !this.II1l1IlI1IlIlIl1llll11IIII.contains(var11)
                     && !this.lII11l1I1l1l1ll1Il11llIl1l1I.contains(var11)
                     && ll11l1I1l1II(var11)) {
                     BlockPos var12 = var11.toImmutable();
                     this.lII11l1I1l1l1ll1Il11llIl1l1I.add(var12);
                     this.IIIlI1l1ll1l1I.add(new TpKeyFinder.II1Il11l111II11IIl(var12, null));
                  }
               }

               if (this.llIllllIlI1Ill11Il1I1I1Il1l1.hasNext()) {
                  break;
               }

               this.llIllllIlI1Ill11Il1I1I1Il1l1 = null;
               this.IlIIIllI1++;
            }
         }

         this.IllIlllI11IIlIl1l111I();
         if (this.IlIIIllI1 >= var13 * var13) {
            this.ll1llI1IIIIll111II1l1I = true;
            this.IlIIIllI1 = 0;
            this.I1IIlIIIIIlIll1IIII1 = 10;
         }
      }
   }

   private boolean I1l11l1I1I11I1I1IIll1Il1() {
      if (GC.player.currentScreenHandler != GC.player.playerScreenHandler && !this.IlIlIl11ll1III1lI1lIllI111II()) {
         return false;
      } else {
         return GC.currentScreen != null && !(GC.currentScreen instanceof GameMenuScreen)
            ? this.IlIlIl11ll1III1lI1lIllI111II() && GC.currentScreen instanceof HandledScreen var1 && var1.getScreenHandler() == this.IIlI11Illl1II1lllllllI
            : true;
      }
   }

   private TpKeyFinder.II1Il11l111II11IIl l111II1l1l1lll11II1lIl1lIlIl() {
      TpKeyFinder.II1Il11l111II11IIl var1 = null;
      double var2 = Double.MAX_VALUE;

      for (int var4 = this.IIIlI1l1ll1l1I.size() - 1; var4 >= 0; var4--) {
         TpKeyFinder.II1Il11l111II11IIl var5 = this.IIIlI1l1ll1l1I.get(var4);
         if (this.llI1lIllIIll1I1.getOrDefault(var5.key(), 0) <= this.ticks) {
            Vec3d var6 = var5.Ill1l1lI11Ill();
            if (var6 != null && IIIl1lIl1I1111llIlI1IIlIlI(var6.y)) {
               double var7 = GC.player.squaredDistanceTo(var6);
               if (var7 < var2) {
                  var2 = var7;
                  var1 = var5;
               }
            } else {
               this.IIIlI1l1ll1l1I.remove(var4);
               var5.ll1lI1l111lllllI1();
            }
         }
      }

      if (var1 != null) {
         this.IIIlI1l1ll1l1I.remove(var1);
      }

      return var1;
   }

   private static String IIl1111llIIIl1lII1lIlI(ItemStack var0) {
      if (var0.isEmpty()) {
         return null;
      }

      if (var0.isOf(Items.ENCHANTED_GOLDEN_APPLE)) {
         return "зачарованное золотое яблоко";
      }

      if (var0.isOf(Items.GOLDEN_APPLE)) {
         return "золотое яблоко";
      }

      String var1 = Formatting.strip(var0.getName().getString());
      if (var1 != null && var1.toLowerCase(Locale.ROOT).contains("ключ-карта")) {
         return "ключ-карта";
      }

      ItemEnchantmentsComponent var2 = (ItemEnchantmentsComponent)var0.get(DataComponentTypes.STORED_ENCHANTMENTS);
      return var2 != null && var2.getEnchantments().stream().anyMatch(var0x -> var0x.matchesKey(Enchantments.MENDING)) ? "книга на починку" : null;
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();
         if (this.isEnabled()) {
            this.resetAll();
            if (GC.player != null && !GC.player.getAbilities().flying) {
               I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("TpKeyFinder: включи /fly — без полёта модуль ждёт");
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private TpKeyFinder() {
   }

   private void l1lIIllIllIlIII1II11Ill1l() {
      if (!this.II1Illll) {
         this.lIIIlll1I11IlII1I1 = GC.player.getX();
         this.lIIIIIl1I1l1lI1lllIlI1lI = GC.player.getZ();
         this.II1Illll = true;
      }

      if (Math.hypot(GC.player.getX() - this.lIIIlll1I11IlII1I1, GC.player.getZ() - this.lIIIIIl1I1l1lI1lllIlI1lI) > 0.5) {
         this.ItemFilter(this.lIIIlll1I11IlII1I1, this.lIIIIIl1I1l1lI1lllIlI1lI);
      } else {
         double var1 = this.lIIIlll1I11IlII1I1 + l1lI111IllllIII1l1[this.IIII1lll1I1I1IIllII1l1Il1] * 80.0;
         double var3 = this.lIIIIIl1I1l1lI1lllIlI1lI + I1I1111ll1II1lI[this.IIII1lll1I1I1IIllII1l1Il1] * 80.0;
         if (this.ItemFilter(var1, var3)) {
            this.lIIIlll1I11IlII1I1 = var1;
            this.lIIIIIl1I1l1lI1lllIlI1lI = var3;
            if (--this.IlIlII1Il11II11IllI1I <= 0) {
               this.IIII1lll1I1I1IIllII1l1Il1 = this.IIII1lll1I1I1IIllII1l1Il1 + 1 & 3;
               if (++this.l11Il1lIlIll == 2) {
                  this.l11Il1lIlIll = 0;
                  this.Ill11lI1l1l1ll++;
               }

               this.IlIlII1Il11II11IllI1I = this.Ill11lI1l1l1ll;
            }
         }
      }
   }

   private void resetAll() {
      I1lllI1I1IIl1l1.Illll1l1l1Il(this);
      this.l1lll11l1l(false, false);
      this.IIIlI1l1ll1l1I.clear();
      this.lII11l1I1l1l1ll1Il11llIl1l1I.clear();
      this.lIlIIl1lll1Il1.clear();
      this.II1l1IlI1IlIlIl1llll11IIII.clear();
      this.II1IlII1IIl11IIllIIll11l1II1I.clear();
      this.llI1lIllIIll1I1.clear();
      this.ticks = 0;
      this.I11IIlIl1 = null;
      this.player = null;
      this.I111III1II1IIlllI1lIIlll = null;
      this.II1Illll = false;
      this.lIIIlll1I11IlII1I1 = this.lIIIIIl1I1l1lI1lllIlI1lI = 0.0;
      this.IIII1lll1I1I1IIllII1l1Il1 = this.l11Il1lIlIll = 0;
      this.Ill11lI1l1l1ll = this.IlIlII1Il11II11IllI1I = 1;
      this.l1llI1I11IIIll1l1l11l1lllIl1I1 = -1;
      this.ll1llI1IIIIll111II1l1I = false;
      this.llIllllIlI1Ill11Il1I1I1Il1l1 = null;
      this.II1111111l11II11l = null;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void llllI1IIl1lI111() {
      if (this.I111III1II1IIlllI1lIIlll != null) {
         I1lllI1I1IIl1l1.Illll1l1l1Il(this);
         this.I111III1II1IIlllI1lIIlll = null;
         this.llIII1lI1lll = this.lIlIlll11IIIIllI1 = false;
         this.I11I1l1lI1Il11I111lIIllIIIIl1 = this.lIlII1IlIIl1lIllI1l = 0;
      }
   }

   private void IIIIl11I1IllII1IIlI() {
      if (this.Illl1lII11Il11l1lIl1lI == -1) {
         if (this.l1I11l1lI1IIIIlI1I1ll1 > 0) {
            this.l1I11l1lI1IIIIlI1I1ll1--;
         } else {
            int var9 = this.IIlI11Illl1II1lllllllI.getInventory().size();
            boolean var2 = false;

            for (int var3 = 0; var3 < var9; var3++) {
               Slot var4 = this.IIlI11Illl1II1lllllllI.getSlot(var3);
               ItemStack var5 = var4.getStack();
               if (IIl1111llIIIl1lII1lIlI(var5) != null) {
                  var2 = true;
                  if (var4.canTakeItems(GC.player) && this.IllI1l1l1(var5, var9)) {
                     this.lII1I1IlIlI1I1lIll = var5.copy();
                     this.llIIIIl11 = var5.getCount();
                     this.Illl1lII11Il11l1lIl1lI = var3;
                     this.I11I1l1lI1Il11I111lIIllIIIIl1 = 0;
                     this.IIlIl1ll111l11IlIIll1llIIlll = true;

                     try {
                        GC.interactionManager.clickSlot(this.IIlI11Illl1II1lllllllI.syncId, var3, 0, SlotActionType.QUICK_MOVE, GC.player);
                     } finally {
                        this.IIlIl1ll111l11IlIIll1llIIlll = false;
                     }

                     return;
                  }
               }
            }

            if (var2) {
               I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("TpKeyFinder: нет места в инвентаре — сундук оставлен открытым");
            }

            this.l1lll11l1l(true, !var2);
         }
      } else {
         ItemStack var1 = this.IIlI11Illl1II1lllllllI.getSlot(this.Illl1lII11Il11l1lIl1lI).getStack();
         if (var1.isEmpty() || !ItemStack.areItemsAndComponentsEqual(var1, this.lII1I1IlIlI1I1lIll) || var1.getCount() < this.llIIIIl11) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Успешно подобрано: " + IIl1111llIIIl1lII1lIlI(this.lII1I1IlIlI1I1lIll));
            this.Illl1lII11Il11l1lIl1lI = -1;
            this.l1I11l1lI1IIIIlI1I1ll1 = 3;
         } else if (++this.I11I1l1lI1Il11I111lIIllIIIIl1 >= 40) {
            this.l1lll11l1l(true, false);
         }
      }
   }

   private void lll1llII1I11lll1I1lI11lI1() {
      Vec3d var1 = this.IlI1l1Il111lllIl1lI11lI.l11IlIII1Ill1l11lIl1I();
      if (var1 == null) {
         this.l1lll11l1l(false, false);
      } else if (I1lllI1I1IIl1l1.StoreManager(var1) && I1lllI1I1IIl1l1.II1Il11l111II11IIl(this, var1)) {
         this.I111III1II1IIlllI1lIIlll = var1;
         this.llIII1lI1lll = true;
         this.lIlIlll11IIIIllI1 = false;
         this.I11I1l1lI1Il11I111lIIllIIIIl1 = this.lIlII1IlIIl1lIllI1l = 0;
      } else if (Math.hypot(var1.x - GC.player.getX(), var1.z - GC.player.getZ()) > 80.0) {
         this.ItemFilter(var1.x, var1.z);
      } else {
         this.l1lll11l1l(false, false);
      }
   }

   private static int Il1IlIIllI1l1IIll(String var0) {
      String var1 = var0.replaceAll("§.", "").trim().toLowerCase(Locale.ROOT);
      if (var1.contains("лечен") && (var1.contains("ошибка") || var1.contains("следующ") || var1.contains("секунд"))) {
         Matcher var2 = lI1ll11lIlI.matcher(var1);
         if (!var2.find()) {
            return 60;
         }

         try {
            return Math.clamp(Long.parseLong(var2.group(1)), 1, 86400);
         } catch (NumberFormatException var4) {
            return 86400;
         }
      } else {
         return 0;
      }
   }

   private static boolean IIIl1lIl1I1111llIlI1IIlIlI(double var0) {
      return var0 >= -266.0 && var0 <= 134.0;
   }

   private boolean IllI1l1l1(ItemStack var1, int var2) {
      for (int var3 = var2; var3 < this.IIlI11Illl1II1lllllllI.slots.size(); var3++) {
         Slot var4 = this.IIlI11Illl1II1lllllllI.getSlot(var3);
         if (var4.inventory == GC.player.getInventory() && var4.canInsert(var1)) {
            ItemStack var5 = var4.getStack();
            if (var5.isEmpty()
               || ItemStack.areItemsAndComponentsEqual(var5, var1) && var5.getCount() < Math.min(var5.getMaxCount(), var4.getMaxItemCount(var5))) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean ItemFilter(double var1, double var3) {
      if (!I1lllI1I1IIl1l1.II1Il11l111II11IIl(this, var1, var3, true)) {
         return false;
      }

      this.I111III1II1IIlllI1lIIlll = new Vec3d(var1, -66.0, var3);
      return true;
   }

   private void IllIlllI11IIlIl1l111I() {
      if (this.II1111111l11II11l == null) {
         ArrayList var1 = new ArrayList();
         GC.world.getEntities().forEach(var1::add);
         this.II1111111l11II11l = var1.iterator();
      }

      for (int var4 = 0; var4 < 256 && this.II1111111l11II11l.hasNext(); var4++) {
         if (this.II1111111l11II11l.next() instanceof ChestMinecartEntity var2
            && var2.isAlive()
            && !var2.isRemoved()
            && GC.world.getEntityById(var2.getId()) == var2
            && IIIl1lIl1I1111llIlI1IIlIlI(var2.getY())
            && this.IIIlI1l1ll1l1I.size() < 512
            && !this.II1IlII1IIl11IIllIIll11l1II1I.contains(var2.getUuid())
            && this.lIlIIl1lll1Il1.add(var2.getUuid())) {
            this.IIIlI1l1ll1l1I.add(new TpKeyFinder.II1Il11l111II11IIl(null, var2));
         }
      }

      if (!this.II1111111l11II11l.hasNext()) {
         this.II1111111l11II11l = null;
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl()) {
         if (this.autoHeal.isEnabled() && var1.lII11l1II11lllI111I1l1I1l1() instanceof GameMessageS2CPacket var4) {
            int var6 = Il1IlIIllI1l1IIll(var4.content().getString());
            if (var6 > 0) {
               this.ll1IIl1IIllll1 = Math.max(this.ll1IIl1IIllll1, System.currentTimeMillis() + var6 * 1000L + 500L);
            }
         }
      } else if (GC.isOnThread() && !this.IIlIl1ll111l11IlIIll1llIIlll) {
         if (this.IIlI11Illl1II1lllllllI == null
            || !(var1.lII11l1II11lllI111I1l1I1l1() instanceof ClickSlotC2SPacket var2 && var2.syncId() != this.IIlI11Illl1II1lllllllI.syncId)
               && !(var1.lII11l1II11lllI111I1l1I1l1() instanceof CloseHandledScreenC2SPacket)) {
            if (this.llIII1lI1lll
               && (
                  var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerInteractBlockC2SPacket
                     || var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerInteractEntityC2SPacket
               )) {
               this.l1lll11l1l(true, false);
            }
         } else {
            this.l1lll11l1l(false, false);
         }
      }
   }

   private void ButtonSetting(String var1) {
      I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("TpKeyFinder: " + var1);
      this.setToggled(false);
   }

   private boolean IlIlIl11ll1III1lI1lIllI111II() {
      return this.IIlI11Illl1II1lllllllI != null && GC.player != null && GC.player.currentScreenHandler == this.IIlI11Illl1II1lllllllI;
   }

   private void II11I1I1IIlIIIII1llll1() {
      if (this.lIlIlll11IIIIllI1 && this.IIlI11Illl1II1lllllllI == null && this.IlI1l1Il111lllIl1lI11lI != null) {
         if (GC.player.currentScreenHandler instanceof GenericContainerScreenHandler var1
            && this.IlI1l1Il111lllIl1lI11lI.l11l11llll11l1IlI1l()
            && this.IlI1l1Il111lllIl1lI11lI.IllI1l1l1(var1)) {
            this.IIlI11Illl1II1lllllllI = var1;
            this.Illl1lII11Il11l1lIl1lI = -1;
            this.I11I1l1lI1Il11I111lIIllIIIIl1 = 0;
         }
      }
   }

   public void ButtonSetting(PlayerTickEvent var1) {
   }

   private void l11l11lI1lIlIl11II111I1IIlII() {
      if (this.autoHeal.isEnabled() && System.currentTimeMillis() >= this.ll1IIl1IIllll1 && GC.getNetworkHandler() != null) {
         float var1 = MathHelper.clamp(this.healHp.IlIIl1IIl1IlI1IIl1Il1(), 0.0F, 20.0F);
         float var2 = MathHelper.clamp(this.healFood.IlIIl1IIl1IlI1IIl1Il1(), 0.0F, 20.0F);
         if (var1 > 0.0F && GC.player.getHealth() < var1 || var2 > 0.0F && GC.player.getHungerManager().getFoodLevel() < var2) {
            GC.getNetworkHandler().sendChatCommand("heal");
            this.ll1IIl1IIllll1 = System.currentTimeMillis() + 1000L;
         }
      }
   }

   private void l1IllIIllllI11l() {
      if (this.IlI1l1Il111lllIl1lI11lI != null && this.IlI1l1Il111lllIl1lI11lI.Ill1l1lI11Ill() != null) {
         if (this.IlIlIl11ll1III1lI1lIllI111II()) {
            this.IIIIl11I1IllII1IIlI();
         } else if (!this.lIlIlll11IIIIllI1) {
            if (GC.player.isSneaking() || ++this.I11I1l1lI1Il11I111lIIllIIIIl1 <= 2) {
               return;
            }

            if (this.IlI1l1Il111lllIl1lI11lI.open()) {
               this.lIlIlll11IIIIllI1 = true;
               this.lIlII1IlIIl1lIllI1l++;
               this.I11I1l1lI1Il11I111lIIllIIIIl1 = 0;
            } else if (this.I11I1l1lI1Il11I111lIIllIIIIl1 >= 42) {
               this.l1lll11l1l(false, false);
            }
         } else if (++this.I11I1l1lI1Il11I111lIIllIIIIl1 >= 40) {
            if (this.lIlII1IlIIl1lIllI1l < 3) {
               this.lIlIlll11IIIIllI1 = false;
               this.I11I1l1lI1Il11I111lIIllIIIIl1 = 0;
            } else {
               this.l1lll11l1l(false, false);
            }
         }
      } else {
         this.l1lll11l1l(true, false);
      }
   }

   private static boolean ll11l1I1l1II(BlockPos var0) {
      Mutable var1 = new Mutable();

      for (int var2 = -3; var2 <= 3; var2++) {
         for (int var3 = -3; var3 <= 3; var3++) {
            WorldChunk var4 = GC.world.getChunkManager().getChunk(var0.getX() + var2 >> 4, var0.getZ() + var3 >> 4, ChunkStatus.FULL, false);
            if (var4 != null) {
               for (int var5 = -1; var5 <= 1; var5++) {
                  var1.set(var0.getX() + var2, var0.getY() + var5, var0.getZ() + var3);
                  if (var4.getBlockEntities().get(var1) instanceof MobSpawnerBlockEntity) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   private static <ratioSetting> void II1Il11l111II11IIl(LinkedHashSet<ratioSetting> var0, ratioSetting var1) {
      var0.add(var1);
      if (var0.size() > 4096) {
         var0.removeFirst();
      }
   }

   final class II1Il11l111II11IIl {
      private final BlockPos IlllIlIIIIl1;
      private final ChestMinecartEntity Ill1lII1I1l1111lI1l1l;
      private final UUID IlI1II11Il1I;
      private int I11llI1llI1II1I1ll1IIIIIlI1II;
      private static final int __avt = 23070;

      private Object key() {
         if (__avt == 23070) {
            return this.IlllIlIIIIl1 != null ? this.IlllIlIIIIl1 : this.IlI1II11Il1I;
         } else {
            throw new IllegalStateException();
         }
      }

      public void llIIll(TpKeyFinder var1, BlockPos var2, ChestMinecartEntity var3) {
      }

      private II1Il11l111II11IIl(BlockPos var2, ChestMinecartEntity var3) {
         this.IlllIlIIIIl1 = var2;
         this.Ill1lII1I1l1111lI1l1l = var3;
         this.IlI1II11Il1I = var3 == null ? null : var3.getUuid();
      }

      private Vec3d Ill1l1lI11Ill() {
         if (this.IlllIlIIIIl1 != null) {
            return this.PlayerTickEvent(this.IlllIlIIIIl1) != null ? Vec3d.ofBottomCenter(this.IlllIlIIIIl1).add(0.0, 1.0, 0.0) : null;
         } else {
            return this.Ill1lII1I1l1111lI1l1l.isAlive()
                  && !this.Ill1lII1I1l1111lI1l1l.isRemoved()
                  && Globals.GC.world.getEntityById(this.Ill1lII1I1l1111lI1l1l.getId()) == this.Ill1lII1I1l1111lI1l1l
               ? this.Ill1lII1I1l1111lI1l1l.getEntityPos()
               : null;
         }
      }

      private Inventory l1IIIIlIllIl() {
         if (this.PlayerTickEvent(this.IlllIlIIIIl1) == null) {
            return null;
         } else {
            BlockState var1 = Globals.GC.world.getBlockState(this.IlllIlIIIIl1);
            if (!(var1.getBlock() instanceof ChestBlock var2)) {
               return null;
            } else {
               if (var1.get(ChestBlock.CHEST_TYPE) != ChestType.SINGLE) {
                  BlockPos var5 = this.IlllIlIIIIl1.offset(ChestBlock.getFacing(var1));
                  if (this.PlayerTickEvent(var5) == null) {
                     return null;
                  }

                  BlockState var4 = Globals.GC.world.getBlockState(var5);
                  if (var4.getBlock() != var2
                     || var4.get(ChestBlock.CHEST_TYPE) == ChestType.SINGLE
                     || var4.get(ChestBlock.CHEST_TYPE) == var1.get(ChestBlock.CHEST_TYPE)
                     || var4.get(ChestBlock.FACING) != var1.get(ChestBlock.FACING)
                     || !var5.offset(ChestBlock.getFacing(var4)).equals(this.IlllIlIIIIl1)) {
                     return null;
                  }
               }

               return ChestBlock.getInventory(var2, var1, Globals.GC.world, this.IlllIlIIIIl1, false);
            }
         }
      }

      private boolean open() {
         if (this.l11l11llll11l1IlI1l()
            && TpKeyFinder.this.I1l11l1I1I11I1I1IIll1Il1()
            && Globals.GC.player.currentScreenHandler == Globals.GC.player.playerScreenHandler) {
            TpKeyFinder.this.IIlIl1ll111l11IlIIll1llIIlll = true;

            try {
               if (this.IlllIlIIIIl1 != null) {
                  Inventory var1 = this.l1IIIIlIllIl();
                  if (var1 == null || !Globals.GC.player.canInteractWithBlockAt(this.IlllIlIIIIl1, 0.0)) {
                     return false;
                  }

                  BlockHitResult var2 = Globals.GC
                     .world
                     .raycast(
                        new RaycastContext(
                           Globals.GC.player.getEyePos(),
                           Vec3d.ofCenter(this.IlllIlIIIIl1),
                           ShapeType.OUTLINE,
                           FluidHandling.NONE,
                           Globals.GC.player
                        )
                     );
                  if (var2.getType() != Type.BLOCK || !var2.getBlockPos().equals(this.IlllIlIIIIl1)) {
                     return false;
                  }

                  this.I11llI1llI1II1I1ll1IIIIIlI1II = var1.size();
                  Globals.GC.interactionManager.interactBlock(Globals.GC.player, Hand.MAIN_HAND, var2);
               } else {
                  if (!Globals.GC.player.canInteractWithEntity(this.Ill1lII1I1l1111lI1l1l, 0.0)) {
                     return false;
                  }

                  this.I11llI1llI1II1I1ll1IIIIIlI1II = this.Ill1lII1I1l1111lI1l1l.size();
                  Globals.GC
                     .interactionManager
                     .interactEntity(Globals.GC.player, this.Ill1lII1I1l1111lI1l1l, Hand.MAIN_HAND);
               }

               return true;
            } finally {
               TpKeyFinder.this.IIlIl1ll111l11IlIIll1llIIlll = false;
            }
         } else {
            return false;
         }
      }

      private Vec3d l11IlIII1Ill1l11lIl1I() {
         Vec3d var1 = this.Ill1l1lI11Ill();
         return var1 == null ? null : I1lllI1I1IIl1l1.lI11II1lI11llI1I1lIIl(var1);
      }

      private void ll1lI1l111lllllI1() {
         if (__avt == 23070) {
            if (this.IlllIlIIIIl1 != null) {
               TpKeyFinder.this.lII11l1I1l1l1ll1Il11llIl1l1I.remove(this.IlllIlIIIIl1);
            } else {
               TpKeyFinder.this.lIlIIl1lll1Il1.remove(this.IlI1II11Il1I);
            }
         } else {
            throw new IllegalStateException();
         }
      }

      private boolean l11l11llll11l1IlI1l() {
         Vec3d var1 = this.Ill1l1lI11Ill();
         return var1 != null && Globals.GC.player.squaredDistanceTo(var1) <= 36.0;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private ChestBlockEntity PlayerTickEvent(BlockPos var1) {
         WorldChunk var2 = Globals.GC.world.getChunkManager().getChunk(var1.getX() >> 4, var1.getZ() >> 4, ChunkStatus.FULL, false);
         if (var2 == null) {
            return null;
         }

         BlockState var3 = var2.getBlockState(var1);
         return var3.getBlock() instanceof ChestBlock
               && var2.getBlockEntities().get(var1) instanceof ChestBlockEntity var4
               && !var4.isRemoved()
               && var4.getWorld() == Globals.GC.world
               && var4.supports(var3)
            ? var4
            : null;
      }

      private boolean IllI1l1l1(GenericContainerScreenHandler var1) {
         return this.I11llI1llI1II1I1ll1IIIIIlI1II > 0 && this.Ill1l1lI11Ill() != null && var1.getInventory().size() == this.I11llI1llI1II1I1ll1IIIIIlI1II;
      }
   }
}
