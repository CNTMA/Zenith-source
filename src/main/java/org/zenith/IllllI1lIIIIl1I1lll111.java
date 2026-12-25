package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.item.ItemStack;

public class IllllI1lIIIIl1I1lll111 {
   private static final String lllI1IIII11IlII111I1l1lI1l = "HolyWorld";
   private final String lIIll11Il1ll1;
   private final File file;
   private String I1III1llIIlII11;
   private List<IIIlIIllI1I1lI111I11lIl1lIIl> lIl1lllI1l1I1IllI1 = new ArrayList<>();
   private static final int __avt = 23070;

   @Generated
   public File getFile() {
      return this.file;
   }

   public List<ItemStack> Ill11IlI1IIlllllI1llI11() {
      ArrayList var1 = new ArrayList();

      for (IIIlIIllI1I1lI111I11lIl1lIIl var3 : this.lIl1lllI1l1I1IllI1) {
         var1.add(var3.l1lI1I111Ill());
      }

      return var1;
   }

   public void ll1111II11lIlIlI1l1ll1l11II1(JsonObject var1) {
   }

   @Generated
   public List<IIIlIIllI1I1lI111I11lIl1lIIl> IIll11IIl11l11IlllIlIIl1Il1() {
      return this.lIl1lllI1l1I1IllI1;
   }

   public JsonObject save() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      JsonObject var1 = new JsonObject();
      var1.addProperty("name", this.lIIll11Il1ll1);
      var1.addProperty("server", this.I1III1llIIlII11);
      JsonArray var2 = new JsonArray();

      for (IIIlIIllI1I1lI111I11lIl1lIIl var4 : this.lIl1lllI1l1I1IllI1) {
         var2.add(var4.save());
      }

      var1.add("items", var2);
      return var1;
   }

   @Generated
   public String getName() {
      return this.lIIll11Il1ll1;
   }

   public IllllI1lIIIIl1I1lll111(String var1) {
      this(var1, "HolyWorld", new File(I1IIIIl1lIIlI1Il1lIl1lIII1lI.I1IlIIl1llI1lII1l1II1III11, var1 + "." + "Zenith".toLowerCase()));
   }

   @Generated
   public String IllIl11lIIll1111111II1l11l1I() {
      return this.I1III1llIIlII11;
   }

   private static String CloudAvatarApi(String var0, String var1) {
      String var2 = ll1111II11lIlIlI1l1ll1l11II1(var1).replaceAll("[^\\p{L}\\p{N}._-]", "_");
      return var2 + "_" + var0;
   }

   private static String ll1111II11lIlIlI1l1ll1l11II1(String var0) {
      return var0 != null && !var0.isBlank() ? var0 : "HolyWorld";
   }

   public boolean lI1llIl1lllIl111Il11l(String var1) {
      return this.I1III1llIIlII11.equals(ll1111II11lIlIlI1l1ll1l11II1(var1));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public IllllI1lIIIIl1I1lll111(String var1, String var2) {
      this(var1, var2, new File(I1IIIIl1lIIlI1Il1lIl1lIII1lI.I1IlIIl1llI1lII1l1II1III11, CloudAvatarApi(var1, var2) + "." + "Zenith".toLowerCase()));
   }

   @Generated
   public void Il1ll1Il1I1IlII1(String var1) {
      this.I1III1llIIlII11 = var1;
   }

   public void load(JsonObject var1) {
      if (__avt == 23070) {
         this.lIl1lllI1l1I1IllI1.clear();
         if (var1.has("server")) {
            this.I1III1llIIlII11 = ll1111II11lIlIlI1l1ll1l11II1(var1.get("server").getAsString());
         }

         if (var1.has("items")) {
            JsonArray var2 = var1.getAsJsonArray("items");

            for (int var3 = 0; var3 < var2.size(); var3++) {
               JsonObject var4 = var2.get(var3).getAsJsonObject();
               IIIlIIllI1I1lI111I11lIl1lIIl var5 = new IIIlIIllI1I1lI111I11lIl1lIIl();
               var5.load(var4);
               this.lIl1lllI1l1I1IllI1.add(var5);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public void NbtItemFilter(List<IIIlIIllI1I1lI111I11lIl1lIIl> var1) {
      this.lIl1lllI1l1I1IllI1 = var1;
   }

   public IllllI1lIIIIl1I1lll111(String var1, String var2, File var3) {
      this.lIIll11Il1ll1 = var1;
      this.I1III1llIIlII11 = ll1111II11lIlIlI1l1ll1l11II1(var2);
      this.file = var3;
      if (!var3.exists()) {
         try {
            var3.createNewFile();
         } catch (IOException var5) {
            var5.printStackTrace();
         }
      }
   }
}
