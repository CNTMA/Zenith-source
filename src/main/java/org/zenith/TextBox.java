package org.zenith;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import lombok.Generated;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.util.math.MathHelper;
import org.zenith.base.font.Font;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class TextBox implements Globals {
   private static final Map<Character, Character> Ra = Map.ofEntries(
      Map.entry('й', 'q'),
      Map.entry('ц', 'w'),
      Map.entry('у', 'e'),
      Map.entry('к', 'r'),
      Map.entry('е', 't'),
      Map.entry('н', 'y'),
      Map.entry('г', 'u'),
      Map.entry('ш', 'i'),
      Map.entry('щ', 'o'),
      Map.entry('з', 'p'),
      Map.entry('х', '['),
      Map.entry('ъ', ']'),
      Map.entry('ф', 'a'),
      Map.entry('ы', 's'),
      Map.entry('в', 'range'),
      Map.entry('а', 'f'),
      Map.entry('п', 'g'),
      Map.entry('р', 'h'),
      Map.entry('о', 'j'),
      Map.entry('л', 'k'),
      Map.entry('д', 'tracers'),
      Map.entry('ж', ';'),
      Map.entry('э', '\''),
      Map.entry('я', 'z'),
      Map.entry('ч', 'x'),
      Map.entry('с', 'c'),
      Map.entry('м', 'v'),
      Map.entry('и', 'b'),
      Map.entry('т', 'n'),
      Map.entry('ь', 'm'),
      Map.entry('б', ','),
      Map.entry('ю', '.'),
      Map.entry('ё', '`')
   );
   private String text = "";
   private boolean selected;
   private boolean Rb;
   private int cursor;
   private float Rc;
   private Font font;
   private Vector2f Rd;
   private String IlI11l1I1III1I1Ill1lI1I;
   private float width;
   private float height;
   private boolean multiline;
   private long Re = System.currentTimeMillis();
   private int maxLength = Integer.MAX_VALUE;
   private TextBox.II1Il11l111II11IIl Rf = TextBox.II1Il11l111II11IIl.Ri;
   private TextBox.IllI1l1l1 Rg = TextBox.IllI1l1l1.RG;
   private float scrollOffset = 0.0F;
   private boolean masked;
   private final transient TextBox.l1I1IlllIlI Rh = new TextBox.l1I1IlllIlI();
   Animation ll1l1111ll1llII11llI11llIIII1 = new Animation(400L, 0.2F, Ill111IlI11l.ClientTickEvent);
   private static final int __avt = __aetherealVaultGate();

   @Generated
   @Override
   public String toString() {
      return "TextBox(text="
         + this.getText()
         + ", selected="
         + this.isSelected()
         + ", selectAll="
         + this.lll1I11Illll111lIIlllII()
         + ", cursor="
         + this.getCursor()
         + ", posX="
         + this.I11111ll11III1l11Il1lIllIII1l1()
         + ", font="
         + this.Illl111IlllIlllI1IIII1l11()
         + ", position="
         + this.lIlIIlIII1()
         + ", emptyText="
         + this.Il1l1l1lIll11Il111IlIIlIIll()
         + ", width="
         + this.getWidth()
         + ", height="
         + this.getHeight()
         + ", multiline="
         + this.l11l1Il1I1I1IlI1l11l1l1ll1()
         + ", lastInputTime="
         + this.III1Ill11I1l1III()
         + ", maxLength="
         + this.IlII1I1Ill1IIlll111I1Il11lI1I()
         + ", charFilter="
         + this.lI11l1ll1IlII1lllI11Il1IlI_R1()
         + ", wordLimit="
         + this.lIl1IlI()
         + ", scrollOffset="
         + this.I1lI1l11I1llI1ll()
         + ", masked="
         + this.lIl1111llll1llIl11l1ll()
         + ", animation="
         + this.Illlll111()
         + ")";
   }

   @Generated
   public TextBox.IllI1l1l1 lIl1IlI() {
      return this.Rg;
   }

   @Generated
   public boolean l11l1Il1I1I1IlI1l11l1l1ll1() {
      return this.multiline;
   }

   private void II1Il11l111II11IIl(
      CustomDrawContext var1, float var2, float var3, Color var4, Color var5, boolean var6
   ) {
      if (__avt == 23070) {
         String var7 = this.masked ? "*".repeat(this.text.length()) : this.text;
         if (var6) {
            List var8 = this.Ill111IlI11l(1, this.IlI11l1I1III1I1Ill1lI1I == null ? "" : this.IlI11l1I1III1I1Ill1lI1I);

            for (int var9 = 0; var9 < var8.size() && (var9 + 1) * this.font.height() <= this.height; var9++) {
               var1.drawText(this.font, (String)var8.get(var9), var2, var3 + var9 * this.font.height(), var5);
            }
         } else {
            List var12 = this.Ill111IlI11l(0, var7);
            float var14 = this.font.height();

            for (int var10 = 0; var10 < var12.size() && (var10 + 1) * var14 <= this.height; var10++) {
               var1.drawText(this.font, (String)var12.get(var10), var2, var3 + var10 * var14, var4);
            }
         }

         float var13 = this.font.height();
         if (this.selected && System.currentTimeMillis() - this.Re > 200L) {
            List var15 = this.Ill111IlI11l(2, var7.substring(0, this.cursor));
            int var16 = Math.max(0, var15.size() - 1);
            if ((var16 + 1) * var13 <= this.height) {
               String var11 = var15.isEmpty() ? "" : (String)var15.get(var16);
               this.ll1l1111ll1llII11llI11llIIII1.IllI1l1l1(250L);
               var1.drawRect(
                  var2 + this.font.width(var11),
                  var3 + var16 * var13 - 1.0F,
                  1.0F,
                  var13 + 2.0F,
                  var4.I1lllIIlIlll(
                     this.ll1l1111ll1llII11llI11llIIII1
                        .II1Il11l111II11IIl(
                           this.ll1l1111ll1llII11llI11llIIII1.I1IlII1l1l1lll() == 0.2F
                              ? 1.0F
                              : (this.ll1l1111ll1llII11llI11llIIII1.I1IlII1l1l1lll() == 1.0F ? 0.2F : this.ll1l1111ll1llII11llI11llIIII1.ll1lI11I11l1Il1II())
                        )
                  )
               );
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public float getWidth() {
      return this.width;
   }

   public boolean isEmpty() {
      return this.text.isEmpty();
   }

   @Generated
   public void setHeight(float var1) {
      this.height = var1;
   }

   @Generated
   public void II1Il11l111II11IIl(Vector2f var1) {
      this.Rd = var1;
   }

   @Generated
   public void setText(String var1) {
      this.text = var1;
   }

   @Generated
   public boolean lIl1111llll1llIl11l1ll() {
      return this.masked;
   }

   @Generated
   public void II1Il11l111II11IIl(TextBox.II1Il11l111II11IIl var1) {
      this.Rf = var1;
   }

   @Generated
   public void Render3DEvent(float var1) {
      this.Rc = var1;
   }

   @Generated
   public void llIl1l1lII1IllIIlI1(int var1) {
      this.cursor = var1;
   }

   @Generated
   public long III1Ill11I1l1III() {
      return this.Re;
   }

   @Generated
   public int getCursor() {
      return this.cursor;
   }

   @Generated
   public void IIIlI11l111Il1ll1I1l1I1lllll(boolean var1) {
      this.masked = var1;
   }

   @Generated
   public Animation Illlll111() {
      return this.ll1l1111ll1llII11llI11llIIII1;
   }

   @Generated
   public float getHeight() {
      return this.height;
   }

   private void I1Il11lI11lIIll1l(double var1) {
      String var3 = this.masked ? "*".repeat(this.text.length()) : this.text;
      this.cursor = MathHelper.clamp(this.cursor, 0, this.text.length());
      int var4 = 0;

      while (var4 < this.cursor && this.font.width(var3.substring(var4, this.cursor)) > this.width) {
         var4++;
      }

      float var5 = MathHelper.clamp((float)var1 - this.Rd.x(), 0.0F, this.width);
      int var6 = var4;
      float var7 = 0.0F;

      while (var6 < var3.length()) {
         float var8 = this.font.width(var3.substring(var4, var6 + 1));
         if (var8 > this.width || var5 < (var7 + var8) / 2.0F) {
            break;
         }

         var7 = var8;
         var6++;
      }

      this.cursor = var6;
      this.Re = System.currentTimeMillis();
   }

   @Generated
   protected boolean II1Il11l111II11IIl(Object var1) {
      return var1 instanceof TextBox;
   }

   @Generated
   public float I1lI1l11I1llI1ll() {
      return this.scrollOffset;
   }

   @Generated
   public void lIIl1llIlI1I11Il1I1Illll(boolean var1) {
      this.Rb = var1;
   }

   private static String lIIl11l111lIIl1ll(String var0, Map<Character, Character> var1) {
      StringBuilder var2 = new StringBuilder(var0.length());

      for (int var3 = 0; var3 < var0.length(); var3++) {
         char var4 = var0.charAt(var3);
         char var5 = Character.toLowerCase(var4);
         Character var6 = (Character)var1.get(var5);
         if (var6 == null) {
            var2.append(var4);
         } else {
            char var7 = Character.isUpperCase(var4) ? Character.toUpperCase(var6) : var6;
            var2.append(var7);
         }
      }

      return var2.toString();
   }

   @Generated
   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof TextBox var2)) {
         return false;
      } else {
         if (!var2.II1Il11l111II11IIl(this)) {
            return false;
         }

         if (this.isSelected() != var2.isSelected()) {
            return false;
         }

         if (this.lll1I11Illll111lIIlllII() != var2.lll1I11Illll111lIIlllII()) {
            return false;
         }

         if (this.getCursor() != var2.getCursor()) {
            return false;
         }

         if (Float.compare(this.I11111ll11III1l11Il1lIllIII1l1(), var2.I11111ll11III1l11Il1lIllIII1l1()) != 0) {
            return false;
         }

         if (Float.compare(this.getWidth(), var2.getWidth()) != 0) {
            return false;
         }

         if (Float.compare(this.getHeight(), var2.getHeight()) != 0) {
            return false;
         }

         if (this.l11l1Il1I1I1IlI1l11l1l1ll1() != var2.l11l1Il1I1I1IlI1l11l1l1ll1()) {
            return false;
         }

         if (this.III1Ill11I1l1III() != var2.III1Ill11I1l1III()) {
            return false;
         }

         if (this.IlII1I1Ill1IIlll111I1Il11lI1I() != var2.IlII1I1Ill1IIlll111I1Il11lI1I()) {
            return false;
         }

         if (Float.compare(this.I1lI1l11I1llI1ll(), var2.I1lI1l11I1llI1ll()) != 0) {
            return false;
         }

         if (this.lIl1111llll1llIl11l1ll() != var2.lIl1111llll1llIl11l1ll()) {
            return false;
         }

         String var3 = this.getText();
         String var4 = var2.getText();
         if (var3 == null ? var4 == null : var3.equals(var4)) {
            Font var5 = this.Illl111IlllIlllI1IIII1l11();
            Font var6 = var2.Illl111IlllIlllI1IIII1l11();
            if (var5 == null ? var6 == null : var5.equals(var6)) {
               Vector2f var7 = this.lIlIIlIII1();
               Vector2f var8 = var2.lIlIIlIII1();
               if (var7 == null ? var8 == null : var7.equals(var8)) {
                  String var9 = this.Il1l1l1lIll11Il111IlIIlIIll();
                  String var10 = var2.Il1l1l1lIll11Il111IlIIlIIll();
                  if (var9 == null ? var10 == null : var9.equals(var10)) {
                     TextBox.II1Il11l111II11IIl var11 = this.lI11l1ll1IlII1lllI11Il1IlI_R1();
                     TextBox.II1Il11l111II11IIl var12 = var2.lI11l1ll1IlII1lllI11Il1IlI_R1();
                     if (var11 == null ? var12 == null : var11.equals(var12)) {
                        TextBox.IllI1l1l1 var13 = this.lIl1IlI();
                        TextBox.IllI1l1l1 var14 = var2.lIl1IlI();
                        if (var13 == null ? var14 == null : var13.equals(var14)) {
                           Animation var15 = this.Illlll111();
                           Animation var16 = var2.Illlll111();
                           return var15 == null ? var16 == null : var15.equals(var16);
                        } else {
                           return false;
                        }
                     } else {
                        return false;
                     }
                  } else {
                     return false;
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   @Generated
   public int IlII1I1Ill1IIlll111I1Il11lI1I() {
      return this.maxLength;
   }

   @Generated
   public Vector2f lIlIIlIII1() {
      return this.Rd;
   }

   private int lIIIlI1III1(String var1, int var2) {
      String var3 = this.IIIll1lIIllllIl11I1lllI1I1l(var1);
      var3 = this.Il1Il1lIIl11I1lIlIlI1llll(var3);
      StringBuilder var4 = new StringBuilder();

      for (char var8 : var3.toCharArray()) {
         if (this.Rf.II1Il11l111II11IIl(var8)) {
            var4.append(var8);
         }
      }

      String var10 = var4.toString();
      if (this.text.length() + var10.length() > this.maxLength) {
         int var11 = this.maxLength - this.text.length();
         if (var11 <= 0) {
            return 0;
         }

         var10 = var10.substring(0, Math.min(var11, var10.length()));
      }

      StringBuilder var12 = new StringBuilder();
      boolean var13 = false;

      for (int var14 = 0; var14 < this.text.length(); var14++) {
         if (var14 == var2) {
            var13 = true;
            var12.append(var10);
         }

         var12.append(this.text.charAt(var14));
      }

      if (!var13) {
         var12.append(var10);
      }

      this.text = var12.toString();
      return var10.length();
   }

   private List<String> Ill111IlI11l(int var1, String var2) {
      TextBox.l1I1IlllIlI var3 = this.Rh;
      if (var3.RE[var1] == this.font && var3.RD[var1] == this.width && var2.equals(var3.RA[var1])) {
         return var3.RF[var1];
      }

      List var4 = Collections.unmodifiableList(this.IlI11lIIlIl1Il1I1lI(var2));
      var3.RA[var1] = var2;
      var3.RD[var1] = this.width;
      var3.RE[var1] = this.font;
      var3.RF[var1] = var4;
      return var4;
   }

   private String IIIll1lIIllllIl11I1lllI1I1l(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         return switch (this.Rf) {
            case Rj, Rk, Rl, Rm -> lIIl11l111lIIl1ll(var1, Ra);
            default -> var1;
         };
      } else {
         return var1;
      }
   }

   @Generated
   public void I1lIl1II11ll111l1lI1Il(boolean var1) {
      this.selected = var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean charTyped(char var1, int var2) {
      if (!this.selected) {
         return false;
      }

      this.Re = System.currentTimeMillis();
      this.cursor = MathHelper.clamp(this.cursor, 0, this.text.length());
      if (this.Rb) {
         this.text = "";
         this.cursor = 0;
         this.Rb = false;
      }

      this.cursor = this.cursor + this.lIIIlI1III1(Character.toString(var1), this.cursor);
      this.cursor = MathHelper.clamp(this.cursor, 0, this.text.length());
      return true;
   }

   @Generated
   public void II1Il11l111II11IIl(TextBox.IllI1l1l1 var1) {
      this.Rg = var1;
   }

   @Generated
   public void ll1l1111ll1llII11llI11llIIII1(float var1) {
      this.scrollOffset = var1;
   }

   @Generated
   public void CancellableEvent(boolean var1) {
      this.multiline = var1;
   }

   @Generated
   public void setMaxLength(int var1) {
      this.maxLength = var1;
   }

   @Generated
   public Font Illl111IlllIlllI1IIII1l11() {
      return this.font;
   }

   public boolean keyPressed(int var1, int var2, int var3) {
      if (!this.selected) {
         return false;
      }

      if (var1 == 256) {
         this.selected = false;
         return true;
      }

      if (var1 == 257) {
         if (this.multiline) {
            this.lIIIlI1III1("\n", this.cursor);
            this.cursor++;
            this.Re = System.currentTimeMillis();
         } else {
            this.selected = false;
         }

         return true;
      } else {
         this.Re = System.currentTimeMillis();
         this.cursor = MathHelper.clamp(this.cursor, 0, this.text.length());
         if (InputUtil.isKeyPressed(GC.getWindow(), 341)) {
            if (var1 == 86) {
               String var4 = GC.keyboard.getClipboard();
               if (this.Rb) {
                  this.text = "";
                  this.cursor = 0;
                  this.Rb = false;
               }

               this.cursor = this.cursor + this.lIIIlI1III1(var4, this.cursor);
               this.Rb = false;
            } else if (var1 == 65) {
               this.Rb = true;
               this.cursor = this.text.length();
            } else if (var1 == 67 && this.selected && this.Rb) {
               GC.keyboard.setClipboard(this.text);
            }
         } else if (var1 == 261 && !this.text.isEmpty()) {
            this.IlllI11IlII1llIllll1(this.cursor + 1);
            this.Rb = false;
         } else if (var1 == 259 && !this.text.isEmpty()) {
            if (this.Rb) {
               this.text = "";
               this.cursor = 0;
               this.Rb = false;
            } else {
               this.IlllI11IlII1llIllll1(this.cursor);
               this.cursor--;
               if (InputUtil.isKeyPressed(GC.getWindow(), 341)) {
                  while (!this.text.isEmpty() && this.cursor > 0) {
                     this.IlllI11IlII1llIllll1(this.cursor);
                     this.cursor--;
                  }
               }
            }
         } else if (var1 == 262) {
            this.cursor++;
            if (InputUtil.isKeyPressed(GC.getWindow(), 341)) {
               this.cursor = this.text.length();
            }

            this.Rb = false;
         } else if (var1 == 263) {
            this.cursor--;
            if (InputUtil.isKeyPressed(GC.getWindow(), 341)) {
               this.cursor = 0;
            }

            this.Rb = false;
         } else if (var1 == 269) {
            this.cursor = this.text.length();
            this.Rb = false;
         } else if (var1 == 268) {
            this.cursor = 0;
            this.Rb = false;
         }

         this.cursor = MathHelper.clamp(this.cursor, 0, this.text.length());
         return true;
      }
   }

   public TextBox(Vector2f var1, Font var2, String var3, float var4) {
      this.font = var2;
      this.IlI11l1I1III1I1Ill1lI1I = var3;
      this.width = var4;
      this.Rd = var1;
   }

   public boolean lI11l1ll1IlII1lllI11Il1IlI() {
      return false;
   }

   private List<String> IlI11lIIlIl1Il1I1lI(String var1) {
      ArrayList var2 = new ArrayList();
      StringBuilder var3 = new StringBuilder();

      for (int var4 = 0; var4 < var1.length(); var4++) {
         char var5 = var1.charAt(var4);
         if (var5 == '\n') {
            var2.add(var3.toString());
            var3.setLength(0);
         } else {
            if (!var3.isEmpty() && this.font.width(var3.toString() + var5) > this.width) {
               var2.add(var3.toString());
               var3.setLength(0);
            }

            var3.append(var5);
         }
      }

      var2.add(var3.toString());
      return var2;
   }

   @Generated
   public float I11111ll11III1l11Il1lIllIII1l1() {
      return this.Rc;
   }

   @Generated
   public TextBox.II1Il11l111II11IIl lI11l1ll1IlII1lllI11Il1IlI_R1() {
      return this.Rf;
   }

   @Generated
   public void HookManager(long var1) {
      this.Re = var1;
   }

   @Generated
   public void II1Il11l111II11IIl(Font var1) {
      this.font = var1;
   }

   @Generated
   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + (this.isSelected() ? 79 : 97);
      var2 = var2 * 59 + (this.lll1I11Illll111lIIlllII() ? 79 : 97);
      var2 = var2 * 59 + this.getCursor();
      var2 = var2 * 59 + Float.floatToIntBits(this.I11111ll11III1l11Il1lIllIII1l1());
      var2 = var2 * 59 + Float.floatToIntBits(this.getWidth());
      var2 = var2 * 59 + Float.floatToIntBits(this.getHeight());
      var2 = var2 * 59 + (this.l11l1Il1I1I1IlI1l11l1l1ll1() ? 79 : 97);
      long var3 = this.III1Ill11I1l1III();
      var2 = var2 * 59 + (int)(var3 >>> 32 ^ var3);
      var2 = var2 * 59 + this.IlII1I1Ill1IIlll111I1Il11lI1I();
      var2 = var2 * 59 + Float.floatToIntBits(this.I1lI1l11I1llI1ll());
      var2 = var2 * 59 + (this.lIl1111llll1llIl11l1ll() ? 79 : 97);
      String var5 = this.getText();
      var2 = var2 * 59 + (var5 == null ? 43 : var5.hashCode());
      Font var6 = this.Illl111IlllIlllI1IIII1l11();
      var2 = var2 * 59 + (var6 == null ? 43 : var6.hashCode());
      Vector2f var7 = this.lIlIIlIII1();
      var2 = var2 * 59 + (var7 == null ? 43 : var7.hashCode());
      String var8 = this.Il1l1l1lIll11Il111IlIIlIIll();
      var2 = var2 * 59 + (var8 == null ? 43 : var8.hashCode());
      TextBox.II1Il11l111II11IIl var9 = this.lI11l1ll1IlII1lllI11Il1IlI_R1();
      var2 = var2 * 59 + (var9 == null ? 43 : var9.hashCode());
      TextBox.IllI1l1l1 var10 = this.lIl1IlI();
      var2 = var2 * 59 + (var10 == null ? 43 : var10.hashCode());
      Animation var11 = this.Illlll111();
      return var2 * 59 + (var11 == null ? 43 : var11.hashCode());
   }

   private void IlllI11IlII1llIllll1(int var1) {
      StringBuilder var2 = new StringBuilder();

      for (int var3 = 0; var3 < this.text.length(); var3++) {
         if (var3 != var1 - 1) {
            var2.append(this.text.charAt(var3));
         }
      }

      this.text = var2.toString();
   }

   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      Vector2f var6 = this.lIlIIlIII1();
      float var7 = this.multiline ? Math.max(this.font.height(), this.height) : this.font.height();
      this.selected = var5.II11llI1lllIII11llIIllIIIIl() == 0 && lIlIIlI1IlllI11.l1I1IlllIlI(var1, var3, var6.x(), var6.y() - 3.0F, this.width, var7 + 6.0F);
      if (this.selected) {
         this.Rb = false;
         if (!this.multiline) {
            this.I1Il11lI11lIIll1l(var1);
         }
      }

      return this.selected;
   }

   private String llIIII1Il1IIIIlI111ll1lIIlll(String var1) {
      if (var1 != null && !var1.isEmpty() && !(this.width <= 0.0F) && !(this.font.width(var1) <= this.width)) {
         int var2 = var1.length();

         while (var2 > 0 && this.font.width(var1.substring(0, var2)) > this.width) {
            var2--;
         }

         return var1.substring(0, var2);
      } else {
         return var1 == null ? "" : var1;
      }
   }

   @Generated
   public void II1Il11l111II11IIl(Animation var1) {
      this.ll1l1111ll1llII11llI11llIIII1 = var1;
   }

   @Generated
   public boolean lll1I11Illll111lIIlllII() {
      return this.Rb;
   }

   private String Il1Il1lIIl11I1lIlIlI1llll(String var1) {
      if (var1 != null && !var1.isEmpty() && this.Rg != TextBox.IllI1l1l1.RG) {
         StringBuilder var2 = new StringBuilder(var1.length());

         for (int var3 = 0; var3 < var1.length(); var3++) {
            char var4 = var1.charAt(var3);
            if (!Character.isWhitespace(var4)) {
               var2.append(var4);
            }
         }

         return var2.toString();
      } else {
         return var1;
      }
   }

   public void II1Il11l111II11IIl(CustomDrawContext var1, float var2, float var3, Color var4, Color var5) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      this.Rd = new Vector2f(var2, var3);
      this.cursor = MathHelper.clamp(this.cursor, 0, this.text.length());
      this.Rc = var2;
      boolean var6 = this.isEmpty();
      if (this.multiline) {
         this.II1Il11l111II11IIl(var1, var2, var3, var4, var5, var6);
      } else {
         String var7 = this.masked ? "*".repeat(this.text.length()) : this.text;
         float var8 = this.width;
         TextBox.l1I1IlllIlI var9 = this.Rh;
         int var10;
         int var11;
         if (var9.Rx == this.font && var9.Rw == this.cursor && var9.Rv == this.masked && var9.Il1111l1llI11l == var8 && this.text.equals(var9.Ru)) {
            var10 = var9.Ry;
            var11 = var9.Rz;
         } else {
            var10 = 0;

            while (this.font.width(var7.substring(var10, this.cursor)) > var8) {
               var10++;
            }

            var11 = this.cursor;

            while (var11 < var7.length() && this.font.width(var7.substring(var10, var11 + 1)) <= var8) {
               var11++;
            }

            var9.Ru = this.text;
            var9.Rv = this.masked;
            var9.Rw = this.cursor;
            var9.Il1111l1llI11l = var8;
            var9.Rx = this.font;
            var9.Ry = var10;
            var9.Rz = var11;
         }

         String var12 = var7.substring(var10, var11);
         if (this.Rb && !var12.isEmpty()) {
            var1.drawRect(var2 - 1.0F, var3 - 1.0F, Math.min(this.font.width(var12), var8) + 2.0F, this.font.height() + 2.0F, var5.I1lllIIlIlll(0.5F));
         }

         if (var6) {
            var1.drawText(this.font, this.llIIII1Il1IIIIlI111ll1lIIlll(this.IlI11l1I1III1I1Ill1lI1I), var2, var3, var5);
         } else {
            var1.drawText(this.font, var12, var2, var3, var4);
         }

         if (this.selected && System.currentTimeMillis() - this.Re > 200L) {
            float var13 = var6 ? 0.0F : this.font.width(var7.substring(var10, this.cursor));
            float var14 = this.Rc + Math.min(var13, this.width);
            this.ll1l1111ll1llII11llI11llIIII1.IllI1l1l1(250L);
            var1.drawRect(
               var14,
               var3 - 1.0F,
               1.0F,
               this.font.height() + 2.0F,
               var4.I1lllIIlIlll(
                  this.ll1l1111ll1llII11llI11llIIII1
                     .II1Il11l111II11IIl(
                        this.ll1l1111ll1llII11llI11llIIII1.I1IlII1l1l1lll() == 0.2F
                           ? 1.0F
                           : (this.ll1l1111ll1llII11llI11llIIII1.I1IlII1l1l1lll() == 1.0F ? 0.2F : this.ll1l1111ll1llII11llI11llIIII1.ll1lI11I11l1Il1II())
                     )
               )
            );
         }
      }
   }

   @Generated
   public boolean isSelected() {
      return this.selected;
   }

   @Generated
   public void l1l11lll1IIIlll11I1IIlI(String var1) {
      this.IlI11l1I1III1I1Ill1lI1I = var1;
   }

   @Generated
   public String getText() {
      return this.text;
   }

   @Generated
   public void setWidth(float var1) {
      this.width = var1;
   }

   @Generated
   public String Il1l1l1lIll11Il111IlIIlIIll() {
      return this.IlI11l1I1III1I1Ill1lI1I;
   }

   public enum II1Il11l111II11IIl {
      Ri,
      Rj,
      Rk,
      Rl,
      Rm,
      Rn,
      Ro,
      Rp;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public boolean II1Il11l111II11IIl(char var1) {
         return switch (this) {
            case Ri -> true;
            case Rj -> Character.isLetter(var1) && var1 <= 127 && Character.isAlphabetic(var1);
            case Rk -> Character.isLetterOrDigit(var1) && var1 <= 127;
            case Rl -> Character.isLetterOrDigit(var1) && var1 <= 127 || var1 == '_';
            case Rm -> Character.isLetterOrDigit(var1) && var1 <= 127 || var1 == '.' || var1 == ':' || var1 == '-' || var1 == '_';
            case Rn -> String.valueOf(var1).matches("[А-Яа-яЁё]");
            case Ro -> Character.isDigit(var1);
            case Rp -> Character.isDigit(var1) || var1 == '-' || var1 == '.' || var1 == ',';
         };
      }
   }

   public enum IllI1l1l1 {
      RG,
      RH;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1I1IlllIlI {
      private static final int Rr = 0;
      private static final int Rs = 1;
      private static final int Rt = 2;
      private String Ru;
      private boolean Rv;
      private int Rw = -1;
      private float Il1111l1llI11l;
      private Font Rx;
      private int Ry;
      private int Rz;
      private final String[] RA = new String[3];
      private final float[] RD = new float[3];
      private final Font[] RE = new Font[3];
      private final List<String>[] RF = new List[3];
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
