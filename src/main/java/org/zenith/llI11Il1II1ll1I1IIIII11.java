package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.mojang.datafixers.util.Pair;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Type;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.Charset;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.CustomModelDataComponent;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.ChatMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityEquipmentUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.ProfilelessChatMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.text.HoverEvent.ShowItem;
import net.minecraft.util.Identifier;
import net.minecraft.util.Language;

public final class llI11Il1II1ll1I1IIIII11 implements Globals {
   private static final Type l1I1IllIIlIlII = (new TypeToken<LinkedHashMap<String, String>>() {
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }).getType();
   private static final String l1lIIl11Il = "item-names.json";
   private static final long I1l11Ill11lII1lIIlIII = 15000L;
   private static final int l1Il11I = 4000;
   private static final int l11lI11llI1lIl1I1IIlllIl1IlI1I = 12;
   private static final Map<String, String> IIIIllI11l = new ConcurrentHashMap<>();
   private static final Pattern I11Ill1ll1ll11llI1I = Pattern.compile("§.");
   private static volatile boolean dirty;
   private static long IIII11IllllIIIIIl;
   private static final llI11Il1II1ll1I1IIIII11.II1Il11l111II11IIl IllIlIIl1l = new llI11Il1II1ll1I1IIIII11.II1Il11l111II11IIl(
      null, null, null, null, null, null, null, null, null
   );
   private static final Map<ItemStack, llI11Il1II1ll1I1IIIII11.II1Il11l111II11IIl> I1l1l11ll1l = new WeakHashMap<>();
   private static final ExecutorService IIII1I1III1lll1 = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "zenith-item-names");
      var1.setDaemon(true);
      return var1;
   });
   private static final int __avt = __aetherealVaultGate();

   private static llI11Il1II1ll1I1IIIII11.II1Il11l111II11IIl MojangApi(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         NbtComponent var1 = (NbtComponent)var0.get(DataComponentTypes.CUSTOM_DATA);
         Text var2 = (Text)var0.get(DataComponentTypes.CUSTOM_NAME);
         ItemEnchantmentsComponent var3 = (ItemEnchantmentsComponent)var0.get(DataComponentTypes.ENCHANTMENTS);
         Identifier var4 = (Identifier)var0.get(DataComponentTypes.ITEM_MODEL);
         CustomModelDataComponent var5 = (CustomModelDataComponent)var0.get(DataComponentTypes.CUSTOM_MODEL_DATA);
         Language var6 = Language.getInstance();
         llI11Il1II1ll1I1IIIII11.II1Il11l111II11IIl var7 = I1l1l11ll1l.get(var0);
         if (var7 != null && var7.II1Il11l111II11IIl(var1, var2, var3, var4, var5, var6)) {
            return var7;
         }

         var7 = new llI11Il1II1ll1I1IIIII11.II1Il11l111II11IIl(
            var1, var2, var3, var4, var5, var6, I1l11IIlIIIll1l1lI1II(var0), Ill111IlI11l(var0), I1I1lI111lII1(var0)
         );
         I1l1l11ll1l.put(var0, var7);
         return var7;
      } else {
         return IllIlIIl1l;
      }
   }

   public static int size() {
      return IIIIllI11l.size();
   }

   private static void load() {
      File var0 = new File(org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll, "item-names.json");
      if (var0.exists()) {
         try (FileReader var1 = new FileReader(var0)) {
            Map var2 = (Map)new GsonBuilder().create().fromJson(var1, l1I1IllIIlIlII);
            if (var2 != null) {
               IIIIllI11l.putAll(var2);
            }
         } catch (Exception var6) {
         }
      }
   }

   private static void II1Il11l111II11IIl(Map<String, String> var0) {
      try {
         Path var1 = new File(org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll, "item-names.json").toPath();
         Path var2 = var1.resolveSibling("item-names.json.tmp");
         Files.writeString(var2, new GsonBuilder().create().toJson(var0), Charset.defaultCharset());

         try {
            Files.move(var2, var1, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (AtomicMoveNotSupportedException var4) {
            Files.move(var2, var1, StandardCopyOption.REPLACE_EXISTING);
         }
      } catch (Exception var5) {
      }
   }

   public static String I1lIIII1III1lIlIl1l(ItemStack var0) {
      if (!GC.isOnThread()) {
         return I1l11IIlIIIll1l1lI1II(var0) != null ? null : I1l1llll1llIlIl1II11II(Ill111IlI11l(var0), I1I1lI111lII1(var0));
      }

      llI11Il1II1ll1I1IIIII11.II1Il11l111II11IIl var1 = MojangApi(var0);
      return var1.lI1llI11IIlI1lII1l11ll1II1II() != null
         ? null
         : I1l1llll1llIlIl1II11II(var1.IIl11I1I111l11l11IIl1ll1II11(), var1.I111lI11l1I11lll1111lIlIl1lI());
   }

   private static void CaptchaLogger(String var0, String var1) {
      if (var0 != null) {
         String var2 = IIIIllI11l.get(var0);
         if (!var1.equals(var2)) {
            if (var2 != null || IIIIllI11l.size() < 4000) {
               IIIIllI11l.put(var0, var1);
               dirty = true;
            }
         }
      }
   }

   private static String Ill111IlI11l(ItemStack var0) {
      ArrayList var1 = new ArrayList<>(Animation(var0));
      if (var1.isEmpty()) {
         return null;
      }

      Collections.sort(var1);
      return Registries.ITEM.getId(var0.getItem()) + "|nbt|" + String.join(",", var1);
   }

   public static void save() {
      LinkedHashMap var0 = new LinkedHashMap<>(IIIIllI11l);

      try {
         IIII1I1III1lll1.execute(() -> II1Il11l111II11IIl(var0));
      } catch (Exception var2) {
      }
   }

   private static void II11l11I1111II1lIlIlll111Il() {
      if (dirty) {
         long var0 = System.currentTimeMillis();
         if (var0 - IIII11IllllIIIIIl >= 15000L) {
            IIII11IllllIIIIIl = var0;
            dirty = false;
            save();
         }
      }
   }

   private static String I1l1llll1llIlIl1II11II(String var0, String var1) {
      for (String var5 : new String[]{var0, var1}) {
         if (var5 != null) {
            String var6 = IIIIllI11l.get(var5);
            if (var6 != null) {
               return var6;
            }
         }
      }

      return null;
   }

   public static List<String> Animation(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         NbtComponent var1 = (NbtComponent)var0.get(DataComponentTypes.CUSTOM_DATA);
         if (var1 == null) {
            return List.of();
         }

         NbtCompound var2 = var1.copyNbt();
         if (!var2.contains("Enchantments")) {
            return List.of();
         }

         NbtList var3 = var2.getListOrEmpty("Enchantments");
         ArrayList var4 = new ArrayList();

         for (int var5 = 0; var5 < var3.size(); var5++) {
            NbtCompound var6 = var3.getCompoundOrEmpty(var5);
            String var7 = var6.getString("id", "");
            if (!var7.isEmpty()) {
               var4.add(var7 + ":" + var6.getShort("lvl", (short)0));
            }
         }

         return var4;
      } else {
         return List.of();
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (__avt == 23070) {
         if (var1.Ill1ll1I11l1lllIIl()) {
            Packet var2 = var1.lII11l1II11lllI111I1l1I1l1();
            if (var2 instanceof ScreenHandlerSlotUpdateS2CPacket var3) {
               l1IIl11lI(var3.getStack());
            } else if (var2 instanceof InventoryS2CPacket var4) {
               for (ItemStack var10 : var4.contents()) {
                  l1IIl11lI(var10);
               }
            } else if (var2 instanceof EntityEquipmentUpdateS2CPacket var5) {
               for (Pair var12 : var5.getEquipmentList()) {
                  l1IIl11lI((ItemStack)var12.getSecond());
               }
            } else if (var2 instanceof GameMessageS2CPacket var6) {
               II1Il11l111II11IIl(var6.content(), 0);
            } else if (var2 instanceof ProfilelessChatMessageS2CPacket var7) {
               II1Il11l111II11IIl(var7.message(), 0);
            } else if (var2 instanceof ChatMessageS2CPacket var8) {
               II1Il11l111II11IIl(var8.unsignedContent(), 0);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static void II1Il11l111II11IIl(Text var0, int var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (var0 != null && var1 <= 12) {
         if ((var0.getStyle() == null ? null : var0.getStyle().getHoverEvent()) instanceof ShowItem var3) {
            l1IIl11lI(var3.item());
         }

         for (Text var4 : var0.getSiblings()) {
            II1Il11l111II11IIl(var4, var1 + 1);
         }
      }
   }

   private static String I1l11IIlIIIll1l1lI1II(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         NbtComponent var1 = (NbtComponent)var0.get(DataComponentTypes.CUSTOM_DATA);
         if (var1 != null) {
            NbtCompound var2 = var1.copyNbt();
            if (var2.contains("itemServiceId")) {
               String var3 = var2.getCompoundOrEmpty("itemServiceId").getString("name", "");
               if (!var3.isEmpty()) {
                  return var3.replace("_", " ");
               }
            }
         }

         Text var4 = (Text)var0.get(DataComponentTypes.CUSTOM_NAME);
         if (var4 == null) {
            return null;
         }

         String var5 = I11Ill1ll1ll11llI1I.matcher(var4.getString()).replaceAll("").trim();
         return var5.isEmpty() ? null : var5;
      } else {
         return null;
      }
   }

   public llI11Il1II1ll1I1IIIII11() {
      load();
      EventManager.register(this);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void l1IIl11lI(ItemStack var0) {
      if (!GC.isOnThread()) {
         String var2 = I1l11IIlIIIll1l1lI1II(var0);
         if (var2 != null) {
            CaptchaLogger(Ill111IlI11l(var0), var2);
            CaptchaLogger(I1I1lI111lII1(var0), var2);
         }
      } else {
         llI11Il1II1ll1I1IIIII11.II1Il11l111II11IIl var1 = MojangApi(var0);
         if (var1.lI1llI11IIlI1lII1l11ll1II1II() != null) {
            CaptchaLogger(var1.IIl11I1I111l11l11IIl1ll1II11(), var1.lI1llI11IIlI1lII1l11ll1II1II());
            CaptchaLogger(var1.I111lI11l1I11lll1111lIlIl1lI(), var1.lI1llI11IIlI1lII1l11ll1II1II());
         }
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null) {
         for (ItemStack var3 : GC.player.getInventory().getMainStacks()) {
            l1IIl11lI(var3);
         }

         l1IIl11lI(GC.player.getOffHandStack());
      }

      II11l11I1111II1lIlIlll111Il();
   }

   private static String I1I1lI111lII1(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         ItemEnchantmentsComponent var1 = (ItemEnchantmentsComponent)var0.get(DataComponentTypes.ENCHANTMENTS);
         if (var1 != null && !var1.isEmpty()) {
            ArrayList var2 = new ArrayList();

            for (RegistryEntry var4 : var1.getEnchantments()) {
               String var5 = var4.getKey().map(var0x -> var0x.getValue().toString()).orElse(null);
               if (var5 != null) {
                  var2.add(var5 + ":" + var1.getLevel(var4));
               }
            }

            if (var2.isEmpty()) {
               return null;
            }

            Collections.sort(var2);
            StringBuilder var6 = new StringBuilder(Registries.ITEM.getId(var0.getItem()).toString());
            var6.append("|lvl|").append(String.join(",", var2));
            Identifier var7 = (Identifier)var0.get(DataComponentTypes.ITEM_MODEL);
            if (var7 != null) {
               var6.append("|model=").append(var7);
            }

            CustomModelDataComponent var8 = (CustomModelDataComponent)var0.get(DataComponentTypes.CUSTOM_MODEL_DATA);
            if (var8 != null) {
               var6.append("|cmd=").append(var8);
            }

            return var6.toString();
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static void l1IIl11lI() {
   }

   public static final class II1Il11l111II11IIl {
      private final NbtComponent lI11l1Il11l1l1lIllI1lII;
      private final Text l111IIlII1II11Ill1ll1IlII;
      private final ItemEnchantmentsComponent ll1I1Il11I1Ill11lll1IllI1Il;
      private final Identifier l1111l11lIlII;
      private final CustomModelDataComponent III11ll11Illll11lII1l;
      private final Language llI1ll1IIll1lIIIl111I11l;
      private final String IIl11ll11IIIllI1I11111l1I;
      private final String Il1II1lI;
      private final String I1Il11I1111I1I1ll111IIIlIll;
      private static final int __avt = 23070;

      public NbtComponent I1l1Ill1ll1lI1ll11lIlIl1lI1ll() {
         return this.lI11l1Il11l1l1lIllI1lII;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "customData=" + this.lI11l1Il11l1l1lIllI1lII + ", " + "customName=" + this.l111IIlII1II11Ill1ll1IlII + ", " + "enchantments=" + this.ll1I1Il11I1Ill11lll1IllI1Il + ", " + "model=" + this.l1111l11lIlII + ", " + "modelData=" + this.III11ll11Illll11lII1l + ", " + "language=" + this.llI1ll1IIll1lIIIl111I11l + ", " + "known=" + this.IIl11ll11IIIllI1I11111l1I + ", " + "legacy=" + this.Il1II1lI + ", " + "enchant=" + this.I1Il11I1111I1I1ll111IIIlIll + "]";
      }

      private II1Il11l111II11IIl(
         NbtComponent var1,
         Text var2,
         ItemEnchantmentsComponent var3,
         Identifier var4,
         CustomModelDataComponent var5,
         Language var6,
         String var7,
         String var8,
         String var9
      ) {
         this.lI11l1Il11l1l1lIllI1lII = var1;
         this.l111IIlII1II11Ill1ll1IlII = var2;
         this.ll1I1Il11I1Ill11lll1IllI1Il = var3;
         this.l1111l11lIlII = var4;
         this.III11ll11Illll11lII1l = var5;
         this.llI1ll1IIll1lIIIl111I11l = var6;
         this.IIl11ll11IIIllI1I11111l1I = var7;
         this.Il1II1lI = var8;
         this.I1Il11I1111I1I1ll111IIIlIll = var9;
      }

      public Text IIIlIIIll1Ill1Il111l1() {
         return this.l111IIlII1II11Ill1ll1IlII;
      }

      public String I111lI11l1I11lll1111lIlIl1lI() {
         return this.I1Il11I1111I1I1ll111IIIlIll;
      }

      public Identifier II1lIII1I1111Il1ll11I1I1I1l1() {
         return this.l1111l11lIlII;
      }

      public ItemEnchantmentsComponent l111l1l1I11I1II1II1lIIIl() {
         return this.ll1I1Il11I1Ill11lll1IllI1Il;
      }

      public CustomModelDataComponent llIIll1IIIII1lll111() {
         return this.III11ll11Illll11lII1l;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private void equals(
         NbtComponent var1,
         Text var2,
         ItemEnchantmentsComponent var3,
         Identifier var4,
         CustomModelDataComponent var5,
         Language var6,
         String var7,
         String var8,
         String var9
      ) {
      }

      public String lI1llI11IIlI1lII1l11ll1II1II() {
         return this.IIl11ll11IIIllI1I11111l1I;
      }

      boolean II1Il11l111II11IIl(NbtComponent var1, Text var2, ItemEnchantmentsComponent var3, Identifier var4, CustomModelDataComponent var5, Language var6) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return this.lI11l1Il11l1l1lIllI1lII == var1
               && this.l111IIlII1II11Ill1ll1IlII == var2
               && this.ll1I1Il11I1Ill11lll1IllI1Il == var3
               && this.l1111l11lIlII == var4
               && this.III11ll11Illll11lII1l == var5
               && this.llI1ll1IIll1lIIIl111I11l == var6;
         }
      }

      public Language I111III1IIl1lllI1() {
         return this.llI1ll1IIll1lIIIl111I11l;
      }

      public String IIl11I1I111l11l11IIl1ll1II11() {
         return this.Il1II1lI;
      }
   }
}
