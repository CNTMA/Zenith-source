package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.SplittableRandom;

public final class I1I1lI111lII1 implements IIIlIl1l1IlIl {
   public static final I1I1lI111lII1 ChatReceiveEvent = new I1I1lI111lII1();
   public static final String PacketEvent = "neuro_clicks.json";
   public static final List<String> l111IlI1IIIl11I1II1l1l = List.of("strong", "early", "exact", "relaxed");
   private static final int lIllI1llllIII1 = 72000;
   private final Map<String, I1I1lI111lII1.II1Il11l111II11IIl> lll111IIIlI1Il1l1Ill1Il1l = new HashMap<>();
   private int lIll1l111l1l11II11I1II11II1;
   private int IllIII11lll1lIl11I;
   private double[] llIll1lIlIIlIlII;
   private double[] CosmeticsCatalog;
   private double[] I1lllIIlIlll;
   private double[] IIIIlIllI1111I1lIl;
   private double III1lII1lI1llIlllIl11lI1I1I1l1;
   private double lII1l1l11IllII1lIllIIlIlIIl111;
   private volatile boolean loaded;
   private String status = "не загружался";
   private final SplittableRandom l11I11IIlIlI = new SplittableRandom();
   private int HookManager = Integer.MIN_VALUE;
   private int IIl1111llIIIl1lII1lIlI;
   private int llI11Il1II1ll1I1IIIII11 = -1073741824;
   private float IllllI1lIIIIl1I1lll111 = 1.0F;
   private boolean IIIlIIllI1I1lI111I11lIl1lIIl = true;
   private int I1IIIIl1lIIlI1Il1lIl1lIII1lI;
   private double IIIl1l1l1lI11II;
   private int lI1llIl1lllIl111Il11l;
   private int ll1111II11lIlIlI1l1ll1l11II1 = -1;
   private int Il1ll1Il1I1IlII1 = -1;
   private static final int ll1I1I1Il1l111l1I11Ill11I11l1 = 16;
   private int ll1II11l1lI1llI = Integer.MIN_VALUE;
   private boolean l11I1l1l11l111IIl1;
   private int Il1II1lIlll11II1111II1 = Integer.MIN_VALUE;
   private int I1l11l1lI1l1I = Integer.MAX_VALUE;
   private int lIl1lIll1IllIllllIl = Integer.MIN_VALUE;
   private int I1I1l111lI = Integer.MAX_VALUE;
   private int I1I1lIllIllll11 = Integer.MIN_VALUE;
   private boolean lII1lll1l1lI1II1IIIllII;
   private BufferedWriter I111II1l11;
   private int l1Illl1lllllll1l1l1l1IlI11l1;
   private static final int __avt = __aetherealVaultGate();

   public void I111lIlIIll1III1IIII1() {
      if (GC.player != null) {
         int var1 = GC.player.age;
         if (var1 != this.HookManager) {
            if (var1 != this.HookManager + 1) {
               this.llI11Il1II1ll1I1IIIII11 = var1 - 100;
               this.IIIlIIllI1I1lI111I11lIl1lIIl = GC.player.isOnGround();
               this.I1IIIIl1lIIlI1Il1lIl1lIII1lI = var1 - 1;
               this.IIIl1l1l1lI11II = GC.player.getY();
               this.lI1llIl1lllIl111Il11l = var1 - 1;
               this.ll1111II11lIlIlI1l1ll1l11II1 = -1;
            }

            this.HookManager = var1;
            this.IIl1111llIIIl1lII1lIlI = var1;
            float var2 = GC.player.getAttackCooldownProgress(0.0F);
            if (var2 < this.IllllI1lIIIIl1I1lll111 - 1.0E-4F) {
               this.llI11Il1II1ll1I1IIIII11 = var1 - 1;
               this.Il1ll1Il1I1IlII1 = -1;
            }

            this.IllllI1lIIIIl1I1lll111 = var2;
            int var3 = var1 - 1;
            double var4 = GC.player.getY();
            this.IIIlIIllI1I1lI111I11lIl1lIIl = GC.player.isOnGround();
            if (this.IIIlIIllI1I1lI111I11lIl1lIIl) {
               this.I1IIIIl1lIIlI1Il1lIl1lIII1lI = var3;
               this.IIIl1l1l1lI11II = var4;
               this.lI1llIl1lllIl111Il11l = var3;
               this.ll1111II11lIlIlI1l1ll1l11II1 = -1;
            } else if (var4 > this.IIIl1l1l1lI11II) {
               this.IIIl1l1l1lI11II = var4;
               this.lI1llIl1lllIl111Il11l = var3;
            }
         }
      }
   }

   public int lllll1l1IlIIIIIIIlIlII11() {
      return this.IIIlIIllI1I1lI111I11lIl1lIIl ? 0 : this.IIl1111llIIIl1lII1lIlI - 1 - this.lI1llIl1lllIl111Il11l;
   }

   private static double[] l1I1IlllIlI(JsonArray var0) {
      double[] var1 = new double[var0.size()];
      int var2 = 0;

      for (JsonElement var4 : var0) {
         var1[var2++] = var4.getAsDouble();
      }

      return var1;
   }

   public boolean II1Il11l111II11IIl(boolean var1, String var2, int var3) {
      I1I1lI111lII1.II1Il11l111II11IIl var4 = this.lll111IIIlI1Il1l1Ill1Il1l.get(var2);
      if (var4 == null) {
         return false;
      } else {
         return var1 ? GC.player.getAttackCooldownProgress(0.5F + var3) > 0.9F : this.IllIl11l111Il11IlI1Il() + var3 >= var4.II1lllIl11I1;
      }
   }

   private int II1Il11l111II11IIl(double[] var1) {
      double var2 = this.l11I11IIlIlI.nextDouble();
      double var4 = 0.0;

      for (int var6 = 0; var6 < var1.length; var6++) {
         var4 += var1[var6];
         if (var2 < var4) {
            return var6;
         }
      }

      return var1.length - 1;
   }

   public boolean II1Il11l111II11IIl(boolean var1, String var2) {
      if (this.ll1II11l1lI1llI == this.IIl1111llIIIl1lII1lIlI) {
         return this.l11I1l1l11l111IIl1;
      }

      this.ll1II11l1lI1llI = this.IIl1111llIIIl1lII1lIlI;
      I1I1lI111lII1.II1Il11l111II11IIl var3 = this.lll111IIIlI1Il1l1Ill1Il1l.get(var2);
      if (var3 == null) {
         return this.l11I1l1l11l111IIl1 = false;
      }

      int var4 = this.IllIl11l111Il11IlI1Il();
      if (var1) {
         int var5 = this.lllll1l1IlIIIIIIIlIlII11();
         if (var5 < 1) {
            return this.l11I1l1l11l111IIl1 = false;
         }

         if (this.ll1111II11lIlIlI1l1ll1l11II1 < 0) {
            int var6 = Math.max(1, Math.min(this.IllIII11lll1lIl11I, var4 - var5));
            this.ll1111II11lIlIlI1l1ll1l11II1 = 1 + this.II1Il11l111II11IIl(var3.IIlI1IIllllIIIl[var6 - 1]);
         }

         return this.l11I1l1l11l111IIl1 = var5 >= this.ll1111II11lIlIlI1l1ll1l11II1;
      } else {
         if (this.Il1ll1Il1I1IlII1 < 0) {
            this.Il1ll1Il1I1IlII1 = var3.II1lllIl11I1 + this.II1Il11l111II11IIl(var3.lllIIlI1l1II11I1lII1);
         }

         return this.l11I1l1l11l111IIl1 = var4 >= this.Il1ll1Il1I1IlII1;
      }
   }

   public int IllIl11l111Il11IlI1Il() {
      return this.IIl1111llIIIl1lII1lIlI - this.llI11Il1II1ll1I1IIIII11;
   }

   public String l1II1IlIlIlIlI11I1() {
      if (__avt == 23070) {
         return this.status;
      } else {
         throw new IllegalStateException();
      }
   }

   public void reset() {
      this.HookManager = Integer.MIN_VALUE;
      this.ll1111II11lIlIlI1l1ll1l11II1 = -1;
      this.Il1ll1Il1I1IlII1 = -1;
      this.ll1II11l1lI1llI = Integer.MIN_VALUE;
      this.Il1II1lIlll11II1111II1 = Integer.MIN_VALUE;
      this.I1l11l1lI1l1I = Integer.MAX_VALUE;
      this.lIl1lIll1IllIllllIl = Integer.MIN_VALUE;
      this.I1I1l111lI = Integer.MAX_VALUE;
      this.I1I1lIllIllll11 = Integer.MIN_VALUE;
      this.lII1lll1l1lI1II1IIIllII = false;
      this.IllllI1lIIIIl1I1lll111 = 1.0F;
   }

   private I1I1lI111lII1() {
   }

   public synchronized boolean IlllI1l1llII1II1II1llllII1I1l() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (this.loaded) {
         return true;
      }

      try (InputStream var1 = this.KeyEvent()) {
         JsonObject var2 = JsonParser.parseReader(new InputStreamReader(var1, StandardCharsets.UTF_8)).getAsJsonObject();
         if (!"neurotest-clicks-v1".equals(var2.get("format").getAsString())) {
            throw new IOException("формат " + var2.get("format").getAsString());
         }

         JsonObject var3 = var2.getAsJsonObject("profiles");

         for (String var5 : l111IlI1IIIl11I1II1l1l) {
            JsonObject var6 = var3.getAsJsonObject(var5);
            I1I1lI111lII1.II1Il11l111II11IIl var7 = new I1I1lI111lII1.II1Il11l111II11IIl();
            JsonObject var8 = var6.getAsJsonObject("crit");
            this.lIll1l111l1l11II11I1II11II1 = var8.get("f_max").getAsInt();
            this.IllIII11lll1lIl11I = var8.get("da_max").getAsInt();
            var7.IIlI1IIllllIIIl = II1Il11l111II11IIl(var8.getAsJsonArray("p"));
            JsonObject var9 = var6.getAsJsonObject("ground");
            var7.II1lllIl11I1 = var9.get("d_min").getAsInt();
            var7.l1ll111IIIl = var9.get("d_max").getAsInt();
            var7.IlII1lIIlllIlll11IIl11lIl1ll = l1I1IlllIlI(var9.getAsJsonArray("h"));
            if (var7.IIlI1IIllllIIIl.length != this.IllIII11lll1lIl11I
               || var7.IIlI1IIllllIIIl[0].length != this.lIll1l111l1l11II11I1II11II1
               || var7.IlII1lIIlllIlll11IIl11lIl1ll.length != var7.l1ll111IIIl - var7.II1lllIl11I1 + 1) {
               throw new IOException("размеры таблиц профиля " + var5);
            }

            int var10 = Math.min(16, var7.l1ll111IIIl) - var7.II1lllIl11I1 + 1;
            var7.lllIIlI1l1II11I1lII1 = new double[var10];
            double var11 = 1.0;
            double var13 = 0.0;

            for (int var15 = 0; var15 < var10; var15++) {
               var7.lllIIlI1l1II11I1lII1[var15] = var11 * var7.IlII1lIIlllIlll11IIl11lIl1ll[var15];
               var11 *= 1.0 - var7.IlII1lIIlllIlll11IIl11lIl1ll[var15];
               var13 += var7.lllIIlI1l1II11I1lII1[var15];
            }

            for (int var21 = 0; var21 < var10; var21++) {
               var7.lllIIlI1l1II11I1lII1[var21] = var7.lllIIlI1l1II11I1lII1[var21] / var13;
            }

            this.lll111IIIlI1Il1l1Ill1Il1l.put(var5, var7);
         }

         JsonObject var19 = var2.getAsJsonObject("sprint");
         this.llIll1lIlIIlIlII = l1I1IlllIlI(var19.getAsJsonArray("release_after_takeoff"));
         this.CosmeticsCatalog = l1I1IlllIlI(var19.getAsJsonArray("repress_after_hit"));
         this.III1lII1lI1llIlllIl11lI1I1I1l1 = var19.get("hold_p").getAsDouble();
         JsonObject var20 = var19.getAsJsonObject("tap");
         this.lII1l1l11IllII1lIllIIlIlIIl111 = var20.get("p").getAsDouble();
         this.I1lllIIlIlll = l1I1IlllIlI(var20.getAsJsonArray("delay"));
         this.IIIIlIllI1111I1lIl = l1I1IlllIlI(var20.getAsJsonArray("dur"));
         this.loaded = true;
         this.status = "NeuroClicker загружен (neuro_clicks.json)";
      } catch (Exception var18) {
         this.status = "NeuroClicker НЕ загружен (neuro_clicks.json): " + var18.getMessage();
      }

      System.out.println(this.status);
      return this.loaded;
   }

   public boolean l1I1IlllIlI(boolean var1, boolean var2, boolean var3) {
      int var4 = GC.player.age;
      boolean var5 = !GC.player.isOnGround();
      if (!var5) {
         this.lII1lll1l1lI1II1IIIllII = false;
         this.lIl1lIll1IllIllllIl = Integer.MIN_VALUE;
         this.I1l11l1lI1l1I = Integer.MAX_VALUE;
         this.Il1II1lIlll11II1111II1 = Integer.MIN_VALUE;
         return var1 && (var4 < this.I1I1l111lI || var4 >= this.I1I1lIllIllll11);
      }

      if (this.Il1II1lIlll11II1111II1 != this.I1IIIIl1lIIlI1Il1lIl1lIII1lI) {
         this.Il1II1lIlll11II1111II1 = this.I1IIIIl1lIIlI1Il1lIl1lIII1lI;
         this.I1l11l1lI1l1I = var1 && var2 ? this.I1IIIIl1lIIlI1Il1lIl1lIII1lI + 1 + this.II1Il11l111II11IIl(this.llIll1lIlIIlIlII) : Integer.MAX_VALUE;
      }

      if (var4 < this.lIl1lIll1IllIllllIl) {
         return false;
      } else if (this.lII1lll1l1lI1II1IIIllII) {
         return false;
      } else if ((var4 >= this.I1l11l1lI1l1I || var3) && var2) {
         this.lII1lll1l1lI1II1IIIllII = true;
         return false;
      } else {
         return var1;
      }
   }

   public void II1Il11l111II11IIl(boolean var1, boolean var2, boolean var3) {
      int var4 = GC.player.age;
      if (!this.IIIlIIllI1I1lI111I11lIl1lIIl && this.lII1lll1l1lI1II1IIIllII) {
         int var5 = 1 + this.II1Il11l111II11IIl(this.CosmeticsCatalog);
         this.lIl1lIll1IllIllllIl = var5 >= this.CosmeticsCatalog.length ? Integer.MAX_VALUE : var4 + var5;
         this.I1l11l1lI1l1I = Integer.MAX_VALUE;
         this.lII1lll1l1lI1II1IIIllII = false;
      } else if (var3 && this.IIIlIIllI1I1lI111I11lIl1lIIl && var1 && var2 && this.l11I11IIlIlI.nextDouble() < this.lII1l1l11IllII1lIllIIlIlIIl111) {
         this.I1I1l111lI = var4 + this.II1Il11l111II11IIl(this.I1lllIIlIlll);
         this.I1I1lIllIllll11 = this.I1I1l111lI + 1 + this.II1Il11l111II11IIl(this.IIIIlIllI1111I1lIl);
      }
   }

   public void II1Il11l111II11IIl(boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      if (this.l1Illl1lllllll1l1l1l1IlI11l1 < 72000 && GC.player != null) {
         try {
            if (this.I111II1l11 == null) {
               this.I111II1l11 = Files.newBufferedWriter(
                  Path.of("neuro_clicks_log.csv"), StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND
               );
               this.I111II1l11.write("age,target,range,f,on_ground,y,cd,w_user,w_out,sprint,attack,f_star\n");
            }

            this.I111II1l11
               .write(
                  GC.player.age
                     + ","
                     + (var1 ? 1 : 0)
                     + ","
                     + this.IllIl11l111Il11IlI1Il()
                     + ","
                     + this.lllll1l1IlIIIIIIIlIlII11()
                     + ","
                     + (GC.player.isOnGround() ? 1 : 0)
                     + ","
                     + GC.player.getY()
                     + ","
                     + GC.player.getAttackCooldownProgress(0.5F)
                     + ","
                     + (var2 ? 1 : 0)
                     + ","
                     + (var3 ? 1 : 0)
                     + ","
                     + (var4 ? 1 : 0)
                     + ","
                     + (var5 ? 1 : 0)
                     + ","
                     + this.ll1111II11lIlIlI1l1ll1l11II1
                     + "\n"
               );
            if (++this.l1Illl1lllllll1l1l1l1IlI11l1 % 20 == 0) {
               this.I111II1l11.flush();
            }
         } catch (IOException var7) {
            this.l1Illl1lllllll1l1l1l1IlI11l1 = 72000;
         }
      }
   }

   private static double[][] II1Il11l111II11IIl(JsonArray var0) {
      double[][] var1 = new double[var0.size()][];

      for (int var2 = 0; var2 < var0.size(); var2++) {
         var1[var2] = l1I1IlllIlI(var0.get(var2).getAsJsonArray());
      }

      return var1;
   }

   private InputStream KeyEvent() throws IOException {
      for (Path var2 : List.of(Path.of("neuro_clicks.json"), Path.of("models", "neuro_clicks.json"), Path.of("..", "models", "neuro_clicks.json"))) {
         if (Files.isRegularFile(var2)) {
            return Files.newInputStream(var2);
         }
      }

      InputStream var3 = I1I1lI111lII1.class.getClassLoader().getResourceAsStream("models/neuro_clicks.json");
      if (var3 == null) {
         throw new IOException("neuro_clicks.json не найден ни рядом с клиентом, ни в jar");
      } else {
         return var3;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static final class II1Il11l111II11IIl {
      double[][] IIlI1IIllllIIIl;
      double[] IlII1lIIlllIlll11IIl11lIl1ll;
      double[] lllIIlI1l1II11I1lII1;
      int II1lllIl11I1;
      int l1ll111IIIl;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
