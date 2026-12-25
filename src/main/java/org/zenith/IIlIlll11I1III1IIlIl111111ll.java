package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;

public final class IIlIlll11I1III1IIlIl111111ll implements Globals {
   private static final long llIII11llIIl111Illl1IIIII = 5000L;
   private final CloudManager I1IllI11IIIllllI;
   private final CosmeticsLoader lIl11IllIlI1I1l;
   private final l1I1lI1I11 I11l1IIIllIl;
   private final IlI11lIIlIl1Il1I1lI ll1llIll1l1lllI1I1llI1II = new IlI11lIIlIl1Il1I1lI();
   private String I1IlllII1ll1;
   private String l11I1I11I1;
   private double lllllIIll1Ill11l1111l1l11;
   private double I1Ill1Il1I1lIlIIIl11llI;
   private double lII1IIIIllI1lIlIllllIIII1I;
   private float I1II1lIl1I1Il1;
   private float l111l1IllIlI1l1;
   private long IlI1Il111Il1I1I1I1lII;
   private float lIllllI1IlI1l11III1IIl = -1.0F;
   private float llIIlIllI1llI1l1 = -1.0F;
   private float IIIl1lllllIl1lIIIlI1lI = -1.0F;
   private int I111IIl1I111IIII = -1;
   private long ll1l111lI1IIll;
   private long lIlI1I1IlI1;
   private long IlIll1l111II1I;
   private int IllIlIII1I1IIIIll1ll = -1;
   private boolean l1II1lIIl1ll1l = true;
   private int IlIllII1I1I1l1lI111IIlI = -1;
   private String lllIl11lllllllIl1l1Il111lIIl = "";
   private long II1111lII1llllIl111Il1111;
   private static final long lIlll1lIIIlI11lI1IlllllIlII = 30000L;
   private int IIl1111llIIIl1lII1lIlI;
   private boolean lII111IlIl1l1l = true;
   private boolean I1l1lII1ll11II1lll11l1l1I;
   private static final int __avt = 23070;

   private void GownoRotationConfig() {
      if (__avt == 23070) {
         this.I1IlllII1ll1 = null;
         this.IlI1Il111Il1I1I1I1lII = 0L;
         this.lIllllI1IlI1l11III1IIl = -1.0F;
         this.ll1l111lI1IIll = 0L;
         this.lIlI1I1IlI1 = 0L;
         this.IlIll1l111II1I = 0L;
         this.IllIlIII1I1IIIIll1ll = -1;
         this.IlIllII1I1I1l1lI111IIlI = -1;
         this.lllIl11lllllllIl1l1Il111lIIl = "";
         this.II1111lII1llllIl111Il1111 = 0L;
         this.l1II1lIIl1ll1l = true;
      } else {
         throw new IllegalStateException();
      }
   }

   private void IllIl1lIll1llll11() {
      PlayerInventory var1 = GC.player.getInventory();
      int var2 = Math.min(var1.size(), 48);
      long var3 = 1469598103934665603L;

      for (int var5 = 0; var5 < var2; var5++) {
         ItemStack var6 = var1.getStack(var5);
         var3 = (var3 ^ (var6.isEmpty() ? 0 : System.identityHashCode(var6.getItem()))) * 1099511628211L;
         var3 = (var3 ^ var6.getCount()) * 1099511628211L;
         var3 = (var3 ^ var6.getDamage()) * 1099511628211L;
      }

      long var12 = System.currentTimeMillis();
      if (var3 != this.lIlI1I1IlI1 || var12 - this.IlIll1l111II1I >= 5000L) {
         this.lIlI1I1IlI1 = var3;
         this.IlIll1l111II1I = var12;
         ArrayList var7 = new ArrayList(var2);

         for (int var8 = 0; var8 < var2; var8++) {
            ItemStack var9 = var1.getStack(var8);
            var7.add(
               var9.isEmpty()
                  ? I111IIll11l.Animation.lI11l11111lI1lII
                  : new I111IIll11l.Animation(
                     Registries.ITEM.getId(var9.getItem()).toString(), Math.min(var9.getCount(), 255), Math.max(0, var9.getDamage())
                  )
            );
         }

         this.I1IllI11IIIllllI.l1lll11l1l(var7);
      }
   }

   private void GownoV2RotationConfig() {
      int var1 = this.I11l1IIIllIl.Il111IlI1lI1I1IIIl11lll11l1I.getIndex();
      if (var1 != this.IlIllII1I1I1l1lI111IIlI) {
         this.IlIllII1I1I1l1lI111IIlI = var1;
         this.l1II1lIIl1ll1l = true;
      }

      if (this.I11l1IIIllIl.IIIII1111111I11l1l1I1l1I1lI1l()) {
         if (this.l1II1lIIl1ll1l) {
            this.l1II1lIIl1ll1l = false;
            this.IllIlIII1I1IIIIll1ll = -1;
            this.I1IllI11IIIllllI.lIIl11l111lIIl1ll(List.of());
         }
      } else {
         int var2 = this.lIl11IllIlI1I1l.lIl1l1l1l1IIIlIl1lI11IlI11l();
         String var3 = GownoV3RotationConfig().I1llI1lIlI1Ill11I();
         String var4 = GownoV3RotationConfig().l11lIl1l1l();
         String var5 = GownoV4RotationConfig().IlIIlI11IllI11();
         float var6 = GownoV4RotationConfig().ll1lllllllII1Il1l1();
         String var7 = var3 + "|" + var4 + "|" + var5 + "|" + var6;
         if (this.l1II1lIIl1ll1l || var2 != this.IllIlIII1I1IIIIll1ll || !var7.equals(this.lllIl11lllllllIl1l1Il111lIIl)) {
            Set var8 = this.lIl11IllIlI1I1l.l1l1IIlI11l11I1l1l();
            if (!var8.isEmpty() && !this.lIl11IllIlI1I1l.ModeSetting()) {
               long var9 = System.currentTimeMillis();
               if (this.II1111lII1llllIl111Il1111 == 0L) {
                  this.II1111lII1llllIl111Il1111 = var9;
               }

               if (var9 - this.II1111lII1llllIl111Il1111 < 30000L) {
                  return;
               }
            } else {
               this.II1111lII1llllIl111Il1111 = 0L;
            }

            this.l1II1lIIl1ll1l = false;
            this.IllIlIII1I1IIIIll1ll = var2;
            this.lllIl11lllllllIl1l1Il111lIIl = var7;
            int var14 = this.I11l1IIIllIl.ListSetting.IIlI1l1l1Il1();
            ArrayList var10 = new ArrayList(var8.size() + 3);
            var10.addAll(IllIII11lll1lIl11I.II1Il11l111II11IIl(var3, var4, var5, var6));

            for (String var12 : var8) {
               I1II1Il1I1ll11Il1I1llI11 var13 = this.lIl11IllIlI1I1l.I1II11IlIl1Il1II(var12);
               if (var13 != null && var13.I1ll1lllIII11l1().lIl1lllI1IlIl11lI1llllIll() && var12.length() <= 40) {
                  var10.add(new I111IIll11l.IllI1l1l1(var12, var13.I1ll1lllIII11l1().ordinal(), var14));
               }
            }

            this.I1IllI11IIIllllI.lIIl11l111lIIl1ll(var10);
         }
      }
   }

   @EventTarget
   private void onTick(ClientTickEvent var1) {
      if (this.I1IllI11IIIllllI.RenderScreenEvent()) {
         boolean var2 = this.I11l1IIIllIl.KeybindSetting.isEnabled();
         if (var2 != this.lII111IlIl1l1l) {
            this.lII111IlIl1l1l = var2;
            this.I1IlllII1ll1 = null;
            this.IlI1Il111Il1I1I1I1lII = 0L;
         }

         if (++this.IIl1111llIIIl1lII1lIlI % 20 == 0 || this.I1IlllII1ll1 == null) {
            String var3 = this.I11l1IIIllIl.Il1Ill11IllII1.isEnabled() ? this.I1IllI11IIIllllI.IllllI1lIIIIl1I1lll111() : "";
            String var4 = this.I11l1IIIllIl.Il1Ill11IllII1.isEnabled() && var2 ? this.I1IllI11IIIllllI.IIIlIIllI1I1lI111I11lIl1lIIl() : "";
            if (!var3.equals(this.I1IlllII1ll1) || !var4.equals(this.l11I1I11I1)) {
               this.I1IlllII1ll1 = var3;
               this.l11I1I11I1 = var4;
               this.I1IllI11IIIllllI.l1IIl11lI(var3, var4);
            }
         }

         this.GownoV2RotationConfig();
      }
   }

   private void HandRotationConfig() {
      double var1 = GC.player.getX();
      double var3 = GC.player.getY();
      double var5 = GC.player.getZ();
      float var7 = GC.player.getYaw();
      float var8 = GC.player.getPitch();
      long var9 = System.currentTimeMillis();
      double var11 = var1 - this.lllllIIll1Ill11l1111l1l11;
      double var13 = var3 - this.I1Ill1Il1I1lIlIIIl11llI;
      double var15 = var5 - this.lII1IIIIllI1lIlIllllIIII1I;
      boolean var17 = var11 * var11 + var13 * var13 + var15 * var15 > 4.0E-4
         || Math.abs(var7 - this.I1II1lIl1I1Il1) > 0.5F
         || Math.abs(var8 - this.l111l1IllIlI1l1) > 0.5F;
      if (var17 || var9 - this.IlI1Il111Il1I1I1I1lII >= 2000L) {
         this.lllllIIll1Ill11l1111l1l11 = var1;
         this.I1Ill1Il1I1lIlIIIl11llI = var3;
         this.lII1IIIIllI1lIlIllllIIII1I = var5;
         this.I1II1lIl1I1Il1 = var7;
         this.l111l1IllIlI1l1 = var8;
         this.IlI1Il111Il1I1I1I1lII = var9;
         this.I1IllI11IIIllllI.II1Il11l111II11IIl(var1, var3, var5, var7, var8);
      }
   }

   public IIlIlll11I1III1IIlIl111111ll(CloudManager var1, CosmeticsLoader var2, l1I1lI1I11 var3) {
      this.I1IllI11IIIllllI = var1;
      this.lIl11IllIlI1I1l = var2;
      this.I11l1IIIllIl = var3;
      EventManager.register(this);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   private void II1Il11l111II11IIl(lI1II1ll1IIlI1l1lIl1 var1) {
      if (__avt == 23070) {
         if (var1.RenderScreenEvent()) {
            this.GownoRotationConfig();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void l11I1111l1I() {
      float var1 = GC.player.getHealth();
      float var2 = GC.player.getMaxHealth();
      float var3 = GC.player.getAbsorptionAmount();
      int var4 = GC.player.getHungerManager().getFoodLevel();
      long var5 = System.currentTimeMillis();
      boolean var7 = var1 == this.lIllllI1IlI1l11III1IIl
         && var2 == this.llIIlIllI1llI1l1
         && var3 == this.IIIl1lllllIl1lIIIlI1lI
         && var4 == this.I111IIl1I111IIII;
      if (!var7 || var5 - this.ll1l111lI1IIll >= 5000L) {
         if (this.ll1llIll1l1lllI1I1llI1II.IIIIlIllI1111I1lIl(50L) || !(this.lIllllI1IlI1l11III1IIl >= 0.0F)) {
            this.ll1llIll1l1lllI1I1llI1II.reset();
            this.lIllllI1IlI1l11III1IIl = var1;
            this.llIIlIllI1llI1l1 = var2;
            this.IIIl1lllllIl1lIIIlI1lI = var3;
            this.I111IIl1I111IIII = var4;
            this.ll1l111lI1IIll = var5;
            this.I1IllI11IIIllllI.II1Il11l111II11IIl(var1, var2, var3, var4);
         }
      }
   }

   private static llIll1lIlIIlIlII GownoV3RotationConfig() {
      return II1Il11l111II11IIl.l1I1IlllIlI().Ill111IlI11l();
   }

   private static lIl1lIll1IllIllllIl GownoV4RotationConfig() {
      return II1Il11l111II11IIl.l1I1IlllIlI().I1I1lI111lII1();
   }

   @EventTarget
   private void onUpdate(PlayerTickEvent var1) {
      if (this.I1IllI11IIIllllI.RenderScreenEvent() && GC.player != null) {
         if (this.I11l1IIIllIl.KeybindSetting.isEnabled()) {
            this.HandRotationConfig();
         }

         if (this.I11l1IIIllIl.ModeSetting.isEnabled()) {
            this.l11I1111l1I();
         }

         boolean var2 = this.I11l1IIIllIl.l1l1I1Ill1ll.isEnabled();
         if (var2) {
            this.IllIl1lIll1llll11();
         } else if (this.I1l1lII1ll11II1lll11l1l1I) {
            this.lIlI1I1IlI1 = 0L;
            this.IlIll1l111II1I = 0L;
            this.I1IllI11IIIllllI.l1lll11l1l(List.of());
         }

         this.I1l1lII1ll11II1lll11l1l1I = var2;
      }
   }
}
