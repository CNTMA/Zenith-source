package org.zenith;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import java.util.function.BiFunction;
import java.util.function.Supplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;
import org.zenith.base.scripting.ScriptModule;
import org.zenith.client.screens.nlgui.NLMenuScreen;

public final class IIlI1lIlI1I1l1I11l1lII1IIlI {
   private static final Map<org.zenith.base.scripting.IllI1l1l1, Scriptable> ll1I1I11IIl11I1lI1lll111II1I = new WeakHashMap<>();
   private static final Map<KeyBinding, int[]> Ill1Il1111 = new IdentityHashMap<>();
   private static final Map<KeyBinding, org.zenith.base.scripting.IllI1l1l1> lll1IIIIIl1I11I1llllIl1II1l = new IdentityHashMap<>();
   private static final Map<org.zenith.base.scripting.IllI1l1l1, long[]> IIl1lll1IIlll = new WeakHashMap<>();
   private static final int __avt = __aetherealVaultGate();

   static ClientPlayerEntity llIl11llllIllIIll1lll1I1l() {
      return mc().player;
   }

   static int IlII1lII1lIIIll(int var0) {
      if (llIl11llllIllIIll1lll1I1l() == null || llIl11llllIllIIll1lll1I1l().currentScreenHandler != llIl11llllIllIIll1lll1I1l().playerScreenHandler) {
         return var0;
      } else if (var0 < 9) {
         return 36 + var0;
      } else if (var0 < 36) {
         return var0;
      } else if (var0 == 40) {
         return 45;
      } else {
         return var0 < 40 ? 44 - var0 : var0;
      }
   }

   static MinecraftClient mc() {
      if (__avt == 23070) {
         return MinecraftClient.getInstance();
      } else {
         throw new IllegalStateException();
      }
   }

   static Scriptable I1lIIII1III1lIlIl1l(Scriptable var0) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var1 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0);
      var1.II1Il11l111II11IIl("fps", var0x -> (double)mc().getCurrentFps());
      var1.II1Il11l111II11IIl("paused", var0x -> mc().isPaused());
      var1.II1Il11l111II11IIl("width", var0x -> (double)mc().getWindow().getScaledWidth());
      var1.II1Il11l111II11IIl("height", var0x -> (double)mc().getWindow().getScaledHeight());
      var1.II1Il11l111II11IIl("windowWidth", var0x -> (double)mc().getWindow().getWidth());
      var1.II1Il11l111II11IIl("windowHeight", var0x -> (double)mc().getWindow().getHeight());
      var1.II1Il11l111II11IIl("fov", var0x -> (double)((Integer)mc().options.getFov().getValue()).intValue());
      var1.II1Il11l111II11IIl("sensitivity", var0x -> mc().options.getMouseSensitivity().getValue());
      var1.II1Il11l111II11IIl("renderDistance", var0x -> (double)((Integer)mc().options.getViewDistance().getValue()).intValue());
      var1.II1Il11l111II11IIl("time", var0x -> (double)System.currentTimeMillis());
      return var1.ll11Il1II1III1lIll11ll11lIIl();
   }

   private static Object l1I1IlllIlI(org.zenith.base.scripting.IllI1l1l1 var0, String var1, String var2) {
      Il1II1lIlll11II1111II1 var3 = II1Il11l111II11IIl.l1I1IlllIlI().CaptchaLogger();
      if (var3 != null) {
         var3.II1Il11l111II11IIl(var1, Text.literal(var0.PreRenderTickEvent() + ": " + var2));
      }

      return null;
   }

   private static KeyBinding I11llllI1I1lII1Ill1(String var0) {
      GameOptions var1 = mc().options;

      return switch (var0.toLowerCase(Locale.ROOT)) {
         case "forward" -> var1.forwardKey;
         case "back" -> var1.backKey;
         case "left" -> var1.leftKey;
         case "right" -> var1.rightKey;
         case "jump" -> var1.jumpKey;
         case "sneak" -> var1.sneakKey;
         case "sprint" -> var1.sprintKey;
         case "attack" -> var1.attackKey;
         case "use" -> var1.useKey;
         case "drop" -> var1.dropKey;
         case "swap" -> var1.swapHandsKey;
         case "inventory" -> var1.inventoryKey;
         case "pick" -> var1.pickItemKey;
         default -> throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("неизвестная клавиша действия: " + var0);
      };
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static Scriptable l1IIl11lI(Scriptable var0) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var1 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0);
      var1.II1Il11l111II11IIl("exists", var0x -> mc().world != null);
      var1.II1Il11l111II11IIl("time", var0x -> mc().world == null ? 0.0 : mc().world.getTimeOfDay());
      var1.II1Il11l111II11IIl("day", var0x -> mc().world == null ? 0.0 : mc().world.getTimeOfDay() / 24000L);
      var1.II1Il11l111II11IIl("dimension", var0x -> mc().world == null ? "" : mc().world.getRegistryKey().getValue().toString());
      var1.II1Il11l111II11IIl("raining", var0x -> mc().world != null && mc().world.isRaining());
      var1.II1Il11l111II11IIl("thundering", var0x -> mc().world != null && mc().world.isThundering());
      var1.II1Il11l111II11IIl("players", var1x -> {
         ArrayList var2 = new ArrayList();
         if (mc().world != null) {
            for (PlayerEntity var4 : mc().world.getPlayers()) {
               if (var4 != mc().player && var2.size() < 512) {
                  var2.add(l1II1lIIlII.II1Il11l111II11IIl(var0, var4));
               }
            }
         }

         return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var2);
      });
      var1.II1Il11l111II11IIl(
         "entities",
         var1x -> {
            ArrayList var2 = new ArrayList();
            boolean var3 = !org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0)
               || org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, true);
            double var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 128.0);
            if (mc().world != null && llIl11llllIllIIll1lll1I1l() != null) {
               for (Entity var7 : mc().world.getEntities()) {
                  if (var7 != llIl11llllIllIIll1lll1I1l()
                     && (!var3 || var7 instanceof LivingEntity)
                     && !(var7.squaredDistanceTo(llIl11llllIllIIll1lll1I1l()) > var4 * var4)) {
                     if (var2.size() >= 1024) {
                        break;
                     }

                     var2.add(l1II1lIIlII.II1Il11l111II11IIl(var0, var7));
                  }
               }
            }

            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var2);
         }
      );
      var1.II1Il11l111II11IIl(
         "entity",
         var1x -> mc().world == null
            ? null
            : l1II1lIIlII.II1Il11l111II11IIl(var0, mc().world.getEntityById(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, -1)))
      );
      var1.II1Il11l111II11IIl(
         "block",
         var1x -> l1II1lIIlII.II1Il11l111II11IIl(
            var0,
            BlockPos.ofFloored(
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0)
            )
         )
      );
      var1.II1Il11l111II11IIl(
         "blockAt",
         var1x -> l1II1lIIlII.II1Il11l111II11IIl(
            var0,
            BlockPos.ofFloored(
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0)
            )
         )
      );
      var1.II1Il11l111II11IIl(
         "blockId",
         var0x -> {
            if (mc().world == null) {
               return "minecraft:air";
            }

            BlockPos var1x = BlockPos.ofFloored(
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0)
            );
            return Registries.BLOCK.getId(mc().world.getBlockState(var1x).getBlock()).toString();
         }
      );
      var1.II1Il11l111II11IIl("findBlocks", var1x -> {
         ArrayList var2 = new ArrayList();
         if (mc().world != null && llIl11llllIllIIll1lll1I1l() != null) {
            String var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "");
            int var4 = MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 8), 1, 24);
            int var5 = MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 256), 1, 2048);
            BlockPos var6 = llIl11llllIllIIll1lll1I1l().getBlockPos();

            for (BlockPos var8 : BlockPos.iterateOutwards(var6, var4, var4, var4)) {
               if (l1II1lIIlII.matches(Registries.BLOCK.getId(mc().world.getBlockState(var8).getBlock()).toString(), var3)) {
                  var2.add(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var8.getX(), var8.getY(), var8.getZ()));
                  if (var2.size() >= var5) {
                     break;
                  }
               }
            }

            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var2);
         } else {
            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var2);
         }
      });
      var1.II1Il11l111II11IIl(
         "raycast",
         var1x -> {
            if (llIl11llllIllIIll1lll1I1l() == null) {
               return l1II1lIIlII.II1Il11l111II11IIl(var0, (HitResult)null);
            }

            float var2 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, llIl11llllIllIIll1lll1I1l().getYaw());
            float var3 = (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, llIl11llllIllIIll1lll1I1l().getPitch());
            double var4 = MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 4.5), 0.1, 256.0);
            Vec3d var6 = llIl11llllIllIIll1lll1I1l().getEyePos();
            Vec3d var7 = var6.add(Vec3d.fromPolar(var3, var2).multiply(var4));
            return l1II1lIIlII.II1Il11l111II11IIl(
               var0, l1II1lIIlII.II1Il11l111II11IIl(var6, var7, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 3, false))
            );
         }
      );
      var1.II1Il11l111II11IIl(
         "raycastBetween",
         var1x -> {
            Vec3d var2 = new Vec3d(
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0)
            );
            Vec3d var3 = new Vec3d(
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 3, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 4, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 5, 0.0)
            );
            if (var2.squaredDistanceTo(var3) > 65536.0) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("луч длиннее 256 блоков");
            } else {
               return l1II1lIIlII.II1Il11l111II11IIl(
                  var0, l1II1lIIlII.II1Il11l111II11IIl(var2, var3, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 6, false))
               );
            }
         }
      );
      return var1.ll11Il1II1III1lIll11ll11lIIl();
   }

   static Scriptable l1lll11l1l(org.zenith.base.scripting.IllI1l1l1 var0, org.zenith.base.scripting.lIIl11l111lIIl1ll var1, Scriptable var2) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2);
      var3.II1Il11l111II11IIl(
         "msg",
         var1x -> {
            if (llIl11llllIllIIll1lll1I1l() != null) {
               llIl11llllIllIIll1lll1I1l()
                  .sendMessage(
                     Text.literal("§7[§b" + var0.PreRenderTickEvent() + "§7]§r " + org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "")), false
                  );
            }

            return null;
         }
      );
      var3.II1Il11l111II11IIl("info", var1x -> l1I1IlllIlI(var0, "i", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "")));
      var3.II1Il11l111II11IIl("success", var1x -> l1I1IlllIlI(var0, "b", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "")));
      var3.II1Il11l111II11IIl("warn", var1x -> l1I1IlllIlI(var0, "range", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "")));
      var3.II1Il11l111II11IIl("error", var1x -> l1I1IlllIlI(var0, "range", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "")));
      var3.II1Il11l111II11IIl("say", var1x -> {
         org.zenith.base.scripting.l1IIl11lI.lIll1Il1lll111l11l1I1llllI(var0, "chat");
         if (mc().getNetworkHandler() == null) {
            return false;
         }

         String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "");
         if (!var2x.isBlank() && var2x.length() <= 256) {
            FriendPreferences(var0);
            if (var2x.startsWith("/")) {
               mc().getNetworkHandler().sendChatCommand(var2x.substring(1));
            } else {
               mc().getNetworkHandler().sendChatMessage(var2x);
            }

            return true;
         } else {
            return false;
         }
      });
      var3.II1Il11l111II11IIl("command", var1x -> {
         org.zenith.base.scripting.l1IIl11lI.lIll1Il1lll111l11l1I1llllI(var0, "chat");
         if (mc().getNetworkHandler() == null) {
            return false;
         }

         String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "");
         if (var2x.startsWith("/")) {
            var2x = var2x.substring(1);
         }

         if (!var2x.isBlank() && var2x.length() <= 256) {
            FriendPreferences(var0);
            mc().getNetworkHandler().sendChatCommand(var2x);
            return true;
         } else {
            return false;
         }
      });
      var3.II1Il11l111II11IIl("username", var0x -> mc().getSession().getUsername());
      var3.II1Il11l111II11IIl("server", var0x -> mc().getCurrentServerEntry() == null ? "" : mc().getCurrentServerEntry().address);
      var3.II1Il11l111II11IIl("fps", var0x -> (double)mc().getCurrentFps());
      var3.II1Il11l111II11IIl("ping", var0x -> {
         if (llIl11llllIllIIll1lll1I1l() != null && mc().getNetworkHandler() != null) {
            PlayerListEntry var1x = mc().getNetworkHandler().getPlayerListEntry(llIl11llllIllIIll1lll1I1l().getUuid());
            return var1x == null ? 0.0 : var1x.getLatency();
         } else {
            return 0.0;
         }
      });
      var3.II1Il11l111II11IIl("inGame", var0x -> mc().world != null && llIl11llllIllIIll1lll1I1l() != null);
      var3.II1Il11l111II11IIl("screen", var0x -> l1I1IlllIlI(mc().currentScreen));
      var3.II1Il11l111II11IIl("screenOpen", var0x -> mc().currentScreen != null);
      var3.II1Il11l111II11IIl("width", var0x -> (double)mc().getWindow().getScaledWidth());
      var3.II1Il11l111II11IIl("height", var0x -> (double)mc().getWindow().getScaledHeight());
      var3.II1Il11l111II11IIl(
         "isFriend",
         var0x -> II1Il11l111II11IIl.l1I1IlllIlI()
            .l1IIIIl1lII1IlIIIll1()
            .l1l1I1I1II1Il1l1lI(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, ""))
      );
      var3.II1Il11l111II11IIl("setClipboard", var1x -> {
         org.zenith.base.scripting.l1IIl11lI.lIll1Il1lll111l11l1I1llllI(var0, "clipboard");
         mc().keyboard.setClipboard(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, ""));
         return null;
      });
      var3.II1Il11l111II11IIl("modules", var1x -> {
         ArrayList var2x = new ArrayList();

         for (Module var4 : II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().l111lll1lIlIIIIll1Il1IlIl1()) {
            if (!var4.isHidden()) {
               var2x.add(var4.getName());
            }
         }

         return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2, var2x);
      });
      var3.II1Il11l111II11IIl(
         "module",
         var2x -> {
            Module var3x = II1Il11l111II11IIl.l1I1IlllIlI()
               .l1IIl11lI()
               .l1lI1IIlI1lI1l11I11IlII111(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 0, ""));
            if (var3x == null) {
               return null;
            }

            boolean var4 = var3x instanceof ScriptModule var5 && var5.lll1I1lIl1l1III11l1IIII() != var0;
            return II1Il11l111II11IIl(var0, var2, var3x, var4);
         }
      );
      return var3.ll11Il1II1III1lIll11ll11lIIl();
   }

   public Vec3d lIIll1llIll11I11Il() {
      return null;
   }

   private static Object lIIl11l111lIIl1ll(Object[] var0) {
      return null;
   }

   private static SlotActionType IlI11I1llI1IIlIIIIlII1l1(String var0) {
      return switch (var0.toLowerCase(Locale.ROOT)) {
         case "quick_move", "quickmove", "shift" -> SlotActionType.QUICK_MOVE;
         case "swap" -> SlotActionType.SWAP;
         case "clone" -> SlotActionType.CLONE;
         case "throw" -> SlotActionType.THROW;
         case "quick_craft" -> SlotActionType.QUICK_CRAFT;
         case "pickup_all" -> SlotActionType.PICKUP_ALL;
         default -> SlotActionType.PICKUP;
      };
   }

   public static void ll1l1IIlIl1Il1() {
      if (!Ill1Il1111.isEmpty()) {
         for (Entry var1 : new HashMap<>(Ill1Il1111).entrySet()) {
            int[] var2 = (int[])var1.getValue();
            var2[0]--;
            if (var2[0] <= 0) {
               II1Il11l111II11IIl((KeyBinding)var1.getKey());
            } else {
               ((KeyBinding)var1.getKey()).setPressed(true);
            }
         }
      }
   }

   private static void II1Il11l111II11IIl(KeyBinding var0) {
      Ill1Il1111.remove(var0);
      lll1IIIIIl1I11I1llllIl1II1l.remove(var0);
      long var1 = mc().getWindow().getHandle();
      Key var3 = InputUtil.fromTranslationKey(var0.getBoundKeyTranslationKey());
      boolean var4 = var3.getCategory() == Type.MOUSE
         ? GLFW.glfwGetMouseButton(var1, var3.getCode()) == 1
         : var3.getCode() >= 0 && InputUtil.isKeyPressed(mc().getWindow(), var3.getCode());
      var0.setPressed(var4);
   }

   private static Hand lIIl11l111lIIl1ll(Object[] var0, int var1) {
      return "off".equalsIgnoreCase(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var1, "main")) ? Hand.OFF_HAND : Hand.MAIN_HAND;
   }

   public static String l1I1IlllIlI(Screen var0) {
      if (var0 == null) {
         return "";
      } else if (var0 instanceof ChatScreen) {
         return "chat";
      } else if (var0 instanceof InventoryScreen) {
         return "inventory";
      } else if (var0 instanceof CreativeInventoryScreen) {
         return "creative";
      } else if (var0 instanceof HandledScreen) {
         return "container";
      } else if (var0 instanceof GameMenuScreen) {
         return "pause";
      } else if (var0 instanceof DeathScreen) {
         return "death";
      } else if (var0 instanceof TitleScreen) {
         return "title";
      } else {
         return var0 instanceof NLMenuScreen ? "clickgui" : "other";
      }
   }

   static Scriptable lIIl11l111lIIl1ll(org.zenith.base.scripting.IllI1l1l1 var0, Scriptable var1) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var2 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1);
      var2.II1Il11l111II11IIl("press", var1x -> {
         KeyBinding var2x = I11llllI1I1lII1Ill1(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, ""));
         int var3 = MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 1), 1, 1200);
         var2x.setPressed(true);
         if (var3 == 1 && !var2x.isUnbound()) {
            KeyBinding.onKeyPressed(InputUtil.fromTranslationKey(var2x.getBoundKeyTranslationKey()));
         }

         Ill1Il1111.put(var2x, new int[]{var3});
         lll1IIIIIl1I11I1llllIl1II1l.put(var2x, var0);
         return null;
      });
      var2.II1Il11l111II11IIl("hold", var1x -> {
         KeyBinding var2x = I11llllI1I1lII1Ill1(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, ""));
         var2x.setPressed(true);
         Ill1Il1111.put(var2x, new int[]{MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 1), 1, 1200)});
         lll1IIIIIl1I11I1llllIl1II1l.put(var2x, var0);
         return null;
      });
      var2.II1Il11l111II11IIl("release", var0x -> {
         KeyBinding var1x = I11llllI1I1lII1Ill1(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, ""));
         II1Il11l111II11IIl(var1x);
         return null;
      });
      var2.II1Il11l111II11IIl("isDown", var0x -> I11llllI1I1lII1Ill1(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "")).isPressed());
      var2.II1Il11l111II11IIl(
         "keyDown", var0x -> InputUtil.isKeyPressed(mc().getWindow(), org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, -1))
      );
      var2.II1Il11l111II11IIl(
         "mouseDown",
         var0x -> GLFW.glfwGetMouseButton(mc().getWindow().getHandle(), org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0)) == 1
      );
      var2.II1Il11l111II11IIl("keyName", var0x -> {
         int var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, -1);
         return var1x < 0 ? "" : Type.KEYSYM.createFromCode(var1x).getLocalizedText().getString();
      });
      var0.II1Il11l111II11IIl(() -> {
         for (Entry var2x : new HashMap<>(lll1IIIIIl1I11I1llllIl1II1l).entrySet()) {
            if (var2x.getValue() == var0) {
               II1Il11l111II11IIl((KeyBinding)var2x.getKey());
            }
         }
      });
      return var2.ll11Il1II1III1lIll11ll11lIIl();
   }

   static Scriptable l1lll11l1l(org.zenith.base.scripting.IllI1l1l1 var0, Scriptable var1) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var2 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1);
      var2.II1Il11l111II11IIl("exists", var0x -> mc().player != null);
      var2.II1Il11l111II11IIl("name", var0x -> mc().getSession().getUsername());
      var2.II1Il11l111II11IIl("x", var0x -> llIl11llllIllIIll1lll1I1l() == null ? 0.0 : llIl11llllIllIIll1lll1I1l().getX());
      var2.II1Il11l111II11IIl("y", var0x -> llIl11llllIllIIll1lll1I1l() == null ? 0.0 : llIl11llllIllIIll1lll1I1l().getY());
      var2.II1Il11l111II11IIl("z", var0x -> llIl11llllIllIIll1lll1I1l() == null ? 0.0 : llIl11llllIllIIll1lll1I1l().getZ());
      var2.II1Il11l111II11IIl(
         "pos",
         var1x -> llIl11llllIllIIll1lll1I1l() == null
            ? org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, 0.0, 0.0, 0.0)
            : org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(
               var1, llIl11llllIllIIll1lll1I1l().getX(), llIl11llllIllIIll1lll1I1l().getY(), llIl11llllIllIIll1lll1I1l().getZ()
            )
      );
      var2.II1Il11l111II11IIl("eyeY", var0x -> llIl11llllIllIIll1lll1I1l() == null ? 0.0 : llIl11llllIllIIll1lll1I1l().getEyeY());
      var2.II1Il11l111II11IIl("velocity", var1x -> {
         if (llIl11llllIllIIll1lll1I1l() == null) {
            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, 0.0, 0.0, 0.0);
         }

         Vec3d var2x = llIl11llllIllIIll1lll1I1l().getVelocity();
         return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var2x.x, var2x.y, var2x.z);
      });
      var2.II1Il11l111II11IIl("speed", var0x -> {
         if (llIl11llllIllIIll1lll1I1l() == null) {
            return 0.0;
         }

         Vec3d var1x = llIl11llllIllIIll1lll1I1l().getVelocity();
         return Math.sqrt(var1x.x * var1x.x + var1x.z * var1x.z);
      });
      var2.II1Il11l111II11IIl("yaw", var0x -> llIl11llllIllIIll1lll1I1l() == null ? 0.0 : llIl11llllIllIIll1lll1I1l().getYaw());
      var2.II1Il11l111II11IIl("pitch", var0x -> llIl11llllIllIIll1lll1I1l() == null ? 0.0 : llIl11llllIllIIll1lll1I1l().getPitch());
      var2.II1Il11l111II11IIl("health", var0x -> llIl11llllIllIIll1lll1I1l() == null ? 0.0 : llIl11llllIllIIll1lll1I1l().getHealth());
      var2.II1Il11l111II11IIl("maxHealth", var0x -> llIl11llllIllIIll1lll1I1l() == null ? 0.0 : llIl11llllIllIIll1lll1I1l().getMaxHealth());
      var2.II1Il11l111II11IIl("absorption", var0x -> llIl11llllIllIIll1lll1I1l() == null ? 0.0 : llIl11llllIllIIll1lll1I1l().getAbsorptionAmount());
      var2.II1Il11l111II11IIl("armor", var0x -> llIl11llllIllIIll1lll1I1l() == null ? 0.0 : llIl11llllIllIIll1lll1I1l().getArmor());
      var2.II1Il11l111II11IIl("hunger", var0x -> llIl11llllIllIIll1lll1I1l() == null ? 0.0 : llIl11llllIllIIll1lll1I1l().getHungerManager().getFoodLevel());
      var2.II1Il11l111II11IIl(
         "saturation", var0x -> llIl11llllIllIIll1lll1I1l() == null ? 0.0 : llIl11llllIllIIll1lll1I1l().getHungerManager().getSaturationLevel()
      );
      var2.II1Il11l111II11IIl("level", var0x -> llIl11llllIllIIll1lll1I1l() == null ? 0.0 : llIl11llllIllIIll1lll1I1l().experienceLevel);
      var2.II1Il11l111II11IIl("onGround", var0x -> llIl11llllIllIIll1lll1I1l() != null && llIl11llllIllIIll1lll1I1l().isOnGround());
      var2.II1Il11l111II11IIl("sneaking", var0x -> llIl11llllIllIIll1lll1I1l() != null && llIl11llllIllIIll1lll1I1l().isSneaking());
      var2.II1Il11l111II11IIl("sprinting", var0x -> llIl11llllIllIIll1lll1I1l() != null && llIl11llllIllIIll1lll1I1l().isSprinting());
      var2.II1Il11l111II11IIl("gliding", var0x -> llIl11llllIllIIll1lll1I1l() != null && llIl11llllIllIIll1lll1I1l().isGliding());
      var2.II1Il11l111II11IIl("swimming", var0x -> llIl11llllIllIIll1lll1I1l() != null && llIl11llllIllIIll1lll1I1l().isSwimming());
      var2.II1Il11l111II11IIl("inWater", var0x -> llIl11llllIllIIll1lll1I1l() != null && llIl11llllIllIIll1lll1I1l().isTouchingWater());
      var2.II1Il11l111II11IIl("inLava", var0x -> llIl11llllIllIIll1lll1I1l() != null && llIl11llllIllIIll1lll1I1l().isInLava());
      var2.II1Il11l111II11IIl("onFire", var0x -> llIl11llllIllIIll1lll1I1l() != null && llIl11llllIllIIll1lll1I1l().isOnFire());
      var2.II1Il11l111II11IIl("usingItem", var0x -> llIl11llllIllIIll1lll1I1l() != null && llIl11llllIllIIll1lll1I1l().isUsingItem());
      var2.II1Il11l111II11IIl("riding", var0x -> llIl11llllIllIIll1lll1I1l() != null && llIl11llllIllIIll1lll1I1l().hasVehicle());
      var2.II1Il11l111II11IIl("creative", var0x -> llIl11llllIllIIll1lll1I1l() != null && llIl11llllIllIIll1lll1I1l().isCreative());
      var2.II1Il11l111II11IIl("flying", var0x -> llIl11llllIllIIll1lll1I1l() != null && llIl11llllIllIIll1lll1I1l().getAbilities().flying);
      var2.II1Il11l111II11IIl("hurtTime", var0x -> llIl11llllIllIIll1lll1I1l() == null ? 0.0 : llIl11llllIllIIll1lll1I1l().hurtTime);
      var2.II1Il11l111II11IIl("fallDistance", var0x -> llIl11llllIllIIll1lll1I1l() == null ? 0.0 : llIl11llllIllIIll1lll1I1l().fallDistance);
      var2.II1Il11l111II11IIl(
         "attackCooldown", var0x -> llIl11llllIllIIll1lll1I1l() == null ? 0.0 : llIl11llllIllIIll1lll1I1l().getAttackCooldownProgress(0.5F)
      );
      var2.II1Il11l111II11IIl("horizontalCollision", var0x -> llIl11llllIllIIll1lll1I1l() != null && llIl11llllIllIIll1lll1I1l().horizontalCollision);
      var2.II1Il11l111II11IIl(
         "moving",
         var0x -> llIl11llllIllIIll1lll1I1l() != null
            && (llIl11llllIllIIll1lll1I1l().input.getMovementInput().x != 0.0F || llIl11llllIllIIll1lll1I1l().input.getMovementInput().y != 0.0F)
      );
      var2.II1Il11l111II11IIl(
         "mainHand",
         var1x -> l1II1lIIlII.l1I1IlllIlI(var1, llIl11llllIllIIll1lll1I1l() == null ? ItemStack.EMPTY : llIl11llllIllIIll1lll1I1l().getMainHandStack())
      );
      var2.II1Il11l111II11IIl(
         "offHand",
         var1x -> l1II1lIIlII.l1I1IlllIlI(var1, llIl11llllIllIIll1lll1I1l() == null ? ItemStack.EMPTY : llIl11llllIllIIll1lll1I1l().getOffHandStack())
      );
      var2.II1Il11l111II11IIl("armorItems", var1x -> {
         ArrayList var2x = new ArrayList();
         if (llIl11llllIllIIll1lll1I1l() != null) {
            for (EquipmentSlot var6 : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
               var2x.add(l1II1lIIlII.l1I1IlllIlI(var1, llIl11llllIllIIll1lll1I1l().getEquippedStack(var6)));
            }
         }

         return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var2x);
      });
      var2.II1Il11l111II11IIl("effects", var1x -> {
         ArrayList var2x = new ArrayList();
         if (llIl11llllIllIIll1lll1I1l() != null) {
            for (StatusEffectInstance var4 : llIl11llllIllIIll1lll1I1l().getStatusEffects()) {
               var2x.add(l1II1lIIlII.II1Il11l111II11IIl(var1, var4));
            }
         }

         return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var2x);
      });
      var2.II1Il11l111II11IIl("effect", var1x -> {
         if (llIl11llllIllIIll1lll1I1l() == null) {
            return null;
         }

         String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, "");

         for (StatusEffectInstance var4 : llIl11llllIllIIll1lll1I1l().getStatusEffects()) {
            if (l1II1lIIlII.matches(var4.getEffectType().getIdAsString(), var2x)) {
               return l1II1lIIlII.II1Il11l111II11IIl(var1, var4);
            }
         }

         return null;
      });
      var2.II1Il11l111II11IIl("lookingAt", var1x -> l1II1lIIlII.II1Il11l111II11IIl(var1, mc().crosshairTarget));
      var2.II1Il11l111II11IIl("wrap", var1x -> l1II1lIIlII.II1Il11l111II11IIl(var1, llIl11llllIllIIll1lll1I1l()));
      var2.II1Il11l111II11IIl("slot", var0x -> {
         if (llIl11llllIllIIll1lll1I1l() == null) {
            return -1.0;
         }

         if (org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0)) {
            int var1x = MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0), 0, 8);
            llIl11llllIllIIll1lll1I1l().getInventory().setSelectedSlot(var1x);
         }

         return (double)llIl11llllIllIIll1lll1I1l().getInventory().getSelectedSlot();
      });
      var2.II1Il11l111II11IIl("attack", var0x -> {
         Entity var1x = lIll1Il1lll111l11l1I1llllI(org.zenith.base.scripting.l1I1IlllIlI.arg(var0x, 0));
         if (llIl11llllIllIIll1lll1I1l() != null && var1x != null && mc().interactionManager != null && var1x != llIl11llllIllIIll1lll1I1l()) {
            if (llIl11llllIllIIll1lll1I1l().distanceTo(var1x) > 6.5) {
               return false;
            }

            mc().interactionManager.attackEntity(llIl11llllIllIIll1lll1I1l(), var1x);
            llIl11llllIllIIll1lll1I1l().swingHand(Hand.MAIN_HAND);
            return true;
         } else {
            return false;
         }
      });
      var2.II1Il11l111II11IIl("interact", var0x -> {
         Entity var1x = lIll1Il1lll111l11l1I1llllI(org.zenith.base.scripting.l1I1IlllIlI.arg(var0x, 0));
         if (llIl11llllIllIIll1lll1I1l() != null && var1x != null && mc().interactionManager != null) {
            mc().interactionManager.interactEntity(llIl11llllIllIIll1lll1I1l(), var1x, lIIl11l111lIIl1ll(var0x, 1));
            return true;
         } else {
            return false;
         }
      });
      var2.II1Il11l111II11IIl("useItem", var0x -> {
         if (llIl11llllIllIIll1lll1I1l() != null && mc().interactionManager != null) {
            mc().interactionManager.interactItem(llIl11llllIllIIll1lll1I1l(), lIIl11l111lIIl1ll(var0x, 0));
            return true;
         } else {
            return false;
         }
      });
      var2.II1Il11l111II11IIl("stopUsing", var0x -> {
         if (llIl11llllIllIIll1lll1I1l() != null && mc().interactionManager != null) {
            mc().interactionManager.stopUsingItem(llIl11llllIllIIll1lll1I1l());
            return true;
         } else {
            return false;
         }
      });
      var2.II1Il11l111II11IIl("swing", var0x -> {
         if (llIl11llllIllIIll1lll1I1l() != null) {
            llIl11llllIllIIll1lll1I1l().swingHand(lIIl11l111lIIl1ll(var0x, 0));
         }

         return null;
      });
      var2.II1Il11l111II11IIl("jump", var0x -> {
         if (llIl11llllIllIIll1lll1I1l() != null && llIl11llllIllIIll1lll1I1l().isOnGround()) {
            llIl11llllIllIIll1lll1I1l().jump();
         }

         return null;
      });
      var2.II1Il11l111II11IIl("setSprinting", var0x -> {
         if (llIl11llllIllIIll1lll1I1l() != null) {
            llIl11llllIllIIll1lll1I1l().setSprinting(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, true));
         }

         return null;
      });
      var2.II1Il11l111II11IIl(
         "setVelocity",
         var0x -> {
            if (llIl11llllIllIIll1lll1I1l() != null) {
               llIl11llllIllIIll1lll1I1l()
                  .setVelocity(
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0),
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0),
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0)
                  );
            }

            return null;
         }
      );
      var2.II1Il11l111II11IIl(
         "addVelocity",
         var0x -> {
            if (llIl11llllIllIIll1lll1I1l() != null) {
               llIl11llllIllIIll1lll1I1l()
                  .addVelocity(
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0),
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0),
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0)
                  );
            }

            return null;
         }
      );
      var2.II1Il11l111II11IIl(
         "setLook",
         var0x -> {
            if (llIl11llllIllIIll1lll1I1l() != null) {
               llIl11llllIllIIll1lll1I1l()
                  .setYaw((float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, llIl11llllIllIIll1lll1I1l().getYaw()));
               llIl11llllIllIIll1lll1I1l()
                  .setPitch(
                     MathHelper.clamp(
                        (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, llIl11llllIllIIll1lll1I1l().getPitch()), -90.0F, 90.0F
                     )
                  );
            }

            return null;
         }
      );
      var2.l1I1IlllIlI("inventory", lIIl11l111lIIl1ll(var1));
      return var2.ll11Il1II1III1lIll11ll11lIIl();
   }

   static Scriptable II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var0, Scriptable var1, Module var2, boolean var3) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var4 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1);
      var4.l1I1IlllIlI("name", var2.getName());
      var4.l1I1IlllIlI("category", var2.getCategory().getName());
      Runnable var5 = () -> {
         if (var3) {
            throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("модулями другого скрипта управлять нельзя");
         }

         if (!(var2 instanceof ScriptModule)) {
            org.zenith.base.scripting.l1IIl11lI.lIll1Il1lll111l11l1I1llllI(var0, "modules");
         }
      };
      var4.II1Il11l111II11IIl("enabled", var1x -> var2.isEnabled());
      var4.II1Il11l111II11IIl("toggle", var2x -> {
         var5.run();
         var2.toggle();
         return var2.isEnabled();
      });
      var4.II1Il11l111II11IIl("setEnabled", var2x -> {
         var5.run();
         var2.setToggled(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var2x, 0, true));
         return null;
      });
      var4.II1Il11l111II11IIl("key", var1x -> (double)var2.getKeyCode());
      var4.II1Il11l111II11IIl("settings", var2x -> {
         ArrayList var3x = new ArrayList();

         for (Setting var5x : var2.getSettings()) {
            var3x.add(var5x.getKey());
         }

         return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var3x);
      });
      var4.II1Il11l111II11IIl("setting", var3x -> {
         String var4x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, 0, "");

         for (Setting var6 : var2.getSettings()) {
            if (var6.getKey().equalsIgnoreCase(var4x) || var6.getName().equalsIgnoreCase(var4x)) {
               var5.run();
               return I1llI11ll1.II1Il11l111II11IIl(var1, var6);
            }
         }

         return null;
      });
      return var4.ll11Il1II1III1lIll11ll11lIIl();
   }

   static Scriptable l1IIl11lI(org.zenith.base.scripting.IllI1l1l1 var0, Scriptable var1) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var2 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1);
      Module[] var3 = new Module[]{null};
      Supplier var4 = () -> {
         if (var3[0] == null) {
            var3[0] = IlI11I1llI1IIlIIIIlII1l1.IIIlll111l111(var0, "rotation");
         }

         return var3[0];
      };
      BiFunction var5 = (var2x, var3x) -> {
         if (llIl11llllIllIIll1lll1I1l() == null) {
            return null;
         }

         float var4x = (float)MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, "speed", 180.0), 1.0, 180.0);
         float var5x = (float)MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, "pitchSpeed", var4x), 1.0, 180.0);
         int var6 = (int)MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, "priority", 3.0), 0.0, 20.0);
         int var7 = (int)MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3x, "ticks", 1.0), 1.0, 100.0);
         Rotation var8 = new Rotation(var2x.I1lIlI1lI11I1lIIII(), MathHelper.clamp(var2x.lIl11l1I1lllI1I1l(), -90.0F, 90.0F));
         if (var8.IIIIl11lII1I1lIllIl()) {
            return null;
         }

         RotationManager var9 = II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter();
         var9.II1Il11l111II11IIl(
            new lllllIIII1l1111IllI(var8, () -> var9.I1IIIII1IIlIIllIlI1I1l1l1lIII().IllI1l1l1(var8, var4x, var5x), var9.I1l1llI1IlI1().IIIl11IIII11llIIl111l()),
            var6,
            (Module)var4.get(),
            var7
         );
         return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1)
            .l1I1IlllIlI("yaw", (double)var8.I1lIlI1lI11I1lIIII())
            .l1I1IlllIlI("pitch", (double)var8.lIl11l1I1lllI1I1l())
            .ll11Il1II1III1lIll11ll11lIIl();
      };
      var2.II1Il11l111II11IIl(
         "set",
         var1x -> var5.apply(
            new Rotation(
               (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0.0),
               (float)org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0)
            ),
            org.zenith.base.scripting.l1I1IlllIlI.l1lll11l1l(var1x, 2)
         )
      );
      var2.II1Il11l111II11IIl(
         "lookAt",
         var1x -> {
            if (llIl11llllIllIIll1lll1I1l() == null) {
               return null;
            }

            Rotation var2x = Rotation.ItemFilter(
               new Vec3d(
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0)
               ),
               llIl11llllIllIIll1lll1I1l().getEyePos()
            );
            return var5.apply(var2x, org.zenith.base.scripting.l1I1IlllIlI.l1lll11l1l(var1x, 3));
         }
      );
      var2.II1Il11l111II11IIl(
         "angleTo",
         var1x -> {
            if (llIl11llllIllIIll1lll1I1l() == null) {
               return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1)
                  .l1I1IlllIlI("yaw", 0.0)
                  .l1I1IlllIlI("pitch", 0.0)
                  .ll11Il1II1III1lIll11ll11lIIl();
            }

            Rotation var2x = Rotation.ItemFilter(
               new Vec3d(
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0)
               ),
               llIl11llllIllIIll1lll1I1l().getEyePos()
            );
            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1)
               .l1I1IlllIlI("yaw", (double)var2x.I1lIlI1lI11I1lIIII())
               .l1I1IlllIlI("pitch", (double)var2x.lIl11l1I1lllI1I1l())
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      var2.II1Il11l111II11IIl(
         "server",
         var1x -> {
            if (llIl11llllIllIIll1lll1I1l() == null) {
               return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1)
                  .l1I1IlllIlI("yaw", 0.0)
                  .l1I1IlllIlI("pitch", 0.0)
                  .ll11Il1II1III1lIll11ll11lIIl();
            }

            Rotation var2x = II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII();
            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1)
               .l1I1IlllIlI("yaw", (double)var2x.I1lIlI1lI11I1lIIII())
               .l1I1IlllIlI("pitch", (double)var2x.lIl11l1I1lllI1I1l())
               .ll11Il1II1III1lIll11ll11lIIl();
         }
      );
      var2.II1Il11l111II11IIl(
         "camera",
         var1x -> llIl11llllIllIIll1lll1I1l() == null
            ? org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1).l1I1IlllIlI("yaw", 0.0).l1I1IlllIlI("pitch", 0.0).ll11Il1II1III1lIll11ll11lIIl()
            : org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1)
               .l1I1IlllIlI("yaw", (double)llIl11llllIllIIll1lll1I1l().getYaw())
               .l1I1IlllIlI("pitch", (double)llIl11llllIllIIll1lll1I1l().getPitch())
               .ll11Il1II1III1lIll11ll11lIIl()
      );
      return var2.ll11Il1II1III1lIll11ll11lIIl();
   }

   static Scriptable UserSearchApi(org.zenith.base.scripting.IllI1l1l1 var0) {
      if (__avt == 23070) {
         return ll1I1I11IIl11I1lI1lll111II1I.get(var0);
      } else {
         throw new IllegalStateException();
      }
   }

   static void IllI1l1l1(org.zenith.base.scripting.IllI1l1l1 var0, Scriptable var1) {
      ll1I1I11IIl11I1lI1lll111II1I.put(var0, var1);
      var0.II1Il11l111II11IIl(() -> ll1I1I11IIl11I1lI1lll111II1I.remove(var0, var1));
   }

   public static Object I1IlII1l1l1lll(Scriptable var0, Object[] var1) {
      return null;
   }

   private static Scriptable lIIl11l111lIIl1ll(Scriptable var0) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var1 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0);
      var1.II1Il11l111II11IIl(
         "slot",
         var1x -> {
            if (llIl11llllIllIIll1lll1I1l() == null) {
               return l1II1lIIlII.l1I1IlllIlI(var0, ItemStack.EMPTY);
            }

            int var2 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0);
            return var2 >= 0 && var2 < llIl11llllIllIIll1lll1I1l().getInventory().size()
               ? l1II1lIIlII.l1I1IlllIlI(var0, llIl11llllIllIIll1lll1I1l().getInventory().getStack(var2))
               : l1II1lIIlII.l1I1IlllIlI(var0, ItemStack.EMPTY);
         }
      );
      var1.II1Il11l111II11IIl("size", var0x -> llIl11llllIllIIll1lll1I1l() == null ? 0.0 : llIl11llllIllIIll1lll1I1l().getInventory().size());
      var1.II1Il11l111II11IIl(
         "hotbar",
         var1x -> {
            ArrayList var2 = new ArrayList();

            for (int var3 = 0; var3 < 9; var3++) {
               var2.add(
                  l1II1lIIlII.l1I1IlllIlI(
                     var0, llIl11llllIllIIll1lll1I1l() == null ? ItemStack.EMPTY : llIl11llllIllIIll1lll1I1l().getInventory().getStack(var3)
                  )
               );
            }

            return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var2);
         }
      );
      var1.II1Il11l111II11IIl("find", var0x -> {
         if (llIl11llllIllIIll1lll1I1l() == null) {
            return -1.0;
         }

         String var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "");

         for (int var2 = 0; var2 < 36; var2++) {
            ItemStack var3 = llIl11llllIllIIll1lll1I1l().getInventory().getStack(var2);
            if (!var3.isEmpty() && l1II1lIIlII.matches(Registries.ITEM.getId(var3.getItem()).toString(), var1x)) {
               return (double)var2;
            }
         }

         return -1.0;
      });
      var1.II1Il11l111II11IIl("count", var0x -> {
         if (llIl11llllIllIIll1lll1I1l() == null) {
            return 0.0;
         }

         String var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "");
         int var2 = 0;

         for (int var3 = 0; var3 < llIl11llllIllIIll1lll1I1l().getInventory().size(); var3++) {
            ItemStack var4 = llIl11llllIllIIll1lll1I1l().getInventory().getStack(var3);
            if (!var4.isEmpty() && l1II1lIIlII.matches(Registries.ITEM.getId(var4.getItem()).toString(), var1x)) {
               var2 += var4.getCount();
            }
         }

         return (double)var2;
      });
      var1.II1Il11l111II11IIl("screenSlot", var0x -> {
         int var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0);
         if (var1x < 9) {
            return 36.0 + var1x;
         } else if (var1x < 36) {
            return (double)var1x;
         } else {
            return var1x == 40 ? 45.0 : 44.0 - var1x;
         }
      });
      var1.II1Il11l111II11IIl(
         "click",
         var0x -> {
            if (llIl11llllIllIIll1lll1I1l() != null && mc().interactionManager != null) {
               SlotActionType var1x = IlI11I1llI1IIlIIIIlII1l1(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, "pickup"));
               mc()
                  .interactionManager
                  .clickSlot(
                     llIl11llllIllIIll1lll1I1l().currentScreenHandler.syncId,
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0),
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0),
                     var1x,
                     llIl11llllIllIIll1lll1I1l()
                  );
               return true;
            } else {
               return false;
            }
         }
      );
      var1.II1Il11l111II11IIl(
         "swap",
         var0x -> {
            if (llIl11llllIllIIll1lll1I1l() != null && mc().interactionManager != null) {
               int var1x = MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0), 0, 8);
               int var2 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0);
               if (llIl11llllIllIIll1lll1I1l().currentScreenHandler == llIl11llllIllIIll1lll1I1l().playerScreenHandler && var2 == var1x) {
                  return true;
               }

               mc()
                  .interactionManager
                  .clickSlot(
                     llIl11llllIllIIll1lll1I1l().currentScreenHandler.syncId, IlII1lII1lIIIll(var2), var1x, SlotActionType.SWAP, llIl11llllIllIIll1lll1I1l()
                  );
               return true;
            } else {
               return false;
            }
         }
      );
      var1.II1Il11l111II11IIl(
         "drop",
         var0x -> {
            if (llIl11llllIllIIll1lll1I1l() != null && mc().interactionManager != null) {
               mc()
                  .interactionManager
                  .clickSlot(
                     llIl11llllIllIIll1lll1I1l().currentScreenHandler.syncId,
                     IlII1lII1lIIIll(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0)),
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, false) ? 1 : 0,
                     SlotActionType.THROW,
                     llIl11llllIllIIll1lll1I1l()
                  );
               return true;
            } else {
               return false;
            }
         }
      );
      var1.II1Il11l111II11IIl("findBlock", var0x -> {
         if (llIl11llllIllIIll1lll1I1l() == null) {
            return -1.0;
         }

         for (int var1x = 0; var1x < 36; var1x++) {
            ItemStack var2 = llIl11llllIllIIll1lll1I1l().getInventory().getStack(var1x);
            if (!var2.isEmpty() && var2.getItem() instanceof BlockItem) {
               return (double)var1x;
            }
         }

         return -1.0;
      });
      var1.II1Il11l111II11IIl(
         "toHotbar",
         var0x -> {
            if (llIl11llllIllIIll1lll1I1l() != null && mc().interactionManager != null) {
               int var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, -1);
               if (var1x < 0 || var1x >= 36) {
                  return -1.0;
               } else if (var1x < 9) {
                  llIl11llllIllIIll1lll1I1l().getInventory().setSelectedSlot(var1x);
                  return (double)var1x;
               } else {
                  int var2 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1)
                     ? MathHelper.clamp(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0), 0, 8)
                     : llIl11llllIllIIll1lll1I1l().getInventory().getSelectedSlot();
                  mc()
                     .interactionManager
                     .clickSlot(
                        llIl11llllIllIIll1lll1I1l().currentScreenHandler.syncId, IlII1lII1lIIIll(var1x), var2, SlotActionType.SWAP, llIl11llllIllIIll1lll1I1l()
                     );
                  llIl11llllIllIIll1lll1I1l().getInventory().setSelectedSlot(var2);
                  return (double)var2;
               }
            } else {
               return -1.0;
            }
         }
      );
      var1.II1Il11l111II11IIl("close", var0x -> {
         if (llIl11llllIllIIll1lll1I1l() != null) {
            llIl11llllIllIIll1lll1I1l().closeHandledScreen();
         }

         return null;
      });
      var1.II1Il11l111II11IIl("containerOpen", var0x -> mc().currentScreen instanceof HandledScreen && !(mc().currentScreen instanceof InventoryScreen));
      var1.II1Il11l111II11IIl("containerTitle", var0x -> mc().currentScreen == null ? "" : mc().currentScreen.getTitle().getString());
      var1.II1Il11l111II11IIl("containerSlots", var1x -> {
         ArrayList var2 = new ArrayList();
         if (llIl11llllIllIIll1lll1I1l() != null) {
            ScreenHandler var3 = llIl11llllIllIIll1lll1I1l().currentScreenHandler;

            for (int var4 = 0; var4 < var3.slots.size() && var4 < 128; var4++) {
               Slot var5 = (Slot)var3.slots.get(var4);
               Scriptable var6 = (Scriptable)l1II1lIIlII.l1I1IlllIlI(var0, var5.getStack());
               var6.put("slot", var6, (double)var4);
               var6.put("playerInventory", var6, var5.inventory == llIl11llllIllIIll1lll1I1l().getInventory());
               var2.add(var6);
            }
         }

         return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var2);
      });
      return var1.ll11Il1II1III1lIll11ll11lIIl();
   }

   private IIlI1lIlI1I1l1I11l1lII1IIlI() {
   }

   static void II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var0, org.zenith.base.scripting.IllI1l1l1.IllI1l1l1_1 var1, Function var2) {
      IlI11I1llI1IIlIIIIlII1l1.l1I1IlllIlI(var0, var1, var2);
   }

   static void FriendPreferences(org.zenith.base.scripting.IllI1l1l1 var0) {
      long var1 = System.currentTimeMillis();
      long[] var3 = IIl1lll1IIlll.computeIfAbsent(var0, var2 -> new long[]{var1, 0L});
      if (var1 - var3[0] > 3000L) {
         var3[0] = var1;
         var3[1] = 0L;
      }

      if (++var3[1] > 6L) {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("слишком много сообщений на сервер: не больше 6 за 3 секунды");
      }
   }

   static Entity lIll1Il1lll111l11l1I1llllI(Object var0) {
      if (mc().world != null && !org.zenith.base.scripting.l1I1IlllIlI.MojangApi(var0)) {
         double var1;
         if (var0 instanceof Scriptable var3) {
            if (!(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var3, "id") instanceof Function var5)) {
               return null;
            }

            var1 = Context.toNumber(var5.call(Context.getCurrentContext(), var3, var3, new Object[0]));
         } else {
            var1 = Context.toNumber(var0);
         }

         return mc().world.getEntityById((int)var1);
      } else {
         return null;
      }
   }
}
