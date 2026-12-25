package org.zenith.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.item.Items;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.zenith.Color;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.Render2DEvent;
import org.zenith.ll1I1II1Il;
import org.zenith.ll1IIIII1I11l11;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.esp.ModulePreviewStage;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;

@ModuleInfo(name = "FireWorkESP", category = ModuleCategory.RENDER, llIIl1lllllII = true, description = "module.fireworkesp.description")
public final class FireWorkESP extends Module {
   public static final FireWorkESP fH = new FireWorkESP();
   private final Map<Vec3d, FireWorkESP.l1I1IlllIlI> fI = new ConcurrentHashMap<>();
   private ClientWorld fJ;
   private final NumberSetting scale2 = new NumberSetting(
      "module.fireworkESP.scale", 0.7F, 0.4F, 1.6F, 0.1F, "module.fireworkESP.scale.desc", "x"
   );
   private final NumberSetting lifetime = new NumberSetting(
      "module.fireworkESP.lifetime", 10.0F, 1.0F, 30.0F, 1.0F, "module.fireworkESP.lifetime.desc", "s"
   );
   private final BooleanSetting throughWalls = new BooleanSetting("module.fireworkESP.throughWalls", "module.fireworkESP.throughWalls.desc", false);
   private final List<FireWorkESP.II1Il11l111II11IIl> fN = new ArrayList<>();
   private long fO;
   private final Random fP = new Random();
   private static final int __avt = __aetherealVaultGate();

   private long IlI1ll1I111I1Ill1lIl11l1() {
      if (__avt == 23070) {
         return (long)(this.lifetime.IlIIl1IIl1IlI1IIl1Il1() * 1000.0F);
      } else {
         throw new IllegalStateException();
      }
   }

   public void IllI1l1l1(CustomDrawContext var1, float var2, float var3, float var4, float var5) {
      if (var1 != null) {
         long var6 = System.currentTimeMillis();
         long var8 = this.IlI1ll1I111I1Ill1lIl11l1();
         this.fN.removeIf(var4x -> var6 - var4x.lI11l1I11IIlIII111() > var8);
         long var10 = Math.max(300L, var8 / 5L);
         if (var6 - this.fO >= var10) {
            this.fO = var6;
            this.fN.add(new FireWorkESP.II1Il11l111II11IIl(0.18F + this.fP.nextFloat() * 0.64F, 0.12F + this.fP.nextFloat() * 0.76F, var6));
         }

         for (FireWorkESP.II1Il11l111II11IIl var13 : this.fN) {
            this.II1Il11l111II11IIl(
               var1, var2 + var4 * var13.I11IIIlI11IIIll1Illlll1(), var3 + var5 * var13.llll1II111l11llI1I1IIl(), var6 - var13.lI11l1I11IIlIII111()
            );
         }
      }
   }

   public void I1IlllI1I1IIIIII111IIl11I1IIIl() {
      this.fN.clear();
      this.fO = 0L;
   }

   private FireWorkESP() {
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.fI.clear();
      this.fJ = GC.world;
   }

   @EventTarget
   public void onRender2D(Render2DEvent var1) {
      if (GC.player != null && GC.world != null) {
         this.lI1l1I1lII1IIlIII1IlllIll1();
         long var2 = System.currentTimeMillis();
         long var4 = this.IlI1ll1I111I1Ill1lIl11l1();
         Iterator var6 = this.fI.entrySet().iterator();

         while (var6.hasNext()) {
            Entry var7 = (Entry)var6.next();
            long var8 = var2 - ((FireWorkESP.l1I1IlllIlI)var7.getValue()).fT;
            if (var8 > var4) {
               var6.remove();
            } else {
               this.II1Il11l111II11IIl(var1.l1llII1IIlIlIIlI1(), (Vec3d)var7.getKey(), (FireWorkESP.l1I1IlllIlI)var7.getValue(), var8);
            }
         }
      }
   }

   static void IIld1o(CustomDrawContext var0, Vec3d var1, FireWorkESP.l1I1IlllIlI var2, long var3) {
   }

   @Override
   public ModulePreviewStage.Kind previewKind_R1() {
      if (__avt == 23070) {
         return ModulePreviewStage.Kind.FIREWORK;
      } else {
         throw new IllegalStateException();
      }
   }

   private void lI1l1I1lII1IIlIII1IlllIll1() {
      if (GC.world != this.fJ) {
         this.fI.clear();
         this.fJ = GC.world;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void lIIl11l111lIIl1ll(ll1I1II1Il var1) {
      if (GC.player != null && GC.world != null) {
         if (var1.lII111IlIl1l1l() instanceof FireworkRocketEntity var2) {
            this.lI1l1I1lII1IIlIII1IlllIll1();
            this.fI.put(var2.getEntityPos(), new FireWorkESP.l1I1IlllIlI(System.currentTimeMillis()));
         }
      }
   }

   private boolean II1Il11l111II11IIl(Vec3d var1, FireWorkESP.l1I1IlllIlI var2) {
      if (GC.world != null && GC.gameRenderer != null && GC.gameRenderer.getCamera() != null) {
         long var3 = GC.world.getTime();
         if (var2.fU != var3) {
            var2.fU = var3;
            Vec3d var5 = GC.gameRenderer.getCamera().getCameraPos();
            BlockHitResult var6 = GC.world.raycast(new RaycastContext(var5, var1, ShapeType.COLLIDER, FluidHandling.NONE, GC.player));
            var2.visible = var6.getType() == Type.MISS || var6.getPos().squaredDistanceTo(var5) + 1.0E-4 >= var1.squaredDistanceTo(var5);
         }

         return var2.visible;
      } else {
         return true;
      }
   }

   private void pop(CustomDrawContext var1) {
      var1.popMatrix();
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.fI.clear();
      this.fJ = null;
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, Vec3d var2, FireWorkESP.l1I1IlllIlI var3, long var4) {
      if (var1 != null) {
         Vec3d var6 = ll1IIIII1I11l11.lllI1l1lllIl1l1(var2);
         if (var6 != null && !(var6.z <= 0.0) && !(var6.z >= 1.0)) {
            if (this.throughWalls.isEnabled() || this.II1Il11l111II11IIl(var2, var3)) {
               this.II1Il11l111II11IIl(var1, (float)var6.x, (float)var6.y, var4);
            }
         }
      }
   }

   private void pushCenteredScale(CustomDrawContext var1, float var2, float var3, float var4, float var5) {
      var1.pushMatrix();
      var1.getMatrices().translate(var2, var3);
      var1.getMatrices().scale(var4, var5);
      var1.getMatrices().translate(-var2, -var3);
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, float var2, float var3, long var4) {
      ZenithStyle var6 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      Font var7 = Fonts.NEW_MEDIUM.getFont(6.5F);
      String var8 = String.format("%.1fс", var4 / 1000.0);
      float var9 = GuiStyle.PADDING.intValue();
      float var10 = 10.4F;
      float var11 = var9 + var10 + var9 + var7.width(var8) + var9;
      float var12 = Math.max(var7.height(), var10) + GuiStyle.PADDING.intValue();
      float var13 = var2 - var11 / 2.0F;
      float var14 = var3 - var12 / 2.0F;
      float var15 = this.scale2.IlIIl1IIl1IlI1IIl1Il1();
      this.pushCenteredScale(var1, var2, var3, var15, var15);
      EntityESP var16 = EntityESP.dm;
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var17 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
         Interface.IlIll1l111II1I() / 2.0F
      );
      var1.drawBlurHudBooleanCheck(
         var13,
         var14,
         var11,
         var12,
         22.0F,
         var17,
         Color.Sa,
         var16.I11ll1IllI11Il1().isEnabled() && var16.I11ll1IllI11Il1().isVisible(),
         var16.lllIl1IIlI1I1lII().isEnabled() && var16.lllIl1IIlI1I1lII().isVisible()
      );
      var1.drawRoundedRect(var13, var14, var11, var12, var17, var6.getHudBackground().lI11lIl11Il11111llll());
      var1.drawText(var7, var8, var13 + var9 + var10 + var9, var14 + (var12 - var7.height()) / 2.0F, var6.getTextEnable().lI11lIl11Il11111llll());
      var1.pushMatrix();
      var1.getMatrices().translate(var13 + var9, var14 + (var12 - var10) / 2.0F);
      var1.getMatrices().scale(0.65F, 0.65F);
      var1.drawItem(Items.FIREWORK_ROCKET.getDefaultStack(), 0, 0);
      var1.popMatrix();
      this.pop(var1);
   }

   public static final class II1Il11l111II11IIl {
      private final float fQ;
      private final float fR;
      private final long fS;
      private static final int __avt = 23070;

      public float llll1II111l11llI1I1IIl() {
         return this.fR;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.fQ, this.fR, this.fS);
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "normX=" + this.fQ + ", " + "normY=" + this.fR + ", " + "spawnedAt=" + this.fS + "]";
      }

      public float I11IIIlI11IIIll1Illlll1() {
         return this.fQ;
      }

      private II1Il11l111II11IIl(float var1, float var2, long var3) {
         this.fQ = var1;
         this.fR = var2;
         this.fS = var3;
      }

      public long lI11l1I11IIlIII111() {
         return this.fS;
      }
   }

   public static final class l1I1IlllIlI {
      private final long fT;
      private long fU = Long.MIN_VALUE;
      private boolean visible;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      private l1I1IlllIlI(long var1) {
         this.fT = var1;
      }
   }
}
