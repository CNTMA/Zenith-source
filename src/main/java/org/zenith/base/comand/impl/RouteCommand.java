package org.zenith.base.comand.impl;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.command.CommandSource;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.Rotation;
import org.zenith.PlayerTickEvent;
import org.zenith.ll11lIllIlI1IlI1I111111IlIlIll;
import org.zenith.PlayerInputEvent;
import org.zenith.base.comand.api.CommandAbstract;

public final class RouteCommand extends CommandAbstract {
   private static final int STUCK_TICKS_BEFORE_REPATH = 40;
   private static final float MAX_YAW_STEP = 35.0F;
   private static final float MOVE_YAW_TOLERANCE = 55.0F;
   private ll11lIllIlI1IlI1I111111IlIlIll.lIIl11l111lIIl1ll route;
   private BlockPos destination;
   private BlockPos nextBlock;
   private Vec3d lastPosition;
   private int stuckTicks;
   private static final int __avt = 23070;

   private ll11lIllIlI1IlI1I111111IlIlIll.lIIl11l111lIIl1ll findRoute(ClientPlayerEntity var1, BlockPos var2) {
      return ll11lIllIlI1IlI1I111111IlIlIll.MojangApi(var1.getBlockPos(), var2).orElse(null);
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (this.route != null) {
         ClientPlayerEntity var2 = GC.player;
         if (var2 != null && GC.world != null && this.destination != null) {
            this.nextBlock = this.route.I1lll11Il1l1lIllIll(var2.getEntityPos());
            if (this.nextBlock == null) {
               this.stop();
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Маршрут завершён");
            } else {
               this.rotateTo(var2, this.nextBlock);
               this.updateStuckState(var2);
            }
         } else {
            this.stop();
         }
      }
   }

   private void updateStuckState(ClientPlayerEntity var1) {
      Vec3d var2 = var1.getEntityPos();
      if (this.lastPosition != null && var2.squaredDistanceTo(this.lastPosition) < 4.0E-4) {
         this.stuckTicks++;
      } else {
         this.stuckTicks = 0;
      }

      this.lastPosition = var2;
      if (this.stuckTicks >= 40 && var1.isOnGround()) {
         ll11lIllIlI1IlI1I111111IlIlIll.lIIl11l111lIIl1ll var3 = this.findRoute(var1, this.destination);
         if (var3 == null) {
            this.stop();
            I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("Не удалось перестроить маршрут");
         } else {
            this.route = var3;
            this.nextBlock = null;
            this.stuckTicks = 0;
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Маршрут перестроен");
         }
      }
   }

   private float yawTo(ClientPlayerEntity var1, BlockPos var2) {
      Vec3d var3 = ll11lIllIlI1IlI1I111111IlIlIll.II1l11Il1I1I(var2);
      Vec3d var4 = new Vec3d(var3.x, var1.getEyeY(), var3.z);
      return Rotation.ItemFilter(var4, var1.getEyePos()).I1lIlI1lI11I1lIIII();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void start(BlockPos var1) {
      if (__avt == 23070) {
         if (GC.player != null && GC.world != null) {
            ClientPlayerEntity var2 = GC.player;
            ll11lIllIlI1IlI1I111111IlIlIll.lIIl11l111lIIl1ll var3 = this.findRoute(var2, var1);
            if (var3 == null) {
               this.stop();
               I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("Не удалось построить путь до " + var1.getX() + " " + var1.getY() + " " + var1.getZ());
            } else {
               this.route = var3;
               this.destination = var1.toImmutable();
               this.nextBlock = null;
               this.lastPosition = var2.getEntityPos();
               this.stuckTicks = 0;
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(
                  "Иду к " + var1.getX() + " " + var1.getY() + " " + var1.getZ() + " (" + this.route.I1l1lll1llll1IlI().size() + " блоков)"
               );
            }
         } else {
            I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("Сначала зайди в мир");
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onPlayerInput(PlayerInputEvent var1) {
      ClientPlayerEntity var2 = GC.player;
      if (this.route != null && this.nextBlock != null && var2 != null) {
         var1.IllIIll11lIIll1lIl111();
         float var3 = this.yawTo(var2, this.nextBlock);
         float var4 = Math.abs(MathHelper.wrapDegrees(var3 - var2.getYaw()));
         if (var4 <= 55.0F) {
            var1.IllI1l1l1(true);
         }

         int var5 = MathHelper.floor(var2.getY() + 0.01);
         boolean var6 = this.nextBlock.getY() > var5 || var2.horizontalCollision;
         var1.l1IIl11lI(var6);
      }
   }

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      if (__avt == 23070) {
         var1.executes(var0 -> {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Использование: .route <x> <y> <z> или .route stop");
            return 1;
         });
         var1.then(literal("stop").executes(var1x -> {
            this.stop();
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Маршрут остановлен");
            return 1;
         }));
         var1.then(
            arg("x", IntegerArgumentType.integer())
               .then(arg("y", IntegerArgumentType.integer()).then(arg("z", IntegerArgumentType.integer()).executes(var1x -> {
                  int var2 = IntegerArgumentType.getInteger(var1x, "x");
                  int var3 = IntegerArgumentType.getInteger(var1x, "y");
                  int var4 = IntegerArgumentType.getInteger(var1x, "z");
                  this.start(new BlockPos(var2, var3, var4));
                  return 1;
               })))
         );
      } else {
         throw new IllegalStateException();
      }
   }

   private void rotateTo(ClientPlayerEntity var1, BlockPos var2) {
      float var3 = this.yawTo(var1, var2);
      float var4 = MathHelper.wrapDegrees(var3 - var1.getYaw());
      var1.setYaw(var1.getYaw() + MathHelper.clamp(var4, -35.0F, 35.0F));
   }

   private void stop() {
      this.route = null;
      this.destination = null;
      this.nextBlock = null;
      this.lastPosition = null;
      this.stuckTicks = 0;
   }

   public RouteCommand() {
      super("route");
      EventManager.register(this);
   }
}
