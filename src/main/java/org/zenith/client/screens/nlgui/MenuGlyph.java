/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  project.weye.metadata.Allow2Generation
 *  project.weye.metadata.Allow2Generation$GenerationLevel
 */
package org.zenith.client.screens.nlgui;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Locale;
import org.zenith.Color;
import org.zenith.ModuleCategory;
import org.zenith.ButtonSetting;
import org.zenith.ColorSetting;
import org.zenith.Il111IlI1lI1I1IIIl11lll11l1I;
import org.zenith.ListSetting;
import org.zenith.GroupSetting;
import org.zenith.NumberSetting;
import org.zenith.KeybindSetting;
import org.zenith.base.font.SvgIcon;
import org.zenith.client.screens.nlgui.NLMenuScreen;
import org.zenith.StringSetting;
import org.zenith.Setting;
import org.zenith.ModeSetting;
import org.zenith.utility.render.display.base.Animation;
import project.weye.metadata.Allow2Generation;

@Allow2Generation(level=Allow2Generation.GenerationLevel.FAST)
public final class MenuGlyph
extends Enum<MenuGlyph> {
    public static final /* enum */ MenuGlyph SLIDER;
    public static final /* enum */ MenuGlyph TOGGLE;
    public static final /* enum */ MenuGlyph MODE;
    public static final /* enum */ MenuGlyph MULTI;
    public static final /* enum */ MenuGlyph COLOR;
    public static final /* enum */ MenuGlyph KEY;
    public static final /* enum */ MenuGlyph TEXT;
    public static final /* enum */ MenuGlyph ITEMS;
    public static final /* enum */ MenuGlyph WINDOW;
    public static final /* enum */ MenuGlyph ACTION;
    public static final /* enum */ MenuGlyph ROTATION;
    public static final /* enum */ MenuGlyph DISTANCE;
    public static final /* enum */ MenuGlyph TIMER;
    public static final /* enum */ MenuGlyph SPEED;
    public static final /* enum */ MenuGlyph CRIT;
    public static final /* enum */ MenuGlyph TARGET;
    public static final /* enum */ MenuGlyph SIZE_GLYPH;
    public static final /* enum */ MenuGlyph OPACITY;
    public static final /* enum */ MenuGlyph BOX;
    public static final /* enum */ MenuGlyph WALL;
    public static final /* enum */ MenuGlyph HAND;
    public static final /* enum */ MenuGlyph HEART;
    public static final /* enum */ MenuGlyph POTION;
    public static final /* enum */ MenuGlyph PARTICLES;
    public static final /* enum */ MenuGlyph SOUND;
    public static final /* enum */ MenuGlyph NETWORK;
    public static final /* enum */ MenuGlyph RANDOM;
    public static final /* enum */ MenuGlyph SLOT;
    public static final /* enum */ MenuGlyph WORLD;
    public static final /* enum */ MenuGlyph SHIELD;
    public static final /* enum */ MenuGlyph LIMIT_MIN;
    public static final /* enum */ MenuGlyph LIMIT_MAX;
    public static final /* enum */ MenuGlyph PERCENT;
    public static final /* enum */ MenuGlyph COMBAT;
    public static final /* enum */ MenuGlyph MOVEMENT;
    public static final /* enum */ MenuGlyph MISC;
    public static final /* enum */ MenuGlyph VISUALS;
    public static final /* enum */ MenuGlyph PVE;
    public static final /* enum */ MenuGlyph FRIENDS;
    public static final /* enum */ MenuGlyph CONFIGS;
    public static final /* enum */ MenuGlyph INTERFACE;
    public static final /* enum */ MenuGlyph COSMETICS;
    public static final /* enum */ MenuGlyph PROFILE;
    public static final /* enum */ MenuGlyph CLIENT;
    public static final /* enum */ MenuGlyph CLOUD;
    public static final /* enum */ MenuGlyph CODE;
    public static final /* enum */ MenuGlyph CHAT;
    public static final /* enum */ MenuGlyph TOOLS;
    public static final /* enum */ MenuGlyph BOTS;
    public static final /* enum */ MenuGlyph STORAGE;
    public static final /* enum */ MenuGlyph CRAFT;
    public static final /* enum */ MenuGlyph STICKER;
    public static final /* enum */ MenuGlyph MIC;
    public static final /* enum */ MenuGlyph PIN;
    public static final /* enum */ MenuGlyph GPS;
    public static final /* enum */ MenuGlyph CHESTPLATE;
    public static final /* enum */ MenuGlyph ANIMAL;
    public static final /* enum */ MenuGlyph TOTEM;
    public static final /* enum */ MenuGlyph GRID;
    public static final /* enum */ MenuGlyph ELYTRA;
    public static final /* enum */ MenuGlyph STACK;
    public static final /* enum */ MenuGlyph PULSE;
    public static final /* enum */ MenuGlyph PICKAXE;
    public static final /* enum */ MenuGlyph BOW;
    public static final /* enum */ MenuGlyph STRENGTH;
    public static final /* enum */ MenuGlyph TRIDENT;
    public static final /* enum */ MenuGlyph CROSSBOW;
    public static final /* enum */ MenuGlyph FOOD;
    public static final /* enum */ MenuGlyph EXPERIENCE;
    public static final /* enum */ MenuGlyph ANCHOR;
    public static final /* enum */ MenuGlyph CRYSTAL;
    public static final /* enum */ MenuGlyph HOME;
    public static final /* enum */ MenuGlyph SERVER;
    public static final /* enum */ MenuGlyph ADDRESS;
    public static final /* enum */ MenuGlyph UID;
    public static final /* enum */ MenuGlyph ROLE;
    public static final /* enum */ MenuGlyph ACCOUNTS;
    public static final /* enum */ MenuGlyph MULTIPLAYER;
    public static final /* enum */ MenuGlyph PLAYTIME;
    public static final /* enum */ MenuGlyph LOGIN;
    public static final /* enum */ MenuGlyph EYE_OFF;
    public static final /* enum */ MenuGlyph FILTER;
    public static final /* enum */ MenuGlyph SORT;
    public static final /* enum */ MenuGlyph REFRESH;
    public static final /* enum */ MenuGlyph MINUS;
    public static final /* enum */ MenuGlyph RADAR;
    public static final /* enum */ MenuGlyph COMPASS;
    public static final /* enum */ MenuGlyph ROUTE;
    public static final /* enum */ MenuGlyph PLAY;
    public static final /* enum */ MenuGlyph PAUSE;
    public static final /* enum */ MenuGlyph STOP;
    public static final /* enum */ MenuGlyph SLEEP;
    public static final /* enum */ MenuGlyph LIGHTNING;
    public static final /* enum */ MenuGlyph FLAME;
    public static final /* enum */ MenuGlyph COMMAND;
    public static final /* enum */ MenuGlyph RECORD;
    public static final /* enum */ MenuGlyph SKULL;
    public static final /* enum */ MenuGlyph EXIT;
    public static final /* enum */ MenuGlyph CLOSE;
    public static final /* enum */ MenuGlyph CHECK;
    public static final /* enum */ MenuGlyph SEARCH;
    public static final /* enum */ MenuGlyph COPY;
    public static final /* enum */ MenuGlyph PASTE;
    public static final /* enum */ MenuGlyph RESET;
    public static final /* enum */ MenuGlyph WARNING;
    public static final /* enum */ MenuGlyph COINS;
    public static final /* enum */ MenuGlyph SPARKLE;
    public static final /* enum */ MenuGlyph CAMERA;
    public static final /* enum */ MenuGlyph LOCK;
    public static final /* enum */ MenuGlyph CROWN;
    public static final /* enum */ MenuGlyph PLUS;
    public static final /* enum */ MenuGlyph FOLDER;
    public static final /* enum */ MenuGlyph FILE_LOG;
    public static final /* enum */ MenuGlyph SEND;
    public static final /* enum */ MenuGlyph CHEVRON_LEFT;
    public static final /* enum */ MenuGlyph CHEVRON_RIGHT;
    public static final float SIZE = 6.0f;
    private final SvgIcon icon;
    private static final Rule[] RULES;
    private static final /* synthetic */ MenuGlyph[] $VALUES;
    private static final int __avt = 23070;

    private static int __aetherealVaultGate() {
        return 23070;
    }

    static {
        __avt = MenuGlyph.__aetherealVaultGate();
        SLIDER = new MenuGlyph(SvgIcon.SLIDER);
        TOGGLE = new MenuGlyph(SvgIcon.TOGGLE);
        MODE = new MenuGlyph(SvgIcon.MODE);
        MULTI = new MenuGlyph(SvgIcon.MULTI);
        COLOR = new MenuGlyph(SvgIcon.COLOR);
        KEY = new MenuGlyph(SvgIcon.KEY);
        TEXT = new MenuGlyph(SvgIcon.TEXT);
        ITEMS = new MenuGlyph(SvgIcon.ITEMS);
        WINDOW = new MenuGlyph(SvgIcon.WINDOW);
        ACTION = new MenuGlyph(SvgIcon.ACTION);
        ROTATION = new MenuGlyph(SvgIcon.ROTATION);
        DISTANCE = new MenuGlyph(SvgIcon.DISTANCE);
        TIMER = new MenuGlyph(SvgIcon.TIMER);
        SPEED = new MenuGlyph(SvgIcon.SPEED);
        CRIT = new MenuGlyph(SvgIcon.CRIT);
        TARGET = new MenuGlyph(SvgIcon.TARGET);
        SIZE_GLYPH = new MenuGlyph(SvgIcon.SIZE);
        OPACITY = new MenuGlyph(SvgIcon.OPACITY);
        BOX = new MenuGlyph(SvgIcon.BOX);
        WALL = new MenuGlyph(SvgIcon.WALL);
        HAND = new MenuGlyph(SvgIcon.HAND);
        HEART = new MenuGlyph(SvgIcon.HEART);
        POTION = new MenuGlyph(SvgIcon.POTION);
        PARTICLES = new MenuGlyph(SvgIcon.PARTICLES);
        SOUND = new MenuGlyph(SvgIcon.SOUND);
        NETWORK = new MenuGlyph(SvgIcon.NETWORK);
        RANDOM = new MenuGlyph(SvgIcon.RANDOM);
        SLOT = new MenuGlyph(SvgIcon.SLOT);
        WORLD = new MenuGlyph(SvgIcon.WORLD);
        SHIELD = new MenuGlyph(SvgIcon.SHIELD);
        LIMIT_MIN = new MenuGlyph(SvgIcon.LIMIT_MIN);
        LIMIT_MAX = new MenuGlyph(SvgIcon.LIMIT_MAX);
        PERCENT = new MenuGlyph(SvgIcon.PERCENT);
        COMBAT = new MenuGlyph(SvgIcon.COMBAT);
        MOVEMENT = new MenuGlyph(SvgIcon.MOVEMENT);
        MISC = new MenuGlyph(SvgIcon.MISC);
        VISUALS = new MenuGlyph(SvgIcon.VISUALS);
        PVE = new MenuGlyph(SvgIcon.PLAYER);
        FRIENDS = new MenuGlyph(SvgIcon.FRIENDS);
        CONFIGS = new MenuGlyph(SvgIcon.CONFIGS);
        INTERFACE = new MenuGlyph(SvgIcon.INTERFACE);
        COSMETICS = new MenuGlyph(SvgIcon.COSMETICS);
        PROFILE = new MenuGlyph(SvgIcon.PROFILE);
        CLIENT = new MenuGlyph(SvgIcon.CLIENT);
        CLOUD = new MenuGlyph(SvgIcon.CLOUD);
        CODE = new MenuGlyph(SvgIcon.CODE);
        CHAT = new MenuGlyph(SvgIcon.CHAT);
        TOOLS = new MenuGlyph(SvgIcon.TOOLS);
        BOTS = new MenuGlyph(SvgIcon.BOTS);
        STORAGE = new MenuGlyph(SvgIcon.STORAGE);
        CRAFT = new MenuGlyph(SvgIcon.CRAFT);
        STICKER = new MenuGlyph(SvgIcon.STICKER);
        MIC = new MenuGlyph(SvgIcon.MIC);
        PIN = new MenuGlyph(SvgIcon.PIN);
        GPS = new MenuGlyph(SvgIcon.GPS);
        CHESTPLATE = new MenuGlyph(SvgIcon.CHESTPLATE);
        ANIMAL = new MenuGlyph(SvgIcon.ANIMAL);
        TOTEM = new MenuGlyph(SvgIcon.TOTEM);
        GRID = new MenuGlyph(SvgIcon.GRID);
        ELYTRA = new MenuGlyph(SvgIcon.ELYTRA);
        STACK = new MenuGlyph(SvgIcon.STACK);
        PULSE = new MenuGlyph(SvgIcon.PULSE);
        PICKAXE = new MenuGlyph(SvgIcon.PICKAXE);
        BOW = new MenuGlyph(SvgIcon.BOW);
        STRENGTH = new MenuGlyph(SvgIcon.STRENGTH);
        TRIDENT = new MenuGlyph(SvgIcon.TRIDENT);
        CROSSBOW = new MenuGlyph(SvgIcon.CROSSBOW);
        FOOD = new MenuGlyph(SvgIcon.FOOD);
        EXPERIENCE = new MenuGlyph(SvgIcon.EXPERIENCE);
        ANCHOR = new MenuGlyph(SvgIcon.RESPAWN_ANCHOR);
        CRYSTAL = new MenuGlyph(SvgIcon.CRYSTAL);
        HOME = new MenuGlyph(SvgIcon.HOME);
        SERVER = new MenuGlyph(SvgIcon.SERVER);
        ADDRESS = new MenuGlyph(SvgIcon.ADDRESS);
        UID = new MenuGlyph(SvgIcon.UID);
        ROLE = new MenuGlyph(SvgIcon.ROLE);
        ACCOUNTS = new MenuGlyph(SvgIcon.ACCOUNTS);
        MULTIPLAYER = new MenuGlyph(SvgIcon.MULTIPLAYER);
        PLAYTIME = new MenuGlyph(SvgIcon.PLAYTIME);
        LOGIN = new MenuGlyph(SvgIcon.LOGIN);
        EYE_OFF = new MenuGlyph(SvgIcon.EYE_OFF);
        FILTER = new MenuGlyph(SvgIcon.FILTER);
        SORT = new MenuGlyph(SvgIcon.SORT);
        REFRESH = new MenuGlyph(SvgIcon.REFRESH);
        MINUS = new MenuGlyph(SvgIcon.MINUS);
        RADAR = new MenuGlyph(SvgIcon.RADAR);
        COMPASS = new MenuGlyph(SvgIcon.COMPASS);
        ROUTE = new MenuGlyph(SvgIcon.ROUTE);
        PLAY = new MenuGlyph(SvgIcon.PLAY);
        PAUSE = new MenuGlyph(SvgIcon.PAUSE);
        STOP = new MenuGlyph(SvgIcon.STOP);
        SLEEP = new MenuGlyph(SvgIcon.SLEEP);
        LIGHTNING = new MenuGlyph(SvgIcon.LIGHTNING);
        FLAME = new MenuGlyph(SvgIcon.FLAME);
        COMMAND = new MenuGlyph(SvgIcon.COMMAND);
        RECORD = new MenuGlyph(SvgIcon.RECORD);
        SKULL = new MenuGlyph(SvgIcon.SKULL);
        EXIT = new MenuGlyph(SvgIcon.EXIT);
        CLOSE = new MenuGlyph(SvgIcon.CLOSE);
        CHECK = new MenuGlyph(SvgIcon.CHECK);
        SEARCH = new MenuGlyph(SvgIcon.SEARCH);
        COPY = new MenuGlyph(SvgIcon.COPY);
        PASTE = new MenuGlyph(SvgIcon.PASTE);
        RESET = new MenuGlyph(SvgIcon.RESET);
        WARNING = new MenuGlyph(SvgIcon.WARNING);
        COINS = new MenuGlyph(SvgIcon.COINS);
        SPARKLE = new MenuGlyph(SvgIcon.SPARKLE);
        CAMERA = new MenuGlyph(SvgIcon.CAMERA);
        LOCK = new MenuGlyph(SvgIcon.PASSWORD);
        CROWN = new MenuGlyph(SvgIcon.SUBSCRIPTION);
        PLUS = new MenuGlyph(SvgIcon.PLUS);
        FOLDER = new MenuGlyph(SvgIcon.FOLDER_OPEN);
        FILE_LOG = new MenuGlyph(SvgIcon.FILE_LOG);
        SEND = new MenuGlyph(SvgIcon.NETWORK_SEND);
        CHEVRON_LEFT = new MenuGlyph(SvgIcon.CHEVRON_LEFT);
        CHEVRON_RIGHT = new MenuGlyph(SvgIcon.CHEVRON_RIGHT);
        $VALUES = MenuGlyph.$values();
        RULES = new Rule[]{new Rule(CRIT, "crit"), new Rule(DISTANCE, "distance", "dist", "range", "reach", "radius"), new Rule(ROTATION, "rotation", "angle", "correction", "disorient", "recoil", "aim"), new Rule(TIMER, "cooldown", "delay", "lifetime", "duration", "tick", "time", "pulse"), new Rule(SPEED, "speed", "accel", "deceleration"), new Rule(TARGET, "target", "enemies", "enemy", "predict"), new Rule(FRIENDS, "friend"), new Rule(WALL, "wall"), new Rule(HAND, "hand", "arm", "swing"), new Rule(HEART, "health", "heart", "hp"), new Rule(POTION, "potion", "consumable", "food", "eat", "drink"), new Rule(SHIELD, "shield", "block", "armor"), new Rule(PARTICLES, "particle", "spark", "strand", "storm", "part", "trail"), new Rule(SOUND, "volume", "sound", "audio"), new Rule(NETWORK, "packet", "server", "ping", "connect"), new Rule(RANDOM, "random", "shuffle"), new Rule(SLOT, "slot", "hotbar", "inventory"), new Rule(WORLD, "fog", "daylight", "world", "weather", "sky", "light"), new Rule(OPACITY, "opacity", "alpha", "fill"), new Rule(SIZE_GLYPH, "scale", "size", "width", "height", "round", "thick"), new Rule(BOX, "box", "tracer", "glow", "outline", "esp", "render", "display", "preview", "texture", "animation", "trace", "line", "chams"), new Rule(MOVEMENT, "sprint", "jump", "fall", "elytra", "move", "walk", "step", "fly"), new Rule(KEY, "bind", "hotkey", "mousebutton"), new Rule(SEARCH, "search", "find", "price"), new Rule(CHAT, "chat", "message", "command", "nick", "login", "text"), new Rule(COLOR, "color", "gradient", "saturation", "hue"), new Rule(PERCENT, "percent", "chance", "ratio"), new Rule(LIMIT_MIN, "min"), new Rule(LIMIT_MAX, "max")};
    }

    public void draw(Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, Color i1111IIl1ll1l111lIIl111lIl) {
        this.icon.draw(ilIlll1llI1I11l11l111I1l1, f, f2, 6.0f, i1111IIl1ll1l111lIIl111lIl);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void drawChevron(Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, float f3, Color i1111IIl1ll1l111lIIl111lIl) {
        float f4 = 5.0f;
        ilIlll1llI1I11l11l111I1l1.pushMatrix();
        try {
            ilIlll1llI1I11l11l111I1l1.getMatrices().translate(f + f4 / 2.0f, f2);
            ilIlll1llI1I11l11l111I1l1.getMatrices().rotate(1.5707964f * Math.clamp(f3, 0.0f, 1.0f));
            SvgIcon.CHEVRON_RIGHT.draw(ilIlll1llI1I11l11l111I1l1, -f4 / 2.0f, -f4 / 2.0f, f4, i1111IIl1ll1l111lIIl111lIl);
        }
        finally {
            ilIlll1llI1I11l11l111I1l1.popMatrix();
        }
    }

    public static MenuGlyph[] values() {
        if (__avt == 23070) {
            return (MenuGlyph[])$VALUES.clone();
        }
        throw new IllegalStateException();
    }

    public static MenuGlyph forSetting(Setting lII1II1lll1I1lll1llIll11I11l2) {
        if (lII1II1lll1I1lll1llIll11I11l2 instanceof NumberSetting) {
            return SLIDER;
        }
        if (lII1II1lll1I1lll1llIll11I11l2 instanceof ModeSetting) {
            return MODE;
        }
        if (lII1II1lll1I1lll1llIll11I11l2 instanceof ListSetting) {
            return MULTI;
        }
        if (lII1II1lll1I1lll1llIll11I11l2 instanceof ColorSetting) {
            return COLOR;
        }
        if (lII1II1lll1I1lll1llIll11I11l2 instanceof KeybindSetting) {
            return KEY;
        }
        if (lII1II1lll1I1lll1llIll11I11l2 instanceof StringSetting) {
            return TEXT;
        }
        if (lII1II1lll1I1lll1llIll11I11l2 instanceof Il111IlI1lI1I1IIIl11lll11l1I) {
            return ITEMS;
        }
        if (lII1II1lll1I1lll1llIll11I11l2 instanceof GroupSetting) {
            return WINDOW;
        }
        if (lII1II1lll1I1lll1llIll11I11l2 instanceof ButtonSetting) {
            return ACTION;
        }
        return TOGGLE;
    }

    public static MenuGlyph forCategory(ModuleCategory i1l1IIlI1llII1lI1Ill1) {
        return switch (i1l1IIlI1llII1lI1Ill1) {
            case ModuleCategory.COMBAT -> COMBAT;
            case ModuleCategory.MOVEMENT -> MOVEMENT;
            case ModuleCategory.MISC -> MISC;
            case ModuleCategory.RENDER -> VISUALS;
            case ModuleCategory.PLAYER -> PVE;
            default -> INTERFACE;
        };
    }

    public SvgIcon svg() {
        return this.icon;
    }

    private MenuGlyph(SvgIcon svgIcon) {
        this.icon = svgIcon;
    }

    public static MenuGlyph forSettingPurpose(Setting lII1II1lll1I1lll1llIll11I11l2) {
        if (lII1II1lll1I1lll1llIll11I11l2 == null) {
            return MODE;
        }
        String string = lII1II1lll1I1lll1llIll11I11l2.getKey();
        if (string == null || string.isBlank()) {
            return MenuGlyph.forSetting(lII1II1lll1I1lll1llIll11I11l2);
        }
        String string2 = string.substring(string.lastIndexOf(46) + 1).replaceAll("([a-z0-9])([A-Z])", "$1 $2").toLowerCase(Locale.ROOT);
        String[] stringArray = string2.split("[^a-z\u0430-\u044f\u04510-9]+");
        for (Rule rule : RULES) {
            for (String string3 : rule.keywords) {
                for (String string4 : stringArray) {
                    if (!string4.equals(string3) && !string4.equals(string3 + "s")) continue;
                    return rule.glyph;
                }
            }
        }
        return MenuGlyph.forSetting(lII1II1lll1I1lll1llIll11I11l2);
    }

    public static MenuGlyph valueOf(String string) {
        if (__avt == 23070) {
            return Enum.valueOf(MenuGlyph.class, string);
        }
        throw new IllegalStateException();
    }

    public static MenuGlyph forSection(NLMenuScreen.ElementsType elementsType) {
        return switch (elementsType) {
            case NLMenuScreen.ElementsType.TOOLS -> TOOLS;
            case NLMenuScreen.ElementsType.CLOUD -> CLOUD;
            case NLMenuScreen.ElementsType.COSMETICS -> COSMETICS;
            case NLMenuScreen.ElementsType.INTERFACE -> INTERFACE;
            case NLMenuScreen.ElementsType.SCRIPTS -> CODE;
            case NLMenuScreen.ElementsType.SUPPORT -> WARNING;
            default -> MISC;
        };
    }

    private static /* synthetic */ MenuGlyph[] $values() {
        return new MenuGlyph[]{SLIDER, TOGGLE, MODE, MULTI, COLOR, KEY, TEXT, ITEMS, WINDOW, ACTION, ROTATION, DISTANCE, TIMER, SPEED, CRIT, TARGET, SIZE_GLYPH, OPACITY, BOX, WALL, HAND, HEART, POTION, PARTICLES, SOUND, NETWORK, RANDOM, SLOT, WORLD, SHIELD, LIMIT_MIN, LIMIT_MAX, PERCENT, COMBAT, MOVEMENT, MISC, VISUALS, PVE, FRIENDS, CONFIGS, INTERFACE, COSMETICS, PROFILE, CLIENT, CLOUD, CODE, CHAT, TOOLS, BOTS, STORAGE, CRAFT, STICKER, MIC, PIN, GPS, CHESTPLATE, ANIMAL, TOTEM, GRID, ELYTRA, STACK, PULSE, PICKAXE, BOW, STRENGTH, TRIDENT, CROSSBOW, FOOD, EXPERIENCE, ANCHOR, CRYSTAL, HOME, SERVER, ADDRESS, UID, ROLE, ACCOUNTS, MULTIPLAYER, PLAYTIME, LOGIN, EYE_OFF, FILTER, SORT, REFRESH, MINUS, RADAR, COMPASS, ROUTE, PLAY, PAUSE, STOP, SLEEP, LIGHTNING, FLAME, COMMAND, RECORD, SKULL, EXIT, CLOSE, CHECK, SEARCH, COPY, PASTE, RESET, WARNING, COINS, SPARKLE, CAMERA, LOCK, CROWN, PLUS, FOLDER, FILE_LOG, SEND, CHEVRON_LEFT, CHEVRON_RIGHT};
    }

    record Rule(MenuGlyph glyph, String[] keywords) {
        private static final int __avt = 23070;

        private static int __aetherealVaultGate() {
            return 23070;
        }
    }
}

