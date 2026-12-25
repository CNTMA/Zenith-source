package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import org.zenith.base.font.Font;
import org.zenith.client.modules.impl.misc.NameProtect;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class ll1ll1l1I1lI extends ll1lIl1II1IIl1l {
   private static final String Ill1ll11I1l1llllIIIl1llIllllI = "k";
   private Text ll1Il1I1I1lIlI1II1I;
   private int II1lII1lIllll1lIII;
   private Text llllI1IIl111l;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public ll1ll1l1I1lI(String var1, float var2, float var3, float var4, float var5, float var6, float var7, ll1lIl1II1IIl1l.II1Il11l111II11IIl var8) {
      super(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, ZenithStyle var2, float var3, float var4, float var5, Font var6, Font var7, Text var8) {
      float var9 = var4 + 3.5F;
      var1.drawRoundedRect(
         var3 + 3.5F,
         var9,
         13.0F,
         13.0F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.9F),
         var2.getPrimaryColor().lI11lIl11Il11111llll()
      );
      II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, var7, "k", var3 + 3.5F, var9, 13.0F, Color.Sa);
      float var10 = II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, var3 + 3.5F + 13.0F, var4, 20.0F);
      var1.drawText(var6, var8, var10, var4 + (20.0F - var6.height()) / 2.0F);
      var1.drawText(var7, "m", var3 + var5 - 6.0F - var7.width("m"), var4 + (20.0F - var7.height()) / 2.0F, var2.getTextTertiary().lI11lIl11Il11111llll());
   }

   @Override
   public void l1IIl11lI(CustomDrawContext var1) {
      if (__avt == 23070) {
         Scoreboard var2 = GC.world.getScoreboard();
         ScoreboardObjective var3 = null;
         Team var4 = var2.getScoreHolderTeam(GC.player.getNameForScoreboard());
         if (var4 != null) {
            ScoreboardDisplaySlot var5 = ScoreboardDisplaySlot.fromFormatting(var4.getColor());
            if (var5 != null) {
               var3 = var2.getObjectiveForSlot(var5);
            }
         }

         ScoreboardObjective var6 = var3 != null ? var3 : var2.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
         if (var6 != null) {
            this.II1Il11l111II11IIl(var1, var6);
         } else {
            this.height = 0.0F;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int II1Il11l111II11IIl(List<ll1ll1l1I1lI.II1Il11l111II11IIl> var0, int var1, int var2, int var3) {
      int var4 = 0;

      for (int var5 = 0; var5 < var0.size(); var5++) {
         int var6 = var1 + var5 * var2 + var4;
         if (((ll1ll1l1I1lI.II1Il11l111II11IIl)var0.get(var5)).I1lI1I1IIIl111I1ll1IlI1I11Il() && var6 < var3) {
            var4 += var3 - var6;
         }
      }

      return var4;
   }

   private Text II1Il11l111II11IIl(Text var1, ZenithStyle var2) {
      int var3 = var2.getTextEnable().IIlI1l1l1Il1();
      if (this.llllI1IIl111l != null && var1 == this.ll1Il1I1I1lIlI1II1I && var3 == this.II1lII1lIllll1lIII) {
         return this.llllI1IIl111l;
      }

      MutableText var4;
      if (var1.getSiblings().isEmpty()) {
         var4 = var1.copy().setStyle(Style.EMPTY.withColor(var2.getTextEnable().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI()));
      } else {
         MutableText var5 = Text.literal("");
         MutableText var6 = MutableText.of(var1.getContent());
         if (!var6.getString().isEmpty()) {
            var5.append(var6.setStyle(var1.getStyle().getColor() == null ? Style.EMPTY.withColor(var3) : var1.getStyle()));
         }

         for (Text var8 : var1.getSiblings()) {
            var5.append(var8.copy().setStyle(var8.getStyle().getColor() == null ? Style.EMPTY.withColor(var3) : var8.getStyle()));
         }

         var4 = var5;
      }

      this.ll1Il1I1I1lIlI1II1I = var1;
      this.II1lII1lIllll1lIII = var3;
      this.llllI1IIl111l = var4;
      return var4;
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, ScoreboardObjective var2) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      Scoreboard var3 = var2.getScoreboard();
      Font var4 = II1l11Il1IIlIlIIl.nameFont();
      Font var5 = II1l11Il1IIlIlIIl.l1I1I1l1ll1lI1l11IlIllllIIll();
      Font var6 = II1l11Il1IIlIlIIl.l1lllI1II1lll1();
      List var7 = var3.getScoreboardEntries(var2)
         .stream()
         .filter(var0 -> !var0.hidden())
         .sorted(InGameHud.SCOREBOARD_ENTRY_COMPARATOR)
         .limit(15L)
         .map(var1x -> I1lIIIll1lIIl1IllllIlIll11.I1I1lI111lII1(Team.decorateName(var3.getScoreHolderTeam(var1x.owner()), var1x.name())))
         .filter(Objects::nonNull)
         .map(ll1ll1l1I1lI.II1Il11l111II11IIl::l1I1IlllIlI)
         .toList();
      ZenithStyle var8 = II1l11Il1IIlIlIIl.style();
      Text var9 = this.II1Il11l111II11IIl(var2.getDisplayName(), var8);
      float var10 = var5.width(var9);
      float var11 = 0.0F;

      for (ll1ll1l1I1lI.II1Il11l111II11IIl var13 : var7) {
         var11 = Math.max(var11, var4.width(var13.name()));
      }

      float var30 = 16.5F + II1l11Il1IIlIlIIl.dividerWidth() + var10 + II1l11Il1IIlIlIIl.ll1Ill1III1IllII11 + var6.width("m") + 6.0F;
      float var31 = 12.0F + var11;
      int var14 = var7.size();
      byte var15 = 9;
      byte var16 = 20;
      int var17 = var14 * var15;
      int var18 = (int)this.y;
      int var19 = var18 + var15;
      int var20 = var18 + var16;
      int var21 = II1Il11l111II11IIl(var7, var19, var15, var20);
      int var22 = (int)(this.x + 6.0F);
      this.width = Math.max(var30, var31);
      this.height = Math.max(var16, var17 + 10 + var21);
      II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, this.getX(), this.getY(), this.width, this.height);
      this.II1Il11l111II11IIl(var1, var8, this.getX(), var18, this.width, var5, var6, var9);
      this.NetRegionManager(var1.getScaledWindowWidth(), var1.getScaledWindowHeight());
      int var23 = 0;

      for (int var24 = 0; var24 < var14; var24++) {
         ll1ll1l1I1lI.II1Il11l111II11IIl var25 = (ll1ll1l1I1lI.II1Il11l111II11IIl)var7.get(var24);
         int var26 = var19 + var24 * var15 + var23;
         Object var27 = var25.name();
         boolean var28 = var25.I1lI1I1IIIl111I1ll1IlI1I11Il();
         if (NameProtect.IIIlIlIl11I1lllIIlIIIIII.isEnabled()) {
            Object var29 = var27;
            if (var25.l111IIIl11lll1IlII111IlI11l().contains(GC.player.getNameForScoreboard())) {
               var27 = I1lII1l11IIIlI.IllI1l1l1((Text)var27, GC.player.getNameForScoreboard(), NameProtect.l11l1IllI111IIIII());
            } else if (NameProtect.IIIlIlIl11I1lllIIlIIIIII.IlIl1llIlI1I1I1I1() != null) {
               if (var25.l111IIIl11lll1IlII111IlI11l().contains("Группа:")) {
                  var27 = I1lII1l11IIIlI.IllI1l1l1((Text)var27, "Группа:", NameProtect.IIIlIlIl11I1lllIIlIIIIII.IlIl1llIlI1I1I1I1());
               } else if (var25.l111IIIl11lll1IlII111IlI11l().contains("Ранг:")) {
                  var27 = I1lII1l11IIIlI.IllI1l1l1((Text)var27, "Ранг:", NameProtect.IIIlIlIl11I1lllIIlIIIIII.IlIl1llIlI1I1I1I1());
               }
            }

            if (var27 != var29) {
               var28 = IIl11IIII1(var27.getString());
            }
         }

         if (var28 && var26 < var20) {
            int var32 = var20 - var26;
            var23 += var32;
            var26 += var32;
         }

         var1.drawText(var4, (Text)var27, var22, var26 + (var15 - var4.height()) / 2.0F, var8.getTextEnable().IIlI1l1l1Il1());
      }
   }

   private static boolean IIl11IIII1(String var0) {
      if (var0.isBlank()) {
         return false;
      }

      for (int var1 = 0; var1 < var0.length(); var1++) {
         if (var0.charAt(var1) == 167) {
            var1++;
         } else if (!Character.isWhitespace(var0.charAt(var1))) {
            return true;
         }
      }

      return false;
   }

   public static final class II1Il11l111II11IIl {
      private final Text IlII11I111IlI1lII;
      private final String lI11I1lIIIlII1IIl1Ill1;
      private final boolean Ill11llIll1IIll1IlIll1lI1I;
      private static final int __avt = 23070;

      public boolean I1lI1I1IIIl111I1ll1IlI1I11Il() {
         return this.Ill11llIll1IIll1IlIll1lI1I;
      }

      public Text name() {
         return this.IlII11I111IlI1lII;
      }

      static ll1ll1l1I1lI.II1Il11l111II11IIl l1I1IlllIlI(Text var0) {
         if (__avt == 23070) {
            String var1 = var0.getString();
            return new ll1ll1l1I1lI.II1Il11l111II11IIl(var0, var1, ll1ll1l1I1lI.IIl11IIII1(var1));
         } else {
            throw new IllegalStateException();
         }
      }

      private II1Il11l111II11IIl(Text var1, String var2, boolean var3) {
         this.IlII11I111IlI1lII = var1;
         this.lI11I1lIIIlII1IIl1Ill1 = var2;
         this.Ill11llIll1IIll1IlIll1lI1I = var3;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "name=" + this.IlII11I111IlI1lII + ", " + "plain=" + this.lI11I1lIIIlII1IIl1Ill1 + ", " + "visible=" + this.Ill11llIll1IIll1IlIll1lI1I + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String l111IIIl11lll1IlII111IlI11l() {
         return this.lI11I1lIIIlII1IIl1Ill1;
      }
   }
}
