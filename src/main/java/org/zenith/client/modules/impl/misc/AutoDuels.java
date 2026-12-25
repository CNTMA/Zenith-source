package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import com.mojang.authlib.GameProfile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.ListSetting;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;
import org.zenith.PacketEvent;

@ModuleInfo(name = "AutoDuels", category = ModuleCategory.MISC, description = "module.autoduels.description")
public final class AutoDuels extends Module {
   public static final AutoDuels lI111l1IIlIlI1lIllll1l1lI = new AutoDuels();
   private static final Pattern lllIIll11llI11 = Pattern.compile("^\\w{3,16}$");
   private static final long I11III11lll11lIIlllllllIIlIlI = 600L;
   private static final long lI11I1111 = 31000L;
   private static final double Ill11l1IlIl1 = 500.0;
   private final ListSetting l11I1I11IlI11II1lllII = ListSetting.II1Il11l111II11IIl(
      "module.autoDuels.mode",
      "module.autoDuels.mode.desc",
      List.of(
         "module.autoDuels.shield",
         "module.autoDuels.shipi",
         "module.autoDuels.bow",
         "module.autoDuels.totem",
         "module.autoDuels.noDebuff",
         "module.autoDuels.balls",
         "module.autoDuels.classik",
         "module.autoDuels.cheats",
         "module.autoDuels.nezer"
      )
   );
   private final BooleanSetting noFriends = new BooleanSetting("module.autoDuels.noFriends", "module.autoDuels.noFriends.desc", true);
   private final IlI11lIIlIl1Il1I1lI I1I1l1lll1ll = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI l1III1I1I1lIIIIIlIl11lllIIl = new IlI11lIIlIl1Il1I1lI();
   private final Set<String> II1IllI1Il11lII1 = new HashSet<>();
   private final Map<String, Long> I11lIIll1lII11llllIlI11Il = new HashMap<>();
   private int I11II1l1l1IllIl11I1I1IlIlllIll;
   private double IIIIIll111l1lIIlIIIll1;
   private double lIIIIIIll11lI;
   private double IlIII1lIll1lIlIIIllllll;
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (GC.player != null && GC.world != null && GC.player.networkHandler != null) {
         double var2 = Math.sqrt(
            Math.pow(this.IIIIIll111l1lIIlIIIll1 - GC.player.getX(), 2.0)
               + Math.pow(this.lIIIIIIll11lI - GC.player.getY(), 2.0)
               + Math.pow(this.IlIII1lIll1lIlIIIllllll - GC.player.getZ(), 2.0)
         );
         if (var2 > 500.0) {
            this.setToggled(false);
         } else {
            this.IIIIIll111l1lIIlIIIll1 = GC.player.getX();
            this.lIIIIIIll11lI = GC.player.getY();
            this.IlIII1lIll1lIlIIIllllll = GC.player.getZ();
            if (this.I1I1l1lll1ll.IIIIlIllI1111I1lIl(600L)) {
               List var4 = this.Il1I1llIlI1Il1111();
               this.I11II1l1l1IllIl11I1I1IlIlllIll = var4.size();
               this.I11I1lIIIllI1l1lIIlIII1lllIII();
               Collections.shuffle(var4);

               for (String var6 : var4) {
                  if (!this.II1IllI1Il11lII1.contains(var6)
                     && !var6.equals(GC.getSession().getUsername())
                     && (!this.noFriends.isEnabled() || !II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1l1I1I1II1Il1l1lI(var6))) {
                     long var7 = this.I11lIIll1lII11llllIlI11Il.getOrDefault(var6, 0L);
                     if (System.currentTimeMillis() - var7 >= 31000L) {
                        GC.player.networkHandler.sendChatCommand("duel " + var6);
                        this.II1IllI1Il11lII1.add(var6);
                        this.I11lIIll1lII11llllIlI11Il.put(var6, System.currentTimeMillis());
                        this.I1I1l1lll1ll.reset();
                        break;
                     }
                  }
               }
            } else {
               this.I11I1lIIIllI1l1lIIlIII1lllIII();
            }

            this.llll1I1l1llllII1llIll();
         }
      }
   }

   private void llll1I1l1llllII1llIll() {
      if (GC.player.currentScreenHandler instanceof GenericContainerScreenHandler var1 && GC.currentScreen instanceof HandledScreen var2) {
         String var7 = var2.getTitle().getString();
         if (var7.contains("Выбор набора")) {
            ArrayList var4 = new ArrayList();

            for (int var5 = 0; var5 < this.l11I1I11IlI11II1lllII.l1l1lII1Il1ll().size(); var5++) {
               if (this.l11I1I11IlI11II1lllII.EmoteManager(var5)) {
                  var4.add(var5);
               }
            }

            Collections.shuffle(var4);
            if (!var4.isEmpty()) {
               GC.interactionManager.clickSlot(var1.syncId, (Integer)var4.getFirst(), 0, SlotActionType.PICKUP, GC.player);
            }
         } else if (var7.contains("Настройка поединка")) {
            GC.interactionManager.clickSlot(var1.syncId, 0, 0, SlotActionType.PICKUP, GC.player);
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void I11I1lIIIllI1l1lIIlIII1lllIII() {
      if (__avt == 23070) {
         if (this.l1III1I1I1lIIIIIlIl11lllIIl.IIIIlIllI1111I1lIl(80L * Math.max(1, this.I11II1l1l1IllIl11I1I1IlIlllIll))) {
            this.II1IllI1Il11lII1.clear();
            this.l1III1I1I1lIIIIIlIl11lllIIl.reset();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl() && var1.lII11l1II11lllI111I1l1I1l1() instanceof GameMessageS2CPacket var2) {
         String var6 = var2.content().getString().toLowerCase(Locale.ROOT);
         boolean var4 = var6.contains("начало") && var6.contains("через") && var6.contains("секунд");
         boolean var5 = var6.contains("дуэли » во время поединка запрещено использовать команды");
         if (var4 || var5) {
            GC.execute(() -> this.setToggled(false));
         }
      }
   }

   private List<String> Il1I1llIlI1Il1111() {
      return GC.player
         .networkHandler
         .getPlayerList()
         .stream()
         .<GameProfile>map(PlayerListEntry::getProfile)
         .map(var0 -> var0.name())
         .filter(var0 -> lllIIll11llI11.matcher(var0).matches())
         .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
   }

   private AutoDuels() {
   }

   @Override
   public void onEnable() {
      if (GC.player != null && GC.world != null) {
         this.II1IllI1Il11lII1.clear();
         this.I11lIIll1lII11llllIlI11Il.clear();
         this.I1I1l1lll1ll.reset();
         this.l1III1I1I1lIIIIIlIl11lllIIl.reset();
         this.I11II1l1l1IllIl11I1I1IlIlllIll = GC.player.networkHandler == null ? 0 : this.Il1I1llIlI1Il1111().size();
         this.IIIIIll111l1lIIlIIIll1 = GC.player.getX();
         this.lIIIIIIll11lI = GC.player.getY();
         this.IlIII1lIll1lIlIIIllllll = GC.player.getZ();
         super.onEnable();
      } else {
         this.setEnabled(false);
      }
   }
}
