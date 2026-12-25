package dev.kosmx.playerAnim.minecraftApi.codec;

import dev.kosmx.playerAnim.api.IPlayable;
import java.io.IOException;
import java.io.OutputStream;
import net.minecraft.class_2960;
import org.jetbrains.annotations.NotNull;

public interface AnimationCodec<T extends IPlayable> extends AnimationEncoder<T>, AnimationDecoder<T> {
   @Override
   default void encode(@NotNull OutputStream output, @NotNull class_2960 location, @NotNull T animation) throws IOException {
      throw new UnsupportedOperationException();
   }

   @NotNull
   String getFormatName();

   @NotNull
   String getExtension();
}
