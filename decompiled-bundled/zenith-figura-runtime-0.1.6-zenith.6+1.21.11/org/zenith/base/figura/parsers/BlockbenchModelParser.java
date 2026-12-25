package org.zenith.base.figura.parsers;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_2481;
import net.minecraft.class_2487;
import net.minecraft.class_2494;
import net.minecraft.class_2497;
import net.minecraft.class_2499;
import net.minecraft.class_2516;
import net.minecraft.class_2519;
import net.minecraft.class_2520;
import org.zenith.base.figura.FiguraMod;
import org.zenith.base.figura.math.vector.FiguraVec3;
import org.zenith.base.figura.model.ParentType;
import org.zenith.base.figura.utils.IOUtils;

public class BlockbenchModelParser {
   private static final Gson GSON = new GsonBuilder().create();
   private int textureOffset = 0;
   private int animationOffset = 0;
   private final HashMap<String, class_2487> elementMap = new HashMap<>();
   private final HashMap<String, class_2499> animationMap = new HashMap<>();
   private final HashMap<String, BlockbenchModelParser.TextureData> textureMap = new HashMap<>();
   private final HashMap<Integer, String> textureIdMap = new HashMap<>();
   private static final FiguraVec3 v1 = FiguraVec3.of();
   private static final FiguraVec3 v2 = FiguraVec3.of();
   private static final FiguraVec3 v3 = FiguraVec3.of();
   private static final FiguraVec3 v4 = FiguraVec3.of();
   private static final FiguraVec3 t1 = FiguraVec3.of();
   private static final FiguraVec3 t2 = FiguraVec3.of();
   private static final FiguraVec3 t3 = FiguraVec3.of();
   private static final FiguraVec3 t4 = FiguraVec3.of();

   public BlockbenchModelParser.ModelData parseModel(Path avatarFolder, Path sourceFile, String json, String modelName, String folders) throws Exception {
      BlockbenchModel model = (BlockbenchModel)GSON.fromJson(json, BlockbenchModel.class);
      if (!model.meta.model_format.equals("free") && !model.meta.model_format.contains("figura")) {
         throw new Exception(
            "Model \""
               + modelName
               + "\" have an incompatible model format. Compatibility is limited to \"Generic Model\" format and third-party Figura specific formats"
         );
      }

      if (Integer.parseInt(model.meta.format_version.split("\\.")[0]) < 4) {
         throw new Exception(
            "Model \""
               + modelName
               + "\" was created using a version too old ("
               + model.meta.format_version
               + ") of Blockbench. Minimum compatible version is 4.0"
         );
      }

      class_2487 textures = new class_2487();
      List<class_2487> animationList = new ArrayList<>();
      class_2487 nbt = new class_2487();
      nbt.method_10582("name", modelName);
      parseParent(modelName, nbt);
      this.parseTextures(avatarFolder, sourceFile, folders, modelName, textures, model.textures, model.resolution);
      this.parseElements(model.elements);
      this.parseAnimations(animationList, model.animations, modelName, folders);
      nbt.method_10566("chld", this.parseOutliner(model.outliner, true));
      this.elementMap.clear();
      this.animationMap.clear();
      this.textureMap.clear();
      this.textureIdMap.clear();
      return new BlockbenchModelParser.ModelData(textures, animationList, nbt);
   }

   public static void parseParent(String name, class_2487 nbt) {
      ParentType parentType = ParentType.get(name);
      if (parentType != ParentType.None) {
         nbt.method_10582("pt", parentType.name());
      }
   }

   private void parseTextures(
      Path avatar,
      Path sourceFile,
      String folders,
      String modelName,
      class_2487 texturesNbt,
      BlockbenchModel.Texture[] textures,
      BlockbenchModel.Resolution resolution
   ) throws Exception {
      if (textures != null) {
         LinkedHashMap<String, class_2487> texturesTemp = new LinkedHashMap<>();
         List<String> textureIndex = new ArrayList<>();
         class_2487 src = new class_2487();
         class_2499 data = new class_2499();

         for (int i = 0; i < textures.length; i++) {
            BlockbenchModel.Texture texture = textures[i];
            String name = texture.name;
            if (name.endsWith(".png")) {
               name = name.substring(0, name.length() - 4);
            }

            String textureType;
            if (name.endsWith("_e")) {
               textureType = "e";
            } else if (name.endsWith("_n")) {
               textureType = "n";
            } else if (name.endsWith("_s")) {
               textureType = "s";
            } else {
               textureType = "d";
            }

            String path;
            byte[] source;
            try {
               Path p = sourceFile.getParent().resolve(texture.relative_path);
               if (p.getFileSystem() == FileSystems.getDefault()) {
                  p = p.toFile().getCanonicalFile().toPath();
               }

               p = p.normalize();
               if (!Files.exists(p) || avatar.getNameCount() > 1 && !p.startsWith(avatar)) {
                  if (!texture.relative_path.startsWith("../")) {
                     throw new IllegalStateException("File does not exist!");
                  }

                  p = sourceFile.resolve(texture.relative_path);
                  if (p.getFileSystem() == FileSystems.getDefault()) {
                     p = p.toFile().getCanonicalFile().toPath();
                  }

                  p = p.normalize();
                  if (!Files.exists(p)) {
                     throw new IllegalStateException("File does not exist!");
                  }
               }

               if (avatar.getNameCount() > 1 && !p.startsWith(avatar) || p.getFileSystem() != avatar.getFileSystem()) {
                  throw new IllegalStateException("File from outside the avatar folder!");
               }

               FiguraMod.debug("path is {}", p.toString());
               source = IOUtils.readFileBytes(p);
               path = avatar.relativize(p).toString().replace(p.getFileSystem().getSeparator(), ".");
               path = path.substring(0, path.length() - 4);
               name = folders + name;
               FiguraMod.debug("Loaded {} Texture \"{}\" from {}", textureType.toUpperCase(Locale.US), name, p);
            } catch (Exception var21) {
               if (var21 instanceof IOException) {
                  FiguraMod.LOGGER.error("", var21);
               }

               source = Base64.getDecoder().decode(texture.source.substring("data:image/png;base64,".length()));
               path = folders + modelName + "." + name;
               FiguraMod.debug("Loaded {} Texture \"{}\" from {}", textureType.toUpperCase(Locale.US), name, path);
            }

            src.method_10570(path, source);
            if (!textureType.equals("d")) {
               name = name.substring(0, name.length() - 2);
            }

            if (texturesTemp.containsKey(name)) {
               class_2487 textureContainer = texturesTemp.get(name);
               if (textureContainer.method_10545(textureType)) {
                  throw new Exception("Model \"" + modelName + "\" contains texture with duplicate name \"" + name + "\"");
               }

               textureContainer.method_10582(textureType, path);
            } else {
               class_2487 compound = new class_2487();
               compound.method_10582(textureType, path);
               texturesTemp.put(name, compound);
               textureIndex.add(name);
            }

            this.textureIdMap.put(i, name);
            if (!this.textureMap.containsKey(name)) {
               int id = textureIndex.indexOf(name) + this.textureOffset;
               float[] fixedSize;
               if (texture.width != null) {
                  fixedSize = new float[]{texture.width / texture.uv_width, texture.height / texture.uv_height};
               } else {
                  int[] imageSize = getTextureSize(source);
                  fixedSize = new float[]{(float)imageSize[0] / resolution.width, (float)imageSize[1] / resolution.height};
               }

               this.textureMap.put(name, new BlockbenchModelParser.TextureData(id, fixedSize));
            }
         }

         for (Entry<String, class_2487> entry : texturesTemp.entrySet()) {
            data.add((class_2520)entry.getValue());
         }

         this.textureOffset = this.textureOffset + data.size();
         texturesNbt.method_10566("src", src);
         texturesNbt.method_10566("data", data);
      }
   }

   private void parseElements(BlockbenchModel.Element[] elements) {
      for (BlockbenchModel.Element element : elements) {
         if (element.type == null) {
            element.type = "cube";
         }

         if ((element.type.equalsIgnoreCase("cube") || element.type.equalsIgnoreCase("mesh")) && (element.export == null || element.export)) {
            String id = element.uuid;
            class_2487 nbt = new class_2487();
            nbt.method_10582("name", element.name);
            if (notZero(element.from)) {
               nbt.method_10566("f", toNbtList(element.from));
            }

            if (notZero(element.to)) {
               nbt.method_10566("t", toNbtList(element.to));
            }

            if (notZero(element.rotation)) {
               nbt.method_10566("rot", toNbtList(element.rotation));
            }

            if (notZero(element.origin)) {
               nbt.method_10566("piv", toNbtList(element.origin));
            }

            if (element.inflate != 0.0F) {
               nbt.method_10548("inf", element.inflate);
            }

            nbt.method_10556("vsb", element.visibility == null || element.visibility);
            if (element.type.equalsIgnoreCase("cube")) {
               class_2487 data = this.parseCubeFaces(element.faces);
               nbt.method_10566("cube_data", data);
            } else {
               class_2487 data = this.parseMesh(element.faces, element.vertices, element.origin);
               nbt.method_10566("mesh_data", data);
            }

            this.elementMap.put(id, nbt);
         }
      }
   }

   private class_2487 parseCubeFaces(JsonObject faces) {
      class_2487 nbt = new class_2487();

      for (String cubeFace : BlockbenchModel.CubeFace.FACES) {
         if (faces.has(cubeFace)) {
            JsonObject faceObj = faces.getAsJsonObject(cubeFace);
            if (faceObj.has("texture")) {
               try {
                  faceObj.get("texture").getAsNumber();
               } catch (Exception var10) {
                  continue;
               }

               BlockbenchModel.CubeFace face = (BlockbenchModel.CubeFace)GSON.fromJson(faceObj, BlockbenchModel.CubeFace.class);
               BlockbenchModelParser.TextureData texture = this.textureMap.get(this.textureIdMap.get(face.texture));
               if (texture != null) {
                  class_2487 faceNbt = new class_2487();
                  faceNbt.method_10569("tex", texture.id);
                  if (face.rotation != 0.0F) {
                     faceNbt.method_10548("rot", face.rotation);
                  }

                  if (notZero(face.uv)) {
                     float[] uv = new float[]{
                        face.uv[0] * texture.fixedSize[0],
                        face.uv[1] * texture.fixedSize[1],
                        face.uv[2] * texture.fixedSize[0],
                        face.uv[3] * texture.fixedSize[1]
                     };
                     faceNbt.method_10566("uv", toNbtList(uv));
                  }

                  nbt.method_10566(String.valueOf(cubeFace.charAt(0)), faceNbt);
               }
            }
         }
      }

      return nbt;
   }

   private class_2487 parseMesh(JsonObject faces, JsonObject vertices, float[] offset) {
      class_2487 nbt = new class_2487();
      HashMap<String, Integer> verticesMap = new HashMap<>();
      class_2499 verticesList = new class_2499();
      int index = 0;

      for (Entry<String, JsonElement> entry : vertices.entrySet()) {
         verticesMap.put(entry.getKey(), index);
         float[] arr = jsonToFloat(entry.getValue().getAsJsonArray());
         verticesList.add(class_2494.method_23244(arr[0] + offset[0]));
         verticesList.add(class_2494.method_23244(arr[1] + offset[1]));
         verticesList.add(class_2494.method_23244(arr[2] + offset[2]));
         index++;
      }

      class_2499 texesList = new class_2499();
      class_2499 uvsList = new class_2499();
      class_2499 facesList = new class_2499();
      int bestType = 0;
      if (index > 255) {
         bestType = 1;
      }

      if (index > 32767) {
         bestType = 2;
      }

      for (Entry<String, JsonElement> entry : faces.entrySet()) {
         BlockbenchModel.MeshFace face = (BlockbenchModel.MeshFace)GSON.fromJson(entry.getValue(), BlockbenchModel.MeshFace.class);
         if (face.texture != null && face.vertices != null && face.uv != null && face.vertices.length >= 3 && face.vertices.length <= 4) {
            BlockbenchModelParser.TextureData texture = this.textureMap.get(this.textureIdMap.get(face.texture));
            if (texture != null) {
               short k = (short)((texture.id << 4) + face.vertices.length);
               texesList.add(class_2516.method_23254(k));
               if (face.vertices.length > 3) {
                  reorderVertices(face.vertices, verticesMap, verticesList);
               }

               for (String vertex : face.vertices) {
                  class_2520 bestVal = (class_2520)(switch (bestType) {
                     case 0 -> class_2481.method_23233(verticesMap.get(vertex).byteValue());
                     case 1 -> class_2516.method_23254(verticesMap.get(vertex).shortValue());
                     case 2 -> class_2497.method_23247(verticesMap.get(vertex));
                     default -> throw new IllegalStateException("Unexpected value: " + bestType);
                  });
                  facesList.add(bestVal);
                  float[] uv = jsonToFloat(face.uv.getAsJsonArray(vertex));
                  float u = uv[0] * texture.fixedSize[0];
                  float v = uv[1] * texture.fixedSize[1];
                  uvsList.add(class_2494.method_23244(u));
                  uvsList.add(class_2494.method_23244(v));
               }
            }
         }
      }

      nbt.method_10566("vtx", verticesList);
      nbt.method_10566("tex", texesList);
      nbt.method_10566("fac", facesList);
      nbt.method_10566("uvs", uvsList);
      return nbt;
   }

   private static void reorderVertices(String[] vertexNames, Map<String, Integer> nameToIndex, class_2499 vertices) {
      readVectors(vertexNames, nameToIndex, vertices);
      if (testOppositeSides(v2, v3, v1, v4)) {
         String temp = vertexNames[2];
         vertexNames[2] = vertexNames[1];
         vertexNames[1] = vertexNames[0];
         vertexNames[0] = temp;
      } else if (testOppositeSides(v1, v2, v3, v4)) {
         String temp = vertexNames[2];
         vertexNames[2] = vertexNames[1];
         vertexNames[1] = temp;
      }
   }

   private static void readVectors(String[] vertexNames, Map<String, Integer> nameToIndex, class_2499 vertices) {
      int i = nameToIndex.get(vertexNames[0]);
      v1.set(vertices.method_68575(3 * i, 0.0F), vertices.method_68575(3 * i + 1, 0.0F), vertices.method_68575(3 * i + 2, 0.0F));
      i = nameToIndex.get(vertexNames[1]);
      v2.set(vertices.method_68575(3 * i, 0.0F), vertices.method_68575(3 * i + 1, 0.0F), vertices.method_68575(3 * i + 2, 0.0F));
      i = nameToIndex.get(vertexNames[2]);
      v3.set(vertices.method_68575(3 * i, 0.0F), vertices.method_68575(3 * i + 1, 0.0F), vertices.method_68575(3 * i + 2, 0.0F));
      i = nameToIndex.get(vertexNames[3]);
      v4.set(vertices.method_68575(3 * i, 0.0F), vertices.method_68575(3 * i + 1, 0.0F), vertices.method_68575(3 * i + 2, 0.0F));
   }

   private static boolean testOppositeSides(FiguraVec3 linePoint1, FiguraVec3 linePoint2, FiguraVec3 point1, FiguraVec3 point2) {
      t1.set(linePoint1);
      t2.set(linePoint2);
      t3.set(point1);
      t4.set(point2);
      t2.subtract(t1);
      t3.subtract(t1);
      t4.subtract(t1);
      t1.set(t2);
      t1.cross(t3);
      t2.cross(t4);
      return t1.dot(t2) < 0.0;
   }

   private void parseAnimations(List<class_2487> list, BlockbenchModel.Animation[] animations, String modelName, String folders) {
      if (animations != null) {
         int i = 0;

         for (BlockbenchModel.Animation animation : animations) {
            class_2487 animNbt = new class_2487();
            animNbt.method_10582("mdl", folders.isBlank() ? modelName : folders + modelName);
            animNbt.method_10582("name", animation.name);
            if (!animation.loop.equals("once")) {
               animNbt.method_10582("loop", animation.loop);
            }

            if (animation.override != null && animation.override) {
               animNbt.method_10556("ovr", true);
            }

            if (animation.length != 0.0F) {
               animNbt.method_10548("len", animation.length);
            }

            float offset = toFloat(animation.anim_time_update, 0.0F);
            if (offset != 0.0F) {
               animNbt.method_10548("off", offset);
            }

            float blend = toFloat(animation.blend_weight, 1.0F);
            if (blend != 1.0F) {
               animNbt.method_10548("bld", blend);
            }

            float startDelay = toFloat(animation.start_delay, 0.0F);
            if (startDelay != 0.0F) {
               animNbt.method_10548("sdel", startDelay);
            }

            float loopDelay = toFloat(animation.loop_delay, 0.0F);
            if (loopDelay != 0.0F) {
               animNbt.method_10548("ldel", loopDelay);
            }

            if (animation.animators == null) {
               animation.animators = new JsonObject();
            }

            for (Entry<String, JsonElement> entry : animation.animators.entrySet()) {
               String id = entry.getKey();
               boolean effect = id.equalsIgnoreCase("effects");
               class_2499 effectData = new class_2499();
               class_2499 rotData = new class_2499();
               class_2499 posData = new class_2499();
               class_2499 scaleData = new class_2499();
               JsonObject animationData = entry.getValue().getAsJsonObject();

               for (JsonElement keyframeJson : animationData.get("keyframes").getAsJsonArray()) {
                  BlockbenchModel.KeyFrame keyFrame = (BlockbenchModel.KeyFrame)GSON.fromJson(keyframeJson, BlockbenchModel.KeyFrame.class);
                  class_2487 keyframeNbt = new class_2487();
                  keyframeNbt.method_10548("time", keyFrame.time);
                  if (effect) {
                     if (keyFrame.channel.equalsIgnoreCase("timeline")) {
                        keyframeNbt.method_10582("src", keyFrame.data_points.get(0).getAsJsonObject().get("script").getAsString());
                        effectData.add(keyframeNbt);
                     }
                  } else {
                     keyframeNbt.method_10582("int", keyFrame.interpolation);
                     JsonObject dataPoints = keyFrame.data_points.get(0).getAsJsonObject();
                     keyframeNbt.method_10566("pre", this.parseKeyFrameData(dataPoints, keyFrame.channel));
                     if (keyFrame.data_points.size() > 1) {
                        JsonObject endDataPoints = keyFrame.data_points.get(1).getAsJsonObject();
                        keyframeNbt.method_10566("end", this.parseKeyFrameData(endDataPoints, keyFrame.channel));
                     }

                     if (notZero(keyFrame.bezier_left_value)) {
                        keyframeNbt.method_10566("bl", toNbtList(keyFrame.bezier_left_value));
                     }

                     if (notZero(keyFrame.bezier_right_value)) {
                        keyframeNbt.method_10566("br", toNbtList(keyFrame.bezier_right_value));
                     }

                     if (isDifferent(keyFrame.bezier_left_time, -0.1F)) {
                        keyframeNbt.method_10566("blt", toNbtList(keyFrame.bezier_left_time));
                     }

                     if (isDifferent(keyFrame.bezier_right_time, 0.1F)) {
                        keyframeNbt.method_10566("brt", toNbtList(keyFrame.bezier_right_time));
                     }

                     String var35 = keyFrame.channel;
                     switch (var35) {
                        case "position":
                           posData.add(keyframeNbt);
                           break;
                        case "rotation":
                           rotData.add(keyframeNbt);
                           break;
                        case "scale":
                           scaleData.add(keyframeNbt);
                     }
                  }
               }

               if (effect) {
                  animNbt.method_10566("code", effectData);
               } else {
                  class_2499 partAnimations = this.animationMap.containsKey(id) ? this.animationMap.get(id) : new class_2499();
                  class_2487 nbt = new class_2487();
                  class_2487 channels = new class_2487();
                  if (!rotData.isEmpty()) {
                     JsonElement globalRotJson = animationData.get("rotation_global");
                     if (globalRotJson != null && globalRotJson.getAsBoolean()) {
                        channels.method_10566("grot", rotData);
                     } else {
                        channels.method_10566("rot", rotData);
                     }
                  }

                  if (!posData.isEmpty()) {
                     channels.method_10566("pos", posData);
                  }

                  if (!scaleData.isEmpty()) {
                     channels.method_10566("scl", scaleData);
                  }

                  if (!channels.method_33133()) {
                     nbt.method_10569("id", i + this.animationOffset);
                     nbt.method_10566("data", channels);
                  }

                  if (!nbt.method_33133()) {
                     partAnimations.add(nbt);
                  }

                  if (!partAnimations.isEmpty()) {
                     this.animationMap.put(id, partAnimations);
                  }
               }
            }

            list.add(animNbt);
            i++;
         }

         this.animationOffset = this.animationOffset + list.size();
      }
   }

   private class_2499 parseKeyFrameData(JsonObject object, String channel) {
      BlockbenchModel.KeyFrameData frameData = (BlockbenchModel.KeyFrameData)GSON.fromJson(object, BlockbenchModel.KeyFrameData.class);
      float fallback = channel.equals("scale") ? 1.0F : 0.0F;
      Object x = keyFrameData(frameData.x, fallback);
      Object y = keyFrameData(frameData.y, fallback);
      Object z = keyFrameData(frameData.z, fallback);
      class_2499 nbt = new class_2499();
      if (x instanceof Float xx && y instanceof Float yy && z instanceof Float zz) {
         nbt.add(class_2494.method_23244(xx));
         nbt.add(class_2494.method_23244(yy));
         nbt.add(class_2494.method_23244(zz));
         return nbt;
      } else {
         nbt.add(class_2519.method_23256(String.valueOf(x)));
         nbt.add(class_2519.method_23256(String.valueOf(y)));
         nbt.add(class_2519.method_23256(String.valueOf(z)));
         return nbt;
      }
   }

   private class_2499 parseOutliner(JsonArray outliner, boolean parentVsb) {
      class_2499 children = new class_2499();
      if (outliner == null) {
         return children;
      }

      for (JsonElement element : outliner) {
         if (element instanceof JsonPrimitive) {
            String key = element.getAsString();
            if (this.elementMap.containsKey(key)) {
               class_2487 elementNbt = this.elementMap.get(key);
               if (elementNbt.method_10545("vsb") && elementNbt.method_68566("vsb", false) == parentVsb) {
                  elementNbt.method_10551("vsb");
               }

               children.add(elementNbt);
            }
         } else {
            class_2487 groupNbt = new class_2487();
            BlockbenchModel.GroupElement group = (BlockbenchModel.GroupElement)GSON.fromJson(element, BlockbenchModel.GroupElement.class);
            if (group.export == null || group.export) {
               groupNbt.method_10582("name", group.name);
               boolean thisVisibility = group.visibility == null || group.visibility;
               if (thisVisibility != parentVsb) {
                  groupNbt.method_10556("vsb", thisVisibility);
               }

               if (notZero(group.origin)) {
                  groupNbt.method_10566("piv", toNbtList(group.origin));
               }

               if (notZero(group.rotation)) {
                  groupNbt.method_10566("rot", toNbtList(group.rotation));
               }

               parseParent(group.name, groupNbt);
               if (group.children != null && !group.children.isEmpty()) {
                  groupNbt.method_10566("chld", this.parseOutliner(group.children, thisVisibility));
               }

               if (this.animationMap.containsKey(group.uuid)) {
                  groupNbt.method_10566("anim", (class_2520)this.animationMap.get(group.uuid));
               }

               children.add(groupNbt);
            }
         }
      }

      return children;
   }

   public static class_2499 toNbtList(float[] floats) {
      class_2499 list = new class_2499();
      int bestType = 0;

      for (float f : floats) {
         if (Math.rint(f) - f != 0.0) {
            bestType = 2;
            break;
         }

         if (f < -127.0F || f >= 128.0F) {
            bestType = 1;
         }

         if (f < -16383.0F || f >= 16384.0F) {
            bestType = 2;
            break;
         }
      }

      for (float f : floats) {
         switch (bestType) {
            case 0:
               list.add(class_2481.method_23233((byte)f));
               break;
            case 1:
               list.add(class_2516.method_23254((short)f));
               break;
            case 2:
               list.add(class_2494.method_23244(f));
         }
      }

      return list;
   }

   public static boolean notZero(float[] floats) {
      return isDifferent(floats, 0.0F);
   }

   public static boolean isDifferent(float[] floats, float value) {
      if (floats == null) {
         return false;
      }

      for (float f : floats) {
         if (f != value) {
            return true;
         }
      }

      return false;
   }

   public static float toFloat(String input, float fallback) {
      try {
         return Float.parseFloat(input);
      } catch (Exception var3) {
         return fallback;
      }
   }

   public static Object keyFrameData(String input, float fallback) {
      try {
         return Float.parseFloat(input);
      } catch (Exception var3) {
         return input != null && !input.isBlank() ? input : fallback;
      }
   }

   public static int[] getTextureSize(byte[] texture) {
      int w = texture[16] & 255;
      w = (w << 8) + (texture[17] & 255);
      w = (w << 8) + (texture[18] & 255);
      w = (w << 8) + (texture[19] & 255);
      int h = texture[20] & 255;
      h = (h << 8) + (texture[21] & 255);
      h = (h << 8) + (texture[22] & 255);
      h = (h << 8) + (texture[23] & 255);
      return new int[]{w, h};
   }

   public static float[] jsonToFloat(JsonArray array) {
      float[] f = new float[array.size()];
      int i = 0;

      for (JsonElement element : array) {
         f[i] = element.isJsonNull() ? 0.0F : element.getAsFloat();
         i++;
      }

      return f;
   }

   public record ModelData(class_2487 textures, List<class_2487> animationList, class_2487 modelNbt) {
   }

   private record TextureData(int id, float[] fixedSize) {
   }
}
