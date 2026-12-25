package org.zenith;

import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;
import org.zenith.base.font.MsdfRenderer;

public class ll1Ill11IIlIIl1Il111I1II {
   public static final float VH = 0.0F;
   public static final float VI = 1.0F;
   public static final float VJ = 2.0F;
   public static final float VL = 3.0F;
   public static final float VM = 7.0F;
   private BufferBuilder builder;
   private boolean lIllIlIIlIlIl1I;
   private static final int __avt = 23070;

   private void II1Il11l111II11IIl(
      Matrix4f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7,
      float var8,
      float var9
   ) {
      II1Il11l111II11IIl(this.builder, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public void II1Il11l111II11IIl(
      Matrix4f var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, Color var9
   ) {
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var10 = new org.zenith.utility.render.display.base.II1Il11l111II11IIl(var7, 0.0F, 0.0F, var8);
      II1Il11l111II11IIl(this.builder, var1, var2, var3, var4, var5, var10, var9, var6, 7.0F);
   }

   private static void II1Il11l111II11IIl(
      BufferBuilder var0,
      Matrix4f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      int var6,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var7,
      float var8,
      float var9
   ) {
      var0.vertex(var1, var2, var3, 0.0F).color(var6).texture(var4, var5);
      long var10 = var0.beginElement(Il111IllIIlIIIIIlIIl1Il.VN);
      MemoryUtil.memPutFloat(var10, var7.I1I1IIIlllI());
      MemoryUtil.memPutFloat(var10 + 4L, var7.llll1III1IIl());
      MemoryUtil.memPutFloat(var10 + 8L, var7.l11lII1I1II11I1111lIllII1IIIl());
      MemoryUtil.memPutFloat(var10 + 12L, var7.IIl11l1lll());
      long var12 = var0.beginElement(Il111IllIIlIIIIIlIIl1Il.VO);
      MemoryUtil.memPutFloat(var12, var8);
      MemoryUtil.memPutFloat(var12 + 4L, var9);
   }

   public static void II1Il11l111II11IIl(
      BufferBuilder var0,
      Matrix4f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7,
      float var8,
      float var9
   ) {
      int var10 = var7.II11IllIIll1Ill1llIIlllIlI();
      float var11 = var2 + var4;
      float var12 = var3 + var5;
      II1Il11l111II11IIl(var0, var1, var2, var3, var4, var5, var10, var6, var8, var9);
      II1Il11l111II11IIl(var0, var1, var2, var12, var4, var5, var10, var6, var8, var9);
      II1Il11l111II11IIl(var0, var1, var11, var12, var4, var5, var10, var6, var8, var9);
      II1Il11l111II11IIl(var0, var1, var11, var3, var4, var5, var10, var6, var8, var9);
   }

   public void begin() {
      if (__avt == 23070) {
         MsdfRenderer.flushBatch();
         if (!this.lIllIlIIlIlIl1I) {
            I1Ill1ll1IIlIIIllIIlI var1 = IlI111l1l1IlllIIl111I1Il1IIl.VZ;
            var1.IIIIIlIl111I1lIl();
            var1.lI11llll1I11II1("Smoothness").l1I1IlllIlI(0.8F, 1.0F);
            RenderState.lllllll1ll11I();
            RenderState.Il1IIlI1II1lIl11();
            this.builder = Tessellator.getInstance().begin(DrawMode.QUADS, Il111IllIIlIIIIIlIIl1Il.VP);
            this.lIllIlIIlIlIl1I = true;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public void II1Il11l111II11IIl(
      Matrix4f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var7,
      Color var8,
      float var9
   ) {
      this.II1Il11l111II11IIl(var1, var2, var3, var4, var5, var7, var8, var6, 3.0F + var9);
   }

   public void II1Il11l111II11IIl(
      Matrix4f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var7,
      Color var8
   ) {
      this.II1Il11l111II11IIl(var1, var2, var3, var4, var5, var7, var8, var6, 2.0F);
   }

   public boolean IlI1Illll1l11llI11Il11lIl() {
      if (__avt == 23070) {
         return this.lIllIlIIlIlIl1I;
      } else {
         throw new IllegalStateException();
      }
   }

   public void l1IIl11lI(
      Matrix4f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7
   ) {
      this.II1Il11l111II11IIl(var1, var2, var3, var4, var5, var6, var7, 0.0F, 0.0F);
   }

   public void flush() {
      if (this.lIllIlIIlIlIl1I) {
         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(this.builder.end());
         RenderState.III11lIlI();
         this.builder = null;
         this.lIllIlIIlIlIl1I = false;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void l1lll11l1l(Matrix4f var1, float var2, float var3, float var4, float var5, Color var6) {
      this.II1Il11l111II11IIl(var1, var2, var3, var4, var5, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RO, var6, 0.0F, 1.0F);
   }
}
