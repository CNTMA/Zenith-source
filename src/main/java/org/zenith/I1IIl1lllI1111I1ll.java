package org.zenith;

import baritone.api.BaritoneAPI;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.pathing.goals.GoalNear;
import baritone.api.pathing.goals.GoalXZ;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.Perspective;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.WritableBookContentComponent;
import net.minecraft.component.type.WrittenBookContentComponent;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.RawFilteredPair;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.LightType;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.zenith.client.modules.impl.misc.FreeCam;

final class I1IIl1lllI1111I1ll {
   private static final int __avt = 23070;

   static Object l11II1IIl1IIlIll1IIl(double var0, double var2, double var4) {
      return II1Il11l111II11IIl(new Object[]{var0, var2, var4}, false);
   }

   private static boolean active() {
      return llIlI1I1Il1I() && BaritoneAPI.getProvider().getPrimaryBaritone().getPathingBehavior().isPathing();
   }

   private static MinecraftClient mc() {
      if (__avt == 23070) {
         return MinecraftClient.getInstance();
      } else {
         throw new IllegalStateException();
      }
   }

   static Scriptable I1I1lI111lII1(org.zenith.base.scripting.IllI1l1l1 var0, Scriptable var1) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var2 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1);
      var0.II1Il11l111II11IIl(() -> I1IlII1l1II1lI.Il1II11Ill1Il11l1llIl11lIIIIl(var0));
      var2.II1Il11l111II11IIl("perspective", var0x -> {
         if (!org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0)) {
            return switch (mc().options.getPerspective()) {
               case FIRST_PERSON -> "first";
               case THIRD_PERSON_BACK -> "back";
               case THIRD_PERSON_FRONT -> "front";
               default -> throw new MatchException(null, null);
            };
         } else {
            String var1x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, "first").toLowerCase(Locale.ROOT);
            GameOptions var10000 = mc().options;

            var10000.setPerspective(switch (var1x) {
               case "back", "third", "1" -> Perspective.THIRD_PERSON_BACK;
               case "front", "2" -> Perspective.THIRD_PERSON_FRONT;
               default -> Perspective.FIRST_PERSON;
            });
            return null;
         }
      });
      var2.II1Il11l111II11IIl("zoom", var1x -> {
         I1IlII1l1II1lI.II1Il11l111II11IIl(var0, (float)Math.max(1.0, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 1.0)));
         return null;
      });
      var2.II1Il11l111II11IIl("freecam", var0x -> {
         FreeCam var1x = FreeCam.Il1II11llI1111llll;
         if (!org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0)) {
            return var1x.isEnabled();
         }

         boolean var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, true);
         if (var1x.isEnabled() != var2x) {
            var1x.toggle();
         }

         return null;
      });
      var2.II1Il11l111II11IIl("position", var1x -> {
         Vec3d var2x = mc().gameRenderer.getCamera().getCameraPos();
         return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var2x.x, var2x.y, var2x.z);
      });
      var2.II1Il11l111II11IIl("yaw", var0x -> (double)mc().gameRenderer.getCamera().getYaw());
      var2.II1Il11l111II11IIl("pitch", var0x -> (double)mc().gameRenderer.getCamera().getPitch());
      return var2.ll11Il1II1III1lIll11ll11lIIl();
   }

   private I1IIl1lllI1111I1ll() {
   }

   private static void IIlllIl1l1() {
      if (!llIlI1I1Il1I()) {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("Baritone недоступен");
      }
   }

   static void lIIl11l111lIIl1ll(Scriptable var0, ScriptableObject var1) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var2 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var1);
      var2.II1Il11l111II11IIl("place", var0x -> II1Il11l111II11IIl(var0x, true));
      var2.II1Il11l111II11IIl("useOn", var0x -> II1Il11l111II11IIl(var0x, false));
      var2.II1Il11l111II11IIl(
         "breakBlock",
         var0x -> {
            if (mc().player != null && mc().interactionManager != null) {
               BlockPos var1x = BlockPos.ofFloored(
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0)
               );
               Direction var2x = l1IIl11lI(var0x, 3);
               boolean var3 = mc().interactionManager.isBreakingBlock()
                  ? mc().interactionManager.updateBlockBreakingProgress(var1x, var2x)
                  : mc().interactionManager.attackBlock(var1x, var2x);
               mc().player.swingHand(Hand.MAIN_HAND);
               return var3;
            } else {
               return false;
            }
         }
      );
      var2.II1Il11l111II11IIl("stopBreaking", var0x -> {
         if (mc().interactionManager != null) {
            mc().interactionManager.cancelBlockBreaking();
         }

         return null;
      });
      var2.II1Il11l111II11IIl("selectSlot", var0x -> {
         if (mc().player == null) {
            return null;
         }

         mc().player.getInventory().setSelectedSlot(Math.max(0, Math.min(8, org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0))));
         return null;
      });
      var2.II1Il11l111II11IIl("item", var1x -> mc().player == null ? null : II1Il11l111II11IIl(var0, mc().player.getMainHandStack()));
   }

   private static Object II1Il11l111II11IIl(Object[] var0, boolean var1) {
      if (mc().player != null && mc().interactionManager != null && mc().world != null) {
         BlockPos var2 = BlockPos.ofFloored(
            org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, 0, 0.0),
            org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, 1, 0.0),
            org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, 2, 0.0)
         );
         Hand var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, 4, "main").equals("off") ? Hand.OFF_HAND : Hand.MAIN_HAND;
         BlockPos var4;
         Direction var5;
         if (var1) {
            if (!mc().world.getBlockState(var2).isReplaceable()) {
               return false;
            }

            var4 = null;
            var5 = null;
            ArrayList var6 = new ArrayList<>(List.of(Direction.DOWN, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST, Direction.UP));
            if (org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, 3)
               && !org.zenith.base.scripting.l1I1IlllIlI.MojangApi(org.zenith.base.scripting.l1I1IlllIlI.arg(var0, 3))) {
               var6.add(0, l1IIl11lI(var0, 3).getOpposite());
            }

            for (Direction var8 : var6) {
               BlockPos var9 = var2.offset(var8);
               if (IllI1l1l1(var9)) {
                  var4 = var9;
                  var5 = var8.getOpposite();
                  break;
               }
            }

            if (var4 == null) {
               return false;
            }
         } else {
            var4 = var2;
            var5 = l1IIl11lI(var0, 3);
         }

         Vec3d var10 = Vec3d.ofCenter(var4).add(var5.getOffsetX() * 0.5, var5.getOffsetY() * 0.5, var5.getOffsetZ() * 0.5);
         if (mc().player.getEyePos().squaredDistanceTo(var10) > 30.0) {
            return false;
         }

         ActionResult var11 = mc().interactionManager.interactBlock(mc().player, var3, new BlockHitResult(var10, var5, var4, false));
         if (var11.isAccepted()) {
            mc().player.swingHand(var3);
         }

         return var11.isAccepted();
      } else {
         return false;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static Scriptable I1l11IIlIIIll1l1lI1II(org.zenith.base.scripting.IllI1l1l1 var0, Scriptable var1) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var2 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1);
      var0.II1Il11l111II11IIl(() -> {
         try {
            if (active()) {
               BaritoneAPI.getProvider().getPrimaryBaritone().getPathingBehavior().cancelEverything();
            }
         } catch (Throwable var1x) {
         }
      });
      var2.II1Il11l111II11IIl("available", var0x -> llIlI1I1Il1I());
      var2.II1Il11l111II11IIl(
         "goto",
         var1x -> {
            IIlllIl1l1();
            ll1IlIIIII11l.II1Il11l111II11IIl(
               var0,
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2)
                     && !org.zenith.base.scripting.l1I1IlllIlI.MojangApi(org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 2))
                  ? org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0)
                  : Double.NaN,
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2)
                     && !org.zenith.base.scripting.l1I1IlllIlI.MojangApi(org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 2))
                  ? org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0)
                  : org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0)
            );
            BaritoneAPI.getProvider()
               .getPrimaryBaritone()
               .getCustomGoalProcess()
               .setGoalAndPath(
                  (Goal)(org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2)
                        && !org.zenith.base.scripting.l1I1IlllIlI.MojangApi(org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 2))
                     ? new GoalBlock(
                        org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0),
                        org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0),
                        org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0)
                     )
                     : new GoalXZ(
                        org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0),
                        org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0)
                     ))
               );
            return null;
         }
      );
      var2.II1Il11l111II11IIl(
         "gotoXZ",
         var0x -> {
            IIlllIl1l1();
            BaritoneAPI.getProvider()
               .getPrimaryBaritone()
               .getCustomGoalProcess()
               .setGoalAndPath(
                  new GoalXZ(
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0),
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0)
                  )
               );
            return null;
         }
      );
      var2.II1Il11l111II11IIl(
         "near",
         var1x -> {
            IIlllIl1l1();
            ll1IlIIIII11l.II1Il11l111II11IIl(
               var0,
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0),
               org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0)
            );
            BaritoneAPI.getProvider()
               .getPrimaryBaritone()
               .getCustomGoalProcess()
               .setGoalAndPath(
                  new GoalNear(
                     new BlockPos(
                        org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0),
                        org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0),
                        org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0)
                     ),
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 3, 2)
                  )
               );
            return null;
         }
      );
      var2.II1Il11l111II11IIl("stop", var0x -> {
         if (llIlI1I1Il1I()) {
            BaritoneAPI.getProvider().getPrimaryBaritone().getPathingBehavior().cancelEverything();
         }

         return null;
      });
      var2.II1Il11l111II11IIl("active", var0x -> active());
      var2.II1Il11l111II11IIl(
         "mine",
         var0x -> {
            IIlllIl1l1();
            ArrayList var1x = new ArrayList();

            for (Object var3 : org.zenith.base.scripting.l1I1IlllIlI.Ill111IlI11l(org.zenith.base.scripting.l1I1IlllIlI.arg(var0x, 0))) {
               Identifier var4 = Identifier.tryParse(
                  org.zenith.base.scripting.l1I1IlllIlI.Animation(var3).contains(":")
                     ? org.zenith.base.scripting.l1I1IlllIlI.Animation(var3)
                     : "minecraft:" + org.zenith.base.scripting.l1I1IlllIlI.Animation(var3)
               );
               if (var4 != null && Registries.BLOCK.containsId(var4)) {
                  var1x.add((Block)Registries.BLOCK.get(var4));
               }
            }

            if (var1x.isEmpty()) {
               throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("pathfind.mine([\"diamond_ore\"])");
            }

            BaritoneAPI.getProvider().getPrimaryBaritone().getMineProcess().mine(var1x.toArray(new Block[0]));
            return null;
         }
      );
      return var2.ll11Il1II1III1lIll11ll11lIIl();
   }

   private static boolean IllI1l1l1(BlockPos var0) {
      BlockState var1 = mc().world.getBlockState(var0);
      return !var1.isAir() && !var1.isReplaceable() && var1.getFluidState().isEmpty();
   }

   static Scriptable II1Il11l111II11IIl(Scriptable var0, ItemStack var1) {
      org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var2 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0);
      WrittenBookContentComponent var3 = (WrittenBookContentComponent)var1.get(DataComponentTypes.WRITTEN_BOOK_CONTENT);
      WritableBookContentComponent var4 = (WritableBookContentComponent)var1.get(DataComponentTypes.WRITABLE_BOOK_CONTENT);
      ArrayList var5 = new ArrayList();
      if (var3 != null) {
         for (RawFilteredPair var7 : var3.pages()) {
            if (var5.size() >= 100) {
               break;
            }

            var5.add(((Text)var7.raw()).getString());
         }

         var2.l1I1IlllIlI("title", var3.title().raw()).l1I1IlllIlI("author", var3.author());
      } else if (var4 != null) {
         for (RawFilteredPair var10 : var4.pages()) {
            if (var5.size() >= 100) {
               break;
            }

            var5.add(var10.raw());
         }
      }

      var2.l1I1IlllIlI("pages", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var5));
      String var9 = var1.getComponents().toString();
      var2.l1I1IlllIlI("components", var9.length() > 8000 ? var9.substring(0, 8000) : var9);
      return var2.ll11Il1II1III1lIll11ll11lIIl();
   }

   static void l1IIl11lI(org.zenith.base.scripting.IllI1l1l1 var0, Scriptable var1, ScriptableObject var2) {
      if (__avt == 23070) {
         org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI_1 var3 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var2);
         var3.II1Il11l111II11IIl(
            "scoreboard",
            var1x -> {
               if (mc().world == null) {
                  return null;
               }

               Scoreboard var2x = mc().world.getScoreboard();
               ScoreboardObjective var3x = var2x.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
               if (var3x == null) {
                  return null;
               }

               ArrayList var4 = new ArrayList(var2x.getScoreboardEntries(var3x));
               var4.removeIf(ScoreboardEntry::hidden);
               var4.sort(Comparator.comparingInt(ScoreboardEntry::value).reversed().thenComparing(ScoreboardEntry::owner, String.CASE_INSENSITIVE_ORDER));
               ArrayList var5 = new ArrayList();

               for (ScoreboardEntry var7 : var4.subList(0, Math.min(15, var4.size()))) {
                  Team var8 = var2x.getScoreHolderTeam(var7.owner());
                  Object var9 = var7.display() != null ? var7.display() : Team.decorateName(var8, Text.literal(var7.owner()));
                  var5.add(
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1)
                        .l1I1IlllIlI("text", var9.getString())
                        .l1I1IlllIlI("owner", var7.owner())
                        .l1I1IlllIlI("score", (double)var7.value())
                        .ll11Il1II1III1lIll11ll11lIIl()
                  );
               }

               return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1)
                  .l1I1IlllIlI("title", var3x.getDisplayName().getString())
                  .l1I1IlllIlI("lines", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var5))
                  .ll11Il1II1III1lIll11ll11lIIl();
            }
         );
         var3.II1Il11l111II11IIl(
            "tablist",
            var1x -> {
               if (mc().getNetworkHandler() == null) {
                  return null;
               }

               PlayerListHud var2x = mc().inGameHud.getPlayerListHud();
               ArrayList var3x = new ArrayList();

               for (PlayerListEntry var5 : var2x.collectPlayerEntries()) {
                  Object var6 = var5.getDisplayName() != null
                     ? var5.getDisplayName()
                     : Team.decorateName(var5.getScoreboardTeam(), Text.literal(var5.getProfile().name()));
                  var3x.add(
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1)
                        .l1I1IlllIlI("name", var5.getProfile().name())
                        .l1I1IlllIlI("display", var6.getString())
                        .l1I1IlllIlI("ping", (double)var5.getLatency())
                        .l1I1IlllIlI("gamemode", var5.getGameMode() == null ? "" : var5.getGameMode().asString())
                        .ll11Il1II1III1lIll11ll11lIIl()
                  );
               }

               return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1)
                  .l1I1IlllIlI("header", var2x.header == null ? "" : var2x.header.getString())
                  .l1I1IlllIlI("footer", var2x.footer == null ? "" : var2x.footer.getString())
                  .l1I1IlllIlI("players", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var3x))
                  .ll11Il1II1III1lIll11ll11lIIl();
            }
         );
         var3.II1Il11l111II11IIl(
            "bossbars",
            var1x -> {
               ArrayList var2x = new ArrayList();

               for (Object var4 : mc().inGameHud.getBossBarHud().bossBars.values()) {
                  ClientBossBar var5 = (ClientBossBar)var4;
                  var2x.add(
                     org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1)
                        .l1I1IlllIlI("name", var5.getName().getString())
                        .l1I1IlllIlI("percent", (double)var5.getPercent())
                        .l1I1IlllIlI("color", var5.getColor().getName())
                        .ll11Il1II1III1lIll11ll11lIIl()
                  );
               }

               return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var2x);
            }
         );
         var3.II1Il11l111II11IIl(
            "title",
            var1x -> org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1)
               .l1I1IlllIlI("title", mc().inGameHud.title == null ? "" : mc().inGameHud.title.getString())
               .l1I1IlllIlI("subtitle", mc().inGameHud.subtitle == null ? "" : mc().inGameHud.subtitle.getString())
               .ll11Il1II1III1lIll11ll11lIIl()
         );
         var3.II1Il11l111II11IIl(
            "sign",
            var1x -> {
               if (mc().world == null) {
                  return null;
               } else if (!(
                  mc()
                     .world
                     .getBlockEntity(
                        BlockPos.ofFloored(
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 0, 0.0),
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, 0.0),
                           org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 2, 0.0)
                        )
                     ) instanceof SignBlockEntity var3x
               )) {
                  return null;
               } else {
                  ArrayList var4 = new ArrayList();
                  ArrayList var5 = new ArrayList();

                  for (Text var9 : var3x.getFrontText().getMessages(false)) {
                     var4.add(var9.getString());
                  }

                  for (Text var13 : var3x.getBackText().getMessages(false)) {
                     var5.add(var13.getString());
                  }

                  return org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1)
                     .l1I1IlllIlI("front", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var4))
                     .l1I1IlllIlI("back", org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1, var5))
                     .ll11Il1II1III1lIll11ll11lIIl();
               }
            }
         );
         var3.II1Il11l111II11IIl(
            "biome",
            var0x -> mc().world == null
               ? ""
               : mc()
                  .world
                  .getBiome(
                     BlockPos.ofFloored(
                        org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0),
                        org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0),
                        org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0)
                     )
                  )
                  .getIdAsString()
         );
         var3.II1Il11l111II11IIl(
            "light",
            var0x -> {
               if (mc().world == null) {
                  return 0.0;
               }

               BlockPos var1x = BlockPos.ofFloored(
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 0, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 1, 0.0),
                  org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 2, 0.0)
               );
               String var2x = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0x, 3, "max").toLowerCase(Locale.ROOT);
               int var3x = mc().world.getLightLevel(LightType.BLOCK, var1x);
               int var4 = mc().world.getLightLevel(LightType.SKY, var1x);
               return (double)(var2x.equals("block") ? var3x : (var2x.equals("sky") ? var4 : Math.max(var3x, var4)));
            }
         );
         var3.II1Il11l111II11IIl(
            "glow",
            var1x -> {
               Entity var2x = IIlI1lIlI1I1l1I11l1lII1IIlI.lIll1Il1lll111l11l1I1llllI(org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 0));
               if (var2x == null) {
                  return null;
               }

               Object var3x = org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 1);
               boolean var4 = var3x instanceof Boolean var5 && !var5 || var3x == null;
               I1IlII1l1II1lI.II1Il11l111II11IIl(
                  var0,
                  var2x.getId(),
                  var4 && !org.zenith.base.scripting.l1I1IlllIlI.MojangApi(var3x)
                     ? null
                     : org.zenith.base.scripting.l1I1IlllIlI.l1I1IlllIlI(var1x, 1, -1)
               );
               return null;
            }
         );
         var3.II1Il11l111II11IIl(
            "hide",
            var1x -> {
               Entity var2x = IIlI1lIlI1I1l1I11l1lII1IIlI.lIll1Il1lll111l11l1I1llllI(org.zenith.base.scripting.l1I1IlllIlI.arg(var1x, 0));
               if (var2x != null) {
                  I1IlII1l1II1lI.II1Il11l111II11IIl(
                     var0,
                     var2x.getId(),
                     !org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1)
                        || org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var1x, 1, true)
                  );
               }

               return null;
            }
         );
      } else {
         throw new IllegalStateException();
      }
   }

   private static boolean llIlI1I1Il1I() {
      try {
         return BaritoneAPI.getProvider() != null && BaritoneAPI.getProvider().getPrimaryBaritone() != null;
      } catch (Throwable var1) {
         return false;
      }
   }

   static boolean l1lll11l1l(BlockPos var0) {
      return Boolean.TRUE.equals(II1Il11l111II11IIl(new Object[]{(double)var0.getX(), (double)var0.getY(), (double)var0.getZ()}, true));
   }

   private static Direction l1IIl11lI(Object[] var0, int var1) {
      String var2 = org.zenith.base.scripting.l1I1IlllIlI.II1Il11l111II11IIl(var0, var1, "up").toLowerCase(Locale.ROOT);

      for (Direction var6 : Direction.values()) {
         if (var6.asString().equals(var2)) {
            return var6;
         }
      }

      return Direction.UP;
   }
}
