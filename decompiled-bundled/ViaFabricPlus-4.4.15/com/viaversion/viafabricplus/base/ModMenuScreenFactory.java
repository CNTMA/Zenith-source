package com.viaversion.viafabricplus.base;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import com.viaversion.viafabricplus.screen.impl.ProtocolSelectionScreen;

public final class ModMenuScreenFactory implements ModMenuApi {
   public ConfigScreenFactory<?> getModConfigScreenFactory() {
      return screen -> ProtocolSelectionScreen.INSTANCE.get(screen);
   }
}
