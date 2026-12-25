package com.viaversion.viafabricplus.features.recipe;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import com.google.common.collect.ImmutableMultimap.Builder;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;
import net.minecraft.class_1860;
import net.minecraft.class_1937;
import net.minecraft.class_3956;
import net.minecraft.class_5321;
import net.minecraft.class_8786;
import net.minecraft.class_9695;

public final class RecipeManager1_11_2 {
   private final Multimap<class_3956<?>, class_8786<?>> recipesByType;
   private final Map<class_5321<class_1860<?>>, class_8786<?>> recipesById;

   public RecipeManager1_11_2(Iterable<class_8786<?>> recipes) {
      Builder<class_3956<?>, class_8786<?>> recipesByTypeBuilder = ImmutableMultimap.builder();
      com.google.common.collect.ImmutableMap.Builder<class_5321<class_1860<?>>, class_8786<?>> recipesByIdBuilder = ImmutableMap.builder();

      for (class_8786<?> recipeEntry : recipes) {
         class_3956<?> recipeType = recipeEntry.comp_1933().method_17716();
         recipesByTypeBuilder.put(recipeType, recipeEntry);
         recipesByIdBuilder.put(recipeEntry.comp_1932(), recipeEntry);
      }

      this.recipesByType = recipesByTypeBuilder.build();
      this.recipesById = recipesByIdBuilder.build();
   }

   public <I extends class_9695, T extends class_1860<I>> Optional<class_8786<T>> getFirstMatch(class_3956<T> type, I input, class_1937 world) {
      return input.method_59987()
         ? Optional.empty()
         : this.recipesByType.get(type).stream().map(e -> (class_8786<T>)e).filter(recipe -> recipe.comp_1933().method_8115(input, world)).findFirst();
   }

   public Optional<class_8786<?>> get(class_5321<class_1860<?>> id) {
      return Optional.ofNullable(this.recipesById.get(id));
   }

   public Collection<class_8786<?>> values() {
      return this.recipesById.values();
   }

   public Stream<class_5321<class_1860<?>>> keys() {
      return this.recipesById.keySet().stream();
   }
}
