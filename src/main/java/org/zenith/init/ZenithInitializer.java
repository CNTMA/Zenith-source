package org.zenith.init;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStarted;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceType;
import net.minecraft.util.Identifier;
import org.lwjgl.PointerBuffer;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.zenith.I1Ill1ll1IIlIIIllIIlI;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.IllI1I1IIIllllI;
import org.zenith.Module;
import org.zenith.l1Ill111l1ll1IlllIl11;
import org.zenith.l1lllII11IIIlll1I1IIII1I11;
import org.zenith.lllIIIll111lI;
import org.zenith.llllIIl1IIlIl11l1I;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

public class ZenithInitializer implements ClientModInitializer {
   @Allow2Generation(level = GenerationLevel.MAX, ignoreVirtualization = false)
   public void onInitializeClient() {
      ensureBaritoneSettingsExist();
      new II1Il11l111II11IIl();
      II1Il11l111II11IIl.l1I1IlllIlI().init();
      IllI1I1IIIllllI.start();
      ClientLifecycleEvents.CLIENT_STARTED.register((ClientStarted)var0 -> Module.onClientStarted());
      LivingEntityFeatureRendererRegistrationCallback.EVENT.register((LivingEntityFeatureRendererRegistrationCallback)(var0, var1, var2, var3) -> {
         if (var1 instanceof PlayerEntityRenderer var4) {
            var2.register(new l1Ill111l1ll1IlllIl11(var4));
            var2.register(new lllIIIll111lI(var4));
         }
      });
      ResourceManagerHelper.get(ResourceType.CLIENT_RESOURCES).registerReloadListener(new SimpleSynchronousResourceReloadListener() {
         public Identifier getFabricId() {
            return II1Il11l111II11IIl.II1Il11l111II11IIl("after_shader_load");
         }

         public void method_14491(ResourceManager var1) {
            l1lllII11IIIlll1I1IIII1I11.invalidate();
            llllIIl1IIlIl11l1I.lII11lI11IIl1lllllI();
            I1Ill1ll1IIlIIIllIIlI.III1l1ll1ll11I1I11l1l();
         }
      });
      IlI111l1l1IlllIIl111I1Il1IIl.l11IIll11IIll();
      drainEarlyGlfwError();
   }

   private static void drainEarlyGlfwError() {
      try {
         MemoryStack var0 = MemoryStack.stackPush();

         try {
            PointerBuffer var1 = var0.mallocPointer(1);
            int var2 = GLFW.glfwGetError(var1);
            if (var2 != 0) {
               System.err.println("[Zenith] GLFW вызван до инициализации: [0x" + Integer.toHexString(var2) + "] " + MemoryUtil.memUTF8Safe(var1.get(0)));
            }
         } catch (Throwable var4) {
            if (var0 != null) {
               try {
                  var0.close();
               } catch (Throwable var3) {
                  var4.addSuppressed(var3);
               }
            }

            throw var4;
         }

         if (var0 != null) {
            var0.close();
         }
      } catch (Throwable var5) {
      }
   }

   private static void ensureBaritoneSettingsExist() {
      try {
         Path var0 = MinecraftClient.getInstance().runDirectory.toPath().resolve("baritone").resolve("settings.txt");
         if (Files.notExists(var0)) {
            Files.createDirectories(var0.getParent());
            Files.createFile(var0);
         }

         ensureSettingPresent(var0);
      } catch (IOException var1) {
      }
   }

   private static void ensureSettingPresent(Path var0) throws IOException {
      List var1 = Files.readAllLines(var0);

      for (String var3 : var1) {
         if (var3.trim().equalsIgnoreCase("chunkCaching false")) {
            return;
         }
      }

      String var4 = var1.isEmpty() ? "" : System.lineSeparator();
      Files.writeString(var0, var4 + "chunkCaching false", StandardOpenOption.APPEND);
   }
}
