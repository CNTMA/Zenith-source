/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.fabric.api.client.screen.v1.ScreenEvents
 *  net.fabricmc.fabric.api.client.screen.v1.Screens
 *  net.fabricmc.loader.api.FabricLoader
 */
package org.zenith.client.screens.proxy;

import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.ThreePartsLayoutWidget;
import net.minecraft.text.Text;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.IIlI1IIllllIIIl;
import org.zenith.client.screens.proxy.FreeProxyScreen;
import org.zenith.lllIIlI1l1II11I1lII1;
import org.zenith.utility.mixin.accessors.MultiplayerScreenAccessor;

public final class FreeProxyButton {
    private static final int PROXY_SERVER_RIGHT = 125;
    private static final int PROXY_SERVER_Y = 5;
    private static final int WIDTH = 120;
    private static final int HEIGHT = 20;
    private static final int GAP = 4;
    private static final Map<Screen, ButtonWidget> BUTTONS;
    private static final int __avt = 23070;

    private static boolean proxyServerLoaded() {
        FabricLoader fabricLoader = FabricLoader.getInstance();
        return fabricLoader.isModLoaded("proxyserver") || fabricLoader.isModLoaded("proxyserverupdated");
    }

    private static void updateLabel(ButtonWidget buttonWidget) {
        String string = FreeProxyButton.label();
        if (!string.equals(buttonWidget.getMessage().getString())) {
            buttonWidget.setMessage(Text.literal(string));
        }
    }

    private static void attach(Screen screen2, int n) {
        if (__avt == 23070) {
            int n2;
            ClickableWidget clickableWidget = FreeProxyButton.proxyServerButton(screen2);
            boolean bl = clickableWidget != null || FreeProxyButton.proxyServerLoaded();
            int n3 = clickableWidget != null ? clickableWidget.getX() : n - 125;
            int n4 = n2 = clickableWidget != null ? clickableWidget.getWidth() : 120;
            int n5 = !bl ? 5 : (clickableWidget != null ? clickableWidget.getBottom() : 25) + 4;
            ButtonWidget buttonWidget2 = BUTTONS.get(screen2);
            if (buttonWidget2 == null || !screen2.children().contains(buttonWidget2)) {
                buttonWidget2 = ButtonWidget.builder(Text.literal(FreeProxyButton.label()), buttonWidget -> FreeProxyButton.open(screen2)).dimensions(n3, n5, n2, 20).tooltip(Tooltip.of(Text.literal(FreeProxyScreen.t("menu.proxy.free.tooltip")))).build();
                Screens.getButtons((Screen)screen2).add(buttonWidget2);
                BUTTONS.put(screen2, buttonWidget2);
            } else {
                buttonWidget2.setDimensionsAndPosition(n2, 20, n3, n5);
            }
            ButtonWidget buttonWidget3 = buttonWidget2;
            ScreenEvents.afterTick((Screen)screen2).register(screen -> FreeProxyButton.updateLabel(buttonWidget3));
            if (bl) {
                FreeProxyButton.makeRoom(screen2, n5 + 20 + 4);
            }
            FreeProxyButton.free().I1ll111l11l1I1();
            return;
        }
        throw new IllegalStateException();
    }

    private static void makeRoom(Screen screen, int n) {
        MultiplayerScreenAccessor multiplayerScreenAccessor = (MultiplayerScreenAccessor)((Object)screen);
        ThreePartsLayoutWidget threePartsLayoutWidget = multiplayerScreenAccessor.zenith$getLayout();
        if (threePartsLayoutWidget == null || threePartsLayoutWidget.getHeaderHeight() >= n) {
            return;
        }
        threePartsLayoutWidget.setHeaderHeight(n);
        multiplayerScreenAccessor.zenith$refreshWidgetPositions();
    }

    private static ClickableWidget proxyServerButton(Screen screen) {
        try {
            Object object = Class.forName("ru.fiw.proxyserver.ProxyServer").getField("proxyMenuButton").get(null);
            if (object instanceof ClickableWidget) {
                ClickableWidget clickableWidget = (ClickableWidget)object;
                if (screen.children().contains(clickableWidget)) {
                    return clickableWidget;
                }
            }
        }
        catch (LinkageError | ReflectiveOperationException throwable) {
            // empty catch block
        }
        return null;
    }

    private static lllIIlI1l1II11I1lII1 free() {
        return II1Il11l111II11IIl.l1I1IlllIlI().I1lll11Il1l1lIllIll().l11II11I1111I1l1IllII1l();
    }

    static {
        __avt = FreeProxyButton.__aetherealVaultGate();
        BUTTONS = new WeakHashMap<Screen, ButtonWidget>();
    }

    private FreeProxyButton() {
    }

    private static void open(Screen screen) {
        lllIIlI1l1II11I1lII1 lllIIlI1l1II11I1lII12 = FreeProxyButton.free();
        switch (lllIIlI1l1II11I1lII12.I1llll1Il1l1Il1llIl1II()) {
            case I1IlIl1lII1I: 
            case Il1Il1IlIlllIlll1IIIIlIlIlI1I: 
            case l1III11lIIlII1Il1IlIl: 
            case lI1I1l1lll: 
            case I1Il1I11lIlllIII1lI1I1IIlI1lII: 
            case llII111I1IllIlIl1Illl: {
                lllIIlI1l1II11I1lII12.IlI1lI1llIlIIlI1l1l1I1I1III1();
                break;
            }
        }
        MinecraftClient.getInstance().setScreen(new FreeProxyScreen(screen));
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    public static void install() {
        if (__avt == 23070) {
            ScreenEvents.AFTER_INIT.register((minecraftClient, screen, n, n2) -> {
                if (screen instanceof MultiplayerScreen) {
                    FreeProxyButton.attach(screen, n);
                }
            });
            return;
        }
        throw new IllegalStateException();
    }

    private static String label() {
        lllIIlI1l1II11I1lII1 lllIIlI1l1II11I1lII12 = FreeProxyButton.free();
        return switch (lllIIlI1l1II11I1lII12.I1llll1Il1l1Il1llIl1II()) {
            case lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.lIIIl111II11IlI111111llll1l1I, lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.I1I1111lIIlIII111IlI1IlII1ll11, lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.I1lll1111lI -> FreeProxyScreen.t("menu.proxy.free.button.waiting");
            case lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.Il1Il11IIl1lIII1 -> {
                String var2_2;
                IIlI1IIllllIIIl var1_1 = lllIIlI1l1II11I1lII12.I111Il1II1I11lIlIlIl11l();
                String v1 = var2_2 = var1_1 == null ? "" : var1_1.server_R1().toUpperCase(Locale.ROOT);
                if (lllIIlI1l1II11I1lII12.isEnabled()) {
                    yield FreeProxyScreen.t("menu.proxy.free.button.active").replace("{server}", var2_2);
                }
                yield FreeProxyScreen.t("menu.proxy.free.button.off");
            }
            case lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.I111l1I1IIll1lIlII1 -> FreeProxyScreen.t("menu.proxy.free.button.expired");
            default -> FreeProxyScreen.t("menu.proxy.free.button");
        };
    }
}

