package org.zenith;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public final class lI1l11l1IIIl1l1lIIllIIII implements Globals {
   private static final Pattern lIl11Il = Pattern.compile("\\$\\s*([0-9][\\range, ]*)");
   private static final Pattern IllIllIIlI11ll = Pattern.compile("Монет:\\s*([0-9][\\range, .]*)");
   private static final Pattern lI11lIl1I1 = Pattern.compile("(\\range+)\\s*ч\\.");
   private static final Pattern IllIlIlIl11lIllI1l1l1ll = Pattern.compile("(\\range+)\\s*мин\\.");
   private static final Pattern IIlI1l111Ill11l1l11lIIl = Pattern.compile("(\\range+)/(\\range+)");
   private static final Pattern lll1II1lII1I = Pattern.compile("Анархия-(\\range+)");
   private static final int l11IlI1l1llIllI1lI = 1440;
   private static final float IIl1lIll1l1IlIl1l1IIIll1I = 0.9F;
   public static final int I1I1lIIII1l1lI1ll111l1lIl = 45;
   public static final int IIllIl111lllI11l = 49;
   public static final int IIIII1IlIIIlIlIlII1I = 46;
   public static final int l1l1l1lIIlI1I11lIl = 47;
   public static final int IIl1I1111II1I = 51;
   public static final int llI1IlIlIlIIllII1II111llll = 52;
   public static final int l1111l11I1I11Il1lIllII = 53;
   public static final int ll1111IlIlI1l11I1l111I1l = 49;
   public static final int l1lIlIIllII111l11I1l1Il = 13;
   public static final int llII1lI1llI1l11lI1ll1I11l1lII = 16;
   private static final int __avt = __aetherealVaultGate();

   public static int IlI1lllII1IllIl11I1lIIIl() {
      if (GC.world == null) {
         return -1;
      }

      ScoreboardObjective var0 = GC.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
      if (var0 == null) {
         return -1;
      }

      Matcher var1 = lll1II1lII1I.matcher(var0.getDisplayName().getString());
      return var1.find() ? Integer.parseInt(var1.group(1)) : -1;
   }

   public static boolean I1lllII11Il(ItemStack var0) {
      if (!var0.isEmpty() && !lIIlIllIIll1.BcTestNervRotationConfig(var0) && ll1lI11I11l1Il1II(var0) != Long.MAX_VALUE) {
         LoreComponent var1 = (LoreComponent)var0.get(DataComponentTypes.LORE);
         String var2 = GC.player == null ? null : GC.player.getName().getString().toLowerCase(Locale.ROOT);
         if (var1 != null) {
            for (Text var4 : var1.lines()) {
               String var5 = var4.getString().toLowerCase(Locale.ROOT);
               if (var5.contains("нажмите, чтобы забрать")) {
                  return false;
               }

               if (var2 != null && var5.contains("продавец") && var5.contains(var2)) {
                  return false;
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static int ll1l1II1ll1lI1Il(ItemStack var0) {
      LoreComponent var1 = (LoreComponent)var0.get(DataComponentTypes.LORE);
      if (var1 == null) {
         return -1;
      }

      for (Text var3 : var1.lines()) {
         String var4 = var3.getString();
         if (var4.contains("⟲")) {
            Matcher var5 = lI11lIl1I1.matcher(var4);
            Matcher var6 = IllIlIlIl11lIllI1l1l1ll.matcher(var4);
            int var7 = (var5.find() ? Integer.parseInt(var5.group(1)) * 60 : 0) + (var6.find() ? Integer.parseInt(var6.group(1)) : 0);
            return Math.max(0, 1440 - var7);
         }
      }

      return -1;
   }

   public static String ll1I1Il1111lIIIl(String var0) {
      StringBuilder var1 = new StringBuilder(var0.length());

      for (char var5 : var0.toLowerCase(Locale.ROOT).toCharArray()) {
         var1.append(switch (var5) {
            case 'a' -> 'а';
            default -> var5;
            case 'c' -> 'с';
            case 'e' -> 'е';
            case 'o' -> 'о';
            case 'p' -> 'р';
            case 'x' -> 'х';
            case 'y' -> 'у';
         });
      }

      return var1.toString();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static long ll1lI11I11l1Il1II(ItemStack var0) {
      if (__avt == 23070) {
         LoreComponent var1 = (LoreComponent)var0.get(DataComponentTypes.LORE);
         if (var1 == null) {
            return Long.MAX_VALUE;
         }

         for (Text var3 : var1.lines()) {
            Matcher var4 = lIl11Il.matcher(var3.getString().replace(' ', ' '));
            if (var4.find()) {
               long var5 = IIII11ll111l1llIlll1l1IllIl11(var4.group(1));
               if (var5 != Long.MAX_VALUE) {
                  return var5;
               }
            }
         }

         return Long.MAX_VALUE;
      } else {
         throw new IllegalStateException();
      }
   }

   public static int StoreManager(List<ItemStack> var0) {
      for (int var4 : new int[]{4, 8}) {
         if (var4 < var0.size() && ll1I1Il1111lIIIl(((ItemStack)var0.get(var4)).getName().getString()).contains("вернуться")) {
            return var4;
         }
      }

      for (int var5 = 0; var5 < var0.size(); var5++) {
         if (ll1I1Il1111lIIIl(((ItemStack)var0.get(var5)).getName().getString()).contains("вернуться")) {
            return var5;
         }
      }

      return -1;
   }

   public static int IIlIlIl11II1I(ItemStack var0) {
      int var1 = var0.getMaxDamage();
      return var1 <= 0 ? 100 : (var1 - var0.getDamage()) * 100 / var1;
   }

   public static boolean CloudSocial(List<ItemStack> var0) {
      return IIlIlll11I1III1IIlIl111111ll(var0) && !II1Il11l111II11IIl(var0, 52, "категори");
   }

   public static boolean CloudPresence(List<ItemStack> var0) {
      return var0.size() == 54 && II1Il11l111II11IIl(var0, 0, "[❖]") && II1Il11l111II11IIl(var0, 49, "перейти");
   }

   public static String IlllI1l1llII1II1II1llllII1I1l(ItemStack var0) {
      NbtComponent var1 = (NbtComponent)var0.get(DataComponentTypes.CUSTOM_DATA);
      return var1 == null ? var0.getName().getString() + "#" + ll1lI11I11l1Il1II(var0) : var1.copyNbt().toString();
   }

   public static int I1lIIIl1l11II1l1l11lIIIIl11ll(String var0) {
      Matcher var1 = IIlI1l111Ill11l1l11lIIl.matcher(var0);
      if (!var1.find()) {
         return -1;
      }

      try {
         return Integer.parseInt(var1.group(1));
      } catch (NumberFormatException var3) {
         return -1;
      }
   }

   private static boolean II1Il11l111II11IIl(List<ItemStack> var0, int var1, String var2) {
      if (var1 >= var0.size()) {
         return false;
      }

      ItemStack var3 = (ItemStack)var0.get(var1);
      return !var3.isEmpty() && ll1I1Il1111lIIIl(var3.getName().getString()).contains(var2);
   }

   public static boolean IIlIlll11I1III1IIlIl111111ll(List<ItemStack> var0) {
      return var0.size() == 54 && II1Il11l111II11IIl(var0, 45, "обновить");
   }

   public static long IIIlIIIll1IlI1lI1ll1() {
      Matcher var0 = IllIllIIlI11ll.matcher(I11IIl1l11IIlI1111().replace(' ', ' '));
      if (!var0.find()) {
         return -1L;
      }

      long var1 = IIII11ll111l1llIlll1l1IllIl11(var0.group(1));
      return var1 == Long.MAX_VALUE ? -1L : var1;
   }

   public static boolean l1l1I1I1II1Il1l1lI(List<ItemStack> var0) {
      return II1Il11l111II11IIl(var0, 51, "следующая страница");
   }

   public static String I11IIl1l11IIlI1111() {
      if (GC.world == null) {
         return "";
      }

      Scoreboard var0 = GC.world.getScoreboard();
      ScoreboardObjective var1 = var0.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
      if (var1 == null) {
         return "";
      }

      for (ScoreboardEntry var3 : var0.getScoreboardEntries(var1)) {
         if (!var3.hidden()) {
            Team var4 = var0.getScoreHolderTeam(var3.owner());
            Object var5 = var3.display() != null ? var3.display() : Team.decorateName(var4, Text.literal(var3.owner()));
            String var6 = Formatting.strip(var5.getString());
            if (var6 != null && var6.contains("Монет:")) {
               return var6;
            }
         }
      }

      return "";
   }

   public static boolean lI11II1lI11llI1I1lIIl(List<ItemStack> var0) {
      return II1Il11l111II11IIl(var0, 53, "аренда");
   }

   public static boolean Il1lI1l1I1II1I1IIIllI(List<ItemStack> var0) {
      return II1Il11l111II11IIl(var0, 47, "предыдущая страница");
   }

   public static ItemStack II1Il11I11lIlII1I1l11lIlIIl1l(List<ItemStack> var0) {
      if (var0.size() > 13 && ll1lI11I11l1Il1II((ItemStack)var0.get(13)) != Long.MAX_VALUE) {
         return (ItemStack)var0.get(13);
      }

      for (ItemStack var2 : var0) {
         if (!var2.isEmpty() && ll1lI11I11l1Il1II(var2) != Long.MAX_VALUE) {
            return var2;
         }
      }

      return ItemStack.EMPTY;
   }

   public static int I1l11IIlIIIll1l1lI1II(ScreenHandler var0) {
      return var0 == null ? 0 : Math.max(0, var0.slots.size() - 36);
   }

   public static boolean I111IIll11l(List<ItemStack> var0) {
      return var0.size() == 54 && II1Il11l111II11IIl(var0, 45, "обновить") && II1Il11l111II11IIl(var0, 52, "категори");
   }

   public static String l1II1IlIlIlIlI11I1(ItemStack var0) {
      LoreComponent var1 = (LoreComponent)var0.get(DataComponentTypes.LORE);
      if (var1 == null) {
         return null;
      }

      for (Text var3 : var1.lines()) {
         String var4 = var3.getString();
         int var5 = var4.indexOf(58);
         if (var5 >= 0 && ll1I1Il1111lIIIl(var4).contains("продавец")) {
            String var6 = var4.substring(var5 + 1).trim();
            return var6.isEmpty() ? null : var6;
         }
      }

      return null;
   }

   public static int I1lll11Il1l1lIllIll(List<ItemStack> var0) {
      if (var0.size() <= 54 && !IIlIlll11I1III1IIlIl111111ll(var0) && !CloudPresence(var0)) {
         ArrayList var1 = new ArrayList();

         for (int var2 = 0; var2 < var0.size(); var2++) {
            ItemStack var3 = (ItemStack)var0.get(var2);
            if (!var3.isEmpty()) {
               String var4 = ll1I1Il1111lIIIl(var3.getName().getString());
               if (var4.contains("купить") || var4.contains("подтверд")) {
                  var1.add(var2);
               }
            }
         }

         return var1.isEmpty() ? -1 : (Integer)var1.get(var1.size() / 2);
      } else {
         return -1;
      }
   }

   public static long I1Il11lI11lIIll1l(ItemStack var0) {
      if (__avt == 23070) {
         long var1 = ll1lI11I11l1Il1II(var0);
         return var1 == Long.MAX_VALUE ? Long.MAX_VALUE : Math.max(1L, var1 / Math.max(1, lIIlIllIIll1.II1IIIl1ll111III11II1IlllII1(var0)));
      } else {
         throw new IllegalStateException();
      }
   }

   private static long IIII11ll111l1llIlll1l1IllIl11(String var0) {
      try {
         return Long.parseLong(var0.replace(" ", "").replace(",", "").replace(".", "").trim());
      } catch (NumberFormatException var2) {
         return Long.MAX_VALUE;
      }
   }

   private lI1l11l1IIIl1l1lIIllIIII() {
   }

   public static List<ItemStack> Ill111IlI11l(ScreenHandler var0) {
      int var1 = I1l11IIlIIIll1l1lI1II(var0);
      ArrayList var2 = new ArrayList(var1);

      for (int var3 = 0; var3 < var1; var3++) {
         var2.add(var0.getSlot(var3).getStack());
      }

      return var2;
   }

   public static boolean II1IIIII1ll1IIIl1lI1l1IIlI1I(ItemStack var0) {
      return !I1lllII11Il(var0) ? false : var0.getMaxDamage() <= 0 || var0.getMaxDamage() - var0.getDamage() >= var0.getMaxDamage() * 0.9F;
   }
}
