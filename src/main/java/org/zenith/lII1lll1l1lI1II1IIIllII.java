package org.zenith;

import com.google.gson.reflect.TypeToken;
import io.netty.handler.proxy.ProxyHandler;
import io.netty.handler.proxy.Socks4ProxyHandler;
import io.netty.handler.proxy.Socks5ProxyHandler;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import lombok.Generated;

public final class lII1lll1l1lI1II1IIIllII extends I1lllIIlIlll<l1Illl1lllllll1l1l1l1IlI11l1> {
   private volatile int I1lIl1II11ll111l1lI1Il = -1;
   private final lllIIlI1l1II11I1lII1 IllIll1II1IIll1l1IlII1 = new lllIIlI1l1II11I1lII1();
   private static final int __avt = 23070;

   private lllIIlI1l1II11I1lII1 isEnabled() {
      return null;
   }

   @Generated
   public lllIIlI1l1II11I1lII1 l11II11I1111I1l1IllII1l() {
      return this.IllIll1II1IIll1l1IlII1;
   }

   public void disable() {
      this.I1lIl1II11ll111l1lI1Il = -1;
   }

   public void II1Il11l111II11IIl(l1Illl1lllllll1l1l1l1IlI11l1 var1) {
      if (var1 != null && var1.isValid()) {
         this.add(var1);
         this.save();
      }
   }

   public int size() {
      if (__avt == 23070) {
         return this.items.size();
      } else {
         throw new IllegalStateException();
      }
   }

   public l1Illl1lllllll1l1l1l1IlI11l1 lI11Il1IIllII11IIl111lIllII() {
      List var1 = this.lIIlIllIl11ll();
      if (this.I1lIl1II11ll111l1lI1Il >= 0 && this.I1lIl1II11ll111l1lI1Il < var1.size()) {
         l1Illl1lllllll1l1l1l1IlI11l1 var2 = (l1Illl1lllllll1l1l1l1IlI11l1)var1.get(this.I1lIl1II11ll111l1lI1Il);
         return var2 != null && var2.isValid() ? var2 : null;
      } else {
         return null;
      }
   }

   public boolean isEnabled_R1() {
      return this.lI11Il1IIllII11IIl111lIllII() != null;
   }

   public void l1I1lI1I11(int var1) {
      List var2 = this.lIIlIllIl11ll();
      if (var1 >= 0 && var1 < var2.size()) {
         this.remove((l1Illl1lllllll1l1l1l1IlI11l1)var2.get(var1));
         if (this.I1lIl1II11ll111l1lI1Il == var1) {
            this.I1lIl1II11ll111l1lI1Il = -1;
         } else if (this.I1lIl1II11ll111l1lI1Il > var1) {
            this.I1lIl1II11ll111l1lI1Il--;
         }

         this.save();
      }
   }

   @Generated
   public int lI1lIIlIIll1() {
      return this.I1lIl1II11ll111l1lI1Il;
   }

   public List<l1Illl1lllllll1l1l1l1IlI11l1> lIIlIllIl11ll() {
      if (__avt == 23070) {
         return new ArrayList<>(this.items);
      } else {
         throw new IllegalStateException();
      }
   }

   public ProxyHandler createHandler() {
      l1Illl1lllllll1l1l1l1IlI11l1 var1 = this.lI11Il1IIllII11IIl111lIllII();
      if (var1 == null) {
         return null;
      } else {
         InetSocketAddress var2 = new InetSocketAddress(var1.I11I1II1llI1l(), var1.l1lIIII1IIIIl1lI1I1II1l1l11II1());
         boolean var3 = var1.IlIlI1lIl11I1IlII1Il11lII1l();
         String var4 = var1.III11llI111I() == null ? "" : var1.III11llI111I();
         if (var1.llllII11IllIIl1IIllIIl1I() == l1Illl1lllllll1l1l1l1IlI11l1.II1Il11l111II11IIl.lIlIIIlIIllIIll11I) {
            return var3 ? new Socks4ProxyHandler(var2, var1.getUsername()) : new Socks4ProxyHandler(var2);
         } else {
            return var3 ? new Socks5ProxyHandler(var2, var1.getUsername(), var4) : new Socks5ProxyHandler(var2);
         }
      }
   }

   public void select(int var1) {
      this.I1lIl1II11ll111l1lI1Il = var1 == this.I1lIl1II11ll111l1lI1Il ? -1 : var1;
   }

   public lII1lll1l1lI1II1IIIllII() {
      super("proxies.json", "", (new TypeToken<List<l1Illl1lllllll1l1l1l1IlI11l1>>() {
         private static final int __avt = 0;

         private static int __aetherealVaultGate() {
            return 0;
         }
      }).getType(), CopyOnWriteArrayList::new);
      CopyOnWriteArrayList var1 = new CopyOnWriteArrayList<>(this.items);
      this.items = var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
