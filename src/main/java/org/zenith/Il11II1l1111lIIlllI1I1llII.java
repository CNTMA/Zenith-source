package org.zenith;

import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import org.zenith.base.font.Font;
import org.zenith.base.font.MsdfFont;
import org.zenith.base.font.MsdfRenderer;

public final class Il11II1l1111lIIlllI1I1llII {
   public static boolean enabled = true;
   private static final Il11II1l1111lIIlllI1I1llII Sr = new Il11II1l1111lIIlllI1I1llII();
   private static Il11II1l1111lIIlllI1I1llII Ss;
   private static final Comparator<Il11II1l1111lIIlllI1I1llII.l1lll11l1l> St = Comparator.comparingInt(var0 -> var0.SW);
   private final List<Il11II1l1111lIIlllI1I1llII.l1I1IlllIlI> Su = new ArrayList<>(256);
   private final List<Il11II1l1111lIIlllI1I1llII.l1lll11l1l> Sv = new ArrayList<>(256);
   private final Il11II1l1111lIIlllI1I1llII.II1Il11l111II11IIl<Il11II1l1111lIIlllI1I1llII.l1I1IlllIlI> Sw = new Il11II1l1111lIIlllI1I1llII.II1Il11l111II11IIl<>(
      Il11II1l1111lIIlllI1I1llII.l1I1IlllIlI::new, Il11II1l1111lIIlllI1I1llII.l1I1IlllIlI::III11lI1ll1llII1II1
   );
   private final Il11II1l1111lIIlllI1I1llII.II1Il11l111II11IIl<Il11II1l1111lIIlllI1I1llII.l1lll11l1l> Sx = new Il11II1l1111lIIlllI1I1llII.II1Il11l111II11IIl<>(
      Il11II1l1111lIIlllI1I1llII.l1lll11l1l::new, Il11II1l1111lIIlllI1I1llII.l1lll11l1l::III11lI1ll1llII1II1
   );
   private final MatrixStack Sy = new MatrixStack();
   private boolean replaying;
   private static final int __avt = __aetherealVaultGate();

   private Il11II1l1111lIIlllI1I1llII() {
   }

   public static void II1Il11l111II11IIl(Font var0, String var1, Matrix4f var2, float var3, float var4, int var5) {
      if (var1 != null && !var1.isEmpty()) {
         Il11II1l1111lIIlllI1I1llII.l1lll11l1l var6 = II1Il11l111II11IIl(var0, var1, var2, var3, var4);
         var6.SV = Il11II1l1111lIIlllI1I1llII.lIIl11l111lIIl1ll.Tb;
         var6.lII1I1l1IlIIl1I = var5;
         Ss.Sv.add(var6);
      }
   }

   public static void IllI1l1l1(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var5,
      Color var6
   ) {
      Il11II1l1111lIIlllI1I1llII.l1I1IlllIlI var7 = Ss.Sw.l111l111l1lIl();
      var7.SD = Il11II1l1111lIIlllI1I1llII.IllI1l1l1.SP;
      var7.SC.set(var0);
      var7.x = var1;
      var7.y = var2;
      var7.width = var3;
      var7.height = var4;
      var7.SE = var5.I1I1IIIlllI();
      var7.SF = var5.llll1III1IIl();
      var7.SG = var5.l11lII1I1II11I1111lIllII1IIIl();
      var7.SH = var5.IIl11l1lll();
      var7.lII1I1l1IlIIl1I = var6.II11IllIIll1Ill1llIIlllIlI();
      Ss.Su.add(var7);
   }

   public static void IIll1lIl1lllI1IlllII1lI1l() {
      Il11II1l1111lIIlllI1I1llII var0 = Ss;
      if (var0 != null && !var0.replaying && (!var0.Su.isEmpty() || !var0.Sv.isEmpty())) {
         var0.l1llIll1I1I1IIlIII11lllI1();
      }
   }

   private BufferBuilder II1Il11l111II11IIl(Il11II1l1111lIIlllI1I1llII.l1I1IlllIlI var1) {
      I1Ill1ll1IIlIIIllIIlI var2 = IlI111l1l1IlllIIl111I1Il1IIl.VY;
      var2.IIIIIlIl111I1lIl();
      var2.lI11llll1I11II1("Radius").I111IIll11l(var1.SE, var1.SF, var1.SG, var1.SH);
      var2.lI11llll1I11II1("Smoothness").Illll1l1l1Il(0.8F);
      RenderState.lllllll1ll11I();
      RenderState.Il1IIlI1II1lIl11();
      return Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
   }

   private BufferBuilder llIl1l11lllIIlIll1l11IlIIIl() {
      RenderState.Il11l1Il11("core/position_color");
      RenderState.lllllll1ll11I();
      RenderState.Il1IIlI1II1lIl11();
      return Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
   }

   public static void llllIl111l11llllll1Il11II() {
      if (__avt == 23070) {
         Il11II1l1111lIIlllI1I1llII var0 = Ss;
         Ss = null;
         if (var0 != null) {
            try {
               var0.l1llIll1I1I1IIlIII11lllI1();
            } finally {
               var0.l1lIIIlIllII1Il1lIII1I1lI();
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static void Il1Ir1tI(BufferBuilder var0, Il11II1l1111lIIlllI1I1llII.l1I1IlllIlI var1) {
   }

   private void II1Il11l111II11IIl(BufferBuilder var1, Il11II1l1111lIIlllI1I1llII.l1I1IlllIlI var2) {
      int var3 = var2.SK.II11IllIIll1Ill1llIIlllIlI();
      float var4 = var2.x;
      float var5 = var2.y;
      float var6 = var2.width;
      float var7 = var2.height;
      var1.vertex(var2.SC, var4, var5 + var7, 0.0F).color(var3);
      var1.vertex(var2.SC, var4 + var6, var5 + var7, 0.0F).color(var3);
      var1.vertex(var2.SC, var4 + var6, var5, 0.0F).color(var3);
      var1.vertex(var2.SC, var4, var5, 0.0F).color(var3);
   }

   private void l1I1IlllIlI(Il11II1l1111lIIlllI1I1llII.l1I1IlllIlI var1) {
      this.Sy.peek().getPositionMatrix().set(var1.SC);
      switch (var1.SD) {
         case SO:
            IlI111l1l1IlllIIl111I1Il1IIl.lIIl11l111lIIl1ll(this.Sy.peek().getPositionMatrix(), var1.x, var1.y, var1.width, var1.height, var1.SK);
         case SP:
         default:
            break;
         case SQ:
            IlI111l1l1IlllIIl111I1Il1IIl.I1lIIII1III1lIlIl1l(this.Sy.peek().getPositionMatrix(), var1.x, var1.y, var1.width, var1.height, var1.SJ, var1.SK);
            break;
         case SR:
            IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(
               this.Sy.peek().getPositionMatrix(), var1.x, var1.y, var1.width, var1.height, var1.SJ, var1.SK, var1.SL, var1.SM, var1.SN
            );
            break;
         case SS:
            IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(
               this.Sy.peek().getPositionMatrix(), var1.x, var1.y, var1.width, var1.height, var1.SI, var1.SJ, var1.SK, var1.SL, var1.SM, var1.SN
            );
      }
   }

   private void l1I1IlllIlI(BufferBuilder var1, Il11II1l1111lIIlllI1I1llII.l1I1IlllIlI var2) {
      float var3 = var2.x;
      float var4 = var2.y;
      float var5 = var2.width;
      float var6 = var2.height;
      int var7 = var2.lII1I1l1IlIIl1I;
      var1.vertex(var2.SC, var3, var4, 0.0F).texture(var2.width, var2.height).color(var7);
      var1.vertex(var2.SC, var3, var4 + var6, 0.0F).texture(var2.width, var2.height).color(var7);
      var1.vertex(var2.SC, var3 + var5, var4 + var6, 0.0F).texture(var2.width, var2.height).color(var7);
      var1.vertex(var2.SC, var3 + var5, var4, 0.0F).texture(var2.width, var2.height).color(var7);
   }

   public static void II1Il11l111II11IIl(
      Font var0, String var1, Matrix4f var2, float var3, float var4, int var5, boolean var6, float var7, float var8, float var9
   ) {
      if (var1 != null && !var1.isEmpty()) {
         Il11II1l1111lIIlllI1I1llII.l1lll11l1l var10 = II1Il11l111II11IIl(var0, var1, var2, var3, var4);
         var10.SV = Il11II1l1111lIIlllI1I1llII.lIIl11l111lIIl1ll.Tc;
         var10.lII1I1l1IlIIl1I = var5;
         var10.SX = var6;
         var10.SY = var7;
         var10.SZ = var8;
         var10.maxWidth = var9;
         Ss.Sv.add(var10);
      }
   }

   private void l1llIll1I1I1IIlIII11lllI1() {
      if (!this.Su.isEmpty() || !this.Sv.isEmpty()) {
         this.replaying = true;

         try {
            this.I111Il11I1IlIIlIl();
            this.IlI1llll1lI1IlII111111I1IIlI1l();
         } finally {
            this.replaying = false;
            this.l1lIIIlIllII1Il1lIII1I1lI();
         }
      }
   }

   public static boolean IIllll1Il1l1l111ll() {
      Il11II1l1111lIIlllI1I1llII var0 = Ss;
      return var0 != null && !var0.replaying;
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var5,
      org.zenith.utility.render.display.base.lIIl11l111lIIl1ll var6
   ) {
      Il11II1l1111lIIlllI1I1llII.l1I1IlllIlI var7 = Ss.Sw.l111l111l1lIl();
      var7.SD = Il11II1l1111lIIlllI1I1llII.IllI1l1l1.SR;
      var7.SC.set(var0);
      var7.x = var1;
      var7.y = var2;
      var7.width = var3;
      var7.height = var4;
      var7.SJ = var5;
      var7.SK = var6.I1IIlIIIIIIll11llI1();
      var7.SL = var6.lllIIlIIll1Il1II1l111();
      var7.SM = var6.IIlIIl11I111IIl111l111IIl1I();
      var7.SN = var6.l1l1IlI1I11I1ll();
      Ss.Su.add(var7);
   }

   public static void begin() {
      if (__avt == 23070) {
         if (!enabled) {
            Ss = null;
         } else {
            Sr.l1lIIIlIllII1Il1lIII1I1lI();
            Sr.replaying = false;
            Ss = Sr;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static void II1Il11l111II11IIl(Matrix4f var0, float var1, float var2, float var3, float var4, Color var5) {
      Il11II1l1111lIIlllI1I1llII.l1I1IlllIlI var6 = Ss.Sw.l111l111l1lIl();
      var6.SD = Il11II1l1111lIIlllI1I1llII.IllI1l1l1.SO;
      var6.SC.set(var0);
      var6.x = var1;
      var6.y = var2;
      var6.width = var3;
      var6.height = var4;
      var6.SK = var5;
      Ss.Su.add(var6);
   }

   private void l1lIIIlIllII1Il1lIII1I1lI() {
      this.Su.clear();
      this.Sv.clear();
      this.Sw.reset();
      this.Sx.reset();
   }

   private static Il11II1l1111lIIlllI1I1llII.l1lll11l1l II1Il11l111II11IIl(Font var0, String var1, Matrix4f var2, float var3, float var4) {
      Il11II1l1111lIIlllI1I1llII.l1lll11l1l var5 = Ss.Sx.l111l111l1lIl();
      var5.font = var0.getFont();
      var5.size = var0.getSize();
      var5.text = var1;
      var5.SU.set(var2);
      var5.x = var3;
      var5.y = var4;
      var5.SW = var5.font.getTextureId();
      return var5;
   }

   private BufferBuilder IllI1l1l1(BufferBuilder var1) {
      if (var1 != null) {
         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var1.end());
         RenderState.III11lIlI();
      }

      return null;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void l1lll11l1l(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var5,
      Color var6
   ) {
      if (var5.I1I1IIIlllI() == var5.llll1III1IIl() && var5.I1I1IIIlllI() == var5.l11lII1I1II11I1111lIllII1IIIl() && var5.I1I1IIIlllI() == var5.IIl11l1lll()) {
         IllI1l1l1(var0, var1, var2, var3, var4, var5, var6);
      } else {
         Il11II1l1111lIIlllI1I1llII.l1I1IlllIlI var7 = Ss.Sw.l111l111l1lIl();
         var7.SD = Il11II1l1111lIIlllI1I1llII.IllI1l1l1.SQ;
         var7.SC.set(var0);
         var7.x = var1;
         var7.y = var2;
         var7.width = var3;
         var7.height = var4;
         var7.SJ = var5;
         var7.SK = var6;
         Ss.Su.add(var7);
      }
   }

   private BufferBuilder l1I1IlllIlI(BufferBuilder var1) {
      if (var1 != null) {
         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var1.end());
         RenderState.III11lIlI();
      }

      return null;
   }

   private void I111Il11I1IlIIlIl() {
      if (!this.Su.isEmpty()) {
         BufferBuilder var1 = null;
         BufferBuilder var2 = null;
         float var3 = 0.0F;
         float var4 = 0.0F;
         float var5 = 0.0F;
         float var6 = 0.0F;

         for (int var7 = 0; var7 < this.Su.size(); var7++) {
            Il11II1l1111lIIlllI1I1llII.l1I1IlllIlI var8 = this.Su.get(var7);
            if (var8.SD == Il11II1l1111lIIlllI1I1llII.IllI1l1l1.SO) {
               var1 = this.IllI1l1l1(var1);
               if (var2 == null) {
                  var2 = this.llIl1l11lllIIlIll1l11IlIIIl();
               }

               this.II1Il11l111II11IIl(var2, var8);
            } else {
               var2 = this.l1I1IlllIlI(var2);
               if (var8.SD == Il11II1l1111lIIlllI1I1llII.IllI1l1l1.SP) {
                  if (var1 == null || var8.SE != var3 || var8.SF != var4 || var8.SG != var5 || var8.SH != var6) {
                     var1 = this.IllI1l1l1(var1);
                     var1 = this.II1Il11l111II11IIl(var8);
                     var3 = var8.SE;
                     var4 = var8.SF;
                     var5 = var8.SG;
                     var6 = var8.SH;
                  }

                  this.l1I1IlllIlI(var1, var8);
               } else {
                  var1 = this.IllI1l1l1(var1);
                  this.l1I1IlllIlI(var8);
               }
            }
         }

         this.IllI1l1l1(var1);
         this.l1I1IlllIlI(var2);
      }
   }

   public static void II1Il11l111II11IIl(
      Matrix4f var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var6,
      Color var7,
      Color var8,
      Color var9,
      Color var10
   ) {
      Il11II1l1111lIIlllI1I1llII.l1I1IlllIlI var11 = Ss.Sw.l111l111l1lIl();
      var11.SD = Il11II1l1111lIIlllI1I1llII.IllI1l1l1.SS;
      var11.SC.set(var0);
      var11.x = var1;
      var11.y = var2;
      var11.width = var3;
      var11.height = var4;
      var11.SI = var5;
      var11.SJ = var6;
      var11.SK = var7;
      var11.SL = var8;
      var11.SM = var9;
      var11.SN = var10;
      Ss.Su.add(var11);
   }

   private void IlI1llll1lI1IlII111111I1IIlI1l() {
      if (!this.Sv.isEmpty()) {
         this.Sv.sort(St);

         for (int var1 = 0; var1 < this.Sv.size(); var1++) {
            Il11II1l1111lIIlllI1I1llII.l1lll11l1l var2 = this.Sv.get(var1);
            switch (var2.SV) {
               case Tb:
                  MsdfRenderer.renderText(var2.font, var2.text, var2.size, var2.lII1I1l1IlIIl1I, var2.SU, var2.x, var2.y, 0.0F);
                  break;
               case Tc:
                  MsdfRenderer.renderText(
                     var2.font, var2.text, var2.size, var2.lII1I1l1IlIIl1I, var2.SU, var2.x, var2.y, 0.0F, var2.SX, var2.SY, var2.SZ, var2.maxWidth
                  );
                  break;
               case Td:
                  MsdfRenderer.renderText(var2.font, var2.text, var2.size, var2.Ta, var2.SU, var2.x, var2.y, 0.0F);
            }
         }
      }

      MsdfRenderer.flushBatch();
   }

   public static void II1Il11l111II11IIl(
      Font var0, String var1, Matrix4f var2, float var3, float var4, org.zenith.utility.render.display.base.lIIl11l111lIIl1ll var5
   ) {
      if (var1 != null && !var1.isEmpty()) {
         Il11II1l1111lIIlllI1I1llII.l1lll11l1l var6 = II1Il11l111II11IIl(var0, var1, var2, var3, var4);
         var6.SV = Il11II1l1111lIIlllI1I1llII.lIIl11l111lIIl1ll.Td;
         var6.Ta = var5;
         Ss.Sv.add(var6);
      }
   }

   public static final class II1Il11l111II11IIl<ratioSetting> {
      private final ArrayList<ratioSetting> Sz = new ArrayList<>();
      private final Supplier<ratioSetting> SA;
      private final Consumer<ratioSetting> SB;
      private int I1IlIlIlII11l1IIIIl111II1Il;
      private static final int __avt = 23070;

      ratioSetting l111l111l1lIl() {
         if (__avt == 23070) {
            if (this.I1IlIlIlII11l1IIIIl111II1Il < this.Sz.size()) {
               return this.Sz.get(this.I1IlIlIlII11l1IIIIl111II1Il++);
            }

            Object var1 = this.SA.get();
            this.Sz.add((ratioSetting)var1);
            this.I1IlIlIlII11l1IIIIl111II1Il++;
            return (ratioSetting)var1;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      II1Il11l111II11IIl(Supplier<ratioSetting> var1, Consumer<ratioSetting> var2) {
         this.SA = var1;
         this.SB = var2;
      }

      void reset() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         for (int var1 = 0; var1 < this.I1IlIlIlII11l1IIIIl111II1Il; var1++) {
            this.SB.accept(this.Sz.get(var1));
         }

         this.I1IlIlIlII11l1IIIIl111II1Il = 0;
      }
   }

   enum IllI1l1l1 {
      SO,
      SP,
      SQ,
      SR,
      SS;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1I1IlllIlI {
      final Matrix4f SC = new Matrix4f();
      Il11II1l1111lIIlllI1I1llII.IllI1l1l1 SD;
      float x;
      float y;
      float width;
      float height;
      float SE;
      float SF;
      float SG;
      float SH;
      float SI;
      int lII1I1l1IlIIl1I;
      org.zenith.utility.render.display.base.II1Il11l111II11IIl SJ;
      Color SK;
      Color SL;
      Color SM;
      Color SN;
      private static final int __avt = 23070;

      void III11lI1ll1llII1II1() {
         if (__avt == 23070) {
            this.SJ = null;
            this.SK = null;
            this.SL = null;
            this.SM = null;
            this.SN = null;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1lll11l1l {
      final Matrix4f SU = new Matrix4f();
      Il11II1l1111lIIlllI1I1llII.lIIl11l111lIIl1ll SV;
      MsdfFont font;
      String text;
      float size;
      float x;
      float y;
      int lII1I1l1IlIIl1I;
      int SW;
      boolean SX;
      float SY;
      float SZ;
      float maxWidth;
      org.zenith.utility.render.display.base.lIIl11l111lIIl1ll Ta;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      void III11lI1ll1llII1II1() {
         if (__avt == 23070) {
            this.font = null;
            this.text = null;
            this.Ta = null;
         } else {
            throw new IllegalStateException();
         }
      }
   }

   enum lIIl11l111lIIl1ll {
      Tb,
      Tc,
      Td;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
