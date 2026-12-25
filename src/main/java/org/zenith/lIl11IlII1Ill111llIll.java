package org.zenith;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class lIl11IlII1Ill111llIll extends ll1lIl1II1IIl1l {
   private static final int IIII111lII1IIIIlllII1IlI = 9;
   private static final int l1I11l1IIllII1lI1I1l11l1Ill = 3;
   private static final int Il1IlI1l11Il1I1IlI1 = 9;
   private static final float I1I1I1l1lll1I1lI1II1IllIl111 = 14.0F;
   private static final float I1l111Ill1IlIIll1IlIl11ll11Ill = 1.0F;
   private static final float l1lII1l1II1IlI1ll11Ill1 = 0.5F;
   private static final float I1I1lI111IllI1llIlIII1IlIl = 8.0F;
   private final Animation lll1IIlIllI = new Animation(300L, Ill111IlI11l.PlayerInputEvent);
   private final Animation llI1l1IlIlI = new Animation(150L, Ill111IlI11l.PlayerInputEvent);
   private final Item[] IlI11Il11IIllI1I = new Item[27];
   private final int[] ll1lIII1I11111ll = new int[27];
   private static final int __avt = 23070;

   @Override
   public void l1IIl11lI(CustomDrawContext var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (GC.player == null) {
         this.lll1IIlIllI.II1Il11l111II11IIl(0.0F);
         if (this.lll1IIlIllI.I1IlII1l1l1lll() > 0.01F) {
            this.l1I1IlllIlI(var1, this.lll1IIlIllI.I1IlII1l1l1lll());
         }
      } else {
         this.lll1IIlIllI.II1Il11l111II11IIl(1.0F);
         if (!(this.lll1IIlIllI.I1IlII1l1l1lll() <= 0.01F)) {
            boolean var2 = false;

            for (int var3 = 0; var3 < 27; var3++) {
               ItemStack var4 = GC.player.getInventory().getStack(9 + var3);
               Item var5 = var4.getItem();
               int var6 = var4.getCount();
               if (var5 != this.IlI11Il11IIllI1I[var3] || var6 != this.ll1lIII1I11111ll[var3]) {
                  this.IlI11Il11IIllI1I[var3] = var5;
                  this.ll1lIII1I11111ll[var3] = var6;
                  var2 = true;
               }
            }

            if (var2) {
               this.llI1l1IlIlI.II1Il11l111II11IIl(0.0F);
            }

            this.llI1l1IlIlI.II1Il11l111II11IIl(1.0F);
            this.l1I1IlllIlI(var1, this.lll1IIlIllI.I1IlII1l1l1lll() * this.llI1l1IlIlI.I1IlII1l1l1lll());
         }
      }
   }

   public lIl11IlII1Ill111llIll(String var1, float var2, float var3, float var4, float var5, float var6, float var7, ll1lIl1II1IIl1l.II1Il11l111II11IIl var8) {
      super(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private void l1I1IlllIlI(CustomDrawContext var1, float var2) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (GC.player != null) {
         Font var3 = Fonts.NEW_MEDIUM.getFont(5.0F);
         Font var4 = Fonts.ICONS.getFont(4.5F);
         ZenithStyle var5 = II1l11Il1IIlIlIIl.style();
         this.width = 134.0F;
         this.height = 43.0F;
         var1.pushMatrix();
         II1l11Il1IIlIlIIl.l1I1IlllIlI(var1, this.x + this.width / 2.0F, this.y + this.height / 2.0F, var2);
         II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, this.x, this.y, this.width, this.height);
         float var6 = (14.0F - var4.width("freeLookClip")) / 2.0F;

         for (int var7 = 0; var7 < 3; var7++) {
            for (int var8 = 0; var8 < 9; var8++) {
               ItemStack var9 = GC.player.getInventory().getStack(9 + var7 * 9 + var8);
               float var10 = this.x + var8 * 15.0F;
               float var11 = this.y + var7 * 14.5F;
               if (var9.isEmpty()) {
                  var1.drawText(var4, "M", var10 + var6, var11 + (14.0F - var4.height()) / 2.0F, var5.getTextTertiary().lI11lIl11Il11111llll());
               } else {
                  float var12 = 0.5F;
                  var1.pushMatrix();
                  var1.getMatrices().translate(var10 + 3.0F, var11 + 3.0F);
                  var1.getMatrices().scale(var12, var12);
                  var1.drawItem(var9, 0, 0);
                  var1.drawItemBar(var9, 0, 0);
                  var1.drawCooldownProgress(var9, 0, 0);
                  var1.popMatrix();
                  if (var9.getCount() > 1) {
                     String var13 = "x" + var9.getCount();
                     float var14 = var10 + 14.0F - var3.width(var13) - 1.5F;
                     float var15 = var11 + 14.0F - var3.height() - 1.0F;
                     var1.drawText(var3, var13, var14, var15, var5.getTextEnable().lI11lIl11Il11111llll());
                  }
               }
            }
         }

         var1.popMatrix();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
