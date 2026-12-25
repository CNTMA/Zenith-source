package org.zenith;

import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormatElement.Type;
import com.mojang.blaze3d.vertex.VertexFormatElement.Usage;

public final class Il111IllIIlIIIIIlIIl1Il {
   public static final VertexFormatElement VN = VertexFormatElement.register(8, 0, Type.FLOAT, Usage.GENERIC, 4);
   public static final VertexFormatElement VO = VertexFormatElement.register(9, 0, Type.FLOAT, Usage.GENERIC, 2);
   public static final VertexFormat VP = VertexFormat.builder()
      .add("Position", VertexFormatElement.POSITION)
      .add("Color", VertexFormatElement.COLOR)
      .add("UV0", VertexFormatElement.UV0)
      .add("Radii", VN)
      .add("Params", VO)
      .build();
   private static final int __avt = __aetherealVaultGate();

   private Il111IllIIlIIIIIlIIl1Il() {
   }

   private static int __aetherealVaultGate() {
      return 0;
   }
}
