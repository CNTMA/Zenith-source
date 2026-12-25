package org.zenith.client.screens.chestlabel;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.util.math.Vector2f;
import org.zenith.Color;
import org.zenith.Il111IlI1lI1I1IIIl11lll11l1I;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.TextBox;
import org.zenith.Globals;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.player.ChestSorter;
import org.zenith.client.modules.impl.player.l1lll11l1l;
import org.zenith.client.modules.impl.render.ChestLabels;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.elements.BlockPicker;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.II1Il11l111II11IIl;
import org.zenith.utility.render.display.base.MojangApi;

public final class KitEditorPanel implements Globals {
   public static final KitEditorPanel INSTANCE = new KitEditorPanel();
   public static final float WIDTH = 196.0F;
   private static final float PAD = GuiStyle.PADDING.intValue() * 2.0F;
   private static final float ROW = 13.0F;
   private final Animation visible = new Animation(180L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final List<KitEditorPanel.Button> buttons = new ArrayList<>();
   private boolean open;
   private String kit;
   private Il111IlI1lI1I1IIIl11lll11l1I items;
   private BlockPicker picker;
   private int itemsVersion;
   private TextBox nameBox;
   private MojangApi nameBounds;
   private MojangApi panelBounds;
   private float scroll;
   private float maxScroll;
   private static final int NORMAL = 0;
   private static final int DANGER = 1;
   private static final int __avt = __aetherealVaultGate();

   public void onMouseReleased() {
      if (this.picker != null) {
         this.picker.onMouseReleased();
      }
   }

   private KitEditorPanel() {
   }

   public boolean onMouseScrolled(double var1, double var3, double var5) {
      if (!this.open || this.panelBounds == null || !this.panelBounds.contains(var1, var3)) {
         return false;
      }

      if (this.picker != null && this.picker.mouseScrolled(var1, var3, var5)) {
         return true;
      }

      this.scroll = Math.max(0.0F, Math.min(this.maxScroll, this.scroll - (float)var5 * 18.0F));
      return true;
   }

   private void closeButton(
      org.zenith.utility.render.display.base.Animation var1,
      ZenithStyle var2,
      int var3,
      int var4,
      float var5,
      float var6,
      float var7,
      float var8
   ) {
      MojangApi var9 = new MojangApi(var5, var6, var7, var7);
      boolean var10 = var9.contains(var3, var4);
      float var11 = var7 * 0.55F;
      MenuGlyph.CLOSE
         .svg()
         .draw(
            var1,
            var5 + (var7 - var11) / 2.0F,
            var6 + (var7 - var11) / 2.0F,
            var11,
            (var10 ? var2.getTextEnable() : var2.getTextTertiary()).lI11lIl11Il11111llll().I1lllIIlIlll(var8)
         );
      this.buttons.add(new KitEditorPanel.Button(var9, this::close));
   }

   private void ensureName() {
      if (this.nameBox == null) {
         this.nameBox = new TextBox(new Vector2f(0.0F, 0.0F), Fonts.NEW_MEDIUM.getFont(5.01F), "", 0.0F);
         this.nameBox.II1Il11l111II11IIl(TextBox.II1Il11l111II11IIl.Ri);
         this.nameBox.setMaxLength(32);
      }
   }

   public boolean charTyped(char var1, int var2) {
      if (!this.open) {
         return false;
      } else if (this.nameBox != null && this.nameBox.isSelected()) {
         this.nameBox.charTyped(var1, var2);
         return true;
      } else {
         return this.picker != null && this.picker.charTyped(var1, var2);
      }
   }

   public boolean isOpen() {
      if (__avt == 23070) {
         return this.open;
      } else {
         throw new IllegalStateException();
      }
   }

   public void close() {
      this.commitName();
      if (this.picker != null) {
         this.picker.close();
      }

      if (this.nameBox != null) {
         this.nameBox.I1lIl1II11ll111l1lI1Il(false);
      }

      this.open = false;
      this.panelBounds = null;
   }

   private void newKit() {
      String var1 = l1lll11l1l.l11Il1Il1IIl("Кит", null);
      l1lll11l1l.II1Il11l111II11IIl(null, new l1lll11l1l.II1Il11l111II11IIl(var1, List.of()));
      ChestSorter.I111I1Ill1I1I1l11l11I11I1111Il.I11Il1lI11l1IlllIllIl1IIl();
      this.select(var1);
   }

   public boolean onMouseDragged(double var1) {
      return this.open && this.picker != null && this.picker.onMouseDragged(var1);
   }

   private void pick(ChestLabels.l1I1IlllIlI var1) {
      this.commitName();
      l1lll11l1l.II1Il11l111II11IIl var2 = l1lll11l1l.IIII1IlIlI1l1l1lIllI1lIlIII(this.kit);
      if (var2 != null) {
         if (var1 == ChestLabels.l1I1IlllIlI.bm && !var2.Il11lI1IIII1Il11I1II1l111()) {
            l1lll11l1l.II1Il11l111II11IIl(this.kit, var2.II1Il11l111II11IIl(true, var2.lIll1lllllII1lll1IIllIl1ll11()));
            ChestSorter.I111I1Ill1I1I1l11l11I11I1111Il.I11Il1lI11l1IlllIllIl1IIl();
         }

         ChestLabels.aR.II1Il11l111II11IIl(this.kit, var1);
      }
   }

   public boolean keyPressed(int var1, int var2, int var3) {
      if (!this.open) {
         return false;
      }

      if (this.nameBox != null && this.nameBox.isSelected()) {
         if (var1 != 257 && var1 != 335) {
            this.nameBox.keyPressed(var1, var2, var3);
            return true;
         } else {
            this.nameBox.I1lIl1II11ll111l1lI1Il(false);
            this.commitName();
            return true;
         }
      } else {
         return this.picker != null && this.picker.keyPressed(var1, var2, var3);
      }
   }

   private void button(
      org.zenith.utility.render.display.base.Animation var1,
      Font var2,
      ZenithStyle var3,
      int var4,
      int var5,
      float var6,
      float var7,
      float var8,
      float var9,
      String var10,
      int var11,
      boolean var12,
      Runnable var13,
      float var14
   ) {
      MojangApi var15 = new MojangApi(var6, var7, var8, var9);
      boolean var16 = var15.contains(var4, var5);
      Color var17 = var3.getPrimaryColor().lI11lIl11Il11111llll();
      Color var18 = var3.getTextEnable().lI11lIl11Il11111llll();
      II1Il11l111II11IIl var19 = II1Il11l111II11IIl.RenderScreenEvent(2.5F);
      var1.drawRoundedRect(
         var6,
         var7,
         var8,
         var9,
         var19,
         var3.getFieldSurfaceBackground()
            .lI11lIl11Il11111llll()
            .I1lllIIlIlll(2.5F)
            .IllI1l1l1(var18.CosmeticsCatalog(0.07F), var16 ? 1.0F : 0.0F)
            .I1lllIIlIlll(var14)
      );
      if (var12) {
         var1.drawRoundedRect(var6, var7, var8, var9, var19, var17.CosmeticsCatalog(0.16F * var14));
         var1.drawRoundedBorder(var6, var7, var8, var9, 0.35F, var19, var17.CosmeticsCatalog(0.6F * var14));
      } else {
         var1.drawRoundedBorder(
            var6,
            var7,
            var8,
            var9,
            0.35F,
            var19,
            var16 ? var18.CosmeticsCatalog(0.2F * var14) : var3.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(4.0F * var14)
         );
      }

      Color var20 = var12
         ? var18
         : (var11 == 1 && var16 ? new Color(239, 120, 120) : (var16 ? var18 : var3.getTextSecondary().lI11lIl11Il11111llll()));
      float var21 = var2.width(var10);
      var1.drawText(var2, var10, var6 + (var8 - var21) / 2.0F, var7 + (var9 - var2.height()) / 2.0F, var20.I1lllIIlIlll(var14));
      this.buttons.add(new KitEditorPanel.Button(var15, var13));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void setPicked(boolean var1) {
      l1lll11l1l.II1Il11l111II11IIl var2 = l1lll11l1l.IIII1IlIlI1l1l1lIllI1lIlIII(this.kit);
      if (var2 != null && var2.Il11lI1IIII1Il11I1II1l111() != var1) {
         l1lll11l1l.II1Il11l111II11IIl(this.kit, var2.II1Il11l111II11IIl(var1, var2.lIll1lllllII1lll1IIllIl1ll11()));
         ChestSorter.I111I1Ill1I1I1l11l11I11I1111Il.I11Il1lI11l1IlllIllIl1IIl();
      }
   }

   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (this.open && this.panelBounds != null && this.panelBounds.contains(var1, var3)) {
         if (this.nameBounds != null && this.nameBounds.contains(var1, var3) && this.nameBox != null) {
            this.nameBox.onMouseClicked(var1, var3, var5);
            this.nameBox.I1lIl1II11ll111l1lI1Il(true);
            return true;
         }

         if (this.nameBox != null && this.nameBox.isSelected()) {
            this.nameBox.I1lIl1II11ll111l1lI1Il(false);
            this.commitName();
         }

         for (KitEditorPanel.Button var7 : List.copyOf(this.buttons)) {
            if (var7.rect().contains(var1, var3)) {
               var7.action().run();
               org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
               return true;
            }
         }

         return this.picker != null && this.picker.onMouseClicked(var1, var3, var5) ? true : true;
      } else {
         if (this.nameBox != null && this.nameBox.isSelected()) {
            this.nameBox.I1lIl1II11ll111l1lI1Il(false);
            this.commitName();
         }

         return false;
      }
   }

   public void render(
      org.zenith.utility.render.display.base.Animation var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8
   ) {
      ZenithStyle var9 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      this.visible.II1Il11l111II11IIl(this.open ? 1.0F : 0.0F);
      float var10 = var8 * this.visible.I1IlII1l1l1lll();
      this.buttons.clear();
      if (var9 != null && !(var10 <= 0.01F)) {
         this.syncItems();
         this.panelBounds = this.open ? new MojangApi(var4, var5, var6, var7) : null;
         Font var11 = Fonts.NEW_MEDIUM.getFont(6.0F);
         Font var12 = Fonts.NEW_MEDIUM.getFont(5.0F);
         Font var13 = Fonts.NEW_REGULAR.getFont(4.4F);
         Color var14 = var9.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var10);
         Color var15 = var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var10);
         Color var16 = var9.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var10);
         Color var17 = var9.getPrimaryColor().lI11lIl11Il11111llll();
         float var18 = var4 + PAD;
         float var19 = var6 - PAD * 2.0F;
         var1.drawText(var11, "Киты", var18, var5 + PAD, var14);
         var1.drawText(var13, "что брать, откуда и куда класть", var18, var5 + PAD + var11.height() + 2.0F, var15);
         this.closeButton(var1, var9, var2, var3, var4 + var6 - PAD - 9.0F, var5 + PAD - 1.0F, 9.0F, var10);
         float var20 = var5 + PAD + var11.height() + var13.height() + 8.0F;
         float var21 = var5 + var7 - PAD;
         var1.enableScissor(var4, var20, var4 + var6, var21);
         float var22 = var20 - this.scroll;

         try {
            float var23 = var18;

            for (l1lll11l1l.II1Il11l111II11IIl var25 : l1lll11l1l.all()) {
               String var26 = var25.name();
               float var27 = var13.width(var26) + 10.0F;
               if (var23 + var27 > var18 + var19 && var23 > var18) {
                  var23 = var18;
                  var22 += 15.0F;
               }

               String var28 = var25.name();
               this.button(
                  var1,
                  var13,
                  var9,
                  var2,
                  var3,
                  var23,
                  var22,
                  var27,
                  13.0F,
                  var26,
                  0,
                  var25.name().equalsIgnoreCase(this.kit == null ? "" : this.kit),
                  () -> this.select(var28),
                  var10
               );
               var23 += var27 + 3.0F;
            }

            float var48 = var13.width("+ Новый кит") + 10.0F;
            if (var23 + var48 > var18 + var19 && var23 > var18) {
               var23 = var18;
               var22 += 15.0F;
            }

            this.button(var1, var13, var9, var2, var3, var23, var22, var48, 13.0F, "+ Новый кит", 0, false, this::newKit, var10);
            var22 += 21.0F;
            l1lll11l1l.II1Il11l111II11IIl var49 = this.kit == null ? null : l1lll11l1l.IIII1IlIlI1l1l1lIllI1lIlIII(this.kit);
            if (var49 == null) {
               var1.drawText(var13, var13.clip("Открой кит или создай новый.", var19), var18, var22, var15);
               var22 += var13.height() + 3.0F;
               var1.drawText(var13, var13.clip("Быстрая разметка в мире: Tab + ЛКМ по сундуку —", var19), var18, var22, var15);
               var22 += var13.height() + 2.0F;
               var1.drawText(var13, var13.clip("«Откуда» → «Куда» (сюда всё) → снять.", var19), var18, var22, var15);
               var22 += var13.height() + 4.0F;
            } else {
               var1.drawText(var13, "Имя — им подписываются сундуки «куда»", var18, var22, var15);
               var22 += var13.height() + 2.0F;
               this.nameBounds = new MojangApi(var18, var22, var19, 13.0F);
               var1.drawRoundedRect(
                  var18,
                  var22,
                  var19,
                  13.0F,
                  II1Il11l111II11IIl.RenderScreenEvent(2.5F),
                  var9.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var10 * 2.5F)
               );
               var1.drawRoundedBorder(
                  var18,
                  var22,
                  var19,
                  13.0F,
                  0.1F,
                  II1Il11l111II11IIl.RenderScreenEvent(2.5F),
                  (this.nameBox.isSelected() ? var17 : var9.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(4.0F)).I1lllIIlIlll(var10)
               );
               this.nameBox.setWidth(var19 - 8.0F);
               this.nameBox.II1Il11l111II11IIl(var1, var18 + 4.0F, var22 + (13.0F - Fonts.NEW_MEDIUM.getFont(5.01F).height()) / 2.0F, var14, var15);
               var22 += 19.0F;
               int var50 = ChestLabels.aR.IllI1l1l1(var49).size();
               var1.drawText(var12, "Откуда", var18, var22, var16);
               var22 += var12.height() + 3.0F;
               float var51 = (var19 - 3.0F) / 2.0F;
               this.button(
                  var1,
                  var13,
                  var9,
                  var2,
                  var3,
                  var18,
                  var22,
                  var51,
                  13.0F,
                  "Отовсюду",
                  0,
                  !var49.Il11lI1IIII1Il11I1II1l111(),
                  () -> this.setPicked(false),
                  var10
               );
               this.button(
                  var1,
                  var13,
                  var9,
                  var2,
                  var3,
                  var18 + var51 + 3.0F,
                  var22,
                  var51,
                  13.0F,
                  "Выбранные: " + var50,
                  0,
                  var49.Il11lI1IIII1Il11I1II1l111(),
                  () -> this.setPicked(true),
                  var10
               );
               var22 += 16.0F;
               this.button(
                  var1,
                  var13,
                  var9,
                  var2,
                  var3,
                  var18,
                  var22,
                  var19,
                  13.0F,
                  "Выбрать сундуки «откуда» в мире",
                  0,
                  false,
                  () -> this.pick(ChestLabels.l1I1IlllIlI.bm),
                  var10
               );
               var22 += 19.0F;
               int var52 = 0;

               for (String var30 : ChestLabels.aR.Ill11I111IIl1().values()) {
                  if (var30.trim().equalsIgnoreCase(var49.name())) {
                     var52++;
                  }
               }

               var1.drawText(var12, "Куда · сундуков " + var52, var18, var22, var16);
               var22 += var12.height() + 3.0F;
               this.button(
                  var1,
                  var13,
                  var9,
                  var2,
                  var3,
                  var18,
                  var22,
                  var19,
                  13.0F,
                  "Выбрать сундуки «куда» в мире",
                  0,
                  false,
                  () -> this.pick(ChestLabels.l1I1IlllIlI.bn),
                  var10
               );
               var22 += 19.0F;
               var1.drawText(var12, "Что брать · выбрано " + var49.I11l1II1I1().size(), var18, var22, var16);
               var22 += var12.height() + 3.0F;
               float var53 = this.picker.height(var19);
               this.picker.render(var1, var2, var3, var18, var22, var19, var10);
               var22 += var53 + 4.0F;
               String var54 = "Удалить кит «" + var49.name() + "»";
               this.button(var1, var13, var9, var2, var3, var18, var22, var19, 13.0F, var13.clip(var54, var19 - 10.0F), 1, false, () -> {
                  l1lll11l1l.remove(this.kit);
                  ChestSorter.I111I1Ill1I1I1l11l11I11I1111Il.I11Il1lI11l1IlllIllIl1IIl();
                  this.select(null);
               }, var10);
               var22 += 17.0F;
            }
         } finally {
            var1.disableScissor();
         }

         float var47 = var22 + this.scroll - var20;
         this.maxScroll = Math.max(0.0F, var47 - (var21 - var20));
         this.scroll = Math.min(this.scroll, this.maxScroll);
      }
   }

   private void commitName() {
      if (this.kit != null && this.nameBox != null) {
         String var1 = this.nameBox.getText().trim();
         if (!var1.isEmpty() && !var1.equalsIgnoreCase(this.kit)) {
            String var2 = l1lll11l1l.l11Il1Il1IIl(var1, this.kit);
            l1lll11l1l.II1Il11l111II11IIl var3 = l1lll11l1l.IIII1IlIlI1l1l1lIllI1lIlIII(this.kit);
            if (var3 != null) {
               l1lll11l1l.II1Il11l111II11IIl(
                  this.kit, new l1lll11l1l.II1Il11l111II11IIl(var2, var3.I11l1II1I1(), var3.Il11lI1IIII1Il11I1II1l111(), var3.lIll1lllllII1lll1IIllIl1ll11())
               );
               ChestSorter.I111I1Ill1I1I1l11l11I11I1111Il.CosmeticsLoader(this.kit, var2);
               ChestSorter.I111I1Ill1I1I1l11l11I11I1111Il.I11Il1lI11l1IlllIllIl1IIl();
               this.kit = var2;
               this.nameBox.setText(var2);
            }
         } else {
            this.nameBox.setText(this.kit);
         }
      }
   }

   public void open(String var1) {
      if (__avt == 23070) {
         this.open = true;
         this.select(var1);
      } else {
         throw new IllegalStateException();
      }
   }

   private void syncItems() {
      if (this.kit != null && this.items != null && this.items.l1l1Il1I11IlI1I1l1IIl1l1111lIl() != this.itemsVersion) {
         this.itemsVersion = this.items.l1l1Il1I11IlI1I1l1IIl1l1111lIl();
         l1lll11l1l.II1Il11l111II11IIl var1 = l1lll11l1l.IIII1IlIlI1l1l1lIllI1lIlIII(this.kit);
         if (var1 != null) {
            l1lll11l1l.II1Il11l111II11IIl(
               this.kit,
               new l1lll11l1l.II1Il11l111II11IIl(
                  this.kit, new ArrayList<>(this.items.ll1l1l1I1l1II111l1IIllIl1lI1I()), var1.Il11lI1IIII1Il11I1II1l111(), var1.lIll1lllllII1lll1IIllIl1ll11()
               )
            );
            ChestSorter.I111I1Ill1I1I1l11l11I11I1111Il.I11Il1lI11l1IlllIllIl1IIl();
         }
      }
   }

   private void select(String var1) {
      this.commitName();
      l1lll11l1l.II1Il11l111II11IIl var2 = var1 == null ? null : l1lll11l1l.IIII1IlIlI1l1l1lIllI1lIlIII(var1);
      this.kit = var2 == null ? null : var2.name();
      this.scroll = 0.0F;
      if (var2 == null) {
         this.items = null;
         this.picker = null;
      } else {
         this.items = new Il111IlI1lI1I1IIIl11lll11l1I(
               "module.chestSorter.kitItems", "module.chestSorter.kitItems.desc", new ArrayList<>(var2.I11l1II1I1()), () -> true
            )
            .II1Il11l111II11IIl(ChestSorter.III1l1lllI1lI1I1l1l1II1());
         this.itemsVersion = this.items.l1l1Il1I11IlI1I1l1IIl1l1111lIl();
         this.picker = new BlockPicker(this.items);
         this.picker.open();
         this.ensureName();
         this.nameBox.setText(var2.name());
      }
   }

   public static final class Button {
      private final MojangApi rect;
      private final Runnable action;
      private static final int __avt = 23070;

      private Button(MojangApi var1, Runnable var2) {
         this.rect = var1;
         this.action = var2;
      }

      @Override
      public final String toString() {
         return "Button[" + "rect=" + this.rect + ", " + "action=" + this.action + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.rect, this.action);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
