package org.zenith;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import lombok.Generated;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentChanges;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.MergedComponentMap;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtOps;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Language;
import net.minecraft.world.World;
import org.zenith.utility.mixin.accessors.ItemStackAccessor;

public final class lIIlIllIIll1 {
   private static final Pattern zW = Pattern.compile("Цена:\\s*([\\range,\\s]+)");
   private static final Pattern zX = Pattern.compile("\\$\\s*([0-9][0-9\\s,]*)");
   private static final Pattern zY = Pattern.compile("\\$(\\range+(?:[\\s,]\\range{3})*(?:\\.\\range{2})?)");
   private static final Pattern zZ = Pattern.compile("\\$(\\range+(?:[\\s,  \u200f]\\range{3})*(?:\\.\\range{2})?)");
   private static final Pattern Aa = Pattern.compile("\\$\\s*([0-9][0-9\\s,   \u200f]*(?:\\.\\range{1,2})?)");
   private static final Pattern Ab = Pattern.compile("\\$\\s*[^0-9]{0,40}([0-9][0-9\\s,   \u200f]*(?:\\.\\range{1,2})?)");
   private static final Pattern Ac = Pattern.compile("Цена:(?:.*?\\{\"text\":\"([\\range ]+)\")");
   private static final Pattern Ad = Pattern.compile("Цена за 1 ед\\.:(?:.*?\\{\"text\":\"([\\range ]+)\")");
   private static final Pattern Ae = Pattern.compile("([0-9][0-9\\s,]*)");
   private static final Pattern Af = Pattern.compile("(?:Количество|Кол-во)\\D{0,3}(\\range[\\range ]*)");
   private static final Pattern Ag = Pattern.compile("[x×х]\\s*(\\range{1,6})\\s*$", 2);
   private static final Pattern Ah = Pattern.compile("^(\\range{1,6})\\s*[x×х]\\s", 2);
   private static final Pattern Ai = Pattern.compile("Цена за 1 ед\\.?:\\s*([\\range ]+)\\s*¤");
   private static final Pattern Aj = Pattern.compile("Цена:\\s*([\\range ]+)\\s*¤");
   private static final String Ak = "literal{ $";
   private static final String Al = "}[style={color=green}]";
   private static final Map<ItemStack, Integer> Am = Collections.synchronizedMap(new LinkedHashMap<ItemStack, Integer>(128, 0.75F, true) {
      private static final int __avt = 23070;

      private boolean IeaiI1(Entry var1) {
         return false;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      protected boolean removeEldestEntry(Entry<ItemStack, Integer> var1) {
         if (__avt == 23070) {
            return this.size() > 256;
         } else {
            throw new IllegalStateException();
         }
      }
   });
   private static final Map<ItemStack, NbtCompound> An = new LinkedHashMap<ItemStack, NbtCompound>(100, 0.75F, true) {
      private static final int __avt = 23070;

      @Override
      protected boolean removeEldestEntry(Entry<ItemStack, NbtCompound> var1) {
         if (__avt == 23070) {
            return this.size() > 100;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   };
   public static List<String> Ao = new ArrayList<>();
   private static final Map<lIIlIllIIll1.II1Il11l111II11IIl, Integer> Ap = new LinkedHashMap<lIIlIllIIll1.II1Il11l111II11IIl, Integer>(256, 0.75F, true) {
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      protected boolean removeEldestEntry(Entry<lIIlIllIIll1.II1Il11l111II11IIl, Integer> var1) {
         if (__avt == 23070) {
            return this.size() > 512;
         } else {
            throw new IllegalStateException();
         }
      }
   };
   private static final int __avt = __aetherealVaultGate();

   private static boolean BcTestNerv2RotationConfig(ItemStack var0) {
      return !var0.isEmpty() && var0.getItem() == Items.NETHER_STAR;
   }

   public static int lIll1Il1lll111l11l1I1llllI(String var0, int var1) {
      Matcher var2 = Ad.matcher(var0);
      if (var2.find()) {
         String var6 = var2.group(1).replace(" ", "");
         return PlayerTickEndEvent(ColorSetting(var6));
      } else {
         long var3 = IIlI11l1lll1l1II1(var0);
         int var5 = Math.max(1, var1);
         return var3 == Long.MAX_VALUE ? Integer.MAX_VALUE : PlayerTickEndEvent(Math.max(1L, var3 / var5));
      }
   }

   public static ArrayList<l11II1IIl1IIlIll1IIl> BcErrorRotationConfig(ItemStack var0) {
      ArrayList var1 = new ArrayList();
      NbtComponent var2 = (NbtComponent)var0.get(DataComponentTypes.CUSTOM_DATA);
      if (var2 != null && var2.copyNbt().contains("Enchantments")) {
         NbtList var3 = var2.copyNbt().getListOrEmpty("Enchantments");

         for (int var4 = 0; var4 < var3.size(); var4++) {
            NbtCompound var5 = var3.getCompoundOrEmpty(var4);
            String var6 = var5.getString("id", "");
            int var7 = var5.getInt("lvl", 0);
            var1.add(new IIIlll111l111(var6, var6, var7));
         }
      }

      ItemEnchantmentsComponent var8 = var0.getEnchantments();

      for (texture2.unimi.dsi.fastutil.objects.Object2IntMap.Entry var10 : var8.getEnchantmentEntries()) {
         String var11 = ((RegistryKey)((RegistryEntry)var10.getKey()).getKey().get()).getValue().toString();
         var1.add(new lI1IlIl1I11II111l11l(var11, var11, var10.getIntValue()));
      }

      return var1;
   }

   public static String BcCameraRotationConfig(ItemStack var0) {
      MergedComponentMap var1 = ((ItemStackAccessor)var0).getComponents();
      ComponentChanges var2 = var1.getChanges();
      ClientWorld var3 = MinecraftClient.getInstance().world;
      return var3 == null
         ? ""
         : An.computeIfAbsent(
               var0, var2x -> (NbtCompound)ComponentChanges.CODEC.encodeStart(var3.getRegistryManager().getOps(NbtOps.INSTANCE), var2).getOrThrow()
            )
            .toString()
            .replaceAll(",?\\s*PublicBukkitValues:\\{[^}]*\\}", "")
            .replaceAll("'\\{[^']*Истeкaeт:[^']*\\}',?", "")
            .replaceAll(",?UUID:\\[I;[-0-9]+,[-0-9]+,[-0-9]+,[-0-9]+]", "")
            .replaceAll("minecraft:[0-9a-f\\-]{36}", "minecraft:UUID");
   }

   public static boolean lIl1IIlI1I1l1111I11(ItemStack var0) {
      return var0.getCustomName().getString().contains("★");
   }

   public static boolean BcTestNervRotationConfig(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.getName().getString().toLowerCase(Locale.ROOT);
         if (!var1.contains("не актуален") && !var1.contains("продано")) {
            LoreComponent var2 = (LoreComponent)var0.get(DataComponentTypes.LORE);
            if (var2 == null) {
               return false;
            }

            for (Text var4 : var2.styledLines()) {
               String var5 = var4.getString().toLowerCase(Locale.ROOT);
               if (var5.contains("продано")) {
                  return true;
               }
            }

            return false;
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   public static NbtCompound BcCamera2RotationConfig(ItemStack var0) {
      MergedComponentMap var1 = ((ItemStackAccessor)var0).getComponents();
      ComponentChanges var2 = var1.getChanges();
      ClientWorld var3 = MinecraftClient.getInstance().world;
      return var3 == null
         ? new NbtCompound()
         : An.computeIfAbsent(
            var0, var2x -> (NbtCompound)ComponentChanges.CODEC.encodeStart(var3.getRegistryManager().getOps(NbtOps.INSTANCE), var2).getOrThrow()
         );
   }

   public static boolean l11II1IIl1IIlIll1IIl(ScreenHandler var0) {
      return var0 == null ? false : l1I1IIl111Il1l1l(var0) || IIIlll111l111(var0);
   }

   private static int lIlIl1I111ll111lI11l1l1(ItemStack var0) {
      ComponentMap var1 = var0.getComponents();
      if (var1 != null) {
         String var2 = var1.toString();
         int var3 = lIlll11l11l1l11lll111I1IllI(MojangApi(var2, "literal{ $", "}[style={color=green}]"));
         if (var3 != Integer.MAX_VALUE) {
            return var3;
         }

         int var4 = Il11lII1II1I(var2);
         if (var4 != Integer.MAX_VALUE) {
            return var4;
         }
      }

      if (var0.getName() != null) {
         int var5 = Il11lII1II1I(var0.getName().getString());
         if (var5 != Integer.MAX_VALUE) {
            return var5;
         }
      }

      return Integer.MAX_VALUE;
   }

   private static int GownoV2RotationConfig(ItemStack var0) {
      LoreComponent var1 = (LoreComponent)var0.get(DataComponentTypes.LORE);
      if (var1 == null) {
         return 0;
      }

      long var2 = 0L;
      long var4 = 0L;

      for (Text var7 : var1.lines()) {
         String var8 = var7.getString().replace(' ', ' ');
         int var9 = II1Il11l111II11IIl(Af.matcher(var8));
         if (var9 > 0) {
            return var9;
         }

         if (var4 <= 0L) {
            Matcher var10 = Ai.matcher(var8);
            if (var10.find()) {
               var4 = AutoWardenManager(var10.group(1));
               continue;
            }
         }

         if (var2 <= 0L) {
            Matcher var11 = Aj.matcher(var8);
            if (var11.find()) {
               var2 = AutoWardenManager(var11.group(1));
            }
         }
      }

      return Animation(var2, var4);
   }

   private static int l1lI1IIlI1lI1l11I11IlII111(ItemStack var0) {
      int var1 = lIlIl1I111ll111lI11l1l1(var0);
      if (var1 == Integer.MAX_VALUE) {
         var1 = llIl1I1l1Il1IlIlI(var0);
      }

      if (var1 == Integer.MAX_VALUE) {
         String var2 = I1l1I1II1ll1ll1111(var0);
         var1 = Il11lII1II1I(var2);
      }

      if (var1 == Integer.MAX_VALUE) {
         LoreComponent var3 = (LoreComponent)var0.get(DataComponentTypes.LORE);
         if (var3 != null) {
            var1 = IlIl11llIl1l11l111IIlllllI(var3.styledLines().stream().<CharSequence>map(Text::getString).collect(Collectors.joining()));
         }
      }

      if (var1 == Integer.MAX_VALUE) {
         var1 = IlIl11llIl1l11l111IIlllllI(I1l1I1II1ll1ll1111(var0));
      }

      return var1;
   }

   private static int II1Il11l111II11IIl(Matcher var0) {
      if (!var0.find()) {
         return 0;
      }

      try {
         long var1 = Long.parseLong(var0.group(1).replace(" ", ""));
         if (var1 > 0L && var1 <= 1000000L) {
            return (int)var1;
         }
      } catch (NumberFormatException var3) {
      }

      return 0;
   }

   private static int llI11lIll1I11ll1lII(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.replaceAll("[^0-9]", "");
         if (var1.isEmpty()) {
            return Integer.MAX_VALUE;
         }

         try {
            long var2 = Long.parseLong(var1);
            return var2 > 0L && var2 <= 2147483647L ? (int)var2 : Integer.MAX_VALUE;
         } catch (NumberFormatException var4) {
            return Integer.MAX_VALUE;
         }
      } else {
         return Integer.MAX_VALUE;
      }
   }

   private static int IIl1Ill1lIII1I11lIl1l1IIIl(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT);
      if (!var1.contains("$") && !var1.contains("цен") && !var1.contains("price")) {
         return Integer.MAX_VALUE;
      }

      int var2 = Il11lII1II1I(var0);
      return var2 != Integer.MAX_VALUE ? var2 : l1l1IIIIlI11llI(var0);
   }

   private static int GownoV3RotationConfig(ItemStack var0) {
      if (var0.getName() == null) {
         return 0;
      }

      String var1 = var0.getName().getString().replace(' ', ' ').trim();
      if (var1.isEmpty()) {
         return 0;
      }

      int var2 = II1Il11l111II11IIl(Ag.matcher(var1));
      return var2 > 0 ? var2 : II1Il11l111II11IIl(Ah.matcher(var1));
   }

   public static int lIll1II1l111IIIIII1l(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         int var1 = IlI1111II1l1lI(var0);
         if (var1 == Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
         }

         int var2 = Math.max(1, var0.getCount());
         return Math.max(1, var1 / var2);
      } else {
         return Integer.MAX_VALUE;
      }
   }

   public static boolean l1I1IIl111Il1l1l(ScreenHandler var0) {
      return var0.slots.size() == 90 && var0.getSlot(49).getStack().getItem() == Items.NETHER_STAR;
   }

   public static String AgentRotationConfig(ItemStack var0) {
      NbtComponent var1 = (NbtComponent)var0.get(DataComponentTypes.CUSTOM_DATA);
      if (var1 != null && var1.copyNbt().contains("sphereEffect")) {
         NbtElement var2 = var1.copyNbt().get("sphereEffect");
         MinecraftClient.getInstance().keyboard.setClipboard(var2.toString());
         return var2.toString();
      } else {
         return "";
      }
   }

   private static int l1l1IIIIlI11llI(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         int var1 = Integer.MAX_VALUE;
         Matcher var2 = Ae.matcher(var0);

         while (var2.find()) {
            int var3 = llI11lIll1I11ll1lII(var2.group(1));
            if (var3 != Integer.MAX_VALUE && (var1 == Integer.MAX_VALUE || var3 > var1)) {
               var1 = var3;
            }
         }

         return var1;
      } else {
         return Integer.MAX_VALUE;
      }
   }

   public static int GownoRotationConfig(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         lIIlIllIIll1.II1Il11l111II11IIl var1 = new lIIlIllIIll1.II1Il11l111II11IIl(var0.get(DataComponentTypes.LORE), var0.getName(), Language.getInstance());
         Integer var2 = Ap.get(var1);
         if (var2 == null) {
            var2 = Math.max(GownoV2RotationConfig(var0), GownoV3RotationConfig(var0));
            Ap.put(var1, var2);
         }

         return Math.max(var0.getCount(), var2);
      } else {
         return 0;
      }
   }

   public static boolean IIIlll111l111(ScreenHandler var0) {
      return var0.slots.size() <= 49 ? false : BcHandRotationConfig(l1IIl11lI(var0, 45)) || BcTestNerv2RotationConfig(l1IIl11lI(var0, 49));
   }

   private static int Il11lII1II1I(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         Matcher var1 = Aa.matcher(var0);
         if (var1.find()) {
            int var2 = lIlll11l11l1l11lll111I1IllI(var1.group(1));
            if (var2 != Integer.MAX_VALUE) {
               return var2;
            }
         }

         var1 = Ab.matcher(var0);
         if (var1.find()) {
            int var5 = lIlll11l11l1l11lll111I1IllI(var1.group(1));
            if (var5 != Integer.MAX_VALUE) {
               return var5;
            }
         }

         var1 = zZ.matcher(var0);
         return var1.find() ? lIlll11l11l1l11lll111I1IllI(var1.group(1)) : Integer.MAX_VALUE;
      } else {
         return Integer.MAX_VALUE;
      }
   }

   public static int IlI1111II1l1lI(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         Integer var1 = Am.get(var0);
         if (var1 != null) {
            return var1;
         }

         int var2 = l1lI1IIlI1lI1l11I11IlII111(var0);
         Am.put(var0, var2);
         return var2;
      } else {
         return Integer.MAX_VALUE;
      }
   }

   private static boolean BcHandRotationConfig(ItemStack var0) {
      if (!var0.isEmpty() && var0.getItem() == Items.PAPER) {
         String var1 = var0.getName().getString();
         return var1.contains("[⟲]") && var1.toLowerCase(Locale.ROOT).contains("обновить");
      } else {
         return false;
      }
   }

   private static long ColorSetting(String var0) {
      try {
         return Long.parseLong(var0);
      } catch (NumberFormatException var2) {
         return Long.MAX_VALUE;
      }
   }

   public static int IlIl11llIl1l11l111IIlllllI(String var0) {
      if (__avt == 23070) {
         Matcher var1 = zX.matcher(var0);
         if (var1.find()) {
            return llI11lIll1I11ll1lII(var1.group(1));
         } else {
            Matcher var2 = zW.matcher(var0);
            if (var2.find()) {
               String var4 = var2.group(1).replace(",", "").replace(" ", "");
               return PlayerTickEndEvent(ColorSetting(var4));
            } else {
               Matcher var3 = Ac.matcher(var0);
               return var3.find() ? llI11lIll1I11ll1lII(var3.group(1)) : Integer.MAX_VALUE;
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean lI1IlIl1I11II111l11l(ScreenHandler var0) {
      return var0.slots.size() == 63 && var0.getSlot(0).getStack().getItem() == Items.LIME_STAINED_GLASS_PANE;
   }

   private static String MojangApi(String var0, String var1, String var2) {
      if (var0 != null && var1 != null && var2 != null) {
         int var3 = var0.indexOf(var1);
         if (var3 < 0) {
            return null;
         }

         int var4 = var3 + var1.length();
         int var5 = var0.indexOf(var2, var4);
         return var5 >= 0 && var5 > var4 ? var0.substring(var4, var5) : null;
      } else {
         return null;
      }
   }

   private static long IIlI11l1lll1l1II1(String var0) {
      if (__avt == 23070) {
         int var1 = IlIl11llIl1l11l111IIlllllI(var0);
         return var1 == Integer.MAX_VALUE ? Long.MAX_VALUE : var1;
      } else {
         throw new IllegalStateException();
      }
   }

   public static void l11I1111l1I(int var0) {
   }

   private static int PlayerTickEndEvent(long var0) {
      return var0 > 2147483647L ? Integer.MAX_VALUE : (int)var0;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   private lIIlIllIIll1() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static NbtCompound lIl1IIlI1I1l1111I11(World var0, ComponentChanges var1, ItemStack var2) {
      return null;
   }

   private static ItemStack l1IIl11lI(ScreenHandler var0, int var1) {
      return var0.slots.size() <= var1 ? ItemStack.EMPTY : var0.getSlot(var1).getStack();
   }

   private static int Animation(long var0, long var2) {
      if (var0 > 0L && var2 > 0L && var0 >= var2) {
         long var4 = Math.round((double)var0 / var2);
         if (var4 >= 1L && var4 <= 1000000L) {
            return Math.abs(var4 * var2 - var0) > var4 ? 0 : (int)var4;
         } else {
            return 0;
         }
      } else {
         return 0;
      }
   }

   public static String I1l1I1II1ll1ll1111(ItemStack var0) {
      return BcCamera2RotationConfig(var0).toString();
   }

   public static int II1IIIl1ll111III11II1IlllII1(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         int var1 = Math.max(GownoV2RotationConfig(var0), GownoV3RotationConfig(var0));
         return Math.max(var0.getCount(), var1);
      } else {
         return 0;
      }
   }

   private static int llIl1I1l1Il1IlIlI(ItemStack var0) {
      LoreComponent var1 = (LoreComponent)var0.get(DataComponentTypes.LORE);
      if (var1 == null) {
         return Integer.MAX_VALUE;
      }

      int var2 = Integer.MAX_VALUE;

      for (Text var4 : var1.styledLines()) {
         if (var4 != null) {
            String var5 = var4.getString();
            if (var5 != null && !var5.isEmpty()) {
               int var6 = IIl1Ill1lIII1I11lIl1l1IIIl(var5);
               if (var6 != Integer.MAX_VALUE && (var2 == Integer.MAX_VALUE || var6 < var2)) {
                  var2 = var6;
               }
            }
         }
      }

      return var2;
   }

   private static int lIlll11l11l1l11lll111I1IllI(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.replaceAll("[\\s,  \u200f]", "");
         int var2 = var1.indexOf(46);
         if (var2 >= 0) {
            var1 = var1.substring(0, var2);
         }

         if (var1.isEmpty()) {
            return Integer.MAX_VALUE;
         }

         try {
            long var3 = Long.parseLong(var1);
            return var3 > 0L && var3 <= 2147483647L ? (int)var3 : Integer.MAX_VALUE;
         } catch (NumberFormatException var5) {
            return Integer.MAX_VALUE;
         }
      } else {
         return Integer.MAX_VALUE;
      }
   }

   private static long AutoWardenManager(String var0) {
      try {
         return Long.parseLong(var0.replace(" ", ""));
      } catch (NumberFormatException var2) {
         return 0L;
      }
   }

   public static final class II1Il11l111II11IIl {
      private final Object Aq;
      private final Object Ar;
      private final Object As;
      private static final int __avt = 23070;

      public Object Il1Illlll11l1l1l11Il1() {
         return this.As;
      }

      private II1Il11l111II11IIl(Object var1, Object var2, Object var3) {
         this.Aq = var1;
         this.Ar = var2;
         this.As = var3;
      }

      @Override
      public boolean equals(Object var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return var1 instanceof lIIlIllIIll1.II1Il11l111II11IIl var2 && var2.Aq == this.Aq && var2.Ar == this.Ar && var2.As == this.As;
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public Object IIIl111Ill() {
         return this.Aq;
      }

      public Object ll11l1lIIlII1lIlI1lIlI() {
         return this.Ar;
      }

      @Override
      public int hashCode() {
         if (__avt == 23070) {
            return 31 * (31 * System.identityHashCode(this.Aq) + System.identityHashCode(this.Ar)) + System.identityHashCode(this.As);
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
