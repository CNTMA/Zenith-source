package org.zenith;

import lombok.Generated;

public class Animation {
   private long duration;
   private float value;
   private Ill111IlI11l lIllI1IlIlIlII1I1;
   private long startTime;
   private float ll1IlIIl1l1lI11lI111l;
   private float lII1llllIIIl111IllIlI;
   private boolean done;
   private boolean lIlII1lIlIllI1lIIl1IIIIll1l;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public long getDuration() {
      return this.duration;
   }

   @Generated
   public void lIIl11l111lIIl1ll(float var1) {
      this.lII1llllIIIl111IllIlI = var1;
   }

   public void IllI1l1l1(float var1) {
      if (var1 != this.lII1llllIIIl111IllIlI) {
         this.ll1IlIIl1l1lI11lI111l = this.value;
         this.lII1llllIIIl111IllIlI = var1;
         this.startTime = System.currentTimeMillis();
         this.done = false;
      }
   }

   public void reset(float var1) {
      this.value = var1;
      this.ll1IlIIl1l1lI11lI111l = var1;
      this.lII1llllIIIl111IllIlI = var1;
      this.done = true;
   }

   @Generated
   public float ll1lI11I11l1Il1II() {
      return this.lII1llllIIIl111IllIlI;
   }

   @Generated
   public void setDone(boolean var1) {
      this.done = var1;
   }

   @Generated
   public boolean I1Il11lI11lIIll1l() {
      return this.lIlII1lIlIllI1lIIl1IIIIll1l;
   }

   public Animation(long var1, float var3, Ill111IlI11l var4) {
      this.duration = var1;
      this.lIllI1IlIlIlII1I1 = var4;
      this.value = var3;
      this.ll1IlIIl1l1lI11lI111l = var3;
      this.lII1llllIIIl111IllIlI = var3;
      this.done = true;
   }

   public void l1I1IlllIlI(float var1) {
      this.value = var1;
      this.ll1IlIIl1l1lI11lI111l = var1;
      this.lII1llllIIIl111IllIlI = var1;
      this.done = true;
   }

   @Generated
   public void l1I1IlllIlI(boolean var1) {
      this.lIlII1lIlIllI1lIIl1IIIIll1l = var1;
   }

   @Generated
   public float lIllll1l1II1Il1Il() {
      return this.ll1IlIIl1l1lI11lI111l;
   }

   @Generated
   public void II1Il11l111II11IIl(Ill111IlI11l var1) {
      this.lIllI1IlIlIlII1I1 = var1;
   }

   public float II1Il11l111II11IIl(float var1) {
      if (__avt == 23070) {
         long var2 = System.currentTimeMillis();
         if (var1 != this.lII1llllIIIl111IllIlI) {
            this.ll1IlIIl1l1lI11lI111l = this.value;
            this.lII1llllIIIl111IllIlI = var1;
            this.startTime = var2;
            this.done = false;
         }

         long var4 = var2 - this.startTime;
         if (var4 >= this.duration) {
            this.value = this.lII1llllIIIl111IllIlI;
            this.done = true;
            return this.value;
         } else {
            float var6 = (float)var4 / (float)this.duration;
            float var7 = this.lIllI1IlIlIlII1I1.ease(var6, 0.0F, 1.0F, 1.0F);
            this.value = this.ll1IlIIl1l1lI11lI111l + (this.lII1llllIIIl111IllIlI - this.ll1IlIIl1l1lI11lI111l) * var7;
            return this.value;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public long getStartTime() {
      return this.startTime;
   }

   @Generated
   public Ill111IlI11l lIllllII11IIIll11I() {
      return this.lIllI1IlIlIlII1I1;
   }

   @Generated
   public float I1IlII1l1l1lll() {
      return this.value;
   }

   public void update(boolean var1) {
   }

   @Generated
   public boolean isDone() {
      return this.done;
   }

   @Generated
   public void l1lll11l1l(long var1) {
      this.startTime = var1;
   }

   public float update() {
      return this.II1Il11l111II11IIl(this.lII1llllIIIl111IllIlI);
   }

   public Animation(long var1, Ill111IlI11l var3) {
      this(var1, 0.0F, var3);
   }

   public void II1Il11l111II11IIl(boolean var1) {
      if (__avt == 23070) {
         this.II1Il11l111II11IIl(var1 ? 1.0F : 0.0F);
      } else {
         throw new IllegalStateException();
      }
   }

   public void reset() {
      this.reset(0.0F);
   }

   @Generated
   public void l1lll11l1l(float var1) {
      this.ll1IlIIl1l1lI11lI111l = var1;
   }

   @Generated
   public void IllI1l1l1(long var1) {
      this.duration = var1;
   }
}
