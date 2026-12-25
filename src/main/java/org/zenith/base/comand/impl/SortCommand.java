package org.zenith.base.comand.impl;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.command.CommandSource;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.screen.slot.SlotActionType;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.PlayerTickEvent;
import org.zenith.lll1I1IIlllI11lI11IIlllI;
import org.zenith.base.comand.api.CommandAbstract;

public class SortCommand extends CommandAbstract {
   private static final int INVENTORY_SIZE = 36;
   private static final int MAX_PACKETS_PER_TICK = 10;
   private String activeLayoutName;
   private SortCommand.SortTask sortTask;
   private final SuggestionProvider<CommandSource> layoutSuggestions = (var1, var2) -> CommandSource.suggestMatching(
      this.getSortManager().lII1llI1I1I1I11lIlIll().stream().map(lll1I1IIlllI11lI11IIlllI.l1I1IlllIlI::getName), var2
   );
   private static final int __avt = 23070;

   private ClientPlayerEntity getAvailablePlayer() {
      ClientPlayerEntity var1 = GC.player;
      if (var1 == null || GC.world == null || GC.interactionManager == null) {
         I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Сначала зайди в мир");
         return null;
      } else if (var1.currentScreenHandler != var1.playerScreenHandler) {
         I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Закрой открытый контейнер перед сортировкой");
         return null;
      } else {
         return var1;
      }
   }

   private void delete(String var1) {
      lll1I1IIlllI11lI11IIlllI var2 = this.getSortManager();
      lll1I1IIlllI11lI11IIlllI.l1I1IlllIlI var3 = var2.ll1I1l1IlIl1111l111l1111lIl(var1);
      if (var3 == null) {
         I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Сохраненное расположение '" + var1 + "' не найдено");
      } else if (!var2.III11l1l1Il111lII1I1IIl(var1)) {
         I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Не удалось удалить расположение '" + var1 + "'");
      } else {
         if (this.sortTask != null && this.sortTask.name.equalsIgnoreCase(var1)) {
            this.sortTask = null;
         }

         if (this.activeLayoutName != null && this.activeLayoutName.equalsIgnoreCase(var1)) {
            this.activeLayoutName = null;
         }

         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Расположение '" + var3.getName() + "' удалено");
      }
   }

   private void load(String var1) {
      ClientPlayerEntity var2 = this.getAvailablePlayer();
      if (var2 != null) {
         if (!var2.currentScreenHandler.getCursorStack().isEmpty()) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Освободи курсор перед сортировкой инвентаря");
         } else {
            lll1I1IIlllI11lI11IIlllI.l1I1IlllIlI var3 = this.findLayout(var1);
            if (var3 == null) {
               String var5 = var1 == null ? "" : " '" + var1 + "'";
               I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Сохраненное расположение" + var5 + " не найдено");
            } else {
               List var4 = var3.IIll11IIl11l11IlllIlIIl1Il1()
                  .stream()
                  .filter(var0 -> var0.lIllll1IIIl1l1lIIll11111111lII() >= 0 && var0.lIllll1IIIl1l1lIIll11111111lII() < 36)
                  .sorted(Comparator.comparingInt(lll1I1IIlllI11lI11IIlllI.II1Il11l111II11IIl::lIllll1IIIl1l1lIIll11111111lII))
                  .toList();
               this.activeLayoutName = var3.getName();
               this.sortTask = new SortCommand.SortTask(var3.getName(), var2, var4);
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Сортировка '" + var3.getName() + "' запущена");
            }
         }
      }
   }

   private int findMatchingSlot(PlayerInventory var1, lll1I1IIlllI11lI11IIlllI.II1Il11l111II11IIl var2, int var3, Set<Integer> var4) {
      int var5 = -1;
      int var6 = Integer.MAX_VALUE;

      for (int var7 = 0; var7 < 36; var7++) {
         if (!var4.contains(var7) && this.matchesItem(var1.getStack(var7), var2)) {
            int var8 = this.getSwapPacketCount(var7, var3);
            if (var8 < var6) {
               var5 = var7;
               var6 = var8;
            }
         }
      }

      return var5;
   }

   private boolean matchesItem(ItemStack var1, lll1I1IIlllI11lI11IIlllI.II1Il11l111II11IIl var2) {
      if (var1.isEmpty()) {
         return false;
      } else if (!var2.llIIIIllIIl11l11I1llll1I11I().equals(Registries.ITEM.getId(var1.getItem()).toString())) {
         return false;
      } else {
         return var2.l1lIlllIIl() != var1.hasEnchantments() ? false : var2.I1I11IlII111II1ll1lIl11().equals(this.getCustomDataKeys(var1));
      }
   }

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      if (__avt == 23070) {
         var1.executes(var0 -> {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Использование: .sort <save/load/list/delete>");
            return 1;
         });
         var1.then(literal("save").then(arg("name", StringArgumentType.word()).suggests(this.layoutSuggestions).executes(var1x -> {
            this.save(StringArgumentType.getString(var1x, "name"));
            return 1;
         })));
         var1.then(((LiteralArgumentBuilder)literal("load").executes(var1x -> {
            this.load(null);
            return 1;
         })).then(arg("name", StringArgumentType.word()).suggests(this.layoutSuggestions).executes(var1x -> {
            this.load(StringArgumentType.getString(var1x, "name"));
            return 1;
         })));
         var1.then(literal("list").executes(var1x -> {
            this.list();
            return 1;
         }));
         var1.then(literal("delete").then(arg("name", StringArgumentType.word()).suggests(this.layoutSuggestions).executes(var1x -> {
            this.delete(StringArgumentType.getString(var1x, "name"));
            return 1;
         })));
      } else {
         throw new IllegalStateException();
      }
   }

   private int swapSlots(ClientPlayerEntity var1, ClientPlayerInteractionManager var2, int var3, int var4) {
      int var5 = this.toHandlerSlot(var3);
      int var6 = this.toHandlerSlot(var4);
      int var7 = var1.playerScreenHandler.syncId;
      if (this.isHotbarSlot(var4)) {
         var2.clickSlot(var7, var5, var4, SlotActionType.SWAP, var1);
         return 1;
      } else if (this.isHotbarSlot(var3)) {
         var2.clickSlot(var7, var6, var3, SlotActionType.SWAP, var1);
         return 1;
      } else {
         int var8 = var1.getInventory().getSelectedSlot();
         var2.clickSlot(var7, var5, var8, SlotActionType.SWAP, var1);
         var2.clickSlot(var7, var6, var8, SlotActionType.SWAP, var1);
         var2.clickSlot(var7, var5, var8, SlotActionType.SWAP, var1);
         return 3;
      }
   }

   private int toHandlerSlot(int var1) {
      return var1 < 9 ? 36 + var1 : var1;
   }

   private int getSwapPacketCount(int var1, int var2) {
      return !this.isHotbarSlot(var1) && !this.isHotbarSlot(var2) ? 3 : 1;
   }

   private boolean isHotbarSlot(int var1) {
      return var1 >= 0 && var1 < 9;
   }

   private void finishSort(SortCommand.SortTask var1) {
      this.sortTask = null;
      if (var1.missing == 0) {
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Расположение '" + var1.name + "' загружено, перемещено: " + var1.moved + ", пакетов: " + var1.sentPackets);
      } else {
         I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI(
            "Расположение '"
               + var1.name
               + "' загружено частично: перемещено "
               + var1.moved
               + ", отсутствует предметов: "
               + var1.missing
               + ", пакетов: "
               + var1.sentPackets
         );
      }
   }

   private ClientPlayerEntity lambda$list$8() {
      return null;
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      SortCommand.SortTask var2 = this.sortTask;
      if (var2 != null) {
         ClientPlayerEntity var3 = GC.player;
         ClientPlayerInteractionManager var4 = GC.interactionManager;
         if (var3 == null || var3 != var2.player || var4 == null || var3.currentScreenHandler != var3.playerScreenHandler) {
            this.cancelSort("Сортировка остановлена: инвентарь игрока недоступен");
         } else if (!var3.currentScreenHandler.getCursorStack().isEmpty()) {
            this.cancelSort("Сортировка остановлена: на курсоре находится предмет");
         } else {
            int var5 = 0;
            PlayerInventory var6 = var3.getInventory();

            while (var2.itemIndex < var2.desiredItems.size()) {
               lll1I1IIlllI11lI11IIlllI.II1Il11l111II11IIl var7 = var2.desiredItems.get(var2.itemIndex);
               int var8 = var7.lIllll1IIIl1l1lIIll11111111lII();
               if (this.matchesItem(var6.getStack(var8), var7)) {
                  var2.fixedSlots.add(var8);
                  var2.itemIndex++;
               } else {
                  int var9 = this.findMatchingSlot(var6, var7, var8, var2.fixedSlots);
                  if (var9 == -1) {
                     var2.missing++;
                     var2.itemIndex++;
                  } else {
                     int var10 = this.getSwapPacketCount(var9, var8);
                     if (var5 + var10 > 10) {
                        break;
                     }

                     int var11 = this.swapSlots(var3, var4, var9, var8);
                     var5 += var11;
                     var2.sentPackets += var11;
                     var2.fixedSlots.add(var8);
                     var2.moved++;
                     var2.itemIndex++;
                  }
               }
            }

            if (var2.itemIndex >= var2.desiredItems.size()) {
               this.finishSort(var2);
            }
         }
      }
   }

   private void cancelSort(String var1) {
      this.sortTask = null;
      I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI(var1);
   }

   private lll1I1IIlllI11lI11IIlllI.l1I1IlllIlI findLayout(String var1) {
      lll1I1IIlllI11lI11IIlllI var2 = this.getSortManager();
      if (var1 != null) {
         return var2.ll1I1l1IlIl1111l111l1111lIl(var1);
      }

      if (this.activeLayoutName != null) {
         lll1I1IIlllI11lI11IIlllI.l1I1IlllIlI var3 = var2.ll1I1l1IlIl1111l111l1111lIl(this.activeLayoutName);
         if (var3 != null) {
            return var3;
         }
      }

      return var2.lII1llI1I1I1I11lIlIll().stream().max(Comparator.comparingLong(lll1I1IIlllI11lI11IIlllI.l1I1IlllIlI::I1I1I1lIlIIl11IIIlIIll)).orElse(null);
   }

   private lll1I1IIlllI11lI11IIlllI getSortManager() {
      return II1Il11l111II11IIl.l1I1IlllIlI().getSortManager();
   }

   private void save(String var1) {
      if (__avt == 23070) {
         if (this.isInvalidName(var1)) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Имя может содержать только буквы, цифры, '.', '_' и '-'");
         } else {
            ClientPlayerEntity var2 = this.getAvailablePlayer();
            if (var2 != null) {
               ArrayList var3 = new ArrayList();
               PlayerInventory var4 = var2.getInventory();

               for (int var5 = 0; var5 < 36; var5++) {
                  ItemStack var6 = var4.getStack(var5);
                  if (!var6.isEmpty()) {
                     var3.add(
                        new lll1I1IIlllI11lI11IIlllI.II1Il11l111II11IIl(
                           var5, Registries.ITEM.getId(var6.getItem()).toString(), var6.hasEnchantments(), this.getCustomDataKeys(var6)
                        )
                     );
                  }
               }

               if (this.getSortManager().II1Il11l111II11IIl(var1, var3)) {
                  this.activeLayoutName = var1;
                  I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Расположение инвентаря '" + var1 + "' сохранено");
               } else {
                  I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Не удалось сохранить расположение '" + var1 + "'");
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private Set<String> getCustomDataKeys(ItemStack var1) {
      NbtComponent var2 = (NbtComponent)var1.get(DataComponentTypes.CUSTOM_DATA);
      return var2 == null ? Set.of() : Set.copyOf(var2.copyNbt().getKeys());
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private boolean isInvalidName(String var1) {
      return var1 == null || var1.equals(".") || var1.equals("..") || !var1.matches("[\\p{L}\\p{N}._-]+");
   }

   public SortCommand() {
      super("sort");
      EventManager.register(this);
   }

   private void list() {
      List var1 = this.getSortManager()
         .lII1llI1I1I1I11lIlIll()
         .stream()
         .sorted(Comparator.comparing(lll1I1IIlllI11lI11IIlllI.l1I1IlllIlI::getName, String.CASE_INSENSITIVE_ORDER))
         .toList();
      if (var1.isEmpty()) {
         I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Сохраненных расположений нет");
      } else {
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Сохраненные расположения (" + var1.size() + "):");
         var1.forEach(var0 -> I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("- " + var0.getName()));
      }
   }

   public static final class SortTask {
      private final String name;
      private final ClientPlayerEntity player;
      private final List<lll1I1IIlllI11lI11IIlllI.II1Il11l111II11IIl> desiredItems;
      private final Set<Integer> fixedSlots = new HashSet<>();
      private int itemIndex;
      private int moved;
      private int missing;
      private int sentPackets;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      private SortTask(String var1, ClientPlayerEntity var2, List<lll1I1IIlllI11lI11IIlllI.II1Il11l111II11IIl> var3) {
         this.name = var1;
         this.player = var2;
         this.desiredItems = var3;
      }
   }
}
