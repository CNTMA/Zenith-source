package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.Formatting;
import net.minecraft.world.GameMode;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.I1lII1l11IIIlI;
import org.zenith.ButtonSetting;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.IIl1111llIIIl1lII1lIlI;
import org.zenith.Module;
import org.zenith.StringSetting;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;
import org.zenith.ChatReceiveEvent;

@ModuleInfo(name = "NameProtect", category = ModuleCategory.MISC, description = "module.nameprotect.description")
public final class NameProtect extends Module {
   public static final NameProtect IIIlIlIl11I1lllIIlIIIIII = new NameProtect();
   private final StringSetting nameSetting = new StringSetting(
      "module.nameProtect.nameSetting",
      "module.nameProtect.nameSetting.desc",
      "Zenith",
      "module.nameProtect.nameSetting.empty",
      StringSetting.II1Il11l111II11IIl.lIIl1llIlI1I11Il1I1Illll(16)
   );
   private final StringSetting gowno = new StringSetting("gowno", "gowno", "hownp", () -> false);
   Text IlII1lII1l1I1 = null;
   Text IIl1l1I1l1l1ll1l1Illl1I111ll1;
   private int I1lllII11l11l1II = Integer.MIN_VALUE;
   private String IIlI11I1l;
   private Runnable IllI1l1lI1l1I1l1IIl1I1IIlII;
   private final BooleanSetting hideFriends = new BooleanSetting("module.nameProtect.hideFriends", "module.nameProtect.hideFriends.desc", false);
   private final ButtonSetting openCommand = new ButtonSetting(
      "module.nameProtect.openCommand", "K", "module.nameProtect.openCommand.desc", () -> GC.setScreen(new ChatScreen(".nameprotect ", false))
   );
   private static final int __avt = __aetherealVaultGate();

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         if (this.IllI1l1lI1l1I1l1IIl1I1IIlII == null) {
            this.IllI1l1lI1l1I1l1IIl1I1IIlII = IIl1111llIIIl1lII1lIlI.II1111IIIIl1IlIll111l1
               .II1Il11l111II11IIl(0, var0 -> var0.text = NumberSetting(var0.text));
         }

         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public Text IlIl1llIlI1I1I1I1() {
      return this.IlII1lII1l1I1;
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         if (this.IllI1l1lI1l1I1l1IIl1I1IIlII != null) {
            this.IllI1l1lI1l1I1l1IIl1I1IIlII.run();
            this.IllI1l1lI1l1I1l1IIl1I1IIlII = null;
         }

         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public int l1llI1I111IIIIlIIllllllI1I() {
      return this.I1lllII11l11l1II;
   }

   private List<Style> II1Il11l111II11IIl(Text var1, String var2) {
      if (var1 != null && var2 != null && !var2.isEmpty()) {
         ArrayList var3 = new ArrayList();
         ArrayList var4 = new ArrayList();
         StringBuilder var5 = new StringBuilder();
         var1.asOrderedText().accept((var2x, var3x, var4x) -> {
            var5.appendCodePoint(var4x);
            var4.add(var3x != null ? var3x : Style.EMPTY);
            return true;
         });
         String var6 = var5.toString();
         int var7 = var6.indexOf(var2);
         if (var7 == -1) {
            return var3;
         }

         int var8 = var6.codePointCount(0, var7);
         int var9 = var2.codePointCount(0, var2.length());
         int var10 = Math.min(var8 + var9, var4.size());

         for (int var11 = var8; var11 < var10; var11++) {
            var3.add((Style)var4.get(var11));
         }

         return var3;
      } else {
         return List.of();
      }
   }

   private String StringSetting(String var1) {
      String var2 = GC.player.getNameForScoreboard();
      if (var1.contains(var2)) {
         return var2;
      }

      if (this.hideFriends.isEnabled()) {
         for (String var5 : II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().getItems()) {
            if (var1.contains(var5)) {
               return var5;
            }
         }
      }

      return null;
   }

   public static String NumberSetting(String var0) {
      NameProtect var1 = IIIlIlIl11I1lllIIlIIIIII;
      if (var0 != null && !var0.isEmpty() && var1 != null && var1.isEnabled() && GC.player != null) {
         String var2 = GC.player.getNameForScoreboard();
         if (var0.contains(var2)) {
            return var0.replace(var2, IIIlIlIl11I1lllIIlIIIIII.l1I1II1l111l1llI11l1I1llII().getValue());
         }

         if (var1 instanceof NameProtect var3 && var3.hideFriends.isEnabled()) {
            for (String var6 : II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().getItems()) {
               if (var0.contains(var6)) {
                  return var0.replace(var6, IIIlIlIl11I1lllIIlIIIIII.l1I1II1l111l1llI11l1I1llII().getValue());
               }
            }
         }

         return var0;
      } else {
         return var0;
      }
   }

   public void II1Il11l111II11IIl(JsonElement var1, int var2) {
      this.gowno.setValue(var2 + " " + var1.toString());
      this.I1lllII11l11l1II = var2;
   }

   private Text II1Il11l111II11IIl(PlayerListEntry var1, MutableText var2) {
      return var1.getGameMode() == GameMode.SPECTATOR ? var2.formatted(Formatting.ITALIC) : var2;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void llllll111I1ll1II1II1IIlIl() {
      this.gowno.setValue("");
      this.I1lllII11l11l1II = Integer.MIN_VALUE;
   }

   public static String l11l1IllI111IIIII() {
      return IIIlIlIl11I1lllIIlIIIIII.isEnabled() ? IIIlIlIl11I1lllIIlIIIIII.l1I1II1l111l1llI11l1I1llII().getValue() : GC.player.getNameForScoreboard();
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      String var2 = this.gowno.getValue();
      if (!var2.equals(this.IIlI11I1l)) {
         this.IIlI11I1l = var2;
         if (var2.isEmpty()) {
            this.IlII1lII1l1I1 = null;
            this.I1lllII11l11l1II = Integer.MIN_VALUE;
         } else {
            try {
               int var3 = var2.indexOf(32);
               if (var3 <= 0 || var3 >= var2.length() - 1) {
                  this.IlII1lII1l1I1 = null;
                  this.I1lllII11l11l1II = Integer.MIN_VALUE;
                  return;
               }

               this.I1lllII11l11l1II = Integer.parseInt(var2.substring(0, var3));
               JsonElement var4 = JsonParser.parseString(var2.substring(var3 + 1));
               this.IlII1lII1l1I1 = (Text)TextCodecs.CODEC.parse(JsonOps.INSTANCE, var4).result().orElse(Text.empty());
            } catch (Exception var5) {
               this.IlII1lII1l1I1 = null;
               this.I1lllII11l11l1II = Integer.MIN_VALUE;
               var5.printStackTrace();
            }
         }
      }
   }

   public boolean lIlI11l11Il111IlIIll11() {
      return this.hideFriends.isEnabled();
   }

   private Text l1I1IlllIlI(Text var1, String var2, String var3) {
      if (var3 != null && !var3.isEmpty()) {
         List var4 = this.II1Il11l111II11IIl(var1, var2);
         if (var4.isEmpty()) {
            return Text.literal(var3);
         }

         MutableText var5 = Text.empty();
         int var6 = 0;

         for (int var7 = 0; var6 < var3.length(); var7++) {
            int var8 = var3.codePointAt(var6);
            Style var9 = (Style)var4.get(Math.min(var7, var4.size() - 1));
            var5.append(Text.literal(new String(Character.toChars(var8))).setStyle(var9));
            var6 += Character.charCount(var8);
         }

         return var5;
      } else {
         return Text.empty();
      }
   }

   private int l11l1IllI111IIIII_R1() {
      return 0;
   }

   public Text IllI1l1l1(Text var1) {
      String var2 = GC.player.getNameForScoreboard();
      String var3 = l11l1IllI111IIIII();
      this.setEnabled(false);

      try {
         Text var4 = this.l1I1IlllIlI(var1, var2, var3);
         return this.IlII1lII1l1I1 == null
            ? I1lII1l11IIIlI.l1I1IlllIlI(var1, var2, var4)
            : I1lII1l11IIIlI.II1Il11l111II11IIl(var1, var2, this.IlII1lII1l1I1.copy().append(var4.copy()));
      } finally {
         this.setEnabled(true);
      }
   }

   @EventTarget
   public void onChatReceive(ChatReceiveEvent var1) {
      String var2 = this.StringSetting(var1.I1I1111111I1l1lIll11().getString());
      if (var2 != null) {
         var1.II1Il11l111II11IIl(I1lII1l11IIIlI.IllI1l1l1(var1.I1I1111111I1l1lIll11(), var2, l11l1IllI111IIIII()));
      }
   }

   private NameProtect() {
   }

   @Generated
   public StringSetting l1I1II1l111l1llI11l1I1llII() {
      return this.nameSetting;
   }

   public Text IllI1l1l1(PlayerListEntry var1) {
      return var1.getDisplayName() != null
         ? this.II1Il11l111II11IIl(var1, var1.getDisplayName().copy())
         : this.II1Il11l111II11IIl(var1, Team.decorateName(var1.getScoreboardTeam(), Text.literal(var1.getProfile().name())));
   }
}
