package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import org.zenith.client.screens.esp.ModulePreviewStage;

public class Module implements Comparable<Module>, IIIlIl1l1IlIl {
   protected ModuleInfo info = this.getClass().getAnnotation(ModuleInfo.class);
   private final String id;
   private String name;
   private final String nameLower;
   private final ModuleCategory category;
   private final String description;
   private final boolean botModule;
   private volatile boolean enabledRaw;
   private boolean priority = false;
   private int keyCode;
   private int keyModifiers;
   private volatile boolean activationPending;
   private static final List<Module> PENDING_ACTIVATION = new ArrayList<>();
   private static boolean clientStarted;
   private static final int __avt = __aetherealVaultGate();

   public List<Setting> getSettings() {
      return Arrays.stream(this.getClass().getDeclaredFields()).map(var1 -> {
         try {
            var1.setAccessible(true);
            return var1.get(this);
         } catch (IllegalAccessException var3) {
            var3.printStackTrace();
            return null;
         }
      }).filter(var0 -> var0 instanceof Setting).map(var0 -> (Setting)var0).collect(Collectors.toList());
   }

   public boolean isPremium() {
      return false;
   }

   protected final l1ll111IIIl scopedRCTRepository() {
      return II1Il11l111II11IIl.l1I1IlllIlI().l1lll11l1l();
   }

   public boolean isRenderSetting() {
      return true;
   }

   @Generated
   public boolean isPriority() {
      return this.priority;
   }

   @Generated
   @Override
   public String toString() {
      return "Module(info="
         + this.getInfo()
         + ", id="
         + this.getId()
         + ", name="
         + this.getName()
         + ", nameLower="
         + this.getNameLower()
         + ", category="
         + this.getCategory()
         + ", description="
         + this.getDescription()
         + ", botModule="
         + this.isBotModule()
         + ", enabledRaw="
         + this.isEnabled()
         + ", priority="
         + this.isPriority()
         + ", keyCode="
         + this.getKeyCode()
         + ", keyModifiers="
         + this.getKeyModifiers()
         + ", activationPending="
         + this.activationPending
         + ")";
   }

   @Generated
   public String getName() {
      return this.name;
   }

   public void setKeyModifiers(int var1) {
      if (this.keyModifiers != var1) {
         this.keyModifiers = var1;
         this.notifyConfigChanged();
      }
   }

   protected final void notifyConfigChanged() {
      II1Il11l111II11IIl var1 = II1Il11l111II11IIl.l1I1IlllIlI();
      ConfigManager var2 = var1 == null ? null : var1.lIIll1llIll11I11Il();
      if (var2 != null) {
         var2.l11I1lIll1III();
      }
   }

   private boolean deferActivation() {
      synchronized (PENDING_ACTIVATION) {
         if (clientStarted) {
            return false;
         }

         this.enabledRaw = true;
         this.activationPending = true;
         PENDING_ACTIVATION.add(this);
         return true;
      }
   }

   private void dropPendingActivation() {
      synchronized (PENDING_ACTIVATION) {
         this.activationPending = false;
         PENDING_ACTIVATION.remove(this);
      }
   }

   @Generated
   public ModuleCategory getCategory() {
      return this.category;
   }

   private static void rethrowFatal(Throwable var0) {
      if (var0 instanceof VirtualMachineError var1) {
         throw var1;
      }
   }

   public List<KeybindSetting> getBindSettings() {
      ArrayList var1 = new ArrayList();

      for (Setting var3 : this.getConfigSettings()) {
         if (var3 instanceof KeybindSetting var4 && !(var3 instanceof l1l1I1Ill1ll)) {
            var1.add(var4);
         }
      }

      return var1;
   }

   public String getDescription() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return this.description != null && !this.description.isBlank() ? II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(this.description) : "";
      }
   }

   public List<Setting> getConfigSettings() {
      Set var1 = Collections.newSetFromMap(new IdentityHashMap());
      ArrayList var2 = new ArrayList();

      for (Class var3 = this.getClass();
         var3 != null && var3 != Module.class && Module.class.isAssignableFrom(var3);
         var3 = var3.getSuperclass()
      ) {
         for (Field var7 : var3.getDeclaredFields()) {
            if (!Iterable.class.isAssignableFrom(var7.getType()) || var7.getGenericType().getTypeName().contains("Setting")) {
               Object var8;
               try {
                  var7.setAccessible(true);
                  var8 = var7.get(this);
               } catch (Exception var10) {
                  continue;
               }

               collectSettings(var8, var1, var2);
            }
         }
      }

      for (Setting var12 : this.getSettings()) {
         collectSettings(var12, var1, var2);
      }

      var2.removeIf(this::isConfigExcluded);
      return var2;
   }

   @Generated
   public ModuleInfo getInfo() {
      return this.info;
   }

   public static void onClientStarted() {
      ArrayList var0;
      synchronized (PENDING_ACTIVATION) {
         clientStarted = true;
         var0 = new ArrayList<>(PENDING_ACTIVATION);
         PENDING_ACTIVATION.clear();
      }

      for (Module var2 : var0) {
         if (var2.activationPending) {
            var2.activationPending = false;
            if (var2.enabledRaw) {
               var2.runOnEnable();
            }
         }
      }
   }

   private void runOnEnable() {
      try {
         this.onEnable();
      } catch (Throwable var2) {
         rethrowFatal(var2);
         this.enabledRaw = false;
         EventManager.unregister(this);
         this.reportFailure("onEnable", var2);
      }
   }

   protected Module(String var1, String var2, String var3, ModuleCategory var4) {
      this.info = null;
      this.id = var1;
      this.name = var2;
      this.nameLower = var2.toLowerCase(Locale.ROOT);
      this.category = var4;
      this.description = var3 == null ? "" : var3;
      this.botModule = false;
      this.enabledRaw = false;
      this.keyCode = -1;
   }

   public void toggle() {
      if (this.activationPending) {
         this.dropPendingActivation();
         this.enabledRaw = false;
      } else if (this.enabledRaw) {
         this.enabledRaw = false;
         this.runOnDisable();
      } else if (!this.deferActivation()) {
         this.enabledRaw = true;
         this.runOnEnable();
      }

      this.notifyConfigChanged();
   }

   private void runOnDisable() {
      try {
         this.onDisable();
      } catch (Throwable var2) {
         rethrowFatal(var2);
         EventManager.unregister(this);
         this.reportFailure("onDisable", var2);
      }
   }

   public void load(JsonObject var1) {
      if (var1 != null) {
         Boolean var2 = null;

         try {
            var2 = var1.has("enabledRaw") ? var1.get("enabledRaw").getAsBoolean() : null;
            if (var1.has("priority")) {
               this.priority = var1.get("priority").getAsBoolean();
            }

            if (var1.has("keyCode")) {
               this.setKeyCode(var1.get("keyCode").getAsInt());
            }

            this.keyModifiers = var1.has("keyModifiers") ? var1.get("keyModifiers").getAsInt() : 0;
         } catch (Exception var11) {
            var11.printStackTrace();
         }

         JsonObject var3 = null;

         try {
            var3 = var1.getAsJsonObject("Settings");
         } catch (Exception var10) {
            var10.printStackTrace();
         }

         if (var3 != null) {
            for (Setting var5 : this.getConfigSettings()) {
               String var6 = var5.getKey();
               if (var3.has(var6)) {
                  try {
                     var5.load(var3);
                  } catch (Exception var9) {
                     System.err.println("[Config] bad value " + this.name + "#" + var6 + ": " + var9);
                  }
               }
            }
         }

         try {
            if (var2 != null && var2 != this.isEnabledRaw()) {
               this.toggle();
            }
         } catch (Throwable var8) {
            rethrowFatal(var8);
            var8.printStackTrace();
         }
      }
   }

   protected Module() {
      if (this.info == null) {
         throw new IllegalStateException("ModuleAnnotation is required for " + this.getClass().getName());
      }

      this.id = "zenith:" + this.getClass().getSimpleName().toLowerCase(Locale.ROOT);
      this.name = this.info.name();
      this.nameLower = this.name.toLowerCase(Locale.ROOT);
      this.category = this.info.category();
      this.description = this.info.description();
      this.botModule = this.info.ll111IlI111lllIIIlIl();
      this.enabledRaw = false;
      this.keyCode = -1;
   }

   public boolean scopedRCTRepository(Object var1) {
      return false;
   }

   @Generated
   public void setName(String var1) {
      this.name = var1;
   }

   @Generated
   public void setPriority(boolean var1) {
      this.priority = var1;
   }

   @Generated
   public int getKeyModifiers() {
      return this.keyModifiers;
   }

   public void onEnable() {
      EventManager.register(this);
      EventManager.call(new ll1l11l11l1llI1(this, this.enabledRaw));
   }

   @Override
   public int hashCode() {
      return System.identityHashCode(this);
   }

   public void onDisable() {
      EventManager.unregister(this);
      EventManager.call(new ll1l11l11l1llI1(this, this.enabledRaw));
   }

   private static void collectSettings(Object var0, Set<Setting> var1, List<Setting> var2) {
      if (var0 instanceof GroupSetting var3) {
         if (var1.add(var3)) {
            for (Setting var8 : var3.getSettings()) {
               collectSettings(var8, var1, var2);
            }
         }
      } else if (var0 instanceof Setting var4) {
         if (var1.add(var4)) {
            var2.add(var4);
         }
      } else if (var0 instanceof Setting[] var5) {
         for (Setting var10 : var5) {
            collectSettings(var10, var1, var2);
         }
      } else if (var0 instanceof Iterable) {
         for (Object var14 : (Iterable)var0) {
            if (var14 instanceof Setting) {
               collectSettings(var14, var1, var2);
            }
         }
      }
   }

   public ModulePreviewStage.Kind previewKind_R1() {
      return null;
   }

   @Override
   public boolean equals(Object var1) {
      return this == var1;
   }

   @Generated
   public int getKeyCode() {
      return this.keyCode;
   }

   public boolean isBotModule() {
      return this.botModule;
   }

   protected boolean isConfigExcluded(Setting var1) {
      return false;
   }

   @Generated
   public void setInfo(ModuleInfo var1) {
      this.info = var1;
   }

   public boolean collectSettings() {
      return false;
   }

   private void reportFailure(String var1, Throwable var2) {
      System.err.println("[Module] " + this.name + "#" + var1 + " failed, module is off: " + var2);
      var2.printStackTrace();
   }

   public boolean isEnabled() {
      return this.enabledRaw;
   }

   public String getGroup() {
      return this.info == null ? "" : this.info.llIlIll11111lIllllIIlIII1();
   }

   @Generated
   public String getId() {
      return this.id;
   }

   public int compareTo(@NotNull Module var1) {
      return var1.getName().compareTo(this.name);
   }

   public JsonObject save() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("enabledRaw", this.enabledRaw);
      var1.addProperty("priority", this.priority);
      var1.addProperty("keyCode", this.keyCode);
      var1.addProperty("keyModifiers", this.keyModifiers);
      JsonObject var2 = new JsonObject();

      for (Setting var4 : this.getConfigSettings()) {
         try {
            var4.safe(var2);
         } catch (Exception var6) {
            System.err.println("[Config] can't save " + this.name + "#" + var4.getKey() + ": " + var6);
         }
      }

      var1.add("Settings", var2);
      return var1;
   }

   public void setToggled(boolean var1) {
      if (var1 && !this.isEnabledRaw()) {
         this.toggle();
      }

      if (!var1 && this.isEnabledRaw()) {
         this.toggle();
      }
   }

   protected final RotationManager scopedRotationManager() {
      return II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter();
   }

   protected final void disableSelf() {
      this.setToggled(false);
   }

   @Generated
   public String getNameLower() {
      return this.nameLower;
   }

   public boolean isEnabledRaw() {
      if (__avt == 23070) {
         return this.enabledRaw;
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean isHidden() {
      return this.info != null && this.info.llIIl1lllllII();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public void setEnabled(boolean var1) {
      this.enabledRaw = var1;
   }

   public void setKeyCode(int var1) {
      if (this.keyCode != var1) {
         this.keyCode = var1;
         this.notifyConfigChanged();
      }
   }

   public List<Module> getSurfacedModules() {
      return Collections.emptyList();
   }
}
