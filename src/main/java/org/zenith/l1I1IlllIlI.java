package org.zenith;

import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import lombok.Generated;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.Session;

public final class l1I1IlllIlI extends I1lllIIlIlll<l1lll11l1l> {
   private static final String I1I1lI1Illl1I1Il = "zenith-accounts-v1";
   private Session EmoteManager;
   private int I1lIl1II11ll111l1lI1Il = -1;
   private String status = "";
   private static final int __avt = 23070;

   @Generated
   public String getStatus() {
      return this.status;
   }

   private void II1Il11l111II11IIl(Session var1) {
      MinecraftClient.getInstance().session = var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void II1Il11l111II11IIl(l1lll11l1l var1) {
      if (var1 != null && var1.getName() != null && !var1.getName().isBlank()) {
         for (l1lll11l1l var3 : this.items) {
            if (var3.getName().equalsIgnoreCase(var1.getName()) && var3.I1lIl1II11ll111l1lI1Il() == var1.I1lIl1II11ll111l1lI1Il()) {
               if (var1.EmoteManager()) {
                  var3.I1I1lI111lII1(var1.lIIl1llIlI1I11Il1I1Illll());
                  var3.lIll1Il1lll111l11l1I1llllI(var1.CancellableEvent());
                  var3.lIIIlI1III1(var1.IIIlI11l111Il1ll1I1l1I1lllll());
                  this.save();
               }

               return;
            }
         }

         this.add(var1);
         this.save();
      }
   }

   public Session II1IIlI11I1IlIllIIIIII111lll1I() {
      if (__avt == 23070) {
         if (this.EmoteManager == null) {
            this.EmoteManager = MinecraftClient.getInstance().getSession();
         }

         return this.EmoteManager;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public int lI1lIIlIIll1() {
      return this.I1lIl1II11ll111l1lI1Il;
   }

   public void l1lll11l1l(String var1) {
      this.status = var1 == null ? "" : var1;
   }

   public int size() {
      return this.items.size();
   }

   public l1I1IlllIlI() {
      super("accounts.json", "zenith-accounts-v1", (new TypeToken<List<l1lll11l1l>>() {
         private static final int __avt = 0;

         private static int __aetherealVaultGate() {
            return 0;
         }
      }).getType(), CopyOnWriteArrayList::new);
      this.items = new CopyOnWriteArrayList<>(this.items);
   }

   public static String rootMessage(Throwable var0) {
      Throwable var1 = var0;

      while (var1 != null && var1.getCause() != null) {
         var1 = var1.getCause();
      }

      if (var1 == null) {
         return "unknown error";
      }

      String var2 = var1.getMessage();
      return var2 != null && !var2.isBlank() ? var2 : var1.getClass().getSimpleName();
   }

   public List<l1lll11l1l> llI1l111111I1lll1IIl11lllIIl1() {
      if (__avt == 23070) {
         return new ArrayList<>(this.items);
      } else {
         throw new IllegalStateException();
      }
   }

   public void select(int var1) {
      List var2 = this.llI1l111111I1lll1IIl11lllIIl1();
      if (var1 >= 0 && var1 < var2.size()) {
         l1lll11l1l var3 = (l1lll11l1l)var2.get(var1);
         if (!var3.EmoteManager()) {
            this.II1Il11l111II11IIl(new Session(var3.getName(), var3.I1I1lI1Illl1I1Il(), "", Optional.empty(), Optional.empty()));
            this.I1lIl1II11ll111l1lI1Il = var1;
            this.status = "Switched to " + var3.getName();
         } else if (var3.IIIlI11l111Il1ll1I1l1I1lllll() != null && !var3.IIIlI11l111Il1ll1I1l1I1lllll().isEmpty()) {
            this.status = "Refreshing " + var3.getName() + "...";
            IllI1l1l1.II1Il11l111II11IIl(var3.IIIlI11l111Il1ll1I1l1I1lllll(), var1x -> this.status = var1x)
               .whenComplete((var2x, var3x) -> MinecraftClient.getInstance().execute(() -> {
                  if (var3x == null && var2x != null) {
                     var3.setName(var2x.name());
                     var3.I1I1lI111lII1(var2x.uuid().toString());
                     var3.lIll1Il1lll111l11l1I1llllI(var2x.I1IIIlll11l1llIl1ll());
                     var3.lIIIlI1III1(var2x.lI1ll11IlIl1II1lIlll1I());
                     this.save();
                     this.II1Il11l111II11IIl(new Session(var2x.name(), var2x.uuid(), var2x.I1IIIlll11l1llIl1ll(), Optional.empty(), Optional.empty()));
                     this.I1lIl1II11ll111l1lI1Il = this.llI1l111111I1lll1IIl11lllIIl1().indexOf(var3);
                     this.status = "Switched to " + var2x.name();
                  } else {
                     this.status = "Failed to refresh: " + rootMessage(var3x);
                  }
               }));
         } else {
            this.II1Il11l111II11IIl(new Session(var3.getName(), var3.I1I1lI1Illl1I1Il(), var3.CancellableEvent(), Optional.empty(), Optional.empty()));
            this.I1lIl1II11ll111l1lI1Il = var1;
            this.status = "Switched to " + var3.getName();
         }
      }
   }

   public void IIIl1llll1lIIlI1lIlII1l1lI1III() {
      Session var1 = this.II1IIlI11I1IlIllIIIIII111lll1I();
      this.II1Il11l111II11IIl(var1);
      this.I1lIl1II11ll111l1lI1Il = -1;
      this.status = "Restored " + var1.getUsername();
   }

   public l1lll11l1l IlI11II1l1Ill1lllIl1() {
      List var1 = this.llI1l111111I1lll1IIl11lllIIl1();
      return this.I1lIl1II11ll111l1lI1Il >= 0 && this.I1lIl1II11ll111l1lI1Il < var1.size() ? (l1lll11l1l)var1.get(this.I1lIl1II11ll111l1lI1Il) : null;
   }

   public void II1Il11l111II11IIl(int var1) {
      List var2 = this.llI1l111111I1lll1IIl11lllIIl1();
      if (var1 >= 0 && var1 < var2.size()) {
         this.remove((l1lll11l1l)var2.get(var1));
         if (this.I1lIl1II11ll111l1lI1Il == var1) {
            this.I1lIl1II11ll111l1lI1Il = -1;
         } else if (this.I1lIl1II11ll111l1lI1Il > var1) {
            this.I1lIl1II11ll111l1lI1Il--;
         }

         this.save();
      }
   }
}
