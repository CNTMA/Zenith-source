package com.viaversion.viafabricplus.protocoltranslator.impl.provider.viaversion;

import com.viaversion.viaversion.api.minecraft.signature.SignableCommandArgumentsProvider;
import com.viaversion.viaversion.util.Pair;
import java.util.Collections;
import java.util.List;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_7644;

public final class ViaFabricPlusCommandArgumentsProvider extends SignableCommandArgumentsProvider {
   public List<Pair<String, String>> getSignableArguments(String command) {
      class_634 network = class_310.method_1551().method_1562();
      return network != null
         ? class_7644.method_45043(network.method_2886().parse(command, network.method_2875()))
            .comp_974()
            .stream()
            .map(function -> new Pair(function.method_45046(), function.comp_1089()))
            .toList()
         : Collections.emptyList();
   }
}
