package org.zenith;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import lombok.Generated;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public enum I1llIl11Il {
   NW("SPACE", 32),
   Oa("APOSTROPHE", 39),
   Ob("COMMA", 44),
   Oc("MINUS", 45),
   Od("PERIOD", 46),
   Oe("SLASH", 47),
   Of("0", 48),
   Og("1", 49),
   Oh("2", 50),
   Oi("3", 51),
   Oj("4", 52),
   Ok("5", 53),
   Ol("6", 54),
   Om("7", 55),
   On("8", 56),
   Oo("9", 57),
   Op("SEMICOLON", 59),
   Oq("EQUAL", 61),
   Or("A", 65),
   Os("B", 66),
   Ot("C", 67),
   Ou("D", 68),
   Ov("E", 69),
   Ow("F", 70),
   Ox("G", 71),
   Oy("H", 72),
   Oz("I", 73),
   OA("J", 74),
   OB("K", 75),
   OC("L", 76),
   OD("M", 77),
   OE("N", 78),
   OF("O", 79),
   OG("P", 80),
   OH("Q", 81),
   OI("R", 82),
   OJ("S", 83),
   OL("ratioSetting", 84),
   OM("U", 85),
   OO("zoomSetting", 86),
   OP("freeLookSetting", 87),
   OQ("freeLookClip", 88),
   OS("Y", 89),
   OT("Z", 90),
   OU("LEFT_BRACKET", 91),
   OV("BACKSLASH", 92),
   OW("RIGHT_BRACKET", 93),
   OX("GRAVE_ACCENT", 96),
   OY("ESCAPE", 256),
   OZ("ENTER", 257),
   Pa("TAB", 258),
   Pb("BACKSPACE", 259),
   Pc("INSERT", 260),
   Pd("DELETE", 261),
   Pe("RIGHT", 262),
   Pf("LEFT", 263),
   Pg("DOWN", 264),
   Ph("UP", 265),
   Pi("PAGE_UP", 266),
   Pj("PAGE_DOWN", 267),
   Pk("HOME", 268),
   Pl("END", 269),
   Pm("CAPS_LOCK", 280),
   Pn("SCROLL_LOCK", 281),
   Po("NUM_LOCK", 282),
   Pp("PRINT_SCREEN", 283),
   Pq("PAUSE", 284),
   Pr("F1", 290),
   Ps("F2", 291),
   Pt("F3", 292),
   Pu("F4", 293),
   Pv("F5", 294),
   Pw("F6", 295),
   Px("F7", 296),
   Py("F8", 297),
   Pz("F9", 298),
   PA("F10", 299),
   PB("F11", 300),
   PC("F12", 301),
   PD("NUMPAD_0", 320),
   PE("NUMPAD_1", 321),
   PF("NUMPAD_2", 322),
   PG("NUMPAD_3", 323),
   PH("NUMPAD_4", 324),
   PJ("NUMPAD_5", 325),
   PK("NUMPAD_6", 326),
   PL("NUMPAD_7", 327),
   PM("NUMPAD_8", 328),
   PN("NUMPAD_9", 329),
   PO("NUMPAD_DECIMAL", 330),
   PP("NUMPAD_DIVIDE", 331),
   PQ("NUMPAD_MULTIPLY", 332),
   PR("NUMPAD_SUBTRACT", 333),
   PS("NUMPAD_ADD", 334),
   PT("NUMPAD_ENTER", 335),
   PU("NUMPAD_EQUAL", 336),
   PV("LEFT_SUPER", 343),
   PW("RIGHT_SUPER", 347),
   PX("MENU", 348),
   PY("WORLD_1", 161),
   PZ("WORLD_2", 162),
   Qa("LEFT_SHIFT", 340),
   Qb("LEFT_CONTROL", 341),
   Qc("LEFT_ALT", 342),
   Qd("RIGHT_SHIFT", 344),
   Qe("RIGHT_CONTROL", 345),
   Qf("RIGHT_ALT", 346),
   Qg("MOUSE1", 0),
   Qh("MOUSE2", 1),
   Qi("MOUSE3", 2),
   Qj("MOUSE4", 3),
   Qk("MOUSE5", 4),
   Ql("", -1);

   public final String Qm;
   public final int Qn;
   private static final Map<Integer, I1llIl11Il> Qo = new HashMap<>();
   private static final Map<String, I1llIl11Il> Qp = new HashMap<>();
   public static final int Qq = 15;
   private static final int __avt = __aetherealVaultGate();

   public static String IIlI1I11II1l1l11Il(int var0) {
      I1llIl11Il var1 = Qo.get(var0);
      if (var1 != null && !var1.Qm.isEmpty()) {
         return var1.Qm;
      } else if (var0 == -1) {
         return "";
      } else {
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (var2 != null && var2.getWindow() != null) {
            String var3 = GLFW.glfwGetKeyName(var0, 0);
            return var3 != null && !var3.isBlank() ? var3.toUpperCase(Locale.ROOT) : "KEY " + var0;
         } else {
            return "KEY " + var0;
         }
      }
   }

   public static int I1lIIII1III1lIlIl1l(int var0, int var1, int var2, int var3) {
      if (var0 != -1 && var0 == var2) {
         int var4 = Il11II1lIl1II1l1IIlI(var1);
         int var5 = IIIl1llll1lIIlI1lIlII1l1lI1III(var2, var3);
         return (var4 & ~var5) == 0 ? Integer.bitCount(var4) : -1;
      } else {
         return -1;
      }
   }

   public static String lI1lIIlIIll1(int var0, int var1) {
      String var2 = IIlI1I11II1l1l11Il(var0);
      if (var2.isEmpty()) {
         return "";
      }

      int var3 = Il11II1lIl1II1l1IIlI(var1);
      if (var3 == 0) {
         return var2;
      }

      StringBuilder var4 = new StringBuilder();
      if ((var3 & 2) != 0) {
         var4.append("CTRL + ");
      }

      if ((var3 & 1) != 0) {
         var4.append("SHIFT + ");
      }

      if ((var3 & 4) != 0) {
         var4.append("ALT + ");
      }

      if ((var3 & 8) != 0) {
         var4.append("SUPER + ");
      }

      return var4.append(var2).toString();
   }

   public static boolean l1IIl11lI(int var0, int var1, int var2, int var3) {
      return var0 != -1 && var0 == var2 ? IIIl1llll1lIIlI1lIlII1l1lI1III(var2, var3) == Il11II1lIl1II1l1IIlI(var1) : false;
   }

   public static int IIIl1llll1lIIlI1lIlII1l1lI1III(int var0, int var1) {
      return Il11II1lIl1II1l1IIlI(var1) & ~l1Ill1lI1Il1IllIIIIllI1(var0);
   }

   @Override
   public String toString() {
      return this.Qm;
   }

   @Generated
   I1llIl11Il(String var3, int var4) {
      this.Qm = var3;
      this.Qn = var4;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static int l1Ill1lI1Il1IllIIIIllI1(int var0) {
      return switch (var0) {
         case 340, 344 -> 1;
         case 341, 345 -> 2;
         case 342, 346 -> 4;
         case 343, 347 -> 8;
         default -> 0;
      };
   }

   public static boolean l1IIIIl1lII1IlIIIll1(int var0) {
      return InputUtil.isKeyPressed(MinecraftClient.getInstance().getWindow(), var0);
   }

   static {
      for (I1llIl11Il var3 : values()) {
         Qo.put(var3.Qn, var3);
         Qp.put(var3.Qm.toLowerCase(), var3);
      }
   }

   public static int I111llllI1I1lllI(String var0) {
      return Qp.getOrDefault(var0.toLowerCase(), Ql).Qn;
   }

   public static int Il11II1lIl1II1l1IIlI(int var0) {
      return var0 & 15;
   }
}
