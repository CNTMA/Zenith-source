package org.zenith.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import org.zenith.I11IlIIlI11l111lIIlIl1lIl;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.ListSetting;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.PlayerTickEvent;

@ModuleInfo(name = "Optimization", category = ModuleCategory.RENDER, description = "module.optimization.description")
public final class Optimization extends Module {
   public static final Optimization iX = new Optimization();
   private final ListSetting particles = new ListSetting(
      "module.optimization.particles",
      "module.optimization.particles.desc",
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.optimization.particleLight", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.optimization.particlePhysics", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.optimization.particleLod", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.optimization.bubbleCache", true)
   );
   private final ListSetting blocks = new ListSetting(
      "module.optimization.blocks",
      "module.optimization.blocks.desc",
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.optimization.chestCache", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.optimization.signCache", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.optimization.blockEntityCache", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.optimization.spawnerCull", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.optimization.spawnerTickCache", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.optimization.movingBlockFlatLight", true)
   );
   private final ListSetting ja = new ListSetting(
      "module.optimization.entities",
      "module.optimization.entities.desc",
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.optimization.outlineSkip", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.optimization.skinLayerLod", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.optimization.itemLod", true)
   );
   private final ListSetting render2 = new ListSetting(
      "module.optimization.render",
      "module.optimization.render.desc",
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.optimization.writerCache", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.optimization.renderLayerCache", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.optimization.batchingQueueCache", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.optimization.fontAtlas", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.optimization.mapAtlas", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.optimization.fastTextLookup", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.optimization.frameFence", false)
   );
   private final NumberSetting particleDistance = new NumberSetting(
      "module.optimization.particleDistance", 16.0F, 4.0F, 64.0F, 1.0F, "module.optimization.particleDistance.desc", "", null, null
   );
   private final NumberSetting spawnerDistance = new NumberSetting(
      "module.optimization.spawnerDistance", 16.0F, 4.0F, 64.0F, 1.0F, "module.optimization.spawnerDistance.desc", "", null, null
   );
   private final NumberSetting skinLodDistance = new NumberSetting(
      "module.optimization.skinLodDistance", 32.0F, 8.0F, 96.0F, 1.0F, "module.optimization.skinLodDistance.desc", "", null, null
   );
   private final NumberSetting itemLodDistance = new NumberSetting(
      "module.optimization.itemLodDistance", 12.0F, 4.0F, 48.0F, 1.0F, "module.optimization.itemLodDistance.desc", "", null, null
   );
   private boolean jh;
   private static final int __avt = __aetherealVaultGate();

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();
         this.I1II11l1l1l1Il1l();
      } else {
         throw new IllegalStateException();
      }
   }

   private void I1l11Il1l1l111ll() {
      if (I11IlIIlI11l111lIIlIl1lIl.Ix != this.jh && GC.fontManager != null) {
         this.jh = I11IlIIlI11l111lIIlIl1lIl.Ix;
         GC.execute(() -> GC.fontManager.setActiveFilters(GC.options));
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         super.onDisable();
         I11IlIIlI11l111lIIlIl1lIl.clear();
         this.I1l11Il1l1l111ll();
      } else {
         throw new IllegalStateException();
      }
   }

   private Optimization() {
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      this.I1II11l1l1l1Il1l();
   }

   public void I1II11l1l1l1Il1l() {
      if (!this.isEnabled()) {
         I11IlIIlI11l111lIIlIl1lIl.clear();
      } else {
         I11IlIIlI11l111lIIlIl1lIl.Ih = this.particles.EmoteManager(0);
         I11IlIIlI11l111lIIlIl1lIl.Ii = this.particles.EmoteManager(1);
         I11IlIIlI11l111lIIlIl1lIl.Ij = this.particles.EmoteManager(2);
         I11IlIIlI11l111lIIlIl1lIl.Ik = this.particles.EmoteManager(3);
         I11IlIIlI11l111lIIlIl1lIl.Il = this.blocks.EmoteManager(0);
         I11IlIIlI11l111lIIlIl1lIl.Im = this.blocks.EmoteManager(1);
         I11IlIIlI11l111lIIlIl1lIl.In = this.blocks.EmoteManager(2);
         I11IlIIlI11l111lIIlIl1lIl.Io = this.blocks.EmoteManager(3);
         I11IlIIlI11l111lIIlIl1lIl.Ip = this.blocks.EmoteManager(4);
         I11IlIIlI11l111lIIlIl1lIl.Iq = this.blocks.EmoteManager(5);
         I11IlIIlI11l111lIIlIl1lIl.Ir = this.ja.EmoteManager(0);
         I11IlIIlI11l111lIIlIl1lIl.Is = this.ja.EmoteManager(1);
         I11IlIIlI11l111lIIlIl1lIl.It = this.ja.EmoteManager(2);
         I11IlIIlI11l111lIIlIl1lIl.Iu = this.render2.EmoteManager(0);
         I11IlIIlI11l111lIIlIl1lIl.Iv = this.render2.EmoteManager(1);
         I11IlIIlI11l111lIIlIl1lIl.Iw = this.render2.EmoteManager(2);
         I11IlIIlI11l111lIIlIl1lIl.Ix = this.render2.EmoteManager(3);
         I11IlIIlI11l111lIIlIl1lIl.Iy = this.render2.EmoteManager(4);
         I11IlIIlI11l111lIIlIl1lIl.Iz = this.render2.EmoteManager(5);
         I11IlIIlI11l111lIIlIl1lIl.IA = this.render2.EmoteManager(6);
         I11IlIIlI11l111lIIlIl1lIl.l1111IlIlIII1ll1I(this.particleDistance.IlIIl1IIl1IlI1IIl1Il1());
         I11IlIIlI11l111lIIlIl1lIl.IllIIlIlllIIIIl1lIIl(this.spawnerDistance.IlIIl1IIl1IlI1IIl1Il1());
         I11IlIIlI11l111lIIlIl1lIl.l1lIIl1IlI1IIII1llIII1l1lI(this.skinLodDistance.IlIIl1IIl1IlI1IIl1Il1());
         I11IlIIlI11l111lIIlIl1lIl.l1Il1I1I1I1I1l1l1llI111I(this.itemLodDistance.IlIIl1IIl1IlI1IIl1Il1());
         this.I1l11Il1l1l111ll();
      }
   }

   public void o1ltl1() {
   }
}
