/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix3x2f
 *  org.joml.Matrix3x2fStack
 *  org.joml.Matrix3x2fc
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 */
package org.zenith.utility.render.display.base;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.texture.Sprite;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.text.OrderedText;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.zenith.Color;
import org.zenith.I1Il1lIIlIll1I111IlII;
import org.zenith.IIll1ll1I111lI;
import org.zenith.Il1III11llIlIlIl1l1IlI1IIlI;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.base.font.Font;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.utility.render.display.base.II1Il11l111II11IIl;
import org.zenith.utility.render.display.base.Animation;
import org.zenith.utility.render.display.base.l1lll11l1l;
import org.zenith.utility.render.display.base.lIIl11l111lIIl1ll;

public final class HudQueuedContext
extends Animation {
    private boolean replaying;
    private static float alpha;
    private static final Matrix4f QUEUE_MATRIX;
    private static final int __avt = 23070;

    @Override
    public void drawText(TextRenderer textRenderer, Text text, int x, int y, int color, boolean shadow) {
        if (this.replaying) {
            super.drawText(textRenderer, text, x, y, color, shadow);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TR);
        i1Il1lIIlIll1I111IlII.TD = textRenderer;
        i1Il1lIIlIll1I111IlII.TE = text;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        i1Il1lIIlIll1I111IlII.Tv = HudQueuedContext.tint(color);
        i1Il1lIIlIll1I111IlII.TC = shadow;
        IIll1ll1I111lI.l1lll11l1l(i1Il1lIIlIll1I111IlII);
    }

    private Matrix4f queueMatrix() {
        return l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl((Matrix3x2fc)this.getMatrices(), QUEUE_MATRIX);
    }

    @Override
    public void drawRoundedRect(float f, float f2, float f3, float f4, II1Il11l111II11IIl iI1Il11l111II11IIl, lIIl11l111lIIl1ll lIIl11l111lIIl1ll2) {
        if (this.replaying) {
            super.drawRoundedRect(f, f2, f3, f4, iI1Il11l111II11IIl, lIIl11l111lIIl1ll2);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TW);
        i1Il1lIIlIll1I111IlII.Tm = f;
        i1Il1lIIlIll1I111IlII.Tn = f2;
        i1Il1lIIlIll1I111IlII.To = f3;
        i1Il1lIIlIll1I111IlII.Tp = f4;
        i1Il1lIIlIll1I111IlII.TD = iI1Il11l111II11IIl;
        i1Il1lIIlIll1I111IlII.TE = HudQueuedContext.tint(lIIl11l111lIIl1ll2);
        IIll1ll1I111lI.II1Il11l111II11IIl(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawSpriteStretched(RenderPipeline pipeline, Sprite sprite, int x, int y, int width, int height) {
        if (this.replaying) {
            super.drawSpriteStretched(pipeline, sprite, x, y, width, height);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Uk);
        i1Il1lIIlIll1I111IlII.TD = pipeline;
        i1Il1lIIlIll1I111IlII.TE = sprite;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        i1Il1lIIlIll1I111IlII.Tv = width;
        i1Il1lIIlIll1I111IlII.Tw = height;
        i1Il1lIIlIll1I111IlII.Tx = HudQueuedContext.tint(-1);
        IIll1ll1I111lI.l1I1IlllIlI(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawTextWithShadow(TextRenderer textRenderer, String text, int x, int y, int color) {
        if (this.replaying) {
            super.drawTextWithShadow(textRenderer, text, x, y, color);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TM);
        i1Il1lIIlIll1I111IlII.TD = textRenderer;
        i1Il1lIIlIll1I111IlII.TE = text;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        i1Il1lIIlIll1I111IlII.Tv = HudQueuedContext.tint(color);
        IIll1ll1I111lI.l1lll11l1l(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void disableScissor() {
        if (this.replaying) {
            super.disableScissor();
            return;
        }
        IIll1ll1I111lI.llI1IIlll1llI1l();
    }

    public void fill(RenderLayer renderLayer, int n, int n2, int n3, int n4, int n5, int n6) {
        if (this.replaying) {
            super.fill(n, n2, n3, n4, n6);
            return;
        }
        this.queueRect(n, n2, n3, n4, n6);
    }

    public void fillGradient(int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        if (this.replaying) {
            super.fillGradient(n, n2, n3, n4, n6, n7);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Ui);
        i1Il1lIIlIll1I111IlII.Tt = n;
        i1Il1lIIlIll1I111IlII.Tu = n2;
        i1Il1lIIlIll1I111IlII.Tv = n3;
        i1Il1lIIlIll1I111IlII.Tw = n4;
        i1Il1lIIlIll1I111IlII.Tx = n5;
        i1Il1lIIlIll1I111IlII.Ty = HudQueuedContext.tint(n6);
        i1Il1lIIlIll1I111IlII.Tz = HudQueuedContext.tint(n7);
        IIll1ll1I111lI.l1I1IlllIlI(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawTextWithShadow(TextRenderer textRenderer, Text text, int x, int y, int color) {
        if (this.replaying) {
            super.drawTextWithShadow(textRenderer, text, x, y, color);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TQ);
        i1Il1lIIlIll1I111IlII.TD = textRenderer;
        i1Il1lIIlIll1I111IlII.TE = text;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        i1Il1lIIlIll1I111IlII.Tv = HudQueuedContext.tint(color);
        IIll1ll1I111lI.l1lll11l1l(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void fill(int x1, int y1, int x2, int y2, int color) {
        if (this.replaying) {
            super.fill(x1, y1, x2, y2, color);
            return;
        }
        this.queueRect(x1, y1, x2, y2, color);
    }

    static {
        __avt = HudQueuedContext.__aetherealVaultGate();
        alpha = 1.0f;
        QUEUE_MATRIX = new Matrix4f();
    }

    @Override
    public void drawBlurHudBooleanCheck(float f, float f2, float f3, float f4, float f5, II1Il11l111II11IIl iI1Il11l111II11IIl, Color i1111IIl1ll1l111lIIl111lIl, boolean bl, boolean bl2) {
        if (this.replaying) {
            super.drawBlurHudBooleanCheck(f, f2, f3, f4, f5, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl, bl, bl2);
            return;
        }
        float f6 = Interface.hr.IlllI1llllII1II111IlI(f5);
        IIll1ll1I111lI.II1Il11l111II11IIl(this.queueMatrix(), f, f2, f3, f4, f6 > 0.0f ? f6 : f5, iI1Il11l111II11IIl, HudQueuedContext.tint(i1111IIl1ll1l111lIIl111lIl), bl && f6 > 0.0f, bl2);
        if (Interface.hr.llIlIl1lIIlIlllI()) {
            this.drawRoundedBorder(f, f2, f3, f4, Interface.hr.lI11l1I1lllIII111IIll1IlIl(), iI1Il11l111II11IIl, Interface.hr.I1Ill11l1l());
        }
    }

    private static lIIl11l111lIIl1ll tint(lIIl11l111lIIl1ll lIIl11l111lIIl1ll2) {
        return alpha >= 0.999f || lIIl11l111lIIl1ll2 == null ? lIIl11l111lIIl1ll2 : lIIl11l111lIIl1ll2.IllIII11lll1lIl11I(alpha);
    }

    @Override
    public void drawItemWithoutEntity(ItemStack stack, int x, int y, int seed) {
        if (this.replaying) {
            super.drawItemWithoutEntity(stack, x, y, seed);
            return;
        }
        if (HudQueuedContext.itemsHidden()) {
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Uz);
        i1Il1lIIlIll1I111IlII.TD = stack;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        i1Il1lIIlIll1I111IlII.Tv = seed;
        IIll1ll1I111lI.IllI1l1l1(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawStackOverlay(TextRenderer textRenderer, ItemStack stack, int x, int y) {
        if (this.replaying) {
            super.drawStackOverlay(textRenderer, stack, x, y);
            return;
        }
        if (HudQueuedContext.itemsHidden()) {
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TT);
        i1Il1lIIlIll1I111IlII.TD = textRenderer;
        i1Il1lIIlIll1I111IlII.TE = stack;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        IIll1ll1I111lI.l1lll11l1l(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawText(TextRenderer textRenderer, OrderedText text, int x, int y, int color, boolean shadow) {
        if (this.replaying) {
            super.drawText(textRenderer, text, x, y, color, shadow);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TP);
        i1Il1lIIlIll1I111IlII.TD = textRenderer;
        i1Il1lIIlIll1I111IlII.TE = text;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        i1Il1lIIlIll1I111IlII.Tv = HudQueuedContext.tint(color);
        i1Il1lIIlIll1I111IlII.TC = shadow;
        IIll1ll1I111lI.l1lll11l1l(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawSquircle(float f, float f2, float f3, float f4, float f5, II1Il11l111II11IIl iI1Il11l111II11IIl, Color i1111IIl1ll1l111lIIl111lIl) {
        if (this.replaying) {
            super.drawSquircle(f, f2, f3, f4, f5, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TX);
        i1Il1lIIlIll1I111IlII.Tm = f;
        i1Il1lIIlIll1I111IlII.Tn = f2;
        i1Il1lIIlIll1I111IlII.To = f3;
        i1Il1lIIlIll1I111IlII.Tp = f4;
        i1Il1lIIlIll1I111IlII.Tq = f5;
        i1Il1lIIlIll1I111IlII.TD = iI1Il11l111II11IIl;
        i1Il1lIIlIll1I111IlII.TE = HudQueuedContext.tint(i1111IIl1ll1l111lIIl111lIl);
        IIll1ll1I111lI.II1Il11l111II11IIl(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void draw() {
        if (this.replaying) {
            Il1III11llIlIlIl1l1IlI1IIlI.flush();
            return;
        }
        IIll1ll1I111lI.l1I1IlllIlI(this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Ug));
    }

    private HudQueuedContext(Animation ilIlll1llI1I11l11l111I1l1) {
        super(ilIlll1llI1I11l11l111I1l1, ilIlll1llI1I11l11l111I1l1.getMouseX(), ilIlll1llI1I11l11l111I1l1.getMouseY(), ilIlll1llI1I11l11l111I1l1.getDelta());
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    @Override
    public void drawTexture(RenderPipeline pipeline, Identifier sprite, int x, int y, float u, float v, int width, int height, int regionWidth, int regionHeight, int textureWidth, int textureHeight) {
        if (this.replaying) {
            super.drawTexture(pipeline, sprite, x, y, u, v, width, height, regionWidth, regionHeight, textureWidth, textureHeight);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Ur);
        i1Il1lIIlIll1I111IlII.TD = pipeline;
        i1Il1lIIlIll1I111IlII.TE = sprite;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        i1Il1lIIlIll1I111IlII.Tm = u;
        i1Il1lIIlIll1I111IlII.Tn = v;
        i1Il1lIIlIll1I111IlII.Tv = width;
        i1Il1lIIlIll1I111IlII.Tw = height;
        i1Il1lIIlIll1I111IlII.Tx = regionWidth;
        i1Il1lIIlIll1I111IlII.Ty = regionHeight;
        i1Il1lIIlIll1I111IlII.Tz = textureWidth;
        i1Il1lIIlIll1I111IlII.TA = textureHeight;
        i1Il1lIIlIll1I111IlII.TB = HudQueuedContext.tint(-1);
        IIll1ll1I111lI.l1I1IlllIlI(i1Il1lIIlIll1I111IlII);
    }

    public void fill(int n, int n2, int n3, int n4, int n5, int n6) {
        if (this.replaying) {
            super.fill(n, n2, n3, n4, n6);
            return;
        }
        this.queueRect(n, n2, n3, n4, n6);
    }

    private void dispatch(I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII) {
        switch (i1Il1lIIlIll1I111IlII.Tk) {
            case TG: {
                super.drawText((Font)i1Il1lIIlIll1I111IlII.TD, (String)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, (Color)i1Il1lIIlIll1I111IlII.TF);
                break;
            }
            case TH: {
                super.drawText((Font)i1Il1lIIlIll1I111IlII.TD, (String)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, (Color)i1Il1lIIlIll1I111IlII.TF, i1Il1lIIlIll1I111IlII.TC, i1Il1lIIlIll1I111IlII.To, i1Il1lIIlIll1I111IlII.Tp, i1Il1lIIlIll1I111IlII.Tq);
                break;
            }
            case TI: {
                super.drawText((Font)i1Il1lIIlIll1I111IlII.TD, (String)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.TC, i1Il1lIIlIll1I111IlII.To, i1Il1lIIlIll1I111IlII.Tp, i1Il1lIIlIll1I111IlII.Tq);
                break;
            }
            case TJ: {
                super.drawText((Font)i1Il1lIIlIll1I111IlII.TD, (String)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, (lIIl11l111lIIl1ll)i1Il1lIIlIll1I111IlII.TF);
                break;
            }
            case TK: {
                super.drawText((Font)i1Il1lIIlIll1I111IlII.TD, (Text)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, i1Il1lIIlIll1I111IlII.Tt);
                break;
            }
            case TL: {
                super.drawText((Font)i1Il1lIIlIll1I111IlII.TD, (Text)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn);
                break;
            }
            case TM: {
                super.drawTextWithShadow((TextRenderer)i1Il1lIIlIll1I111IlII.TD, (String)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tv);
                break;
            }
            case TN: {
                super.drawText((TextRenderer)i1Il1lIIlIll1I111IlII.TD, (String)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tv, i1Il1lIIlIll1I111IlII.TC);
                break;
            }
            case TO: {
                super.drawTextWithShadow((TextRenderer)i1Il1lIIlIll1I111IlII.TD, (OrderedText)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tv);
                break;
            }
            case TP: {
                super.drawText((TextRenderer)i1Il1lIIlIll1I111IlII.TD, (OrderedText)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tv, i1Il1lIIlIll1I111IlII.TC);
                break;
            }
            case TQ: {
                super.drawTextWithShadow((TextRenderer)i1Il1lIIlIll1I111IlII.TD, (Text)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tv);
                break;
            }
            case TR: {
                super.drawText((TextRenderer)i1Il1lIIlIll1I111IlII.TD, (Text)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tv, i1Il1lIIlIll1I111IlII.TC);
                break;
            }
            case TS: {
                super.drawWrappedText((TextRenderer)i1Il1lIIlIll1I111IlII.TD, (StringVisitable)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tv, i1Il1lIIlIll1I111IlII.Tw, i1Il1lIIlIll1I111IlII.TC);
                break;
            }
            case TT: {
                super.drawStackOverlay((TextRenderer)i1Il1lIIlIll1I111IlII.TD, (ItemStack)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu);
                break;
            }
            case TU: {
                super.drawStackOverlay((TextRenderer)i1Il1lIIlIll1I111IlII.TD, (ItemStack)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, (String)i1Il1lIIlIll1I111IlII.TF);
                break;
            }
            case TV: {
                super.drawSprite((l1lll11l1l)i1Il1lIIlIll1I111IlII.TD, i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, i1Il1lIIlIll1I111IlII.To, i1Il1lIIlIll1I111IlII.Tp, (Color)i1Il1lIIlIll1I111IlII.TE);
                break;
            }
            case TW: {
                super.drawRoundedRect(i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, i1Il1lIIlIll1I111IlII.To, i1Il1lIIlIll1I111IlII.Tp, (II1Il11l111II11IIl)i1Il1lIIlIll1I111IlII.TD, (lIIl11l111lIIl1ll)i1Il1lIIlIll1I111IlII.TE);
                break;
            }
            case TX: {
                super.drawSquircle(i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, i1Il1lIIlIll1I111IlII.To, i1Il1lIIlIll1I111IlII.Tp, i1Il1lIIlIll1I111IlII.Tq, (II1Il11l111II11IIl)i1Il1lIIlIll1I111IlII.TD, (Color)i1Il1lIIlIll1I111IlII.TE);
                break;
            }
            case TY: {
                super.drawRoundedBorder(i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, i1Il1lIIlIll1I111IlII.To, i1Il1lIIlIll1I111IlII.Tp, i1Il1lIIlIll1I111IlII.Tq, (II1Il11l111II11IIl)i1Il1lIIlIll1I111IlII.TD, (lIIl11l111lIIl1ll)i1Il1lIIlIll1I111IlII.TE);
                break;
            }
            case TZ: {
                super.drawRoundedBorder(i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, i1Il1lIIlIll1I111IlII.To, i1Il1lIIlIll1I111IlII.Tp, i1Il1lIIlIll1I111IlII.Tq, (II1Il11l111II11IIl)i1Il1lIIlIll1I111IlII.TD, (Color)i1Il1lIIlIll1I111IlII.TE);
                break;
            }
            case Ua: {
                super.drawRoundedCornerOnly(i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, i1Il1lIIlIll1I111IlII.To, i1Il1lIIlIll1I111IlII.Tp, i1Il1lIIlIll1I111IlII.Tq, (II1Il11l111II11IIl)i1Il1lIIlIll1I111IlII.TD, (Color)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tr);
                break;
            }
            case Ub: {
                super.drawTexture((Identifier)i1Il1lIIlIll1I111IlII.TD, i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, i1Il1lIIlIll1I111IlII.To, i1Il1lIIlIll1I111IlII.Tp, (Color)i1Il1lIIlIll1I111IlII.TE);
                break;
            }
            case Uc: {
                super.drawArcBorder(i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, i1Il1lIIlIll1I111IlII.To, i1Il1lIIlIll1I111IlII.Tp, i1Il1lIIlIll1I111IlII.Tq, i1Il1lIIlIll1I111IlII.Tr, i1Il1lIIlIll1I111IlII.Ts, (Color)i1Il1lIIlIll1I111IlII.TD);
                break;
            }
            case Ud: {
                super.drawRoundedTexture((Identifier)i1Il1lIIlIll1I111IlII.TD, i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, i1Il1lIIlIll1I111IlII.To, i1Il1lIIlIll1I111IlII.Tp, (II1Il11l111II11IIl)i1Il1lIIlIll1I111IlII.TE, (Color)i1Il1lIIlIll1I111IlII.TF);
                break;
            }
            case Ue: {
                super.drawRoundedTexture((Identifier)i1Il1lIIlIll1I111IlII.TD, i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, i1Il1lIIlIll1I111IlII.To, i1Il1lIIlIll1I111IlII.Tp, (II1Il11l111II11IIl)i1Il1lIIlIll1I111IlII.TE, (Color)i1Il1lIIlIll1I111IlII.TF);
                break;
            }
            case Uf: {
                super.drawPlayerHeadWithRoundedShader((Identifier)i1Il1lIIlIll1I111IlII.TD, i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, i1Il1lIIlIll1I111IlII.To, (II1Il11l111II11IIl)i1Il1lIIlIll1I111IlII.TE, (Color)i1Il1lIIlIll1I111IlII.TF);
                break;
            }
            case Ug: {
                Il1III11llIlIlIl1l1IlI1IIlI.flush();
                break;
            }
            case Uh: {
                super.fillGradient(i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tv, i1Il1lIIlIll1I111IlII.Tw, i1Il1lIIlIll1I111IlII.Tx, i1Il1lIIlIll1I111IlII.Ty);
                break;
            }
            case Ui: {
                super.fillGradient(i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tv, i1Il1lIIlIll1I111IlII.Tw, i1Il1lIIlIll1I111IlII.Ty, i1Il1lIIlIll1I111IlII.Tz);
                break;
            }
            case Uj: {
                super.fillGradient(i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tv, i1Il1lIIlIll1I111IlII.Tw, i1Il1lIIlIll1I111IlII.Tx, i1Il1lIIlIll1I111IlII.Ty);
                break;
            }
            case Uk: {
                super.drawSpriteStretched((RenderPipeline)i1Il1lIIlIll1I111IlII.TD, (Sprite)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tv, i1Il1lIIlIll1I111IlII.Tw, i1Il1lIIlIll1I111IlII.Tx);
                break;
            }
            case Ul: {
                super.drawSpriteStretched((RenderPipeline)i1Il1lIIlIll1I111IlII.TD, (Sprite)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tv, i1Il1lIIlIll1I111IlII.Tw, i1Il1lIIlIll1I111IlII.Tx);
                break;
            }
            case Um: {
                super.drawGuiTexture((RenderPipeline)i1Il1lIIlIll1I111IlII.TD, (Identifier)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tv, i1Il1lIIlIll1I111IlII.Tw, i1Il1lIIlIll1I111IlII.Tx);
                break;
            }
            case Un: {
                super.drawGuiTexture((RenderPipeline)i1Il1lIIlIll1I111IlII.TD, (Identifier)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tv, i1Il1lIIlIll1I111IlII.Tw, i1Il1lIIlIll1I111IlII.Tx);
                break;
            }
            case Uo: {
                super.drawGuiTexture((RenderPipeline)i1Il1lIIlIll1I111IlII.TD, (Identifier)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tv, i1Il1lIIlIll1I111IlII.Tw, i1Il1lIIlIll1I111IlII.Tx, i1Il1lIIlIll1I111IlII.Ty, i1Il1lIIlIll1I111IlII.Tz, i1Il1lIIlIll1I111IlII.TA, i1Il1lIIlIll1I111IlII.TB);
                break;
            }
            case Up: {
                super.drawTexture((RenderPipeline)i1Il1lIIlIll1I111IlII.TD, (Identifier)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, i1Il1lIIlIll1I111IlII.Tv, i1Il1lIIlIll1I111IlII.Tw, i1Il1lIIlIll1I111IlII.Tx, i1Il1lIIlIll1I111IlII.Ty, i1Il1lIIlIll1I111IlII.Tz);
                break;
            }
            case Uq: {
                super.drawTexture((RenderPipeline)i1Il1lIIlIll1I111IlII.TD, (Identifier)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, i1Il1lIIlIll1I111IlII.Tv, i1Il1lIIlIll1I111IlII.Tw, i1Il1lIIlIll1I111IlII.Tx, i1Il1lIIlIll1I111IlII.Ty, i1Il1lIIlIll1I111IlII.Tz);
                break;
            }
            case Ur: {
                super.drawTexture((RenderPipeline)i1Il1lIIlIll1I111IlII.TD, (Identifier)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, i1Il1lIIlIll1I111IlII.Tv, i1Il1lIIlIll1I111IlII.Tw, i1Il1lIIlIll1I111IlII.Tx, i1Il1lIIlIll1I111IlII.Ty, i1Il1lIIlIll1I111IlII.Tz, i1Il1lIIlIll1I111IlII.TA, i1Il1lIIlIll1I111IlII.TB);
                break;
            }
            case Us: {
                super.drawTexture((RenderPipeline)i1Il1lIIlIll1I111IlII.TD, (Identifier)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, i1Il1lIIlIll1I111IlII.Tv, i1Il1lIIlIll1I111IlII.Tw, i1Il1lIIlIll1I111IlII.Tx, i1Il1lIIlIll1I111IlII.Ty, i1Il1lIIlIll1I111IlII.Tz, i1Il1lIIlIll1I111IlII.TA, i1Il1lIIlIll1I111IlII.TB);
                break;
            }
            case Ut: {
                super.drawItem((ItemStack)i1Il1lIIlIll1I111IlII.TD, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu);
                break;
            }
            case Uu: {
                super.drawItemBar((ItemStack)i1Il1lIIlIll1I111IlII.TD, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu);
                break;
            }
            case Uv: {
                super.drawCooldownProgress((ItemStack)i1Il1lIIlIll1I111IlII.TD, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu);
                break;
            }
            case Uw: {
                super.drawItem((ItemStack)i1Il1lIIlIll1I111IlII.TD, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tv);
                break;
            }
            case Ux: {
                super.drawItem((ItemStack)i1Il1lIIlIll1I111IlII.TD, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tv);
                break;
            }
            case Uy: {
                super.drawItemWithoutEntity((ItemStack)i1Il1lIIlIll1I111IlII.TD, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu);
                break;
            }
            case Uz: {
                super.drawItemWithoutEntity((ItemStack)i1Il1lIIlIll1I111IlII.TD, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tv);
                break;
            }
            case UA: {
                super.drawItem((LivingEntity)i1Il1lIIlIll1I111IlII.TD, (ItemStack)i1Il1lIIlIll1I111IlII.TE, i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tv);
                break;
            }
            case UB: {
                super.enableScissor(i1Il1lIIlIll1I111IlII.Tt, i1Il1lIIlIll1I111IlII.Tu, i1Il1lIIlIll1I111IlII.Tv, i1Il1lIIlIll1I111IlII.Tw);
                break;
            }
            case UC: {
                super.disableScissor();
            }
        }
    }

    @Override
    public void drawArcBorder(float f, float f2, float f3, float f4, float f5, float f6, float f7, Color i1111IIl1ll1l111lIIl111lIl) {
        if (this.replaying) {
            super.drawArcBorder(f, f2, f3, f4, f5, f6, f7, i1111IIl1ll1l111lIIl111lIl);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Uc);
        i1Il1lIIlIll1I111IlII.Tm = f;
        i1Il1lIIlIll1I111IlII.Tn = f2;
        i1Il1lIIlIll1I111IlII.To = f3;
        i1Il1lIIlIll1I111IlII.Tp = f4;
        i1Il1lIIlIll1I111IlII.Tq = f5;
        i1Il1lIIlIll1I111IlII.Tr = f6;
        i1Il1lIIlIll1I111IlII.Ts = f7;
        i1Il1lIIlIll1I111IlII.TD = HudQueuedContext.tint(i1111IIl1ll1l111lIIl111lIl);
        IIll1ll1I111lI.l1I1IlllIlI(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawText(Font font, Text text, float f, float f2, int n) {
        if (this.replaying) {
            super.drawText(font, text, f, f2, n);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TK);
        i1Il1lIIlIll1I111IlII.TD = font;
        i1Il1lIIlIll1I111IlII.TE = text;
        i1Il1lIIlIll1I111IlII.Tm = f;
        i1Il1lIIlIll1I111IlII.Tn = f2;
        i1Il1lIIlIll1I111IlII.Tt = HudQueuedContext.tint(n);
        IIll1ll1I111lI.l1lll11l1l(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawRoundedTexture(Identifier identifier, float f, float f2, float f3, float f4, II1Il11l111II11IIl iI1Il11l111II11IIl, Color i1111IIl1ll1l111lIIl111lIl) {
        if (this.replaying) {
            super.drawRoundedTexture(identifier, f, f2, f3, f4, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Ue);
        i1Il1lIIlIll1I111IlII.TD = identifier;
        i1Il1lIIlIll1I111IlII.TE = iI1Il11l111II11IIl;
        i1Il1lIIlIll1I111IlII.TF = HudQueuedContext.tint(i1111IIl1ll1l111lIIl111lIl);
        i1Il1lIIlIll1I111IlII.Tm = f;
        i1Il1lIIlIll1I111IlII.Tn = f2;
        i1Il1lIIlIll1I111IlII.To = f3;
        i1Il1lIIlIll1I111IlII.Tp = f4;
        IIll1ll1I111lI.l1I1IlllIlI(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawItem(ItemStack stack, int x, int y, int seed) {
        if (this.replaying) {
            super.drawItem(stack, x, y, seed);
            return;
        }
        if (HudQueuedContext.itemsHidden()) {
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Uw);
        i1Il1lIIlIll1I111IlII.TD = stack;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        i1Il1lIIlIll1I111IlII.Tv = seed;
        IIll1ll1I111lI.IllI1l1l1(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawPlayerHeadWithRoundedShader(Identifier identifier, float f, float f2, float f3, II1Il11l111II11IIl iI1Il11l111II11IIl, Color i1111IIl1ll1l111lIIl111lIl) {
        if (this.replaying) {
            super.drawPlayerHeadWithRoundedShader(identifier, f, f2, f3, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Uf);
        i1Il1lIIlIll1I111IlII.TD = identifier;
        i1Il1lIIlIll1I111IlII.TE = iI1Il11l111II11IIl;
        i1Il1lIIlIll1I111IlII.TF = HudQueuedContext.tint(i1111IIl1ll1l111lIIl111lIl);
        i1Il1lIIlIll1I111IlII.Tm = f;
        i1Il1lIIlIll1I111IlII.Tn = f2;
        i1Il1lIIlIll1I111IlII.To = f3;
        IIll1ll1I111lI.l1I1IlllIlI(i1Il1lIIlIll1I111IlII);
    }

    private static boolean itemsHidden() {
        return alpha < 0.5f;
    }

    private I1Il1lIIlIll1I111IlII queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl iI1Il11l111II11IIl) {
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = IIll1ll1I111lI.II1Il11l111II11IIl(this);
        i1Il1lIIlIll1I111IlII.Tk = iI1Il11l111II11IIl;
        l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl((Matrix3x2fc)this.getMatrices(), i1Il1lIIlIll1I111IlII.Tl);
        return i1Il1lIIlIll1I111IlII;
    }

    @Override
    public void drawTexture(RenderPipeline pipeline, Identifier sprite, int x, int y, float u, float v, int width, int height, int textureWidth, int textureHeight) {
        if (this.replaying) {
            super.drawTexture(pipeline, sprite, x, y, u, v, width, height, textureWidth, textureHeight);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Up);
        i1Il1lIIlIll1I111IlII.TD = pipeline;
        i1Il1lIIlIll1I111IlII.TE = sprite;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        i1Il1lIIlIll1I111IlII.Tm = u;
        i1Il1lIIlIll1I111IlII.Tn = v;
        i1Il1lIIlIll1I111IlII.Tv = width;
        i1Il1lIIlIll1I111IlII.Tw = height;
        i1Il1lIIlIll1I111IlII.Tx = textureWidth;
        i1Il1lIIlIll1I111IlII.Ty = textureHeight;
        i1Il1lIIlIll1I111IlII.Tz = HudQueuedContext.tint(-1);
        IIll1ll1I111lI.l1I1IlllIlI(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawTexture(RenderPipeline pipeline, Identifier sprite, int x, int y, float u, float v, int width, int height, int regionWidth, int regionHeight, int textureWidth, int textureHeight, int color) {
        if (this.replaying) {
            super.drawTexture(pipeline, sprite, x, y, u, v, width, height, regionWidth, regionHeight, textureWidth, textureHeight, color);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Us);
        i1Il1lIIlIll1I111IlII.TD = pipeline;
        i1Il1lIIlIll1I111IlII.TE = sprite;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        i1Il1lIIlIll1I111IlII.Tm = u;
        i1Il1lIIlIll1I111IlII.Tn = v;
        i1Il1lIIlIll1I111IlII.Tv = width;
        i1Il1lIIlIll1I111IlII.Tw = height;
        i1Il1lIIlIll1I111IlII.Tx = regionWidth;
        i1Il1lIIlIll1I111IlII.Ty = regionHeight;
        i1Il1lIIlIll1I111IlII.Tz = textureWidth;
        i1Il1lIIlIll1I111IlII.TA = textureHeight;
        i1Il1lIIlIll1I111IlII.TB = HudQueuedContext.tint(color);
        IIll1ll1I111lI.l1I1IlllIlI(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawSprite(l1lll11l1l l1lll11l1l2, float f, float f2, float f3, float f4, Color i1111IIl1ll1l111lIIl111lIl) {
        if (this.replaying) {
            super.drawSprite(l1lll11l1l2, f, f2, f3, f4, i1111IIl1ll1l111lIIl111lIl);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TV);
        i1Il1lIIlIll1I111IlII.TD = l1lll11l1l2;
        i1Il1lIIlIll1I111IlII.TE = HudQueuedContext.tint(i1111IIl1ll1l111lIIl111lIl);
        i1Il1lIIlIll1I111IlII.Tm = f;
        i1Il1lIIlIll1I111IlII.Tn = f2;
        i1Il1lIIlIll1I111IlII.To = f3;
        i1Il1lIIlIll1I111IlII.Tp = f4;
        IIll1ll1I111lI.l1I1IlllIlI(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawRoundedRect(float f, float f2, float f3, float f4, II1Il11l111II11IIl iI1Il11l111II11IIl, Color i1111IIl1ll1l111lIIl111lIl) {
        if (this.replaying) {
            super.drawRoundedRect(f, f2, f3, f4, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl);
            return;
        }
        IIll1ll1I111lI.lIIl11l111lIIl1ll(this.queueMatrix(), f, f2, f3, f4, iI1Il11l111II11IIl, HudQueuedContext.tint(i1111IIl1ll1l111lIIl111lIl));
    }

    @Override
    public void drawBlurHud(float f, float f2, float f3, float f4, float f5, II1Il11l111II11IIl iI1Il11l111II11IIl, Color i1111IIl1ll1l111lIIl111lIl) {
        this.drawBlurHudBooleanCheck(f, f2, f3, f4, f5, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl, (Interface.hr.lIIl11111IIlI1lI1Il1I11lI1() || Interface.hr.ll1lII11Il111I1IIll1I()) && IlI111l1l1IlllIIl111I1Il1IIl.Wo, Interface.hr.lI11IIlII1l11IIll11lllI());
    }

    @Override
    public void fill(RenderPipeline pipeline, int x1, int y1, int x2, int y2, int color) {
        if (this.replaying) {
            super.fill(pipeline, x1, y1, x2, y2, color);
            return;
        }
        this.queueRect(x1, y1, x2, y2, color);
    }

    @Override
    public void drawRoundedBorder(float f, float f2, float f3, float f4, float f5, II1Il11l111II11IIl iI1Il11l111II11IIl, Color i1111IIl1ll1l111lIIl111lIl) {
        if (this.replaying) {
            super.drawRoundedBorder(f, f2, f3, f4, f5, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TZ);
        i1Il1lIIlIll1I111IlII.Tm = f;
        i1Il1lIIlIll1I111IlII.Tn = f2;
        i1Il1lIIlIll1I111IlII.To = f3;
        i1Il1lIIlIll1I111IlII.Tp = f4;
        i1Il1lIIlIll1I111IlII.Tq = f5;
        i1Il1lIIlIll1I111IlII.TD = iI1Il11l111II11IIl;
        i1Il1lIIlIll1I111IlII.TE = HudQueuedContext.tint(i1111IIl1ll1l111lIIl111lIl);
        IIll1ll1I111lI.l1I1IlllIlI(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawRect(float f, float f2, float f3, float f4, Color i1111IIl1ll1l111lIIl111lIl) {
        if (this.replaying) {
            super.drawRect(f, f2, f3, f4, i1111IIl1ll1l111lIIl111lIl);
            return;
        }
        IIll1ll1I111lI.l1I1IlllIlI(this.queueMatrix(), f, f2, f3, f4, HudQueuedContext.tint(i1111IIl1ll1l111lIIl111lIl));
    }

    @Override
    public void drawTextWithShadow(TextRenderer textRenderer, OrderedText text, int x, int y, int color) {
        if (this.replaying) {
            super.drawTextWithShadow(textRenderer, text, x, y, color);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TO);
        i1Il1lIIlIll1I111IlII.TD = textRenderer;
        i1Il1lIIlIll1I111IlII.TE = text;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        i1Il1lIIlIll1I111IlII.Tv = HudQueuedContext.tint(color);
        IIll1ll1I111lI.l1lll11l1l(i1Il1lIIlIll1I111IlII);
    }

    private Matrix4f fillGradient() {
        return null;
    }

    @Override
    public void drawText(Font font, String string, float f, float f2, Color i1111IIl1ll1l111lIIl111lIl) {
        if (this.replaying) {
            super.drawText(font, string, f, f2, i1111IIl1ll1l111lIIl111lIl);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TG);
        i1Il1lIIlIll1I111IlII.TD = font;
        i1Il1lIIlIll1I111IlII.TE = string;
        i1Il1lIIlIll1I111IlII.TF = HudQueuedContext.tint(i1111IIl1ll1l111lIIl111lIl);
        i1Il1lIIlIll1I111IlII.Tm = f;
        i1Il1lIIlIll1I111IlII.Tn = f2;
        IIll1ll1I111lI.l1lll11l1l(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawGuiTexture(RenderPipeline pipeline, Identifier sprite, int x, int y, int width, int height) {
        if (this.replaying) {
            super.drawGuiTexture(pipeline, sprite, x, y, width, height);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Um);
        i1Il1lIIlIll1I111IlII.TD = pipeline;
        i1Il1lIIlIll1I111IlII.TE = sprite;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        i1Il1lIIlIll1I111IlII.Tv = width;
        i1Il1lIIlIll1I111IlII.Tw = height;
        i1Il1lIIlIll1I111IlII.Tx = HudQueuedContext.tint(-1);
        IIll1ll1I111lI.l1I1IlllIlI(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawRoundedBorder(float f, float f2, float f3, float f4, float f5, II1Il11l111II11IIl iI1Il11l111II11IIl, lIIl11l111lIIl1ll lIIl11l111lIIl1ll2) {
        if (this.replaying) {
            super.drawRoundedBorder(f, f2, f3, f4, f5, iI1Il11l111II11IIl, lIIl11l111lIIl1ll2);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TY);
        i1Il1lIIlIll1I111IlII.Tm = f;
        i1Il1lIIlIll1I111IlII.Tn = f2;
        i1Il1lIIlIll1I111IlII.To = f3;
        i1Il1lIIlIll1I111IlII.Tp = f4;
        i1Il1lIIlIll1I111IlII.Tq = f5;
        i1Il1lIIlIll1I111IlII.TD = iI1Il11l111II11IIl;
        i1Il1lIIlIll1I111IlII.TE = HudQueuedContext.tint(lIIl11l111lIIl1ll2);
        IIll1ll1I111lI.l1I1IlllIlI(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawItem(ItemStack item, int x, int y) {
        if (this.replaying) {
            super.drawItem(item, x, y);
            return;
        }
        if (HudQueuedContext.itemsHidden()) {
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Ut);
        i1Il1lIIlIll1I111IlII.TD = item;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        IIll1ll1I111lI.IllI1l1l1(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawCooldownProgress(ItemStack itemStack, int n, int n2) {
        if (this.replaying) {
            super.drawCooldownProgress(itemStack, n, n2);
            return;
        }
        if (HudQueuedContext.itemsHidden()) {
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Uv);
        i1Il1lIIlIll1I111IlII.TD = itemStack;
        i1Il1lIIlIll1I111IlII.Tt = n;
        i1Il1lIIlIll1I111IlII.Tu = n2;
        IIll1ll1I111lI.IllI1l1l1(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawItemWithoutEntity(ItemStack stack, int x, int y) {
        if (this.replaying) {
            super.drawItemWithoutEntity(stack, x, y);
            return;
        }
        if (HudQueuedContext.itemsHidden()) {
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Uy);
        i1Il1lIIlIll1I111IlII.TD = stack;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        IIll1ll1I111lI.IllI1l1l1(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawText(Font font, String string, float f, float f2, Color i1111IIl1ll1l111lIIl111lIl, boolean bl, float f3, float f4, float f5) {
        if (this.replaying) {
            super.drawText(font, string, f, f2, i1111IIl1ll1l111lIIl111lIl, bl, f3, f4, f5);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TH);
        i1Il1lIIlIll1I111IlII.TD = font;
        i1Il1lIIlIll1I111IlII.TE = string;
        i1Il1lIIlIll1I111IlII.TF = HudQueuedContext.tint(i1111IIl1ll1l111lIIl111lIl);
        i1Il1lIIlIll1I111IlII.Tm = f;
        i1Il1lIIlIll1I111IlII.Tn = f2;
        i1Il1lIIlIll1I111IlII.TC = bl;
        i1Il1lIIlIll1I111IlII.To = f3;
        i1Il1lIIlIll1I111IlII.Tp = f4;
        i1Il1lIIlIll1I111IlII.Tq = f5;
        IIll1ll1I111lI.l1lll11l1l(i1Il1lIIlIll1I111IlII);
    }

    public static HudQueuedContext of(Animation ilIlll1llI1I11l11l111I1l1) {
        if (ilIlll1llI1I11l11l111I1l1 instanceof HudQueuedContext) {
            HudQueuedContext hudQueuedContext = (HudQueuedContext)ilIlll1llI1I11l11l111I1l1;
            return hudQueuedContext;
        }
        return new HudQueuedContext(ilIlll1llI1I11l11l111I1l1);
    }

    @Override
    public void enableScissor(int x1, int y1, int x2, int y2) {
        if (this.replaying) {
            super.enableScissor(x1, y1, x2, y2);
            return;
        }
        IIll1ll1I111lI.II1Il11l111II11IIl(this, this.queueMatrix(), x1, y1, x2, y2);
    }

    private void queueRect(int n, int n2, int n3, int n4, int n5) {
        int n6 = Math.min(n, n3);
        int n7 = Math.min(n2, n4);
        int n8 = Math.max(n, n3);
        int n9 = Math.max(n2, n4);
        IIll1ll1I111lI.l1I1IlllIlI(this.queueMatrix(), n6, n7, n8 - n6, n9 - n7, HudQueuedContext.tint(Color.Ill1lI1l1IlI1ll1llll(n5)));
    }

    @Override
    public void drawTexture(RenderPipeline pipeline, Identifier sprite, int x, int y, float u, float v, int width, int height, int textureWidth, int textureHeight, int color) {
        if (this.replaying) {
            super.drawTexture(pipeline, sprite, x, y, u, v, width, height, textureWidth, textureHeight, color);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Uq);
        i1Il1lIIlIll1I111IlII.TD = pipeline;
        i1Il1lIIlIll1I111IlII.TE = sprite;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        i1Il1lIIlIll1I111IlII.Tm = u;
        i1Il1lIIlIll1I111IlII.Tn = v;
        i1Il1lIIlIll1I111IlII.Tv = width;
        i1Il1lIIlIll1I111IlII.Tw = height;
        i1Il1lIIlIll1I111IlII.Tx = textureWidth;
        i1Il1lIIlIll1I111IlII.Ty = textureHeight;
        i1Il1lIIlIll1I111IlII.Tz = HudQueuedContext.tint(color);
        IIll1ll1I111lI.l1I1IlllIlI(i1Il1lIIlIll1I111IlII);
    }

    public static float getAlpha() {
        if (__avt == 23070) {
            return alpha;
        }
        throw new IllegalStateException();
    }

    @Override
    public void drawSpriteStretched(RenderPipeline pipeline, Sprite sprite, int x, int y, int width, int height, int color) {
        if (this.replaying) {
            super.drawSpriteStretched(pipeline, sprite, x, y, width, height, color);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Ul);
        i1Il1lIIlIll1I111IlII.TD = pipeline;
        i1Il1lIIlIll1I111IlII.TE = sprite;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        i1Il1lIIlIll1I111IlII.Tv = width;
        i1Il1lIIlIll1I111IlII.Tw = height;
        i1Il1lIIlIll1I111IlII.Tx = HudQueuedContext.tint(color);
        IIll1ll1I111lI.l1I1IlllIlI(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawText(Font font, String string, float f, float f2, int n, boolean bl, float f3, float f4, float f5) {
        if (this.replaying) {
            super.drawText(font, string, f, f2, n, bl, f3, f4, f5);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TI);
        i1Il1lIIlIll1I111IlII.TD = font;
        i1Il1lIIlIll1I111IlII.TE = string;
        i1Il1lIIlIll1I111IlII.Tm = f;
        i1Il1lIIlIll1I111IlII.Tn = f2;
        i1Il1lIIlIll1I111IlII.Tt = HudQueuedContext.tint(n);
        i1Il1lIIlIll1I111IlII.TC = bl;
        i1Il1lIIlIll1I111IlII.To = f3;
        i1Il1lIIlIll1I111IlII.Tp = f4;
        i1Il1lIIlIll1I111IlII.Tq = f5;
        IIll1ll1I111lI.l1lll11l1l(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawTexture(Identifier identifier, float f, float f2, float f3, float f4, Color i1111IIl1ll1l111lIIl111lIl) {
        if (this.replaying) {
            super.drawTexture(identifier, f, f2, f3, f4, i1111IIl1ll1l111lIIl111lIl);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Ub);
        i1Il1lIIlIll1I111IlII.TD = identifier;
        i1Il1lIIlIll1I111IlII.TE = HudQueuedContext.tint(i1111IIl1ll1l111lIIl111lIl);
        i1Il1lIIlIll1I111IlII.Tm = f;
        i1Il1lIIlIll1I111IlII.Tn = f2;
        i1Il1lIIlIll1I111IlII.To = f3;
        i1Il1lIIlIll1I111IlII.Tp = f4;
        IIll1ll1I111lI.l1I1IlllIlI(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawText(Font font, String string, float f, float f2, lIIl11l111lIIl1ll lIIl11l111lIIl1ll2) {
        if (this.replaying) {
            super.drawText(font, string, f, f2, lIIl11l111lIIl1ll2);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TJ);
        i1Il1lIIlIll1I111IlII.TD = font;
        i1Il1lIIlIll1I111IlII.TE = string;
        i1Il1lIIlIll1I111IlII.TF = HudQueuedContext.tint(lIIl11l111lIIl1ll2);
        i1Il1lIIlIll1I111IlII.Tm = f;
        i1Il1lIIlIll1I111IlII.Tn = f2;
        IIll1ll1I111lI.l1lll11l1l(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawItemBar(ItemStack itemStack, int n, int n2) {
        if (this.replaying) {
            super.drawItemBar(itemStack, n, n2);
            return;
        }
        if (HudQueuedContext.itemsHidden()) {
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Uu);
        i1Il1lIIlIll1I111IlII.TD = itemStack;
        i1Il1lIIlIll1I111IlII.Tt = n;
        i1Il1lIIlIll1I111IlII.Tu = n2;
        IIll1ll1I111lI.IllI1l1l1(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void fillGradient(int startX, int startY, int endX, int endY, int colorStart, int colorEnd) {
        if (this.replaying) {
            super.fillGradient(startX, startY, endX, endY, colorStart, colorEnd);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Uh);
        i1Il1lIIlIll1I111IlII.Tt = startX;
        i1Il1lIIlIll1I111IlII.Tu = startY;
        i1Il1lIIlIll1I111IlII.Tv = endX;
        i1Il1lIIlIll1I111IlII.Tw = endY;
        i1Il1lIIlIll1I111IlII.Tx = HudQueuedContext.tint(colorStart);
        i1Il1lIIlIll1I111IlII.Ty = HudQueuedContext.tint(colorEnd);
        IIll1ll1I111lI.l1I1IlllIlI(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawStackOverlay(TextRenderer textRenderer, ItemStack stack, int x, int y, String stackCountText) {
        if (this.replaying) {
            super.drawStackOverlay(textRenderer, stack, x, y, stackCountText);
            return;
        }
        if (HudQueuedContext.itemsHidden()) {
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TU);
        i1Il1lIIlIll1I111IlII.TD = textRenderer;
        i1Il1lIIlIll1I111IlII.TE = stack;
        i1Il1lIIlIll1I111IlII.TF = stackCountText;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        IIll1ll1I111lI.l1lll11l1l(i1Il1lIIlIll1I111IlII);
    }

    public void getAlpha(TextRenderer textRenderer, OrderedText orderedText, int n, int n2, int n3, boolean bl) {
    }

    public static void setAlpha(float f) {
        if (__avt == 23070) {
            alpha = Math.max(0.0f, Math.min(1.0f, f));
            return;
        }
        throw new IllegalStateException();
    }

    @Override
    public void drawItem(LivingEntity entity, ItemStack stack, int x, int y, int seed) {
        if (this.replaying) {
            super.drawItem(entity, stack, x, y, seed);
            return;
        }
        if (HudQueuedContext.itemsHidden()) {
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.UA);
        i1Il1lIIlIll1I111IlII.TD = entity;
        i1Il1lIIlIll1I111IlII.TE = stack;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        i1Il1lIIlIll1I111IlII.Tv = seed;
        IIll1ll1I111lI.IllI1l1l1(i1Il1lIIlIll1I111IlII);
    }

    public void drawItem(ItemStack itemStack, int n, int n2, int n3, int n4) {
        if (this.replaying) {
            super.drawItem(itemStack, n, n2, n3);
            return;
        }
        if (HudQueuedContext.itemsHidden()) {
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Ux);
        i1Il1lIIlIll1I111IlII.TD = itemStack;
        i1Il1lIIlIll1I111IlII.Tt = n;
        i1Il1lIIlIll1I111IlII.Tu = n2;
        i1Il1lIIlIll1I111IlII.Tv = n3;
        i1Il1lIIlIll1I111IlII.Tw = n4;
        IIll1ll1I111lI.IllI1l1l1(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawWrappedText(TextRenderer textRenderer, StringVisitable text, int x, int y, int width, int color, boolean shadow) {
        if (this.replaying) {
            super.drawWrappedText(textRenderer, text, x, y, width, color, shadow);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TS);
        i1Il1lIIlIll1I111IlII.TD = textRenderer;
        i1Il1lIIlIll1I111IlII.TE = text;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        i1Il1lIIlIll1I111IlII.Tv = width;
        i1Il1lIIlIll1I111IlII.Tw = HudQueuedContext.tint(color);
        i1Il1lIIlIll1I111IlII.TC = shadow;
        IIll1ll1I111lI.l1lll11l1l(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawGuiTexture(RenderPipeline pipeline, Identifier sprite, int x, int y, int width, int height, int color) {
        if (this.replaying) {
            super.drawGuiTexture(pipeline, sprite, x, y, width, height, color);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Un);
        i1Il1lIIlIll1I111IlII.TD = pipeline;
        i1Il1lIIlIll1I111IlII.TE = sprite;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        i1Il1lIIlIll1I111IlII.Tv = width;
        i1Il1lIIlIll1I111IlII.Tw = height;
        i1Il1lIIlIll1I111IlII.Tx = HudQueuedContext.tint(color);
        IIll1ll1I111lI.l1I1IlllIlI(i1Il1lIIlIll1I111IlII);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void replayCommand(I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII) {
        Matrix3x2fStack matrix3x2fStack = this.getMatrices();
        boolean bl = this.replaying;
        matrix3x2fStack.pushMatrix();
        l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl((Matrix3x2f)matrix3x2fStack, (Matrix4fc)i1Il1lIIlIll1I111IlII.Tl);
        this.replaying = true;
        try {
            this.dispatch(i1Il1lIIlIll1I111IlII);
        }
        finally {
            this.replaying = bl;
            matrix3x2fStack.popMatrix();
        }
    }

    public void fillGradient(RenderLayer renderLayer, int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        if (this.replaying) {
            super.fillGradient(n, n2, n3, n4, n5, n6);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Uj);
        i1Il1lIIlIll1I111IlII.TD = renderLayer;
        i1Il1lIIlIll1I111IlII.Tt = n;
        i1Il1lIIlIll1I111IlII.Tu = n2;
        i1Il1lIIlIll1I111IlII.Tv = n3;
        i1Il1lIIlIll1I111IlII.Tw = n4;
        i1Il1lIIlIll1I111IlII.Tx = HudQueuedContext.tint(n5);
        i1Il1lIIlIll1I111IlII.Ty = HudQueuedContext.tint(n6);
        i1Il1lIIlIll1I111IlII.Tz = n7;
        IIll1ll1I111lI.l1I1IlllIlI(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawText(TextRenderer textRenderer, String text, int x, int y, int color, boolean shadow) {
        if (this.replaying) {
            super.drawText(textRenderer, text, x, y, color, shadow);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TN);
        i1Il1lIIlIll1I111IlII.TD = textRenderer;
        i1Il1lIIlIll1I111IlII.TE = text;
        i1Il1lIIlIll1I111IlII.Tt = x;
        i1Il1lIIlIll1I111IlII.Tu = y;
        i1Il1lIIlIll1I111IlII.Tv = HudQueuedContext.tint(color);
        i1Il1lIIlIll1I111IlII.TC = shadow;
        IIll1ll1I111lI.l1lll11l1l(i1Il1lIIlIll1I111IlII);
    }

    private static int tint(int n) {
        if (alpha >= 0.999f) {
            return n;
        }
        int n2 = Math.round((float)(n >>> 24 & 0xFF) * alpha);
        return n2 << 24 | n & 0xFFFFFF;
    }

    @Override
    public void drawGuiTexture(RenderPipeline pipeline, Identifier sprite, int textureWidth, int textureHeight, int u, int v, int x, int y, int width, int height) {
        if (this.replaying) {
            super.drawGuiTexture(pipeline, sprite, textureWidth, textureHeight, u, v, x, y, width, height);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Uo);
        i1Il1lIIlIll1I111IlII.TD = pipeline;
        i1Il1lIIlIll1I111IlII.TE = sprite;
        i1Il1lIIlIll1I111IlII.Tt = textureWidth;
        i1Il1lIIlIll1I111IlII.Tu = textureHeight;
        i1Il1lIIlIll1I111IlII.Tv = u;
        i1Il1lIIlIll1I111IlII.Tw = v;
        i1Il1lIIlIll1I111IlII.Tx = x;
        i1Il1lIIlIll1I111IlII.Ty = y;
        i1Il1lIIlIll1I111IlII.Tz = width;
        i1Il1lIIlIll1I111IlII.TA = height;
        i1Il1lIIlIll1I111IlII.TB = HudQueuedContext.tint(-1);
        IIll1ll1I111lI.l1I1IlllIlI(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawRoundedCornerOnly(float f, float f2, float f3, float f4, float f5, II1Il11l111II11IIl iI1Il11l111II11IIl, Color i1111IIl1ll1l111lIIl111lIl, float f6) {
        if (this.replaying) {
            super.drawRoundedCornerOnly(f, f2, f3, f4, f5, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl, f6);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Ua);
        i1Il1lIIlIll1I111IlII.Tm = f;
        i1Il1lIIlIll1I111IlII.Tn = f2;
        i1Il1lIIlIll1I111IlII.To = f3;
        i1Il1lIIlIll1I111IlII.Tp = f4;
        i1Il1lIIlIll1I111IlII.Tq = f5;
        i1Il1lIIlIll1I111IlII.Tr = f6;
        i1Il1lIIlIll1I111IlII.TD = iI1Il11l111II11IIl;
        i1Il1lIIlIll1I111IlII.TE = HudQueuedContext.tint(i1111IIl1ll1l111lIIl111lIl);
        IIll1ll1I111lI.l1I1IlllIlI(i1Il1lIIlIll1I111IlII);
    }

    @Override
    public void drawText(Font font, Text text, float f, float f2) {
        if (this.replaying) {
            super.drawText(font, text, f, f2);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TL);
        i1Il1lIIlIll1I111IlII.TD = font;
        i1Il1lIIlIll1I111IlII.TE = text;
        i1Il1lIIlIll1I111IlII.Tm = f;
        i1Il1lIIlIll1I111IlII.Tn = f2;
        IIll1ll1I111lI.l1lll11l1l(i1Il1lIIlIll1I111IlII);
    }

    private static Color tint(Color i1111IIl1ll1l111lIIl111lIl) {
        return alpha >= 0.999f || i1111IIl1ll1l111lIIl111lIl == null ? i1111IIl1ll1l111lIIl111lIl : i1111IIl1ll1l111lIIl111lIl.I1lllIIlIlll(alpha);
    }

    @Override
    public void drawRoundedTexture(Identifier identifier, float f, float f2, float f3, float f4, II1Il11l111II11IIl iI1Il11l111II11IIl) {
        if (this.replaying) {
            super.drawRoundedTexture(identifier, f, f2, f3, f4, iI1Il11l111II11IIl);
            return;
        }
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.queueCommand(I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Ud);
        i1Il1lIIlIll1I111IlII.TD = identifier;
        i1Il1lIIlIll1I111IlII.TE = iI1Il11l111II11IIl;
        i1Il1lIIlIll1I111IlII.TF = HudQueuedContext.tint(Color.Sa);
        i1Il1lIIlIll1I111IlII.Tm = f;
        i1Il1lIIlIll1I111IlII.Tn = f2;
        i1Il1lIIlIll1I111IlII.To = f3;
        i1Il1lIIlIll1I111IlII.Tp = f4;
        IIll1ll1I111lI.l1I1IlllIlI(i1Il1lIIlIll1I111IlII);
    }
}

