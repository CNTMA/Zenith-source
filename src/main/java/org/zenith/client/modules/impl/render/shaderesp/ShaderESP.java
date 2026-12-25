package org.zenith.client.modules.impl.render.shaderesp;

import texture2.unimi.dsi.fastutil.ints.Int2BooleanOpenHashMap;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.zenith.Color;
import org.zenith.I111llllll1ll1l1Il;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.ColorSetting;
import org.zenith.ListSetting;
import org.zenith.NumberSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.ModeSetting;
import org.zenith.client.screens.esp.ModulePreviewStage;

@ModuleInfo(name = "ShaderESP", category = ModuleCategory.RENDER, llIIl1lllllII = true, description = "module.shaderesp.description")
public final class ShaderESP extends Module {
   public static final ShaderESP sw = new ShaderESP();
   private static final int sx = -50384;
   private static final int sy = -13316008;
   private static final int sz = 8;
   private static final int sA = 0;
   private static final int sB = 1;
   private static final int sC = 2;
   private static final int sD = 3;
   private static final int sE = 4;
   private static final int sF = 5;
   private final ListSetting sG = ListSetting.II1Il11l111II11IIl(
      "module.shaderESP.targets",
      "module.shaderESP.targets.desc",
      List.of(
         "module.shaderESP.players",
         "module.shaderESP.noArmor",
         "module.shaderESP.hostiles",
         "module.shaderESP.passives",
         "module.shaderESP.items",
         "module.shaderESP.crystals"
      )
   );
   private final BooleanSetting ignoreSelf = new BooleanSetting("module.shaderESP.ignoreSelf", true);
   private final NumberSetting maxDistance = new NumberSetting(
      "module.shaderESP.maxDistance", 90.0F, 6.0F, 240.0F, 1.0F, "module.shaderESP.maxDistance.desc", "m"
   );
   private final BooleanSetting throughWalls = new BooleanSetting("module.shaderESP.throughWalls", true);
   private final ModeSetting colorMode = new ModeSetting(
      "module.shaderESP.colorMode",
      "module.shaderESP.colorMode.desc",
      "module.shaderESP.sync",
      "module.shaderESP.custom",
      "module.shaderESP.health",
      "module.shaderESP.rainbow"
   );
   private final ColorSetting color = new ColorSetting(
      "module.shaderESP.color", new Color(139, 92, 246), () -> this.colorMode.lI1IlIl1I11II111l11l(1)
   );
   private final NumberSetting outlineWidth = new NumberSetting(
      "module.shaderESP.outlineWidth", 2.4F, 0.0F, 8.0F, 0.2F, "module.shaderESP.outlineWidth.desc", "px"
   );
   private final NumberSetting glowRadius = new NumberSetting(
      "module.shaderESP.glowRadius", 14.0F, 0.0F, 48.0F, 1.0F, "module.shaderESP.glowRadius.desc", "px"
   );
   private final NumberSetting glowStrength = new NumberSetting(
      "module.shaderESP.glowStrength", 1.15F, 0.0F, 3.0F, 0.05F, "module.shaderESP.glowStrength.desc", "x"
   );
   private final NumberSetting fillOpacity = new NumberSetting(
      "module.shaderESP.fillOpacity", 0.35F, 0.0F, 1.0F, 0.05F, "module.shaderESP.fillOpacity.desc", "x"
   );
   private final BooleanSetting pulse = new BooleanSetting("module.shaderESP.pulse", true);
   private final Int2BooleanOpenHashMap sR = new Int2BooleanOpenHashMap();
   private long sS = Long.MIN_VALUE;
   private double sT = Double.NaN;
   private double sU = Double.NaN;
   private double sV = Double.NaN;
   private static final int __avt = __aetherealVaultGate();

   public float lll1IIIll1lllIlIl() {
      return this.fillOpacity.IlIIl1IIl1IlI1IIl1Il1();
   }

   private ShaderESP() {
   }

   public int l1llIIIIllll11Il1l() {
      int var1 = this.UserSearchApi(GC.player);
      return var1 & 0xFF000000 | IlI1111II1l1lI(var1) & 16777215;
   }

   public float I11IlII1lI111I() {
      return Math.max(this.glowRadius.IlIIl1IIl1IlI1IIl1Il1(), this.outlineWidth.IlIIl1IIl1IlI1IIl1Il1() + 1.0F);
   }

   @Override
   public ModulePreviewStage.Kind previewKind_R1() {
      if (__avt == 23070) {
         return ModulePreviewStage.Kind.SHADER;
      } else {
         throw new IllegalStateException();
      }
   }

   public int lIIll1llIll11I11Il(Entity var1) {
      return IlI1111II1l1lI(this.UserSearchApi(var1)) & 16777215;
   }

   private boolean IlllIlllllllIIlI1lI11I11lIll(Entity var1) {
      if (var1.isRemoved()) {
         return true;
      } else {
         return this.ignoreSelf.isEnabled() && var1 == GC.player ? true : var1 == GC.getCameraEntity() && GC.options.getPerspective().isFirstPerson();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private int UserSearchApi(Entity var1) {
      return switch (this.colorMode.getIndex()) {
         case 1 -> this.color.IIlI1l1l1Il1();
         case 2 -> this.FriendPreferences(var1);
         case 3 -> I111llllll1ll1l1Il.IllI1l1l1(var1 == null ? 0 : var1.getId() * 150, 0.7F, 1.0F);
         default -> org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
            .MojangApi()
            .getCurrentStyle()
            .getPrimaryColor()
            .lI11lIl11Il11111llll()
            .II11IllIIll1Ill1llIIlllIlI();
      };
   }

   private boolean IIl1IlII1III1IIl1IIl(Vec3d var1, Vec3d var2) {
      BlockHitResult var3 = GC.world.raycast(new RaycastContext(var1, var2, ShapeType.COLLIDER, FluidHandling.NONE, GC.player));
      return var3.getType() == Type.MISS || var3.getPos().squaredDistanceTo(var1) + 1.0E-4 >= var2.squaredDistanceTo(var1);
   }

   public boolean IlI1111II1l1lI(Vec3d var1, Vec3d var2) {
      return false;
   }

   public float I1Il1lIll1lI1() {
      return this.glowStrength.IlIIl1IIl1IlI1IIl1Il1();
   }

   public boolean l1I1lI1I11(Entity var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else if (!this.isEnabled() || GC.player == null || GC.world == null || var1 == null) {
         return false;
      } else if (this.IlllIlllllllIIlI1lI11I11lIll(var1) || this.JsonFileUtils(var1)) {
         return false;
      } else {
         return !this.CloudManager(var1) ? false : this.throughWalls.isEnabled() || this.NetRegionManager(var1);
      }
   }

   private boolean I1lIl1lIIl1l111lllIlIIlIIlI1(Entity var1) {
      if (GC.world != null && GC.gameRenderer != null && GC.gameRenderer.getCamera() != null) {
         Vec3d var2 = GC.gameRenderer.getCamera().getCameraPos();
         Box var3 = var1.getBoundingBox();
         Vec3d var4 = var3.getCenter();
         Vec3d var5 = new Vec3d(var4.x, Math.min(var3.maxY - 0.05, var1.getEyeY()), var4.z);
         Vec3d var6 = new Vec3d(var4.x, var3.minY + 0.1, var4.z);
         return this.IIl1IlII1III1IIl1IIl(var2, var4) || this.IIl1IlII1III1IIl1IIl(var2, var5) || this.IIl1IlII1III1IIl1IIl(var2, var6);
      } else {
         return true;
      }
   }

   private boolean CloudManager(Entity var1) {
      if (var1 instanceof PlayerEntity var2) {
         return IllIlII1l1IIII11lllll1III1.JsonFileUtils(var2) == 0.0F
            ? this.sG.EmoteManager(1)
            : this.sG.EmoteManager(0);
      } else if (var1 instanceof EndCrystalEntity) {
         return this.sG.EmoteManager(5);
      } else if (var1 instanceof ItemEntity) {
         return this.sG.EmoteManager(4);
      } else if (var1 instanceof HostileEntity) {
         return this.sG.EmoteManager(2);
      } else {
         return var1 instanceof AnimalEntity
            ? this.sG.EmoteManager(3)
            : var1 instanceof LivingEntity && this.sG.EmoteManager(2);
      }
   }

   private static int IlI1111II1l1lI(int var0) {
      int var1 = var0 >> 16 & 0xFF;
      int var2 = var0 >> 8 & 0xFF;
      int var3 = var0 & 0xFF;
      return Math.max(var1, Math.max(var2, var3)) >= 8 ? var0 : var0 & 0xFF000000 | 524288 | 2048 | 8;
   }

   private int FriendPreferences(Entity var1) {
      if (var1 instanceof LivingEntity var2) {
         float var3 = Math.max(var2.getMaxHealth(), 1.0F);
         return I111llllll1ll1l1Il.Ill111IlI11l(-50384, -13316008, Math.clamp(var2.getHealth() / var3, 0.0F, 1.0F));
      } else {
         return this.color.IIlI1l1l1Il1();
      }
   }

   private boolean NetRegionManager(Entity var1) {
      if (GC.world != null && GC.gameRenderer != null && GC.gameRenderer.getCamera() != null && GC.isOnThread()) {
         Vec3d var2 = GC.gameRenderer.getCamera().getCameraPos();
         long var3 = GC.world.getTime() << 32 ^ Float.floatToIntBits(GC.getRenderTickCounter().getTickProgress(false)) & 4294967295L;
         if (var3 != this.sS || var2.x != this.sT || var2.y != this.sU || var2.z != this.sV) {
            this.sR.clear();
            this.sS = var3;
            this.sT = var2.x;
            this.sU = var2.y;
            this.sV = var2.z;
         }

         int var5 = var1.getId();
         if (this.sR.containsKey(var5)) {
            return this.sR.get(var5);
         }

         boolean var6 = this.I1lIl1lIIl1l111lllIlIIlIIlI1(var1);
         this.sR.put(var5, var6);
         return var6;
      } else {
         return this.I1lIl1lIIl1l111lllIlIIlIIlI1(var1);
      }
   }

   public float lll1Il1l11ll1l1II111IIlI11() {
      return this.outlineWidth.IlIIl1IIl1IlI1IIl1Il1();
   }

   public float llI1lIII1l11Il1I1ll1II() {
      if (!this.pulse.isEnabled()) {
         return 1.0F;
      }

      double var1 = System.currentTimeMillis() * 0.0013 % (Math.PI * 2);
      return 0.86F + 0.14F * (float)Math.sin(var1);
   }

   private boolean JsonFileUtils(Entity var1) {
      float var2 = this.maxDistance.IlIIl1IIl1IlI1IIl1Il1();
      return GC.player.squaredDistanceTo(var1) > var2 * var2;
   }

   public boolean l1I1lIIlIl1lI() {
      return this.throughWalls.isEnabled();
   }
}
