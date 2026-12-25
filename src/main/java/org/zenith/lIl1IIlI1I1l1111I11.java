package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class lIl1IIlI1I1l1111I11 {
   public static final int III111lIIlIlll1111lII1 = 6;
   private static final String l1I11IIlI1111111lIll11I = "/assets/zenith/aimpipe/aim_motion_library.json";
   private static final Path Illll1I1I1l11I1l111lIII = Path.of("aim_motion_library.json");
   private static final Path[] llI1lI11II1IIlll = new Path[]{
      Path.of("..", "scripts", "out", "aim_motion_library_6t.json"),
      Path.of("scripts", "out", "aim_motion_library_6t.json"),
      Path.of("..", "scripts", "test", "aimpipe", "out", "aim_motion_library.json"),
      Path.of("scripts", "test", "aimpipe", "out", "aim_motion_library.json")
   };
   private final List<lIl1IIlI1I1l1111I11.II1Il11l111II11IIl> IIl11llII11I1lIIlIIlI1;
   private static final int __avt = __aetherealVaultGate();

   private static lIl1IIlI1I1l1111I11 I1llIl1I1llIlIl() {
      try (InputStream var0 = lIl1IIlI1I1l1111I11.class.getResourceAsStream("/assets/zenith/aimpipe/aim_motion_library.json")) {
         if (var0 == null) {
            return null;
         }

         String var1 = new String(var0.readAllBytes(), StandardCharsets.UTF_8);
         return UserSearchApi(var1, "/assets/zenith/aimpipe/aim_motion_library.json");
      } catch (Throwable var5) {
         System.err.println("[AimMotionLibrary] failed to load /assets/zenith/aimpipe/aim_motion_library.json: " + var5);
         return null;
      }
   }

   private static lIl1IIlI1I1l1111I11 UserSearchApi(String var0, String var1) {
      JsonObject var2 = JsonParser.parseString(var0).getAsJsonObject();
      int var3 = var2.get("format_version").getAsInt();
      if (var3 != 1) {
         throw new IllegalStateException("unsupported motion-library format_version " + var3);
      }

      JsonElement var4 = var2.get("source_gcd");
      if (var4 != null && !var4.isJsonNull()) {
         float var5 = var4.getAsFloat();
         if (Float.isFinite(var5) && !(var5 <= 0.0F)) {
            JsonArray var6 = var2.getAsJsonArray("primitives");
            ArrayList var7 = new ArrayList(var6.size());

            for (JsonElement var9 : var6) {
               JsonObject var10 = var9.getAsJsonObject();
               int var11 = var10.get("length").getAsInt();
               if (var11 >= 1 && var11 <= 6) {
                  JsonArray var12 = var10.getAsJsonArray("commands");
                  if (var12.size() != var11) {
                     throw new IllegalStateException("primitive length does not match command count");
                  }

                  int[] var13 = new int[var11];
                  int[] var14 = new int[var11];
                  int var15 = 0;
                  int var16 = 0;

                  for (int var17 = 0; var17 < var11; var17++) {
                     JsonArray var18 = var12.get(var17).getAsJsonArray();
                     if (var18.size() != 2) {
                        throw new IllegalStateException("primitive command must contain yaw and pitch");
                     }

                     var13[var17] = var18.get(0).getAsInt();
                     var14[var17] = var18.get(1).getAsInt();
                     if (var13[var17] == 0 && var14[var17] == 0) {
                        throw new IllegalStateException("primitive contains an internal joint-zero command");
                     }

                     var15 += var13[var17];
                     var16 += var14[var17];
                  }

                  int var20 = var10.get("sum_yaw").getAsInt();
                  int var21 = var10.get("sum_pitch").getAsInt();
                  if (var15 == var20 && var16 == var21) {
                     var7.add(new lIl1IIlI1I1l1111I11.II1Il11l111II11IIl(var13, var14, var20, var21));
                     continue;
                  }

                  throw new IllegalStateException("primitive sum does not match commands");
               }

               throw new IllegalStateException("primitive length outside 1..6: " + var11);
            }

            if (var7.isEmpty()) {
               throw new IllegalStateException("motion library contains no primitives");
            }

            if (var2.has("count") && var2.get("count").getAsInt() != var7.size()) {
               throw new IllegalStateException("motion-library count does not match primitive array");
            }

            lIl1IIlI1I1l1111I11 var19 = new lIl1IIlI1I1l1111I11(var7);
            System.out.println("[AimMotionLibrary] loaded " + var1 + " (primitives=" + var7.size() + ", maxTicks=6)");
            return var19;
         } else {
            throw new IllegalStateException("motion-library source_gcd must be finite and positive");
         }
      } else {
         throw new IllegalStateException("motion library must declare one source_gcd");
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static lIl1IIlI1I1l1111I11 NbtItemFilter(Path var0) {
      try {
         if (!Files.isRegularFile(var0)) {
            return null;
         }

         String var1 = Files.readString(var0, StandardCharsets.UTF_8);
         return UserSearchApi(var1, var0.toAbsolutePath().toString());
      } catch (Throwable var2) {
         System.err.println("[AimMotionLibrary] failed to load " + var0 + ": " + var2);
         return null;
      }
   }

   public List<lIl1IIlI1I1l1111I11.II1Il11l111II11IIl> I1I11IIlll11lIl1ll1ll1IllII1() {
      if (__avt == 23070) {
         return this.IIl11llII11I1lIIlIIlI1;
      } else {
         throw new IllegalStateException();
      }
   }

   public static lIl1IIlI1I1l1111I11 l1IIllIIll1Il1II() {
      if (__avt == 23070) {
         lIl1IIlI1I1l1111I11 var0 = NbtItemFilter(Illll1I1I1l11I1l111lIII);
         if (var0 != null) {
            return var0;
         }

         for (Path var4 : llI1lI11II1IIlll) {
            var0 = NbtItemFilter(var4);
            if (var0 != null) {
               return var0;
            }
         }

         return I1llIl1I1llIlIl();
      } else {
         throw new IllegalStateException();
      }
   }

   private lIl1IIlI1I1l1111I11(List<lIl1IIlI1I1l1111I11.II1Il11l111II11IIl> var1) {
      this.IIl11llII11I1lIIlIIlI1 = List.copyOf(var1);
   }

   public static final class II1Il11l111II11IIl {
      private final int[] l1ll1l1111IIlllllIlIlll11lI;
      private final int[] llIlIII1lIlIIlIIIl11;
      private final int ll11lIl1IlIl1lI1;
      private final int ll1llI11I11I;
      private static final int __avt = 23070;

      public int l1I11l11IIlIII1l1lI1lIl1I1l1I() {
         return this.ll1llI11I11I;
      }

      public int I1I1l1ll1l1II1l11llI1ll11l() {
         return this.ll11lIl1IlIl1lI1;
      }

      public int I1lIl1lIIl1l111lllIlIIlIIlI1(int var1) {
         if (__avt == 23070) {
            return this.l1ll1l1111IIlllllIlIlll11lI[var1];
         } else {
            throw new IllegalStateException();
         }
      }

      public int I111IIll11l(int var1) {
         return this.llIlIII1lIlIIlIIIl11[var1];
      }

      public int length() {
         if (__avt == 23070) {
            return this.l1ll1l1111IIlllllIlIlll11lI.length;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private II1Il11l111II11IIl(int[] var1, int[] var2, int var3, int var4) {
         this.l1ll1l1111IIlllllIlIlll11lI = var1;
         this.llIlIII1lIlIIlIIIl11 = var2;
         this.ll11lIl1IlIl1lI1 = var3;
         this.ll1llI11I11I = var4;
      }
   }
}
