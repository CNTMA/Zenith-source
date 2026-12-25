package org.zenith.base.scripting;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public final class l1IIl11lI {
   public static final String I1I111I1111I1IlI1I11ll1ll11 = "chat";
   public static final String l111I1I1l11Il1llI1lI1lII = "ai";
   public static final String lIIIIIlII111111111 = "screenshot";
   public static final String lI1IlllllIIlIlI1IIIIIl11lIl1II = "modules";
   public static final String IIIl111l1Il111lIlll = "friends";
   public static final String I1111l1I1ll1lllll11I111ll1Ill = "configs";
   public static final String Il1III1lI1l111Il1l1l1I = "clipboard";
   public static final String IlIl1llI1l = "microphone";
   public static final String II1ll1II111Il1IlIlI = "tts";
   public static final String lIll11Il1l1II111IIlll1llI = "net";
   public static final Map<String, String> Il11lIl1111lI = new LinkedHashMap<>();
   private static final int __avt = __aetherealVaultGate();

   public static void lIll1Il1lll111l11l1I1llllI(IllI1l1l1 var0, String var1) {
      if (!I1I1lI111lII1(var0, var1)) {
         throw l1I1IlllIlI.lllI1l1lI(
            "скрипту из маркета нужно разрешение «" + Il11lIl1111lI.getOrDefault(var1, var1) + "»: автор должен добавить в шапку // @permissions " + var1
         );
      }
   }

   static {
      Il11lIl1111lI.put("net", "сеть");
      Il11lIl1111lI.put("chat", "чат и команды");
      Il11lIl1111lI.put("ai", "нейросеть игрока");
      Il11lIl1111lI.put("screenshot", "скриншоты");
      Il11lIl1111lI.put("modules", "модули клиента");
      Il11lIl1111lI.put("friends", "друзья");
      Il11lIl1111lI.put("configs", "конфиги");
      Il11lIl1111lI.put("clipboard", "буфер обмена");
      Il11lIl1111lI.put("microphone", "микрофон");
      Il11lIl1111lI.put("tts", "озвучка текста");
   }

   public static String l11IllI1I11(IllI1l1l1 var0) {
      List var1 = lI1IlIl1I11II111l11l(var0).stream().map(Il11lIl1111lI::get).toList();
      return String.join(", ", var1);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static boolean l1IIIIl1lII1IlIIIll1(IllI1l1l1 var0) {
      if (__avt == 23070) {
         return var0.IlIl1lIIllII1l111I;
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean I1I1lI111lII1(IllI1l1l1 var0, String var1) {
      return !l1IIIIl1lII1IlIIIll1(var0) || lI1IlIl1I11II111l11l(var0).contains(var1);
   }

   public static Set<String> lI1IlIl1I11II111l11l(IllI1l1l1 var0) {
      if (__avt == 23070) {
         LinkedHashSet var1 = new LinkedHashSet();

         for (String var5 : IllI1l1l1.l1IllI11lllII11.split(var0.II11lIl1111I1)) {
            String var6 = var5.strip().toLowerCase(Locale.ROOT);
            if (Il11lIl1111lI.containsKey(var6)) {
               var1.add(var6);
            }
         }

         if (var0.IIIlll1l1I1l111IllIIIlIlI()) {
            var1.add("net");
         }

         return var1;
      } else {
         throw new IllegalStateException();
      }
   }

   private l1IIl11lI() {
   }
}
