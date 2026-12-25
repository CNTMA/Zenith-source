package org.zenith.base.scripting;

import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.zenith.Setting;

public final class IllI1l1l1 {
   private final lIIl11l111lIIl1ll ll111ll1l11llI1I1l11ll111l1I;
   private final String id;
   private final Path lII1I1I1lI11llllII1l1IIlI11l;
   private final Path I111ll1l1Ill11lIllIIl1;
   String name;
   String lI1l11Il111IIllIII1l1 = "";
   String version = "";
   String description = "";
   String ll1111I11IIll1 = "";
   String lll11llI1llIllllI1l11 = "";
   String l1IIIIIl1Il1I = "";
   String II11lIl1111I1 = "";
   volatile boolean IlIl1lIIllII1l111I;
   int lI1l1IIIllIIlll1I1I111II1l;
   long lI1l1lIl1lIlII11IIlllII;
   long Il1IIIlll1IIl1l1I11Ill11lI;
   long lIlI11I1lIIlI1l;
   int IllllII1llllII1l1;
   final Map<String, Object> lll1II1IIII1111IIl111Il1II1I1 = new LinkedHashMap<>();
   volatile long lI1lIl1Il1II1;
   volatile long l1IllIIllIlI1111I;
   volatile long Il11llll1I1l1l1llI;
   volatile long l1I11IlIIlI1I1 = System.currentTimeMillis();
   int color = -1;
   int IIIIII1l11111I1I = 3;
   IllI1l1l1.l1I1IlllIlI Il1I11I1IlllIII1 = IllI1l1l1.l1I1IlllIlI.l1ll1lIl1llIl;
   String error = "";
   int lIIl1IIll111I;
   long llllllIlIIlIll11ll11ll1llll1;
   long I11l1lI1l111llII1111l1;
   String source = "";
   ScriptableObject scope;
   final List<AutoCloseable> lIIIIl1lIl11I1l1I1lIllIl = new ArrayList<>();
   final Map<String, ScriptModule> I11IIllIIIIl = new LinkedHashMap<>();
   final Map<IllI1l1l1.IllI1l1l1_1, List<Function>> llII1111111lll1l1l = new EnumMap<>(IllI1l1l1.IllI1l1l1_1.class);
   final List<lIIl11l111lIIl1ll.IllI1l1l1> l1lllllIIllll1Il11lIII111 = new ArrayList<>();
   final Map<String, Setting> l1lIlIlIIIllllll1II1II1I1 = new LinkedHashMap<>();
   JsonObject lIIIl1ll11ll1IlIII = new JsonObject();
   MojangApi llll1lII1IIl1lI1Ill1I1Il11ll1l;
   final Map<String, Function> I1II11lll1lIl11Il11l1111I = new LinkedHashMap<>();
   final List<Function> I1lIlII1IIlIlI = new ArrayList<>();
   private static final Set<String> lIlII1IIII = Set.of(
      "label2.uk",
      "org.uk",
      "ac.uk",
      "gov.uk",
      "com.ru",
      "net.ru",
      "org.ru",
      "spb.ru",
      "msk.ru",
      "com.ua",
      "org.ua",
      "com.br",
      "com.au",
      "net.au",
      "label2.jp",
      "label2.kr",
      "com.markBind",
      "com.tr",
      "com.pl",
      "label2.in",
      "github.io",
      "gitlab.io",
      "vercel.app",
      "netlify.app",
      "herokuapp.com",
      "pages.dev",
      "workers.dev",
      "web.app",
      "firebaseapp.com",
      "glitch.reset",
      "ngrok.io",
      "ngrok-free.app",
      "duckdns.org",
      "no-ip.org",
      "repl.label2",
      "blogspot.com",
      "appspot.com",
      "azurewebsites.net",
      "cloudfront.net",
      "amazonaws.com"
   );
   static final Pattern l1IllI11lllII11 = Pattern.compile("[,\\s]+");
   private static final Pattern l111IIIlIIl1II1I1lIll = Pattern.compile("[a-z0-9.-]+");
   private static final Pattern I11ll1IlI1I1l1l = Pattern.compile("[a-z]{2,24}|xn--[a-z0-9-]{2,59}");
   private volatile IllI1l1l1.II1Il11l111II11IIl lIIIllI1lIIIl11l1ll11I1I;
   private static final int __avt = __aetherealVaultGate();

   public ScriptableObject lllIll1IlIIII11llll() {
      return this.scope;
   }

   public String lII111I1lIlIIIl() {
      return this.II11lIl1111I1;
   }

   public String l111lI11I1() {
      return this.lll11llI1llIllllI1l11;
   }

   public Path I11lII1l1l11IlIl1I1l1I1() {
      return this.lII1I1I1lI11llllII1l1IIlI11l == null ? null : this.lII1I1I1lI11llllII1l1IIlI11l.resolve("icon.png");
   }

   public boolean lII111IlII1I11llIl1() {
      return this.IlIl1lIIllII1l111I;
   }

   public Map<String, Setting> I11I11II1I111llIIII11llIIl1l1l() {
      return this.l1lIlIlIIIllllll1II1II1I1;
   }

   public static boolean I111111I11l1IIlI11l1(String var0) {
      if (var0.length() <= 253 && l111IIIlIIl1II1I1lIll.matcher(var0).matches() && !var0.startsWith(".") && !var0.endsWith(".") && !var0.contains("..")) {
         String[] var1 = var0.split("\\.");
         if (var1.length < 2) {
            return false;
         } else {
            return !I11ll1IlI1I1l1l.matcher(var1[var1.length - 1]).matches() ? false : !lIlII1IIII.contains(var0);
         }
      } else {
         return false;
      }
   }

   public String IllIIlIl11llIIlIIl1() {
      return this.version;
   }

   public MojangApi I1II11l1I11Illl11IIl1l1lIl1II() {
      if (this.llll1lII1IIl1lI1Ill1I1Il11ll1l == null) {
         throw org.zenith.base.scripting.l1I1IlllIlI.lllI1l1lI("хранилище недоступно");
      } else {
         return this.llll1lII1IIl1lI1Ill1I1Il11ll1l;
      }
   }

   public void IlII1I1llIllIl1IIl() {
      this.lI1lIl1Il1II1 = 0L;
      this.l1IllIIllIlI1111I = 0L;
      this.Il11llll1I1l1l1llI = 0L;
      this.l1I11IlIIlI1I1 = System.currentTimeMillis();
   }

   boolean IIIlll1l1I1l111IllIIIlIlI() {
      return !this.ll1IllI1lI1l().isEmpty();
   }

   void l1I1IlllIlI(IllI1l1l1.IllI1l1l1_1 var1, Function var2) {
      this.llII1111111lll1l1l.computeIfAbsent(var1, var0 -> new ArrayList<>()).add(var2);
   }

   public Map<String, ScriptModule> lll11III11l1lIl1I11lII11Il() {
      return this.I11IIllIIIIl;
   }

   List<Function> II1Il11l111II11IIl(IllI1l1l1.IllI1l1l1_1 var1) {
      List var2 = this.llII1111111lll1l1l.get(var1);
      return var2 == null ? List.of() : var2;
   }

   public Path l1I1l1lIlIl1l1IlI1l11l() {
      return this.lII1I1I1lI11llllII1l1IIlI11l;
   }

   public String III1ll11Il() {
      return this.lI1l11Il111IIllIII1l1;
   }

   public boolean isRunning() {
      return this.Il1I11I1IlllIII1 == IllI1l1l1.l1I1IlllIlI.lll1I11Illll111lIIlllII;
   }

   public String IlIl1lIIIlIlI1ll1II1l11l1l() {
      return this.error;
   }

   public long[] lIIIlll11ll1l() {
      return new long[]{this.lI1lIl1Il1II1, this.l1IllIIllIlI1111I, this.Il11llll1I1l1l1llI, this.l1I11IlIIlI1I1};
   }

   public String getDescription() {
      return this.description;
   }

   IllI1l1l1(lIIl11l111lIIl1ll var1, String var2, Path var3, Path var4) {
      this.ll111ll1l11llI1I1l11ll111l1I = var1;
      this.id = var2;
      this.lII1I1I1lI11llllII1l1IIlI11l = var3;
      this.I111ll1l1Ill11lIllIIl1 = var4;
      this.name = var2;
   }

   private List<String> ll1IllI1lI1l() {
      String var1 = this.l1IIIIIl1Il1I;
      IllI1l1l1.II1Il11l111II11IIl var2 = this.lIIIllI1lIIIl11l1ll11I1I;
      if (var2 == null || var2.source() != var1) {
         ArrayList var3 = new ArrayList();

         for (String var7 : l1IllI11lllII11.split(var1)) {
            String var8 = var7.strip().toLowerCase(Locale.ROOT);
            if (var8.startsWith("*.")) {
               var8 = var8.substring(2);
            }

            if (I111111I11l1IIlI11l1(var8)) {
               var3.add(var8);
            }
         }

         var2 = new IllI1l1l1.II1Il11l111II11IIl(var1, List.copyOf(var3));
         this.lIIIllI1lIIIl11l1ll11I1I = var2;
      }

      return var2.II1lIl1l1llI11II();
   }

   public String getId() {
      if (__avt == 23070) {
         return this.id;
      } else {
         throw new IllegalStateException();
      }
   }

   public IllI1l1l1.l1I1IlllIlI Ill111IlIll1l1l1l1l1l() {
      return this.Il1I11I1IlllIII1;
   }

   public lIIl11l111lIIl1ll l11llI1l1l11I1I11I() {
      if (__avt == 23070) {
         return this.ll111ll1l11llI1I1l11ll111l1I;
      } else {
         throw new IllegalStateException();
      }
   }

   public String PreRenderTickEvent() {
      return this.name != null && !this.name.isBlank() ? this.name : this.id;
   }

   public Map<String, Object> I11ll1llII11Il11I1I() {
      return this.lll1II1IIII1111IIl111Il1II1I1;
   }

   public AutoCloseable Il1IIlI11I(AutoCloseable var1) {
      return null;
   }

   public Scriptable llIIII11l1lllI1l() {
      if (this.scope == null) {
         return null;
      } else {
         return this.scope.get("exports", this.scope) instanceof Scriptable var2 ? var2 : null;
      }
   }

   public Map<String, Function> Il11lIlllI111I1l1111() {
      return this.I1II11lll1lIl11Il11l1111I;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private int lII111I1lIlIIIl_R1() {
      return 0;
   }

   public String lIll1l1II1I1Il11111lII() {
      return this.ll1111I11IIll1;
   }

   public List<String> l1lIl1IIlII11lIlII11IlII() {
      ArrayList var1 = new ArrayList();

      for (String var5 : l1IllI11lllII11.split(this.l1IIIIIl1Il1I)) {
         String var6 = var5.strip().toLowerCase(Locale.ROOT);
         if (var6.startsWith("*.")) {
            var6 = var6.substring(2);
         }

         if (!var6.isEmpty() && !I111111I11l1IIlI11l1(var6)) {
            var1.add(var5.strip());
         }
      }

      return var1;
   }

   public Path I1lllI11lI1I11Il1Il11I11() {
      return this.I111ll1l1Ill11lIllIIl1;
   }

   public void II1Il11l111II11IIl(IllI1l1l1.IllI1l1l1_1 var1, Function var2) {
      this.l1I1IlllIlI(var1, var2);
   }

   public <ratioSetting extends AutoCloseable> ratioSetting II1Il11l111II11IIl(ratioSetting var1) {
      this.lIIIIl1lIl11I1l1I1lIllIl.add(var1);
      return (ratioSetting)var1;
   }

   public List<String> I1II1Il1l1ll11IlIII1IIl1IlIlI() {
      return new ArrayList<>(this.ll1IllI1lI1l());
   }

   public int Il1IIlI11I() {
      return this.color;
   }

   public Map<String, ScriptModule> I1lI1IlIIllllll1l11IIIII() {
      return this.I11IIllIIIIl;
   }

   public static final class II1Il11l111II11IIl {
      private final String source;
      private final List<String> lIIlIllII11l1IlI1lll;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "source=" + this.source + ", " + "domains=" + this.lIIlIllII11l1IlI1lll + "]";
      }

      private II1Il11l111II11IIl(String var1, List<String> var2) {
         this.source = var1;
         this.lIIlIllII11l1IlI1lll = var2;
      }

      public String source() {
         return this.source;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.source, this.lIIlIllII11l1IlI1lll);
      }

      public List<String> II1lIl1l1llI11II() {
         return this.lIIlIllII11l1IlI1lll;
      }
   }

   public enum IllI1l1l1_1 {
      l11l1Il1I1I1IlI1l11l1l1ll1,
      III1Ill11I1l1III,
      lI11l1ll1IlII1lllI11Il1IlI,
      lIl1IlI,
      I1lI1l11I1llI1ll,
      lIl1111llll1llIl11l1ll,
      l11Il11lIl1111IIll11lll11llI11,
      llIl1l11I1,
      I1I1IIIlllI,
      l11lII1I1II11I1111lIllII1IIIl,
      IIl11l1lll,
      llll1III1IIl,
      l1l1Il11IlI1Il1l1II1,
      l1111l1lIIlIllIllII1l,
      lIl1I1IIIlll11Ill1,
      I1IIlIIIIIIll11llI1;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public enum l1I1IlllIlI {
      l1ll1lIl1llIl,
      lll1I11Illll111lIIlllII,
      I11111ll11III1l11Il1lIllIII1l1,
      Illl111IlllIlllI1IIII1l11;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
