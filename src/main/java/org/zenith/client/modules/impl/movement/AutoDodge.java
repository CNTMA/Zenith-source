package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.joml.Matrix4f;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Rotation;
import org.zenith.Module;
import org.zenith.l1lII1IllIII;
import org.zenith.PlayerTickEvent;
import org.zenith.lIlIIlI1IlllI11;
import org.zenith.ll1I1II1Il;
import org.zenith.PacketEvent;
import org.zenith.lllllIIII1l1111IllI;
import org.zenith.base.font.MsdfFont;
import org.zenith.utility.render.display.base.lIIl11l111lIIl1ll;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "AutoDodge", category = ModuleCategory.MOVEMENT, description = "module.autoDodge.desc")
@Allow2Generation(level = GenerationLevel.FAST)
public final class AutoDodge extends Module {
   public static final AutoDodge I1l1l1II1lII1llIIlII1IIIllI11 = new AutoDodge();
   private static final int I1II1IIlII = -13447886;
   private static final int IllIIl11I1IlI = -16776961;
   private static final String I1IIll1III = "На этой анархии этот предмет не работает";
   private static final int l1IlI11II1I111I11lIII = -50;
   private static final int lIl1I1lI1I = 70;
   private static final double I1l111I1Il1l11I = 9.99999773128142E-7;
   private static final double l1lI11I1lI1ll = 0.8000000016738433;
   private static final double lIl1I1l1lIII1lI11l1I1lll11lII = 0.9900000205305426;
   private static final double l1lIIlIIlII = 0.0500000024232657;
   private static final double I11lIlllllI111IIllI1I = 0.11999995180429479;
   private static final double IlII1I11l1lI = 2.0;
   private static final double llI1I1III1lIIllI = 2.300000381469741;
   private static final double I1ll1II1lIlIl1IlllI = 25.0;
   private static final double I1IIl1lIIlI11llII = 2.0;
   private static final double IlIll1I1l1lI1 = 15.0;
   private static final double l1lIl1III11IlIll = 0.10000000396251493;
   private static final double l11l1IIl1lI = 400.0;
   private static final double I1II11Ill1llIllII1l11II = 20.0;
   private static final float IIIlI1II11llIIII = 3.0F;
   private final Map<Integer, AutoDodge.l1I1IlllIlI> IIllIlllIl1I1I1IIl1l1IIII1lIl1 = new HashMap<>();
   private int IllI1lI1II1ll111l1l;
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void lIIl11l111lIIl1ll(ll1I1II1Il var1) {
      if (GC.player != null && GC.world != null) {
         if (var1.lII111IlIl1l1l() instanceof PotionEntity var2) {
            Vec3d var15 = var2.getEntityPos();
            Vec3d var4 = var2.getVelocity();
            double var5 = Double.MAX_VALUE;
            String var7 = null;
            int var8 = 0;

            for (Entry var10 : this.l11IIllIIl1l().entrySet()) {
               AutoDodge.II1Il11l111II11IIl var11 = (AutoDodge.II1Il11l111II11IIl)var10.getValue();
               double var12 = var15.distanceTo(var11.llIIl1lI1I1I111lIllIIl1II());
               if (!(var12 > 25.0) && !(var12 >= var5)) {
                  boolean var14;
                  if (var11.llIIl1lI1I1I111lIllIIl1II().y - var15.y > 2.0) {
                     var14 = new Vec3d(var15.x - var11.llIIl1lI1I1I111lIllIIl1II().x, 0.0, var15.z - var11.llIIl1lI1I1I111lIllIIl1II().z).length() < 15.0;
                  } else {
                     var14 = var4.lengthSquared() <= 9.99999773128142E-7
                        || var4.normalize().dotProduct(var11.I11111lI1IlIllll11l11l11I11I().normalize()) > 0.10000000396251493;
                  }

                  if (var14) {
                     var5 = var12;
                     var8 = var11.color();
                     var7 = (String)var10.getKey();
                  }
               }
            }

            if (var7 != null) {
               this.IllI1lI1II1ll111l1l = 0;
               this.IIllIlllIl1I1I1IIl1l1IIII1lIl1.put(var2.getId(), new AutoDodge.l1I1IlllIlI(var8, var7));
            }
         }
      }
   }

   private static boolean II1Il11l111II11IIl(PotionEntity var0, Box var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      Vec3d var2 = var0.getVelocity();
      Vec3d var3 = var0.getEntityPos();

      for (int var4 = 0;
         var4 < 70 && var2.lengthSquared() >= 9.99999773128142E-7 && var3.y >= GC.world.getBottomY() && var3.y <= GC.world.getBottomY() + GC.world.getHeight();
         var4++
      ) {
         double var5 = GC.world.getFluidState(BlockPos.ofFloored(var3)).isIn(FluidTags.WATER) ? 0.8000000016738433 : 0.9900000205305426;
         var2 = new Vec3d(var2.x * var5, (var2.y - 0.0500000024232657) * var5, var2.z * var5);
         Vec3d var7 = var3.add(var2);
         BlockHitResult var8 = GC.world.raycast(new RaycastContext(var3, var7, ShapeType.COLLIDER, FluidHandling.NONE, var0));
         if (var8.getType() == Type.BLOCK) {
            return II1Il11l111II11IIl(var1, var3, var8.getPos());
         }

         if (II1Il11l111II11IIl(var1, var3, var7)) {
            return true;
         }

         var3 = var7;
      }

      return false;
   }

   private static boolean II1Il11l111II11IIl(Box var0, Vec3d var1, Vec3d var2) {
      if (__avt == 23070) {
         return new Box(
               Math.min(var1.x, var2.x),
               Math.min(var1.y, var2.y),
               Math.min(var1.z, var2.z),
               Math.max(var1.x, var2.x),
               Math.max(var1.y, var2.y),
               Math.max(var1.z, var2.z)
            )
            .expand(0.11999995180429479)
            .intersects(var0);
      } else {
         throw new IllegalStateException();
      }
   }

   private AutoDodge() {
   }

   private static int l1IlI1lll(ItemStack var0) {
      PotionContentsComponent var1 = (PotionContentsComponent)var0.get(DataComponentTypes.POTION_CONTENTS);
      return var1 != null ? var1.getColor() & 16777215 : 0;
   }

   private void NetRegionManager(Rotation var1) {
      Rotation var2 = GB.II1Il11l111II11IIl(GB.III1llI1lI1Il11lIl1I1I111(), var1);
      org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
         .PotionItemFilter()
         .II1Il11l111II11IIl(new lllllIIII1l1111IllI(var2, () -> var2, GB.III1llI1lI1Il11lIl1I1I111()), 20, this);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void onDisable() {
      this.IIllIlllIl1I1I1IIl1l1IIII1lIl1.clear();
      super.onDisable();
   }

   static void II1Il11l111II11IIl(
      MsdfFont var0,
      String var1,
      float var2,
      lIIl11l111lIIl1ll var3,
      Matrix4f var4,
      float var5,
      float var6,
      float var7,
      boolean var8,
      float var9,
      float var10,
      float var11
   ) {
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (GC.player != null && GC.world != null && var1.Ill1ll1I11l1lllIIl()) {
         if (var1.lII11l1II11lllI111I1l1I1l1() instanceof GameMessageS2CPacket var2
            && var2.content().getString().equals("На этой анархии этот предмет не работает")) {
            this.IllI1lI1II1ll111l1l = -50;
         }
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null && GC.world != null) {
         Iterator var2 = this.IIllIlllIl1I1I1IIl1l1IIII1lIl1.entrySet().iterator();

         while (var2.hasNext()) {
            if (GC.world.getEntityById((Integer)((Entry)var2.next()).getKey()) == null) {
               var2.remove();
            }
         }

         if (this.IIllIlllIl1I1I1IIl1l1IIII1lIl1.isEmpty()) {
            this.IllI1lI1II1ll111l1l++;
         } else {
            Box var3 = GC.player.getBoundingBox().expand(2.0);
            double var4 = (Integer)GC.options.getViewDistance().getValue() * 16;

            for (PotionEntity var7 : GC.world.getEntitiesByClass(PotionEntity.class, GC.player.getBoundingBox().expand(var4), var0 -> true)) {
               AutoDodge.l1I1IlllIlI var8 = this.IIllIlllIl1I1I1IIl1l1IIII1lIl1.get(var7.getId());
               if (var8 != null) {
                  boolean var9 = II1Il11l111II11IIl(var7, var3);
                  int var10 = 0xFF000000 | var8.color() & 16777215;
                  if (!var9 || org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1l1I1I1II1Il1l1lI(var8.lI1llI1llll111IIIIlll1())) {
                     return;
                  }

                  if (var10 != -13447886 && var10 != -16776961 || GC.player.distanceTo(var7) <= 2.300000381469741 || this.IllI1lI1II1ll111l1l < 0) {
                     return;
                  }

                  ItemStack var11 = Items.DRIED_KELP.getDefaultStack();
                  if (!GC.player.getItemCooldownManager().isCoolingDown(var11) && l1lII1IllIII.l11IllI1I11(Items.DRIED_KELP) != null) {
                     if (org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1I1IIl111Il1l1l().lllIllllI()) {
                        if (org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
                              .PotionItemFilter()
                              .I1IIIII1IIlIIllIlI1I1l1l1lIII()
                              .IIIl1lIl1I1111llIlI1IIlIlI(new Rotation(GC.player.getYaw(), GC.player.getPitch()))
                           < 20.0) {
                           this.IllI1lI1II1ll111l1l++;
                        }

                        if (this.IllI1lI1II1ll111l1l >= 2) {
                           this.IllI1lI1II1ll111l1l = 5;
                           l1lII1IllIII.ItemFilter(Items.DRIED_KELP);
                        }
                     }

                     Rotation var12 = Rotation.ItemFilter(var7.getEyePos(), GC.player.getEyePos());
                     this.NetRegionManager(
                        var12.IlII1lII1lIIIll(
                           (float)lIlIIlI1IlllI11.UserSearchApi(-3.0, 3.0), (float)lIlIIlI1IlllI11.UserSearchApi(-3.0, 3.0)
                        )
                     );
                     break;
                  }
               }
            }

            this.IllI1lI1II1ll111l1l++;
            return;
         }
      }
   }

   private Map<String, AutoDodge.II1Il11l111II11IIl> l11IIllIIl1l() {
      HashMap var1 = new HashMap();

      for (AbstractClientPlayerEntity var3 : GC.world.getPlayers()) {
         ItemStack var4 = var3.getMainHandStack();
         ItemStack var5 = var3.getOffHandStack();
         int var6 = var4.getItem() == Items.SPLASH_POTION ? l1IlI1lll(var4) : (var5.getItem() == Items.SPLASH_POTION ? l1IlI1lll(var5) : -1);
         if (var6 >= 0 && var3 != GC.player && GC.player.squaredDistanceTo(var3) <= 400.0) {
            var1.put(var3.getName().getString(), new AutoDodge.II1Il11l111II11IIl(var6, var3.getEntityPos(), var3.getRotationVec(1.0F)));
         }
      }

      return var1;
   }

   public static final class II1Il11l111II11IIl {
      private final int llIII11lllIlIl1Ill1llIl11I;
      private final Vec3d I111lIIIl1llllIIllIlI;
      private final Vec3d l11lIIlIlIllII;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "color=" + this.llIII11lllIlIl1Ill1llIl11I + ", " + "position=" + this.I111lIIIl1llllIIllIlI + ", " + "look=" + this.l11lIIlIlIllII + "]";
      }

      public Vec3d llIIl1lI1I1I111lIllIIl1II() {
         return this.I111lIIIl1llllIIllIlI;
      }

      public Vec3d I11111lI1IlIllll11l11l11I11I() {
         return this.l11lIIlIlIllII;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.llIII11lllIlIl1Ill1llIl11I, this.I111lIIIl1llllIIllIlI, this.l11lIIlIlIllII);
      }

      private II1Il11l111II11IIl(int var1, Vec3d var2, Vec3d var3) {
         this.llIII11lllIlIl1Ill1llIl11I = var1;
         this.I111lIIIl1llllIIllIlI = var2;
         this.l11lIIlIlIllII = var3;
      }

      public int color() {
         return this.llIII11lllIlIl1Ill1llIl11I;
      }
   }

   public static final class l1I1IlllIlI {
      private final int lI11lll11IllllllI1llII1l11I1;
      private final String IIlI111lIlI1I1I;
      private static final int __avt = 23070;

      public String lI1llI1llll111IIIIlll1() {
         return this.IIlI111lIlI1I1I;
      }

      public int color() {
         return this.lI11lll11IllllllI1llII1l11I1;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "color=" + this.lI11lll11IllllllI1llII1l11I1 + ", " + "nickname=" + this.IIlI111lIlI1I1I + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lI11lll11IllllllI1llII1l11I1, this.IIlI111lIlI1I1I);
      }

      private l1I1IlllIlI(int var1, String var2) {
         this.lI11lll11IllllllI1llII1l11I1 = var1;
         this.IIlI111lIlI1I1I = var2;
      }

      public final int hToi1l() {
         return 0;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
