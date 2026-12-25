package org.zenith;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import lombok.Generated;

public class I1IIIIl1lIIlI1Il1lIl1lIII1lI {
   public static final File I1IlIIl1llI1lII1l1II1III11 = new File(II1Il11l111II11IIl.lIIl11l111lIIl1ll, "kits");
   private final String lIl11lIllI = "kit";
   private final List<IllllI1lIIIIl1I1lll111> l1ll1IIlIll111II1II1lII1lIl1 = new ArrayList<>();
   private static final int __avt = __aetherealVaultGate();

   public IllllI1lIIIIl1I1lll111 I1l11l1lI1l1I(String var1) {
      if (__avt == 23070) {
         if (var1 == null) {
            return null;
         }

         File var2 = new File(I1IlIIl1llI1lII1l1II1III11, var1 + "." + "Zenith".toLowerCase());
         return !var2.exists() ? null : this.II1Il11l111II11IIl(var2);
      } else {
         throw new IllegalStateException();
      }
   }

   public I1IIIIl1lIIlI1Il1lIl1lIII1lI() {
      I1IlIIl1llI1lII1l1II1III11.mkdirs();
      this.l111ll11I1I1I();
   }

   public boolean l1I1IlllIlI(IllllI1lIIIIl1I1lll111 var1) {
      if (var1 == null) {
         return false;
      } else {
         File var2 = var1.getFile();
         if (var2.exists() && var2.delete()) {
            this.l1ll1IIlIll111II1II1lII1lIl1.remove(var1);
            return true;
         } else {
            return false;
         }
      }
   }

   public boolean lIl1lIll1IllIllllIl(String var1) {
      if (var1 == null) {
         return false;
      }

      IllllI1lIIIIl1I1lll111 var2;
      if ((var2 = this.I1I1l111lI(var1)) != null) {
         File var3 = var2.getFile();
         if (var3.exists() && var3.delete()) {
            this.l1ll1IIlIll111II1II1lII1lIl1.remove(var2);
            return true;
         }
      }

      return false;
   }

   public IllllI1lIIIIl1I1lll111 l1I1lI1I11(String var1, String var2) {
      return var1 == null
         ? null
         : this.l1ll1IIlIll111II1II1lII1lIl1
            .stream()
            .filter(var2x -> var2x.getName().equals(var1) && var2x.lI1llIl1lllIl111Il11l(var2))
            .findFirst()
            .orElse(null);
   }

   public boolean II1Il11l111II11IIl(IllllI1lIIIIl1I1lll111 var1) {
      try {
         if (var1 == null) {
            return false;
         }

         String var2 = new GsonBuilder().setPrettyPrinting().create().toJson(var1.save());
         var2 = Base64.getEncoder().encodeToString(llIlIl1lllI1III1I.I1lIIII1III1lIlIl1l(var2.getBytes(), "kit"));

         try {
            FileWriter var3 = new FileWriter(var1.getFile());
            var3.write(var2);
            var3.close();
            return true;
         } catch (IOException var4) {
            return false;
         }
      } catch (Exception var5) {
         return false;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public List<String> II1llIl1I1Il1lII1I11() {
      ArrayList var1 = new ArrayList();

      for (IllllI1lIIIIl1I1lll111 var3 : this.l1ll1IIlIll111II1II1lII1lIl1) {
         if (!var1.contains(var3.getName())) {
            var1.add(var3.getName());
         }
      }

      return var1;
   }

   public List<IllllI1lIIIIl1I1lll111> I1I1lIllIllll11(String var1) {
      return this.l1ll1IIlIll111II1II1lII1lIl1.stream().filter(var1x -> var1x.lI1llIl1lllIl111Il11l(var1)).toList();
   }

   public IllllI1lIIIIl1I1lll111 II1Il11l111II11IIl(String var1, List<IIIlIIllI1I1lI111I11lIl1lIIl> var2, String var3) {
      IllllI1lIIIIl1I1lll111 var4 = new IllllI1lIIIIl1I1lll111(var1, var3);
      var4.NbtItemFilter(var2);
      if (this.II1Il11l111II11IIl(var4)) {
         this.l1ll1IIlIll111II1II1lII1lIl1.add(var4);
         return var4;
      } else {
         return null;
      }
   }

   public IllllI1lIIIIl1I1lll111 IllI1l1l1(String var1, List<IIIlIIllI1I1lI111I11lIl1lIIl> var2) {
      IllllI1lIIIIl1I1lll111 var3 = new IllllI1lIIIIl1I1lll111(var1);
      var3.NbtItemFilter(var2);
      if (this.II1Il11l111II11IIl(var3)) {
         this.l1ll1IIlIll111II1II1lII1lIl1.add(var3);
         return var3;
      } else {
         return null;
      }
   }

   public void l111ll11I1I1I() {
      if (__avt == 23070) {
         this.l1ll1IIlIll111II1II1lII1lIl1.clear();
         File[] var1 = I1IlIIl1llI1lII1l1II1III11.listFiles();
         if (var1 != null) {
            for (File var5 : var1) {
               if (var5.getName().endsWith("." + "Zenith".toLowerCase())) {
                  IllllI1lIIIIl1I1lll111 var6 = this.II1Il11l111II11IIl(var5);
                  if (var6 != null) {
                     this.l1ll1IIlIll111II1II1lII1lIl1.add(var6);
                  }
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private IllllI1lIIIIl1I1lll111 II1Il11l111II11IIl(File var1) {
      if (var1 != null && var1.exists()) {
         try (BufferedReader var2 = new BufferedReader(new FileReader(var1))) {
            JsonParser var3 = new JsonParser();
            String var4 = var2.readLine();
            byte[] var5 = Base64.getDecoder().decode(var4);
            byte[] var6 = llIlIl1lllI1III1I.MojangApi(var5, "kit");
            String var7 = new String(var6, StandardCharsets.UTF_8);
            JsonObject var8 = (JsonObject)var3.parse(var7);
            String var9 = var1.getName().replace("." + "Zenith".toLowerCase(), "");
            String var10 = var8.has("name") ? var8.get("name").getAsString() : var9;
            String var11 = var8.has("server") ? var8.get("server").getAsString() : "HolyWorld";
            IllllI1lIIIIl1I1lll111 var12 = new IllllI1lIIIIl1I1lll111(var10, var11, var1);
            var12.load(var8);
            return var12;
         } catch (Exception var16) {
            var16.printStackTrace();
            return null;
         }
      } else {
         return null;
      }
   }

   @Generated
   public List<IllllI1lIIIIl1I1lll111> lIlll111lIlll1l1l111lI1lI1() {
      return this.l1ll1IIlIll111II1II1lII1lIl1;
   }

   public IllllI1lIIIIl1I1lll111 I1I1l111lI(String var1) {
      return var1 == null ? null : this.l1ll1IIlIll111II1II1lII1lIl1.stream().filter(var1x -> var1x.getName().equals(var1)).findFirst().orElse(null);
   }

   @Generated
   public String l1I11IIIl11lIIllI1II1lI1I1() {
      return "kit";
   }
}
