package org.zenith;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.Generated;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.BALANCED, ignoreVirtualization = false)
public class lI1llIl1lllIl111Il11l {
   private final Map<String, IIIl1l1l1lI11II> llIlllI1l1lIllI1Il1l = new HashMap<>();
   private final List<String> ll1l1Il1II1II = new ArrayList<>();
   private IIIl1l1l1lI11II Il1Il1l1IlllIIl1;
   private String IlI1I11lll1II1lIIIIIIl;
   private static final int __avt = 23070;

   @Generated
   public String I1IIlI1l11IllIl() {
      return this.IlI1I11lll1II1lIIIIIIl;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private IIIl1l1l1lI11II IIlI1IIllllIIIl(String var1) {
      IIIl1l1l1lI11II var2 = this.llIlllI1l1lIllI1Il1l.get(var1);
      if (var2 != null) {
         return var2;
      }

      try (InputStream var3 = lI1llIl1lllIl111Il11l.class.getResourceAsStream("/assets/zenith/languages/" + var1 + ".language")) {
         if (var3 == null) {
            return null;
         }

         IIIl1l1l1lI11II var4 = new IIIl1l1l1lI11II(var1, var3);
         this.llIlllI1l1lIllI1Il1l.put(var1, var4);
         return var4;
      } catch (IOException var8) {
         var8.printStackTrace();
         return null;
      }
   }

   public List<String> IIl11Il1II() {
      return Collections.unmodifiableList(this.ll1l1Il1II1II);
   }

   public lI1llIl1lllIl111Il11l() {
      this.I111II1l11("ru");
      this.I111II1l11("en");
      this.I111II1l11("pl");
      this.I111II1l11("tr");
   }

   public void IIIlllllI1II1IIIll11I1() {
      this.lIll1Il1lll111l11l1I1llllI(false);
   }

   public String translate(String var1) {
      if (this.Il1Il1l1IlllIIl1 == null && this.IlI1I11lll1II1lIIIIIIl != null) {
         this.Il1Il1l1IlllIIl1 = this.IIlI1IIllllIIIl(this.IlI1I11lll1II1lIIIIIIl);
      }

      return this.Il1Il1l1IlllIIl1 == null ? var1 : this.Il1Il1l1IlllIIl1.lII1lll1l1lI1II1IIIllII(var1);
   }

   public void l1Illl1lllllll1l1l1l1IlI11l1(String var1) {
      if (__avt == 23070) {
         if (this.ll1l1Il1II1II.contains(var1)) {
            if (this.Il1Il1l1IlllIIl1 == null || !var1.equals(this.IlI1I11lll1II1lIIIIIIl)) {
               IIIl1l1l1lI11II var2 = this.IIlI1IIllllIIIl(var1);
               if (var2 != null) {
                  this.llIlllI1l1lIllI1Il1l.clear();
                  this.llIlllI1l1lIllI1Il1l.put(var1, var2);
                  this.Il1Il1l1IlllIIl1 = var2;
                  this.IlI1I11lll1II1lIIIIIIl = var1;
               } else if (this.IlI1I11lll1II1lIIIIIIl == null) {
                  this.IlI1I11lll1II1lIIIIIIl = var1;
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public void Illll1Il11Illl1Il1Ill1IlIIII() {
      this.lIll1Il1lll111l11l1I1llllI(true);
   }

   public String getLanguageName() {
      return this.IlI1I11lll1II1lIIIIIIl == null ? "ru" : this.IlI1I11lll1II1lIIIIIIl;
   }

   public void I111II1l11(String var1) {
      if (__avt == 23070) {
         if (!this.ll1l1Il1II1II.contains(var1)) {
            this.ll1l1Il1II1II.add(var1);
         }

         if (this.IlI1I11lll1II1lIIIIIIl == null) {
            this.l1Illl1lllllll1l1l1l1IlI11l1(var1);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public void lIll1Il1lll111l11l1I1llllI(boolean var1) {
      if (!this.ll1l1Il1II1II.isEmpty()) {
         int var2 = this.ll1l1Il1II1II.indexOf(this.IlI1I11lll1II1lIIIIIIl);
         if (var2 < 0) {
            var2 = 0;
         }

         int var3;
         if (var1) {
            var3 = (var2 + 1) % this.ll1l1Il1II1II.size();
         } else {
            var3 = (var2 - 1 + this.ll1l1Il1II1II.size()) % this.ll1l1Il1II1II.size();
         }

         this.l1Illl1lllllll1l1l1l1IlI11l1(this.ll1l1Il1II1II.get(var3));
      }
   }
}
