package org.zenith.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import lombok.Generated;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.TntEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector4d;
import org.zenith.Color;
import org.zenith.I111IIll11l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.RenderState;
import org.zenith.I1lII1l11IIIlI;
import org.zenith.I1lIl1lIIl1l111lllIlIIlIIlI1;
import org.zenith.CloudManager;
import org.zenith.IIlIIllIIlIIlIIIl;
import org.zenith.IIll1ll1I111lI;
import org.zenith.ListSetting;
import org.zenith.Il11Il111I11lIl1I1I;
import org.zenith.NumberSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.l1l11l1I1l1II1llII1I11;
import org.zenith.StringSetting;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.BooleanSetting;
import org.zenith.Setting;
import org.zenith.Render2DEvent;
import org.zenith.PlayerTickEvent;
import org.zenith.lIl1lIll1IllIllllIl;
import org.zenith.lIlIIlI1IlllI11;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.ll1IIIII1I11l11;
import org.zenith.llI11Il1II1ll1I1IIIII11;
import org.zenith.Render3DEvent;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.misc.FreeCam;
import org.zenith.client.modules.impl.misc.NameProtect;
import org.zenith.client.modules.impl.misc.StreamerMode;
import org.zenith.client.screens.esp.ModulePreviewStage;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;
import org.zenith.utility.render.display.base.QueuedCustomDrawContext;

@ModuleInfo(name = "EntityESP", category = ModuleCategory.RENDER, llIIl1lllllII = true, description = "module.entityesp.description")
public final class EntityESP extends Module {
   public static final EntityESP dm = new EntityESP();
   private static final long dn = 10000L;
   private final ListSetting doField = ListSetting.II1Il11l111II11IIl(
      "module.entityESP.targets",
      "module.entityESP.targets.desc",
      Arrays.asList(
         "module.entityESP.players", "module.entityESP.noArmor", "module.entityESP.friends", "module.entityESP.droppedItems", "module.entityESP.mobs", "TNT"
      )
   );
   private final ListSetting.II1Il11l111II11IIl dp = new ListSetting.II1Il11l111II11IIl(this.doField, "module.entityESP.minecarts", true)
      .lIll1llIlIll11();
   private final NumberSetting removeHiddenPlayerDelay = new NumberSetting(
      "module.entityESP.removeHiddenPlayerDelay",
      1.0F,
      0.0F,
      40.0F,
      1.0F,
      "module.entityESP.removeHiddenPlayerDelay.desc",
      "t",
      () -> this.doField.EmoteManager(0),
      null
   );
   private final ListSetting dr = II1Il11l111II11IIl(
      ListSetting.II1Il11l111II11IIl(
            "module.entityESP.elements",
            "module.entityESP.elements.desc",
            Arrays.asList(
               "module.entityESP.names",
               "module.entityESP.armor",
               "module.entityESP.armorText",
               "module.entityESP.ping",
               "module.entityESP.triangles",
               "module.entityESP.boxes",
               "module.entityESP.hands",
               "Tracers"
            )
         )
         .l1I1IlllIlI("module.entityESP.triangles", "module.entityESP.boxes"),
      "module.entityESP.armorText"
   );
   private final BooleanSetting gradient = new BooleanSetting(
      "module.entityESP.gradient", "module.entityESP.gradientDesc", true, () -> this.dr.lIl1I1I1l1Il("module.entityESP.boxes")
   );
   private final NumberSetting scaleSetting = new NumberSetting(
      "module.entityESP.scaleSetting", 0.7F, 0.5F, 1.0F, 0.1F, "module.entityESP.scaleSetting.desc", "x"
   );
   private final NumberSetting tagMinScale = new NumberSetting(
      "module.entityESP.tagMinScale", 0.5F, 0.2F, 1.0F, 0.05F, "module.entityESP.tagMinScale.desc", "x"
   );
   private final BooleanSetting blur = new BooleanSetting("module.entityESP.blur", "module.entityESP.blurDesc", false, Interface.hr::lIIl11111IIlI1lI1Il1I11lI1);
   private final BooleanSetting glow = new BooleanSetting("module.entityESP.glow", "module.entityESP.glowDesc", false, Interface.hr::lI11IIlII1l11IIll11lllI);
   private static final float dx = 8.0F;
   private static final String dy = "module.entityESP.names";
   private static final String dz = "module.entityESP.armor";
   private static final String dA = "module.entityESP.armorText";
   private static final String dB = "module.entityESP.ping";
   private static final String dC = "module.entityESP.triangles";
   private static final String dD = "module.entityESP.boxes";
   private static final String dE = "module.entityESP.hands";
   private static final String dF = "Tracers";
   private static final float dG = 0.6F;
   private static final float dH = 1.8F;
   private static final float dI = 18.0F;
   private static final float dJ = 28.0F;
   private final List<ItemStack> dK = new ArrayList<>();
   private final List<ItemStack> dL = new ArrayList<>();
   private float previewAlpha = 1.0F;
   private final StringSetting dM = IllI1l1l1(new StringSetting("module.entityESP.tagOrder", "HP,PING,GEAR", ""));
   private final BooleanSetting dN = IllI1l1l1(new BooleanSetting("module.entityESP.gearReversed", "", false));
   private List<EntityESP.lIIl11l111lIIl1ll> dO;
   private String dP;
   private boolean dQ;
   private final Map<EntityESP.lIIl11l111lIIl1ll, float[]> dR = new EnumMap<>(EntityESP.lIIl11l111lIIl1ll.class);
   private float dS = 1.0F;
   private float dT;
   private float dU;
   private double dV = Double.NaN;
   private double dW = Double.NaN;
   private EntityESP.lIIl11l111lIIl1ll dX;
   private EntityESP.lIIl11l111lIIl1ll dY;
   private float dZ;
   private final Map<EntityESP.lIIl11l111lIIl1ll, Float> ea = new EnumMap<>(EntityESP.lIIl11l111lIIl1ll.class);
   private final Map<EntityESP.lIIl11l111lIIl1ll, Float> eb = new EnumMap<>(EntityESP.lIIl11l111lIIl1ll.class);
   private final Map<EntityESP.lIIl11l111lIIl1ll, Float> ed = new EnumMap<>(EntityESP.lIIl11l111lIIl1ll.class);
   private static final float ee = 0.35F;
   private static final float ef = 0.2F;
   private static final float eg = 160.0F;
   private final Map<String, EntityESP.l1IIl11lI> eh = new HashMap<>();
   private List<EntityESP.l1IIl11lI> ei = List.of();
   private long ej = Long.MIN_VALUE;
   private final IIll1ll1I111lI ek = new IIll1ll1I111lI();
   private int el;
   private Vec3d en;
   private static final float eo = 20.0F;
   private static final Map<EntityESP.IllI1l1l1, EntityESP.l1I1IlllIlI> ep = new HashMap<>();
   private int eq;
   private static final float er = 14.0F;
   private static final float es = 4.5F;
   private static final float et = 9.0F;
   private static final float eu = 11.0F;
   private static final float ev = 3.5F;
   private static final float ew = 9.5F;
   private static final float ex = 1.5F;
   private static final float ey = 2.0F;
   private static final float ez = 4.0F;
   private static final float eA = 9.0F;
   private static final float eB = 2.5F;
   private static final float eC = 3.5F;
   private static final int eD = 2;
   private static final int eE = 4;
   private static final Map<String, String> eF = Map.ofEntries(
      Map.entry("drill", "Бур"),
      Map.entry("exp", "Опыт"),
      Map.entry("foundry", "Плавка"),
      Map.entry("internal", "Внутр"),
      Map.entry("impenetrable", "Нераз"),
      Map.entry("luck", "Удача"),
      Map.entry("vampire", "Вампир"),
      Map.entry("poison", "Яд"),
      Map.entry("freeze", "Мороз"),
      Map.entry("lightning", "Молния")
   );
   private static final Map<String, String> eG = Map.ofEntries(
      Map.entry("efficiency", "Eff"),
      Map.entry("fortune", "Fort"),
      Map.entry("silk_touch", "Silk"),
      Map.entry("unbreaking", "Unb"),
      Map.entry("mending", "Mend"),
      Map.entry("sharpness", "Sharp"),
      Map.entry("smite", "Smite"),
      Map.entry("bane_of_arthropods", "Bane"),
      Map.entry("fire_aspect", "Fire"),
      Map.entry("looting", "Loot"),
      Map.entry("knockback", "Kb"),
      Map.entry("sweeping_edge", "Sweep"),
      Map.entry("protection", "Prot"),
      Map.entry("projectile_protection", "Proj"),
      Map.entry("blast_protection", "Blast"),
      Map.entry("fire_protection", "FireProt"),
      Map.entry("feather_falling", "Feather"),
      Map.entry("depth_strider", "Depth"),
      Map.entry("thorns", "Thorns"),
      Map.entry("respiration", "Resp"),
      Map.entry("aqua_affinity", "Aqua"),
      Map.entry("soul_speed", "Soul"),
      Map.entry("swift_sneak", "Swift"),
      Map.entry("power", "Power"),
      Map.entry("punch", "Punch"),
      Map.entry("flame", "Flame"),
      Map.entry("infinity", "Inf"),
      Map.entry("loyalty", "Loyal"),
      Map.entry("riptide", "Rip"),
      Map.entry("channeling", "Chan"),
      Map.entry("impaling", "Imp"),
      Map.entry("multishot", "Multi"),
      Map.entry("quick_charge", "Quick"),
      Map.entry("piercing", "Pierce"),
      Map.entry("density", "Dens"),
      Map.entry("breach", "Breach"),
      Map.entry("wind_burst", "Wind"),
      Map.entry("luck_of_the_sea", "Luck"),
      Map.entry("lure", "Lure"),
      Map.entry("vanishing_curse", "Vanish"),
      Map.entry("binding_curse", "Bind")
   );
   private static final String[] eH = new String[]{"_helmet", "_chestplate", "_leggings", "_boots"};
   private static final String eI = "zoomSetting";
   private static final String eJ = "H";
   public static final float eK = 6.5F;
   public static final float eL = 0.65F;
   public static final float eM = 10.4F;
   private static final float eN = 2.0F;
   private static final int __avt = __aetherealVaultGate();

   private Color I1lIl1lIIl1l111lllIlIIlIIlI1(Color var1) {
      return var1 != null && !(this.previewAlpha >= 0.999F) ? var1.I1lllIIlIlll(this.previewAlpha) : var1;
   }

   private void IllI1l1l1(CustomDrawContext var1, float var2, float var3) {
      ZenithStyle var4 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      Font var5 = Fonts.NEW_MEDIUM.getFont(6.5F);
      double var6 = var3 - 10.0F;

      for (ItemStack var9 : this.ll11IlIIl1I1Il1Il1l1()) {
         Text var10 = var9.getName();
         var6 += (var5.height() / 2.0F + 12.0F + 2.0F) * this.scaleSetting.IlIIl1IIl1IlI1IIl1Il1();
         float var11 = var2 - var5.width(var10) / 2.0F;
         float var12 = var5.width(var10) + 8.0F;
         float var13 = var5.height() + GuiStyle.PADDING.intValue() + 1.0F;
         float var14 = var11 - 4.0F;
         float var15 = (float)var6;
         this.pushCenteredScale(var1, var14 + var12 / 2.0F, var15 + var13 / 2.0F, 1.0F, 1.0F);
         org.zenith.utility.render.display.base.II1Il11l111II11IIl var16 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
            Interface.IlIll1l111II1I() * 0.6F
         );
         var1.drawBlurHudBooleanCheck(
            var14,
            var15,
            var12,
            var13,
            22.0F,
            var16,
            this.I1lIl1lIIl1l111lllIlIIlIIlI1(Color.Sa),
            this.IllIl11ll1I1111l1l11Il1lIl1l(),
            this.glow.isEnabled() && this.glow.isVisible()
         );
         var1.drawRoundedRect(var14, var15, var12, var13, var16, this.I1lIl1lIIl1l111lllIlIIlIIlI1(var4.getHudBackground().lI11lIl11Il11111llll()));
         var1.pushMatrix();
         var1.getMatrices().translate(var11, var15 + (var13 - 1.0F - var5.height()) / 2.0F);
         var1.drawText(var5, var10, 0.0F, 0.0F, this.I1lIl1lIIl1l111lllIlIIlIIlI1(var4.getTextEnable().lI11lIl11Il11111llll()).II11IllIIll1Ill1llIIlllIlI());
         var1.popMatrix();
         this.pop(var1);
      }
   }

   public float getSize() {
      if (__avt == 23070) {
         return this.scaleSetting.IlIIl1IIl1IlI1IIl1Il1();
      } else {
         throw new IllegalStateException();
      }
   }

   private String lI1llIl1lllIl111Il11l(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         ItemEnchantmentsComponent var2 = (ItemEnchantmentsComponent)var1.get(DataComponentTypes.ENCHANTMENTS);
         if (var2 != null && !var2.isEmpty()) {
            ArrayList var3 = new ArrayList(var2.getEnchantments());
            var3.sort(Comparator.comparingInt(var2::getLevel).reversed());
            StringBuilder var4 = new StringBuilder();
            int var5 = 0;

            for (RegistryEntry var7 : var3) {
               if (var5 == 4) {
                  var4.append(" +").append(var3.size() - var5);
                  break;
               }

               if (var5 > 0) {
                  var4.append(' ');
               }

               var4.append(MojangApi(var7)).append(var2.getLevel(var7));
               var5++;
            }

            for (String var9 : ll1111II11lIlIlI1l1ll1l11II1(var1)) {
               var4.append(' ').append(var9);
            }

            return var4.isEmpty() ? null : var4.toString();
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private EntityESP() {
   }

   private void l1I1IlllIlI(CustomDrawContext var1, float var2, float var3, Color var4) {
      float var5 = 0.8F;
      float var6 = 1.5F;

      for (int var7 = 0; var7 < 2; var7++) {
         for (int var8 = 0; var8 < 3; var8++) {
            var1.drawRect(var2 - var6 / 2.0F - var5 / 2.0F + var7 * var6, var3 - (2 - var8) * var6 - var5, var5, var5, var4);
         }
      }
   }

   private Vec3d l1IIlIllI1I1I1l1() {
      float var1 = GC.gameRenderer.getCamera().getPitch();
      float var2 = GC.gameRenderer.getCamera().getYaw();
      double var3 = Math.toRadians(var1);
      double var5 = Math.toRadians(var2);
      return new Vec3d(-Math.sin(var5) * Math.cos(var3), -Math.sin(var3), Math.cos(var5) * Math.cos(var3));
   }

   private void pop(CustomDrawContext var1) {
      if (var1 != null) {
         try {
            var1.popMatrix();
         } catch (Exception var3) {
            System.out.println("Строка  91 " + var3.getMessage());
         }
      }
   }

   private float II1Il11l111II11IIl(Font var1, Font var2, String var3, String var4) {
      return 8.0F + var1.width(var3) + 2.0F + var2.width(var4);
   }

   private void ll1I11ll1llIIlIlII1llIl11llIl() {
      long var1 = System.currentTimeMillis();
      if (GC.world != null) {
         for (Entity var4 : GC.world.getEntities()) {
            if (var4 instanceof PlayerEntity var5) {
               if (!lIl1lIll1IllIllllIl.CloudAvatarApi(var5.getId())) {
                  EntityESP.l1lll11l1l var10 = this.l1I1lI1I11(var5);
                  if (var10 != null) {
                     this.eh.put(var10.key(), new EntityESP.l1IIl11lI(var10, var1));
                  }
               }
            } else if (var4 instanceof MobEntity var6) {
               EntityESP.l1lll11l1l var12 = this.II1Il11l111II11IIl(var6);
               if (var12 != null) {
                  this.eh.put(var12.key(), new EntityESP.l1IIl11lI(var12, var1));
               }
            } else if (var4 instanceof TntEntity var7) {
               EntityESP.l1lll11l1l var13 = this.IllI1l1l1(var7);
               if (var13 != null) {
                  this.eh.put(var13.key(), new EntityESP.l1IIl11lI(var13, var1));
               }
            } else if (var4 instanceof AbstractMinecartEntity var8) {
               EntityESP.l1lll11l1l var14 = this.II1Il11l111II11IIl(var8);
               if (var14 != null) {
                  this.eh.put(var14.key(), new EntityESP.l1IIl11lI(var14, var1));
               }
            } else if (var4 instanceof ItemEntity var9) {
               EntityESP.l1lll11l1l var15 = this.l1lll11l1l(var9);
               if (var15 != null) {
                  this.eh.put(var15.key(), new EntityESP.l1IIl11lI(var15, var1));
               }
            }
         }
      }

      this.IlllIl1IIII(var1);
      long var11 = (long)(this.removeHiddenPlayerDelay.IlIIl1IIl1IlI1IIl1Il1() * 50.0F);
      this.eh.values().removeIf(var4x -> var1 - var4x.IIIIll1l1l1l() > (var4x.fF.fd ? var11 : 200L));
      this.ei = new ArrayList<>(this.eh.values());
      this.ej = Long.MIN_VALUE;
   }

   private EntityESP.l1lll11l1l IllI1l1l1(TntEntity var1) {
      if (!this.doField.lIl1I1I1l1Il("TNT")) {
         return null;
      }

      Vec3d var2 = lIlIIlI1IlllI11.StoreManager(var1);
      Box var3 = var1.getBoundingBox().offset(var2.subtract(var1.getEntityPos()));
      return new EntityESP.l1lll11l1l(
         "tnt:" + var1.getUuidAsString(),
         var1.getDisplayName(),
         false,
         false,
         false,
         false,
         true,
         false,
         false,
         var3,
         -1.0F,
         var1.getFuse(),
         List.of(),
         List.of(),
         null,
         var1,
         null
      );
   }

   public boolean IlIlII1l1lI1I1l1III1llllI1111(double var1, double var3) {
      if (this.dX == null) {
         return false;
      }

      EntityESP.lIIl11l111lIIl1ll var5 = this.Illll1l1l1Il(var1, var3);
      if (var5 != null && var5 != this.dX) {
         ArrayList var6 = new ArrayList<>(this.I1I11lI1lI1I1());
         int var7 = var6.indexOf(this.dX);
         int var8 = var6.indexOf(var5);
         if (var7 >= 0 && var8 >= 0) {
            var6.set(var7, var5);
            var6.set(var8, this.dX);
            this.I1Il11IlI(var6);
         }
      }

      return true;
   }

   private float II1Il11l111II11IIl(
      CustomDrawContext var1,
      float var2,
      float var3,
      Text var4,
      Identifier var5,
      String var6,
      Color var7,
      String var8,
      List<ItemStack> var9,
      Color var10
   ) {
      return this.II1Il11l111II11IIl(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, 1.0F, null);
   }

   private static ListSetting II1Il11l111II11IIl(ListSetting var0, String... var1) {
      for (String var5 : var1) {
         ListSetting.II1Il11l111II11IIl var6 = var0.Il11llII1l1(var5);
         if (var6 != null) {
            var6.setEnabled(false);
         }
      }

      return var0;
   }

   private EntityESP.l1lll11l1l II1Il11l111II11IIl(MobEntity var1) {
      if (!this.doField.lIl1I1I1l1Il("module.entityESP.mobs")) {
         return null;
      }

      Vec3d var2 = lIlIIlI1IlllI11.StoreManager(var1);
      Box var3 = var1.getBoundingBox().offset(var2.subtract(var1.getEntityPos()));
      float var4 = IllIlII1l1IIII11lllll1III1.IlllIlllllllIIlI1lI11I11lIll(var1);
      return new EntityESP.l1lll11l1l(
         "mob:" + var1.getUuidAsString(),
         var1.getDisplayName() != null ? var1.getDisplayName() : var1.getName(),
         false,
         false,
         true,
         false,
         false,
         false,
         false,
         var3,
         var4,
         0,
         List.of(),
         List.of(),
         null,
         var1,
         null
      );
   }

   private Vec3d[] ItemFilter(Box var1) {
      try {
         return new Vec3d[]{
            new Vec3d(var1.minX, var1.minY, var1.minZ),
            new Vec3d(var1.minX, var1.maxY, var1.minZ),
            new Vec3d(var1.maxX, var1.minY, var1.minZ),
            new Vec3d(var1.maxX, var1.maxY, var1.minZ),
            new Vec3d(var1.minX, var1.minY, var1.maxZ),
            new Vec3d(var1.minX, var1.maxY, var1.maxZ),
            new Vec3d(var1.maxX, var1.minY, var1.maxZ),
            new Vec3d(var1.maxX, var1.maxY, var1.maxZ)
         };
      } catch (Exception var3) {
         System.out.println("getPoints err: " + var3.getMessage());
         return new Vec3d[8];
      }
   }

   private EntityESP.l1lll11l1l II1Il11l111II11IIl(AbstractMinecartEntity var1) {
      if (!this.dp.isEnabled()) {
         return null;
      }

      Vec3d var2 = lIlIIlI1IlllI11.StoreManager(var1);
      Box var3 = var1.getBoundingBox().offset(var2.subtract(var1.getEntityPos()));
      return new EntityESP.l1lll11l1l(
         "minecart:" + var1.getUuidAsString(),
         var1.getDisplayName() != null ? var1.getDisplayName() : var1.getName(),
         false,
         false,
         true,
         false,
         false,
         false,
         false,
         var3,
         -1.0F,
         0,
         List.of(),
         List.of(),
         null,
         var1,
         null
      );
   }

   private Text IlIlI1llIllllI1IlIlll1l11() {
      Color var1 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
         .MojangApi()
         .getCurrentStyle()
         .getTextSecondary()
         .lI11lIl11Il11111llll();
      return Text.literal("Diamond · Prot16").setStyle(Style.EMPTY.withColor(var1.II11IllIIll1Ill1llIIlllIlI()));
   }

   private boolean II1Il11l111II11IIl(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = this.scaleSetting.IlIIl1IIl1IlI1IIl1Il1() * var7;
      float var9 = var5 + (var1 - 20.0F - var5) * var8;
      float var10 = var5 + (var3 + 20.0F - var5) * var8;
      float var11 = var6 + (var2 - 20.0F - var6) * var8;
      float var12 = var6 + (var4 + 20.0F - var6) * var8;
      return var10 < 0.0F || var12 < 0.0F || var9 > GC.getWindow().getScaledWidth() || var11 > GC.getWindow().getScaledHeight();
   }

   private Identifier II1Il11l111II11IIl(EntityESP.l1lll11l1l var1) {
      return null;
   }

   private void IlllIl1IIII(long var1) {
      this.eh.entrySet().removeIf(var0 -> var0.getValue().llII1IlIl1l1l11l11ll11I1IlI1II().ll1l1IlIlI11l111l1());
      if (this.doField.lIl1I1I1l1Il("module.entityESP.friends") && GC.world != null && GC.getNetworkHandler() != null) {
         CloudManager var3 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().FriendPreferences();
         if (var3 != null && var3.RenderScreenEvent()) {
            String var4 = var3.IllllI1lIIIIl1I1lll111();
            String var5 = var3.IIIlIIllI1I1lI111I11lIl1lIIl();
            HashSet var6 = null;

            for (I1lIl1lIIl1l111lllIlIIlIIlI1 var8 : var3.state().l111lIIIIIll11lI1l1lI1llIII()) {
               if (var8.I1lIIII1III1lIlIl1l(var4, var5) && var1 - var8.lIl1lIll1IllIllllIl() <= 10000L) {
                  String var9 = var8.CosmeticsCatalog();
                  if (var9 != null && !var9.isBlank() && !var3.prefs().CloudPresence(var8.username())) {
                     if (var6 == null) {
                        var6 = new HashSet();

                        for (PlayerEntity var11 : GC.world.getPlayers()) {
                           var6.add(var11.getGameProfile().name().toLowerCase(Locale.ROOT));
                        }
                     }

                     if (!var6.contains(var9.toLowerCase(Locale.ROOT))) {
                        Vec3d var13 = var8.lII1lll1l1lI1II1IIIllII();
                        if (var13 != null) {
                           Box var14 = new Box(var13.x - 0.3, var13.y, var13.z - 0.3, var13.x + 0.3, var13.y + 1.8, var13.z + 0.3);
                           EntityESP.l1lll11l1l var12 = new EntityESP.l1lll11l1l(
                              "cloud-player:" + var8.uid(),
                              Text.literal(var9),
                              true,
                              true,
                              false,
                              false,
                              false,
                              true,
                              false,
                              var14,
                              var8.I111II1l11(),
                              0,
                              List.of(),
                              IllI1l1l1(var8),
                              null,
                              null,
                              var8
                           );
                           this.eh.put(var12.key(), new EntityESP.l1IIl11lI(var12, var1));
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private Text II1Il11l111II11IIl_R1(EntityESP.l1lll11l1l var1) {
      return null;
   }

   private long lllllII1l1I11IlI11l1lll() {
      long var1 = GC.world == null ? 0L : GC.world.getTime();
      long var3 = Float.floatToIntBits(GC.getRenderTickCounter().getTickProgress(false)) & 4294967295L;
      return var1 << 32 ^ var3;
   }

   private void IllI1l1l1(CustomDrawContext var1, float var2, float var3, float var4, float var5, float var6) {
      if (var1 != null) {
         try {
            float var7 = this.scaleSetting.IlIIl1IIl1IlI1IIl1Il1() * var6;
            var1.pushMatrix();
            var1.getMatrices().translate(var2, var3);
            var1.getMatrices().scale(var4 * var7, var5 * var7);
            var1.getMatrices().translate(-var2, -var3);
         } catch (Exception var8) {
            System.out.println("Строка  82 " + var8.getMessage());
         }
      }
   }

   public float CloudSocial(Vec3d var1) {
      float var2 = this.tagMinScale.IlIIl1IIl1IlI1IIl1Il1();
      if (!(var2 >= 0.999F) && var1 != null && GC.gameRenderer.getCamera() != null) {
         Vec3d var3 = GC.gameRenderer.getCamera().getCameraPos();
         double var4 = Math.sqrt(var1.squaredDistanceTo(var3));
         return var4 <= 8.0 ? 1.0F : (float)MathHelper.clamp(Math.sqrt(8.0 / var4), var2, 1.0);
      } else {
         return 1.0F;
      }
   }

   private void l1I1IlllIlI(CustomDrawContext var1, float var2, float var3) {
      if (!(this.dZ <= 0.01F)) {
         ZenithStyle var4 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
         Color var5 = var4.getPrimaryColor().lI11lIl11Il11111llll();

         for (Entry var7 : this.dR.entrySet()) {
            float[] var8 = (float[])var7.getValue();
            boolean var9 = var7.getKey() == this.dY;
            float var10 = MathHelper.lerp(0.25F, this.ea.getOrDefault(var7.getKey(), 0.0F), var9 ? 1.0F : 0.35F);
            this.ea.put((EntityESP.lIIl11l111lIIl1ll)var7.getKey(), var10);
            float var11 = var10 * this.dZ * this.previewAlpha;
            if (!(var11 <= 0.01F)) {
               float var12 = this.ed.getOrDefault(var7.getKey(), var8[0]);
               var1.drawRect(var12 + 3.5F, var2 + 14.0F - 1.0F, Math.max(2.0F, var8[2] - 3.5F), 0.8F, var5.I1lllIIlIlll(var11));
               this.l1I1IlllIlI(var1, var12 + var8[2] / 2.0F, var3 - 1.5F - 1.5F * var10, var5.I1lllIIlIlll(var11));
            }
         }
      }
   }

   public void lIIl1I11llI1llI() {
      this.dX = null;
   }

   private static List<EntityESP.lIIl11l111lIIl1ll> I1lI1111lIIIIlIIlI1IIIlIII1I(String var0) {
      ArrayList var1 = new ArrayList(EntityESP.lIIl11l111lIIl1ll.values().length);
      if (var0 != null) {
         for (String var5 : var0.split(",")) {
            try {
               EntityESP.lIIl11l111lIIl1ll var6 = EntityESP.lIIl11l111lIIl1ll.valueOf(var5.strip().toUpperCase(Locale.ROOT));
               if (!var1.contains(var6)) {
                  var1.add(var6);
               }
            } catch (IllegalArgumentException var7) {
            }
         }
      }

      for (EntityESP.lIIl11l111lIIl1ll var11 : EntityESP.lIIl11l111lIIl1ll.values()) {
         if (!var1.contains(var11)) {
            var1.add(var11);
         }
      }

      return List.copyOf(var1);
   }

   private EntityESP.l1lll11l1l l1I1lI1I11(PlayerEntity var1) {
      boolean var2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1l1I1I1II1Il1l1lI(var1.getName().getString());
      if (var2 && !this.doField.lIl1I1I1l1Il("module.entityESP.friends")) {
         return null;
      }

      if (!var2) {
         boolean var3 = IllIlII1l1IIII11lllll1III1.JsonFileUtils(var1) == 0.0F;
         if (var3 && !this.doField.lIl1I1I1l1Il("module.entityESP.noArmor")) {
            return null;
         }

         if (!var3 && !this.doField.lIl1I1I1l1Il("module.entityESP.players")) {
            return null;
         }
      }

      Vec3d var10 = lIlIIlI1IlllI11.StoreManager(var1);
      Box var4 = var1.getBoundingBox().offset(var10.subtract(var1.getEntityPos()));
      float var5 = IllIlII1l1IIII11lllll1III1.IlllIlllllllIIlI1lI11I11lIll(var1);
      ArrayList var6 = new ArrayList();
      l1l11l1I1l1II1llII1I11.UserSearchApi(var1).forEach(var6::add);
      ArrayList var7 = new ArrayList();
      var7.add(var1.getOffHandStack());
      var7.addAll(l1l11l1I1l1II1llII1I11.lIIll1llIll11I11Il(var1));
      var7.add(var1.getMainHandStack());

      for (ItemStack var9 : var7) {
         IIlIIllIIlIIlIIIl.l1I1IlllIlI(var1, var9);
      }

      return new EntityESP.l1lll11l1l(
         "player:" + var1.getUuidAsString(),
         StreamerMode.IlIII1IIlIlll.l1I1IlllIlI(var1.getDisplayName() != null ? var1.getDisplayName() : var1.getName(), var1.getGameProfile().name()),
         var2,
         true,
         false,
         false,
         false,
         false,
         var1 == GC.player,
         var4,
         var5,
         0,
         var6,
         var7,
         null,
         var1,
         null
      );
   }

   private Identifier l1lll11l1l(EntityESP.l1lll11l1l var1) {
      if (var1.II1Il1lII111lIIl1lIlllII1II() instanceof AbstractClientPlayerEntity var2 && var2.getSkin() != null) {
         return var2.getSkin().body().texturePath();
      } else {
         return var1.l11IllI11IlIl1I1111llll1l() ? DefaultSkinHelper.getSteve().body().texturePath() : null;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public float I1I11lIII111lIll1(float var1) {
      return 0.15F * var1 + 1.0F;
   }

   private static List<ItemStack> lllI1IIllI1II1(List<ItemStack> var0) {
      return var0 != null && var0.size() >= 5 ? var0.subList(1, 5) : List.of();
   }

   private void l1I1IlllIlI(CustomDrawContext var1, float var2, float var3, ZenithStyle var4) {
      float var5 = 7.0F;
      var1.drawRect(
         var2, var3 + (14.0F - var5) / 2.0F, 1.0F, var5, this.I1lIl1lIIl1l111lllIlIIlIIlI1(var4.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(0.45F))
      );
   }

   private List<EntityESP.l1IIl11lI> III1II111IllI() {
      if (GC.world == null) {
         if (!this.ei.isEmpty()) {
            this.eh.clear();
            this.ei = List.of();
         }

         return this.ei;
      } else {
         long var1 = this.lllllII1l1I11IlI11l1lll();
         if (var1 != this.ej) {
            this.ej = var1;
            int var3 = 0;

            for (int var4 = this.ei.size(); var3 < var4; var3++) {
               this.ei.get(var3).llII1IlIl1l1l11l11ll11I1IlI1II().I1IIl11lI1IlIl11II1Il1llllll();
            }
         }

         return this.ei;
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      this.ll1I11ll1llIIlIlII1llIl11llIl();
      if (++this.eq >= 20) {
         this.eq = 0;
         ep.clear();
      }
   }

   private EntityESP.II1Il11l111II11IIl I1IIIIl1lIIlI1Il1lIl1lIII1lI(ItemStack var1) {
      EntityESP.l1I1IlllIlI var2 = this.IIIlIIllI1I1lI111I11lIl1lIIl(var1);
      String var3 = var2.IlIIIIlIIIlI();
      MutableText var4 = null;
      if (var3 == null) {
         MutableText var5 = var1.getName().copy();
         String var6 = var5.getString();
         if (!var6.isEmpty() && var6.endsWith(" ")) {
            var5 = I1lII1l11IIIlI.lIIl11l111lIIl1ll(var5, "");
         }

         var4 = var5;
      }

      return new EntityESP.II1Il11l111II11IIl(var1, var4, var3, var2.Illl111lI1ll1I1());
   }

   private static List<String> ll1111II11lIlIlI1l1ll1l11II1(ItemStack var0) {
      ArrayList var1 = new ArrayList();

      for (String var3 : llI11Il1II1ll1I1IIIII11.Animation(var0)) {
         int var4 = var3.lastIndexOf(58);
         if (var4 > 0) {
            String var5 = var3.substring(0, var4);
            if (!var5.startsWith("minecraft:")) {
               int var6 = 1;

               try {
                  var6 = Integer.parseInt(var3.substring(var4 + 1));
               } catch (NumberFormatException var8) {
               }

               var1.add(I11IlIlI1II111IIIlIIlI1l(var5) + (var6 > 1 ? String.valueOf(var6) : ""));
            }
         }
      }

      return var1;
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      boolean var2 = this.dr.lIl1I1I1l1Il("module.entityESP.boxes");
      boolean var3 = this.dr.lIl1I1I1l1Il("Tracers");
      if (var2 || var3) {
         try {
            Vec3d var4 = var3
               ? new Vec3d(0.0, 0.0, 75.0)
                  .rotateX(-((float)Math.toRadians(GC.gameRenderer.getCamera().getPitch())))
                  .rotateY(-((float)Math.toRadians(GC.gameRenderer.getCamera().getYaw())))
                  .add(FreeCam.Il1II11llI1111llll.IIll1llIllIl1())
               : null;

            for (EntityESP.l1IIl11lI var6 : this.III1II111IllI()) {
               EntityESP.l1lll11l1l var7 = var6.llII1IlIl1l1l11l11ll11I1IlI1II();
               if ((var7.l11IllI11IlIl1I1111llll1l() || var7.IIll1I11lI11I1llIlII1l()) && (!var7.l11IllI11IlIl1I1111llll1l() || !var7.I1Il1l1Ill1111I())) {
                  try {
                     if (var2) {
                        if (var7.II1lll1lllll()) {
                           l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
                              var7.lIl1llIIlIlIlI111I(),
                              org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
                                 .MojangApi()
                                 .getCurrentStyle()
                                 .getFriendColor()
                                 .lI11lIl11Il11111llll()
                                 .II11IllIIll1Ill1llIIlllIlI(),
                              1.0F
                           );
                        } else {
                           l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
                              var7.lIl1llIIlIlIlI111I(),
                              org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(0).I1lllIIlIlll(0.7F).II11IllIIll1Ill1llIIlllIlI(),
                              org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(180).II11IllIIll1Ill1llIIlllIlI(),
                              1.0F
                           );
                        }
                     }

                     if (var3) {
                        l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
                           var4,
                           var7.lIl1llIIlIlIlI111I().getCenter(),
                           org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(0).II11IllIIll1Ill1llIIlllIlI(),
                           1.5F,
                           false
                        );
                     }
                  } catch (Exception var9) {
                     System.out.println("ESP 3D render error: " + var9.getMessage());
                  }
               }
            }
         } catch (Exception var10) {
            System.out.println("ESP 3D loop error: " + var10.getMessage());
         }
      }
   }

   public final boolean I1lI1111lIIIIlIIlI1IIIlIII1I() {
      return false;
   }

   private float Illll1l1l1Il(Box var1) {
      return (float)var1.getLengthY();
   }

   private static <ratioSetting extends Setting> ratioSetting IllI1l1l1(ratioSetting var0) {
      var0.setVisible(() -> false);
      return (ratioSetting)var0;
   }

   @Generated
   public BooleanSetting I11ll1IllI11Il1() {
      return this.blur;
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, EntityESP.l1lll11l1l var2) {
      if (var2 != null && var1 != null) {
         if (!var2.I1Il1l1Ill1111I() || !GC.options.getPerspective().isFirstPerson()) {
            try {
               Box var3 = var2.lIl1llIIlIlIlI111I();
               Vec3d var4 = new Vec3d(var3.getCenter().x, var3.maxY + 0.15F, var3.getCenter().z);
               if (!this.CaptchaLogger(var4)) {
                  return;
               }

               Vec3d var5 = ll1IIIII1I11l11.lllI1l1lllIl1l1(var4);
               if (var5 == null || var5.z <= 0.0) {
                  return;
               }

               ZenithStyle var6 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
               boolean var7 = var2.II1lll1lllll();
               Text var8 = var2.name() != null ? var2.name() : Text.of("unknown");
               Object var9 = (!var7 || !NameProtect.IIIlIlIl11I1lllIIlIIIIII.isEnabled() || !NameProtect.IIIlIlIl11I1lllIIlIIIIII.lIlI11l11Il111IlIIll11())
                     && !var2.fi
                  ? var8
                  : Text.literal(NameProtect.l11l1IllI111IIIII());
               float var10 = var2.I111II1l11();
               if (!var2.fv) {
                  var2.fw = var2.IIlIlIl1I1lIIll1IIlllIl1ll11()
                     ? this.II1lllIl11I1(var2.IlIlI11I1I111IIIIlIlI1II11I1II())
                     : (var10 >= 0.0F ? IllIlII1l1IIII11lllll1III1.Il11lIll1lIl1l1IIll(var10) : null);
                  var2.fv = true;
               }

               String var11 = var2.fw;
               Color var12 = var2.IIlIlIl1I1lIIll1IIlllIl1ll11()
                  ? var6.getPrimaryColor().lI11lIl11Il11111llll()
                  : (var10 >= 0.0F ? this.Ill1I111I1l1(var10) : var6.getTextEnable().lI11lIl11Il11111llll());
               Color var13 = var7
                  ? var6.getFriendColor().lI11lIl11Il11111llll().IIIIlIllI1111I1lIl(0.5F)
                  : var6.getHudBackground().lI11lIl11Il11111llll();
               float var14 = this.II1Il11l111II11IIl_R2(var2);
               this.II1Il11l111II11IIl(
                  var1,
                  (float)var5.x,
                  (float)var5.y - 1.0F,
                  (Text)var9,
                  this.l1lll11l1l(var2),
                  var11,
                  var12,
                  this.dr.lIl1I1I1l1Il("module.entityESP.ping") ? this.lIIl11l111lIIl1ll(var2) : null,
                  this.dr.lIl1I1I1l1Il("module.entityESP.armor") ? this.IlII1lII1lIIIll(lllI1IIllI1II1(var2.lI1III1lIl1Il1ll1Il1())) : List.of(),
                  var13,
                  var14,
                  this.dr.lIl1I1I1l1Il("module.entityESP.armorText") ? this.l1I1IlllIlI(var2) : null
               );
            } catch (Exception var15) {
               System.out.println("renderNameTag err: " + var15.getMessage());
            }
         }
      }
   }

   private float II1Il11l111II11IIl(
      CustomDrawContext var1, float var2, float var3, Font var4, Font var5, String var6, String var7, Color var8, ZenithStyle var9
   ) {
      var2 += 3.5F;
      this.l1I1IlllIlI(var1, var2, var3, var9);
      var2 += 4.5F;
      var1.drawText(var4, var6, var2, var3 + (14.0F - var4.height()) / 2.0F, this.I1lIl1lIIl1l111lllIlIIlIIlI1(var8));
      var2 += var4.width(var6) + 2.0F;
      var1.drawText(var5, var7, var2, var3 + (14.0F - var5.height()) / 2.0F, this.I1lIl1lIIl1l111lllIlIIlIIlI1(var8));
      return var2 + var5.width(var7);
   }

   public static float lIlIll1IIIII1IIIIII1I11IIIlIII() {
      return Math.max(Fonts.NEW_MEDIUM.getFont(6.5F).height(), 10.4F) + GuiStyle.PADDING.intValue();
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.eh.clear();
      this.ei = List.of();
   }

   private EntityESP.lIIl11l111lIIl1ll Illll1l1l1Il(double var1, double var3) {
      if (!this.dR.isEmpty() && !Double.isNaN(var1) && !Double.isNaN(var3)) {
         float var5 = this.dT + (float)(var1 - this.dT) / this.dS;
         float var6 = this.dU + (float)(var3 - this.dU) / this.dS;

         for (Entry var8 : this.dR.entrySet()) {
            float[] var9 = (float[])var8.getValue();
            if (var5 >= var9[0] && var5 <= var9[0] + var9[2] && var6 >= var9[1] && var6 <= var9[1] + 14.0F) {
               return (EntityESP.lIIl11l111lIIl1ll)var8.getKey();
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private float IllI1l1l1(CustomDrawContext var1, float var2, float var3, String var4) {
      ZenithStyle var5 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      this.dQ = true;

      try {
         return this.II1Il11l111II11IIl(
            var1,
            var2,
            var3,
            Text.literal(var4),
            this.llllIIIlll1111I(),
            IllIlII1l1IIII11lllll1III1.Il11lIll1lIl1l1IIll(20.0F),
            this.Ill1I111I1l1(20.0F),
            this.dr.lIl1I1I1l1Il("module.entityESP.ping") ? "12ms" : null,
            this.dr.lIl1I1I1l1Il("module.entityESP.armor") ? this.IlII1lII1lIIIll(lllI1IIllI1II1(this.lll1Ill11lI1I1l11llll1l1())) : List.of(),
            var5.getHudBackground().lI11lIl11Il11111llll(),
            1.0F,
            this.dr.lIl1I1I1l1Il("module.entityESP.armorText") ? this.IlIlI1llIllllI1IlIlll1l11() : null
         );
      } finally {
         this.dQ = false;
      }
   }

   public boolean lIIII11l11Il1I() {
      return this.gradient.isEnabled();
   }

   private void pushCenteredScale(CustomDrawContext var1, float var2, float var3, float var4, float var5) {
      this.IllI1l1l1(var1, var2, var3, var4, var5, 1.0F);
   }

   private void l1lll11l1l(CustomDrawContext var1, float var2, float var3, float var4) {
      float var5 = (float)Math.toRadians(28.0);
      float var6 = (float)Math.toRadians(18.0);
      float var7 = (float)Math.cos(var5);
      float var8 = (float)Math.sin(var5);
      float var9 = (float)Math.cos(var6);
      float var10 = (float)Math.sin(var6);
      float var11 = 0.3F;
      float[][] var12 = new float[][]{
         {-var11, 0.0F, -var11},
         {var11, 0.0F, -var11},
         {0.3F, 0.0F, 0.3F},
         {-var11, 0.0F, var11},
         {-var11, 1.8F, -var11},
         {var11, 1.8F, -var11},
         {0.3F, 1.8F, 0.3F},
         {-var11, 1.8F, var11}
      };
      float[][] var13 = new float[8][2];

      for (int var14 = 0; var14 < 8; var14++) {
         float var15 = var12[var14][0] * var7 + var12[var14][2] * var8;
         float var16 = -var12[var14][0] * var8 + var12[var14][2] * var7;
         var13[var14][0] = var2 + var15 * var4;
         var13[var14][1] = var3 - (var12[var14][1] * var9 - var16 * var10) * var4;
      }

      Color var19 = this.I1lIl1lIIl1l111lllIlIIlIIlI1(
         org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(0).I1lllIIlIlll(0.7F)
      );
      Color var20 = this.gradient.isEnabled()
         ? this.I1lIl1lIIl1l111lllIlIIlIIlI1(org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(180).I1lllIIlIlll(0.7F))
         : var19;
      Color var21 = this.gradient.isEnabled()
         ? this.I1lIl1lIIl1l111lllIlIIlIIlI1(org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).I1lllIIlIlll(0.7F))
         : var19;

      for (int var17 = 0; var17 < 4; var17++) {
         int var18 = (var17 + 1) % 4;
         this.II1Il11l111II11IIl(var1, var13[var17][0], var13[var17][1], var13[var18][0], var13[var18][1], 1.0F, var19);
         this.II1Il11l111II11IIl(var1, var13[var17 + 4][0], var13[var17 + 4][1], var13[var18 + 4][0], var13[var18 + 4][1], 1.0F, var20);
         this.II1Il11l111II11IIl(var1, var13[var17][0], var13[var17][1], var13[var17 + 4][0], var13[var17 + 4][1], 1.0F, var21);
      }
   }

   @Generated
   public BooleanSetting lllIl1IIlI1I1lII() {
      return this.glow;
   }

   private List<EntityESP.lIIl11l111lIIl1ll> I1I11lI1lI1I1() {
      String var1 = this.dM.getValue();
      if (this.dO == null || !Objects.equals(var1, this.dP)) {
         this.dP = var1;
         this.dO = I1lI1111lIIIIlIIlI1IIIlIII1I(var1);
      }

      return this.dO;
   }

   private void IllI1l1l1(EntityESP.l1lll11l1l var1) {
      var1.ft = null;
      var1.fu = false;
      List var2 = var1.lI1III1lIl1Il1ll1Il1();
      if (var2 != null && var2.size() >= 5) {
         LinkedHashSet var3 = new LinkedHashSet();
         LinkedHashSet var4 = new LinkedHashSet();

         for (int var5 = 1; var5 <= 4; var5++) {
            ItemStack var6 = (ItemStack)var2.get(var5);
            if (var6 != null && !var6.isEmpty()) {
               String var7 = this.IIIl1l1l1lI11II(var6);
               if (var7 == null) {
                  var7 = this.Il1ll1Il1I1IlII1(var6);
               }

               if (var7 == null) {
                  var7 = llI11Il1II1ll1I1IIIII11.I1lIIII1III1lIlIl1l(var6);
               }

               String var8 = var7;
               if (var8 != null) {
                  var3.add(var8);
               } else {
                  String var9 = ll1I1I1Il1l111l1I11Ill11I11l1(var6);
                  if (var9 != null) {
                     var4.add(var9);
                  }
               }
            }
         }

         LinkedHashSet var14 = var3.isEmpty() ? var4 : var3;
         if (!var14.isEmpty()) {
            StringBuilder var15 = new StringBuilder();
            int var16 = 0;

            for (String var19 : var14) {
               if (var16 == 2) {
                  var15.append(" …");
                  break;
               }

               if (var16 > 0) {
                  var15.append(" · ");
               }

               var15.append(var19);
               var16++;
            }

            int var18 = 0;

            for (int var20 = 1; var20 <= 4; var20++) {
               ItemStack var10 = (ItemStack)var2.get(var20);
               if (var10 != null && !var10.isEmpty()) {
                  ItemEnchantmentsComponent var11 = (ItemEnchantmentsComponent)var10.get(DataComponentTypes.ENCHANTMENTS);
                  if (var11 != null && !var11.isEmpty()) {
                     for (RegistryEntry var13 : var11.getEnchantments()) {
                        if (var13.getKey().map(var0 -> var0.getValue().getPath()).orElse("").equals("protection")) {
                           var18 += var11.getLevel(var13);
                        }
                     }
                  }
               }
            }

            if (var18 > 0) {
               var15.append(" · Prot").append(var18);
            }

            var1.ft = var15.toString();
            var1.fu = !var3.isEmpty();
         }
      }
   }

   private List<ItemStack> lll1Ill11lI1I1l11llll1l1() {
      if (this.dK.isEmpty()) {
         this.dK.add(new ItemStack(Items.TOTEM_OF_UNDYING));
         this.dK.add(new ItemStack(Items.DIAMOND_BOOTS));
         this.dK.add(new ItemStack(Items.DIAMOND_LEGGINGS));
         this.dK.add(new ItemStack(Items.DIAMOND_CHESTPLATE));
         this.dK.add(new ItemStack(Items.DIAMOND_HELMET));
         this.dK.add(new ItemStack(Items.DIAMOND_SWORD));
      }

      return this.dK;
   }

   private Text l1I1IlllIlI(EntityESP.l1lll11l1l var1) {
      if (var1 != null && var1.l11IllI11IlIl1I1111llll1l()) {
         if (!var1.fr) {
            this.IllI1l1l1(var1);
            var1.fr = true;
         }

         if (var1.ft == null) {
            return null;
         }

         Color var2 = !var1.fu
            ? org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle().getTextSecondary().lI11lIl11Il11111llll()
            : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90);
         return Text.literal(var1.ft).setStyle(Style.EMPTY.withColor(var2.II11IllIIll1Ill1llIIlllIlI()));
      } else {
         return null;
      }
   }

   private EntityESP.l1lll11l1l l1lll11l1l(ItemEntity var1) {
      if (var1.getStack().isEmpty()) {
         return null;
      }

      llI11Il1II1ll1I1IIIII11.l1IIl11lI(var1.getStack());
      if (!this.doField.lIl1I1I1l1Il("module.entityESP.droppedItems")) {
         return null;
      }

      Vec3d var2 = lIlIIlI1IlllI11.StoreManager(var1);
      Box var3 = var1.getBoundingBox().offset(var2.subtract(var1.getEntityPos()));
      return new EntityESP.l1lll11l1l(
         "item:" + var1.getUuidAsString(),
         var1.getStack().getCustomName() != null ? var1.getStack().getCustomName() : var1.getName(),
         false,
         false,
         false,
         true,
         false,
         false,
         false,
         var3,
         -1.0F,
         0,
         List.of(),
         List.of(),
         var1.getStack().copy(),
         var1,
         null
      );
   }

   private boolean IllIl11ll1I1111l1l11Il1lIl1l() {
      return this.blur.isEnabled() && this.blur.isVisible();
   }

   private Vector4d l1IIl11lI(EntityESP.l1lll11l1l var1) {
      if (var1.fy != this.el || var1.fz != var1.lIl1llIIlIlIlI111I()) {
         var1.fy = this.el;
         var1.fz = var1.lIl1llIIlIlIlI111I();
         var1.fA = this.l11IllI1I11(var1.lIl1llIIlIlIlI111I());
      }

      return var1.fA;
   }

   private static ItemStack stackOf(I111IIll11l.Animation var0) {
      if (var0 != null && !var0.isEmpty()) {
         Identifier var1 = Identifier.tryParse(var0.RotationManager());
         if (var1 != null && Registries.ITEM.containsId(var1)) {
            Item var2 = (Item)Registries.ITEM.get(var1);
            if (var2 == Items.AIR) {
               return ItemStack.EMPTY;
            }

            ItemStack var3 = new ItemStack(var2, Math.max(1, Math.min(127, var0.count())));
            if (var0.IlI1111II1l1lI() > 0) {
               var3.setDamage(var0.IlI1111II1l1lI());
            }

            return var3;
         } else {
            return ItemStack.EMPTY;
         }
      } else {
         return ItemStack.EMPTY;
      }
   }

   public boolean llIII1111ll1llIIll1111lI() {
      return this.isEnabled() && this.dr.lIl1I1I1l1Il("module.entityESP.names");
   }

   private Identifier llllIIIlll1111I() {
      ClientPlayerEntity var2 = GC.player;
      if (var2 instanceof AbstractClientPlayerEntity) {
         ClientPlayerEntity var1 = var2;
         if (var1.getSkin() != null) {
            return var1.getSkin().body().texturePath();
         }
      }

      return DefaultSkinHelper.getSteve().body().texturePath();
   }

   public void II1Il11l111II11IIl(CustomDrawContext var1, float var2, float var3, ItemStack var4, Text var5, float var6) {
      if (var1 != null && var5 != null) {
         ZenithStyle var7 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
         Font var8 = Fonts.NEW_MEDIUM.getFont(6.5F);
         boolean var9 = var4 != null && !var4.isEmpty();
         float var10 = GuiStyle.PADDING.intValue();
         float var11 = lIlIll1IIIII1IIIIII1I11IIIlIII();
         float var12 = var10 + (var9 ? 10.4F + var10 : 0.0F) + var8.width(var5) + var10;
         float var13 = var2 - var12 / 2.0F;
         float var14 = var3 - var11;
         if (!this.II1Il11l111II11IIl(var13, var14, var13 + var12, var3, var2, var3, var6)) {
            this.IllI1l1l1(var1, var2, var3, 1.0F, 1.0F, var6);
            org.zenith.utility.render.display.base.II1Il11l111II11IIl var15 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
               Interface.IlIll1l111II1I() / 2.0F
            );
            var1.drawBlurHudBooleanCheck(
               var13,
               var14,
               var12,
               var11,
               22.0F,
               var15,
               Color.Sa,
               this.blur.isEnabled() && this.blur.isVisible(),
               this.glow.isEnabled() && this.glow.isVisible()
            );
            var1.drawRoundedRect(var13, var14, var12, var11, var15, var7.getHudBackground().lI11lIl11Il11111llll());
            var1.drawText(
               var8,
               var5,
               var13 + var10 + (var9 ? 10.4F + var10 : 0.0F),
               var14 + (var11 - var8.height()) / 2.0F,
               var7.getTextEnable().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI()
            );
            if (var9) {
               var1.pushMatrix();
               var1.getMatrices().translate(var13 + var10, var14 + (var11 - 10.4F) / 2.0F);
               var1.getMatrices().scale(0.65F, 0.65F);
               var1.drawItem(var4, 0, 0);
               var1.popMatrix();
            }

            this.pop(var1);
         }
      }
   }

   private float II1Il11l111II11IIl_R2(EntityESP.l1lll11l1l var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return var1 != null && var1.lIl1llIIlIlIlI111I() != null ? this.CloudSocial(var1.lIl1llIIlIlIlI111I().getCenter()) : 1.0F;
      }
   }

   private void l1I1IlllIlI(CustomDrawContext var1, EntityESP.l1lll11l1l var2) {
      if (var2 != null && var1 != null) {
         if (!var2.I1Il1l1Ill1111I() || !GC.options.getPerspective().isFirstPerson()) {
            try {
               Vector4d var3 = this.l1IIl11lI(var2);
               if (var3 == null) {
                  return;
               }

               this.II1Il11l111II11IIl(var1, var2.II1lll1lllll(), var3);
            } catch (Exception var4) {
               System.out.println("renderEntityBox err: " + var4.getMessage());
            }
         }
      }
   }

   @Override
   public ModulePreviewStage.Kind previewKind_R1() {
      return ModulePreviewStage.Kind.ENTITY;
   }

   private EntityESP.l1I1IlllIlI IIIlIIllI1I1lI111I11lIl1lIIl(ItemStack var1) {
      EntityESP.IllI1l1l1 var2 = EntityESP.IllI1l1l1.ll1II11l1lI1llI(var1);
      EntityESP.l1I1IlllIlI var3 = ep.get(var2);
      if (var3 == null) {
         String var4 = this.IIIl1l1l1lI11II(var1);
         if (var4 == null) {
            var4 = llI11Il1II1ll1I1IIIII11.I1lIIII1III1lIlIl1l(var1);
         }

         var3 = new EntityESP.l1I1IlllIlI(var4, this.lI1llIl1lllIl111Il11l(var1));
         if (ep.size() > 512) {
            ep.clear();
         }

         ep.put(var2, var3);
      }

      return var3;
   }

   private float II1Il11l111II11IIl(CustomDrawContext var1, float var2, float var3, List<ItemStack> var4, ZenithStyle var5) {
      var2 += 3.5F;
      this.l1I1IlllIlI(var1, var2, var3, var5);
      var2 += 4.5F;
      boolean var6 = this.previewAlpha < 0.999F;
      if (var6) {
         RenderState.IIlIlll11I1III1IIlIl111111ll(1.0F, 1.0F, 1.0F, this.previewAlpha);
      }

      try {
         for (ItemStack var8 : var4) {
            var1.pushMatrix();
            var1.getMatrices().translate(var2, var3 + 1.5F);
            var1.getMatrices().scale(0.6875F, 0.6875F);
            var1.drawItem(var8, 0, 0);
            var1.popMatrix();
            var2 += 11.0F;
         }
      } finally {
         if (var6) {
            RenderState.IIlIlll11I1III1IIlIl111111ll(1.0F, 1.0F, 1.0F, 1.0F);
         }
      }

      return var2;
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, EntityESP.l1lll11l1l var2, Vector4d var3) {
      if (var2 != null && var1 != null && var3 != null) {
         if (!var2.I1Il1l1Ill1111I() || !GC.options.getPerspective().isFirstPerson()) {
            if (!ll1IIIII1I11l11.II1Il11l111II11IIl(var3)) {
               if (!var2.IIlI11l111IlIlIll1Il11ll().isEmpty()) {
                  try {
                     float var4 = this.II1Il11l111II11IIl_R2(var2);
                     float var5 = (float)ll1IIIII1I11l11.l1I1IlllIlI(var3);
                     ZenithStyle var6 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
                     Font var7 = Fonts.NEW_MEDIUM.getFont(6.5F);
                     float var8 = var7.height() + GuiStyle.PADDING.intValue() + 1.0F;
                     float var9 = this.scaleSetting.IlIIl1IIl1IlI1IIl1Il1() * var4;
                     float var10 = (var8 + 2.0F) * var9;
                     int var11 = 0;

                     for (ItemStack var13 : var2.IIlI11l111IlIlIll1Il11ll()) {
                        if (var13 != null && !var13.isEmpty()) {
                           var11++;
                        }
                     }

                     float var32 = GC.getWindow().getScaledHeight() - var11 * var10 - 2.0F;
                     double var33 = Math.min(var3.w + 2.0, var32);
                     List var15 = var2.IIlI11l111IlIlIll1Il11ll();
                     EntityESP.II1Il11l111II11IIl[] var16 = var2.fq;
                     if (var16 == null || var16.length != var15.size()) {
                        var16 = var2.fq = new EntityESP.II1Il11l111II11IIl[var15.size()];
                     }

                     for (int var17 = 0; var17 < var15.size(); var17++) {
                        ItemStack var18 = (ItemStack)var15.get(var17);
                        if (var18 != null && !var18.isEmpty()) {
                           try {
                              EntityESP.II1Il11l111II11IIl var19 = var16[var17];
                              if (var19 == null || var19.lll1IIIlIl1lIllll11ll() != var18) {
                                 var19 = var16[var17] = this.I1IIIIl1lIIlI1Il1lIl1lIII1lI(var18);
                              }

                              String var21 = var19.IlIIIIlIIIlI();
                              MutableText var20;
                              if (var21 != null) {
                                 var20 = Text.literal(var21)
                                    .setStyle(
                                       Style.EMPTY
                                          .withColor(
                                             org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI()
                                          )
                                    );
                              } else {
                                 var20 = var19.name().copy();
                              }

                              String var22 = var19.Illl111lI1ll1I1();
                              if (var22 != null) {
                                 var20.append(
                                    Text.of(" " + var22)
                                       .copy()
                                       .setStyle(Style.EMPTY.withColor(var6.getTextSecondary().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI()))
                                 );
                              }

                              boolean var23 = !(
                                 var2.II1Il1lII111lIIl1lIlllII1II() instanceof PlayerEntity var24 && !IIlIIllIIlIIlIIIl.lIIll1llIll11I11Il(var24)
                              );
                              if ((!org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().IIlI1IIII1IIl1ll1lIl() || var2.fi)
                                 && var23
                                 && var18.getCount() > 1) {
                                 var20.append(
                                    Text.of(" x" + var18.getCount())
                                       .copy()
                                       .setStyle(Style.EMPTY.withColor(var6.getPrimaryColor().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI()))
                                 );
                              }

                              Color var34 = var6.getHudBackground().lI11lIl11Il11111llll();
                              float var35 = 19.5F + var7.width(var20);
                              float var26 = var8;
                              float var27 = var5 - var35 / 2.0F;
                              float var28 = (float)var33;
                              var33 += var10;
                              if (!this.II1Il11l111II11IIl(var27, var28, var27 + var35, var28 + var26, var5, var28, var4)) {
                                 this.IllI1l1l1(var1, var5, var28, 1.0F, 1.0F, var4);
                                 org.zenith.utility.render.display.base.II1Il11l111II11IIl var29 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
                                    Interface.IlIll1l111II1I() * 0.6F
                                 );
                                 var1.drawBlurHudBooleanCheck(
                                    var27,
                                    var28,
                                    var35,
                                    var26,
                                    22.0F,
                                    var29,
                                    Color.Sa,
                                    this.blur.isEnabled() && this.blur.isVisible(),
                                    this.glow.isEnabled() && this.glow.isVisible()
                                 );
                                 var1.drawRoundedRect(var27, var28, var35, var26, var29, var34);
                                 var1.pushMatrix();
                                 var1.getMatrices().translate(var27 + 4.0F, var28 + (var26 - 9.0F) / 2.0F);
                                 var1.getMatrices().scale(0.5625F, 0.5625F);
                                 var1.drawItem(var18, 0, 0);
                                 var1.popMatrix();
                                 var1.pushMatrix();
                                 var1.getMatrices().translate(var27 + 4.0F + 9.0F + 2.5F, var28 + (var26 - 1.0F - var7.height()) / 2.0F);
                                 var1.drawText(var7, var20, 0.0F, 0.0F, var6.getTextEnable().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI());
                                 var1.popMatrix();
                                 this.pop(var1);
                              }
                           } catch (Exception var30) {
                              System.out.println("drawHands err: " + var30.getMessage());
                           }
                        }
                     }
                  } catch (Exception var31) {
                     System.out.println("drawHands outer err: " + var31.getMessage());
                  }
               }
            }
         }
      }
   }

   private List<ItemStack> ll11IlIIl1I1Il1Il1l1() {
      if (this.dL.isEmpty()) {
         this.dL.add(new ItemStack(Items.DIAMOND_SWORD));
         this.dL.add(new ItemStack(Items.TOTEM_OF_UNDYING));
      }

      return this.dL;
   }

   private static String MojangApi(RegistryEntry<Enchantment> var0) {
      String var1 = var0.getKey().map(var0x -> var0x.getValue().getPath()).orElse("?");
      String var2 = eG.get(var1);
      if (var2 != null) {
         return var2;
      }

      String var3 = var1.replace("_", "");
      String var4 = var3.length() <= 4 ? var3 : var3.substring(0, 4);
      return var4.isEmpty() ? "?" : Character.toUpperCase(var4.charAt(0)) + var4.substring(1);
   }

   private void I1Il11IlI(List<EntityESP.lIIl11l111lIIl1ll> var1) {
      StringBuilder var2 = new StringBuilder();

      for (EntityESP.lIIl11l111lIIl1ll var4 : var1) {
         if (!var2.isEmpty()) {
            var2.append(',');
         }

         var2.append(var4.name());
      }

      this.dM.setValue(var2.toString());
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, boolean var2, Vector4d var3) {
      if (var3 != null) {
         try {
            int[] var4 = var2
               ? new int[]{
                  org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
                     .MojangApi()
                     .getCurrentStyle()
                     .getFriendColor()
                     .lI11lIl11Il11111llll()
                     .II11IllIIll1Ill1llIIlllIlI(),
                  org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
                     .MojangApi()
                     .getCurrentStyle()
                     .getFriendColor()
                     .lI11lIl11Il11111llll()
                     .II11IllIIll1Ill1llIIlllIlI(),
                  org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
                     .MojangApi()
                     .getCurrentStyle()
                     .getFriendColor()
                     .lI11lIl11Il11111llll()
                     .II11IllIIll1Ill1llIIlllIlI(),
                  org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
                     .MojangApi()
                     .getCurrentStyle()
                     .getFriendColor()
                     .lI11lIl11Il11111llll()
                     .II11IllIIll1Ill1llIIlllIlI()
               }
               : new int[]{
                  org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(0).II11IllIIll1Ill1llIIlllIlI(),
                  org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI(),
                  org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(180).II11IllIIll1Ill1llIIlllIlI(),
                  org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(270).II11IllIIll1Ill1llIIlllIlI()
               };
            float var5 = (float)var3.x;
            float var6 = (float)var3.y;
            float var7 = (float)var3.z;
            float var8 = (float)var3.w;
            float var9 = (var7 - var5) / 3.0F;
            var1.drawRect(var5 - 1.0F, var6 - 1.0F, var9, 1.0F, this.I1lIl1lIIl1l111lllIlIIlIIlI1(Color.Ill1lI1l1IlI1ll1llll(var4[0])));
            var1.drawRect(var5 - 1.0F, var6, 1.0F, var9 + 1.0F, this.I1lIl1lIIl1l111lllIlIIlIIlI1(Color.Ill1lI1l1IlI1ll1llll(var4[0])));
            var1.drawRect(
               var5 - 1.0F, var8 - var9 - 1.0F, 1.0F, var9, this.I1lIl1lIIl1l111lllIlIIlIIlI1(Color.Ill1lI1l1IlI1ll1llll(var4[1]))
            );
            var1.drawRect(var5 - 1.0F, var8 - 1.0F, var9, 1.0F, this.I1lIl1lIIl1l111lllIlIIlIIlI1(Color.Ill1lI1l1IlI1ll1llll(var4[1])));
            var1.drawRect(
               var7 - var9 + 2.0F, var6 - 1.0F, var9, 1.0F, this.I1lIl1lIIl1l111lllIlIIlIIlI1(Color.Ill1lI1l1IlI1ll1llll(var4[2]))
            );
            var1.drawRect(var7 + 1.0F, var6, 1.0F, var9 + 1.0F, this.I1lIl1lIIl1l111lllIlIIlIIlI1(Color.Ill1lI1l1IlI1ll1llll(var4[2])));
            var1.drawRect(
               var7 + 1.0F, var8 - var9 - 1.0F, 1.0F, var9, this.I1lIl1lIIl1l111lllIlIIlIIlI1(Color.Ill1lI1l1IlI1ll1llll(var4[3]))
            );
            var1.drawRect(
               var7 - var9 + 2.0F, var8 - 1.0F, var9, 1.0F, this.I1lIl1lIIl1l111lllIlIIlIIlI1(Color.Ill1lI1l1IlI1ll1llll(var4[3]))
            );
         } catch (Exception var10) {
            System.out.println("drawFlatBox err: " + var10.getMessage());
         }
      }
   }

   private String II1lllIl11I1(int var1) {
      return String.format("%.1fs", Math.max(var1, 0) / 20.0F);
   }

   @Override
   public void onEnable() {
      super.onEnable();
      if (this.isEnabled()) {
         this.ll1I11ll1llIIlIlII1llIl11llIl();
      }
   }

   private float II1Il11l111II11IIl(
      CustomDrawContext var1,
      float var2,
      float var3,
      Text var4,
      Identifier var5,
      String var6,
      Color var7,
      String var8,
      List<ItemStack> var9,
      Color var10,
      float var11,
      Text var12
   ) {
      ZenithStyle var13 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      Font var14 = Fonts.NEW_MEDIUM.getFont(6.5F);
      Font var15 = Fonts.NEW_MEDIUM.getFont(6.0F);
      Font var16 = Fonts.NEW_ICONS.getFont(5.0F);
      List var17 = this.I1I11lI1lI1I1();
      float var18 = 4.5F;
      if (var5 != null) {
         var18 += 9.0F + GuiStyle.PADDING.intValue() * 0.75F;
      }

      var18 += var14.width(var4);

      for (EntityESP.lIIl11l111lIIl1ll var20 : var17) {
         var18 += this.II1Il11l111II11IIl(var20, var16, var15, var6, var8, var9);
      }

      var18 += 4.5F;
      float var30 = var2 - var18 / 2.0F;
      float var31 = var3 - 14.0F;
      if (!this.dQ) {
         float var21 = var18 / 2.0F;
         float var22 = var31;
         if (var12 != null) {
            var21 = Math.max(var21, (Fonts.NEW_MEDIUM.getFont(5.5F).width(var12) + 7.0F) / 2.0F);
            var22 = var31 - 1.5F - 9.5F;
         }

         if (this.II1Il11l111II11IIl(var2 - var21, var22, var2 + var21, var3, var2, var3, var11)) {
            float var38 = var12 == null ? 14.0F : 25.0F;
            return var3 - var38 * this.scaleSetting.IlIIl1IIl1IlI1IIl1Il1() * var11;
         }
      }

      this.IllI1l1l1(var1, var2, var3, 1.0F, 1.0F, var11);
      if (this.dQ) {
         this.dS = Math.max(1.0E-4F, this.scaleSetting.IlIIl1IIl1IlI1IIl1Il1() * var11);
         this.dT = var2;
         this.dU = var3;
      }

      if (var12 != null) {
         Font var32 = Fonts.NEW_MEDIUM.getFont(5.5F);
         float var34 = var32.width(var12) + 7.0F;
         float var23 = var2 - var34 / 2.0F;
         float var24 = var31 - 1.5F - 9.5F;
         org.zenith.utility.render.display.base.II1Il11l111II11IIl var25 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
            Math.min(Interface.IlIll1l111II1I(), 4.75F)
         );
         var1.drawBlurHudBooleanCheck(
            var23,
            var24,
            var34,
            9.5F,
            22.0F,
            var25,
            Color.Sa,
            this.IllIl11ll1I1111l1l11Il1lIl1l(),
            this.glow.isEnabled() && this.glow.isVisible()
         );
         var1.drawRoundedRect(var23, var24, var34, 9.5F, var25, var10);
         var1.drawText(
            var32,
            var12,
            var23 + 3.5F,
            var24 + (9.5F - var32.height()) / 2.0F,
            this.I1lIl1lIIl1l111lllIlIIlIIlI1(Color.Sa).II11IllIIll1Ill1llIIlllIlI()
         );
      }

      org.zenith.utility.render.display.base.II1Il11l111II11IIl var33 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
         Math.min(Interface.IlIll1l111II1I(), 7.0F)
      );
      var1.drawBlurHudBooleanCheck(
         var30,
         var31,
         var18,
         14.0F,
         22.0F,
         var33,
         this.I1lIl1lIIl1l111lllIlIIlIIlI1(Color.Sa),
         this.IllIl11ll1I1111l1l11Il1lIl1l(),
         this.glow.isEnabled() && this.glow.isVisible()
      );
      var1.drawRoundedRect(var30, var31, var18, 14.0F, var33, this.I1lIl1lIIl1l111lllIlIIlIIlI1(var10));
      float var35 = var30 + 4.5F;
      if (var5 != null) {
         var1.drawPlayerHeadWithRoundedShader(
            var5,
            var35,
            var31 + 2.5F,
            9.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.5F),
            this.I1lIl1lIIl1l111lllIlIIlIIlI1(Color.Sa)
         );
         var35 += 9.0F + GuiStyle.PADDING.intValue() * 0.75F;
      }

      var1.drawText(
         var14,
         var4,
         var35,
         var31 + (14.0F - var14.height()) / 2.0F,
         this.I1lIl1lIIl1l111lllIlIIlIIlI1(var13.getTextEnable().lI11lIl11Il11111llll()).II11IllIIll1Ill1llIIlllIlI()
      );
      var35 += var14.width(var4);
      if (this.dQ) {
         this.dR.clear();
      }

      float var37 = var35;

      for (EntityESP.lIIl11l111lIIl1ll var41 : var17) {
         float var26 = this.II1Il11l111II11IIl(var41, var16, var15, var6, var8, var9);
         if (!(var26 <= 0.0F)) {
            float var27 = var35;
            if (this.dQ) {
               var27 = var37 + this.II1Il11l111II11IIl(var41, var35 - var37);
               this.ed.put(var41, var27);
            }

            switch (var41) {
               case fB:
                  this.II1Il11l111II11IIl(var1, var27, var31, var16, var15, "zoomSetting", var6, var7, var13);
                  break;
               case fC:
                  this.II1Il11l111II11IIl(var1, var27, var31, var16, var15, "H", var8, var13.getTextSecondary().lI11lIl11Il11111llll(), var13);
                  break;
               case fD:
                  this.II1Il11l111II11IIl(var1, var27, var31, var9, var13);
            }

            if (this.dQ) {
               this.dR.put(var41, new float[]{var35, var31, var26});
            }

            var35 += var26;
         }
      }

      if (this.dQ) {
         this.dY = this.dX != null ? this.dX : this.Illll1l1l1Il(this.dV, this.dW);
         this.dZ = MathHelper.lerp(0.25F, this.dZ, this.dY != null ? 1.0F : 0.0F);
         this.l1I1IlllIlI(var1, var31, var12 == null ? var31 : var31 - 1.5F - 9.5F);
      }

      this.pop(var1);
      float var40 = var12 == null ? 14.0F : 25.0F;
      return var3 - var40 * this.scaleSetting.IlIIl1IIl1IlI1IIl1Il1() * var11;
   }

   private List<ItemStack> IlII1lII1lIIIll(List<ItemStack> var1) {
      ArrayList var2 = new ArrayList();

      for (ItemStack var4 : var1) {
         if (var4 != null && !var4.isEmpty()) {
            var2.add(var4);
         }
      }

      if (this.dN.isEnabled()) {
         Collections.reverse(var2);
      }

      return var2;
   }

   @EventTarget
   public void onRender2D(Render2DEvent var1) {
      if (GC.player != null && GC.world != null && GC.getEntityRenderDispatcher().camera != null) {
         CustomDrawContext var2 = var1.l1llII1IIlIlIIlI1();
         if (var2 != null) {
            this.el++;
            this.en = GC.gameRenderer != null && GC.gameRenderer.getCamera() != null ? this.l1IIlIllI1I1I1l1() : null;

            try {
               Il11Il111I11lIl1I1I.IllI1l1l1(var2);
               QueuedCustomDrawContext var3 = QueuedCustomDrawContext.of(var2);
               IIll1ll1I111lI.II1Il11l111II11IIl(this.ek);

               try {
                  for (EntityESP.l1IIl11lI var5 : this.III1II111IllI()) {
                     try {
                        EntityESP.l1lll11l1l var6 = var5.llII1IlIl1l1l11l11ll11I1IlI1II();
                        if (!var6.l11IllI11IlIl1I1111llll1l() && !var6.IIll1I11lI11I1llIlII1l()) {
                           if (var6.IlI1Il111lIl11I11111l()) {
                              if (this.doField.lIl1I1I1l1Il("module.entityESP.droppedItems")) {
                                 this.IllI1l1l1(var3, var6);
                              }
                           } else if (var6.IIlIlIl1I1lIIll1IIlllIl1ll11() && this.dr.lIl1I1I1l1Il("module.entityESP.names")) {
                              this.II1Il11l111II11IIl(var3, var6);
                           }
                        } else {
                           if (this.dr.lIl1I1I1l1Il("module.entityESP.hands")) {
                              Vector4d var7 = this.l1IIl11lI(var6);
                              if (var7 != null) {
                                 this.II1Il11l111II11IIl(var3, var6, var7);
                              }
                           }

                           if (this.dr.lIl1I1I1l1Il("module.entityESP.triangles")) {
                              this.l1I1IlllIlI(var3, var6);
                           }

                           if (this.dr.lIl1I1I1l1Il("module.entityESP.names")) {
                              this.II1Il11l111II11IIl(var3, var6);
                           }
                        }
                     } catch (Exception var18) {
                        System.out.println("ESP 2D render error: " + var18.getMessage());
                     }
                  }

                  this.ek.flush();
               } finally {
                  IIll1ll1I111lI.l1I1IlllIlI(this.ek);
               }
            } catch (Exception var20) {
               System.out.println("Строка  145 " + var20.getMessage());
            } finally {
               this.en = null;
            }
         }
      }
   }

   private Vector4d l11IllI1I11(Box var1) {
      Vec3d[] var2 = this.ItemFilter(var1);
      Vector4d var3 = null;

      for (Vec3d var7 : var2) {
         try {
            if (this.CaptchaLogger(var7)) {
               Vec3d var8 = ll1IIIII1I11l11.lllI1l1lllIl1l1(var7);
               if (var8 != null && var8.z > 0.0) {
                  if (var3 == null) {
                     var3 = new Vector4d(var8.x, var8.y, var8.x, var8.y);
                  }

                  var3.x = Math.min(var3.x, var8.x);
                  var3.y = Math.min(var3.y, var8.y);
                  var3.z = Math.max(var3.z, var8.x);
                  var3.w = Math.max(var3.w, var8.y);
               }
            }
         } catch (Exception var9) {
         }
      }

      return var3;
   }

   private static String I11IlIlI1II111IIIlIIlI1l(String var0) {
      String var1 = var0.contains(":") ? var0.substring(var0.indexOf(58) + 1) : var0;
      if (var1.endsWith("-enchant-custom")) {
         var1 = var1.substring(0, var1.length() - "-enchant-custom".length());
      }

      String var2 = eF.get(var1);
      if (var2 != null) {
         return var2;
      }

      var1 = var1.replace('-', ' ').replace('_', ' ');
      return var1.isEmpty() ? "?" : Character.toUpperCase(var1.charAt(0)) + var1.substring(1);
   }

   private String Il1ll1Il1I1IlII1(ItemStack var1) {
      Text var2 = (Text)var1.get(DataComponentTypes.CUSTOM_NAME);
      if (var2 == null) {
         return null;
      }

      String var3 = var2.getString().replaceAll("§.", "").trim();
      return var3.isEmpty() ? null : var3;
   }

   private float II1Il11l111II11IIl(EntityESP.lIIl11l111lIIl1ll var1, float var2) {
      Float var3 = this.eb.get(var1);
      if (var3 != null && !(Math.abs(var3 - var2) > 160.0F)) {
         float var4 = MathHelper.lerp(0.35F, var3, var2);
         if (Math.abs(var4 - var2) < 0.2F) {
            var4 = var2;
         }

         this.eb.put(var1, var4);
         return var4;
      } else {
         this.eb.put(var1, var2);
         return var2;
      }
   }

   private static String ll1I1I1Il1l111l1I11Ill11I11l1(ItemStack var0) {
      String var1 = Registries.ITEM.getId(var0.getItem()).getPath();

      for (String var5 : eH) {
         if (var1.endsWith(var5)) {
            var1 = var1.substring(0, var1.length() - var5.length());
            break;
         }
      }

      var1 = var1.replace('_', ' ').trim();
      return var1.isEmpty() ? null : Character.toUpperCase(var1.charAt(0)) + var1.substring(1);
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, float var2, float var3, float var4, float var5, float var6, Color var7) {
      float var8 = var4 - var2;
      float var9 = var5 - var3;
      float var10 = (float)Math.hypot(var8, var9);
      if (!(var10 < 0.01F)) {
         var1.pushMatrix();
         var1.getMatrices().translate(var2, var3);
         var1.getMatrices().rotate((float)Math.atan2(var9, var8));
         var1.drawRect(0.0F, -var6 / 2.0F, var10, var6, var7);
         var1.popMatrix();
      }
   }

   private String IIIl1l1l1lI11II(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         NbtComponent var2 = (NbtComponent)var1.get(DataComponentTypes.CUSTOM_DATA);
         if (var2 == null) {
            return null;
         }

         NbtCompound var3 = var2.copyNbt();
         if (!var3.contains("itemServiceId")) {
            return null;
         }

         String var4 = var3.getCompoundOrEmpty("itemServiceId").getString("name", "").replace("_", " ");
         if (var4.isEmpty()) {
            return null;
         }

         if (var1.getItem() == Items.TOTEM_OF_UNDYING) {
            var4 = "Талисман Eternity";
         }

         var4 = Character.toUpperCase(var4.charAt(0)) + var4.substring(1);
         var4 = var4.replace("2", " 2").replace("1", " 1");
         if (var4.equals("Мифическая сфера 1")) {
            var4 = "Мифка у3 б2";
         } else if (var4.equals("Мифическая сфера 2")) {
            var4 = "Мифка б3 у2";
         }

         return var4;
      } else {
         return null;
      }
   }

   private static List<ItemStack> IllI1l1l1(I1lIl1lIIl1l111lllIlIIlIIlI1 var0) {
      I111IIll11l.Animation[] var1 = var0.lllIIlI1l1II11I1lII1();
      if (var1.length <= 40) {
         return List.of();
      }

      ArrayList var2 = new ArrayList(5);
      var2.add(stackOf(var1[40]));

      for (int var3 = 36; var3 <= 39; var3++) {
         var2.add(stackOf(var1[var3]));
      }

      return var2;
   }

   public void II1Il11l111II11IIl(CustomDrawContext var1, float var2, float var3, float var4, float var5, String var6, float var7, double var8, double var10) {
      if (var1 != null) {
         this.previewAlpha = Math.clamp(var7, 0.0F, 1.0F);
         this.dV = var8;
         this.dW = var10;
         if (!this.dr.lIl1I1I1l1Il("module.entityESP.names")) {
            this.dR.clear();
            this.eb.clear();
            this.ed.clear();
            this.dX = null;
         }

         try {
            float var12 = 1.8F * var4;
            float var13 = 0.3F * var4;
            float var14 = var3 - var12;
            Vector4d var15 = new Vector4d(var2 - var13, var14, var2 + var13, var3);
            if (this.dr.lIl1I1I1l1Il("Tracers")) {
               this.II1Il11l111II11IIl(
                  var1,
                  var2,
                  var5,
                  var2,
                  var3 - var12 / 2.0F,
                  1.2F,
                  this.I1lIl1lIIl1l111lllIlIIlIIlI1(org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(0).I1lllIIlIlll(0.9F))
               );
            }

            if (this.dr.lIl1I1I1l1Il("module.entityESP.boxes")) {
               this.l1lll11l1l(var1, var2, var3, var4);
            }

            if (this.dr.lIl1I1I1l1Il("module.entityESP.triangles")) {
               this.II1Il11l111II11IIl(var1, false, var15);
            }

            if (this.dr.lIl1I1I1l1Il("module.entityESP.hands")) {
               this.IllI1l1l1(var1, var2, var3);
            }

            if (this.dr.lIl1I1I1l1Il("module.entityESP.names")) {
               this.IllI1l1l1(var1, var2, var14 - this.I1I11lIII111lIll1(var4), var6);
            }
         } catch (Exception var19) {
            System.out.println("ESP preview error: " + var19.getMessage());
         } finally {
            this.previewAlpha = 1.0F;
         }
      }
   }

   private void IllI1l1l1(CustomDrawContext var1, EntityESP.l1lll11l1l var2) {
      if (var2 != null && var1 != null && var2.lI1lIl111l1l11llII1I11Il11l() != null && !var2.lI1lIl111l1l11llII1I11Il11l().isEmpty()) {
         try {
            Vec3d[] var3 = this.ItemFilter(var2.lIl1llIIlIlIlI111I());
            Vector4d var4 = null;

            for (Vec3d var8 : var3) {
               try {
                  if (this.CaptchaLogger(var8)) {
                     Vec3d var9 = ll1IIIII1I11l11.lllI1l1lllIl1l1(var8);
                     if (var9 != null && var9.z > 0.0) {
                        if (var4 == null) {
                           var4 = new Vector4d(var9.x, var9.y, var9.x, var9.y);
                        }

                        var4.x = Math.min(var4.x, var9.x);
                        var4.y = Math.min(var4.y, var9.y);
                        var4.z = Math.max(var4.z, var9.x);
                        var4.w = Math.max(var4.w, var9.y);
                     }
                  }
               } catch (Exception var11) {
               }
            }

            if (var4 == null) {
               return;
            }

            MutableText var13 = var2.lI1lIl111l1l11llII1I11Il11l().getName().copy();
            if (var13.getString().endsWith(" ")) {
               var13 = I1lII1l11IIIlI.lIIl11l111lIIl1ll(var13, "");
            }

            if (var2.lI1lIl111l1l11llII1I11Il11l().getCount() > 1) {
               var13 = var13.copy()
                  .append(
                     Text.of(" x" + var2.lI1lIl111l1l11llII1I11Il11l().getCount())
                        .copy()
                        .setStyle(
                           Style.EMPTY
                              .withColor(
                                 org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
                                    .MojangApi()
                                    .getCurrentStyle()
                                    .getPrimaryColor()
                                    .lI11lIl11Il11111llll()
                                    .II11IllIIll1Ill1llIIlllIlI()
                              )
                        )
                  );
            }

            float var14 = (float)var4.x;
            float var15 = (float)var4.z;
            float var16 = (float)var4.y;
            float var17 = this.II1Il11l111II11IIl_R2(var2);
            float var10 = var16 - 2.0F * this.scaleSetting.IlIIl1IIl1IlI1IIl1Il1() * var17;
            this.II1Il11l111II11IIl(var1, var14 + (var15 - var14) / 2.0F, var10, var2.lI1lIl111l1l11llII1I11Il11l(), var13, var17);
         } catch (Exception var12) {
            System.out.println("renderItemTarget err: " + var12.getMessage());
         }
      }
   }

   private String lIIl11l111lIIl1ll(EntityESP.l1lll11l1l var1) {
      if (var1.l11IllI11IlIl1I1111llll1l() && GC.getNetworkHandler() != null) {
         if (var1.II1Il1lII111lIIl1lIlllII1II() instanceof PlayerEntity var2) {
            PlayerListEntry var5 = GC.getNetworkHandler().getPlayerListEntry(var2.getUuid());
            if (var5 == null) {
               return null;
            }

            int var4 = Math.max(0, var5.getLatency());
            if (var1.pingText == null || var1.fx != var4) {
               var1.fx = var4;
               var1.pingText = var4 + "ms";
            }

            return var1.pingText;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public boolean II1Il11l111II11IIl(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      EntityESP.lIIl11l111lIIl1ll var6 = this.Illll1l1l1Il(var1, var3);
      if (var6 == null) {
         return false;
      }

      if (var5 == ll1111Il1l1l1lII111.wa) {
         if (var6 != EntityESP.lIIl11l111lIIl1ll.fD) {
            return false;
         }

         this.dN.toggle();
         return true;
      } else {
         this.dX = var6;
         return true;
      }
   }

   private float II1Il11l111II11IIl(EntityESP.lIIl11l111lIIl1ll var1, Font var2, Font var3, String var4, String var5, List<ItemStack> var6) {
      return switch (var1) {
         case fB -> var4 == null ? 0.0F : this.II1Il11l111II11IIl(var2, var3, "zoomSetting", var4);
         case fC -> var5 == null ? 0.0F : this.II1Il11l111II11IIl(var2, var3, "H", var5);
         case fD -> var6.isEmpty() ? 0.0F : 8.0F + var6.size() * 11.0F;
      };
   }

   private Color Ill1I111I1l1(float var1) {
      try {
         if (var1 <= 7.0F) {
            return new Color(255, 0, 0, 255);
         } else {
            return var1 <= 15.0F ? new Color(255, 255, 0, 255) : new Color(0, 255, 0, 255);
         }
      } catch (Exception var3) {
         return Color.Sa;
      }
   }

   private boolean CaptchaLogger(Vec3d var1) {
      if (GC.gameRenderer != null && GC.gameRenderer.getCamera() != null) {
         Vec3d var2 = GC.gameRenderer.getCamera().getCameraPos();
         Vec3d var3 = this.en;
         if (var3 == null) {
            var3 = this.l1IIlIllI1I1I1l1();
         }

         return (var1.x - var2.x) * var3.x + (var1.y - var2.y) * var3.y + (var1.z - var2.z) * var3.z > 0.0;
      } else {
         return false;
      }
   }

   public static final class II1Il11l111II11IIl {
      private final ItemStack eO;
      private final Text eP;
      private final String eQ;
      private final String eR;
      private static final int __avt = 23070;

      public String Illl111lI1ll1I1() {
         return this.eR;
      }

      public Text name() {
         return this.eP;
      }

      public String IlIIIIlIIIlI() {
         return this.eQ;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "stack=" + this.eO + ", " + "name=" + this.eP + ", " + "serviceName=" + this.eQ + ", " + "enchantLabel=" + this.eR + "]";
      }

      private II1Il11l111II11IIl(ItemStack var1, Text var2, String var3, String var4) {
         this.eO = var1;
         this.eP = var2;
         this.eQ = var3;
         this.eR = var4;
      }

      public ItemStack lll1IIIlIl1lIllll11ll() {
         return this.eO;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.eO, this.eP, this.eQ, this.eR);
      }
   }

   public static final class IllI1l1l1 {
      private final Item eU;
      private final Object eV;
      private final Object eW;
      private final Object eX;
      private final Object eY;
      private final Object eZ;
      private static final int __avt = 23070;

      public Object IlI11ll11ll11I1I1II1lI1I1llI1I() {
         return this.eV;
      }

      static EntityESP.IllI1l1l1 ll1II11l1lI1llI(ItemStack var0) {
         if (__avt == 23070) {
            return new EntityESP.IllI1l1l1(
               var0.getItem(),
               var0.get(DataComponentTypes.CUSTOM_DATA),
               var0.get(DataComponentTypes.ENCHANTMENTS),
               var0.get(DataComponentTypes.CUSTOM_NAME),
               var0.get(DataComponentTypes.ITEM_MODEL),
               var0.get(DataComponentTypes.CUSTOM_MODEL_DATA)
            );
         } else {
            throw new IllegalStateException();
         }
      }

      public Object l1ll11IIIlIIl() {
         return this.eY;
      }

      public Object l111IIlIlIl1lll1lII1l1111I1l1I() {
         return this.eW;
      }

      public Item l1llIlII1llI1l1llllll1llII1l1() {
         return this.eU;
      }

      private IllI1l1l1(Item var1, Object var2, Object var3, Object var4, Object var5, Object var6) {
         this.eU = var1;
         this.eV = var2;
         this.eW = var3;
         this.eX = var4;
         this.eY = var5;
         this.eZ = var6;
      }

      @Override
      public boolean equals(Object var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return var1 instanceof EntityESP.IllI1l1l1 var2
               && var2.eU == this.eU
               && var2.eV == this.eV
               && var2.eW == this.eW
               && var2.eX == this.eX
               && var2.eY == this.eY
               && var2.eZ == this.eZ;
         }
      }

      @Override
      public int hashCode() {
         int var1 = System.identityHashCode(this.eU);
         var1 = 31 * var1 + System.identityHashCode(this.eV);
         var1 = 31 * var1 + System.identityHashCode(this.eW);
         var1 = 31 * var1 + System.identityHashCode(this.eX);
         var1 = 31 * var1 + System.identityHashCode(this.eY);
         return 31 * var1 + System.identityHashCode(this.eZ);
      }

      public Object IIlIllllII1I1ll1I1l1I11I() {
         return this.eX;
      }

      public Object llI1IllIlIlI11lll11lIIl11() {
         return this.eZ;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1I1IlllIlI {
      private final String eS;
      private final String eT;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String Illl111lI1ll1I1() {
         return this.eT;
      }

      public String IlIIIIlIIIlI() {
         return this.eS;
      }

      private l1I1IlllIlI(String var1, String var2) {
         this.eS = var1;
         this.eT = var2;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.eS, this.eT);
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "serviceName=" + this.eS + ", " + "enchantLabel=" + this.eT + "]";
      }
   }

   public static final class l1IIl11lI {
      private final EntityESP.l1lll11l1l fF;
      private final long fG;
      private static final int __avt = 23070;

      private l1IIl11lI(EntityESP.l1lll11l1l var1, long var2) {
         this.fF = var1;
         this.fG = var2;
      }

      @Override
      public final String toString() {
         return "l1IIl11lI[" + "target=" + this.fF + ", " + "lastSeen=" + this.fG + "]";
      }

      public EntityESP.l1lll11l1l llII1IlIl1l1l11l11ll11I1IlI1II() {
         return this.fF;
      }

      public long IIIIll1l1l1l() {
         return this.fG;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.fF, this.fG);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1lll11l1l {
      private final String fa;
      private final Text fb;
      private final boolean fc;
      private final boolean fd;
      private final boolean fe;
      private final boolean ff;
      private final boolean fg;
      private final boolean fh;
      private final boolean fi;
      private final float fj;
      private final int fk;
      private final List<ItemStack> fl;
      private final List<ItemStack> fm;
      private final ItemStack fn;
      private final Entity fo;
      private final I1lIl1lIIl1l111lllIlIIlIIlI1 fp;
      private Box IIIlllll1IIl;
      private EntityESP.II1Il11l111II11IIl[] fq;
      private boolean fr;
      private String ft;
      private boolean fu;
      private boolean fv;
      private String fw;
      private int fx;
      private String pingText;
      private int fy = -1;
      private Box fz;
      private Vector4d fA;
      private static final int __avt = 23070;

      private List<ItemStack> IIlI11l111IlIlIll1Il11ll() {
         return this.fl;
      }

      private boolean I1Il1l1Ill1111I() {
         return this.fi;
      }

      private ItemStack lI1lIl111l1l11llII1I11Il11l() {
         return this.fn;
      }

      private Entity II1Il1lII111lIIl1lIlllII1II() {
         return this.fo;
      }

      private String key() {
         if (__avt == 23070) {
            return this.fa;
         } else {
            throw new IllegalStateException();
         }
      }

      private boolean IIll1I11lI11I1llIlII1l() {
         return this.fe;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private l1lll11l1l(
         String var1,
         Text var2,
         boolean var3,
         boolean var4,
         boolean var5,
         boolean var6,
         boolean var7,
         boolean var8,
         boolean var9,
         Box var10,
         float var11,
         int var12,
         List<ItemStack> var13,
         List<ItemStack> var14,
         ItemStack var15,
         Entity var16,
         I1lIl1lIIl1l111lllIlIIlIIlI1 var17
      ) {
         this.fa = var1;
         this.fb = var2;
         this.fc = var3;
         this.fd = var4;
         this.fe = var5;
         this.ff = var6;
         this.fg = var7;
         this.fh = var8;
         this.fi = var9;
         this.IIIlllll1IIl = var10;
         this.fj = var11;
         this.fk = var12;
         this.fl = var13;
         this.fm = var14;
         this.fn = var15;
         this.fo = var16;
         this.fp = var17;
      }

      private Text name() {
         return this.fb;
      }

      private boolean ll1l1IlIlI11l111l1() {
         return this.fh;
      }

      private List<ItemStack> lI1III1lIl1Il1ll1Il1() {
         return this.fm;
      }

      private void I1IIl11lI1IlIl11II1Il1llllll() {
         if (__avt == 23070) {
            if (this.fo != null) {
               if (!this.fo.isRemoved()) {
                  Vec3d var2 = lIlIIlI1IlllI11.StoreManager(this.fo);
                  this.IIIlllll1IIl = this.fo.getBoundingBox().offset(var2.subtract(this.fo.getEntityPos()));
               }
            } else {
               if (this.fp != null) {
                  Vec3d var1 = this.fp.lII1lll1l1lI1II1IIIllII();
                  if (var1 == null) {
                     return;
                  }

                  this.IIIlllll1IIl = new Box(var1.x - 0.3, var1.y, var1.z - 0.3, var1.x + 0.3, var1.y + 1.8, var1.z + 0.3);
               }
            }
         } else {
            throw new IllegalStateException();
         }
      }

      private boolean l11IllI11IlIl1I1111llll1l() {
         return this.fd;
      }

      private boolean IIlIlIl1I1lIIll1IIlllIl1ll11() {
         return this.fg;
      }

      private float I111II1l11() {
         return this.fj;
      }

      private boolean IlI1Il111lIl11I11111l() {
         return this.ff;
      }

      private boolean II1lll1lllll() {
         return this.fc;
      }

      private int IlIlI11I1I111IIIIlIlI1II11I1II() {
         return this.fk;
      }

      private Box lIl1llIIlIlIlI111I() {
         return this.IIIlllll1IIl;
      }

      private void ll1l1IlIlI11l111l1_R1() {
      }
   }

   public enum lIIl11l111lIIl1ll {
      fB,
      fC,
      fD;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
