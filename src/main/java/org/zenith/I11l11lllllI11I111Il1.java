package org.zenith;

import com.mojang.authlib.GameProfile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.zenith.base.font.Font;
import org.zenith.client.modules.impl.misc.StaffExploit;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class I11l11lllllI11I111Il1 extends l1IIl1III {
   private static final Set<String> I1I11ll1I1111lII1Il1l1111I1 = Set.of(
      "helper", "ᴀдмин", "moder", "staff", "admin", "curator", "стажёр", "сотрудник", "помощник", "админ", "модер"
   );
   private static final String llIll1lI1llI = "staffexploit:";
   private static final Color lll1l1ll11ll1 = Color.Sa.I1lllIIlIlll(0.45F);
   private final Map<String, I11l11lllllI11I111Il1.l1I1IlllIlI> II1lIlIllIl = new LinkedHashMap<>();
   private final I11l11lllllI11I111Il1.II1Il11l111II11IIl l1I1I11llll1I1 = new I11l11lllllI11I111Il1.II1Il11l111II11IIl();
   private final List<l1IIl1III.II1Il11l111II11IIl> ll111IIll11Il1l1l1ll1Il1llI = new ArrayList<>();
   private final Map<String, PlayerListEntry> IIIIlI11Il1l11 = new HashMap<>();
   private long l1111lIllllIIll1I1llIIl11l1ll = 0L;
   private long IIlll1lI11lllI1lIlI1llIllI1 = 0L;
   private final Set<String> IllIlI1IllI1lll1l1lII = new HashSet<>();
   private static final int __avt = __aetherealVaultGate();

   @Override
   public void l1IIl11lI(CustomDrawContext var1) {
      if (__avt == 23070) {
         long var2 = System.currentTimeMillis();
         if (var2 - this.l1111lIllllIIll1I1llIIl11l1ll > 1000L && GC.getNetworkHandler() != null) {
            this.IlIlIl1I1II1l11Il();
            this.l1111lIllllIIll1I1llIIl11l1ll = var2;
         }

         if (var2 - this.IIlll1lI11lllI1lIlI1llIllI1 > 30000L) {
            this.IIIIlI11Il1l11.clear();
            this.IIlll1lI11lllI1lIlI1llIllI1 = var2;
         }

         this.II1lIlIllIl.values().removeIf(I11l11lllllI11I111Il1.l1I1IlllIlI::I11llI1Ill);
         this.ll111IIll11Il1l1l1ll1Il1llI.clear();
         if (this.l1I1I11llll1I1.IIIll1lIl11IlIlIll1II1l()) {
            this.ll111IIll11Il1l1l1ll1Il1llI.add(this.l1I1I11llll1I1);
         }

         this.ll111IIll11Il1l1l1ll1Il1llI.addAll(this.II1lIlIllIl.values());
         this.II1Il11l111II11IIl(var1, this.ll111IIll11Il1l1l1ll1Il1llI);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public I11l11lllllI11I111Il1(String var1, float var2, float var3, float var4, float var5, float var6, float var7, ll1lIl1II1IIl1l.II1Il11l111II11IIl var8) {
      super(var1, var2, var3, var4, var5, var6, var7, var8, "P", "Staffs");
   }

   private void l1I1IlllIlI(Set<String> var1, Set<String> var2) {
      for (StaffExploit.II1Il11l111II11IIl var4 : StaffExploit.III1l1lll.III11l1l1lIl1()) {
         String var5 = var4.name().toLowerCase(Locale.ROOT);
         if (!var2.contains(var5)) {
            String var6 = "staffexploit:" + var5;
            I11l11lllllI11I111Il1.l1I1IlllIlI var7 = this.II1lIlIllIl
               .computeIfAbsent(
                  var6,
                  var2x -> new I11l11lllllI11I111Il1.l1I1IlllIlI(
                     Text.literal(var4.badge() + " "), Text.literal(var4.name()), var2x, var4.name(), var4.IllIIIII11Il111()
                  )
               );
            var7.I11l1II11ll111II1lI = !var1.contains(var5);
            this.IllIlI1IllI1lll1l1lII.add(var6);
         }
      }
   }

   private void IlIlIl1I1II1l11Il() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (GC.getNetworkHandler() != null) {
         this.IllIlI1IllI1lll1l1lII.clear();
         HashSet var1 = new HashSet();
         HashSet var2 = new HashSet();

         for (PlayerListEntry var4 : GC.getNetworkHandler().getPlayerList()) {
            GameProfile var5 = var4.getProfile();
            Text var6 = var4.getDisplayName();
            if (var5 != null) {
               String var7 = var5.name();
               var1.add(var7.toLowerCase(Locale.ROOT));
               boolean var8 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l11IllI1I11().IIIl1l1l1lI11II(var7);
               if (var6 != null || var8) {
                  String var9 = var6 != null ? var6.getString() : var7;
                  String var10 = var9.replace(var7, "").trim();
                  if (var8 || II1lIIlIII1(var10) && var10.length() >= 2) {
                     if (var6 != null) {
                        var6 = var6.getString().contains(var7)
                           ? I1lII1l11IIIlI.II1Il11l111II11IIl(var6, var7, false)
                           : I1lII1l11IIIlI.II1Il11l111II11IIl(var6, false);
                     } else {
                        var6 = Text.of(var7);
                     }

                     Text var11 = var6;
                     this.II1lIlIllIl.computeIfAbsent(var9, var3 -> new I11l11lllllI11I111Il1.l1I1IlllIlI(var11, var3, var7));
                     this.IllIlI1IllI1lll1l1lII.add(var9);
                     var2.add(var7.toLowerCase(Locale.ROOT));
                  }
               }
            }
         }

         this.l1I1IlllIlI(var1, var2);
      }
   }

   private static boolean II1lIIlIII1(String var0) {
      String var1 = var0.toLowerCase(Locale.US);

      for (String var3 : I1I11ll1I1111lII1Il1l1111I1) {
         if (var1.contains(var3)) {
            return true;
         }
      }

      return false;
   }

   public static final class II1Il11l111II11IIl implements l1IIl1III.II1Il11l111II11IIl {
      private final Animation I11ll1111IlI111 = new Animation(150L, 0.0F, Ill111IlI11l.ClientTickEvent);
      private int IIII111llll1lll111lI11lI1III = -1;
      private int I1IllI1l1lIIII = -1;
      private String value = "";
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      boolean IIIll1lIl11IlIlIll1II1l() {
         if (__avt == 23070) {
            StaffExploit var1 = StaffExploit.III1l1lll;
            if (!var1.IlIlll111lll()) {
               return this.I11ll1111IlI111.I1IlII1l1l1lll() > 0.0F;
            }

            if (var1.l1Ill111Illllll11lIIII1lll1II() != this.IIII111llll1lll111lI11lI1III || var1.I1IIllI1l1lIII1ll() != this.I1IllI1l1lIIII) {
               this.IIII111llll1lll111lI11lI1III = var1.l1Ill111Illllll11lIIII1lll1II();
               this.I1IllI1l1lIIII = var1.I1IIllI1l1lIII1ll();
               this.value = this.IIII111llll1lll111lI11lI1III + "/" + this.I1IllI1l1lIIII;
            }

            return true;
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public void IllI1l1l1(CustomDrawContext var1, float var2, float var3, float var4) {
         StaffExploit var5 = StaffExploit.III1l1lll;
         this.I11ll1111IlI111.II1Il11l111II11IIl(var5.IlIlll111lll() ? 1.0F : 0.0F);
         var1.pushMatrix();
         l1IIl1III.l1I1IlllIlI(var1, var2, var3, var4, this.I11ll1111IlI111.I1IlII1l1l1lll());
         float var6 = II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, var2, var3, var5.getCategory().getIcon());
         II1l11Il1IIlIlIIl.l1I1IlllIlI(var1, var6, var3, var5.getName());
         II1l11Il1IIlIlIIl.II1Il11l111II11IIl(
            var1, var2, var3, var4, this.value, this.I1IllI1l1lIIII > 0 ? (float)this.IIII111llll1lll111lI11lI1III / this.I1IllI1l1lIIII : 0.0F
         );
         var1.popMatrix();
      }

      @Override
      public float width() {
         if (__avt == 23070) {
            return II1l11Il1IIlIlIIl.StoreManager(StaffExploit.III1l1lll.getName(), this.value);
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public float l11lI1111I1IIIll11llIII1() {
         return this.I11ll1111IlI111.I1IlII1l1l1lll();
      }
   }

   class l1I1IlllIlI implements l1IIl1III.II1Il11l111II11IIl {
      private final Animation I1IIllIl1llI1I1l11ll1111I111 = new Animation(150L, 0.01F, Ill111IlI11l.ClientTickEvent);
      private final Text I1IIIlIIl11IIIlIlI1lIlI11Il;
      private final Text III1lll1lll11I11l1ll1lII1lII;
      private final String l1l11IIIlI11I1l11I1;
      private final String Il1I11I1lllI1llll11Il;
      private final long l1IlIllIllIlIlI1I11l;
      private boolean I11l1II11ll111II1lI;
      private long Il1l1ll111I11lllIIl1ll = Long.MIN_VALUE;
      private String II1lI1Ill11l1l1Il1lIlI;
      private static final int __avt = 23070;

      @Override
      public void IllI1l1l1(CustomDrawContext var1, float var2, float var3, float var4) {
         Font var5 = II1l11Il1IIlIlIIl.nameFont();
         this.I1IIllIl1llI1I1l11ll1111I111
            .II1Il11l111II11IIl(I11l11lllllI11I111Il1.this.IllIlI1IllI1lll1l1lII.contains(this.l1l11IIIlI11I1l11I1) ? 1.0F : 0.0F);
         var1.pushMatrix();
         l1IIl1III.l1I1IlllIlI(var1, var2, var3, var4, this.I1IIllIl1llI1I1l11ll1111I111.I1IlII1l1l1lll());
         Identifier var6 = this.I1lI11llII1IIIllIIIl1I();
         float var7 = II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, var2, var3);
         var1.drawPlayerHeadWithRoundedShader(
            var6,
            II1l11Il1IIlIlIIl.lI1lIIlIIll1(var2),
            II1l11Il1IIlIlIIl.Il11lIIlI111Il(var3),
            10.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F),
            this.I11l1II11ll111II1lI ? I11l11lllllI11I111Il1.lll1l1ll11ll1 : Color.Sa
         );
         float var8 = var3 + (14.0F - var5.height()) / 2.0F;
         if (this.I1IIIlIIl11IIIlIlI1lIlI11Il != null) {
            var1.drawText(var5, this.I1IIIlIIl11IIIlIlI1lIlI11Il, var7, var8, Color.Sa.II11IllIIll1Ill1llIIlllIlI());
            var7 += var5.width(this.I1IIIlIIl11IIIlIlI1lIlI11Il);
         }

         int var9 = this.I11l1II11ll111II1lI
            ? II1l11Il1IIlIlIIl.style().getPrimaryColor().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI()
            : II1l11Il1IIlIlIIl.style().getTextEnable().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI();
         var1.drawText(var5, this.III1lll1lll11I11l1ll1lII1lII, var7, var8, var9);
         II1l11Il1IIlIlIIl.II1Il11l111II11IIl(var1, var2, var3, var4, this.II1l1lIlIll1l111IIlIIII1l1I());
         var1.popMatrix();
      }

      private String II1l1lIlIll1l111IIlIIII1l1I() {
         long var1 = System.currentTimeMillis() - this.l1IlIllIllIlIlI1I11l;
         long var3 = var1 / 1000L;
         if (this.II1lI1Ill11l1l1Il1lIlI == null || var3 != this.Il1l1ll111I11lllIIl1ll) {
            this.Il1l1ll111I11lllIIl1ll = var3;
            this.II1lI1Ill11l1l1Il1lIlI = String.format("%range:%02d", var1 / 60000L, var1 % 60000L / 1000L);
         }

         return this.II1lI1Ill11l1l1Il1lIlI;
      }

      private Identifier I1lI11llII1IIIllIIIl1I() {
         PlayerListEntry var1 = I11l11lllllI11I111Il1.this.IIIIlI11Il1l11.get(this.Il1I11I1lllI1llll11Il);
         if (var1 == null && Globals.GC.getNetworkHandler() != null) {
            var1 = Globals.GC
               .getNetworkHandler()
               .getPlayerList()
               .stream()
               .filter(var1x -> var1x.getProfile() != null && this.Il1I11I1lllI1llll11Il.equalsIgnoreCase(var1x.getProfile().name()))
               .findFirst()
               .orElse(null);
            if (var1 != null && var1.getSkinTextures() != null) {
               I11l11lllllI11I111Il1.this.IIIIlI11Il1l11.put(this.Il1I11I1lllI1llll11Il, var1);
            }
         }

         return var1 != null && var1.getSkinTextures() != null
            ? var1.getSkinTextures().body().texturePath()
            : DefaultSkinHelper.getSteve().body().texturePath();
      }

      l1I1IlllIlI(Text var2, String var3, String var4) {
         this(null, var2, var3, var4, System.currentTimeMillis());
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      l1I1IlllIlI(Text var2, Text var3, String var4, String var5, long var6) {
         this.I1IIIlIIl11IIIlIlI1lIlI11Il = var2;
         this.III1lll1lll11I11l1ll1lII1lII = var3;
         this.l1l11IIIlI11I1l11I1 = var4;
         this.Il1I11I1lllI1llll11Il = var5;
         this.l1IlIllIllIlIlI1I11l = var6;
      }

      boolean I11llI1Ill() {
         return this.I1IIllIl1llI1I1l11ll1111I111.I1IlII1l1l1lll() == 0.0F;
      }

      @Override
      public float width() {
         if (__avt == 23070) {
            float var1 = this.I1IIIlIIl11IIIlIlI1lIlI11Il == null ? 0.0F : II1l11Il1IIlIlIIl.nameFont().width(this.I1IIIlIIl11IIIlIlI1lIlI11Il);
            return II1l11Il1IIlIlIIl.l1IIlIlI1111llIl1III11l1ll11()
               + var1
               + II1l11Il1IIlIlIIl.nameFont().width(this.III1lll1lll11I11l1ll1lII1lII)
               + II1l11Il1IIlIlIIl.ll1Ill1III1IllII11
               + II1l11Il1IIlIlIIl.llIll1lI1llIIIlIII1I(this.II1l1lIlIll1l111IIlIIII1l1I())
               + 6.0F;
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public float l11lI1111I1IIIll11llIII1() {
         if (__avt == 23070) {
            return this.I1IIllIl1llI1I1l11ll1111I111.I1IlII1l1l1lll();
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
