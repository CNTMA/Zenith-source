package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.util.math.Vec3d;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.SimulatedPlayerInput;
import org.zenith.PlayerTickEndEvent;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.PlayerTickEvent;
import org.zenith.ll1ll1l11l1lllIIIIl1;
import org.zenith.PacketEvent;

@ModuleInfo(name = "Debug", category = ModuleCategory.MISC, description = "module.debug.description")
public class Debug extends Module {
   public static final Debug lI1lIIIl1lIII = new Debug();
   private static final DateTimeFormatter III1llI11ll1IIIlIlI111I11lIllI = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
   private final NumberSetting messageDelay = new NumberSetting(
      "module.debug.messageDelay", 250.0F, 0.0F, 2000.0F, 50.0F, "module.debug.messageDelay.desc", "ms"
   );
   private final IlI11lIIlIl1Il1I1lI llIII1IIIIIlIIIlIl1 = new IlI11lIIlIl1Il1I1lI();
   private final File III1Ill11I1lII1;
   private SimulatedPlayerInput ll1ll1II1I1l1I1II1ll1I1;
   private Vec3d lIl1l1IlIlll1IlIllllll;
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private Debug() {
      File var1 = new File(MinecraftClient.getInstance().runDirectory, "zenith");
      if (!var1.exists() && !var1.mkdirs()) {
         I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Debug: failed to create log directory");
      }

      this.III1Ill11I1lII1 = new File(var1, "debug_packets.log");
   }

   @EventTarget
   public void onPlayerTickEnd(PlayerTickEndEvent var1) {
      if (__avt == 23070) {
         if (GC.player != null && GC.world != null && this.ll1ll1II1I1l1I1II1ll1I1 != null && this.lIl1l1IlIlll1IlIllllll != null) {
            Vec3d var2 = GC.player.getEntityPos();
            Vec3d var3 = this.ll1ll1II1I1l1I1II1ll1I1.lIl11lIIIlI1lI1llll;
            Vec3d var4 = var2.subtract(var3);
            double var5 = Math.sqrt(var4.x * var4.x + var4.z * var4.z);
            double var7 = var4.length();
            if (this.llIII1IIIIIlIIIlIl1.IIIIlIllI1111I1lIl((long)this.messageDelay.IlIIl1IIl1IlI1IIl1Il1())) {
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(
                  String.format(
                     Locale.ROOT,
                     "Predict diff: total=%.5f h=%.5f x=%.5f y=%.5f z=%.5f | real=(%.3f %.3f %.3f) pred=(%.3f %.3f %.3f)",
                     var7,
                     var5,
                     var4.x,
                     var4.y,
                     var4.z,
                     var2.x,
                     var2.y,
                     var2.z,
                     var3.x,
                     var3.y,
                     var3.z
                  )
               );
               this.llIII1IIIIIlIIIlIl1.reset();
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void Il1Ill11IllII1(String var1) {
      String var2 = LocalTime.now().format(III1llI11ll1IIIlIlI111I11lIllI);

      try (BufferedWriter var3 = new BufferedWriter(new FileWriter(this.III1Ill11I1lII1, true))) {
         var3.write(var2 + " | " + var1);
         var3.newLine();
      } catch (IOException var8) {
         var8.printStackTrace();
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt == 23070) {
         if (GC.player != null && GC.world != null) {
            this.lIl1l1IlIlll1IlIllllll = GC.player.getEntityPos();
            this.ll1ll1II1I1l1I1II1ll1I1 = SimulatedPlayerInput.HandRotationConfig(1);
         } else {
            this.ll1ll1II1I1l1I1II1ll1I1 = null;
            this.lIl1l1IlIlll1IlIllllll = null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      Packet var2 = var1.lII11l1II11lllI111I1l1I1l1();
      if (GC.player != null) {
         if (var2 instanceof ClickSlotC2SPacket var3) {
            short var4 = var3.slot();
            Object var5 = GC.player.currentScreenHandler.isValid(var4) ? GC.player.currentScreenHandler.getSlot(var4).getStack() : "";
            this.Il1Ill11IllII1(var3.actionType().name() + ": " + var4 + " " + ll1ll1l11l1lllIIIIl1.l1I111llIlI11l() + " " + var5);
         }
      }
   }
}
