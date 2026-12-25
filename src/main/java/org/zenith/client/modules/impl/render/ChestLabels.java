package org.zenith.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.BlockState;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.EnderChestBlockEntity;
import net.minecraft.block.entity.LockableContainerBlockEntity;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.util.InputUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.zenith.Color;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.ButtonSetting;
import org.zenith.II1IIIII1ll1IIIl1lI1l1IIlI1I;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.Render2DEvent;
import org.zenith.PlayerTickEvent;
import org.zenith.ll11II1I1l1;
import org.zenith.ll1IIIII1I11l11;
import org.zenith.lllIl11lIl1l1l1l1;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.player.ChestSorter;
import org.zenith.client.modules.impl.player.l1lll11l1l;
import org.zenith.client.screens.chestlabel.ChestLabelScreen;
import org.zenith.client.screens.chestlabel.KitEditorPanel;
import org.zenith.utility.render.display.base.CustomDrawContext;

@ModuleInfo(name = "ChestLabels", category = ModuleCategory.RENDER, description = "module.chestlabels.description")
public final class ChestLabels extends Module {
   public static final ChestLabels aR = new ChestLabels();
   public static final int[] aS = new int[]{-1, -864197, -13379930, -11151105, -10777345, -5085441, -34104, -1092781};
   private final NumberSetting range = new NumberSetting(
      "module.chestLabels.range", 32.0F, 4.0F, 128.0F, 1.0F, "module.chestLabels.range.desc", "b"
   );
   private final NumberSetting scale2 = new NumberSetting(
      "module.chestLabels.scale", 1.0F, 0.5F, 2.0F, 0.1F, "module.chestLabels.scale.desc", "x"
   );
   private final BooleanSetting contents = new BooleanSetting("module.chestLabels.contents", "module.chestLabels.contents.desc", true);
   private final BooleanSetting autoClean = new BooleanSetting("module.chestLabels.autoClean", "module.chestLabels.autoClean.desc", false);
   private final ButtonSetting clearNear = new ButtonSetting(
      "module.chestLabels.clearNear",
      "t",
      "module.chestLabels.clearNear.desc",
      () -> notify("Снято табличек рядом: " + this.CosmeticsConfig(this.range.IlIIl1IIl1IlI1IIl1Il1()))
   );
   private final ButtonSetting clearAll = new ButtonSetting(
      "module.chestLabels.clearAll", "t", "module.chestLabels.clearAll.desc", this::Il1IlI11II
   );
   private long aZ;
   private static final Logger ba = LoggerFactory.getLogger("Zenith/ChestLabels");
   private static final Gson bb = new GsonBuilder().setPrettyPrinting().create();
   private static final Type bc = (new TypeToken<Map<String, Map<String, ChestLabels.II1Il11l111II11IIl>>>() {
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }).getType();
   private final File bd = new File(org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll, "chest_labels.json");
   private Map<String, Map<String, ChestLabels.II1Il11l111II11IIl>> I1111lIlll1lI11IIl;
   private long be;
   private String bf;
   private ChestLabels.l1I1IlllIlI bg;
   private static final int bh = 5;
   private static final int __avt = __aetherealVaultGate();

   private Map<String, Map<String, ChestLabels.II1Il11l111II11IIl>> lllII1l11IIl() {
      if (this.I1111lIlll1lI11IIl != null) {
         return this.I1111lIlll1lI11IIl;
      }

      this.I1111lIlll1lI11IIl = new HashMap<>();
      if (this.bd.isFile()) {
         try {
            Map var1 = (Map)bb.fromJson(Files.readString(this.bd.toPath(), StandardCharsets.UTF_8), bc);
            if (var1 != null) {
               var1.forEach(
                  (var1x, var2x) -> this.I1111lIlll1lI11IIl
                     .put(var1x, var2x == null ? new HashMap<>() : new HashMap<>((Map<? extends String, ? extends ChestLabels.II1Il11l111II11IIl>)var2x))
               );
            }
         } catch (IOException | RuntimeException var2) {
            ba.warn("не прочитать {}", this.bd, var2);
         }
      }

      return this.I1111lIlll1lI11IIl;
   }

   private void ll1II1lII1Ill1I11ll11() {
      try {
         File var1 = this.bd.getParentFile();
         if (var1 != null) {
            var1.mkdirs();
         }

         Files.writeString(this.bd.toPath(), bb.toJson(this.I1111lIlll1lI11IIl, bc), StandardCharsets.UTF_8);
      } catch (IOException var2) {
         ba.warn("не сохранить {}", this.bd, var2);
      }
   }

   private static BlockPos l1II1Illll1(String var0) {
      String[] var1 = var0.split(",");
      if (var1.length != 3) {
         return null;
      }

      try {
         return new BlockPos(Integer.parseInt(var1[0]), Integer.parseInt(var1[1]), Integer.parseInt(var1[2]));
      } catch (NumberFormatException var3) {
         return null;
      }
   }

   public Map<BlockPos, String> Ill11I111IIl1() {
      HashMap var1 = new HashMap();
      if (GC.world == null) {
         return var1;
      }

      Map var2 = this.lllII1l11IIl().get(this.l1lllI1lI1lllIll1Ill11IlI());
      if (var2 != null) {
         var2.forEach((var1x, var2x) -> {
            BlockPos var3 = l1II1Illll1(var1x);
            if (var3 != null) {
               var1.put(var3, var2x.text());
            }
         });
      }

      return var1;
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, BlockPos var2, ChestLabels.II1Il11l111II11IIl var3, Vec3d var4) {
      Vec3d var5 = this.I1I11llII1ll11lII1ll1IllIl111(var2);
      double var6 = Math.sqrt(var4.squaredDistanceTo(var5));
      Vec3d var8 = ll1IIIII1I11l11.lllI1l1lllIl1l1(var5);
      if (!(var8.z <= 0.0) && !(var8.z >= 1.0)) {
         float var9 = (float)Math.max(0.35, 1.0 - var6 / this.range.IlIIl1IIl1IlI1IIl1Il1() * 0.65);
         float var10 = (float)Math.max(0.3, Math.min(1.4, 3.0 / Math.max(0.5, var6))) * this.scale2.IlIIl1IIl1IlI1IIl1Il1();
         List var11 = this.contents.isEnabled() ? ChestSorter.I111I1Ill1I1I1l11l11I11I1111Il.MojangApi(var2, 5) : List.of();
         float var12 = (float)var8.x;
         float var13 = (float)var8.y;
         float var14 = var13;
         if (!var11.isEmpty()) {
            float var15 = 17.0F * var10;
            float var16 = var11.size() * var15;
            float var17 = var12 - var16 / 2.0F;
            var14 = var13 - var15 / 2.0F;
            var1.drawRoundedRect(
               var17 - 2.0F * var10,
               var14 - 1.5F * var10,
               var16 + 4.0F * var10,
               var15 + 3.0F * var10,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.0F * var10),
               new Color(0, 0, 0, (int)(64.0F * var9))
            );

            for (int var18 = 0; var18 < var11.size(); var18++) {
               ItemStack var19 = (ItemStack)var11.get(var18);
               var1.getMatrices().pushMatrix();
               var1.getMatrices().translate(var17 + var18 * var15 + 0.5F * var10, var14);
               var1.getMatrices().scale(var10, var10);
               var1.drawItem(var19, 0, 0);
               var1.drawStackOverlay(GC.textRenderer, var19, 0, 0, lllIIlI1l1II11I1lII1(var19.getCount()));
               var1.getMatrices().popMatrix();
            }
         }

         String var21 = var3.text();
         int var22 = GC.textRenderer.getWidth(var21);
         int var23 = (int)(64.0F * var9) << 24;
         int var24 = (int)(255.0F * var9) << 24 | 16777215;
         int var25 = (int)(230.0F * var9) << 24 | var3.color() & 16777215;
         var1.getMatrices().pushMatrix();
         float var20 = var11.isEmpty() ? var13 + 4.5F * var10 : var14 - 2.5F * var10;
         var1.getMatrices().translate(var12, var20);
         var1.getMatrices().scale(var10, var10);
         var1.fill(-var22 / 2 - 2, -10, var22 / 2 + 2, 0, var23);
         var1.fill(-var22 / 2 - 2, -1, var22 / 2 + 2, 0, var25);
         var1.drawText(GC.textRenderer, var21, -var22 / 2, -9, var24, false);
         var1.getMatrices().popMatrix();
      }
   }

   private void l1I1IlllIlI(l1lll11l1l.II1Il11l111II11IIl var1) {
      if (var1 != null) {
         int var2 = this.bg == ChestLabels.l1I1IlllIlI.bm ? this.l1lll11l1l(var1) : this.lIIl11l111lIIl1ll(var1);
         GC.inGameHud
            .setOverlayMessage(
               Text.literal(
                  "Кит «"
                     + var1.name()
                     + "»: ЛКМ по сундукам — "
                     + (this.bg == ChestLabels.l1I1IlllIlI.bm ? "откуда брать" : "куда класть")
                     + " · выбрано "
                     + var2
                     + " · Enter — готово"
               ),
               false
            );
      }
   }

   private int lIlll1I111() {
      Map var1 = this.lllII1l11IIl().get(this.l1lllI1lI1lllIll1Ill11IlI());
      if (var1 == null) {
         return 0;
      }

      int var2 = var1.size();
      var1.keySet().removeIf(var1x -> {
         BlockPos var2x = l1II1Illll1(var1x);
         return var2x == null || GC.world.isChunkLoaded(var2x.getX() >> 4, var2x.getZ() >> 4) && !this.llllII1lIII1I1ll1lIIIl(var2x);
      });
      int var3 = var2 - var1.size();
      if (var1.isEmpty()) {
         this.I1111lIlll1lI11IIl.remove(this.l1lllI1lI1lllIll1Ill11IlI());
      }

      if (var3 > 0) {
         this.ll1II1lII1Ill1I11ll11();
      }

      return var3;
   }

   @EventTarget
   public void II1Il11l111II11IIl(II1IIIII1ll1IIIl1lI1l1IIlI1I var1) {
      if (GC.player != null && GC.world != null && GC.currentScreen == null && GC.options.playerListKey.isPressed() && GC.options.useKey.isPressed()) {
         if (GC.crosshairTarget instanceof BlockHitResult var2
            && var2.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK
            && this.llllII1lIII1I1ll1lIIIl(var2.getBlockPos())) {
            var1.setCancelled(true);
            ChestLabels.IllI1l1l1 var5 = new ChestLabels.IllI1l1l1(this.l1lllI1lI1lllIll1Ill11IlI(), this.Illl1IlIlI1Il11ll11(var2.getBlockPos()));
            ChestLabels.II1Il11l111II11IIl var4 = this.II1Il11l111II11IIl(var5);
            GC.setScreen(new ChestLabelScreen(var5, var4 == null ? "" : var4.text(), var4 == null ? 0 : indexOf(var4.color())));
         }
      }
   }

   public void II1Il11l111II11IIl(ChestLabels.IllI1l1l1 var1, String var2, int var3) {
      Map var4 = this.lllII1l11IIl().computeIfAbsent(var1.IIIllllIll111IlIII1lII1(), var0 -> new HashMap<>());
      var4.remove(l1lI1l1111II111I11l(var1.pos()));
      if (GC.world != null) {
         BlockPos var5 = this.MovementPacketEvent(var1.pos());
         if (var5 != null) {
            var4.remove(l1lI1l1111II111I11l(var5));
         }
      }

      if (var2 != null && !var2.isBlank()) {
         var4.put(l1lI1l1111II111I11l(var1.pos()), new ChestLabels.II1Il11l111II11IIl(var2.trim(), aS[Math.floorMod(var3, aS.length)]));
      }

      if (var4.isEmpty()) {
         this.I1111lIlll1lI11IIl.remove(var1.IIIllllIll111IlIII1lII1());
      }

      this.ll1II1lII1Ill1I11ll11();
   }

   public boolean lIIIllII1I1llIIllIIlII() {
      return this.bf != null;
   }

   private BlockPos MovementPacketEvent(BlockPos var1) {
      BlockState var2 = GC.world.getBlockState(var1);
      if (var2.getBlock() instanceof ChestBlock && var2.contains(ChestBlock.CHEST_TYPE) && var2.get(ChestBlock.CHEST_TYPE) != ChestType.SINGLE) {
         BlockPos var3 = var1.offset(ChestBlock.getFacing(var2));
         if (GC.world.getBlockState(var3).getBlock() == var2.getBlock()) {
            return var3.toImmutable();
         }
      }

      return null;
   }

   public void II1Il11l111II11IIl(String var1, ChestLabels.l1I1IlllIlI var2) {
      this.bf = var1;
      this.bg = var2;
      if (!this.isEnabled()) {
         this.setToggled(true);
      }

      GC.setScreen(null);
   }

   private int l1lll11l1l(l1lll11l1l.II1Il11l111II11IIl var1) {
      return this.IllI1l1l1(var1).size();
   }

   private static void notify(String var0) {
      if (__avt == 23070) {
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Chest Labels: " + var0);
      } else {
         throw new IllegalStateException();
      }
   }

   private BlockPos Illl1IlIlI1Il11ll11(BlockPos var1) {
      BlockPos var2 = this.MovementPacketEvent(var1);
      return var2 != null && var1.compareTo(var2) > 0 ? var2 : var1.toImmutable();
   }

   private static String l1lI1l1111II111I11l(BlockPos var0) {
      return var0.getX() + "," + var0.getY() + "," + var0.getZ();
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null && GC.world != null) {
         if (this.bf != null) {
            this.ll1lI1ll111();
         }

         if (this.autoClean.isEnabled() && GC.player.age % 40 == 0) {
            this.lIlll1I111();
         }
      }
   }

   private Vec3d I1I11llII1ll11lII1ll1IllIl111(BlockPos var1) {
      Vec3d var2 = new Vec3d(var1.getX() + 0.5, var1.getY() + 0.45, var1.getZ() + 0.5);
      BlockPos var3 = this.MovementPacketEvent(var1);
      return var3 == null ? var2 : var2.add((var3.getX() - var1.getX()) * 0.5, 0.0, (var3.getZ() - var1.getZ()) * 0.5);
   }

   public List<BlockPos> IllI1l1l1(l1lll11l1l.II1Il11l111II11IIl var1) {
      ArrayList var2 = new ArrayList();
      if (GC.world == null) {
         return var2;
      }

      String var3 = this.l1lllI1lI1lllIll1Ill11IlI() + "|";

      for (String var5 : var1.lIll1lllllII1lll1IIllIl1ll11()) {
         if (var5.startsWith(var3)) {
            BlockPos var6 = l1II1Illll1(var5.substring(var3.length()));
            if (var6 != null) {
               var2.add(var6);
            }
         }
      }

      return var2;
   }

   private void Il1IlI11II() {
      if (__avt == 23070) {
         long var1 = System.currentTimeMillis();
         if (var1 > this.aZ) {
            this.aZ = var1 + 4000L;
            notify("Нажми ещё раз в течение 4 секунд — удалю все таблички на этом сервере");
         } else {
            this.aZ = 0L;
            notify("Снято табличек на этом сервере: " + this.I1l1II1Illll11IIIl1IlI11l11());
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onRender2D(Render2DEvent var1) {
      CustomDrawContext var2 = var1.l1llII1IIlIlIIlI1();
      if (var2 != null && GC.player != null && GC.world != null) {
         if (this.bf != null && this.bg == ChestLabels.l1I1IlllIlI.bm) {
            l1lll11l1l.II1Il11l111II11IIl var3 = l1lll11l1l.IIII1IlIlI1l1l1lIllI1lIlIII(this.bf);
            if (var3 != null) {
               Font var4 = Fonts.NEW_MEDIUM.getFont(7.0F * this.scale2.IlIIl1IIl1IlI1IIl1Il1());

               for (BlockPos var6 : this.IllI1l1l1(var3)) {
                  Vec3d var7 = ll1IIIII1I11l11.lllI1l1lllIl1l1(this.I1I11llII1ll11lII1ll1IllIl111(var6).add(0.0, 0.35, 0.0));
                  if (!(var7.z <= 0.0) && !(var7.z >= 1.0)) {
                     String var8 = "откуда: " + var3.name();
                     float var9 = var4.width(var8) + 8.0F;
                     float var10 = var4.height() + 5.0F;
                     float var11 = (float)var7.x - var9 / 2.0F;
                     float var12 = (float)var7.y - var10;
                     var2.drawRoundedRect(
                        var11,
                        var12,
                        var9,
                        var10,
                        org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F),
                        new Color(12, 40, 24, 190)
                     );
                     var2.drawText(var4, var8, var11 + 4.0F, var12 + 2.5F, Color.Ill1lI1l1IlI1ll1llll(aS[2]));
                  }
               }
            }
         }

         Map var13 = this.lllII1l11IIl().get(this.l1lllI1lI1lllIll1Ill11IlI());
         if (var13 != null && !var13.isEmpty()) {
            Vec3d var14 = GC.getEntityRenderDispatcher().camera.getCameraPos();
            double var15 = this.range.IlIIl1IIl1IlI1IIl1Il1() * this.range.IlIIl1IIl1IlI1IIl1Il1();
            ArrayList var16 = new ArrayList();

            for (Entry var19 : var13.entrySet()) {
               BlockPos var21 = l1II1Illll1((String)var19.getKey());
               if (var21 != null && var14.squaredDistanceTo(this.I1I11llII1ll11lII1ll1IllIl111(var21)) <= var15) {
                  var16.add(Map.entry(var21, (ChestLabels.II1Il11l111II11IIl)var19.getValue()));
               }
            }

            var16.sort(
               (var2x, var3x) -> Double.compare(
                  var14.squaredDistanceTo(this.I1I11llII1ll11lII1ll1IllIl111((BlockPos)var3x.getKey())),
                  var14.squaredDistanceTo(this.I1I11llII1ll11lII1ll1IllIl111((BlockPos)var2x.getKey()))
               )
            );

            for (Entry var20 : var16) {
               this.II1Il11l111II11IIl(var2, (BlockPos)var20.getKey(), (ChestLabels.II1Il11l111II11IIl)var20.getValue(), var14);
            }
         }
      }
   }

   private String l1lllI1lI1lllIll1Ill11IlI() {
      ServerInfo var1 = GC.getCurrentServerEntry();
      String var2 = var1 != null
         ? var1.address
         : (GC.isInSingleplayer() && GC.getServer() != null ? "local:" + GC.getServer().getSaveProperties().getLevelName() : "local");
      return var2.toLowerCase(Locale.ROOT) + "|" + GC.world.getRegistryKey().getValue();
   }

   private ChestLabels() {
   }

   public int I1l1II1Illll11IIIl1IlI11l11() {
      if (GC.world == null) {
         return 0;
      }

      Map var1 = this.lllII1l11IIl().remove(this.l1lllI1lI1lllIll1Ill11IlI());
      if (var1 == null) {
         return 0;
      }

      this.ll1II1lII1Ill1I11ll11();
      return var1.size();
   }

   @EventTarget
   public void II1Il11l111II11IIl(lllIl11lIl1l1l1l1 var1) {
      if (GC.player != null && GC.world != null && GC.currentScreen == null && this.llllII1lIII1I1ll1lIIIl(var1.IlI1Il111Il1I1I1I1lII())) {
         if (this.bf != null) {
            var1.setCancelled(true);
            long var10 = System.currentTimeMillis();
            if (var10 - this.be >= 350L) {
               this.be = var10;
               this.l1I1lII1llI1Il1I11lII1lll(var1.IlI1Il111Il1I1I1I1lII());
            }
         } else if (GC.options.playerListKey.isPressed()) {
            var1.setCancelled(true);
            long var2 = System.currentTimeMillis();
            if (var2 - this.be >= 350L) {
               this.be = var2;
               ChestLabels.IllI1l1l1 var4 = new ChestLabels.IllI1l1l1(this.l1lllI1lI1lllIll1Ill11IlI(), this.Illl1IlIlI1Il11ll11(var1.IlI1Il111Il1I1I1I1lII()));
               ChestLabels.II1Il11l111II11IIl var5 = this.II1Il11l111II11IIl(var4);
               String var6 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate("module.chestSorter.sourceLabel");
               String var7 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate("module.chestSorter.targetLabel");
               String var8;
               byte var9;
               if (var5 != null && var5.text().equalsIgnoreCase(var6)) {
                  var8 = var7;
                  var9 = 5;
               } else if (var5 != null && var5.text().equalsIgnoreCase(var7)) {
                  var8 = null;
                  var9 = 0;
               } else {
                  var8 = var6;
                  var9 = 2;
               }

               this.II1Il11l111II11IIl(var4, var8, var9);
               GC.inGameHud
                  .setOverlayMessage(
                     Text.literal(var8 == null ? "Метка снята" : "Сундук: «" + var8 + "»" + (var8.equals(var7) ? " — сюда всё" : " — отсюда берём")), false
                  );
            }
         }
      }
   }

   public ChestLabels.IllI1l1l1 ll1lI1l111lllllI1(BlockPos var1) {
      return new ChestLabels.IllI1l1l1(this.l1lllI1lI1lllIll1Ill11IlI(), this.Illl1IlIlI1Il11ll11(var1));
   }

   private int lIIl11l111lIIl1ll(l1lll11l1l.II1Il11l111II11IIl var1) {
      int var2 = 0;

      for (String var4 : this.Ill11I111IIl1().values()) {
         if (var4.trim().equalsIgnoreCase(var1.name())) {
            var2++;
         }
      }

      return var2;
   }

   @EventTarget
   public void II1Il11l111II11IIl(ll11II1I1l1 var1) {
      if (GC.player != null
         && GC.world != null
         && (this.bf != null || GC.options.playerListKey.isPressed())
         && this.llllII1lIII1I1ll1lIIIl(var1.IlI1Il111Il1I1I1I1lII())) {
         var1.setCancelled(true);
      }
   }

   private ChestLabels.II1Il11l111II11IIl II1Il11l111II11IIl(ChestLabels.IllI1l1l1 var1) {
      Map var2 = this.lllII1l11IIl().get(var1.IIIllllIll111IlIII1lII1());
      if (var2 == null) {
         return null;
      }

      ChestLabels.II1Il11l111II11IIl var3 = (ChestLabels.II1Il11l111II11IIl)var2.get(l1lI1l1111II111I11l(var1.pos()));
      if (var3 == null && GC.world != null) {
         BlockPos var4 = this.MovementPacketEvent(var1.pos());
         var3 = var4 == null ? null : (ChestLabels.II1Il11l111II11IIl)var2.get(l1lI1l1111II111I11l(var4));
      }

      return var3;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static String lllIIlI1l1II11I1lII1(int var0) {
      if (var0 <= 1) {
         return null;
      } else {
         return var0 < 1000 ? String.valueOf(var0) : String.format(Locale.ROOT, "%.1fk", var0 / 1000.0F).replace(".0k", "k");
      }
   }

   private void l1I1lII1llI1Il1I11lII1lll(BlockPos var1) {
      l1lll11l1l.II1Il11l111II11IIl var2 = l1lll11l1l.IIII1IlIlI1l1l1lIllI1lIlIII(this.bf);
      if (var2 != null) {
         if (this.bg == ChestLabels.l1I1IlllIlI.bm) {
            l1lll11l1l.IlII1lII1lIIIll(var2.name(), this.I1IIlll1lIlI11lll11l11lI1l(var1));
         } else {
            ChestLabels.IllI1l1l1 var3 = new ChestLabels.IllI1l1l1(this.l1lllI1lI1lllIll1Ill11IlI(), this.Illl1IlIlI1Il11ll11(var1));
            ChestLabels.II1Il11l111II11IIl var4 = this.II1Il11l111II11IIl(var3);
            boolean var5 = var4 != null && var4.text().equalsIgnoreCase(var2.name());
            this.II1Il11l111II11IIl(var3, var5 ? null : var2.name(), 4);
         }

         GC.player.swingHand(Hand.MAIN_HAND);
         this.l1I1IlllIlI(l1lll11l1l.IIII1IlIlI1l1l1lIllI1lIlIII(this.bf));
      }
   }

   public String I1IIlll1lIlI11lll11l11lI1l(BlockPos var1) {
      return this.l1lllI1lI1lllIll1Ill11IlI() + "|" + l1lI1l1111II111I11l(this.Illl1IlIlI1Il11ll11(var1));
   }

   private void ll1lI1ll111() {
      l1lll11l1l.II1Il11l111II11IIl var1 = l1lll11l1l.IIII1IlIlI1l1l1lIllI1lIlIII(this.bf);
      if (var1 == null) {
         this.bf = null;
      } else if (GC.currentScreen == null && InputUtil.isKeyPressed(GC.getWindow(), 257)) {
         this.bf = null;
         GC.setScreen(org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI());
         KitEditorPanel.INSTANCE.open(var1.name());
      } else {
         if (GC.player.age % 10 == 0) {
            this.l1I1IlllIlI(var1);
         }
      }
   }

   public int CosmeticsConfig(double var1) {
      if (GC.player != null && GC.world != null) {
         Map var3 = this.lllII1l11IIl().get(this.l1lllI1lI1lllIll1Ill11IlI());
         if (var3 == null) {
            return 0;
         }

         double var4 = var1 * var1;
         int var6 = var3.size();
         var3.keySet().removeIf(var2 -> {
            BlockPos var3x = l1II1Illll1(var2);
            return var3x == null || GC.player.squaredDistanceTo(var3x.toCenterPos()) <= var4;
         });
         int var7 = var6 - var3.size();
         if (var3.isEmpty()) {
            this.I1111lIlll1lI11IIl.remove(this.l1lllI1lI1lllIll1Ill11IlI());
         }

         if (var7 > 0) {
            this.ll1II1lII1Ill1I11ll11();
         }

         return var7;
      } else {
         return 0;
      }
   }

   private static int indexOf(int var0) {
      for (int var1 = 0; var1 < aS.length; var1++) {
         if (aS[var1] == var0) {
            return var1;
         }
      }

      return 0;
   }

   private boolean llllII1lIII1I1ll1lIIIl(BlockPos var1) {
      BlockEntity var2 = GC.world.getBlockEntity(var1);
      return var2 instanceof LockableContainerBlockEntity || var2 instanceof EnderChestBlockEntity;
   }

   public static final class II1Il11l111II11IIl {
      private final String bj;
      private final int bk;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "text=" + this.bj + ", " + "color=" + this.bk + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.bj, this.bk);
      }

      public int color() {
         return this.bk;
      }

      private II1Il11l111II11IIl(String var1, int var2) {
         this.bj = var1;
         this.bk = var2;
      }

      public String text() {
         return this.bj;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class IllI1l1l1 {
      private final String bp;
      private final BlockPos bq;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "IllI1l1l1[" + "world=" + this.bp + ", " + "pos=" + this.bq + "]";
      }

      public BlockPos pos() {
         return this.bq;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.bp, this.bq);
      }

      public String IIIllllIll111IlIII1lII1() {
         return this.bp;
      }

      public IllI1l1l1(String var1, BlockPos var2) {
         this.bp = var1;
         this.bq = var2;
      }
   }

   public enum l1I1IlllIlI {
      bm,
      bn;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
