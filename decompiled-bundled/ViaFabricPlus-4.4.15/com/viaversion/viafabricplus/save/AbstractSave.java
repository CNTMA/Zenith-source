package com.viaversion.viafabricplus.save;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.viaversion.viafabricplus.ViaFabricPlusImpl;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public abstract class AbstractSave {
   public static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
   private final Path path;

   public AbstractSave(String name) {
      this.path = ViaFabricPlusImpl.INSTANCE.getPath().resolve(name + ".json");
   }

   public void init() {
      if (Files.exists(this.path)) {
         try (BufferedReader reader = Files.newBufferedReader(this.path)) {
            JsonObject object = (JsonObject)GSON.fromJson(reader, JsonObject.class);
            if (object != null) {
               this.read(object);
            } else {
               ViaFabricPlusImpl.INSTANCE.getLogger().error("The file {} is empty!", this.path.getFileName());
            }
         } catch (Exception e) {
            ViaFabricPlusImpl.INSTANCE.getLogger().error("Failed to read file: {}!", this.path.getFileName(), e);
         }
      }
   }

   public void save() {
      try (BufferedWriter writer = Files.newBufferedWriter(this.path, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
         JsonObject object = new JsonObject();
         this.write(object);
         GSON.toJson(object, writer);
      } catch (Exception e) {
         ViaFabricPlusImpl.INSTANCE.getLogger().error("Failed to write file: {}!", this.path.getFileName(), e);
      }
   }

   public abstract void write(JsonObject var1);

   public abstract void read(JsonObject var1);

   public void postInit() {
   }

   public Path getPath() {
      return this.path;
   }
}
