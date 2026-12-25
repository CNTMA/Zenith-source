package org.zenith;

import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.Slot;
import org.joml.Vector2f;
import org.lwjgl.glfw.GLFW;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.misc.ClickAction;
import org.zenith.client.modules.impl.misc.ServerHelper;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class Il11llII1l1 extends ll1lIl1II1IIl1l {
   private static final float I11II11l1l1III11Ill1l1l1 = 16.0F;
   private static final float lI1lllIIlIll1Illl11l11I = 7.0F;
   private static final float lIll111IIlII11lII1 = 11.0F;
   private static final float l1lIII11IlIl1Il11l1IIl1 = 3.0F;
   private static final float II1l1llllI1 = 8.0F;
   private static final float lIlIIIl1l1 = 25.0F;
   private static final Vector2f ll1l1I1lll11lll11IIIIIll1 = new Vector2f(0.0F, 0.0F);
   private final Animation IlI1l1lIlII1IIl1 = new Animation(200L, 0.0F, Ill111IlI11l.ClientTickEvent);
   private final Animation ll111IllllI = new Animation(200L, 25.0F, Ill111IlI11l.l1IlI1lll);
   private final List<Il11llII1l1.II1Il11l111II11IIl> I1III11lIl1Illlll1llll = new ArrayList<>();
   private final Map<String, Vector2f> Ill1Il1IlIl11lII11I1I1l = new LinkedHashMap<>();
   private final Map<String, float[]> III1IIIlIlI1lIll11IlIl11lll = new LinkedHashMap<>();
   private String lIIIIIlI1IlI1lI1II11l11l1lI11;
   private float I1lI11lIl1II11II11;
   private float l1l111I1IIlIlIII1IlIllIlll;
   private static final int __avt = __aetherealVaultGate();

   private static boolean l1I1IlllIlI(KeybindSetting var0) {
      return var0 != null && var0.getKeyCode() != -1 && var0.isVisible();
   }

   private float l1I1lI1I11(List<Il11llII1l1.II1Il11l111II11IIl> var1) {
      float var2 = 16.0F;

      for (Il11llII1l1.II1Il11l111II11IIl var4 : var1) {
         var2 = Math.max(var2, this.II1Il11l111II11IIl(var4).y + 16.0F);
      }

      return var2;
   }

   public Il11llII1l1(String var1, float var2, float var3, float var4, float var5, float var6, float var7, ll1lIl1II1IIl1l.II1Il11l111II11IIl var8) {
      super(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, float var2, float var3, float var4, ZenithStyle var5) {
      if (__avt == 23070) {
         org.zenith.utility.render.display.base.II1Il11l111II11IIl var6 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
            Math.min(Interface.IlIll1l111II1I(), 8.0F)
         );
         var1.drawBlurHud(var2, var3, var4, 16.0F, 21.0F, var6, Color.Sa);
         var1.drawRoundedRect(var2, var3, var4, 16.0F, var6, var5.getHudBackground().lI11lIl11Il11111llll().I1lllIIlIlll(Interface.hr.Il11IIlIIIIllIl()));
         this.II1Il11l111II11IIl(var1, var2, var3, var4, 16.0F, this.IlI1l1lIlII1IIl1.I1IlII1l1l1lll());
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, Il11llII1l1.II1Il11l111II11IIl var2, float var3, float var4, Font var5, ZenithStyle var6) {
      try {
         float var7 = 0.6875F;
         var1.pushMatrix();
         var1.getMatrices().translate(var3, var4 + 2.5F);
         var1.getMatrices().scale(var7, var7);
         var1.drawItem(var2.lll1IIIlIl1lIllll11ll(), 0, 0);
         var1.drawItemBar(var2.lll1IIIlIl1lIllll11ll(), 0, 0);
         var1.drawCooldownProgress(var2.lll1IIIlIl1lIllll11ll(), 0, 0);
         var1.popMatrix();
         var1.drawText(var5, var2.l1llI1IIIIl1(), var3 + 11.0F + 3.0F, var4 + (16.0F - var5.height()) / 2.0F, var6.getTextEnable().lI11lIl11Il11111llll());
      } catch (Exception var8) {
         var8.printStackTrace();
      }
   }

   @Override
   protected float l1l11I11l11l1Il11I1l() {
      return this.IlI1l1lIlII1IIl1.I1IlII1l1l1lll();
   }

   private void II1Il11l111II11IIl(List<Il11llII1l1.II1Il11l111II11IIl> var1, float var2, boolean var3) {
      if (this.lIIIIIlI1IlI1lI1II11l11l1lI11 != null) {
         boolean var4 = GC.getWindow() != null && GLFW.glfwGetMouseButton(GC.getWindow().getHandle(), 0) == 1;
         boolean var5 = var1.stream().anyMatch(var1x -> var1x.l1111IlIlIII1ll1I().equals(this.lIIIIIlI1IlI1lI1II11l11l1lI11));
         if (var3 && var4 && var5) {
            net.minecraft.client.util.math.Vector2f var6 = org.zenith.utility.render.display.base.I1lIIII1III1lIlIl1l.ll1l1II1ll1lI1Il(
               Interface.hr.l1111IIll11l1l()
            );
            float var7 = Math.max(0.0F, var6.x() - this.I1lI11lIl1II11II11 - 7.0F - this.x);
            float var8 = Math.max(0.0F, var6.y() - this.l1l111I1IIlIlIII1IlIllIlll - this.y);
            if (var8 < 12.0F && var7 < Math.max(var2, 25.0F)) {
               this.Ill1Il1IlIl11lII11I1I1l.remove(this.lIIIIIlI1IlI1lI1II11l11l1lI11);
            } else {
               this.Ill1Il1IlIl11lII11I1I1l.put(this.lIIIIIlI1IlI1lI1II11l11l1lI11, new Vector2f(var7, var8));
            }
         } else {
            this.lIIIIIlI1IlI1lI1II11l11l1lI11 = null;
         }
      }
   }

   @Override
   public JsonObject save() {
      JsonObject var1 = super.save();
      if (!this.Ill1Il1IlIl11lII11I1I1l.isEmpty()) {
         JsonObject var2 = new JsonObject();
         this.Ill1Il1IlIl11lII11I1I1l.forEach((var1x, var2x) -> {
            JsonObject var3 = new JsonObject();
            var3.addProperty("x", var2x.x());
            var3.addProperty("y", var2x.y());
            var2.add(var1x, var3);
         });
         var1.add("detached", var2);
      }

      return var1;
   }

   @Override
   public void load(JsonObject var1) {
      super.load(var1);
      this.Ill1Il1IlIl11lII11I1I1l.clear();
      if (var1.has("detached") && var1.get("detached").isJsonObject()) {
         JsonObject var2 = var1.getAsJsonObject("detached");

         for (String var4 : var2.keySet()) {
            if (var2.get(var4).isJsonObject()) {
               JsonObject var5 = var2.getAsJsonObject(var4);
               this.Ill1Il1IlIl11lII11I1I1l
                  .put(var4, new Vector2f(var5.has("x") ? var5.get("x").getAsFloat() : 0.0F, var5.has("y") ? var5.get("y").getAsFloat() : 0.0F));
            }
         }
      }
   }

   @Override
   public void l1IIl11lI(CustomDrawContext var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      ZenithStyle var2 = II1l11Il1IIlIlIIl.style();
      Font var3 = Fonts.NEW_SEMIBOLD.getFont(5.0F);
      boolean var4 = this.IlII11IIl1Ill11I1Ill1ll();
      List var5 = this.l1lI11lIIII();
      boolean var6 = var4 || !var5.isEmpty();
      if (var6) {
         this.I1III11lIl1Illlll1llll.clear();
         this.I1III11lIl1Illlll1llll.addAll(var5);
      } else {
         var5 = this.I1III11lIl1Illlll1llll;
      }

      ArrayList var7 = new ArrayList();
      ArrayList var8 = new ArrayList();

      for (Il11llII1l1.II1Il11l111II11IIl var10 : var5) {
         (this.Ill1Il1IlIl11lII11I1I1l.containsKey(var10.l1111IlIlIII1ll1I()) ? var8 : var7).add(var10);
      }

      float var18 = this.II1Il11l111II11IIl(var7, var3);
      this.II1Il11l111II11IIl(var5, var18, var4);
      this.width = this.ll111IllllI.II1Il11l111II11IIl(this.II1Il11l111II11IIl(var8, var3, var18));
      this.height = this.l1I1lI1I11(var8);
      this.IlI1l1lIlII1IIl1.II1Il11l111II11IIl(var6);
      if (this.IlI1l1lIlII1IIl1.I1IlII1l1l1lll() <= 0.01F) {
         this.I1III11lIl1Illlll1llll.clear();
      } else {
         float var19 = this.getX();
         float var11 = this.getY();
         var1.pushMatrix();
         II1l11Il1IIlIlIIl.l1I1IlllIlI(var1, var19 + this.width / 2.0F, var11 + this.height / 2.0F, this.IlI1l1lIlII1IIl1.I1IlII1l1l1lll());
         this.III1IIIlIlI1lIll11IlIl11lll.clear();
         if (!var7.isEmpty()) {
            this.II1Il11l111II11IIl(var1, var19, var11, var18, var2);
            float var12 = var19 + 7.0F;

            for (Il11llII1l1.II1Il11l111II11IIl var14 : var7) {
               float var15 = this.II1Il11l111II11IIl(var14, var3);
               this.II1Il11l111II11IIl(var1, var14, var12, var11, var3, var2);
               this.III1IIIlIlI1lIll11IlIl11lll.put(var14.l1111IlIlIII1ll1I(), new float[]{var12, var11, var15});
               var12 += var15 + 8.0F;
            }
         }

         for (Il11llII1l1.II1Il11l111II11IIl var21 : var8) {
            Vector2f var22 = this.II1Il11l111II11IIl(var21);
            float var23 = this.II1Il11l111II11IIl(var21, var3);
            float var16 = var19 + var22.x();
            float var17 = var11 + var22.y();
            this.II1Il11l111II11IIl(var1, var16, var17, 14.0F + var23, var2);
            this.II1Il11l111II11IIl(var1, var21, var16 + 7.0F, var17, var3, var2);
            this.III1IIIlIlI1lIll11IlIl11lll.put(var21.l1111IlIlIII1ll1I(), new float[]{var16 + 7.0F, var17, var23});
         }

         var1.popMatrix();
      }
   }

   private float II1Il11l111II11IIl(Il11llII1l1.II1Il11l111II11IIl var1, Font var2) {
      return 14.0F + var2.width(var1.l1llI1IIIIl1());
   }

   @Override
   protected void I1lIIII1III1lIlIl1l(CustomDrawContext var1) {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private List<Il11llII1l1.II1Il11l111II11IIl> l1lI11lIIII() {
      ArrayList var1 = new ArrayList();
      if (GC != null && GC.player != null) {
         ServerHelper var2 = ServerHelper.lIIl1l11IllIll1l11lI1ll1II;
         if (l1I1IlllIlI(var2.IIIllllllll11lIllll1III1lIIl())) {
            II1Il11l111II11IIl(var1, var2.IIIllllllll11lIllll1III1lIIl(), var2.I1l1111IlllI());
         }

         for (ServerHelper.l1I1IlllIlI var4 : var2.l11l11Ill1l11Il()) {
            if (l1I1IlllIlI(var4.lIIl1Il11111lIlI1I1lll1l11ll1())) {
               II1Il11l111II11IIl(var1, var4.lIIl1Il11111lIlI1I1lll1l11ll1(), var4.Ill1llII11111());
            }
         }

         ClickAction var6 = ClickAction.lII11llIlllIIlI1Il1Ill1;
         if (l1I1IlllIlI(var6.l1IllIIl1IlI11Il1lI())) {
            II1Il11l111II11IIl(var1, var6.l1IllIIl1IlI11Il1lI(), l1lII1IllIII.l11IllI1I11(Items.EXPERIENCE_BOTTLE));
         }

         for (ClickAction.II1Il11l111II11IIl var5 : var6.l11l11Ill1l11Il()) {
            if (l1I1IlllIlI(var5.lIIl1Il11111lIlI1I1lll1l11ll1())) {
               II1Il11l111II11IIl(var1, var5.lIIl1Il11111lIlI1I1lll1l11ll1(), l1lII1IllIII.l11IllI1I11(var5.l1llIlII1llI1l1llllll1llII1l1()));
            }
         }

         return var1;
      } else {
         return var1;
      }
   }

   private Vector2f II1Il11l111II11IIl(Il11llII1l1.II1Il11l111II11IIl var1) {
      return this.Ill1Il1IlIl11lII11I1I1l.getOrDefault(var1.l1111IlIlIII1ll1I(), ll1l1I1lll11lll11IIIIIll1);
   }

   private float II1Il11l111II11IIl(List<Il11llII1l1.II1Il11l111II11IIl> var1, Font var2, float var3) {
      float var4 = Math.max(25.0F, var3);

      for (Il11llII1l1.II1Il11l111II11IIl var6 : var1) {
         var4 = Math.max(var4, this.II1Il11l111II11IIl(var6).x + 14.0F + this.II1Il11l111II11IIl(var6, var2));
      }

      return var4;
   }

   private static void II1Il11l111II11IIl(List<Il11llII1l1.II1Il11l111II11IIl> var0, KeybindSetting var1, Slot var2) {
      if (var2 != null) {
         ItemStack var3 = var2.getStack().copy();
         if (!var3.isEmpty()) {
            var0.add(new Il11llII1l1.II1Il11l111II11IIl(var1.getName(), I1llIl11Il.IIlI1I11II1l1l11Il(var1.getKeyCode()), var3));
         }
      }
   }

   @Override
   public boolean l1I1IlllIlI(IllIl11l111Il11IlI1Il var1) {
      if (this.IlII11IIl1Ill11I1Ill1ll() && var1.l11I1I11I1() == 0 && var1.I1IlllII1ll1() == 1) {
         net.minecraft.client.util.math.Vector2f var2 = org.zenith.utility.render.display.base.I1lIIII1III1lIlIl1l.ll1l1II1ll1lI1Il(
            Interface.hr.l1111IIll11l1l()
         );

         for (Entry var4 : this.III1IIIlIlI1lIll11IlIl11lll.entrySet()) {
            float[] var5 = (float[])var4.getValue();
            if (org.zenith.utility.render.display.base.I1lIIII1III1lIlIl1l.l1I1IlllIlI(var5[0], var5[1], var5[2], 16.0, var2.x(), var2.y())) {
               this.lIIIIIlI1IlI1lI1II11l11l1lI11 = (String)var4.getKey();
               this.I1lI11lIl1II11II11 = var2.x() - var5[0];
               this.l1l111I1IIlIlIII1IlIllIlll = var2.y() - var5[1];
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private float II1Il11l111II11IIl(List<Il11llII1l1.II1Il11l111II11IIl> var1, Font var2) {
      if (var1.isEmpty()) {
         return 0.0F;
      }

      float var3 = 0.0F;

      for (Il11llII1l1.II1Il11l111II11IIl var5 : var1) {
         var3 += this.II1Il11l111II11IIl(var5, var2) + 8.0F;
      }

      return 14.0F + var3 - 8.0F;
   }

   public static final class II1Il11l111II11IIl {
      private final String ll1l1I11l1l1I;
      private final String l11ll1111I1111lIll11II11lI;
      private final ItemStack l1II1lIII111IlllI;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "displayName=" + this.ll1l1I11l1l1I + ", " + "keyName=" + this.l11ll1111I1111lIll11II11lI + ", " + "stack=" + this.l1II1lIII111IlllI + "]";
      }

      public String l1111IlIlIII1ll1I() {
         return this.ll1l1I11l1l1I;
      }

      public ItemStack lll1IIIlIl1lIllll11ll() {
         return this.l1II1lIII111IlllI;
      }

      private II1Il11l111II11IIl(String var1, String var2, ItemStack var3) {
         this.ll1l1I11l1l1I = var1;
         this.l11ll1111I1111lIll11II11lI = var2;
         this.l1II1lIII111IlllI = var3;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String l1llI1IIIIl1() {
         return this.l11ll1111I1111lIll11II11lI;
      }

      private ItemStack toString_R1() {
         return null;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.ll1l1I11l1l1I, this.l11ll1111I1111lIll11II11lI, this.l1II1lIII111IlllI);
      }
   }
}
