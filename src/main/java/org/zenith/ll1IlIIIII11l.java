package org.zenith;

import baritone.api.BaritoneAPI;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.pathing.goals.GoalXZ;
import baritone.api.process.ICustomGoalProcess;
import com.darkmagician6.eventapi.EventManager;
import texture2.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtSizeTracker;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.SelectMerchantTradeC2SPacket;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.BossBarS2CPacket;
import net.minecraft.network.packet.s2c.play.ItemPickupAnimationS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.OverlayMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.network.packet.s2c.play.SubtitleS2CPacket;
import net.minecraft.network.packet.s2c.play.TitleS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.screen.MerchantScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.village.TradeOffer;
import net.minecraft.world.Heightmap.Type;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.NativeArray;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;

final class ll1IlIIIII11l {
   private static final int lII1Il1I11 = 300;
   private static final Deque<Object[]> I1IIIIlIll1Illlll1IIlIII = new ArrayDeque<>();
   private static final Map<org.zenith.base.scripting.IllI1l1l1, Deque<String>> IllIlIIlIl = new WeakHashMap<>();
   private static final Map<org.zenith.base.scripting.IllI1l1l1, long[]> lI1III1III1I1IIl1ll11111 = new WeakHashMap<>();
   private static final Map<org.zenith.base.scripting.IllI1l1l1, ll1IlIIIII11l.IllI1l1l1> IllI11I11ll = new WeakHashMap<>();
   private static final Map<org.zenith.base.scripting.IllI1l1l1, List<ll1IlIIIII11l.l1I1IlllIlI>> l1111IIIlllll111IlIIIIl = new WeakHashMap<>();
   private static final Map<org.zenith.base.scripting.IllI1l1l1, ll1IlIIIII11l.l1lll11l1l> IIII1lI1II = new WeakHashMap<>();
   private static long lIl11IlIIl11IlIIll11Il1l11llI;
   private static double lllIIIl11III1 = 20.0;
   private static boolean l11I1IIlIIIIlIlI;
   private static boolean I111I1I1II1I1lllll1I1IlI11;
   private static final Pattern l1Il1ll1l11I11lI1l1IIlI111lIll = Pattern.compile("§.");
   private static final Pattern II11l1IIIIlllIl111Il111 = Pattern.compile(
      "(?size2)^\\[?\\s*(?:лс|pm|msg|от|from|whisper)\\s*\\]?\\s*:?\\s*([A-Za-z0-9_]{2,16})\\s*(?:->|→|»|>)\\s*(?:я|reset|вам|you)?\\s*[:»]?\\s*(.*)$"
   );
   private static final Pattern I1l111l11IlIII11lIl1l11 = Pattern.compile("^((?:\\[[^\\]]{1,24}\\]\\s*)+)([A-Za-z0-9_]{2,16})\\s*[:»>]+\\s*(.*)$");
   private static final Pattern II1I111Ill11lllIl1lI1lI = Pattern.compile("^<([A-Za-z0-9_]{2,16})>\\s*(.*)$");
   private static final Pattern I1lI1l1IlllIl1lIlIlIl11IIl = Pattern.compile(
      "^(?:\\[[^\\]]{1,24}\\]\\s*)?([^\\s:»<>\\[\\]]{1,24})\\s+([A-Za-z0-9_]{2,16})\\s*[:»>]+\\s*(.*)$"
   );
   private static final Pattern IIIlII1I11lll1l11I1I1 = Pattern.compile("^([A-Za-z0-9_]{2,16})\\s*[:»>]+\\s*(.*)$");
   private static final int __avt = __aetherealVaultGate();

   private static boolean Il1IllII1I1I1l11l1ll1l1I111() {
      try {
         return BaritoneAPI.getProvider().getPrimaryBaritone().getPathingBehavior().isPathing();
      } catch (Throwable var1) {
         return false;
      }
   }

   static void II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var0, Scriptable var1, ScriptableObject var2) {
      lI11lI1lI1I11IllI1();
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var2);
      var3.II1Il11l111II11IIl("follow", var0x -> {
         Entity var1x = IIlI1lIlI1I1l1I11l1lII1IIlI.lIll1Il1lll111l11l1I1llllI(org.zenith.base.scripting.l1I1IlllIlI.arg(var0x, 0));
         if (var1x == null) {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("pathfind.follow(entity)");
         }

         int var2x = var1x.getId();
         BaritoneAPI.getProvider().getPrimaryBaritone().getFollowProcess().follow(var1xx -> var1xx.getId() == var2x);
         return null;
      });
      var3.II1Il11l111II11IIl("waypoints", var1x -> {
         List var2x = org.zenith.base.scripting.l1I1IlllIlI.Ill111IlI11l(org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 0));
         if (!var2x.isEmpty() && var2x.size() <= 256) {
            ll1IlIIIII11l.l1lll11l1l var3x = IIII1lI1II.computeIfAbsent(var0, var0xx -> new ll1IlIIIII11l.l1lll11l1l());
            var3x.II111lIIIll1IIIl1lIl1Il111Il.clear();

            for (Object var5 : var2x) {
               var3x.II111lIIIll1IIIl1lIl1Il111Il.add(lIIIlI1III1(var5));
            }

            var3x.index = 0;
            Scriptable var6 = org.zenith.base.scripting.l1I1IlllIlI.l1lll11l1l(var1x, 1);
            var3x.l11l1IlI1IIl1I1l11111l1llI1I = var6 != null && org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var6, "loop", false);
            var3x.l1II1l1lIlIll = System.currentTimeMillis();
            ItemFilter(var3x.II111lIIIll1IIIl1lIl1Il111Il.get(0));
            return (double)var3x.II111lIIIll1IIIl1lIl1Il111Il.size();
         } else {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("pathfind.waypoints([[x, y, z], ...]) — от 1 до 256 точек");
         }
      });
      var3.II1Il11l111II11IIl(
         "onArrive",
         var1x -> {
            IIII1lI1II.computeIfAbsent(var0, var0xx -> new ll1IlIIIII11l.l1lll11l1l()).IIlll1II1IllIlIII1111111Il1I = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(
               var1x, 0
            );
            return null;
         }
      );
      var3.II1Il11l111II11IIl(
         "route",
         var2x -> {
            ll1IlIIIII11l.l1lll11l1l var3x = IIII1lI1II.get(var0);
            return var3x == null
               ? null
               : org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1)
                  .l1I1IlllIlI("index", (double)var3x.index)
                  .l1I1IlllIlI("count", (double)var3x.II111lIIIll1IIIl1lIl1Il111Il.size())
                  .l1I1IlllIlI("loop", var3x.l11l1IlI1IIl1I1l11111l1llI1I)
                  .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
   }

   private static boolean llIl1II1I111IlIIlIl() {
      if (llIl11llllIllIIll1lll1I1l().currentScreenHandler != llIl11llllIllIIll1lll1I1l().playerScreenHandler) {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("закрой контейнер, чтобы надеть броню");
      }

      String[] var0 = new String[]{"helmet", "chestplate", "leggings", "boots"};
      EquipmentSlot[] var1 = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
      boolean var2 = false;
      int var3 = llIl11llllIllIIll1lll1I1l().currentScreenHandler.syncId;

      for (int var4 = 0; var4 < 4; var4++) {
         ItemStack var5 = llIl11llllIllIIll1lll1I1l().getEquippedStack(var1[var4]);
         int var6 = var5.isEmpty() ? -1 : I1IlII1l1II1lI(Registries.ITEM.getId(var5.getItem()).getPath()) * 100 + IIl1IlII1III1IIl1IIl(var5);
         int var7 = -1;
         int var8 = var6;

         for (int var9 = 0; var9 < 36; var9++) {
            ItemStack var10 = llIl11llllIllIIll1lll1I1l().getInventory().getStack(var9);
            if (!var10.isEmpty()) {
               String var11 = Registries.ITEM.getId(var10.getItem()).getPath();
               if (var11.endsWith("_" + var0[var4])) {
                  int var12 = I1IlII1l1II1lI(var11) * 100 + IIl1IlII1III1IIl1IIl(var10);
                  if (var12 > var8) {
                     var8 = var12;
                     var7 = var9;
                  }
               }
            }
         }

         if (var7 >= 0) {
            int var13 = 5 + var4;
            mc().interactionManager.clickSlot(var3, IIlI1lIlI1I1l1I11l1lII1IIlI.IlII1lII1lIIIll(var7), 0, SlotActionType.PICKUP, llIl11llllIllIIll1lll1I1l());
            mc().interactionManager.clickSlot(var3, var13, 0, SlotActionType.PICKUP, llIl11llllIllIIll1lll1I1l());
            if (!llIl11llllIllIIll1lll1I1l().currentScreenHandler.getCursorStack().isEmpty()) {
               mc()
                  .interactionManager
                  .clickSlot(var3, IIlI1lIlI1I1l1I11l1lII1IIlI.IlII1lII1lIIIll(var7), 0, SlotActionType.PICKUP, llIl11llllIllIIll1lll1I1l());
            }

            var2 = true;
         }
      }

      return var2;
   }

   private static void l1I1IlllIlI(org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1 var0, Function<Scriptable, Object> var1) {
      org.zenith.base.scripting.lIIl11l111lIIl1ll var2 = host();
      if (var2 != null) {
         var2.II1Il11l111II11IIl(var0, var1x -> II1Il11l111II11IIl(var1x, var1));
      }
   }

   private static int IIl1IlII1III1IIl1IIl(ItemStack var0) {
      int var1 = 0;

      for (Entry var3 : var0.getEnchantments().getEnchantmentEntries()) {
         var1 += var3.getIntValue();
      }

      return var1;
   }

   private static org.zenith.base.scripting.lIIl11l111lIIl1ll host() {
      return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI() == null ? null : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().IIIlll111l111();
   }

   static void IllI1l1l1(org.zenith.base.scripting.IllI1l1l1 var0, Scriptable var1, ScriptableObject var2) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var2);
      var3.II1Il11l111II11IIl("moveTo", var0x -> {
         if (llIl11llllIllIIll1lll1I1l() != null && mc().interactionManager != null) {
            int var1x = llIl11llllIllIIll1lll1I1l().currentScreenHandler.syncId;
            int var2x = IIlI1lIlI1I1l1I11l1lII1IIlI.IlII1lII1lIIIll(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, -1));
            int var3x = IIlI1lIlI1I1l1I11l1lII1IIlI.IlII1lII1lIIIll(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, -1));
            if (var2x >= 0 && var3x >= 0 && var2x != var3x) {
               mc().interactionManager.clickSlot(var1x, var2x, 0, SlotActionType.PICKUP, llIl11llllIllIIll1lll1I1l());
               mc().interactionManager.clickSlot(var1x, var3x, 0, SlotActionType.PICKUP, llIl11llllIllIIll1lll1I1l());
               if (!llIl11llllIllIIll1lll1I1l().currentScreenHandler.getCursorStack().isEmpty()) {
                  mc().interactionManager.clickSlot(var1x, var2x, 0, SlotActionType.PICKUP, llIl11llllIllIIll1lll1I1l());
               }

               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      });
      var3.II1Il11l111II11IIl(
         "quickMove",
         var0x -> {
            if (llIl11llllIllIIll1lll1I1l() != null && mc().interactionManager != null) {
               mc()
                  .interactionManager
                  .clickSlot(
                     llIl11llllIllIIll1lll1I1l().currentScreenHandler.syncId,
                     IIlI1lIlI1I1l1I11l1lII1IIlI.IlII1lII1lIIIll(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, -1)),
                     0,
                     SlotActionType.QUICK_MOVE,
                     llIl11llllIllIIll1lll1I1l()
                  );
               return true;
            } else {
               return false;
            }
         }
      );
      var3.II1Il11l111II11IIl(
         "sort",
         var0x -> {
            if (llIl11llllIllIIll1lll1I1l() != null && mc().interactionManager != null) {
               if (llIl11llllIllIIll1lll1I1l().currentScreenHandler != llIl11llllIllIIll1lll1I1l().playerScreenHandler) {
                  throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("закрой контейнер перед сортировкой");
               }

               int var1x = 0;

               for (int var2x = 9; var2x < 36 && var1x < 40; var2x++) {
                  int var3x = var2x;

                  for (int var4 = var2x + 1; var4 < 36; var4++) {
                     if (II1Il11l111II11IIl(
                           llIl11llllIllIIll1lll1I1l().getInventory().getStack(var4), llIl11llllIllIIll1lll1I1l().getInventory().getStack(var3x)
                        )
                        < 0) {
                        var3x = var4;
                     }
                  }

                  if (var3x != var2x) {
                     int var5 = llIl11llllIllIIll1lll1I1l().currentScreenHandler.syncId;
                     mc()
                        .interactionManager
                        .clickSlot(var5, IIlI1lIlI1I1l1I11l1lII1IIlI.IlII1lII1lIIIll(var3x), 0, SlotActionType.PICKUP, llIl11llllIllIIll1lll1I1l());
                     mc()
                        .interactionManager
                        .clickSlot(var5, IIlI1lIlI1I1l1I11l1lII1IIlI.IlII1lII1lIIIll(var2x), 0, SlotActionType.PICKUP, llIl11llllIllIIll1lll1I1l());
                     mc()
                        .interactionManager
                        .clickSlot(var5, IIlI1lIlI1I1l1I11l1lII1IIlI.IlII1lII1lIIIll(var3x), 0, SlotActionType.PICKUP, llIl11llllIllIIll1lll1I1l());
                     var1x++;
                  }
               }

               return (double)var1x;
            } else {
               return 0.0;
            }
         }
      );
      var3.II1Il11l111II11IIl(
         "equipBest",
         var0x -> {
            if (llIl11llllIllIIll1lll1I1l() != null && mc().interactionManager != null) {
               String var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "sword").toLowerCase(Locale.ROOT);
               if (var1x.equals("armor")) {
                  return llIl1II1I111IlIIlIl();
               }

               int var2x = -1;
               int var3x = -1;

               for (int var4 = 0; var4 < 36; var4++) {
                  ItemStack var5 = llIl11llllIllIIll1lll1I1l().getInventory().getStack(var4);
                  if (!var5.isEmpty()) {
                     String var6 = Registries.ITEM.getId(var5.getItem()).getPath();
                     if (var6.endsWith("_" + var1x) || var6.equals(var1x)) {
                        int var7 = I1IlII1l1II1lI(var6) * 100 + IIl1IlII1III1IIl1IIl(var5);
                        if (var7 > var3x) {
                           var3x = var7;
                           var2x = var4;
                        }
                     }
                  }
               }

               if (var2x < 0) {
                  return false;
               }

               if (var2x < 9) {
                  llIl11llllIllIIll1lll1I1l().getInventory().setSelectedSlot(var2x);
               } else {
                  int var8 = llIl11llllIllIIll1lll1I1l().getInventory().getSelectedSlot();
                  mc()
                     .interactionManager
                     .clickSlot(
                        llIl11llllIllIIll1lll1I1l().currentScreenHandler.syncId,
                        IIlI1lIlI1I1l1I11l1lII1IIlI.IlII1lII1lIIIll(var2x),
                        var8,
                        SlotActionType.SWAP,
                        llIl11llllIllIIll1lll1I1l()
                     );
               }

               return true;
            } else {
               return false;
            }
         }
      );
   }

   static Scriptable l1IIl11lI(org.zenith.base.scripting.IllI1l1l1 var0, org.zenith.base.scripting.lIIl11l111lIIl1ll var1, Scriptable var2) {
      lI11lI1lI1I11IllI1();
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
      var3.II1Il11l111II11IIl(
         "open",
         var1x -> {
            org.mozilla.javascript.Function var2x = org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var1x, 3);
            if (llIl11llllIllIIll1lll1I1l() == null) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("нет игрока");
            }

            Object var3x = I1IIl1lllI1111I1ll.l11II1IIl1IIlIll1IIl(
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0)
            );
            ll1IlIIIII11l.IllI1l1l1 var4 = new ll1IlIIIII11l.IllI1l1l1();
            var4.IlI11I1ll1 = var2x;
            var4.ticks = MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 4, 40), 5, 200);
            IllI11I11ll.put(var0, var4);
            return var3x;
         }
      );
      var3.II1Il11l111II11IIl("isOpen", var0x -> mc().currentScreen instanceof HandledScreen && !(mc().currentScreen instanceof InventoryScreen));
      var3.II1Il11l111II11IIl("title", var0x -> mc().currentScreen == null ? "" : mc().currentScreen.getTitle().getString());
      var3.II1Il11l111II11IIl("items", var1x -> Ill111IlI11l(var2));
      var3.II1Il11l111II11IIl(
         "take",
         var0x -> {
            if (llIl11llllIllIIll1lll1I1l() != null && mc().interactionManager != null) {
               int var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, -1);
               if (var1x >= 0 && var1x < llIl11llllIllIIll1lll1I1l().currentScreenHandler.slots.size()) {
                  mc()
                     .interactionManager
                     .clickSlot(llIl11llllIllIIll1lll1I1l().currentScreenHandler.syncId, var1x, 0, SlotActionType.QUICK_MOVE, llIl11llllIllIIll1lll1I1l());
                  return true;
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      );
      var3.II1Il11l111II11IIl(
         "takeAll",
         var0x -> {
            if (llIl11llllIllIIll1lll1I1l() != null && mc().interactionManager != null) {
               String var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "");
               ScreenHandler var2x = llIl11llllIllIIll1lll1I1l().currentScreenHandler;
               int var3x = 0;

               for (int var4 = 0; var4 < var2x.slots.size() && var3x < 64; var4++) {
                  Slot var5 = (Slot)var2x.slots.get(var4);
                  if (var5.inventory != llIl11llllIllIIll1lll1I1l().getInventory()
                     && !var5.getStack().isEmpty()
                     && (var1x.isEmpty() || l1II1lIIlII.matches(Registries.ITEM.getId(var5.getStack().getItem()).toString(), var1x))) {
                     mc().interactionManager.clickSlot(var2x.syncId, var4, 0, SlotActionType.QUICK_MOVE, llIl11llllIllIIll1lll1I1l());
                     var3x++;
                  }
               }

               return (double)var3x;
            } else {
               return 0.0;
            }
         }
      );
      var3.II1Il11l111II11IIl("put", var0x -> {
         if (llIl11llllIllIIll1lll1I1l() != null && mc().interactionManager != null) {
            int var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, -1);
            ScreenHandler var2x = llIl11llllIllIIll1lll1I1l().currentScreenHandler;

            for (int var3x = 0; var3x < var2x.slots.size(); var3x++) {
               Slot var4 = (Slot)var2x.slots.get(var3x);
               if (var4.inventory == llIl11llllIllIIll1lll1I1l().getInventory() && var4.getIndex() == var1x) {
                  mc().interactionManager.clickSlot(var2x.syncId, var3x, 0, SlotActionType.QUICK_MOVE, llIl11llllIllIIll1lll1I1l());
                  return true;
               }
            }

            return false;
         } else {
            return false;
         }
      });
      var3.II1Il11l111II11IIl("close", var0x -> {
         if (llIl11llllIllIIll1lll1I1l() != null) {
            llIl11llllIllIIll1lll1I1l().closeHandledScreen();
         }

         return null;
      });
      var3.II1Il11l111II11IIl(
         "trades",
         var1x -> {
            ArrayList var2x = new ArrayList();
            if (llIl11llllIllIIll1lll1I1l() != null && llIl11llllIllIIll1lll1I1l().currentScreenHandler instanceof MerchantScreenHandler var3x) {
               int var7 = 0;

               for (TradeOffer var6 : var3x.getRecipes()) {
                  var2x.add(
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2)
                        .l1I1IlllIlI("index", (double)(var7++))
                        .l1I1IlllIlI("buy", l1II1lIIlII.l1I1IlllIlI(var2, var6.getDisplayedFirstBuyItem()))
                        .l1I1IlllIlI("buy2", l1II1lIIlII.l1I1IlllIlI(var2, var6.getDisplayedSecondBuyItem()))
                        .l1I1IlllIlI("sell", l1II1lIIlII.l1I1IlllIlI(var2, var6.getSellItem()))
                        .l1I1IlllIlI("uses", (double)var6.getUses())
                        .l1I1IlllIlI("maxUses", (double)var6.getMaxUses())
                        .l1I1IlllIlI("disabled", var6.isDisabled())
                        .ll11Il1II1III1lIll11ll11lIIl()
                  );
               }
            }

            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var2x);
         }
      );
      var3.II1Il11l111II11IIl(
         "selectTrade",
         var0x -> {
            if (llIl11llllIllIIll1lll1I1l() != null
               && llIl11llllIllIIll1lll1I1l().currentScreenHandler instanceof MerchantScreenHandler var1x
               && mc().getNetworkHandler() != null) {
               int var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0);
               if (var3x >= 0 && var3x < var1x.getRecipes().size()) {
                  var1x.setRecipeIndex(var3x);
                  var1x.switchTo(var3x);
                  mc().getNetworkHandler().sendPacket(new SelectMerchantTradeC2SPacket(var3x));
                  return true;
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      );
      var3.II1Il11l111II11IIl(
         "buyTrade",
         var0x -> {
            if (llIl11llllIllIIll1lll1I1l() != null
               && llIl11llllIllIIll1lll1I1l().currentScreenHandler instanceof MerchantScreenHandler var1x
               && mc().getNetworkHandler() != null) {
               int var3x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0);
               if (var3x >= 0 && var3x < var1x.getRecipes().size()) {
                  var1x.setRecipeIndex(var3x);
                  var1x.switchTo(var3x);
                  mc().getNetworkHandler().sendPacket(new SelectMerchantTradeC2SPacket(var3x));
                  mc().interactionManager.clickSlot(var1x.syncId, 2, 0, SlotActionType.QUICK_MOVE, llIl11llllIllIIll1lll1I1l());
                  return true;
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      );
      return var3.ll11Il1II1III1lIll11ll11lIIl();
   }

   private static double[] lIIIlI1III1(Object var0) {
      List var1 = org.zenith.base.scripting.l1I1IlllIlI.Ill111IlI11l(var0);
      if (var1.size() >= 3) {
         return new double[]{Context.toNumber(var1.get(0)), Context.toNumber(var1.get(1)), Context.toNumber(var1.get(2))};
      } else if (var1.size() == 2) {
         return new double[]{Context.toNumber(var1.get(0)), Double.NaN, Context.toNumber(var1.get(1))};
      } else if (var0 instanceof Scriptable var2) {
         Object var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, "y");
         return new double[]{
            org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, "x", 0.0),
            org.zenith.base.scripting.l1I1IlllIlI.MojangApi(var3) ? Double.NaN : Context.toNumber(var3),
            org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, "z", 0.0)
         };
      } else {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("точка — [x, y, z], [x, z] или {x, y, z}");
      }
   }

   private static int I1IlII1l1II1lI(String var0) {
      if (var0.contains("netherite")) {
         return 7;
      } else if (var0.contains("diamond")) {
         return 6;
      } else if (var0.contains("iron")) {
         return 5;
      } else if (var0.contains("chainmail") || var0.contains("copper")) {
         return 4;
      } else if (var0.contains("stone")) {
         return 3;
      } else if (var0.contains("golden")) {
         return 2;
      } else {
         return !var0.contains("wooden") && !var0.contains("leather") ? 0 : 1;
      }
   }

   static Scriptable lIIl11l111lIIl1ll(org.zenith.base.scripting.IllI1l1l1 var0, org.zenith.base.scripting.lIIl11l111lIIl1ll var1, Scriptable var2) {
      lI11lI1lI1I11IllI1();
      var0.II1Il11l111II11IIl(() -> {
         IllIlIIlIl.remove(var0);
         IllI11I11ll.remove(var0);
         l1111IIIlllll111IlIIIIl.remove(var0);
         ll1IlIIIII11l.l1lll11l1l var1x = IIII1lI1II.remove(var0);
         if (var1x != null) {
            var1x.II111lIIIll1IIIl1lIl1Il111Il.clear();
         }
      });
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
      var3.II1Il11l111II11IIl(
         "history",
         var1x -> {
            int var2x = MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 50), 1, 300);
            ArrayList var3x = new ArrayList();
            synchronized (I1IIIIlIll1Illlll1IIlIII) {
               ArrayList var5 = new ArrayList<>(I1IIIIlIll1Illlll1IIlIII);

               for (Object[] var7 : var5.subList(Math.max(0, var5.size() - var2x), var5.size())) {
                  var3x.add(
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2)
                        .l1I1IlllIlI("time", (double)((Long)var7[0]).longValue())
                        .l1I1IlllIlI("text", var7[1])
                        .ll11Il1II1III1lIll11ll11lIIl()
                  );
               }
            }

            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var3x);
         }
      );
      var3.II1Il11l111II11IIl("parse", var1x -> IllI1l1l1(var2, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "")));
      var3.II1Il11l111II11IIl("send", var1x -> {
         org.zenith.base.scripting.l1IIl11lI.lIll1Il1lll111l11l1I1llllI(var0, "chat");
         String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "");
         if (!var2x.isBlank() && var2x.length() <= 256) {
            Scriptable var3x = org.zenith.base.scripting.l1I1IlllIlI.l1lll11l1l(var1x, 1);
            Deque var4 = IllIlIIlIl.computeIfAbsent(var0, var0xx -> new ArrayDeque<>());
            if (var4.size() >= 50) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("в очереди уже 50 сообщений");
            }

            long[] var5 = lI1III1III1I1IIl1ll11111.computeIfAbsent(var0, var0xx -> new long[]{0L, 1200L});
            if (var3x != null) {
               var5[1] = (long)MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, "delay", 1200.0), 500.0, 60000.0);
            }

            var4.addLast(var2x);
            return (double)var4.size();
         } else {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("сообщение от 1 до 256 символов");
         }
      });
      var3.II1Il11l111II11IIl("queue", var1x -> {
         Deque var2x = IllIlIIlIl.get(var0);
         return (double)(var2x == null ? 0 : var2x.size());
      });
      var3.II1Il11l111II11IIl("clearQueue", var1x -> {
         Deque var2x = IllIlIIlIl.get(var0);
         if (var2x != null) {
            var2x.clear();
         }

         return null;
      });
      return var3.ll11Il1II1III1lIll11ll11lIIl();
   }

   private static void ItemFilter(double[] var0) {
      ICustomGoalProcess var1 = BaritoneAPI.getProvider().getPrimaryBaritone().getCustomGoalProcess();
      if (Double.isNaN(var0[1])) {
         var1.setGoalAndPath(new GoalXZ((int)Math.floor(var0[0]), (int)Math.floor(var0[2])));
      } else {
         var1.setGoalAndPath(new GoalBlock((int)Math.floor(var0[0]), (int)Math.floor(var0[1]), (int)Math.floor(var0[2])));
      }
   }

   private static ll1IlIIIII11l.l1lll11l1l PlayerInputEvent(org.zenith.base.scripting.IllI1l1l1 var0) {
      return null;
   }

   private static Scriptable Ill111IlI11l(Scriptable var0) {
      ArrayList var1 = new ArrayList();
      if (llIl11llllIllIIll1lll1I1l() != null && var0 != null) {
         ScreenHandler var2 = llIl11llllIllIIll1lll1I1l().currentScreenHandler;

         for (int var3 = 0; var3 < var2.slots.size() && var1.size() < 128; var3++) {
            Slot var4 = (Slot)var2.slots.get(var3);
            if (var4.inventory != llIl11llllIllIIll1lll1I1l().getInventory()) {
               Scriptable var5 = (Scriptable)l1II1lIIlII.l1I1IlllIlI(var0, var4.getStack());
               var5.put("slot", var5, (double)var3);
               var1.add(var5);
            }
         }
      }

      return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var1);
   }

   private ll1IlIIIII11l() {
   }

   static Scriptable MojangApi(Scriptable var0) {
      lI11lI1lI1I11IllI1();
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var1 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0);
      var1.II1Il11l111II11IIl(
         "tps",
         var0x -> lIl11IlIIl11IlIIll11Il1l11llI != 0L && System.currentTimeMillis() - lIl11IlIIl11IlIIll11Il1l11llI <= 5000L
            ? Math.round(lllIIIl11III1 * 10.0) / 10.0
            : 0.0
      );
      var1.II1Il11l111II11IIl("lagging", var0x -> lIl11IlIIl11IlIIll11Il1l11llI != 0L && System.currentTimeMillis() - lIl11IlIIl11IlIIll11Il1l11llI > 2500L);
      var1.II1Il11l111II11IIl(
         "players",
         var1x -> {
            ArrayList var2 = new ArrayList();
            if (mc().getNetworkHandler() != null) {
               for (PlayerListEntry var4 : mc().getNetworkHandler().getPlayerList()) {
                  if (var2.size() >= 1000) {
                     break;
                  }

                  var2.add(
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0)
                        .l1I1IlllIlI("name", var4.getProfile().name())
                        .l1I1IlllIlI("ping", (double)var4.getLatency())
                        .l1I1IlllIlI("gamemode", var4.getGameMode() == null ? "" : var4.getGameMode().asString())
                        .ll11Il1II1III1lIll11ll11lIIl()
                  );
               }
            }

            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var2);
         }
      );
      var1.II1Il11l111II11IIl("online", var0x -> mc().getNetworkHandler() == null ? 0.0 : mc().getNetworkHandler().getPlayerList().size());
      var1.II1Il11l111II11IIl(
         "brand", var0x -> mc().getNetworkHandler() != null && mc().getNetworkHandler().getBrand() != null ? mc().getNetworkHandler().getBrand() : ""
      );
      var1.II1Il11l111II11IIl("address", var0x -> mc().getCurrentServerEntry() == null ? "" : mc().getCurrentServerEntry().address);
      var1.II1Il11l111II11IIl("name", var0x -> mc().getCurrentServerEntry() == null ? "" : mc().getCurrentServerEntry().name);
      var1.II1Il11l111II11IIl(
         "motd",
         var0x -> mc().getCurrentServerEntry() != null && mc().getCurrentServerEntry().label != null ? mc().getCurrentServerEntry().label.getString() : ""
      );
      var1.II1Il11l111II11IIl(
         "version",
         var0x -> mc().getCurrentServerEntry() != null && mc().getCurrentServerEntry().version != null ? mc().getCurrentServerEntry().version.getString() : ""
      );
      var1.II1Il11l111II11IIl("singleplayer", var0x -> mc().isInSingleplayer());
      return var1.ll11Il1II1III1lIll11ll11lIIl();
   }

   static Scriptable Animation(Scriptable var0) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var1 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0);
      var1.II1Il11l111II11IIl("predict", var1x -> {
         Entity var2 = IIlI1lIlI1I1l1I11l1lII1IIlI.lIll1Il1lll111l11l1I1llllI(org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 0));
         if (var2 == null) {
            return null;
         }

         double var3 = MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 1.0), 0.0, 40.0);
         Vec3d var5 = var2.getVelocity();
         Vec3d var6 = new Vec3d(var2.getX() - var2.lastX, var2.getY() - var2.lastY, var2.getZ() - var2.lastZ);
         double var7 = Math.abs(var5.x) > Math.abs(var6.x) ? var5.x : var6.x;
         double var9 = Math.abs(var5.z) > Math.abs(var6.z) ? var5.z : var6.z;
         double var11 = var2.isOnGround() ? 0.0 : var5.y;
         double var13 = var2.getY();
         if (!var2.isOnGround()) {
            double var15 = var11;

            for (int var17 = 0; var17 < var3; var17++) {
               var13 += var15;
               var15 = (var15 - 0.08) * 0.98;
            }
         }

         return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var2.getX() + var7 * var3, var13, var2.getZ() + var9 * var3);
      });
      var1.II1Il11l111II11IIl(
         "canHit",
         var0x -> {
            Entity var1x = IIlI1lIlI1I1l1I11l1lII1IIlI.lIll1Il1lll111l11l1I1llllI(org.zenith.base.scripting.l1I1IlllIlI.arg(var0x, 0));
            if (var1x != null && llIl11llllIllIIll1lll1I1l() != null) {
               double var2 = MathHelper.clamp(
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(
                     var0x, 1, llIl11llllIllIIll1lll1I1l().getAttributeValue(EntityAttributes.ENTITY_INTERACTION_RANGE)
                  ),
                  0.0,
                  8.0
               );
               Vec3d var4 = llIl11llllIllIIll1lll1I1l().getEyePos();
               Box var5 = var1x.getBoundingBox();
               double var6 = MathHelper.clamp(var4.x, var5.minX, var5.maxX);
               double var8 = MathHelper.clamp(var4.y, var5.minY, var5.maxY);
               double var10 = MathHelper.clamp(var4.z, var5.minZ, var5.maxZ);
               return var4.squaredDistanceTo(var6, var8, var10) <= var2 * var2 && llIl11llllIllIIll1lll1I1l().canSee(var1x);
            } else {
               return false;
            }
         }
      );
      var1.II1Il11l111II11IIl(
         "armorValue",
         var1x -> IIlI1lIlI1I1l1I11l1lII1IIlI.lIll1Il1lll111l11l1I1llllI(org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 0)) instanceof LivingEntity var3
            ? org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0)
               .l1I1IlllIlI("armor", (double)var3.getArmor())
               .l1I1IlllIlI("toughness", var3.getAttributeValue(EntityAttributes.ARMOR_TOUGHNESS))
               .ll11Il1II1III1lIll11ll11lIIl()
            : null
      );
      var1.II1Il11l111II11IIl(
         "attackDamage", var0x -> llIl11llllIllIIll1lll1I1l() == null ? 0.0 : llIl11llllIllIIll1lll1I1l().getAttributeValue(EntityAttributes.ATTACK_DAMAGE)
      );
      var1.II1Il11l111II11IIl(
         "damageCalc",
         var1x -> {
            if (IIlI1lIlI1I1l1I11l1lII1IIlI.lIll1Il1lll111l11l1I1llllI(org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 0)) instanceof LivingEntity var3
               && llIl11llllIllIIll1lll1I1l() != null) {
               double var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1)
                  ? org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 1.0)
                  : llIl11llllIllIIll1lll1I1l().getAttributeValue(EntityAttributes.ATTACK_DAMAGE)
                     * (0.2 + 0.8 * Math.pow(llIl11llllIllIIll1lll1I1l().getAttackCooldownProgress(0.5F), 2.0));
               double var6 = var3.getArmor();
               double var8 = var3.getAttributeValue(EntityAttributes.ARMOR_TOUGHNESS);
               double var10 = MathHelper.clamp(var6 - var4 / (2.0 + var8 / 4.0), var6 * 0.2, 20.0);
               double var12 = var4 * (1.0 - var10 / 25.0);
               double var14 = var3.getAbsorptionAmount();
               return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0)
                  .l1I1IlllIlI("raw", var4)
                  .l1I1IlllIlI("afterArmor", var12)
                  .l1I1IlllIlI("kills", var12 >= var3.getHealth() + var14)
                  .l1I1IlllIlI("hits", Math.ceil((var3.getHealth() + var14) / Math.max(0.01, var12)))
                  .ll11Il1II1III1lIll11ll11lIIl();
            } else {
               return null;
            }
         }
      );
      return var1.ll11Il1II1III1lIll11ll11lIIl();
   }

   private static MinecraftClient mc() {
      if (__avt == 23070) {
         return MinecraftClient.getInstance();
      } else {
         throw new IllegalStateException();
      }
   }

   private static boolean II1Il11l111II11IIl(Entity var0, String var1) {
      return switch (var1) {
         case "any", "" -> true;
         case "living" -> var0 instanceof LivingEntity;
         case "player", "players" -> var0 instanceof PlayerEntity;
         case "hostile", "monster" -> var0 instanceof Monster;
         case "animal", "passive" -> var0 instanceof AnimalEntity;
         case "item", "items" -> var0 instanceof ItemEntity;
         default -> l1II1lIIlII.matches(Registries.ENTITY_TYPE.getId(var0.getType()).toString(), var1);
      };
   }

   private static String IllIII11lll1lIl11I(String var0) {
      String var1 = var0.strip().toLowerCase(Locale.ROOT);
      int var2 = var1.indexOf(91);
      if (var2 > 0) {
         var1 = var1.substring(0, var2);
      }

      return var1.isEmpty() ? "" : (var1.contains(":") ? var1 : "minecraft:" + var1);
   }

   private static Scriptable II1Il11l111II11IIl(Scriptable var0, NbtCompound var1) {
      NbtList var2 = var1.getListOrEmpty("size");
      NbtList var3 = var1.getListOrEmpty("palette");
      NbtList var4 = var1.getListOrEmpty("blocks");
      if (var3.isEmpty() && var1.contains("palettes")) {
         NbtList var5 = var1.getListOrEmpty("palettes");
         if (!var5.isEmpty() && var5.get(0) instanceof NbtList var6) {
            var3 = var6;
         }
      }

      ArrayList var13 = new ArrayList();

      for (NbtElement var16 : var3) {
         var13.add(var16 instanceof NbtCompound var8 ? IllIII11lll1lIl11I(var8.getString("Name", "minecraft:air")) : "minecraft:air");
      }

      ArrayList var15 = new ArrayList();

      for (NbtElement var19 : var4) {
         if (var19 instanceof NbtCompound var9) {
            int var10 = var9.getInt("state", 0);
            if (var10 >= 0 && var10 < var13.size()) {
               String var11 = (String)var13.get(var10);
               if (!var11.endsWith(":air") && !var11.endsWith(":structure_void")) {
                  NbtList var12 = var9.getListOrEmpty("pos");
                  if (var12.size() >= 3) {
                     var15.add(
                        org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0)
                           .l1I1IlllIlI("x", (double)var12.getInt(0, 0))
                           .l1I1IlllIlI("y", (double)var12.getInt(1, 0))
                           .l1I1IlllIlI("z", (double)var12.getInt(2, 0))
                           .l1I1IlllIlI("id", var11)
                           .ll11Il1II1III1lIll11ll11lIIl()
                     );
                     if (var15.size() >= 20000) {
                        break;
                     }
                  }
               }
            }
         }
      }

      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var18 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0)
         .l1I1IlllIlI("x", (double)(var2.size() > 0 ? var2.getInt(0, 0) : 0))
         .l1I1IlllIlI("y", (double)(var2.size() > 1 ? var2.getInt(1, 0) : 0))
         .l1I1IlllIlI("z", (double)(var2.size() > 2 ? var2.getInt(2, 0) : 0));
      return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0)
         .l1I1IlllIlI("size", var18.ll11Il1II1III1lIll11ll11lIIl())
         .l1I1IlllIlI("blocks", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var15))
         .l1I1IlllIlI("count", (double)var15.size())
         .ll11Il1II1III1lIll11ll11lIIl();
   }

   private static boolean lIIIlI1III1(ItemStack var0) {
      return !var0.isEmpty() && var0.isOf(Items.FIREWORK_ROCKET);
   }

   private static void tick() {
      if (mc().world == null) {
         lIl11IlIIl11IlIIll11Il1l11llI = 0L;
         lllIIIl11III1 = 20.0;
      }

      if (l11I1IIlIIIIlIlI) {
         l11I1IIlIIIIlIlI = false;
         l1I1IlllIlI(
            org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.llll1III1IIl,
            var0x -> {
               ArrayList var1x = new ArrayList();

               for (Object var3 : mc().inGameHud.getBossBarHud().bossBars.values()) {
                  ClientBossBar var4x = (ClientBossBar)var3;
                  var1x.add(
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x)
                        .l1I1IlllIlI("name", var4x.getName().getString())
                        .l1I1IlllIlI("percent", (double)var4x.getPercent())
                        .l1I1IlllIlI("color", var4x.getColor().getName())
                        .ll11Il1II1III1lIll11ll11lIIl()
                  );
               }

               return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x)
                  .l1I1IlllIlI("bars", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, var1x))
                  .ll11Il1II1III1lIll11ll11lIIl();
            }
         );
      }

      org.zenith.base.scripting.lIIl11l111lIIl1ll var0 = host();
      if (var0 != null) {
         long var1 = System.currentTimeMillis();

         for (java.util.Map.Entry var4 : new ArrayList<>(IllIlIIlIl.entrySet())) {
            org.zenith.base.scripting.IllI1l1l1 var5 = (org.zenith.base.scripting.IllI1l1l1)var4.getKey();
            Deque var6 = (Deque)var4.getValue();
            if (!var5.isRunning()) {
               var6.clear();
            } else {
               long[] var7 = lI1III1III1I1IIl1ll11111.computeIfAbsent(var5, var0x -> new long[]{0L, 1200L});
               if (!var6.isEmpty() && var1 >= var7[0] && mc().getNetworkHandler() != null) {
                  String var8 = (String)var6.pollFirst();

                  try {
                     IIlI1lIlI1I1l1I11l1lII1IIlI.FriendPreferences(var5);
                     if (var8.startsWith("/")) {
                        mc().getNetworkHandler().sendChatCommand(var8.substring(1));
                     } else {
                        mc().getNetworkHandler().sendChatMessage(var8);
                     }
                  } catch (RuntimeException var10) {
                     var6.addFirst(var8);
                  }

                  var7[0] = var1 + var7[1];
               }
            }
         }

         for (java.util.Map.Entry var14 : new ArrayList<>(IllI11I11ll.entrySet())) {
            org.zenith.base.scripting.IllI1l1l1 var17 = (org.zenith.base.scripting.IllI1l1l1)var14.getKey();
            ll1IlIIIII11l.IllI1l1l1 var20 = (ll1IlIIIII11l.IllI1l1l1)var14.getValue();
            if (!var17.isRunning()) {
               IllI11I11ll.remove(var17);
            } else {
               boolean var22 = mc().currentScreen instanceof HandledScreen && !(mc().currentScreen instanceof InventoryScreen);
               if (var22 && ++var20.l1ll1lIllI1IIIl1I >= 2) {
                  IllI11I11ll.remove(var17);
                  Scriptable var24 = IIlI1lIlI1I1l1I11l1lII1IIlI.UserSearchApi(var17);
                  var0.II1Il11l111II11IIl(var17, var20.IlI11I1ll1, Ill111IlI11l(var24), null);
               } else if (--var20.ticks <= 0) {
                  IllI11I11ll.remove(var17);
                  var0.II1Il11l111II11IIl(var17, var20.IlI11I1ll1, null, "контейнер не открылся");
               }
            }
         }

         for (java.util.Map.Entry var15 : new ArrayList<>(l1111IIIlllll111IlIIIIl.entrySet())) {
            org.zenith.base.scripting.IllI1l1l1 var18 = (org.zenith.base.scripting.IllI1l1l1)var15.getKey();
            if (!var18.isRunning()) {
               l1111IIIlllll111IlIIIIl.remove(var18);
            } else {
               for (ll1IlIIIII11l.l1I1IlllIlI var23 : new ArrayList((Collection)var15.getValue())) {
                  var23.l1I1IlllIlI(var0, var18);
                  if (var23.finished) {
                     ((List)var15.getValue()).remove(var23);
                  }
               }
            }
         }

         for (java.util.Map.Entry var16 : new ArrayList<>(IIII1lI1II.entrySet())) {
            org.zenith.base.scripting.IllI1l1l1 var19 = (org.zenith.base.scripting.IllI1l1l1)var16.getKey();
            if (!var19.isRunning()) {
               IIII1lI1II.remove(var19);
            } else {
               ((ll1IlIIIII11l.l1lll11l1l)var16.getValue()).l1I1IlllIlI(var0, var19);
            }
         }
      }
   }

   private static Object[] II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var0, Function<Scriptable, Object> var1) {
      Scriptable var2 = IIlI1lIlI1I1l1I11l1lII1IIlI.UserSearchApi(var0);
      if (var2 == null) {
         return new Object[0];
      }

      org.zenith.base.scripting.I1lIIII1III1lIlIl1l.IlI1Il111lIlIl11I();

      try {
         return new Object[]{var1.apply(var2)};
      } finally {
         Context.exit();
      }
   }

   private static int I1llI11ll1(String var0) {
      for (int var1 = 0; var1 < 36; var1++) {
         ItemStack var2 = llIl11llllIllIIll1lll1I1l().getInventory().getStack(var1);
         if (!var2.isEmpty() && Registries.ITEM.getId(var2.getItem()).toString().equals(var0)) {
            return var1;
         }
      }

      return -1;
   }

   private static int II1Il11l111II11IIl(ItemStack var0, ItemStack var1) {
      if (var0.isEmpty() != var1.isEmpty()) {
         return var0.isEmpty() ? 1 : -1;
      }

      if (var0.isEmpty()) {
         return 0;
      }

      int var2 = Registries.ITEM.getId(var0.getItem()).toString().compareTo(Registries.ITEM.getId(var1.getItem()).toString());
      return var2 != 0 ? var2 : Integer.compare(var1.getCount(), var0.getCount());
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static void II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var0, double var1, double var3, double var5) {
      ll1IlIIIII11l.l1lll11l1l var7 = IIII1lI1II.computeIfAbsent(var0, var0x -> new ll1IlIIIII11l.l1lll11l1l());
      var7.II111lIIIll1IIIl1lIl1Il111Il.clear();
      var7.II111lIIIll1IIIl1lIl1Il111Il.add(new double[]{var1, var3, var5});
      var7.index = 0;
      var7.l11l1IlI1IIl1I1l11111l1llI1I = false;
      var7.l1II1l1lIlIll = System.currentTimeMillis();
   }

   static synchronized void lI11lI1lI1I11IllI1() {
      if (!I111I1I1II1I1lllll1I1IlI11) {
         I111I1I1II1I1lllll1I1IlI11 = true;
         EventManager.main()
            .subscribe(l111IlI1IIIl11I1II1l1l.class, (byte)4, (var0, var1) -> l1I1IlllIlI(((l111IlI1IIIl11I1II1l1l)var1).lII11l1II11lllI111I1l1I1l1()));
         EventManager.main().subscribe(ChatReceiveEvent.class, (byte)4, (var0, var1) -> {
            ChatReceiveEvent var2 = (ChatReceiveEvent)var1;
            if (var2.I1I1111111I1l1lIll11() != null) {
               synchronized (I1IIIIlIll1Illlll1IIlIII) {
                  I1IIIIlIll1Illlll1IIlIII.addLast(new Object[]{System.currentTimeMillis(), var2.I1I1111111I1l1lIll11().getString()});

                  while (I1IIIIlIll1Illlll1IIlIII.size() > 300) {
                     I1IIIIlIll1Illlll1IIlIII.removeFirst();
                  }
               }
            }
         });
         EventManager.main().subscribe(ClientTickEvent.class, (byte)3, (var0, var1) -> tick());
      }
   }

   static Scriptable IllI1l1l1(Scriptable var0, String var1) {
      String var2 = l1Il1ll1l11I11lI1l1IIlI111lIll.matcher(var1).replaceAll("").strip();
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0).l1I1IlllIlI("raw", var2);
      Matcher var4 = II11l1IIIIlllIl111Il111.matcher(var2);
      if (var4.matches()) {
         return var3.l1I1IlllIlI("kind", "private")
            .l1I1IlllIlI("rank", "")
            .l1I1IlllIlI("name", var4.group(1))
            .l1I1IlllIlI("message", var4.group(2))
            .ll11Il1II1III1lIll11ll11lIIl();
      }

      var4 = I1l111l11IlIII11lIl1l11.matcher(var2);
      if (var4.matches()) {
         String var5 = var4.group(1).replaceAll("[\\[\\]]", " ").strip().replaceAll("\\s+", " ");
         return var3.l1I1IlllIlI("kind", "public")
            .l1I1IlllIlI("rank", var5)
            .l1I1IlllIlI("name", var4.group(2))
            .l1I1IlllIlI("message", var4.group(3))
            .ll11Il1II1III1lIll11ll11lIIl();
      }

      var4 = II1I111Ill11lllIl1lI1lI.matcher(var2);
      if (var4.matches()) {
         return var3.l1I1IlllIlI("kind", "public")
            .l1I1IlllIlI("rank", "")
            .l1I1IlllIlI("name", var4.group(1))
            .l1I1IlllIlI("message", var4.group(2))
            .ll11Il1II1III1lIll11ll11lIIl();
      }

      var4 = I1lI1l1IlllIl1lIlIlIl11IIl.matcher(var2);
      if (var4.matches()) {
         return var3.l1I1IlllIlI("kind", "public")
            .l1I1IlllIlI("rank", var4.group(1))
            .l1I1IlllIlI("name", var4.group(2))
            .l1I1IlllIlI("message", var4.group(3))
            .ll11Il1II1III1lIll11ll11lIIl();
      }

      var4 = IIIlII1I11lll1l11I1I1.matcher(var2);
      return var4.matches()
         ? var3.l1I1IlllIlI("kind", "public")
            .l1I1IlllIlI("rank", "")
            .l1I1IlllIlI("name", var4.group(1))
            .l1I1IlllIlI("message", var4.group(2))
            .ll11Il1II1III1lIll11ll11lIIl()
         : var3.l1I1IlllIlI("kind", "system").l1I1IlllIlI("rank", "").l1I1IlllIlI("name", "").l1I1IlllIlI("message", var2).ll11Il1II1III1lIll11ll11lIIl();
   }

   private static ClientPlayerEntity llIl11llllIllIIll1lll1I1l() {
      if (__avt == 23070) {
         return mc().player;
      } else {
         throw new IllegalStateException();
      }
   }

   private static Scriptable II1Il11l111II11IIl(Scriptable var0) {
      return null;
   }

   static void IllI1l1l1(Scriptable var0, ScriptableObject var1) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var2 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var1);
      var2.II1Il11l111II11IIl(
         "chunks",
         var1x -> {
            ArrayList var2x = new ArrayList();
            if (mc().world != null && llIl11llllIllIIll1lll1I1l() != null) {
               int var3 = MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 8), 1, 32);
               int var4 = llIl11llllIllIIll1lll1I1l().getBlockX() >> 4;
               int var5 = llIl11llllIllIIll1lll1I1l().getBlockZ() >> 4;

               for (int var6 = var4 - var3; var6 <= var4 + var3; var6++) {
                  for (int var7 = var5 - var3; var7 <= var5 + var3; var7++) {
                     if (mc().world.getChunkManager().isChunkLoaded(var6, var7)) {
                        var2x.add(
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0)
                              .l1I1IlllIlI("x", (double)var6)
                              .l1I1IlllIlI("z", (double)var7)
                              .ll11Il1II1III1lIll11ll11lIIl()
                        );
                     }
                  }
               }

               return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var2x);
            } else {
               return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var2x);
            }
         }
      );
      var2.II1Il11l111II11IIl(
         "isLoaded",
         var0x -> mc().world != null
            && mc()
               .world
               .getChunkManager()
               .isChunkLoaded(
                  MathHelper.floor(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0)) >> 4,
                  MathHelper.floor(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0)) >> 4
               )
      );
      var2.II1Il11l111II11IIl("heightAt", var0x -> {
         if (mc().world == null) {
            return -1.0;
         }

         int var1x = MathHelper.floor(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0));
         int var2x = MathHelper.floor(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0));
         return !mc().world.getChunkManager().isChunkLoaded(var1x >> 4, var2x >> 4) ? -1.0 : (double)mc().world.getTopY(Type.MOTION_BLOCKING, var1x, var2x);
      });
      var2.II1Il11l111II11IIl(
         "entitiesIn",
         var1x -> {
            ArrayList var2x = new ArrayList();
            if (mc().world == null) {
               return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var2x);
            }

            Box var3 = new Box(
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 3, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 4, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 5, 0.0)
            );
            if (var3.getLengthX() * var3.getLengthY() * var3.getLengthZ() > 1.6777216E7) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("область больше 256³ блоков");
            }

            boolean var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 6, false);

            for (Entity var6 : mc().world.getOtherEntities(llIl11llllIllIIll1lll1I1l(), var3, var1xx -> !var4 || var1xx instanceof LivingEntity)) {
               if (var2x.size() >= 512) {
                  break;
               }

               var2x.add(l1II1lIIlII.II1Il11l111II11IIl(var0, var6));
            }

            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var2x);
         }
      );
      var2.II1Il11l111II11IIl("nearest", var1x -> {
         if (mc().world != null && llIl11llllIllIIll1lll1I1l() != null) {
            String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "living").toLowerCase(Locale.ROOT);
            double var3 = MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 64.0), 1.0, 256.0);
            Entity var5 = null;
            double var6 = var3 * var3;

            for (Entity var9 : mc().world.getEntities()) {
               if (var9 != llIl11llllIllIIll1lll1I1l() && var9.isAlive() && II1Il11l111II11IIl(var9, var2x)) {
                  double var10 = var9.squaredDistanceTo(llIl11llllIllIIll1lll1I1l());
                  if (var10 <= var6) {
                     var6 = var10;
                     var5 = var9;
                  }
               }
            }

            return var5 == null ? null : l1II1lIIlII.II1Il11l111II11IIl(var0, var5);
         } else {
            return null;
         }
      });
   }

   private static void l1I1IlllIlI(Packet<?> var0) {
      if (mc().isOnThread()) {
         if (var0 instanceof WorldTimeUpdateS2CPacket) {
            long var11 = System.currentTimeMillis();
            if (lIl11IlIIl11IlIIll11Il1l11llI != 0L) {
               long var12 = var11 - lIl11IlIIl11IlIIll11Il1l11llI;
               if (var12 > 50L) {
                  double var13 = MathHelper.clamp(20000.0 / var12, 0.0, 20.0);
                  lllIIIl11III1 = lllIIIl11III1 * 0.7 + var13 * 0.3;
               }
            }

            lIl11IlIIl11IlIIll11Il1l11llI = var11;
         } else {
            if (var0 instanceof TitleS2CPacket var1) {
               if (!IlI11I1llI1IIlIIIIlII1l1.IllI1l1l1(org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.l11lII1I1II11I1111lIllII1IIIl)) {
                  return;
               }

               String var8 = var1.text() == null ? "" : var1.text().getString();
               l1I1IlllIlI(
                  org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.l11lII1I1II11I1111lIllII1IIIl,
                  var1x -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x)
                     .l1I1IlllIlI("kind", "title")
                     .l1I1IlllIlI("text", var8)
                     .ll11Il1II1III1lIll11ll11lIIl()
               );
            } else if (var0 instanceof SubtitleS2CPacket var2) {
               if (!IlI11I1llI1IIlIIIIlII1l1.IllI1l1l1(org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.l11lII1I1II11I1111lIllII1IIIl)) {
                  return;
               }

               String var14 = var2.text() == null ? "" : var2.text().getString();
               l1I1IlllIlI(
                  org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.l11lII1I1II11I1111lIllII1IIIl,
                  var1x -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x)
                     .l1I1IlllIlI("kind", "subtitle")
                     .l1I1IlllIlI("text", var14)
                     .ll11Il1II1III1lIll11ll11lIIl()
               );
            } else if (var0 instanceof OverlayMessageS2CPacket var3) {
               if (!IlI11I1llI1IIlIIIIlII1l1.IllI1l1l1(org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.IIl11l1lll)) {
                  return;
               }

               String var15 = var3.text() == null ? "" : var3.text().getString();
               l1I1IlllIlI(
                  org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.IIl11l1lll,
                  var1x -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x).l1I1IlllIlI("text", var15).ll11Il1II1III1lIll11ll11lIIl()
               );
            } else if (var0 instanceof BossBarS2CPacket) {
               l11I1IIlIIIIlIlI = true;
            } else if (var0 instanceof PlaySoundS2CPacket var4) {
               if (!IlI11I1llI1IIlIIIIlII1l1.IllI1l1l1(org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.l1l1Il11IlI1Il1l1II1)) {
                  return;
               }

               String var16 = ((SoundEvent)var4.getSound().value()).id().toString();
               l1I1IlllIlI(
                  org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.l1l1Il11IlI1Il1l1II1,
                  var2x -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x)
                     .l1I1IlllIlI("id", var16)
                     .l1I1IlllIlI("category", var4.getCategory().getName())
                     .l1I1IlllIlI("x", var4.getX())
                     .l1I1IlllIlI("y", var4.getY())
                     .l1I1IlllIlI("z", var4.getZ())
                     .l1I1IlllIlI("volume", (double)var4.getVolume())
                     .l1I1IlllIlI("pitch", (double)var4.getPitch())
                     .ll11Il1II1III1lIll11ll11lIIl()
               );
            } else if (var0 instanceof ItemPickupAnimationS2CPacket var5) {
               if (!IlI11I1llI1IIlIIIIlII1l1.IllI1l1l1(org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.l1111l1lIIlIllIllII1l)) {
                  return;
               }

               if (llIl11llllIllIIll1lll1I1l() == null || mc().world == null || var5.getCollectorEntityId() != llIl11llllIllIIll1lll1I1l().getId()) {
                  return;
               }

               ItemStack var9 = mc().world.getEntityById(var5.getEntityId()) instanceof ItemEntity var10 ? var10.getStack().copy() : ItemStack.EMPTY;
               int var22 = var5.getStackAmount();
               l1I1IlllIlI(org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.l1111l1lIIlIllIllII1l, var2x -> {
                  Scriptable var3x = (Scriptable)l1II1lIIlII.l1I1IlllIlI(var2x, var9);
                  var3x.put("picked", var3x, (double)var22);
                  return var3x;
               });
            } else if (var0 instanceof BlockUpdateS2CPacket var6) {
               if (mc().world == null || !IlI11I1llI1IIlIIIIlII1l1.IllI1l1l1(org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.lIl1I1IIIlll11Ill1)) {
                  return;
               }

               BlockPos var18 = var6.getPos();
               String var20 = Registries.BLOCK.getId(mc().world.getBlockState(var18).getBlock()).toString();
               String var23 = Registries.BLOCK.getId(var6.getState().getBlock()).toString();
               if (var20.equals(var23)) {
                  return;
               }

               l1I1IlllIlI(
                  org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.lIl1I1IIIlll11Ill1,
                  var3x -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x)
                     .l1I1IlllIlI("x", (double)var18.getX())
                     .l1I1IlllIlI("y", (double)var18.getY())
                     .l1I1IlllIlI("z", (double)var18.getZ())
                     .l1I1IlllIlI("id", var23)
                     .l1I1IlllIlI("previous", var20)
                     .ll11Il1II1III1lIll11ll11lIIl()
               );
            } else if (var0 instanceof OpenScreenS2CPacket var7) {
               if (!IlI11I1llI1IIlIIIIlII1l1.IllI1l1l1(org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.I1IIlIIIIIIll11llI1)) {
                  return;
               }

               String var19 = Registries.SCREEN_HANDLER.getId(var7.getScreenHandlerType()) == null
                  ? ""
                  : Registries.SCREEN_HANDLER.getId(var7.getScreenHandlerType()).toString();
               String var21 = var7.getName() == null ? "" : var7.getName().getString();
               l1I1IlllIlI(
                  org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1.I1IIlIIIIIIll11llI1,
                  var3x -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x)
                     .l1I1IlllIlI("type", var19)
                     .l1I1IlllIlI("title", var21)
                     .l1I1IlllIlI("syncId", (double)var7.getSyncId())
                     .ll11Il1II1III1lIll11ll11lIIl()
               );
            }
         }
      }
   }

   static Scriptable I1lIIII1III1lIlIl1l(org.zenith.base.scripting.IllI1l1l1 var0, org.zenith.base.scripting.lIIl11l111lIIl1ll var1, Scriptable var2) {
      lI11lI1lI1I11IllI1();
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
      var3.II1Il11l111II11IIl("load", var2x -> {
         if (var0.l1I1l1lIlIl1l1IlI1l11l() == null) {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("схематики доступны только скриптам-папкам");
         }

         Path var3x = var0.l1I1l1lIlIl1l1IlI1l11l().toAbsolutePath().normalize();
         Path var4 = var3x.resolve(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 0, "")).toAbsolutePath().normalize();
         if (var4.startsWith(var3x) && Files.isRegularFile(var4)) {
            try {
               if (Files.size(var4) > 4194304L) {
                  throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("схематика больше 4 МБ");
               }

               NbtCompound var5 = NbtIo.readCompressed(var4, NbtSizeTracker.of(67108864L));
               return II1Il11l111II11IIl(var2, var5);
            } catch (IOException var6) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("не удалось прочитать .nbt: " + var6.getMessage());
            }
         } else {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("нет файла " + org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 0, ""));
         }
      });
      var3.II1Il11l111II11IIl(
         "fromList",
         var1x -> {
            List var2x = org.zenith.base.scripting.l1I1IlllIlI.Ill111IlI11l(org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 0));
            ArrayList var3x = new ArrayList();

            for (Object var5 : var2x) {
               if (var5 instanceof Scriptable var6) {
                  var3x.add(
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2)
                        .l1I1IlllIlI("x", (double)((int)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var6, "x", 0.0)))
                        .l1I1IlllIlI("y", (double)((int)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var6, "y", 0.0)))
                        .l1I1IlllIlI("z", (double)((int)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var6, "z", 0.0)))
                        .l1I1IlllIlI("id", IllIII11lll1lIl11I(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var6, "id", "stone")))
                        .ll11Il1II1III1lIll11ll11lIIl()
                  );
               }
            }

            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2)
               .l1I1IlllIlI("blocks", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var3x))
               .l1I1IlllIlI("count", (double)var3x.size())
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      var3.II1Il11l111II11IIl(
         "build",
         var2x -> {
            Scriptable var3x = org.zenith.base.scripting.l1I1IlllIlI.l1lll11l1l(var2x, 0);
            if (var3x == null) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("schematic.build(схема, x, y, z[, опции])");
            }

            ArrayList var4 = new ArrayList();

            for (Object var6 : org.zenith.base.scripting.l1I1IlllIlI.Ill111IlI11l(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, "blocks"))) {
               if (var6 instanceof Scriptable var7) {
                  String var8 = IllIII11lll1lIl11I(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var7, "id", ""));
                  if (!var8.isEmpty() && !var8.endsWith(":air")) {
                     var4.add(
                        new ll1IlIIIII11l.II1Il11l111II11IIl(
                           (int)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var7, "x", 0.0),
                           (int)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var7, "y", 0.0),
                           (int)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var7, "z", 0.0),
                           var8
                        )
                     );
                  }
               }
            }

            if (var4.isEmpty()) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("в схеме нет блоков");
            }

            var4.sort(
               Comparator.comparingInt(ll1IlIIIII11l.II1Il11l111II11IIl::I11IIll1l1I1I1Il1I1)
                  .thenComparingInt(ll1IlIIIII11l.II1Il11l111II11IIl::IlIl1lll1Il11I1Illll1IIl)
                  .thenComparingInt(ll1IlIIIII11l.II1Il11l111II11IIl::ll1lI1l111I1ll1I1I)
            );
            ll1IlIIIII11l.l1I1IlllIlI var10 = new ll1IlIIIII11l.l1I1IlllIlI(
               var4,
               MathHelper.floor(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 1, 0.0)),
               MathHelper.floor(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 2, 0.0)),
               MathHelper.floor(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 3, 0.0))
            );
            Scriptable var11 = org.zenith.base.scripting.l1I1IlllIlI.l1lll11l1l(var2x, 4);
            var10.Il1lllII1lIllII11111l1l11l = var11 == null
               ? 1
               : (int)MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var11, "perTick", 1.0), 1.0, 4.0);
            var10.lIIll1IIl1IIII1111l11Illl1l1ll = var11 == null
               ? 1
               : (int)MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var11, "delay", 1.0), 0.0, 100.0);
            if (var11 != null) {
               Object var12 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var11, "onDone");
               Object var14 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var11, "onProgress");
               var10.I1llll1lIllll1I1l11II1Illll = var12 instanceof org.mozilla.javascript.Function var9 ? var9 : null;
               var10.I1I1llIIIll = var14 instanceof org.mozilla.javascript.Function var15 ? var15 : null;
            }

            List var13 = l1111IIIlllll111IlIIIIl.computeIfAbsent(var0, var0xx -> new ArrayList<>());
            if (var13.size() >= 4) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("у скрипта уже 4 стройки");
            }

            var13.add(var10);
            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2)
               .II1Il11l111II11IIl("pause", var1xx -> {
                  var10.l1lIlII11ll11lI = true;
                  return null;
               })
               .II1Il11l111II11IIl("resume", var1xx -> {
                  var10.l1lIlII11ll11lI = false;
                  return null;
               })
               .II1Il11l111II11IIl("stop", var1xx -> {
                  var10.finished = true;
                  return null;
               })
               .II1Il11l111II11IIl("done", var1xx -> var10.finished)
               .II1Il11l111II11IIl(
                  "progress",
                  var3xx -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2)
                     .l1I1IlllIlI("placed", (double)var10.index)
                     .l1I1IlllIlI("total", (double)var4.size())
                     .l1I1IlllIlI("stuck", var10.ll11111ll1ll1llI)
                     .l1I1IlllIlI("missing", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, new ArrayList<>(var10.I11IlIl1lI111IlIIlI1)))
                     .ll11Il1II1III1lIll11ll11lIIl()
               )
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      var3.II1Il11l111II11IIl("stopAll", var1x -> {
         List var2x = l1111IIIlllll111IlIIIIl.get(var0);
         if (var2x != null) {
            var2x.forEach(var0xx -> var0xx.finished = true);
         }

         return null;
      });
      return var3.ll11Il1II1III1lIll11ll11lIIl();
   }

   static void l1I1IlllIlI(org.zenith.base.scripting.IllI1l1l1 var0, Scriptable var1, ScriptableObject var2) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var2);
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1);
      var4.II1Il11l111II11IIl("boost", var0x -> {
         if (llIl11llllIllIIll1lll1I1l() != null && mc().interactionManager != null) {
            if (lIIIlI1III1(llIl11llllIllIIll1lll1I1l().getOffHandStack())) {
               mc().interactionManager.interactItem(llIl11llllIllIIll1lll1I1l(), Hand.OFF_HAND);
               return true;
            }

            int var1x = llIl11llllIllIIll1lll1I1l().getInventory().getSelectedSlot();

            for (int var2x = 0; var2x < 9; var2x++) {
               if (lIIIlI1III1(llIl11llllIllIIll1lll1I1l().getInventory().getStack(var2x))) {
                  llIl11llllIllIIll1lll1I1l().getInventory().setSelectedSlot(var2x);
                  mc().interactionManager.interactItem(llIl11llllIllIIll1lll1I1l(), Hand.MAIN_HAND);
                  llIl11llllIllIIll1lll1I1l().getInventory().setSelectedSlot(var1x);
                  return true;
               }
            }

            return false;
         } else {
            return false;
         }
      });
      var4.II1Il11l111II11IIl(
         "equipped", var0x -> llIl11llllIllIIll1lll1I1l() != null && llIl11llllIllIIll1lll1I1l().getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)
      );
      var4.II1Il11l111II11IIl("durability", var0x -> {
         if (llIl11llllIllIIll1lll1I1l() == null) {
            return 0.0;
         }

         ItemStack var1x = llIl11llllIllIIll1lll1I1l().getEquippedStack(EquipmentSlot.CHEST);
         return var1x.isOf(Items.ELYTRA) && var1x.getMaxDamage() > 0 ? (double)(var1x.getMaxDamage() - var1x.getDamage()) : 0.0;
      });
      var4.II1Il11l111II11IIl("gliding", var0x -> llIl11llllIllIIll1lll1I1l() != null && llIl11llllIllIIll1lll1I1l().isGliding());
      var3.l1I1IlllIlI("elytra", var4.ll11Il1II1III1lIll11ll11lIIl());
      var3.II1Il11l111II11IIl("nearbyBlocks", var1x -> {
         ArrayList var2x = new ArrayList();
         if (mc().world != null && llIl11llllIllIIll1lll1I1l() != null) {
            int var3x = MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 4), 1, 8);
            ArrayList var4x = new ArrayList();
            Object var5 = org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 1);
            if (var5 instanceof NativeArray) {
               for (Object var7 : org.zenith.base.scripting.l1I1IlllIlI.Ill111IlI11l(var5)) {
                  var4x.add(org.zenith.base.scripting.l1I1IlllIlI.Animation(var7));
               }
            } else if (!org.zenith.base.scripting.l1I1IlllIlI.MojangApi(var5)) {
               var4x.add(org.zenith.base.scripting.l1I1IlllIlI.Animation(var5));
            }

            for (BlockPos var11 : BlockPos.iterateOutwards(llIl11llllIllIIll1lll1I1l().getBlockPos(), var3x, var3x, var3x)) {
               BlockState var8 = mc().world.getBlockState(var11);
               if (!var8.isAir()) {
                  String var9 = Registries.BLOCK.getId(var8.getBlock()).toString();
                  if (var4x.isEmpty() || !var4x.stream().noneMatch(var1xx -> l1II1lIIlII.matches(var9, var1xx))) {
                     var2x.add(l1II1lIIlII.II1Il11l111II11IIl(var1, var11.toImmutable()));
                     if (var2x.size() >= 2000) {
                        break;
                     }
                  }
               }
            }

            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var2x);
         } else {
            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var2x);
         }
      });
   }

   public static final class II1Il11l111II11IIl {
      private final int llllI1IIll1l1lII1lll1lI11l1I1;
      private final int llII1Ill11l11;
      private final int l1lIlI111Il1lII1lIII;
      private final String Il1IIIIlII11lIllIlll1II11ll;
      private static final int __avt = 23070;

      public int ll1lI1l111I1ll1I1I() {
         return this.l1lIlI111Il1lII1lIII;
      }

      public String RotationManager() {
         return this.Il1IIIIlII11lIllIlll1II11ll;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "x=" + this.llllI1IIll1l1lII1lll1lI11l1I1 + ", " + "y=" + this.llII1Ill11l11 + ", " + "z=" + this.l1lIlI111Il1lII1lIII + ", " + "id=" + this.Il1IIIIlII11lIllIlll1II11ll + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.llllI1IIll1l1lII1lll1lI11l1I1, this.llII1Ill11l11, this.l1lIlI111Il1lII1lIII, this.Il1IIIIlII11lIllIlll1II11ll);
      }

      public int I11IIll1l1I1I1Il1I1() {
         return this.llII1Ill11l11;
      }

      private II1Il11l111II11IIl(int var1, int var2, int var3, String var4) {
         this.llllI1IIll1l1lII1lll1lI11l1I1 = var1;
         this.llII1Ill11l11 = var2;
         this.l1lIlI111Il1lII1lIII = var3;
         this.Il1IIIIlII11lIllIlll1II11ll = var4;
      }

      public int IlIl1lll1Il11I1Illll1IIl() {
         return this.llllI1IIll1l1lII1lll1lI11l1I1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class IllI1l1l1 {
      org.mozilla.javascript.Function IlI11I1ll1;
      int ticks;
      int l1ll1lIllI1IIIl1I;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class l1I1IlllIlI {
      final List<ll1IlIIIII11l.II1Il11l111II11IIl> IlIIII1l1I1lI111l1I1Il1I;
      final int lIlllII11I;
      final int l1IllIl11llI1lIlll;
      final int IIIl1ll111I11I1lIl;
      int index;
      int Il1lllII1lIllII11111l1l11l;
      int lIIll1IIl1IIII1111l11Illl1l1ll;
      int Il11l1lIl111l1I1Il1llIlI11I11;
      boolean l1lIlII11ll11lI;
      boolean finished;
      String ll11111ll1ll1llI = "";
      final List<String> I11IlIl1lI111IlIIlI1 = new ArrayList<>();
      org.mozilla.javascript.Function I1llll1lIllll1I1l11II1Illll;
      org.mozilla.javascript.Function I1I1llIIIll;
      private static final int __avt = 23070;

      void l1I1IlllIlI(org.zenith.base.scripting.lIIl11l111lIIl1ll var1, org.zenith.base.scripting.IllI1l1l1 var2) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         if (!this.finished && !this.l1lIlII11ll11lI && ll1IlIIIII11l.llIl11llllIllIIll1lll1I1l() != null && ll1IlIIIII11l.mc().world != null) {
            if (this.Il11l1lIl111l1I1Il1llIlI11I11 > 0) {
               this.Il11l1lIl111l1I1Il1llIlI11I11--;
            } else {
               int var3 = 0;

               while (var3 < this.Il1lllII1lIllII11111l1l11l && this.index < this.IlIIII1l1I1lI111l1I1Il1I.size()) {
                  ll1IlIIIII11l.II1Il11l111II11IIl var4 = this.IlIIII1l1I1lI111l1I1Il1I.get(this.index);
                  BlockPos var5 = new BlockPos(
                     this.lIlllII11I + var4.llllI1IIll1l1lII1lll1lI11l1I1,
                     this.l1IllIl11llI1lIlll + var4.llII1Ill11l11,
                     this.IIIl1ll111I11I1lIl + var4.l1lIlI111Il1lII1lIII
                  );
                  String var6 = Registries.BLOCK.getId(ll1IlIIIII11l.mc().world.getBlockState(var5).getBlock()).toString();
                  if (var6.equals(var4.Il1IIIIlII11lIllIlll1II11ll)) {
                     this.index++;
                  } else {
                     if (ll1IlIIIII11l.llIl11llllIllIIll1lll1I1l().getEyePos().squaredDistanceTo(Vec3d.ofCenter(var5)) > 20.25) {
                        this.ll11111ll1ll1llI = "далеко: подойди к " + var5.getX() + " " + var5.getY() + " " + var5.getZ();
                        return;
                     }

                     int var7 = ll1IlIIIII11l.I1llI11ll1(var4.Il1IIIIlII11lIllIlll1II11ll);
                     if (var7 < 0) {
                        if (!this.I11IlIl1lI111IlIIlI1.contains(var4.Il1IIIIlII11lIllIlll1II11ll)) {
                           this.I11IlIl1lI111IlIIlI1.add(var4.Il1IIIIlII11lIllIlll1II11ll);
                        }

                        this.ll11111ll1ll1llI = "нет блока " + var4.Il1IIIIlII11lIllIlll1II11ll;
                        this.index++;
                     } else {
                        if (var7 < 9) {
                           ll1IlIIIII11l.llIl11llllIllIIll1lll1I1l().getInventory().setSelectedSlot(var7);
                        } else {
                           ll1IlIIIII11l.mc()
                              .interactionManager
                              .clickSlot(
                                 ll1IlIIIII11l.llIl11llllIllIIll1lll1I1l().currentScreenHandler.syncId,
                                 IIlI1lIlI1I1l1I11l1lII1IIlI.IlII1lII1lIIIll(var7),
                                 ll1IlIIIII11l.llIl11llllIllIIll1lll1I1l().getInventory().getSelectedSlot(),
                                 SlotActionType.SWAP,
                                 ll1IlIIIII11l.llIl11llllIllIIll1lll1I1l()
                              );
                        }

                        boolean var8 = I1IIl1lllI1111I1ll.l1lll11l1l(var5);
                        this.ll11111ll1ll1llI = var8
                           ? ""
                           : "не встаёт "
                              + var4.Il1IIIIlII11lIllIlll1II11ll
                              + " в "
                              + var5.getX()
                              + " "
                              + var5.getY()
                              + " "
                              + var5.getZ()
                              + " — нужна опора рядом";
                        this.index++;
                        var3++;
                     }
                  }
               }

               this.Il11l1lIl111l1I1Il1llIlI11I11 = this.lIIll1IIl1IIII1111l11Illl1l1ll;
               if (this.I1I1llIIIll != null && var3 > 0) {
                  var1.II1Il11l111II11IIl(var2, this.I1I1llIIIll, (double)this.index, (double)this.IlIIII1l1I1lI111l1I1Il1I.size());
               }

               if (this.index >= this.IlIIII1l1I1lI111l1I1Il1I.size()) {
                  this.finished = true;
                  if (this.I1llll1lIllll1I1l11II1Illll != null) {
                     Scriptable var9 = IIlI1lIlI1I1l1I11l1lII1IIlI.UserSearchApi(var2);
                     if (var9 != null) {
                        var1.II1Il11l111II11IIl(
                           var2,
                           this.I1llll1lIllll1I1l11II1Illll,
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var9, new ArrayList<>(this.I11IlIl1lI111IlIIlI1))
                        );
                     }
                  }
               }
            }
         }
      }

      l1I1IlllIlI(List<ll1IlIIIII11l.II1Il11l111II11IIl> var1, int var2, int var3, int var4) {
         this.IlIIII1l1I1lI111l1I1Il1I = var1;
         this.lIlllII11I = var2;
         this.l1IllIl11llI1lIlll = var3;
         this.IIIl1ll111I11I1lIl = var4;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1lll11l1l {
      final List<double[]> II111lIIIll1IIIl1lIl1Il111Il = new ArrayList<>();
      int index;
      boolean l11l1IlI1IIl1I1l11111l1llI1I;
      long l1II1l1lIlIll;
      org.mozilla.javascript.Function IIlll1II1IllIlIII1111111Il1I;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      void l1I1IlllIlI(org.zenith.base.scripting.lIIl11l111lIIl1ll var1, org.zenith.base.scripting.IllI1l1l1 var2) {
         if (__avt == 23070) {
            if (!this.II111lIIIll1IIIl1lIl1Il111Il.isEmpty()
               && ll1IlIIIII11l.llIl11llllIllIIll1lll1I1l() != null
               && this.index < this.II111lIIIll1IIIl1lIl1Il111Il.size()) {
               if (System.currentTimeMillis() - this.l1II1l1lIlIll >= 600L) {
                  double[] var3 = this.II111lIIIll1IIIl1lIl1Il111Il.get(this.index);
                  double var4 = Math.sqrt(
                     ll1IlIIIII11l.llIl11llllIllIIll1lll1I1l()
                        .squaredDistanceTo(var3[0] + 0.5, Double.isNaN(var3[1]) ? ll1IlIIIII11l.llIl11llllIllIIll1lll1I1l().getY() : var3[1], var3[2] + 0.5)
                  );
                  boolean var6 = ll1IlIIIII11l.Il1IllII1I1I1l11l1ll1l1I111();
                  if (!(var4 > 2.5) || !var6) {
                     if (var4 > 2.5 && !var6) {
                        this.II111lIIIll1IIIl1lIl1Il111Il.clear();
                        if (this.IIlll1II1IllIlIII1111111Il1I != null) {
                           var1.II1Il11l111II11IIl(var2, this.IIlll1II1IllIlIII1111111Il1I, (double)this.index, false);
                        }
                     } else {
                        int var7 = this.index++;
                        if (this.index >= this.II111lIIIll1IIIl1lIl1Il111Il.size() && this.l11l1IlI1IIl1I1l11111l1llI1I) {
                           this.index = 0;
                        }

                        if (this.IIlll1II1IllIlIII1111111Il1I != null) {
                           var1.II1Il11l111II11IIl(var2, this.IIlll1II1IllIlIII1111111Il1I, (double)var7, true);
                        }

                        if (this.index < this.II111lIIIll1IIIl1lIl1Il111Il.size()) {
                           ll1IlIIIII11l.ItemFilter(this.II111lIIIll1IIIl1lIl1Il111Il.get(this.index));
                           this.l1II1l1lIlIll = System.currentTimeMillis();
                        } else {
                           this.II111lIIIll1IIIl1lIl1Il111Il.clear();
                        }
                     }
                  }
               }
            }
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
