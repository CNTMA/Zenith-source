package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.lang.runtime.ObjectMethods;
import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipData;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector4d;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.NumberSetting;
import org.zenith.KeybindSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.Render2DEvent;
import org.zenith.lIlIIlI1IlllI11;
import org.zenith.ll1IIIII1I11l11;
import org.zenith.client.screens.shulker.ShulkerTooltipComponent;
import org.zenith.utility.render.display.base.CustomDrawContext;

@ModuleInfo(name = "ShulkerPreview", category = ModuleCategory.MISC, description = "module.shulkerpreview.description")
public class ShulkerPreview extends Module {
   public static final ShulkerPreview l1lll11lI1I11l1l1IIl1IllIl1l1l = new ShulkerPreview();
   private final BooleanSetting alwaysShow = new BooleanSetting("module.shulkerPreview.alwaysShow", "module.shulkerPreview.alwaysShow.desc", false);
   private final KeybindSetting previewKey = new KeybindSetting(
      "module.shulkerPreview.previewKey", "module.shulkerPreview.previewKey.desc", -1, () -> !this.alwaysShow.isEnabled()
   );
   private final BooleanSetting worldDisplay = new BooleanSetting("module.shulkerPreview.worldDisplay", "module.shulkerPreview.worldDisplay.desc", true);
   private final NumberSetting worldScale = new NumberSetting(
      "module.shulkerPreview.worldScale", 0.7F, 0.3F, 1.5F, 0.05F, "module.shulkerPreview.worldScale.desc", "x", this.worldDisplay::isEnabled, null
   );
   private final Map<ItemEntity, ShulkerPreview.II1Il11l111II11IIl> l1I11l1lI1Il11l1I11I1 = new WeakHashMap<>();
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void onRender2D(Render2DEvent var1) {
      if (this.worldDisplay.isEnabled()
         && this.l1IllIllIIIll()
         && GC.player != null
         && GC.world != null
         && GC.getEntityRenderDispatcher().camera != null) {
         CustomDrawContext var2 = var1.l1llII1IIlIlIIlI1();
         if (var2 != null) {
            for (Entity var4 : GC.world.getEntities()) {
               if (var4 instanceof ItemEntity var5) {
                  ItemStack var6 = var5.getStack();
                  if (!var6.isEmpty() && lI1II1ll1IIlI1l1lIl1(var6)) {
                     this.II1Il11l111II11IIl(var2, var5, var6);
                  }
               }
            }
         }
      }
   }

   public Vector4d l11II1IIl1IIlIll1IIl(Box var1) {
      return null;
   }

   private boolean l1IllIllIIIll() {
      if (this.alwaysShow.isEnabled()) {
         return true;
      }

      int var1 = this.previewKey.getKeyCode();
      return var1 == -1
         ? false
         : this.previewKey.isVisible() && IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(IllIlII1l1IIII11lllll1III1.BcCameraRotationConfig(var1), var1);
   }

   private static DefaultedList<ItemStack> I1IlII1l1l1lll(ItemStack var0) {
      DefaultedList var1 = DefaultedList.ofSize(27, ItemStack.EMPTY);
      ContainerComponent var2 = (ContainerComponent)var0.get(DataComponentTypes.CONTAINER);
      if (var2 != null) {
         var2.copyTo(var1);
      }

      return var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private ShulkerTooltipComponent II1Il11l111II11IIl(ItemEntity var1, ItemStack var2) {
      ContainerComponent var3 = (ContainerComponent)var2.get(DataComponentTypes.CONTAINER);
      ShulkerPreview.II1Il11l111II11IIl var4 = this.l1I11l1lI1Il11l1I11I1.get(var1);
      if (var4 == null || var4.II1llI1IIlIIllIIll() != var3) {
         var4 = new ShulkerPreview.II1Il11l111II11IIl(var3, new ShulkerTooltipComponent(I1IlII1l1l1lll(var2)));
         this.l1I11l1lI1Il11l1I11I1.put(var1, var4);
      }

      return var4.I111I1l1lIl1IIl11();
   }

   private ShulkerPreview() {
   }

   private Vector4d IIl1IlII1III1IIl1IIl(Box var1) {
      Vector4d var2 = null;

      for (Vec3d var6 : this.l11II1IIl1IIlIll1IIl_R1(var1)) {
         if (this.CaptchaLogger(var6)) {
            Vec3d var7 = ll1IIIII1I11l11.lllI1l1lllIl1l1(var6);
            if (var7 != null && !(var7.z <= 0.0)) {
               if (var2 == null) {
                  var2 = new Vector4d(var7.x, var7.y, var7.x, var7.y);
               } else {
                  var2.x = Math.min(var2.x, var7.x);
                  var2.y = Math.min(var2.y, var7.y);
                  var2.z = Math.max(var2.z, var7.x);
                  var2.w = Math.max(var2.w, var7.y);
               }
            }
         }
      }

      return var2;
   }

   public static Optional<TooltipData> l1Il1I1I1I1I1l1l1llI111I(ItemStack var0) {
      if (__avt == 23070) {
         if (l1lll11lI1I11l1l1IIl1IllIl1l1l.isEnabled() && l1lll11lI1I11l1l1IIl1IllIl1l1l.l1IllIllIIIll()) {
            if (var0.getItem() instanceof BlockItem var1 && var1.getBlock() instanceof ShulkerBoxBlock) {
               DefaultedList var4 = DefaultedList.ofSize(27, ItemStack.EMPTY);
               ContainerComponent var3 = (ContainerComponent)var0.get(DataComponentTypes.CONTAINER);
               if (var3 != null) {
                  var3.copyTo(var4);
               }

               return Optional.of(new ShulkerPreview.l1I1IlllIlI(var4));
            } else {
               return Optional.empty();
            }
         } else {
            return Optional.empty();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void pushCenteredScale(CustomDrawContext var1, float var2, float var3, float var4, float var5) {
      var1.pushMatrix();
      var1.getMatrices().translate(var2, var3);
      var1.getMatrices().scale(var4, var5);
      var1.getMatrices().translate(-var2, -var3);
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, ItemEntity var2, ItemStack var3) {
      Vec3d var4 = lIlIIlI1IlllI11.StoreManager(var2);
      Box var5 = var2.getBoundingBox().offset(var4.subtract(var2.getEntityPos()));
      Vector4d var6 = this.IIl1IlII1III1IIl1IIl(var5);
      if (var6 != null) {
         ShulkerTooltipComponent var7 = this.II1Il11l111II11IIl(var2, var3);
         float var8 = this.worldScale.IlIIl1IIl1IlI1IIl1Il1();
         float var9 = var7.getWidth(GC.textRenderer);
         float var10 = var7.getHeight(GC.textRenderer);
         float var11 = ((float)var6.x + (float)var6.z) / 2.0F;
         float var12 = (float)var6.y - 4.0F - var10 * var8 / 2.0F;
         float var13 = var11 - var9 / 2.0F;
         float var14 = var12 - var10 / 2.0F;
         this.pushCenteredScale(var1, var11, var12, var8, var8);
         var7.drawItems(GC.textRenderer, Math.round(var13), Math.round(var14), var7.getWidth(GC.textRenderer), var7.getHeight(GC.textRenderer), var1);
         var1.popMatrix();
      }
   }

   private static boolean lI1II1ll1IIlI1l1lIl1(ItemStack var0) {
      return var0.getItem() instanceof BlockItem var1 && var1.getBlock() instanceof ShulkerBoxBlock;
   }

   private Vec3d[] l11II1IIl1IIlIll1IIl_R1(Box var1) {
      return new Vec3d[]{
         new Vec3d(var1.minX, var1.minY, var1.minZ),
         new Vec3d(var1.minX, var1.maxY, var1.minZ),
         new Vec3d(var1.maxX, var1.minY, var1.minZ),
         new Vec3d(var1.maxX, var1.maxY, var1.minZ),
         new Vec3d(var1.minX, var1.minY, var1.maxZ),
         new Vec3d(var1.minX, var1.maxY, var1.maxZ),
         new Vec3d(var1.maxX, var1.minY, var1.maxZ),
         new Vec3d(var1.maxX, var1.maxY, var1.maxZ)
      };
   }

   private boolean CaptchaLogger(Vec3d var1) {
      if (GC.gameRenderer != null && GC.gameRenderer.getCamera() != null) {
         Vec3d var2 = GC.gameRenderer.getCamera().getCameraPos();
         Vec3d var3 = var1.subtract(var2);
         float var4 = GC.gameRenderer.getCamera().getPitch();
         float var5 = GC.gameRenderer.getCamera().getYaw();
         double var6 = Math.toRadians(var4);
         double var8 = Math.toRadians(var5);
         Vec3d var10 = new Vec3d(-Math.sin(var8) * Math.cos(var6), -Math.sin(var6), Math.cos(var8) * Math.cos(var6));
         return var3.dotProduct(var10) > 0.0;
      } else {
         return false;
      }
   }

   public static TooltipComponent II1Il11l111II11IIl(TooltipData var0) {
      if (__avt == 23070) {
         return var0 instanceof ShulkerPreview.l1I1IlllIlI var1 ? new ShulkerTooltipComponent(var1.ll11III1llI()) : null;
      } else {
         throw new IllegalStateException();
      }
   }

   public static final class II1Il11l111II11IIl {
      private final ContainerComponent I1IIllI1IIll1lIl1;
      private final ShulkerTooltipComponent l1IIl1ll111I1;
      private static final int __avt = 23070;

      public ContainerComponent II1llI1IIlIIllIIll() {
         return this.I1IIllI1IIll1lIl1;
      }

      public ContainerComponent toString() {
         return null;
      }

      public final String toString_R1() {
         return "II1Il11l111II11IIl[" + "container=" + this.I1IIllI1IIll1lIl1 + ", " + "tooltip=" + this.l1IIl1ll111I1 + "]";
      }

      private II1Il11l111II11IIl(ContainerComponent var1, ShulkerTooltipComponent var2) {
         this.I1IIllI1IIll1lIl1 = var1;
         this.l1IIl1ll111I1 = var2;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I1IIllI1IIll1lIl1, this.l1IIl1ll111I1);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public ShulkerTooltipComponent I111I1l1lIl1IIl11() {
         return this.l1IIl1ll111I1;
      }
   }

   public static final class l1I1IlllIlI implements TooltipData {
      private final DefaultedList<ItemStack> llllIIlI11l = DefaultedList.ofSize(27, ItemStack.EMPTY);
      private static final int __avt = 23070;

      public l1I1IlllIlI(DefaultedList<ItemStack> var1) {
         for (int var2 = 0; var2 < 27 && var2 < var1.size(); var2++) {
            ItemStack var3 = (ItemStack)var1.get(var2);
            this.llllIIlI11l.set(var2, var3.isEmpty() ? ItemStack.EMPTY : var3.copy());
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public DefaultedList<ItemStack> ll11III1llI() {
         if (__avt == 23070) {
            return this.llllIIlI11l;
         } else {
            throw new IllegalStateException();
         }
      }

      public void IIty1i(DefaultedList var1) {
      }
   }
}
