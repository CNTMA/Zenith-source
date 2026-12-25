package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class lII1l1IlI11Ill1l1 extends ll1lIl1II1IIl1l {
   private static final int II1I11Il111111I11l111IllII1 = 10;
   private static final float I1I1lI1I1llll1 = 15.0F;
   private static final long l1llll11lI1 = 600000L;
   private static final float lI1II1IlIIIlI11ll11I1I11 = 17.0F;
   private static final float l1lII11II11I111lllIl1 = 6.0F;
   private static final float ll1lIIIIIIlII = 100.0F;
   private static final float III11lllIIIllI1111l111 = 100.0F;
   private static final float I111lIlI1I1 = 16.0F;
   private final Deque<lII1l1IlI11Ill1l1.II1Il11l111II11IIl> II11l1ll1111lIIIll1l1I1lIlI = new ArrayDeque<>();
   private final Set<String> lIIllI1Il1III = new HashSet<>();
   private final Map<UUID, lII1l1IlI11Ill1l1.l1lll11l1l> IIl1l1lll1I1lIl = new HashMap<>();
   private boolean Illl1IIlllI11lllIlI1111I = false;
   private final ListSetting types = new ListSetting(
      "module.interface.notifications.types", "module.interface.notifications.types.desc"
   );
   private final ListSetting.II1Il11l111II11IIl III1lI11IIIII111l11I11 = new ListSetting.II1Il11l111II11IIl(
      this.types, "module.interface.notifications.types.modules", true
   );
   private final ListSetting.II1Il11l111II11IIl IllllIlIllll11I1lIIl = new ListSetting.II1Il11l111II11IIl(
      this.types, "module.interface.notifications.types.strength", true
   );
   private final ListSetting.II1Il11l111II11IIl IIIl1I1I111IIIlI1l1lIIl1 = new ListSetting.II1Il11l111II11IIl(
      this.types, "module.interface.notifications.types.armor", true
   );
   private final ListSetting.II1Il11l111II11IIl I1II111IlI11Il111l1II11Il = new ListSetting.II1Il11l111II11IIl(
      this.types, "module.interface.notifications.types.totems", true
   );
   private final ModeSetting direction = new ModeSetting(
      "module.interface.notifications.direction",
      "module.interface.notifications.direction.desc",
      "module.interface.notifications.direction.down",
      "module.interface.notifications.direction.up"
   );
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean lIlI11I11l1() {
      if (__avt == 23070) {
         return this.III1lI11IIIII111l11I11.isEnabled();
      } else {
         throw new IllegalStateException();
      }
   }

   private static String lI1ll11IlIl1II1lIlll1I(int var0) {
      int var1 = var0 % 100;
      if (var1 >= 11 && var1 <= 14) {
         return lI11lIlllIIlIIl1IlIll1II1.t("hud.notify.totems.5");
      }

      return switch (var0 % 10) {
         case 1 -> lI11lIlllIIlIIl1IlIll1II1.t("hud.notify.totems.1");
         case 2, 3, 4 -> lI11lIlllIIlIIl1IlIll1II1.t("hud.notify.totems.2");
         default -> lI11lIlllIIlIIl1IlIll1II1.t("hud.notify.totems.5");
      };
   }

   @Override
   public void l1IIl11lI(CustomDrawContext var1) {
      Font var2 = Fonts.NEW_MEDIUM.getFont(5.5F);
      ZenithStyle var3 = II1l11Il1IIlIlIIl.style();
      long var4 = System.currentTimeMillis();
      int var6 = 0;
      Iterator var7 = this.II11l1ll1111lIIIll1l1I1lIlI.iterator();

      while (var7.hasNext()) {
         lII1l1IlI11Ill1l1.II1Il11l111II11IIl var8 = (lII1l1IlI11Ill1l1.II1Il11l111II11IIl)var7.next();
         if (!var8.ll11II11ll1IlIl1II11II1111IIl1 && var4 - var8.lI11l1l1lI1lIIllIIlll > var8.Il1llIIllIIllIl1lI1) {
            var8.ll11II11ll1IlIl1II11II1111IIl1 = true;
            var8.II11l1111lIll.II1Il11l111II11IIl(0.0F);
         }

         if (var8.ll11II11ll1IlIl1II11II1111IIl1 && var8.II11l1111lIll.I1IlII1l1l1lll() < 0.01F) {
            var7.remove();
         } else {
            if (!var8.ll11II11ll1IlIl1II11II1111IIl1) {
               if (var8.Ill1lI1I1.isDone() && var8.Ill1lI1I1.I1IlII1l1l1lll() == 0.0F) {
                  var8.Ill1lI1I1.reset(var6);
               }

               var8.Ill1lI1I1.II1Il11l111II11IIl(var6);
               var6++;
            }

            var8.II11l1111lIll.II1Il11l111II11IIl(var8.ll11II11ll1IlIl1II11II1111IIl1 ? 0.0F : 1.0F);
         }
      }

      for (lII1l1IlI11Ill1l1.II1Il11l111II11IIl var9 : this.II11l1ll1111lIIIll1l1I1lIlI) {
         float var10 = var9.Ill1lI1I1.I1IlII1l1l1lll() * 23.0F;
         if (var10 < 100.0F) {
            var9.II1Il11l111II11IIl(var1, this.x, this.y + (this.direction.lI1IlIl1I11II111l11l(0) ? var10 : -var10), var2, var3, this);
         } else {
            var9.lI11l1l1lI1lIIllIIlll = System.currentTimeMillis();
         }
      }
   }

   private Text II1Il11l111II11IIl(PlayerEntity var1, int var2) {
      ZenithStyle var3 = II1l11Il1IIlIlIIl.style();
      int var4 = var3.getPrimaryColor().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI();
      int var5 = var3.getTextEnable().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI();
      return I1I1lI111lII1(var1.getGameProfile().name(), var4)
         .append(I1I1lI111lII1(" " + lI11lIlllIIlIIl1IlIll1II1.t("hud.notify.lost") + " ", var5))
         .append(I1I1lI111lII1(var2 + " ", var4))
         .append(I1I1lI111lII1(lI1ll11IlIl1II1lIlll1I(var2) + ".", var5));
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      ClientPlayerEntity var2 = GC.player;
      if (var2 != null && GC.world != null) {
         if (this.II1Il11l111II11IIl(this.IllllIlIllll11I1lIIl)) {
            this.l1I1IlllIlI(var2);
         } else {
            this.Illl1IIlllI11lllIlI1111I = false;
         }

         if (this.II1Il11l111II11IIl(this.IIIl1I1I111IIIlI1l1lIIl1)) {
            this.IllI1l1l1(var2);
         } else {
            this.lIIllI1Il1III.clear();
         }

         if (this.II1Il11l111II11IIl(this.I1II111IlI11Il111l1II11Il)) {
            if (var2.age % 20 == 0) {
               this.IIl1l1lll1I1lIl.values().removeIf(lII1l1IlI11Ill1l1.l1lll11l1l::I11llI1Ill);
            }
         } else {
            this.IIl1l1lll1I1lIl.clear();
         }
      } else {
         this.l1l1IlI1ll1I1Il();
      }
   }

   @EventTarget
   public void II1Il11l111II11IIl(IlI11I1Il11 var1) {
      if (this.II1Il11l111II11IIl(this.I1II111IlI11Il111l1II11Il) && GC.world != null) {
         EntityStatusS2CPacket var2 = var1.II1I1IIlII();
         if (var2.getStatus() == 35) {
            if (var2.getEntity(GC.world) instanceof PlayerEntity var4 && var4 != GC.player) {
               lII1l1IlI11Ill1l1.l1lll11l1l var5 = this.IIl1l1lll1I1lIl.computeIfAbsent(var4.getUuid(), var1x -> new lII1l1IlI11Ill1l1.l1lll11l1l());
               var5.l1lll11l1l(var4);
            }
         }
      }
   }

   private Text lI11II1lI11llI1I1lIIl(String var1, String var2) {
      int var3 = II1l11Il1IIlIlIIl.style().getTextEnable().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI();
      return I1I1lI111lII1(var1, var3).append(Text.literal(" ")).append(I1I1lI111lII1(var2, var3));
   }

   private void lI11II1lI11llI1I1lIIl(lII1l1IlI11Ill1l1.II1Il11l111II11IIl var1) {
   }

   private void II1Il11l111II11IIl(lII1l1IlI11Ill1l1.II1Il11l111II11IIl var1) {
      if (GC.isOnThread()) {
         this.II11l1ll1111lIIIll1l1I1lIlI.addLast(var1);
      } else {
         GC.execute(() -> this.II11l1ll1111lIIIll1l1I1lIlI.addLast(var1));
      }
   }

   private static MutableText I1I1lI111lII1(String var0, int var1) {
      return Text.literal(var0).setStyle(Style.EMPTY.withColor(var1));
   }

   public void l1I1IlllIlI(String var1, Text var2, long var3) {
      this.II1Il11l111II11IIl(new lII1l1IlI11Ill1l1.IllI1l1l1(var1, var2, var3));
   }

   public void l1I1IlllIlI(String var1, Text var2) {
      this.l1I1IlllIlI(var1, var2, 1500L);
   }

   private boolean II1Il11l111II11IIl(ListSetting.II1Il11l111II11IIl var1) {
      return var1.isEnabled() && Interface.hr.isEnabled() && Interface.hr.l1111II111lIlIIII1ll1l() && !IllIlII1l1IIII11lllll1III1.lIIllII1ll();
   }

   public void II1Il11l111II11IIl(Module var1, boolean var2, long var3) {
      this.II1Il11l111II11IIl(new lII1l1IlI11Ill1l1.l1I1IlllIlI(var1, var2, var3));
   }

   public void II1Il11l111II11IIl(Module var1, boolean var2) {
      if (__avt == 23070) {
         this.II1Il11l111II11IIl(var1, var2, 3000L);
      } else {
         throw new IllegalStateException();
      }
   }

   private void l1l1IlI1ll1I1Il() {
      this.Illl1IIlllI11lllIlI1111I = false;
      this.lIIllI1Il1III.clear();
      this.IIl1l1lll1I1lIl.clear();
   }

   private void l1I1IlllIlI(PlayerEntity var1) {
      StatusEffectInstance var2 = var1.getStatusEffect(StatusEffects.STRENGTH);
      if (var2 == null) {
         this.Illl1IIlllI11lllIlI1111I = false;
      } else {
         int var3 = var2.getDuration() / 20;
         if (var3 <= 10 && !this.Illl1IIlllI11lllIlI1111I) {
            this.Illl1IIlllI11lllIlI1111I = true;
            this.l1I1IlllIlI(
               "3",
               this.lI11II1lI11llI1I1lIIl(lI11lIlllIIlIIl1IlIll1II1.t("hud.notify.strength"), var3 + " " + lI11lIlllIIlIIl1IlIll1II1.t("hud.notify.sec")),
               3500L
            );
         }

         if (var3 > 10) {
            this.Illl1IIlllI11lllIlI1111I = false;
         }
      }
   }

   public lII1l1IlI11Ill1l1(String var1, float var2, float var3, float var4, float var5, float var6, float var7, ll1lIl1II1IIl1l.II1Il11l111II11IIl var8) {
      super(var1, var2, var3, var4, var5, var6, var7, var8);
      EventManager.register(this);
   }

   @Override
   protected void I1lIIII1III1lIlIl1l(CustomDrawContext var1) {
   }

   private void IllI1l1l1(PlayerEntity var1) {
      HashSet var2 = new HashSet();

      for (ItemStack var4 : l1l11l1I1l1II1llII1I11.lIIll1llIll11I11Il(var1)) {
         if (var4 != null && !var4.isEmpty() && var4.isDamageable()) {
            String var5 = var4.getItem().getTranslationKey();
            var2.add(var5);
            int var6 = var4.getMaxDamage();
            if (var6 > 0) {
               int var7 = var6 - var4.getDamage();
               float var8 = var7 * 100.0F / var6;
               if (var8 <= 15.0F && !this.lIIllI1Il1III.contains(var5)) {
                  this.lIIllI1Il1III.add(var5);
                  this.l1I1IlllIlI(
                     "3",
                     this.lI11II1lI11llI1I1lIIl(
                        lI11lIlllIIlIIl1IlIll1II1.t("hud.notify.durability"), var4.getItem().getName().getString() + " • " + String.format("%.1f", var8) + "%"
                     ),
                     3500L
                  );
               }

               if (var8 > 15.0F) {
                  this.lIIllI1Il1III.remove(var5);
               }
            }
         }
      }

      this.lIIllI1Il1III.retainAll(var2);
   }

   abstract static class II1Il11l111II11IIl {
      long lI11l1l1lI1lIIllIIlll;
      final long Il1llIIllIIllIl1lI1;
      boolean ll11II11ll1IlIl1II11II1111IIl1 = false;
      final Animation Ill1lI1I1 = new Animation(300L, Ill111IlI11l.ClientTickEvent);
      final Animation II11l1111lIll = new Animation(300L, Ill111IlI11l.ClientTickEvent);
      private static final int __avt = 23070;

      abstract float width(Font var1);

      private static int __aetherealVaultGate() {
         return 23070;
      }

      static void II1Il11l111II11IIl(CustomDrawContext var0, Font var1, String var2, float var3, float var4, Color var5) {
         if (__avt == 23070) {
            var0.drawText(var1, var2, var3 + (16.0F - var1.width(var2)) / 2.0F, var4 + (17.0F - var1.height()) / 2.0F, var5);
         } else {
            throw new IllegalStateException();
         }
      }

      static float II1Il11l111II11IIl(Font var0, float var1) {
         return var1 + (17.0F - var0.height()) / 2.0F;
      }

      static void II1Il11l111II11IIl(long var0) {
      }

      static float llII1lI1I1l(float var0) {
         return var0 + 16.0F + 4.0F;
      }

      II1Il11l111II11IIl(long var1) {
         this.lI11l1l1lI1lIIllIIlll = System.currentTimeMillis();
         this.Il1llIIllIIllIl1lI1 = var1;
      }

      final void II1Il11l111II11IIl(CustomDrawContext var1, float var2, float var3, Font var4, ZenithStyle var5, lII1l1IlI11Ill1l1 var6) {
         if (__avt == 23070) {
            float var7 = this.width(var4);
            var6.height = 17.0F;
            var6.width = Math.max(var6.width, var7);
            var2 += (100.0F - var7) / 2.0F;
            float var8 = this.II11l1111lIll.I1IlII1l1l1lll();
            var1.getMatrices().pushMatrix();
            II1l11Il1IIlIlIIl.l1I1IlllIlI(var1, var2 + var7 / 2.0F, var3 + 8.5F, var8);
            org.zenith.utility.render.display.base.II1Il11l111II11IIl var9 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
               Interface.IlIll1l111II1I()
            );
            var1.drawBlurHud(var2, var3, var7, 17.0F, 21.0F, var9, Color.Sa);
            var1.drawRoundedRect(var2, var3, var7, 17.0F, var9, var5.getHeaderHudBackground().lI11lIl11Il11111llll());
            var1.drawRoundedRect(var2, var3, 16.0F, 17.0F, var9, var5.getHudBackground().lI11lIl11Il11111llll().I1lllIIlIlll(Interface.hr.Il11IIlIIIIllIl()));
            this.II1Il11l111II11IIl(var1, var2, var3, var4, var5);
            var1.getMatrices().popMatrix();
            var6.II1Il11l111II11IIl(var1, var2, var3, var7, 17.0F, var8);
         } else {
            throw new IllegalStateException();
         }
      }

      abstract void II1Il11l111II11IIl(CustomDrawContext var1, float var2, float var3, Font var4, ZenithStyle var5);
   }

   public static class IllI1l1l1 extends lII1l1IlI11Ill1l1.II1Il11l111II11IIl {
      final String I11II11l1Illl1l111Il;
      final Text Il1l1I111I1111I1lII1l;
      private static final int __avt = 23070;

      @Override
      void II1Il11l111II11IIl(CustomDrawContext var1, float var2, float var3, Font var4, ZenithStyle var5) {
         if (__avt == 23070) {
            Font var6 = Fonts.ICONS.getFont(this.I11II11l1Illl1l111Il.equals("Y") ? 8.0F : 6.0F);
            II1Il11l111II11IIl(var1, var6, this.I11II11l1Illl1l111Il, var2, var3, var5.getPrimaryColor().lI11lIl11Il11111llll());
            var1.drawText(var4, this.Il1l1I111I1111I1lII1l, llII1lI1I1l(var2), II1Il11l111II11IIl(var4, var3));
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      float width(Font var1) {
         if (__avt == 23070) {
            return 20.0F + var1.width(this.Il1l1I111I1111I1lII1l) + 8.0F;
         } else {
            throw new IllegalStateException();
         }
      }

      IllI1l1l1(String var1, Text var2, long var3) {
         super(var3);
         this.I11II11l1Illl1l111Il = var1;
         this.Il1l1I111I1111I1lII1l = var2;
      }
   }

   public static class l1I1IlllIlI extends lII1l1IlI11Ill1l1.II1Il11l111II11IIl {
      final Module IlIlIIIlII11IIl;
      final boolean IlI1lIIlI1l;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      void II1Il11l111II11IIl(CustomDrawContext var1, float var2, float var3, Font var4, ZenithStyle var5) {
         Color var6 = this.IlI1lIIlI1l ? var5.getPrimaryColor().lI11lIl11Il11111llll() : var5.getTextSecondary().lI11lIl11Il11111llll();
         Color var7 = this.IlI1lIIlI1l ? var5.getTextEnable().lI11lIl11Il11111llll() : var5.getTextTertiary().lI11lIl11Il11111llll();
         String var8 = this.IlIlIIIlII11IIl.getName();
         II1Il11l111II11IIl(var1, Fonts.NEW_ICONS.getFont(6.0F), this.IlIlIIIlII11IIl.getCategory().getIcon(), var2, var3, var6);
         float var9 = llII1lI1I1l(var2);
         float var10 = II1Il11l111II11IIl(var4, var3);
         var1.drawText(var4, var8, var9, var10, var6);
         var1.drawText(var4, this.lIlIl1l1ll1111lIllIl1lII1l(), var9 + var4.width(var8), var10, var7);
      }

      l1I1IlllIlI(Module var1, boolean var2, long var3) {
         super(var3);
         this.IlIlIIIlII11IIl = var1;
         this.IlI1lIIlI1l = var2;
      }

      @Override
      float width(Font var1) {
         if (__avt == 23070) {
            return 20.0F + var1.width(this.IlIlIIIlII11IIl.getName()) + var1.width(this.lIlIl1l1ll1111lIllIl1lII1l()) + 8.0F;
         } else {
            throw new IllegalStateException();
         }
      }

      private String lIlIl1l1ll1111lIllIl1lII1l() {
         if (__avt == 23070) {
            return "  "
               + lI11lIlllIIlIIl1IlIll1II1.t(
                  this.IlI1lIIlI1l ? "module.interface.notifications.state.enabled" : "module.interface.notifications.state.disabled"
               );
         } else {
            throw new IllegalStateException();
         }
      }
   }

   class l1lll11l1l {
      private long l111lll1lllllII1III = System.currentTimeMillis();
      private int IIl1111IlIII11IIIlIII11Il = 0;
      private static final int __avt = 23070;

      private void l1lll11l1l(PlayerEntity var1) {
         if (__avt == 23070) {
            this.l111lll1lllllII1III = System.currentTimeMillis();
            this.IIl1111IlIII11IIIlIII11Il++;
            lII1l1IlI11Ill1l1.this.l1I1IlllIlI("Y", lII1l1IlI11Ill1l1.this.II1Il11l111II11IIl(var1, this.IIl1111IlIII11IIIlIII11Il), 3000L);
         } else {
            throw new IllegalStateException();
         }
      }

      private boolean I11llI1Ill() {
         if (__avt == 23070) {
            return System.currentTimeMillis() - this.l111lll1lllllII1III > 600000L;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
