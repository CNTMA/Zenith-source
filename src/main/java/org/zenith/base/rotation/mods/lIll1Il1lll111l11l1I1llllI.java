package org.zenith.base.rotation.mods;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Random;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.I1l1I1II1ll1ll1111;
import org.zenith.Rotation;

public class lIll1Il1lll111l11l1I1llllI extends I1l1I1II1ll1ll1111 {
   private static final String ll1l11IlII = "motor_hand.json";
   private static final int llIlllIII1I1Il1Il1I1II111 = Integer.MIN_VALUE;
   private static MotorHand I1lII1I1Illl11Il1Il11lI1ll11ll;
   private static boolean IlIll1111I1l1I1lII1;
   private static String status = "не загружался";
   private final Random lIlIl1lIIll1l = new Random();
   private MotorHand.II1Il11l111II11IIl I1l1lIl1IlIllI;
   private int lll11l1ll11I1I11I1III1l1l111 = Integer.MIN_VALUE;
   private int II11Il1lI1l11I1I = Integer.MIN_VALUE;
   private Rotation lI11IlIIllI111I1lllIlIl1l111;
   private static final int __avt = __aetherealVaultGate();

   private static double l1IlI1lll() {
      double var0 = (Double)GC.options.getMouseSensitivity().getValue() * 0.6F + 0.2F;
      return var0 * var0 * var0 * 8.0 * 0.15;
   }

   public void reset() {
      this.I1l1lIl1IlIllI = null;
      this.lll11l1ll11I1I11I1III1l1l111 = Integer.MIN_VALUE;
      this.II11Il1lI1l11I1I = Integer.MIN_VALUE;
      this.lI11IlIIllI111I1lllIlIl1l111 = null;
   }

   public Rotation l1lll11l1l(Rotation var1) {
      Rotation var2 = Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII();
      MotorHand var3 = IlllllIIl1lIIl1lI();
      if (var3 != null && GC.player != null && var1 != null) {
         int var4 = GC.player.age;
         if (var4 == this.II11Il1lI1l11I1I && this.lI11IlIIllI111I1lllIlIl1l111 != null) {
            return this.lI11IlIIllI111I1lllIlIl1l111;
         }

         if (this.lll11l1ll11I1I11I1III1l1l111 != Integer.MIN_VALUE && var4 != this.lll11l1ll11I1I11I1III1l1l111 + 1) {
            this.reset();
         }

         this.lll11l1ll11I1I11I1III1l1l111 = var4;
         if (this.I1l1lIl1IlIllI == null) {
            this.I1l1lIl1IlIllI = var3.lII11IlIl1l1I1IIl11II1llI();
         }

         double var5 = l1IlI1lll();
         double[] var7 = var3.II1Il11l111II11IIl(
            this.I1l1lIl1IlIllI,
            new double[]{var1.I1lIlI1lI11I1lIIII(), var1.lIl11l1I1lllI1I1l()},
            new double[]{var2.I1lIlI1lI11I1lIIII(), var2.lIl11l1I1lllI1I1l()},
            var5,
            this.lIlIl1lIIll1l.nextDouble()
         );
         Rotation var8 = var2.IlII1lII1lIIIll((float)(var7[0] * var5), (float)(var7[1] * var5));
         this.II11Il1lI1l11I1I = var4;
         this.lI11IlIIllI111I1lllIlIl1l111 = var8;
         return var8;
      } else {
         this.reset();
         return var2;
      }
   }

   private static InputStream KeyEvent() throws IOException {
      if (__avt == 23070) {
         for (Path var1 : List.of(Path.of("motor_hand.json"), Path.of("models", "motor_hand.json"), Path.of("..", "models", "motor_hand.json"))) {
            if (Files.isRegularFile(var1)) {
               return Files.newInputStream(var1);
            }
         }

         InputStream var2 = lIll1Il1lll111l11l1I1llllI.class.getClassLoader().getResourceAsStream("models/motor_hand.json");
         if (var2 == null) {
            throw new IOException("motor_hand.json не найден ни рядом с клиентом, ни в jar");
         } else {
            return var2;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static synchronized MotorHand IlllllIIl1lIIl1lI() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (IlIll1111I1l1I1lII1) {
         return I1lII1I1Illl11Il1Il11lI1ll11ll;
      }

      IlIll1111I1l1I1lII1 = true;

      try (InputStream var0 = KeyEvent()) {
         I1lII1I1Illl11Il1Il11lI1ll11ll = MotorHand.Animation(var0);
         status = "MotorClaude (рука без модели) загружен. " + I1lII1I1Illl11Il1Il11lI1ll11ll.lIlIIII11llIllI1lIlIl;
      } catch (Exception var5) {
         I1lII1I1Illl11Il1Il11lI1ll11ll = null;
         status = "MotorClaude НЕ загружен: " + var5.getMessage();
      }

      System.out.println(status);
      if (GC != null && GC.player != null) {
         String var6 = status;
         GC.execute(() -> I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(var6));
      }

      return I1lII1I1Illl11Il1Il11lI1ll11ll;
   }

   public static String l1II1IlIlIlIlI11I1() {
      return status;
   }

   public boolean lll1I11l1111II111IlIlI1Il() {
      return IlllllIIl1lIIl1lI() != null;
   }
}
