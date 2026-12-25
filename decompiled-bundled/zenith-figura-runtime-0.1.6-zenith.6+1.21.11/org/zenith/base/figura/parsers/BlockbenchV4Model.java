package org.zenith.base.figura.parsers;

import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapterFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2519;
import org.jetbrains.annotations.Nullable;
import org.zenith.base.figura.math.vector.FiguraVec3;

public class BlockbenchV4Model extends BlockbenchCommonTypes.ModelFormat {
   private static final FiguraVec3 ZERO = FiguraVec3.of(0.0, 0.0, 0.0);
   BlockbenchCommonTypes.IntPair resolution;
   List<BlockbenchCommonTypes.Element> elements;
   List<BlockbenchV4Model.OutlinerItem> outliner;
   List<BlockbenchCommonTypes.Texture> textures;
   List<BlockbenchCommonTypes.Animation> animations;
   List<BlockbenchCommonTypes.Collection> collections;
   public static final IllegalStateException WRONG_FORMAT = new IllegalStateException("Tried to execute the v4 parser on a model file of a different version");
   public static final JsonDeserializer<BlockbenchV4Model> MODEL_DESERIALIZER = (json, typeOfT, context) -> {
      JsonObject obj = json.getAsJsonObject();
      BlockbenchV4Model instance = new BlockbenchV4Model();
      JsonObject meta = obj.getAsJsonObject("meta");
      instance.formatVersion = meta.get("format_version").getAsString();
      instance.modelFormat = meta.get("model_format").getAsString();
      if (!instance.formatVersion.startsWith("4.")) {
         throw WRONG_FORMAT;
      }

      JsonObject resolution = obj.getAsJsonObject("resolution");
      instance.resolution = new BlockbenchCommonTypes.IntPair(resolution.get("width").getAsInt(), resolution.get("height").getAsInt());
      instance.elements = new ArrayList<>();
      if (obj.has("elements")) {
         for (JsonElement item : obj.getAsJsonArray("elements")) {
            instance.elements.add((BlockbenchCommonTypes.Element)context.deserialize(item, BlockbenchCommonTypes.Element.class));
         }
      }

      instance.outliner = new ArrayList<>();
      if (obj.has("outliner")) {
         for (JsonElement item : obj.getAsJsonArray("outliner")) {
            instance.outliner.add((BlockbenchV4Model.OutlinerItem)context.deserialize(item, BlockbenchV4Model.OutlinerItem.class));
         }
      }

      instance.textures = new ArrayList<>();
      if (obj.has("textures")) {
         for (JsonElement item : obj.getAsJsonArray("textures")) {
            instance.textures.add((BlockbenchCommonTypes.Texture)context.deserialize(item, BlockbenchCommonTypes.Texture.class));
         }
      }

      instance.animations = new ArrayList<>();
      if (obj.has("animations")) {
         for (JsonElement item : obj.getAsJsonArray("animations")) {
            instance.animations.add((BlockbenchCommonTypes.Animation)context.deserialize(item, BlockbenchCommonTypes.Animation.class));
         }
      }

      instance.collections = new ArrayList<>();
      if (obj.has("collections")) {
         for (JsonElement item : obj.getAsJsonArray("collections")) {
            instance.collections.add((BlockbenchCommonTypes.Collection)context.deserialize(item, BlockbenchCommonTypes.Collection.class));
         }
      }

      return instance;
   };

   @Override
   public Map<String, BlockbenchCommonTypes.UUIDReferable> getAllReferences() {
      Map<String, BlockbenchCommonTypes.UUIDReferable> refs = new HashMap<>();

      for (BlockbenchCommonTypes.Element element : this.elements) {
         refs.put(element.uuid, element);
      }

      for (BlockbenchV4Model.OutlinerItem item : this.outliner) {
         item.fillContainedRefs(refs);
      }

      return refs;
   }

   @Override
   public class_2487 convert(BlockbenchParser2.Intermediary target) {
      target.defaultRes = this.resolution;
      target.loadTextures(this.textures);

      for (BlockbenchCommonTypes.Element element : this.elements) {
         target.elements.put(element.uuid, element);
      }

      target.referents.putAll(this.getAllReferences());
      target.loadAnimations(this.animations);
      target.loadCollections(this.collections);
      class_2487 tag = new class_2487();
      tag.method_10582("name", target.name);
      BlockbenchCommonTypes.parseParent(target.name, tag);
      class_2499 chld = new class_2499();

      for (BlockbenchV4Model.OutlinerItem item : this.outliner) {
         class_2487 itemTag = item.toNBT(target);
         if (itemTag != null) {
            chld.add(itemTag);
         }
      }

      tag.method_10566("chld", chld);
      class_2499 cn = new class_2499();

      for (BlockbenchParser2.Intermediary.CollectionRepresentation collRep : target.collections) {
         cn.add(class_2519.method_23256(collRep.name));
      }

      tag.method_10566("cn", cn);
      return tag;
   }

   public abstract static class OutlinerItem implements BlockbenchCommonTypes.NBTRepresentation<class_2487> {
      public static final TypeAdapterFactory ADAPTER_FACTORY = new GsonTypeByField<>(
            BlockbenchV4Model.OutlinerItem.class, e -> e.isJsonObject() ? "group" : "element"
         )
         .bind("group", BlockbenchV4Model.OutlinerItem.Group.class)
         .bind("element", BlockbenchV4Model.OutlinerItem.Element.class);
      final String uuid;

      @Nullable
      public abstract class_2487 toNBT(BlockbenchParser2.Intermediary var1);

      public OutlinerItem(String uuid) {
         this.uuid = uuid;
      }

      public abstract void fillContainedRefs(Map<String, BlockbenchCommonTypes.UUIDReferable> var1);

      public static final class Element extends BlockbenchV4Model.OutlinerItem {
         public static final JsonDeserializer<BlockbenchV4Model.OutlinerItem.Element> DESERIALIZER = (json, typeOfT, context) -> new BlockbenchV4Model.OutlinerItem.Element(
            json.getAsString()
         );

         public Element(String uuid) {
            super(uuid);
         }

         @Override
         public void fillContainedRefs(Map<String, BlockbenchCommonTypes.UUIDReferable> to) {
         }

         @Nullable
         @Override
         public class_2487 toNBT(BlockbenchParser2.Intermediary context) {
            BlockbenchCommonTypes.Element ref = context.elements.get(this.uuid);
            return ref == null ? null : ref.toNBT(context);
         }
      }

      public static final class Group extends BlockbenchV4Model.OutlinerItem implements BlockbenchCommonTypes.UUIDReferable {
         @Nullable
         final List<BlockbenchV4Model.OutlinerItem> children = new ArrayList<>();
         String name;
         @Nullable
         Boolean visibility;
         @Nullable
         Boolean export;
         FiguraVec3 origin;
         FiguraVec3 rotation;

         public Group(String uuid) {
            super(uuid);
         }

         @Override
         public void fillContainedRefs(Map<String, BlockbenchCommonTypes.UUIDReferable> to) {
            to.put(this.uuid, this);
            if (this.children != null) {
               this.children.forEach(it -> it.fillContainedRefs(to));
            }
         }

         @Override
         public String getUUID() {
            return this.uuid;
         }

         @Nullable
         @Override
         public class_2487 toNBT(BlockbenchParser2.Intermediary context) {
            if (Boolean.FALSE.equals(this.export)) {
               return null;
            }

            class_2487 tag = new class_2487();
            tag.method_10582("name", this.name);
            if (Boolean.FALSE.equals(this.visibility)) {
               tag.method_10556("vsb", false);
            }

            if (this.origin != null && !this.origin.equals(BlockbenchV4Model.ZERO)) {
               tag.method_10566("piv", BlockbenchCommonTypes.vecToList(this.origin));
            }

            if (this.rotation != null && !this.rotation.equals(BlockbenchV4Model.ZERO)) {
               tag.method_10566("rot", BlockbenchCommonTypes.vecToList(this.rotation));
            }

            BlockbenchCommonTypes.parseParent(this.name, tag);
            if (this.children != null) {
               class_2499 chld = new class_2499();

               for (BlockbenchV4Model.OutlinerItem child : this.children) {
                  class_2487 childTag = child.toNBT(context);
                  if (childTag != null) {
                     if (childTag.method_10545("vsb") && Objects.equals(this.visibility, childTag.method_68566("vsb", false))) {
                        childTag.method_10551("vsb");
                     }

                     chld.add(childTag);
                  }
               }

               if (!chld.isEmpty()) {
                  tag.method_10566("chld", chld);
               }
            }

            Set<BlockbenchParser2.Intermediary.AnimationRepresentation> animations = context.animationsByElement.get(this.uuid);
            if (animations != null) {
               class_2499 anim = new class_2499();

               for (BlockbenchParser2.Intermediary.AnimationRepresentation animation : animations) {
                  BlockbenchCommonTypes.Animator animator = animation.partAnimators.get(this.uuid);
                  if (animator == null) {
                     throw new RuntimeException("inconsistent state!! animationsByElement indicated an animator, but none actually present");
                  }

                  class_2487 attachment = animator.getNBT(animation, false);
                  if (attachment != null) {
                     anim.add(attachment);
                  }
               }

               tag.method_10566("anim", anim);
            }

            BlockbenchCommonTypes.attachCollections(context, this.uuid, tag);
            return tag;
         }
      }
   }
}
