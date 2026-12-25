package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.util.math.BlockPos;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Module;
import org.zenith.Globals;
import org.zenith.ChatReceiveEvent;
import org.zenith.base.filemanager.impl.way.Way;
import org.zenith.base.filemanager.impl.way.WayManager;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "EventTracker", category = ModuleCategory.MISC, description = "module.eventtracker.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class EventTracker extends Module implements Globals {
   public static final EventTracker III1llI1l1IIIll111IlI1l1111 = new EventTracker();
   private static final Pattern Ill111lI1I = Pattern.compile("(?:Координаты:|на координатах)\\s*\\[?\\s*(-?\\range+)\\s+(-?\\range+)\\s+(-?\\range+)");
   private static final Pattern I1Il111l11II1lII11111I11I = Pattern.compile("\\[(.+?)]");
   private static final Pattern IIl1IlIlIl1lIl11Il1lll1l = Pattern.compile("▶\\s*(.+?)(?:\\s+(?:находится|уже))?\\s+на\\s+координатах");
   private static final Pattern I1Il1lI11l11Illll1Il = Pattern.compile("^\\s*\\[\\range+]\\s*(.+?):?\\s*$");
   private String lII1Il11lII1I1lIl1l1l1lI;
   private String I1I1l11I111IIlIIIIlI1lII;
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void onChatReceive(ChatReceiveEvent var1) {
      if (__avt == 23070) {
         String var2 = var1.I1I1111111I1l1lIll11().getString();
         Matcher var3 = I1Il111l11II1lII11111I11I.matcher(var2);
         String var4 = null;
         if (var3.find()) {
            String var5 = var3.group(1).trim();
            if (!var5.matches("[-\\range\\s]*")) {
               var4 = var5;
            }
         }

         if (var4 == null) {
            Matcher var10 = IIl1IlIlIl1lIl11Il1lll1l.matcher(var2);
            if (var10.find()) {
               var4 = var10.group(1).trim();
            }
         }

         if (var4 == null) {
            Matcher var11 = I1Il1lI11l11Illll1Il.matcher(var2);
            if (var11.find()) {
               var4 = var11.group(1).trim();
            }
         }

         Matcher var12 = Ill111lI1I.matcher(var2);
         if (var12.find()) {
            String var13 = var4 != null ? var4 : this.lII1Il11lII1I1lIl1l1l1lI;
            if (var13 != null) {
               int var7 = Integer.parseInt(var12.group(1));
               int var8 = Integer.parseInt(var12.group(2));
               int var9 = Integer.parseInt(var12.group(3));
               this.II1Il11l111II11IIl(var13, var7, var8, var9);
               this.lII1Il11lII1I1lIl1l1l1lI = null;
            }
         } else if (var4 != null) {
            this.lII1Il11lII1I1lIl1l1l1lI = var4;
         } else if (var2.contains("▍")) {
            String var6 = var2.replace("▍", "").trim();
            if (!var6.isEmpty() && !var6.startsWith("Редкость") && !var6.startsWith("Уровень лута")) {
               this.lII1Il11lII1I1lIl1l1l1lI = var6;
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private EventTracker() {
   }

   @Override
   public void onDisable() {
      this.lII1Il11lII1I1lIl1l1l1lI = null;
      super.onDisable();
   }

   private void II1Il11l111II11IIl(String var1, int var2, int var3, int var4) {
      if (__avt == 23070) {
         WayManager var5 = II1Il11l111II11IIl.l1I1IlllIlI().ItemFilter();
         if (this.I1I1l11I111IIlIIIIlI1lII != null) {
            var5.deleteWay(this.I1I1l11I111IIlIIIIlI1lII);
         }

         var5.deleteWay(var1);
         String var6 = GC.getNetworkHandler() != null && GC.getNetworkHandler().getServerInfo() != null
            ? GC.getNetworkHandler().getServerInfo().address
            : "VANILLA";
         var5.addWay(new Way(var1, new BlockPos(var2, var3, var4), var6));
         this.I1I1l11I111IIlIIIIlI1lII = var1;
      } else {
         throw new IllegalStateException();
      }
   }
}
