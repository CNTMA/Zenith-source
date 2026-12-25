package org.zenith.client.screens.nlgui.elements.setting;

import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Stream;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.math.Vector2f;
import org.zenith.Color;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.IIlI1l1IllIIII1I1ll1l1l;
import org.zenith.Il111IlI1lI1I1IIIl11lll11l1I;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.TextBox;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.elements.api.GuiSetting;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.MojangApi;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public class GuiItemSelectSetting extends GuiSetting<Il111IlI1lI1I1IIIl11lll11l1I> {
   private final Animation animationExpanded = new Animation(200L, Ill111IlI11l.ClientTickEvent);
   private TextBox searchBox;
   private final IIlI1l1IllIIII1I1ll1l1l scrollHandler = new IIlI1l1IllIIII1I1ll1l1l();
   private boolean sortBySelected = false;
   private MojangApi bounds;
   private MojangApi rectBounds;
   private MojangApi exitBounds;
   private MojangApi searchBounds;
   private MojangApi sortBounds;
   private MojangApi listScissorBounds;
   private final Map<Block, MojangApi> itemBounds = new HashMap<>();
   private boolean expanded;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private List<Block> getFilteredAndSortedBlocks() {
      String var1 = this.searchBox != null && !this.searchBox.isEmpty() ? this.searchBox.getText().toLowerCase().trim() : "";
      Stream var2 = getAllBlocks().filter(var0 -> var0 != Blocks.AIR);
      if (!var1.isEmpty()) {
         var2 = var2.filter(var1x -> {
            String var2x = var1x.getTranslationKey().replaceFirst("^block\\.minecraft\\.", "").replaceAll("_", " ");
            return var2x.toLowerCase().contains(var1);
         });
      }

      ArrayList var3 = new ArrayList(var2.toList());
      if (this.sortBySelected || var1.isEmpty()) {
         var3.sort((var1x, var2x) -> {
            boolean var3x = this.setting.l1lll11l1l(var1x);
            boolean var4 = this.setting.l1lll11l1l(var2x);
            return Boolean.compare(!var3x, !var4);
         });
      }

      return var3;
   }

   @Override
   public boolean keyPressed(KeyInput var1) {
      return this.keyPressed(var1.key(), var1.scancode(), var1.modifiers());
   }

   @Override
   public void render(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6) {
      ZenithStyle var7 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      if (var7 != null) {
         this.animationVisible.II1Il11l111II11IIl(this.setting.isVisible());
         var6 *= this.animationVisible.I1IlII1l1l1lll();
         Font var8 = Fonts.NEW_MEDIUM.getFont(5.5F);
         Font var9 = Fonts.NEW_REGULAR.getFont(5.4F);
         float var10 = this.width / 1.4F - GuiStyle.PADDING.intValue();
         Color var11 = var7.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         Color var12 = var7.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         Color var13 = var7.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         this.drawDefault(var1, var2, var3, "i", this.setting.getName(), this.setting.getDescription(), var8, var9, var4, var5, var10, var11, var12, var13);
         float var14 = 6.0F;
         float var15 = 6.0F;
         this.bounds = new MojangApi(var4 + this.width - var14, var5 + (this.getHeight() - var15) / 2.0F, var14, var15);
         var1.drawRoundedRect(
            this.bounds.WeatherRenderer(),
            this.bounds.WeatherPresets(),
            var14,
            var15,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.0F),
            var7.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
         );
         var1.drawRoundedBorder(
            this.bounds.WeatherRenderer(),
            this.bounds.WeatherPresets(),
            var14,
            var15,
            -0.5F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.0F),
            var7.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
         );
         Font var16 = Fonts.NEW_ICONS.getFont(5.5F);
         var1.drawText(
            var16,
            "v",
            this.bounds.WeatherRenderer() + (var14 - var16.width("v")) / 2.0F,
            this.bounds.WeatherPresets() + (var15 - var16.height()) / 2.0F,
            var7.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
         );
      }
   }

   public GuiItemSelectSetting(Il111IlI1lI1I1IIIl11lll11l1I var1) {
      this(var1, 166.0F);
   }

   @Override
   public boolean onMousePriorityScroll(double var1, double var3, double var5, double var7) {
      if (!this.expanded) {
         return false;
      }

      if (this.listScissorBounds != null && this.listScissorBounds.contains(var1, var3)) {
         this.scrollHandler.lI1II1ll1IIlI1l1lIl1(var7 * 10.0);
         return true;
      }

      this.expanded = false;
      if (this.searchBox != null) {
         this.searchBox.I1lIl1II11ll111l1lI1Il(false);
      }

      return false;
   }

   @Override
   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (__avt == 23070) {
         if (this.bounds != null && this.bounds.l1I1IlllIlI(var1, var3, 2.0F)) {
            this.expanded = !this.expanded;
            return true;
         }

         if (this.expanded && this.rectBounds != null && this.rectBounds.contains(var1, var3)) {
            return true;
         }

         this.expanded = false;
         return false;
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public boolean onMousePriorityClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (!this.expanded || this.rectBounds == null) {
         return false;
      }

      if (!this.rectBounds.contains(var1, var3)) {
         this.expanded = false;
         if (this.searchBox != null) {
            this.searchBox.I1lIl1II11ll111l1lI1Il(false);
         }

         return false;
      } else if (this.exitBounds != null && this.exitBounds.l1I1IlllIlI(var1, var3, 2.0F)) {
         this.expanded = false;
         if (this.searchBox != null) {
            this.searchBox.I1lIl1II11ll111l1lI1Il(false);
         }

         return true;
      } else if (this.searchBounds != null && this.searchBounds.contains(var1, var3)) {
         if (this.searchBox != null) {
            this.searchBox.I1lIl1II11ll111l1lI1Il(true);
         }

         return true;
      } else {
         if (this.searchBox != null) {
            this.searchBox.I1lIl1II11ll111l1lI1Il(false);
         }

         if (this.sortBounds != null && this.sortBounds.l1I1IlllIlI(var1, var3, 2.0F)) {
            this.sortBySelected = !this.sortBySelected;
            this.scrollHandler.lIllll1l1II1Il1Il(0.0);
            return true;
         }

         if (this.listScissorBounds != null && this.listScissorBounds.contains(var1, var3) && var5.II11llI1lllIII11llIIllIIIIl() == 0) {
            for (Entry var7 : this.itemBounds.entrySet()) {
               if (((MojangApi)var7.getValue()).contains(var1, var3)) {
                  if (this.setting.l1lll11l1l((Block)var7.getKey())) {
                     this.setting.IllI1l1l1((Block)var7.getKey());
                  } else {
                     this.setting.l1I1IlllIlI((Block)var7.getKey());
                  }

                  return true;
               }
            }
         }

         return true;
      }
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      return this.expanded && this.searchBox != null && this.searchBox.keyPressed(var1, var2, var3) ? true : super.keyPressed(new KeyInput(var1, var2, var3));
   }

   private static Stream<Block> getAllBlocks() {
      return Stream.of(Blocks.class.getDeclaredFields())
         .filter(var0 -> Modifier.isStatic(var0.getModifiers()))
         .filter(var0 -> Modifier.isPublic(var0.getModifiers()))
         .filter(var0 -> Block.class.isAssignableFrom(var0.getType()))
         .map(var0 -> {
            try {
               return (Block)var0.get(null);
            } catch (IllegalAccessException var2) {
               throw new RuntimeException(var2);
            }
         });
   }

   @Override
   public void renderPriority(
      org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6, float var7
   ) {
      this.animationExpanded.II1Il11l111II11IIl(this.expanded);
      if (!(this.animationExpanded.I1IlII1l1l1lll() <= 0.0F) && this.bounds != null) {
         if (this.searchBox == null) {
            this.searchBox = new TextBox(new Vector2f(0.0F, 0.0F), Fonts.NEW_MEDIUM.getFont(5.3F), "Search...", 0.0F);
            this.searchBox.II1Il11l111II11IIl(TextBox.II1Il11l111II11IIl.Rj);
         }

         float var8 = GuiStyle.PADDING.intValue() * 2.0F;
         float var9 = var8 * 2.0F + this.getHeight();
         float var10 = 17.0F;
         float var11 = 115.0F;
         float var12 = 126.0F;
         float var13 = var8 * 2.0F;
         float var14 = var9 + var8 + var10 + var13 + var11;
         float var15 = this.bounds.WeatherRenderer() + GuiStyle.PADDING.intValue() * 2.0F;
         float var16 = this.bounds.WeatherPresets() - var14 / 2.0F;
         this.rectBounds = new MojangApi(var15, var16, var12, var14);
         var6 *= this.animationExpanded.I1IlII1l1l1lll();
         var1.getMatrices().pushMatrix();
         var1.getMatrices().translate(var15, this.bounds.WeatherPresets());
         var1.getMatrices().scale(this.animationExpanded.I1IlII1l1l1lll(), this.animationExpanded.I1IlII1l1l1lll());
         var1.getMatrices().translate(-var15, -this.bounds.WeatherPresets());
         ZenithStyle var17 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
         if (var17 != null) {
            IlI111l1l1IlllIIl111I1Il1IIl.l1IIl11lI(
               l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()),
               var15,
               var16,
               var12,
               var14,
               12.0F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() / 2.0F),
               Color.Sa.I1lllIIlIlll(var6)
            );
            var1.drawRoundedRect(
               var15,
               var16,
               var12,
               var9,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.lIl1IllIII1lI(GuiStyle.ROUND.intValue() / 2.0F, GuiStyle.ROUND.intValue() / 2.0F),
               var17.getRightBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
            );
            var1.drawRoundedRect(
               var15,
               var16 + var9,
               var12,
               var8 + var10 + var13,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RO,
               var17.getPanelLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
            );
            var1.drawRoundedRect(
               var15,
               var16 + var9 + var10 + var13,
               var12,
               var11 + var8,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.lIl11I1111lIll1lIll(GuiStyle.ROUND.intValue() / 2.0F, GuiStyle.ROUND.intValue() / 2.0F),
               var17.getRightBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
            );
            Font var18 = Fonts.NEW_ICONS.getFont(4.0F);
            float var19 = var15 + var12 - var18.width("2") - var8;
            float var20 = var16 + var8 + var18.height();
            this.exitBounds = new MojangApi(var19, var20, 5.0F, 5.0F);
            var1.drawText(var18, "2", var19, var20, var17.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var6));
            Font var21 = Fonts.NEW_MEDIUM.getFont(5.5F);
            Font var22 = Fonts.NEW_REGULAR.getFont(5.3F);
            float var23 = var12 / 1.4F - GuiStyle.PADDING.intValue();
            Color var24 = var17.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
            Color var25 = var17.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
            Color var26 = var17.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
            this.drawDefault(
               var1,
               var2,
               var3,
               "i",
               this.setting.getName(),
               this.setting.getDescription(),
               var21,
               var22,
               var15 + var8,
               var16 + var8,
               var23,
               var24,
               var25,
               var26
            );
            float var27 = var16 + var9 + var8;
            this.searchBounds = new MojangApi(var15 + var8, var27, var12 - var8 * 2.0F, var10);
            var1.drawRoundedRect(
               this.searchBounds.WeatherRenderer(),
               this.searchBounds.WeatherPresets(),
               this.searchBounds.width(),
               this.searchBounds.height(),
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() / 2.0F),
               var17.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
            );
            var1.drawRoundedBorder(
               this.searchBounds.WeatherRenderer(),
               this.searchBounds.WeatherPresets(),
               this.searchBounds.width(),
               this.searchBounds.height(),
               0.1F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() / 2.0F),
               var17.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
            );
            float var28 = 14.0F;
            float var29 = this.searchBounds.width() - var8 * 2.0F - var28 - var8;
            this.searchBox.setWidth(var29);
            this.searchBox.setMaxLength(35);
            this.searchBox
               .II1Il11l111II11IIl(
                  var1,
                  this.searchBounds.WeatherRenderer() + var8,
                  this.searchBounds.WeatherPresets() + (var10 - Fonts.NEW_MEDIUM.getFont(5.3F).height()) / 2.0F,
                  var17.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var6),
                  var17.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
               );
            this.sortBounds = new MojangApi(
               this.searchBounds.WeatherRenderer() + this.searchBounds.width() - var8 - var28, var27 + (var10 - var28) / 2.0F, var28, var28
            );
            var1.drawRoundedRect(
               this.sortBounds.WeatherRenderer(),
               this.sortBounds.WeatherPresets(),
               var28,
               var28,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.0F),
               var17.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
            );
            Font var30 = Fonts.NEW_ICONS.getFont(5.01F);
            var1.drawText(
               var30,
               "freeLookSetting",
               this.sortBounds.WeatherRenderer() + (var28 - var30.width("freeLookSetting")) / 2.0F,
               this.sortBounds.WeatherPresets() + (var28 - var30.height()) / 2.0F,
               var17.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
            );
            List var31 = this.getFilteredAndSortedBlocks();
            float var32 = 13.0F;
            float var33 = var32 + GuiStyle.PADDING.intValue();
            float var34 = var31.size() * var33;
            this.scrollHandler.I1IlII1l1l1lll(Math.max(0.0F, var34 - var11));
            this.scrollHandler.update();
            float var35 = var27 + var10 + var13;
            this.listScissorBounds = new MojangApi(var15, var35, var12, var11 - var8);
            float var36 = var35 - (float)this.scrollHandler.lIIIllI1lIIIl11l1ll11I1I();
            float var37 = var15 + var8;
            float var38 = 105.0F;
            this.itemBounds.clear();
            var1.enableScissor((int)var15, (int)var35, (int)(var15 + var12), (int)(var35 + var11));
            Font var39 = Fonts.NEW_MEDIUM.getFont(5.3F);
            float var40 = 8.0F;
            float var41 = 0.5F;
            int var42 = 0;
            Color var43 = var17.getFieldSurfaceBackground().l1111IlIlIII1ll1I(var6);
            Color var44 = var17.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(0.25F * var6);
            Color var45 = var17.getFieldBorder().l1111IlIlIII1ll1I(var6);

            for (Block var47 : var31) {
               if (var36 + var42 * var33 < var35 - var33) {
                  var42++;
               } else {
                  float var48 = var36 + var42 * var33;
                  if (var48 > var35 + var11) {
                     break;
                  }

                  boolean var49 = this.setting.l1lll11l1l(var47);
                  MojangApi var50 = new MojangApi(var37, var48, var38, var32);
                  this.itemBounds.put(var47, var50);
                  var1.drawRoundedRect(
                     var50.WeatherRenderer(),
                     var50.WeatherPresets(),
                     var50.width(),
                     var50.height(),
                     org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() / 2.0F),
                     var49 ? var44 : var43
                  );
                  var1.drawRoundedBorder(
                     var50.WeatherRenderer(),
                     var50.WeatherPresets(),
                     var50.width(),
                     var50.height(),
                     0.1F,
                     org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(GuiStyle.ROUND.intValue() / 2.0F),
                     var45
                  );
                  var1.getMatrices().pushMatrix();
                  var1.getMatrices().translate(var37 + 4.0F, var48 + (var32 - var40) / 2.0F);
                  var1.getMatrices().scale(var41, var41);
                  var1.drawItem(var47.asItem().getDefaultStack(), 0, 0);
                  var1.getMatrices().popMatrix();
                  String var51 = var47.getTranslationKey().replaceFirst("^block\\.minecraft\\.", "").replaceAll("_", " ");
                  if (!var51.isEmpty()) {
                     var51 = var51.substring(0, 1).toUpperCase() + var51.substring(1);
                  }

                  float var52 = var37 + GuiStyle.PADDING.intValue() + var40 + GuiStyle.PADDING.intValue() / 2.0F;
                  var1.drawText(
                     var39,
                     var39.clip(var51, var50.WeatherRenderer() + var50.width() - GuiStyle.PADDING.intValue() - var52),
                     var52,
                     var48 + (var32 - var39.height()) / 2.0F,
                     (var49 ? var17.getTextEnable() : var17.getTextSecondary()).lI11lIl11Il11111llll().I1lllIIlIlll(var6)
                  );
                  var42++;
               }
            }

            var1.disableScissor();
            float var54 = 1.5F;
            float var55 = var15 + var12 - var8 - var54;
            float var56 = var11 - var8 / 2.0F;
            if (this.scrollHandler.Il1I1lI1l111ll11() > 0.0) {
               var1.drawRoundedRect(
                  var55,
                  var35,
                  var54,
                  var56,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.5F),
                  var17.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
               );
               float var57 = (float)(this.scrollHandler.lIIIllI1lIIIl11l1ll11I1I() / this.scrollHandler.Il1I1lI1l111ll11());
               float var58 = Math.max(var56 * (var56 / (float)(var56 + this.scrollHandler.Il1I1lI1l111ll11())), 12.0F);
               float var59 = Math.max(1.0F, var56 - var58);
               float var60 = var35 + var59 * var57;
               var60 = Math.min(var35 + var56 - var58, var60);
               var1.drawRoundedRect(
                  var55,
                  var60,
                  var54,
                  var58,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.5F),
                  var17.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(var6)
               );
            }

            var1.getMatrices().popMatrix();
         }
      }
   }

   @Override
   public boolean charTyped(char var1, int var2) {
      return this.expanded && this.searchBox != null && this.searchBox.charTyped(var1, var2) ? true : super.charTyped(new CharInput(var1, var2));
   }

   public GuiItemSelectSetting(Il111IlI1lI1I1IIIl11lll11l1I var1, float var2) {
      super(var2, var1);
   }

   @Override
   public boolean charTyped(CharInput var1) {
      return this.charTyped((char)var1.codepoint(), var1.modifiers());
   }

   @Override
   public String getName() {
      if (__avt == 23070) {
         return this.setting.getName();
      } else {
         throw new IllegalStateException();
      }
   }
}
