package org.zenith.client.screens.nlgui.panel;

import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;
import net.minecraft.util.math.MathHelper;
import org.zenith.Color;
import org.zenith.I11lI1lI1llI1ll1Il11111;
import org.zenith.I1lIl1lIIl1l111lllIlIIlIIlI1;
import org.zenith.II11IlIlIlI1ll1;
import org.zenith.CloudManager;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.StringSetting;
import org.zenith.lIIlIlll1IlIl1;
import org.zenith.ModeSetting;
import org.zenith.CloudSocial;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.HoverInfo;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.II1Il11l111II11IIl;
import org.zenith.utility.render.display.base.MojangApi;

public class VoiceSectionPanel extends SectionPanel {
   private static final float HERO_HEIGHT = 40.0F;
   private static final float METER_ROW = 16.0F;
   private static final float PICKER_HEIGHT = 28.0F;
   private static final float TILE_HEIGHT = 30.0F;
   private static final float FRIEND_HEIGHT = 18.0F;
   private static final float DEVICE_ROW_HEIGHT = 15.0F;
   private static final int METER_SEGMENTS = 32;
   private static final long REOPEN_GAP_MS = 400L;
   private static final long PING_EVERY_MS = 2000L;
   private static final int PICKER_NONE = -1;
   private static final int PICKER_INPUT = 0;
   private static final int PICKER_OUTPUT = 1;
   private static final Color RADIO = new Color(-10443270);
   private static final Color LIVE = new Color(-495247);
   private final Animation enterWave = new Animation(560L, 1.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation asideWave = new Animation(560L, 1.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation listWave = new Animation(380L, 1.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation toggleKnob = new Animation(180L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation heroOn = new Animation(260L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation testOn = new Animation(220L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Animation meterFill = new Animation(70L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final StringSetting guiVoiceRoomName = new StringSetting(
      "gui.voice.room.name", "gui.voice.room.name.desc", "", "gui.voice.room.name.empty", StringSetting.II1Il11l111II11IIl.lIIl1llIlI1I11Il1I1Illll(24)
   );
   private final StringSetting code = new StringSetting(
      "gui.voice.room.code", "gui.voice.room.code.desc", "", "gui.voice.room.code.empty", StringSetting.II1Il11l111II11IIl.lIIl1llIlI1I11Il1I1Illll(8)
   );
   private final Map<String, Animation> hover = new HashMap<>();
   private final Map<String, Animation> pick = new HashMap<>();
   private final Map<String, Integer> hoveredTile = new HashMap<>();
   private int openPicker = -1;
   private String lastSignature = "";
   private long lastTickAt;
   private long lastPingAt;
   private int order;
   private int asideOrder;
   private float breath;
   private float meterPeak;
   private long meterPeakAt;
   private static final int __avt = __aetherealVaultGate();

   private void deviceList(lIIlIlll1IlIl1 var1, String var2) {
      String var3 = t("gui.voice.device.default") + (var2.isEmpty() ? "" : " · " + var2);
      this.deviceRow(0, var3, "", var1, t("gui.voice.device.auto.desc"));
      List var4 = var1.getValues();

      for (int var5 = 1; var5 < var4.size(); var5++) {
         String var6 = ((ModeSetting.II1Il11l111II11IIl)var4.get(var5)).getKey();
         this.deviceRow(var5, I11lI1lI1llI1ll1Il11111.display(var6), var6, var1, "");
      }

      this.asideCustom(GuiStyle.PADDING.intValue(), (var0, var1x, var2x, var3x, var4x, var5x, var6x, var7) -> {});
   }

   private static void plate(
      org.zenith.utility.render.display.base.Animation var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8
   ) {
      var0.drawRoundedRect(
         var1,
         var2,
         var3,
         var4,
         II1Il11l111II11IIl.RenderScreenEvent(4.0F),
         var8.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * (0.45F + 0.25F * var5 + 0.3F * var6))
      );
      if (var6 > 0.002F) {
         float var9 = (var3 - 8.0F) * var6;
         var0.drawRoundedRect(
            var1 + (var3 - var9) / 2.0F,
            var2 + var4 - 2.0F,
            var9,
            1.5F,
            II1Il11l111II11IIl.RenderScreenEvent(0.75F),
            var8.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * var6)
         );
      }
   }

   private float pick(String var1, boolean var2) {
      return this.pick.computeIfAbsent(var1, var0 -> new Animation(180L, 0.0F, Ill111IlI11l.ll1I1II1Il)).II1Il11l111II11IIl(var2 ? 1.0F : 0.0F);
   }

   private float hover(String var1, boolean var2) {
      return this.hover
         .computeIfAbsent(var1, var0 -> new Animation(120L, 0.0F, Ill111IlI11l.ll1I1II1Il))
         .II1Il11l111II11IIl(var2 ? 1.0F : 0.0F);
   }

   private static void chevron(
      org.zenith.utility.render.display.base.Animation var0, float var1, float var2, float var3, Color var4
   ) {
      float var5 = 3.2F;
      var0.pushMatrix();
      var0.getMatrices().translate(var1 + 2.5F, var2);
      var0.getMatrices().rotate((float)(Math.PI * var3));

      for (byte var6 = -1; var6 <= 1; var6 += 2) {
         var0.pushMatrix();
         var0.getMatrices().rotate((float)Math.toRadians(45 * var6));
         var0.drawRect(-0.5F, -var5 + 0.6F, 1.0F, var5, var4);
         var0.popMatrix();
      }

      var0.popMatrix();
   }

   private void choice(String var1, List<VoiceSectionPanel.Tile> var2, IntSupplier var3, IntConsumer var4) {
      int var5 = this.order++;
      this.custom(
         30.0F,
         (var5x, var6, var7, var8, var9, var10, var11, var12) -> {
            float var13 = wave(this.enterWave, var5);
            if (!(var13 <= 0.002F)) {
               var11 *= var13;
               var8 += (1.0F - var13) * 8.0F;
               float var14 = 4.0F;
               float var15 = var8 + 8.0F;
               float var16 = (var10 - 16.0F - var14 * (var2.size() - 1)) / var2.size();
               int var17 = -1;

               for (int var18 = 0; var18 < var2.size(); var18++) {
                  VoiceSectionPanel.Tile var19 = (VoiceSectionPanel.Tile)var2.get(var18);
                  float var20 = var15 + var18 * (var16 + var14);
                  float var21 = var9 + 2.0F;
                  float var22 = 26.0F;
                  boolean var23 = new MojangApi(var20, var21, var16, var22).contains(var6, var7);
                  if (var23) {
                     var17 = var18;
                     HoverInfo.request(t(var19.title()), t(var19.note()));
                  }

                  String var24 = var1 + ":" + var18;
                  float var25 = this.pick(var24, var3.getAsInt() == var18);
                  float var26 = this.hover(var24, var23);
                  plate(var5x, var20, var21, var16, var22, var26, var25, var11, var12);
                  Font var27 = Fonts.NEW_MEDIUM.getFont(5.2F);
                  Font var28 = Fonts.NEW_REGULAR.getFont(4.7F);
                  float var29 = var16 - 10.0F;
                  float var30 = var26 * 1.5F;
                  float var31 = 9.0F;
                  var19.icon()
                     .draw(
                        var5x,
                        var20 + 5.0F + var30,
                        var21 + 4.0F + (var27.height() - 6.0F) / 2.0F,
                        var12.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var12.getPrimaryColor().lI11lIl11Il11111llll(), var25).I1lllIIlIlll(var11)
                     );
                  var5x.drawText(
                     var27,
                     fitText(var27, t(var19.title()), var29 - var31),
                     var20 + 5.0F + var30 + var31,
                     var21 + 4.0F,
                     var12.getTextSecondary()
                        .lI11lIl11Il11111llll()
                        .IllI1l1l1(var12.getTextEnable().lI11lIl11Il11111llll(), Math.max(var25, var26 * 0.6F))
                        .I1lllIIlIlll(var11)
                  );
                  var5x.drawText(
                     var28,
                     fitText(var28, t(var19.note()), var29),
                     var20 + 5.0F + var30,
                     var21 + 4.0F + var27.height() + 2.5F,
                     var12.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var11)
                  );
               }

               this.hoveredTile.put(var1, var17);
            }
         },
         () -> {
            int var4x = this.hoveredTile.getOrDefault(var1, -1);
            if (var4x >= 0 && var4x != var3.getAsInt()) {
               var4.accept(var4x);
               this.invalidate();
            }
         },
         null
      );
   }

   private void listeners(II11IlIlIlI1ll1 var1) {
      List var2 = var1.Ill1Il1II1I11ll1111I1ll1lIllI();
      this.caption(t("gui.voice.caption.friends") + " · " + var2.size(), MenuGlyph.FRIENDS);

      for (I1lIl1lIIl1l111lllIlIIlIIlI1 var4 : var2) {
         this.friendRow(var1, var4);
      }

      if (var2.isEmpty()) {
         this.hint(t("gui.voice.friends.empty"));
         this.step(1, t("gui.voice.howto.1"));
         this.step(2, t("gui.voice.howto.2"));
         this.step(3, t("gui.voice.howto.3"));
      }
   }

   @Override
   protected String headerTitle() {
      if (__avt == 23070) {
         return "Voice";
      } else {
         throw new IllegalStateException();
      }
   }

   private static float wave(Animation var0, int var1) {
      float var2 = var0.II1Il11l111II11IIl(1.0F);
      return MathHelper.clamp((var2 - var1 * 0.07F) / 0.5F, 0.0F, 1.0F);
   }

   private void picker(II11IlIlIlI1ll1 var1, int var2) {
      int var3 = this.asideOrder++;
      boolean var4 = var2 == 0;
      String var5 = "picker:" + var2;
      this.asideCustom(
         28.0F,
         (var6, var7, var8, var9, var10, var11, var12, var13) -> {
            float var14 = wave(this.asideWave, var3);
            if (!(var14 <= 0.002F)) {
               var12 *= var14;
               var9 += (1.0F - var14) * 6.0F;
               float var15 = var9 + 8.0F;
               float var16 = var10 + 2.0F;
               float var17 = var11 - 16.0F;
               float var18 = 24.0F;
               boolean var19 = new MojangApi(var15, var16, var17, var18).contains(var7, var8);
               if (var19) {
                  HoverInfo.request(t(var4 ? "gui.voice.input" : "gui.voice.output"), t(var4 ? "gui.voice.input.desc" : "gui.voice.output.desc"));
               }

               float var20 = this.hover(var5, var19);
               float var21 = this.pick(var5, this.openPicker == var2);
               plate(var6, var15, var16, var17, var18, var20, var21, var12, var13);
               Font var22 = Fonts.NEW_MEDIUM.getFont(4.3F);
               Font var23 = Fonts.NEW_MEDIUM.getFont(5.0F);
               float var24 = var15 + 6.0F;
               Color var25 = var13.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var12);
               (var4 ? MenuGlyph.MIC : MenuGlyph.SOUND).draw(var6, var24, var16 + 3.5F, var25);
               var6.drawText(
                  var22, HoverInfo.spaced(t(var4 ? "gui.voice.input" : "gui.voice.output").toUpperCase(Locale.ROOT)), var24 + 9.0F, var16 + 4.5F, var25
               );
               String var26 = var4 ? var1.inputName() : var1.llllIll11l1I111III();
               if (var26.isEmpty()) {
                  var26 = t("gui.voice.device.none");
               }

               var6.drawText(
                  var23,
                  fitText(var23, var26, var17 - 12.0F - 10.0F),
                  var24 + var20 * 1.5F,
                  var16 + var18 - var23.height() - 4.0F,
                  var13.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var12)
               );
               chevron(
                  var6,
                  var15 + var17 - 10.0F,
                  var16 + var18 / 2.0F,
                  var21,
                  var13.getTextTertiary()
                     .lI11lIl11Il11111llll()
                     .IllI1l1l1(var13.getTextEnable().lI11lIl11Il11111llll(), Math.max(var20, var21))
                     .I1lllIIlIlll(var12)
               );
            }
         },
         () -> {
            if (this.openPicker == var2) {
               this.openPicker = -1;
            } else {
               var1.l1Il11l1l1();
               this.openPicker = var2;
               restart(this.listWave);
            }

            this.invalidate();
         },
         null
      );
      if (this.openPicker == var2) {
         this.deviceList(
            var4 ? var1.input : var1.output,
            var4 ? var1.l1Illl1llI1IIl1ll1lIIlIllll11I() : var1.III1lIIllIl1lI1lIll11I1l()
         );
      }
   }

   @Override
   protected float captionFontSize() {
      return 4.6F;
   }

   private void deviceRow(int var1, String var2, String var3, lIIlIlll1IlIl1 var4, String var5) {
      String var6 = "device:" + var3;
      this.asideCustom(
         15.0F,
         (var7, var8, var9, var10, var11, var12, var13, var14) -> {
            float var15 = wave(this.listWave, var1);
            if (!(var15 <= 0.002F)) {
               var13 *= var15;
               float var16 = (1.0F - var15) * -4.0F;
               float var17 = var10 + 8.0F + 2.0F;
               float var18 = var12 - 16.0F - 2.0F;
               float var19 = var11 + 1.0F + var16;
               float var20 = 13.0F;
               boolean var21 = new MojangApi(var17, var19, var18, var20).contains(var8, var9);
               boolean var22 = var3.equals(var4.I11l1llII1Il());
               float var23 = this.hover(var6, var21);
               float var24 = this.pick(var6, var22);
               var7.drawRoundedRect(
                  var17,
                  var19,
                  var18,
                  var20,
                  II1Il11l111II11IIl.RenderScreenEvent(3.0F),
                  var14.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var13 * Math.max(var24 * 0.8F, var23 * 0.45F))
               );
               if (var21 && !var5.isEmpty()) {
                  HoverInfo.request(var2, var5);
               }

               Font var25 = Fonts.NEW_MEDIUM.getFont(5.01F);
               float var26 = 4.0F;
               float var27 = var19 + var20 / 2.0F;
               var7.drawRoundedRect(
                  var17 + 5.0F,
                  var27 - var26 / 2.0F,
                  var26,
                  var26,
                  II1Il11l111II11IIl.RenderScreenEvent(var26 / 2.0F),
                  var14.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var13 * 0.5F)
               );
               if (var24 > 0.01F) {
                  float var28 = var26 * var24;
                  var7.drawRoundedRect(
                     var17 + 5.0F + (var26 - var28) / 2.0F,
                     var27 - var28 / 2.0F,
                     var28,
                     var28,
                     II1Il11l111II11IIl.RenderScreenEvent(var28 / 2.0F),
                     var14.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var13)
                  );
               }

               var7.drawText(
                  var25,
                  fitText(var25, var2, var18 - 18.0F),
                  var17 + 13.0F + var23 * 1.5F,
                  var27 - var25.height() / 2.0F,
                  var14.getTextSecondary()
                     .lI11lIl11Il11111llll()
                     .IllI1l1l1(var14.getTextEnable().lI11lIl11Il11111llll(), Math.max(var24, var23))
                     .I1lllIIlIlll(var13)
               );
            }
         },
         () -> {
            var4.ll1I1lI1l11ll(var3);
            this.openPicker = -1;
            this.invalidate();
         },
         null
      );
   }

   @Override
   public boolean hasHeaderSearch() {
      return false;
   }

   private void drawToggle(
      org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, boolean var5, float var6, ZenithStyle var7
   ) {
      float var8 = 10.0F;
      float var9 = this.toggleKnob.II1Il11l111II11IIl(var5 ? 1.0F : 0.0F);
      Color var10 = var7.getTextTertiary()
         .lI11lIl11Il11111llll()
         .I1lllIIlIlll(0.35F)
         .IllI1l1l1(var7.getPrimaryColor().lI11lIl11Il11111llll(), var9);
      var1.drawRoundedRect(var2, var3, var4, var8, II1Il11l111II11IIl.RenderScreenEvent(var8 / 2.0F), var10.I1lllIIlIlll(var6));
      float var11 = var8 - 3.0F;
      float var12 = var2 + 1.5F + (var4 - var11 - 3.0F) * var9;
      var1.drawRoundedRect(
         var12, var3 + 1.5F, var11, var11, II1Il11l111II11IIl.RenderScreenEvent(var11 / 2.0F), new Color(255, 255, 255).I1lllIIlIlll(var6)
      );
   }

   private static String fitText(Font var0, String var1, float var2) {
      if (var2 <= 0.0F) {
         return "";
      }

      if (var0.width(var1) <= var2) {
         return var1;
      }

      String var3 = "…";
      int var4 = var1.length();

      while (var4 > 0 && var0.width(var1.substring(0, var4) + var3) > var2) {
         var4--;
      }

      return var4 == 0 ? "" : var1.substring(0, var4) + var3;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void hint(String var1) {
      Font var2 = Fonts.NEW_REGULAR.getFont(4.8F);
      List var3 = wrapText(var1, var2, this.mainWidth() - 16.0F, 4);
      float var4 = var2.height() + 2.0F;
      int var5 = this.order++;
      this.custom(var3.size() * var4 + GuiStyle.PADDING.intValue(), (var5x, var6, var7, var8, var9, var10, var11, var12) -> {
         float var13 = wave(this.enterWave, var5);
         float var14 = var9 + 2.0F;

         for (String var16 : var3) {
            var5x.drawText(var2, var16, var8 + 8.0F + (1.0F - var13) * 8.0F, var14, var12.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var11 * var13));
            var14 += var4;
         }
      });
   }

   private static void select(ModeSetting var0, int var1) {
      var0.getValues().get(var1).IIllI1lIlI11II1IllI();
   }

   private static void restart(Animation var0) {
      var0.reset(0.0F);
      var0.IllI1l1l1(1.0F);
   }

   private void friendRow(II11IlIlIlI1ll1 var1, I1lIl1lIIl1l111lllIlIIlIIlI1 var2) {
      int var3 = this.order++;
      String var4 = II11IlIlIlI1ll1.l1I1IlllIlI(var2);
      this.custom(
         18.0F,
         (var5, var6, var7, var8, var9, var10, var11, var12) -> {
            float var13 = wave(this.enterWave, var3);
            if (!(var13 <= 0.002F)) {
               var11 *= var13;
               var8 += (1.0F - var13) * 6.0F;
               boolean var14 = var1.lIIl111Ill11lIlI11IlIl1lIIIl().llI1l111111I1lll1IIl11lllIIl1(var2.uid());
               boolean var15 = var1.lIIl111Ill11lIlI11IlIl1lIIIl().IIIl1llll1lIIlI1lIlII1l1lI1III(var2.uid());
               Color var16 = var15 ? RADIO : var12.getPrimaryColor().lI11lIl11Il11111llll();
               float var17 = this.pick("talk:" + var2.uid(), var14);
               float var18 = var9 + 9.0F;
               float var19 = 3.0F + var17;
               var5.drawRoundedRect(
                  var8 + 8.0F + (4.0F - var19) / 2.0F,
                  var18 - var19 / 2.0F,
                  var19,
                  var19,
                  II1Il11l111II11IIl.RenderScreenEvent(var19 / 2.0F),
                  var12.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var16, var17).I1lllIIlIlll(var11)
               );
               Font var20 = Fonts.NEW_MEDIUM.getFont(5.0F);
               Font var21 = Fonts.NEW_REGULAR.getFont(4.7F);
               String var22 = var1.II1Il11l111II11IIl(var2);
               float var23 = var8 + 8.0F + 8.0F;
               float var24 = var10 - 16.0F - 8.0F - var21.width(var22) - 18.0F;
               var5.drawText(
                  var20,
                  fitText(var20, var4, var24),
                  var23,
                  var18 - var20.height() / 2.0F,
                  var12.getTextSecondary()
                     .lI11lIl11Il11111llll()
                     .IllI1l1l1(var12.getTextEnable().lI11lIl11Il11111llll(), 0.5F + 0.5F * var17)
                     .I1lllIIlIlll(var11)
               );
               float var25 = var8 + var10 - 8.0F - var21.width(var22);
               if (var17 > 0.01F) {
                  II11IlIlIlI1ll1.II1Il11l111II11IIl(
                     var5, var25 - 14.0F, var18, var1.lIIl111Ill11lIlI11IlIl1lIIIl().IlI11II1l1Ill1lllIl1(var2.uid()), var16.I1lllIIlIlll(var11 * var17)
                  );
               }

               var5.drawText(var21, var22, var25, var18 - var21.height() / 2.0F, var12.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var11));
            }
         }
      );
   }

   private void drawMeter(
      org.zenith.utility.render.display.base.Animation var1,
      II11IlIlIlI1ll1 var2,
      float var3,
      float var4,
      float var5,
      float var6,
      ZenithStyle var7
   ) {
      float var8 = var2.lIIl111Ill11lIlI11IlIl1lIIIl().lIII1I11Il1IlIIlll11llIIlll1l();
      float var9 = this.meterFill.II1Il11l111II11IIl(MathHelper.clamp((var8 + 70.0F) / 60.0F, 0.0F, 1.0F));
      long var10 = System.currentTimeMillis();
      if (var9 >= this.meterPeak) {
         this.meterPeak = var9;
         this.meterPeakAt = var10;
      } else if (var10 - this.meterPeakAt > 500L) {
         this.meterPeak = Math.max(var9, this.meterPeak - 0.012F);
      }

      boolean var12 = var2.activation.lI1IlIl1I11II111l11l(1);
      float var13 = MathHelper.clamp((var2.II11IlllI1111Ill11II() + 70.0F) / 60.0F, 0.0F, 1.0F);
      float var14 = 1.5F;
      float var15 = (var5 - var14 * 31.0F) / 32.0F;
      float var16 = 5.0F;
      int var17 = this.meterPeak > 0.02F ? Math.min(31, (int)(this.meterPeak * 32.0F)) : -1;

      for (int var18 = 0; var18 < 32; var18++) {
         float var19 = (var18 + 0.5F) / 32.0F;
         boolean var20 = var19 <= var9;
         Color var21;
         if (var18 == var17 && !var20) {
            var21 = var7.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(0.55F);
         } else if (!var20) {
            var21 = var7.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(0.22F);
         } else if (var12 && var19 < var13) {
            var21 = var7.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(0.8F);
         } else {
            var21 = var7.getPrimaryColor().lI11lIl11Il11111llll();
         }

         float var22 = var20 ? var16 : var16 - 1.0F;
         var1.drawRoundedRect(
            var3 + var18 * (var15 + var14), var4 + (var16 - var22) / 2.0F, var15, var22, II1Il11l111II11IIl.RenderScreenEvent(1.0F), var21.I1lllIIlIlll(var6)
         );
      }

      if (var12) {
         float var23 = var3 + var5 * var13;
         var1.drawRect(var23 - 0.5F, var4 - 2.0F, 1.0F, var16 + 4.0F, var7.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var6));
      }
   }

   @Override
   public void tick() {
      II11IlIlIlI1ll1 var1 = voice();
      if (var1 != null) {
         long var2 = System.currentTimeMillis();
         if (var2 - this.lastTickAt > 400L) {
            restart(this.enterWave);
            restart(this.asideWave);
         }

         this.lastTickAt = var2;
         if (var2 - this.lastPingAt > 2000L) {
            this.lastPingAt = var2;
            var1.l111IlI1IIIl11I1II1l1l();
         }

         if (var1.lIIIllll1IllI111I1III()) {
            var1.l11l1IlI1IIl1I1l11111l1llI1I();
         }

         StringBuilder var4 = new StringBuilder()
            .append(var1.isEnabled())
            .append(var1.activation.getIndex())
            .append(var1.spatial.isEnabled())
            .append(var1.lIIIllll1IllI111I1III())
            .append(var1.input.getValues().size())
            .append(var1.output.getValues().size());

         for (I1lIl1lIIl1l111lllIlIIlIIlI1 var6 : var1.Ill1Il1II1I11ll1111I1ll1lIllI()) {
            var4.append(';').append(var6.uid());
         }

         CloudManager var7 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().FriendPreferences();
         if (var7 != null) {
            CloudSocial.I1I1lI111lII1 var8 = var7.social().l1I1llll1llIIl11llll();
            var4.append('|')
               .append(var7.ll1l1111ll1llII11llI11llIIII1())
               .append(var1.denoise.isEnabled())
               .append(var8 == null ? "-" : var8.Ill1lI1l1IlI1ll1llll() + var8.ll11IIll1l11l1l1111I1().size())
               .append(var7.social().I1llI1lI1II1l1lI1IlIl())
               .append(var7.social().I11IIllll1l1IllII1l().size());
         }

         String var9 = var4.toString();
         if (!var9.equals(this.lastSignature)) {
            this.lastSignature = var9;
            this.invalidate();
         }
      }
   }

   private static void bigGlyph(
      org.zenith.utility.render.display.base.Animation var0, float var1, float var2, float var3, Color var4
   ) {
      float var5 = 12.0F;
      var0.pushMatrix();
      var0.getMatrices().translate(var1 + var5 / 2.0F, var2 + var5 / 2.0F);
      var0.getMatrices().scale(2.0F * var3, 2.0F * var3);
      MenuGlyph.MIC.draw(var0, -3.0F, -3.0F, var4);
      var0.popMatrix();
   }

   @Override
   protected void build() {
      this.order = 0;
      this.asideOrder = 0;
      II11IlIlIlI1ll1 var1 = voice();
      if (var1 == null) {
         this.hint(t("gui.voice.missing"));
      } else {
         if (!var1.IIll11l1l1Il1I1IlllII11Il111()) {
            var1.l1Il11l1l1();
         }

         this.hero(var1);
         if (!var1.isEnabled()) {
            this.hint(t("gui.voice.off.hint"));
         }

         this.caption("gui.voice.caption.talk", MenuGlyph.KEY);
         this.choice(
            "activation",
            List.of(
               new VoiceSectionPanel.Tile("gui.voice.activation.ptt", "gui.voice.activation.ptt.note", MenuGlyph.KEY),
               new VoiceSectionPanel.Tile("gui.voice.activation.voice", "gui.voice.activation.voice.note", MenuGlyph.MIC)
            ),
            var1.activation::getIndex,
            var1x -> select(var1.activation, var1x)
         );
         if (var1.activation.lI1IlIl1I11II111l11l(0)) {
            this.setting(var1.talkKey);
         } else {
            this.setting(var1.sensitivity);
         }

         this.setting(var1.radioKey);
         this.caption("gui.voice.caption.hear", MenuGlyph.SOUND);
         this.choice(
            "range",
            List.of(
               new VoiceSectionPanel.Tile("gui.voice.range.whisper", "gui.voice.range.whisper.note", MenuGlyph.MINUS),
               new VoiceSectionPanel.Tile("gui.voice.range.normal", "gui.voice.range.normal.note", MenuGlyph.SOUND),
               new VoiceSectionPanel.Tile("gui.voice.range.loud", "gui.voice.range.loud.note", MenuGlyph.LIGHTNING)
            ),
            var1.range::getIndex,
            var1x -> select(var1.range, var1x)
         );
         this.setting(var1.radioVolume);
         this.setting(var1.acceptRadio);
         this.setting(var1.muffle);
         this.listeners(var1);
         this.channels(var1);
         this.buildAside(var1);
      }
   }

   private static String hintLine(II11IlIlIlI1ll1 var0) {
      if (var0.l1lI1I11II11l1111111lIII() != II11IlIlIlI1ll1.IllI1l1l1.I11IlIl11IllIIIll1) {
         return "";
      } else {
         return var0.activation.lI1IlIl1I11II111l11l(0)
            ? t("gui.voice.hint.hold") + " " + II11IlIlIlI1ll1.II1Il11l111II11IIl(var0.talkKey)
            : t("gui.voice.hint.speak");
      }
   }

   static void headerTitle(CloudSocial var0) {
   }

   private void hero(II11IlIlIlI1ll1 var1) {
      int var2 = this.order++;
      String var3 = "hero";
      this.custom(
         56.0F,
         (var4, var5, var6, var7, var8, var9, var10, var11) -> {
            float var12 = wave(this.enterWave, var2);
            if (!(var12 <= 0.002F)) {
               var10 *= var12;
               var7 += (1.0F - var12) * 8.0F;
               float var13 = var7 + 8.0F;
               float var14 = var7 + var9 - 8.0F;
               float var15 = var8 + 3.0F;
               float var16 = 50.0F;
               float var17 = 34.0F;
               boolean var18 = new MojangApi(var13, var15, var14 - var13, var16).contains(var5, var6);
               boolean var19 = var1.isEnabled();
               float var20 = this.heroOn.II1Il11l111II11IIl(var19 ? 1.0F : 0.0F);
               plate(var4, var13, var15, var14 - var13, var16, this.hover("hero", var18), 0.0F, var10, var11);
               var4.drawRoundedRect(
                  var13,
                  var15,
                  var14 - var13,
                  var16,
                  II1Il11l111II11IIl.RenderScreenEvent(4.0F),
                  var11.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var10 * 0.07F * var20)
               );
               boolean var21 = var1.lIIIllll1IllI111I1III();
               float var22 = this.testOn.II1Il11l111II11IIl(var21 ? 1.0F : 0.0F);
               Font var23 = Fonts.NEW_MEDIUM.getFont(4.8F);
               String var24 = t(var21 ? "gui.voice.micTest.stop" : "gui.voice.micTest.start");
               float var25 = 9.0F;
               float var26 = var23.width(var24) + var25 + 12.0F;
               float var27 = 12.0F;
               float var28 = var15 + var17 + 7.0F;
               MojangApi var29 = new MojangApi(var14 - 8.0F - var26, var28 - var27 / 2.0F, var26, var27);
               boolean var30 = var29.contains(var5, var6);
               this.hoveredTile.put(var3, var30 ? 0 : -1);
               if (var30) {
                  HoverInfo.request(t("gui.voice.micTest"), t("gui.voice.micTest.desc"));
               } else if (var18) {
                  HoverInfo.request(t("gui.voice.enabled"), t("gui.voice.enabled.desc"));
               }

               float var31 = this.hover("test:button", var30);
               var4.drawRoundedRect(
                  var29.WeatherRenderer(),
                  var29.WeatherPresets(),
                  var29.width(),
                  var29.height(),
                  II1Il11l111II11IIl.RenderScreenEvent(var27 / 2.0F),
                  var11.getDisableActiveBg().lI11lIl11Il11111llll().I1lllIIlIlll(var10 * (1.2F + var31)).IllI1l1l1(LIVE.I1lllIIlIlll(var10 * 0.85F), var22)
               );
               Color var32 = var11.getTextSecondary()
                  .lI11lIl11Il11111llll()
                  .IllI1l1l1(var11.getTextEnable().lI11lIl11Il11111llll(), var31)
                  .IllI1l1l1(new Color(255, 255, 255), var22)
                  .I1lllIIlIlll(var10);
               float var33 = var29.WeatherRenderer() + (var26 - var23.width(var24) - var25) / 2.0F;
               (var21 ? MenuGlyph.STOP : MenuGlyph.PLAY).draw(var4, var33, var29.WeatherPresets() + (var27 - 6.0F) / 2.0F, var32);
               var4.drawText(var23, var24, var33 + var25, var29.WeatherPresets() + (var27 - var23.height()) / 2.0F, var32);
               this.drawMeter(var4, var1, var13 + 8.0F, var28 - 2.5F, var29.WeatherRenderer() - 8.0F - (var13 + 8.0F), var10, var11);
               II11IlIlIlI1ll1.IllI1l1l1 var34 = var1.l1lI1I11II11l1111111lIII();
               boolean var35 = var34 == II11IlIlIlI1ll1.IllI1l1l1.lI1IlI11IIll111Ill
                  || var34 == II11IlIlIlI1ll1.IllI1l1l1.I11lIIIIlIll11IlIIlll
                  || var34 == II11IlIlIlI1ll1.IllI1l1l1.III1IIl1ll1II1IIllllI11IIll11l;
               float var36 = var35 ? var1.lIIl111Ill11lIlI11IlIl1lIIIl().lIII1I11Il1IlIIlll11llIIlll1l() : -100.0F;
               this.breath = this.breath + (MathHelper.clamp((var36 + 60.0F) / 45.0F, 0.0F, 1.0F) - this.breath) * 0.25F;
               Color var37 = var11.getTextTertiary()
                  .lI11lIl11Il11111llll()
                  .IllI1l1l1(var11.getPrimaryColor().lI11lIl11Il11111llll(), var20);
               float var38 = var13 + 8.0F;
               float var39 = var15 + (var17 - 12.0F) / 2.0F;
               if (this.breath > 0.01F) {
                  float var40 = 18.0F + this.breath * 5.0F;
                  float var41 = var38 + 6.0F;
                  float var42 = var39 + 6.0F;
                  var4.drawRoundedRect(
                     var41 - var40 / 2.0F,
                     var42 - var40 / 2.0F,
                     var40,
                     var40,
                     II1Il11l111II11IIl.RenderScreenEvent(var40 / 2.0F),
                     var11.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var10 * 0.18F * this.breath)
                  );
               }

               bigGlyph(var4, var38, var39, 1.0F + this.breath * 0.12F, var37.I1lllIIlIlll(var10));
               Font var54 = Fonts.NEW_MEDIUM.getFont(6.0F);
               Font var55 = Fonts.NEW_REGULAR.getFont(5.0F);
               float var56 = var13 + 8.0F + 12.0F + 8.0F;
               float var43 = var15 + (var17 - var54.height() - 3.0F - var55.height()) / 2.0F;
               var4.drawText(var54, t("gui.voice.enabled"), var56, var43, var11.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var10));
               float var44 = 3.0F;
               float var45 = var43 + var54.height() + 3.0F;
               float var46 = var35 ? 0.55F + 0.45F * (float)Math.sin(System.currentTimeMillis() / 160.0) : 1.0F;
               var4.drawRoundedRect(
                  var56,
                  var45 + var55.height() / 2.0F - var44 / 2.0F,
                  var44,
                  var44,
                  II1Il11l111II11IIl.RenderScreenEvent(var44 / 2.0F),
                  var1.lIIl1lI1I11II11IIIIlllII1Il1ll().I1lllIIlIlll(var10 * var46)
               );
               String var47 = var19 ? hintLine(var1) : "";
               String var48 = var47.isEmpty() ? var1.lIlIl1l1ll1111lIllIl1lII1l() : var1.lIlIl1l1ll1111lIllIl1lII1l() + " · " + var47;
               int var49 = var1.PacketEvent();
               if (var19 && var49 >= 0) {
                  var48 = var48 + " · " + var49 + " " + t("gui.voice.ms");
               }

               float var50 = 20.0F;
               float var51 = var14 - 8.0F - var50 - 8.0F - (var56 + var44 + 4.0F);
               var4.drawText(
                  var55, fitText(var55, var48, var51), var56 + var44 + 4.0F, var45, var11.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var10)
               );
               this.drawToggle(var4, var14 - 8.0F - var50, var15 + (var17 - 10.0F) / 2.0F, var50, var19, var10, var11);
            }
         },
         () -> {
            if (this.hoveredTile.getOrDefault(var3, -1) == 0) {
               var1.I1lIl1lIIl1l111lllIlIIlIIlI1(!var1.lIIIllll1IllI111I1III());
               this.invalidate();
            } else {
               var1.setEnabled(!var1.isEnabled());
               org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().Animation().ll1IIl1l1IlIIIl();
               this.invalidate();
            }
         },
         null
      );
   }

   private void buildAside(II11IlIlIlI1ll1 var1) {
      this.asideCaption("gui.voice.caption.devices", MenuGlyph.MIC);
      this.picker(var1, 0);
      this.picker(var1, 1);
      this.asideSetting(var1.micGain);
      this.asideSetting(var1.volume);
      this.asideCaption("gui.voice.caption.processing", MenuGlyph.FILTER);
      this.asideSetting(var1.denoise);
      if (var1.denoise.isEnabled()) {
         this.asideSetting(var1.rnnoise);
      }

      this.asideSetting(var1.quality);
      this.asideSetting(var1.spatial);
      if (var1.spatial.isEnabled()) {
         this.asideSetting(var1.hrtf);
      }

      this.asideCaption("gui.voice.caption.display", MenuGlyph.EYE_OFF);
      this.asideSetting(var1.overlay);
      this.asideSetting(var1.heads);
      this.asideCaption("gui.voice.caption.keys", MenuGlyph.KEY);
      this.asideSetting(var1.muteKey);
      this.asideSetting(var1.deafenKey);
      this.asideAction("gui.voice.refresh", MenuGlyph.RESET, () -> t("gui.voice.refresh.value"), () -> {
         var1.l1Il11l1l1();
         this.invalidate();
      }, "gui.voice.refresh.desc");
   }

   @Override
   public void close() {
      II11IlIlIlI1ll1 var1 = voice();
      if (var1 != null) {
         var1.I1lIl1lIIl1l111lllIlIIlIIlI1(false);
      }

      this.openPicker = -1;
      super.close();
   }

   private static II11IlIlIlI1ll1 voice() {
      if (__avt == 23070) {
         return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI() == null ? null : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().I1lIl1lIIl1l111lllIlIIlIIlI1();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   protected MenuGlyph headerIcon() {
      return MenuGlyph.MIC;
   }

   @Override
   protected String sectionDescription() {
      return "gui.voice.desc";
   }

   private void step(int var1, String var2) {
      int var3 = this.order++;
      Font var4 = Fonts.NEW_REGULAR.getFont(4.8F);
      List var5 = wrapText(var2, var4, this.mainWidth() - 16.0F - 13.0F, 3);
      float var6 = var4.height() + 2.0F;
      float var7 = Math.max(12.0F, var5.size() * var6) + 4.0F;
      this.custom(
         var7,
         (var6x, var7x, var8, var9, var10, var11, var12, var13) -> {
            float var14 = wave(this.enterWave, var3);
            if (!(var14 <= 0.002F)) {
               var12 *= var14;
               var9 += (1.0F - var14) * 6.0F;
               float var15 = 9.0F;
               var6x.drawRoundedRect(
                  var9 + 8.0F,
                  var10 + 1.0F,
                  var15,
                  var15,
                  II1Il11l111II11IIl.RenderScreenEvent(var15 / 2.0F),
                  var13.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var12 * 0.85F)
               );
               Font var16 = Fonts.NEW_MEDIUM.getFont(4.8F);
               String var17 = String.valueOf(var1);
               var6x.drawText(
                  var16,
                  var17,
                  var9 + 8.0F + (var15 - var16.width(var17)) / 2.0F,
                  var10 + 1.0F + (var15 - var16.height()) / 2.0F,
                  new Color(255, 255, 255).I1lllIIlIlll(var12)
               );
               float var18 = var10 + 1.0F + (var15 - var4.height()) / 2.0F;

               for (String var20 : var5) {
                  var6x.drawText(var4, var20, var9 + 8.0F + var15 + 4.0F, var18, var13.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var12));
                  var18 += var6;
               }
            }
         }
      );
   }

   private static String lambda$channels$2() {
      return null;
   }

   private void channels(II11IlIlIlI1ll1 var1) {
      CloudManager var2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().FriendPreferences();
      if (var2 != null) {
         CloudSocial var3 = var2.social();
         this.caption("gui.voice.caption.channels", MenuGlyph.MULTIPLAYER);
         if (!var2.ll1l1111ll1llII11llI11llIIII1()) {
            this.hint(t("gui.voice.channels.unsupported"));
         } else {
            this.choice(
               "channel",
               List.of(
                  new VoiceSectionPanel.Tile("gui.voice.channel.near", "gui.voice.channel.near.note", MenuGlyph.GPS),
                  new VoiceSectionPanel.Tile("gui.voice.channel.party", "gui.voice.channel.party.note", MenuGlyph.MULTIPLAYER),
                  new VoiceSectionPanel.Tile("gui.voice.channel.room", "gui.voice.channel.room.note", MenuGlyph.HOME)
               ),
               var1.defaultChannel::getIndex,
               var1x -> select(var1.defaultChannel, var1x)
            );
            this.setting(var1.partyKey);
            this.setting(var1.roomKey);
            this.setting(var1.whisperKey);
            this.setting(var1.channelVolume);
            CloudSocial.I1I1lI111lII1 var4 = var3.l1I1llll1llIIl11llll();
            if (var4 == null) {
               this.setting(this.guiVoiceRoomName);
               this.action("gui.voice.room.create", MenuGlyph.PLUS, () -> t("gui.voice.room.create.value"), () -> {
                  var3.llI1l111111I1lll1IIl11lllIIl1(this.guiVoiceRoomName.getValue() == null ? "" : this.guiVoiceRoomName.getValue());
                  this.invalidate();
               }, "gui.voice.room.create.desc");
               this.setting(this.code);
               this.action("gui.voice.room.join", MenuGlyph.LOGIN, () -> t("gui.voice.room.join.value"), () -> {
                  String var2x = this.code.getValue() == null ? "" : this.code.getValue().strip();
                  if (var2x.length() == 5) {
                     var3.IlI11II1l1Ill1lllIl1(var2x);
                  }

                  this.invalidate();
               }, "gui.voice.room.join.desc");

               for (CloudSocial.lIll1Il1lll111l11l1I1llllI var6 : var3.I11IIllll1l1IllII1l()) {
                  this.row(t("gui.voice.room.invite").replace("{n}", var6.IIlI1I11II1l1l11Il()).replace("{r}", var6.name()))
                     .icon(MenuGlyph.SOUND)
                     .value(() -> t("gui.voice.room.join.value"))
                     .onClick(() -> {
                        var3.IlI11II1l1Ill1lllIl1(var6.Ill1lI1l1IlI1ll1llll());
                        this.invalidate();
                     })
                     .onRightClick(() -> {
                        var3.II1Il11l111II11IIl(var6);
                        this.invalidate();
                     })
                     .description("gui.voice.room.invite.desc")
                     .add();
               }
            } else {
               this.info("gui.voice.room.current", MenuGlyph.HOME, () -> var4.name() + " · " + var4.Ill1lI1l1IlI1ll1llll(), "gui.voice.room.current.desc");
               this.action("gui.voice.room.copy", MenuGlyph.COPY, () -> var4.Ill1lI1l1IlI1ll1llll(), () -> {
                  if (GC.keyboard != null) {
                     GC.keyboard.setClipboard(var4.Ill1lI1l1IlI1ll1llll());
                  }
               }, "gui.voice.room.copy.desc");

               for (CloudSocial.I1lIIII1III1lIlIl1l var13 : var4.ll11IIll1l11l1l1111I1()) {
                  boolean var7 = var1.lIIl111Ill11lIlI11IlIl1lIIIl().llI1l111111I1lll1IIl11lllIIl1(var13.uid());
                  this.info(
                     var13.username(),
                     var13.uid() == var4.IlI11I1llI1IIlIIIIlII1l1() ? MenuGlyph.CROWN : MenuGlyph.PROFILE,
                     () -> var1.lIIl111Ill11lIlI11IlIl1lIIIl().llI1l111111I1lll1IIl11lllIIl1(var13.uid())
                        ? t("gui.voice.room.speaking")
                        : (var13.uid() == var2.llIll1lIlIIlIlII() ? t("gui.party.you") : ""),
                     var7 ? "gui.voice.room.speaking" : "gui.voice.room.member.desc"
                  );
               }

               for (I1lIl1lIIl1l111lllIlIIlIIlI1 var14 : var2.state().l111lIIIIIll11lI1l1lI1llIII()) {
                  boolean var15 = false;

                  for (CloudSocial.I1lIIII1III1lIlIl1l var9 : var4.ll11IIll1l11l1l1111I1()) {
                     if (var9.uid() == var14.uid()) {
                        var15 = true;
                        break;
                     }
                  }

                  if (!var15 && var14.ll1111II11lIlIlI1l1ll1l11II1()) {
                     this.action(
                        t("gui.voice.room.inviteFriend").replace("{n}", II11IlIlIlI1ll1.l1I1IlllIlI(var14)),
                        MenuGlyph.FRIENDS,
                        () -> t("gui.voice.room.inviteFriend.value"),
                        () -> var3.IlIlII1l1lI1I1l1III1llllI1111(var14.uid()),
                        "gui.voice.room.inviteFriend.desc"
                     );
                  }
               }

               this.action("gui.voice.room.leave", MenuGlyph.EXIT, () -> t("gui.voice.room.leave.value"), () -> {
                  var3.l1I1Ill1lI1ll1l111Il();
                  this.invalidate();
               }, "gui.voice.room.leave.desc");
            }

            long var12 = var3.I1llI1lI1II1l1lI1IlIl();
            if (var12 != 0L) {
               this.action(t("gui.voice.whisper.target").replace("{n}", var1.llII1lI1I1l(var12)), MenuGlyph.SOUND, () -> t("gui.voice.whisper.clear"), () -> {
                  var3.NbtItemFilter(0L);
                  this.invalidate();
               }, "gui.voice.whisper.target.desc");
            } else {
               this.hint(t("gui.voice.whisper.hint"));
            }
         }
      }
   }

   public static final class Tile {
      private final String title;
      private final String note;
      private final MenuGlyph icon;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private Tile(String var1, String var2, MenuGlyph var3) {
         this.title = var1;
         this.note = var2;
         this.icon = var3;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.title, this.note, this.icon);
      }

      @Override
      public final String toString() {
         return "Tile[" + "title=" + this.title + ", " + "note=" + this.note + ", " + "icon=" + this.icon + "]";
      }
   }
}
