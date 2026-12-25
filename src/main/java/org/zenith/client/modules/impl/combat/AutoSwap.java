package org.zenith.client.modules.impl.combat;

import com.darkmagician6.eventapi.EventTarget;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import java.util.Comparator;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryOps;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.RotationAxis;
import org.zenith.Color;
import org.zenith.I111Ill1lIllIIIl;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Il1III11llIlIlIl1l1IlI1IIlI;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.KeybindSetting;
import org.zenith.IllIl11l111Il11IlI1Il;
import org.zenith.Module;
import org.zenith.KeyEvent;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.l1lII1IllIII;
import org.zenith.lIllI1IlIlIlII1I1;
import org.zenith.RenderScreenEvent;
import org.zenith.ModeSetting;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "AutoSwap", category = ModuleCategory.COMBAT, description = "module.autoswap.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class AutoSwap extends Module {
   public static final AutoSwap lI1lIl1lI1IIlll = new AutoSwap();
   private final ModeSetting mode = new ModeSetting(
      "module.autoSwap.mode", "module.autoSwap.mode.desc", "module.autoSwap.mode.items", "module.autoSwap.mode.wheel"
   );
   private final ModeSetting itemType = new ModeSetting(
      "module.autoSwap.itemType",
      "module.autoSwap.itemType.desc",
      () -> this.mode.lI1IlIl1I11II111l11l(0),
      "module.autoSwap.itemHead",
      "module.autoSwap.itemTotem",
      "module.autoSwap.itemGapple",
      "module.autoSwap.itemShield"
   );
   private final ModeSetting swapType = new ModeSetting(
      "module.autoSwap.swapType",
      "module.autoSwap.swapType.desc",
      () -> this.mode.lI1IlIl1I11II111l11l(0),
      "module.autoSwap.swapHead",
      "module.autoSwap.swapTotem",
      "module.autoSwap.swapGapple",
      "module.autoSwap.swapShield"
   );
   private final KeybindSetting keyToSwap = new KeybindSetting(
      "module.autoSwap.keyToSwap", "module.autoSwap.keyToSwap.desc", -1, () -> this.mode.lI1IlIl1I11II111l11l(0)
   );
   private final KeybindSetting keyToSwapCerb = new KeybindSetting(
      "module.autoSwap.keyToSwapCerb",
      "module.autoSwap.keyToSwapCerb.desc",
      -1,
      () -> this.mode.lI1IlIl1I11II111l11l(0) && Gy.lI1IlIl1I11II111l11l().IIlI1IIII1IIl1ll1lIl()
   );
   private final KeybindSetting wheelBind = new KeybindSetting(
      "module.autoSwap.wheelBind", "module.autoSwap.wheelBind.desc", -1, () -> this.mode.lI1IlIl1I11II111l11l(1)
   );
   private final int IIIIl1lI1111lIl1lll1I = 3;
   private final String lll1Ill1IlIIl11I1llll11llIl = "minecraft:air";
   private final String lllIlIIIIl1ll1I111lIIlll111l = "item";
   private final String IIIllIIIl1ll11 = "stack";
   private final float Il1I1Illl1I11l = 60.0F;
   private final float l1I11111lIII = 94.0F;
   private final float llIII1ll1IIlI = 0.35F;
   private final long llII1lI1l11llIIlI1III = 250L;
   private final AutoSwap.IllI1l1l1[] lllIlll1IIIl1l1II1 = new AutoSwap.IllI1l1l1[3];
   private boolean IlIllIll1lIlIlI1IlII11;
   private boolean lI111lIlII1II1lI1I11l;
   private int lI1ll1lIIIIII1I = -1;
   private int llllIIII1 = -1;
   private int IIl11II1ll1 = -1;
   private long IIl11lllllIl1IIIl;
   private final Animation IllIIlll11I1I1l1II11II = new Animation(280L, Ill111IlI11l.I1llIIIll1Il1l1lIlII1lIIl);
   private final Animation[] IIlIIllIIl11ll1llllIlllIlI = new Animation[]{
      new Animation(160L, Ill111IlI11l.I1II11IlIl1Il1II),
      new Animation(160L, Ill111IlI11l.I1II11IlIl1Il1II),
      new Animation(160L, Ill111IlI11l.I1II11IlIl1Il1II)
   };
   private static final int __avt = __aetherealVaultGate();

   private ItemStack lIllll1l1II1Il1Il(int var1) {
      AutoSwap.IllI1l1l1 var2 = this.ll1lI11I11l1Il1II(var1);
      return var2 == null ? ItemStack.EMPTY : var2.l11Il1I1lI11l();
   }

   private float III11ll11Illll11lII1l() {
      return 2.4F;
   }

   @EventTarget
   public void II1Il11l111II11IIl(lIllI1IlIlIlII1I1 var1) {
      if (this.mode.lI1IlIl1I11II111l11l(1) && this.lI1ll1lIIIIII1I != -1 && GC.player != null) {
         if (GC.currentScreen instanceof InventoryScreen) {
            if (var1.I111IIl1I111IIII() == SlotActionType.PICKUP) {
               this.l1I1IlllIlI(var1);
            }
         }
      }
   }

   @Override
   public JsonObject save() {
      JsonObject var1 = super.save();
      JsonArray var2 = new JsonArray();

      for (AutoSwap.IllI1l1l1 var6 : this.lllIlll1IIIl1l1II1) {
         var2.add(var6.save());
      }

      var1.add("WheelItems", var2);
      return var1;
   }

   private void II1Il11l111II11IIl(AutoSwap.II1Il11l111II11IIl var1, float var2, float var3, Color var4, Color var5) {
      IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(
         var1.llII11l11Il1IIIll1.peek().getPositionMatrix(),
         var1.lI11I11Ill - var2,
         var1.lI1IIII11l - var2,
         var2 * 2.0F,
         var2 * 2.0F,
         var2 - var1.llll111IlI1I111llllII1Ill11,
         var3,
         0.0F,
         var4,
         var5,
         var5,
         var4
      );
   }

   private void l1I1IlllIlI(RenderScreenEvent var1) {
      float var2 = this.IllIIlll11I1I1l1II11II.II1Il11l111II11IIl(this.IlIllIll1lIlIlI1IlII11 ? 1.0F : 0.0F);
      if (var2 <= 0.005F && !this.IlIllIll1lIlIlI1IlII11) {
         for (Animation var6 : this.IIlIIllIIl11ll1llllIlllIlI) {
            var6.l1I1IlllIlI(0.0F);
         }
      } else {
         if (this.IlIllIll1lIlIlI1IlII11) {
            this.I1lll11Il1l1lIllIll(true);
         }

         AutoSwap.II1Il11l111II11IIl var3 = this.l1I1IlllIlI(var1.II1IlI1l11I1llI11IllI1lI1l(), var2);
         if (var3 != null) {
            if (this.IlIllIll1lIlIlI1IlII11 && var3.ll1lIl111lI111I > 0.4F) {
               this.I1IlII1l1l1lll(var3.I111IllI11I1I1lI);
            }

            this.II1Il11l111II11IIl(var3);
            this.l1I1IlllIlI(var3);
            this.IllI1l1l1(var3);
            this.l1lll11l1l(var3);
            this.l1IIl11lI(var3);
         }
      }
   }

   private Slot llI1ll1IIll1lIIIl111I11l() {
      return this.keyToSwapCerb.getKeyCode() == -1
         ? null
         : l1lII1IllIII.II1Il11l111II11IIl(
            Items.PLAYER_HEAD,
            var0 -> {
               if (var0.getStack().isEmpty()) {
                  return false;
               }

               NbtComponent var1 = (NbtComponent)var0.getStack().get(DataComponentTypes.CUSTOM_DATA);
               return var1 != null
                  && var1.copyNbt().contains("SkullOwner")
                  && var1.copyNbt()
                     .get("SkullOwner")
                     .toString()
                     .contains(
                        "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjA5NWE3ZmQ5MGRhYTFiYmU3MDY5MDg5NzQwZTA1ZDBiZmM2NjI5NmVlM2M0MGVlNzFhNGUwYTY2MTZiMmJiYyJ9fX0="
                     );
            }
         );
   }

   private AutoSwap.IllI1l1l1 ll1lI11I11l1Il1II(int var1) {
      return var1 >= 0 && var1 < this.lllIlll1IIIl1l1II1.length ? this.lllIlll1IIIl1l1II1[var1] : null;
   }

   private boolean PotionItemFilter(ItemStack var1) {
      return this.l1I1IlllIlI(GC.player.getOffHandStack(), var1);
   }

   private AutoSwap.l1I1IlllIlI II1Il11l111II11IIl(AutoSwap.II1Il11l111II11IIl var1, float var2, boolean var3, boolean var4) {
      if (var3) {
         return new AutoSwap.l1I1IlllIlI(
            new Color(255, 90, 90, (int)(220.0F * var1.ll1lIl111lI111I)),
            new Color(210, 40, 40, (int)(170.0F * var1.ll1lIl111lI111I))
         );
      }

      if (var4) {
         return new AutoSwap.l1I1IlllIlI(
            var1.lI1lIIIl1I11lIlIIIIlIlIl1Il1I
               .getDisableActiveBg()
               .lI11lIl11Il11111llll()
               .I1lllIIlIlll(var1.ll1lIl111lI111I)
               .IllI1l1l1(var1.lI1lIIIl1I11lIlIIIIlIlIl1Il1I.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var1.ll1lIl111lI111I), var2 * 0.45F),
            var1.lI1lIIIl1I11lIlIIIIlIlIl1Il1I
               .getRightBackground()
               .lI11lIl11Il11111llll()
               .I1lllIIlIlll(var1.ll1lIl111lI111I * 0.9F)
               .IllI1l1l1(
                  var1.lI1lIIIl1I11lIlIIIIlIlIl1Il1I.getPrimaryColor().lI11lIl11Il11111llll().IIIIlIllI1111I1lIl(0.55F).I1lllIIlIlll(var1.ll1lIl111lI111I),
                  var2 * 0.4F
               )
         );
      }

      Color var5 = var1.lI1lIIIl1I11lIlIIIIlIlIl1Il1I
         .getSurfaceDisableBackground()
         .lI11lIl11Il11111llll()
         .I1lllIIlIlll(var1.ll1lIl111lI111I);
      Color var6 = var1.lI1lIIIl1I11lIlIIIIlIlIl1Il1I
         .getRightBackground()
         .lI11lIl11Il11111llll()
         .I1lllIIlIlll(var1.ll1lIl111lI111I * 0.92F);
      if (var2 <= 0.001F) {
         return new AutoSwap.l1I1IlllIlI(var5, var6);
      }

      Color var7 = var1.lI1lIIIl1I11lIlIIIIlIlIl1Il1I
         .getSurfaceEnableBackground()
         .lI11lIl11Il11111llll()
         .I1lllIIlIlll(var1.ll1lIl111lI111I)
         .IllI1l1l1(var1.lI1lIIIl1I11lIlIIIIlIlIl1Il1I.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var1.ll1lIl111lI111I), var2 * 0.65F);
      Color var8 = var1.lI1lIIIl1I11lIlIIIIlIlIl1Il1I
         .getPrimaryColor()
         .lI11lIl11Il11111llll()
         .IIIIlIllI1111I1lIl(0.48F)
         .I1lllIIlIlll(var1.ll1lIl111lI111I);
      return new AutoSwap.l1I1IlllIlI(var5.IllI1l1l1(var7, var2), var6.IllI1l1l1(var8, var2));
   }

   private ItemStack NbtItemFilter(ItemStack var1) {
      ItemStack var2 = var1.copy();
      var2.setCount(1);
      return var2;
   }

   private ItemStack lI111l1l1I1l1(String var1) {
      if (var1 != null && !var1.isBlank() && GC.world != null) {
         try {
            JsonElement var2 = JsonParser.parseString(var1);
            RegistryOps var3 = GC.world.getRegistryManager().getOps(JsonOps.INSTANCE);
            DataResult var4 = ItemStack.CODEC.decode(var3, var2);
            if (var4.result().isEmpty()) {
               return ItemStack.EMPTY;
            }

            ItemStack var5 = (ItemStack)((Pair)var4.result().get()).getFirst();
            if (var5.isEmpty()) {
               return ItemStack.EMPTY;
            }

            var5.setCount(1);
            return var5;
         } catch (Exception var6) {
            return ItemStack.EMPTY;
         }
      } else {
         return ItemStack.EMPTY;
      }
   }

   private void II1Il11l111II11IIl(AutoSwap.II1Il11l111II11IIl var1, int var2, boolean var3) {
      ItemStack var4 = this.lIllll1l1II1Il1Il(var2);
      float var5 = this.IIlIIllIIl11ll1llllIlllIlI[var2].I1IlII1l1l1lll();
      float var6 = this.I1Il11lI11lIIll1l(var2);
      float var7 = (var1.llll111IlI1I111llllII1Ill11 + var1.ll1llI11lll11lll1) / 2.0F + var5 * 4.0F;
      float var8 = var1.lI11I11Ill + (float)Math.cos(var6) * var7;
      float var9 = var1.lI1IIII11l + (float)Math.sin(var6) * var7;
      if (!var4.isEmpty() && var4.getItem() != Items.AIR) {
         if (var3) {
            this.II1Il11l111II11IIl(var1, var4, var8, var9);
         } else {
            var1.IIIIIll1II1lI1l1lIIlII.drawItem(var4, (int)(var8 - 8.0F), (int)(var9 - 8.0F));
         }
      } else {
         if (!var3) {
            this.II1Il11l111II11IIl(var1, var8, var9, var5);
         }
      }
   }

   private void ll1I1Il11I1Ill11lll1IllI1Il() {
      for (AutoSwap.IllI1l1l1 var4 : this.lllIlll1IIIl1l1II1) {
         var4.clear();
      }

      this.llllIIII1 = -1;
      this.IIl11lllllIl1IIIl = System.currentTimeMillis() + 250L;
   }

   private void IllI1l1l1(AutoSwap.II1Il11l111II11IIl var1) {
      for (int var2 = 0; var2 < 3; var2++) {
         this.II1Il11l111II11IIl(var1, var2, false);
      }

      Il1III11llIlIlIl1l1IlI1IIlI.flush();

      for (int var3 = 0; var3 < 3; var3++) {
         this.II1Il11l111II11IIl(var1, var3, true);
      }
   }

   private Slot load() {
      return null;
   }

   private float IIl11ll11IIIllI1I11111l1I() {
      return (float)(GC.mouse.getX() * GC.getWindow().getScaledWidth() / GC.getWindow().getWidth());
   }

   @EventTarget(4)
   public void onRenderScreen(RenderScreenEvent var1) {
      if (GC.player != null && GC.world != null) {
         if (this.mode.lI1IlIl1I11II111l11l(1)) {
            if (GC.currentScreen == null) {
               if (this.lI1ll1lIIIIII1I != -1) {
                  this.I1Il11I1111I1I1ll111IIIlIll();
               } else {
                  this.l1I1IlllIlI(var1);
               }
            }
         } else {
            if (this.IlIllIll1lIlIlI1IlII11 || this.lI111lIlII1II1lI1I11l) {
               this.I1Il11I1111I1I1ll111IIIlIll();
            }
         }
      }
   }

   private ItemStack I11lIIl1I1(String var1) {
      if (var1 != null && !var1.isBlank()) {
         Identifier var2 = Identifier.tryParse(var1);
         if (var2 != null && Registries.ITEM.containsId(var2)) {
            Item var3 = (Item)Registries.ITEM.get(var2);
            return var3 == Items.AIR ? ItemStack.EMPTY : var3.getDefaultStack();
         } else {
            return ItemStack.EMPTY;
         }
      } else {
         return ItemStack.EMPTY;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void CaptchaLogger(int var1, int var2) {
      if (var1 == 1) {
         this.l1Il1I1I1I1I1l1l1llI111I(var2);
      } else {
         if (var1 == 0) {
            this.lI1II1ll1IIlI1l1lIl1(var2);
         }
      }
   }

   private String SkullItemFilter(ItemStack var1) {
      if (var1 != null && !var1.isEmpty() && GC.world != null) {
         try {
            RegistryOps var2 = GC.world.getRegistryManager().getOps(JsonOps.INSTANCE);
            DataResult var3 = ItemStack.CODEC.encodeStart(var2, var1);
            return var3.result().<String>map(JsonElement::toString).orElse(null);
         } catch (Exception var4) {
            return null;
         }
      } else {
         return null;
      }
   }

   @EventTarget
   public void IllI1l1l1(IllIl11l111Il11IlI1Il var1) {
      if (this.mode.lI1IlIl1I11II111l11l(1) && this.IlIllIll1lIlIlI1IlII11 && GC.player != null && GC.world != null && GC.currentScreen == null) {
         if (var1.I1IlllII1ll1() == 1) {
            float var2 = this.IIl11ll11IIIllI1I11111l1I();
            float var3 = this.Il1II1lI();
            float var4 = GC.getWindow().getScaledWidth() / 2.0F;
            float var5 = GC.getWindow().getScaledHeight() / 2.0F;
            if (var1.l11I1I11I1() == 1 && this.UserSearchApi(var2, var3, var4, var5)) {
               this.ll1I1Il11I1Ill11lll1IllI1Il();
            } else {
               int var6 = this.IllI1l1l1(var2, var3, var4, var5, 60.0F);
               if (var6 != -1) {
                  this.CaptchaLogger(var1.l11I1I11I1(), var6);
               }
            }
         }
      }
   }

   private Slot ItemFilter(ItemStack var1) {
      return this.IlIlII1l1lI1I1l1III1llllI1111(var1)
         ? null
         : l1lII1IllIII.II1Il11l111II11IIl(
            var1.getItem(),
            Comparator.comparing(var0 -> var0.getStack().hasEnchantments()),
            var2 -> var2.id != 46 && var2.id != 45 && this.l1I1IlllIlI(var2.getStack(), var1)
         );
   }

   private void l1IIl11lI(AutoSwap.II1Il11l111II11IIl var1) {
      if (!(var1.ll1lIl111lI111I <= 0.5F)) {
         String var2;
         String var3;
         if (var1.IllIl1I1IIllIl1IllIll11II1I1lI) {
            var2 = "Вторая рука";
            var3 = "ПКМ очистить всё";
         } else if (var1.I111IllI11I1I1lI != -1) {
            ItemStack var4 = this.lIllll1l1II1Il1Il(var1.I111IllI11I1I1lI);
            boolean var5 = var4.isEmpty() || var4.getItem() == Items.AIR;
            var2 = var5 ? "Пустой слот" : var4.getName().getString();
            var3 = this.l1lll11l1l(var1.I111IllI11I1I1lI, var5);
         } else {
            var2 = "AutoSwap";
            var3 = "Наведитесь на нужный предмет";
         }

         Font var10 = Fonts.NEW_SEMIBOLD.getFont(7.5F);
         Font var11 = Fonts.NEW_MEDIUM.getFont(5.5F);
         float var6 = Math.max(var10.width(var2), var11.width(var3)) + 20.0F;
         float var7 = var1.lI11I11Ill - var6 / 2.0F;
         float var8 = var1.lI1IIII11l - var1.ll1llI11lll11lll1 - 38.0F;
         float var9 = Gy.lIll1Il1lll111l11l1I1llllI().getBlurPower();
         if (var9 > 0.0F) {
            IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(
               var1.llII11l11Il1IIIll1.peek().getPositionMatrix(),
               var7,
               var8,
               var6,
               27.0F,
               var9,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(7.0F),
               Color.Sa.I1lllIIlIlll(var1.ll1lIl111lI111I),
               true,
               false
            );
         }

         var1.IIIIIll1II1lI1l1lIIlII
            .drawRoundedRect(
               var7,
               var8,
               var6,
               27.0F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(7.0F),
               var1.lI1lIIIl1I11lIlIIIIlIlIl1Il1I.getLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var1.ll1lIl111lI111I * 0.92F)
            );
         var1.IIIIIll1II1lI1l1lIIlII
            .drawText(
               var10,
               var2,
               var1.lI11I11Ill - var10.width(var2) / 2.0F,
               var8 + 5.0F,
               var1.lI1lIIIl1I11lIlIIIIlIlIl1Il1I.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var1.ll1lIl111lI111I)
            );
         var1.IIIIIll1II1lI1l1lIIlII
            .drawText(
               var11,
               var3,
               var1.lI11I11Ill - var11.width(var3) / 2.0F,
               var8 + 16.0F,
               var1.lI1lIIIl1I11lIlIIIIlIlIl1Il1I.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var1.ll1lIl111lI111I)
            );
      }
   }

   private int Illll1l1l1Il(ItemStack var1) {
      if (!this.IlIlII1l1lI1I1l1III1llllI1111(var1) && GC.player != null && GC.player.currentScreenHandler != null) {
         int var2 = 0;

         for (Slot var4 : GC.player.currentScreenHandler.slots) {
            if (var4.id != 46) {
               ItemStack var5 = var4.getStack();
               if (this.l1I1IlllIlI(var5, var1)) {
                  var2 += var5.getCount();
               }
            }
         }

         return var2;
      } else {
         return 0;
      }
   }

   private void IllI1l1l1(Slot var1) {
      if (var1 != null) {
         if (I111Ill1lIllIIIl.IllI1l1l1(AutoTotem.class) && I111Ill1lIllIIIl.IllI1l1l1(AutoSwap.class)) {
            I111Ill1lIllIIIl.II1Il11l111II11IIl(AutoSwap.class, () -> {
               if (I111Ill1lIllIIIl.IllI1l1l1(AutoTotem.class)) {
                  l1lII1IllIII.II1Il11l111II11IIl(var1, Hand.OFF_HAND, true);
               }
            });
            OffHandManager.lI11III1IIll11l1II1l1IIII.reset();
         }
      }
   }

   private String l1lll11l1l(int var1, boolean var2) {
      if (var2) {
         return "ЛКМ привязать";
      } else {
         return this.lIllllII11IIIll11I(var1) ? "Нет в инвентаре" : "ПКМ очистить";
      }
   }

   private void II1Il11l111II11IIl(AutoSwap.II1Il11l111II11IIl var1, float var2) {
      var1.llII11l11Il1IIIll1.push();
      var1.llII11l11Il1IIIll1.translate(var1.lI11I11Ill, var1.lI1IIII11l, 0.0F);
      var1.llII11l11Il1IIIll1.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var2));
      var1.llII11l11Il1IIIll1.translate(-var1.lI11I11Ill, -var1.lI1IIII11l, 0.0F);
   }

   @Override
   public void load(JsonObject var1) {
      super.load(var1);
      if (var1 != null && var1.has("WheelItems") && var1.get("WheelItems").isJsonArray()) {
         for (AutoSwap.IllI1l1l1 var5 : this.lllIlll1IIIl1l1II1) {
            var5.clear();
         }

         JsonArray var6 = var1.getAsJsonArray("WheelItems");

         for (int var7 = 0; var7 < this.lllIlll1IIIl1l1II1.length && var7 < var6.size(); var7++) {
            this.lllIlll1IIIl1l1II1[var7].l1lll11l1l(var6.get(var7));
         }
      }
   }

   private Item II1Il11l111II11IIl(ModeSetting var1) {
      return switch (var1.getIndex()) {
         case 0 -> Items.PLAYER_HEAD;
         case 1 -> Items.TOTEM_OF_UNDYING;
         case 2 -> Items.GOLDEN_APPLE;
         case 3 -> Items.SHIELD;
         default -> Items.AIR;
      };
   }

   private void l1I1IlllIlI(AutoSwap.II1Il11l111II11IIl var1) {
      float var2 = this.l1111l11lIlII();
      float var3 = this.III11ll11Illll11lII1l();
      float var4 = var2 - var3;
      boolean var5 = this.llllIIII1 != -1 && System.currentTimeMillis() <= this.IIl11lllllIl1IIIl;

      for (int var6 = 0; var6 < 3; var6++) {
         float var7 = this.IIlIIllIIl11ll1llllIlllIlI[var6].II1Il11l111II11IIl(var6 == var1.I111IllI11I1I1lI ? 1.0F : 0.0F);
         boolean var8 = this.lIllllII11IIIll11I(var6);
         AutoSwap.l1I1IlllIlI var9 = this.II1Il11l111II11IIl(var1, var7, var5 && var6 == this.llllIIII1, var8);
         float var10 = var1.ll1llI11lll11lll1 + var7 * 6.0F;
         this.II1Il11l111II11IIl(var1, var6 * var2 + var3 * 0.5F);
         this.II1Il11l111II11IIl(var1, var10, var4, var9.lIlIIIIIlIII1lllIl11I, var9.lI1llIlIlI1IIll1l);
         if (var7 > 0.01F) {
            IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(
               var1.llII11l11Il1IIIll1.peek().getPositionMatrix(),
               var1.lI11I11Ill - var10,
               var1.lI1IIII11l - var10,
               var10 * 2.0F,
               var10 * 2.0F,
               1.35F + var7,
               var4,
               0.0F,
               var1.lI1lIIIl1I11lIlIIIIlIlIl1Il1I.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var1.ll1lIl111lI111I * var7 * 0.8F)
            );
         }

         var1.llII11l11Il1IIIll1.pop();
      }
   }

   private AutoSwap.II1Il11l111II11IIl l1I1IlllIlI(org.zenith.utility.render.display.base.Animation var1, float var2) {
      float var3 = GC.getWindow().getScaledWidth() / 2.0F;
      float var4 = GC.getWindow().getScaledHeight() / 2.0F;
      float var5 = 0.85F + 0.15F * var2;
      float var6 = 60.0F * var5;
      float var7 = 94.0F * var5;
      int var8 = this.IlIllIll1lIlIlI1IlII11 ? this.IllI1l1l1(var1.getMouseX(), var1.getMouseY(), var3, var4, var6) : -1;
      boolean var9 = this.IlIllIll1lIlIlI1IlII11 && this.UserSearchApi(var1.getMouseX(), var1.getMouseY(), var3, var4);
      ZenithStyle var10 = Gy.MojangApi().getCurrentStyle();
      return var10 == null
         ? null
         : new AutoSwap.II1Il11l111II11IIl(
            var1, l11llIIll11l11I1IIllIll1.l1I1IlllIlI(var1.getMatrices()), var3, var4, var6, var7, var5, var2, var8, var9, var10
         );
   }

   private boolean l1I1IlllIlI(ItemStack var1, ItemStack var2) {
      if (!var1.isEmpty() && !var2.isEmpty()) {
         return var2.getItem() != Items.PLAYER_HEAD ? var1.getItem() == var2.getItem() : ItemStack.areItemsAndComponentsEqual(var1, var2);
      } else {
         return false;
      }
   }

   private boolean lIllllII11IIIll11I(int var1) {
      ItemStack var2 = this.lIllll1l1II1Il1Il(var1);
      return !this.IlIlII1l1lI1I1l1III1llllI1111(var2) && this.ItemFilter(var2) == null && !this.PotionItemFilter(var2);
   }

   private AutoSwap.II1Il11l111II11IIl l1IIl11lI(org.zenith.utility.render.display.base.Animation var1, float var2) {
      return null;
   }

   private float Il1II1lI() {
      return (float)(GC.mouse.getY() * GC.getWindow().getScaledHeight() / GC.getWindow().getHeight());
   }

   private float I1Il11lI11lIIll1l(int var1) {
      return (float)((-Math.PI / 2) + (Math.PI * 2) * ((var1 + 0.5) / 3.0));
   }

   private void lIIl11l111lIIl1ll(AutoSwap.II1Il11l111II11IIl var1) {
      float var2 = 32.0F * var1.Il1IIll1I1IlI11llIl111I1Il;
      var1.IIIIIll1II1lI1l1lIIlII
         .drawRoundedRect(
            var1.lI11I11Ill - var2,
            var1.lI1IIII11l - var2,
            var2 * 2.0F,
            var2 * 2.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var2),
            var1.lI1lIIIl1I11lIlIIIIlIlIl1Il1I.getLeftBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var1.ll1lIl111lI111I * 0.97F)
         );
      if (var1.IllIl1I1IIllIl1IllIll11II1I1lI) {
         var1.IIIIIll1II1lI1l1lIIlII
            .drawRoundedBorder(
               var1.lI11I11Ill - var2 - 1.0F,
               var1.lI1IIII11l - var2 - 1.0F,
               (var2 + 1.0F) * 2.0F,
               (var2 + 1.0F) * 2.0F,
               1.2F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var2 + 1.0F),
               var1.lI1lIIIl1I11lIlIIIIlIlIl1Il1I.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var1.ll1lIl111lI111I * 0.75F)
            );
      }
   }

   private void II1Il11l111II11IIl(AutoSwap.II1Il11l111II11IIl var1) {
      float var2 = Gy.lIll1Il1lll111l11l1I1llllI().getBlurPower();
      if (!(var2 <= 0.0F)) {
         float var3 = var1.ll1llI11lll11lll1 + 7.0F;
         IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(
            var1.llII11l11Il1IIIll1.peek().getPositionMatrix(),
            var1.lI11I11Ill - var3,
            var1.lI1IIII11l - var3,
            var3 * 2.0F,
            var3 * 2.0F,
            var2,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var3),
            Color.Sa.I1lllIIlIlll(var1.ll1lIl111lI111I * 0.92F),
            true,
            false
         );
      }
   }

   private void l1lll11l1l(AutoSwap.II1Il11l111II11IIl var1) {
      this.lIIl11l111lIIl1ll(var1);
      if (GC.player != null) {
         ItemStack var2 = GC.player.getOffHandStack();
         if (!var2.isEmpty() && var2.getItem() != Items.AIR) {
            var1.IIIIIll1II1lI1l1lIIlII.drawItem(var2, (int)(var1.lI11I11Ill - 8.0F), (int)(var1.lI1IIII11l - 8.0F));
         }
      }
   }

   private void l1I1IlllIlI(lIllI1IlIlIlII1I1 var1) {
      DefaultedList var2 = GC.player.currentScreenHandler.slots;
      if (var1.IIIl1lllllIl1lIIIlI1lI() >= 0 && var1.IIIl1lllllIl1lIIIlI1lI() < var2.size()) {
         ItemStack var3 = ((Slot)var2.get(var1.IIIl1lllllIl1lIIIlI1lI())).getStack();
         if (!var3.isEmpty() && var3.getItem() != Items.AIR) {
            AutoSwap.IllI1l1l1 var4 = this.ll1lI11I11l1Il1II(this.lI1ll1lIIIIII1I);
            if (var4 != null) {
               var4.lIIl11l111lIIl1ll(var3);
               var1.setCancelled(true);
               GC.setScreen(null);
               this.I1Il11I1111I1I1ll111IIIlIll();
            }
         }
      }
   }

   private void II1Il11l111II11IIl(AutoSwap.II1Il11l111II11IIl var1, float var2, float var3, float var4) {
      Color var5 = var1.lI1lIIIl1I11lIlIIIIlIlIl1Il1I
         .getTextTertiary()
         .lI11lIl11Il11111llll()
         .I1lllIIlIlll(var1.ll1lIl111lI111I * (0.62F + var4 * 0.38F));
      var1.IIIIIll1II1lI1l1lIIlII
         .drawRoundedRect(var2 - 5.0F, var3 - 0.7F, 10.0F, 1.4F, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.7F), var5);
      var1.IIIIIll1II1lI1l1lIIlII
         .drawRoundedRect(var2 - 0.7F, var3 - 5.0F, 1.4F, 10.0F, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.7F), var5);
   }

   @EventTarget
   public void onKey(KeyEvent var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (GC.player != null && GC.player.currentScreenHandler instanceof PlayerScreenHandler) {
         if (this.mode.lI1IlIl1I11II111l11l(1)) {
            this.l1I1IlllIlI(var1);
         } else if (GC.currentScreen == null) {
            if (var1.I1IlllII1ll1() == 1) {
               Slot var2 = this.llI1ll1IIll1lIIIl111I11l();
               if (var1.l1IIIIl1lII1IlIIIll1(this.keyToSwap.getKeyCode())) {
                  Slot var3 = l1lII1IllIII.II1Il11l111II11IIl(
                     this.II1Il11l111II11IIl(this.itemType),
                     Comparator.comparing(var0 -> var0.getStack().hasEnchantments()),
                     var1x -> var1x != var2 && var1x.id != 46 && var1x.id != 45
                  );
                  Slot var4 = l1lII1IllIII.II1Il11l111II11IIl(
                     this.II1Il11l111II11IIl(this.swapType),
                     Comparator.comparing(var0 -> var0.getStack().hasEnchantments()),
                     var1x -> var1x != var2 && var1x.id != 46 && var1x.id != 45
                  );
                  Slot var5 = var3 != null && GC.player.getOffHandStack().getItem() != var3.getStack().getItem() ? var3 : var4;
                  this.IllI1l1l1(var5);
               }

               if (var1.l1IIIIl1lII1IlIIIll1(this.keyToSwapCerb.getKeyCode()) && var2 != null) {
                  this.IllI1l1l1(var2);
               }
            }
         }
      }
   }

   private void II1Il11l111II11IIl(AutoSwap.II1Il11l111II11IIl var1, ItemStack var2, float var3, float var4) {
      int var5 = this.Illll1l1l1Il(var2);
      if (var5 > 1) {
         Font var6 = Fonts.NEW_SEMIBOLD.getFont(6.0F);
         String var7 = String.valueOf(var5);
         float var8 = var3 + 8.0F - var6.width(var7);
         float var9 = var4 + 5.5F;
         var1.IIIIIll1II1lI1l1lIIlII
            .drawText(
               var6,
               var7,
               var8 + 0.5F,
               var9 + 0.5F,
               var1.lI1lIIIl1I11lIlIIIIlIlIl1Il1I.getRightBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var1.ll1lIl111lI111I)
            );
         var1.IIIIIll1II1lI1l1lIIlII
            .drawText(var6, var7, var8, var9, var1.lI1lIIIl1I11lIlIIIIlIlIl1Il1I.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var1.ll1lIl111lI111I));
      }
   }

   private void I1lll11Il1l1lIllIll(boolean var1) {
      if (GC != null && GC.mouse != null) {
         if (var1) {
            if (!this.lI111lIlII1II1lI1I11l) {
               GC.mouse.unlockCursor();
               this.lI111lIlII1II1lI1I11l = true;
            }
         } else {
            if (this.lI111lIlII1II1lI1I11l) {
               if (GC.currentScreen == null) {
                  GC.mouse.lockCursor();
               }

               this.lI111lIlII1II1lI1I11l = false;
            }
         }
      }
   }

   private boolean IlIlII1l1lI1I1l1III1llllI1111(ItemStack var1) {
      return var1 == null || var1.isEmpty() || var1.getItem() == Items.AIR;
   }

   private float l1111l11lIlII() {
      return 120.0F;
   }

   private void l1I1IlllIlI(KeyEvent var1) {
      if (var1.lI1IlIl1I11II111l11l(this.wheelBind.getKeyCode())) {
         if (var1.I1IlllII1ll1() == 1) {
            this.l111IIlII1II11Ill1ll1IlII();
         } else if (var1.I1IlllII1ll1() == 0) {
            if (this.lI1ll1lIIIIII1I != -1 && GC.currentScreen instanceof InventoryScreen) {
               return;
            }

            this.I1Il11I1111I1I1ll111IIIlIll();
         }
      }
   }

   private void lI1II1ll1IIlI1l1lIl1(int var1) {
      this.lI1ll1lIIIIII1I = var1;
      GC.setScreen(new InventoryScreen(GC.player));
   }

   private AutoSwap() {
      for (int var1 = 0; var1 < this.lllIlll1IIIl1l1II1.length; var1++) {
         this.lllIlll1IIIl1l1II1[var1] = new AutoSwap.IllI1l1l1();
      }
   }

   private boolean UserSearchApi(float var1, float var2, float var3, float var4) {
      float var5 = var1 - var3;
      float var6 = var2 - var4;
      return Math.sqrt(var5 * var5 + var6 * var6) <= 21.0;
   }

   private void I1IlII1l1l1lll(int var1) {
      if (var1 == -1) {
         this.IIl11II1ll1 = -1;
      } else if (var1 != this.IIl11II1ll1) {
         ItemStack var2 = this.lIllll1l1II1Il1Il(var1);
         if (var2.isEmpty() || var2.getItem() == Items.AIR) {
            this.IIl11II1ll1 = -1;
         } else if (this.l1I1IlllIlI(GC.player.getOffHandStack(), var2)) {
            this.IIl11II1ll1 = var1;
         } else {
            Slot var3 = this.ItemFilter(var2);
            if (var3 == null) {
               this.IIl11II1ll1 = var1;
            } else {
               this.IllI1l1l1(var3);
               this.IIl11II1ll1 = var1;
            }
         }
      }
   }

   private void I1Il11I1111I1I1ll111IIIlIll() {
      this.IlIllIll1lIlIlI1IlII11 = false;
      this.lI1ll1lIIIIII1I = -1;
      this.llllIIII1 = -1;
      this.IIl11II1ll1 = -1;
      this.IIl11lllllIl1IIIl = 0L;
      this.I1lll11Il1l1lIllIll(false);
   }

   private int IllI1l1l1(float var1, float var2, float var3, float var4, float var5) {
      float var6 = var1 - var3;
      float var7 = var2 - var4;
      float var8 = (float)Math.sqrt(var6 * var6 + var7 * var7);
      if (var8 < var5 * 0.35F) {
         return -1;
      }

      double var9 = Math.atan2(var7, var6) + (Math.PI / 2);
      if (var9 < 0.0) {
         var9 += Math.PI * 2;
      }

      int var11 = (int)Math.floor(var9 / (Math.PI * 2) * 3.0);
      return var11 >= 0 && var11 < 3 ? var11 : -1;
   }

   private void l111IIlII1II11Ill1ll1IlII() {
      if (GC.currentScreen == null) {
         this.IlIllIll1lIlIlI1IlII11 = true;
         this.I1lll11Il1l1lIllIll(true);
      }
   }

   private void l1Il1I1I1I1I1l1l1llI111I(int var1) {
      AutoSwap.IllI1l1l1 var2 = this.ll1lI11I11l1Il1II(var1);
      if (var2 != null) {
         var2.clear();
         this.llllIIII1 = var1;
         this.IIl11lllllIl1IIIl = System.currentTimeMillis() + 250L;
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.I1Il11I1111I1I1ll111IIIlIll();
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   public static final class II1Il11l111II11IIl {
      private final org.zenith.utility.render.display.base.Animation IIIIIll1II1lI1l1lIIlII;
      private final MatrixStack llII11l11Il1IIIll1;
      private final float lI11I11Ill;
      private final float lI1IIII11l;
      private final float llll111IlI1I111llllII1Ill11;
      private final float ll1llI11lll11lll1;
      private final float Il1IIll1I1IlI11llIl111I1Il;
      private final float ll1lIl111lI111I;
      private final int I111IllI11I1I1lI;
      private final boolean IllIl1I1IIllIl1IllIll11II1I1lI;
      private final ZenithStyle lI1lIIIl1I11lIlIIIIlIlIl1Il1I;
      private static final int __avt = 0;

      private II1Il11l111II11IIl(
         org.zenith.utility.render.display.base.Animation var1,
         MatrixStack var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         int var9,
         boolean var10,
         ZenithStyle var11
      ) {
         this.IIIIIll1II1lI1l1lIIlII = var1;
         this.llII11l11Il1IIIll1 = var2;
         this.lI11I11Ill = var3;
         this.lI1IIII11l = var4;
         this.llll111IlI1I111llllII1Ill11 = var5;
         this.ll1llI11lll11lll1 = var6;
         this.Il1IIll1I1IlI11llIl111I1Il = var7;
         this.ll1lIl111lI111I = var8;
         this.I111IllI11I1I1lI = var9;
         this.IllIl1I1IIllIl1IllIll11II1I1lI = var10;
         this.lI1lIIIl1I11lIlIIIIlIlIl1Il1I = var11;
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   final class IllI1l1l1 {
      private String IIl1lI1I11llI11ll = "minecraft:air";
      private String IllllIllI1lIl1l;
      private ItemStack llI11lI1II1lII1IIIII1llll;
      private static final int __avt = 23070;

      private void lIIl11l111lIIl1ll(ItemStack var1) {
         if (__avt == 23070) {
            if (AutoSwap.this.IlIlII1l1lI1I1l1III1llllI1111(var1)) {
               this.clear();
            } else {
               ItemStack var2 = AutoSwap.this.NbtItemFilter(var1);
               this.IIl1lI1I11llI11ll = Registries.ITEM.getId(var2.getItem()).toString();
               this.IllllIllI1lIl1l = AutoSwap.this.SkullItemFilter(var2);
               this.llI11lI1II1lII1IIIII1llll = var2;
            }
         } else {
            throw new IllegalStateException();
         }
      }

      private JsonObject save() {
         JsonObject var1 = new JsonObject();
         var1.addProperty("item", this.IIl1lI1I11llI11ll == null ? "minecraft:air" : this.IIl1lI1I11llI11ll);
         String var2 = this.IllllIllI1lIl1l;
         if ((var2 == null || var2.isBlank()) && this.llI11lI1II1lII1IIIII1llll != null && !this.llI11lI1II1lII1IIIII1llll.isEmpty()) {
            var2 = AutoSwap.this.SkullItemFilter(this.llI11lI1II1lII1IIIII1llll);
         }

         if (var2 != null && !var2.isBlank()) {
            var1.addProperty("stack", var2);
         }

         return var1;
      }

      private void clear() {
         if (__avt == 23070) {
            this.IIl1lI1I11llI11ll = "minecraft:air";
            this.IllllIllI1lIl1l = null;
            this.llI11lI1II1lII1IIIII1llll = null;
         } else {
            throw new IllegalStateException();
         }
      }

      private ItemStack l11Il1I1lI11l() {
         if (this.llI11lI1II1lII1IIIII1llll != null) {
            return this.llI11lI1II1lII1IIIII1llll;
         }

         ItemStack var1 = AutoSwap.this.lI111l1l1I1l1(this.IllllIllI1lIl1l);
         if (var1.isEmpty()) {
            var1 = AutoSwap.this.I11lIIl1I1(this.IIl1lI1I11llI11ll);
         }

         this.llI11lI1II1lII1IIIII1llll = var1;
         return var1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private void l1lll11l1l(JsonElement var1) {
         this.clear();
         if (var1 != null) {
            if (var1.isJsonPrimitive()) {
               this.IIl1lI1I11llI11ll = var1.getAsString();
            } else if (var1.isJsonObject()) {
               JsonObject var2 = var1.getAsJsonObject();
               this.IIl1lI1I11llI11ll = var2.has("item") ? var2.get("item").getAsString() : "minecraft:air";
               this.IllllIllI1lIl1l = var2.has("stack") ? var2.get("stack").getAsString() : null;
               ItemStack var3 = AutoSwap.this.lI111l1l1I1l1(this.IllllIllI1lIl1l);
               if (!var3.isEmpty()) {
                  this.llI11lI1II1lII1IIIII1llll = var3;
                  this.IIl1lI1I11llI11ll = Registries.ITEM.getId(var3.getItem()).toString();
               }
            }
         }
      }
   }

   public static final class l1I1IlllIlI {
      private final Color lIlIIIIIlIII1lllIl11I;
      private final Color lI1llIlIlI1IIll1l;
      private static final int __avt = 0;

      private l1I1IlllIlI(Color var1, Color var2) {
         this.lIlIIIIIlIII1lllIl11I = var1;
         this.lI1llIlIlI1IIll1l = var2;
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
