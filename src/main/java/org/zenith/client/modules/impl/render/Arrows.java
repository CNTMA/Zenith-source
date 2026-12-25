package org.zenith.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.RenderState;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.NumberSetting;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.l1I1IlIlI11III1l111IllI11llIll;
import org.zenith.BooleanSetting;
import org.zenith.Render2DEvent;
import org.zenith.PlayerTickEvent;
import org.zenith.lIl1lIll1IllIllllIl;
import org.zenith.lIlIIlI1IlllI11;
import org.zenith.utility.render.display.base.lIIl11l111lIIl1ll;

@ModuleInfo(name = "Arrows", description = "module.arrows.description", category = ModuleCategory.RENDER)
public final class Arrows extends Module {
   private final Identifier l1llI1lIll1llI11l111II11l = II1Il11l111II11IIl.II1Il11l111II11IIl("textures/arrows.png");
   private final Animation III1IlIll11llllIIIIl = new Animation(150L, 12.0F, Ill111IlI11l.ClientTickEvent);
   private final NumberSetting radiusSetting = new NumberSetting(
      "module.arrows.radiusSetting", 50.0F, 30.0F, 100.0F, 10.0F, "module.arrows.radiusSetting.desc", "b"
   );
   private final NumberSetting sizeSetting = new NumberSetting(
      "module.arrows.sizeSetting", 16.0F, 8.0F, 20.0F, 1.0F, "module.arrows.sizeSetting.desc", "px"
   );
   public static final Arrows l1lIl11lIl11llII1lIllII1 = new Arrows();
   private final BooleanSetting ignoreGol = new BooleanSetting("module.arrows.ignoreGol", "module.arrows.ignoreGol.desc", true);
   private static final int __avt = __aetherealVaultGate();

   public static float ItemFilter(Entity var0) {
      double var1 = lIlIIlI1IlllI11.IlllIlllllllIIlI1lI11I11lIll(var0.lastX, var0.getX())
         - lIlIIlI1IlllI11.IlllIlllllllIIlI1lI11I11lIll(GC.player.lastX, GC.player.getX());
      double var3 = lIlIIlI1IlllI11.IlllIlllllllIIlI1lI11I11lIll(var0.lastZ, var0.getZ())
         - lIlIIlI1IlllI11.IlllIlllllllIIlI1lI11I11lIll(GC.player.lastZ, GC.player.getZ());
      return (float)(-(Math.atan2(var1, var3) * (180.0 / Math.PI)));
   }

   private Arrows() {
   }

   @EventTarget
   public void onRender2D(Render2DEvent var1) {
      if (__avt == 23070) {
         MatrixStack var2 = l11llIIll11l11I1IIllIll1.l1I1IlllIlI(var1.l1llII1IIlIlIIlI1().getMatrices());
         List var3 = Objects.requireNonNull(GC.world)
            .getPlayers()
            .stream()
            .filter(
               var1x -> var1x != GC.player
                  && !lIl1lIll1IllIllllIl.CloudAvatarApi(var1x.getId())
                  && (!this.ignoreGol.isEnabled() || IllIlII1l1IIII11lllll1III1.JsonFileUtils(var1x) != 0.0F)
            )
            .toList();
         float var4 = GC.getWindow().getScaledWidth() / 2.0F;
         float var5 = GC.getWindow().getScaledHeight() / 2.0F;
         float var6 = var5
            - this.radiusSetting.IlIIl1IIl1IlI1IIl1Il1()
            - this.III1IlIll11llllIIIIl
               .II1Il11l111II11IIl(
                  GC.currentScreen instanceof InventoryScreen
                     ? 80.0F
                     : (GC.currentScreen instanceof GenericContainerScreen ? 100.0F : (Objects.requireNonNull(GC.player).isSprinting() ? 12.0F : 0.0F))
               );
         float var7 = this.sizeSetting.IlIIl1IIl1IlI1IIl1Il1();
         if (!GC.options.hudHidden && GC.options.getPerspective().equals(Perspective.FIRST_PERSON) && !var3.isEmpty()) {
            RenderState.lllllll1ll11I();
            RenderState.IlI1I1llIIlI();
            RenderState.I11lI1lII1ll1IIlIIllI11l1l111();
            RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_CONSTANT_ALPHA);
            RenderState.II1Il11l111II11IIl(0, this.l1llI1lIll1llI11l111II11l);
            RenderState.Il11l1Il11("core/position_tex_color");
            BufferBuilder var8 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            var3.forEach(
               var6x -> {
                  int var7x = Gy.l1IIIIl1lII1IlIIIll1().l1I1IlllIlI(var6x)
                     ? Gy.MojangApi().getCurrentStyle().getFriendColor().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI()
                     : II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI();
                  float var8x = ItemFilter(var6x) - Objects.requireNonNull(GC.player).getYaw();
                  var2.push();
                  var2.translate(var4, var5, 0.0F);
                  var2.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var8x));
                  var2.translate(-var4, -var5, 0.0F);
                  Matrix4f var9 = var2.peek().getPositionMatrix();
                  if (Gy.l1IIIIl1lII1IlIIIll1().l1I1IlllIlI(var6x)) {
                     var8.vertex(var9, var4 - var7 / 2.0F, var6 + var7, 0.0F).texture(0.0F, 1.0F).color(var7x);
                     var8.vertex(var9, var4 + var7 / 2.0F, var6 + var7, 0.0F).texture(1.0F, 1.0F).color(var7x);
                     var8.vertex(var9, var4 + var7 / 2.0F, var6, 0.0F).texture(1.0F, 0.0F).color(var7x);
                     var8.vertex(var9, var4 - var7 / 2.0F, var6, 0.0F).texture(0.0F, 0.0F).color(var7x);
                  } else {
                     lIIl11l111lIIl1ll var10 = Gy.MojangApi().getClientColor();
                     var8.vertex(var9, var4 - var7 / 2.0F, var6 + var7, 0.0F)
                        .texture(0.0F, 1.0F)
                        .color(var10.lllIIlIIll1Il1II1l111().II11IllIIll1Ill1llIIlllIlI());
                     var8.vertex(var9, var4 + var7 / 2.0F, var6 + var7, 0.0F)
                        .texture(1.0F, 1.0F)
                        .color(var10.IIlIIl11I111IIl111l111IIl1I().II11IllIIll1Ill1llIIlllIlI());
                     var8.vertex(var9, var4 + var7 / 2.0F, var6, 0.0F).texture(1.0F, 0.0F).color(var10.l1l1IlI1I11I1ll().II11IllIIll1Ill1llIIlllIlI());
                     var8.vertex(var9, var4 - var7 / 2.0F, var6, 0.0F).texture(0.0F, 0.0F).color(var10.I1IIlIIIIIIll11llI1().II11IllIIll1Ill1llIIlllIlI());
                  }

                  var2.translate(var4, var5, 0.0F);
                  var2.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-var8x));
                  var2.translate(-var4, -var5, 0.0F);
                  var2.pop();
               }
            );
            l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var8.end());
            RenderState.II1Il1ll1I1I11I1IIl1I();
            RenderState.lIllllll1I11IIIlllI11Il11l1();
            RenderState.Il1IIlI1II1lIl11();
            RenderState.III11lIlI();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }
   }
}
