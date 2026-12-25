package dev.kosmx.playerAnim.minecraftApi;

import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.mojang.serialization.JsonOps;
import dev.kosmx.playerAnim.api.IPlayable;
import dev.kosmx.playerAnim.minecraftApi.codec.AnimationCodecs;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_11341;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3298;
import net.minecraft.class_3300;
import net.minecraft.class_5455;
import net.minecraft.class_8824;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public final class PlayerAnimationRegistry {
   private static final HashMap<class_2960, IPlayable> animations = new HashMap<>();
   private static final Logger logger = LoggerFactory.getLogger(PlayerAnimationRegistry.class);
   public static final class_2960 KEY = class_2960.method_60655("playeranimator", "animation");

   @Nullable
   public static IPlayable getAnimation(@NotNull class_2960 identifier) {
      return animations.get(identifier);
   }

   @NotNull
   public static Optional<IPlayable> getAnimationOptional(@NotNull class_2960 identifier) {
      return Optional.ofNullable(getAnimation(identifier));
   }

   public static Map<class_2960, IPlayable> getAnimations() {
      return Map.copyOf(animations);
   }

   @NotNull
   public static Map<String, IPlayable> getModAnimations(@NotNull String modid) {
      HashMap<String, IPlayable> map = new HashMap<>();

      for (Entry<class_2960, IPlayable> entry : animations.entrySet()) {
         if (entry.getKey().method_12836().equals(modid)) {
            map.put(entry.getKey().method_12832(), entry.getValue());
         }
      }

      return map;
   }

   @Internal
   public static void resourceLoaderCallback(@NotNull class_3300 manager) {
      animations.clear();

      for (Entry<class_2960, class_3298> resource : manager.method_14488("player_animations", ignore -> true).entrySet()) {
         String extension = AnimationCodecs.getExtension(resource.getKey().method_12832());
         if (extension != null) {
            for (IPlayable animation : AnimationCodecs.deserialize(extension, () -> {
               try {
                  return resource.getValue().method_14482();
               } catch (IOException e) {
                  throw new RuntimeException(e);
               }
            })) {
               animations.put(class_2960.method_60655(resource.getKey().method_12836(), serializeTextToString(animation.getName())), animation);
            }
         }
      }

      for (Entry<class_2960, class_3298> resource : manager.method_14488("player_animation", ignore -> true).entrySet()) {
         String extension = AnimationCodecs.getExtension(resource.getKey().method_12832());
         if (extension != null) {
            logger.warn(
               "[WARNING FOR MOD DEVS] Animation {} is in wrong directory: \"player_animation\", please place it in \"player_animations\".",
               resource.getKey().method_12832()
            );

            for (IPlayable animation : AnimationCodecs.deserialize(extension, () -> {
               try {
                  return resource.getValue().method_14482();
               } catch (IOException e) {
                  throw new RuntimeException(e);
               }
            })) {
               animations.put(class_2960.method_60655(resource.getKey().method_12836(), serializeTextToString(animation.getName())), animation);
            }
         }
      }
   }

   public static String serializeTextToString(String arg) {
      try {
         JsonElement jsonElement = class_11341.method_71360(arg);
         class_2561 component = (class_2561)class_8824.field_46597
            .parse(class_5455.field_40585.method_57093(JsonOps.INSTANCE), jsonElement)
            .getOrThrow(JsonParseException::new);
         if (component != null) {
            return component.getString();
         }
      } catch (Exception var3) {
      }

      return arg.replace("\"", "");
   }
}
