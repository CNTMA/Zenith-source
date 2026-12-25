package org.zenith;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;

public final class llIII11l1lllIl {
   private static final String uz = "net.caffeinemc.mods.sodium.client.gui.SodiumOptionsGUI";
   private static final String uA = "net.caffeinemc.mods.sodium.client.gui.options.Option";
   private static List<llIII11l1lllIl.II1Il11l111II11IIl> l1l1I1lII1II;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static ClickableWidget l1IIIIl1lII1IlIIIll1(Object var0) {
      String var1 = l11IllI1I11(var0);
      boolean var2 = (Boolean)II1Il11l111II11IIl(var0, "getValue");
      ButtonWidget[] var3 = new ButtonWidget[]{ButtonWidget.builder(l1lll11l1l(var1, ScreenTexts.onOrOff(var2)), var2x -> {
         boolean var3x = !(Boolean)II1Il11l111II11IIl(var0, "getValue");
         MojangApi(var0, var3x);
         var2x.setMessage(l1lll11l1l(var1, ScreenTexts.onOrOff(var3x)));
      }).build()};
      return var3[0];
   }

   public static ClickableWidget lI1IlIl1I11II111l11l(Object var0) {
      if (__avt == 23070) {
         try {
            Object var1 = II1Il11l111II11IIl(var0, "getControl");
            if (var1 == null) {
               return null;
            }

            String var2 = var1.getClass().getName();
            ClickableWidget var3;
            if (var2.endsWith("TickBoxControl")) {
               var3 = l1IIIIl1lII1IlIIIll1(var0);
            } else if (var2.endsWith("CyclingControl")) {
               var3 = l1IIl11lI(var0, var1);
            } else {
               if (!var2.endsWith("SliderControl") && !var2.endsWith("SliderControlExtended")) {
                  return null;
               }

               var3 = I1lIIII1III1lIlIl1l(var0, var1);
            }

            var3.active = (Boolean)II1Il11l111II11IIl(var0, "isAvailable");
            return var3;
         } catch (Throwable var4) {
            return null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static String l11IllI1I11(Object var0) {
      return ((Text)II1Il11l111II11IIl(var0, "getName")).getString();
   }

   private static Text l1lll11l1l(String var0, Text var1) {
      return Text.literal(var0 + ": ").append(var1);
   }

   private llIII11l1lllIl() {
   }

   private static ClickableWidget I1lIIII1III1lIlIl1l(final Object var0, Object var1) throws Exception {
      final int var2 = (Integer)l1I1IlllIlI(var1, "min");
      int var3 = (Integer)l1I1IlllIlI(var1, "max");
      final int var4 = (Integer)l1I1IlllIlI(var1, "interval");
      final Object var5 = l1I1IlllIlI(var1, "mode");
      final Method var6 = var5.getClass().getMethod("format", int.class);
      var6.setAccessible(true);
      final String var7 = l11IllI1I11(var0);
      final int var8 = (Integer)II1Il11l111II11IIl(var0, "getValue");
      final int var9 = Math.max(1, (var3 - var2) / var4);
      return new SliderWidget(0, 0, 150, 20, Text.empty(), (double)(var8 - var2) / (var3 - var2)) {
         private int Il1111l11l11I11lIIl1I11 = var8;
         private static final int __avt = 23070;

         {
            this.updateMessage();
         }

         public void onRelease(Click click) {
            llIII11l1lllIl.MojangApi(var0, this.Il1111l11l11I11lIIl1I11);
         }

         protected Runnable method_25346() {
            return null;
         }

         private static int __aetherealVaultGate() {
            return 23070;
         }

         protected void applyValue() {
            if (__avt == 23070) {
               this.Il1111l11l11I11lIIl1I11 = var2 + (int)Math.round(this.value * var9) * var4;
            } else {
               throw new IllegalStateException();
            }
         }

         protected void updateMessage() {
            if (__avt == 23070) {
               Object var1x;
               try {
                  var1x = (Text)var6.invoke(var5, this.Il1111l11l11I11lIIl1I11);
               } catch (Throwable var3x) {
                  var1x = Text.literal(String.valueOf(this.Il1111l11l11I11lIIl1I11));
               }

               this.setMessage(llIII11l1lllIl.l1lll11l1l(var7, (Text)var1x));
            } else {
               throw new IllegalStateException();
            }
         }
      };
   }

   private static Object l1I1IlllIlI(Object var0, String var1) throws Exception {
      Field var2 = var0.getClass().getDeclaredField(var1);
      var2.setAccessible(true);
      return var2.get(var0);
   }

   private static Object II1Il11l111II11IIl(Object var0, String var1) {
      try {
         Method var2 = II1Il11l111II11IIl(var0.getClass(), var1);
         var2.setAccessible(true);
         return var2.invoke(var0);
      } catch (Throwable var3) {
         return null;
      }
   }

   public static List<llIII11l1lllIl.II1Il11l111II11IIl> IIl11l11lllIllI() {
      if (__avt == 23070) {
         if (l1l1I1lII1II != null) {
            return l1l1I1lII1II;
         }

         MinecraftClient var0 = MinecraftClient.getInstance();
         if (var0 != null && var0.getWindow() != null) {
            try {
               Class var1 = Class.forName("net.caffeinemc.mods.sodium.client.gui.SodiumOptionsGUI");
               Constructor var2 = null;

               for (Constructor var6 : var1.getDeclaredConstructors()) {
                  if (var6.getParameterCount() == 1) {
                     var2 = var6;
                  }
               }

               if (var2 == null) {
                  return List.of();
               }

               var2.setAccessible(true);
               Object var12 = var2.newInstance((Screen)null);
               Field var13 = var1.getDeclaredField("pages");
               var13.setAccessible(true);
               ArrayList var14 = new ArrayList();

               for (Object var7 : (List)var13.get(var12)) {
                  String var8 = ((Text)II1Il11l111II11IIl(var7, "getName")).getString();
                  ArrayList var9 = new ArrayList((Collection)II1Il11l111II11IIl(var7, "getOptions"));
                  if (!var9.isEmpty()) {
                     var14.add(new llIII11l1lllIl.II1Il11l111II11IIl(var8, var9));
                  }
               }

               l1l1I1lII1II = List.copyOf(var14);
            } catch (ClassNotFoundException var10) {
               l1l1I1lII1II = List.of();
            } catch (Throwable var11) {
               System.err.println("[Sodium] could not read option pages: " + var11);
               l1l1I1lII1II = List.of();
            }

            return l1l1I1lII1II == null ? List.of() : l1l1I1lII1II;
         } else {
            return List.of();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static void MojangApi(Object var0, Object var1) {
      try {
         Class var2 = Class.forName("net.caffeinemc.mods.sodium.client.gui.options.Option");
         Method var3 = var2.getMethod("setValue", Object.class);
         var3.invoke(var0, var1);
         var2.getMethod("applyChanges").invoke(var0);
         Object var4 = II1Il11l111II11IIl(var0, "getStorage");
         if (var4 != null) {
            var4.getClass().getMethod("save").invoke(var4);
         }

         MinecraftClient var5 = MinecraftClient.getInstance();

         for (Object var7 : (Collection)II1Il11l111II11IIl(var0, "getFlags")) {
            switch (String.valueOf(var7)) {
               case "REQUIRES_RENDERER_RELOAD":
                  var5.worldRenderer.reload();
                  break;
               case "REQUIRES_RENDERER_UPDATE":
                  var5.worldRenderer.scheduleTerrainUpdate();
                  break;
               case "REQUIRES_ASSET_RELOAD":
                  var5.reloadResourcesConcurrently();
                  break;
               case "REQUIRES_VIDEOMODE_RELOAD":
                  var5.getWindow().applyFullscreenVideoMode();
            }
         }
      } catch (Throwable var10) {
      }
   }

   private static Text II1Il11l111II11IIl(Object var0, Object[] var1, Text[] var2) {
      Object var3 = II1Il11l111II11IIl(var0, "getValue");

      for (int var4 = 0; var4 < var1.length; var4++) {
         if (var1[var4] == var3) {
            if (var2 != null && var4 < var2.length && var2[var4] != null) {
               return var2[var4];
            }
            break;
         }
      }

      return Text.literal(String.valueOf(var3));
   }

   private static Method II1Il11l111II11IIl(Class<?> var0, String var1) throws NoSuchMethodException {
      for (Class var2 = var0; var2 != null; var2 = var2.getSuperclass()) {
         try {
            return var2.getDeclaredMethod(var1);
         } catch (NoSuchMethodException var4) {
         }
      }

      return var0.getMethod(var1);
   }

   private static ClickableWidget l1IIl11lI(Object var0, Object var1) throws Exception {
      String var2 = l11IllI1I11(var0);
      Object[] var3 = (Object[])l1I1IlllIlI(var1, "allowedValues");
      Text[] var4 = (Text[])l1I1IlllIlI(var1, "names");
      return ButtonWidget.builder(l1lll11l1l(var2, II1Il11l111II11IIl(var0, var3, var4)), var4x -> {
         Object var5 = II1Il11l111II11IIl(var0, "getValue");
         int var6 = 0;

         for (int var7 = 0; var7 < var3.length; var7++) {
            if (var3[var7] == var5) {
               var6 = var7;
            }
         }

         Object var8 = var3[(var6 + 1) % var3.length];
         MojangApi(var0, var8);
         var4x.setMessage(l1lll11l1l(var2, II1Il11l111II11IIl(var0, var3, var4)));
      }).build();
   }

   public static final class II1Il11l111II11IIl {
      private final String uJ;
      private final List<Object> uK;
      private static final int __avt = 23070;

      public String name() {
         return this.uJ;
      }

      public List<Object> I11IlIlIlIllI11lIIlll() {
         return this.uK;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.uJ, this.uK);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public II1Il11l111II11IIl(String var1, List<Object> var2) {
         this.uJ = var1;
         this.uK = var2;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "name=" + this.uJ + ", " + "options=" + this.uK + "]";
      }
   }
}
