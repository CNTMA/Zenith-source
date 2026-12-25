package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import org.zenith.I111Ill1lIllIIIl;
import org.zenith.ModuleInfo;
import org.zenith.I1I1lll1lIII1Il1llll1;
import org.zenith.ModuleCategory;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Illl1IlIlI1Il11ll11;
import org.zenith.Module;
import org.zenith.l1lII1IllIII;
import org.zenith.BooleanSetting;
import org.zenith.l1llIlll1IIIIll11l1l11lII;
import org.zenith.PlayerTickEvent;
import org.zenith.PlayerInputEvent;
import org.zenith.ll1IlIIl1l1lI11lI111l;
import org.zenith.ll1ll1l11l1lllIIIIl1;
import org.zenith.PacketEvent;
import org.zenith.ModeSetting;
import org.zenith.lllllIIII1l1111IllI;
import org.zenith.client.modules.impl.misc.InventorySetting;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "Gui Walk", category = ModuleCategory.MOVEMENT, description = "module.guiwalk.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class GuiWalk extends Module {
   public static final GuiWalk IlIl1III111l1 = new GuiWalk();
   private final ModeSetting mode = new ModeSetting("module.guiWalk.mode", "module.guiWalk.mode.desc");
   private final ModeSetting.II1Il11l111II11IIl Ill1l1lII1IIl11I1l1III111II1 = new ModeSetting.II1Il11l111II11IIl(
         this.mode, "module.guiWalk.mode.visual"
      )
      .IIllI1lIlI11II1IllI();
   private final ModeSetting.II1Il11l111II11IIl II11lI11l1lIl = new ModeSetting.II1Il11l111II11IIl(
      this.mode, "module.guiWalk.mode.grim"
   );
   private final ModeSetting.II1Il11l111II11IIl lIl11lI1lIlll = new ModeSetting.II1Il11l111II11IIl(
      this.mode, "HolyWorld"
   );
   private final BooleanSetting cameraLock = new BooleanSetting(
      "module.guiWalk.cameraLock", "module.guiWalk.cameraLock.desc", true, this.II11lI11l1lIl::isSelected
   );
   private SlotActionType I1l1I1ll11I = null;
   private final List<Packet<?>> l1Il1l11lIll1II1 = new ArrayList<>();
   boolean IIl11I1Ill11I11ll1II1 = false;
   boolean Illl1Il1lIlII1lIIII1llI = false;
   boolean I11llllllI11lllI1l1 = false;
   private static final int __avt = __aetherealVaultGate();

   private GuiWalk() {
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (GC.player.currentScreenHandler instanceof PlayerScreenHandler) {
         if (I111Ill1lIllIIIl.lIIl1IIl1()
            && (!this.Ill1l1lII1IIl11I1l1III111II1.isSelected() || !this.Illl1Il1lIlII1lIIII1llI)
            && !this.I11llllllI11lllI1l1
            && (!this.l1Il1l11lIll1II1.isEmpty() || GC.player.currentScreenHandler.getCursorStack().isEmpty())) {
            I111Ill1lIllIIIl.Il1Il1I1lllI1ll1lI1();
         }
      } else {
         this.Illl1Il1lIlII1lIIII1llI = false;
         this.I11llllllI11lllI1l1 = false;
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (!this.lIl11lI1lIlll.isSelected()) {
         try {
            if (IllIlII1l1IIII11lllll1III1.lIIllII1ll()) {
               return;
            }

            if (GC.player.currentScreenHandler instanceof PlayerScreenHandler) {
               if (!this.IIl11I1Ill11I11ll1II1) {
                  return;
               }

               this.IIl11I1Ill11I11ll1II1 = false;
               if (Objects.requireNonNull(var1.lII11l1II11lllI111I1l1I1l1()) instanceof ClickSlotC2SPacket var2
                  && (!this.l1Il1l11lIll1II1.isEmpty() || ll1ll1l11l1lllIIIIl1.l1I111llIlI11l())
                  && I111Ill1lIllIIIl.lIIl1IIl1()) {
                  this.l1Il1l11lIll1II1.add(var2);
                  this.I1l1I1ll11I = var2.actionType();
                  var1.setCancelled(true);
               }
            }
         } catch (Exception var4) {
            var4.printStackTrace();
         }
      }
   }

   @EventTarget
   public void II1Il11l111II11IIl(Illl1IlIlI1Il11ll11 var1) {
      if (var1.IIIl1lllllIl1lIIIlI1lI() >= 0) {
         Slot var2 = GC.player.currentScreenHandler.getSlot(var1.IIIl1lllllIl1lIIIlI1lI());
         ItemStack var3 = var2.getStack();
         if (var3.get(DataComponentTypes.CUSTOM_DATA) != null) {
         }
      }

      if (!this.lIl11lI1lIlll.isSelected()) {
         if (GC.player.currentScreenHandler instanceof PlayerScreenHandler) {
            SlotActionType var4 = var1.I111IIl1I111IIII();
            if (this.Ill1l1lII1IIl11I1l1III111II1.isSelected()) {
               if (ll1ll1l11l1lllIIIIl1.l1I111llIlI11l()) {
                  var1.setCancelled(true);
               } else {
                  this.Illl1Il1lIlII1lIIII1llI = true;
               }
            }

            if (this.l1Il1l11lIll1II1.isEmpty() && !ll1ll1l11l1lllIIIIl1.l1I111llIlI11l()) {
               this.I11llllllI11lllI1l1 = true;
            } else if ((var1.l11I1I11I1() != 1 || !var4.equals(SlotActionType.PICKUP))
               && (this.I1l1I1ll11I != SlotActionType.PICKUP || var1.I111IIl1I111IIII() != SlotActionType.QUICK_MOVE)
               && (this.I1l1I1ll11I != SlotActionType.QUICK_MOVE || var1.I111IIl1I111IIII() != SlotActionType.PICKUP)
               && (this.I1l1I1ll11I != SlotActionType.QUICK_MOVE || var1.I111IIl1I111IIII() != SlotActionType.PICKUP_ALL)
               && (this.I1l1I1ll11I != SlotActionType.PICKUP_ALL || var1.I111IIl1I111IIII() != SlotActionType.QUICK_MOVE)) {
               this.IIl11I1Ill11I11ll1II1 = true;
            } else {
               var1.setCancelled(true);
            }
         }
      }
   }

   @EventTarget
   public void II1Il11l111II11IIl(ll1IlIIl1l1lI11lI111l var1) {
      if (!this.lIl11lI1lIlll.isSelected()) {
         if (GC.player.currentScreenHandler instanceof PlayerScreenHandler) {
            if (this.Ill1l1lII1IIl11I1l1III111II1.isSelected()) {
               if (!this.Illl1Il1lIlII1lIIII1llI) {
                  var1.setCancelled(true);
               }

               this.Illl1Il1lIlII1lIIII1llI = false;
            } else if (this.I11llllllI11lllI1l1 && this.l1Il1l11lIll1II1.isEmpty()) {
               this.I11llllllI11lllI1l1 = false;
            } else {
               this.I11llllllI11lllI1l1 = false;
               if (ll1ll1l11l1lllIIIIl1.l1I111llIlI11l() || !this.l1Il1l11lIll1II1.isEmpty()) {
                  var1.setCancelled(true);
               }

               if (!this.l1Il1l11lIll1II1.isEmpty()) {
                  this.I1l1I1ll11I = null;
                  this.IIl11I1Ill11I11ll1II1 = false;
                  ArrayList var2 = new ArrayList<>(this.l1Il1l11lIll1II1);
                  this.l1Il1l11lIll1II1.clear();
                  I1I1lll1lIII1Il1llll1.l1I1IlllIlI var3 = new I1I1lll1lIII1Il1llll1.l1I1IlllIlI(GuiWalk.class);
                  if (InventorySetting.lI11l1I1l.lI11lIIII11I()) {
                     var3.II1Il11l111II11IIl(
                        PlayerInputEvent.class,
                        var1x -> {
                           var1x.IllIIll11lIIll1lIl111();
                           if (!GC.player.lastPlayerInput.jump()
                              && !GC.player.isSprinting()
                              && !GC.player.lastPlayerInput.forward()
                              && !GC.player.lastPlayerInput.backward()
                              && !GC.player.lastPlayerInput.left()
                              && !GC.player.lastPlayerInput.right()) {
                              var2.forEach(var0x -> GC.getNetworkHandler().sendPacket(var0x));
                              l1lII1IllIII.closeScreen();
                              return true;
                           } else {
                              return false;
                           }
                        }
                     );
                  } else {
                     for (int var4 = 0; var4 < var2.size(); var4++) {
                        Packet var5 = (Packet)var2.get(var4);
                        var3.II1Il11l111II11IIl(
                           l1llIlll1IIIIll11l1l11lII.class,
                           var1x -> {
                              if (!(GC.player.currentScreenHandler instanceof PlayerScreenHandler)) {
                                 l1lII1IllIII.closeScreen();
                              }

                              if (!GC.player.lastPlayerInput.jump()
                                 && !GC.player.isSprinting()
                                 && !GC.player.lastPlayerInput.forward()
                                 && !GC.player.lastPlayerInput.backward()
                                 && !GC.player.lastPlayerInput.left()
                                 && !GC.player.lastPlayerInput.right()) {
                                 GC.getNetworkHandler().sendPacket(var5);
                                 return true;
                              } else {
                                 return false;
                              }
                           }
                        );
                     }

                     var3.II1Il11l111II11IIl(
                        PlayerInputEvent.class,
                        var0 -> {
                           if (!GC.player.lastPlayerInput.jump()
                              && !GC.player.isSprinting()
                              && !GC.player.lastPlayerInput.forward()
                              && !GC.player.lastPlayerInput.backward()
                              && !GC.player.lastPlayerInput.left()
                              && !GC.player.lastPlayerInput.right()) {
                              l1lII1IllIII.closeScreen();
                              return true;
                           } else {
                              return false;
                           }
                        }
                     );
                     var3.l1I1IlllIlI(PlayerInputEvent.class, var0 -> {
                        var0.IllIIll11lIIll1lIl111();
                        return true;
                     });
                     if (this.cameraLock.isEnabled()) {
                        var3.l1I1IlllIlI(
                           IIIII1111111I11l1l1I1l1I1lI1l.class,
                           var1x -> {
                              GA.II1Il11l111II11IIl(
                                 new lllllIIII1l1111IllI(
                                    GA.I1IIIII1IIlIIllIlI1I1l1l1lIII(), GA::I1IIIII1IIlIIllIlI1I1l1l1lIII, GA.I1l1llI1IlI1().IIIl11IIII11llIIl111l()
                                 ),
                                 999,
                                 this,
                                 1
                              );
                              return true;
                           }
                        );
                     }
                  }

                  II1Il11l111II11IIl.l1I1IlllIlI().l1I1IIl111Il1l1l().II1Il11l111II11IIl(var3);
               }
            }
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
