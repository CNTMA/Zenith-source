package org.zenith.client.screens.nlgui;

import org.zenith.ll1111Il1l1l1lII111;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public interface MouseBindTarget {
   boolean bindMouse(ll1111Il1l1l1lII111 var1);

   static boolean bindable(ll1111Il1l1l1lII111 var0) {
      return var0 != null && var0.II11llI1lllIII11llIIllIIIIl() >= ll1111Il1l1l1lII111.wb.II11llI1lllIII11llIIllIIIIl();
   }
}
