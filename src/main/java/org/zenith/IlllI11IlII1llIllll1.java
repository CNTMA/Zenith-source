package org.zenith;

import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityAnimationS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.SubtitleS2CPacket;
import net.minecraft.network.packet.s2c.play.TitleS2CPacket;
import net.minecraft.network.packet.s2c.play.UpdateSelectedSlotS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.Vec3d;
import org.mozilla.javascript.Scriptable;
import org.zenith.client.modules.impl.combat.AutoMace;

final class IlllI11IlII1llIllll1 {
   private static final int __avt = 23070;

   private IlllI11IlII1llIllll1() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static Object II1Il11l111II11IIl(Scriptable var0, Packet<?> var1) {
      if (__avt == 23070) {
         org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var2 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0);
         MinecraftClient var3 = l1II1lIIlII.mc();
         switch (var1) {
            case EntityVelocityUpdateS2CPacket var6:
               Vec3d var30 = var6.getVelocity();
               var2.l1I1IlllIlI("entityId", (double)var6.getEntityId())
                  .l1I1IlllIlI("velocity", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var30.x, var30.y, var30.z));
               II1Il11l111II11IIl(var0, var2, var6.getEntityId());
               break;
            case HealthUpdateS2CPacket var7:
               var2.l1I1IlllIlI("health", (double)var7.getHealth())
                  .l1I1IlllIlI("food", (double)var7.getFood())
                  .l1I1IlllIlI("saturation", (double)var7.getSaturation());
               break;
            case EntityStatusS2CPacket var8:
               var2.l1I1IlllIlI("status", (double)var8.getStatus());
               if (var3.world != null) {
                  Entity var31 = var8.getEntity(var3.world);
                  if (var31 != null) {
                     var2.l1I1IlllIlI("entityId", (double)var31.getId()).l1I1IlllIlI("entity", l1II1lIIlII.II1Il11l111II11IIl(var0, var31));
                  }
               }
               break;
            case GameMessageS2CPacket var9:
               var2.l1I1IlllIlI("text", var9.content().getString()).l1I1IlllIlI("overlay", var9.overlay());
               break;
            case TitleS2CPacket var10:
               var2.l1I1IlllIlI("text", var10.text().getString());
               break;
            case SubtitleS2CPacket var11:
               var2.l1I1IlllIlI("text", var11.text().getString());
               break;
            case PlayerPositionLookS2CPacket var12:
               Vec3d var32 = var12.change().position();
               var2.l1I1IlllIlI("teleportId", (double)var12.teleportId())
                  .l1I1IlllIlI("x", var32.x)
                  .l1I1IlllIlI("y", var32.y)
                  .l1I1IlllIlI("z", var32.z)
                  .l1I1IlllIlI("yaw", (double)var12.change().yaw())
                  .l1I1IlllIlI("pitch", (double)var12.change().pitch());
               break;
            case UpdateSelectedSlotS2CPacket var13:
               var2.l1I1IlllIlI("slot", (double)var13.slot());
               break;
            case ScreenHandlerSlotUpdateS2CPacket var14:
               var2.l1I1IlllIlI("syncId", (double)var14.getSyncId())
                  .l1I1IlllIlI("slot", (double)var14.getSlot())
                  .l1I1IlllIlI("item", l1II1lIIlII.l1I1IlllIlI(var0, var14.getStack()));
               break;
            case OpenScreenS2CPacket var15:
               var2.l1I1IlllIlI("syncId", (double)var15.getSyncId()).l1I1IlllIlI("title", var15.getName().getString());
               break;
            case PlaySoundS2CPacket var16:
               var2.l1I1IlllIlI("sound", var16.getSound().getIdAsString())
                  .l1I1IlllIlI("x", var16.getX())
                  .l1I1IlllIlI("y", var16.getY())
                  .l1I1IlllIlI("z", var16.getZ())
                  .l1I1IlllIlI("volume", (double)var16.getVolume())
                  .l1I1IlllIlI("pitch", (double)var16.getPitch());
               break;
            case EntityAnimationS2CPacket var17:
               var2.l1I1IlllIlI("entityId", (double)var17.getEntityId()).l1I1IlllIlI("animation", (double)var17.getAnimationId());
               II1Il11l111II11IIl(var0, var2, var17.getEntityId());
               break;
            case BlockUpdateS2CPacket var18:
               var2.l1I1IlllIlI("x", (double)var18.getPos().getX())
                  .l1I1IlllIlI("y", (double)var18.getPos().getY())
                  .l1I1IlllIlI("z", (double)var18.getPos().getZ())
                  .l1I1IlllIlI("block", Registries.BLOCK.getId(var18.getState().getBlock()).toString());
               break;
            case ExplosionS2CPacket var19:
               Vec3d var33 = var19.center();
               var2.l1I1IlllIlI("x", var33.x).l1I1IlllIlI("y", var33.y).l1I1IlllIlI("z", var33.z).l1I1IlllIlI("radius", (double)var19.radius());
               var19.playerKnockback()
                  .ifPresent(var2x -> var2.l1I1IlllIlI("knockback", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var2x.x, var2x.y, var2x.z)));
               break;
            case PlayerMoveC2SPacket var20:
               ClientPlayerEntity var34 = var3.player;
               double var35 = var34 == null ? 0.0 : var34.getX();
               double var36 = var34 == null ? 0.0 : var34.getY();
               double var37 = var34 == null ? 0.0 : var34.getZ();
               float var28 = var34 == null ? 0.0F : var34.getYaw();
               float var29 = var34 == null ? 0.0F : var34.getPitch();
               var2.l1I1IlllIlI("x", var20.getX(var35))
                  .l1I1IlllIlI("y", var20.getY(var36))
                  .l1I1IlllIlI("z", var20.getZ(var37))
                  .l1I1IlllIlI("yaw", (double)var20.getYaw(var28))
                  .l1I1IlllIlI("pitch", (double)var20.getPitch(var29))
                  .l1I1IlllIlI("onGround", var20.isOnGround())
                  .l1I1IlllIlI("changesPosition", var20.changesPosition())
                  .l1I1IlllIlI("changesLook", var20.changesLook());
               break;
            case ClickSlotC2SPacket var21:
               var2.l1I1IlllIlI("syncId", (double)var21.syncId())
                  .l1I1IlllIlI("slot", (double)var21.slot())
                  .l1I1IlllIlI("button", (double)var21.button())
                  .l1I1IlllIlI("action", var21.actionType().name().toLowerCase(Locale.ROOT));
               break;
            case UpdateSelectedSlotC2SPacket var22:
               var2.l1I1IlllIlI("slot", (double)var22.getSelectedSlot());
               break;
            case ChatMessageC2SPacket var23:
               var2.l1I1IlllIlI("text", var23.chatMessage());
               break;
            case CommandExecutionC2SPacket var24:
               var2.l1I1IlllIlI("command", var24.command());
               break;
            case HandSwingC2SPacket var25:
               var2.l1I1IlllIlI("hand", var25.getHand().name().toLowerCase(Locale.ROOT));
               break;
            case PlayerActionC2SPacket var26:
               var2.l1I1IlllIlI("action", var26.getAction().name().toLowerCase(Locale.ROOT))
                  .l1I1IlllIlI("x", (double)var26.getPos().getX())
                  .l1I1IlllIlI("y", (double)var26.getPos().getY())
                  .l1I1IlllIlI("z", (double)var26.getPos().getZ())
                  .l1I1IlllIlI("side", var26.getDirection().asString());
               break;
            default:
               return null;
         }

         return var2.ll11Il1II1III1lIll11ll11lIIl();
      } else {
         throw new IllegalStateException();
      }
   }

   private AutoMace.II1Il11l111II11IIl[] II1Il11l111II11IIl() {
      return null;
   }

   private static void II1Il11l111II11IIl(Scriptable var0, org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var1, int var2) {
      if (l1II1lIIlII.mc().world != null) {
         Entity var3 = l1II1lIIlII.mc().world.getEntityById(var2);
         if (var3 != null) {
            var1.l1I1IlllIlI("entity", l1II1lIIlII.II1Il11l111II11IIl(var0, var3));
         }
      }
   }

   static String IllI1l1l1(Packet<?> var0) {
      if (__avt == 23070) {
         return var0 == null ? "" : var0.getPacketType().id().getPath();
      } else {
         throw new IllegalStateException();
      }
   }
}
