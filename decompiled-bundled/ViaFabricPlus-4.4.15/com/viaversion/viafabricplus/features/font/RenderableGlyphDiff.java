package com.viaversion.viafabricplus.features.font;

import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.nbt.tag.MixedListTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.protocoltranslator.impl.ViaFabricPlusMappingDataLoader;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.Map.Entry;

public final class RenderableGlyphDiff {
   private static final Int2ObjectMap<ProtocolVersion> RENDERABLE_GLYPH_DIFF_LEGACY = new Int2ObjectOpenHashMap();
   private static final Int2ObjectMap<ProtocolVersion> RENDERABLE_GLYPH_DIFF = new Int2ObjectOpenHashMap();

   public static void init() {
      CompoundTag glyphs = ViaFabricPlusMappingDataLoader.INSTANCE.loadNBT("renderable-glyphs.nbt");
      fill(glyphs.getCompoundTag("legacy"), RENDERABLE_GLYPH_DIFF_LEGACY);
      fill(glyphs.getCompoundTag("unihex"), RENDERABLE_GLYPH_DIFF);
   }

   private static void fill(CompoundTag glyphs, Int2ObjectMap<ProtocolVersion> map) {
      for (Entry<String, Tag> entry : glyphs) {
         ProtocolVersion version = ProtocolVersion.getClosest(entry.getKey());
         if (version == null) {
            throw new IllegalStateException("Unknown protocol version: " + entry.getKey());
         }

         for (Tag i : (MixedListTag)entry.getValue()) {
            if (i instanceof IntTag intTag) {
               map.put(intTag.asInt(), version);
            } else if (i instanceof CompoundTag compoundTag) {
               int from = compoundTag.getInt("from");
               int to = compoundTag.getInt("to");

               for (int j = from; j <= to; j++) {
                  map.put(j, version);
               }
            }
         }
      }
   }

   public static boolean isGlyphRenderable(int codePoint) {
      ProtocolVersion targetVersion = ProtocolTranslator.getTargetVersion();
      return targetVersion.newerThanOrEqualTo(ProtocolVersion.v1_20)
         ? !RENDERABLE_GLYPH_DIFF.containsKey(codePoint) || targetVersion.newerThanOrEqualTo((ProtocolVersion)RENDERABLE_GLYPH_DIFF.get(codePoint))
         : RENDERABLE_GLYPH_DIFF_LEGACY.containsKey(codePoint)
            && targetVersion.newerThanOrEqualTo((ProtocolVersion)RENDERABLE_GLYPH_DIFF_LEGACY.get(codePoint));
   }
}
