package org.zenith.client.screens.nlgui.elements.setting;

import org.zenith.Color;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.ModeSetting;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.HoverInfo;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.elements.HoverScrollText;
import org.zenith.client.screens.nlgui.elements.ModeOptions;
import org.zenith.client.screens.nlgui.elements.api.GuiSetting;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.MojangApi;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public class GuiModeSetting extends GuiSetting<ModeSetting> {
   private final Animation animationExpanded = new Animation(180L, 0.0F, Ill111IlI11l.ClientTickEvent);
   private final ModeOptions options;
   private final HoverScrollText labelScroll = new HoverScrollText();
   private final HoverScrollText valueScroll = new HoverScrollText();
   private MojangApi bounds;
   private boolean expanded;
   private static final int __avt = 23070;

   @Override
   public void render(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6) {
      this.options.clearBounds();
      this.bounds = null;
      this.animationVisible.II1Il11l111II11IIl(this.setting.isVisible());
      var6 *= this.animationVisible.I1IlII1l1l1lll();
      ZenithStyle var7 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      if (var7 != null && !(var6 <= 0.01F)) {
         float var8 = this.animationExpanded.II1Il11l111II11IIl(this.expanded ? 1.0F : 0.0F);
         Font var9 = Fonts.NEW_MEDIUM.getFont(5.5F);
         Font var10 = Fonts.NEW_MEDIUM.getFont(5.01F);
         this.bounds = new MojangApi(var4, var5, this.width, this.rowHeight());
         boolean var11 = this.bounds.contains(var2, var3);
         Color var12 = var7.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         String var13 = this.expanded
            ? String.valueOf(this.setting.getValues().size())
            : (this.setting.IlI1ll1lIIl1() == null ? "—" : this.setting.IlI1ll1lIIl1().getName());
         float var14 = Math.min(this.width * 0.4F, Math.max(10.0F, var10.width(var13)));
         float var15 = var4 + this.width - var14 - 10.0F;
         float var16 = var4;
         if (II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().isRenderIcon()) {
            MenuGlyph.MODE.draw(var1, var4, var5 + (this.rowHeight() - 6.0F) / 2.0F, var7.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var6));
            var16 += 6.0F + GuiStyle.PADDING.intValue();
         }

         this.labelScroll
            .render(
               var1,
               var9,
               this.setting.getName(),
               var16,
               var5 + (this.rowHeight() - var9.height()) / 2.0F,
               Math.max(0.0F, var15 - GuiStyle.PADDING.intValue() - var16),
               var12,
               var11
            );
         this.valueScroll
            .render(
               var1,
               var10,
               var13,
               var15,
               var5 + (this.rowHeight() - var10.height()) / 2.0F,
               var14,
               var7.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var6),
               var11
            );
         MenuGlyph.drawChevron(var1, var4 + this.width - 5.0F, var5 + this.rowHeight() / 2.0F, var8, var12);
         if (var11) {
            HoverInfo.request(this.setting.getName(), this.setting.getDescription());
         }

         float var17 = this.options.height(this.width) * var8;
         if (var17 > 0.01F) {
            float var18 = var5 + this.rowHeight();
            var1.enableScissor(var4, var18, var4 + this.width, var18 + var17);

            try {
               this.options.render(var1, var2, var3, var4, var18, this.width, var17, var6 * var8, this.expanded && var6 > 0.99F, var7);
            } finally {
               var1.disableScissor();
            }
         }
      }
   }

   @Override
   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (this.setting.isVisible() && (var5 == ll1111Il1l1l1lII111.vZ || var5 == ll1111Il1l1l1lII111.wa)) {
         if (this.expanded && this.options.onMouseClicked(var1, var3, var5)) {
            return true;
         } else if (this.bounds != null && this.bounds.contains(var1, var3)) {
            this.expanded = !this.expanded;
            this.options.clearBounds();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public String getName() {
      if (__avt == 23070) {
         return this.setting.getName();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public float getHeight() {
      return this.rowHeight() + this.options.height(this.width) * this.animationExpanded.I1IlII1l1l1lll();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public float I1lilg() {
      return 0.0F;
   }

   public GuiModeSetting(ModeSetting var1, float var2) {
      super(var2, var1);
      this.options = new ModeOptions(var1);
   }

   @Override
   protected float rowHeight() {
      return 14.0F;
   }

   public GuiModeSetting(ModeSetting var1) {
      this(var1, 166.0F);
   }
}
