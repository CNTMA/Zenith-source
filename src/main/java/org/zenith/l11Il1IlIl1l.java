/*
 * Decompiled with CFR 0.152.
 */
package org.zenith;

import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.zenith.Color;
import org.zenith.I1lIIIl1l11II1l1l11lIIIIl11ll;
import org.zenith.I1llIIl1l11lIIl1IlIIl1;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.ll1I1Il1111lIIIl;
import org.zenith.ll1IIIII1I11l11;
import org.zenith.utility.render.display.base.CustomDrawContext;
import org.zenith.utility.render.display.base.II1Il11l111II11IIl;

public final class l11Il1IlIl1l {
    public static final Color IIl11IlI1ll1I1;
    public static final Color I11II11llI1lIIIIl1Il1l;
    public static final Color Il11I1I11II1I11ll;
    public static final Color l111I1ll111I1l;
    public static final Color I1III1111Ill11I1I11I11l1I;
    private static final int __avt = 23070;

    private l11Il1IlIl1l() {
    }

    public static void II1Il11l111II11IIl(CustomDrawContext customDrawContext, ll1I1Il1111lIIIl ll1I1Il1111lIIIl2, BlockPos blockPos) {
        Object object;
        MinecraftClient minecraftClient = MinecraftClient.getInstance();
        if (minecraftClient.player == null) {
            return;
        }
        Vec3d vec3d = minecraftClient.getEntityRenderDispatcher().camera.getCameraPos();
        for (I1llIIl1l11lIIl1IlIIl1 record : ll1I1Il1111lIIIl2.llIIII1llIIIlll1()) {
            object = record.lIl1llIIlIlIlI111I();
            Vec3d vec3d2 = new Vec3d((((Box)object).minX + ((Box)object).maxX) / 2.0, ((Box)object).maxY + 0.25, (((Box)object).minZ + ((Box)object).maxZ) / 2.0);
            String string = null;
            if (record.lI1IlI1I111() && record.ll11l1ll1() != I1lIIIl1l11II1l1l11lIIIIl11ll.Il1IllI1l1Il11l1IllI && record.I11l1IlI11l1llIll1llIl1IlI().lI11IIIl111lI1IIII1lIIII()) {
                int n = record.I11l1IlI11l1llIll1llIl1IlI().lIlI1Il11lIl();
                string = n == 0 ? "\u043f\u043e\u043b\u043e\u043d" : "\u0441\u0432\u043e\u0431\u043e\u0434\u043d\u043e " + n + "/" + record.I11l1IlI11l1llIll1llIl1IlI().size();
            }
            List<ItemStack> list = record.lI1IlI1I111() && record.I11l1IlI11l1llIll1llIl1IlI().lI11IIIl111lI1IIII1lIIII() ? record.I11l1IlI11l1llIll1llIl1IlI().ll1l1111ll1llII11llI11llIIII1(4) : List.of();
            l11Il1IlIl1l.II1Il11l111II11IIl(customDrawContext, vec3d, vec3d2, l11Il1IlIl1l.l1I1IlllIlI(record), string, list, l11Il1IlIl1l.II1Il11l111II11IIl(record), blockPos != null && record.ConfigManager(blockPos));
        }
        for (ll1I1Il1111lIIIl.II1Il11l111II11IIl iI1Il11l111II11IIl : ll1I1Il1111lIIIl2.III1lII1lIllI1IlIIlIIIIIll()) {
            object = Vec3d.ofCenter(iI1Il11l111II11IIl.pos()).add(0.0, 0.75, 0.0);
            l11Il1IlIl1l.II1Il11l111II11IIl(customDrawContext, vec3d, (Vec3d)object, iI1Il11l111II11IIl.lI1IlI1I111() ? "\u0412\u0435\u0440\u0441\u0442\u0430\u043a" : "\u041d\u0435\u0442 \u0434\u043e\u0441\u0442\u0443\u043f\u0430", null, List.of(), iI1Il11l111II11IIl.lI1IlI1I111() ? I1III1111Ill11I1I11I11l1I : l111I1ll111I1l, blockPos != null && blockPos.equals(iI1Il11l111II11IIl.pos()));
        }
    }

    public static String l1I1IlllIlI(I1llIIl1l11lIIl1IlIIl1 i1llIIl1l11lIIl1IlIIl1) {
        if (__avt == 23070) {
            if (!i1llIIl1l11lIIl1IlIIl1.lI1IlI1I111()) {
                return "\u041d\u0435\u0442 \u0434\u043e\u0441\u0442\u0443\u043f\u0430";
            }
            return i1llIIl1l11lIIl1IlIIl1.ll11l1ll1().label();
        }
        throw new IllegalStateException();
    }

    static {
        __avt = l11Il1IlIl1l.__aetherealVaultGate();
        IIl11IlI1ll1I1 = new Color(255, 168, 64);
        I11II11llI1lIIIIl1Il1l = new Color(96, 214, 128);
        Il11I1I11II1I11ll = new Color(130, 146, 170);
        l111I1ll111I1l = new Color(232, 92, 104);
        I1III1111Ill11I1I11I11l1I = new Color(176, 128, 255);
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    private static void II1Il11l111II11IIl(CustomDrawContext customDrawContext, Vec3d vec3d, Vec3d vec3d2, String string, String string2, List<ItemStack> list, Color i1111IIl1ll1l111lIIl111lIl, boolean bl) {
        Vec3d vec3d3 = ll1IIIII1I11l11.lllI1l1lllIl1l1(vec3d2);
        if (vec3d3.z <= 0.0 || vec3d3.z >= 1.0) {
            return;
        }
        double range = Math.sqrt(vec3d.squaredDistanceTo(vec3d2));
        float f = (float)Math.max(0.55, Math.min(1.15, 3.2 / Math.max(0.5, range)));
        Font font = Fonts.NEW_MEDIUM.getFont(6.5f * f);
        Font font2 = Fonts.NEW_REGULAR.getFont(5.2f * f);
        float f2 = 3.5f * f;
        float f3 = 10.0f * f;
        float f4 = font.width(string);
        float f5 = string2 == null ? 0.0f : font2.width(string2);
        float f6 = list.isEmpty() ? 0.0f : (float)list.size() * (f3 + f) - f;
        float f7 = Math.max(f4, Math.max(f5, f6)) + f2 * 2.0f + 3.0f * f;
        float f8 = f2 * 2.0f + font.height() + (string2 == null ? 0.0f : font2.height() + 1.5f * f) + (list.isEmpty() ? 0.0f : f3 + 2.0f * f);
        float f9 = (float)vec3d3.x - f7 / 2.0f;
        float f10 = (float)vec3d3.y - f8;
        customDrawContext.drawRoundedRect(f9, f10, f7, f8, II1Il11l111II11IIl.RenderScreenEvent(3.0f * f), new Color(10, 10, 14, bl ? 200 : 150));
        customDrawContext.drawRoundedRect(f9, f10, 2.0f * f, f8, II1Il11l111II11IIl.RenderScreenEvent(1.0f * f), i1111IIl1ll1l111lIIl111lIl.IlI11I1llI1IIlIIIIlII1l1(bl ? 255 : 210));
        float f11 = f9 + f2 + 2.0f * f;
        float f12 = f10 + f2;
        customDrawContext.drawText(font, string, f11, f12, i1111IIl1ll1l111lIIl111lIl.III1lII1lI1llIlllIl11lI1I1I1l1(0.15f));
        f12 += font.height() + 1.5f * f;
        if (string2 != null) {
            customDrawContext.drawText(font2, string2, f11, f12, new Color(210, 210, 218));
            f12 += font2.height() + 2.0f * f;
        }
        for (ItemStack itemStack : list) {
            customDrawContext.getMatrices().pushMatrix();
            customDrawContext.getMatrices().translate(f11, f12);
            customDrawContext.getMatrices().scale(f3 / 16.0f, f3 / 16.0f);
            customDrawContext.drawItem(itemStack, 0, 0);
            customDrawContext.getMatrices().popMatrix();
            f11 += f3 + f;
        }
    }

    public static Color II1Il11l111II11IIl(I1llIIl1l11lIIl1IlIIl1 i1llIIl1l11lIIl1IlIIl1) {
        if (__avt == 23070) {
            if (!i1llIIl1l11lIIl1IlIIl1.lI1IlI1I111()) {
                return l111I1ll111I1l;
            }
            return switch (i1llIIl1l11lIIl1IlIIl1.ll11l1ll1()) {
                default -> throw new MatchException(null, null);
                case I1lIIIl1l11II1l1l11lIIIIl11ll.IIlllIIl1lIlI -> IIl11IlI1ll1I1;
                case I1lIIIl1l11II1l1l11lIIIIl11ll.III11II1I1IlIl -> I11II11llI1lIIIIl1Il1l;
                case I1lIIIl1l11II1l1l11lIIIIl11ll.Il1IllI1l1Il11l1IllI -> Il11I1I11II1I11ll;
            };
        }
        throw new IllegalStateException();
    }

    public static void II1Il11l111II11IIl(ll1I1Il1111lIIIl ll1I1Il1111lIIIl2, BlockPos blockPos) {
        float f;
        Color i1111IIl1ll1l111lIIl111lIl;
        boolean bl;
        float f2 = 0.5f + 0.5f * (float)Math.sin((double)System.currentTimeMillis() / 180.0);
        for (I1llIIl1l11lIIl1IlIIl1 record : ll1I1Il1111lIIIl2.llIIII1llIIIlll1()) {
            bl = blockPos != null && record.ConfigManager(blockPos);
            i1111IIl1ll1l111lIIl111lIl = l11Il1IlIl1l.II1Il11l111II11IIl(record);
            float f3 = record.lI1IlI1I111() ? (bl ? 0.75f + 0.25f * f2 : 0.7f) : (f = 0.35f);
            float f4 = record.lI1IlI1I111() ? (bl ? 0.22f : 0.08f) : 0.03f;
            Box box = record.lIl1llIIlIlIlI111I().contract(0.03);
            l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(box, i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(f).II11IllIIll1Ill1llIIlllIlI(), i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(f4).II11IllIIll1Ill1llIIlllIlI(), bl ? 2.2f : 1.3f, true, true, false);
        }
        for (ll1I1Il1111lIIIl.II1Il11l111II11IIl iI1Il11l111II11IIl : ll1I1Il1111lIIIl2.III1lII1lIllI1IlIIlIIIIIll()) {
            bl = blockPos != null && blockPos.equals(iI1Il11l111II11IIl.pos());
            Color i1111IIl1ll1l111lIIl111lIl2 = i1111IIl1ll1l111lIIl111lIl = iI1Il11l111II11IIl.lI1IlI1I111() ? I1III1111Ill11I1I11I11l1I : l111I1ll111I1l;
            f = iI1Il11l111II11IIl.lI1IlI1I111() ? (bl ? 0.75f + 0.25f * f2 : 0.6f) : 0.3f;
            l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(new Box(iI1Il11l111II11IIl.pos()).contract(0.03), i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(f).II11IllIIll1Ill1llIIlllIlI(), i1111IIl1ll1l111lIIl111lIl.CosmeticsCatalog(bl ? 0.2f : 0.06f).II11IllIIll1Ill1llIIlllIlI(), bl ? 2.2f : 1.2f, true, true, false);
        }
    }
}

