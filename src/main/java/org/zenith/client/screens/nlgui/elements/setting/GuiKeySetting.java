package org.zenith.client.screens.nlgui.elements.setting;

import net.minecraft.client.input.KeyInput;
import org.zenith.Color;
import org.zenith.I1llIl11Il;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.KeybindSetting;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.BindCapture;
import org.zenith.client.screens.nlgui.MouseBindTarget;
import org.zenith.client.screens.nlgui.elements.BindLabel;
import org.zenith.client.screens.nlgui.elements.api.GuiSetting;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.Animation;
import org.zenith.utility.render.display.base.MojangApi;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public class GuiKeySetting extends GuiSetting<KeybindSetting> implements MouseBindTarget {
   private MojangApi bounds;
   private boolean binding;
   private final BindLabel bindLabel = new BindLabel();
   private static final int __avt = 23070;

   private void stopBinding() {
      this.binding = false;
      BindCapture.end(this);
   }

   @Override
   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (this.bindMouse(var5)) {
         return true;
      }

      if (this.bounds != null && this.bounds.contains(var1, var3)) {
         if (var5 == ll1111Il1l1l1lII111.wa) {
            this.setting.setKeyCode(-1);
            this.stopBinding();
            this.bindLabel.cleared();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().lIIl111111l1I11l11I11l1l1Il();
         } else {
            this.binding = true;
            this.bindLabel.waiting();
            BindCapture.begin(this);
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
         }

         return true;
      } else {
         if (this.binding) {
            this.stopBinding();
         }

         return false;
      }
   }

   public GuiKeySetting(KeybindSetting var1) {
      super(166.0F, var1);
   }

   public GuiKeySetting(KeybindSetting var1, float var2) {
      super(var2, var1);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public boolean onMousePriorityClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (__avt == 23070) {
         return this.bindMouse(var5);
      } else {
         throw new IllegalStateException();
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
   public boolean bindMouse(ll1111Il1l1l1lII111 var1) {
      if (this.binding && MouseBindTarget.bindable(var1)) {
         this.setting.setKeyCode(var1.II11llI1lllIII11llIIllIIIIl());
         this.stopBinding();
         this.bindLabel.set();
         II1Il11l111II11IIl.l1I1IlllIlI().Animation().IIlII11l1I1I11ll();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean keyPressed(KeyInput var1) {
      return this.keyPressed(var1.key(), var1.scancode(), var1.modifiers());
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      if (this.binding) {
         if (var1 == 256) {
            this.setting.setBind(-1, 0);
            this.bindLabel.cleared();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().lIIl111111l1I11l11I11l1l1Il();
         } else {
            this.setting.setBind(var1, I1llIl11Il.IIIl1llll1lIIlI1lIlII1l1lI1III(var1, var3));
            this.bindLabel.set();
            II1Il11l111II11IIl.l1I1IlllIlI().Animation().IIlII11l1I1I11ll();
         }

         this.stopBinding();
         return true;
      } else {
         return super.keyPressed(new KeyInput(var1, var2, var3));
      }
   }

   @Override
   public void render(Animation var1, float var2, float var3, float var4, float var5, float var6) {
      try {
         ZenithStyle var7 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
         if (var7 == null) {
            return;
         }

         this.animationVisible.II1Il11l111II11IIl(this.setting.isVisible());
         var6 *= this.animationVisible.I1IlII1l1l1lll();
         Font var8 = Fonts.NEW_MEDIUM.getFont(5.5F);
         Font var9 = Fonts.NEW_REGULAR.getFont(5.4F);
         float var10 = this.width / 1.4F - GuiStyle.PADDING.intValue();
         Color var11 = var7.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         Color var12 = var7.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         Color var13 = var7.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         this.drawDefault(var1, var2, var3, "N", this.setting.getName(), this.setting.getDescription(), var8, var9, var4, var5, var10, var11, var12, var13);
         Font var14 = Fonts.NEW_MEDIUM.getFont(5.01F);
         float var15 = var4 + this.width;
         boolean var16 = var2 >= var4 && var2 <= var15 && var3 >= var5 && var3 <= var5 + this.getHeight();
         this.bindLabel
            .render(
               var1,
               var2,
               var3,
               var5,
               this.getHeight(),
               var15,
               BindLabel.text(this.binding, this.setting.getKeyCode(), this.setting.getModifiers()),
               this.binding,
               var14,
               var4 + var10,
               var16,
               var6,
               null,
               var7
            );
         this.bounds = new MojangApi(var4, var5, this.width, this.getHeight());
      } catch (Exception var17) {
         var17.printStackTrace();
      }
   }
}
