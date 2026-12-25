/*
 * Decompiled with CFR 0.152.
 */
package org.zenith.client.screens.override.main;

import org.zenith.ModuleCategory;
import org.zenith.base.font.SvgIcon;
import org.zenith.client.screens.override.main.MenuIcon;

public final class MenuIcons {
    public static final MenuIcon ZENITH;
    public static final MenuIcon HOME;
    public static final MenuIcon SINGLEPLAYER;
    public static final MenuIcon MULTIPLAYER;
    public static final MenuIcon ALT_MANAGER;
    public static final MenuIcon PROXY;
    public static final MenuIcon SETTINGS;
    public static final MenuIcon EXIT;
    public static final MenuIcon ACCEPT;
    public static final MenuIcon NEXT;
    public static final MenuIcon ADD;
    public static final MenuIcon PLUS;
    public static final MenuIcon MINUS;
    public static final MenuIcon REMOVE;
    public static final MenuIcon CLEAR;
    public static final MenuIcon RANDOM;
    public static final MenuIcon SPARKLE;
    public static final MenuIcon CONFIGURE;
    public static final MenuIcon PLAY;
    public static final MenuIcon REFRESH;
    public static final MenuIcon CHEVRON_UP;
    public static final MenuIcon CHEVRON_DOWN;
    public static final MenuIcon CHEVRON_RIGHT;
    public static final MenuIcon CHEVRON_LEFT;
    public static final MenuIcon SEARCH;
    public static final MenuIcon GRID;
    public static final MenuIcon WARNING;
    public static final MenuIcon LAUNCH;
    public static final MenuIcon USER;
    public static final MenuIcon SERVER;
    public static final MenuIcon ADDRESS;
    public static final MenuIcon WORLD;
    public static final MenuIcon SUBSCRIPTION;
    public static final MenuIcon UID;
    public static final MenuIcon PLAYTIME;
    public static final MenuIcon ONLINE;
    public static final MenuIcon ROLE;
    public static final MenuIcon VERSION;
    public static final MenuIcon CATEGORY_COMBAT;
    public static final MenuIcon CATEGORY_MOVEMENT;
    public static final MenuIcon CATEGORY_PLAYER;
    public static final MenuIcon CATEGORY_RENDER;
    public static final MenuIcon CATEGORY_MISC;
    public static final MenuIcon FRIENDS;
    public static final MenuIcon CONFIGS;
    public static final MenuIcon INTERFACE;
    public static final MenuIcon COSMETICS;
    public static final MenuIcon VIDEO;
    public static final MenuIcon CONTROLS;
    public static final MenuIcon MOUSE;
    public static final MenuIcon SOUND;
    public static final MenuIcon CHAT;
    public static final MenuIcon ACCESSIBILITY;
    public static final MenuIcon TEXT;
    private static final int __avt = 23070;

    private MenuIcons() {
    }

    static {
        __avt = MenuIcons.__aetherealVaultGate();
        ZENITH = MenuIcon.legacy('5');
        HOME = MenuIcon.svg(SvgIcon.HOME);
        SINGLEPLAYER = MenuIcon.svg(SvgIcon.SINGLEPLAYER);
        MULTIPLAYER = MenuIcon.svg(SvgIcon.MULTIPLAYER);
        ALT_MANAGER = MenuIcon.svg(SvgIcon.ACCOUNTS);
        PROXY = MenuIcon.svg(SvgIcon.PROXY);
        SETTINGS = MenuIcon.svg(SvgIcon.SETTINGS);
        EXIT = MenuIcon.svg(SvgIcon.EXIT);
        ACCEPT = MenuIcon.svg(SvgIcon.CHECK);
        NEXT = MenuIcon.svg(SvgIcon.ACTION);
        PLUS = ADD = MenuIcon.svg(SvgIcon.PLUS);
        MINUS = MenuIcon.svg(SvgIcon.MINUS);
        REMOVE = MenuIcon.svg(SvgIcon.REMOVE);
        CLEAR = MenuIcon.svg(SvgIcon.CLEAR);
        RANDOM = MenuIcon.svg(SvgIcon.RANDOM);
        SPARKLE = MenuIcon.svg(SvgIcon.SPARKLE);
        CONFIGURE = MenuIcon.svg(SvgIcon.SLIDER);
        PLAY = MenuIcon.svg(SvgIcon.PLAY);
        REFRESH = MenuIcon.svg(SvgIcon.REFRESH);
        CHEVRON_UP = MenuIcon.svg(SvgIcon.CHEVRON_UP);
        CHEVRON_DOWN = MenuIcon.svg(SvgIcon.CHEVRON_DOWN);
        CHEVRON_RIGHT = MenuIcon.svg(SvgIcon.CHEVRON_RIGHT);
        CHEVRON_LEFT = MenuIcon.svg(SvgIcon.CHEVRON_LEFT);
        SEARCH = MenuIcon.svg(SvgIcon.SEARCH);
        GRID = MenuIcon.svg(SvgIcon.ITEMS);
        WARNING = MenuIcon.svg(SvgIcon.WARNING);
        LAUNCH = MenuIcon.svg(SvgIcon.LAUNCH);
        USER = MenuIcon.svg(SvgIcon.PROFILE);
        SERVER = MenuIcon.svg(SvgIcon.SERVER);
        ADDRESS = MenuIcon.svg(SvgIcon.ADDRESS);
        WORLD = MenuIcon.svg(SvgIcon.WORLD);
        SUBSCRIPTION = MenuIcon.svg(SvgIcon.SUBSCRIPTION);
        UID = MenuIcon.svg(SvgIcon.UID);
        PLAYTIME = MenuIcon.svg(SvgIcon.PLAYTIME);
        ONLINE = MULTIPLAYER;
        ROLE = MenuIcon.svg(SvgIcon.ROLE);
        VERSION = MenuIcon.svg(SvgIcon.VERSION);
        CATEGORY_COMBAT = MenuIcon.svg(SvgIcon.COMBAT);
        CATEGORY_MOVEMENT = MenuIcon.svg(SvgIcon.MOVEMENT);
        CATEGORY_PLAYER = MenuIcon.svg(SvgIcon.PLAYER);
        CATEGORY_RENDER = MenuIcon.svg(SvgIcon.VISUALS);
        CATEGORY_MISC = MenuIcon.svg(SvgIcon.MISC);
        FRIENDS = MenuIcon.svg(SvgIcon.FRIENDS);
        CONFIGS = MenuIcon.svg(SvgIcon.CONFIGS);
        INTERFACE = MenuIcon.svg(SvgIcon.INTERFACE);
        COSMETICS = MenuIcon.svg(SvgIcon.COSMETICS);
        VIDEO = MenuIcon.svg(SvgIcon.VIDEO);
        CONTROLS = MenuIcon.svg(SvgIcon.CONTROLS);
        MOUSE = MenuIcon.svg(SvgIcon.MOUSE);
        SOUND = MenuIcon.svg(SvgIcon.SOUND);
        CHAT = MenuIcon.svg(SvgIcon.CHAT);
        ACCESSIBILITY = MenuIcon.svg(SvgIcon.ACCESSIBILITY);
        TEXT = MenuIcon.svg(SvgIcon.TEXT);
    }

    public static MenuIcon forCategory(ModuleCategory i1l1IIlI1llII1lI1Ill1) {
        if (__avt == 23070) {
            return switch (i1l1IIlI1llII1lI1Ill1) {
                case ModuleCategory.COMBAT -> CATEGORY_COMBAT;
                case ModuleCategory.MOVEMENT -> CATEGORY_MOVEMENT;
                case ModuleCategory.MISC -> CATEGORY_MISC;
                case ModuleCategory.RENDER -> CATEGORY_RENDER;
                case ModuleCategory.PLAYER -> CATEGORY_PLAYER;
                default -> INTERFACE;
            };
        }
        throw new IllegalStateException();
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }
}

