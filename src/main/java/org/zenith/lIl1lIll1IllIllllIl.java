package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import com.google.gson.JsonObject;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import lombok.Generated;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.zenith.client.modules.impl.combat.AimAssist;
import org.zenith.client.modules.impl.combat.Aura;

public class lIl1lIll1IllIllllIl implements Globals {
   public static final float l11Ill1llII1l = 0.4F;
   private static final int lII1lI111 = 8;
   private final ListSetting III1llIIllIll1Ill = new ListSetting("cosmetics.pet.render");
   private final NumberSetting lIIIlllIIl1l11ll;
   private Path l11111IlIlIl111I;
   private I1I1l111lI IIlI11II1lllIIIlII1lI11l1I;
   private final Map<UUID, I1I1l111lI> l1lllll1l1llIl1IllIlllIl111;
   private static final Set<UUID> IIIl1llII11llIll1 = ConcurrentHashMap.newKeySet();
   private static final Set<Integer> lllIIll1ll11lIIIlIllIIII1l1II = ConcurrentHashMap.newKeySet();
   private static final int __avt = __aetherealVaultGate();

   private boolean lI1IlIl1I11II111l11l(Path var1) {
      return var1 != null && !llll1Il1lII1.IIIl1lIl1I1111llIlI1IIlIlI(var1).isBlank();
   }

   @Generated
   public Path II1lIIlll1llII1lI1II1Illl1l() {
      return this.l11111IlIlIl111I;
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      if (this.IIlI11II1lllIIIlII1lI11l1I != null && this.IIlI11II1lllIIIlII1lI11l1I.l1ll1111lllI1l()) {
         Vec3d var2 = this.IIlI11II1lllIIIlII1lI11l1I.SkullItemFilter(var1.I1l1I1I11Il1IllIl1());
         if (var2 != null && this.IIlI11II1lllIIIlII1lI11l1I.lI1lIl1l11ll111Il11Il() != null) {
            this.IIlI11II1lllIIIlII1lI11l1I.lI1lIl1l11ll111Il11Il().updateTrackedPosition(var2.x, var2.y, var2.z);
         }
      }

      for (I1I1l111lI var3 : this.l1lllll1l1llIl1IllIlllIl111.values()) {
         if (var3.l1ll1111lllI1l()) {
            Vec3d var4 = var3.SkullItemFilter(var1.I1l1I1I11Il1IllIl1());
            if (var4 != null && var3.lI1lIl1l11ll111Il11Il() != null) {
               var3.lI1lIl1l11ll111Il11Il().updateTrackedPosition(var4.x, var4.y, var4.z);
            }
         }
      }
   }

   private boolean l111lIII11I11l1II() {
      return GC.player == null ? false : GC.player.getAbilities().flying || GC.player.isGliding();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public String IlIIlI11IllI11() {
      return this.lI1IlIl1I11II111l11l(this.l11111IlIlIl111I) ? llll1Il1lII1.IIIl1lIl1I1111llIlI1IIlIlI(this.l11111IlIlIl111I) : "";
   }

   public static boolean l1I1IIl111Il1l1l(UUID var0) {
      return var0 != null && IIIl1llII11llIll1.contains(var0);
   }

   public boolean lll1lll1l1I1llII11lll() {
      return this.III1llIIllIll1Ill.Il11llII1l1("cosmetics.pet.render.self").isEnabled();
   }

   public void ItemFilter(Path var1) {
      this.l11111IlIlIl111I = var1;
      if (var1 != null && this.lI1IlIl1I11II111l11l(var1) && GC.player != null && GC.world != null) {
         this.lIIIlIlll1l1l1IIll1IlI1();
         this.IIlI11II1lllIIIlII1lI11l1I.Illll1l1l1Il(var1);
      } else if (var1 == null && this.IIlI11II1lllIIIlII1lI11l1I != null) {
         this.I1IIIIllll();
      }
   }

   public void load(JsonObject var1) {
      if (var1 != null) {
         if (var1.has("settings") && var1.get("settings").isJsonObject()) {
            JsonObject var2 = var1.getAsJsonObject("settings");

            for (Setting var4 : this.getSettings()) {
               if (var2.has(var4.getKey())) {
                  var4.load(var2);
               }
            }
         }

         if (var1.has("name")) {
            String var5 = var1.get("name").isJsonNull() ? "" : var1.get("name").getAsString();
            this.ItemFilter(var5 != null && !var5.isBlank() ? llll1Il1lII1.l111lIIIIIll11lI1l1lI1llIII(var5) : null);
         }
      }
   }

   private PlayerEntity lIll1II1l111IIIIII1l(String var1) {
      if (var1 != null && !var1.isBlank()) {
         for (AbstractClientPlayerEntity var3 : GC.world.getPlayers()) {
            if (var3 != GC.player && var1.equalsIgnoreCase(var3.getGameProfile().name())) {
               return var3;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private void I1II1I1llIl11() {
      if (this.l11111IlIlIl111I != null && this.lll1lll1l1I1llII11lll() && this.lI1IlIl1I11II111l11l(this.l11111IlIlIl111I)) {
         this.lIIIlIlll1l1l1IIll1IlI1();
         if (!this.IIlI11II1lllIIIlII1lI11l1I.l1ll1111lllI1l()) {
            Vec3d var1 = GC.player.getEntityPos().add(2.0, 0.0, 0.0);
            this.IIlI11II1lllIIIlII1lI11l1I.II1Il11l111II11IIl(GC.world, var1);
            this.IIlI11II1lllIIIlII1lI11l1I.Illll1l1l1Il(this.l11111IlIlIl111I);
            II1Il11l111II11IIl(this.IIlI11II1lllIIIlII1lI11l1I);
         }

         this.IIlI11II1lllIIIlII1lI11l1I.lIIIlI1III1(this.l111lIII11I11l1II());
         LivingEntity var4 = null;

         try {
            Aura var2 = Aura.lIII11IlIIIlIIl1llllI11I;
            var4 = var2.l1IlI11ll1l11II11() == null ? AimAssist.Ill1II11IIlI1I1I1l.l1IlI11ll1l11II11() : var2.l1IlI11ll1l11II11();
         } catch (Exception var3) {
         }

         this.IIlI11II1lllIIIlII1lI11l1I.II1Il11l111II11IIl(GC.player.getEntityPos(), GC.player.bodyYaw, GC.player.isSneaking(), var4);
         this.IIlI11II1lllIIIlII1lI11l1I.II1Il11l111II11IIl(GC.player);
         if (this.IIlI11II1lllIIIlII1lI11l1I.lI1lIl1l11ll111Il11Il() != null) {
            this.IIlI11II1lllIIIlII1lI11l1I.lI1lIl1l11ll111Il11Il().handSwingProgress = GC.player.handSwingProgress;
            this.IIlI11II1lllIIIlII1lI11l1I.lI1lIl1l11ll111Il11Il().handSwinging = GC.player.handSwinging;
            this.IIlI11II1lllIIIlII1lI11l1I.lI1lIl1l11ll111Il11Il().handSwingTicks = GC.player.handSwingTicks;
            this.IIlI11II1lllIIIlII1lI11l1I.lI1lIl1l11ll111Il11Il().preferredHand = GC.player.preferredHand;
            this.IIlI11II1lllIIIlII1lI11l1I.lI1lIl1l11ll111Il11Il().setSneaking(GC.player.isSneaking());
            this.IIlI11II1lllIIIlII1lI11l1I.lI1lIl1l11ll111Il11Il().setPose(GC.player.isSneaking() ? EntityPose.CROUCHING : EntityPose.STANDING);
         }
      } else {
         if (this.IIlI11II1lllIIIlII1lI11l1I != null) {
            this.I1IIIIllll();
         }
      }
   }

   public static boolean CloudAvatarApi(int var0) {
      return lllIIll1ll11lIIIlIllIIII1l1II.contains(var0);
   }

   private void I1IIIIllll() {
      if (this.IIlI11II1lllIIIlII1lI11l1I != null) {
         l1I1IlllIlI(this.IIlI11II1lllIIIlII1lI11l1I);
         this.IIlI11II1lllIIIlII1lI11l1I.l1I1IllIIIlI11();
         this.IIlI11II1lllIIIlII1lI11l1I = null;
      }
   }

   public boolean lI11lllIl1l1Il1IlI111lll1lI() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return !this.III1llIIllIll1Ill.Il11llII1l1("cosmetics.pet.render.self").isEnabled()
            && !this.III1llIIllIll1Ill.Il11llII1l1("cosmetics.pet.render.friends").isEnabled();
      }
   }

   @EventTarget
   public void onClientTick(ClientTickEvent var1) {
      if (GC.world == null && (this.IIlI11II1lllIIIlII1lI11l1I != null || !this.l1lllll1l1llIl1IllIlllIl111.isEmpty())) {
         try {
            this.I11111lIIll11Il1();
         } catch (Throwable var3) {
            this.IIlI11II1lllIIIlII1lI11l1I = null;
            this.l1lllll1l1llIl1IllIlllIl111.clear();
            IIIl1llII11llIll1.clear();
            lllIIll1ll11lIIIlIllIIII1l1II.clear();
         }
      }
   }

   private void lIIIlIlll1l1l1IIll1IlI1() {
      if (this.IIlI11II1lllIIIlII1lI11l1I == null) {
         this.IIlI11II1lllIIIlII1lI11l1I = new I1I1l111lI(GC.player.getUuid());
      }
   }

   public boolean IlI1lIl1lIlII1lIlI1I1l1Ill() {
      return this.III1llIIllIll1Ill.Il11llII1l1("cosmetics.pet.render.friends").isEnabled();
   }

   public static void l1I1IlllIlI(I1I1l111lI var0) {
      if (var0 != null) {
         IIIl1llII11llIll1.remove(var0.IIII1l1ll1lll1l());
         if (var0.lI1lIl1l11ll111Il11Il() != null) {
            lllIIll1ll11lIIIlIllIIII1l1II.remove(var0.lI1lIl1l11ll111Il11Il().getId());
         }
      }
   }

   public float ll1lllllllII1Il1l1() {
      return this.lIIIlllIIl1l11ll.IlIIl1IIl1IlI1IIl1Il1();
   }

   @Generated
   public ListSetting Il11I1Il1lI11lllll1I1I1l() {
      return this.III1llIIllIll1Ill;
   }

   public void I11111lIIll11Il1() {
      this.I1IIIIllll();

      for (I1I1l111lI var2 : this.l1lllll1l1llIl1IllIlllIl111.values()) {
         l1I1IlllIlI(var2);
         var2.l1I1IllIIIlI11();
      }

      this.l1lllll1l1llIl1IllIlllIl111.clear();
   }

   private void IIlII1llIllllI1lI() {
      if (GC.world != null && GC.player != null) {
         if (!this.IlI1lIl1lIlII1lIlI1I1l1Ill()) {
            for (I1I1l111lI var13 : this.l1lllll1l1llIl1IllIlllIl111.values()) {
               l1I1IlllIlI(var13);
               var13.l1I1IllIIIlI11();
            }

            this.l1lllll1l1llIl1IllIlllIl111.clear();
         } else {
            HashSet var1 = new HashSet();
            int var2 = 0;
            CloudManager var3 = II1Il11l111II11IIl.l1I1IlllIlI().FriendPreferences();
            String var4 = var3 != null && var3.RenderScreenEvent() ? var3.IllllI1lIIIIl1I1lll111() : "";
            if (!var4.isEmpty()) {
               for (I1lIl1lIIl1l111lllIlIIlIIlI1 var6 : var3.state().l111lIIIIIll11lI1l1lI1llIII()) {
                  if (var2 >= 8) {
                     break;
                  }

                  if (!var3.prefs().CloudPresence(var6.username()) && var4.equals(var6.server())) {
                     IllIII11lll1lIl11I.l1I1IlllIlI var7 = IllIII11lll1lIl11I.II1Il11l111II11IIl(var6.uid(), var6.II1lllIl11I1());
                     String var8 = var7.l1II1llI1IlIIlIIlI11l1();
                     if (!var8.isBlank()) {
                        PlayerEntity var9 = this.lIll1II1l111IIIIII1l(var6.CosmeticsCatalog());
                        if (var9 != null) {
                           UUID var10 = var9.getUuid();
                           var1.add(var10);
                           I1I1l111lI var11 = this.l1lllll1l1llIl1IllIlllIl111.computeIfAbsent(var10, I1I1l111lI::new);
                           if (!var11.l1ll1111lllI1l()) {
                              var11.II1Il11l111II11IIl(GC.world, var9.getEntityPos().add(2.0, 0.0, 0.0));
                              II1Il11l111II11IIl(var11);
                           }

                           var11.lIlIl1I111ll111lI11l1l1(var8);
                           var11.PotionItemFilter(var7.l1I1ll1IIl1l1());
                           var11.lIIIlI1III1(var9.getAbilities().flying || var9.isGliding());
                           var11.II1Il11l111II11IIl(var9.getEntityPos(), var9.bodyYaw, var9.isSneaking(), null);
                           var11.II1Il11l111II11IIl(var9);
                           var2++;
                        }
                     }
                  }
               }
            }

            Iterator var14 = this.l1lllll1l1llIl1IllIlllIl111.entrySet().iterator();

            while (var14.hasNext()) {
               Entry var15 = (Entry)var14.next();
               if (!var1.contains(var15.getKey())) {
                  l1I1IlllIlI((I1I1l111lI)var15.getValue());
                  ((I1I1l111lI)var15.getValue()).l1I1IllIIIlI11();
                  var14.remove();
               }
            }
         }
      }
   }

   public JsonObject save() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("name", llll1Il1lII1.IIIl1lIl1I1111llIlI1IIlIlI(this.l11111IlIlIl111I));
      JsonObject var2 = new JsonObject();

      for (Setting var4 : this.getSettings()) {
         var4.safe(var2);
      }

      var1.add("settings", var2);
      return var1;
   }

   public List<Setting> getSettings() {
      if (__avt == 23070) {
         return Arrays.stream(this.getClass().getDeclaredFields()).map(var1 -> {
            try {
               var1.setAccessible(true);
               return var1.get(this);
            } catch (Exception var3) {
               return null;
            }
         }).filter(var0 -> var0 instanceof Setting).map(var0 -> (Setting)var0).collect(Collectors.toList());
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean Il1l1I11l111Ill1lI11ll1() {
      return !lllIIll1ll11lIIIlIllIIII1l1II.isEmpty();
   }

   public lIl1lIll1IllIllllIl() {
      new ListSetting.II1Il11l111II11IIl(this.III1llIIllIll1Ill, "cosmetics.pet.render.self", true);
      new ListSetting.II1Il11l111II11IIl(this.III1llIIllIll1Ill, "cosmetics.pet.render.friends", true);
      this.lIIIlllIIl1l11ll = new NumberSetting("cosmetics.pet.scale", 0.4F, 0.1F, 2.0F, 0.05F, (var1, var2) -> this.IIIlIIlII());
      this.l1lllll1l1llIl1IllIlllIl111 = new ConcurrentHashMap<>();
      EventManager.register(this);
   }

   @EventTarget
   public void II1Il11l111II11IIl(IIl111l1IIl11I1IIII11 var1) {
      if (this.IIlI11II1lllIIIlII1lI11l1I != null && this.IIlI11II1lllIIIlII1lI11l1I.l1ll1111lllI1l()) {
         this.IIlI11II1lllIIIlII1lI11l1I.I1111lI1lIIIl111I1l11l();
      }
   }

   public static void II1Il11l111II11IIl(I1I1l111lI var0) {
      if (var0 != null && var0.lI1lIl1l11ll111Il11Il() != null) {
         IIIl1llII11llIll1.add(var0.IIII1l1ll1lll1l());
         lllIIll1ll11lIIIlIllIIII1l1II.add(var0.lI1lIl1l11ll111Il11Il().getId());
      }
   }

   private void IIIlIIlII() {
      if (this.IIlI11II1lllIIIlII1lI11l1I != null) {
         this.IIlI11II1lllIIIlII1lI11l1I.PotionItemFilter(this.ll1lllllllII1Il1l1());
      }
   }

   @Generated
   public NumberSetting IlII1IIll1() {
      return this.lIIIlllIIl1l11ll;
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null && GC.world != null) {
         this.I1II1I1llIl11();
         this.IIlII1llIllllI1lI();
      } else {
         this.I11111lIIll11Il1();
      }
   }
}
