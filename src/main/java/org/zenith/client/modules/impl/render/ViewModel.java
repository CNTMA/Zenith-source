package org.zenith.client.modules.impl.render;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.ButtonSetting;
import org.zenith.GroupSetting;
import org.zenith.NumberSetting;
import org.zenith.Module;

@ModuleInfo(name = "ViewModel", category = ModuleCategory.RENDER, llIIl1lllllII = true, description = "module.viewmodel.description")
public final class ViewModel extends Module {
   public static final ViewModel lZ = new ViewModel();
   public final GroupSetting rightArm = new GroupSetting(
      "module.viewModel.rightArm",
      "module.viewModel.rightArm.desc",
      () -> true,
      new NumberSetting("module.viewModel.rightArmX", 0.0F, -1.0F, 1.0F, 0.1F, "module.viewModel.rightArmX.desc", "b"),
      new NumberSetting("module.viewModel.rightArmY", 0.0F, -1.0F, 1.0F, 0.1F, "module.viewModel.rightArmY.desc", "b"),
      new NumberSetting("module.viewModel.rightArmZ", 0.0F, -1.0F, 1.0F, 0.1F, "module.viewModel.rightArmZ.desc", "b")
   );
   public final GroupSetting leftArm = new GroupSetting(
      "module.viewModel.leftArm",
      "module.viewModel.leftArm.desc",
      () -> true,
      new NumberSetting("module.viewModel.leftArmX", 0.0F, -1.0F, 1.0F, 0.1F, "module.viewModel.leftArmX.desc", "b"),
      new NumberSetting("module.viewModel.leftArmY", 0.0F, -1.0F, 1.0F, 0.1F, "module.viewModel.leftArmY.desc", "b"),
      new NumberSetting("module.viewModel.leftArmZ", 0.0F, -1.0F, 1.0F, 0.1F, "module.viewModel.leftArmZ.desc", "b")
   );
   public final GroupSetting sizeList = new GroupSetting(
      "module.viewModel.sizeList",
      "module.viewModel.sizeList.desc",
      () -> true,
      new NumberSetting("module.viewModel.rightArmSize", 1.0F, 0.5F, 1.5F, 0.05F, "module.viewModel.rightArmSize.desc", "x"),
      new NumberSetting("module.viewModel.leftArmSize", 1.0F, 0.5F, 1.5F, 0.05F, "module.viewModel.leftArmSize.desc", "x")
   );
   public final ButtonSetting reset = new ButtonSetting("module.viewModel.reset", "freeLookSetting", () -> {
      NumberSetting var1 = this.sizeList.CancellableEvent(0);
      NumberSetting var2 = this.sizeList.CancellableEvent(1);
      NumberSetting var3 = this.rightArm.CancellableEvent(0);
      NumberSetting var4 = this.rightArm.CancellableEvent(1);
      NumberSetting var5 = this.rightArm.CancellableEvent(2);
      NumberSetting var6 = this.leftArm.CancellableEvent(0);
      NumberSetting var7 = this.leftArm.CancellableEvent(1);
      NumberSetting var8 = this.leftArm.CancellableEvent(2);
      var1.IllIIlIlllIIIIl1lIIl(1.0F);
      var2.IllIIlIlllIIIIl1lIIl(1.0F);
      var3.IllIIlIlllIIIIl1lIIl(0.0F);
      var4.IllIIlIlllIIIIl1lIIl(0.0F);
      var5.IllIIlIlllIIIIl1lIIl(0.0F);
      var6.IllIIlIlllIIIIl1lIIl(0.0F);
      var7.IllIIlIlllIIIIl1lIIl(0.0F);
      var8.IllIIlIlllIIIIl1lIIl(0.0F);
   });
   private static final int __avt = __aetherealVaultGate();

   public void II1Il11l111II11IIl(MatrixStack var1, Arm var2) {
      if (__avt == 23070) {
         if (this.isEnabled()) {
            if (var2 == Arm.RIGHT) {
               NumberSetting var3 = this.sizeList.CancellableEvent(0);
               var1.scale(var3.IlIIl1IIl1IlI1IIl1Il1(), var3.IlIIl1IIl1IlI1IIl1Il1(), var3.IlIIl1IIl1IlI1IIl1Il1());
            } else {
               NumberSetting var4 = this.sizeList.CancellableEvent(1);
               var1.scale(var4.IlIIl1IIl1IlI1IIl1Il1(), var4.IlIIl1IIl1IlI1IIl1Il1(), var4.IlIIl1IIl1IlI1IIl1Il1());
            }
         } else {
            var1.scale(1.0F, 1.0F, 1.0F);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   static Boolean lambda$new$3() {
      return null;
   }

   public void l1I1IlllIlI(MatrixStack var1, Arm var2) {
      if (__avt == 23070) {
         if (this.isEnabled()) {
            if (var2 == Arm.RIGHT) {
               NumberSetting var3 = this.rightArm.CancellableEvent(0);
               NumberSetting var4 = this.rightArm.CancellableEvent(1);
               NumberSetting var5 = this.rightArm.CancellableEvent(2);
               var1.translate(var3.IlIIl1IIl1IlI1IIl1Il1(), var4.IlIIl1IIl1IlI1IIl1Il1(), var5.IlIIl1IIl1IlI1IIl1Il1());
            } else {
               NumberSetting var6 = this.leftArm.CancellableEvent(0);
               NumberSetting var7 = this.leftArm.CancellableEvent(1);
               NumberSetting var8 = this.leftArm.CancellableEvent(2);
               var1.translate(-var6.IlIIl1IIl1IlI1IIl1Il1(), var7.IlIIl1IIl1IlI1IIl1Il1(), var8.IlIIl1IIl1IlI1IIl1Il1());
            }
         } else {
            var1.translate(0.0F, 0.0F, 0.0F);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private ViewModel() {
   }
}
