package com.viaversion.viafabricplus.injection.mixin.features.footstep_particle;

import com.viaversion.viafabricplus.features.footstep_particle.FootStepParticle1_12_2;
import com.viaversion.viaversion.api.data.FullMappingsBase;
import com.viaversion.viaversion.api.data.Mappings;
import com.viaversion.viaversion.api.data.ParticleMappings;
import com.viaversion.viaversion.api.data.MappingDataLoader.IdentifiersPair;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ParticleMappings.class)
public abstract class MixinParticleMappings extends FullMappingsBase {
   public MixinParticleMappings(IdentifiersPair identifiersPair, Mappings mappings) {
      super(identifiersPair, mappings);
   }

   public int getNewId(int id) {
      return id == FootStepParticle1_12_2.RAW_ID ? id : super.getNewId(id);
   }

   public String mappedIdentifier(int mappedId) {
      return mappedId == FootStepParticle1_12_2.RAW_ID ? "" : super.mappedIdentifier(mappedId);
   }
}
