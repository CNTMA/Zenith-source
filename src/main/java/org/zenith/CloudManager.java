package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.registry.RegistryKey;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CloudManager implements IlllIlllllllIIlI1lI11I11lIll.II1Il11l111II11IIl, Globals {
   private static final Logger ll1111Il1l1l1lII111 = LoggerFactory.getLogger("Zenith/Cloud");
   private static final String IlII11Il1lIllI1II = "nexus-cloud.json";
   private static final int I1lIIIll1lIIl1IllllIlIll11 = 200;
   private static final int I1lII1l11IIIlI = 2;
   private static final String lllll1l1I11I1Il1111IIl1I111I = System.getProperty(
      "nexus.cloud.secret", "bJjl3_Q0sUH26wj4XWcgGeWjXY9nwEoPcgOFjBsC-r-SUcXWY66UDDmB_D7YqhJj"
   );
   private static final int l1l1I1I1lIIlIl = 1;
   private static final int ll11lIllIlI1IlI1I111111IlIlIll = 2;
   private static final int I1lllI1I1IIl1l1 = 3;
   private static final int lIIIl1IllIlIIll1II = 4;
   private static final int IlIl1llIlI11IllI11IIIII11l111I = 5;
   private static final int IlIll11I1lll1II1llI1I1II = 6;
   private static final long[] Il1Il1llIIl1lIlII11l11ll = new long[]{2000L, 4000L, 8000L, 15000L, 30000L};
   private static final long ll1ll1l11l1lllIIIIl1 = 45000L;
   private static final long IllIlII1l1IIII11lllll1III1 = 12000L;
   private static final long I111Ill1lIllIIIl = 300000L;
   private static final int l1lII1IllIII = 3;
   private static final long IIlIl1Il1IIIl = 600000L;
   private static final long[] I1IlIlIlllI1III1l1l1I1l1IlI111 = new long[]{60000L, 120000L, 300000L, 600000L};
   private static final int IIIlI11IllIIlIllII1l1 = 6;
   private static final int lIIII11lIIl1 = 3;
   private static final long lI1Il11l1I11lI1lI111I = 2000L;
   private static final long IIl11I11lI1lI = 15000L;
   private static final long SimulatedPlayerInput = 15000L;
   private final Path I1l1I1IIIIl111I1Ill1ll1lI111I;
   private final IlllIlllllllIIlI1lI11I11lIll I1111lII1IIl1Il1I1lIIIlI11llI;
   private final FriendPreferences IIlI1lI1lI1Il1l111lIl111IIlll;
   private final II1Il11I11lIlII1I1l11lIlIIl1l Rotation = new II1Il11I11lIlII1I1l11lIlIIl1l();
   private final CloudSocial l1I11III1lllIII1l;
   private final IlI11lIIlIl1Il1I1lI I1I111ll = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI lIIlIllIIll1 = new IlI11lIIlIl1Il1I1lI();
   private String IIlIIllIIlIIlIIIl = "";
   private volatile String url = NetRegionManager.I1llIIIll1Il1l1lIlII1lIIl().get(0);
   private volatile String IlIl11llIl1l11l111IIlllllI;
   private int IIlI11l1lll1l1II1;
   private volatile boolean IIl1Ill1lIII1I11lIl1l1IIIl;
   private volatile String Il11lII1II1I;
   private volatile I1lll11Il1l1lIllIll lIlll11l11l1l11lll111I1IllI;
   private volatile long l1l1IIIIlI11llI;
   private volatile String llI11lIll1I11ll1lII = "";
   private boolean autoReconnect;
   private int AutoWardenManager;
   private long IIIIIIlIll1I1II1lIlI;
   private int l1IIIllI1Ill11111l11l1I;
   private long IIIlIl1l1IlIl = Il1Il1llIIl1lIlII11l11ll[0];
   private int Globals;
   private int II1IIlIIll111;
   private long llIlIl1lllI1III1I;
   private final Object I111lIlIllIl11Il11l = new Object();
   private volatile int I11lI1Il11IllIlIl11I;
   private volatile Boolean l1l111I11I1I;
   private volatile boolean l11I11IIIlIlIlIlll1I1II1I11;
   private volatile CloudManager.l1I1IlllIlI lIlIIlI1IlllI11;
   private final Set<Long> ll1IIIII1I11l11 = new HashSet<>();
   private long II1lI1l1llIl1II11;
   private volatile CloudManager.II1Il11l111II11IIl I111llllI1I1lllI;
   private volatile CloudManager.II1Il11l111II11IIl IlI11lIIlIl1Il1I1lI;
   private volatile CloudManager.II1Il11l111II11IIl llIIII1Il1IIIIlI111ll1lIIlll;
   private static final int __avt = __aetherealVaultGate();

   public void II1Il11l111II11IIl(int var1, int var2, int var3, byte[] var4, int var5) {
      if (this.ChatReceiveEvent()) {
         this.II1Il11l111II11IIl(I111IIll11l.l1I1IlllIlI(var1, var2, var3, var4, var5), -1);
      }
   }

   public CloudSocial social() {
      return this.l1I11III1lllIII1l;
   }

   public boolean ll1l1111ll1llII11llI11llIIII1() {
      return this.Rotation.RenderScreenEvent() && (this.I11lI1Il11IllIlIl11I & 2) != 0;
   }

   private void II1Il11l111II11IIl(I1lll11Il1l1lIllIll var1, int var2, PacketByteBuf var3) {
      if (var2 == 163) {
         this.II1Il11l111II11IIl(I111IIll11l.IllI1l1l1(var3));
      } else if (var2 == 165) {
         I111IIll11l.lIll1Il1lll111l11l1I1llllI var7 = I111IIll11l.lIIl11l111lIIl1ll(var3);
         GC.execute(() -> {
            if (var1 == this.lIlll11l11l1l11lll111I1IllI) {
               this.l1I11III1lllIII1l.II1Il11l111II11IIl(var7);
            }
         });
      } else {
         synchronized (this.I111lIlIllIl11Il11l) {
            if (var1 == this.lIlll11l11l1l11lll111I1IllI) {
               this.l1I1IlllIlI(var1, var2, var3);
            }
         }
      }
   }

   public boolean lIllI1llllIII1() {
      return !this.IIlIIllIIlIIlIIIl.isEmpty();
   }

   public void IlII1lII1lIIIll() {
   }

   private void l1I1IlllIlI(I111IIll11l.Ill111IlI11l var1) {
      GC.execute(() -> {
         if (!this.I1111lII1IIl1Il1I1lIIIlI11llI.l1l1I1I1II1Il1l1lI(var1.username())) {
            if (this.Rotation.lIIl11l111lIIl1ll(var1)) {
               IIIl1lIl1I1111llIlI1IIlIlI(var1.username() + " (" + var1.CosmeticsCatalog() + ") просится в друзья");
            }
         }
      });
   }

   public String IIIlIIllI1I1lI111I11lIl1lIIl() {
      ClientWorld var1 = GC.world;
      if (var1 == null) {
         return "";
      }

      RegistryKey var2 = var1.getRegistryKey();
      CloudManager.II1Il11l111II11IIl var3 = this.llIIII1Il1IIIIlI111ll1lIIlll;
      if (var3 != null && var3.lI1llIl1lllIl111Il11l() == var2) {
         return var3.value();
      }

      String var4 = var2.getValue().toString();
      this.llIIII1Il1IIIIlI111ll1lIIlll = new CloudManager.II1Il11l111II11IIl(var2, 0L, var4);
      return var4;
   }

   private void II1Il11l111II11IIl(I111IIll11l.lIIl11l111lIIl1ll var1) {
      ll1111Il1l1l1lII111.info("Облако: {} — {}", var1.query(), var1.IlI11I1111I() == 1 ? "это ты сам" : "сейчас не в сети");
   }

   public void shutdown() {
      this.IIlI1lI1lI1Il1l111lIl111IIlll.l1lI1l1111II111I11l();
      this.autoReconnect = false;
      this.AutoWardenManager = 0;
      EventManager.unregister(this);
      this.Il1II11Ill1Il11l1llIl11lIIIIl("клиент закрывается");
   }

   public boolean I1Il11IlI(String var1) {
      this.Rotation.lI1ll11IlIl1II1lIlll1I(var1);
      this.II1Il11l111II11IIl(I111IIll11l.Ill1lI1III11I111IlIIl(var1), 0);
      return true;
   }

   public void l1lll11l1l(List<I111IIll11l.Animation> var1) {
      this.II1Il11l111II11IIl(I111IIll11l.MojangApi(var1), 3);
   }

   private void IllI1l1l1(List<I111IIll11l.l1IIl11lI> var1) {
      if (var1 == null) {
         ll1111Il1l1l1lII111.warn("Облако: негодный FRIEND_STATUS, список друзей оставлен как есть");
      } else {
         GC.execute(() -> {
            this.Rotation.I1l11IIlIIIll1l1lI1II(var1);
            ArrayList var2 = new ArrayList(var1.size());

            for (I111IIll11l.l1IIl11lI var4 : var1) {
               var2.add(var4.username());
            }

            if (this.I1111lII1IIl1Il1I1lIIIlI11llI.II1Il11l111II11IIl(var2)) {
               this.I1111lII1IIl1Il1I1lIIIlI11llI.save();
            }
         });
      }
   }

   public void l111IlI1IIIl11I1II1l1l() {
      I1lll11Il1l1lIllIll var1 = this.lIlll11l11l1l11lll111I1IllI;
      if (var1 != null && this.Rotation.RenderScreenEvent()) {
         var1.ping();
      }
   }

   public void lIIl11l111lIIl1ll(List<I111IIll11l.IllI1l1l1> var1) {
      this.II1Il11l111II11IIl(I111IIll11l.l1I1IlllIlI(this.CosmeticsCatalog(), var1), 5);
   }

   public void lll111IIIlI1Il1l1Ill1Il1l() {
      this.IIlIIllIIlIIlIIIl = "";
      this.Il11lII1II1I = null;
      this.url = this.lIll1l111l1l11II11I1II11II1();
      this.save();
   }

   public void disconnect() {
      this.autoReconnect = false;
      this.AutoWardenManager = 0;
      this.Il1II11Ill1Il11l1llIl11lIIIIl("клиент отключился");
      this.Rotation.lllI1l1lllIl1l1("отключено вручную");
      this.II1Il11l111II11IIl(II1Il11I11lIlII1I1l11lIlIIl1l.II1Il11l111II11IIl.I1ll111l11l1I1);
   }

   private void llI11Il1II1ll1I1IIIII11() {
      StoreManager var1 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI() == null
         ? null
         : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().CloudManager();
      if (var1 != null) {
         var1.MojangApi(200)
            .whenComplete(
               (var1x, var2) -> {
                  if (var2 != null) {
                     ll1111Il1l1l1lII111.warn("Облако: история чата не пришла: {}", I1lll11Il1l1lIllIll.l1lll11l1l(var2));
                  } else if (!var1x.isEmpty()) {
                     ArrayList var3 = new ArrayList(var1x.size());

                     for (StoreManager.l1I1IlllIlI var5 : var1x) {
                        var3.add(
                           new I111IIll11l.l1I1IlllIlI(
                              var5.l1Ill1lI1Il1IllIIIIllI1(), var5.IIlI1I11II1l1l11Il(), 0, var5.time(), var5.text(), var5.lIllIIIll11llIlll1ll1l_R1()
                           )
                        );
                     }

                     GC.execute(() -> this.Rotation.Ill111IlI11l(var3));
                  }
               }
            );
      }
   }

   private void II1Il11l111II11IIl(I111IIll11l.Ill111IlI11l var1) {
      boolean var2 = this.Rotation.CloudManager(var1.uid()) == null;
      I1lIl1lIIl1l111lllIlIIlIIlI1 var3 = this.Rotation.l1lll11l1l(var1);
      if (var2) {
         GC.execute(() -> {
            this.Rotation.lI1ll11IlIl1II1lIlll1I(var1.username());
            this.IIlI1lI1lI1Il1l111lIl111IIlll.IlllIlllllllIIlI1lI11I11lIll(var3.username());
            this.IIlI1lI1lI1Il1l111lIl111IIlll.II1Il11l111II11IIl(var3.username(), var1.uid());
            this.IIlI1lI1lI1Il1l111lIl111IIlll.lIIl11l111lIIl1ll(var3.username(), var3.CosmeticsCatalog());
            boolean var3x = !this.ll1IIIII1I11l11.add(var1.uid()) && System.currentTimeMillis() - this.II1lI1l1llIl1II11 < 15000L;
            if (!var3x && !this.IIlI1lI1lI1Il1l111lIl111IIlll.CloudSocial(var3.username())) {
               IIIl1lIl1I1111llIlI1IIlIlI(var3.username() + " в сети");
            }

            EventManager.call(new lIllllII11IIIll11I(var3, true));
         });
      }
   }

   private void IIl1111llIIIl1lII1lIlI() {
      this.l1IIIllI1Ill11111l11l1I++;
      if (this.l1IIIllI1Ill11111l11l1I >= 3) {
         this.autoReconnect = false;
         this.IIIIIIlIll1I1II1lIlI = 0L;
         this.Rotation.lllI1l1lllIl1l1("под аккаунтом играет второй клиент — закрой его и нажми «Переподключиться»");
         this.II1Il11l111II11IIl(II1Il11I11lIlII1I1l11lIlIIl1l.II1Il11l111II11IIl.IIlllIlIIlIIIlllll1llII1III11I);
         ll1111Il1l1l1lII111.warn("Облако: второй клиент под тем же аккаунтом, автоповтор выключен");
         IIIl1lIl1I1111llIlI1IIlIlI("Облако выключено: под аккаунтом играет второй клиент");
      } else {
         this.IIIIIIlIll1I1II1lIlI = 300000L;
         this.Rotation.lllI1l1lllIl1l1("под аккаунтом зашли с другого клиента — вернусь через 5 мин");
         ll1111Il1l1l1lII111.info("Облако: выбиты вторым клиентом, повтор через {} мин", 5L);
      }
   }

   public String url() {
      return this.url;
   }

   private void II1Il11l111II11IIl(ByteBuffer var1, int var2) {
      I1lll11Il1l1lIllIll var3 = this.lIlll11l11l1l11lll111I1IllI;
      if (var3 != null && this.Rotation.RenderScreenEvent()) {
         var3.II1Il11l111II11IIl(var1, var2);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static String l11I11IIlIlI() {
      org.zenith.II1Il11l111II11IIl var0 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
      if (var0 != null && var0.lI11II1lI11llI1I1lIIl() != null && var0.lI11II1lI11llI1I1lIIl().I1Il11IlI() != null) {
         String var1 = var0.lI11II1lI11llI1I1lIIl().I1Il11IlI().trim();
         return var1.length() > 40 ? var1.substring(0, 40) + "…" : var1;
      } else {
         return "";
      }
   }

   @EventTarget
   private void onTick(ClientTickEvent var1) {
      org.zenith.llIIII1Il1IIIIlI111ll1lIIlll.MotorClaudeRotationConfig(44);
      IIIll1lIIllllIl11I1lllI1I1l.TokenRotationConfig(92);
      I1lll11Il1l1lIllIll var2 = this.lIlll11l11l1l11lll111I1IllI;
      if (var2 != null && this.Rotation.RenderScreenEvent() && var2.lIl1ll1IIIl11IIll1Il1lll1I1() > 45000L) {
         var2.ll1lII1l1I1IlIl1II1("узел не отвечает 45 с");
      } else if (var2 != null
         && this.Rotation.IllIl1Illl1Il() == II1Il11I11lIlII1I1l11lIlIIl1l.II1Il11l111II11IIl.lIIll1l1IlIlII1Il
         && this.lIIlIllIIll1.IIIIlIllI1111I1lIl(15000L)) {
         var2.ll1lII1l1I1IlIl1II1("узел не ответил за 15 с");
      } else {
         this.IIlI1lI1lI1Il1l111lIl111IIlll.flush();
         if (var2 != null
            && this.Rotation.RenderScreenEvent()
            && (var2.Il11I1III1l() > 12000L || var2.lIl1ll1IIIl11IIll1Il1lll1I1() > 12000L && var2.I1I11llIlIIl1I1Illl1l1llI() > 3000L)) {
            var2.ping();
         }

         String var3 = this.CosmeticsCatalog();
         if (this.Rotation.RenderScreenEvent() && !var3.isEmpty() && !this.llI11lIll1I11ll1lII.equals(var3)) {
            ll1111Il1l1l1lII111.info("Облако: ник сменился {} → {}, перезаход", this.llI11lIll1I11ll1lII, var3);
            this.open();
         } else {
            if (this.l1IIIllI1Ill11111l11l1I > 0
               && this.Rotation.RenderScreenEvent()
               && this.llIlIl1lllI1III1I != 0L
               && System.currentTimeMillis() - this.llIlIl1lllI1III1I >= 600000L) {
               this.l1IIIllI1Ill11111l11l1I = 0;
            }

            if (this.AutoWardenManager != 0 && this.autoReconnect) {
               if (var2 == null || this.Rotation.IllIl1Illl1Il() != II1Il11I11lIlII1I1l11lIlIIl1l.II1Il11l111II11IIl.lIIll1l1IlIlII1Il) {
                  if (this.I1I111ll.IIIIlIllI1111I1lIl(this.IIIlIl1l1IlIl)) {
                     this.IIIIIIlIll1I1II1lIlI = 0L;
                     this.I1I111ll.reset();
                     ll1111Il1l1l1lII111.info("Облако: повтор подключения #{} к {}", this.AutoWardenManager, this.lIll1l111l1l11II11I1II11II1());
                     this.open();
                  }
               }
            }
         }
      }
   }

   private void II1Il11l111II11IIl(I1lll11Il1l1lIllIll var1, String var2) {
      GC.execute(
         () -> {
            synchronized (this.I111lIlIllIl11Il11l) {
               if (var1 != this.lIlll11l11l1l11lll111I1IllI) {
                  ll1111Il1l1l1lII111.debug("Облако: старое соединение закрылось ({})", var2);
                  return;
               }

               this.l1l1IIIIlI11llI = 0L;
               this.I11lI1Il11IllIlIl11I = 0;
               this.Rotation.I1lIII1I1l1I();
               if (this.l11I11IIIlIlIlIlll1I1II1I11) {
                  this.l11I11IIIlIlIlIlll1I1II1I11 = false;
                  this.l1l111I11I1I = Boolean.FALSE;
                  ll1111Il1l1l1lII111.info("Облако: узел оборвал вход с билетом сайта — следующий вход без билета");
               }
            }

            this.llIlIl1lllI1III1I = 0L;
            this.l1I11III1lllIII1l.I1lIII1I1l1I();
            String var6 = this.Rotation.lIll1l1lllIlIlIl1I();
            this.II1Il11l111II11IIl(
               var6.isEmpty()
                  ? II1Il11I11lIlII1I1l11lIlIIl1l.II1Il11l111II11IIl.I1ll111l11l1I1
                  : II1Il11I11lIlII1I1l11lIlIIl1l.II1Il11l111II11IIl.IIlllIlIIlIIIlllll1llII1III11I
            );
            ll1111Il1l1l1lII111.info("Облако: {}", var2);
            if (this.autoReconnect && this.IIIIIIlIll1I1II1lIlI == 0L) {
               this.Rotation.lllI1l1lllIl1l1(var6.isEmpty() ? var2 : var6);
            }

            if (!this.IIl1Ill1lIII1I11lIl1l1IIIl && var6.isEmpty() && this.IIIIIIlIll1I1II1lIlI == 0L) {
               this.HookManager();
            }

            if (this.autoReconnect) {
               this.AutoWardenManager++;
               this.III1lII1lI1llIlllIl11lI1I1I1l1();
            }
         }
      );
   }

   public boolean lllI1IIllI1II1(String var1) {
      boolean var2 = this.I1111lII1IIl1Il1I1lIIIlI11llI.Il1lI1l1I1II1I1IIIllI(var1);
      if (var2) {
         this.I1111lII1IIl1Il1I1lIIIlI11llI.save();
      }

      return var2;
   }

   public void IIIIlIllI1111I1lIl() {
      this.autoReconnect = true;
      if (accountUid() <= 0L) {
         ll1111Il1l1l1lII111.info("Облако: аккаунт ещё не готов, подключение отложено");
         this.AutoWardenManager = 1;
         this.III1lII1lI1llIlllIl11lI1I1I1l1();
      } else {
         this.open();
      }
   }

   public II1Il11I11lIlII1I1l11lIlIIl1l state() {
      if (__avt == 23070) {
         return this.Rotation;
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean RenderScreenEvent() {
      return this.Rotation.RenderScreenEvent();
   }

   private void Il1II11Ill1Il11l1llIl11lIIIIl(String var1) {
      this.IIlI1lI1lI1Il1l111lIl111IIlll.llllII1lIII1I1ll1lIIIl();
      I1lll11Il1l1lIllIll var2;
      synchronized (this.I111lIlIllIl11Il11l) {
         var2 = this.lIlll11l11l1l11lll111I1IllI;
         this.lIlll11l11l1l11lll111I1IllI = null;
         this.l1l1IIIIlI11llI = 0L;
         this.I11lI1Il11IllIlIl11I = 0;
         this.l11I11IIIlIlIlIlll1I1II1I11 = false;
         this.Rotation.I1lIII1I1l1I();
      }

      if (var2 != null) {
         var2.llI1lIII(var1);
      }

      this.l1I11III1lllIII1l.I1lIII1I1l1I();
   }

   public static String IlII1lII1lIIIll(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         boolean var1 = true;

         for (int var2 = 0; var2 < var0.length(); var2++) {
            char var3 = var0.charAt(var2);
            if (var3 != '.' && (var3 < '0' || var3 > '9')) {
               var1 = false;
               break;
            }
         }

         if (var1) {
            return var0;
         }

         int var4 = var0.lastIndexOf(46);
         if (var4 <= 0) {
            return var0;
         }

         int var5 = var0.lastIndexOf(46, var4 - 1);
         return var5 < 0 ? var0 : var0.substring(var5 + 1);
      } else {
         return "";
      }
   }

   private void load() {
      JsonObject var1 = JsonFileUtils.l1IIl11lI(this.I1l1I1IIIIl111I1Ill1ll1lI111I);

      try {
         if (var1 != null && var1.has("url") && var1.has("custom") && var1.get("custom").getAsBoolean()) {
            this.l11Il1Il1IIl(var1.get("url").getAsString());
         }
      } catch (RuntimeException var3) {
         ll1111Il1l1l1lII111.warn("Облако: {} испорчен, адрес — встроенный: {}", "nexus-cloud.json", I1lll11Il1l1lIllIll.l1lll11l1l(var3));
      }
   }

   public void Ill111IlI11l(long var1) {
      if (var1 > 0L && this.RenderScreenEvent()) {
         this.II1Il11l111II11IIl(I111IIll11l.I1I1lI111lII1(var1), 0);
      }
   }

   private void save() {
      JsonObject var1 = new JsonObject();
      if (!this.IIlIIllIIlIIlIIIl.isEmpty()) {
         var1.addProperty("url", this.IIlIIllIIlIIlIIIl);
         var1.addProperty("custom", true);
      }

      JsonFileUtils.II1Il11l111II11IIl(this.I1l1I1IIIIl111I1Ill1ll1lI111I, var1);
   }

   public void l11Il1Il1IIl(String var1) {
      String var2 = var1.trim();

      while (var2.endsWith("/")) {
         var2 = var2.substring(0, var2.length() - 1);
      }

      if (!var2.isEmpty() && !var2.endsWith("/ws")) {
         int var3 = var2.indexOf(47, var2.indexOf("//") + 2);
         var2 = (var3 < 0 ? var2 : var2.substring(0, var3)) + "/ws";
      }

      this.IIlIIllIIlIIlIIIl = var2;
      this.Il11lII1II1I = null;
      this.url = this.lIll1l111l1l11II11I1II11II1();
      this.save();
   }

   private void HookManager() {
      if (this.IIlIIllIIlIIlIIIl.isEmpty() && ++this.IIlI11l1lll1l1II1 >= 2) {
         this.IIlI11l1lll1l1II1 = 0;
         List var1 = NetRegionManager.I1llIIIll1Il1l1lIlII1lIIl();
         int var2 = var1.indexOf(this.url);
         this.IlIl11llIl1l11l111IIlllllI = (String)var1.get(var2 < 0 ? 0 : (var2 + 1) % var1.size());
         if (!this.IlIl11llIl1l11l111IIlllllI.equals(this.url)) {
            ll1111Il1l1l1lII111.info("Облако: {} не пускает {} раза подряд — дальше {}", new Object[]{this.url, 2, this.IlIl11llIl1l11l111IIlllllI});
         }
      }
   }

   private void Animation(long var1) {
      I1lIl1lIIl1l111lllIlIIlIIlI1 var3 = this.Rotation.I111IIll11l(var1);
      if (var3 != null) {
         GC.execute(() -> {
            this.ll1IIIII1I11l11.remove(var1);
            this.IIlI1lI1lI1Il1l111lIl111IIlll.JsonFileUtils(var3.username());
            this.IIlI1lI1lI1Il1l111lIl111IIlll.save();
            if (!this.IIlI1lI1lI1Il1l111lIl111IIlll.CloudSocial(var3.username())) {
               IIIl1lIl1I1111llIlI1IIlIlI(var3.username() + " вышел");
            }

            EventManager.call(new lIllllII11IIIll11I(var3, false));
         });
      }
   }

   public int PacketEvent() {
      I1lll11Il1l1lIllIll var1 = this.lIlll11l11l1l11lll111I1IllI;
      return var1 != null && this.Rotation.RenderScreenEvent() ? var1.lIIIIIll1I1I1I() : -1;
   }

   public void l1IIl11lI(String var1, String var2) {
      this.II1Il11l111II11IIl(I111IIll11l.MojangApi(var1, var2), 4);
   }

   public String IllIII11lll1lIl11I() {
      if (!this.IIlIIllIIlIIlIIIl.isEmpty()) {
         return this.IIlIIllIIlIIlIIIl;
      }

      String var1 = this.Il11lII1II1I;
      return var1 != null && NetRegionManager.I1llIIIll1Il1l1lIlII1lIIl().contains(var1)
         ? var1
         : NetRegionManager.I1llIIIll1Il1l1lIlII1lIIl().get(0);
   }

   private void II1Il11l111II11IIl(I111IIll11l.lIIIlI1III1 var1) {
      I1lIl1lIIl1l111lllIlIIlIIlI1 var2 = this.Rotation.I1lIl1lIIl1l111lllIlIIlIIlI1(var1.uid());
      CloudManager.l1I1IlllIlI var3 = this.lIlIIlI1IlllI11;
      boolean var4 = var2 != null
         ? !this.IIlI1lI1lI1Il1l111lIl111IIlll.CloudPresence(var2.username())
         : this.l1I11III1lllIII1l.l1I1IIl111Il1l1l(var1.uid());
      if (var4 && var3 != null) {
         try {
            var3.onVoice(var1);
         } catch (RuntimeException | LinkageError var6) {
            ll1111Il1l1l1lII111.debug("Облако: голос не принят: {}", var6.toString());
         }
      }
   }

   private void II1Il11l111II11IIl(I111IIll11l.l1I1IIl111Il1l1l var1) {
      IllI1I1IIIllllI.l1IIl111lll();
      Il1Il1lIIl11I1lIlIlI1llll.ModuleInfo(var1.II1IIIl1ll111III11II1IlllII1());
      String var2 = this.url;
      this.IIl1Ill1lIII1I11lIl1l1IIIl = true;
      this.Il11lII1II1I = var2;
      if (this.IIlIIllIIlIIlIIIl.isEmpty()) {
         this.IlIl11llIl1l11l111IIlllllI = var2;
      }

      this.l1l1IIIIlI11llI = var1.uid();
      this.I11lI1Il11IllIlIl11I = var1.BcTestNervRotationConfig();
      this.l11I11IIIlIlIlIlll1I1II1I11 = false;
      this.l1l111I11I1I = (var1.BcTestNervRotationConfig() & 4) != 0;
      this.Rotation.I1lIIII1III1lIlIl1l(var1.BcTestNerv2RotationConfig());
      lIIll1llIll11I11Il.I1lIIII1III1lIlIl1l(var1.BcHandRotationConfig());
      ll1111Il1l1l1lII111.info(
         "Облако: вошли как {}#{}, всего {} онлайн{}",
         new Object[]{var1.username(), var1.uid(), var1.BcTestNerv2RotationConfig(), (var1.BcTestNervRotationConfig() & 4) != 0 ? ", узел проверяет билеты сайта" : ""}
      );
      GC.execute(() -> {
         this.AutoWardenManager = 0;
         this.IIlI11l1lll1l1II1 = 0;
         this.IIIIIIlIll1I1II1lIlI = 0L;
         this.Globals = 0;
         this.II1IIlIIll111 = 0;
         long var1x = System.currentTimeMillis();
         this.llIlIl1lllI1III1I = var1x;
         this.II1lI1l1llIl1II11 = var1x;
         this.II1Il11l111II11IIl(II1Il11I11lIlII1I1l11lIlIIl1l.II1Il11l111II11IIl.IlI1lI1llIlIIlI1l1l1I1I1III1);
         this.II1Il11l111II11IIl(I111IIll11l.l1I1IlllIlI(this.I1111lII1IIl1Il1I1lIIIlI11llI.all()), 0);
         this.llI11Il1II1ll1I1IIIII11();
         this.l1I11III1lllIII1l.I1lIIl1Il1lIll1lIl1l11lIlI();
      });
   }

   static String I1lllIIlIlll() {
      return lllll1l1I11I1Il1111IIl1I111I;
   }

   private static void l1I1IlllIlI() {
   }

   private void II1Il11l111II11IIl(I1lll11Il1l1lIllIll var1, I111IIll11l.II1Il11l111II11IIl var2) {
      if (var2.protocol() != 5) {
         String var12 = var2.protocol() > 5
            ? "узел новее клиента (протокол " + var2.protocol() + " против 5) — обнови сборку"
            : "узел старее клиента (протокол " + var2.protocol() + " против 5) — обнови узел";
         this.Rotation.lllllll1II111IlII1(var12);
         ll1111Il1l1l1lII111.error("Облако: {}", var12);
         GC.execute(() -> {
            this.autoReconnect = false;
            this.Rotation.lllI1l1lllIl1l1(var12);
            if (this.lIlll11l11l1l11lll111I1IllI == var1) {
               this.Il1II11Ill1Il11l1llIl11lIIIIl("протокол");
            }

            this.II1Il11l111II11IIl(II1Il11I11lIlII1I1l11lIlIIl1l.II1Il11l111II11IIl.IIlllIlIIlIIIlllll1llII1III11I);
            IIIl1lIl1I1111llIlI1IIlIlI("Облако: " + var12);
         });
         var1.llI1lIII("протокол");
      } else {
         long var3 = accountUid();
         String var5 = accountName();
         String var6 = this.CosmeticsCatalog();
         UUID var7 = GC.getSession() == null ? null : GC.getSession().getUuidOrNull();
         byte[] var8 = II1Il11l111II11IIl(var3, var5, var6, var2.l1ll111IIIl());
         String var9 = var7 == null ? "" : var7.toString();
         this.llI11lIll1I11ll1lII = var6;
         CompletableFuture var10 = lI11II1lI11llI1I1lIIl.IlI1IlIl1l1llll1IIIIIlll1Il()
            .completeOnTimeout(null, 2000L, TimeUnit.MILLISECONDS)
            .exceptionally(var0 -> null);
         CompletableFuture var11;
         if (!var2.Ill11II1IlIl1lIIlI1IlIIl()) {
            var11 = CompletableFuture.completedFuture(null);
         } else {
            var11 = CompletableFuture.runAsync(() -> {
               try {
                  GC.getApiServices().sessionService().joinServer(var7, GC.getSession().getAccessToken(), var2.l1ll111IIIl());
               } catch (Exception var3x) {
                  ll1111Il1l1l1lII111.warn("Облако: Mojang не подтвердил сессию: {}", I1lll11Il1l1lIllIll.l1lll11l1l(var3x));
               }
            }, Util.getIoWorkerExecutor()).exceptionally(var0 -> null);
         }

         var10.<Void, String>thenCombine(var11, (var0, var1x) -> (String)var0).whenComplete((var8x, var9x) -> {
            if (var1 == this.lIlll11l11l1l11lll111I1IllI) {
               String var10x = var9x == null && !Boolean.FALSE.equals(this.l1l111I11I1I) ? var8x : null;

               ByteBuffer var11x;
               try {
                  var11x = I111IIll11l.II1Il11l111II11IIl(var3, var5, var6, var9, "3.5", var8, var10x);
               } catch (RuntimeException var14) {
                  String var13 = "вход не собран: " + I1lll11Il1l1lIllIll.l1lll11l1l(var14);
                  ll1111Il1l1l1lII111.error("Облако: {}", var13);
                  this.Rotation.lllllll1II111IlII1(var13);
                  var1.ll1lII1l1I1IlIl1II1(var13);
                  return;
               }

               this.l11I11IIIlIlIlIlll1I1II1I11 = var10x != null;
               ll1111Il1l1l1lII111.debug("Облако: HELLO {}", var10x != null ? "с билетом сайта" : "без билета");
               var1.II1Il11l111II11IIl(var11x, 0);
            }
         });
      }
   }

   private String lll111IIIlI1Il1l1Ill1Il1l_R1() {
      return null;
   }

   void II1Il11l111II11IIl(int var1, JsonObject var2) {
      if (this.ll1l1111ll1llII11llI11llIIII1()) {
         ByteBuffer var3;
         try {
            var3 = I111IIll11l.lIIl11l111lIIl1ll(var1, var2.toString());
         } catch (RuntimeException var5) {
            ll1111Il1l1l1lII111.warn("Облако: соц-кадр {} не отправлен: {}", var1, I1lll11Il1l1lIllIll.l1lll11l1l(var5));
            return;
         }

         this.II1Il11l111II11IIl(var3, 0);
      }
   }

   @Override
   public void ConfigManager(String var1) {
      this.Rotation.lI1ll11IlIl1II1lIlll1I(var1);
      this.II1Il11l111II11IIl(I111IIll11l.IllI1l1l1(0, var1), 0);
   }

   public FriendPreferences prefs() {
      return this.IIlI1lI1lI1Il1l111lIl111IIlll;
   }

   public void connect() {
      if (this.Rotation.IllIl1Illl1Il() != II1Il11I11lIlII1I1l11lIlIIl1l.II1Il11l111II11IIl.lIIll1l1IlIlII1Il
         && !this.Rotation.RenderScreenEvent()) {
         this.II1IIlIIll111 = 0;
         this.Globals = 0;
         if (accountUid() <= 0L) {
            this.autoReconnect = true;
            this.IIIIIIlIll1I1II1lIlI = 0L;
            this.l1IIIllI1Ill11111l11l1I = 0;
            this.AutoWardenManager = 1;
            this.III1lII1lI1llIlllIl11lI1I1I1l1();
            this.Rotation.lllI1l1lllIl1l1("аккаунт ещё не готов — подключусь сам");
         } else {
            this.autoReconnect = true;
            this.AutoWardenManager = 0;
            this.IIIIIIlIll1I1II1lIlI = 0L;
            this.l1IIIllI1Ill11111l11l1I = 0;
            this.open();
         }
      }
   }

   private void III1lII1lI1llIlllIl11lI1I1I1l1() {
      int var1 = Math.max(0, Math.min(this.AutoWardenManager, Il1Il1llIIl1lIlII11l11ll.length) - 1);
      long var2 = this.IIIIIIlIll1I1II1lIlI > 0L ? this.IIIIIIlIll1I1II1lIlI : Il1Il1llIIl1lIlII11l11ll[var1];
      this.IIIlIl1l1IlIl = MojangApi(var2);
      this.I1I111ll.reset();
   }

   static long MojangApi(long var0) {
      double var2 = 0.8 + ThreadLocalRandom.current().nextDouble() * 0.4;
      return Math.max(250L, (long)(var0 * var2));
   }

   public void IllI1l1l1(int var1) {
      if (this.ChatReceiveEvent()) {
         this.II1Il11l111II11IIl(I111IIll11l.lIIl11l111lIIl1ll(var1), 6);
      }
   }

   private String lIll1l111l1l11II11I1II11II1() {
      if (!this.IIlIIllIIlIIlIIIl.isEmpty()) {
         return this.IIlIIllIIlIIlIIIl;
      }

      List var1 = NetRegionManager.I1llIIIll1Il1l1lIlII1lIIl();
      String var2 = this.IlIl11llIl1l11l111IIlllllI;
      return var2 != null && var1.contains(var2) ? var2 : (String)var1.get(0);
   }

   private static byte[] II1Il11l111II11IIl(long var0, String var2, String var3, String var4) {
      try {
         Mac var5 = Mac.getInstance("HmacSHA256");
         var5.init(new SecretKeySpec(lllll1l1I11I1Il1111IIl1I111I.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
         return var5.doFinal((var0 + "\n" + var2 + "\n" + var3 + "\n" + var4).getBytes(StandardCharsets.UTF_8));
      } catch (GeneralSecurityException var6) {
         throw new IllegalStateException("HmacSHA256 недоступен", var6);
      }
   }

   public boolean ChatReceiveEvent() {
      return this.Rotation.RenderScreenEvent() && (this.I11lI1Il11IllIlIl11I & 1) != 0;
   }

   @Override
   public void Render2DEvent() {
      this.II1Il11l111II11IIl(I111IIll11l.l1I1IlllIlI(this.I1111lII1IIl1Il1I1lIIIlI11llI.all()), 0);
   }

   public void II1Il11l111II11IIl(float var1, float var2, float var3, int var4) {
      this.II1Il11l111II11IIl(I111IIll11l.l1I1IlllIlI(var1, var2, var3, var4), 2);
   }

   private void II1Il11l111II11IIl(II1Il11I11lIlII1I1l11lIlIIl1l.II1Il11l111II11IIl var1) {
      this.Rotation.l1I1IlllIlI(var1);
      if (var1 == II1Il11I11lIlII1I1l11lIlIIl1l.II1Il11l111II11IIl.IlI1lI1llIlIIlI1l1l1I1I1III1) {
         this.Rotation.lllllll1II111IlII1("");
         this.Rotation.lllI1l1lllIl1l1("");
      }

      EventManager.call(new lI1II1ll1IIlI1l1lIl1(var1));
   }

   public boolean CosmeticsLoader(String var1) {
      if (!this.Rotation.lllIlIlI1lI1111l()) {
         return false;
      }

      if (this.I1111lII1IIl1Il1I1lIIIlI11llI.isFull() && !this.I1111lII1IIl1Il1I1lIIIlI11llI.l1l1I1I1II1Il1l1lI(var1)) {
         return false;
      }

      this.Rotation.lI1ll11IlIl1II1lIlll1I(var1);
      if (this.I1111lII1IIl1Il1I1lIIIlI11llI.add(var1)) {
         this.I1111lII1IIl1Il1I1lIIIlI11llI.save();
      }

      this.II1Il11l111II11IIl(I111IIll11l.CosmeticsAssets(var1), 0);
      return true;
   }

   private void open() {
      if (accountUid() <= 0L) {
         this.lII1l1l11IllII1lIllIIlIlIIl111();
      } else {
         this.II1IIlIIll111 = 0;
         lI11II1lI11llI1I1lIIl.IlI1IlIl1l1llll1IIIIIlll1Il();
         this.Rotation.lllllll1II111IlII1("");
         this.url = this.lIll1l111l1l11II11I1II11II1();
         this.IIl1Ill1lIII1I11lIl1l1IIIl = false;

         URI var1;
         try {
            var1 = new URI(this.url);
         } catch (URISyntaxException var3) {
            ll1111Il1l1l1lII111.error("Облако: неверный адрес {}", this.url);
            this.autoReconnect = false;
            this.AutoWardenManager = 0;
            this.Rotation.lllI1l1lllIl1l1("неверный адрес узла: " + this.url);
            this.II1Il11l111II11IIl(II1Il11I11lIlII1I1l11lIlIIl1l.II1Il11l111II11IIl.IIlllIlIIlIIIlllll1llII1III11I);
            return;
         }

         this.Il1II11Ill1Il11l1llIl11lIIIIl("переподключение");
         this.II1Il11l111II11IIl(II1Il11I11lIlII1I1l11lIlIIl1l.II1Il11l111II11IIl.lIIll1l1IlIlII1Il);
         this.lIIlIllIIll1.reset();
         ll1111Il1l1l1lII111.info(
            "Облако: подключение к {} как {}#{} ({}), протокол {}", new Object[]{this.url, accountName(), accountUid(), this.CosmeticsCatalog(), 5}
         );
         I1lll11Il1l1lIllIll var2 = new I1lll11Il1l1lIllIll(
            var1, this::II1Il11l111II11IIl, () -> ll1111Il1l1l1lII111.debug("Облако: сокет открыт, ждём CHALLENGE"), this::II1Il11l111II11IIl
         );
         this.lIlll11l11l1l11lll111I1IllI = var2;
         var2.connect();
      }
   }

   public IlllIlllllllIIlI1lI11I11lIll Render3DEvent() {
      if (__avt == 23070) {
         return this.I1111lII1IIl1Il1I1lIIIlI11llI;
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(I111IIll11l.l1lll11l1l var1) {
      org.zenith.II1Il11l111II11IIl var2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
      CosmeticsLoader var3 = var2 == null ? null : var2.I111IIll11l();
      if (var3 != null && var1.CosmeticsCatalog() != null && !var1.CosmeticsCatalog().isBlank()) {
         ArrayList var4 = new ArrayList(var1.llI1I11I1I1l11Il1I111I1lllIII1().size());

         for (I111IIll11l.IllI1l1l1 var6 : var1.llI1I11I1I1l11Il1I111I1lllIII1()) {
            if (var6.RotationManager() != null && !var6.RotationManager().isBlank() && !IllIII11lll1lIl11I.III1lII1lI1llIlllIl11lI1I1I1l1(var6.RotationManager())) {
               var4.add(new Il1II11Ill1Il11l1llIl11lIIIIl(var6.RotationManager(), var6.I1ll1lllIII11l1().name(), var6.I1lll11l()));
            }
         }

         var3.II1Il11l111II11IIl(
            new l11Il1Il1IIl(Long.toString(var1.uid()), var1.CosmeticsCatalog(), "PUBLIC", 0, System.currentTimeMillis(), var4), true
         );
      }
   }

   private void lII1l1l11IllII1lIllIIlIlIIl111() {
      this.II1IIlIIll111++;
      String var1 = l11I11IIlIlI();
      if (this.II1IIlIIll111 >= 3) {
         ll1111Il1l1l1lII111.warn("Облако: uid аккаунта не распознан: «{}» — подключение остановлено", var1);
         this.autoReconnect = false;
         this.AutoWardenManager = 0;
         this.Rotation.lllI1l1lllIl1l1("uid аккаунта не распознан: " + (var1.isEmpty() ? "пусто" : var1));
         this.II1Il11l111II11IIl(II1Il11I11lIlII1I1l11lIlIIl1l.II1Il11l111II11IIl.IIlllIlIIlIIIlllll1llII1III11I);
      } else {
         ll1111Il1l1l1lII111.debug("Облако: аккаунт ещё не готов (попытка {})", this.II1IIlIIll111);
         this.AutoWardenManager++;
         this.III1lII1lI1llIlllIl11lI1I1I1l1();
      }
   }

   public void II1Il11l111II11IIl(double var1, double var3, double var5, String var7, int var8, String var9) {
      if (this.RenderScreenEvent()) {
         String var10 = var7.length() > 32 ? var7.substring(0, 32) : var7;
         this.II1Il11l111II11IIl(
            I111IIll11l.II1Il11l111II11IIl(
               this.IllllI1lIIIIl1I1lll111(), this.IIIlIIllI1I1lI111I11lIl1lIIl(), var1, var3, var5, var10, var8, var9 == null ? "" : var9
            ),
            0
         );
      }
   }

   public String IllllI1lIIIIl1I1lll111() {
      ServerInfo var1 = GC.getCurrentServerEntry();
      if (var1 != null && var1.isRealm()) {
         return "realms";
      }

      String var2 = var1 == null ? null : var1.address;
      if (var2 != null && !var2.isBlank()) {
         CloudManager.II1Il11l111II11IIl var7 = this.I111llllI1I1lllI;
         if (var7 != null && var7.lI1llIl1lllIl111Il11l() == var2) {
            return var7.value();
         }

         String var4 = var2.trim().toLowerCase(Locale.ROOT);
         if (var4.endsWith(":25565")) {
            var4 = var4.substring(0, var4.length() - 6);
         }

         String var8 = IlII1lII1lIIIll(var4);
         this.I111llllI1I1lllI = new CloudManager.II1Il11l111II11IIl(var2, 0L, var8);
         return var8;
      } else {
         if (!GC.isInSingleplayer()) {
            return "";
         }

         long var3 = accountUid();
         CloudManager.II1Il11l111II11IIl var5 = this.IlI11lIIlIl1Il1I1lI;
         if (var5 != null && var5.uid() == var3) {
            return var5.value();
         }

         String var6 = "singleplayer:" + var3;
         this.IlI11lIIlIl1Il1I1lI = new CloudManager.II1Il11l111II11IIl(null, var3, var6);
         return var6;
      }
   }

   public static String accountName() {
      org.zenith.II1Il11l111II11IIl var0 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
      if (var0 != null && var0.lI11II1lI11llI1I1lIIl() != null) {
         String var1 = var0.lI11II1lI11llI1I1lIIl().getUsername();
         return var1 == null ? "" : var1;
      } else {
         return "";
      }
   }

   private void l1I1IlllIlI(I1lll11Il1l1lIllIll var1, int var2, PacketByteBuf var3) {
      switch (var2) {
         case 128:
            this.II1Il11l111II11IIl(var1, I111IIll11l.II1Il11l111II11IIl_R1(var3));
            break;
         case 129:
            this.II1Il11l111II11IIl(I111IIll11l.l1I1IlllIlI(var3));
            break;
         case 130:
            I111IIll11l.I1I1lI111lII1 var14 = I111IIll11l.l1IIl11lI(var3);
            this.Rotation.lllllll1II111IlII1(var14.l1lI1IIlI1lI1l11I11IlII111());
            this.l11I11IIIlIlIlIlll1I1II1I11 = false;
            if (var14.IlI11I1111I() == 2 && Boolean.FALSE.equals(this.l1l111I11I1I)) {
               this.l1l111I11I1I = null;
            }

            if (var14.IlI11I1111I() == 1) {
               GC.execute(() -> {
                  this.autoReconnect = false;
                  this.Rotation.lllI1l1lllIl1l1(var14.l1lI1IIlI1lI1l11I11IlII111());
               });
            } else if (var14.IlI11I1111I() == 2) {
               GC.execute(() -> this.I1II1Il1I1ll11Il1I1llI11(var14.l1lI1IIlI1lI1l11I11IlII111()));
            } else if (var14.IlI11I1111I() == 3) {
               GC.execute(this::IIl1111llIIIl1lII1lIlI);
            }

            ll1111Il1l1l1lII111.warn("Облако: отказ {} — {}", var14.IlI11I1111I(), var14.l1lI1IIlI1lI1l11I11IlII111());
            break;
         case 131:
            this.II1Il11l111II11IIl(I111IIll11l.I1lIIII1III1lIlIl1l(var3));
            break;
         case 132:
            this.Animation(I111IIll11l.MojangApi(var3));
            break;
         case 133:
         case 134:
            this.l1I1IlllIlI(I111IIll11l.I1lIIII1III1lIlIl1l(var3));
            break;
         case 135:
            this.IllI1l1l1(I111IIll11l.Animation(var3));
            break;
         case 136:
            this.II1Il11l111II11IIl(I111IIll11l.Ill111IlI11l(var3));
            break;
         case 137:
         case 138:
         case 139:
         case 140:
         case 141:
         case 142:
         case 143:
         case 149:
         case 150:
         case 151:
         case 152:
         case 153:
         case 154:
         case 155:
         case 156:
         case 157:
         case 158:
         case 159:
         case 163:
         default:
            ll1111Il1l1l1lII111.debug("Облако: кадр 0x{} не обрабатывается", Integer.toHexString(var2));
            break;
         case 144:
            I111IIll11l.IIIlll111l111 var13 = I111IIll11l.I1l11IIlIIIll1l1lI1II(var3);
            I1lIl1lIIl1l111lllIlIIlIIlI1 var19 = this.Rotation.I1lIl1lIIl1l111lllIlIIlIIlI1(var13.uid());
            if (var19 != null) {
               var19.II1Il11l111II11IIl(var13);
            }
            break;
         case 145:
            I111IIll11l.I1l11IIlIIIll1l1lI1II var12 = I111IIll11l.I1I1lI111lII1(var3);
            I1lIl1lIIl1l111lllIlIIlIIlI1 var18 = this.Rotation.I1lIl1lIIl1l111lllIlIIlIIlI1(var12.uid());
            if (var18 != null) {
               var18.II1Il11l111II11IIl(var12);
            }
            break;
         case 146:
            I111IIll11l.I1lIIII1III1lIlIl1l var11 = I111IIll11l.lIll1Il1lll111l11l1I1llllI(var3);
            I1lIl1lIIl1l111lllIlIIlIIlI1 var17 = this.Rotation.I1lIl1lIIl1l111lllIlIIlIIlI1(var11.uid());
            if (var17 != null) {
               var17.II1Il11l111II11IIl(var11);
            }
            break;
         case 147:
            I111IIll11l.MojangApi var10 = I111IIll11l.lIIIlI1III1(var3);
            I1lIl1lIIl1l111lllIlIIlIIlI1 var16 = this.Rotation.I1lIl1lIIl1l111lllIlIIlIIlI1(var10.uid());
            if (var16 != null) {
               var16.II1Il11l111II11IIl(var10);
            }
            break;
         case 148:
            I111IIll11l.l1lll11l1l var9 = I111IIll11l.IIl1IlII1III1IIl1IIl(var3);
            this.Rotation.II1Il11l111II11IIl(var9.uid(), var9.CosmeticsCatalog(), var9.llI1I11I1I1l11Il1I111I1lllIII1());
            I1lIl1lIIl1l111lllIlIIlIIlI1 var15 = this.Rotation.I1lIl1lIIl1l111lllIlIIlIIlI1(var9.uid());
            if (var15 != null) {
               var15.IllI1l1l1(var9);
            }

            GC.execute(() -> this.II1Il11l111II11IIl(var9));
            break;
         case 160:
            I111IIll11l.l1I1IlllIlI var8 = I111IIll11l.l11II1IIl1IIlIll1IIl(var3);
            GC.execute(() -> {
               this.Rotation.l1I1IlllIlI(var8);
               EventManager.call(new I1IlII1l1l1lll(var8, var8.uid() == this.l1l1IIIIlI11llI));
            });
            break;
         case 161:
            I111IIll11l.l11II1IIl1IIlIll1IIl var7 = I111IIll11l.IIIlll111l111(var3);
            GC.execute(() -> EventManager.call(new ll1lI11I11l1Il1II(var7, var7.uid() == this.l1l1IIIIlI11llI)));
            break;
         case 162:
            long var6 = I111IIll11l.l1I1IIl111Il1l1l(var3);
            GC.execute(() -> this.Rotation.IIlIlll11I1III1IIlIl111111ll(var6));
            break;
         case 164:
            I111IIll11l.IIl1IlII1III1IIl1IIl var4 = I111IIll11l.l1lll11l1l(var3);
            I1lIl1lIIl1l111lllIlIIlIIlI1 var5 = this.Rotation.I1lIl1lIIl1l111lllIlIIlIIlI1(var4.uid());
            if (var5 != null) {
               var5.l1lll11l1l(var4.I1l1I1II1ll1ll1111());
            }
      }
   }

   public long llIll1lIlIIlIlII() {
      return this.l1l1IIIIlI11llI;
   }

   public static long accountUid() {
      org.zenith.II1Il11l111II11IIl var0 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
      if (var0 != null && var0.lI11II1lI11llI1I1lIIl() != null) {
         String var1 = var0.lI11II1lI11llI1I1lIIl().I1Il11IlI();
         if (var1 != null && !var1.isBlank()) {
            try {
               return Long.parseLong(var1.trim());
            } catch (NumberFormatException var3) {
               return 0L;
            }
         } else {
            return 0L;
         }
      } else {
         return 0L;
      }
   }

   private void I1II1Il1I1ll11Il1I1llI11(String var1) {
      lI11II1lI11llI1I1lIIl.invalidate();
      IllI1I1IIIllllI.lIIII11II();
      this.Globals++;
      if (this.Globals >= 6) {
         this.autoReconnect = false;
         this.IIIIIIlIll1I1II1lIlI = 0L;
         this.Rotation.lllI1l1lllIl1l1("узел не пускает: " + var1 + " — нажми «Переподключиться»");
         this.II1Il11l111II11IIl(II1Il11I11lIlII1I1l11lIlIIl1l.II1Il11l111II11IIl.IIlllIlIIlIIIlllll1llII1III11I);
         ll1111Il1l1l1lII111.warn("Облако: {} отказов во входе подряд, автоповтор выключен", this.Globals);
      } else {
         long var2 = I1IlIlIlllI1III1l1l1I1l1IlI111[Math.min(this.Globals, I1IlIlIlllI1III1l1l1I1l1IlI111.length) - 1];
         this.IIIIIIlIll1I1II1lIlI = var2;
         this.Rotation.lllI1l1lllIl1l1("узел не пустил: " + var1 + " — повтор через " + var2 / 60000L + " мин");
         ll1111Il1l1l1lII111.info("Облако: отказ во входе #{}, повтор через {} мин", this.Globals, var2 / 60000L);
      }
   }

   public void II1Il11l111II11IIl(CloudManager.l1I1IlllIlI var1) {
      this.lIlIIlI1IlllI11 = var1;
   }

   public void II1Il11l111II11IIl(double var1, double var3, double var5, float var7, float var8) {
      this.II1Il11l111II11IIl(I111IIll11l.l1I1IlllIlI(var1, var3, var5, var7, var8), 1);
   }

   public boolean II1Il11l111II11IIl(int var1, String var2) {
      String var3 = var2.strip();
      if (var3.isEmpty() || var3.length() > 32) {
         return false;
      }

      if (this.I1111lII1IIl1Il1I1lIIIlI11llI.isFull()) {
         return false;
      }

      if (var1 == 0) {
         if (this.I1111lII1IIl1Il1I1lIIIlI11llI.l1l1I1I1II1Il1l1lI(var3)) {
            return false;
         }

         this.I1111lII1IIl1Il1I1lIIIlI11llI.add(var3);
         this.I1111lII1IIl1Il1I1lIIIlI11llI.save();
         return true;
      } else {
         if (!this.RenderScreenEvent()) {
            return false;
         }

         this.II1Il11l111II11IIl(I111IIll11l.IllI1l1l1(var1, var3), 0);
         return true;
      }
   }

   public boolean l1I1IlllIlI(int var1, String var2) {
      String var3 = var2.strip();
      if (var3.isEmpty()) {
         return false;
      }

      if (!this.RenderScreenEvent()) {
         return false;
      }

      if (var3.length() > 256) {
         var3 = var3.substring(0, 256);
      }

      this.II1Il11l111II11IIl(I111IIll11l.l1lll11l1l(var1, var3), 0);
      return true;
   }

   @Override
   public void Il11I1lI1llll1I1111ll(String var1) {
      this.II1Il11l111II11IIl(I111IIll11l.CosmeticsConfig(var1), 0);
   }

   public static void IIIl1lIl1I1111llIlI1IIlIlI(String var0) {
      org.zenith.II1Il11l111II11IIl var1 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
      Il1II1lIlll11II1111II1 var2 = var1 == null ? null : var1.CaptchaLogger();
      if (var2 != null) {
         var2.II1Il11l111II11IIl("0", Text.literal(" " + var0));
      }
   }

   private void II1Il11l111II11IIl(I1lll11Il1l1lIllIll var1, ByteBuffer var2) {
      if (var1 == this.lIlll11l11l1l11lll111I1IllI) {
         PacketByteBuf var3 = I111IIll11l.II1Il11l111II11IIl(var2);
         if (var3.isReadable()) {
            short var4 = var3.readUnsignedByte();
            if ((var4 & 128) != 0 && (var4 & -129) >= 16) {
               try {
                  this.II1Il11l111II11IIl(var1, var4, var3);
               } catch (RuntimeException var7) {
                  ll1111Il1l1l1lII111.debug("Облако: битый кадр 0x{} пропущен: {}", Integer.toHexString(var4), I1lll11Il1l1lIllIll.l1lll11l1l(var7));
               }
            } else {
               synchronized (this.I111lIlIllIl11Il11l) {
                  if (var1 == this.lIlll11l11l1l11lll111I1IllI) {
                     this.l1I1IlllIlI(var1, var4, var3);
                  }
               }
            }
         }
      }
   }

   public String CosmeticsCatalog() {
      return GC.getSession() == null ? "" : GC.getSession().getUsername();
   }

   public CloudManager(Path var1, IlllIlllllllIIlI1lI11I11lIll var2) {
      this.I1l1I1IIIIl111I1Ill1ll1lI111I = var1.resolve("nexus-cloud.json");
      this.I1111lII1IIl1Il1I1lIIIlI11llI = var2;
      this.IIlI1lI1lI1Il1l111lIl111IIlll = new FriendPreferences(var1);
      this.l1I11III1lllIII1l = new CloudSocial(this, var1);
      this.load();
      var2.II1Il11l111II11IIl(this);
      EventManager.register(this);
      NetRegionManager.l1I1IlllIlI(() -> GC.execute(() -> {
         if (!this.Rotation.RenderScreenEvent()) {
            this.IlIl11llIl1l11l111IIlllllI = null;
            this.IIlI11l1lll1l1II1 = 0;
            if (this.lIlll11l11l1l11lll111I1IllI == null) {
               this.url = this.lIll1l111l1l11II11I1II11II1();
            }
         }
      }));
   }

   public static final class II1Il11l111II11IIl {
      private final Object IIIll1lIIllllIl11I1lllI1I1l;
      private final long Il1Il1lIIl11I1lIlIlI1llll;
      private final String l1l11lll1IIIlll11I1IIlI;
      private static final int __avt = 23070;

      public Object lI1llIl1lllIl111Il11l() {
         return this.IIIll1lIIllllIl11I1lllI1I1l;
      }

      private II1Il11l111II11IIl(Object var1, long var2, String var4) {
         this.IIIll1lIIllllIl11I1lllI1I1l = var1;
         this.Il1Il1lIIl11I1lIlIlI1llll = var2;
         this.l1l11lll1IIIlll11I1IIlI = var4;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.IIIll1lIIllllIl11I1lllI1I1l, this.Il1Il1lIIl11I1lIlIlI1llll, this.l1l11lll1IIIlll11I1IIlI);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public long uid() {
         return this.Il1Il1lIIl11I1lIlIlI1llll;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "source=" + this.IIIll1lIIllllIl11I1lllI1I1l + ", " + "uid=" + this.Il1Il1lIIl11I1lIlIlI1llll + ", " + "value=" + this.l1l11lll1IIIlll11I1IIlI + "]";
      }

      public String value() {
         return this.l1l11lll1IIIlll11I1IIlI;
      }
   }

   public interface l1I1IlllIlI {
      void onVoice(I111IIll11l.lIIIlI1III1 var1);
   }
}
