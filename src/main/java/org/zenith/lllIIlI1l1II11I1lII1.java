package org.zenith;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import io.netty.handler.proxy.ProxyHandler;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import lombok.Generated;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Util;

public final class lllIIlI1l1II11I1lII1 {
   public static final String IllIII1lI1 = "network";
   private static final String lIIl1l1I1llIIlI = "free_proxy.json";
   private static final String I1I1l1I11III1ll1l = "https://t.reset/shupychkaproxy_bot";
   private static final long III1I1Il1I1l1I1 = 1800L;
   private static final long lll111I1l1IlIII1I111IIIl = 3L;
   private static final long IIII11IIIl1I1Ill = 15000L;
   private static final int Illlll11I1I = 20;
   private static final long IIll11l1Il1Il1Il1l1llI11II = 60000L;
   private static final long lII11lll11l11IlIlI = 120000L;
   private static final long I1I1l111llllI = 60000L;
   private final ScheduledExecutorService Ill1I1l111I1II1I111lIIlI1l1 = Executors.newSingleThreadScheduledExecutor(var0 -> {
      Thread var1 = new Thread(var0, "Zenith Free Proxy");
      var1.setDaemon(true);
      return var1;
   });
   private final IlII1lIIlllIlll11IIl11lIl1ll l1l1II1Il1111I1I11I = new IlII1lIIlllIlll11IIl11lIl1ll();
   private final Path lllIlI1II1 = org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll.toPath().resolve("free_proxy.json");
   private volatile lllIIlI1l1II11I1lII1.II1Il11l111II11IIl I11111l11lI = lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.I1IlIl1lII1I;
   private volatile IIlI1IIllllIIIl II1lIIIl1ll1IlI1II1l1;
   private volatile boolean enabled = true;
   private volatile String error = "";
   private volatile String lll11llI1llIllllI1l11;
   private volatile String l1ll11111lIlIIIIllIl1IllI1l = "https://t.reset/shupychkaproxy_bot";
   private boolean IIIIIIIl1IlII111Il1llII1l;
   private String lI1lI111II;
   private int I1l1I1l1llI1III1IIIll;
   private String IIIl1IIllI1I1lllII;
   private long lI1llIlIl1;
   private long IllI111l1lIlIIIl;
   private int IIIlI1lI1I1lIllIll1IlI;
   private long Il11lI1IlI1lI1IIlIl;
   private ScheduledFuture<?> Il11Il1l1lIIl11IlI1;
   private static final int __avt = 23070;

   private void III11Il11IlI() {
      if (this.Il11Il1l1lIIl11IlI1 != null) {
         this.Il11Il1l1lIIl11IlI1.cancel(false);
         this.Il11Il1l1lIIl11IlI1 = null;
      }
   }

   private void Ill1lI1III11I111IlIIl(long var1) {
      this.III11Il11IlI();
      this.Il11Il1l1lIIl11IlI1 = this.Ill1I1l111I1II1I111lIIlI1l1.schedule(this::refresh, var1, TimeUnit.MILLISECONDS);
   }

   private void llII1lI1I1l(String var1) {
      this.I111lIIl11IIl1111111I();
      this.error = var1 == null ? "" : var1;
      this.I11111l11lI = lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.llII111I1IllIlIl1Illl;
   }

   private void I111lIIl11IIl1111111I() {
      this.I1l1I1l1llI1III1IIIll++;
      this.IIIl1IIllI1I1lllII = null;
      this.lll11llI1llIllllI1l11 = null;
      this.IIIlI1lI1I1lIllIll1IlI = 0;
   }

   private void I11lIllIl1lIlI1I11lIIII() {
      this.I111lIIl11IIl1111111I();
      int var1 = this.I1l1I1l1llI1III1IIIll;
      this.error = "";

      IlII1lIIlllIlll11IIl11lIl1ll.II1Il11l111II11IIl var2;
      try {
         var2 = this.l1l1II1Il1111I1I11I.BcTestNerv2RotationConfig(this.l11II1llllll11l());
      } catch (IOException var9) {
         this.llII1lI1I1l("network");
         return;
      } catch (InterruptedException var10) {
         Thread.currentThread().interrupt();
         this.llII1lI1I1l("network");
         return;
      }

      this.II1Il11l111II11IIl(var2);
      switch (var2.IlI11I1111I()) {
         case 200:
            String var3 = var2.GownoV3RotationConfig("token");
            String var4 = var2.GownoV3RotationConfig("link");
            if (var3 == null || var3.isBlank() || !l11I1111l1I(var4)) {
               this.llII1lI1I1l("bad_response");
               return;
            }

            this.IIIl1IIllI1I1lllII = var3;
            this.lll11llI1llIllllI1l11 = var4.trim();
            long var5 = Math.clamp(var2.IllI1l1l1("expires_in", 1800L), 60L, 7200L);
            long var7 = Math.clamp(var2.IllI1l1l1("poll_every", 3L), 1L, 30L);
            this.lI1llIlIl1 = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(var5);
            this.IllI111l1lIlIIIl = TimeUnit.SECONDS.toMillis(var7);
            this.IIIlI1lI1I1lIllIll1IlI = 0;
            this.I11111l11lI = lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.I1I1111lIIlIII111IlI1IlII1ll11;
            open(this.lll11llI1llIllllI1l11);
            this.II1Il11l111II11IIl(var1, this.IllI111l1lIlIIIl);
            break;
         case 409:
            this.I11111l11lI = lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.IlII11ll11llIll1IIlIll1ll;
            break;
         case 429:
            this.I11111l11lI = lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.I1Il1I11lIlllIII1lI1I1IIlI1lII;
            break;
         case 503:
            this.I11111l11lI = lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.lI1I1l1lll;
            break;
         default:
            this.llII1lI1I1l(var2.error());
      }
   }

   public boolean l1I1l11l111llIIIllllllll1ll() {
      lllIIlI1l1II11I1lII1.II1Il11l111II11IIl var1 = this.I11111l11lI;
      return var1 == lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.lIIIl111II11IlI111111llll1l1I
         || var1 == lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.I1I1111lIIlIII111IlI1IlII1ll11
         || var1 == lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.I1lll1111lI;
   }

   private void II1Il11l111II11IIl(IlII1lIIlllIlll11IIl11lIl1ll.II1Il11l111II11IIl var1) {
      String var2 = var1.GownoV3RotationConfig("buy_link");
      if (l11I1111l1I(var2)) {
         var2 = var2.trim();
         if (!var2.equals(this.l1ll11111lIlIIIIllIl1IllI1l)) {
            this.l1ll11111lIlIIIIllIl1IllI1l = var2;
            this.save();
         }
      }
   }

   public void I11lII11lI11I1I1IIIl() {
      open(this.l1ll11111lIlIIIIllIl1IllI1l);
   }

   public void IIlllIlIIlIIIlllll1llII1III11I() {
      String var1 = this.lll11llI1llIllllI1l11;
      if (var1 != null) {
         open(var1);
      }
   }

   private void II1Il11l111II11IIl(int var1, long var2) {
      this.Ill1I1l111I1II1I111lIIlI1l1.schedule(() -> this.lIIll1llIll11I11Il(var1), var2, TimeUnit.MILLISECONDS);
   }

   private static String lll1Il111l1lll11lI11lIl1II11ll() {
      try {
         MessageDigest var0 = MessageDigest.getInstance("SHA-256");
         var0.update("zenith-free-proxy:".getBytes(StandardCharsets.UTF_8));
         var0.update(lI1Il11I1IIlII1IIIlI111lI11.l1l11IlII());
         return HexFormat.of().formatHex(var0.digest());
      } catch (NoSuchAlgorithmException var1) {
         throw new IllegalStateException("SHA-256 unavailable", var1);
      }
   }

   private static void open(String var0) {
      if (l11I1111l1I(var0)) {
         String var1 = var0.trim();
         MinecraftClient.getInstance().execute(() -> Util.getOperatingSystem().open(var1));
      }
   }

   public void Il11IlIII1I1I1Il() {
      if (__avt == 23070) {
         this.Ill1I1l111I1II1I111lIIlI1l1.execute(this::refresh);
      } else {
         throw new IllegalStateException();
      }
   }

   private String l11II1llllll11l() {
      if (this.lI1lI111II == null) {
         this.lI1lI111II = lll1Il111l1lll11lI11lIl1II11ll();
      }

      return this.lI1lI111II;
   }

   private void refresh() {
      this.Il11lI1IlI1lI1IIlIl = System.currentTimeMillis();

      IlII1lIIlllIlll11IIl11lIl1ll.II1Il11l111II11IIl var1;
      try {
         var1 = this.l1l1II1Il1111I1I11I.II1IIIl1ll111III11II1IlllII1(this.l11II1llllll11l());
      } catch (IOException var4) {
         IIlI1IIllllIIIl var3 = this.II1lIIIl1ll1IlI1II1l1;
         if (var3 != null && var3.CosmeticsAssets(System.currentTimeMillis())) {
            this.Ill1lI1III11I111IlIIl(60000L);
         }

         return;
      } catch (InterruptedException var5) {
         Thread.currentThread().interrupt();
         return;
      }

      this.II1Il11l111II11IIl(var1);
      if (var1.IlI11I1111I() == 200) {
         IIlI1IIllllIIIl var2 = IIlI1IIllllIIIl.II1IIlI11I1IlIllIIIIII111lll1I(var1.GownoV4RotationConfig("proxy"));
         if (var2 == null) {
            return;
         }

         if (!var2.equals(this.II1lIIIl1ll1IlI1II1l1)) {
            this.enabled = true;
         }

         this.II1Il11l111II11IIl(var2);
         if (!this.l1I1l11l111llIIIllllllll1ll()) {
            this.error = "";
            this.I11111l11lI = lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.Il1Il11IIl1lIII1;
         }
      } else if (var1.IlI11I1111I() == 404) {
         boolean var6 = this.IIIIIIIl1IlII111Il1llII1l || this.II1lIIIl1ll1IlI1II1l1 != null;
         if (this.II1lIIIl1ll1IlI1II1l1 != null) {
            this.II1lIIIl1ll1IlI1II1l1 = null;
            this.save();
         }

         this.III11Il11IlI();
         if (this.l1I1l11l111llIIIllllllll1ll()) {
            return;
         }

         if (var6) {
            this.I11111l11lI = lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.I111l1I1IIll1lIlII1;
         } else if (this.I11111l11lI == lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.Il1Il11IIl1lIII1) {
            this.I11111l11lI = lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.I1IlIl1lII1I;
         }
      }
   }

   @Generated
   public String IlIl1lIIIlIlI1ll1II1l11l1l() {
      return this.error;
   }

   private void II1Il11l111II11IIl(lllIIlI1l1II11I1lII1.II1Il11l111II11IIl var1) {
      this.I111lIIl11IIl1111111I();
      this.I11111l11lI = var1;
   }

   private void load() {
      try {
         if (!Files.isRegularFile(this.lllIlI1II1)) {
            return;
         }

         JsonElement var1 = JsonParser.parseString(Files.readString(this.lllIlI1II1, StandardCharsets.UTF_8));
         if (!var1.isJsonObject()) {
            return;
         }

         JsonObject var2 = var1.getAsJsonObject();
         JsonElement var3 = var2.get("proxy");
         this.II1lIIIl1ll1IlI1II1l1 = var3 != null && var3.isJsonObject() ? IIlI1IIllllIIIl.II1IIlI11I1IlIllIIIIII111lll1I(var3.getAsJsonObject()) : null;
         this.enabled = !var2.has("enabled") || var2.get("enabled").getAsBoolean();
         this.IIIIIIIl1IlII111Il1llII1l = this.II1lIIIl1ll1IlI1II1l1 != null || var2.has("had_proxy") && var2.get("had_proxy").getAsBoolean();
         JsonElement var4 = var2.get("buy_link");
         if (var4 != null && var4.isJsonPrimitive() && l11I1111l1I(var4.getAsString())) {
            this.l1ll11111lIlIIIIllIl1IllI1l = var4.getAsString().trim();
         }
      } catch (IOException | RuntimeException var5) {
      }
   }

   private void lIIll1llIll11I11Il(int var1) {
      if (var1 == this.I1l1I1l1llI1III1IIIll && this.IIIl1IIllI1I1lllII != null) {
         if (System.currentTimeMillis() >= this.lI1llIlIl1) {
            this.II1Il11l111II11IIl(lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.Il1Il1IlIlllIlll1IIIIlIlIlI1I);
         } else {
            IlII1lIIlllIlll11IIl11lIl1ll.II1Il11l111II11IIl var2;
            try {
               var2 = this.l1l1II1Il1111I1I11I.BcTestNervRotationConfig(this.IIIl1IIllI1I1lllII);
            } catch (IOException var9) {
               if (++this.IIIlI1lI1I1lIllIll1IlI >= 20) {
                  this.llII1lI1I1l("network");
               } else {
                  this.II1Il11l111II11IIl(var1, this.IllI111l1lIlIIIl);
               }

               return;
            } catch (InterruptedException var10) {
               Thread.currentThread().interrupt();
               return;
            }

            this.IIIlI1lI1I1lIllIll1IlI = 0;
            this.II1Il11l111II11IIl(var2);
            if (var2.IlI11I1111I() == 429) {
               this.II1Il11l111II11IIl(var1, Math.max(this.IllI111l1lIlIIIl, 15000L));
            } else if (var2.IlI11I1111I() == 404) {
               this.II1Il11l111II11IIl(lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.Il1Il1IlIlllIlll1IIIIlIlIlI1I);
            } else if (var2.IlI11I1111I() != 200) {
               this.llII1lI1I1l(var2.error());
            } else {
               String var3 = var2.GownoV3RotationConfig("status");
               switch (var3 == null ? "" : var3.trim().toLowerCase(Locale.ROOT)) {
                  case "pending":
                     this.I11111l11lI = lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.I1I1111lIIlIII111IlI1IlII1ll11;
                     this.II1Il11l111II11IIl(var1, this.IllI111l1lIlIIIl);
                     break;
                  case "linked":
                     this.I11111l11lI = lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.I1lll1111lI;
                     this.II1Il11l111II11IIl(var1, this.IllI111l1lIlIIIl);
                     break;
                  case "issued":
                     IIlI1IIllllIIIl var11 = IIlI1IIllllIIIl.II1IIlI11I1IlIllIIIIII111lll1I(var2.GownoV4RotationConfig("proxy"));
                     if (var11 == null) {
                        this.llII1lI1I1l("bad_response");
                        return;
                     }

                     this.I111lIIl11IIl1111111I();
                     this.enabled = true;
                     this.II1Il11l111II11IIl(var11);
                     this.I11111l11lI = lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.Il1Il11IIl1lIII1;
                     break;
                  case "denied":
                     String var6 = var2.GownoV3RotationConfig("reason");
                     switch (var6 == null ? "" : var6.trim().toLowerCase(Locale.ROOT)) {
                        case "used":
                           this.II1Il11l111II11IIl(lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.IlII11ll11llIll1IIlIll1ll);
                           return;
                        case "stock":
                           this.II1Il11l111II11IIl(lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.l1III11lIIlII1Il1IlIl);
                           return;
                        case "off":
                           this.II1Il11l111II11IIl(lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.lI1I1l1lll);
                           return;
                        default:
                           this.llII1lI1I1l(var6 != null && !var6.isBlank() ? var6 : "denied");
                           return;
                     }
                  case "expired":
                     this.II1Il11l111II11IIl(lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.Il1Il1IlIlllIlll1IIIIlIlIlI1I);
                     break;
                  case "expired_proxy":
                     this.II1lIIIl1ll1IlI1II1l1 = null;
                     this.IIIIIIIl1IlII111Il1llII1l = true;
                     this.III11Il11IlI();
                     this.save();
                     this.II1Il11l111II11IIl(lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.I111l1I1IIll1lIlII1);
                     break;
                  default:
                     this.llII1lI1I1l(var3 != null && !var3.isBlank() ? var3 : "bad_response");
               }
            }
         }
      }
   }

   private Thread l11II1llllll11l(Runnable var1) {
      return null;
   }

   public long I1lI111ll11llII1l1lllI() {
      IIlI1IIllllIIIl var1 = this.II1lIIIl1ll1IlI1II1l1;
      return var1 != null && var1.IIlllllIllIIllIlll1l1l1l1() > 0L ? var1.IIlllllIllIIllIlll1l1l1l1() - System.currentTimeMillis() : Long.MIN_VALUE;
   }

   @Generated
   public lllIIlI1l1II11I1lII1.II1Il11l111II11IIl I1llll1Il1l1Il1llIl1II() {
      return this.I11111l11lI;
   }

   public ProxyHandler HandRotationConfig(String var1) {
      IIlI1IIllllIIIl var2 = this.II1lIIIl1ll1IlI1II1l1;
      if (this.enabled && var2 != null && var2.BcCamera2RotationConfig(var1)) {
         if (var2.CosmeticsAssets(System.currentTimeMillis() - 120000L)) {
            this.lIIll1l1IlIlII1Il();
            return null;
         } else {
            return var2.createHandler();
         }
      } else {
         return null;
      }
   }

   public void toggle() {
      if (this.II1lIIIl1ll1IlI1II1l1 != null) {
         this.enabled = !this.enabled;
         this.Ill1I1l111I1II1I111lIIlI1l1.execute(this::save);
      }
   }

   private static boolean l11I1111l1I(String var0) {
      if (var0 == null) {
         return false;
      }

      String var1 = var0.trim().toLowerCase(Locale.ROOT);
      return var1.startsWith("https://") || var1.startsWith("http://");
   }

   public lllIIlI1l1II11I1lII1() {
      this.load();
      if (this.II1lIIIl1ll1IlI1II1l1 != null) {
         this.I11111l11lI = lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.Il1Il11IIl1lIII1;
      }
   }

   private void save() {
      JsonObject var1 = new JsonObject();
      IIlI1IIllllIIIl var2 = this.II1lIIIl1ll1IlI1II1l1;
      if (var2 != null) {
         var1.add("proxy", var2.toJson());
      }

      var1.addProperty("enabled", this.enabled);
      var1.addProperty("had_proxy", this.IIIIIIIl1IlII111Il1llII1l);
      var1.addProperty("buy_link", this.l1ll11111lIlIIIIllIl1IllI1l);

      try {
         Files.createDirectories(this.lllIlI1II1.getParent());
         Path var3 = this.lllIlI1II1.resolveSibling("free_proxy.json.tmp");
         Files.writeString(var3, var1.toString(), StandardCharsets.UTF_8);

         try {
            Files.move(var3, this.lllIlI1II1, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (AtomicMoveNotSupportedException var5) {
            Files.move(var3, this.lllIlI1II1, StandardCopyOption.REPLACE_EXISTING);
         }
      } catch (IOException var6) {
      }
   }

   private void II1Il11l111II11IIl(IIlI1IIllllIIIl var1) {
      this.II1lIIIl1ll1IlI1II1l1 = var1;
      this.IIIIIIIl1IlII111Il1llII1l = true;
      this.save();
      this.III11Il11IlI();
      if (var1.IIlllllIllIIllIlll1l1l1l1() > 0L) {
         long var2 = var1.IIlllllIllIIllIlll1l1l1l1() - System.currentTimeMillis() + 30000L;
         this.Ill1lI1III11I111IlIIl(Math.clamp(var2, 30000L, TimeUnit.HOURS.toMillis(25L)));
      }
   }

   public void l1l11l1111l1ll1lIllll1() {
      this.Ill1I1l111I1II1I111lIIlI1l1
         .execute(
            () -> {
               this.I111lIIl11IIl1111111I();
               this.error = "";
               this.I11111l11lI = this.II1lIIIl1ll1IlI1II1l1 != null
                  ? lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.Il1Il11IIl1lIII1
                  : lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.I1IlIl1lII1I;
            }
         );
   }

   private void lIIll1l1IlIlII1Il() {
      this.Ill1I1l111I1II1I111lIIlI1l1.execute(() -> {
         if (System.currentTimeMillis() - this.Il11lI1IlI1lI1IIlIl >= 60000L) {
            this.refresh();
         }
      });
   }

   public void IlI1lI1llIlIIlI1l1l1I1I1III1() {
      if (!this.l1I1l11l111llIIIllllllll1ll()) {
         this.I11111l11lI = lllIIlI1l1II11I1lII1.II1Il11l111II11IIl.lIIIl111II11IlI111111llll1l1I;
         this.Ill1I1l111I1II1I111lIIlI1l1.execute(this::I11lIllIl1lIlI1I11lIIII);
      }
   }

   public void I1ll111l11l1I1() {
      if (__avt == 23070) {
         this.Ill1I1l111I1II1I111lIIlI1l1.execute(() -> {
            if (System.currentTimeMillis() - this.Il11lI1IlI1lI1IIlIl >= 60000L) {
               this.refresh();
            }
         });
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public boolean isEnabled() {
      return this.enabled;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public IIlI1IIllllIIIl I111Il1II1I11lIlIlIl11l() {
      return this.II1lIIIl1ll1IlI1II1l1;
   }

   public enum II1Il11l111II11IIl {
      I1IlIl1lII1I,
      lIIIl111II11IlI111111llll1l1I,
      I1I1111lIIlIII111IlI1IlII1ll11,
      I1lll1111lI,
      Il1Il11IIl1lIII1,
      I111l1I1IIll1lIlII1,
      IlII11ll11llIll1IIlIll1ll,
      l1III11lIIlII1Il1IlIl,
      lI1I1l1lll,
      Il1Il1IlIlllIlll1IIIIlIlIlI1I,
      I1Il1I11lIlllIII1lI1I1IIlI1lII,
      llII111I1IllIlIl1Illl;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
