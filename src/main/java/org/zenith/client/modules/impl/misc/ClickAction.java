package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import org.zenith.I111Ill1lIllIIIl;
import org.zenith.I1I111ll;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.SimulatedPlayerInput;
import org.zenith.Rotation;
import org.zenith.Il1II11111lIl1l1lllllllI11I;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.KeybindSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.l11I1lIll1III;
import org.zenith.KeyEvent;
import org.zenith.l1lII1IllIII;
import org.zenith.Setting;
import org.zenith.lIIII11lIIl1;
import org.zenith.Render3DEvent;
import org.zenith.lllllIIII1l1111IllI;
import org.zenith.client.modules.impl.render.predictions.Predictions;

@ModuleInfo(name = "ClickAction", description = "module.clickaction.description", category = ModuleCategory.MISC)
public final class ClickAction extends Module {
   private final KeybindSetting friendBind = new KeybindSetting("module.clickAction.friendBind", "module.clickAction.friendBind.desc");
   private final KeybindSetting expBind = new KeybindSetting("module.clickAction.expBind", "module.clickAction.expBind.desc");
   private final List<ClickAction.II1Il11l111II11IIl> lllII1ll111l1I1l1lIII = new ArrayList<>();
   private final IlI11lIIlIl1Il1I1lI I1I1l1Il11IlllII1lIl1IllI = new IlI11lIIlIl1Il1I1lI();
   public static final ClickAction lII11llIlllIIlI1Il1Ill1 = new ClickAction();
   private Slot llI1IlIll1 = null;
   private boolean l1111IIIlIIlI111IIIll11IIIl = false;
   private static final int __avt = __aetherealVaultGate();

   @Override
   public List<Setting> getSettings() {
      if (__avt == 23070) {
         ArrayList var1 = new ArrayList();
         var1.add(this.expBind);
         var1.add(this.friendBind);
         var1.addAll(this.lllII1ll111l1I1l1lIII.stream().map(ClickAction.II1Il11l111II11IIl::lIIl1Il11111lIlI1I1lll1l11ll1).toList());
         return var1;
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onKey(KeyEvent var1) {
      if (__avt == 23070) {
         if (var1.l1IIIIl1lII1IlIIIll1(this.friendBind.getKeyCode()) && GC.player != null && GC.world != null) {
            EntityHitResult var2 = lIIII11lIIl1.II1Il11l111II11IIl(
               new Rotation(GC.player.getYaw(), GC.player.getPitch()), var0 -> var0 instanceof PlayerEntity && var0 != GC.player
            );
            if (var2 != null && var2.getEntity() instanceof PlayerEntity var3) {
               String var6 = var3.getGameProfile().name();
               if (org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().getItems().contains(var6)) {
                  org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().llI11Il1II1ll1I1IIIII11(var6);
               } else {
                  org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().add(var6);
               }

               org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().save();
            }
         }

         this.lllII1ll111l1I1l1lIII
            .stream()
            .filter(
               var1x -> var1.l1IIIIl1lII1IlIIIll1(var1x.I1IIllIIIIlIIIllII1Illlll1.getKeyCode())
                  && l1lII1IllIII.l11IllI1I11(var1x.I1IlIlIl1lIIl11lIIIIll111Il1l) != null
            )
            .forEach(var0 -> var0.Il1lIlIll1IllIIII1lIll.I1IIIlll11l1llIl1ll(true));
         this.lllII1ll111l1I1l1lIII.stream().filter(var1x -> var1.l11IllI1I11(var1x.I1IIllIIIIlIIIllII1Illlll1.getKeyCode())).forEach(var0 -> {
            l1lII1IllIII.ItemFilter(var0.I1IlIlIl1lIIl11lIIIIll111Il1l);
            var0.Il1lIlIll1IllIIII1lIll.I1IIIlll11l1llIl1ll(false);
         });
         if (var1.l1IIIIl1lII1IlIIIll1(this.expBind.getKeyCode())) {
            Slot var5 = l1lII1IllIII.l11IllI1I11(Items.EXPERIENCE_BOTTLE);
            if (var5 == null) {
               org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
                  .CaptchaLogger()
                  .II1Il11l111II11IIl(
                     "M",
                     Text.of(
                        Items.EXPERIENCE_BOTTLE
                           .getName()
                           .copy()
                           .setStyle(
                              Style.EMPTY
                                 .withColor(Gy.MojangApi().getCurrentStyle().getPrimaryColor().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI())
                           )
                           .append(
                              Text.of("не найден")
                                 .copy()
                                 .setStyle(
                                    Style.EMPTY
                                       .withColor(Gy.MojangApi().getCurrentStyle().getTextEnable().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI())
                                 )
                           )
                     )
                  );
               return;
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private ClickAction() {
      this.lllII1ll111l1I1l1lIII
         .add(
            new ClickAction.II1Il11l111II11IIl(
               Items.ENDER_PEARL, new KeybindSetting("module.clickAction.enderPearl", "module.clickAction.enderPearl.desc"), new l11I1lIll1III()
            )
         );
      this.lllII1ll111l1I1l1lIII
         .add(
            new ClickAction.II1Il11l111II11IIl(
               Items.WIND_CHARGE, new KeybindSetting("module.clickAction.windCharge", "module.clickAction.windCharge.desc"), new l11I1lIll1III()
            )
         );
   }

   public KeybindSetting l1IllIIl1IlI11Il1lI() {
      return this.expBind;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      Predictions.rL
         .II1Il11l111II11IIl(
            var1.IIlIIl1I111lIl11l(),
            this.lllII1ll111l1I1l1lIII
               .stream()
               .filter(var0 -> var0.Il1lIlIll1IllIIII1lIll.isValue())
               .map(var0 -> var0.I1IlIlIl1lIIl11lIIIIll111Il1l.getDefaultStack())
               .toList()
         );
   }

   @EventTarget(4)
   public void IllI1l1l1(Il1II11111lIl1l1lllllllI11I var1) {
      if (!var1.isCancelled() && GC.player != null) {
         if (this.l1111IIIlIIlI111IIIll11IIIl) {
            this.l1111IIIlIIlI111IIIll11IIIl = false;
         } else {
            boolean var2 = GC.player.getMainHandStack().getItem().equals(Items.EXPERIENCE_BOTTLE);
            Slot var3 = l1lII1IllIII.l11IllI1I11(Items.EXPERIENCE_BOTTLE);
            if (IllIlII1l1IIII11lllll1III1.IllI1l1l1(this.expBind) && var3 != null) {
               SimulatedPlayerInput var4 = SimulatedPlayerInput.HandRotationConfig(3);
               Rotation var5 = new Rotation(GC.player.getYaw(), I1I111ll.lI1lIIlIIll1(var4.zv.getCenter()).lIl11l1I1lllI1I1l());
               GA.II1Il11l111II11IIl(
                  new lllllIIII1l1111IllI(var5, () -> GB.II1Il11l111II11IIl(GB.IIIl11IIII11llIIl111l(), var5), GB.IIIl11IIII11llIIl111l()), 5, this
               );
               if (!var2) {
                  if (I111Ill1lIllIIIl.IllI1l1l1(ClickAction.class)) {
                     I111Ill1lIllIIIl.II1Il11l111II11IIl(ClickAction.class, () -> {
                        if (this.llI1IlIll1 == null) {
                           this.llI1IlIll1 = var3;
                        }

                        l1lII1IllIII.II1Il11l111II11IIl(var3, Hand.MAIN_HAND, true);
                        this.l1111IIIlIIlI111IIIll11IIIl = true;
                     });
                  }
               } else if (this.I1I1l1Il11IlllII1lIl1IllI.IIIIlIllI1111I1lIl(70L)
                  && GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().CosmeticsConfig(var5).IIIl1lIl1I1111llIlI1IIlIlI(180.0F, 10.0F)) {
                  IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
                  var1.cancel();
                  this.I1I1l1Il11IlllII1lIl1IllI.reset();
               }
            } else if (this.llI1IlIll1 != null) {
               I111Ill1lIllIIIl.II1Il11l111II11IIl(ClickAction.class, () -> {
                  if (!IllIlII1l1IIII11lllll1III1.IllI1l1l1(this.expBind)) {
                     l1lII1IllIII.II1Il11l111II11IIl(this.llI1IlIll1, Hand.MAIN_HAND, true);
                     this.llI1IlIll1 = null;
                  }
               });
            }
         }
      }
   }

   public List<ClickAction.II1Il11l111II11IIl> l11l11Ill1l11Il() {
      return Collections.unmodifiableList(this.lllII1ll111l1I1l1lIII);
   }

   public static final class II1Il11l111II11IIl {
      private final Item I1IlIlIl1lIIl11lIIIIll111Il1l;
      private final KeybindSetting I1IIllIIIIlIIIllII1Illlll1;
      private final l11I1lIll1III Il1lIlIll1IllIIII1lIll;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "item=" + this.I1IlIlIl1lIIl11lIIIIll111Il1l + ", " + "setting=" + this.I1IIllIIIIlIIIllII1Illlll1 + ", " + "draw=" + this.Il1lIlIll1IllIIII1lIll + "]";
      }

      public Item l1llIlII1llI1l1llllll1llII1l1() {
         return this.I1IlIlIl1lIIl11lIIIIll111Il1l;
      }

      public KeybindSetting lIIl1Il11111lIlI1I1lll1l11ll1() {
         return this.I1IIllIIIIlIIIllII1Illlll1;
      }

      public II1Il11l111II11IIl(Item var1, KeybindSetting var2, l11I1lIll1III var3) {
         this.I1IlIlIl1lIIl11lIIIIll111Il1l = var1;
         this.I1IIllIIIIlIIIllII1Illlll1 = var2;
         this.Il1lIlIll1IllIIII1lIll = var3;
      }

      public l11I1lIll1III II11Illll11l1lIIlIIl1II1l11() {
         return this.Il1lIlIll1IllIIII1lIll;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I1IlIlIl1lIIl11lIIIIll111Il1l, this.I1IIllIIIIlIIIllII1Illlll1, this.Il1lIlIll1IllIIII1lIll);
      }
   }
}
