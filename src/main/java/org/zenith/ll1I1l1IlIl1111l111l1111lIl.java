package org.zenith;

import lombok.Generated;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.zenith.client.modules.impl.render.Interface;

public class ll1I1l1IlIl1111l111l1111lIl implements Globals {
   public final SoundEvent l1l11lll1llll11lI1ll11 = SoundEvent.of(Identifier.of("zenith:gui_open"));
   public final SoundEvent I1II1IIII1I1 = SoundEvent.of(Identifier.of("zenith:gui_close"));
   public final SoundEvent l11111Illl1IIlIIllIl1IIl1l = SoundEvent.of(Identifier.of("zenith:module_enable"));
   public final SoundEvent ll1I1lIIIllIII111 = SoundEvent.of(Identifier.of("zenith:module_disable"));
   public final SoundEvent IlI1l1IIlIlI1llI1IllI1II1 = SoundEvent.of(Identifier.of("zenith:enable4"));
   public final SoundEvent ll1l1IlII = SoundEvent.of(Identifier.of("zenith:disable4"));
   public final SoundEvent l1111I1l11lI11lI1II11llllI = SoundEvent.of(Identifier.of("zenith:click_left"));
   public final SoundEvent IlII11I111II111l1I1I = SoundEvent.of(Identifier.of("zenith:click_right"));
   public final SoundEvent IlIIlII1IIlll111 = SoundEvent.of(Identifier.of("zenith:slider_step"));
   public final SoundEvent II1II11I1l11Illl1IIlI1lIIll1lI = SoundEvent.of(Identifier.of("zenith:category_switch"));
   public final SoundEvent Il1I11lIIlIlll1IlllIIlIlIl = SoundEvent.of(Identifier.of("zenith:bind_set"));
   public final SoundEvent IIlI1I11l1I11II1Ill11I = SoundEvent.of(Identifier.of("zenith:bind_clear"));
   public final SoundEvent IIIIl1I1lIlIlI11l11IIl1IllllI = SoundEvent.of(Identifier.of("zenith:input_confirm"));
   public final SoundEvent llI11lI1ll1 = SoundEvent.of(Identifier.of("zenith:input_cancel"));
   private static final int __avt = 23070;

   @Generated
   public SoundEvent l1ll1II111lI() {
      return this.IlII11I111II111l1I1I;
   }

   @Generated
   public SoundEvent llllI111I111I1III11l() {
      return this.l11111Illl1IIlIIllIl1IIl1l;
   }

   @Generated
   public SoundEvent l1I1l1I11I1lIll1l1l1I1Il1() {
      return this.IIIIl1I1lIlIlI11l11IIl1IllllI;
   }

   public void lllIIll1IIIIllllI1111111ll() {
      float var1 = Interface.hr.volume.IlIIl1IIl1IlI1IIl1Il1();
      this.II1Il11l111II11IIl(this.l1111I1l11lI11lI1II11llllI, var1 * 0.55F, 1.25F);
      this.II1Il11l111II11IIl(this.IlI1l1IIlIlI1llI1IllI1II1, var1 * 0.35F, 1.6F);
   }

   public void I1I1l11111llI111IIlI() {
      float var1 = Interface.hr.volume.IlIIl1IIl1IlI1IIl1Il1();
      this.II1Il11l111II11IIl(this.l1111I1l11lI11lI1II11llllI, var1 * 0.6F, 1.1F);
      this.II1Il11l111II11IIl(this.IlIIlII1IIlll111, var1 * 0.35F, 1.35F);
   }

   public void II1IIlII1Il1l1I() {
      this.II1Il11l111II11IIl(this.IlIIlII1IIlll111, Interface.hr.volume.IlIIl1IIl1IlI1IIl1Il1() * 0.3F, 1.45F);
   }

   @Generated
   public SoundEvent II11l1IIll1I1lII1lIll1l() {
      return this.l1111I1l11lI11lI1II11llllI;
   }

   @Generated
   public SoundEvent ll11I1I1I111l() {
      return this.l1l11lll1llll11lI1ll11;
   }

   public void lIIIlI111I1I() {
      float var1 = Interface.hr.volume.IlIIl1IIl1IlI1IIl1Il1();
      this.II1Il11l111II11IIl(this.IlII11I111II111l1I1I, var1 * 0.7F, 1.05F);
      this.II1Il11l111II11IIl(this.ll1l1IlII, var1 * 0.4F, 0.85F);
   }

   @Generated
   public SoundEvent lI11l1III11lll() {
      return this.IlI1l1IIlIlI1llI1IllI1II1;
   }

   @Generated
   public SoundEvent l11lllII1ll1IIlllIlI1IlI() {
      return this.I1II1IIII1I1;
   }

   public ll1I1l1IlIl1111l111l1111lIl() {
      Registry.register(Registries.SOUND_EVENT, this.l1l11lll1llll11lI1ll11.id(), this.l1l11lll1llll11lI1ll11);
      Registry.register(Registries.SOUND_EVENT, this.I1II1IIII1I1.id(), this.I1II1IIII1I1);
      Registry.register(Registries.SOUND_EVENT, this.l11111Illl1IIlIIllIl1IIl1l.id(), this.l11111Illl1IIlIIllIl1IIl1l);
      Registry.register(Registries.SOUND_EVENT, this.ll1I1lIIIllIII111.id(), this.ll1I1lIIIllIII111);
      Registry.register(Registries.SOUND_EVENT, this.IlI1l1IIlIlI1llI1IllI1II1.id(), this.IlI1l1IIlIlI1llI1IllI1II1);
      Registry.register(Registries.SOUND_EVENT, this.ll1l1IlII.id(), this.ll1l1IlII);
      Registry.register(Registries.SOUND_EVENT, this.l1111I1l11lI11lI1II11llllI.id(), this.l1111I1l11lI11lI1II11llllI);
      Registry.register(Registries.SOUND_EVENT, this.IlII11I111II111l1I1I.id(), this.IlII11I111II111l1I1I);
      Registry.register(Registries.SOUND_EVENT, this.IlIIlII1IIlll111.id(), this.IlIIlII1IIlll111);
      Registry.register(Registries.SOUND_EVENT, this.II1II11I1l11Illl1IIlI1lIIll1lI.id(), this.II1II11I1l11Illl1IIlI1lIIll1lI);
      Registry.register(Registries.SOUND_EVENT, this.Il1I11lIIlIlll1IlllIIlIlIl.id(), this.Il1I11lIIlIlll1IlllIIlIlIl);
      Registry.register(Registries.SOUND_EVENT, this.IIlI1I11l1I11II1Ill11I.id(), this.IIlI1I11l1I11II1Ill11I);
      Registry.register(Registries.SOUND_EVENT, this.IIIIl1I1lIlIlI11l11IIl1IllllI.id(), this.IIIIl1I1lIlIlI11l11IIl1IllllI);
      Registry.register(Registries.SOUND_EVENT, this.llI11lI1ll1.id(), this.llI11lI1ll1);
   }

   public void NbtItemFilter(boolean var1) {
      this.II1Il11l111II11IIl(var1 ? this.l11111Illl1IIlIIllIl1IIl1l : this.ll1I1lIIIllIII111, Interface.hr.volume.IlIIl1IIl1IlI1IIl1Il1(), 1.0F);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void IIlII11l1I1I11ll() {
      this.II1Il11l111II11IIl(this.Il1I11lIIlIlll1IlllIIlIlIl, Interface.hr.volume.IlIIl1IIl1IlI1IIl1Il1() * 0.7F, 1.0F);
   }

   @Generated
   public SoundEvent IlIlIll111() {
      return this.Il1I11lIIlIlll1IlllIIlIlIl;
   }

   public SoundEvent PotionItemFilter() {
      return null;
   }

   @Generated
   public SoundEvent llI1ll1l1l11lIIlIlI111() {
      return this.IlIIlII1IIlll111;
   }

   @Generated
   public SoundEvent Ill11IllI1() {
      return this.ll1l1IlII;
   }

   @Generated
   public SoundEvent I111l1Il11l1l() {
      return this.II1II11I1l11Illl1IIlI1lIIll1lI;
   }

   @Generated
   public SoundEvent I111111II11l() {
      return this.ll1I1lIIIllIII111;
   }

   public void II1I1III1IIlI1IlI() {
      this.II1Il11l111II11IIl(this.llI11lI1ll1, Interface.hr.volume.IlIIl1IIl1IlI1IIl1Il1() * 0.55F, 1.0F);
   }

   @Generated
   public SoundEvent IIIll1llIlI1Il1Il1IIlII1() {
      return this.llI11lI1ll1;
   }

   public void lIIIII1IIlIll1Il11() {
      this.II1Il11l111II11IIl(this.IIIIl1I1lIlIlI11l11IIl1IllllI, Interface.hr.volume.IlIIl1IIl1IlI1IIl1Il1() * 0.6F, 1.0F);
   }

   public void PotionItemFilter(boolean var1) {
      this.II1Il11l111II11IIl(var1 ? this.IlII11I111II111l1I1I : this.l1111I1l11lI11lI1II11llllI, Interface.hr.volume.IlIIl1IIl1IlI1IIl1Il1() * 0.8F, 1.0F);
   }

   public void l1IIIIl1lII1IlIIIll1(int var1, int var2) {
      float var3 = var2 > 1 ? (float)var1 / (var2 - 1) : 0.0F;
      this.II1Il11l111II11IIl(this.II1II11I1l11Illl1IIlI1lIIll1lI, Interface.hr.volume.IlIIl1IIl1IlI1IIl1Il1() * 0.6F, 0.94F + var3 * 0.2F);
   }

   public void I1II1Il1I1ll11Il1I1llI11(float var1) {
      this.II1Il11l111II11IIl(this.IlIIlII1IIlll111, Interface.hr.volume.IlIIl1IIl1IlI1IIl1Il1() * 0.5F, 0.92F + MathHelper.clamp(var1, 0.0F, 1.0F) * 0.28F);
   }

   public void lIIl111111l1I11l11I11l1l1Il() {
      this.II1Il11l111II11IIl(this.IIlI1I11l1I11II1Ill11I, Interface.hr.volume.IlIIl1IIl1IlI1IIl1Il1() * 0.65F, 1.0F);
   }

   public void II1Il11l111II11IIl(SoundEvent var1, float var2, float var3) {
      GC.getSoundManager().play(PositionedSoundInstance.ui(var1, var3, var2));
   }

   public void IlIlIIl1ll11() {
      float var1 = Interface.hr.volume.IlIIl1IIl1IlI1IIl1Il1();
      this.II1Il11l111II11IIl(this.IlI1l1IIlIlI1llI1IllI1II1, var1 * 0.5F, 0.95F);
      this.II1Il11l111II11IIl(this.l1111I1l11lI11lI1II11llllI, var1 * 0.3F, 0.8F);
   }

   public void II1Il11l111II11IIl(SoundEvent var1) {
      if (__avt == 23070) {
         this.II1Il11l111II11IIl(var1, Interface.hr.volume.IlIIl1IIl1IlI1IIl1Il1(), 1.0F);
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public SoundEvent ll1l1IIlIII1111() {
      return this.IIlI1I11l1I11II1Ill11I;
   }

   public void ll1IIl1l1IlIIIl() {
      if (__avt == 23070) {
         float var1 = Interface.hr.volume.IlIIl1IIl1IlI1IIl1Il1();
         this.II1Il11l111II11IIl(this.l1111I1l11lI11lI1II11llllI, var1 * 0.75F, 0.9F);
         this.II1Il11l111II11IIl(this.IlI1l1IIlIlI1llI1IllI1II1, var1 * 0.45F, 1.5F);
      } else {
         throw new IllegalStateException();
      }
   }
}
