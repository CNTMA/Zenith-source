package org.zenith;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import lombok.Generated;
import org.zenith.base.bot.client.BotPersistence;
import org.zenith.base.bot.client.HeadlessBots;

public class l1l1I1I1II1Il1l1lI {
   private final String ll1IllI1lI1l;
   private final File file;
   private boolean priority;
   private static final Map<String, JsonObject> I1II1Il1l1ll11IlIII1IIl1IlIlI = new LinkedHashMap<>();
   private static final int __avt = __aetherealVaultGate();

   @Generated
   public boolean isPriority() {
      return this.priority;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void load(JsonObject var1) {
      if (var1.has("ConfigData")) {
         JsonObject var2 = var1.getAsJsonObject("ConfigData");
         if (var2.has("priority")) {
            this.priority = var2.get("priority").getAsBoolean();
         }
      }

      loadState(var1);
   }

   private static void II1Il11l111II11IIl(JsonObject var0, List<Setting> var1) {
      if (var0.has("Settings") && var0.get("Settings").isJsonObject()) {
         JsonObject var2 = var0.getAsJsonObject("Settings");

         for (Setting var4 : var1) {
            if (var2.has(var4.getKey())) {
               try {
                  var4.load(var2);
               } catch (Exception var6) {
                  System.err.println("[Config] bad value " + var4.getKey() + ": " + var6);
               }
            }
         }
      }
   }

   @Generated
   public File getFile() {
      return this.file;
   }

   public void lIIlII1IlII1IIl() {
      if (__avt == 23070) {
         this.priority = !this.priority;
      } else {
         throw new IllegalStateException();
      }
   }

   private static Set<String> Il1II11Ill1Il11l1llIl11lIIIIl(JsonObject var0) {
      HashSet var1 = new HashSet();
      if (var0 != null && var0.has("Settings") && var0.get("Settings").isJsonObject()) {
         for (String var3 : var0.getAsJsonObject("Settings").keySet()) {
            if (var3.endsWith(".known")) {
               var3 = var3.substring(0, var3.length() - ".known".length());
            } else if (var3.endsWith("_mods")) {
               var3 = var3.substring(0, var3.length() - "_mods".length());
            }

            var1.add(var3);
         }

         return var1;
      } else {
         return var1;
      }
   }

   private static void II1Il11l111II11IIl(String var0, Runnable var1) {
      try {
         var1.run();
      } catch (Throwable var3) {
         rethrowFatal(var3);
         System.err.println("[Config] section " + var0 + " failed: " + var3);
         var3.printStackTrace();
      }
   }

   public l1l1I1I1II1Il1l1lI(String var1) {
      this.ll1IllI1lI1l = var1;
      this.file = new File(ConfigManager.I1lIIl1I1l11l1IlIIII11lIlIll1, var1 + "." + "Zenith".toLowerCase());
      if (!this.file.exists()) {
         try {
            this.file.createNewFile();
         } catch (IOException var3) {
            var3.printStackTrace();
         }
      }
   }

   static void rethrowFatal(Throwable var0) {
      if (var0 instanceof VirtualMachineError var1) {
         throw var1;
      }
   }

   public JsonObject save() {
      if (__avt == 23070) {
         try {
            JsonObject var1 = new JsonObject();
            JsonObject var2 = new JsonObject();
            var2.addProperty("name", this.ll1IllI1lI1l);
            var2.addProperty("priority", this.priority);
            var1.add("ConfigData", var2);
            var1.add("Styles", II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().save());
            JsonObject var3 = new JsonObject();
            var3.addProperty("name", llll1Il1lII1.IIIl1lIl1I1111llIlI1IIlIlI(II1Il11l111II11IIl.l1I1IlllIlI().Ill111IlI11l().l11IllIlI1II1lllI11l11()));
            var3.addProperty("weapon", llll1Il1lII1.IIIl1lIl1I1111llIlI1IIlIlI(II1Il11l111II11IIl.l1I1IlllIlI().Ill111IlI11l().I111llIIlIllI11I1IlI1111IIl()));
            var3.add("Settings", IIIlll111l111(II1Il11l111II11IIl.l1I1IlllIlI().Ill111IlI11l().getSettings()));
            var1.add("FiguraData", var3);
            if (II1Il11l111II11IIl.l1I1IlllIlI().I1l11IIlIIIll1l1lI1II() != null) {
               JsonObject var4 = new JsonObject();
               var4.add("Settings", IIIlll111l111(II1Il11l111II11IIl.l1I1IlllIlI().I1l11IIlIIIll1l1lI1II().getSettings()));
               var1.add("EmoteData", var4);
            }

            var1.add("PetData", II1Il11l111II11IIl.l1I1IlllIlI().I1I1lI111lII1().save());
            WardrobeManager var13 = WardrobeManager.l1llI1II111();
            if (var13 != null) {
               var1.add("Wardrobe", var13.lI111llIlIlI1IIIlIl1l());
            }

            JsonObject var5 = new JsonObject();

            for (Module var7 : II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().l111lll1lIlIIIIll1Il1IlIl1()) {
               try {
                  var5.add(var7.getId(), var7.save());
               } catch (Throwable var11) {
                  rethrowFatal(var11);
                  var11.printStackTrace();
               }
            }

            synchronized (I1II1Il1l1ll11IlIII1IIl1IlIlI) {
               I1II1Il1l1ll11IlIII1IIl1IlIlI.forEach((var1x, var2x) -> {
                  if (!var5.has(var1x)) {
                     var5.add(var1x, var2x.deepCopy());
                  }
               });
            }

            var1.add("Modules", var5);
            JsonObject var15 = new JsonObject();
            var15.addProperty("language", II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().getLanguageName());
            var1.add("Language", var15);
            JsonObject var16 = new JsonObject();
            if (II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI() != null) {
               II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().safe(var16);
            }

            var1.add("Interface", var16);
            return var1;
         } catch (Throwable var12) {
            rethrowFatal(var12);
            var12.printStackTrace();
            return null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static double II1Il11l111II11IIl(Set<String> var0, Set<String> var1) {
      int var2 = 0;

      for (String var4 : var0) {
         if (var1.contains(var4)) {
            var2++;
         }
      }

      return var2 == 0 ? 0.0 : (double)var2 / (var0.size() + var1.size() - var2);
   }

   private static Map<Module, String> II1Il11l111II11IIl(JsonObject var0, Set<String> var1, List<Module> var2) {
      HashMap var3 = new HashMap();
      if (var2.isEmpty()) {
         return var3;
      }

      HashSet var4 = new HashSet();

      for (Module var6 : II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().l111lll1lIlIIIIll1Il1IlIl1()) {
         var4.add(var6.getId());
         var4.add(var6.getName());
      }

      HashMap var25 = new HashMap();

      for (Entry var7 : var0.entrySet()) {
         String var8 = (String)var7.getKey();
         if (!var1.contains(var8) && !var4.contains(var8) && var8.startsWith("zenith:") && ((JsonElement)var7.getValue()).isJsonObject()) {
            Set var9 = Il1II11Ill1Il11l1llIl11lIIIIl(((JsonElement)var7.getValue()).getAsJsonObject());
            if (!var9.isEmpty()) {
               var25.put(var8, var9);
            }
         }
      }

      if (var25.isEmpty()) {
         return var3;
      }

      HashMap var27 = new HashMap();

      for (Module var30 : var2) {
         try {
            Set var32 = Il1II11Ill1Il11l1llIl11lIIIIl(var30.save());
            if (!var32.isEmpty()) {
               var27.put(var30, var32);
            }
         } catch (Throwable var24) {
            rethrowFatal(var24);
         }
      }

      boolean var29 = true;

      while (var29 && !var25.isEmpty() && !var27.isEmpty()) {
         var29 = false;
         HashMap var31 = new HashMap();
         HashMap var33 = new HashMap();
         HashMap var10 = new HashMap();
         HashMap var11 = new HashMap();
         HashSet var12 = new HashSet();
         HashSet var13 = new HashSet();

         for (Entry var15 : var25.entrySet()) {
            for (Entry var17 : var27.entrySet()) {
               double var18 = II1Il11l111II11IIl((Set<String>)var15.getValue(), (Set<String>)var17.getValue());
               if (!(var18 <= 0.0)) {
                  double var20 = var10.getOrDefault(var15.getKey(), 0.0);
                  if (var18 > var20) {
                     var10.put((String)var15.getKey(), var18);
                     var31.put((String)var15.getKey(), (Module)var17.getKey());
                     var12.remove(var15.getKey());
                  } else if (var18 == var20) {
                     var12.add((String)var15.getKey());
                  }

                  double var22 = var11.getOrDefault(var17.getKey(), 0.0);
                  if (var18 > var22) {
                     var11.put((Module)var17.getKey(), var18);
                     var33.put((Module)var17.getKey(), (String)var15.getKey());
                     var13.remove(var17.getKey());
                  } else if (var18 == var22) {
                     var13.add((Module)var17.getKey());
                  }
               }
            }
         }

         for (Entry var36 : var31.entrySet()) {
            String var38 = (String)var36.getKey();
            Module var39 = (Module)var36.getValue();
            if (!var12.contains(var38) && !var13.contains(var39) && !((Double)var10.get(var38) < 0.5) && var38.equals(var33.get(var39))) {
               var3.put(var39, var38);
               var29 = true;
            }
         }

         for (Entry var37 : var3.entrySet()) {
            var27.remove(var37.getKey());
            var25.remove(var37.getValue());
         }
      }

      return var3;
   }

   private static JsonObject IIIlll111l111(List<Setting> var0) {
      JsonObject var1 = new JsonObject();

      for (Setting var3 : var0) {
         try {
            var3.safe(var1);
         } catch (Exception var5) {
            var5.printStackTrace();
         }
      }

      return var1;
   }

   private static void l11Il1Il1IIl(JsonObject var0) {
      if (var0.has("Modules") && var0.get("Modules").isJsonObject()) {
         JsonObject var1 = var0.getAsJsonObject("Modules");
         HashSet var2 = new HashSet();
         ArrayList var3 = new ArrayList();

         for (Module var5 : II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().l111lll1lIlIIIIll1Il1IlIl1()) {
            try {
               String var6 = var5.getId();
               JsonElement var7 = var1.get(var6);
               if ((var7 == null || !var7.isJsonObject()) && var5.getId().startsWith("zenith:")) {
                  var6 = var5.getName();
                  var7 = var1.get(var6);
               }

               if (var7 != null && var7.isJsonObject()) {
                  var2.add(var6);
                  var5.load(var7.getAsJsonObject());
               } else {
                  var3.add(var5);
               }
            } catch (Throwable var11) {
               rethrowFatal(var11);
               System.err.println("[Config] module " + var5.getName() + " failed to load: " + var11);
               var11.printStackTrace();
            }
         }

         Map var12 = II1Il11l111II11IIl(var1, var2, var3);
         if (!var12.isEmpty()) {
            System.out.println("[Config] " + var12.size() + " module(s) matched by settings (config from another build)");
         }

         for (Module var15 : var3) {
            try {
               String var17 = (String)var12.get(var15);
               if (var17 != null) {
                  var2.add(var17);
                  var15.load(var1.getAsJsonObject(var17));
               } else {
                  var15.load(null);
               }
            } catch (Throwable var10) {
               rethrowFatal(var10);
               System.err.println("[Config] module " + var15.getName() + " failed to load: " + var10);
               var10.printStackTrace();
            }
         }

         synchronized (I1II1Il1l1ll11IlIII1IIl1IlIlI) {
            for (Entry var18 : var1.entrySet()) {
               if (!var2.contains(var18.getKey()) && ((JsonElement)var18.getValue()).isJsonObject() && ((String)var18.getKey()).contains(":")) {
                  I1II1Il1l1ll11IlIII1IIl1IlIlI.put((String)var18.getKey(), ((JsonElement)var18.getValue()).getAsJsonObject().deepCopy());
               }
            }
         }
      }
   }

   @Generated
   public String getName() {
      return this.ll1IllI1lI1l;
   }

   public static void loadState(JsonObject var0) {
      II1Il11l111II11IIl("BotData", () -> {
         if (!BotPersistence.exists() && var0.has("BotData") && var0.get("BotData").isJsonObject()) {
            HeadlessBots.loadState(var0.getAsJsonObject("BotData"));
         }
      });
      II1Il11l111II11IIl("Styles", () -> {
         if (var0.has("Styles")) {
            II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().load(var0.getAsJsonObject("Styles"));
         }
      });
      II1Il11l111II11IIl("FiguraData", () -> {
         if (var0.has("FiguraData")) {
            JsonObject var1 = var0.getAsJsonObject("FiguraData");
            if (var1.has("name")) {
               II1Il11l111II11IIl.l1I1IlllIlI().Ill111IlI11l().l1I1IIl111Il1l1l(llll1Il1lII1.l111lIIIIIll11lI1l1lI1llIII(var1.get("name").getAsString()));
            }

            if (var1.has("weapon")) {
               II1Il11l111II11IIl.l1I1IlllIlI().Ill111IlI11l().IIIlll111l111(llll1Il1lII1.l111lIIIIIll11lI1l1lI1llIII(var1.get("weapon").getAsString()));
            }

            II1Il11l111II11IIl(var1, II1Il11l111II11IIl.l1I1IlllIlI().Ill111IlI11l().getSettings());
         }
      });
      II1Il11l111II11IIl("EmoteData", () -> {
         if (var0.has("EmoteData") && var0.get("EmoteData").isJsonObject() && II1Il11l111II11IIl.l1I1IlllIlI().I1l11IIlIIIll1l1lI1II() != null) {
            II1Il11l111II11IIl(var0.getAsJsonObject("EmoteData"), II1Il11l111II11IIl.l1I1IlllIlI().I1l11IIlIIIll1l1lI1II().getSettings());
         }
      });
      II1Il11l111II11IIl("Interface", () -> {
         if (var0.has("Interface") && var0.get("Interface").isJsonObject() && II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI() != null) {
            II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().load(var0.getAsJsonObject("Interface"));
         }
      });
      II1Il11l111II11IIl("Wardrobe", () -> {
         if (var0.has("Wardrobe") && var0.get("Wardrobe").isJsonObject() && WardrobeManager.l1llI1II111() != null) {
            WardrobeManager.l1llI1II111().lllIlIIIII1l(var0.getAsJsonObject("Wardrobe"));
         }
      });
      II1Il11l111II11IIl("PetData", () -> {
         if (var0.has("PetData")) {
            JsonObject var1 = var0.getAsJsonObject("PetData");
            II1Il11l111II11IIl.l1I1IlllIlI().I1I1lI111lII1().load(var1);
         }
      });
      II1Il11l111II11IIl("Language", () -> {
         if (var0.has("Language")) {
            JsonObject var1 = var0.getAsJsonObject("Language");
            if (var1.has("language")) {
               II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().l1Illl1lllllll1l1l1l1IlI11l1(var1.get("language").getAsString());
            }
         }
      });
      II1Il11l111II11IIl("Modules", () -> l11Il1Il1IIl(var0));
   }
}
