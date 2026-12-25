package org.zenith.base.comand.impl;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.Locale;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.command.CommandSource;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.l1lII1IllIII;
import org.zenith.PlayerTickEvent;
import org.zenith.PacketEvent;
import org.zenith.base.comand.api.CommandAbstract;
import org.zenith.client.modules.impl.misc.ServerHelper;

public class JoinCommand extends CommandAbstract {
   private static final long CLICK_DELAY_MS = 100L;
   private static final long REOPEN_DELAY_MS = 1000L;
   private static final long TRANSFER_WAIT_MS = 5000L;
   private static final long TIMEOUT_MS = 30000L;
   private final IlI11lIIlIl1Il1I1lI clickTimer = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI reopenTimer = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI timeoutTimer = new IlI11lIIlIl1Il1I1lI();
   private boolean active;
   private boolean targetClicked;
   private int grief = -1;
   private static final int __avt = 23070;

   private static boolean isTargetGrief(String var0, String var1) {
      for (int var2 = var0.indexOf(var1); var2 != -1; var2 = var0.indexOf(var1, var2 + 1)) {
         int var3 = var2 + var1.length();
         if (var3 >= var0.length() || !Character.isDigit(var0.charAt(var3))) {
            return true;
         }
      }

      return false;
   }

   private void handleMenu(GenericContainerScreen var1) {
      int var2 = -1;
      int var3 = -1;
      int var4 = -1;
      boolean var5 = false;
      String var6 = "гриф #" + this.grief;
      int var7 = ((GenericContainerScreenHandler)var1.getScreenHandler()).getInventory().size();

      for (Slot var9 : ((GenericContainerScreenHandler)var1.getScreenHandler()).slots) {
         if (var9.id >= var7) {
            break;
         }

         ItemStack var10 = var9.getStack();
         if (!var10.isEmpty()) {
            String var11 = normalize(var10.getName().getString());
            if (isTargetGrief(var11, var6)) {
               var2 = var9.id;
            }

            if (var11.contains("гриф #")) {
               var5 = true;
            }

            if (var11.contains("гриферское выживание") && !var11.contains("ru")) {
               var3 = var9.id;
            }

            if (var11.contains("следующ")) {
               var4 = var9.id;
            }
         }
      }

      if (var2 != -1) {
         this.click(var2);
         this.targetClicked = true;
      } else if (var3 != -1 && !var5 && ServerHelper.lIIl1l11IllIll1l11lI1ll1II.Illll11Il1lll1II1IIII()) {
         this.click(var3);
      } else if (var5) {
         if (var4 != -1) {
            this.click(var4);
         } else {
            int var12 = this.grief;
            this.stop();
            GC.player.closeHandledScreen();
            I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("Гриф #" + var12 + " не найден");
         }
      }
   }

   private boolean useCompass() {
      if (GC.player != null && GC.interactionManager != null && GC.getNetworkHandler() != null) {
         for (int var1 = 0; var1 < 9; var1++) {
            if (GC.player.getInventory().getStack(var1).isOf(Items.COMPASS)) {
               GC.player.getInventory().setSelectedSlot(var1);
               GC.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(var1));
               GC.interactionManager.interactItem(GC.player, Hand.MAIN_HAND);
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void stop() {
      this.active = false;
      this.targetClicked = false;
      this.grief = -1;
   }

   public JoinCommand() {
      super("join");
      EventManager.register(this);
   }

   private void click(int var1) {
      l1lII1IllIII.II1Il11l111II11IIl(var1, 0, SlotActionType.PICKUP, false);
      this.clickTimer.reset();
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (this.active && GC.interactionManager != null) {
         if (this.timeoutTimer.IIIIlIllI1111I1lIl(30000L)) {
            int var4 = this.grief;
            this.stop();
            I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("Не удалось зайти на гриф #" + var4 + " за 30 секунд");
         } else if (GC.currentScreen == null) {
            if (this.reopenTimer.IIIIlIllI1111I1lIl(this.targetClicked ? 5000L : 1000L)) {
               this.reopenTimer.reset();
               this.targetClicked = false;
               this.useCompass();
            }
         } else {
            this.reopenTimer.reset();
            if (GC.currentScreen instanceof GenericContainerScreen var2 && this.clickTimer.IIIIlIllI1111I1lIl(100L)) {
               this.handleMenu(var2);
            }
         }
      }
   }

   private static String normalize(String var0) {
      String var1 = Formatting.strip(var0);
      return (var1 == null ? var0 : var1).toLowerCase(Locale.ROOT);
   }

   private void start(int var1) {
      if (__avt == 23070) {
         this.grief = var1;
         this.active = true;
         this.targetClicked = false;
         this.clickTimer.reset();
         this.reopenTimer.reset();
         this.timeoutTimer.reset();
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Пробую зайти на гриф #" + var1);
         if (!this.useCompass()) {
            this.stop();
            I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("Компас не найден в хотбаре");
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      if (__avt == 23070) {
         var1.executes(var0 -> {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Используйте: .join <номер грифа> или .join stop");
            return 1;
         });
         var1.then(literal("stop").executes(var1x -> {
            if (!this.active) {
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Joiner сейчас не запущен");
            } else {
               this.stop();
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Joiner остановлен");
            }

            return 1;
         }));
         var1.then(arg("grief", IntegerArgumentType.integer(1)).executes(var1x -> {
            this.start((Integer)var1x.getArgument("grief", Integer.class));
            return 1;
         }));
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (this.active && var1.Ill1ll1I11l1lllIIl() && var1.lII11l1II11lllI111I1l1I1l1() instanceof GameJoinS2CPacket) {
         GC.execute(() -> {
            if (this.active) {
               if (this.targetClicked) {
                  I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Зашёл на гриф #" + this.grief);
                  this.stop();
               } else {
                  this.reopenTimer.reset();
               }
            }
         });
      }
   }
}
