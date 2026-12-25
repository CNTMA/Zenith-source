/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  baritone.api.BaritoneAPI
 *  baritone.api.Settings
 *  baritone.api.utils.IInputOverrideHandler
 *  baritone.api.utils.input.Input
 */
package org.zenith;

import baritone.api.BaritoneAPI;
import baritone.api.Settings;
import baritone.api.utils.IInputOverrideHandler;
import baritone.api.utils.input.Input;
import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.option.KeyBinding;
import org.zenith.PlayerTickEvent;
import org.zenith.Globals;

public final class l1l1I1I1lIIlIl
implements Globals {
    private static final Input[] wG;
    private static Boolean wH;
    private static Boolean wI;
    private static Boolean wJ;
    private static Integer wK;
    private static Boolean wL;
    private static Double wM;
    private static Double wN;
    private static boolean wO;
    private static final int __avt = 23070;

    public static void apply() {
        if (__avt == 23070) {
            Settings settings = BaritoneAPI.getSettings();
            if (settings == null) {
                return;
            }
            if (wH == null) {
                wH = (Boolean)settings.allowBreak.value;
                wI = (Boolean)settings.allowPlace.value;
                wJ = (Boolean)settings.allowParkourPlace.value;
                wK = (Integer)settings.maxFallHeightNoWater.value;
                wL = (Boolean)settings.remainWithExistingLookDirection.value;
                wM = (Double)settings.randomLooking.value;
                wN = (Double)settings.randomLooking113.value;
            }
            settings.allowBreak.value = Boolean.FALSE;
            settings.allowPlace.value = Boolean.FALSE;
            settings.allowParkourPlace.value = Boolean.FALSE;
            settings.maxFallHeightNoWater.value = 6;
            settings.remainWithExistingLookDirection.value = Boolean.FALSE;
            settings.randomLooking.value = 0.6;
            settings.randomLooking113.value = 0.0;
            return;
        }
        throw new IllegalStateException();
    }

    private static void lIl11I1lIl1I1I1lIll11111I1l() {
        if (l1l1I1I1lIIlIl.GC.player == null || l1l1I1I1lIIlIl.GC.options == null || BaritoneAPI.getProvider() == null) {
            return;
        }
        if (!BaritoneAPI.getProvider().getPrimaryBaritone().getPathingBehavior().isPathing()) {
            if (wO) {
                wO = false;
                for (Input input : wG) {
                    KeyBinding keyBinding = l1l1I1I1lIIlIl.II1Il11l111II11IIl(input);
                    if (keyBinding == null) continue;
                    keyBinding.setPressed(false);
                }
            }
            return;
        }
        IInputOverrideHandler iInputOverrideHandler = BaritoneAPI.getProvider().getPrimaryBaritone().getInputOverrideHandler();
        wO = true;
        for (Input input : wG) {
            KeyBinding keyBinding;
            if (input == Input.SPRINT && l1l1I1I1lIIlIl.GC.player.isTouchingWater() || (keyBinding = l1l1I1I1lIIlIl.II1Il11l111II11IIl(input)) == null) continue;
            keyBinding.setPressed(iInputOverrideHandler.isInputForcedDown(input));
        }
    }

    public static void restore() {
        if (__avt == 23070) {
            Settings settings = BaritoneAPI.getSettings();
            if (settings != null && wH != null) {
                settings.allowBreak.value = wH;
                settings.allowPlace.value = wI;
                settings.allowParkourPlace.value = wJ;
                settings.maxFallHeightNoWater.value = wK;
                settings.remainWithExistingLookDirection.value = wL;
                settings.randomLooking.value = wM;
                settings.randomLooking113.value = wN;
            }
            wH = null;
            wI = null;
            wJ = null;
            wK = null;
            wL = null;
            wM = null;
            wN = null;
            return;
        }
        throw new IllegalStateException();
    }

    private static KeyBinding II1Il11l111II11IIl(Input input) {
        return switch (input) {
            case Input.MOVE_FORWARD -> l1l1I1I1lIIlIl.GC.options.forwardKey;
            case Input.MOVE_BACK -> l1l1I1I1lIIlIl.GC.options.backKey;
            case Input.MOVE_LEFT -> l1l1I1I1lIIlIl.GC.options.leftKey;
            case Input.MOVE_RIGHT -> l1l1I1I1lIIlIl.GC.options.rightKey;
            case Input.JUMP -> l1l1I1I1lIIlIl.GC.options.jumpKey;
            case Input.SNEAK -> l1l1I1I1lIIlIl.GC.options.sneakKey;
            case Input.SPRINT -> l1l1I1I1lIIlIl.GC.options.sprintKey;
            default -> null;
        };
    }

    private l1l1I1I1lIIlIl() {
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    static {
        __avt = l1l1I1I1lIIlIl.__aetherealVaultGate();
        wG = new Input[]{Input.MOVE_FORWARD, Input.MOVE_BACK, Input.MOVE_LEFT, Input.MOVE_RIGHT, Input.JUMP, Input.SNEAK, Input.SPRINT};
        EventManager.register(new Object(){
            private static final int __avt = 23070;

            private static int __aetherealVaultGate() {
                return 23070;
            }

            @EventTarget
            public void onPlayerTick(PlayerTickEvent lIIlll1lII1lIl1IIII1II1I2) {
                if (__avt == 23070) {
                    l1l1I1I1lIIlIl.lIl11I1lIl1I1I1lIll11111I1l();
                    return;
                }
                throw new IllegalStateException();
            }
        });
    }
}

