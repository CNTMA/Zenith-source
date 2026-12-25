package org.zenith;

import dev.redstones.mediaplayerinfo.IMediaSession;
import dev.redstones.mediaplayerinfo.MediaInfo;
import dev.redstones.mediaplayerinfo.MediaPlayerInfo;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import javax.imageio.ImageIO;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import org.lwjgl.BufferUtils;

public final class ll1I1I1Il1l111l1I11Ill11I11l1 {
   private static final Identifier[] Ill1llIl1I1 = new Identifier[]{
      II1Il11l111II11IIl.II1Il11l111II11IIl("media/art_a"), II1Il11l111II11IIl.II1Il11l111II11IIl("media/art_b")
   };
   private static final Identifier[] lll1II11l1lIlI111lIlI = new Identifier[]{
      II1Il11l111II11IIl.II1Il11l111II11IIl("media/blur_a"), II1Il11l111II11IIl.II1Il11l111II11IIl("media/blur_b")
   };
   private static final Identifier[] llII1IlIl1 = new Identifier[]{
      II1Il11l111II11IIl.II1Il11l111II11IIl("media/small_a"), II1Il11l111II11IIl.II1Il11l111II11IIl("media/small_b")
   };
   private static final int l11lI1I1lIl1 = 64;
   private static final int I11ll1lIl1 = 96;
   private static final Color[] I1111l11llll11I11Ill1 = new Color[]{
      new Color(-8758017), new Color(-12965270), new Color(-5022465)
   };
   private static final ll1I1I1Il1l111l1I11Ill11I11l1 I1I1ll1IlIlllI1l1ll = new ll1I1I1Il1l111l1I11Ill11I11l1();
   private final ExecutorService lII11111IlIl11lII1Il11l1lI = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "zenith-media");
      var1.setDaemon(true);
      return var1;
   });
   private volatile IMediaSession I1I1llll1l1l1llIlII11;
   private volatile MediaInfo IlIl1lIIlIl1l1lI11lII1Il11Il;
   private volatile boolean l111II1IIlll1IIIl11lI1l11I1Il;
   private volatile long l1lIIII11ll;
   private long I1I1Illll1II11l11IlI1;
   private long seenAt;
   private String I1l111ll1III1 = "";
   private long I1I11lI1II1llIII1l11l1;
   private int IIIIIIl1l11 = -1;
   private int ll1III111I11l11lIII11l1I1 = -1;
   private byte[] ll1lI1II1IIII11l1l = new byte[0];
   private final boolean[] lI1II1l1ll11I = new boolean[2];
   private final boolean[] Il11I1Il1111l = new boolean[2];
   private Color[] II1l1I1IIIlI1lI1lIl1IIl = I1111l11llll11I11Ill1;
   private Color[] III1llllll1lI111lI = I1111l11llll11I11Ill1;
   private long II1lI1I11llII111l11llI;
   private double IIIlll1l11Il1IlI111 = -1.0;
   private long Il1l1111l11II111lII1llI1Il;
   private double I1llI1I1ll1lIl11;
   private double II1IIIllll11Illl;
   private double llIlI1I1111Il11I1I11;
   private long IIllI1II1lll111IIl;
   private long Il1lllI11I;
   private boolean l1ll1III11Il111ll1lI;
   private long lIlIIllI;
   private long lll1111IIl1I11IIllIII;
   private long II11II1III1lllllI;
   private boolean IlI1I1l1l1lIlI1Ill;
   private double l1I11I11IlIlII1l1ll1lll1II11lI;
   private long Il1II11lIIlI1l111ll;
   private boolean lIII1II1lll1l1;
   private double lII111I11I1I11I1II;
   private boolean I1ll1I1l11I11lIll1ll;
   private long l111Ill1lII1I1lll1ll;
   private static final int __avt = __aetherealVaultGate();

   public long Il11I1IIIlI1111IIIIl() {
      return this.II1lI1I11llII111l11llI;
   }

   private static BufferedImage IIIlll111l111(byte[] var0) {
      try {
         return ImageIO.read(new ByteArrayInputStream(var0));
      } catch (Throwable var2) {
         return null;
      }
   }

   public long IIIIll1l1l1l() {
      return this.seenAt;
   }

   private ll1I1I1Il1l111l1I11Ill11I11l1() {
   }

   public long I111I1111l1Il11l() {
      return this.I1I11lI1II1llIII1l11l1;
   }

   private static long Animation() {
      return 0L;
   }

   private double CosmeticsConfig(long var1) {
      return this.l1I11I11IlIlII1l1ll1lll1II11lI + (this.lIII1II1lll1l1 ? (var1 - this.Il1II11lIIlI1l111ll) / 1000.0 : 0.0);
   }

   public double IlII1111lllIlllIlllII() {
      if (this.lII111I11I1I11I1II > 0.0) {
         return this.lII111I11I1I11I1II;
      } else {
         double var1 = ll1111II11lIlIlI1l1ll1l11II1.NetRegionManager(this.title(), this.IIIIIlllIIlI1llIIIl11());
         if (var1 > 0.0) {
            return var1;
         } else if (!this.llIIlI111lII() && !this.IlI1I1l1l1lIlI1Ill) {
            return this.IlIl1lIIlIl1l1lI11lII1Il11Il == null ? 0.0 : this.IlIl1lIIlIl1l1lI11lII1Il11Il.getDuration();
         } else {
            return 0.0;
         }
      }
   }

   private static Color[] l1lll11l1l(BufferedImage var0) {
      try {
         byte var1 = 32;
         float[][] var2 = new float[12][5];
         float[] var3 = new float[4];

         for (int var4 = 0; var4 < var1; var4++) {
            for (int var5 = 0; var5 < var1; var5++) {
               int var6 = var0.getRGB(var5 * var0.getWidth() / var1, var4 * var0.getHeight() / var1);
               int var7 = var6 >> 16 & 0xFF;
               int var8 = var6 >> 8 & 0xFF;
               int var9 = var6 & 0xFF;
               float[] var10 = Color.RGBtoHSB(var7, var8, var9, null);
               var3[0] += var7;
               var3[1] += var8;
               var3[2] += var9;
               var3[3]++;
               float var11 = var10[1] * var10[1] * (0.25F + var10[2]);
               if (!(var10[2] < 0.12F)) {
                  int var12 = Math.min(11, (int)(var10[0] * 12.0F));
                  var2[var12][0] = var2[var12][0] + var7 * var11;
                  var2[var12][1] = var2[var12][1] + var8 * var11;
                  var2[var12][2] = var2[var12][2] + var9 * var11;
                  var2[var12][3] = var2[var12][3] + var11;
                  var2[var12][4]++;
               }
            }
         }

         ArrayList var14 = new ArrayList();

         for (float[] var21 : var2) {
            if (var21[3] > 1.0E-4F) {
               var14.add(var21);
            }
         }

         var14.sort((var0x, var1x) -> Float.compare(var1x[3], var0x[3]));
         Color var16 = new Color((int)(var3[0] / var3[3]), (int)(var3[1] / var3[3]), (int)(var3[2] / var3[3]));
         Color[] var18 = new Color[3];

         for (int var20 = 0; var20 < 3; var20++) {
            if (var20 < var14.size()) {
               float[] var22 = (float[])var14.get(var20);
               var18[var20] = l1I1IlllIlI(new Color((int)(var22[0] / var22[3]), (int)(var22[1] / var22[3]), (int)(var22[2] / var22[3])));
            } else {
               var18[var20] = var20 == 0 ? l1I1IlllIlI(var16) : var18[0].IllI1l1l1(var16, 0.5F * var20);
            }
         }

         return var18;
      } catch (Throwable var13) {
         return null;
      }
   }

   private double Animation(double var1) {
      double var3 = this.IlII1111lllIlllIlllII();
      return var3 > 0.0 ? Math.max(0.0, Math.min(var3, var1)) : Math.max(0.0, var1);
   }

   public Identifier lll1l1II1Illl1lIII1ll() {
      return this.ll1III111I11l11lIII11l1I1 >= 0 && this.lI1II1l1ll11I[this.ll1III111I11l11lIII11l1I1]
         ? lll1II11l1lIlI111lIlI[this.ll1III111I11l11lIII11l1I1]
         : null;
   }

   public String lIlI1IIl1lI1II() {
      return this.I1l111ll1III1;
   }

   private void l1I1IlllIlI(Consumer<IMediaSession> var1) {
      IMediaSession var2 = this.I1I1llll1l1l1llIlII11;
      if (var2 != null) {
         this.lII11111IlIl11lII1Il11l1lI.execute(() -> {
            try {
               var1.accept(var2);
            } catch (Throwable var4) {
            }

            MinecraftClient.getInstance().execute(this::EventEntityHitBox);
         });
      }
   }

   public Identifier I111lIlI1llIlIIl1I1l1l11lI() {
      return this.ll1III111I11l11lIII11l1I1 < 0
         ? null
         : (this.Il11I1Il1111l[this.ll1III111I11l11lIII11l1I1] ? llII1IlIl1[this.ll1III111I11l11lIII11l1I1] : Ill1llIl1I1[this.ll1III111I11l11lIII11l1I1]);
   }

   public boolean active() {
      return this.I1I1llll1l1l1llIlII11 != null && this.IlIl1lIIlIl1l1lI11lII1Il11Il != null;
   }

   private void II1Il11l111II11IIl(
      IMediaSession var1, MediaInfo var2, String var3, byte[] var4, boolean var5, NativeImage var6, Color[] var7, int[] var8, int[] var9
   ) {
      if (!var5 && var6 != null) {
         var6.close();
      }

      this.I1I1llll1l1l1llIlII11 = var1;
      long var10 = System.currentTimeMillis();
      if (!var3.equals(this.I1l111ll1III1)) {
         boolean var12 = this.I1ll1I1l11I11lIll1ll;
         this.I1ll1I1l11I11lIll1ll = true;
         this.I1l111ll1III1 = var3;
         this.I1I11lI1II1llIII1l11l1 = var10;
         this.IIIlll1l11Il1IlI111 = -1.0;
         this.Il1lllI11I = 0L;
         this.lIlIIllI = 0L;
         this.lII111I11I1I11I1II = 0.0;
         this.IlI1I1l1l1lIlI1Ill = var12;
         this.l1I11I11IlIlII1l1ll1lll1II11lI = 0.0;
         this.Il1II11lIIlI1l111ll = var10;
         this.lIII1II1lll1l1 = var2.getPlaying();
         Il1ll1Il1I1IlII1.l1Il1lIl1Il1IlI1l1IIIIl1l1().I1I1lll1lIII1Il1llll1(var1.getOwner());
         if (!var5 && this.IIIIIIl1l11 >= 0) {
            this.ll1III111I11l11lIII11l1I1 = this.IIIIIIl1l11;
            this.IIIIIIl1l11 = -1;
            this.ll1lI1II1IIII11l1l = new byte[0];
            this.III1llllll1lI111lI = this.II1l1I1IIIlI1lI1lIl1IIl;
            this.II1l1I1IIIlI1lI1lIl1IIl = I1111l11llll11I11Ill1;
            this.II1lI1I11llII111l11llI = var10;
         }
      }

      if (var2.getPlaying()) {
         this.lll1111IIl1I11IIllIII = var10;
      }

      if (this.IlI1I1l1l1lIlI1Ill && var2.getPlaying() != this.lIII1II1lll1l1) {
         this.l1I11I11IlIlII1l1ll1lll1II11lI = this.CosmeticsConfig(var10);
         this.Il1II11lIIlI1l111ll = var10;
         this.lIII1II1lll1l1 = var2.getPlaying();
      }

      if (var5) {
         this.ll1lI1II1IIII11l1l = var4;
         this.ll1III111I11l11lIII11l1I1 = this.IIIIIIl1l11;
         this.IIIIIIl1l11 = this.ll1III111I11l11lIII11l1I1 == 0 ? 1 : 0;
         II1Il11l111II11IIl(Ill1llIl1I1[this.IIIIIIl1l11], var6);
         I111lIIlI1I1IIIl.smooth(Ill1llIl1I1[this.IIIIIIl1l11]);
         this.lI1II1l1ll11I[this.IIIIIIl1l11] = var8 != null && II1Il11l111II11IIl(lll1II11l1lIlI111lIlI[this.IIIIIIl1l11], var8, 64);
         this.Il11I1Il1111l[this.IIIIIIl1l11] = var9 != null && II1Il11l111II11IIl(llII1IlIl1[this.IIIIIIl1l11], var9, 96);
         this.III1llllll1lI111lI = this.II1l1I1IIIlI1lI1lIl1IIl;
         this.II1l1I1IIIlI1lI1lIl1IIl = var7 == null ? I1111l11llll11I11Ill1 : var7;
         this.II1lI1I11llII111l11llI = var10;
      }

      this.IlIl1lIIlIl1l1lI11lII1Il11Il = var2;
      this.I1I1Illll1II11l11IlI1 = var10;
      this.seenAt = var10;
      if (var10 - this.lIlIIllI > 900L && ll1II11l1lI1llI.IlIIIII1lI1ll().llIlI1I1Il1I()) {
         this.lIlIIllI = var10;
         ll1II11l1lI1llI.IlIIIII1lI1ll().lllllIIII1l1111IllI(var1.getOwner());
         if (var10 - this.II11II1III1lllllI > 3000L) {
            this.II11II1III1lllllI = var10;
            ll1II11l1lI1llI.IlIIIII1lI1ll().llI1I11I1I1l11Il1I111I1lllIII1(var1.getOwner());
            ll1II11l1lI1llI.IlIIIII1lI1ll().lIllIIIll11llIlll1ll1l(var1.getOwner());
         }
      }
   }

   public Identifier ll11lII1Il11ll1l() {
      return this.IIIIIIl1l11 < 0 ? null : Ill1llIl1I1[this.IIIIIIl1l11];
   }

   public boolean II1III1I1llII1Ill1ll1l111II1() {
      return this.IlIl1lIIlIl1l1lI11lII1Il11Il != null && this.IlIl1lIIlIl1l1lI11lII1Il11Il.getPlaying();
   }

   public String title() {
      return this.IlIl1lIIlIl1l1lI11lII1Il11Il == null ? "" : this.IlIl1lIIlIl1l1lI11lII1Il11Il.getTitle();
   }

   public Color color(int var1) {
      float var2 = Math.min(1.0F, (float)(System.currentTimeMillis() - this.II1lI1I11llII111l11llI) / 700.0F);
      Color var3 = this.III1llllll1lI111lI[Math.min(var1, this.III1llllll1lI111lI.length - 1)];
      Color var4 = this.II1l1I1IIIlI1lI1lIl1IIl[Math.min(var1, this.II1l1I1IIIlI1lI1lIl1IIl.length - 1)];
      return var3.IllI1l1l1(var4, var2);
   }

   public void Ill111IlI11l(double var1) {
      IMediaSession var3 = this.I1I1llll1l1l1llIlII11;
      if (var3 != null && !(this.IlII1111lllIlllIlllII() <= 0.0)) {
         this.IIIlll1l11Il1IlI111 = this.Animation(var1);
         this.Il1l1111l11II111lII1llI1Il = System.currentTimeMillis();
         this.IlI1I1l1l1lIlI1Ill = true;
         this.l1I11I11IlIlII1l1ll1lll1II11lI = this.IIIlll1l11Il1IlI111;
         this.Il1II11lIIlI1l111ll = this.Il1l1111l11II111lII1llI1Il;
         this.lIII1II1lll1l1 = this.II1III1I1llII1Ill1ll1l111II1();
         ll1II11l1lI1llI.IlIIIII1lI1ll().II1Il11l111II11IIl(var3.getOwner(), this.IIIlll1l11Il1IlI111);
      }
   }

   public Color[] I11Il1I1IIl1IIll1l1I1() {
      return this.II1l1I1IIIlI1lI1lIl1IIl;
   }

   public IMediaSession Ill11I1l1II11ll1l1() {
      return this.I1I1llll1l1l1llIlII11;
   }

   private boolean llIIlI111lII() {
      return System.currentTimeMillis() - this.l111Ill1lII1I1lll1ll < 15000L;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static int[] IllI1l1l1(BufferedImage var0) {
      byte var1 = 64;
      float[][] var2 = new float[3][var1 * var1];
      int var3 = var0.getWidth();
      int var4 = var0.getHeight();

      for (int var5 = 0; var5 < var1; var5++) {
         for (int var6 = 0; var6 < var1; var6++) {
            int var7 = var6 * var3 / var1;
            int var8 = Math.max(var7 + 1, (var6 + 1) * var3 / var1);
            int var9 = var5 * var4 / var1;
            int var10 = Math.max(var9 + 1, (var5 + 1) * var4 / var1);
            int var11 = Math.max(1, (var8 - var7) / 4);
            int var12 = Math.max(1, (var10 - var9) / 4);
            float var13 = 0.0F;
            float var14 = 0.0F;
            float var15 = 0.0F;
            int var16 = 0;

            for (int var17 = var9; var17 < var10; var17 += var12) {
               for (int var18 = var7; var18 < var8; var18 += var11) {
                  int var19 = var0.getRGB(Math.min(var3 - 1, var18), Math.min(var4 - 1, var17));
                  var13 += var19 >> 16 & 0xFF;
                  var14 += var19 >> 8 & 0xFF;
                  var15 += var19 & 0xFF;
                  var16++;
               }
            }

            int var37 = var5 * var1 + var6;
            var2[0][var37] = var13 / var16;
            var2[1][var37] = var14 / var16;
            var2[2][var37] = var15 / var16;
         }
      }

      for (int var20 = 0; var20 < 3; var20++) {
         for (float[] var28 : var2) {
            II1Il11l111II11IIl(var28, var1, 5);
         }
      }

      int[] var21 = new int[var1 * var1];

      for (int var23 = 0; var23 < var21.length; var23++) {
         float var25 = var2[0][var23];
         float var27 = var2[1][var23];
         float var29 = var2[2][var23];
         float[] var30 = Color.RGBtoHSB((int)var25, (int)var27, (int)var29, null);
         int var31 = Color.HSBtoRGB(var30[0], Math.min(1.0F, var30[1] * 1.25F), Math.min(1.0F, var30[2] * 0.95F));
         float var32 = (var23 % var1 + 0.5F) / var1 - 0.5F;
         float var33 = (var23 / var1 + 0.5F) / var1 - 0.5F;
         float var34 = (float)Math.sqrt(var32 * var32 + var33 * var33);
         float var35 = Math.max(0.0F, Math.min(1.0F, (0.5F - var34) / 0.2F));
         var35 = var35 * var35 * (3.0F - 2.0F * var35);
         var21[var23] = (int)(var35 * 255.0F) << 24 | var31 & 16777215;
      }

      return var21;
   }

   public long IIIlll111l111() {
      return 0L;
   }

   public double lII1Il1lI11l1() {
      if (this.IlIl1lIIlIl1l1lI11lII1Il11Il == null) {
         return 0.0;
      }

      long var1 = System.currentTimeMillis();
      if (this.IIIlll1l11Il1IlI111 >= 0.0 && var1 - this.Il1l1111l11II111lII1llI1Il < 2500L) {
         double var9 = this.II1III1I1llII1Ill1ll1l111II1() ? (var1 - this.Il1l1111l11II111lII1llI1Il) / 1000.0 : 0.0;
         return this.Animation(this.IIIlll1l11Il1IlI111 + var9);
      }

      double var3;
      if (this.ll111Il11IIIIl()) {
         double var5 = this.l1ll1III11Il111ll1lI ? (var1 - this.IIllI1II1lll111IIl) / 1000.0 : 0.0;
         var3 = this.Animation(this.II1IIIllll11Illl + var5);
      } else if (this.IlI1I1l1l1lIlI1Ill) {
         var3 = this.Animation(this.CosmeticsConfig(var1));
      } else if (this.llIIlI111lII()) {
         var3 = 0.0;
      } else {
         double var10 = this.IlIl1lIIlIl1l1lI11lII1Il11Il.getPosition();
         double var7 = this.II1III1I1llII1Ill1ll1l111II1() ? Math.min(2.0, (var1 - this.I1I1Illll1II11l11IlI1) / 1000.0) : 0.0;
         var3 = this.Animation(var10 + var7);
      }

      if (Math.abs(var3 - this.I1llI1I1ll1lIl11) < 1.2 && var3 < this.I1llI1I1ll1lIl11 && this.II1III1I1llII1Ill1ll1l111II1()) {
         var3 = this.I1llI1I1ll1lIl11;
      }

      this.I1llI1I1ll1lIl11 = var3;
      return var3;
   }

   private static int[] l1I1IlllIlI(BufferedImage var0, int var1) {
      int var2 = var0.getWidth();
      int var3 = var0.getHeight();
      int[] var4 = new int[var1 * var1];

      for (int var5 = 0; var5 < var1; var5++) {
         for (int var6 = 0; var6 < var1; var6++) {
            float var7 = (float)(var6 * var2) / var1;
            float var8 = (float)((var6 + 1) * var2) / var1;
            float var9 = (float)(var5 * var3) / var1;
            float var10 = (float)((var5 + 1) * var3) / var1;
            float var11 = 0.0F;
            float var12 = 0.0F;
            float var13 = 0.0F;
            float var14 = 0.0F;

            for (int var15 = (int)var9; var15 < Math.ceil(var10) && var15 < var3; var15++) {
               float var16 = Math.min(var15 + 1, var10) - Math.max(var15, var9);

               for (int var17 = (int)var7; var17 < Math.ceil(var8) && var17 < var2; var17++) {
                  float var18 = var16 * (Math.min(var17 + 1, var8) - Math.max(var17, var7));
                  if (!(var18 <= 0.0F)) {
                     int var19 = var0.getRGB(var17, var15);
                     var11 += (var19 >> 16 & 0xFF) * var18;
                     var12 += (var19 >> 8 & 0xFF) * var18;
                     var13 += (var19 & 0xFF) * var18;
                     var14 += var18;
                  }
               }
            }

            if (var14 <= 0.0F) {
               var14 = 1.0F;
            }

            var4[var5 * var1 + var6] = 0xFF000000 | (int)(var11 / var14) << 16 | (int)(var12 / var14) << 8 | (int)(var13 / var14);
         }
      }

      return var4;
   }

   public String IIIIIlllIIlI1llIIIl11() {
      return this.IlIl1lIIlIl1l1lI11lII1Il11Il == null ? "" : this.IlIl1lIIlIl1l1lI11lII1Il11Il.getArtist();
   }

   private static NativeImage l1I1IIl111Il1l1l(byte[] var0) {
      try {
         ByteBuffer var1 = BufferUtils.createByteBuffer(var0.length).put(var0);
         var1.flip();
         return NativeImage.read(var1);
      } catch (Exception var2) {
         return null;
      }
   }

   private static Color l1I1IlllIlI(Color var0) {
      float[] var1 = Color.RGBtoHSB(var0.ll1Il1I111I1II11l1(), var0.I11l1III1l11l1llII(), var0.l111lIlll1l(), null);
      float var2 = Math.min(1.0F, Math.max(0.35F, var1[1] * 1.15F));
      float var3 = Math.min(0.95F, Math.max(0.55F, var1[2]));
      return new Color(0xFF000000 | Color.HSBtoRGB(var1[0], var2, var3));
   }

   public Identifier llllI1l11IlI11II11l11lI1l() {
      return this.ll1III111I11l11lIII11l1I1 < 0 ? null : Ill1llIl1I1[this.ll1III111I11l11lIII11l1I1];
   }

   public long lI1III11II1I11111III1IIII() {
      return this.lll1111IIl1I11IIllIII;
   }

   public void playPause() {
      this.l1I1IlllIlI(IMediaSession::playPause);
   }

   private boolean ll111Il11IIIIl() {
      return this.llIlI1I1111Il11I1I11 > 0.0 && System.currentTimeMillis() - this.Il1lllI11I < 4000L;
   }

   private static void II1Il11l111II11IIl(float[] var0, int var1, int var2) {
      float[] var3 = new float[var0.length];

      for (int var4 = 0; var4 < var1; var4++) {
         for (int var5 = 0; var5 < var1; var5++) {
            float var6 = 0.0F;

            for (int var7 = -var2; var7 <= var2; var7++) {
               var6 += var0[var4 * var1 + Math.max(0, Math.min(var1 - 1, var5 + var7))];
            }

            var3[var4 * var1 + var5] = var6 / (var2 * 2 + 1);
         }
      }

      for (int var8 = 0; var8 < var1; var8++) {
         for (int var9 = 0; var9 < var1; var9++) {
            float var10 = 0.0F;

            for (int var11 = -var2; var11 <= var2; var11++) {
               var10 += var3[Math.max(0, Math.min(var1 - 1, var8 + var11)) * var1 + var9];
            }

            var0[var8 * var1 + var9] = var10 / (var2 * 2 + 1);
         }
      }
   }

   public void previous() {
      this.l1I1IlllIlI(IMediaSession::previous);
   }

   public void EventEntityHitBox() {
      if (__avt == 23070) {
         if (!this.l111II1IIlll1IIIl11lI1l11I1Il) {
            this.l111II1IIlll1IIIl11lI1l11I1Il = true;
            this.lII11111IlIl11lII1Il11l1lI.execute(() -> {
               try {
                  long var1 = System.currentTimeMillis();
                  ArrayList var3 = new ArrayList();
                  ArrayList var4 = new ArrayList();

                  for (IMediaSession var6 : MediaPlayerInfo.Instance.getMediaSessions()) {
                     MediaInfo var7 = var6.getMedia();
                     if (var7 != null && (!var7.getTitle().isEmpty() || !var7.getArtist().isEmpty())) {
                        var3.add(var6);
                        var4.add(var7);
                     }
                  }

                  IMediaSession var25 = this.I1I1llll1l1l1llIlII11;
                  int var26 = -1;

                  for (int var27 = 0; var27 < var3.size() && var26 < 0; var27++) {
                     if (((MediaInfo)var4.get(var27)).getPlaying()) {
                        var26 = var27;
                     }
                  }

                  for (int var28 = 0; var28 < var3.size() && var26 < 0 && var25 != null; var28++) {
                     if (((IMediaSession)var3.get(var28)).getOwner().equals(var25.getOwner())) {
                        var26 = var28;
                     }
                  }

                  if (var26 >= 0) {
                     IMediaSession var29 = (IMediaSession)var3.get(var26);
                     MediaInfo var8 = (MediaInfo)var4.get(var26);
                     String var9 = var8.getTitle() + "\u0000" + var8.getArtist();
                     boolean var10 = !var9.equals(this.I1l111ll1III1);
                     boolean var11 = var10 || (this.IIIIIIl1l11 < 0 ? var1 - this.l1lIIII11ll > 3000L : var1 - this.l1lIIII11ll > 20000L);
                     byte[] var12 = var11 ? var8.getArtworkPng() : null;
                     if (var11) {
                        this.l1lIIII11ll = var1;
                     }

                     boolean var13 = var12 != null && var12.length > 0 && (var10 || !Arrays.equals(var12, this.ll1lI1II1IIII11l1l));
                     BufferedImage var14 = var13 ? IIIlll111l111(var12) : null;
                     if (var14 == null) {
                        var13 = false;
                     }

                     boolean var15 = var13;
                     Color[] var16 = var14 == null ? null : l1lll11l1l(var14);
                     int[] var17 = var14 == null ? null : IllI1l1l1(var14);
                     int[] var18 = var14 == null ? null : l1I1IlllIlI(var14, 96);
                     NativeImage var19 = var13 ? l1I1IIl111Il1l1l(var12) : null;
                     MinecraftClient.getInstance().execute(() -> this.II1Il11l111II11IIl(var29, var8, var9, var12, var15, var19, var16, var17, var18));
                     return;
                  }

                  MinecraftClient.getInstance().execute(() -> this.I1I1llll1l1l1llIlII11 = null);
               } catch (Throwable var23) {
                  return;
               } finally {
                  this.l111II1IIlll1IIIl11lI1l11I1Il = false;
               }
            });
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static void II1Il11l111II11IIl(Identifier var0, NativeImage var1) {
      if (var1 != null) {
         try {
            MinecraftClient.getInstance().getTextureManager().registerTexture(var0, new NativeImageBackedTexture(var0::toString, var1));
         } catch (Exception var3) {
         }
      }
   }

   public static ll1I1I1Il1l111l1I11Ill11I11l1 I1II1III1lII11lII() {
      if (__avt == 23070) {
         return I1I1ll1IlIlllI1l1ll;
      } else {
         throw new IllegalStateException();
      }
   }

   void II1Il11l111II11IIl(double var1, double var3, long var5, boolean var7) {
      long var8 = System.currentTimeMillis();
      this.II1IIIllll11Illl = var1;
      this.llIlI1I1111Il11I1I11 = var3;
      this.IIllI1II1lll111IIl = var5 > 0L && var5 <= var8 ? var5 : var8;
      this.Il1lllI11I = var8;
      this.l111Ill1lII1I1lll1ll = var8;
      this.l1ll1III11Il111ll1lI = var7;
      this.lII111I11I1I11I1II = var3;
      this.IlI1I1l1l1lIlI1Ill = true;
      this.l1I11I11IlIlII1l1ll1lll1II11lI = var1 + (var7 ? (var8 - this.IIllI1II1lll111IIl) / 1000.0 : 0.0);
      this.Il1II11lIIlI1l111ll = var8;
      this.lIII1II1lll1l1 = var7;
   }

   public Identifier lIII1llIlIl1ll11lIl1I1Ill1() {
      return this.IIIIIIl1l11 >= 0 && this.lI1II1l1ll11I[this.IIIIIIl1l11] ? lll1II11l1lIlI111lIlI[this.IIIIIIl1l11] : null;
   }

   public void next() {
      this.l1I1IlllIlI(IMediaSession::next);
   }

   public Identifier I11lllll1() {
      return this.IIIIIIl1l11 < 0 ? null : (this.Il11I1Il1111l[this.IIIIIIl1l11] ? llII1IlIl1[this.IIIIIIl1l11] : Ill1llIl1I1[this.IIIIIIl1l11]);
   }

   private static boolean II1Il11l111II11IIl(Identifier var0, int[] var1, int var2) {
      try {
         NativeImage var3 = new NativeImage(var2, var2, false);

         for (int var4 = 0; var4 < var2; var4++) {
            for (int var5 = 0; var5 < var2; var5++) {
               var3.setColorArgb(var5, var4, var1[var4 * var2 + var5]);
            }
         }

         MinecraftClient.getInstance().getTextureManager().registerTexture(var0, new NativeImageBackedTexture(var0::toString, var3));
         I111lIIlI1I1IIIl.smooth(var0);
         return true;
      } catch (Throwable var6) {
         return false;
      }
   }
}
