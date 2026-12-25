package org.zenith.base.figura.model;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.class_2481;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2520;
import net.minecraft.class_3532;
import org.zenith.base.figura.FiguraMod;
import org.zenith.base.figura.animation.Animation;
import org.zenith.base.figura.animation.Interpolation;
import org.zenith.base.figura.animation.Keyframe;
import org.zenith.base.figura.animation.TransformType;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.math.vector.FiguraVec2;
import org.zenith.base.figura.math.vector.FiguraVec3;
import org.zenith.base.figura.math.vector.FiguraVec4;
import org.zenith.base.figura.model.rendering.Vertex;
import org.zenith.base.figura.model.rendering.texture.FiguraTextureSet;
import org.zenith.base.figura.model.rendering.texture.RenderTypes;
import org.zenith.base.figura.runtime.RuntimeDefaults;
import org.zenith.base.figura.utils.MathUtils;

public class FiguraModelPartReader {
   private static final Map<String, FiguraVec3[]> faceData = ImmutableMap.of(
      "n",
      new FiguraVec3[]{
         FiguraVec3.of(1.0, 0.0, 0.0), FiguraVec3.of(0.0, 0.0, 0.0), FiguraVec3.of(0.0, 1.0, 0.0), FiguraVec3.of(1.0, 1.0, 0.0), FiguraVec3.of(0.0, 0.0, -1.0)
      },
      "s",
      new FiguraVec3[]{
         FiguraVec3.of(0.0, 0.0, 1.0), FiguraVec3.of(1.0, 0.0, 1.0), FiguraVec3.of(1.0, 1.0, 1.0), FiguraVec3.of(0.0, 1.0, 1.0), FiguraVec3.of(0.0, 0.0, 1.0)
      },
      "e",
      new FiguraVec3[]{
         FiguraVec3.of(1.0, 0.0, 1.0), FiguraVec3.of(1.0, 0.0, 0.0), FiguraVec3.of(1.0, 1.0, 0.0), FiguraVec3.of(1.0, 1.0, 1.0), FiguraVec3.of(1.0, 0.0, 0.0)
      },
      "w",
      new FiguraVec3[]{
         FiguraVec3.of(0.0, 0.0, 0.0), FiguraVec3.of(0.0, 0.0, 1.0), FiguraVec3.of(0.0, 1.0, 1.0), FiguraVec3.of(0.0, 1.0, 0.0), FiguraVec3.of(-1.0, 0.0, 0.0)
      },
      "u",
      new FiguraVec3[]{
         FiguraVec3.of(0.0, 1.0, 1.0), FiguraVec3.of(1.0, 1.0, 1.0), FiguraVec3.of(1.0, 1.0, 0.0), FiguraVec3.of(0.0, 1.0, 0.0), FiguraVec3.of(0.0, 1.0, 0.0)
      },
      "d",
      new FiguraVec3[]{
         FiguraVec3.of(0.0, 0.0, 0.0), FiguraVec3.of(1.0, 0.0, 0.0), FiguraVec3.of(1.0, 0.0, 1.0), FiguraVec3.of(0.0, 0.0, 1.0), FiguraVec3.of(0.0, -1.0, 0.0)
      }
   );
   private static final FiguraVec2[] uvValues = new FiguraVec2[]{
      FiguraVec2.of(0.0, 1.0), FiguraVec2.of(1.0, 1.0), FiguraVec2.of(1.0, 0.0), FiguraVec2.of(0.0, 0.0)
   };

   public static FiguraModelPart read(Avatar owner, class_2487 partCompound, List<FiguraTextureSet> textureSets, boolean smoothNormals) {
      return read(owner, partCompound, textureSets, smoothNormals, (Byte)null);
   }

   public static FiguraModelPart read(
      Avatar owner, class_2487 partCompound, List<FiguraTextureSet> textureSets, boolean smoothNormals, Byte inheritedFormatVersion
   ) {
      byte formatVersion = partCompound.method_10545("_v")
         ? partCompound.method_68562("_v", (byte)0)
         : (inheritedFormatVersion == null ? 1 : inheritedFormatVersion);
      String name = partCompound.method_68564("name", "");
      PartCustomization customization = new PartCustomization();
      customization.needsMatrixRecalculation = true;
      FiguraVec3 rot = FiguraVec3.of();
      readVec3(rot, partCompound, "rot");
      customization.setRot(rot);
      FiguraVec3 piv = FiguraVec3.of();
      readVec3(piv, partCompound, "piv");
      customization.setPivot(piv);
      if (partCompound.method_10545("primary")) {
         try {
            customization.setPrimaryRenderType(RenderTypes.valueOf(partCompound.method_68564("primary", "")));
         } catch (Exception var36) {
         }
      }

      if (partCompound.method_10545("secondary")) {
         try {
            customization.setSecondaryRenderType(RenderTypes.valueOf(partCompound.method_68564("secondary", "")));
         } catch (Exception var35) {
         }
      }

      if (partCompound.method_10545("vsb")) {
         customization.visible = partCompound.method_68566("vsb", false);
      }

      List<Integer> facesByTexture = new ArrayList<>(0);

      while (textureSets.size() > facesByTexture.size()) {
         facesByTexture.add(0);
      }

      Map<Integer, List<Vertex>> vertices = new HashMap<>();
      if (hasCubeData(partCompound)) {
         readCuboid(facesByTexture, partCompound, vertices);
         customization.partType = PartCustomization.PartType.CUBE;
      } else if (hasMeshData(partCompound)) {
         readMesh(facesByTexture, partCompound, vertices);
         customization.partType = PartCustomization.PartType.MESH;
      }

      if (partCompound.method_10545("smo")) {
         smoothNormals = partCompound.method_68566("smo", false);
      }

      if (RuntimeDefaults.FORCE_SMOOTH_AVATAR.value || smoothNormals && !vertices.isEmpty()) {
         smoothfy(vertices);
      }

      ArrayList<FiguraModelPart> children = new ArrayList<>(0);
      if (partCompound.method_10545("chld")) {
         for (class_2520 tag : partCompound.method_68569("chld")) {
            children.add(read(owner, (class_2487)tag, textureSets, smoothNormals, formatVersion));
         }
      }

      FiguraModelPart result = new FiguraModelPart(owner, name, customization, vertices, children, formatVersion);

      for (FiguraModelPart child : children) {
         child.parent = result;
      }

      result.facesByTexture = facesByTexture;
      storeTextures(result, textureSets);
      if (partCompound.method_10545("pt")) {
         try {
            result.parentType = ParentType.valueOf(partCompound.method_68564("pt", ""));
         } catch (Exception var34) {
         }
      }

      if (partCompound.method_10545("anim")) {
         for (class_2520 tag : partCompound.method_68569("anim")) {
            class_2487 compound = (class_2487)tag;
            Animation animation;
            if (compound.method_10545("id") && compound.method_10545("data") && (animation = owner.animations.get(compound.method_68083("id", 0))) != null) {
               class_2487 animNbt = compound.method_68568("data");

               for (String channelString : animNbt.method_10541()) {
                  TransformType type;
                  if ((type = switch (channelString) {
                     case "pos" -> TransformType.POSITION;
                     case "rot" -> TransformType.ROTATION;
                     case "grot" -> TransformType.GLOBAL_ROT;
                     case "scl" -> TransformType.SCALE;
                     default -> null;
                  }) != null) {
                     List<Keyframe> keyframes = new ArrayList<>();

                     for (class_2520 keyframeTag : animNbt.method_68569(channelString)) {
                        class_2487 keyframeNbt = (class_2487)keyframeTag;
                        float time = keyframeNbt.method_66563("time", 0.0F);

                        Interpolation interpolation;
                        try {
                           interpolation = Interpolation.valueOf(keyframeNbt.method_68564("int", "").toUpperCase(Locale.US));
                        } catch (Exception var38) {
                           FiguraMod.LOGGER
                              .error("Invalid interpolation type in the model {}, something is wrong with this model!", keyframeNbt.method_68564("int", ""));
                           FiguraMod.LOGGER.error("", var38);
                           continue;
                        }

                        Pair<FiguraVec3, String[]> pre = parseKeyframeData(keyframeNbt, "pre");
                        if (pre == null) {
                           pre = Pair.of(FiguraVec3.of(), null);
                        }

                        Pair<FiguraVec3, String[]> end = parseKeyframeData(keyframeNbt, "end");
                        if (end == null) {
                           end = pre;
                        }

                        FiguraVec3 bezierLeft = FiguraVec3.of();
                        FiguraVec3 bezierRight = FiguraVec3.of();
                        readVec3(bezierLeft, keyframeNbt, "bl");
                        readVec3(bezierRight, keyframeNbt, "br");
                        FiguraVec3 bezierLeftTime = FiguraVec3.of(-0.1, -0.1, -0.1);
                        FiguraVec3 bezierRightTime = FiguraVec3.of(0.1, 0.1, 0.1);
                        readVec3(bezierLeftTime, keyframeNbt, "blt");
                        readVec3(bezierRightTime, keyframeNbt, "brt");
                        bezierLeftTime.add(1.0, 1.0, 1.0);
                        bezierLeftTime = MathUtils.clamp(bezierLeftTime, 0.0, 1.0);
                        bezierRightTime = MathUtils.clamp(bezierRightTime, 0.0, 1.0);
                        keyframes.add(
                           new Keyframe(owner, result, type, animation, time, interpolation, pre, end, bezierLeft, bezierRight, bezierLeftTime, bezierRightTime)
                        );
                     }

                     keyframes.sort(Keyframe::compareTo);
                     animation.addAnimation(result, new Animation.AnimationChannel(type, keyframes.toArray(new Keyframe[0])));
                  }
               }
            }
         }
      }

      return result;
   }

   private static Pair<FiguraVec3, String[]> parseKeyframeData(class_2487 keyframeNbt, String tag) {
      if (!keyframeNbt.method_10545(tag)) {
         return null;
      } else {
         class_2499 floatList = keyframeNbt.method_68569(tag);
         if (!floatList.isEmpty()) {
            FiguraVec3 ret = FiguraVec3.of();
            readVec3(ret, floatList);
            return Pair.of(ret, null);
         } else {
            class_2499 stringList = keyframeNbt.method_68569(tag);
            return Pair.of(null, new String[]{stringList.method_68577(0, ""), stringList.method_68577(1, ""), stringList.method_68577(2, "")});
         }
      }
   }

   private static void storeTextures(FiguraModelPart modelPart, List<FiguraTextureSet> textureSets) {
      List<FiguraTextureSet> list = new ArrayList<>(0);

      for (int j = 0; j < modelPart.facesByTexture.size(); j++) {
         list.add(textureSets.get(j));
      }

      modelPart.textures = list;
      int w = -1;
      int h = -1;

      for (FiguraModelPart child : modelPart.children) {
         if (child.textureWidth == -1) {
            modelPart.textureWidth = -1;
            modelPart.textureHeight = -1;
            return;
         }

         if (child.textureWidth != w || child.textureHeight != h) {
            if (w != -1) {
               modelPart.textureWidth = -1;
               modelPart.textureHeight = -1;
               return;
            }

            w = child.textureWidth;
            h = child.textureHeight;
         }
      }

      if (modelPart.customization.partType != PartCustomization.PartType.GROUP) {
         int i = -1;

         for (int j = 0; j < modelPart.facesByTexture.size(); j++) {
            if (modelPart.facesByTexture.get(j) > 0) {
               int realTexWidth = textureSets.get(j).getWidth();
               int realTexHeight = textureSets.get(j).getHeight();
               if (w != -1 && w != realTexWidth || h != -1 && h != realTexHeight) {
                  modelPart.textureWidth = -1;
                  modelPart.textureHeight = -1;
                  return;
               }

               if (i != -1) {
                  modelPart.textureWidth = -1;
                  modelPart.textureHeight = -1;
                  return;
               }

               i = j;
               w = realTexWidth;
               h = realTexHeight;
            }
         }
      }

      modelPart.textureWidth = w;
      modelPart.textureHeight = h;
   }

   private static void readVec3(FiguraVec3 target, class_2487 tag, String name) {
      if (tag.method_10545(name)) {
         readVec3(target, (class_2499)tag.method_10580(name));
      }
   }

   private static void readVec3(FiguraVec3 target, class_2499 list) {
      switch (list.isEmpty() ? 0 : ((class_2520)list.get(0)).method_10711()) {
         case 1:
            target.set(((class_2481)list.get(0)).method_10698(), ((class_2481)list.get(1)).method_10698(), ((class_2481)list.get(2)).method_10698());
            break;
         case 2:
            target.set(list.method_68578(0, (short)0), list.method_68578(1, (short)0), list.method_68578(2, (short)0));
            break;
         case 3:
            target.set(list.method_68576(0, 0), list.method_68576(1, 0), list.method_68576(2, 0));
         case 4:
         default:
            break;
         case 5:
            target.set(list.method_68575(0, 0.0F), list.method_68575(1, 0.0F), list.method_68575(2, 0.0F));
      }
   }

   private static void readVec4(FiguraVec4 target, class_2487 tag, String name) {
      if (tag.method_10545(name)) {
         class_2499 list = (class_2499)tag.method_10580(name);
         switch (list.isEmpty() ? 0 : ((class_2520)list.get(0)).method_10711()) {
            case 1:
               target.set(
                  ((class_2481)list.get(0)).method_10698(),
                  ((class_2481)list.get(1)).method_10698(),
                  ((class_2481)list.get(2)).method_10698(),
                  ((class_2481)list.get(3)).method_10698()
               );
               break;
            case 2:
               target.set(list.method_68578(0, (short)0), list.method_68578(1, (short)0), list.method_68578(2, (short)0), list.method_68578(3, (short)0));
               break;
            case 3:
               target.set(list.method_68576(0, 0), list.method_68576(1, 0), list.method_68576(2, 0), list.method_68576(3, 0));
            case 4:
            default:
               break;
            case 5:
               target.set(list.method_68575(0, 0.0F), list.method_68575(1, 0.0F), list.method_68575(2, 0.0F), list.method_68575(3, 0.0F));
         }
      } else {
         target.set(0.0, 0.0, 0.0, 0.0);
      }
   }

   private static boolean hasCubeData(class_2487 partCompound) {
      return partCompound.method_10545("cube_data") ? !partCompound.method_68568("cube_data").method_33133() : false;
   }

   private static boolean hasMeshData(class_2487 partCompound) {
      return partCompound.method_10545("mesh_data") ? !partCompound.method_68568("mesh_data").method_33133() : false;
   }

   private static void readCuboid(List<Integer> facesByTexture, class_2487 data, Map<Integer, List<Vertex>> vertices) {
      FiguraVec3 from = FiguraVec3.of();
      readVec3(from, data, "f");
      FiguraVec3 to = FiguraVec3.of();
      readVec3(to, data, "t");
      double inflate = 0.0;
      if (data.method_10545("inf")) {
         inflate = data.method_66563("inf", 0.0F);
      }

      from.add(-inflate, -inflate, -inflate);
      to.add(inflate, inflate, inflate);
      FiguraVec3 ftDiff = to.copy();
      ftDiff.subtract(from);

      for (String direction : faceData.keySet()) {
         readFace(data.method_68568("cube_data"), facesByTexture, direction, vertices, from, ftDiff);
      }
   }

   private static void readFace(
      class_2487 faces, List<Integer> facesByTexture, String direction, Map<Integer, List<Vertex>> vertices, FiguraVec3 from, FiguraVec3 ftDiff
   ) {
      if (faces.method_10545(direction)) {
         class_2487 face = faces.method_68568(direction);
         short texId = face.method_68565("tex", (short)0);
         facesByTexture.set(texId, facesByTexture.get(texId) + 1);
         FiguraVec3 normal = faceData.get(direction)[4];
         int rotation = (int)(face.method_66563("rot", 0.0F) / 90.0F);
         FiguraVec4 uv = FiguraVec4.of();
         readVec4(uv, face, "uv");

         for (int i = 0; i < 4; i++) {
            FiguraVec3 tempPos = ftDiff.copy();
            tempPos.multiply(faceData.get(direction)[i]);
            tempPos.add(from);
            FiguraVec2 normalizedUv = uvValues[(i + rotation) % 4];
            List<Vertex> list = vertices.getOrDefault(Integer.valueOf(texId), new ArrayList<>());
            list.add(
               new Vertex(
                  (float)tempPos.x,
                  (float)tempPos.y,
                  (float)tempPos.z,
                  (float)class_3532.method_16436(normalizedUv.x, uv.x, uv.z),
                  (float)class_3532.method_16436(normalizedUv.y, uv.y, uv.w),
                  (float)normal.x,
                  (float)normal.y,
                  (float)normal.z
               )
            );
            vertices.put(Integer.valueOf(texId), list);
         }
      }
   }

   private static void readMesh(List<Integer> facesByTexture, class_2487 data, Map<Integer, List<Vertex>> vertices) {
      class_2487 meshData = data.method_68568("mesh_data");
      class_2499 verts = meshData.method_68569("vtx");
      class_2499 uvs = meshData.method_68569("uvs");
      class_2499 tex = meshData.method_68569("tex");
      int bestType = 0;
      if (verts.size() > 765) {
         bestType = 1;
      }

      if (verts.size() > 98301) {
         bestType = 2;
      }
      class_2499 fac = switch (bestType) {
         case 0 -> meshData.method_68569("fac");
         case 1 -> meshData.method_68569("fac");
         default -> meshData.method_68569("fac");
      };
      int vi = 0;
      int uvi = 0;
      float[] posArr = new float[12];
      float[] uvArr = new float[8];

      for (int ti = 0; ti < tex.size(); ti++) {
         short packed = tex.method_68578(ti, (short)0);
         int texId = packed >> 4;
         int numVerts = packed & 15;
         facesByTexture.set(texId, facesByTexture.get(texId) + 1);

         for (int j = 0; j < numVerts; j++) {
            int p2 = switch (bestType) {
               case 0 -> ((class_2481)fac.get(vi + j)).method_10698() & 0xFF;
               case 1 -> fac.method_68578(vi + j, (short)0) & 65535;
               default -> fac.method_68576(vi + j, 0);
            };
            posArr[3 * j] = verts.method_68575(3 * p2, 0.0F);
            posArr[3 * j + 1] = verts.method_68575(3 * p2 + 1, 0.0F);
            posArr[3 * j + 2] = verts.method_68575(3 * p2 + 2, 0.0F);
            uvArr[2 * j] = uvs.method_68575(uvi + 2 * j, 0.0F);
            uvArr[2 * j + 1] = uvs.method_68575(uvi + 2 * j + 1, 0.0F);
         }

         FiguraVec3 p1 = FiguraVec3.of(posArr[0], posArr[1], posArr[2]);
         FiguraVec3 p2 = FiguraVec3.of(posArr[3], posArr[4], posArr[5]);
         FiguraVec3 p3 = FiguraVec3.of(posArr[6], posArr[7], posArr[8]);
         p3.subtract(p2);
         p1.subtract(p2);
         p3.cross(p1);
         p3.normalize();

         for (int j = 0; j < numVerts; j++) {
            List<Vertex> list = vertices.getOrDefault(texId, new ArrayList<>());
            list.add(new Vertex(posArr[3 * j], posArr[3 * j + 1], posArr[3 * j + 2], uvArr[2 * j], uvArr[2 * j + 1], (float)p3.x, (float)p3.y, (float)p3.z));
            vertices.put(texId, list);
         }

         if (numVerts == 3) {
            List<Vertex> list = vertices.getOrDefault(texId, new ArrayList<>());
            list.add(new Vertex(posArr[6], posArr[7], posArr[8], uvArr[4], uvArr[5], (float)p3.x, (float)p3.y, (float)p3.z));
            vertices.put(texId, list);
         }

         vi += numVerts;
         uvi += 2 * numVerts;
      }
   }

   private static void smoothfy(Map<Integer, List<Vertex>> verticesByTextuers) {
      Map<String, List<Vertex>> verticesByPos = new HashMap<>();

      for (List<Vertex> vertices : verticesByTextuers.values()) {
         for (Vertex vertex : vertices) {
            String id = String.valueOf(vertex.getPos());
            List<Vertex> list = verticesByPos.computeIfAbsent(id, str -> new ArrayList<>(4));
            list.add(vertex);
         }
      }

      for (List<Vertex> vertices : verticesByPos.values()) {
         FiguraVec3 result = FiguraVec3.of();

         for (Vertex vertex : vertices) {
            result.add(vertex.getNormal());
         }

         result.normalize();

         for (Vertex vertex : vertices) {
            vertex.setNormal(result);
         }
      }
   }
}
