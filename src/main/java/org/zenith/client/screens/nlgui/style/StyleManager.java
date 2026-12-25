package org.zenith.client.screens.nlgui.style;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import org.zenith.Color;
import org.zenith.I1l11IIlIIIll1l1lI1II;
import org.zenith.l1lII1IIl1lllll1II11l11IIl;
import org.zenith.RenderScreenEvent;
import org.zenith.utility.render.display.base.lIIl11l111lIIl1ll;

public class StyleManager {
   private final List<ZenithStyle> styles = new ArrayList<>();
   private final I1l11IIlIIIll1l1lI1II colorCycleIcon;
   private ZenithStyle currentStyle;
   private static final int __avt = 23070;

   private List<ZenithStyle> createDefaultStyles() {
      ArrayList var1 = new ArrayList();
      var1.add(this.createDefaultStyle("Zenith", "#9AA8FF", "#D1BBFD", "#0B0B147A"));
      var1.add(this.createDefaultStyle("Amethyst", "#CF96FB", "#F5ADFA", "#0E08117A"));
      var1.add(this.createDefaultStyle("Synthwave", "#FF83D1", "#BFC1FC", "#1609127A"));
      var1.add(this.createDefaultStyle("Rosewood", "#F98EA3", "#F8B6A5", "#140A0C7A"));
      var1.add(this.createDefaultStyle("Ember", "#FF9151", "#FABB3C", "#130A067A"));
      var1.add(this.createDefaultStyle("Goldleaf", "#D1A917", "#CACC24", "#120F087A"));
      var1.add(this.createDefaultStyle("Toxic", "#7BC005", "#37E30C", "#0D12087A"));
      var1.add(this.createDefaultStyle("Verdant", "#19C770", "#31DEB5", "#08110D7A"));
      var1.add(this.createDefaultStyle("Lagoon", "#1FC0C0", "#50DBBB", "#0811117A"));
      var1.add(this.createDefaultStyle("Glacier", "#58B5F8", "#B0C5F9", "#0A10157A"));
      var1.add(this.createDefaultStyle("Graphite", "#A9ADBB", "#C5C4CF", "#0E0E117A"));
      var1.add(this.createPorcelainStyle());
      return var1;
   }

   @EventTarget
   public void onRenderScreen(RenderScreenEvent var1) {
      if (__avt == 23070) {
         this.colorCycleIcon.update();
      } else {
         throw new IllegalStateException();
      }
   }

   public lIIl11l111lIIl1ll getColorCycleIconGradient() {
      if (__avt == 23070) {
         ZenithStyle var1 = this.getCurrentStyle();
         return var1 == null
            ? lIIl11l111lIIl1ll.IIlIlll11I1III1IIlIl111111ll(Color.Sa)
            : this.colorCycleIcon.II1Il11l111II11IIl(var1.getPrimaryColor().lI11lIl11Il11111llll());
      } else {
         throw new IllegalStateException();
      }
   }

   public ZenithStyle getCurrentStyle() {
      if (this.currentStyle != null) {
         return this.currentStyle;
      } else {
         return this.styles.isEmpty() ? null : this.styles.getFirst();
      }
   }

   public JsonObject save() {
      JsonObject var1 = new JsonObject();
      JsonArray var2 = new JsonArray();

      for (ZenithStyle var4 : this.styles) {
         JsonObject var5 = new JsonObject();
         var4.safe(var5);
         var2.add(var5);
      }

      var1.add("array", var2);
      ZenithStyle var6 = this.getCurrentStyle();
      if (var6 != null) {
         var1.addProperty("select", var6.getName());
      }

      return var1;
   }

   public ZenithStyle getStyleByName(String var1) {
      if (var1 == null) {
         return null;
      }

      for (ZenithStyle var3 : this.styles) {
         if (var1.equals(var3.getName())) {
            return var3;
         }
      }

      return null;
   }

   public ZenithStyle gnlGye() {
      return null;
   }

   @Generated
   public List<ZenithStyle> getStyles() {
      return this.styles;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void load(JsonObject var1) {
      try {
         if (var1.has("select")) {
            this.currentStyle = this.getStyleByName(var1.get("select").getAsString());
         }

         if (var1.has("array")) {
            for (JsonElement var4 : var1.getAsJsonArray("array")) {
               if (var4.isJsonObject()) {
                  JsonObject var5 = var4.getAsJsonObject();
                  if (var5.has("name")) {
                     ZenithStyle var6 = this.getStyleByName(var5.get("name").getAsString());
                     if (var6 != null) {
                        var6.load(var5);
                     }
                  }
               }
            }
         }

         if (this.currentStyle == null && !this.styles.isEmpty()) {
            this.currentStyle = this.styles.getFirst();
         }
      } catch (Exception var7) {
      }
   }

   @Generated
   public void setCurrentStyle(ZenithStyle var1) {
      this.currentStyle = var1;
   }

   public Color getClientColor(int var1) {
      return l1lII1IIl1lllll1II11l11IIl.II1Il11l111II11IIl(
         4, var1, this.getCurrentStyle().getPrimaryColor().lI11lIl11Il11111llll(), this.getCurrentStyle().getSecondaryPrimaryColor().lI11lIl11Il11111llll()
      );
   }

   public StyleManager() {
      EventManager.register(this);
      this.colorCycleIcon = new I1l11IIlIIIll1l1lI1II(1700L);
      this.styles.addAll(this.createDefaultStyles());
      if (this.currentStyle == null && !this.styles.isEmpty()) {
         this.currentStyle = this.styles.getFirst();
      }
   }

   public lIIl11l111lIIl1ll getClientColor() {
      return lIIl11l111lIIl1ll.II1Il11l111II11IIl(this.getClientColor(0), this.getClientColor(90), this.getClientColor(180), this.getClientColor(270));
   }

   @Generated
   public I1l11IIlIIIll1l1lI1II getColorCycleIcon() {
      return this.colorCycleIcon;
   }

   private ZenithStyle createPorcelainStyle() {
      ZenithStyle var1 = new ZenithStyle("Porcelain");
      var1.getPrimaryColor().IllI1l1l1(new Color("#45618A"));
      var1.getSecondaryPrimaryColor().IllI1l1l1(new Color("#6E86A8"));
      var1.setDefaultsFromGuiStyle();
      var1.getGlowColor1().IllI1l1l1(new Color("#45618A3D"));
      var1.getGlowColor2().IllI1l1l1(new Color("#6E86A814"));
      var1.getLeftBackground().IllI1l1l1(new Color("#F4F6FAC4"));
      var1.getRightBackground().IllI1l1l1(new Color("#FAFBFDE0"));
      var1.getPanelLeftBackground().IllI1l1l1(new Color("#F4F6FAC4"));
      var1.getSurfaceEnableBackground().IllI1l1l1(new Color("#FFFFFF8F"));
      var1.getHeaderDisableBackground().IllI1l1l1(new Color("#E9EDF47A"));
      var1.getSurfaceDisableBackground().IllI1l1l1(new Color("#EDF1F76B"));
      var1.getFieldSurfaceBackground().IllI1l1l1(new Color("#1E293B0F"));
      var1.getFieldBorder().IllI1l1l1(new Color("#1E293B24"));
      var1.getDisableActiveBg().IllI1l1l1(new Color("#64748B2E"));
      var1.getHudBackground().IllI1l1l1(new Color("#E7ECF5D6"));
      var1.getHeaderHudBackground().IllI1l1l1(new Color("#D3DCE9D6"));
      var1.getTextEnable().IllI1l1l1(new Color("#1E293B"));
      var1.getTextSecondary().IllI1l1l1(new Color("#0F172AC4"));
      var1.getTextTertiary().IllI1l1l1(new Color("#33415594"));
      var1.getFriendColor().IllI1l1l1(new Color("#0E7A50"));
      var1.getGlareColor().IllI1l1l1(new Color("#1E293B1F"));
      var1.getHeartIcon().IllI1l1l1(new Color("#C93F58"));
      var1.getHeartActiveBg().IllI1l1l1(new Color("#C93F5829"));
      return var1;
   }

   public lIIl11l111lIIl1ll getGlowColor() {
      return lIIl11l111lIIl1ll.II1Il11l111II11IIl(this.getGlowColor(0), this.getGlowColor(90), this.getGlowColor(180), this.getGlowColor(270));
   }

   private ZenithStyle createDefaultStyle(String var1, String var2, String var3, String var4) {
      ZenithStyle var5 = new ZenithStyle(var1);
      var5.getPrimaryColor().IllI1l1l1(new Color(var2));
      var5.getSecondaryPrimaryColor().IllI1l1l1(new Color(var3));
      var5.setDefaultsFromGuiStyle(new Color(var4));
      return var5;
   }

   public Color getGlowColor(int var1) {
      return l1lII1IIl1lllll1II11l11IIl.II1Il11l111II11IIl(
         4, var1, this.getCurrentStyle().getGlowColor1().lI11lIl11Il11111llll(), this.getCurrentStyle().getGlowColor2().lI11lIl11Il11111llll()
      );
   }
}
