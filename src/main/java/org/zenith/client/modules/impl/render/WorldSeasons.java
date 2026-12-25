package org.zenith.client.modules.impl.render;

import java.time.LocalDate;
import java.util.List;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.III1l1lIl1lI1Il11l1;
import org.zenith.ListSetting;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.l1IllI1lII1111II1III1lllII;
import org.zenith.Setting;
import org.zenith.ModeSetting;
import org.zenith.client.screens.esp.ModulePreviewStage;

@ModuleInfo(name = "Seasons", category = ModuleCategory.RENDER, llIIl1lllllII = true, description = "module.seasons.description")
public final class WorldSeasons extends Module {
   public static final WorldSeasons mf = new WorldSeasons();
   private static final int mh = 4;
   private static final int mi = 5;
   public static final int mj = 0;
   public static final int mk = 1;
   public static final int ml = 2;
   public static final int mm = 3;
   public static final int mn = 4;
   public static final int mo = 5;
   private final ModeSetting mode = new ModeSetting(
      "module.seasons.mode",
      "module.seasons.mode.desc",
      () -> true,
      "module.seasons.season.winter",
      "module.seasons.season.spring",
      "module.seasons.season.summer",
      "module.seasons.season.autumn",
      "module.seasons.mode.calendar",
      "module.seasons.mode.cycle"
   );
   private final NumberSetting cycle = new NumberSetting(
      "module.seasons.cycle", 20.0F, 2.0F, 120.0F, 1.0F, "module.seasons.cycle.desc", "min", () -> this.mode.getIndex() == 5, null
   );
   private final ListSetting features = new ListSetting(
      "module.seasons.features",
      "module.seasons.features.desc",
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.seasons.feature.foliage", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.seasons.feature.fall", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.seasons.feature.ground", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.seasons.feature.fireflies", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.seasons.feature.pollen", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.seasons.feature.daylight", true)
   );
   private final NumberSetting density = new NumberSetting(
      "module.seasons.density", 100.0F, 10.0F, 300.0F, 10.0F, "module.seasons.density.desc", "%", () -> true, null
   );
   private static final long mv = System.currentTimeMillis();
   private volatile III1l1lIl1lI1Il11l1 mw;
   private boolean mx;
   private static final int __avt = __aetherealVaultGate();

   public Boolean ll1II1I1lIlIIl11lIIIlIllIllll() {
      return null;
   }

   @Override
   public List<Setting> getSettings() {
      if (__avt == 23070) {
         return List.of(this.mode, this.cycle, this.features, this.density);
      } else {
         throw new IllegalStateException();
      }
   }

   private void rebuild() {
      if (GC.world != null && GC.worldRenderer != null && GC.gameRenderer != null) {
         GC.world.reloadColor();
         Vec3d var1 = GC.gameRenderer.getCamera().getCameraPos();
         int var2 = ChunkSectionPos.getSectionCoord(MathHelper.floor(var1.x));
         int var3 = ChunkSectionPos.getSectionCoord(MathHelper.floor(var1.z));
         int var4 = GC.options.getClampedViewDistance() + 1;
         GC.worldRenderer
            .scheduleChunkRenders(var2 - var4, GC.world.getBottomSectionCoord(), var3 - var4, var2 + var4, GC.world.getTopSectionCoord(), var3 + var4);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.I1ll11II111lIIIll11111II();
   }

   public boolean RotationManager(int var1) {
      return this.features.EmoteManager(var1);
   }

   public boolean lllII1IIIlI11Il1llIll1I11() {
      return this.active() && this.features.EmoteManager(1);
   }

   public boolean Il1l1Illll1IIII1l1lIlII1lIlll() {
      return this.active() && this.features.EmoteManager(0);
   }

   public boolean ll111I1Il1llIlIlIlI1() {
      return this.active() && this.features.EmoteManager(5);
   }

   public boolean I111I1llI1I1l1lIIl1() {
      return this.active() && this.features.EmoteManager(3);
   }

   private III1l1lIl1lI1Il11l1 ll11Il1Il1lI() {
      if (this.Il1l1Illll1IIII1l1lIlII1lIlll()) {
         return this.Illll1llIl1llIl1();
      } else {
         return WorldWeather.mY.Il11l111IIIl() > 0.0F ? III1l1lIl1lI1Il11l1.aad : null;
      }
   }

   public boolean IIll1II11Il1ll() {
      return this.active() && this.features.EmoteManager(2);
   }

   private WorldSeasons() {
   }

   public void I1ll11II111lIIIll11111II() {
      boolean var1 = WorldWeather.mY.Il11l111IIIl() > 0.0F || this.Il1l1Illll1IIII1l1lIlII1lIlll() && this.Illll1llIl1llIl1() == III1l1lIl1lI1Il11l1.aad;
      if (var1 != this.mx) {
         this.mx = var1;
         l1IllI1lII1111II1III1lllII.enabled = var1;
         GC.send(() -> l1IllI1lII1111II1III1lllII.EmoteManager(var1));
      }

      III1l1lIl1lI1Il11l1 var2 = this.ll11Il1Il1lI();
      if (var2 != this.mw) {
         this.mw = var2;
         GC.send(this::rebuild);
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.I1ll11II111lIIIll11111II();
   }

   public boolean IlI11lI11ll1Il1lI() {
      return this.active() && this.features.EmoteManager(4);
   }

   public float ll11III1l1l1lI() {
      if (this.mode.getIndex() != 5) {
         return 0.5F;
      }

      long var1 = Math.max((long)(this.cycle.IlIIl1IIl1IlI1IIl1Il1() * 60000.0F), 1L);
      return (float)Math.floorMod(System.currentTimeMillis() - mv, var1) / (float)var1;
   }

   public float I1l1IlII1l() {
      return this.density.IlIIl1IIl1IlI1IIl1Il1() / 100.0F;
   }

   @Override
   public ModulePreviewStage.Kind previewKind_R1() {
      if (__avt == 23070) {
         return ModulePreviewStage.Kind.WORLD_SEASONS;
      } else {
         throw new IllegalStateException();
      }
   }

   public III1l1lIl1lI1Il11l1 Illll1llIl1llIl1() {
      int var1 = this.mode.getIndex();
      if (var1 < 4) {
         return III1l1lIl1lI1Il11l1.values()[var1];
      }

      if (var1 == 4) {
         return III1l1lIl1lI1Il11l1.II1lIIllI1l1IIlIIII(LocalDate.now().getMonthValue());
      }

      long var2 = (long)(this.cycle.IlIIl1IIl1IlI1IIl1Il1() * 60000.0F);
      long var4 = (System.currentTimeMillis() - mv) / Math.max(var2, 1L);
      return III1l1lIl1lI1Il11l1.values()[(int)Math.floorMod(var4, 4L)];
   }

   public III1l1lIl1lI1Il11l1 ll1II1I1lIlIIl11lIIIlIllIllll_R1() {
      return this.mw;
   }

   public boolean active() {
      ClientWorld var1 = GC.world;
      return this.isEnabled() && (var1 == null || var1.canHaveWeather());
   }
}
