package org.zenith;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.gui.screen.ChatScreen;
import org.joml.Vector2f;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.utility.render.display.base.CustomDrawContext;
import org.zenith.utility.render.display.base.HudQueuedContext;

public abstract class ll1lIl1II1IIl1l implements Globals {
   private final String IlIl1ll1;
   private static final float lI1lIIlll1lIIIII1lIlI11II = 12.0F;
   private static final float Il1lI11lll11lII111IIIIlI111l1 = 0.5F;
   private static final float lII1Il1IlllII1lI11 = 1.2F;
   private static final float l11lII11Ill11I = 0.8F;
   private static final float l1Il1l1l11I1 = 1.0F;
   protected float x;
   protected float y;
   protected float width;
   protected float height;
   protected float Il1111l1llI11l;
   protected float IlIlI1II11lllIl1Il;
   protected float ll1I1I11lI1Il = Float.NaN;
   protected float I1lIlIlIl11llIIIIllI111111lll = Float.NaN;
   protected float IlIIllI11llIlI1IllI111IIlll111 = -1.0F;
   protected float l1llI1lI1ll111I1II1II1I1l11l = -1.0F;
   protected final NumberSetting hudElementScale = new NumberSetting(
      "module.interface.hudElement.scale", 100.0F, 50.0F, 250.0F, 1.0F, "module.interface.hudElement.scale.desc", "%"
   );
   protected final NumberSetting opacity = new NumberSetting(
      "module.interface.hudElement.opacity", 100.0F, 10.0F, 100.0F, 1.0F, "module.interface.hudElement.opacity.desc", "%"
   );
   protected final ModeSetting visibility = new ModeSetting(
      "module.interface.hudElement.visibility",
      "module.interface.hudElement.visibility.desc",
      "module.interface.hudElement.visibility.always",
      "module.interface.hudElement.visibility.combat",
      "module.interface.hudElement.visibility.peace"
   );
   protected final BooleanSetting hideInScreens = new BooleanSetting(
      "module.interface.hudElement.hideInScreens", "module.interface.hudElement.hideInScreens.desc", false
   );
   protected final BooleanSetting lock = new BooleanSetting("module.interface.hudElement.lock", "module.interface.hudElement.lock.desc", false);
   protected final ButtonSetting reset = new ButtonSetting("module.interface.hudElement.reset", this::lI111l1II111l1I);
   private final ll1lIl1II1IIl1l.II1Il11l111II11IIl IIllllIIllIll;
   private final float lIlIlIIl1Illll1lI1llIIIl1lI1;
   private final float IIIIIl1lI111lIIIl111l1;
   private float IlI1lII1lIl1Ill1Il1 = 1.0F;
   private long lastFrame;
   private static final float llllIlIl1I1llI1lII1lI1llII = 8.0F;
   private boolean II1lI1II1lI11II1l1I1I = true;
   private ll1lIl1II1IIl1l.II1Il11l111II11IIl lIII11ll1lII11llllI = ll1lIl1II1IIl1l.II1Il11l111II11IIl.IIll1I111IlIIIIIl;
   private float l11lll1IllIllIIlI11lllIIlII1 = 0.0F;
   private float lII1lI1111I1llI1l = 0.0F;
   private float III1Il1llIIIlIl11lIlI1 = 1.0F;
   private float I111I11llIlIIlI;
   private boolean lIlll1llIII;
   private static final float[] ll1IIlIIIIllII11l11I = new float[4];
   private static long l1ll11I1lI1l11llII = Long.MIN_VALUE;
   private static int ll11l1l1llIIIlII11;
   private static int IIIII1ll11Ill111l1I;
   private static float IIl1lIlI11IIll11IlIII;
   private static final int[] lI1lIIII1lI1lI = new int[]{3, 2, 0, 1};
   private static final double[] Illll1IIlIII1l1Ill11IIl = new double[]{-Math.PI * 3.0 / 4.0, -Math.PI / 4, Math.PI * 3.0 / 4.0, Math.PI / 4};
   private static final float[] I111II1l1lII1IllI1ll11IllI = new float[]{-1.0F, 1.0F, -1.0F, 1.0F};
   private static final float[] l1Il11lIIIll1 = new float[]{-1.0F, -1.0F, 1.0F, 1.0F};
   private static final Color l1Il11I1IlI1lII11I11l = new Color(255, 70, 90);
   private static final Color I1llII11I1 = new Color(70, 170, 255);
   private static final int __avt = __aetherealVaultGate();

   private float[] lIlIIlllIl11l111l1I1I11l() {
      long var1 = System.currentTimeMillis();
      int var3 = Interface.hr.l1lllllll1lI1l1lIlIl();
      int var4 = Interface.hr.lIIIlIII11I1l();
      float var5 = Interface.hr.II1l1II11lIII11Il();
      if (var1 == l1ll11I1lI1l11llII && var3 == ll11l1l1llIIIlII11 && var4 == IIIII1ll11Ill111l1I && var5 == IIl1lIlI11IIll11IlIII) {
         return ll1IIlIIIIllII11l11I;
      }

      float[] var6 = II1Il11l111II11IIl(var1, var3, var5);

      for (int var7 = 0; var7 < var6.length; var7++) {
         float var8 = Math.max(0.0F, Math.min(1.0F, var6[var7]));

         var6[var7] = switch (var4) {
            case 2 -> Math.min(1.0F, (float)Math.pow(var8, 0.7) * 0.6F + (float)Math.pow(var8, 5.0) * 0.6F);
            case 3 -> {
               float var10 = Math.max(0.0F, Math.min(1.0F, var8 * (1.0F - var8) * 4.0F));
               yield var10 * var10;
            }
            case 4 -> {
               float var9 = 0.5F + 0.5F * (float)Math.cos(var8 * Math.PI * 6.0);
               yield var8 * (0.3F + 0.7F * var9 * var9);
            }
            case 5 -> var8 * (0.5F + 0.5F * (float)Math.pow(0.5 + 0.5 * Math.sin(var1 / 400.0 + var7 * 2.1), 2.0));
            default -> var8;
         };
      }

      l1ll11I1lI1l11llII = var1;
      ll11l1l1llIIIlII11 = var3;
      IIIII1ll11Ill111l1I = var4;
      IIl1lIlI11IIll11IlIII = var5;
      return var6;
   }

   private float Il1I11Il11lII11II111IllI() {
      return switch (this.lIII11ll1lII11llllI) {
         case IIll1I111IlIIIIIl, l1IIIII1I1Il, IlI1III1 -> 0.0F;
         case lllIIlI1IIII1l1I1l1llIl11I1I11, II11llII1Il111llIl11, ll111IllllII -> 0.5F;
         case lllll1111I11IIl1, ll1IllI1l1llIlIlIllIII, l11I1II1lI1I -> 1.0F;
      };
   }

   private float l1I1IlllIlI(ll1lIl1II1IIl1l.II1Il11l111II11IIl var1, float var2) {
      float var3 = this.lI1ll11IlIl1II1lIlll1I(var2);
      float var4 = this.I1I1lI1Illl1I1Il(var2);
      float var5 = var3 + this.EmoteManager(var2) / 2.0F;
      float var6 = this.lIl1IlllI1I1l1I1l();

      float var7 = switch (var1) {
         case IIll1I111IlIIIIIl, lllIIlI1IIII1l1I1l1llIl11I1I11, lllll1111I11IIl1 -> var3;
         case l1IIIII1I1Il, II11llII1Il111llIl11, ll1IllI1l1llIlIlIllIII -> var5 - var6 / 2.0F;
         case IlI1III1, ll111IllllII, l11I1II1lI1I -> var4 - var6;
      };
      return var7 + this.l1IIllIIII1I1lll1lIl1IIIl();
   }

   @Generated
   public float getHeight() {
      return this.height;
   }

   private void II1Il11l111II11IIl(org.zenith.utility.render.display.base.Animation var1, float var2) {
      var2 *= this.III1Il1llIIIlIl11lIlI1;
      var1.pushMatrix();

      try {
         var1.getMatrices().translate(this.x + this.width / 2.0F, this.y + this.height / 2.0F);
         var1.getMatrices().scale(var2, var2);
         var1.getMatrices().translate(-this.x - this.width / 2.0F, -this.y - this.height / 2.0F);
         float var3 = this.width;
         float var4 = this.height;
         this.width = 0.0F;
         this.height = 0.0F;
         this.l1IIl11lI(var1);
         if (this.width > 0.0F && this.height > 0.0F && Float.isFinite(this.width) && Float.isFinite(this.height)) {
            if (this.I111I11llIlIIlI > 0.01F) {
               Color var5 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
                  .MojangApi()
                  .getCurrentStyle()
                  .getPrimaryColor()
                  .lI11lIl11Il11111llll();
               var1.drawRoundedRect(
                  this.x,
                  this.y,
                  this.width,
                  this.height,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(Math.max(0.0F, Interface.IlIll1l111II1I())),
                  var5.CosmeticsCatalog((this.lIlll1llIII ? 0.12F : 0.06F) * this.I111I11llIlIIlI)
               );
            }

            this.I1lIIII1III1lIlIl1l(var1);
         } else {
            this.width = var3;
            this.height = var4;
         }
      } finally {
         var1.popMatrix();
      }
   }

   public float lIl11lIIIlI1lI1llll() {
      return this.y - this.l1IIllIIII1I1lll1lIl1IIIl();
   }

   protected void l1I1IlllIlI(CustomDrawContext var1, ll1lIl1II1IIl1l.l1I1IlllIlI var2) {
      if (var2.lI1ll11IIIl1111111Illl1 == -1.0F) {
         this.l1llI1lI1ll111I1II1II1I1l11l = var2.lI1ll11IIIl1111111Illl1;
      } else {
         float var3 = this.Il1111l1llI11l > 0.0F ? this.Il1111l1llI11l : var1.getScaledWindowWidth();
         var1.drawRoundedRect(
            this.lllI1l1lllIl1l1(var3),
            var2.lI1ll11IIIl1111111Illl1,
            this.I1IIIlll11l1llIl1ll(var3),
            1.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RO,
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle().getPrimaryColor().lI11lIl11Il11111llll()
         );
         this.l1llI1lI1ll111I1II1II1I1l11l = var2.lI1ll11IIIl1111111Illl1 + var2.offset;
      }
   }

   private static Float CloudAvatarApi(JsonObject var0, String var1) {
      if (!var0.has(var1)) {
         return null;
      }

      try {
         float var2 = var0.get(var1).getAsFloat();
         return Float.isFinite(var2) ? var2 : null;
      } catch (RuntimeException var3) {
         return null;
      }
   }

   protected float I1IIIlll11l1llIl1ll(float var1) {
      return Math.max(1.0F, var1 - this.lllI1l1lllIl1l1(var1) * 2.0F);
   }

   public List<Setting> getSettings() {
      ArrayList var1 = new ArrayList();

      for (Class var2 = this.getClass(); var2 != null && ll1lIl1II1IIl1l.class.isAssignableFrom(var2); var2 = var2.getSuperclass()) {
         Arrays.stream(var2.getDeclaredFields()).forEach(var2x -> {
            try {
               var2x.setAccessible(true);
               if (var2x.get(this) instanceof Setting var4) {
                  var1.add(var4);
               }
            } catch (IllegalAccessException var5) {
            }
         });
         if (var2 == ll1lIl1II1IIl1l.class) {
            break;
         }
      }

      return var1;
   }

   public void l1I1IlllIlI(float var1, float var2) {
      this.x = var1;
      this.y = var2;
      float var3 = this.CancellableEvent(this.Il1111l1llI11l);
      float var4 = this.IIIlI11l111Il1ll1I1l1I1lllll(this.IlIlI1II11lllIl1Il);
      if (var3 > 0.0F && var4 > 0.0F) {
         this.update(var3, var4);
         this.CloudManager(var3, var4);
      }

      this.lIIll1llIll11I11Il(var3, var4);
   }

   @Generated
   public float getY() {
      return this.y;
   }

   public List<Setting> llI1lIIIIl1IlIIIIlII1llIII1ll() {
      return List.of(
         this.hudElementScale,
         this.opacity,
         this.visibility,
         this.hideInScreens,
         this.lock,
         this.reset
      );
   }

   public void tick() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }
   }

   public void toggle() {
      this.II1lI1II1lI11II1l1I1I = !this.II1lI1II1lI11II1l1I1I;
   }

   public boolean isEnabled() {
      return this.II1lI1II1lI11II1l1I1I;
   }

   public void II1Il11l111II11IIl(CustomDrawContext var1, float var2, float var3, Interface var4, float var5, float var6) {
      float var7 = this.IlllIlllllllIIlI1lI11I11lIll(var2, var5);
      float var8 = this.JsonFileUtils(var3, var6);
      float var9 = this.llI1I1l1III1III1l1();
      float var10 = this.lIl1IlllI1I1l1I1l();
      Vector2f var11 = var4.II1Il11I11lIlII1I1l11lIlIIl1l(var7, var8);
      ll1lIl1II1IIl1l.l1I1IlllIlI var12 = new ll1lIl1II1IIl1l.l1I1IlllIlI(var11.x(), 0.0F);
      ll1lIl1II1IIl1l.l1I1IlllIlI var13 = new ll1lIl1II1IIl1l.l1I1IlllIlI(var11.y(), 0.0F);
      Vector2f var14 = var4.II1Il11I11lIlII1I1l11lIlIIl1l(var7 + var9, var8 + var10);
      ll1lIl1II1IIl1l.l1I1IlllIlI var15 = new ll1lIl1II1IIl1l.l1I1IlllIlI(var14.x(), -var9);
      ll1lIl1II1IIl1l.l1I1IlllIlI var16 = new ll1lIl1II1IIl1l.l1I1IlllIlI(var14.y(), -var10);
      Vector2f var17 = var4.II1Il11I11lIlII1I1l11lIlIIl1l(var7 + var9 / 2.0F, var8 + var10 / 2.0F);
      ll1lIl1II1IIl1l.l1I1IlllIlI var18 = new ll1lIl1II1IIl1l.l1I1IlllIlI(var17.x(), -var9 / 2.0F);
      ll1lIl1II1IIl1l.l1I1IlllIlI var19 = new ll1lIl1II1IIl1l.l1I1IlllIlI(var17.y(), -var10 / 2.0F);
      float var20 = Interface.hr.III11l11Il1();
      if (var20 >= 1.0F) {
         var7 = this.IlllIlllllllIIlI1lI11I11lIll(Math.round(var7 / var20) * var20, var5);
         var8 = this.JsonFileUtils(Math.round(var8 / var20) * var20, var6);
      }

      this.x = var7 + this.ll1llII11l1lIIIlIll1I1();
      this.y = var8 + this.l1IIllIIII1I1lll1lIl1IIIl();
      this.Il1111l1llI11l = var5;
      this.IlIlI1II11lllIl1Il = var6;
      this.lIIll1llIll11I11Il(var5, var6);
      ll1lIl1II1IIl1l.l1I1IlllIlI var21 = this.II1Il11l111II11IIl(var12, var15, var18);
      ll1lIl1II1IIl1l.l1I1IlllIlI var22 = this.II1Il11l111II11IIl(var13, var16, var19);
      this.II1Il11l111II11IIl(var1, var21);
      this.l1I1IlllIlI(var1, var22);
   }

   protected float lI1ll11IlIl1II1lIlll1I(float var1) {
      return Math.min(Interface.hr.lI1I1llII11llllllI1IIIIIl(), var1 / 4.0F);
   }

   public boolean IIIlll111l111(double var1, double var3) {
      float var5 = this.llll1Il11Il1II11Ill1I1l1II();
      float var6 = this.lIl11lIIIlI1lI1llll();
      float var7 = var5 + this.llI1I1l1III1III1l1();
      float var8 = var6 + this.lIl1IlllI1I1l1I1l();
      return var1 >= var7 - 8.0F && var1 <= var7 + 2.0F && var3 >= var8 - 8.0F && var3 <= var8 + 2.0F;
   }

   public float llll1Il11Il1II11Ill1I1l1II() {
      return this.x - this.ll1llII11l1lIIIlIll1I1();
   }

   public void FriendPreferences(float var1, float var2) {
      this.x = var1;
      this.y = var2;
      float var3 = this.CancellableEvent(this.Il1111l1llI11l);
      float var4 = this.IIIlI11l111Il1ll1I1l1I1lllll(this.IlIlI1II11lllIl1Il);
      if (var3 > 0.0F && var4 > 0.0F) {
         this.update(var3, var4);
         this.CloudManager(var3, var4);
      }

      this.lIIll1llIll11I11Il(var3, var4);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   protected void I1lIIII1III1lIlIl1l(CustomDrawContext var1) {
      this.II1Il11l111II11IIl(var1, this.x, this.y, this.width, this.height, this.l1l11I11l11l1Il11I1l());
   }

   private float Ill1llI1IIl11I1() {
      long var1 = System.currentTimeMillis();
      float var3 = this.lastFrame == 0L ? 0.0F : Math.min(250.0F, (float)(var1 - this.lastFrame));
      this.lastFrame = var1;
      float var4 = this.lIlI11Ill1IIlIIIIl111l1lIlI() ? 1.0F : 0.0F;
      if (!Interface.hr.l1111llI1llll1lII1()) {
         this.IlI1lII1lIl1Ill1Il1 = var4;
      } else {
         float var5 = var3 / Math.max(1.0F, Interface.hr.lI1IIIIIll());
         this.IlI1lII1lIl1Ill1Il1 = var4 > this.IlI1lII1lIl1Ill1Il1
            ? Math.min(var4, this.IlI1lII1lIl1Ill1Il1 + var5)
            : Math.max(var4, this.IlI1lII1lIl1Ill1Il1 - var5);
      }

      return this.IlI1lII1lIl1Ill1Il1;
   }

   public boolean l1I1IlllIlI(IllIl11l111Il11IlI1Il var1) {
      if (__avt == 23070) {
         return false;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public NumberSetting l1lllIl1IIllI1l1l11IlI() {
      return this.hudElementScale;
   }

   protected float lIIl1llIlI1I11Il1I1Illll(float var1) {
      return Math.max(0.0F, this.EmoteManager(var1) - this.lIl1IlllI1I1l1I1l());
   }

   public void load(JsonObject var1) {
      boolean var2 = false;
      boolean var3 = false;
      boolean var4 = false;
      if (var1.has("enable")) {
         this.II1lI1II1lI11II1l1I1I = var1.get("enable").getAsBoolean();
      } else if (var1.has("enabled")) {
         this.II1lI1II1lI11II1l1I1I = var1.get("enabled").getAsBoolean();
      }

      Float var5 = CloudAvatarApi(var1, "x");
      Float var6 = CloudAvatarApi(var1, "y");
      Float var7 = CloudAvatarApi(var1, "width");
      Float var8 = CloudAvatarApi(var1, "height");
      Float var9 = CloudAvatarApi(var1, "windowWidth");
      Float var10 = CloudAvatarApi(var1, "windowHeight");
      Float var11 = CloudAvatarApi(var1, "offsetX");
      Float var12 = CloudAvatarApi(var1, "offsetY");
      if (var5 != null) {
         this.x = var5;
      }

      if (var6 != null) {
         this.y = var6;
      }

      if (var7 != null) {
         this.width = var7;
      }

      if (var8 != null) {
         this.height = var8;
      }

      if (var9 != null) {
         this.Il1111l1llI11l = var9;
      }

      if (var10 != null) {
         this.IlIlI1II11lllIl1Il = var10;
      }

      if (var11 != null) {
         this.l11lll1IllIllIIlI11lllIIlII1 = var11;
         var3 = true;
      }

      if (var12 != null) {
         this.lII1lI1111I1llI1l = var12;
         var4 = true;
      }

      if (var1.has("align")) {
         try {
            this.lIII11ll1lII11llllI = ll1lIl1II1IIl1l.II1Il11l111II11IIl.valueOf(var1.get("align").getAsString());
            var2 = true;
         } catch (IllegalArgumentException var21) {
            this.lIII11ll1lII11llllI = ll1lIl1II1IIl1l.II1Il11l111II11IIl.IIll1I111IlIIIIIl;
         }
      }

      Float var13 = CloudAvatarApi(var1, "relativeX");
      Float var14 = CloudAvatarApi(var1, "relativeY");
      if (var13 != null) {
         this.ll1I1I11lI1Il = var13;
      }

      if (var14 != null) {
         this.I1lIlIlIl11llIIIIllI111111lll = var14;
      }

      boolean var15 = this.I1l11I11IIIIl1I11l1llIIllII() && !var1.has("anchored");
      if (var1.has("Settings") && var1.get("Settings").isJsonObject()) {
         JsonObject var16 = var1.getAsJsonObject("Settings");

         for (Setting var18 : this.getSettings()) {
            if (var16.has(var18.getKey()) || var18 instanceof GroupSetting) {
               try {
                  var18.load(var16);
               } catch (Exception var20) {
                  System.err.println("[Config] bad value " + this.getName() + "#" + var18.getKey() + ": " + var20);
               }
            }
         }
      }

      if (!var2 || !var3 || !var4) {
         float var22 = this.CancellableEvent(this.Il1111l1llI11l);
         float var24 = this.IIIlI11l111Il1ll1I1l1I1lllll(this.IlIlI1II11lllIl1Il);
         this.CloudManager(var22, var24);
      }

      if (!this.I1l11I11IIIIl1I11l1llIIllII()) {
         this.lIIll1llIll11I11Il(this.CancellableEvent(this.Il1111l1llI11l), this.IIIlI11l111Il1ll1I1l1I1lllll(this.IlIlI1II11lllIl1Il));
      }

      if (var15 && GC != null && GC.getWindow() != null) {
         float var23 = GC.getWindow().getScaledWidth();
         float var25 = GC.getWindow().getScaledHeight();
         float var26 = this.lllI1l1lllIl1l1(var23) + this.ll1I1I11lI1Il * this.I1IIIlll11l1llIl1ll(var23);
         float var19 = this.lI1ll11IlIl1II1lIlll1I(var25) + this.I1lIlIlIl11llIIIIllI111111lll * this.EmoteManager(var25);
         this.x = this.IlllIlllllllIIlI1lI11I11lIll(var26, var23) + this.ll1llII11l1lIIIlIll1I1();
         this.y = this.JsonFileUtils(var19, var25) + this.l1IIllIIII1I1lll1lIl1IIIl();
         this.Il1111l1llI11l = var23;
         this.IlIlI1II11lllIl1Il = var25;
         this.CloudManager(var23, var25);
         this.lIIll1llIll11I11Il(var23, var25);
      }

      if (GC != null && GC.getWindow() != null) {
         this.NetRegionManager(GC.getWindow().getScaledWidth(), GC.getWindow().getScaledHeight());
      }
   }

   protected void II1Il11l111II11IIl(CustomDrawContext var1, ll1lIl1II1IIl1l.l1I1IlllIlI var2) {
      if (var2.lI1ll11IIIl1111111Illl1 == -1.0F) {
         this.IlIIllI11llIlI1IllI111IIlll111 = var2.lI1ll11IIIl1111111Illl1;
      } else {
         float var3 = this.IlIlI1II11lllIl1Il > 0.0F ? this.IlIlI1II11lllIl1Il : var1.getScaledWindowHeight();
         var1.drawRoundedRect(
            var2.lI1ll11IIIl1111111Illl1,
            this.lI1ll11IlIl1II1lIlll1I(var3),
            1.0F,
            this.EmoteManager(var3),
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RO,
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle().getPrimaryColor().lI11lIl11Il11111llll()
         );
         this.IlIIllI11llIlI1IllI111IIlll111 = var2.lI1ll11IIIl1111111Illl1 + var2.offset;
      }
   }

   protected float IlllIlllllllIIlI1lI11I11lIll(float var1, float var2) {
      float var3 = this.lllI1l1lllIl1l1(var2);
      float var4 = this.lllIlIIIII1l(var2) - this.llI1I1l1III1III1l1();
      if (!(var4 >= var3)) {
         var4 = var3;
      }

      return !Float.isFinite(var1) ? var3 : Math.max(var3, Math.min(var1, var4));
   }

   protected float I1lIl1II11ll111l1lI1Il(float var1) {
      return Math.max(0.0F, this.I1IIIlll11l1llIl1ll(var1) - this.llI1I1l1III1III1l1());
   }

   private float ll1llII11l1lIIIlIll1I1() {
      return (this.llI1I1l1III1III1l1() - this.width) / 2.0F;
   }

   protected float l1l11I11l11l1Il11I1l() {
      return 1.0F;
   }

   @Generated
   public String getName() {
      return this.IlIl1ll1;
   }

   public boolean l1I1IIl111Il1l1l(double var1, double var3) {
      float var5 = this.llll1Il11Il1II11Ill1I1l1II();
      float var6 = this.lIl11lIIIlI1lI1llll();
      return var1 >= var5 && var1 <= var5 + this.llI1I1l1III1III1l1() && var3 >= var6 && var3 <= var6 + this.lIl1IlllI1I1l1I1l();
   }

   protected float IIIlI11l111Il1ll1I1l1I1lllll(float var1) {
      if (var1 > 0.0F) {
         return var1;
      } else if (this.IlIlI1II11lllIl1Il > 0.0F) {
         return this.IlIlI1II11lllIl1Il;
      } else {
         return GC != null && GC.getWindow() != null ? GC.getWindow().getScaledHeight() : var1;
      }
   }

   private Color II1Il11l111II11IIl(Color var1, int var2) {
      return switch (Interface.hr.lIIIlIII11I1l()) {
         case 1 -> var1.IllI1l1l1(var2 % 2 == 0 ? l1Il11I1IlI1lII11I11l : I1llII11I1, 0.65F);
         case 2, 4 -> var1.IllI1l1l1(Color.Sa, 0.55F);
         default -> var1;
      };
   }

   public void setEnabled(boolean var1) {
      this.II1lI1II1lI11II1l1I1I = var1;
   }

   public float lIl1lIIIll11I1l111IIl1I1I() {
      return this.III1Il1llIIIlIl11lIlI1;
   }

   void II1Il11l111II11IIl(float var1, boolean var2) {
      this.I111I11llIlIIlI = var1;
      this.lIlll1llIII = var2;
   }

   public float IllIIlllll1() {
      float var1 = this.hudElementScale.IlIIl1IIl1IlI1IIl1Il1() / 100.0F;
      return Float.isFinite(var1) ? Math.max(0.01F, var1) : 1.0F;
   }

   public boolean Illl1ll1III() {
      return !this.visibility.lI1IlIl1I11II111l11l(0) || this.hideInScreens.isEnabled();
   }

   protected float l1IIllIIII1I1lll1lIl1IIIl() {
      return (this.lIl1IlllI1I1l1I1l() - this.height) / 2.0F;
   }

   protected boolean I1l11I11IIIIl1I11l1llIIllII() {
      return Float.isFinite(this.ll1I1I11lI1Il) && Float.isFinite(this.I1lIlIlIl11llIIIIllI111111lll);
   }

   public void lI111l1II111l1I() {
      float var1 = this.CancellableEvent(this.Il1111l1llI11l);
      float var2 = this.IIIlI11l111Il1ll1I1l1I1lllll(this.IlIlI1II11lllIl1Il);
      if (!(var1 <= 0.0F) && !(var2 <= 0.0F)) {
         this.lIII11ll1lII11llllI = this.IIllllIIllIll;
         this.l11lll1IllIllIIlI11lllIIlII1 = this.lIlIlIIl1Illll1lI1llIIIl1lI1;
         this.lII1lI1111I1llI1l = this.IIIIIl1lI111lIIIl111l1;
         float var3 = this.II1Il11l111II11IIl(this.IIllllIIllIll, var1) + this.lIlIlIIl1Illll1lI1llIIIl1lI1;
         float var4 = this.l1I1IlllIlI(this.IIllllIIllIll, var2) + this.IIIIIl1lI111lIIIl111l1;
         this.x = this.IlllIlllllllIIlI1lI11I11lIll(var3 - this.ll1llII11l1lIIIlIll1I1(), var1) + this.ll1llII11l1lIIIlIll1I1();
         this.y = this.JsonFileUtils(var4 - this.l1IIllIIII1I1lll1lIl1IIIl(), var2) + this.l1IIllIIII1I1lll1lIl1IIIl();
         this.CloudManager(var1, var2);
         this.lIIll1llIll11I11Il(var1, var2);
      }
   }

   public float lIIll1llIll11I11Il(float var1) {
      return 0.0F;
   }

   protected void MojangApi(CustomDrawContext var1) {
      float var2 = 5.5F;
      float var3 = 6.0F;
      Color var4 = new Color(179, 145, 255, 255);
      var1.drawRoundedBorder(this.x, this.y, this.width, this.height, var2, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var3), var4);
   }

   @Generated
   public float getWidth() {
      return this.width;
   }

   public void NetRegionManager(float var1, float var2) {
      if (!(var2 <= 0.0F) && !(var1 <= 0.0F)) {
         if (!this.I1l11I11IIIIl1I11l1llIIllII()) {
            float var3 = this.Il1111l1llI11l > 0.0F ? this.Il1111l1llI11l : var1;
            float var4 = this.IlIlI1II11lllIl1Il > 0.0F ? this.IlIlI1II11lllIl1Il : var2;
            this.lIIll1llIll11I11Il(var3, var4);
         }

         this.Il1111l1llI11l = var1;
         this.IlIlI1II11lllIl1Il = var2;
         float var7;
         float var8;
         if (this.I1l11I11IIIIl1I11l1llIIllII()) {
            var7 = this.lllI1l1lllIl1l1(var1)
               + this.ll1I1I11lI1Il * this.I1IIIlll11l1llIl1ll(var1)
               - this.Il1I11Il11lII11II111IllI() * this.llI1I1l1III1III1l1();
            var8 = this.lI1ll11IlIl1II1lIlll1I(var2)
               + this.I1lIlIlIl11llIIIIllI111111lll * this.EmoteManager(var2)
               - this.l11llll1ll1() * this.lIl1IlllI1I1l1I1l();
         } else if (this.lIII11ll1lII11llllI != null) {
            float var5 = this.II1Il11l111II11IIl(this.lIII11ll1lII11llllI, var1) + this.l11lll1IllIllIIlI11lllIIlII1;
            float var6 = this.l1I1IlllIlI(this.lIII11ll1lII11llllI, var2) + this.lII1lI1111I1llI1l;
            var7 = var5 - this.ll1llII11l1lIIIlIll1I1();
            var8 = var6 - this.l1IIllIIII1I1lll1lIl1IIIl();
         } else {
            var7 = this.llll1Il11Il1II11Ill1I1l1II();
            var8 = this.lIl11lIIIlI1lI1llll();
         }

         this.x = this.IlllIlllllllIIlI1lI11I11lIll(var7, var1) + this.ll1llII11l1lIIIlIll1I1();
         this.y = this.JsonFileUtils(var8, var2) + this.l1IIllIIII1I1lll1lIl1IIIl();
      }
   }

   public JsonObject save() {
      if (!this.I1l11I11IIIIl1I11l1llIIllII()) {
         this.lIIll1llIll11I11Il(this.CancellableEvent(this.Il1111l1llI11l), this.IIIlI11l111Il1ll1I1l1I1lllll(this.IlIlI1II11lllIl1Il));
      }

      JsonObject var1 = new JsonObject();
      var1.addProperty("enable", this.II1lI1II1lI11II1l1I1I);
      var1.addProperty("enabled", this.II1lI1II1lI11II1l1I1I);
      var1.addProperty("x", this.x);
      var1.addProperty("y", this.y);
      var1.addProperty("width", this.width);
      var1.addProperty("height", this.height);
      var1.addProperty("windowWidth", this.Il1111l1llI11l);
      var1.addProperty("windowHeight", this.IlIlI1II11lllIl1Il);
      var1.addProperty("offsetX", this.l11lll1IllIllIIlI11lllIIlII1);
      var1.addProperty("offsetY", this.lII1lI1111I1llI1l);
      var1.addProperty("align", this.lIII11ll1lII11llllI.name());
      var1.addProperty("anchored", true);
      if (Float.isFinite(this.ll1I1I11lI1Il)) {
         var1.addProperty("relativeX", this.ll1I1I11lI1Il);
      }

      if (Float.isFinite(this.I1lIlIlIl11llIIIIllI111111lll)) {
         var1.addProperty("relativeY", this.I1lIlIlIl11llIIIIllI111111lll);
      }

      JsonObject var2 = new JsonObject();

      for (Setting var4 : this.getSettings()) {
         var4.safe(var2);
      }

      var1.add("Settings", var2);
      return var1;
   }

   void NetRegionManager(float var1, float var2, float var3, float var4) {
      if (Float.isFinite(var1) && Float.isFinite(var2)) {
         this.x = this.IlllIlllllllIIlI1lI11I11lIll(var1, var3) + this.ll1llII11l1lIIIlIll1I1();
         this.y = this.JsonFileUtils(var2, var4) + this.l1IIllIIII1I1lll1lIl1IIIl();
         this.Il1111l1llI11l = var3;
         this.IlIlI1II11lllIl1Il = var4;
         this.lIIll1llIll11I11Il(var3, var4);
      }
   }

   protected float I1I1lI1Illl1I1Il(float var1) {
      return this.lI1ll11IlIl1II1lIlll1I(var1) + this.EmoteManager(var1);
   }

   protected float lllI1l1lllIl1l1(float var1) {
      return Math.min(Interface.hr.lI1I1llII11llllllI1IIIIIl(), var1 / 4.0F);
   }

   private static float[] II1Il11l111II11IIl(long var0, int var2, float var3) {
      float var4 = (float)(var0 % 1000000L / 1000.0 * var3);
      float[] var5 = ll1IIlIIIIllII11l11I;
      Arrays.fill(var5, 0.0F);
      switch (var2) {
         case 1:
         case 2:
            float var16 = var4 * 0.5F - (float)Math.floor(var4 * 0.5F);
            float var20 = (float)Math.exp(-Math.pow((var16 - 0.25F) * 7.0F, 2.0));
            float var24 = (float)Math.exp(-Math.pow((var16 - 0.75F) * 7.0F, 2.0));
            var5[0] = var20;
            var5[2] = var20;
            var5[1] = var24;
            var5[3] = var24;
            return var5;
         case 3:
            float var15 = (float)(var4 * Math.PI % (Math.PI * 2));
            double[] var19 = Illll1IIlIII1l1Ill11IIl;

            for (int var23 = 0; var23 < 4; var23++) {
               double var27 = Math.abs(((var19[var23] - var15) % (Math.PI * 2) + (Math.PI * 3)) % (Math.PI * 2) - Math.PI);
               var5[var23] = (float)Math.exp(-var27 * var27 * 2.5);
            }

            return var5;
         case 4:
         case 7:
         case 8:
         case 9:
         case 10:
         default:
            float var14 = var4 % 4.0F;
            int var18 = (int)var14;
            float var22 = var14 - var18;
            int[] var26 = lI1lIIII1lI1lI;
            var5[var26[var18]] = (float)Math.sin(Math.PI * var22);
            var5[var26[(var18 + 1) % 4]] = (float)Math.sin(Math.PI * var22) * 0.25F * var22;
            return var5;
         case 5:
            float var13 = (float)Math.sin(var4 * 1.7F);
            float var17 = (float)Math.cos(var4 * 1.13F);
            float[] var21 = I111II1l1lII1IllI1ll11IllI;
            float[] var25 = l1Il11lIIIll1;

            for (int var10 = 0; var10 < 4; var10++) {
               float var11 = var13 - var21[var10];
               float var12 = var17 - var25[var10];
               var5[var10] = (float)Math.exp(-(var11 * var11 + var12 * var12) * 0.9F);
            }

            return var5;
         case 6:
            float var6 = (float)Math.sin(var4 * 0.6F) * 0.35F;
            float var7 = (float)Math.exp(-Math.pow((-1.0F - var6) * 1.6F, 2.0));
            float var8 = (float)Math.exp(-Math.pow((1.0F - var6) * 1.6F, 2.0));
            float var9 = 0.75F + 0.25F * (float)Math.sin(var4 * 3.0F);
            var5[0] = var7 * var9;
            var5[1] = var7 * var9;
            var5[2] = var8 * var9;
            var5[3] = var8 * var9;
            return var5;
         case 11:
            return var5;
      }
   }

   protected ll1lIl1II1IIl1l.II1Il11l111II11IIl l1I1IIl111Il1l1l(float var1, float var2, float var3, float var4) {
      return null;
   }

   public abstract void l1IIl11lI(CustomDrawContext var1);

   public void II1Il11l111II11IIl(org.zenith.utility.render.display.base.Animation var1) {
      float var2 = this.Ill1llI1IIl11I1();
      float var3 = this.opacity.IlIIl1IIl1IlI1IIl1Il1() / 100.0F * var2;
      if (this.IlII11IIl1Ill11I1Ill1ll()) {
         var3 = Math.max(var3, 0.35F);
      } else if (var3 <= 0.01F) {
         return;
      }

      float var4 = this.IllIIlllll1();
      float var5 = HudQueuedContext.getAlpha();
      HudQueuedContext.setAlpha(var3);

      try {
         this.II1Il11l111II11IIl(var1, var4);
      } finally {
         HudQueuedContext.setAlpha(var5);
      }
   }

   public void release() {
      if (this.IlIIllI11llIlI1IllI111IIlll111 != -1.0F) {
         this.x = this.IlIIllI11llIlI1IllI111IIlll111 + this.ll1llII11l1lIIIlIll1I1();
      }

      if (this.l1llI1lI1ll111I1II1II1I1l11l != -1.0F) {
         this.y = this.l1llI1lI1ll111I1II1II1I1l11l + this.l1IIllIIII1I1lll1lIl1IIIl();
      }

      float var1 = this.CancellableEvent(this.Il1111l1llI11l);
      float var2 = this.IIIlI11l111Il1ll1I1l1I1lllll(this.IlIlI1II11lllIl1Il);
      if (var1 > 0.0F && var2 > 0.0F) {
         this.update(var1, var2);
         this.CloudManager(var1, var2);
      }

      this.IlIIllI11llIlI1IllI111IIlll111 = -1.0F;
      this.l1llI1lI1ll111I1II1II1I1l11l = -1.0F;
      this.lIIll1llIll11I11Il(var1, var2);
   }

   protected void II1Il11l111II11IIl(CustomDrawContext var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = this.I111I11llIlIIlI;
      if (Interface.hr.IllIl1Il1l() || !(var7 <= 0.01F)) {
         if (!(var4 <= 0.0F) && !(var5 <= 0.0F)) {
            float var8 = Math.clamp(Math.max(var6, var7), 0.0F, 1.0F);
            if (!(var8 <= 0.01F)) {
               float var9 = var2 - 1.0F;
               float var10 = var3 - 1.0F;
               float var11 = var4 + 2.0F;
               float var12 = var5 + 2.0F;
               float var13 = Math.max(0.0F, Interface.IlIll1l111II1I()) + 1.0F;
               float var14 = Math.max(12.0F, var13 * 2.0F + 4.0F) + var7 * (this.lIlll1llIII ? 7.0F : 4.0F);
               var14 = Math.min(var14, Math.min(var11, var12) / 2.0F);
               float var15 = 1.2F + var7 * (this.lIlll1llIII ? 0.9F : 0.5F);
               if (!(var14 <= var13)) {
                  Color var16 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
                     .MojangApi()
                     .getCurrentStyle()
                     .getPrimaryColor()
                     .lI11lIl11Il11111llll();
                  Color var17 = Interface.hr.l11IIll1l1l1111IllllIlI();
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl var18 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var13);
                  float[] var19 = this.lIlIIlllIl11l111l1I1I11l();
                  float var20 = var9;
                  float var21 = var10;
                  float var22 = var9 + var11 - var14;
                  float var23 = var10 + var12 - var14;
                  float[] var24 = new float[]{var20, var22, var20, var22};
                  float[] var25 = new float[]{var21, var21, var23, var23};
                  var1.pushMatrix();
                  var1.getMatrices().translate(var2 + var4 / 2.0F, var3 + var5 / 2.0F);
                  var1.getMatrices().scale(var8, var8);
                  var1.getMatrices().translate(-(var2 + var4 / 2.0F), -(var3 + var5 / 2.0F));
                  Color var26 = var16.IllI1l1l1(Color.Sa, 0.8F * (1.0F - var7 * 0.75F));

                  for (int var27 = 0; var27 < 4; var27++) {
                     float var28 = var19[var27] * (1.0F - var7);
                     float var29 = 0.5F * (0.75F + 0.5F * var28) * var8;
                     var29 += (1.0F - var29) * var7 * 0.9F;
                     Color var30 = var26.IllI1l1l1(this.II1Il11l111II11IIl(var17, var27), var28 * 0.7F).I1lllIIlIlll(var29);
                     var1.drawRoundedCornerOnly(var24[var27], var25[var27], var14, var14, var15, var18, var30, var27);
                  }

                  var1.popMatrix();
               }
            }
         }
      }
   }

   protected boolean IlII11IIl1Ill11I1Ill1ll() {
      return GC.currentScreen instanceof ChatScreen || org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().isRenderHud();
   }

   protected float JsonFileUtils(float var1, float var2) {
      float var3 = this.lI1ll11IlIl1II1lIlll1I(var2);
      float var4 = this.I1I1lI1Illl1I1Il(var2) - this.lIl1IlllI1I1l1I1l();
      if (!(var4 >= var3)) {
         var4 = var3;
      }

      return !Float.isFinite(var1) ? var3 : Math.max(var3, Math.min(var1, var4));
   }

   public List<Setting> l1IllI1l11() {
      ArrayList var1 = new ArrayList<>(this.getSettings());
      var1.removeAll(this.llI1lIIIIl1IlIIIIlII1llIII1ll());
      return var1;
   }

   protected float lllIlIIIII1l(float var1) {
      return this.lllI1l1lllIl1l1(var1) + this.I1IIIlll11l1llIl1ll(var1);
   }

   protected String l1IIllIIII1I1lll1lIl1IIIl_R1() {
      return null;
   }

   private ll1lIl1II1IIl1l.II1Il11l111II11IIl lIIll1llIll11I11Il(float var1, float var2, float var3, float var4) {
      float var5 = this.lllI1l1lllIl1l1(var3);
      float var6 = this.lI1ll11IlIl1II1lIlll1I(var4);
      float var7 = this.I1IIIlll11l1llIl1ll(var3);
      float var8 = this.EmoteManager(var4);
      float var9 = var1 - this.ll1llII11l1lIIIlIll1I1();
      float var10 = var2 - this.l1IIllIIII1I1lll1lIl1IIIl();
      float var11 = var9 + this.llI1I1l1III1III1l1() / 2.0F;
      float var12 = var10 + this.lIl1IlllI1I1l1I1l() / 2.0F;
      boolean var13 = var11 < var5 + var7 / 3.0F;
      boolean var14 = var11 > var5 + var7 * 2.0F / 3.0F;
      boolean var15 = !var13 && !var14;
      boolean var16 = var12 < var6 + var8 / 3.0F;
      boolean var17 = var12 > var6 + var8 * 2.0F / 3.0F;
      boolean var18 = !var16 && !var17;
      if (var16) {
         if (var13) {
            return ll1lIl1II1IIl1l.II1Il11l111II11IIl.IIll1I111IlIIIIIl;
         } else {
            return var15 ? ll1lIl1II1IIl1l.II1Il11l111II11IIl.lllIIlI1IIII1l1I1l1llIl11I1I11 : ll1lIl1II1IIl1l.II1Il11l111II11IIl.lllll1111I11IIl1;
         }
      } else if (var18) {
         if (var13) {
            return ll1lIl1II1IIl1l.II1Il11l111II11IIl.l1IIIII1I1Il;
         } else {
            return var15 ? ll1lIl1II1IIl1l.II1Il11l111II11IIl.II11llII1Il111llIl11 : ll1lIl1II1IIl1l.II1Il11l111II11IIl.ll1IllI1l1llIlIlIllIII;
         }
      } else if (var13) {
         return ll1lIl1II1IIl1l.II1Il11l111II11IIl.IlI1III1;
      } else {
         return var15 ? ll1lIl1II1IIl1l.II1Il11l111II11IIl.ll111IllllII : ll1lIl1II1IIl1l.II1Il11l111II11IIl.l11I1II1lI1I;
      }
   }

   public void update(float var1, float var2) {
      if (!(var1 <= 0.0F) && !(var2 <= 0.0F)) {
         float var3 = this.IlllIlllllllIIlI1lI11I11lIll(this.llll1Il11Il1II11Ill1I1l1II(), var1);
         float var4 = this.JsonFileUtils(this.lIl11lIIIlI1lI1llll(), var2);
         this.x = var3 + this.ll1llII11l1lIIIlIll1I1();
         this.y = var4 + this.l1IIllIIII1I1lll1lIl1IIIl();
      }
   }

   private ll1lIl1II1IIl1l.l1I1IlllIlI II1Il11l111II11IIl(ll1lIl1II1IIl1l.l1I1IlllIlI var1, ll1lIl1II1IIl1l.l1I1IlllIlI var2, ll1lIl1II1IIl1l.l1I1IlllIlI var3) {
      if (var1.lI1ll11IIIl1111111Illl1 != -1.0F) {
         return var1;
      } else {
         return var2.lI1ll11IIIl1111111Illl1 != -1.0F ? var2 : var3;
      }
   }

   public ll1lIl1II1IIl1l(String var1, float var2, float var3, float var4, float var5, float var6, float var7, ll1lIl1II1IIl1l.II1Il11l111II11IIl var8) {
      this.IlIl1ll1 = var1;
      this.x = var2;
      this.y = var3;
      this.Il1111l1llI11l = var4;
      this.IlIlI1II11lllIl1Il = var5;
      this.l11lll1IllIllIIlI11lllIIlII1 = var6;
      this.lII1lI1111I1llI1l = var7;
      this.lIII11ll1lII11llllI = var8 != null ? var8 : ll1lIl1II1IIl1l.II1Il11l111II11IIl.IIll1I111IlIIIIIl;
      this.IIllllIIllIll = this.lIII11ll1lII11llllI;
      this.lIlIlIIl1Illll1lI1llIIIl1lI1 = var6;
      this.IIIIIl1lI111lIIIl111l1 = var7;
   }

   private float II1Il11l111II11IIl(ll1lIl1II1IIl1l.II1Il11l111II11IIl var1, float var2) {
      float var3 = this.lllI1l1lllIl1l1(var2);
      float var4 = this.lllIlIIIII1l(var2);
      float var5 = var3 + this.I1IIIlll11l1llIl1ll(var2) / 2.0F;
      float var6 = this.llI1I1l1III1III1l1();

      float var7 = switch (var1) {
         case IIll1I111IlIIIIIl, l1IIIII1I1Il, IlI1III1 -> var3;
         case lllIIlI1IIII1l1I1l1llIl11I1I11, II11llII1Il111llIl11, ll111IllllII -> var5 - var6 / 2.0F;
         case lllll1111I11IIl1, ll1IllI1l1llIlIlIllIII, l11I1II1lI1I -> var4 - var6;
      };
      return var7 + this.ll1llII11l1lIIIlIll1I1();
   }

   public float lIl1IlllI1I1l1I1l() {
      return this.height * this.IllIIlllll1();
   }

   protected float EmoteManager(float var1) {
      return Math.max(1.0F, var1 - this.lI1ll11IlIl1II1lIlll1I(var1) * 2.0F);
   }

   private float l11llll1ll1() {
      return switch (this.lIII11ll1lII11llllI) {
         case IIll1I111IlIIIIIl, lllIIlI1IIII1l1I1l1llIl11I1I11, lllll1111I11IIl1 -> 0.0F;
         case l1IIIII1I1Il, II11llII1Il111llIl11, ll1IllI1l1llIlIlIllIII -> 0.5F;
         case IlI1III1, ll111IllllII, l11I1II1lI1I -> 1.0F;
      };
   }

   protected void CloudManager(float var1, float var2) {
      if (!(var1 <= 0.0F) && !(var2 <= 0.0F)) {
         ll1lIl1II1IIl1l.II1Il11l111II11IIl var3 = this.lIIll1llIll11I11Il(this.getX(), this.getY(), var1, var2);
         float var4 = this.II1Il11l111II11IIl(var3, var1);
         float var5 = this.l1I1IlllIlI(var3, var2);
         this.lIII11ll1lII11llllI = var3;
         this.l11lll1IllIllIIlI11lllIIlII1 = this.getX() - var4;
         this.lII1lI1111I1llI1l = this.getY() - var5;
      }
   }

   protected net.minecraft.client.util.math.Vector2f I1lIIl1111lIIIl1II() {
      net.minecraft.client.util.math.Vector2f var1 = org.zenith.utility.render.display.base.I1lIIII1III1lIlIl1l.ll1l1II1ll1lI1Il(
         GC.getWindow().getScaleFactor()
      );
      float var2 = this.IllIIlllll1();
      float var3 = this.x + this.width / 2.0F;
      float var4 = this.y + this.height / 2.0F;
      float var5 = var3 + (var1.x() - var3) / var2;
      float var6 = var4 + (var1.y() - var4) / var2;
      return new net.minecraft.client.util.math.Vector2f(var5, var6);
   }

   protected boolean lIlI11Ill1IIlIIIIl111l1lIlI() {
      if (this.visibility.lI1IlIl1I11II111l11l(1) && !Interface.hr.I11IIlI111Il()) {
         return false;
      } else {
         return this.visibility.lI1IlIl1I11II111l11l(2) && Interface.hr.I11IIlI111Il()
            ? false
            : !this.hideInScreens.isEnabled() && !Interface.hr.I11Ill1llI1IlI11lI111ll11I1I()
               || GC.currentScreen == null
               || GC.currentScreen instanceof ChatScreen
               || org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().isRenderHud();
      }
   }

   protected float CancellableEvent(float var1) {
      if (var1 > 0.0F) {
         return var1;
      } else if (this.Il1111l1llI11l > 0.0F) {
         return this.Il1111l1llI11l;
      } else {
         return GC != null && GC.getWindow() != null ? GC.getWindow().getScaledWidth() : var1;
      }
   }

   public boolean II1IIII11lI11() {
      return this.lock.isEnabled();
   }

   void lllllll1II111IlII1(float var1) {
      this.III1Il1llIIIlIl11lIlI1 = var1;
   }

   protected void lIIll1llIll11I11Il(float var1, float var2) {
      if (!(var1 <= 0.0F) && !(var2 <= 0.0F)) {
         float var3 = this.I1IIIlll11l1llIl1ll(var1);
         float var4 = this.EmoteManager(var2);
         if (!(var3 <= 0.0F) && !(var4 <= 0.0F)) {
            float var5 = this.IlllIlllllllIIlI1lI11I11lIll(this.llll1Il11Il1II11Ill1I1l1II(), var1)
               + this.Il1I11Il11lII11II111IllI() * this.llI1I1l1III1III1l1();
            float var6 = this.JsonFileUtils(this.lIl11lIIIlI1lI1llll(), var2) + this.l11llll1ll1() * this.lIl1IlllI1I1l1I1l();
            float var7 = (var5 - this.lllI1l1lllIl1l1(var1)) / var3;
            float var8 = (var6 - this.lI1ll11IlIl1II1lIlll1I(var2)) / var4;
            if (Float.isFinite(var7) && Float.isFinite(var8)) {
               this.ll1I1I11lI1Il = Math.max(0.0F, Math.min(1.0F, var7));
               this.I1lIlIlIl11llIIIIllI111111lll = Math.max(0.0F, Math.min(1.0F, var8));
            }
         }
      }
   }

   @Generated
   public float getX() {
      return this.x;
   }

   public float llI1I1l1III1III1l1() {
      return this.width * this.IllIIlllll1();
   }

   public enum II1Il11l111II11IIl {
      IIll1I111IlIIIIIl,
      lllIIlI1IIII1l1I1l1llIl11I1I11,
      lllll1111I11IIl1,
      l1IIIII1I1Il,
      II11llII1Il111llIl11,
      ll1IllI1l1llIlIlIllIII,
      IlI1III1,
      ll111IllllII,
      l11I1II1lI1I;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   protected class l1I1IlllIlI {
      private float lI1ll11IIIl1111111Illl1;
      private float offset;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Generated
      public void l1lll1lllI1I11(float var1) {
         this.lI1ll11IIIl1111111Illl1 = var1;
      }

      @Generated
      public float I1111l1Illl1I111() {
         if (__avt == 23070) {
            return this.lI1ll11IIIl1111111Illl1;
         } else {
            throw new IllegalStateException();
         }
      }

      @Generated
      public void I11ll1111lIl11I(float var1) {
         this.offset = var1;
      }

      @Generated
      public float I1llIIIlIl1I1IIIl() {
         if (__avt == 23070) {
            return this.offset;
         } else {
            throw new IllegalStateException();
         }
      }

      public l1I1IlllIlI(float var2, float var3) {
         this.lI1ll11IIIl1111111Illl1 = var2;
         this.offset = var3;
      }
   }
}
