package org.zenith;

import texture2.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import texture2.unimi.dsi.fastutil.ints.IntPredicate;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import lombok.Generated;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BundleContentsComponent;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.EnderChestInventory;
import net.minecraft.item.BundleItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.BundleItemSelectedC2SPacket;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.sync.ItemStackHash;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import org.zenith.client.modules.impl.combat.AutoTotem;
import org.zenith.client.modules.impl.misc.ElytraHelper;
import org.zenith.client.modules.impl.misc.InventorySetting;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public final class l1lII1IllIII implements IIIlIl1l1IlIl {
   public static final List<KeyBinding> ym = List.of(GC.options.forwardKey, GC.options.backKey, GC.options.leftKey, GC.options.rightKey, GC.options.jumpKey);
   private static final int yn = 9;
   private static final int yo = 36;
   private static final int yp = 44;
   private static final int yq = 45;
   private static final int __avt = __aetherealVaultGate();

   public static Slot lI1IlIl1I11II111l11l(Predicate<ItemStack> var0) {
      if (GC.player == null) {
         return null;
      }

      for (Slot var2 : GC.player.playerScreenHandler.slots) {
         if (var2.id >= 9 && var2.id < 36 && var0.test(var2.getStack())) {
            return var2;
         }
      }

      return null;
   }

   private static Slot IIl1IlII1III1IIl1IIl(ScreenHandler var0) {
      for (Slot var2 : var0.slots) {
         if (var2.id >= 9 && var2.id <= 44 && var2.getStack().isEmpty()) {
            return var2;
         }
      }

      return null;
   }

   public static int II1Il11l111II11IIl(IntPredicate var0) {
      return IntStream.range(0, 9).filter(var0).findFirst().orElse(-1);
   }

   public static Slot lIl11I1111lIll1lIll(List<Item> var0) {
      return ll1Il1IIIl1lI().filter(var1 -> var0.contains(var1.getStack().getItem())).findFirst().orElse(null);
   }

   @Generated
   private l1lII1IllIII() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static l1lII1IllIII.II1Il11l111II11IIl II1Il11l111II11IIl(Predicate<ItemStack> var0, Comparator<ItemStack> var1, Predicate<Slot> var2) {
      if (GC.player != null && GC.player.currentScreenHandler != null) {
         l1lII1IllIII.II1Il11l111II11IIl var3 = null;
         l1lII1IllIII.II1Il11l111II11IIl var4 = null;

         for (Slot var6 : GC.player.currentScreenHandler.slots) {
            if (var2.test(var6)) {
               ItemStack var7 = var6.getStack();
               if (var7.isEmpty() || !var0.test(var7)) {
                  BundleContentsComponent var8 = (BundleContentsComponent)var7.get(DataComponentTypes.BUNDLE_CONTENTS);
                  if (var8 != null) {
                     for (int var9 = 0; var9 < var8.size(); var9++) {
                        ItemStack var10 = var8.get(var9);
                        if (!var10.isEmpty() && var0.test(var10) && (var4 == null || var1.compare(var10, var4.lll1IIIlIl1lIllll11ll()) > 0)) {
                           var4 = new l1lII1IllIII.II1Il11l111II11IIl(var6, var9, var10);
                        }
                     }
                  }
               } else if (var3 == null || var1.compare(var7, var3.lll1IIIlIl1lIllll11ll()) > 0) {
                  var3 = l1lII1IllIII.II1Il11l111II11IIl.CosmeticsConfig(var6);
               }
            }
         }

         return var3 != null ? var3 : var4;
      } else {
         return null;
      }
   }

   public static Slot l1I1IIl111Il1l1l(Predicate<Slot> var0) {
      return ll1Il1IIIl1lI().filter(var0).findFirst().orElse(null);
   }

   public static void IllI1l1l1(Slot var0, int var1) {
      if (var0 != null) {
         II1Il11l111II11IIl(var0.id, var1, false, false);
      }
   }

   public static void II1Il11l111II11IIl(Item var0, Predicate<Slot> var1, Hand var2) {
      float var3 = GC.player.getItemCooldownManager().getCooldownProgress(var0.getDefaultStack(), 0.0F);
      if (var3 > 0.0F) {
         String var10 = lIlIIlI1IlllI11.FriendPreferences(var3, 0.1) + "с";
         org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
            .CaptchaLogger()
            .II1Il11l111II11IIl(
               "N",
               Text.of(
                  var0.getName()
                     .copy()
                     .setStyle(
                        Style.EMPTY.withColor(Gy.MojangApi().getCurrentStyle().getPrimaryColor().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI())
                     )
                     .append(
                        Text.of(" находиться в кд")
                           .copy()
                           .setStyle(
                              Style.EMPTY.withColor(Gy.MojangApi().getCurrentStyle().getTextEnable().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI())
                           )
                     )
               )
            );
      } else {
         Slot var4 = II1Il11l111II11IIl(var0, var1);
         if (var4 == null) {
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
               .CaptchaLogger()
               .II1Il11l111II11IIl(
                  "M",
                  Text.of(
                     var0.getName()
                        .copy()
                        .setStyle(
                           Style.EMPTY.withColor(Gy.MojangApi().getCurrentStyle().getPrimaryColor().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI())
                        )
                        .append(
                           Text.of(" не найден")
                              .copy()
                              .setStyle(
                                 Style.EMPTY
                                    .withColor(Gy.MojangApi().getCurrentStyle().getTextEnable().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI())
                              )
                        )
                  )
               );
         } else if (GC.player.isUsingItem() && org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().IIlI1IIII1IIl1ll1lIl()) {
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
               .CaptchaLogger()
               .II1Il11l111II11IIl(
                  "M",
                  Text.of(
                     Text.of("Хавать")
                        .copy()
                        .setStyle(
                           Style.EMPTY.withColor(Gy.MojangApi().getCurrentStyle().getPrimaryColor().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI())
                        )
                        .append(
                           Text.of(" нельзя")
                              .copy()
                              .setStyle(
                                 Style.EMPTY
                                    .withColor(Gy.MojangApi().getCurrentStyle().getTextEnable().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI())
                              )
                        )
                  )
               );
         } else {
            I1I1lll1lIII1Il1llll1.l1I1IlllIlI var5 = new I1I1lll1lIII1Il1llll1.l1I1IlllIlI();
            if (!InventorySetting.lI11l1I1l.Ill1ll111IllIlI11ll1() && InventorySetting.lI11l1I1l.lI11lIIII11I()) {
               var5.II1Il11l111II11IIl(Il1II11111lIl1l1lllllllI11I.class, var2x -> {
                  if (var2x.isCancelled()) {
                     return false;
                  }

                  II1Il11l111II11IIl(var4, var2);
                  closeScreen();
                  return true;
               });
            } else {
               int var6 = Math.toIntExact(ll1Il1IIIl1lI().count());
               int var7 = var4.id - 36;
               if (var2 == Hand.MAIN_HAND && var7 >= 0 && var7 <= 8 && var6 == 46) {
                  AtomicInteger var11 = new AtomicInteger(GC.player.inventory.getSelectedSlot());
                  if (!InventorySetting.lI11l1I1l.lI11lIIII11I()) {
                     var5.II1Il11l111II11IIl(Il1II11111lIl1l1lllllllI11I.class, var2x -> {
                        var11.set(GC.player.inventory.getSelectedSlot());
                        GC.player.inventory.setSelectedSlot(var7);
                        return true;
                     });
                     var5.II1Il11l111II11IIl(Il1II11111lIl1l1lllllllI11I.class, var1x -> {
                        if (var1x.isCancelled()) {
                           return false;
                        }

                        IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
                        if (org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().IIlI1IIII1IIl1ll1lIl()) {
                           GC.interactionManager.stopUsingItem(GC.player);
                        }

                        GC.player.inventory.setSelectedSlot(var11.get());
                        var1x.cancel();
                        return true;
                     });
                  } else {
                     var5.II1Il11l111II11IIl(Il1II11111lIl1l1lllllllI11I.class, var1x -> {
                        if (var1x.isCancelled()) {
                           return false;
                        }

                        int var2x = GC.player.inventory.getSelectedSlot();
                        GC.player.inventory.setSelectedSlot(var7);
                        IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
                        GC.player.inventory.setSelectedSlot(var2x);
                        var1x.cancel();
                        return true;
                     });
                  }
               } else if (!InventorySetting.lI11l1I1l.lI11lIIII11I()) {
                  if (I111Ill1lIllIIIl.IllI1l1l1(AutoTotem.class) && !AutoTotem.l1ll11lllIlIlll1l11I1II1lll.Il1Il11IIIIlI11l1I() || var2 != Hand.OFF_HAND) {
                     int var8 = var2.equals(Hand.MAIN_HAND) ? GC.player.getInventory().getSelectedSlot() : 40;
                     int var9 = GC.player.getInventory().getSelectedSlot();
                     var5.II1Il11l111II11IIl(
                        I111lIlIIll1III1IIII1.class,
                        var2x -> {
                           if (!InventorySetting.lI11l1I1l.Ill1ll111IllIlI11ll1()
                              || !GC.player.lastPlayerInput.jump()
                                 && !GC.player.isSprinting()
                                 && !GC.player.lastPlayerInput.forward()
                                 && !GC.player.lastPlayerInput.backward()
                                 && !GC.player.lastPlayerInput.left()
                                 && !GC.player.lastPlayerInput.right()) {
                              II1Il11l111II11IIl(var4, var8, false);
                              closeScreen();
                              return true;
                           } else {
                              return false;
                           }
                        }
                     );
                     var5.II1Il11l111II11IIl(Il1II11111lIl1l1lllllllI11I.class, var3x -> {
                        if (var3x.isCancelled()) {
                           return false;
                        }

                        if (var2 == Hand.MAIN_HAND) {
                           GC.player.getInventory().setSelectedSlot(var8);
                           IllIlII1l1IIII11lllll1III1.useItem(var2);
                           if (org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().IIlI1IIII1IIl1ll1lIl()) {
                              IllIlII1l1IIII11lllll1III1.useItem(var2);
                           }

                           GC.player.getInventory().setSelectedSlot(var9);
                           if (org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().IIlI1IIII1IIl1ll1lIl()) {
                              GC.interactionManager.stopUsingItem(GC.player);
                           }
                        } else {
                           IllIlII1l1IIII11lllll1III1.useItem(var2);
                           if (org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().IIlI1IIII1IIl1ll1lIl()) {
                              IllIlII1l1IIII11lllll1III1.useItem(var2);
                           }
                        }

                        var3x.cancel();
                        return true;
                     });
                     var5.II1Il11l111II11IIl(
                        I111lIlIIll1III1IIII1.class,
                        var2x -> {
                           if (!InventorySetting.lI11l1I1l.Ill1ll111IllIlI11ll1()
                              || !GC.player.lastPlayerInput.jump()
                                 && !GC.player.isSprinting()
                                 && !GC.player.lastPlayerInput.forward()
                                 && !GC.player.lastPlayerInput.backward()
                                 && !GC.player.lastPlayerInput.left()
                                 && !GC.player.lastPlayerInput.right()) {
                              II1Il11l111II11IIl(var4, var8, false);
                              closeScreen();
                              return true;
                           } else {
                              return false;
                           }
                        }
                     );
                     if (InventorySetting.lI11l1I1l.Ill1ll111IllIlI11ll1()) {
                        var5.l1I1IlllIlI(PlayerInputEvent.class, var0x -> {
                           var0x.IllIIll11lIIll1lIl111();
                           return true;
                        });
                     }
                  }
               } else {
                  var5.II1Il11l111II11IIl(
                     Il1II11111lIl1l1lllllllI11I.class,
                     var2x -> {
                        if ((!I111Ill1lIllIIIl.IllI1l1l1(AutoTotem.class) || AutoTotem.l1ll11lllIlIlll1l11I1II1lll.Il1Il11IIIIlI11l1I())
                           && var2 == Hand.OFF_HAND) {
                           return true;
                        } else if (var2x.isCancelled()) {
                           return false;
                        } else if (!InventorySetting.lI11l1I1l.Ill1ll111IllIlI11ll1()
                           || !GC.player.lastPlayerInput.jump()
                              && !GC.player.isSprinting()
                              && !GC.player.lastPlayerInput.forward()
                              && !GC.player.lastPlayerInput.backward()
                              && !GC.player.lastPlayerInput.left()
                              && !GC.player.lastPlayerInput.right()) {
                           II1Il11l111II11IIl(var4, var2);
                           closeScreen();
                           return true;
                        } else {
                           return false;
                        }
                     }
                  );
                  if (InventorySetting.lI11l1I1l.Ill1ll111IllIlI11ll1()) {
                     var5.l1I1IlllIlI(PlayerInputEvent.class, var0x -> {
                        var0x.IllIIll11lIIll1lIl111();
                        return true;
                     });
                  }
               }
            }

            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1I1IIl111Il1l1l().II1Il11l111II11IIl(var5);
         }
      }
   }

   public static void ItemFilter(Item var0) {
      l1I1IlllIlI(var0, var0x -> true);
   }

   public static boolean II1Il11l111II11IIl(Slot var0, int var1, Hand var2, boolean var3) {
      if (var0 != null && GC.player != null) {
         ScreenHandler var4 = GC.player.currentScreenHandler;
         if (!(var4 instanceof PlayerScreenHandler) || !var4.getCursorStack().isEmpty()) {
            return false;
         }

         if (!(var0.getStack().getItem() instanceof BundleItem)) {
            return false;
         }

         BundleContentsComponent var5 = (BundleContentsComponent)var0.getStack().get(DataComponentTypes.BUNDLE_CONTENTS);
         if (var5 != null && var1 >= 0 && var1 < var5.size()) {
            int var6 = var2.equals(Hand.OFF_HAND) ? 45 : 36 + GC.player.getInventory().getSelectedSlot();
            if (var6 == var0.id) {
               return false;
            }

            l1lll11l1l(var0, var1);
            II1Il11l111II11IIl(var0.id, 1, SlotActionType.PICKUP, false);
            if (var4.getCursorStack().isEmpty()) {
               return false;
            }

            II1Il11l111II11IIl(var6, 0, SlotActionType.PICKUP, false);
            if (!var4.getCursorStack().isEmpty()) {
               II1Il11l111II11IIl(var0.id, 0, SlotActionType.PICKUP, false);
            }

            if (!var4.getCursorStack().isEmpty()) {
               II1Il11l111II11IIl(var4, var0, var6);
            }

            closeScreen();
            if (var3) {
               ll1lIII1I1I1I11I111l1I1ll();
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean l1IIl11lI(Class<?> var0) {
      return !I111Ill1lIllIIIl.IllI1l1l1(var0);
   }

   public static Slot II1Il11l111II11IIl(Item var0, Comparator<Slot> var1, Predicate<Slot> var2) {
      return ll1Il1IIIl1lI().filter(var1x -> var1x.getStack().getItem().equals(var0)).filter(var2).max(var1).orElse(null);
   }

   public static void II1Il11l111II11IIl() {
   }

   private static void l1lll11l1l(Slot var0, int var1) {
      if (BundleItem.getSelectedStackIndex(var0.getStack()) != var1) {
         GC.player.networkHandler.sendPacket(new BundleItemSelectedC2SPacket(var0.id, var1));
         BundleItem.setSelectedStackIndex(var0.getStack(), var1);
      }
   }

   private static void II1Il11l111II11IIl(ScreenHandler var0, Slot var1, int var2) {
      Slot var3 = IIl1IlII1III1IIl1IIl(var0);
      if (var3 != null) {
         II1Il11l111II11IIl(var3.id, 0, SlotActionType.PICKUP, false);
      } else {
         II1Il11l111II11IIl(var2, 0, SlotActionType.PICKUP, false);
         II1Il11l111II11IIl(var1.id, 0, SlotActionType.PICKUP, false);
      }
   }

   public static void IllI1l1l1(int var0, int var1, boolean var2) {
      II1Il11l111II11IIl(var0, 0, SlotActionType.SWAP, false);
      closeScreen();
      II1Il11l111II11IIl(var1, 0, SlotActionType.SWAP, false);
      II1Il11l111II11IIl(var0, 0, SlotActionType.SWAP, false);
      if (var2) {
         ll1lIII1I1I1I11I111l1I1ll();
      }
   }

   public static void l1I1IlllIlI(Item var0, Predicate<Slot> var1) {
      II1Il11l111II11IIl(var0, var1, Hand.MAIN_HAND);
   }

   public static void II1Il11l111II11IIl(int var0, int var1, int var2, SlotActionType var3, boolean var4) {
      GC.interactionManager.clickSlot(var0, var1, var2, var3, GC.player);
      if (var4) {
         GC.player.currentScreenHandler.onSlotClick(var1, var2, var3, GC.player);
      }
   }

   public static Slot II1Il11l111II11IIl(Predicate<Slot> var0, Comparator<Slot> var1) {
      return ll1Il1IIIl1lI().filter(var0).max(var1).orElse(null);
   }

   public static void II1Il11l111II11IIl(int var0, int var1, SlotActionType var2, boolean var3) {
      II1Il11l111II11IIl(GC.player.currentScreenHandler.syncId, var0, var1, var2, var3);
   }

   public static boolean II1Il11l111II11IIl(l1lII1IllIII.II1Il11l111II11IIl var0, Hand var1, boolean var2) {
      if (var0 == null) {
         return false;
      } else if (!var0.II11llIlllllI1l1lllI11l1IlI()) {
         II1Il11l111II11IIl(var0.III1llIIlI11I1IIIl11l1l11l11(), var1, var2);
         return true;
      } else {
         return II1Il11l111II11IIl(var0.III1llIIlI11I1IIIl11l1l11l11(), var0.ll11III1lll1II(), var1, var2);
      }
   }

   public static int IIIlll111l111(Predicate<Slot> var0) {
      return ll1Il1IIIl1lI().filter(var0).mapToInt(var0x -> var0x.getStack().getCount()).sum();
   }

   public static void II1Il11l111II11IIl(int var0, int var1, boolean var2, boolean var3) {
      if (var0 != var1 && var0 != -1) {
         int var4 = Math.toIntExact(ll1Il1IIIl1lI().count());
         int var5 = var0 - 36;
         if (var5 >= 0 && var5 <= 8 && var4 == 46) {
            if (var2) {
               I111Ill1lIllIIIl.II1Il11l111II11IIl(l1lII1IllIII.class, () -> II1Il11l111II11IIl(var1, var5, SlotActionType.SWAP, false));
            } else {
               II1Il11l111II11IIl(var1, var5, SlotActionType.SWAP, false);
               closeScreen();
            }
         } else if (!ElytraHelper.l1Ill1Il1111111I1I1l.isEnabled() || var1 != 6 || !ElytraHelper.l1Ill1Il1111111I1I1l.Il11Il1111lIlIllIlIll1Il()) {
            if (var2) {
               if (InventorySetting.lI11l1I1l.lI11lIIII11I()) {
                  I111Ill1lIllIIIl.II1Il11l111II11IIl(l1lII1IllIII.class, () -> IllI1l1l1(var0, var1, var3));
               } else {
                  I1I1lll1lIII1Il1llll1.l1I1IlllIlI var6 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
                     .l1I1IIl111Il1l1l()
                     .II1Il11l111II11IIl_R1(l1lII1IllIII.class)
                     .II1Il11l111II11IIl(
                        PlayerInputEvent.class,
                        var1x -> {
                           if (InventorySetting.lI11l1I1l.Ill1ll111IllIlI11ll1()) {
                              var1x.IllIIll11lIIll1lIl111();
                              if (GC.player.lastPlayerInput.jump()
                                 || GC.player.isSprinting()
                                 || GC.player.lastPlayerInput.forward()
                                 || GC.player.lastPlayerInput.backward()
                                 || GC.player.lastPlayerInput.left()
                                 || GC.player.lastPlayerInput.right()) {
                                 return false;
                              }
                           }

                           II1Il11l111II11IIl(var0, 0, SlotActionType.SWAP, false);
                           closeScreen();
                           return true;
                        },
                        0
                     )
                     .II1Il11l111II11IIl(PlayerInputEvent.class, var0x -> true)
                     .II1Il11l111II11IIl(
                        PlayerInputEvent.class,
                        var2x -> {
                           if (InventorySetting.lI11l1I1l.Ill1ll111IllIlI11ll1()) {
                              var2x.IllIIll11lIIll1lIl111();
                              if (GC.player.lastPlayerInput.jump()
                                 || GC.player.isSprinting()
                                 || GC.player.lastPlayerInput.forward()
                                 || GC.player.lastPlayerInput.backward()
                                 || GC.player.lastPlayerInput.left()
                                 || GC.player.lastPlayerInput.right()) {
                                 return false;
                              }
                           }

                           II1Il11l111II11IIl(var1, 0, SlotActionType.SWAP, false);
                           closeScreen();
                           II1Il11l111II11IIl(var0, 0, SlotActionType.SWAP, false);
                           closeScreen();
                           return true;
                        }
                     );
                  org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1I1IIl111Il1l1l().II1Il11l111II11IIl(var6, 0);
               }
            } else {
               IllI1l1l1(var0, var1, var3);
               closeScreen();
            }
         }
      }
   }

   public static Slot II1Il11l111II11IIl(ScreenHandler var0, Item var1, Comparator<Slot> var2, Predicate<Slot> var3) {
      return var0.slots.stream().filter(var1x -> var1x.getStack().getItem().equals(var1)).filter(var3).max(var2).orElse(null);
   }

   public static void II1Il11l111II11IIl(Slot var0, int var1, boolean var2) {
      II1Il11l111II11IIl(var0, var1, SlotActionType.SWAP, false);
      if (var2) {
         ll1lIII1I1I1I11I111l1I1ll();
      }
   }

   public static void II1Il11l111II11IIl(Slot var0, int var1, boolean var2, boolean var3) {
      if (var0 != null) {
         II1Il11l111II11IIl(var0.id, var1, var2, var3);
      }
   }

   public static Slot II1Il11l111II11IIl(StatusEffectCategory var0) {
      return ll1Il1IIIl1lI()
         .filter(
            var1 -> {
               ItemStack var2 = var1.getStack();
               PotionContentsComponent var3 = (PotionContentsComponent)var2.get(DataComponentTypes.POTION_CONTENTS);
               if (var2.getItem().equals(Items.SPLASH_POTION) && var3 != null) {
                  StatusEffectCategory var4 = var0.equals(StatusEffectCategory.BENEFICIAL) ? StatusEffectCategory.HARMFUL : StatusEffectCategory.BENEFICIAL;
                  long var5 = StreamSupport.<StatusEffectInstance>stream(var3.getEffects().spliterator(), false)
                     .filter(var1x -> ((StatusEffect)var1x.getEffectType().value()).getCategory().equals(var0))
                     .count();
                  long var7 = StreamSupport.<StatusEffectInstance>stream(var3.getEffects().spliterator(), false)
                     .filter(var1x -> ((StatusEffect)var1x.getEffectType().value()).getCategory().equals(var4))
                     .count();
                  return var5 >= var7;
               } else {
                  return false;
               }
            }
         )
         .findFirst()
         .orElse(null);
   }

   public static Slot II1Il11l111II11IIl(ScreenHandler var0, Item var1) {
      return var0.slots.stream().filter(var1x -> var1x.getStack().getItem() == var1).findFirst().orElse(null);
   }

   public static Slot II1Il11l111II11IIl(Item var0, Predicate<Slot> var1) {
      return II1Il11l111II11IIl(var0, Comparator.comparingInt(var0x -> var0x.id), var1);
   }

   public static int llIII1l1I1llIIllI() {
      for (int var0 = 0; var0 < 9; var0++) {
         if (GC.player.getInventory().getStack(var0).isEmpty()) {
            return var0;
         }
      }

      int var2 = GC.player.getInventory().getSelectedSlot();

      for (int var1 = 8; var1 >= 0; var1--) {
         if (var1 != var2 && !I1lll11l(GC.player.getInventory().getStack(var1))) {
            return var1;
         }
      }

      return var2 == 8 ? 7 : 8;
   }

   public static Slot I1111ll111l1() {
      long var0 = ll1Il1IIIl1lI().count();
      int var2 = var0 == 46L ? 10 : 9;
      return ll1Il1IIIl1lI().toList().get(Math.toIntExact(var0 - var2 + GC.player.getInventory().getSelectedSlot()));
   }

   public static Slot II1Il11l111II11IIl(ScreenHandler var0, Predicate<Slot> var1) {
      return (Slot)var0.slots.stream().filter(var1).findFirst().orElse(null);
   }

   public static int II1Il11l111II11IIl(Predicate<ItemStack> var0, Predicate<Slot> var1) {
      if (GC.player != null && GC.player.currentScreenHandler != null) {
         int var2 = 0;

         for (Slot var4 : GC.player.currentScreenHandler.slots) {
            if (var1.test(var4)) {
               ItemStack var5 = var4.getStack();
               if (!var5.isEmpty() && var0.test(var5)) {
                  var2 += var5.getCount();
               } else {
                  BundleContentsComponent var6 = (BundleContentsComponent)var5.get(DataComponentTypes.BUNDLE_CONTENTS);
                  if (var6 != null) {
                     for (int var7 = 0; var7 < var6.size(); var7++) {
                        ItemStack var8 = var6.get(var7);
                        if (!var8.isEmpty() && var0.test(var8)) {
                           var2 += var8.getCount();
                        }
                     }
                  }
               }
            }
         }

         return var2;
      } else {
         return 0;
      }
   }

   public static void IIlIlIIIl111IIllIl1IllI111() {
      ScreenHandler var0 = GC.player.currentScreenHandler;
      GC.player
         .networkHandler
         .sendPacket(
            new ClickSlotC2SPacket(
               var0.syncId, var0.getRevision() + 1, (short)0, (byte)0, SlotActionType.PICKUP_ALL, Int2ObjectMaps.emptyMap(), ItemStackHash.EMPTY
            )
         );
   }

   public static void II1Il11l111II11IIl(Slot var0, Hand var1) {
      II1Il11l111II11IIl(var0, var1, false);
      closeScreen();
      IllIlII1l1IIII11lllll1III1.useItem(var1);
      II1Il11l111II11IIl(var0, var1, true);
   }

   public static Slot l1I1IlllIlI(List<Item> var0, Comparator<Slot> var1) {
      return ll1Il1IIIl1lI().filter(var1x -> var0.contains(var1x.getStack().getItem())).max(var1).orElse(null);
   }

   public static boolean II1Il11l111II11IIl(l1lII1IllIII.II1Il11l111II11IIl var0) {
      if (var0 != null && var0.II11llIlllllI1l1lllI11l1IlI() && GC.player != null) {
         ScreenHandler var1 = GC.player.currentScreenHandler;
         if (var1 instanceof PlayerScreenHandler && var1.getCursorStack().isEmpty()) {
            Slot var2 = var0.III1llIIlI11I1IIIl11l1l11l11();
            if (!(var2.getStack().getItem() instanceof BundleItem)) {
               return false;
            }

            BundleContentsComponent var3 = (BundleContentsComponent)var2.getStack().get(DataComponentTypes.BUNDLE_CONTENTS);
            if (var3 != null && var0.ll11III1lll1II() < var3.size()) {
               Slot var4 = IIl1IlII1III1IIl1IIl(var1);
               if (var4 == null) {
                  return false;
               }

               l1lll11l1l(var2, var0.ll11III1lll1II());
               II1Il11l111II11IIl(var2.id, 1, SlotActionType.PICKUP, false);
               if (var1.getCursorStack().isEmpty()) {
                  return false;
               }

               II1Il11l111II11IIl(var4.id, 0, SlotActionType.PICKUP, false);
               closeScreen();
               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static void II1Il11l111II11IIl(Slot var0, int var1, SlotActionType var2, boolean var3) {
      if (var0 != null) {
         II1Il11l111II11IIl(var0.id, var1, var2, var3);
      }
   }

   public static void closeScreen() {
      if (GC.player.currentScreenHandler instanceof PlayerScreenHandler) {
         GC.player.networkHandler.sendPacket(new CloseHandledScreenC2SPacket(GC.player.currentScreenHandler.syncId));
      } else {
         GC.player.closeHandledScreen();
      }
   }

   public static int II1Il11l111II11IIl(Item var0) {
      return 0;
   }

   public static l1lII1IllIII.II1Il11l111II11IIl l1I1IlllIlI(Item var0, Comparator<ItemStack> var1, Predicate<Slot> var2) {
      return II1Il11l111II11IIl(var1x -> var1x.getItem().equals(var0), var1, var2);
   }

   public static void II1Il11l111II11IIl(Slot var0, Hand var1, boolean var2) {
      if (var0 != null
         && var0.id != -1
         && (!var1.equals(Hand.OFF_HAND) || var0.inventory instanceof PlayerInventory || var0.inventory instanceof EnderChestInventory)) {
         int var3 = var1.equals(Hand.MAIN_HAND) ? GC.player.getInventory().getSelectedSlot() : 40;
         II1Il11l111II11IIl(var0, var3, var2);
      }
   }

   public static void ll1lIII1I1I1I11I111l1I1ll() {
      if (__avt == 23070) {
         if (InventorySetting.lI11l1I1l.lI1l1IlllIl()) {
            lIIl11II1lllIII1Il();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static void I1lIIII1III1lIlIl1l(int var0, int var1, boolean var2) {
   }

   public static void I1lIIII1III1lIlIl1l(Class<?> var0) {
      org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1I1IIl111Il1l1l().l1I1IlllIlI(var0);
   }

   public static int lll11lIl1IlllI11lIlI1IlIlIIIIl(List<Item> var0) {
      return IntStream.range(0, 9).filter(var1 -> var0.contains(GC.player.getInventory().getStack(var1).getItem())).findFirst().orElse(-1);
   }

   public static Stream<Slot> ll1Il1IIIl1lI() {
      return GC.player.currentScreenHandler.slots.stream();
   }

   public static boolean II1Il11l111II11IIl(Class<?> var0, Predicate<ItemStack> var1) {
      if (GC.player != null
         && GC.player.currentScreenHandler instanceof PlayerScreenHandler
         && I111Ill1lIllIIIl.IllI1l1l1(var0)
         && lI1IlIl1I11II111l11l(var1) != null) {
         I111Ill1lIllIIIl.II1Il11l111II11IIl(var0, () -> {
            Slot var1x = lI1IlIl1I11II111l11l(var1);
            if (var1x != null && GC.player.currentScreenHandler instanceof PlayerScreenHandler && I111Ill1lIllIIIl.IllI1l1l1(AutoTotem.class)) {
               II1Il11l111II11IIl(var1x, llIII1l1I1llIIllI(), false);
            }
         });
         return true;
      } else {
         return false;
      }
   }

   public static void II1Il11l111II11IIl(Item var0, Hand var1) {
      II1Il11l111II11IIl(var0, var0x -> true, var1);
   }

   public static void l1I1IlllIlI(Slot var0, int var1, boolean var2) {
      II1Il11l111II11IIl(var0, var1, var2, false);
   }

   private static boolean I1lll11l(ItemStack var0) {
      return var0.isIn(ItemTags.SWORDS)
         || var0.isIn(ItemTags.AXES)
         || var0.isIn(ItemTags.PICKAXES)
         || var0.isOf(Items.TOTEM_OF_UNDYING)
         || var0.isOf(Items.GOLDEN_APPLE)
         || var0.isOf(Items.ENCHANTED_GOLDEN_APPLE)
         || var0.isOf(Items.END_CRYSTAL)
         || var0.isOf(Items.OBSIDIAN)
         || var0.isOf(Items.ENDER_PEARL)
         || var0.isOf(Items.COBWEB)
         || var0.isOf(Items.RESPAWN_ANCHOR)
         || var0.isOf(Items.GLOWSTONE)
         || var0.isOf(Items.MACE);
   }

   public static int l1I1IIl111Il1l1l(Item var0) {
      return IntStream.range(0, 45)
         .filter(var1 -> Objects.requireNonNull(GC.player).getInventory().getStack(var1).getItem().equals(var0))
         .map(var0x -> GC.player.getInventory().getStack(var0x).getCount())
         .sum();
   }

   public static void l1I1IlllIlI(Slot var0, int var1) {
      II1Il11l111II11IIl(var0, var1, SlotActionType.SWAP, false);
   }

   public static Slot l11IllI1I11(Item var0) {
      return II1Il11l111II11IIl(var0, var0x -> true);
   }

   public static boolean lIIl11l111lIIl1ll(ItemStack var0, String var1) {
      if (var0.isEmpty()) {
         return false;
      }

      NbtComponent var2 = (NbtComponent)var0.get(DataComponentTypes.CUSTOM_DATA);
      return var2 == null ? false : var2.copyNbt().toString().contains(var1);
   }

   public static Slot lI1I1llI1I1IIlIIII1Illll1lI1l1() {
      return ll1Il1IIIl1lI()
         .filter(var0 -> var0.getStack().get(DataComponentTypes.FOOD) != null && !((FoodComponent)var0.getStack().get(DataComponentTypes.FOOD)).canAlwaysEat())
         .max(Comparator.comparingDouble(var0 -> ((FoodComponent)var0.getStack().get(DataComponentTypes.FOOD)).saturation()))
         .orElse(null);
   }

   public static void lIIl11II1lllIII1Il() {
      if (__avt == 23070) {
         ScreenHandler var0 = GC.player.currentScreenHandler;
         ItemStack var1 = ((Item)Registries.ITEM.get((int)lIlIIlI1IlllI11.UserSearchApi(0.0, 100.0))).getDefaultStack();
         ItemStackHash var2 = ItemStackHash.fromItemStack(var1, GC.player.networkHandler.getComponentHasher());
         GC.player
            .networkHandler
            .sendPacket(
               new ClickSlotC2SPacket(var0.syncId, var0.getRevision(), (short)0, (byte)0, SlotActionType.PICKUP_ALL, Int2ObjectMaps.singleton(0, var2), var2)
            );
      } else {
         throw new IllegalStateException();
      }
   }

   public static Slot Ill111IlI11l(RegistryEntry<StatusEffect> var0) {
      return ll1Il1IIIl1lI()
         .filter(
            var1 -> {
               PotionContentsComponent var2 = (PotionContentsComponent)var1.getStack().get(DataComponentTypes.POTION_CONTENTS);
               return var2 == null
                  ? false
                  : StreamSupport.<StatusEffectInstance>stream(var2.getEffects().spliterator(), false).anyMatch(var1x -> var1x.getEffectType().equals(var0));
            }
         )
         .findFirst()
         .orElse(null);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static boolean IlI1Il1I1llIlI() {
      return ll1Il1IIIl1lI().toList().size() != 46;
   }

   public static final class II1Il11l111II11IIl {
      private final Slot yr;
      private final int ys;
      private final ItemStack yt;
      private static final int __avt = 23070;

      public int ll11III1lll1II() {
         return this.ys;
      }

      public ItemStack lll1IIIlIl1lIllll11ll() {
         return this.yt;
      }

      public II1Il11l111II11IIl(Slot var1, int var2, ItemStack var3) {
         this.yr = var1;
         this.ys = var2;
         this.yt = var3;
      }

      public static l1lII1IllIII.II1Il11l111II11IIl CosmeticsConfig(Slot var0) {
         if (__avt == 23070) {
            return var0 == null ? null : new l1lII1IllIII.II1Il11l111II11IIl(var0, -1, var0.getStack());
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public final int lll1IIIlIl1lIllll11ll_R1() {
         return 0;
      }

      public Slot III1llIIlI11I1IIIl11l1l11l11() {
         return this.yr;
      }

      public boolean II11llIlllllI1l1lllI11l1IlI() {
         if (__avt == 23070) {
            return this.ys >= 0;
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
