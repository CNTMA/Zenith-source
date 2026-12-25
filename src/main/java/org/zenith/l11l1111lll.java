package org.zenith;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class l11l1111lll {
   public static final l11l1111lll II11llIllIIll1111111lII1l1Il = new l11l1111lll(
      "anthropic",
      "Claude",
      "Anthropic",
      l11l1111lll.II1Il11l111II11IIl.IIIlll1l1lIIl1lII1l1II1ll11IlI,
      "https://api.anthropic.com/v1/messages",
      List.of("claude-opus-5-5", "claude-sonnet-5-5", "claude-haiku-4-5", "claude-fable-5-1"),
      true,
      "https://console.anthropic.com/settings/keys",
      false
   );
   public static final l11l1111lll l1llll1lIlI1 = new l11l1111lll(
      "openai",
      "ChatGPT",
      "OpenAI",
      l11l1111lll.II1Il11l111II11IIl.I11l1l11lllI1lI,
      "https://api.openai.com/v1/chat/completions",
      List.of("gpt-5", "gpt-5-mini", "gpt-4.1", "o4-mini"),
      true,
      "https://platform.openai.com/api-keys",
      false
   );
   public static final l11l1111lll I1IIIl1lI1llIlIIll1I1lI = new l11l1111lll(
      "gemini",
      "Gemini",
      "Google",
      l11l1111lll.II1Il11l111II11IIl.lI1Il1l1ll1lIll,
      "https://generativelanguage.googleapis.com/v1beta/models/",
      List.of("gemini-2.5-pro", "gemini-2.5-flash"),
      true,
      "https://aistudio.google.com/apikey",
      false
   );
   public static final l11l1111lll l1l1Il111 = new l11l1111lll(
      "deepseek",
      "DeepSeek",
      "DeepSeek",
      l11l1111lll.II1Il11l111II11IIl.I11l1l11lllI1lI,
      "https://api.deepseek.com/chat/completions",
      List.of("deepseek-chat", "deepseek-reasoner"),
      true,
      "https://platform.deepseek.com/api_keys",
      false
   );
   public static final l11l1111lll ll11II11I1 = new l11l1111lll(
      "xai",
      "Grok",
      "xAI",
      l11l1111lll.II1Il11l111II11IIl.I11l1l11lllI1lI,
      "https://api.x.ai/v1/chat/completions",
      List.of("grok-4", "grok-3-mini"),
      true,
      "https://console.x.ai",
      false
   );
   public static final l11l1111lll llIlIl111Illll11Ill = new l11l1111lll(
      "openrouter",
      "OpenRouter",
      "OpenRouter",
      l11l1111lll.II1Il11l111II11IIl.I11l1l11lllI1lI,
      "https://openrouter.ai/api/v1/chat/completions",
      List.of("openrouter/auto", "anthropic/claude-opus-5-5", "openai/gpt-5", "google/gemini-2.5-pro"),
      true,
      "https://openrouter.ai/keys",
      false
   );
   public static final l11l1111lll l1lI1III1I1l11I11111IIlll = new l11l1111lll(
      "mistral",
      "Mistral",
      "Mistral AI",
      l11l1111lll.II1Il11l111II11IIl.I11l1l11lllI1lI,
      "https://api.mistral.ai/v1/chat/completions",
      List.of("mistral-large-latest", "codestral-latest"),
      true,
      "https://console.mistral.ai/api-keys",
      false
   );
   public static final l11l1111lll l1l11II1ll111I11I1lIl1I11 = new l11l1111lll(
      "groq",
      "Groq",
      "Groq",
      l11l1111lll.II1Il11l111II11IIl.I11l1l11lllI1lI,
      "https://api.groq.com/openai/v1/chat/completions",
      List.of("llama-3.3-70b-versatile", "qwen-qwq-32b"),
      true,
      "https://console.groq.com/keys",
      false
   );
   public static final l11l1111lll llIl1lIl11I11I1Il1lIII = new l11l1111lll(
      "ollama",
      "Ollama",
      "локально",
      l11l1111lll.II1Il11l111II11IIl.I11l1l11lllI1lI,
      "http://127.0.0.1:11434/v1/chat/completions",
      List.of("qwen2.5-coder:14b", "llama3.1:8b"),
      false,
      "https://ollama.com/download",
      false
   );
   private static final List<l11l1111lll> IlIl1II1II = List.of(
      II11llIllIIll1111111lII1l1Il,
      l1llll1lIlI1,
      I1IIIl1lI1llIlIIll1I1lI,
      l1l1Il111,
      ll11II11I1,
      llIlIl111Illll11Ill,
      l1lI1III1I1l11I11111IIlll,
      l1l11II1ll111I11I1lIl1I11,
      llIl1lIl11I11I1Il1lIII
   );
   private static final List<l11l1111lll> IIII1l11l11ll = new CopyOnWriteArrayList<>();
   private final String lllll1lIl1II11lI1lIIlIlII;
   private final String lll11l11I11llIII1lllI1l111lll;
   private final String I1IIlIl11II1ll11;
   private final l11l1111lll.II1Il11l111II11IIl llII111IIII1l1lII1l1IllI1Ill1;
   private final String lIIl1IIIII111lI11IIl;
   private final List<String> III1lI1lIll11I11I1I1llll;
   private final boolean I1IIII11IIlIII;
   private final String I1lll1lI11I111lIllllIll;
   private final boolean lIl11l11ll1l;
   private static final int __avt = __aetherealVaultGate();

   public l11l1111lll.II1Il11l111II11IIl l1I1lI1111I1Il() {
      return this.llII111IIII1l1lII1l1IllI1Ill1;
   }

   public List<String> I1lllI1IlllIl11Ill1lIl1() {
      return this.III1lI1lIll11I11I1I1llll;
   }

   public String title() {
      return this.lll11l11I11llIII1lllI1l111lll;
   }

   public boolean llIl1111llIl1llIIIIIll() {
      return this.I1IIII11IIlIII;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof l11l1111lll var2 && var2.lllll1lIl1II11lI1lIIlIlII.equals(this.lllll1lIl1II11lI1lIIlIlII);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static l11l1111lll II1Il11l111II11IIl(String var0, String var1, String var2, String var3) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return new l11l1111lll(
            var0,
            var1,
            "свой API",
            l11l1111lll.II1Il11l111II11IIl.I11l1l11lllI1lI,
            var2,
            List.of(var3 != null && !var3.isBlank() ? var3.strip() : "default"),
            false,
            var2,
            true
         );
      }
   }

   static void II1Il11l111II11IIl(l11l1111lll var0) {
      if (__avt == 23070) {
         IIII1l11l11ll.removeIf(var1 -> var1.lllll1lIl1II11lI1lIIlIlII.equals(var0.lllll1lIl1II11lI1lIIlIlII));
         IIII1l11l11ll.add(var0);
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean lII1I1l1I11111l1llI1() {
      return this.lIl11l11ll1l;
   }

   public String llIIll1II1l1IIll() {
      return this.I1IIlIl11II1ll11;
   }

   public l11l1111lll[] l1I1IlllIlI() {
      return null;
   }

   public static List<l11l1111lll> llll1I11IllIl1llII1IIlll1ll() {
      return new ArrayList<>(IIII1l11l11ll);
   }

   static void l1I1IlllIlI(l11l1111lll var0) {
      IIII1l11l11ll.removeIf(var1 -> var1.lllll1lIl1II11lI1lIIlIlII.equals(var0.lllll1lIl1II11lI1lIIlIlII));
   }

   @Override
   public int hashCode() {
      return this.lllll1lIl1II11lI1lIIlIlII.hashCode();
   }

   public String lIlI11IlI1I1I11II111() {
      return this.lIIl1IIIII111lI11IIl;
   }

   public static l11l1111lll IIlI1lIlI1I1l1I11l1lII1IIlI(String var0) {
      for (l11l1111lll var4 : I1l1lII1l111()) {
         if (var4.lllll1lIl1II11lI1lIIlIlII.equalsIgnoreCase(var0)) {
            return var4;
         }
      }

      return II11llIllIIll1111111lII1l1Il;
   }

   public String l11l11II11I() {
      return this.I1lll1lI11I111lIllllIll;
   }

   private l11l1111lll(
      String var1, String var2, String var3, l11l1111lll.II1Il11l111II11IIl var4, String var5, List<String> var6, boolean var7, String var8, boolean var9
   ) {
      this.lllll1lIl1II11lI1lIIlIlII = var1;
      this.lll11l11I11llIII1lllI1l111lll = var2;
      this.I1IIlIl11II1ll11 = var3;
      this.llII111IIII1l1lII1l1IllI1Ill1 = var4;
      this.lIIl1IIIII111lI11IIl = var5;
      this.III1lI1lIll11I11I1I1llll = var6;
      this.I1IIII11IIlIII = var7;
      this.I1lll1lI11I111lIllllIll = var8;
      this.lIl11l11ll1l = var9;
   }

   public static l11l1111lll[] I1l1lII1l111() {
      ArrayList var0 = new ArrayList<>(IlIl1II1II);
      var0.addAll(IIII1l11l11ll);
      return var0.toArray(new l11l1111lll[0]);
   }

   public String RotationManager() {
      return this.lllll1lIl1II11lI1lIIlIlII;
   }

   public enum II1Il11l111II11IIl {
      IIIlll1l1lIIl1lII1l1II1ll11IlI,
      I11l1l11lllI1lI,
      lI1Il1l1ll1lIll;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
