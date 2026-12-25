package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.item.ItemStack;

public final class WardrobeManager {
   private static final int I1lII1I11I = 1;
   private static final WardrobeSlot[] l1I111IlIl1lIIl1Il11llII1l = WardrobeSlot.values();
   private static final long I11lllIIlII11lI1I1l = 500L;
   private static final long llIllI1IlllI11IlIlIlll1l = 10000L;
   private static final boolean Ill1IlIIIlIIl1l1 = true;
   private static final boolean Ill11I1llII1 = true;
   private static final boolean lIll111II1lI1IlIllI1lllIlIIl = true;
   private static final boolean lllIlI1I1IIIIIIl111lI1l = false;
   private static final boolean I1Illll1lI1IIIlIIllI11I1I1 = true;
   private static final float l1ll1ll1ll1lll111I111I = 1.0F;
   private static final float Il11l111IIlllIII11ll = 60.0F;
   public final BooleanSetting showSelf = new BooleanSetting("wardrobe.showSelf", "wardrobe.showSelf.desc", true);
   public final BooleanSetting showOthers = new BooleanSetting("wardrobe.showOthers", "wardrobe.showOthers.desc", true);
   public final BooleanSetting particles = new BooleanSetting("wardrobe.particles", "wardrobe.particles.desc", true);
   public final BooleanSetting armorOnSkins = new BooleanSetting("wardrobe.armorOnSkins", "wardrobe.armorOnSkins.desc", false);
   public final BooleanSetting clothesOverArmor = new BooleanSetting("wardrobe.clothesOverArmor", "wardrobe.clothesOverArmor.desc", true);
   public final NumberSetting petScale = new NumberSetting(
      "wardrobe.petScale", 1.0F, 0.5F, 2.0F, 0.05F, "wardrobe.petScale.desc", "x", null, null
   );
   public final NumberSetting particleBudget = new NumberSetting(
      "wardrobe.particleBudget", 60.0F, 10.0F, 200.0F, 5.0F, "wardrobe.particleBudget.desc", "/s", null, null
   );
   private final WardrobeRepository IIl11ll1IlI = new WardrobeRepository();
   private final Path llI1l1lIlI1IIl1IIIlI11IIl11;
   private final EnumMap<WardrobeSlot, String> I11IIllIl11lll1I1II111 = new EnumMap<>(WardrobeSlot.class);
   private final Map<String, EnumMap<WardrobeSlot, String>> lIIlIlllIII1 = new HashMap<>();
   private final List<WardrobeItem> lIIl1lI11ll111 = new ArrayList<>(8);
   private final List<WardrobeManager.II1Il11l111II11IIl> lllIlIl111l11I = new ArrayList<>();
   private WardrobeItem IIII11lIIIlI1IIIlIl1llI1l1l;
   private boolean I1l1II1lI;
   private int version;
   private String ll1111l1IIll = "";
   private long ll1llI1I1IlllI1lI111;
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void l1I1IlllIlI(String var1, Map<WardrobeSlot, String> var2) {
      if (var1 != null) {
         String var3 = var1.toLowerCase(Locale.ROOT);
         if (var2 != null && !var2.isEmpty()) {
            this.lIIlIlllIII1.put(var3, new EnumMap<>(var2));
         } else {
            this.lIIlIlllIII1.remove(var3);
         }
      }
   }

   public Map<WardrobeSlot, String> l1IlllIlI1IIIlll1llI11I1IIII() {
      return new EnumMap<>(this.I11IIllIl11lll1I1II111);
   }

   public void l1lll11l1l(WardrobeItem var1) {
      this.IIII11lIIIlI1IIIlIl1llI1l1l = var1;
   }

   private boolean l1lIll1lIII() {
      if (lllllll1II111IlII1.II1Il11l111II11IIl(this.llI1l1lIlI1IIl1IIIlI11IIl11, this.Il1ll1lIl1I11III1l1I())) {
         this.ll1111l1IIll = this.llIllIlIIIlIl1I1l1l();
         return true;
      } else {
         return false;
      }
   }

   public boolean IIl1lI1111I1lIIll() {
      return this.I1l1II1lI;
   }

   public void l1I1IlllIlI(WardrobeItem var1) {
      if (var1 != null) {
         this.I11IIllIl11lll1I1II111.put(var1.I11I1I1l1(), var1.RotationManager());
         if (var1.I11I1I1l1() == WardrobeSlot.l1I11IlIl1l11llII1II11ll11) {
            this.I11IIllIl11lll1I1II111.remove(WardrobeSlot.IlIl111lll1IIIIlll1llll);
         } else if (var1.I11I1I1l1() == WardrobeSlot.IlIl111lll1IIIIlll1llll) {
            this.I11IIllIl11lll1I1II111.remove(WardrobeSlot.l1I11IlIl1l11llII1II11ll11);
         }

         this.changed();
      }
   }

   public int l1IIl11lI(Collection<String> var1) {
      EnumMap var2 = new EnumMap<>(WardrobeSlot.class);

      for (String var4 : var1) {
         WardrobeItem var5 = this.IIl11ll1IlI.lI1lIl1I111II1l1II(var4);
         if (var5 != null) {
            var2.put(var5.I11I1I1l1(), var5.RotationManager());
         }
      }

      if (var2.containsKey(WardrobeSlot.l1I11IlIl1l11llII1II11ll11)) {
         var2.remove(WardrobeSlot.IlIl111lll1IIIIlll1llll);
      }

      this.I11IIllIl11lll1I1II111.clear();
      this.I11IIllIl11lll1I1II111.putAll(var2);
      this.changed();
      return var2.size();
   }

   public int II1Il11l111II11IIl(WardrobeManager.II1Il11l111II11IIl var1) {
      return var1 == null ? 0 : this.l1IIl11lI(var1.lll11llll1l().values());
   }

   private void II1Il11l111II11IIl(JsonObject var1, boolean var2) {
      try {
         if (var1.has("equipped") && var1.get("equipped").isJsonObject()) {
            EnumMap var3 = this.I1IIIlll11l1llIl1ll(var1.getAsJsonObject("equipped"));
            this.I11IIllIl11lll1I1II111.clear();
            this.I11IIllIl11lll1I1II111.putAll(var3);
         }
      } catch (RuntimeException var11) {
         this.I11IIllIl11lll1I1II111.clear();
      }

      if (var2 && var1.has("presets") && var1.get("presets").isJsonArray()) {
         this.lllIlIl111l11I.clear();

         for (JsonElement var4 : var1.getAsJsonArray("presets")) {
            try {
               if (var4.isJsonObject()) {
                  JsonObject var5 = var4.getAsJsonObject();
                  String var6 = var5.has("name") ? var5.get("name").getAsString() : "";
                  if (!var6.isBlank() && var5.has("items") && var5.get("items").isJsonObject()) {
                     EnumMap var7 = this.I1IIIlll11l1llIl1ll(var5.getAsJsonObject("items"));
                     if (!var7.isEmpty()) {
                        this.lllIlIl111l11I
                           .add(new WardrobeManager.II1Il11l111II11IIl(var6, var7, var5.has("createdAt") ? var5.get("createdAt").getAsLong() : 0L));
                     }
                  }
               }
            } catch (RuntimeException var10) {
            }
         }
      }

      JsonObject var13 = var1.has("settings") && var1.get("settings").isJsonObject() ? var1.getAsJsonObject("settings") : new JsonObject();

      for (Setting var15 : this.I1Illl111l11Illl1Il111()) {
         try {
            JsonElement var16 = var13.get(var15.getKey());
            if (var16 != null && var16.isJsonPrimitive()) {
               if (var15 instanceof BooleanSetting var17) {
                  var17.setEnabled(var16.getAsBoolean());
               } else if (var15 instanceof NumberSetting var8) {
                  var8.IllIIlIlllIIIIl1lIIl(var16.getAsFloat());
               }
            }
         } catch (RuntimeException var9) {
         }
      }
   }

   public void l1lIll1l1III1I() {
      this.lIIlIlllIII1.clear();
   }

   private void tick() {
      long var1 = System.currentTimeMillis();
      if (var1 >= this.ll1llI1I1IlllI1lI111 && !this.llIllIlIIIlIl1I1l1l().equals(this.ll1111l1IIll)) {
         this.ll1llI1I1IlllI1lI111 = var1 + (this.l1lIll1lIII() ? 500L : 10000L);
      }
   }

   public void I111IIll11l(boolean var1) {
      this.I1l1II1lI = var1;
   }

   public void IllI1l1l1(WardrobeItem var1) {
      if (this.II1Il11l111II11IIl(var1)) {
         this.l1I1IlllIlI(var1.I11I1I1l1());
      } else {
         this.l1I1IlllIlI(var1);
      }
   }

   public II111I1llI1l1 CaptchaLogger(List<WardrobeItem> var1) {
      if (this.II1Il11l111II11IIl(var1, WardrobeSlot.I1l111llll) != null) {
         return null;
      }

      String var2 = null;
      int var3 = 0;

      for (WardrobeItem var5 : var1) {
         if (var5.I1I11lIIlIlII() == lI1lIl1I111II1l1II.I1l11IlIl1Ill11111I) {
            if (var5.llIIIl1llll1IlllIlll1II1() == null) {
               return null;
            }

            if (var2 == null) {
               var2 = var5.llIIIl1llll1IlllIlll1II1();
            } else if (!var2.equals(var5.llIIIl1llll1IlllIlll1II1())) {
               return null;
            }

            var3++;
         }
      }

      II111I1llI1l1 var6 = this.IIl11ll1IlI.WardrobeItem(var2);
      return var6 != null && var3 == var6.pieces().size() && var3 > 0 ? var6 : null;
   }

   private void changed() {
      this.version++;
      this.l1lIll1lIII();
   }

   public boolean IllI1l1l1(WardrobeManager.II1Il11l111II11IIl var1) {
      return var1 != null && !this.I11IIllIl11lll1I1II111.isEmpty() && this.I11IIllIl11lll1I1II111.equals(var1.lll11llll1l());
   }

   public WardrobeManager(Path var1) {
      this.llI1l1lIlI1IIl1IIIlI11IIl11 = var1.resolve("wardrobe").resolve("wardrobe.json");
      this.IIl11ll1IlI.load();
      this.load();
      this.ll1111l1IIll = this.llIllIlIIIlIl1I1l1l();
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var1x -> {
         this.tick();
         if (var1x.getOverlay() == null) {
            this.IIl11ll1IlI.II1Il11l111II11IIl(var1x, 2);
         }
      });
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var1x -> {
         if (!this.llIllIlIIIlIl1I1l1l().equals(this.ll1111l1IIll)) {
            this.l1lIll1lIII();
         }
      });
   }

   private String llIllIlIIIlIl1I1l1l() {
      StringBuilder var1 = new StringBuilder();

      for (Setting var3 : this.I1Illl111l11Illl1Il111()) {
         if (var3 instanceof BooleanSetting var4) {
            var1.append(var4.isEnabled()).append('|');
         } else if (var3 instanceof NumberSetting var5) {
            var1.append(var5.IlIIl1IIl1IlI1IIl1Il1()).append('|');
         }
      }

      return var1.toString();
   }

   public static WardrobeManager l1llI1II111() {
      if (__avt == 23070) {
         org.zenith.II1Il11l111II11IIl var0 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
         return var0 == null ? null : var0.IIlIlll11I1III1IIlIl111111ll_R1();
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean III1II11I111(String var1) {
      String var2 = var1 == null ? "" : var1.strip();

      for (WardrobeManager.II1Il11l111II11IIl var4 : this.lllIlIl111l11I) {
         if (var4.name().equalsIgnoreCase(var2)) {
            return true;
         }
      }

      return false;
   }

   public int l1IIIIlIIIl1llI11lI11ll() {
      return this.I11IIllIl11lll1I1II111.size();
   }

   public List<WardrobeItem> MojangApi(String var1, boolean var2) {
      this.lIIl1lI11ll111.clear();
      EnumMap var3 = var2 ? this.I11IIllIl11lll1I1II111 : (var1 == null ? null : this.lIIlIlllIII1.get(var1.toLowerCase(Locale.ROOT)));
      if (var3 == null) {
         return this.lIIl1lI11ll111;
      }

      WardrobeItem var4 = var2 && this.I1l1II1lI ? this.IIII11lIIIlI1IIIlIl1llI1l1l : null;

      for (WardrobeSlot var8 : l1I111IlIl1lIIl1Il11llII1l) {
         WardrobeItem var9 = var4 != null && var4.I11I1I1l1() == var8 ? var4 : this.IIl11ll1IlI.lI1lIl1I111II1l1II((String)var3.get(var8));
         if (var9 != null) {
            this.lIIl1lI11ll111.add(var9);
         }
      }

      WardrobeItem var10 = this.II1Il11l111II11IIl(this.lIIl1lI11ll111, WardrobeSlot.l1I11IlIl1l11llII1II11ll11);
      WardrobeItem var11 = this.II1Il11l111II11IIl(this.lIIl1lI11ll111, WardrobeSlot.IlIl111lll1IIIIlll1llll);
      if (var10 != null && var11 != null) {
         this.lIIl1lI11ll111.remove(var4 == var11 ? var10 : var11);
      }

      return this.lIIl1lI11ll111;
   }

   private JsonObject Il1ll1lIl1I11III1l1I() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("format", 1);
      var1.add("equipped", lIIl11l111lIIl1ll(this.I11IIllIl11lll1I1II111));
      JsonArray var2 = new JsonArray();

      for (WardrobeManager.II1Il11l111II11IIl var4 : this.lllIlIl111l11I) {
         JsonObject var5 = new JsonObject();
         var5.addProperty("name", var4.name());
         var5.addProperty("createdAt", var4.Ill11lI1lIlllIl());
         var5.add("items", lIIl11l111lIIl1ll(var4.lll11llll1l()));
         var2.add(var5);
      }

      var1.add("presets", var2);
      JsonObject var8 = new JsonObject();

      for (Setting var10 : this.I1Illl111l11Illl1Il111()) {
         if (var10 instanceof BooleanSetting var6) {
            var8.addProperty(var10.getKey(), var6.isEnabled());
         } else if (var10 instanceof NumberSetting var7) {
            var8.addProperty(var10.getKey(), var7.IlIIl1IIl1IlI1IIl1Il1());
         }
      }

      var1.add("settings", var8);
      return var1;
   }

   public boolean II1Il11l111II11IIl(WardrobeItem var1) {
      return var1 != null && var1.RotationManager().equals(this.I11IIllIl11lll1I1II111.get(var1.I11I1I1l1()));
   }

   public JsonObject lI111llIlIlI1IIIlIl1l() {
      return this.Il1ll1lIl1I11III1l1I();
   }

   public WardrobeItem II1Il11l111II11IIl(WardrobeSlot var1) {
      return this.IIl11ll1IlI.lI1lIl1I111II1l1II(this.I11IIllIl11lll1I1II111.get(var1));
   }

   public boolean MojangApi(String var1, WardrobeManager.II1Il11l111II11IIl var2) {
      return false;
   }

   public List<WardrobeManager.II1Il11l111II11IIl> IlI1l1Il1l1Ill1Ill1IlIIlll() {
      return List.copyOf(this.lllIlIl111l11I);
   }

   public void II1Il11l111II11IIl(II111I1llI1l1 var1) {
      if (var1 != null) {
         for (String var3 : var1.pieces()) {
            WardrobeItem var4 = this.IIl11ll1IlI.lI1lIl1I111II1l1II(var3);
            if (var4 != null) {
               this.I11IIllIl11lll1I1II111.put(var4.I11I1I1l1(), var4.RotationManager());
               if (var4.I11I1I1l1() == WardrobeSlot.l1I11IlIl1l11llII1II11ll11) {
                  this.I11IIllIl11lll1I1II111.remove(WardrobeSlot.IlIl111lll1IIIIlll1llll);
               } else if (var4.I11I1I1l1() == WardrobeSlot.IlIl111lll1IIIIlll1llll) {
                  this.I11IIllIl11lll1I1II111.remove(WardrobeSlot.l1I11IlIl1l11llII1II11ll11);
               }
            }
         }

         this.I11IIllIl11lll1I1II111.remove(WardrobeSlot.I1l111llll);
         this.changed();
      }
   }

   public int version() {
      return this.version;
   }

   public void IlI1I11I1II111() {
      if (!this.I11IIllIl11lll1I1II111.isEmpty()) {
         this.I11IIllIl11lll1I1II111.clear();
         this.changed();
      }
   }

   public WardrobeRepository lll11lI1I1I() {
      if (__avt == 23070) {
         return this.IIl11ll1IlI;
      } else {
         throw new IllegalStateException();
      }
   }

   public WardrobeManager.II1Il11l111II11IIl I1l11111lII11I1ll11lIlII(String var1) {
      String var2 = var1 == null ? "" : var1.strip();
      if (!var2.isEmpty() && !this.I11IIllIl11lll1I1II111.isEmpty()) {
         WardrobeManager.II1Il11l111II11IIl var3 = new WardrobeManager.II1Il11l111II11IIl(
            var2, new EnumMap<>(this.I11IIllIl11lll1I1II111), System.currentTimeMillis()
         );
         this.lllIlIl111l11I.removeIf(var1x -> var1x.name().equalsIgnoreCase(var2));
         this.lllIlIl111l11I.add(0, var3);
         this.changed();
         return var3;
      } else {
         return null;
      }
   }

   private void load() {
      JsonObject var1 = lllllll1II111IlII1.l1IIl11lI(this.llI1l1lIlI1IIl1IIIlI11IIl11);
      if (var1 != null) {
         this.II1Il11l111II11IIl(var1, true);
      }
   }

   public void lllIlIIIII1l(JsonObject var1) {
      if (var1 != null) {
         this.II1Il11l111II11IIl(var1, var1.has("presets"));
         this.changed();
      }
   }

   public void l1I1IlllIlI(WardrobeSlot var1) {
      if (this.I11IIllIl11lll1I1II111.remove(var1) != null) {
         this.changed();
      }
   }

   private EnumMap<WardrobeSlot, String> I1IIIlll11l1llIl1ll(JsonObject var1) {
      EnumMap var2 = new EnumMap<>(WardrobeSlot.class);

      for (Entry var4 : var1.entrySet()) {
         WardrobeSlot var5 = WardrobeSlot.WardrobeRepository((String)var4.getKey());
         if (var5 != null && ((JsonElement)var4.getValue()).isJsonPrimitive()) {
            WardrobeItem var6 = this.IIl11ll1IlI.lI1lIl1I111II1l1II(((JsonElement)var4.getValue()).getAsString());
            if (var6 != null && var6.I11I1I1l1() == var5) {
               var2.put(var5, var6.RotationManager());
            }
         }
      }

      return var2;
   }

   public boolean l11II1IIl1IIlIll1IIl(ItemStack var1) {
      WardrobeSlot var2 = WardrobeSlot.l1I1IIl111Il1l1l(var1);
      return var2 != null && this.I11IIllIl11lll1I1II111.containsKey(var2);
   }

   public float II1Il11l111II11IIl(NumberSetting var1) {
      return var1 == this.petScale ? 1.0F : (var1 == this.particleBudget ? 60.0F : var1.IlIIl1IIl1IlI1IIl1Il1());
   }

   public List<Setting> I1Illl111l11Illl1Il111() {
      return List.of(
         this.showSelf,
         this.showOthers,
         this.particles,
         this.armorOnSkins,
         this.clothesOverArmor,
         this.petScale,
         this.particleBudget
      );
   }

   public boolean isDefault() {
      return this.showSelf.isEnabled()
         && this.showOthers.isEnabled()
         && this.particles.isEnabled()
         && !this.armorOnSkins.isEnabled()
         && this.clothesOverArmor.isEnabled()
         && this.petScale.IlIIl1IIl1IlI1IIl1Il1() == 1.0F
         && this.particleBudget.IlIIl1IIl1IlI1IIl1Il1() == 60.0F;
   }

   private static JsonObject lIIl11l111lIIl1ll(Map<WardrobeSlot, String> var0) {
      JsonObject var1 = new JsonObject();

      for (Entry var3 : var0.entrySet()) {
         var1.addProperty(((WardrobeSlot)var3.getKey()).name(), (String)var3.getValue());
      }

      return var1;
   }

   public void I1lI11ll1111II1111Il1IlIlII1() {
      this.showSelf.setEnabled(true);
      this.showOthers.setEnabled(true);
      this.particles.setEnabled(true);
      this.armorOnSkins.setEnabled(false);
      this.clothesOverArmor.setEnabled(true);
      this.petScale.IllIIlIlllIIIIl1lIIl(1.0F);
      this.particleBudget.IllIIlIlllIIIIl1lIIl(60.0F);
   }

   public void l1I1IlllIlI(WardrobeManager.II1Il11l111II11IIl var1) {
      if (this.lllIlIl111l11I.remove(var1)) {
         this.changed();
      }
   }

   public WardrobeItem II1Il11l111II11IIl(List<WardrobeItem> var1, WardrobeSlot var2) {
      for (int var3 = 0; var3 < var1.size(); var3++) {
         if (((WardrobeItem)var1.get(var3)).I11I1I1l1() == var2) {
            return (WardrobeItem)var1.get(var3);
         }
      }

      return null;
   }

   public static final class II1Il11l111II11IIl {
      private final String I1lllIlllI1II1II1l1IlI11I111l;
      private final Map<WardrobeSlot, String> IllIIIIlIllIII11111lll1III1I;
      private final long I1IllIlI1I1lIII1lII1lI1lIIl1;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public long Ill11lI1lIlllIl() {
         return this.I1IllIlI1I1lIII1lII1lI1lIIl1;
      }

      public String name() {
         return this.I1lllIlllI1II1II1l1IlI11I111l;
      }

      public II1Il11l111II11IIl(String var1, Map<WardrobeSlot, String> var2, long var3) {
         this.I1lllIlllI1II1II1l1IlI11I111l = var1;
         this.IllIIIIlIllIII11111lll1III1I = var2;
         this.I1IllIlI1I1lIII1lII1lI1lIIl1 = var3;
      }

      public Map<WardrobeSlot, String> lll11llll1l() {
         return this.IllIIIIlIllIII11111lll1III1I;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I1lllIlllI1II1II1l1IlI11I111l, this.IllIIIIlIllIII11111lll1III1I, this.I1IllIlI1I1lIII1lII1lI1lIIl1);
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "name=" + this.I1lllIlllI1II1II1l1IlI11I111l + ", " + "items=" + this.IllIIIIlIllIII11111lll1III1I + ", " + "createdAt=" + this.I1IllIlI1I1lIII1lII1lI1lIIl1 + "]";
      }
   }
}
