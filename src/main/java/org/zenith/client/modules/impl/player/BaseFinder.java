package org.zenith.client.modules.impl.player;

import com.darkmagician6.eventapi.EventTarget;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Base64;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.MapColor;
import net.minecraft.registry.Registries;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.LightType;
import net.minecraft.world.World;
import org.zenith.Color;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.ListSetting;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.NumberSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.lI1llIl1lllIl111Il11l;
import org.zenith.Render2DEvent;
import org.zenith.PlayerTickEvent;
import org.zenith.llIlIl1lllI1III1I;
import org.zenith.PacketEvent;
import org.zenith.Render3DEvent;
import org.zenith.base.font.Fonts;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "BaseFinder", description = "module.basefinder.description", category = ModuleCategory.MISC)
@Allow2Generation(level = GenerationLevel.FAST)
public final class BaseFinder extends Module {
   private static final int lIIl11III1 = 8192;
   private static final int IIIII1lI11l1IIIllll = 4096;
   private static final int IllIl1111lll1ll1Ill = 3072;
   private static final int lllI1II11lIlI1lllIl1l = 1536;
   public static final BaseFinder II1lI1llII1IIlIIlIl1Il = new BaseFinder();
   private JsonObject ll1l111lIl1lIIIll;
   private final NumberSetting range = new NumberSetting(
      "module.baseFinder.range", 30.0F, 1.0F, 128.0F, 2.0F, "module.baseFinder.range.desc", "b"
   );
   private final ListSetting mods = new ListSetting(
      "module.baseFinder.mods",
      "module.baseFinder.mods.desc",
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.baseFinder.mods.cave", false),
      ListSetting.II1Il11l111II11IIl.lII1l1lll1("module.baseFinder.mods.bypass"),
      ListSetting.II1Il11l111II11IIl.lII1l1lll1("module.baseFinder.mods.click"),
      ListSetting.II1Il11l111II11IIl.lII1l1lll1("module.baseFinder.mods.packetAnalysis")
   );
   private final NumberSetting min2 = new NumberSetting(
      "module.baseFinder.min", 3.0F, 0.0F, 30.0F, 1.0F, "module.baseFinder.min.desc", "x", () -> this.mods.EmoteManager(0), null
   );
   private final NumberSetting max2 = new NumberSetting(
      "module.baseFinder.max", 50.0F, 5.0F, 100.0F, 5.0F, "module.baseFinder.max.desc", "x", () -> this.mods.EmoteManager(0), null
   );
   private final NumberSetting minLength = new NumberSetting(
      "module.baseFinder.minLength",
      2.0F,
      0.0F,
      30.0F,
      1.0F,
      "module.baseFinder.minLength.desc",
      "b",
      () -> this.mods.EmoteManager(0),
      null
   );
   private final NumberSetting minWidth = new NumberSetting(
      "module.baseFinder.minWidth",
      2.0F,
      0.0F,
      30.0F,
      1.0F,
      "module.baseFinder.minWidth.desc",
      "b",
      () -> this.mods.EmoteManager(0),
      null
   );
   private final IlI11lIIlIl1Il1I1lI ll1I1lI1l1l1Illll11ll1lll = new IlI11lIIlIl1Il1I1lI();
   private final Set<BlockPos> I1I1l1I11lIlIlllIIll1l1lll11II = ConcurrentHashMap.newKeySet();
   private final Set<BlockPos> Il1I1I1lll1IIllIlIl1I1I11 = ConcurrentHashMap.newKeySet();
   private final CopyOnWriteArrayList<BaseFinder.l1lll11l1l> l1l1III1Ill11l1 = new CopyOnWriteArrayList<>();
   private final List<BlockPos> I1IIIl11ll1Ill11l1I = new ArrayList<>();
   private volatile int llII1lIII11I1I1lI1I = 1;
   private volatile int I1l1IlIll11II = 0;
   private volatile long IIl111llIIlIII11ll1Ill1 = 0L;
   private volatile boolean l1II1Il1lllll1l1Il1II1II = false;
   private BaseFinder.II1Il11l111II11IIl II1lI1llI1;
   private BaseFinder.IllI1l1l1 lII1lIlIIII11Il1;
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      if (this.mods.EmoteManager(1)) {
         this.I1I1l1I11lIlIlllIIll1l1lll11II.forEach(var1x -> this.I1lIIII1III1lIlIl1l(var1x, -1));
      }

      if (this.mods.EmoteManager(0)) {
         this.Il1I1I1lll1IIllIlIl1I1I11.forEach(var1x -> this.I1lIIII1III1lIlIl1l(var1x, Color.GREEN.getRGB()));
      }

      this.l1l1III1Ill11l1.forEach(var1x -> {
         Block var2 = var1x.I11IIllI1III1l11;
         if (var2 == Blocks.DIAMOND_ORE || var2 == Blocks.DEEPSLATE_DIAMOND_ORE) {
            this.I1lIIII1III1lIlIl1l(var1x.l1I1I11I11lI111II1l, Color.cyan.getRGB());
         } else if (var2 == Blocks.GOLD_ORE || var2 == Blocks.DEEPSLATE_GOLD_ORE || var2 == Blocks.NETHER_GOLD_ORE) {
            this.I1lIIII1III1lIlIl1l(var1x.l1I1I11I11lI111II1l, -10496);
         } else if (var2 == Blocks.EMERALD_ORE || var2 == Blocks.DEEPSLATE_EMERALD_ORE) {
            this.I1lIIII1III1lIlIl1l(var1x.l1I1I11I11lI111II1l, -16711859);
         } else if (var2 == Blocks.IRON_ORE || var2 == Blocks.DEEPSLATE_IRON_ORE) {
            this.I1lIIII1III1lIlIl1l(var1x.l1I1I11I11lI111II1l, -2763307);
         } else if (var2 == Blocks.REDSTONE_ORE || var2 == Blocks.DEEPSLATE_REDSTONE_ORE) {
            this.I1lIIII1III1lIlIl1l(var1x.l1I1I11I11lI111II1l, -65536);
         } else if (var2 == Blocks.ANCIENT_DEBRIS) {
            this.I1lIIII1III1lIlIl1l(var1x.l1I1I11I11lI111II1l, -1);
         } else if (var2 == Blocks.CHEST) {
            this.I1lIIII1III1lIlIl1l(var1x.l1I1I11I11lI111II1l, Color.ORANGE.getRGB());
         } else {
            MapColor var3 = var2.getDefaultMapColor();
            if (var3 != null) {
               this.I1lIIII1III1lIlIl1l(var1x.l1I1I11I11lI111II1l, new Color(var3.color).getRGB());
            }
         }
      });
   }

   private Set<BlockPos> lIIl11l111lIIl1ll(Set<BlockPos> var1) {
      return !org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().IIlI1IIII1IIl1ll1lIl()
         ? var1
         : II1Il11l111II11IIl(var1, 20).stream().flatMap(Collection::stream).collect(Collectors.toSet());
   }

   private void l1l1II1lllll1Il1111I1ll1Ill1l() {
      if (GC.player != null && GC.world != null) {
         BaseFinder.lIIl11l111lIIl1ll var1 = this.II11111I1IlIIII1l1l1l();
         if (this.mods.I1I1lI1Illl1I1Il(1).isEnabled() && this.II1lI1llI1 == null) {
            this.II1lI1llI1 = new BaseFinder.II1Il11l111II11IIl(var1);
         }

         if (this.mods.EmoteManager(0) && this.lII1lIlIIII11Il1 == null) {
            this.lII1lIlIIII11Il1 = new BaseFinder.IllI1l1l1(var1);
            this.l1II1Il1lllll1l1Il1II1II = true;
            this.IIl111llIIlIII11ll1Ill1 = System.currentTimeMillis();
            this.I1l1IlIll11II = 0;
            this.llII1lIII11I1I1lI1I = Math.max(1, var1.III1l1l11IIIl111lIl1Il());
         }
      }
   }

   public static CopyOnWriteArrayList<BaseFinder.l1lll11l1l> II1Il11l111II11IIl(InputStream var0, BlockPos var1, double var2) {
      CopyOnWriteArrayList var4 = new CopyOnWriteArrayList();
      double var5 = var2 * var2;

      String var8;
      try (BufferedReader var7 = new BufferedReader(new InputStreamReader(var0))) {
         while ((var8 = var7.readLine()) != null) {
            String[] var9 = var8.split(" ");
            if (var9.length == 4) {
               try {
                  int var10 = Integer.parseInt(var9[0]);
                  int var11 = Integer.parseInt(var9[1]);
                  int var12 = Integer.parseInt(var9[2]);
                  double var13 = var10 - var1.getX();
                  double var15 = var12 - var1.getZ();
                  if (!(var13 * var13 + var15 * var15 > var5)) {
                     String var17 = new String(Base64.getDecoder().decode(var9[3]), StandardCharsets.UTF_8);
                     if (var17.startsWith("block.minecraft.")) {
                        var17 = var17.substring("block.minecraft.".length());
                     }

                     Identifier var18 = Identifier.of("minecraft", var17);
                     Block var19 = (Block)Registries.BLOCK.get(var18);
                     if (var19 != Blocks.AIR) {
                        var4.add(new BaseFinder.l1lll11l1l(new BlockPos(var10, var11, var12), var19));
                     }
                  }
               } catch (Exception var21) {
                  var21.printStackTrace();
               }
            }
         }
      } catch (Exception var23) {
         var23.printStackTrace();
      }

      return var4;
   }

   private void l11lllI1IIl1lI1II1lI1l1I1l1lII() {
      this.lII1lIlIIII11Il1 = null;
      this.l1II1Il1lllll1l1Il1II1II = false;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private boolean II1Il11l111II11IIl(BaseFinder.l1I1IlllIlI var1) {
      if (var1.size < this.min2.IlIIl1IIl1IlI1IIl1Il1() || var1.size > this.max2.IlIIl1IIl1IlI1IIl1Il1()) {
         return false;
      } else if (var1.height() < this.minLength.IlIIl1IIl1IlI1IIl1Il1()) {
         return false;
      } else {
         return var1.width() < this.minWidth.IlIIl1IIl1IlI1IIl1Il1() ? false : var1.ll11ll1IIlIIl1I1IIIlI1l1 || var1.l1I1lI1I11l;
      }
   }

   private void I1lIIII1III1lIlIl1l(BlockPos var1, int var2) {
      l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(new Box(var1), var2, 1.0F);
   }

   private void I1ll1IIlIl11111lIlIIIIIIlllI1l() {
      if (this.II1lI1llI1 != null && GC.world != null) {
         int var1 = 0;
         int var2 = this.mods.EmoteManager(0) ? 4096 : 8192;
         Mutable var3 = new Mutable();
         BaseFinder.II1Il11l111II11IIl var4 = this.II1lI1llI1;
         boolean var5 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().IIlI1IIII1IIl1ll1lIl();

         while (var1 < var2 && !var4.finished) {
            var3.set(var4.x, var4.y, var4.z);
            if (GC.world.isChunkLoaded(var4.x >> 4, var4.z >> 4)) {
               BlockState var6 = GC.world.getBlockState(var3);
               if (this.II1Il11l111II11IIl(var6, var3, var5)) {
                  var4.IIllIIIIll.add(var3.toImmutable());
               }
            }

            var4.advance();
            var1++;
         }

         if (var4.finished) {
            Set var7 = this.lIIl11l111lIIl1ll(var4.IIllIIIIll);
            this.I1I1l1I11lIlIlllIIll1l1lll11II.clear();
            this.I1I1l1I11lIlIlllIIll1l1lll11II.addAll(var7);
            this.I1IIIl11ll1Ill11l1I.clear();
            this.I1IIIl11ll1Ill11l1I.addAll(var7);
            this.II1lI1llI1 = null;
         }
      }
   }

   private boolean II1Il11l111II11IIl(BlockState var1, BlockPos var2, boolean var3) {
      if (!var3) {
         Block var4 = var1.getBlock();
         return var4 != Blocks.NETHERRACK && var4 != Blocks.STONE ? false : GC.world.getLightLevel(LightType.BLOCK, var2) != 0;
      } else {
         return var1.getBlock() != Blocks.LAVA && GC.world.getLightLevel(LightType.BLOCK, var2) > 5;
      }
   }

   @Override
   public boolean isPremium() {
      if (__avt == 23070) {
         return true;
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null && GC.world != null) {
         if (this.ll1I1lI1l1l1Illll11ll1lll.IIIIlIllI1111I1lIl(1000L)) {
            this.l1l1II1lllll1Il1111I1ll1Ill1l();
            this.ll1I1lI1l1l1Illll11ll1lll.reset();
         }

         if (this.mods.I1I1lI1Illl1I1Il(1).isEnabled()) {
            this.I1ll1IIlIl11111lIlIIIIIIlllI1l();
         } else {
            this.II1lI1llI1 = null;
            this.I1I1l1I11lIlIlllIIll1l1lll11II.clear();
            this.I1IIIl11ll1Ill11l1I.clear();
         }

         if (this.mods.EmoteManager(0)) {
            this.l1lIIlIl1I11lI11lI1l111I();
         } else {
            this.l11lllI1IIl1lI1II1lI1l1I1l1lII();
            this.Il1I1I1lll1IIllIlIl1I1I11.clear();
         }

         if (this.mods.EmoteManager(2)) {
            for (int var2 = 0; var2 < 5 && !this.I1IIIl11ll1Ill11l1I.isEmpty(); var2++) {
               BlockPos var3 = this.I1IIIl11ll1Ill11l1I.getFirst();
               IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(new BlockHitResult(var3.toCenterPos(), Direction.UP, var3, false), Hand.OFF_HAND);
               this.I1IIIl11ll1Ill11l1I.removeFirst();
            }
         }
      }
   }

   private BaseFinder() {
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (this.mods.EmoteManager(3)) {
      }
   }

   @EventTarget
   public void onRender2D(Render2DEvent var1) {
      if (this.l1II1Il1lllll1l1Il1II1II && this.mods.EmoteManager(0)) {
         double var2 = this.I1l1IlIll11II * 100.0 / Math.max(this.llII1lIII11I1I1lI1I, 1);
         long var4 = System.currentTimeMillis();
         long var6 = var4 - this.IIl111llIIlIII11ll1Ill1;
         long var8 = (long)(var6 * ((double)this.llII1lIII11I1I1lI1I / Math.max(this.I1l1IlIll11II, 1)));
         long var10 = Math.max(var8 - var6, 0L);
         long var12 = var10 / 1000L;
         long var14 = var12 / 60L;
         var12 %= 60L;
         String var16 = String.format("Поиск: %.1f%% (%range/%range) | Осталось: %02d:%02d", var2, this.I1l1IlIll11II, this.llII1lIII11I1I1lI1I, var14, var12);
         var1.l1llII1IIlIlIIlI1().drawText(Fonts.MEDIUM.getFont(20.0F), var16, 0.0F, 0.0F, Color.Sa);
      }
   }

   public static List<List<BlockPos>> II1Il11l111II11IIl(Collection<BlockPos> var0, int var1) {
      ArrayList var2 = new ArrayList();
      HashSet var3 = new HashSet(var0);

      while (!var3.isEmpty()) {
         BlockPos var4 = (BlockPos)var3.iterator().next();
         ArrayList var5 = new ArrayList();
         ArrayDeque var6 = new ArrayDeque();
         var6.add(var4);
         var3.remove(var4);

         while (!var6.isEmpty()) {
            BlockPos var7 = (BlockPos)var6.poll();
            var5.add(var7);

            for (BlockPos var9 : lllll1l1IlIIIIIIIlIlII11(var7)) {
               if (var3.contains(var9)) {
                  var3.remove(var9);
                  var6.add(var9);
               }
            }
         }

         if (var5.size() <= var1) {
            var2.add(var5);
         }
      }

      return var2;
   }

   @Override
   public void onDisable() {
      this.II1lI1llI1 = null;
      this.lII1lIlIIII11Il1 = null;
      this.l1II1Il1lllll1l1Il1II1II = false;
      this.I1I1l1I11lIlIlllIIll1l1lll11II.clear();
      this.Il1I1I1lll1IIllIlIl1I1I11.clear();
      this.I1IIIl11ll1Ill11l1I.clear();
      this.ll1l111lIl1lIIIll = null;
      super.onDisable();
   }

   private void l1lllI1llI1l() {
      try (InputStream var1 = lI1llIl1lllIl111Il11l.class.getResourceAsStream("/assets/zenith/fonts/msdf/hold.json")) {
         if (var1 != null) {
            byte[] var2 = Base64.getDecoder().decode(var1.readAllBytes());
            byte[] var3 = llIlIl1lllI1III1I.Ill111IlI11l(var2, "1.21.4");

            try (InputStreamReader var4 = new InputStreamReader(new ByteArrayInputStream(var3), StandardCharsets.UTF_8)) {
               this.ll1l111lIl1lIIIll = (JsonObject)new Gson().fromJson(var4, JsonObject.class);
            }
         } else {
            this.ll1l111lIl1lIIIll = null;
         }
      } catch (Exception var11) {
         this.ll1l111lIl1lIIIll = null;
         var11.printStackTrace();
      }
   }

   private static List<BlockPos> lllll1l1IlIIIIIIIlIlII11(BlockPos var0) {
      ArrayList var1 = new ArrayList(6);

      for (Direction var5 : Direction.values()) {
         var1.add(var0.offset(var5));
      }

      return var1;
   }

   private BaseFinder.l1I1IlllIlI II1Il11l111II11IIl(BlockPos var1, BitSet var2, World var3, BaseFinder.lIIl11l111lIIl1ll var4) {
      ArrayDeque var5 = new ArrayDeque();
      BaseFinder.l1I1IlllIlI var6 = new BaseFinder.l1I1IlllIlI();
      var5.add(var1);
      var2.set(var4.ll11II1I1l1(var1));

      while (!var5.isEmpty()) {
         BlockPos var7 = (BlockPos)var5.poll();
         var6.IlIlll1IIIl1llIll1lIl1l1.add(var7);
         var6.size++;
         int var8 = var7.getX();
         int var9 = var7.getY();
         int var10 = var7.getZ();
         var6.ll1l11lI111I1l1l1 = Math.min(var6.ll1l11lI111I1l1l1, var8);
         var6.ll111lI1lll1III1I1I = Math.max(var6.ll111lI1lll1III1I1I, var8);
         var6.IIlI11111II1lI11III11III1 = Math.min(var6.IIlI11111II1lI11III11III1, var9);
         var6.IlIl1I1II1IIl11 = Math.max(var6.IlIl1I1II1IIl11, var9);
         var6.ll1l1Il1l1lI111IIl = Math.min(var6.ll1l1Il1l1lI111IIl, var10);
         var6.ll1111l1ll1lIlI = Math.max(var6.ll1111l1ll1lIlI, var10);
         if (var6.size > this.max2.IlIIl1IIl1IlI1IIl1Il1()) {
            break;
         }

         for (Direction var14 : Direction.values()) {
            BlockPos var15 = var7.offset(var14);
            if (!var4.ConfigManager(var15)) {
               var6.ll11ll1IIlIIl1I1IIIlI1l1 = true;
               var6.lI11llIlI11I1I.add(var7);
            } else if (!var3.isChunkLoaded(var15)) {
               var6.ll11ll1IIlIIl1I1IIIlI1l1 = true;
               var6.lI11llIlI11I1I.add(var7);
            } else {
               int var16 = var4.ll11II1I1l1(var15);
               if (!var2.get(var16)) {
                  if (var3.isAir(var15)) {
                     var2.set(var16);
                     var5.add(var15);
                  } else if (this.l1I1IlllIlI(var3, var15)) {
                     var6.ll11ll1IIlIIl1I1IIIlI1l1 = true;
                     var6.lI11llIlI11I1I.add(var15);
                  }
               }
            }
         }
      }

      var6.l1I1lI1I11l = this.II1Il11l111II11IIl(var6.IlIlll1IIIl1llIll1lIl1l1, var3);
      return var6;
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         if (GC.player != null && GC.world != null) {
            this.ll1I1lI1l1l1Illll11ll1lll.III1lII1lI1llIlllIl11lI1I1I1l1(0L);
            this.l1l1III1Ill11l1.clear();
            this.I1I1l1I11lIlIlllIIll1l1lll11II.clear();
            this.Il1I1I1lll1IIllIlIl1I1I11.clear();
            this.I1IIIl11ll1Ill11l1I.clear();
            this.II1lI1llI1 = null;
            this.lII1lIlIIII11Il1 = null;
            this.l1II1Il1lllll1l1Il1II1II = false;
            this.I1l1IlIll11II = 0;
            this.llII1lIII11I1I1lI1I = 1;
            this.l1lllI1llI1l();
            this.l1l1II1lllll1Il1111I1ll1Ill1l();
            super.onEnable();
         } else {
            this.setEnabled(false);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private BaseFinder.lIIl11l111lIIl1ll II11111I1IlIIII1l1l1l() {
      int var1 = (int)this.range.IlIIl1IIl1IlI1IIl1Il1();
      return new BaseFinder.lIIl11l111lIIl1ll(
         (int)Math.floor(GC.player.getX() - var1),
         (int)Math.ceil(GC.player.getX() + var1),
         GC.world.getBottomY() + 1,
         GC.world.getTopYInclusive(),
         (int)Math.floor(GC.player.getZ() - var1),
         (int)Math.ceil(GC.player.getZ() + var1)
      );
   }

   private void l1lIIlIl1I11lI11lI1l111I() {
      if (this.lII1lIlIIII11Il1 != null && GC.world != null) {
         int var1 = 0;
         int var2 = this.mods.I1I1lI1Illl1I1Il(1).isEnabled() ? 1536 : 3072;
         BaseFinder.IllI1l1l1 var3 = this.lII1lIlIIII11Il1;
         Mutable var4 = new Mutable();

         while (var1 < var2 && !var3.finished) {
            var4.set(var3.x, var3.y, var3.z);
            this.I1l1IlIll11II++;
            if (GC.world.isChunkLoaded(var4) && !var3.lII11IlIlI1.get(var3.l1lIIl1IIl1llllI11.index(var3.x, var3.y, var3.z)) && GC.world.isAir(var4)) {
               BaseFinder.l1I1IlllIlI var5 = this.II1Il11l111II11IIl(var4.toImmutable(), var3.lII11IlIlI1, GC.world, var3.l1lIIl1IIl1llllI11);
               if (this.II1Il11l111II11IIl(var5)) {
                  var3.IIllIIIIll.addAll(var5.IlIlll1IIIl1llIll1lIl1l1);
                  if (var5.ll11ll1IIlIIl1I1IIIlI1l1) {
                     var3.IIllIIIIll.addAll(var5.lI11llIlI11I1I);
                  }
               }
            }

            var3.advance();
            var1++;
         }

         if (var3.finished) {
            this.Il1I1I1lll1IIllIlIl1I1I11.clear();
            this.Il1I1I1lll1IIllIlIl1I1I11.addAll(var3.IIllIIIIll);
            this.l11lllI1IIl1lI1II1lI1l1I1l1lII();
         }
      }
   }

   private boolean II1Il11l111II11IIl(List<BlockPos> var1, World var2) {
      HashSet var3 = new HashSet(var1);

      for (BlockPos var5 : var1) {
         for (Direction var9 : Direction.values()) {
            BlockPos var10 = var5.offset(var9);
            if (!var2.isChunkLoaded(var10)) {
               return false;
            }

            if (!var3.contains(var10) && var2.isAir(var10)) {
               return false;
            }
         }
      }

      return true;
   }

   private boolean l1I1IlllIlI(World var1, BlockPos var2) {
      return var1.isChunkLoaded(var2) && var1.getBlockState(var2).isReplaceable();
   }

   public static class II1Il11l111II11IIl {
      protected final BaseFinder.lIIl11l111lIIl1ll l1lIIl1IIl1llllI11;
      protected final Set<BlockPos> IIllIIIIll = new HashSet<>();
      protected int x;
      protected int y;
      protected int z;
      protected boolean finished;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private II1Il11l111II11IIl(BaseFinder.lIIl11l111lIIl1ll var1) {
         this.l1lIIl1IIl1llllI11 = var1;
         this.x = var1.IIllllIII11l11;
         this.y = var1.IIIIl111lIIllIIIlIllllII1;
         this.z = var1.lll1llI11llll11IlI;
      }

      protected void advance() {
         if (__avt == 23070) {
            if (!this.finished) {
               if (++this.z > this.l1lIIl1IIl1llllI11.II1lI11III11I) {
                  this.z = this.l1lIIl1IIl1llllI11.lll1llI11llll11IlI;
                  if (++this.y > this.l1lIIl1IIl1llllI11.III1Il1III) {
                     this.y = this.l1lIIl1IIl1llllI11.IIIIl111lIIllIIIlIllllII1;
                     if (++this.x > this.l1lIIl1IIl1llllI11.II11lIIIIIIl1IllIl1) {
                        this.finished = true;
                     }
                  }
               }
            }
         } else {
            throw new IllegalStateException();
         }
      }
   }

   public static final class IllI1l1l1 extends BaseFinder.II1Il11l111II11IIl {
      private final BitSet lII11IlIlI1;
      private static final int __avt = 0;

      private IllI1l1l1(BaseFinder.lIIl11l111lIIl1ll var1) {
         super(var1);
         this.lII11IlIlI1 = new BitSet(Math.max(1, var1.III1l1l11IIIl111lIl1Il()));
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static class l1I1IlllIlI {
      final List<BlockPos> IlIlll1IIIl1llIll1lIl1l1 = new ArrayList<>();
      final List<BlockPos> lI11llIlI11I1I = new ArrayList<>();
      boolean ll11ll1IIlIIl1I1IIIlI1l1 = false;
      boolean l1I1lI1I11l = true;
      int size = 0;
      int ll1l11lI111I1l1l1 = Integer.MAX_VALUE;
      int IIlI11111II1lI11III11III1 = Integer.MAX_VALUE;
      int ll1l1Il1l1lI111IIl = Integer.MAX_VALUE;
      int ll111lI1lll1III1I1I = Integer.MIN_VALUE;
      int IlIl1I1II1IIl11 = Integer.MIN_VALUE;
      int ll1111l1ll1lIlI = Integer.MIN_VALUE;
      private static final int __avt = 23070;

      int height() {
         if (__avt == 23070) {
            return this.IlIl1I1II1IIl11 - this.IIlI11111II1lI11III11III1 + 1;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      int width() {
         if (__avt == 23070) {
            return Math.max(this.ll111lI1lll1III1I1I - this.ll1l11lI111I1l1l1 + 1, this.ll1111l1ll1lIlI - this.ll1l1Il1l1lI111IIl + 1);
         } else {
            throw new IllegalStateException();
         }
      }
   }

   public static class l1lll11l1l {
      public final BlockPos l1I1I11I11lI111II1l;
      public final Block I11IIllI1III1l11;
      private static final int __avt = 23070;

      @Override
      public boolean equals(Object var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else if (this == var1) {
            return true;
         } else {
            return !(var1 instanceof BaseFinder.l1lll11l1l var2)
               ? false
               : this.l1I1I11I11lI111II1l.equals(var2.l1I1I11I11lI111II1l) && this.I11IIllI1III1l11.equals(var2.I11IIllI1III1l11);
         }
      }

      @Override
      public int hashCode() {
         if (__avt == 23070) {
            return this.l1I1I11I11lI111II1l.hashCode() * 31 + this.I11IIllI1III1l11.hashCode();
         } else {
            throw new IllegalStateException();
         }
      }

      public l1lll11l1l(BlockPos var1, Block var2) {
         this.l1I1I11I11lI111II1l = var1;
         this.I11IIllI1III1l11 = var2;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class lIIl11l111lIIl1ll {
      private final int IIllllIII11l11;
      private final int II11lIIIIIIl1IllIl1;
      private final int IIIIl111lIIllIIIlIllllII1;
      private final int III1Il1III;
      private final int lll1llI11llll11IlI;
      private final int II1lI11III11I;
      private static final int __avt = 23070;

      private int III1l1l11IIIl111lIl1Il() {
         if (__avt == 23070) {
            return (this.II11lIIIIIIl1IllIl1 - this.IIllllIII11l11 + 1)
               * (this.III1Il1III - this.IIIIl111lIIllIIIlIllllII1 + 1)
               * (this.II1lI11III11I - this.lll1llI11llll11IlI + 1);
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private int ll11II1I1l1(BlockPos var1) {
         return this.index(var1.getX(), var1.getY(), var1.getZ());
      }

      private boolean ConfigManager(BlockPos var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return var1.getX() >= this.IIllllIII11l11
               && var1.getX() <= this.II11lIIIIIIl1IllIl1
               && var1.getY() >= this.IIIIl111lIIllIIIlIllllII1
               && var1.getY() <= this.III1Il1III
               && var1.getZ() >= this.lll1llI11llll11IlI
               && var1.getZ() <= this.II1lI11III11I;
         }
      }

      private int index(int var1, int var2, int var3) {
         return ((var1 - this.IIllllIII11l11) * (this.III1Il1III - this.IIIIl111lIIllIIIlIllllII1 + 1) + (var2 - this.IIIIl111lIIllIIIlIllllII1))
               * (this.II1lI11III11I - this.lll1llI11llll11IlI + 1)
            + (var3 - this.lll1llI11llll11IlI);
      }

      private lIIl11l111lIIl1ll(int var1, int var2, int var3, int var4, int var5, int var6) {
         this.IIllllIII11l11 = var1;
         this.II11lIIIIIIl1IllIl1 = var2;
         this.IIIIl111lIIllIIIlIllllII1 = var3;
         this.III1Il1III = var4;
         this.lll1llI11llll11IlI = var5;
         this.II1lI11III11I = var6;
      }
   }
}
