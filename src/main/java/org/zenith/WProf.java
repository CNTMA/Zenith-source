package org.zenith;

import java.util.Arrays;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL33;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class WProf {
   private static final Logger akc = LoggerFactory.getLogger("Zenith/WProf");
   public static boolean enabled = Boolean.getBoolean("zenith.wprof");
   public static final int akd = 0;
   public static final int ake = 1;
   public static final int akf = 2;
   public static final int akg = 3;
   public static final int akh = 4;
   public static final int aki = 5;
   public static final int akj = 6;
   public static final int akk = 7;
   public static final int akl = 8;
   public static final int akm = 9;
   public static final int akn = 10;
   public static final int ako = 11;
   public static final int akp = 12;
   public static final int akq = 13;
   public static final int akr = 14;
   public static final int aks = 15;
   public static final int akt = 16;
   public static final int aku = 17;
   public static final int akv = 18;
   public static final int akw = 19;
   public static final int akx = 20;
   public static final int aky = 21;
   public static final int akz = 22;
   public static final int akA = 23;
   public static final int akB = 24;
   public static final int akC = 25;
   public static final int akD = 26;
   public static final int akE = 27;
   private static final int akF = 28;
   private static final String[] akG = new String[]{
      "depth.copy",
      "sky (sum)",
      "  sky.shader",
      "  sky.blit",
      "grade (sum)",
      "  grade.shader",
      "  grade.blit",
      "gloss (sum)",
      "  gloss.gloss",
      "  gloss.blurH",
      "  gloss.blurV",
      "  gloss.combine",
      "  gloss.blit",
      "weather.pass",
      "  snow.flush",
      "    snow.upload",
      "  batch.flush",
      "  surfaces",
      "    settling",
      "  footprints",
      "  snow.emit",
      "    snow.grid",
      "    snow.mesh",
      "  mist",
      "  precip",
      "build.sky",
      "build.grade",
      "build.gloss"
   };
   private static final int[] akH = new int[28];
   private static final boolean[] akI = new boolean[28];
   public static final int akJ = 0;
   public static final int akK = 1;
   public static final int akL = 2;
   private static final int akM = 3;
   private static final String[] akN;
   public static final int akO = 0;
   public static final int akP = 1;
   public static final int akQ = 2;
   private static final int[] akR;
   private static final int[] akS;
   private static int akT;
   private static int akU;
   private static final int akV = 6;
   private static final long akW = 3000000000L;
   private static final WProf.II1Il11l111II11IIl[] akX;
   private static int slot;
   private static WProf.II1Il11l111II11IIl akY;
   private static boolean I1l1l1111I1ll1IIl1IIlIlI;
   private static final long[] akZ;
   private static final boolean[] ala;
   private static final int[] alb;
   private static final long[] alc;
   private static final boolean[] ald;
   private static long Il1IIIlll1IIl1l1I11Ill11lI;
   private static long lastFrame;
   private static int Il1I1lll1Il11IIl1;
   private static long ale;
   private static long alf;
   private static int alg;
   private static int alh;
   private static int ali;
   private static final long[] alj;
   private static final long[] alk;
   private static final int[] all;
   private static final long[] alm;
   private static final long[] aln;
   private static final int[] alo;
   private static final long[] alp;
   private static final int[] alq;
   private static final int __avt = __aetherealVaultGate();

   public static void III1II11I111(int var0) {
      if (enabled) {
         alb[var0]++;
      }
   }

   private static double IIIl1l1l1lI11II(long var0) {
      return var0 / 1000000.0;
   }

   public static void l11IIIl1Il11l1I1IIIIl1() {
      akT = -1;
   }

   private static void IllllI1lIIIIl1I1lll111(long var0) {
      Il1I1lll1Il11IIl1++;
      ale += var0;
      alf = Math.max(alf, var0);

      for (int var2 = 0; var2 < 28; var2++) {
         if (ala[var2]) {
            long var3 = akZ[var2];
            alj[var2] = alj[var2] + var3;
            alk[var2] = Math.max(alk[var2], var3);
            all[var2]++;
            int var5 = akH[var2];
            if (var5 >= 0) {
               akZ[var5] = akZ[var5] + var3;
            }

            akZ[var2] = 0L;
            ala[var2] = false;
         }
      }

      for (int var6 = 0; var6 < 28; var6++) {
         if (akZ[var6] != 0L) {
            long var8 = akZ[var6];
            alj[var6] = alj[var6] + var8;
            alk[var6] = Math.max(alk[var6], var8);
            all[var6]++;
            akZ[var6] = 0L;
         }
      }

      for (int var7 = 0; var7 < 3; var7++) {
         alp[var7] = alp[var7] + alb[var7];
         alq[var7] = Math.max(alq[var7], alb[var7]);
         alb[var7] = 0;
      }
   }

   public static void WardrobeItem(int var0) {
      if (enabled) {
         akT = var0;
         akU = 0;
      }
   }

   public static void Animation(int var0, long var1) {
      if (var1 != 0L && enabled) {
         akZ[var0] = akZ[var0] + (System.nanoTime() - var1);
         ala[var0] = true;
      }
   }

   private static void II1Il11l111II11IIl(WProf.II1Il11l111II11IIl var0) {
      for (int var1 = 0; var1 < var0.alx; var1++) {
         int var2 = var0.alv[var1];
         if (var2 >= 0) {
            long var3 = GL33.glGetQueryObjecti64(var0.alr[var0.alu[var1]], 34918);
            long var5 = GL33.glGetQueryObjecti64(var0.alr[var2], 34918);
            int var7 = var0.alt[var1];
            long var8 = Math.max(0L, var5 - var3);
            alc[var7] = alc[var7] + var8;
            ald[var7] = true;
            int var10 = akH[var7];
            if (var10 >= 0) {
               alc[var10] = alc[var10] + var8;
               ald[var10] = true;
            }
         }
      }

      alg++;

      for (int var11 = 0; var11 < 28; var11++) {
         if (ald[var11]) {
            long var12 = alc[var11];
            alm[var11] = alm[var11] + var12;
            aln[var11] = Math.max(aln[var11], var12);
            alo[var11]++;
            alc[var11] = 0L;
            ald[var11] = false;
         }
      }
   }

   public static void setEnabled(boolean var0) {
      if (__avt == 23070) {
         if (var0 != enabled) {
            enabled = var0;
            I1l1l1111I1ll1IIl1IIlIlI = true;
            akY = null;
            akT = -1;

            for (WProf.II1Il11l111II11IIl var4 : akX) {
               if (var4 != null) {
                  var4.Tg = false;
                  var4.alx = 0;
                  var4.als = 0;
               }
            }

            akc.info("[WPROF] {}", var0 ? "enabled" : "disabled");
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static int WardrobeShotsManager(int var0) {
      if (enabled && akY != null) {
         WProf.II1Il11l111II11IIl var1 = akY;
         int var2 = var1.I1l1IIl1lIl1IllI111I1Il1();
         int var3 = var1.ll1llll11I1();
         var1.alt[var2] = var0;
         var1.alu[var2] = var3;
         var1.alv[var2] = -1;
         GL33.glQueryCounter(var1.alr[var3], 36392);
         var1.alw[var2] = System.nanoTime();
         return slot << 20 | var2;
      } else {
         return -1;
      }
   }

   public static void I11lII111IIIlIlIlIl() {
      if (enabled) {
         long var0 = System.nanoTime();
         if (lastFrame != 0L && var0 - lastFrame > 1000000000L) {
            I1l1l1111I1ll1IIl1IIlIlI = true;
         }

         if (I1l1l1111I1ll1IIl1IIlIlI) {
            I1l1l1111I1ll1IIl1IIlIlI = false;
            IIIlIIllI1I1lI111I11lIl1lIIl(var0);
            lastFrame = 0L;
            Arrays.fill(akZ, 0L);
            Arrays.fill(ala, false);
            Arrays.fill(alb, 0);
         } else if (lastFrame != 0L) {
            IllllI1lIIIIl1I1lll111(var0 - lastFrame);
         }

         lastFrame = var0;
         if (akY != null) {
            akY.Tg = akY.alx > 0;
         }

         ll11I11llIl1IllIlIlI1I11I1llI();
         slot = (slot + 1) % 6;
         WProf.II1Il11l111II11IIl var2 = akX[slot];
         if (var2 == null) {
            var2 = new WProf.II1Il11l111II11IIl();
            akX[slot] = var2;
         }

         if (var2.Tg) {
            alh++;
            var2.Tg = false;
         }

         var2.alx = 0;
         var2.als = 0;
         akY = var2;
         if (var0 - Il1IIIlll1IIl1l1I11Ill11lI >= 3000000000L) {
            I1IIIIl1lIIlI1Il1lIl1lIII1lI(var0);
            IIIlIIllI1I1lI111I11lIl1lIIl(var0);
         }
      }
   }

   public static long lll1ll11III1() {
      if (__avt == 23070) {
         return enabled ? System.nanoTime() : 0L;
      } else {
         throw new IllegalStateException();
      }
   }

   private static void IIIlIIllI1I1lI111I11lIl1lIIl(long var0) {
      Il1IIIlll1IIl1l1I11Ill11lI = var0;
      Il1I1lll1Il11IIl1 = 0;
      ale = 0L;
      alf = 0L;
      alg = 0;
      alh = 0;
      ali = 0;
      Arrays.fill(alj, 0L);
      Arrays.fill(alk, 0L);
      Arrays.fill(all, 0);
      Arrays.fill(alm, 0L);
      Arrays.fill(aln, 0L);
      Arrays.fill(alo, 0);
      Arrays.fill(alp, 0L);
      Arrays.fill(alq, 0);
   }

   private static void ll11I11llIl1IllIlIlI1I11I1llI() {
      for (int var0 = 1; var0 <= 6; var0++) {
         int var1 = (slot + var0 + 6) % 6;
         WProf.II1Il11l111II11IIl var2 = akX[var1];
         if (var2 != null && var2.Tg) {
            int var3 = var2.alr[var2.als - 1];
            if (GL15.glGetQueryObjecti(var3, 34919) == 0) {
               return;
            }

            ali = ali + (slot - var1 + 6) % 6 + 1;
            II1Il11l111II11IIl(var2);
            var2.Tg = false;
         }
      }
   }

   public static Runnable Illll1l1l1Il(Runnable var0) {
      if (enabled && akT >= 0) {
         int var1 = akR[akT] + Math.min(akU, akS[akT] - 1);
         akU++;
         return () -> {
            int var2 = WardrobeShotsManager(var1);
            var0.run();
            lI1lIl1I111II1l1II(var2);
         };
      } else {
         return var0;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void I1IIIIl1lIIlI1Il1lIl1lIII1lI(long var0) {
      if (Il1I1lll1Il11IIl1 != 0) {
         MinecraftClient var2 = MinecraftClient.getInstance();
         Framebuffer var3 = var2.getFramebuffer();
         String var4 = var3 != null ? var3.textureWidth + "x" + var3.textureHeight : "?";
         double var5 = IIIl1l1l1lI11II(ale) / Il1I1lll1Il11IIl1;
         double var7 = 0.0;
         double var9 = 0.0;

         for (int var11 = 0; var11 < 28; var11++) {
            if (akI[var11]) {
               if (alg > 0) {
                  var7 += IIIl1l1l1lI11II(alm[var11]) / alg;
               }

               var9 += IIIl1l1l1lI11II(alj[var11]) / Il1I1lll1Il11IIl1;
            }
         }

         akc.info(
            String.format(
               Locale.ROOT,
               "[WPROF] ==== %.1fs | frames %range | frame avg %.3f ms (%.0f fps) max %.3f | res=%s | gpu frames %range lag %.1f dropped %range | weather total/frame: gpu %.3f ms, cpu %.3f ms",
               IIIl1l1l1lI11II(var0 - Il1IIIlll1IIl1l1I11Ill11lI) / 1000.0,
               Il1I1lll1Il11IIl1,
               var5,
               var5 > 0.0 ? 1000.0 / var5 : 0.0,
               IIIl1l1l1lI11II(alf),
               var4,
               alg,
               alg > 0 ? (double)ali / alg : 0.0,
               alh,
               var7,
               var9
            )
         );

         for (int var13 = 0; var13 < 28; var13++) {
            if (all[var13] != 0 || alo[var13] != 0) {
               StringBuilder var12 = new StringBuilder(128);
               var12.append("[WPROF] ").append(String.format(Locale.ROOT, "%-18s", akG[var13]));
               if (alo[var13] > 0) {
                  var12.append(String.format(Locale.ROOT, " gpu avg %7.3f max %7.3f", IIIl1l1l1lI11II(alm[var13]) / alo[var13], IIIl1l1l1lI11II(aln[var13])));
               } else {
                  var12.append("                              ");
               }

               if (all[var13] > 0) {
                  var12.append(String.format(Locale.ROOT, " | cpu avg %7.3f max %7.3f", IIIl1l1l1lI11II(alj[var13]) / all[var13], IIIl1l1l1lI11II(alk[var13])));
               }

               var12.append(String.format(Locale.ROOT, " | n %range/%range", Math.max(all[var13], alo[var13]), Il1I1lll1Il11IIl1));
               akc.info(var12.toString());
            }
         }

         for (int var14 = 0; var14 < 3; var14++) {
            if (alp[var14] != 0L) {
               akc.info(
                  String.format(
                     Locale.ROOT, "[WPROF] %-18s avg %.3f/frame max %range total %range", akN[var14], (double)alp[var14] / Il1I1lll1Il11IIl1, alq[var14], alp[var14]
                  )
               );
            }
         }
      }
   }

   static {
      Arrays.fill(akH, -1);
      akH[2] = 1;
      akH[3] = 1;
      akH[5] = 4;
      akH[6] = 4;

      for (int var0 = 8; var0 <= 12; var0++) {
         akH[var0] = 7;
      }

      akI[0] = true;
      akI[1] = true;
      akI[4] = true;
      akI[7] = true;
      akI[13] = true;
      akI[25] = true;
      akI[26] = true;
      akI[27] = true;
      akN = new String[]{"snow.gridRebuilds", "snow.meshRebuilds", "snow.uploads"};
      akR = new int[]{2, 5, 8};
      akS = new int[]{2, 2, 5};
      akT = -1;
      akX = new WProf.II1Il11l111II11IIl[6];
      slot = -1;
      I1l1l1111I1ll1IIl1IIlIlI = true;
      akZ = new long[28];
      ala = new boolean[28];
      alb = new int[3];
      alc = new long[28];
      ald = new boolean[28];
      alj = new long[28];
      alk = new long[28];
      all = new int[28];
      alm = new long[28];
      aln = new long[28];
      alo = new int[28];
      alp = new long[3];
      alq = new int[3];
   }

   public static void lI1lIl1I111II1l1II(int var0) {
      if (var0 >= 0 && enabled && akY != null) {
         WProf.II1Il11l111II11IIl var1 = akY;
         int var2 = var0 & 1048575;
         if (var0 >>> 20 == slot && var2 < var1.alx) {
            long var3 = System.nanoTime();
            int var5 = var1.alt[var2];
            akZ[var5] = akZ[var5] + (var3 - var1.alw[var2]);
            ala[var5] = true;
            int var6 = var1.ll1llll11I1();
            var1.alv[var2] = var6;
            GL33.glQueryCounter(var1.alr[var6], 36392);
         }
      }
   }

   private WProf() {
   }

   public static final class II1Il11l111II11IIl {
      int[] alr = new int[0];
      int als;
      int[] alt = new int[32];
      int[] alu = new int[32];
      int[] alv = new int[32];
      long[] alw = new long[32];
      int alx;
      boolean Tg;
      private static final int __avt = 23070;

      int ll1llll11I1() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         if (this.als == this.alr.length) {
            int[] var1 = Arrays.copyOf(this.alr, Math.max(16, this.alr.length * 2));

            for (int var2 = this.alr.length; var2 < var1.length; var2++) {
               var1[var2] = GL15.glGenQueries();
            }

            this.alr = var1;
         }

         return this.als++;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      int I1l1IIl1lIl1IllI111I1Il1() {
         if (__avt == 23070) {
            if (this.alx == this.alt.length) {
               int var1 = this.alx * 2;
               this.alt = Arrays.copyOf(this.alt, var1);
               this.alu = Arrays.copyOf(this.alu, var1);
               this.alv = Arrays.copyOf(this.alv, var1);
               this.alw = Arrays.copyOf(this.alw, var1);
            }

            return this.alx++;
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
