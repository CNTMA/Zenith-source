package com.viaversion.viafabricplus.features.recipe;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.protocoltranslator.impl.ViaFabricPlusMappingDataLoader;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersionRange;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_1703;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1848;
import net.minecraft.class_1849;
import net.minecraft.class_1850;
import net.minecraft.class_1851;
import net.minecraft.class_1855;
import net.minecraft.class_1856;
import net.minecraft.class_1860;
import net.minecraft.class_1861;
import net.minecraft.class_1867;
import net.minecraft.class_1869;
import net.minecraft.class_1872;
import net.minecraft.class_1876;
import net.minecraft.class_1935;
import net.minecraft.class_2653;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3545;
import net.minecraft.class_3861;
import net.minecraft.class_3955;
import net.minecraft.class_3956;
import net.minecraft.class_4317;
import net.minecraft.class_5321;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_7709;
import net.minecraft.class_7710;
import net.minecraft.class_7923;
import net.minecraft.class_7924;
import net.minecraft.class_8566;
import net.minecraft.class_8786;
import net.minecraft.class_8957;
import net.minecraft.class_9694;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;

public final class Recipes1_11_2 {
   private static final List<class_3545<Recipes1_11_2.LegacyRecipe, ProtocolVersionRange>> LEGACY_RECIPES = new ArrayList<>();
   private static RecipeManager1_11_2 RECIPE_MANAGER;

   public static void init() {
      if (!LEGACY_RECIPES.isEmpty()) {
         throw new IllegalStateException("Recipes1_11_2 is already initialized");
      }

      for (JsonElement recipeElement : ViaFabricPlusMappingDataLoader.INSTANCE.loadData("recipes-1.11.2.json").getAsJsonArray("")) {
         String type = recipeElement.getAsJsonObject().get("type").getAsString();
         ProtocolVersionRange versionRange = ProtocolVersionRange.fromString(recipeElement.getAsJsonObject().get("version").getAsString());
         switch (type) {
            case "shaped":
               LEGACY_RECIPES.add(new class_3545(Recipes1_11_2.LegacyShapedRecipe.fromJson(recipeElement.getAsJsonObject()), versionRange));
               break;
            case "shapeless":
               LEGACY_RECIPES.add(new class_3545(Recipes1_11_2.LegacyShapelessRecipe.fromJson(recipeElement.getAsJsonObject()), versionRange));
               break;
            case "smelting":
               LEGACY_RECIPES.add(new class_3545(Recipes1_11_2.LegacySmeltingRecipe.fromJson(recipeElement.getAsJsonObject()), versionRange));
               break;
            default:
               throw new IllegalArgumentException("Unknown recipe type: " + type);
         }
      }
   }

   public static RecipeManager1_11_2 getRecipeManager() {
      if (RECIPE_MANAGER == null) {
         List<class_8786<?>> recipes = new ArrayList<>();

         for (int i = 0; i < LEGACY_RECIPES.size(); i++) {
            class_3545<Recipes1_11_2.LegacyRecipe, ProtocolVersionRange> legacyRecipe = LEGACY_RECIPES.get(i);
            if (((ProtocolVersionRange)legacyRecipe.method_15441()).contains(ProtocolTranslator.getTargetVersion())) {
               class_5321<class_1860<?>> key = class_5321.method_29179(class_7924.field_52178, class_2960.method_60655("viafabricplus", "recipe/" + i));
               switch ((Recipes1_11_2.LegacyRecipe)legacyRecipe.method_15442()) {
                  case Recipes1_11_2.LegacyShapedRecipe legacyShapedRecipe:
                     Map<Character, class_1856> ingredients = new HashMap<>();

                     for (Entry<Character, List<class_1792>> entry : legacyShapedRecipe.legend.entrySet()) {
                        class_1935[] items = new class_1935[entry.getValue().size()];

                        for (int j = 0; j < entry.getValue().size(); j++) {
                           items[j] = (class_1935)entry.getValue().get(j);
                        }

                        ingredients.put(entry.getKey(), class_1856.method_8091(items));
                     }

                     class_1799 output = legacyShapedRecipe.result.toItemStack();
                     class_3955 recipe = new class_1869(
                        legacyShapedRecipe.group, class_7710.field_40251, class_8957.method_55085(ingredients, legacyShapedRecipe.pattern), output, false
                     );
                     recipes.add(new class_8786(key, recipe));
                     break;
                  case Recipes1_11_2.LegacyShapelessRecipe legacyShapelessRecipe:
                     class_1799 output = legacyShapelessRecipe.result.toItemStack();
                     List<class_1856> ingredients = new ArrayList<>();

                     for (List<class_1792> ingredientIds : legacyShapelessRecipe.ingredients) {
                        class_1935[] items = new class_1935[ingredientIds.size()];

                        for (int j = 0; j < ingredientIds.size(); j++) {
                           items[j] = (class_1935)ingredientIds.get(j);
                        }

                        ingredients.add(class_1856.method_8091(items));
                     }

                     class_3955 recipe = new class_1867(legacyShapelessRecipe.group, class_7710.field_40251, output, ingredients);
                     recipes.add(new class_8786(key, recipe));
                     break;
                  case Recipes1_11_2.LegacySmeltingRecipe legacySmeltingRecipe:
                     class_1799 output = legacySmeltingRecipe.result.toItemStack();
                     class_1935[] inputItems = new class_1935[legacySmeltingRecipe.input.size()];

                     for (int j = 0; j < legacySmeltingRecipe.input.size(); j++) {
                        inputItems[j] = (class_1935)legacySmeltingRecipe.input.get(j);
                     }

                     class_1856 input = class_1856.method_8091(inputItems);
                     class_3861 recipe = new class_3861("", class_7709.field_40244, input, output, legacySmeltingRecipe.experience, 200);
                     recipes.add(new class_8786(key, recipe));
                     break;
                  default:
                     throw new IllegalStateException("Unknown legacy recipe type: " + ((Recipes1_11_2.LegacyRecipe)legacyRecipe.method_15442()).getClass());
               }
            }
         }

         List<class_3955> specialRecipes = new ArrayList<>();
         if (ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(LegacyProtocolVersion.r1_4_2)) {
            specialRecipes.add(new class_1849(class_7710.field_40251));
            specialRecipes.add(new class_1855(class_7710.field_40251));
            specialRecipes.add(new class_1861(class_7710.field_40251));
         }

         if (ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(LegacyProtocolVersion.r1_4_6tor1_4_7)) {
            specialRecipes.add(new class_1851(class_7710.field_40251));
         }

         if (ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_11)) {
            specialRecipes.add(new ShulkerBoxColoringRecipe(class_7710.field_40251));
         }

         if (ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_9)) {
            specialRecipes.add(new class_1876(class_7710.field_40251));
            specialRecipes.add(new class_1872(class_7710.field_40251));
         }

         if (ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_8)) {
            specialRecipes.add(new class_4317(class_7710.field_40251));
            specialRecipes.add(new class_1848(class_7710.field_40251));
            specialRecipes.add(new AddBannerPatternRecipe(class_7710.field_40251));
         }

         if (ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_7_2)) {
            specialRecipes.add(new class_1850(class_7710.field_40251));
         }

         for (class_3955 specialRecipe : specialRecipes) {
            class_5321<class_1860<?>> key = class_5321.method_29179(
               class_7924.field_52178,
               class_2960.method_60655(
                  "viafabricplus", "recipe/special_" + specialRecipe.getClass().getSimpleName().replace("Recipe", "").toLowerCase(Locale.ROOT)
               )
            );
            recipes.add(new class_8786(key, specialRecipe));
         }

         RECIPE_MANAGER = new RecipeManager1_11_2(recipes);
      }

      return RECIPE_MANAGER;
   }

   public static void reset() {
      RECIPE_MANAGER = null;
   }

   public static void setCraftingResultSlot(int syncId, class_1703 screenHandler, class_8566 inventory) {
      class_634 network = class_310.method_1551().method_1562();
      class_638 world = class_310.method_1551().field_1687;
      class_9694 input = inventory.method_59961();
      class_1799 result = getRecipeManager()
         .getFirstMatch(class_3956.field_17545, input, world)
         .map(recipe -> ((class_3955)recipe.comp_1933()).method_8116(input, network.method_29091()))
         .orElse(class_1799.field_8037);
      network.method_11109(new class_2653(syncId, screenHandler.method_37421(), 0, result));
   }

   private static class_1792 getItemById(class_2960 id) {
      class_1792 item = (class_1792)class_7923.field_41178.method_17966(id).orElse(null);
      if (item == null) {
         throw new IllegalStateException("Unknown item: " + id.toString());
      } else {
         return item;
      }
   }

   private sealed interface LegacyRecipe permits Recipes1_11_2.LegacyShapedRecipe, Recipes1_11_2.LegacyShapelessRecipe, Recipes1_11_2.LegacySmeltingRecipe {
   }

   private record LegacyShapedRecipe(String group, Recipes1_11_2.RecipeItemStack result, List<String> pattern, Map<Character, List<class_1792>> legend)
      implements Recipes1_11_2.LegacyRecipe {
      public static Recipes1_11_2.LegacyShapedRecipe fromJson(JsonObject obj) {
         String group = obj.has("group") ? obj.get("group").getAsString() : "";
         Recipes1_11_2.RecipeItemStack result = Recipes1_11_2.RecipeItemStack.fromJson(obj.getAsJsonObject("result"));
         List<String> pattern = new ArrayList<>();

         for (JsonElement element : obj.getAsJsonArray("pattern")) {
            pattern.add(element.getAsString());
         }

         Map<Character, List<class_1792>> legend = new HashMap<>();

         for (Entry<String, JsonElement> entry : obj.getAsJsonObject("legend").entrySet()) {
            char key = entry.getKey().charAt(0);
            List<class_1792> items = new ArrayList<>();

            for (JsonElement itemId : entry.getValue().getAsJsonArray()) {
               items.add(Recipes1_11_2.getItemById(class_2960.method_60654(itemId.getAsString())));
            }

            legend.put(key, items);
         }

         return new Recipes1_11_2.LegacyShapedRecipe(group, result, pattern, legend);
      }
   }

   private record LegacyShapelessRecipe(String group, Recipes1_11_2.RecipeItemStack result, List<List<class_1792>> ingredients)
      implements Recipes1_11_2.LegacyRecipe {
      public static Recipes1_11_2.LegacyShapelessRecipe fromJson(JsonObject obj) {
         String group = obj.has("group") ? obj.get("group").getAsString() : "";
         Recipes1_11_2.RecipeItemStack result = Recipes1_11_2.RecipeItemStack.fromJson(obj.getAsJsonObject("result"));
         List<List<class_1792>> ingredients = new ArrayList<>();

         for (JsonElement element : obj.getAsJsonArray("ingredients")) {
            List<class_1792> items = new ArrayList<>();

            for (JsonElement itemId : element.getAsJsonArray()) {
               items.add(Recipes1_11_2.getItemById(class_2960.method_60654(itemId.getAsString())));
            }

            ingredients.add(items);
         }

         return new Recipes1_11_2.LegacyShapelessRecipe(group, result, ingredients);
      }
   }

   private record LegacySmeltingRecipe(String group, Recipes1_11_2.RecipeItemStack result, List<class_1792> input, float experience)
      implements Recipes1_11_2.LegacyRecipe {
      public static Recipes1_11_2.LegacySmeltingRecipe fromJson(JsonObject obj) {
         String group = obj.has("group") ? obj.get("group").getAsString() : "";
         Recipes1_11_2.RecipeItemStack result = Recipes1_11_2.RecipeItemStack.fromJson(obj.getAsJsonObject("result"));
         List<class_1792> input = new ArrayList<>();

         for (JsonElement element : obj.getAsJsonArray("input")) {
            input.add(Recipes1_11_2.getItemById(class_2960.method_60654(element.getAsString())));
         }

         float experience = obj.get("experience").getAsFloat();
         return new Recipes1_11_2.LegacySmeltingRecipe(group, result, input, experience);
      }
   }

   private record RecipeItemStack(class_1792 item, int count) {
      private static Recipes1_11_2.RecipeItemStack fromJson(JsonObject obj) {
         class_2960 id = class_2960.method_60654(obj.get("id").getAsString());
         int count = obj.has("count") ? obj.get("count").getAsInt() : 1;
         return new Recipes1_11_2.RecipeItemStack(Recipes1_11_2.getItemById(id), count);
      }

      private class_1799 toItemStack() {
         return new class_1799(this.item, this.count);
      }
   }
}
