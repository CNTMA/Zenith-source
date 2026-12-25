package org.zenith.client.modules.impl.player;

import baritone.api.BaritoneAPI;
import baritone.api.pathing.goals.GoalGetToBlock;
import baritone.api.pathing.goals.GoalNear;
import baritone.api.pathing.goals.GoalXZ;
import com.darkmagician6.eventapi.EventTarget;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.SignBlock;
import net.minecraft.block.WallSignBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.PotionItem;
import net.minecraft.item.consume.UseAction;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.chunk.WorldChunk;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.IlIl1llIlI11IllI11IIIII11l111I;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.l1l1I1I1lIIlIl;
import org.zenith.PlayerTickEvent;
import org.zenith.ChatReceiveEvent;
import org.zenith.PacketEvent;
import org.zenith.client.modules.impl.combat.RotationRecorder;

@ModuleInfo(name = "AutoZamok", category = ModuleCategory.PLAYER, description = "module.autozamok.description")
public class AutoZamok extends Module {
   public static final AutoZamok Il1I11III11lI11Il11I1lIl = new AutoZamok();
   private static final double[][] IllI111l1lIIl11IIIl1Il = new double[][]{
      {-12.5, 64.0, 0.4},
      {-5.5, 64.0, -5.0},
      {-0.5, 64.0, -12.5},
      {6.5, 64.0, -5.5},
      {6.3, 64.0, 6.7},
      {6.5, 83.0, 6.4},
      {15.6, 79.0, 15.6},
      {6.5, 83.0, -5.5},
      {15.6, 79.0, -14.7},
      {-5.8, 83.0, 6.6},
      {-14.5, 79.0, 15.6},
      {13.2, 64.0, 0.5},
      {-5.6, 64.0, 6.7},
      {-14.3, 79.0, -14.5},
      {-5.5, 83.0, -5.4},
      {-19.5, 54.0, 6.5},
      {-12.0, 55.0, 34.0},
      {13.0, 57.0, 26.5},
      {-2.6, 57.0, 8.7},
      {-15.3, 64.0, -15.4},
      {16.4, 64.0, -15.3}
   };
   private static final BlockPos l1IIll1l1lIlI1llIIlI = new BlockPos(10, 64, 10);
   private static final String[] I1II1I1IlIIIlll11II = new String[]{"инвиз", "невид", "invis"};
   private static final String[] I1Il1II1llIl1I1IIlIlllI1ll1l1 = new String[]{"кирк", "кирки", "pick"};
   private static final String[] I11IlIIllI1I1 = new String[]{"склад", "store", "sklad"};
   private static final long IIII1l111II1IlIlI11II1I1111 = 70L;
   private static final long IIlllllllIlIl1lll = 4000L;
   private static final long I1III11lI1II1111I1III1 = 8000L;
   private static final long l1I1IIIIlI = 6000L;
   private static final long I1I1lIlllllI1l11IIII11l1lll = 100L;
   private static final long l1l1I11l1IlI = 200L;
   private static final long IlI1lIl1l1ll1lI1I111I1I = 500L;
   private static final long l1lIlIIl11IIl1 = 12000L;
   private static final long I111111lIlIlII1l1II1I11lIll = 15000L;
   private static final long l11ll1IllI = 60000L;
   private static final long I1lII1Ill11IIl1lIlI11IllI1II = 15000L;
   private static final double Il1lll1l1l1l1l1Il1ll1 = 144.0;
   private static final long IlIIlI11I11lII1l = 300000L;
   private static final long llIl1IIlIlIII1l1llIl1111I = 20000L;
   private static final int l11l1II1I1l1ll1IIlI = 3;
   private static final double llI1IlI11lIl1IlI1l1IIll1l = 2.1;
   private static final long II1I1lll11l1I1lI = 20000L;
   private static final int II1IIl11111l1II1llII1 = 10;
   private static final int l1Il1II1Il1lIlI = 2;
   private static final int IIl1IIIll1I11IIlIl1l11llIll1 = 200;
   private static final int l1111lIllI1 = 17;
   private static final long llII11lII1llI = 20000L;
   private static final double llIIl1IlIll11IllIl1l = 30.0;
   private static final long l1IIIlll1llIllI1lI1l = 50000L;
   private static final long l1l1lIIl11III1Ill1l11l1l1Il1ll = 12000L;
   private static final long lII1ll111l1ll11IIIII1 = 120L;
   private static final long lI1IIlI1111IllllI1 = 180L;
   private static final float llI1IlI1lI1I11ll1II1Ill1 = 1.35F;
   private static final double ll11llIII11I1IIIII11III1ll1 = 35.0;
   private static final long IIIIlIIllllll1I111lI1ll = 3500L;
   private static final long ll11l11IIIlI111ll1Ill1l1l11ll = 20000L;
   private final NumberSetting boxesPerTrip = new NumberSetting(
      "module.autoZamok.boxesPerTrip", 1.0F, 1.0F, 9.0F, 1.0F, "module.autoZamok.boxesPerTrip.desc", "шт"
   );
   private AutoZamok.II1Il11l111II11IIl IIl1IIl1ll11Il11I11lIIIIIIll11 = AutoZamok.II1Il11l111II11IIl.Ill11llI1ll1l1111;
   private long lIl111I11111l1II11I1lllII1111;
   private long IIIlIIll11I1II;
   private BlockPos IIIl11lll1III11lII1ll1I1;
   private BlockPos l1Il1llII1I;
   private Vec3d l1lI1lIl1I111l1I111IIIIlIll;
   private int II1lIlIlIII1ll11l1111I1I1I;
   private long llIlII111l1l1111lIllII1;
   private long llIIlI1Il1lIl;
   private int ll1Il1Illl1l1I11II11l;
   private int IIlllllI1l11IlIl1I;
   private int l1111ll1IlIl;
   private int llIllllI1lI1lIIll11l1;
   private int llIl1llIII1ll1;
   private int I1I1IIllII1lllI1I11ll1;
   private boolean lIllIIIII1IllIll1lIIl1lIlll;
   private boolean l11l1111IlI1l11IIl11111ll1ll;
   private boolean l1Il1l11l;
   private Vec3d IlI1lIll111I1IIlIlIll1IIlIl1II;
   private long l11IlI1lll11lll1II1Ill1l1II1;
   private long l11I1I1I11Ill;
   private float lIllllI1IlI1l11III1IIl;
   private boolean llI11I1IIIlllIlIIll1Ill111;
   private double I1IlI1I1lI1III11I11111l1I11I;
   private double lI1I1lII1IIlIII111ll1lI1;
   private double III111IIIIlIIlIl1II1lIl1;
   private BlockPos llIl1l1llI1lIlI;
   private long I11I1lII1IIII1llI;
   private boolean III1Il11l111;
   private float l1l1ll1IIlI11l111l11lI;
   private long lIl1Il11llI1;
   private BlockPos lII1lIllll1lI;
   private Vec3d I1l11II1l1;
   private long ll11lIl1I1IIl1I1I11llI;
   private long l1lII1l1I1IIlIIIlIl;
   private final Map<BlockPos, Long> I1l1ll11l1l111lI = new HashMap<>();
   private final Map<BlockPos, Long> llllII1l11IIl = new HashMap<>();
   private int IIIIIIll1l1lI;
   private int Ill1Il11ll;
   private boolean lIIlIl1IIlI1Ill1II1lll;
   private volatile BlockPos l11I1l1I11IIl1lI11l11;
   private volatile long l111l1llIlIll1111IIII1l;
   private BlockPos I111I1I1IlIIl1I1IlllIIl1l;
   private int II1ll1III1I;
   private int llI1l1l1IlIl;
   private int lIl1Il1l;
   private BlockPos ll1l11l1IllIlll;
   private long l11lIIlI1lIl111ll1;
   private long I1l1111Il1I1ll;
   private BlockPos IIIl1lI1l11I111Il1lI1ll1II1I;
   private long l11I11I1Il1llll1II1lll1Il1lll;
   private long II1IIIllIlIIII;
   private long llII1l111lIII11II1lI1I;
   private volatile long I1I1l11l1IlII1III11Ill1I1l1;
   private volatile int ll1IIIl1lIIlII1l1lI1III1I11;
   private volatile long lllllll1lIII11l1III1;
   private volatile boolean lI11llIIIlIlIl1I1;
   private boolean l111llIIlIlllllllIl1lI;
   private boolean l1Ill11l1I11l1lI;
   private long llllII11lI1I1lIlIIl1I;
   private static final int __avt = __aetherealVaultGate();

   private boolean Illl1IlIlI1Il11ll11(ItemStack var1) {
      return var1 != null
         && !var1.isEmpty()
         && !var1.isOf(Items.CHORUS_FRUIT)
         && !var1.isOf(Items.SPIDER_EYE)
         && !var1.isOf(Items.POISONOUS_POTATO)
         && !var1.isOf(Items.PUFFERFISH)
         && !var1.isOf(Items.ROTTEN_FLESH)
         && var1.getUseAction() == UseAction.EAT;
   }

   private void I1111ll1Il1lll1II1l1I1llll1l11() {
      boolean var1 = GC.player.isTouchingWater() && this.lIIl11lIl11l1l1lI11I1111I11();
      if (var1) {
         GC.options.sprintKey.setPressed(true);
         this.llI11I1IIIlllIlIIll1Ill111 = true;
      } else if (this.llI11I1IIIlllIlIIll1Ill111) {
         GC.options.sprintKey.setPressed(false);
         this.llI11I1IIIlllIlIIll1Ill111 = false;
      }
   }

   private void II1Il11l111II11IIl(AutoZamok.II1Il11l111II11IIl var1) {
      this.IIl1IIl1ll11Il11I11lIIIIIIll11 = var1;
      this.lIl111I11111l1II11I1lllII1111 = System.currentTimeMillis();
      this.IIIl11lll1III11lII1ll1I1 = null;
      this.l1Il1llII1I = null;
      this.l11I11I1Il1llll1II1lll1Il1lll = 0L;
      this.II1IIIllIlIIII = 0L;
      this.IIIIIIll1l1lI = 0;
      this.lIIlIl1IIlI1Ill1II1lll = false;
   }

   private void I1lllII11Il(BlockPos var1) {
      Direction var2 = this.l1II1IlIlIlIlI11I1(var1);
      GC.interactionManager.sendSequencedPacket(GC.world, var2x -> new PlayerActionC2SPacket(Action.START_DESTROY_BLOCK, var1, var2, var2x));
      this.III1Il11l111 = true;
      this.lII1lIllll1lI = var1;
      this.l1l1ll1IIlI11l111l11lI = 0.0F;
      GC.player.swingHand(Hand.MAIN_HAND);
   }

   private boolean lIIl1IlIl1II() {
      if (!this.l111llIIlIlllllllIl1lI && !this.l1Ill11l1I11l1lI) {
         return switch (this.IIl1IIl1ll11Il11I11lIIIIIIll11) {
            case Ill11llI1ll1l1111, l1I1I1Illl, IlI11l1lIIlllIII1, llIlIl111l11l1lI1III1IIllll1, IIIIIl11II1llII11I, lllI1II1I1IllI1l, lI1111l1I1lI11I1Il1III11III, Illl11llI1l1llIIlI1l1I11llIl, I1I1Il1lI11I11I1l, IIIll1III1l11III11lllI, lllIIIllll11I -> true;
            default -> false;
         };
      } else {
         return false;
      }
   }

   private Vec3d IIlIlIl11II1I(BlockPos var1) {
      return new Vec3d(
         var1.getX() + 0.5 + this.I1IlI1I1lI1III11I11111l1I11I,
         var1.getY() + 0.5 + this.lI1I1lII1IIlIII111ll1lI1,
         var1.getZ() + 0.5 + this.III111IIIIlIIlIl1II1lIl1
      );
   }

   private void closeScreen() {
      if (GC.player.currentScreenHandler != GC.player.playerScreenHandler) {
         GC.player.closeHandledScreen();
      }
   }

   private void l1IIl11lI(int var1, long var2) {
      if (var2 - this.IIIlIIll11I1II >= 70L) {
         GC.interactionManager.clickSlot(GC.player.playerScreenHandler.syncId, var1, 8, SlotActionType.SWAP, GC.player);
         this.IIIlIIll11I1II = var2;
      }
   }

   private void ll1111lllIIlIIIIl1I1I1() {
      if (this.ll1l11l1IllIlll != null || this.lIIl11lIl11l1l1lI11I1111I11()) {
         BaritoneAPI.getProvider().getPrimaryBaritone().getCustomGoalProcess().onLostControl();
         this.ll1l11l1IllIlll = null;
      }
   }

   private int lIll1Il1lll111l11l1I1llllI(Predicate<ItemStack> var1) {
      byte var2 = 36;

      for (int var3 = 0; var3 < 9 && var3 < var2; var3++) {
         if (var1.test(GC.player.getInventory().getStack(var3))) {
            return var3;
         }
      }

      for (int var4 = 9; var4 < var2; var4++) {
         if (var1.test(GC.player.getInventory().getStack(var4))) {
            return var4;
         }
      }

      return -1;
   }

   private void lIIl11l111lIIl1ll(BlockPos var1, long var2) {
      if (!var1.equals(this.ll1l11l1IllIlll) || !this.lIIl11lIl11l1l1lI11I1111I11() && var2 - this.l11lIIlI1lIl111ll1 >= 6000L) {
         this.IIIl11I1I11Il11lIl11I11I11();
         BaritoneAPI.getProvider().getPrimaryBaritone().getCustomGoalProcess().setGoalAndPath(new GoalGetToBlock(var1));
         this.ll1l11l1IllIlll = var1;
         this.l11lIIlI1lIl111ll1 = var2;
      }
   }

   private void EventEntityHitBox(long var1) {
      PlayerEntity var3 = this.IlII1lII1lIIIll(20.0);
      if (var3 != null && var1 - this.lIl111I11111l1II11I1lllII1111 <= 12000L) {
         double var4 = GC.player.getX() - this.l1111ll1IlIl;
         double var6 = GC.player.getZ() - this.llIllllI1lI1lIIll11l1;
         if (var4 * var4 + var6 * var6 <= 9.0) {
            this.CaptchaLogger(var3);
         }

         this.II1Il11l111II11IIl(this.l1111ll1IlIl, this.llIllllI1lI1lIIll11l1, var1);
      } else {
         this.ll1111lllIIlIIIIl1I1I1();
         this.II1Il11l111II11IIl(AutoZamok.II1Il11l111II11IIl.IIIll1III1l11III11lllI);
      }
   }

   private boolean lll1IIll1Il1lIIIIIllI11I1l1l1(long var1) {
      boolean var3 = this.IIl1IIl1ll11Il11I11lIIIIIIll11 == AutoZamok.II1Il11l111II11IIl.IIIIIl11II1llII11I
         || this.IIl1IIl1ll11Il11I11lIIIIIIll11 == AutoZamok.II1Il11l111II11IIl.lllI1II1I1IllI1l
         || this.IIl1IIl1ll11Il11I11lIIIIIIll11 == AutoZamok.II1Il11l111II11IIl.Illl11llI1l1llIIlI1l1I11llIl
         || this.IIl1IIl1ll11Il11I11lIIIIIIll11 == AutoZamok.II1Il11l111II11IIl.I1I1Il1lI11I11I1l;
      if (!var3) {
         this.IIIl1ll1l1Il1II11Ill1Il1l1I();
         return false;
      }

      boolean var4 = this.I11111lIlI11II1IlI1II1ll11I();
      if (this.IlI1lIll111I1IIlIlIll1IIlIl1II == null) {
         if (!var4 || this.ll1l11l1IllIlll == null) {
            return false;
         }

         this.IlI1lIll111I1IIlIlIll1IIlIl1II = new Vec3d(this.ll1l11l1IllIlll.getX() + 0.5, GC.player.getY(), this.ll1l11l1IllIlll.getZ() + 0.5);
         this.l11IlI1lll11lll1II1Ill1l1II1 = var1;
         this.ll1111lllIIlIIIIl1I1I1();
      } else if (!var4 && var1 - this.l11I1I1I11Ill > 700L) {
         this.IIIl1ll1l1Il1II11Ill1Il1l1I();
         return false;
      }

      if (var4) {
         this.l11I1I1I11Ill = var1;
      }

      if (var1 - this.l11IlI1lll11lll1II1Ill1l1II1 <= 20000L) {
         IlIl1llIlI11IllI11IIIII11l111I.IIIl1lIl1I1111llIlI1IIlIlI(this.IlI1lIll111I1IIlIlIll1IIlIl1II);
         GC.options.jumpKey.setPressed(true);
         return true;
      } else {
         this.log("Застрял в паутине — повторяю заход");
         this.IIIl1ll1l1Il1II11Ill1Il1l1I();
         this.ll1111lllIIlIIIIl1I1I1();
         this.II1Il11l111II11IIl(
            this.IIl1IIl1ll11Il11I11lIIIIIIll11 != AutoZamok.II1Il11l111II11IIl.Illl11llI1l1llIIlI1l1I11llIl
                  && this.IIl1IIl1ll11Il11I11lIIIIIIll11 != AutoZamok.II1Il11l111II11IIl.I1I1Il1lI11I11I1l
               ? AutoZamok.II1Il11l111II11IIl.IlI11l1lIIlllIII1
               : AutoZamok.II1Il11l111II11IIl.IIIll1III1l11III11lllI
         );
         return false;
      }
   }

   private void PreRenderTickEvent(long var1) {
      this.II1lIlIlIII1ll11l1111I1I1I = 0;
      this.llIlII111l1l1111lIllII1 = var1;
      this.llIl1l1llI1lIlI = null;
      this.lIllIIIII1IllIll1lIIl1lIlll = false;
      this.l11l1111IlI1l11IIl11111ll1ll = false;
      this.II1Il11l111II11IIl(AutoZamok.II1Il11l111II11IIl.lllI1II1I1IllI1l);
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl() && var1.lII11l1II11lllI111I1l1I1l1() instanceof ExplosionS2CPacket var2) {
         BlockPos var4 = BlockPos.ofFloored(var2.center());
         if (II1IIIII1ll1IIIl1lI1l1IIlI1I(var4)) {
            this.l11I1l1I11IIl1lI11l11 = var4;
            this.l111l1llIlIll1111IIII1l = System.currentTimeMillis();
            this.l11I11I1Il1llll1II1lll1Il1lll = 0L;
         }
      }
   }

   private void Il11lIll1lIl1l1IIll(long var1) {
      if (!GC.player.getInventory().getStack(GC.player.getInventory().getSelectedSlot()).isEmpty()) {
         for (int var3 = 0; var3 < 9; var3++) {
            if (GC.player.getInventory().getStack(var3).isEmpty()) {
               this.Il1II1lIlll11II1111II1(var3);
               return;
            }
         }

         if (var1 - this.IIIlIIll11I1II >= 70L && this.I1IIl11Il1()) {
            int var6 = -1;

            for (int var4 = 0; var4 < 9; var4++) {
               ItemStack var5 = GC.player.getInventory().getStack(var4);
               if (!this.II1l11Il1I1I(var5) && !this.Render2DEvent(var5) && !this.Illl1IlIlI1Il11ll11(var5)) {
                  var6 = var4;
                  break;
               }
            }

            if (var6 == -1) {
               for (int var7 = 0; var7 < 9; var7++) {
                  if (!this.II1l11Il1I1I(GC.player.getInventory().getStack(var7))) {
                     var6 = var7;
                     break;
                  }
               }
            }

            if (var6 != -1) {
               GC.interactionManager.clickSlot(GC.player.playerScreenHandler.syncId, 36 + var6, 0, SlotActionType.QUICK_MOVE, GC.player);
               this.IIIlIIll11I1II = var1;
            }
         }
      }
   }

   private void IlI11I1Il11(long var1) {
      Vec3d var3 = GC.player.getEntityPos();
      Vec3d var4 = Vec3d.ofCenter(l1IIll1l1lIlI1llIIlI);
      Vec3d var5 = new Vec3d(var3.x - var4.x, 0.0, var3.z - var4.z);
      if (var5.lengthSquared() < 1.0) {
         var5 = new Vec3d(1.0, 0.0, 0.0);
      }

      var5 = var5.normalize();
      this.ll1Il1Illl1l1I11II11l = MathHelper.floor(var4.x + var5.x * 30.0);
      this.IIlllllI1l11IlIl1I = MathHelper.floor(var4.z + var5.z * 30.0);
      this.log("Ухожу из замка перед телепортом");
      this.II1Il11l111II11IIl(AutoZamok.II1Il11l111II11IIl.Illl11llI1l1llIIlI1l1I11llIl);
   }

   private boolean Render2DEvent(ItemStack var1) {
      if (var1 != null && !var1.isEmpty() && var1.getItem() instanceof PotionItem) {
         PotionContentsComponent var2 = (PotionContentsComponent)var1.get(DataComponentTypes.POTION_CONTENTS);
         if (var2 == null) {
            return false;
         }

         for (StatusEffectInstance var4 : var2.getEffects()) {
            if (var4.getEffectType().equals(StatusEffects.INVISIBILITY)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean II11lllI11I1llIIIl11IIIl11l() {
      return this.IIl1IIl1ll11Il11I11lIIIIIIll11 == AutoZamok.II1Il11l111II11IIl.IIIIIl11II1llII11I
         || this.IIl1IIl1ll11Il11I11lIIIIIIll11 == AutoZamok.II1Il11l111II11IIl.lllI1II1I1IllI1l
         || this.IIl1IIl1ll11Il11I11lIIIIIIll11 == AutoZamok.II1Il11l111II11IIl.I11llIllI1I1I1l111llI1IIl1
         || this.IIl1IIl1ll11Il11I11lIIIIIIll11 == AutoZamok.II1Il11l111II11IIl.lI1111l1I1lI11I1Il1III11III
         || this.IIl1IIl1ll11Il11I11lIIIIIIll11 == AutoZamok.II1Il11l111II11IIl.Illl11llI1l1llIIlI1l1I11llIl;
   }

   private BlockPos II1Il11l111II11IIl(String[] var1, long var2, boolean var4) {
      if (var2 - this.II1IIIllIlIIII < 500L) {
         return null;
      }

      this.II1IIIllIlIIII = var2;
      this.llllII1l11IIl.values().removeIf(var2x -> var2 - var2x > 300000L);
      byte var5 = 10;
      double var6 = var5 * var5;
      BlockPos var8 = GC.player.getBlockPos();
      BlockPos var9 = null;
      double var10 = Double.MAX_VALUE;
      int var12 = Integer.MAX_VALUE;
      int var13 = (var5 >> 4) + 1;
      int var14 = GC.player.getChunkPos().x;
      int var15 = GC.player.getChunkPos().z;

      for (int var16 = var14 - var13; var16 <= var14 + var13; var16++) {
         for (int var17 = var15 - var13; var17 <= var15 + var13; var17++) {
            if (GC.world.isChunkLoaded(var16, var17)) {
               WorldChunk var18 = GC.world.getChunk(var16, var17);
               if (var18 != null) {
                  for (BlockEntity var20 : var18.getBlockEntities().values()) {
                     if (var20 instanceof SignBlockEntity var21 && !(var8.getSquaredDistance(var21.getPos()) > var6)) {
                        int var22 = this.II1Il11l111II11IIl(var21, var1);
                        if (var22 >= 0) {
                           if (!var4) {
                              var22 = 0;
                           }

                           BlockPos var23 = this.I111lIlIIll1III1IIII1(var21.getPos());
                           if (var23 != null && !this.llllII1l11IIl.containsKey(var23)) {
                              double var24 = var8.getSquaredDistance(var23);
                              if (var22 < var12 || var22 == var12 && var24 < var10) {
                                 var12 = var22;
                                 var10 = var24;
                                 var9 = var23;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var9;
   }

   private void CaptchaLogger(PlayerEntity var1) {
      Vec3d var2 = GC.player.getEntityPos();
      Vec3d var3 = new Vec3d(var2.x - var1.getX(), 0.0, var2.z - var1.getZ());
      if (var3.lengthSquared() < 0.01) {
         var3 = new Vec3d(1.0, 0.0, 0.0);
      }

      var3 = var3.normalize();
      this.l1111ll1IlIl = MathHelper.floor(var2.x + var3.x * 25.0);
      this.llIllllI1lI1lIIll11l1 = MathHelper.floor(var2.z + var3.z * 25.0);
   }

   private void IllIl11l111Il11IlI1Il(BlockPos var1) {
      Vec3d var2 = Vec3d.ofCenter(var1);
      this.CloudManager(var2);
      GC.interactionManager.interactBlock(GC.player, Hand.MAIN_HAND, new BlockHitResult(var2, Direction.UP, var1, false));
      GC.player.swingHand(Hand.MAIN_HAND);
   }

   private void EventDirection(long var1) {
      if (this.II1ll1III1I <= 0 && !this.Il11Ill1I11l11III1l11Il1I()) {
         this.I1l1ll11l1l111lI.clear();
      } else {
         this.log("Обход завершён, боксов выбито: " + this.II1ll1III1I);
         this.IlI11I1Il11(var1);
      }
   }

   private boolean l11I1l1l11l111IIl1(int var1) {
      double[] var2 = IllI111l1lIIl11IIIl1Il[var1];
      return GC.world.isChunkLoaded(MathHelper.floor(var2[0]) >> 4, MathHelper.floor(var2[2]) >> 4);
   }

   private boolean l1IIlIIIIlllIl() {
      return this.IIl1IIl1ll11Il11I11lIIIIIIll11 == AutoZamok.II1Il11l111II11IIl.l1I1I1Illl
         || this.IIl1IIl1ll11Il11I11lIIIIIIll11 == AutoZamok.II1Il11l111II11IIl.llIlIl111l11l1lI1III1IIllll1
         || this.IIl1IIl1ll11Il11I11lIIIIIIll11 == AutoZamok.II1Il11l111II11IIl.lllIIIllll11I;
   }

   private void lIlIlI1111IllI1lII11Il1l1I1() {
      GC.options.sneakKey.setPressed(true);
      GC.options.useKey.setPressed(true);
      if (!GC.player.isUsingItem() || GC.player.getActiveHand() != Hand.MAIN_HAND) {
         GC.interactionManager.interactItem(GC.player, Hand.MAIN_HAND);
      }
   }

   private void II1lllllII11IIlIlII1l11I1l1I1() {
      l1l1I1I1lIIlIl.restore();
   }

   private void I1I1l1I11l(long var1) {
      BlockPos var3 = this.lII1lIllll1lI;
      Direction var4 = this.l1II1IlIlIlIlI11I1(var3);
      GC.interactionManager.sendSequencedPacket(GC.world, var2 -> new PlayerActionC2SPacket(Action.STOP_DESTROY_BLOCK, var3, var4, var2));
      GC.world.setBlockBreakingInfo(GC.player.getId(), var3, -1);
      this.III1Il11l111 = false;
      this.lIl1Il11llI1 = var1 + 120L + ThreadLocalRandom.current().nextLong(180L);
      this.lI11IlI111lllI1IIl1III1II();
   }

   private int llllIlIll1l111II() {
      for (int var1 = 0; var1 < IllI111l1lIIl11IIIl1Il.length; var1++) {
         int var2 = (this.II1lIlIlIII1ll11l1111I1I1I + var1) % IllI111l1lIIl11IIIl1Il.length;
         if (!this.l11I1l1l11l111IIl1(var2)) {
            return var2;
         }
      }

      return -1;
   }

   private PlayerEntity IlII1lII1lIIIll(double var1) {
      PlayerEntity var3 = null;
      double var4 = var1 * var1;

      for (PlayerEntity var7 : GC.world.getPlayers()) {
         if (var7 != GC.player && !var7.isSpectator()) {
            double var8 = var7.squaredDistanceTo(GC.player);
            if (var8 < var4) {
               var4 = var8;
               var3 = var7;
            }
         }
      }

      return var3;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private boolean Il11Ill1I11l11III1l11Il1I() {
      return this.lIll1Il1lll111l11l1I1llllI(this::II1l11Il1I1I) == -1
         ? true
         : this.I1l1Il1l1II() && this.lIll1Il1lll111l11l1I1llllI(this::Render2DEvent) == -1;
   }

   private boolean l1IIl11lI(long var1, String var3) {
      if (var1 >= this.I1I1l11l1IlII1III11Ill1I1l1 && var1 - this.llIIlI1Il1lIl >= 4000L) {
         this.ll1IIIl1lIIlII1l1lI1III1I11 = 0;
         this.lllllll1lIII11l1III1 = 0L;
         this.lI11llIIIlIlIl1I1 = false;
         this.llII1l111lIII11II1lI1I = var1;
         this.llIIlI1Il1lIl = var1;
         GC.getNetworkHandler().sendChatCommand(var3);
         return true;
      } else {
         return false;
      }
   }

   private Direction l1II1IlIlIlIlI11I1(BlockPos var1) {
      Vec3d var2 = GC.player.getEyePos().subtract(Vec3d.ofCenter(var1));
      double var3 = Math.abs(var2.x);
      double var5 = Math.abs(var2.y);
      double var7 = Math.abs(var2.z);
      if (var3 >= var5 && var3 >= var7) {
         return var2.x >= 0.0 ? Direction.EAST : Direction.WEST;
      } else if (var7 >= var3 && var7 >= var5) {
         return var2.z >= 0.0 ? Direction.SOUTH : Direction.NORTH;
      } else {
         return var2.y >= 0.0 ? Direction.UP : Direction.DOWN;
      }
   }

   private void JsonFileUtils(Vec3d var1) {
      IlIl1llIlI11IllI11IIIII11l111I.I1Il11IlI(var1);
   }

   private int IIl1IlII1III1IIl1IIl(Predicate<ItemStack> var1) {
      int var2 = 0;
      int var3 = GC.player.getInventory().size();

      for (int var4 = 0; var4 < var3; var4++) {
         ItemStack var5 = GC.player.getInventory().getStack(var4);
         if (!var5.isEmpty() && (var1 == null || var1.test(var5))) {
            var2 += var5.getCount();
         }
      }

      return var2;
   }

   private Slot II1Il11l111II11IIl(GenericContainerScreenHandler var1, Predicate<ItemStack> var2) {
      int var3 = var1.getInventory().size();

      for (Slot var5 : var1.slots) {
         if (var5.id >= var3) {
            break;
         }

         if (var5.hasStack() && var2.test(var5.getStack())) {
            return var5;
         }
      }

      return null;
   }

   private void l1llIlll1IIIIll11l1l11lII(long var1) {
      BlockPos var3 = this.II1ll11lIl1l1I1ll1lllI1l(var1);
      if (var3 != null) {
         this.lIllIIIII1IllIll1lIIl1lIlll = false;
         if (!var3.equals(this.llIl1l1llI1lIlI)) {
            this.llIl1l1llI1lIlI = var3;
            this.I11I1lII1IIII1llI = var1;
         }

         if (this.KeyEvent(var3) <= 4.41) {
            this.ll1111lllIIlIIIIl1I1I1();
            this.l1Il1llII1I = var3;
            this.I1l1111Il1I1ll = 0L;
            this.III1Il11l111 = false;
            this.l1l1ll1IIlI11l111l11lI = 0.0F;
            this.lIl1Il11llI1 = 0L;
            this.lI11IlI111lllI1IIl1III1II();
            this.llI1l1l1IlIl = this.IIl1IlII1III1IIl1IIl(null);
            this.lIl1Il1l = this.IIl1IlII1III1IIl1IIl(this::l1lI1l1111II111I11l);
            this.IIl1IIl1ll11Il11I11lIIIIIIll11 = AutoZamok.II1Il11l111II11IIl.I11llIllI1I1I1l111llI1IIl1;
            this.lIl111I11111l1II11I1lllII1111 = var1;
         } else if (var1 - this.I11I1lII1IIII1llI > 15000L) {
            this.log("Бокс недоступен, пропускаю");
            this.I1l1ll11l1l111lI.put(var3, var1);
            this.llIl1l1llI1lIlI = null;
            this.l11I11I1Il1llll1II1lll1Il1lll = 0L;
            this.ll1111lllIIlIIIIl1I1I1();
         } else {
            this.lIIl11l111lIIl1ll(var3, var1);
         }
      } else {
         this.llIl1l1llI1lIlI = null;
         BlockPos var4 = this.l11I1l1I11IIl1lI11l11;
         if (var4 != null) {
            if (var1 - this.l111l1llIlIll1111IIII1l <= 15000L && !(GC.player.getEntityPos().squaredDistanceTo(Vec3d.ofCenter(var4)) <= 9.0)) {
               if (!var4.equals(this.I111I1I1IlIIl1I1IlllIIl1l)) {
                  this.I111I1I1IlIIl1I1IlllIIl1l = var4;
                  this.log("Взрыв у точки спавна — иду туда");
               }

               this.llIlII111l1l1111lIllII1 = var1;
               this.lIIl11l111lIIl1ll(var4, var1);
               return;
            }

            this.l11I1l1I11IIl1lI11l11 = null;
         }

         if (this.l11l1111IlI1l11IIl11111ll1ll) {
            int var5 = this.llllIlIll1l111II();
            if (var5 == -1) {
               this.ll11lIl1I1IIl1I1I11llI = var1;
               if (var1 - this.llIlII111l1l1111lIllII1 > 50000L) {
                  this.llIlII111l1l1111lIllII1 = var1;
                  this.lIllIIIII1IllIll1lIIl1lIlll = false;
                  this.EventDirection(var1);
                  if (this.IIl1IIl1ll11Il11I11lIIIIIIll11 == AutoZamok.II1Il11l111II11IIl.lllI1II1I1IllI1l) {
                     this.II1lIlIlIII1ll11l1111I1I1I = 0;
                     this.l11l1111IlI1l11IIl11111ll1ll = false;
                     this.log("Иду на новый обход");
                  }

                  return;
               }

               if (!this.lIllIIIII1IllIll1lIIl1lIlll) {
                  this.l1l1II1IIl1llIIIlIlIlll1lII1I();
                  this.log("Боксов нет — жду спавн в укрытии");
               }

               double var11 = GC.player.getX() - (this.llIl1llIII1ll1 + 0.5);
               double var8 = GC.player.getZ() - (this.I1I1IIllII1lllI1I11ll1 + 0.5);
               if (var11 * var11 + var8 * var8 <= 9.0) {
                  this.ll1111lllIIlIIIIl1I1I1();
               } else {
                  this.II1Il11l111II11IIl(this.llIl1llIII1ll1, this.I1I1IIllII1lllI1I11ll1, var1);
               }

               return;
            }

            if (var5 != this.II1lIlIlIII1ll11l1111I1I1I) {
               this.II1lIlIlIII1ll11l1111I1I1I = var5;
               this.llIlII111l1l1111lIllII1 = var1;
            }
         }

         this.lIllIIIII1IllIll1lIIl1lIlll = false;
         double[] var10 = IllI111l1lIIl11IIIl1Il[this.II1lIlIlIII1ll11l1111I1I1I];
         BlockPos var6 = BlockPos.ofFloored(var10[0], var10[1], var10[2]);
         if (!(GC.player.getEntityPos().squaredDistanceTo(Vec3d.ofCenter(var6)) <= 9.0) && var1 - this.llIlII111l1l1111lIllII1 <= 12000L) {
            this.l1lll11l1l(var6, var1);
         } else {
            this.I1II11IlIl1Il1II(var1);
         }
      }
   }

   private boolean lIIl11lIl11l1l1lI11I1111I11() {
      return BaritoneAPI.getProvider().getPrimaryBaritone().getPathingBehavior().isPathing();
   }

   private boolean l1lI1l1111II111I11l(ItemStack var1) {
      return var1 != null && !var1.isEmpty() && Registries.ITEM.getId(var1.getItem()).getPath().endsWith("shulker_box");
   }

   private boolean l11l11lI1Ill1l11III1lI11ll() {
      for (int var1 = 0; var1 < 36; var1++) {
         if (GC.player.getInventory().getStack(var1).isEmpty()) {
            return false;
         }
      }

      return true;
   }

   private void l11I1l1l11l111IIl1(int var1, int var2, long var3) {
   }

   private boolean ll11I11l11I1IlllI1I1() {
      return GC.currentScreen instanceof DeathScreen || !GC.player.isAlive();
   }

   private boolean I1l1Il1l1II() {
      StatusEffectInstance var1 = GC.player.getStatusEffect(StatusEffects.INVISIBILITY);
      return var1 == null ? true : !var1.isInfinite() && var1.getDuration() <= 200;
   }

   private void I1l1lIl1IlIllI() {
      if (this.l1Ill11l1I11l1lI) {
         this.lIll1II1III1I1();
         this.l1Ill11l1I11l1lI = false;
      }
   }

   private double KeyEvent(BlockPos var1) {
      Vec3d var2 = GC.player.getEyePos();
      double var3 = Math.max(Math.max(var1.getX() - var2.x, 0.0), var2.x - (var1.getX() + 1));
      double var5 = Math.max(Math.max(var1.getY() - var2.y, 0.0), var2.y - (var1.getY() + 1));
      double var7 = Math.max(Math.max(var1.getZ() - var2.z, 0.0), var2.z - (var1.getZ() + 1));
      return var3 * var3 + var5 * var5 + var7 * var7;
   }

   private boolean I1IIl11Il1() {
      for (int var1 = 9; var1 < 36; var1++) {
         if (GC.player.getInventory().getStack(var1).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   private boolean ll1I1II1Il(long var1) {
      if (!this.II11lllI11I1llIIIl11IIIl11l()) {
         this.l11l1111I1I11I1Il();
         return false;
      } else {
         boolean var3 = GC.player.getHungerManager().getFoodLevel() <= 17;
         if (!this.l111llIIlIlllllllIl1lI && !var3) {
            return false;
         } else if (this.l111llIIlIlllllllIl1lI && !var3 && !GC.player.isUsingItem()) {
            this.l11l1111I1I11I1Il();
            return false;
         } else {
            int var4 = this.lIll1Il1lll111l11l1I1llllI(this::Illl1IlIlI1Il11ll11);
            if (var4 == -1) {
               this.l11l1111I1I11I1Il();
               return false;
            } else {
               this.l111llIIlIlllllllIl1lI = true;
               this.ll1111lllIIlIIIIl1I1I1();
               if (var4 > 8) {
                  this.l1IIl11lI(var4, var1);
                  return true;
               } else {
                  this.Il1II1lIlll11II1111II1(var4);
                  this.lIlIlI1111IllI1lII11Il1l1I1();
                  return true;
               }
            }
         }
      }
   }

   private void I1I11lIII111lIll1(long var1) {
      if (GC.player.hasStatusEffect(StatusEffects.INVISIBILITY)) {
         this.lIll1II1III1I1();
         this.II1Il11l111II11IIl(AutoZamok.II1Il11l111II11IIl.IlI11l1lIIlllIII1);
      } else {
         int var3 = this.lIll1Il1lll111l11l1I1llllI(this::Render2DEvent);
         if (var3 == -1 || var1 - this.lIl111I11111l1II11I1lllII1111 > 5000L) {
            this.lIll1II1III1I1();
            this.II1Il11l111II11IIl(AutoZamok.II1Il11l111II11IIl.IlI11l1lIIlllIII1);
         } else if (var3 > 8) {
            this.l1IIl11lI(var3, var1);
         } else {
            this.Il1II1lIlll11II1111II1(var3);
            this.lIlIlI1111IllI1lII11Il1l1I1();
         }
      }
   }

   private void IllI1IIIllIll111l(long var1) {
      BlockPos var3 = this.l1Il1llII1I;
      if (var3 == null) {
         this.I11IIl11I11Il();
         this.II1Il11l111II11IIl(AutoZamok.II1Il11l111II11IIl.lI1111l1I1lI11I1Il1III11III);
      } else {
         boolean var4 = var1 - this.lIl111I11111l1II11I1lllII1111 >= 20000L;
         if (this.IlllI1l1llII1II1II1llllII1I1l(var3)) {
            this.I1l1111Il1I1ll = 0L;
            double var5 = 2.6;
            if (this.KeyEvent(var3) > var5 * var5) {
               this.I11IIl11I11Il();
               this.II1Il11l111II11IIl(AutoZamok.II1Il11l111II11IIl.lllI1II1I1IllI1l);
               return;
            }

            if (!this.RenderTickEvent(var1)) {
               return;
            }

            this.JsonFileUtils(this.IIlIlIl11II1I(var3));
            if (!this.III1Il11l111) {
               if (var1 >= this.lIl1Il11llI1) {
                  this.I1lllII11Il(var3);
               }
            } else {
               this.l1l1ll1IIlI11l111l11lI = this.l1l1ll1IIlI11l111l11lI + GC.world.getBlockState(var3).calcBlockBreakingDelta(GC.player, GC.world, var3);
               GC.player.swingHand(Hand.MAIN_HAND);
               GC.world.setBlockBreakingInfo(GC.player.getId(), var3, MathHelper.clamp((int)(this.l1l1ll1IIlI11l111l11lI * 10.0F), 0, 9));
               if (this.l1l1ll1IIlI11l111l11lI >= 1.35F) {
                  this.I1I1l1I11l(var1);
               }
            }
         } else {
            this.III1Il11l111 = false;
            if (this.I1l1111Il1I1ll == 0L) {
               this.I1l1111Il1I1ll = var1;
            }

            if (var1 - this.I1l1111Il1I1ll >= 100L) {
               this.l1lI1lIl1I111l1I111IIIIlIll = Vec3d.ofCenter(var3);
               this.II1Il11l111II11IIl(AutoZamok.II1Il11l111II11IIl.lI1111l1I1lI11I1Il1III11III);
               return;
            }
         }

         if (var4) {
            this.I11IIl11I11Il();
            if (this.IlllI1l1llII1II1II1llllII1I1l(var3)) {
               this.log("Бокс не поддаётся — пропускаю");
               this.I1l1ll11l1l111lI.put(var3, var1);
               this.llIl1l1llI1lIlI = null;
               this.l11I11I1Il1llll1II1lll1Il1lll = 0L;
               this.II1Il11l111II11IIl(AutoZamok.II1Il11l111II11IIl.lllI1II1I1IllI1l);
            } else {
               this.l1lI1lIl1I111l1I111IIIIlIll = Vec3d.ofCenter(var3);
               this.II1Il11l111II11IIl(AutoZamok.II1Il11l111II11IIl.lI1111l1I1lI11I1Il1III11III);
            }
         }
      }
   }

   private void IIIl11I1I11Il11lIl11I11I11() {
      l1l1I1I1lIIlIl.apply();
   }

   private void IIl111l1IIl11I1IIII11(long var1) {
      double var3 = GC.player.getX() - this.ll1Il1Illl1l1I11II11l;
      double var5 = GC.player.getZ() - this.IIlllllI1l11IlIl1I;
      if (!(var3 * var3 + var5 * var5 <= 16.0) && var1 - this.lIl111I11111l1II11I1lllII1111 <= 20000L) {
         this.II1Il11l111II11IIl(this.ll1Il1Illl1l1I11II11l, this.IIlllllI1l11IlIl1I, var1);
         if (!this.lIIl11lIl11l1l1lI11I1111I11()) {
            this.l1Il1l11l = true;
            IlIl1llIlI11IllI11IIIII11l111I.IIIl1lIl1I1111llIlI1IIlIlI(
               new Vec3d(this.ll1Il1Illl1l1I11II11l + 0.5, GC.player.getY(), this.IIlllllI1l11IlIl1I + 0.5)
            );
         } else if (this.l1Il1l11l) {
            this.I11lll1ll1lIlIl1Il1I1I();
         }
      } else {
         this.ll1111lllIIlIIIIl1I1I1();
         this.I11lll1ll1lIlIl1Il1I1I();
         this.II1Il11l111II11IIl(AutoZamok.II1Il11l111II11IIl.IIIll1III1l11III11lllI);
      }
   }

   private void l11Il1I1IIl1lll111l1111lllIIl(long var1) {
      if (GC.player.currentScreenHandler instanceof GenericContainerScreenHandler var4) {
         if (var1 - this.IIIlIIll11I1II >= 70L) {
            int var5 = this.IIl1IlII1III1IIl1IIl(null);
            if (this.lIIlIl1IIlI1Ill1II1lll) {
               this.lIIlIl1IIlI1Ill1II1lll = false;
               if (var5 == this.Ill1Il11ll) {
                  if (++this.IIIIIIll1l1lI >= 2) {
                     this.log("Сундук забит — ищу другой");
                     this.IllI1l1l1(this.IIIl11lll1III11lII1ll1I1, var1);
                     this.closeScreen();
                     this.II1Il11l111II11IIl(AutoZamok.II1Il11l111II11IIl.Il1lIlI1IIl);
                     return;
                  }
               } else {
                  this.IIIIIIll1l1lI = 0;
               }
            }

            int var6 = var4.getInventory().size();

            for (Slot var8 : var4.slots) {
               if (var8.id >= var6) {
                  ItemStack var9 = var8.getStack();
                  if (!var9.isEmpty() && !this.II1l11Il1I1I(var9) && !this.Render2DEvent(var9) && !this.Illl1IlIlI1Il11ll11(var9)) {
                     GC.interactionManager.clickSlot(var4.syncId, var8.id, 0, SlotActionType.QUICK_MOVE, GC.player);
                     this.IIIlIIll11I1II = var1;
                     this.Ill1Il11ll = var5;
                     this.lIIlIl1IIlI1Ill1II1lll = true;
                     return;
                  }
               }
            }

            this.log("Ресурсы сложены");
            this.closeScreen();
            this.llI1111III1lIllll();
         }
      } else {
         if (this.IIIl11lll1III11lII1ll1I1 == null) {
            this.IIIl11lll1III11lII1ll1I1 = this.II1Il11l111II11IIl(I11IlIIllI1I1, var1, true);
            if (this.IIIl11lll1III11lII1ll1I1 == null) {
               if (var1 - this.lIl111I11111l1II11I1lllII1111 > 6000L) {
                  this.log(this.llllII1l11IIl.isEmpty() ? "Не найден сундук 'склад'" : "Все сундуки 'склад' забиты");
                  this.llI1111III1lIllll();
               }

               return;
            }
         }

         if (var1 - this.IIIlIIll11I1II >= 70L) {
            this.IllIl11l111Il11IlI1Il(this.IIIl11lll1III11lII1ll1I1);
            this.IIIlIIll11I1II = var1;
         }
      }
   }

   private void l11l1111I1I11I1Il() {
      if (this.l111llIIlIlllllllIl1lI) {
         this.lIll1II1III1I1();
         this.l111llIIlIlllllllIl1lI = false;
      }
   }

   private void CloudManager(Vec3d var1) {
      IlIl1llIlI11IllI11IIIII11l111I.I1Il11IlI(var1);
   }

   private void II1Il11l111II11IIl(long var1, AutoZamok.II1Il11l111II11IIl var3, AutoZamok.II1Il11l111II11IIl var4, boolean var5) {
      if (this.ll1IIIl1lIIlII1l1lI1III1I11 == 1) {
         if (var5) {
            GC.options.jumpKey.setPressed(var1 - this.lllllll1lIII11l1III1 < 300L);
         }

         if (var1 - this.lllllll1lIII11l1III1 >= 1000L) {
            this.II1Il11l111II11IIl(var3);
         }
      } else if (this.ll1IIIl1lIIlII1l1lI1III1I11 == -1) {
         if (var1 >= this.I1I1l11l1IlII1III11Ill1I1l1 && var1 - this.llIIlI1Il1lIl >= 4000L) {
            this.II1Il11l111II11IIl(var4);
         }
      } else {
         if (var1 - this.llII1l111lIII11II1lI1I > (this.lI11llIIIlIlIl1I1 ? 12000L : 8000L)) {
            this.II1Il11l111II11IIl(var4);
         }
      }
   }

   private void ClientTickEvent(long var1) {
      if (!(GC.player.getEntityPos().squaredDistanceTo(Vec3d.ofCenter(l1IIll1l1lIlI1llIIlI)) <= 9.0)
         && (var1 - this.lIl111I11111l1II11I1lllII1111 <= 2000L || this.II1ll11lIl1l1I1ll1lllI1l(var1) == null)
         && var1 - this.lIl111I11111l1II11I1lllII1111 <= 20000L) {
         if (var1 - this.lIl111I11111l1II11I1lllII1111 > 1000L) {
            this.l1lll11l1l(l1IIll1l1lIlI1llIIlI, var1);
         }
      } else {
         this.PreRenderTickEvent(var1);
      }
   }

   private void I1II11IlIl1Il1II(long var1) {
      this.ll1111lllIIlIIIIl1I1I1();
      this.llIlII111l1l1111lIllII1 = var1;
      if (++this.II1lIlIlIII1ll11l1111I1I1I >= IllI111l1lIIl11IIIl1Il.length) {
         this.II1lIlIlIII1ll11l1111I1I1I = 0;
         this.l11l1111IlI1l11IIl11111ll1ll = true;
         this.EventDirection(var1);
      }
   }

   private boolean RenderTickEvent(long var1) {
      int var3 = this.lIll1Il1lll111l11l1I1llllI(this::II1l11Il1I1I);
      if (var3 == -1) {
         return false;
      } else if (var3 <= 8) {
         this.Il1II1lIlll11II1111II1(var3);
         return true;
      } else {
         this.l1IIl11lI(var3, var1);
         return false;
      }
   }

   private boolean I1Illl111l11Illl1Il111(long var1) {
      this.ll1111lllIIlIIIIl1I1I1();
      Vec3d var3 = GC.player.getVelocity();
      return Math.abs(var3.x) < 0.05 && Math.abs(var3.z) < 0.05 || var1 - this.lIl111I11111l1II11I1lllII1111 > 2000L;
   }

   private boolean IlllI1l1llII1II1II1llllII1I1l(BlockPos var1) {
      return GC.world.getBlockState(var1).getBlock() instanceof ShulkerBoxBlock;
   }

   private void I11lll1ll1lIlIl1Il1I1I() {
      if (this.l1Il1l11l) {
         this.l1Il1l11l = false;
         IlIl1llIlI11IllI11IIIII11l111I.IllII11lII1I1ll1ll1l1II1Ill();
      }
   }

   private BlockPos II1ll11lIl1l1I1ll1lllI1l(long var1) {
      if (var1 - this.l11I11I1Il1llll1II1lll1Il1lll >= 200L) {
         this.l11I11I1Il1llll1II1lll1Il1lll = var1;
         this.I1l1ll11l1l111lI.values().removeIf(var2 -> var1 - var2 > 60000L);
         this.IIIl1lI1l11I111Il1lI1ll1II1I = this.lIllIIlllI();
      }

      return this.IIIl1lI1l11I111Il1lI1ll1II1I;
   }

   private void I11IIl11I11Il() {
      if (this.III1Il11l111) {
         GC.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(Action.ABORT_DESTROY_BLOCK, this.lII1lIllll1lI, Direction.DOWN));
         GC.world.setBlockBreakingInfo(GC.player.getId(), this.lII1lIllll1lI, -1);
         this.III1Il11l111 = false;
      }
   }

   private void log(String var1) {
      I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("AutoZamok: " + var1);
   }

   private boolean l111I1llII1l() {
      int var1 = 2;
      if (!GC.player.hasStatusEffect(StatusEffects.INVISIBILITY)) {
         var1++;
      }

      return this.IIl1IlII1III1IIl1IIl(this::Render2DEvent) >= var1;
   }

   private boolean llI11l1I11ll1IIl1lII11Il1II() {
      return switch (this.IIl1IIl1ll11Il11I11lIIIIIIll11) {
         case Ill11llI1ll1l1111, l1I1I1Illl, IlI11l1lIIlllIII1, llIlIl111l11l1lI1III1IIllll1, IIIIIl11II1llII11I, lllI1II1I1IllI1l, I11llIllI1I1I1l111llI1IIl1, lI1111l1I1lI11I1Il1III11III, Illl11llI1l1llIIlI1l1I11llIl, I1I1Il1lI11I11I1l, IIIll1III1l11III11lllI, lllIIIllll11I -> true;
         default -> false;
      };
   }

   private int II1Il11l111II11IIl(SignBlockEntity var1, String[] var2) {
      StringBuilder var3 = new StringBuilder();

      for (int var4 = 0; var4 < 4; var4++) {
         var3.append(var1.getFrontText().getMessage(var4, false).getString()).append(' ');
         var3.append(var1.getBackText().getMessage(var4, false).getString()).append(' ');
      }

      String var13 = var3.toString().toLowerCase(Locale.ROOT);

      for (String var8 : var2) {
         int var9 = var13.indexOf(var8);
         if (var9 != -1) {
            int var10 = var9 + var8.length();

            while (var10 < var13.length() && !Character.isDigit(var13.charAt(var10)) && !Character.isLetter(var13.charAt(var10))) {
               var10++;
            }

            int var11 = 0;
            boolean var12 = false;

            while (var10 < var13.length() && Character.isDigit(var13.charAt(var10))) {
               var11 = var11 * 10 + (var13.charAt(var10) - '0');
               var12 = true;
               var10++;
            }

            return var12 ? var11 : 1;
         }
      }

      return -1;
   }

   private static long l1l1II11lllll(String var0) {
      long var1 = 0L;
      boolean var3 = false;

      for (int var4 = 0; var4 < var0.length(); var4++) {
         char var5 = var0.charAt(var4);
         if (var5 >= '0' && var5 <= '9') {
            var1 = var1 * 10L + (var5 - '0');
            var3 = true;
         } else if (var3) {
            break;
         }
      }

      return var3 ? var1 : 0L;
   }

   private void IIIl1ll1l1Il1II11Ill1Il1l1I() {
      if (this.IlI1lIll111I1IIlIlIll1IIlIl1II != null) {
         this.IlI1lIll111I1IIlIlIll1IIlIl1II = null;
         IlIl1llIlI11IllI11IIIII11l111I.IllII11lII1I1ll1ll1l1II1Ill();
         GC.options.jumpKey.setPressed(false);
      }
   }

   private boolean II1l11Il1I1I(ItemStack var1) {
      return var1 != null && !var1.isEmpty() && Registries.ITEM.getId(var1.getItem()).getPath().contains("pickaxe");
   }

   private boolean I11111lIlI11II1IlI1II1ll11I() {
      Box var1 = GC.player.getBoundingBox().expand(0.05);

      for (BlockPos var3 : BlockPos.iterate(
         MathHelper.floor(var1.minX),
         MathHelper.floor(var1.minY),
         MathHelper.floor(var1.minZ),
         MathHelper.floor(var1.maxX),
         MathHelper.floor(var1.maxY),
         MathHelper.floor(var1.maxZ)
      )) {
         if (GC.world.getBlockState(var3).getBlock() == Blocks.COBWEB) {
            return true;
         }
      }

      return false;
   }

   private void II1l11Il1I1I(long var1, PlayerEntity var3) {
   }

   private boolean IlllI1llllII1II111IlI(long var1) {
      if (!this.II11lllI11I1llIIIl11IIIl11l() || this.l111llIIlIlllllllIl1lI) {
         this.I1l1lIl1IlIllI();
         return false;
      }

      if (!this.l1Ill11l1I11l1lI && !this.I1l1Il1l1II()) {
         return false;
      }

      if (!this.l1Ill11l1I11l1lI || (this.I1l1Il1l1II() || GC.player.isUsingItem()) && var1 - this.llllII11lI1I1lIlIIl1I <= 8000L) {
         int var3 = this.lIll1Il1lll111l11l1I1llllI(this::Render2DEvent);
         if (var3 == -1) {
            this.I1l1lIl1IlIllI();
            return false;
         }

         if (!this.l1Ill11l1I11l1lI) {
            this.l1Ill11l1I11l1lI = true;
            this.llllII11lI1I1lIlIIl1I = var1;
            this.log("Обновляю невидимость");
         }

         this.ll1111lllIIlIIIIl1I1I1();
         if (var3 > 8) {
            this.l1IIl11lI(var3, var1);
            return true;
         } else {
            this.Il1II1lIlll11II1111II1(var3);
            this.lIlIlI1111IllI1lII11Il1l1I1();
            return true;
         }
      } else {
         this.I1l1lIl1IlIllI();
         return false;
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null && GC.world != null && GC.getNetworkHandler() != null && GC.interactionManager != null) {
         long var2 = System.currentTimeMillis();
         if (this.IIl1IIl1ll11Il11I11lIIIIIIll11 != AutoZamok.II1Il11l111II11IIl.l11Il1II1l1l111lI111Il1I
            && !this.l111llIIlIlllllllIl1lI
            && !this.l1Ill11l1I11l1lI) {
            this.lIll1II1III1I1();
         }

         if (this.III1Il11l111 && this.IIl1IIl1ll11Il11I11lIIIIIIll11 != AutoZamok.II1Il11l111II11IIl.I11llIllI1I1I1l111llI1IIl1) {
            this.I11IIl11I11Il();
         }

         if (this.l1Il1l11l
            && this.IIl1IIl1ll11Il11I11lIIIIIIll11 != AutoZamok.II1Il11l111II11IIl.lI1111l1I1lI11I1Il1III11III
            && this.IIl1IIl1ll11Il11I11lIIIIIIll11 != AutoZamok.II1Il11l111II11IIl.Illl11llI1l1llIIlI1l1I11llIl) {
            this.I11lll1ll1lIlIl1Il1I1I();
         }

         if (this.ll11I11l11I1IlllI1I1()) {
            this.l11l1111I1I11I1Il();
            this.I1l1lIl1IlIllI();
            if (var2 - this.l1lII1l1I1IIlIIIlIl >= 1000L) {
               this.l1lII1l1I1IIlIIIlIl = var2;
               GC.player.requestRespawn();
               if (GC.currentScreen instanceof DeathScreen) {
                  GC.setScreen(null);
               }
            }

            if (this.IIl1IIl1ll11Il11I11lIIIIIIll11 != AutoZamok.II1Il11l111II11IIl.Ill11llI1ll1l1111
               && this.IIl1IIl1ll11Il11I11lIIIIIIll11 != AutoZamok.II1Il11l111II11IIl.l1I1I1Illl) {
               this.log("Смерть — возвращаемся за снаряжением");
               this.ll1111lllIIlIIIIl1I1I1();
               this.II1Il11l111II11IIl(AutoZamok.II1Il11l111II11IIl.Ill11llI1ll1l1111);
            }
         } else {
            float var4 = GC.player.getHealth();
            if (this.lIllllI1IlI1l11III1IIl > 0.0F && var4 < this.lIllllI1IlI1l11III1IIl - 0.01F && this.llI11l1I11ll1IIl1lII11Il1II()) {
               PlayerEntity var5 = this.IlII1lII1lIIIll(12.0);
               if (var5 != null) {
                  this.lIllllI1IlI1l11III1IIl = var4;
                  this.II1Il11l111II11IIl(var2, var5);
                  return;
               }
            }

            this.lIllllI1IlI1l11III1IIl = var4;
            if (!this.IlllI1llllII1II111IlI(var2) && !this.ll1I1II1Il(var2)) {
               this.I1111ll1Il1lll1II1l1I1llll1l11();
               if (this.lll1IIll1Il1lIIIIIllI11I1l1l1(var2)) {
                  this.ll11lIl1I1IIl1I1I11llI = var2;
               } else {
                  this.AttackEntityEvent(var2);
                  switch (this.IIl1IIl1ll11Il11I11lIIIIIIll11) {
                     case Ill11llI1ll1l1111:
                        if (this.I1Illl111l11Illl1Il111(var2) && this.l1IIl11lI(var2, "home sklad")) {
                           this.log("/home sklad");
                           this.II1Il11l111II11IIl(AutoZamok.II1Il11l111II11IIl.l1I1I1Illl);
                        }
                        break;
                     case l1I1I1Illl:
                        this.II1Il11l111II11IIl(
                           var2, AutoZamok.II1Il11l111II11IIl.llIl1lll1111Ill11l1IlIIlI11, AutoZamok.II1Il11l111II11IIl.Ill11llI1ll1l1111, true
                        );
                        break;
                     case llIl1lll1111Ill11l1IlIIlI11:
                        this.II1Il11l111II11IIl(var2, I1II1I1IlIIIlll11II, AutoZamok.II1Il11l111II11IIl.l1llI11111I11lII11I1lIII1111, true);
                        break;
                     case l1llI11111I11lII11I1lIII1111:
                        this.II1Il11l111II11IIl(var2, I1Il1II1llIl1I1IIlIlllI1ll1l1, AutoZamok.II1Il11l111II11IIl.l11Il1II1l1l111lI111Il1I, false);
                        break;
                     case l11Il1II1l1l111lI111Il1I:
                        this.I1I11lIII111lIll1(var2);
                        break;
                     case IlI11l1lIIlllIII1:
                        this.closeScreen();
                        if (this.I1Illl111l11Illl1Il111(var2) && this.l1IIl11lI(var2, "home zamok")) {
                           this.log("/home zamok");
                           this.II1Il11l111II11IIl(AutoZamok.II1Il11l111II11IIl.llIlIl111l11l1lI1III1IIllll1);
                        }
                        break;
                     case llIlIl111l11l1lI1III1IIllll1:
                        this.II1Il11l111II11IIl(var2, AutoZamok.II1Il11l111II11IIl.IIIIIl11II1llII11I, AutoZamok.II1Il11l111II11IIl.IlI11l1lIIlllIII1, false);
                        break;
                     case IIIIIl11II1llII11I:
                        this.ClientTickEvent(var2);
                        break;
                     case lllI1II1I1IllI1l:
                        this.l1llIlll1IIIIll11l1l11lII(var2);
                        break;
                     case I11llIllI1I1I1l111llI1IIl1:
                        this.IllI1IIIllIll111l(var2);
                        break;
                     case lI1111l1I1lI11I1Il1III11III:
                        this.PlayerInputEvent(var2);
                        break;
                     case Illl11llI1l1llIIlI1l1I11llIl:
                        this.IIl111l1IIl11I1IIII11(var2);
                        break;
                     case I1I1Il1lI11I11I1l:
                        this.EventEntityHitBox(var2);
                        break;
                     case IIIll1III1l11III11lllI:
                        GC.interactionManager.cancelBlockBreaking();
                        if (this.I1Illl111l11Illl1Il111(var2) && this.l1IIl11lI(var2, "home sklad")) {
                           this.log("/home sklad (сдача)");
                           this.II1Il11l111II11IIl(AutoZamok.II1Il11l111II11IIl.lllIIIllll11I);
                        }
                        break;
                     case lllIIIllll11I:
                        this.II1Il11l111II11IIl(var2, AutoZamok.II1Il11l111II11IIl.Il1lIlI1IIl, AutoZamok.II1Il11l111II11IIl.IIIll1III1l11III11lllI, true);
                        break;
                     case Il1lIlI1IIl:
                        this.l11Il1I1IIl1lll111l1111lllIIl(var2);
                  }

                  if (this.lIIl1IlIl1II()) {
                     this.Il11lIll1lIl1l1IIll(var2);
                  }
               }
            } else {
               this.ll11lIl1I1IIl1I1I11llI = var2;
            }
         }
      }
   }

   private void IllI1l1l1(BlockPos var1, long var2) {
      this.llllII1l11IIl.put(var1, var2);
      BlockState var4 = GC.world.getBlockState(var1);
      if (var4.getBlock() instanceof ChestBlock && var4.get(ChestBlock.CHEST_TYPE) != ChestType.SINGLE) {
         this.llllII1l11IIl.put(var1.offset(ChestBlock.getFacing(var4)), var2);
      }
   }

   private static boolean II1IIIII1ll1IIIl1lI1l1IIlI1I(BlockPos var0) {
      for (double[] var4 : IllI111l1lIIl11IIIl1Il) {
         if (var0.getSquaredDistance(var4[0], var4[1], var4[2]) <= 144.0) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();
         this.II1Il11l111II11IIl(AutoZamok.II1Il11l111II11IIl.Ill11llI1ll1l1111);
         this.llIIlI1Il1lIl = 0L;
         this.I1I1l11l1IlII1III11Ill1I1l1 = 0L;
         this.lIllllI1IlI1l11III1IIl = 0.0F;
         this.llI11I1IIIlllIlIIll1Ill111 = false;
         this.l111llIIlIlllllllIl1lI = false;
         this.l1Ill11l1I11l1lI = false;
         this.II1ll1III1I = 0;
         this.I1l11II1l1 = null;
         this.l11I1l1I11IIl1lI11l11 = null;
         this.I111I1I1IlIIl1I1IlllIIl1l = null;
         this.llllII1l11IIl.clear();
         this.IIIl11I1I11Il11lIl11I11I11();
         IlIl1llIlI11IllI11IIIII11l111I.llII1lI1I1l(true);
      } else {
         throw new IllegalStateException();
      }
   }

   private RotationRecorder.lIIIlI1III1 I111lIlIIll1III1IIII1() {
      return null;
   }

   private void II1Il11l111II11IIl(int var1, int var2, long var3) {
      BlockPos var5 = new BlockPos(var1, 0, var2);
      if (!var5.equals(this.ll1l11l1IllIlll) || !this.lIIl11lIl11l1l1lI11I1111I11() && var3 - this.l11lIIlI1lIl111ll1 >= 6000L) {
         this.IIIl11I1I11Il11lIl11I11I11();
         BaritoneAPI.getProvider().getPrimaryBaritone().getCustomGoalProcess().setGoalAndPath(new GoalXZ(var1, var2));
         this.ll1l11l1IllIlll = var5;
         this.l11lIIlI1lIl111ll1 = var3;
      }
   }

   private void AttackEntityEvent(long var1) {
      boolean var3 = this.IIl1IIl1ll11Il11I11lIIIIIIll11 == AutoZamok.II1Il11l111II11IIl.IIIIIl11II1llII11I
         || this.IIl1IIl1ll11Il11I11lIIIIIIll11 == AutoZamok.II1Il11l111II11IIl.lllI1II1I1IllI1l
         || this.IIl1IIl1ll11Il11I11lIIIIIIll11 == AutoZamok.II1Il11l111II11IIl.Illl11llI1l1llIIlI1l1I11llIl;
      Vec3d var4 = GC.player.getEntityPos();
      if (var3 && this.I1l11II1l1 != null && !(var4.squaredDistanceTo(this.I1l11II1l1) > 0.25)) {
         if (var1 - this.ll11lIl1I1IIl1I1I11llI > 20000L) {
            this.log("Застрял — повторяю заход на замок");
            if (this.llIl1l1llI1lIlI != null) {
               this.I1l1ll11l1l111lI.put(this.llIl1l1llI1lIlI, var1);
               this.llIl1l1llI1lIlI = null;
            }

            this.I1l11II1l1 = null;
            this.ll11lIl1I1IIl1I1I11llI = var1;
            this.ll1111lllIIlIIIIl1I1I1();
            this.II1Il11l111II11IIl(
               this.IIl1IIl1ll11Il11I11lIIIIIIll11 == AutoZamok.II1Il11l111II11IIl.Illl11llI1l1llIIlI1l1I11llIl
                  ? AutoZamok.II1Il11l111II11IIl.IIIll1III1l11III11lllI
                  : AutoZamok.II1Il11l111II11IIl.IlI11l1lIIlllIII1
            );
         }
      } else {
         this.I1l11II1l1 = var4;
         this.ll11lIl1I1IIl1I1I11llI = var1;
      }
   }

   private void l1lll11l1l(BlockPos var1, long var2) {
      if (!var1.equals(this.ll1l11l1IllIlll) || !this.lIIl11lIl11l1l1lI11I1111I11() && var2 - this.l11lIIlI1lIl111ll1 >= 6000L) {
         this.IIIl11I1I11Il11lIl11I11I11();
         BaritoneAPI.getProvider().getPrimaryBaritone().getCustomGoalProcess().setGoalAndPath(new GoalNear(var1, 2));
         this.ll1l11l1IllIlll = var1;
         this.l11lIIlI1lIl111ll1 = var2;
      }
   }

   @EventTarget
   public void onChatReceive(ChatReceiveEvent var1) {
      if (var1.I1I1111111I1l1lIll11() != null && this.l1IIlIIIIlllIl()) {
         String var2 = var1.I1I1111111I1l1lIll11().getString().toLowerCase(Locale.ROOT);
         long var3 = System.currentTimeMillis();
         if (!var2.contains("времени до следующей телепортаци") && (!var2.contains("ошибк") || !var2.contains("телепортаци"))) {
            if (!var2.contains("не двигайтесь") && !var2.contains("начнется через") && !var2.contains("начнётся через")) {
               if (var2.contains("телепортирование") || var2.contains("вы телепортированы")) {
                  this.ll1IIIl1lIIlII1l1lI1III1I11 = 1;
                  this.lllllll1lIII11l1III1 = var3;
               }
            } else {
               this.lI11llIIIlIlIl1I1 = true;
            }
         } else {
            long var5 = l1l1II11lllll(var2);
            this.I1I1l11l1IlII1III11Ill1I1l1 = var3 + (var5 > 0L ? var5 * 1000L : 1500L) + 700L;
            this.ll1IIIl1lIIlII1l1lI1III1I11 = -1;
            this.lllllll1lIII11l1III1 = var3;
         }
      }
   }

   private void Il1II1lIlll11II1111II1(int var1) {
      if (var1 >= 0 && var1 <= 8 && GC.player.getInventory().getSelectedSlot() != var1) {
         GC.player.getInventory().setSelectedSlot(var1);
         GC.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(var1));
      }
   }

   private boolean II1llll1l111l11l11Illl1IIlIll() {
      return this.lIll1Il1lll111l11l1I1llllI(this::II1l11Il1I1I) != -1;
   }

   private void lIll1II1III1I1() {
      if (GC.options != null) {
         GC.options.useKey.setPressed(false);
         GC.options.sneakKey.setPressed(false);
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         super.onDisable();
         IlIl1llIlI11IllI11IIIII11l111I.llII1lI1I1l(false);
         this.ll1111lllIIlIIIIl1I1I1();
         this.II1lllllII11IIlIlII1l11I1l1I1();
         this.l11l1111I1I11I1Il();
         this.I1l1lIl1IlIllI();
         this.lIll1II1III1I1();
         if (GC.options != null) {
            GC.options.jumpKey.setPressed(false);
            if (this.llI11I1IIIlllIlIIll1Ill111) {
               GC.options.sprintKey.setPressed(false);
               this.llI11I1IIIlllIlIIll1Ill111 = false;
            }
         }

         if (GC.getNetworkHandler() != null) {
            this.I11IIl11I11Il();
         }

         this.III1Il11l111 = false;
         this.I11lll1ll1lIlIl1Il1I1I();
         this.IIIl1ll1l1Il1II11Ill1Il1l1I();
         this.IIIl11lll1III11lII1ll1I1 = null;
         this.l1Il1llII1I = null;
         this.l1lI1lIl1I111l1I111IIIIlIll = null;
         this.llIl1l1llI1lIlI = null;
         this.I1l1ll11l1l111lI.clear();
         this.llllII1l11IIl.clear();
         this.l11I1l1I11IIl1lI11l11 = null;
         this.I111I1I1IlIIl1I1IlllIIl1l = null;
      } else {
         throw new IllegalStateException();
      }
   }

   private void lI11IlI111lllI1IIl1III1II() {
      ThreadLocalRandom var1 = ThreadLocalRandom.current();
      this.I1IlI1I1lI1III11I11111l1I11I = var1.nextDouble(-0.18, 0.18);
      this.lI1I1lII1IIlIII111ll1lI1 = var1.nextDouble(-0.18, 0.18);
      this.III111IIIIlIIlIl1II1lIl1 = var1.nextDouble(-0.18, 0.18);
   }

   private void IllI1l1l1(long var1, boolean var3) {
      this.I11lll1ll1lIlIl1Il1I1I();
      if ((!var3 || this.II1ll1III1I < (int)this.boxesPerTrip.IlIIl1IIl1IlI1IIl1Il1())
         && !this.l11l11lI1Ill1l11III1lI11ll()
         && !this.Il11Ill1I11l11III1l11Il1I()) {
         this.llIlII111l1l1111lIllII1 = var1;
         this.llIl1l1llI1lIlI = null;
         this.II1Il11l111II11IIl(AutoZamok.II1Il11l111II11IIl.lllI1II1I1IllI1l);
      } else {
         this.IlI11I1Il11(var1);
      }
   }

   private void PlayerInputEvent(long var1) {
      this.ll1111lllIIlIIIIl1I1I1();
      boolean var3 = this.IIl1IlII1III1IIl1IIl(this::l1lI1l1111II111I11l) > this.lIl1Il1l || this.IIl1IlII1III1IIl1IIl(null) > this.llI1l1l1IlIl;
      if (var3) {
         this.II1ll1III1I++;
         this.log("Бокс выбит (" + this.II1ll1III1I + "/" + (int)this.boxesPerTrip.IlIIl1IIl1IlI1IIl1Il1() + ")");
         this.IllI1l1l1(var1, true);
      } else if (var1 - this.lIl111I11111l1II11I1lllII1111 >= 3500L) {
         this.log("Бокс достался не нам, продолжаю обход");
         this.IllI1l1l1(var1, false);
      } else if (this.l1lI1lIl1I111l1I111IIIIlIll != null) {
         double var4 = this.l1lI1lIl1I111l1I111IIIIlIll.x - GC.player.getX();
         double var6 = this.l1lI1lIl1I111l1I111IIIIlIll.z - GC.player.getZ();
         if (var4 * var4 + var6 * var6 > 0.64) {
            this.l1Il1l11l = true;
            IlIl1llIlI11IllI11IIIII11l111I.IIIl1lIl1I1111llIlI1IIlIlI(this.l1lI1lIl1I111l1I111IIIIlIll);
         } else {
            this.I11lll1ll1lIlIl1Il1I1I();
         }
      }
   }

   private BlockPos lIllIIlllI() {
      byte var1 = 3;
      double var2 = var1 * 1.7321 + 1.0;
      Vec3d var4 = GC.player.getEyePos();
      Mutable var5 = new Mutable();
      BlockPos var6 = null;
      double var7 = Double.MAX_VALUE;

      for (double[] var12 : IllI111l1lIIl11IIIl1Il) {
         double var13 = Math.sqrt(var4.squaredDistanceTo(var12[0], var12[1], var12[2])) - var2;
         if (!(var13 > 0.0) || !(var13 * var13 >= var7)) {
            int var15 = MathHelper.floor(var12[0]);
            int var16 = MathHelper.floor(var12[1]);
            int var17 = MathHelper.floor(var12[2]);

            for (int var18 = -var1; var18 <= var1; var18++) {
               for (int var19 = -var1; var19 <= var1; var19++) {
                  for (int var20 = -var1; var20 <= var1; var20++) {
                     var5.set(var15 + var18, var16 + var19, var17 + var20);
                     if (GC.world.getBlockState(var5).getBlock() instanceof ShulkerBoxBlock && !this.I1l1ll11l1l111lI.containsKey(var5)) {
                        double var21 = var4.squaredDistanceTo(var5.getX() + 0.5, var5.getY() + 0.5, var5.getZ() + 0.5);
                        if (var21 < var7) {
                           var7 = var21;
                           var6 = var5.toImmutable();
                        }
                     }
                  }
               }
            }
         }
      }

      return var6;
   }

   private void II1Il11l111II11IIl(long var1, PlayerEntity var3) {
      this.l11l1111I1I11I1Il();
      this.I1l1lIl1IlIllI();
      this.I11IIl11I11Il();
      if (GC.options != null) {
         GC.options.jumpKey.setPressed(false);
      }

      this.l11I1l1I11IIl1lI11l11 = null;
      this.CaptchaLogger(var3);
      if (this.IIl1IIl1ll11Il11I11lIIIIIIll11 != AutoZamok.II1Il11l111II11IIl.I1I1Il1lI11I11I1l) {
         this.log("Получил урон от игрока — убегаю");
         this.II1Il11l111II11IIl(AutoZamok.II1Il11l111II11IIl.I1I1Il1lI11I11I1l);
      } else {
         this.lIl111I11111l1II11I1lllII1111 = var1;
      }
   }

   private void llI1111III1lIllll() {
      this.closeScreen();
      this.II1ll1III1I = 0;
      this.I1l1ll11l1l111lI.clear();
      this.II1Il11l111II11IIl(AutoZamok.II1Il11l111II11IIl.llIl1lll1111Ill11l1IlIIlI11);
   }

   private void II1Il11l111II11IIl(long var1, String[] var3, AutoZamok.II1Il11l111II11IIl var4, boolean var5) {
      if (var5 ? !this.l111I1llII1l() : !this.II1llll1l111l11l11Illl1IIlIll()) {
         if (!(GC.player.currentScreenHandler instanceof GenericContainerScreenHandler var7)) {
            if (this.IIIl11lll1III11lII1ll1I1 == null) {
               this.IIIl11lll1III11lII1ll1I1 = this.II1Il11l111II11IIl(var3, var1, false);
               if (this.IIIl11lll1III11lII1ll1I1 == null) {
                  if (var1 - this.lIl111I11111l1II11I1lllII1111 > 6000L) {
                     this.log("Не найден сундук с табличкой " + var3[0]);
                     this.II1Il11l111II11IIl(var4);
                  }

                  return;
               }
            }

            if (var1 - this.IIIlIIll11I1II >= 70L) {
               this.IllIl11l111Il11IlI1Il(this.IIIl11lll1III11lII1ll1I1);
               this.IIIlIIll11I1II = var1;
            }
         } else if (var1 - this.IIIlIIll11I1II >= 70L) {
            Slot var8 = this.II1Il11l111II11IIl(var7, var5 ? this::Render2DEvent : this::II1l11Il1I1I);
            if (var8 != null) {
               GC.interactionManager.clickSlot(var7.syncId, var8.id, 0, SlotActionType.QUICK_MOVE, GC.player);
               this.IIIlIIll11I1II = var1;
               this.log("Взял предмет из сундука " + var3[0]);
               if (var5 && !this.l111I1llII1l() && !this.l11l11lI1Ill1l11III1lI11ll()) {
                  return;
               }
            } else if (!var5 || this.IIl1IlII1III1IIl1IIl(this::Render2DEvent) == 0) {
               var8 = this.II1Il11l111II11IIl(var7, var0 -> true);
               if (var8 != null) {
                  GC.interactionManager.clickSlot(var7.syncId, var8.id, 0, SlotActionType.QUICK_MOVE, GC.player);
                  this.IIIlIIll11I1II = var1;
                  this.log("Взял предмет из сундука " + var3[0]);
               }
            }

            this.closeScreen();
            this.II1Il11l111II11IIl(var4);
         }
      } else {
         this.closeScreen();
         this.II1Il11l111II11IIl(var4);
      }
   }

   private BlockPos I111lIlIIll1III1IIII1(BlockPos var1) {
      BlockState var2 = GC.world.getBlockState(var1);
      if (var2.getBlock() instanceof WallSignBlock) {
         BlockPos var3 = var1.offset(((Direction)var2.get(WallSignBlock.FACING)).getOpposite());
         if (GC.world.getBlockState(var3).getBlock() instanceof ChestBlock) {
            return var3;
         }
      } else if (var2.getBlock() instanceof SignBlock) {
         BlockPos var9 = var1.down();
         if (GC.world.getBlockState(var9).getBlock() instanceof ChestBlock) {
            return var9;
         }
      }

      if (var2.getBlock() instanceof ChestBlock) {
         return var1.toImmutable();
      }

      for (Direction var6 : Direction.values()) {
         BlockPos var7 = var1.offset(var6);
         if (GC.world.getBlockState(var7).getBlock() instanceof ChestBlock) {
            return var7;
         }

         BlockPos var8 = var7.down();
         if (GC.world.getBlockState(var8).getBlock() instanceof ChestBlock) {
            return var8;
         }
      }

      return null;
   }

   private void l1l1II1IIl1llIIIlIlIlll1lII1I() {
      ThreadLocalRandom var1 = ThreadLocalRandom.current();
      double var2 = -1.0;

      for (int var4 = 0; var4 < 8; var4++) {
         double var5 = var1.nextDouble(Math.PI * 2);
         double var7 = l1IIll1l1lIlI1llIIlI.getX() + 0.5 + Math.cos(var5) * 35.0;
         double var9 = l1IIll1l1lIlI1llIIlI.getZ() + 0.5 + Math.sin(var5) * 35.0;
         double var11 = Double.MAX_VALUE;

         for (double[] var16 : IllI111l1lIIl11IIIl1Il) {
            double var17 = var7 - var16[0];
            double var19 = var9 - var16[2];
            var11 = Math.min(var11, var17 * var17 + var19 * var19);
         }

         if (var11 > var2) {
            var2 = var11;
            this.llIl1llIII1ll1 = MathHelper.floor(var7);
            this.I1I1IIllII1lllI1I11ll1 = MathHelper.floor(var9);
         }
      }

      this.lIllIIIII1IllIll1lIIl1lIlll = true;
   }

   enum II1Il11l111II11IIl {
      Ill11llI1ll1l1111,
      l1I1I1Illl,
      llIl1lll1111Ill11l1IlIIlI11,
      l1llI11111I11lII11I1lIII1111,
      l11Il1II1l1l111lI111Il1I,
      IlI11l1lIIlllIII1,
      llIlIl111l11l1lI1III1IIllll1,
      IIIIIl11II1llII11I,
      lllI1II1I1IllI1l,
      I11llIllI1I1I1l111llI1IIl1,
      lI1111l1I1lI11I1Il1III11III,
      Illl11llI1l1llIIlI1l1I11llIl,
      I1I1Il1lI11I11I1l,
      IIIll1III1l11III11lllI,
      lllIIIllll11I,
      Il1lIlI1IIl;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
