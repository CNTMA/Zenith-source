/*
 * Decompiled with CFR 0.152.
 */
package org.zenith;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.util.Identifier;
import org.zenith.Color;
import org.zenith.II11IlIlIlI1ll1;
import org.zenith.II1l11Il1IIlIlIIl;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.BooleanSetting;
import org.zenith.lI11lIlllIIlIIl1IlIll1II1;
import org.zenith.ll1lIl1II1IIl1l;
import org.zenith.ll1ll1l1lll1Il11I1I;
import org.zenith.llIllll1I1I11IIII1II11Il;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class l1IIlllI1II11l
extends ll1lIl1II1IIl1l {
    private static final float lIIl1I1IlIl11I = 20.0f;
    private static final float I1ll1IlII1l1I11lI1lllllII = 3.5f;
    private static final float I11IIlIl111111l1 = 13.0f;
    private static final float II111llI1III1II1llI1 = 11.0f;
    private static final float Il1llIlIl;
    private static final String llI11l11l1llIl1II11l1I1IIIIlll = "F";
    private static final String lIlll1l1ll1Il11l1 = "H";
    private static final float llIIl1II1III1lI111I1 = 15.0f;
    private static final float Il1IllIlI111lIllI = 0.22f;
    private static final float l1Il11l11l1I1IIIlI1111l = 7.0f;
    private static final float IIIlIl1llI = 9.0f;
    private static final float IlI1Ill1II1IIlIlIIIl1II1 = 5.0f;
    private static final float I1l111I111I = 2.5f;
    private static final long IllIl1111I = 320L;
    private static final long Il1llI1II1l11lIIIl1IIIl1 = 240L;
    private final BooleanSetting island = new BooleanSetting("module.interface.watermark.island", "module.interface.watermark.island.desc", true);
    private final Map<UUID, II1Il11l111II11IIl> I1IIIII1111lI11lIll11llll1 = new HashMap<UUID, II1Il11l111II11IIl>();
    private final Animation Il1l1lll1Il1II1llIII1l1IIl1 = new Animation(180L, 0.0f, Ill111IlI11l.ClientTickEvent);
    private final Animation IlIlI1IIlllllIII1l = new Animation(320L, 0.0f, Ill111IlI11l.l1IlI1lll);
    private final Animation I11111I1Il1ll11l1 = new Animation(220L, 1.0f, Ill111IlI11l.lII11l11I1lIl11II11II1Il1lll);
    private String l1IIII1Ill1I1lI1111II1I1l1;
    private llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl I1l11lI1Il1II1l;
    private static volatile long lI1Ill1II1I1lIlIlll;
    private static Object fitFont;
    private static float fitSize;
    private static float lIlI1llI1l11II11;
    private static String lIlIlIllII11l1IlllIl1;
    private static String lllIl11Il1I1lIIIIll1llllIlI;
    private static final int __avt = 23070;

    private float IIl1I1111ll11111III11Il1I() {
        return this.x + this.width * 0.22f / 2.0f;
    }

    public static boolean ll1llllllI11ll1IlIl1III() {
        if (__avt == 23070) {
            return l1IIlllI1II11l.ll11lII1() && System.currentTimeMillis() - lI1Ill1II1I1lIlIlll < 500L;
        }
        throw new IllegalStateException();
    }

    public static boolean ll11lII1() {
        if (__avt == 23070) {
            if (!Interface.hr.isEnabled() || l1IIlllI1II11l.GC.player == null || l1IIlllI1II11l.GC.world == null || l1IIlllI1II11l.GC.options.hudHidden) {
                return false;
            }
            for (ll1lIl1II1IIl1l ll1lIl1II1IIl1l2 : Interface.hr.ll1IIlII1Ill()) {
                if (!(ll1lIl1II1IIl1l2 instanceof l1IIlllI1II11l)) continue;
                l1IIlllI1II11l l1IIlllI1II11l2 = (l1IIlllI1II11l)ll1lIl1II1IIl1l2;
                return l1IIlllI1II11l2.isEnabled() && l1IIlllI1II11l2.island.isEnabled() && l1IIlllI1II11l2.lIlI11Ill1IIlIIIIl111l1lIlI();
            }
            return false;
        }
        throw new IllegalStateException();
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    @Override
    public void l1IIl11lI(CustomDrawContext customDrawContext) {
        float f;
        llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl iI1Il11l111II11IIl;
        ZenithStyle zenithStyle = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
        Font font = Fonts.NEW_ICONS.getFont(8.06f);
        Font font2 = Fonts.NEW_ICONS.getFont(5.0f);
        Font font3 = Fonts.NEW_MEDIUM.getFont(6.0f);
        Font font4 = Fonts.NEW_REGULAR.getFont(5.4f);
        String string = "Zenith";
        String string2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI11II1lI11llI1I1lIIl().getUsername();
        String string3 = String.valueOf(GC.getCurrentFps());
        String string4 = lI11lIlllIIlIIl1IlIll1II1.llI111IIII111lIIIll1lI1l();
        long tracers = System.currentTimeMillis();
        lI1Ill1II1I1lIlIlll = this.island.isEnabled() ? tracers : 0L;
        this.l111ll1I11ll1ll1IlIllI();
        llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl iI1Il11l111II11IIl2 = iI1Il11l111II11IIl = this.island.isEnabled() ? llIllll1I1I11IIII1II11Il.lllIlIIIII1l(tracers) : null;
        if (!this.island.isEnabled()) {
            this.IlIlI1IIlllllIII1l.l1I1IlllIlI(0.0f);
            this.Il1l1lll1Il1II1llIII1l1IIl1.l1I1IlllIlI(0.0f);
            this.I11111I1Il1ll11l1.l1I1IlllIlI(1.0f);
            this.l1IIII1Ill1I1lI1111II1I1l1 = null;
            this.I1l11lI1Il1II1l = null;
        }
        float f2 = f = iI1Il11l111II11IIl == null ? 0.0f : 1.0f;
        if (f == 1.0f) {
            this.IlIlI1IIlllllIII1l.II1Il11l111II11IIl(Ill111IlI11l.l1IlI1lll);
            this.IlIlI1IIlllllIII1l.IllI1l1l1(320L);
        } else {
            this.IlIlI1IIlllllIII1l.II1Il11l111II11IIl(Ill111IlI11l.PreRenderTickEvent);
            this.IlIlI1IIlllllIII1l.IllI1l1l1(240L);
        }
        float f3 = this.IlIlI1IIlllllIII1l.II1Il11l111II11IIl(f);
        if (iI1Il11l111II11IIl != null) {
            if (!iI1Il11l111II11IIl.II1llllII1I1lIl1lIl1IlI.equals(this.l1IIII1Ill1I1lI1111II1I1l1)) {
                float f4;
                if (this.l1IIII1Ill1I1lI1111II1I1l1 != null) {
                    this.I11111I1Il1ll11l1.l1I1IlllIlI(0.0f);
                }
                this.Il1l1lll1Il1II1llIII1l1IIl1.l1I1IlllIlI((f4 = iI1Il11l111II11IIl.I1I1lI1Illl1I1Il(tracers)) < 0.0f ? 0.0f : f4);
                this.l1IIII1Ill1I1lI1111II1I1l1 = iI1Il11l111II11IIl.II1llllII1I1lIl1lIl1IlI;
            }
            this.I1l11lI1Il1II1l = iI1Il11l111II11IIl;
        } else if (f3 < 0.01f) {
            this.l1IIII1Ill1I1lI1111II1I1l1 = null;
            this.I1l11lI1Il1II1l = null;
        }
        llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl iI1Il11l111II11IIl3 = iI1Il11l111II11IIl != null ? iI1Il11l111II11IIl : this.I1l11lI1Il1II1l;
        float f5 = iI1Il11l111II11IIl != null ? this.I11111I1Il1ll11l1.II1Il11l111II11IIl(1.0f) : 1.0f;
        float f6 = II1l11Il1IIlIlIIl.dividerWidth();
        this.width = 16.5f + f6 + font3.width(string) + f6 + 11.0f + (float)GuiStyle.PADDING.intValue() + font3.width(string2) + f6 + this.II1Il11l111II11IIl(font2, font3, font4, llI11l11l1llIl1II11l1I1IIIIlll, string3, " fps") + f6 + this.II1Il11l111II11IIl(font2, font3, font4, lIlll1l1ll1Il11l1, string4, " ms") + Il1llIlIl;
        this.height = 20.0f;
        float f7 = 15.0f * f3;
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl4 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(Math.min(Interface.IlIll1l111II1I(), 10.0f));
        boolean bl = f7 > 0.5f && iI1Il11l111II11IIl3 != null;
        float f8 = 20.0f + (bl ? f7 : 0.0f);
        if (bl) {
            float f9 = Math.min(Interface.IlIll1l111II1I(), 7.5f);
            IlI111l1l1IlllIIl111I1Il1IIl.Wp = new float[]{this.IIl1I1111ll11111III11Il1I(), this.y + 20.0f - 9.0f, this.III1111l11l1lIIl1I1II(), f7 + 9.0f, Math.min(f9, f7), this.y + 20.0f, 5.0f};
        }
        boolean bl2 = (Interface.hr.lIIl11111IIlI1lI1Il1I11lI1() || Interface.hr.ll1lII11Il111I1IIll1I()) && IlI111l1l1IlllIIl111I1Il1IIl.Wo;
        boolean bl3 = Interface.hr.lI11IIlII1l11IIll11lllI();
        customDrawContext.drawBlurHudBooleanCheck(this.x, this.y, this.width, f8, 12.0f, iI1Il11l111II11IIl4, Color.Sa, bl2, false);
        customDrawContext.drawRoundedRect(this.x, this.y, this.width, f8, iI1Il11l111II11IIl4, zenithStyle.getHudBackground().lI11lIl11Il11111llll().I1lllIIlIlll(Interface.hr.Il11IIlIIIIllIl()));
        IlI111l1l1IlllIIl111I1Il1IIl.Wp = null;
        if (bl3) {
            customDrawContext.drawBlurHudBooleanCheck(this.x, this.y, this.width, 20.0f, 12.0f, iI1Il11l111II11IIl4, Color.Sa, false, true);
            if (bl && f7 > 2.0f) {
                customDrawContext.drawBlurHudBooleanCheck(this.IIl1I1111ll11111III11Il1I(), this.y + 20.0f - 2.0f, this.III1111l11l1lIIl1I1II(), f7 + 2.0f, 12.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(Math.min(Interface.IlIll1l111II1I(), 7.5f)), Color.Sa, false, true);
            }
        }
        if (bl) {
            this.II1Il11l111II11IIl(customDrawContext, zenithStyle, iI1Il11l111II11IIl3, f7, f3, f5, tracers);
        }
        float f10 = this.x + 3.5f;
        float f11 = this.y + 3.5f;
        customDrawContext.drawRoundedRect(f10, f11, 13.0f, 13.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.9f), zenithStyle.getPrimaryColor().lI11lIl11Il11111llll());
        II1l11Il1IIlIlIIl.II1Il11l111II11IIl(customDrawContext, font, "1", f10, f11, 13.0f, Color.Sa);
        f10 += 13.0f;
        f10 = II1l11Il1IIlIlIIl.II1Il11l111II11IIl(customDrawContext, f10, this.y, 20.0f);
        customDrawContext.drawText(font3, string, f10, this.y + (20.0f - font3.height()) / 2.0f, zenithStyle.getTextEnable().lI11lIl11Il11111llll());
        f10 += font3.width(string);
        f10 = II1l11Il1IIlIlIIl.II1Il11l111II11IIl(customDrawContext, f10, this.y, 20.0f);
        float f12 = this.y + 4.5f;
        customDrawContext.drawPlayerHeadWithRoundedShader(this.lIIlII1lI1II1l1lIIl1II1(), f10, f12, 11.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(5.5f), Color.Sa);
        customDrawContext.drawRoundedBorder(f10 - 1.0f, f12 - 1.0f, 13.0f, 13.0f, 1.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(6.5f), zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(0.55f));
        customDrawContext.drawText(font3, string2, f10 += 11.0f + (float)GuiStyle.PADDING.intValue(), this.y + (20.0f - font3.height()) / 2.0f, zenithStyle.getTextEnable().lI11lIl11Il11111llll());
        f10 += font3.width(string2);
        f10 = this.II1Il11l111II11IIl(customDrawContext, f10, font2, font3, font4, llI11l11l1llIl1II11l1I1IIIIlll, string3, " fps", zenithStyle);
        this.II1Il11l111II11IIl(customDrawContext, f10, font2, font3, font4, lIlll1l1ll1Il11l1, string4, " ms", zenithStyle);
    }

    private static String fit(Font font, String string, float f) {
        if (f <= 0.0f || font.width(string) <= f) {
            return string;
        }
        if (lllIl11Il1I1lIIIIll1llllIlI != null && font.getFont() == fitFont && font.getSize() == fitSize && f == lIlI1llI1l11II11 && string.equals(lIlIlIllII11l1IlllIl1)) {
            return lllIl11Il1I1lIIIIll1llllIlI;
        }
        String string2 = string;
        while (string2.length() > 1 && font.width(string2 + "...") > f) {
            string2 = string2.substring(0, string2.length() - 1);
        }
        fitFont = font.getFont();
        fitSize = font.getSize();
        lIlI1llI1l11II11 = f;
        lIlIlIllII11l1IlllIl1 = string;
        lllIl11Il1I1lIIIIll1llllIlI = string2 + "...";
        return lllIl11Il1I1lIIIIll1llllIlI;
    }

    private static Color II1Il11l111II11IIl(BossBar.Color color) {
        return switch (color) {
            default -> throw new MatchException(null, null);
            case BossBar.Color.PINK -> new Color(255, 95, 168, 255);
            case BossBar.Color.BLUE -> new Color(90, 169, 255, 255);
            case BossBar.Color.RED -> new Color(255, 90, 90, 255);
            case BossBar.Color.GREEN -> new Color(93, 214, 107, 255);
            case BossBar.Color.YELLOW -> new Color(255, 210, 90, 255);
            case BossBar.Color.PURPLE -> new Color(180, 107, 255, 255);
            case BossBar.Color.WHITE -> Color.Sa;
        };
    }

    private float III1111l11l1lIIl1I1II() {
        return this.width - this.width * 0.22f;
    }

    private void l111ll1I11ll1ll1IlIllI() {
        if (!this.island.isEnabled() || l1IIlllI1II11l.GC.inGameHud == null || l1IIlllI1II11l.GC.player == null || l1IIlllI1II11l.GC.world == null) {
            this.I1IIIII1111lI11lIll11llll1.clear();
            llIllll1I1I11IIII1II11Il.drop("boss");
            return;
        }
        Map<UUID, ClientBossBar> map = l1IIlllI1II11l.GC.inGameHud.getBossBarHud().bossBars;
        this.I1IIIII1111lI11lIll11llll1.keySet().retainAll(map.keySet());
        BossBar bossBar = null;
        ll1ll1l1lll1Il11I1I ll1ll1l1lll1Il11I1I2 = null;
        Object object = map.entrySet().iterator();
        while (object.hasNext()) {
            Map.Entry<UUID, ClientBossBar> entry = object.next();
            ClientBossBar clientBossBar = entry.getValue();
            String string = clientBossBar.getName().getString();
            II1Il11l111II11IIl iI1Il11l111II11IIl = this.I1IIIII1111lI11lIll11llll1.get(entry.getKey());
            if (iI1Il11l111II11IIl == null || !iI1Il11l111II11IIl.text().equals(string)) {
                iI1Il11l111II11IIl = new II1Il11l111II11IIl(string, ll1ll1l1lll1Il11I1I.l1Ill111l1ll1IlllIl11(string));
                this.I1IIIII1111lI11lIll11llll1.put(entry.getKey(), iI1Il11l111II11IIl);
            }
            ll1ll1l1lll1Il11I1I ll1ll1l1lll1Il11I1I3 = iI1Il11l111II11IIl.IlIl11lI11lIllIll1l111IIl1I();
            if (!(bossBar == null || ll1ll1l1lll1Il11I1I3.Ill1lI1IIIl1ll1IIlIlIll() && !ll1ll1l1lll1Il11I1I2.Ill1lI1IIIl1ll1IIlIlIll() || ll1ll1l1lll1Il11I1I3.Ill1lI1IIIl1ll1IIlIlIll() && ll1ll1l1lll1Il11I1I2.Ill1lI1IIIl1ll1IIlIlIll() && ll1ll1l1lll1Il11I1I3.IIl1l1llII1ll1I1() > ll1ll1l1lll1Il11I1I2.IIl1l1llII1ll1I1()) && (ll1ll1l1lll1Il11I1I3.Ill1lI1IIIl1ll1IIlIlIll() || ll1ll1l1lll1Il11I1I2.Ill1lI1IIIl1ll1IIlIlIll() || ll1ll1l1lll1Il11I1I3.IIl1l1llII1ll1I1() < 0 || ll1ll1l1lll1Il11I1I2.IIl1l1llII1ll1I1() >= 0)) continue;
            bossBar = clientBossBar;
            ll1ll1l1lll1Il11I1I2 = ll1ll1l1lll1Il11I1I3;
        }
        if (bossBar == null) {
            llIllll1I1I11IIII1II11Il.drop("boss");
            return;
        }
        Object object2 = object = ll1ll1l1lll1Il11I1I2.Ill1lI1IIIl1ll1IIlIlIll() ? org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate("hud.island.combat") : ll1ll1l1lll1Il11I1I2.title();
        if (map.size() > 1) {
            object = (String)object + "  +" + (map.size() - 1);
        }
        llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl((String)object, l1IIlllI1II11l.II1Il11l111II11IIl(bossBar.getColor()), ((ClientBossBar)bossBar).getPercent(), ll1ll1l1lll1Il11I1I2.value());
    }

    private void II1Il11l111II11IIl(CustomDrawContext customDrawContext, ZenithStyle zenithStyle, llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl iI1Il11l111II11IIl, float f, float f2, float f3, long tracers) {
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9 = this.IIl1I1111ll11111III11Il1I();
        float f10 = this.III1111l11l1lIIl1I1II();
        float f11 = this.y + 20.0f;
        float f12 = Math.clamp((f2 - 0.45f) / 0.55f, 0.0f, 1.0f) * Math.clamp(f3, 0.0f, 1.0f);
        if (f12 <= 0.01f) {
            return;
        }
        float f13 = (1.0f - Math.clamp(f3, 0.0f, 1.0f)) * 3.0f;
        Font font = Fonts.NEW_MEDIUM.getFont(5.4f);
        if (iI1Il11l111II11IIl.I11II111111II11IIllllII1I1lI) {
            this.II1Il11l111II11IIl(customDrawContext, zenithStyle, iI1Il11l111II11IIl, font, f9, f10, f11, f12, f13);
            return;
        }
        Font font2 = Fonts.NEW_SEMIBOLD.getFont(5.0f);
        String string = iI1Il11l111II11IIl.EmoteManager(tracers);
        float f14 = font2.width(string);
        String string2 = l1IIlllI1II11l.fit(font, iI1Il11l111II11IIl.title, f10 - 14.0f - f14 - Il1llIlIl * 2.0f);
        float f15 = f11 + 2.0f + f13;
        customDrawContext.drawText(font, string2, f9 + 7.0f, f15, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f12));
        if (!string.isEmpty()) {
            customDrawContext.drawText(font2, string, f9 + f10 - 7.0f - f14, f15, zenithStyle.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(f12));
        }
        if ((f8 = iI1Il11l111II11IIl.I1I1lI1Illl1I1Il(tracers)) < 0.0f) {
            return;
        }
        float f16 = f11 + 15.0f - 2.5f - 3.0f;
        float f17 = f9 + 7.0f;
        float f18 = f10 - 14.0f;
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl2 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.25f);
        customDrawContext.drawRoundedRect(f17, f16, f18, 2.5f, iI1Il11l111II11IIl2, zenithStyle.getHeaderHudBackground().lI11lIl11Il11111llll().I1lllIIlIlll(f12));
        float f19 = Math.clamp(this.Il1l1lll1Il1II1llIII1l1IIl1.II1Il11l111II11IIl(f8), 0.0f, 1.0f);
        if (f19 > 0.001f) {
            Color i1111IIl1ll1l111lIIl111lIl = zenithStyle.getPrimaryColor().lI11lIl11Il11111llll().IllI1l1l1(zenithStyle.getSecondaryPrimaryColor().lI11lIl11Il11111llll(), Math.clamp(f19, 0.0f, 1.0f));
            Color i1111IIl1ll1l111lIIl111lIl2 = iI1Il11l111II11IIl.II1lIlIll1I11lI1lI1I1 && f19 < 0.2f ? i1111IIl1ll1l111lIIl111lIl.IllI1l1l1(new Color(255, 90, 74, 255), 1.0f - f19 / 0.2f) : i1111IIl1ll1l111lIIl111lIl;
            customDrawContext.drawRoundedRect(f17, f16, Math.max(2.5f, f18 * f19), 2.5f, iI1Il11l111II11IIl2, i1111IIl1ll1l111lIIl111lIl2.I1lllIIlIlll(f12));
        }
        if ((f7 = Math.clamp(f3, 0.0f, 1.0f)) < 0.999f && (f6 = Math.min((f5 = f9 - (f4 = f10 * 0.28f) + (f10 + f4) * f7) + f4, f9 + f10) - Math.max(f5, f9)) > 0.5f) {
            customDrawContext.drawRoundedRect(Math.max(f5, f9), f11 + 1.5f, f6, 12.0f, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(6.0f), Color.Sa.I1lllIIlIlll(f12 * 0.1f * (1.0f - f7)));
        }
    }

    private float II1Il11l111II11IIl(CustomDrawContext customDrawContext, float f, Font font, Font font2, Font font3, String string, String string2, String string3, ZenithStyle zenithStyle) {
        f = II1l11Il1IIlIlIIl.II1Il11l111II11IIl(customDrawContext, f, this.y, 20.0f);
        customDrawContext.drawText(font, string, f, this.y + (20.0f - font.height()) / 2.0f, zenithStyle.getPrimaryColor().lI11lIl11Il11111llll());
        customDrawContext.drawText(font2, string2, f += font.width(string) + 2.0f, this.y + (20.0f - font2.height()) / 2.0f, zenithStyle.getTextEnable().lI11lIl11Il11111llll());
        customDrawContext.drawText(font3, string3, f += font2.width(string2), this.y + (20.0f - font3.height()) / 2.0f, zenithStyle.getTextTertiary().lI11lIl11Il11111llll());
        return f + font3.width(string3);
    }

    private Identifier lIIlII1lI1II1l1lIIl1II1() {
        ClientPlayerEntity clientPlayerEntity;
        ClientPlayerEntity clientPlayerEntity2 = l1IIlllI1II11l.GC.player;
        if (clientPlayerEntity2 instanceof AbstractClientPlayerEntity && (clientPlayerEntity = clientPlayerEntity2).getSkin() != null) {
            return clientPlayerEntity.getSkin().body().texturePath();
        }
        return DefaultSkinHelper.getSteve().body().texturePath();
    }

    private float II1Il11l111II11IIl(Font font, Font font2, Font font3, String string, String string2, String string3) {
        return font.width(string) + 2.0f + font2.width(string2) + font3.width(string3);
    }

    private void II1Il11l111II11IIl(CustomDrawContext customDrawContext, ZenithStyle zenithStyle, llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl iI1Il11l111II11IIl, Font font, float f, float f2, float f3, float f4, float f5) {
        float f6 = f3 + 7.5f - 0.5f + f5;
        float f7 = 4.0f;
        Color i1111IIl1ll1l111lIIl111lIl = iI1Il11l111II11IIl.IIIl1llll1l11I11lI1lII1IIIII == null ? zenithStyle.getPrimaryColor().lI11lIl11Il11111llll() : iI1Il11l111II11IIl.IIIl1llll1l11I11lI1lII1IIIII;
        customDrawContext.drawRoundedRect(f + 7.0f, f6 - f7 / 2.0f, f7, f7, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f7 / 2.0f), i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
        boolean bl = !Float.isNaN(iI1Il11l111II11IIl.lll111Il1IIIl);
        float f8 = bl ? 11.0f : 0.0f;
        float f9 = f + 7.0f + f7 + 4.0f;
        float f10 = f + f2 - 7.0f - f8 - (bl ? Il1llIlIl : 0.0f) - f9;
        String string = l1IIlllI1II11l.fit(font, iI1Il11l111II11IIl.title, f10);
        customDrawContext.drawText(font, string, f9, f6 - font.height() / 2.0f, zenithStyle.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(f4));
        if (bl) {
            II11IlIlIlI1ll1.II1Il11l111II11IIl(customDrawContext, f + f2 - 7.0f - f8, f6, iI1Il11l111II11IIl.lll111Il1IIIl, i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(f4));
        }
    }

    public l1IIlllI1II11l(String string, float f, float f2, float f3, float f4, float f5, float f6, ll1lIl1II1IIl1l.II1Il11l111II11IIl iI1Il11l111II11IIl) {
        super(string, f, f2, f3, f4, f5, f6, iI1Il11l111II11IIl);
    }

    static {
        __avt = l1IIlllI1II11l.__aetherealVaultGate();
        Il1llIlIl = (float)GuiStyle.PADDING.intValue() * 1.5f;
    }

    public static final class II1Il11l111II11IIl
    {
        private final String I111I1IlIl1lllIl11IllIl11lIIIl;
        private final ll1ll1l1lll1Il11I1I III1l11I1111l1Il1;
        private static final int __avt = 23070;

        private II1Il11l111II11IIl(String string, ll1ll1l1lll1Il11I1I ll1ll1l1lll1Il11I1I2) {
            this.I111I1IlIl1lllIl11IllIl11lIIIl = string;
            this.III1l11I1111l1Il1 = ll1ll1l1lll1Il11I1I2;
        }

        public ll1ll1l1lll1Il11I1I IlIl11lI11lIllIll1l111IIl1I() {
            return this.III1l11I1111l1Il1;
        }

        public String text() {
            return this.I111I1IlIl1lllIl11IllIl11lIIIl;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }
    }
}

