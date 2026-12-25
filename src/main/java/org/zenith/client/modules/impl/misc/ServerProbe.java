package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import texture2.unimi.dsi.fastutil.ints.IntListIterator;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentSkipListMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.BrandCustomPayload;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.common.CustomPayloadS2CPacket;
import net.minecraft.network.packet.s2c.play.CommandTreeS2CPacket;
import net.minecraft.network.packet.s2c.play.EntitiesDestroyS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityPositionS2CPacket;
import net.minecraft.network.packet.s2c.play.ParticleS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.util.math.Vec3d;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;
import org.zenith.PacketEvent;

@ModuleInfo(name = "ServerProbe", category = ModuleCategory.MISC, description = "module.serverprobe.description")
public class ServerProbe extends Module {
   public static final ServerProbe I11III1I1I1lllIlII11 = new ServerProbe();
   private final BooleanSetting commands = new BooleanSetting("module.serverProbe.commands", true);
   private final BooleanSetting tracking = new BooleanSetting("module.serverProbe.tracking", true);
   private final BooleanSetting teleports = new BooleanSetting("module.serverProbe.teleports", true);
   private final BooleanSetting sounds = new BooleanSetting("module.serverProbe.sounds", true);
   private static final SimpleDateFormat l1111IIIIIlllI1IlII11I1lI = new SimpleDateFormat("HH:mm:ss.SSS");
   private final Map<String, ServerProbe.II1Il11l111II11IIl> ll1IIIlIIll111 = new HashMap<>();
   private final Map<String, int[]> I1I1I1lllIl1III = new ConcurrentSkipListMap<>();
   private final Set<String> l1ll1I1I1 = new TreeSet<>();
   private PrintWriter llll1Il1lII1;
   private boolean l1I1llI1lIIlIl1IlIlI;
   private double IIlI1I1llI1ll11l1l1ll11;
   private double lIlllII1IIlll11IIII1II = Double.MAX_VALUE;
   private double lI11III11lI111IIII1111lIllIl1I;
   private double llI11lIIIl1I1ll1I1;
   private static final int __avt = __aetherealVaultGate();

   private String ll1Ill111I1lI() {
      return GC.getCurrentServerEntry() == null ? "singleplayer" : GC.getCurrentServerEntry().address;
   }

   private ServerProbe() {
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         super.onDisable();
         this.I11I111ll();
         this.lllI1l1lIlIIIl1IIl11lIlIIl111();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.ll1IIIlIIll111.clear();
         this.I1I1I1lllIl1III.clear();
         this.l1ll1I1I1.clear();
         this.IIlI1I1llI1ll11l1l1ll11 = 0.0;
         this.lIlllII1IIlll11IIII1II = Double.MAX_VALUE;
         this.lI11III11lI111IIII1111lIllIl1I = 0.0;
         this.llI11lIIIl1I1ll1I1 = 0.0;
         this.l1I1llI1lIIlIl1IlIlI = true;
         super.onEnable();
         this.PlayerInputEvent();
         this.ModuleCategory("=== ServerProbe start " + l1111IIIIIlllI1IlII11I1lI.format(new Date()) + " ===");
         this.ModuleCategory("server: " + this.ll1Ill111I1lI());
      } else {
         throw new IllegalStateException();
      }
   }

   private void I11I111ll() {
      this.ModuleCategory("=== ServerProbe report ===");
      this.ModuleCategory(String.format(Locale.ROOT, "радиус появления игроков: до %.1f блоков", this.IIlI1I1llI1ll11l1l1ll11));
      this.ModuleCategory(
         String.format(Locale.ROOT, "ближайшее исчезновение: %.1f блоков", this.lIlllII1IIlll11IIII1II == Double.MAX_VALUE ? -1.0 : this.lIlllII1IIlll11IIII1II)
      );
      this.ModuleCategory(
         String.format(Locale.ROOT, "звук слышен до %.1f блоков, частицы до %.1f", this.lI11III11lI111IIII1111lIllIl1I, this.llI11lIIIl1I1ll1I1)
      );
      this.ModuleCategory("плагинные namespace: " + (this.l1ll1I1I1.isEmpty() ? "нет" : String.join(", ", this.l1ll1I1I1)));
      this.ModuleCategory("звуки по дальности:");
      ArrayList var1 = new ArrayList<>(this.I1I1I1lllIl1III.entrySet());
      var1.sort((var0, var1x) -> Integer.compare(((int[])var1x.getValue())[1], ((int[])var0.getValue())[1]));

      for (int var2 = 0; var2 < Math.min(25, var1.size()); var2++) {
         Entry var3 = (Entry)var1.get(var2);
         this.ModuleCategory("  " + (String)var3.getKey() + " x" + ((int[])var3.getValue())[0] + " до " + ((int[])var3.getValue())[1] + " блоков");
      }

      I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("ServerProbe: отчёт записан, namespace " + this.l1ll1I1I1.size());
   }

   private void II1Il11l111II11IIl(EntityPositionS2CPacket var1) {
      if (GC.world != null && GC.player != null) {
         Entity var2 = GC.world.getEntityById(var1.entityId());
         if (var2 instanceof PlayerEntity var3) {
            Vec3d var4 = var1.change().position();
            double var5 = var2.getEntityPos().distanceTo(var4);
            if (!(var5 < 8.0)) {
               this.ModuleCategory(
                  String.format(
                     Locale.ROOT,
                     "teleport %s %.0f %.0f %.0f -> %.0f %.0f %.0f (%.0f блоков)",
                     var3.getGameProfile().name(),
                     var2.getX(),
                     var2.getY(),
                     var2.getZ(),
                     var4.x,
                     var4.y,
                     var4.z,
                     var5
                  )
               );
            }
         }
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (this.l1I1llI1lIIlIl1IlIlI) {
         this.l1I1llI1lIIlIl1IlIlI = false;
         this.lIIIII111Ill1l11l();
      }

      if (this.tracking.isEnabled() && GC.world != null && GC.player != null) {
         for (PlayerEntity var3 : GC.world.getPlayers()) {
            if (var3 != GC.player) {
               String var4 = var3.getGameProfile().name();
               ServerProbe.II1Il11l111II11IIl var5 = this.ll1IIIlIIll111.computeIfAbsent(var4, var2 -> {
                  ServerProbe.II1Il11l111II11IIl var3x = new ServerProbe.II1Il11l111II11IIl();
                  double var4x = GC.player.distanceTo(var3);
                  this.IIlI1I1llI1ll11l1l1ll11 = Math.max(this.IIlI1I1llI1ll11l1l1ll11, var4x);
                  this.ModuleCategory(String.format(Locale.ROOT, "spawn %s at %.1f блоков", var2, var4x));
                  return var3x;
               });
               var5.IIl1ll1I1I1ll11lI = var3.getEntityPos();
               var5.I11l1lI1l111llII1111l1 = System.currentTimeMillis();
            }
         }
      }
   }

   private void PlayerInputEvent() {
      try {
         File var1 = new File(MinecraftClient.getInstance().runDirectory, "zenith-itemdump");
         if (!var1.exists() && !var1.mkdirs()) {
            return;
         }

         File var2 = new File(var1, "serverprobe-" + System.currentTimeMillis() + ".log");
         this.llll1Il1lII1 = new PrintWriter(new FileWriter(var2, true), true);
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("ServerProbe: лог " + var2.getAbsolutePath());
      } catch (Exception var3) {
         this.llll1Il1lII1 = null;
      }
   }

   private double I1l1llll1llIlIl1II11II(Vec3d var1) {
      return GC.player == null ? -1.0 : GC.player.getEntityPos().distanceTo(var1);
   }

   private void llllII1lIII1I1ll1lIIIl(int var1) {
      if (GC.world != null && GC.player != null) {
         if (GC.world.getEntityById(var1) instanceof PlayerEntity var3 && var3 != GC.player) {
            double var4 = GC.player.distanceTo(var3);
            this.lIlllII1IIlll11IIII1II = Math.min(this.lIlllII1IIlll11IIII1II, var4);
            this.ModuleCategory(
               String.format(
                  Locale.ROOT,
                  "despawn %s at %.1f блоков, последняя точка %.0f %.0f %.0f",
                  var3.getGameProfile().name(),
                  var4,
                  var3.getX(),
                  var3.getY(),
                  var3.getZ()
               )
            );
         }
      }
   }

   private void lllI1l1lIlIIIl1IIl11lIlIIl111() {
      if (this.llll1Il1lII1 != null) {
         try {
            this.llll1Il1lII1.close();
         } catch (Exception var2) {
         }

         this.llll1Il1lII1 = null;
      }
   }

   private void ModuleCategory(String var1) {
      System.out.println("[ServerProbe] " + var1);
      if (this.llll1Il1lII1 != null) {
         this.llll1Il1lII1.println(var1);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl()) {
         Packet var2 = var1.lII11l1II11lllI111I1l1I1l1();
         if (var2 instanceof CommandTreeS2CPacket && this.commands.isEnabled()) {
            this.l1I1llI1lIIlIl1IlIlI = true;
         } else if (var2 instanceof CustomPayloadS2CPacket var12) {
            if (var12.payload() instanceof BrandCustomPayload var15) {
               this.ModuleCategory("brand: " + var15.brand());
            } else {
               this.ModuleCategory("payload: " + var12.payload().getId().id());
            }
         } else if (var2 instanceof EntityPositionS2CPacket var3 && this.teleports.isEnabled()) {
            this.II1Il11l111II11IIl(var3);
         } else if (var2 instanceof EntitiesDestroyS2CPacket var9 && this.tracking.isEnabled()) {
            IntListIterator var14 = var9.getEntityIds().iterator();

            while (var14.hasNext()) {
               int var16 = (Integer)var14.next();
               this.llllII1lIII1I1ll1lIIIl(var16);
            }
         } else if (var2 instanceof PlaySoundS2CPacket var10 && this.sounds.isEnabled()) {
            Vec3d var13 = new Vec3d(var10.getX(), var10.getY(), var10.getZ());
            double var5 = this.I1l1llll1llIlIl1II11II(var13);
            if (!(var5 < 0.0)) {
               this.lI11III11lI111IIII1111lIllIl1I = Math.max(this.lI11III11lI111IIII1111lIllIl1I, var5);
               String var7 = var10.getSound().getKey().map(var0 -> var0.getValue().toString()).orElse("unknown");
               int[] var8 = this.I1I1I1lllIl1III.computeIfAbsent(var7, var0 -> new int[]{0, 0});
               var8[0]++;
               var8[1] = Math.max(var8[1], (int)var5);
            }
         } else {
            if (var2 instanceof ParticleS2CPacket var11 && this.sounds.isEnabled()) {
               double var4 = this.I1l1llll1llIlIl1II11II(new Vec3d(var11.getX(), var11.getY(), var11.getZ()));
               if (var4 > 0.0) {
                  this.llI11lIIIl1I1ll1I1 = Math.max(this.llI11lIIIl1I1ll1I1, var4);
               }
            }
         }
      }
   }

   private void lIIIII111Ill1l11l() {
      if (GC.getNetworkHandler() != null) {
         RootCommandNode var1 = GC.getNetworkHandler().getCommandDispatcher().getRoot();
         ArrayList var2 = new ArrayList();

         for (CommandNode var4 : var1.getChildren()) {
            String var5 = var4.getName();
            var2.add(var5);
            int var6 = var5.indexOf(58);
            if (var6 > 0) {
               this.l1ll1I1I1.add(var5.substring(0, var6));
            }
         }

         Collections.sort(var2);
         this.ModuleCategory("commands (" + var2.size() + "): " + String.join(", ", var2));
         this.ModuleCategory("namespaces (" + this.l1ll1I1I1.size() + "): " + String.join(", ", this.l1ll1I1I1));
      }
   }

   public static final class II1Il11l111II11IIl {
      Vec3d IIl1ll1I1I1ll11lI;
      long I11l1lI1l111llII1111l1;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
