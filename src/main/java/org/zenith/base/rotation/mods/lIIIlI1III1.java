package org.zenith.base.rotation.mods;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.util.math.MathHelper;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.I1l1I1II1ll1ll1111;
import org.zenith.Rotation;

public class lIIIlI1III1 extends I1l1I1II1ll1ll1111 {
   public static final String II11111I1IlIIII1l1l1l = "motor_claude.json";
   public static final String l1lllI1llI1l = "motor_imitation.json";
   private static final int III1l1l11IIIl111lIl1Il = Integer.MIN_VALUE;
   private static final Map<String, MotorClaudeNet> l1IIlll11ll1II1IlII11IlI1 = new HashMap<>();
   private static final Map<String, String> lllIlIlIl1I11IIlIl1ll1Il1I1 = new HashMap<>();
   private final String l1llII11lIIIll11Ill111IlIl;
   private final Random l1IlIl11IIlII111I = new Random();
   private MotorClaudeNet.II1Il11l111II11IIl l11l11I111I1lIIl1;
   private double I11Il1lI11l1IlllIllIl1IIl;
   private double lIlII11Ill1ll1I1llllIllIlIl1;
   private double III1l1lllI1lI1I1l1l1II1 = 4.0;
   private static final double lll11IIl1lI1IlllI1ll1Il1 = 0.4;
   private int lll11l1ll11I1I11I1III1l1l111 = Integer.MIN_VALUE;
   private int II11Il1lI1l11I1I = Integer.MIN_VALUE;
   private Rotation lI11IlIIllI111I1lllIlIl1l111;
   private double l11lI1I11lIl = Double.NaN;
   private static final int __avt = __aetherealVaultGate();

   private MotorClaudeNet l1lII1I11() {
      if (__avt == 23070) {
         synchronized (l1IIlll11ll1II1IlII11IlI1) {
            if (lllIlIlIl1I11IIlIl1ll1Il1I1.containsKey(this.l1llII11lIIIll11Ill111IlIl)) {
               return l1IIlll11ll1II1IlII11IlI1.get(this.l1llII11lIIIll11Ill111IlIl);
            }

            MotorClaudeNet var2 = null;

            String var3;
            try (InputStream var4 = lIIIIIll1IIlIllIIl11IlllI1ll(this.l1llII11lIIIll11Ill111IlIl)) {
               var2 = MotorClaudeNet.MojangApi(var4);
               var3 = this.l1llII11lIIIll11Ill111IlIl + " загружен. " + var2.lIlIIII11llIllI1lIlIl;
            } catch (Exception var10) {
               var3 = this.l1llII11lIIIll11Ill111IlIl + " НЕ загружен: " + var10.getMessage();
            }

            l1IIlll11ll1II1IlII11IlI1.put(this.l1llII11lIIIll11Ill111IlIl, var2);
            lllIlIlIl1I11IIlIl1ll1Il1I1.put(this.l1llII11lIIIll11Ill111IlIl, var3);
            System.out.println(var3);
            if (GC != null && GC.player != null) {
               String var12 = var3;
               GC.execute(() -> I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(var12));
            }

            return var2;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static InputStream lIIIIIll1IIlIllIIl11IlllI1ll(String var0) throws IOException {
      if (__avt == 23070) {
         for (Path var2 : List.of(Path.of(var0), Path.of("models", var0), Path.of("..", "models", var0))) {
            if (Files.isRegularFile(var2)) {
               return Files.newInputStream(var2);
            }
         }

         InputStream var3 = lIIIlI1III1.class.getClassLoader().getResourceAsStream("models/" + var0);
         if (var3 == null) {
            throw new IOException(var0 + " не найден ни рядом с клиентом, ни в jar");
         } else {
            return var3;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public void UserSearchApi(double var1) {
      this.l11lI1I11lIl = var1;
   }

   public lIIIlI1III1(String var1) {
      this.l1llII11lIIIll11Ill111IlIl = var1;
   }

   public boolean lll1I11l1111II111IlIlI1Il() {
      return this.l1lII1I11() != null;
   }

   private static double l1IlI1lll() {
      double var0 = (Double)GC.options.getMouseSensitivity().getValue() * 0.6F + 0.2F;
      return var0 * var0 * var0 * 8.0 * 0.15;
   }

   public void reset() {
      this.l11l11I111I1lIIl1 = null;
      this.lll11l1ll11I1I11I1III1l1l111 = Integer.MIN_VALUE;
      this.II11Il1lI1l11I1I = Integer.MIN_VALUE;
      this.lI11IlIIllI111I1lllIlIl1l111 = null;
   }

   public Rotation l1lll11l1l(Rotation var1) {
      Rotation var2 = Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII();
      MotorClaudeNet var3 = this.l1lII1I11();
      if (var3 != null && GC.player != null && var1 != null) {
         int var4 = GC.player.age;
         if (var4 == this.II11Il1lI1l11I1I && this.lI11IlIIllI111I1lllIlIl1l111 != null) {
            return this.lI11IlIIllI111I1lllIlIl1l111;
         }

         if (this.lll11l1ll11I1I11I1III1l1l111 != Integer.MIN_VALUE && var4 != this.lll11l1ll11I1I11I1III1l1l111 + 1) {
            this.reset();
         }

         this.lll11l1ll11I1I11I1III1l1l111 = var4;
         double var5 = l1IlI1lll();
         double var7 = Math.log(Double.isNaN(this.l11lI1I11lIl) ? var3.ll1IlI1() : this.l11lI1I11lIl);
         if (this.l11l11I111I1lIIl1 == null) {
            this.l11l11I111I1lIIl1 = var3.l1111111llII1lI();
            this.I11Il1lI11l1IlllIllIl1IIl = var2.I1lIlI1lI11I1lIIII();
            this.lIlII11Ill1ll1I1llllIllIlIl1 = var2.lIl11l1I1lllI1I1l();
            double[] var9 = new double[]{0.0, 0.0};

            for (int var10 = 0; var10 < var3.I1l11IIl11IllIl11I11II11l1II1l(); var10++) {
               var3.II1Il11l111II11IIl(this.l11l11I111I1lIIl1, var9, var9, var2.lIl11l1I1lllI1I1l(), var5, var7, new double[var3.Il1I1IIIllIll1()], var9);
            }
         }

         double var21 = this.I11Il1lI11l1IlllIllIl1IIl;
         double var11 = this.lIlII11Ill1ll1I1llllIllIlIl1;
         if (this.III1l1lllI1lI1I1l1l1II1 > 0.0) {
            double var13 = MathHelper.wrapDegrees(var1.I1lIlI1lI11I1lIIII() - this.I11Il1lI11l1IlllIllIl1IIl);
            double var15 = var1.lIl11l1I1lllI1I1l() - this.lIlII11Ill1ll1I1llllIllIlIl1;
            double var17 = Math.sqrt(var13 * var13 + var15 * var15);
            double var19 = var17 < 1.0E-9 ? 0.0 : Math.min(1.0, Math.max(0.4, var17 / this.III1l1lllI1lI1I1l1l1II1) / var17);
            this.I11Il1lI11l1IlllIllIl1IIl += var13 * var19;
            this.lIlII11Ill1ll1I1llllIllIlIl1 += var15 * var19;
         } else {
            this.I11Il1lI11l1IlllIllIl1IIl = var1.I1lIlI1lI11I1lIIII();
            this.lIlII11Ill1ll1I1llllIllIlIl1 = var1.lIl11l1I1lllI1I1l();
         }

         double[] var22 = new double[]{
            MathHelper.wrapDegrees(this.I11Il1lI11l1IlllIllIl1IIl - var2.I1lIlI1lI11I1lIIII()), this.lIlII11Ill1ll1I1llllIllIlIl1 - var2.lIl11l1I1lllI1I1l()
         };
         double[] var14 = new double[]{MathHelper.wrapDegrees(this.I11Il1lI11l1IlllIllIl1IIl - var21), this.lIlII11Ill1ll1I1llllIllIlIl1 - var11};
         double[] var23 = new double[var3.Il1I1IIIllIll1()];

         for (int var16 = 0; var16 < var23.length; var16++) {
            var23[var16] = this.l1IlIl11IIlII111I.nextDouble();
         }

         MotorClaudeNet.l1I1IlllIlI var24 = var3.II1Il11l111II11IIl(this.l11l11I111I1lIIl1, var22, var14, var2.lIl11l1I1lllI1I1l(), var5, var7, var23, null);
         Rotation var25 = var2.IlII1lII1lIIIll((float)(var24.lIIIIIIll * var5), (float)(var24.l1l111I11II1II * var5));
         this.II11Il1lI1l11I1I = var4;
         this.lI11IlIIllI111I1lllIlIl1l111 = var25;
         return var25;
      } else {
         this.reset();
         return var2;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public String l1II1IlIlIlIlI11I1() {
      synchronized (l1IIlll11ll1II1IlII11IlI1) {
         return lllIlIlIl1I11IIlIl1ll1Il1I1.getOrDefault(this.l1llII11lIIIll11Ill111IlIl, "не загружался");
      }
   }

   public void FriendPreferences(double var1) {
      this.III1l1lllI1lI1I1l1l1II1 = var1;
   }

   public lIIIlI1III1() {
      this("motor_claude.json");
   }
}
