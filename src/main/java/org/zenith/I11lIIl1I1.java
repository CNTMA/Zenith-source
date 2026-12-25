package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class I11lIIl1I1 extends ll1lIl1II1IIl1l {
   private static final String Ill1I1lIl1I1I = "P";
   private static final float lIl1Il1l1Il1IIlllI111 = 24.0F;
   private static final float Il1I1l1lIlII = 14.0F;
   private static final float Il1II1lIII1lI1I1Il1IlII11I1III = 118.0F;
   private static final Color II11lIll11ll1111111l = new Color(-495247);
   private static final Color IIll11lIIllI = new Color(-278748);
   private final Animation III1l1lIll = new Animation(200L, 0.0F, Ill111IlI11l.ClientTickEvent);
   private final Animation llIII1II1Il1111l1lIIl11l11l = new Animation(200L, 118.0F, Ill111IlI11l.ClientTickEvent);
   private final Map<Long, Animation> IlI1IIl1111llI1IIllIllIII11 = new HashMap<>();
   private final Map<String, PlayerListEntry> II111I1II11 = new HashMap<>();
   private final Map<String, Long> llllIllIII1Illll = new HashMap<>();
   private static final long l1lI1l1llll1l1llll111l1lll11Il = 2000L;
   private long I1l1lI1llIl1IIlI11Il1l1I;
   private final Map<String, Integer> ll1llIII1I1IlIIl1l1I = new HashMap<>();
   private static final int __avt = __aetherealVaultGate();

   private void II1Il11l111II11IIl(CustomDrawContext var1, I1lIl1lIIl1l111lllIlIIlIIlI1 var2, float var3, float var4, float var5) {
      if (var2 != null) {
         I111IIll11l.Animation[] var6 = var2.lllIIlI1l1II11I1lII1();
         int var7 = 0;
         int var8 = 0;

         for (int var9 = 36; var9 <= 39 && var9 < var6.length; var9++) {
            I111IIll11l.Animation var10 = var6[var9];
            if (var10 != null && !var10.isEmpty()) {
               var7++;
               if (this.ll1llIII1I1IlIIl1l1I.size() > 256 && !this.ll1llIII1I1IlIIl1l1I.containsKey(var10.RotationManager())) {
                  this.ll1llIII1I1IlIIl1l1I.clear();
               }

               int var11 = this.ll1llIII1I1IlIIl1l1I.computeIfAbsent(var10.RotationManager(), var0 -> {
                  Identifier var1x = Identifier.tryParse(var0);
                  if (var1x != null && Registries.ITEM.containsId(var1x)) {
                     ItemStack var2x = new ItemStack((ItemConvertible)Registries.ITEM.get(var1x));
                     return var2x.isDamageable() && var2x.getMaxDamage() > 0 ? var2x.getMaxDamage() : 0;
                  } else {
                     return 0;
                  }
               });
               if (var11 > 0 && var10.IlI1111II1l1lI() > var11 * 0.75F) {
                  var8++;
               }
            }
         }

         ZenithStyle var12 = II1l11Il1IIlIlIIl.style();

         for (int var13 = 0; var13 < 4; var13++) {
            Color var14 = var13 < var7
               ? (var13 < var8 ? II11lIll11ll1111111l : var12.getPrimaryColor().lI11lIl11Il11111llll())
               : var12.getHeaderHudBackground().lI11lIl11Il11111llll();
            var1.drawRoundedRect(
               var3 + var13 * 4.0F, var4, 3.0F, 3.0F, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.8F), var14.I1lllIIlIlll(var5)
            );
         }
      }
   }

   private String II1Il11l111II11IIl(CloudManager var1, I11lIIl1I1.II1Il11l111II11IIl var2) {
      I1lIl1lIIl1l111lllIlIIlIIlI1 var3 = var2.IlII1I1I1llllI11();
      if (var1 != null && var3 != null && GC.player != null) {
         if (!var3.I1lIIII1III1lIlIl1l(var1.IllllI1lIIIIl1I1lll111(), var1.IIIlIIllI1I1lI111I11lIl1lIIl())) {
            String var12 = var3.server();
            return var12.isEmpty() ? "" : (var12.startsWith("singleplayer") ? "SP" : II1l11Il1IIlIlIIl(var12));
         } else {
            double var4 = var3.ll1I1I1Il1l111l1I11Ill11I11l1() - GC.player.getX();
            double var6 = var3.l11I1l1l11l111IIl1() - GC.player.getZ();
            double var8 = var3.ll1II11l1lI1llI() - GC.player.getY();
            double var10 = Math.sqrt(var4 * var4 + var8 * var8 + var6 * var6);
            return Double.isFinite(var10) && var10 < 1.0E8 ? Math.round(var10) + "m" : "";
         }
      } else {
         return var2.I1IIl1lllI1111I1ll() ? "" : lI11lIlllIIlIIl1IlIll1II1.t("hud.party.offline");
      }
   }

   private float l1I1IlllIlI(CloudManager var1, I11lIIl1I1.II1Il11l111II11IIl var2) {
      I1lIl1lIIl1l111lllIlIIlIIlI1 var3 = var2.IlII1I1I1llllI11();
      if (var1 != null && var3 != null && GC.player != null && var3.I1lIIII1III1lIlIl1l(var1.IllllI1lIIIIl1I1lll111(), var1.IIIlIIllI1I1lI111I11lIl1lIIl())) {
         double var4 = var3.ll1I1I1Il1l111l1I11Ill11I11l1() - GC.player.getX();
         double var6 = var3.l11I1l1l11l111IIl1() - GC.player.getZ();
         if (var4 * var4 + var6 * var6 < 4.0) {
            return Float.NaN;
         }

         float var8 = (float)Math.toDegrees(Math.atan2(var6, var4)) - 90.0F;
         return MathHelper.wrapDegrees(var8 - GC.player.getYaw());
      } else {
         return Float.NaN;
      }
   }

   private Identifier llIllll1I1I11IIII1II11Il(String var1) {
      String var2 = var1 == null ? "" : var1.toLowerCase(Locale.ROOT);
      PlayerListEntry var3 = this.II111I1II11.get(var2);
      if (var3 != null && var3.getSkinTextures() != null) {
         return var3.getSkinTextures().body().texturePath();
      }

      long var4 = System.currentTimeMillis();
      Long var6 = this.llllIllIII1Illll.get(var2);
      if (var6 != null && var4 - var6 < 2000L) {
         return DefaultSkinHelper.getSteve().body().texturePath();
      }

      if (GC.getNetworkHandler() != null) {
         for (PlayerListEntry var8 : GC.getNetworkHandler().getPlayerList()) {
            if (var8.getProfile() != null && var8.getProfile().name().equalsIgnoreCase(var2) && var8.getSkinTextures() != null) {
               this.II111I1II11.put(var2, var8);
               this.llllIllIII1Illll.remove(var2);
               return var8.getSkinTextures().body().texturePath();
            }
         }
      }

      this.llllIllIII1Illll.put(var2, var4);
      return DefaultSkinHelper.getSteve().body().texturePath();
   }

   private static String II1l11Il1IIlIlIIl(String var0) {
      int var1 = var0.indexOf(46);
      String var2 = var1 > 0 ? var0.substring(0, var1) : var0;
      return var2.length() > 10 ? var2.substring(0, 10) : var2;
   }

   private void II1Il11l111II11IIl(
      CustomDrawContext var1, CloudManager var2, I11lIIl1I1.II1Il11l111II11IIl var3, float var4, float var5, float var6, Font var7, Font var8
   ) {
      ZenithStyle var9 = II1l11Il1IIlIlIIl.style();
      float var10 = var3.I1IIl1lllI1111I1ll() ? 1.0F : 0.45F;
      float var11 = var4 + 6.0F;
      float var12 = var5 + 5.0F;
      var1.drawPlayerHeadWithRoundedShader(
         this.llIllll1I1I11IIII1II11Il(var3.CosmeticsCatalog()),
         var11,
         var12,
         14.0F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.2000003F),
         Color.Sa.I1lllIIlIlll(var10)
      );
      String var13 = "online";
      if (var2 != null && var3.uid() > 0L && var2.social().l11II1IIl1IIlIll1IIl(var3.uid())) {
         var13 = var2.social().IIl1IlII1III1IIl1IIl(var3.uid()).l1II1IlIlIlIlI11I1();
      }

      float var14 = 4.0F;
      var1.drawRoundedRect(
         var11 + 14.0F - var14 + 1.0F,
         var12 + 14.0F - var14 + 1.0F,
         var14,
         var14,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var14 / 2.0F),
         var3.I1IIl1lllI1111I1ll() ? CloudPresence.lI1lIIlIIll1(var13) : var9.getTextTertiary().lI11lIl11Il11111llll()
      );
      float var15 = var11 + 14.0F + 5.0F;
      float var16 = var5 + 3.5F;
      String var17 = var3.l1lII1I1111() ? "★ " + var3.name() : var3.name();
      var1.drawText(var7, var17, var15, var16, var9.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var10));
      String var18 = this.II1Il11l111II11IIl(var2, var3);
      float var19 = var4 + var6 - 6.0F;
      if (!var18.isEmpty()) {
         var1.drawText(var8, var18, var19 - var8.width(var18), var16 + 0.5F, var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var10));
         float var20 = this.l1I1IlllIlI(var2, var3);
         if (!Float.isNaN(var20)) {
            l1I1IlllIlI(
               var1,
               var19 - var8.width(var18) - 6.0F,
               var16 + var8.height() / 2.0F + 0.5F,
               var20,
               var9.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var10)
            );
         }
      }

      II11IlIlIlI1ll1 var29 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().I1lIl1lIIl1l111lllIlIIlIIlI1();
      if (var29 != null && var3.uid() > 0L && var29.lIIl111Ill11lIlI11IlIl1lIIIl().llI1l111111I1lll1IIl11lllIIl1(var3.uid())) {
         II11IlIlIlI1ll1.II1Il11l111II11IIl(
            var1,
            var15 + var7.width(var17) + 4.0F,
            var16 + var7.height() / 2.0F,
            var29.lIIl111Ill11lIlI11IlIl1lIIIl().IlI11II1l1Ill1lllIl1(var3.uid()),
            var9.getPrimaryColor().lI11lIl11Il11111llll()
         );
      }

      float var21 = var5 + 24.0F - 8.5F;
      float var22 = var4 + var6 - 6.0F - var15 - 26.0F;
      I1lIl1lIIl1l111lllIlIIlIIlI1 var23 = var3.IlII1I1I1llllI11();
      float var24 = var23 == null ? 0.0F : UserSearchApi(var23.I111II1l11(), 0.0F);
      float var25 = var23 == null ? 20.0F : Math.max(1.0F, UserSearchApi(var23.l1Illl1lllllll1l1l1l1IlI11l1(), 20.0F));
      float var26 = var23 == null ? 0.0F : UserSearchApi(var23.IIlI1IIllllIIIl(), 0.0F);
      float var27 = this.IlI1IIl1111llI1IIllIllIII11
         .computeIfAbsent(var3.uid(), var0 -> new Animation(260L, 0.0F, Ill111IlI11l.ll1I1II1Il))
         .II1Il11l111II11IIl(MathHelper.clamp(var24 / var25, 0.0F, 1.0F));
      var1.drawRoundedRect(
         var15,
         var21,
         var22,
         3.0F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5F),
         var9.getHeaderHudBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var10)
      );
      var1.drawRoundedRect(
         var15,
         var21,
         var22 * var27,
         3.0F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.5F),
         II11lIll11ll1111111l.I1lllIIlIlll(var10)
      );
      if (var26 > 0.0F) {
         float var28 = MathHelper.clamp(var26 / var25, 0.0F, 1.0F);
         var1.drawRoundedRect(
            var15,
            var21 - 1.5F,
            var22 * var28,
            1.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.5F),
            IIll11lIIllI.I1lllIIlIlll(var10)
         );
      }

      String var30 = var23 == null ? (var3.I1IIl1lllI1111I1ll() ? "?" : "—") : String.valueOf(Math.round(var24 + var26));
      var1.drawText(var8, var30, var15 + var22 + 3.0F, var21 - var8.height() / 2.0F + 1.5F, var9.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var10));
      this.II1Il11l111II11IIl(var1, var23, var4 + var6 - 6.0F - 16.0F, var21 - 2.5F, var10);
   }

   private List<I11lIIl1I1.II1Il11l111II11IIl> II1Il11l111II11IIl(CloudManager var1) {
      if (__avt == 23070) {
         ArrayList var2 = new ArrayList();
         CloudSocial.Animation var3 = var1 == null ? null : var1.social().MotorClaudeRotationConfig();
         if (var3 == null) {
            return var2;
         }

         for (CloudSocial.I1lIIII1III1lIlIl1l var5 : var3.ll11IIll1l11l1l1111I1()) {
            if (var5.uid() != var1.llIll1lIlIIlIlII()) {
               var2.add(
                  new I11lIIl1I1.II1Il11l111II11IIl(
                     var5.uid(),
                     var5.username(),
                     var5.CosmeticsCatalog(),
                     var5.I1IIl1lllI1111I1ll(),
                     var5.I1IIl1lllI1111I1ll() ? var1.state().I1lIl1lIIl1l111lllIlIIlIIlI1(var5.uid()) : null,
                     var3.SkullItemFilter(var5.uid())
                  )
               );
            }
         }

         var2.sort((var0, var1x) -> Boolean.compare(var1x.I1IIl1lllI1111I1ll(), var0.I1IIl1lllI1111I1ll()));
         return var2;
      } else {
         throw new IllegalStateException();
      }
   }

   private static void l1I1IlllIlI(CustomDrawContext var0, float var1, float var2, float var3, Color var4) {
      var0.pushMatrix();
      var0.getMatrices().translate(var1, var2);
      var0.getMatrices().rotate((float)Math.toRadians(var3));

      for (byte var5 = -1; var5 <= 1; var5 += 2) {
         var0.pushMatrix();
         var0.getMatrices().rotate((float)Math.toRadians(35 * var5));
         var0.drawRect(-0.5F, -2.8F, 1.0F, 3.2F, var4);
         var0.popMatrix();
      }

      var0.drawRect(-0.5F, -2.6F, 1.0F, 5.0F, var4);
      var0.popMatrix();
   }

   @Override
   public void l1IIl11lI(CustomDrawContext var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      CloudManager var2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().FriendPreferences();
      List var3 = this.II1Il11l111II11IIl(var2);
      long var4 = System.currentTimeMillis();
      if (var4 - this.I1l1lI1llIl1IIlI11Il1l1I > 30000L) {
         this.II111I1II11.clear();
         this.llllIllIII1Illll.clear();
         this.I1l1lI1llIl1IIlI11Il1l1I = var4;
         if (this.IlI1IIl1111llI1IIllIllIII11.size() > var3.size()) {
            HashSet var6 = new HashSet();

            for (I11lIIl1I1.II1Il11l111II11IIl var8 : var3) {
               var6.add(var8.uid());
            }

            this.IlI1IIl1111llI1IIllIllIII11.keySet().retainAll(var6);
         }
      }

      CloudSocial.Animation var19 = var2 == null ? null : var2.social().MotorClaudeRotationConfig();
      String var20 = var19 == null ? "Party" : var19.name() + " · " + var19.BcTestNerv2RotationConfig() + "/" + var19.ll11IIll1l11l1l1111I1().size();
      Font var21 = II1l11Il1IIlIlIIl.nameFont();
      Font var9 = Fonts.NEW_REGULAR.getFont(4.6F);
      float var10 = II1l11Il1IIlIlIIl.I1lll11Il1l1lIllIll("P", var20);

      for (I11lIIl1I1.II1Il11l111II11IIl var12 : var3) {
         var10 = Math.max(var10, 26.0F + var21.width(var12.name()) + 34.0F + 6.0F);
      }

      float var22 = this.llIII1II1Il1111l1lIIl11l11l.II1Il11l111II11IIl(Math.max(118.0F, var10));
      float var23 = 20.0F + GuiStyle.PADDING.intValue() / 2.0F + var3.size() * 24.0F + (var3.isEmpty() ? 0.0F : 2.0F);
      float var13 = this.III1l1lIll.II1Il11l111II11IIl(var3.isEmpty() && (!(GC.currentScreen instanceof ChatScreen) || var19 == null) ? 0.0F : 1.0F);
      if (!(var13 <= 0.01F)) {
         this.width = var22;
         this.height = var23;
         float var14 = this.x;
         float var15 = this.y;
         var1.pushMatrix();
         II1l11Il1IIlIlIIl.l1I1IlllIlI(var1, var14 + var22 / 2.0F, var15 + var23 / 2.0F, var13);
         II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, var14, var15, var22, var23);
         II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, var14, var15, var22, "P", var20);
         float var16 = var15 + 20.0F + GuiStyle.PADDING.intValue() / 4.0F;

         for (I11lIIl1I1.II1Il11l111II11IIl var18 : var3) {
            this.II1Il11l111II11IIl(var1, var2, var18, var14, var16, var22, var21, var9);
            var16 += 24.0F;
         }

         var1.popMatrix();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public I11lIIl1I1(String var1, float var2, float var3, float var4, float var5, float var6, float var7, ll1lIl1II1IIl1l.II1Il11l111II11IIl var8) {
      super(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private static float UserSearchApi(float var0, float var1) {
      return Float.isFinite(var0) ? var0 : var1;
   }

   public static final class II1Il11l111II11IIl {
      private final long II1lIllI1lllIII11IIll;
      private final String IlIII1IlI1l1l1lI11I111IlI;
      private final String lll11IIIIIII;
      private final boolean lIIlll1IllIl1lI1l1llIIlI1llll;
      private final I1lIl1lIIl1l111lllIlIIlIIlI1 lllI1lIIllI11l;
      private final boolean I1l11lIl11ll1111lII1IIl;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "uid=" + this.II1lIllI1lllIII11IIll + ", " + "name=" + this.IlIII1IlI1l1l1lI11I111IlI + ", " + "mcName=" + this.lll11IIIIIII + ", " + "online=" + this.lIIlll1IllIl1lI1l1llIIlI1llll + ", " + "peer=" + this.lllI1lIIllI11l + ", " + "leader=" + this.I1l11lIl11ll1111lII1IIl + "]";
      }

      public I1lIl1lIIl1l111lllIlIIlIIlI1 IlII1I1I1llllI11() {
         return this.lllI1lIIllI11l;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.II1lIllI1lllIII11IIll, this.IlIII1IlI1l1l1lI11I111IlI, this.lll11IIIIIII, this.lIIlll1IllIl1lI1l1llIIlI1llll, this.lllI1lIIllI11l, this.I1l11lIl11ll1111lII1IIl);
      }

      public String name() {
         return this.IlIII1IlI1l1l1lI11I111IlI;
      }

      private II1Il11l111II11IIl(long var1, String var3, String var4, boolean var5, I1lIl1lIIl1l111lllIlIIlIIlI1 var6, boolean var7) {
         this.II1lIllI1lllIII11IIll = var1;
         this.IlIII1IlI1l1l1lI11I111IlI = var3;
         this.lll11IIIIIII = var4;
         this.lIIlll1IllIl1lI1l1llIIlI1llll = var5;
         this.lllI1lIIllI11l = var6;
         this.I1l11lIl11ll1111lII1IIl = var7;
      }

      public long uid() {
         return this.II1lIllI1lllIII11IIll;
      }

      public boolean I1IIl1lllI1111I1ll() {
         return this.lIIlll1IllIl1lI1l1llIIlI1llll;
      }

      public boolean l1lII1I1111() {
         return this.I1l11lIl11ll1111lII1IIl;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String CosmeticsCatalog() {
         return this.lll11IIIIIII;
      }
   }
}
