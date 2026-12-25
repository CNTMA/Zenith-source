package org.zenith;

import java.io.File;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.block.BlockState;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.decoration.DisplayEntity.TextDisplayEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEventS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.state.property.Properties;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.WorldChunk;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AutoWardenManager implements Globals {
   private static final Logger ED = LoggerFactory.getLogger("Zenith/AutoWarden");
   public static final int EE = -2070;
   public static final int EF = -1921;
   public static final int EG = -2076;
   public static final int EH = -1929;
   public static final int EI = -60;
   public static final int EJ = -35;
   private static final Pattern EK = Pattern.compile("(\\range{1,3}):(\\range{2})");
   private static final Pattern EL = Pattern.compile("(\\range+):(\\range+)");
   private static final Pattern EM = Pattern.compile("(\\range+)");
   private static final double EN = 3.5;
   private static final double EO = 0.8;
   private static final double EP = 14.0;
   private static final double ER = 10.0;
   private static final double ES = 80.0;
   private static final long ET = 3000L;
   private static final long EU = 1500L;
   private static final double EV = 4.0;
   private static final long EW = 10000L;
   private static final long EX = 300000L;
   private static final long EY = 600000L;
   private static final double EZ = 300000.0;
   private static final double Fa = 0.3;
   private static final long Fb = 3000L;
   private static final long Fc = 20000L;
   public static final long Fd = 30000L;
   public static final double Fe = 0.45;
   public static final double Ff = 0.15;
   public static final double Fg = 0.25;
   private static final Map<Integer, Map<BlockPos, AutoWardenManager.II1Il11l111II11IIl>> Fh = new HashMap<>();
   private static final File Fi = new File(org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll, "autowarden-chests.txt");
   private static final long Fj = 3600000L;
   private static boolean Fk;
   private static long Fl;
   private static final Queue<Vec3d> Fm = new ConcurrentLinkedQueue<>();
   private static final List<Vec3d> Fn = new ArrayList<>();
   private static List<BlockPos> Fo = Collections.emptyList();
   private static int Fp = Integer.MIN_VALUE;
   private static Object ll11IIll1l11l1l1111I1;
   private static int lastAnarchy = Integer.MIN_VALUE;
   private static long Fq;
   private static double Fr;
   private static final Set<Integer> Ft = new HashSet<>();
   private static final double[] Fu = new double[24];
   private static int Fv;
   private static int Fw;
   private static boolean Fx;
   private static final Map<Integer, AutoWardenManager.IllI1l1l1> Fy = new HashMap<>();
   private static final Set<Integer> Fz = new HashSet<>();
   private static double FA;
   private static double FB;
   private static int FC;
   private static double FD;
   private static int FE;
   private static final int __avt = __aetherealVaultGate();

   private static AutoWardenManager.II1Il11l111II11IIl l1I1IlllIlI(Map<BlockPos, AutoWardenManager.II1Il11l111II11IIl> var0, Vec3d var1) {
      for (AutoWardenManager.II1Il11l111II11IIl var3 : var0.values()) {
         if (var3.lII1lll1Il1I11l != null && l11IllI1I11(var1, var3.lII1lll1Il1I11l) <= 1.2 && Math.abs(var1.y - var3.lII1lll1Il1I11l.y) <= 1.5) {
            return var3;
         }
      }

      return null;
   }

   public static List<BlockPos> ll1IlIlIlII11lIIIl11II1Il111() {
      if (GC.player != null && GC.world != null) {
         if (Fp == GC.player.age) {
            return Fo;
         }

         Fp = GC.player.age;
         LinkedHashSet var0 = new LinkedHashSet();

         for (int var1 = -130; var1 <= -121; var1++) {
            for (int var2 = -130; var2 <= -121; var2++) {
               if (GC.world.isChunkLoaded(var1, var2)) {
                  WorldChunk var3 = GC.world.getChunk(var1, var2);
                  if (var3 != null) {
                     for (BlockEntity var5 : var3.getBlockEntities().values()) {
                        BlockPos var6 = var5.getPos();
                        if (var6.getY() >= -60
                           && var6.getY() <= -35
                           && var6.getX() >= -2070
                           && var6.getX() <= -1921
                           && var6.getZ() >= -2076
                           && var6.getZ() <= -1929) {
                           BlockEntityType var7 = var5.getType();
                           if (var7 == BlockEntityType.CHEST || var7 == BlockEntityType.TRAPPED_CHEST) {
                              var0.add(Illl1IlIlI1Il11ll11(var6.toImmutable()));
                           }
                        }
                     }
                  }
               }
            }
         }

         Fo = new ArrayList<>(var0);
         return Fo;
      } else {
         return Collections.emptyList();
      }
   }

   private static void lIl1llI1lI1lll11ll1IIlIl() {
      StringBuilder var0 = new StringBuilder();

      for (Entry var2 : Fh.entrySet()) {
         for (AutoWardenManager.II1Il11l111II11IIl var4 : ((Map)var2.getValue()).values()) {
            if (var4.FG != AutoWardenManager.l1I1IlllIlI.FM || var4.FH != 0L) {
               var0.append(var2.getKey())
                  .append(' ')
                  .append(var4.FF.getX())
                  .append(' ')
                  .append(var4.FF.getY())
                  .append(' ')
                  .append(var4.FF.getZ())
                  .append(' ')
                  .append(var4.FG.name())
                  .append(' ')
                  .append(var4.FH)
                  .append(' ')
                  .append(var4.FI)
                  .append(' ')
                  .append(var4.ll1lII11I1II1Il)
                  .append(' ')
                  .append(var4.openedAt)
                  .append('\n');
            }
         }
      }

      try {
         Files.createDirectories(Fi.toPath().getParent());
         Files.writeString(Fi.toPath(), var0);
      } catch (Exception var5) {
         ED.warn("не записал {}: {}", Fi, var5.toString());
      }
   }

   public static double lIll1Il1lll111l11l1I1llllI(BlockPos var0, long var1) {
      AutoWardenManager.II1Il11l111II11IIl var3 = var0 == null ? null : lll1ll1IlIlII11l1IlI11111l11().get(var0);
      return var3 == null ? 0.45 : var3.lIll1l111l1l11II11I1II11II1(var1);
   }

   private static void II1Il11l111II11IIl(Entity var0, double var1) {
      if (Fx && Fz.add(var0.getId())) {
         Text var3 = II1Il11I11lIlII1I1l11lIlIIl1l(var0);
         if (var3 != null && !var3.getString().isEmpty()) {
            StringBuilder var4 = new StringBuilder();
            var3.getString().codePoints().limit(24L).forEach(var1x -> var4.append(String.format(Locale.ROOT, "%04X ", var1x)));
            String var5 = var3.toString();
            ED.info(
               "[holo] не таймер у {} на {} блоков: «{}» [{}] {}",
               new Object[]{
                  llII1lI1I1l(var0.getEntityPos()),
                  String.format(Locale.ROOT, "%.1f", var1),
                  var3.getString(),
                  var4.toString().trim(),
                  var5.length() > 300 ? var5.substring(0, 300) : var5
               }
            );
         }
      }
   }

   public int I11I1l1111I111() {
      return 0;
   }

   private static Map<BlockPos, AutoWardenManager.II1Il11l111II11IIl> IIII111I11IllIl() {
      int var0 = lIl111I1llll1IlIlllIlI1I();
      return var0 < 0 ? null : Fh.computeIfAbsent(var0, var0x -> new HashMap<>());
   }

   public static boolean lII1l111lIl1I11IIIl11lIlI() {
      return GC.player != null && GC.world != null
         ? GC.world.getRegistryKey().getValue().toString().equals("minecraft:overworld")
            && GC.player.getX() <= -1921.0
            && GC.player.getX() >= -2070.0
            && GC.player.getZ() <= -1929.0
            && GC.player.getZ() >= -2076.0
         : false;
   }

   public static AutoWardenManager.l1I1IlllIlI l111IlI1IIIl11I1II1l1l(BlockPos var0) {
      AutoWardenManager.II1Il11l111II11IIl var1 = var0 == null ? null : lll1ll1IlIlII11l1IlI11111l11().get(var0);
      return var1 == null ? AutoWardenManager.l1I1IlllIlI.FM : var1.FG;
   }

   public static int lIl111I1llll1IlIlllIlI1I() {
      if (GC.player != null && GC.world != null) {
         try {
            return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().lll1I1l1l111ll();
         } catch (Exception var1) {
            return -1;
         }
      } else {
         return -1;
      }
   }

   public static List<Vec3d> I1IIl1l11Il1Il11l() {
      if (Fn.isEmpty()) {
         return Collections.emptyList();
      }

      ArrayList var0 = new ArrayList<>(Fn);
      Fn.clear();
      return var0;
   }

   public static long lIllI1llllIII1(BlockPos var0) {
      AutoWardenManager.II1Il11l111II11IIl var1 = var0 == null ? null : lll1ll1IlIlII11l1IlI11111l11().get(var0);
      return var1 != null && var1.FG != AutoWardenManager.l1I1IlllIlI.FN && var1.FG != AutoWardenManager.l1I1IlllIlI.FM ? var1.FH : 0L;
   }

   public static void l1I1IlllIlI(Packet<?> var0) {
      if (var0 instanceof PlaySoundS2CPacket var1) {
         if (var1.getSound() != null && var1.getSound().getKey().isPresent()) {
            String var3 = ((RegistryKey)var1.getSound().getKey().get()).getValue().getPath();
            if (var3.contains("chest.open")) {
               Fm.add(new Vec3d(var1.getX(), var1.getY(), var1.getZ()));
            }
         }
      } else if (var0 instanceof BlockEventS2CPacket var2 && var2.getBlock() instanceof ChestBlock && var2.getType() == 1 && var2.getData() > 0) {
         Fm.add(Vec3d.ofCenter(var2.getPos()));
      }
   }

   public static void lIll1l111l1l11II11I1II11II1(BlockPos var0) {
      AutoWardenManager.II1Il11l111II11IIl var1 = var0 == null ? null : lll1ll1IlIlII11l1IlI11111l11().get(var0);
      if (var1 != null) {
         var1.FJ = System.currentTimeMillis();
      }
   }

   private static Vec3d CosmeticsCatalog(BlockPos var0) {
      BlockPos var1 = llIll1lIlIIlIlII(var0);
      Vec3d var2 = Vec3d.ofCenter(var0);
      return var1 == null ? var2 : var2.add(Vec3d.ofCenter(var1)).multiply(0.5);
   }

   public static void update() {
      if (GC.player != null && GC.world != null) {
         long var0 = System.currentTimeMillis();
         RenderScreenEvent(var0);
         if (var0 - Fl > 20000L) {
            Fl = var0;
            lIl1llI1lI1lll11ll1IIlIl();
         }

         ChatReceiveEvent(var0);
         List var2 = ll1IlIlIlII11lIIIl11II1Il111();
         Map var3 = IIII111I11IllIl();
         if (var3 == null) {
            Fm.clear();
         } else {
            for (BlockPos var5 : var2) {
               AutoWardenManager.II1Il11l111II11IIl var6 = (AutoWardenManager.II1Il11l111II11IIl)var3.get(var5);
               if (var6 == null) {
                  var6 = new AutoWardenManager.II1Il11l111II11IIl(var5);
                  var3.put(var5, var6);
               }

               if (var6.lII1lll1Il1I11l == null) {
                  var6.lII1lll1Il1I11l = CosmeticsCatalog(var5);
               }
            }

            Vec3d var16 = GC.player.getEntityPos();
            HashMap var17 = new HashMap();
            HashSet var18 = new HashSet();
            HashMap var7 = Fx ? new HashMap() : null;

            for (Entity var9 : GC.world.getEntities()) {
               if (var9 instanceof ArmorStandEntity || var9 instanceof TextDisplayEntity) {
                  Vec3d var10 = var9.getEntityPos();
                  if (llI1lIII(var10)) {
                     long var11 = CloudPresence(var9);
                     double var13 = l11IllI1I11(var16, var10);
                     if (var11 < 0L) {
                        II1Il11l111II11IIl(var9, var13);
                     } else {
                        AutoWardenManager.II1Il11l111II11IIl var15 = II1Il11l111II11IIl(var3, var10);
                        if (var15 != null) {
                           Fr = Math.max(Fr, var13);
                           var18.add(var9.getId());
                           if (Ft.add(var9.getId()) && var0 >= Fq) {
                              CancellableEvent(var13);
                           }

                           var17.put(var15, var11);
                           if (var7 != null) {
                              var7.put(var9.getId(), new AutoWardenManager.IllI1l1l1(var15.FF, var13, var11));
                           }
                        }
                     }
                  }
               }
            }

            Ft.retainAll(var18);
            if (var7 != null) {
               Animation(var7);
            }

            double var19 = II11IIIIllI1II();
            boolean var20 = var0 >= Fq;

            for (AutoWardenManager.II1Il11l111II11IIl var12 : var3.values()) {
               Long var24 = (Long)var17.get(var12);
               var12.FL = var24 != null;
               if (var24 != null) {
                  var12.II1Il11l111II11IIl(var0, var24, var12.lII1lll1Il1I11l == null ? Double.MAX_VALUE : l11IllI1I11(var16, var12.lII1lll1Il1I11l), var19);
               } else {
                  boolean var14 = var20 && var12.lII1lll1Il1I11l != null && I1lllIIlIlll(var12.FF) && l11IllI1I11(var16, var12.lII1lll1Il1I11l) <= var19 - 4.0;
                  if (!var14) {
                     var12.FK = 0L;
                     var12.lIllI1llllIII1(var0);
                  } else {
                     if (var12.FK == 0L) {
                        var12.FK = var0;
                     }

                     if (var0 - var12.FK >= 1500L) {
                        var12.l111IlI1IIIl11I1II1l1l(var0);
                     } else {
                        var12.lIllI1llllIII1(var0);
                     }
                  }
               }
            }

            Vec3d var22;
            while ((var22 = Fm.poll()) != null) {
               AutoWardenManager.II1Il11l111II11IIl var23 = l1I1IlllIlI(var3, var22);
               if (Fx) {
                  ED.info(
                     "[holo] сигнал открытия {} → {} (дист {})",
                     new Object[]{
                        llII1lI1I1l(var22),
                        var23 == null ? "не сундук города" : var23.FF.toShortString(),
                        String.format(Locale.ROOT, "%.1f", l11IllI1I11(var16, var22))
                     }
                  );
               }

               if (var23 != null) {
                  var23.lll111IIIlI1Il1l1Ill1Il1l(var0);
               }
            }
         }
      }
   }

   private static String llII1lI1I1l(Vec3d var0) {
      return String.format(Locale.ROOT, "%.1f %.1f %.1f", var0.x, var0.y, var0.z);
   }

   private static String I1lll11Il1l1lIllIll(Entity var0) {
      Text var1 = II1Il11I11lIlII1I1l11lIlIIl1l(var0);
      return var1 == null ? null : var1.getString();
   }

   public static int llIlllIl1lIlllI1llI1ll1IlI() {
      if (GC.player != null && GC.inGameHud != null) {
         for (ClientBossBar var1 : GC.inGameHud.getBossBarHud().bossBars.values()) {
            String var2 = var1.getName().getString().toLowerCase(Locale.ROOT);
            if (var2.contains("pvp") || var2.contains("пвп") || var2.contains("режим боя")) {
               Matcher var3 = EL.matcher(var2);
               if (var3.find()) {
                  try {
                     return Integer.parseInt(var3.group(1)) * 60 + Integer.parseInt(var3.group(2));
                  } catch (NumberFormatException var6) {
                     return -1;
                  }
               }

               Matcher var4 = EM.matcher(var2);
               if (var4.find()) {
                  try {
                     return Integer.parseInt(var4.group(1));
                  } catch (NumberFormatException var7) {
                     return -1;
                  }
               }
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public static void IllIII11lll1lIl11I(BlockPos var0) {
      Map var1 = IIII111I11IllIl();
      if (var0 != null && var1 != null) {
         AutoWardenManager.II1Il11l111II11IIl var2 = var1.computeIfAbsent(var0.toImmutable(), AutoWardenManager.II1Il11l111II11IIl::new);
         long var3 = System.currentTimeMillis();
         var2.FG = AutoWardenManager.l1I1IlllIlI.FP;
         var2.ll1lII11I1II1Il = var3;
         var2.FJ = var3;
         if (var2.FH <= var3) {
            var2.FH = 0L;
         }
      }
   }

   public static String I1I1IIllIllIl111ll1ll() {
      return String.format(
         Locale.ROOT,
         "голограммы: дальше всего %.0f, рабочий радиус %.0f, появление ср %.0f / макс %.0f (%range), уход ср %.0f (%range)",
         Fr,
         II11IIIIllI1II(),
         FC == 0 ? 0.0 : FB / FC,
         FA,
         FC,
         FE == 0 ? 0.0 : FD / FE,
         FE
      );
   }

   public static List<BlockPos> I11I1l1111I111_R1() {
      return new ArrayList<>(lll1ll1IlIlII11l1IlI11111l11().keySet());
   }

   private static BlockPos Illl1IlIlI1Il11ll11(BlockPos var0) {
      BlockPos var1 = llIll1lIlIIlIlII(var0);
      return var1 != null && var1.compareTo(var0) < 0 ? var1 : var0;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void reset() {
      if (__avt == 23070) {
         Fo = Collections.emptyList();
         Fp = Integer.MIN_VALUE;
         Fm.clear();
         Fn.clear();
      } else {
         throw new IllegalStateException();
      }
   }

   public static void lllI1l1lllIl1l1(boolean var0) {
      if (Fx && !var0) {
         Fy.clear();
      }

      Fx = var0;
   }

   private static long CloudPresence(Entity var0) {
      String var1 = I1lll11Il1l1lIllIll(var0);
      if (var1 != null && !var1.isEmpty()) {
         Matcher var2 = EK.matcher(var1);
         if (!var2.find()) {
            return -1L;
         }

         try {
            return (Integer.parseInt(var2.group(1)) * 60L + Integer.parseInt(var2.group(2))) * 1000L;
         } catch (NumberFormatException var4) {
            return -1L;
         }
      } else {
         return -1L;
      }
   }

   private static AutoWardenManager.II1Il11l111II11IIl II1Il11l111II11IIl(
      Map<BlockPos, AutoWardenManager.II1Il11l111II11IIl> var0, Vec3d var1
   ) {
      for (AutoWardenManager.II1Il11l111II11IIl var3 : var0.values()) {
         if (var3.lII1lll1Il1I11l != null) {
            double var4 = var1.y - var3.FF.getY();
            if (Math.abs(var1.x - var3.lII1lll1Il1I11l.x) <= 0.8 && Math.abs(var1.z - var3.lII1lll1Il1I11l.z) <= 0.8 && var4 >= 0.0 && var4 <= 3.5) {
               return var3;
            }
         }
      }

      return null;
   }

   public static long MojangApi(int var0, long var1) {
      Map var3 = Fh.get(var0);
      long var4 = -1L;
      if (var3 == null) {
         return var4;
      }

      for (AutoWardenManager.II1Il11l111II11IIl var7 : var3.values()) {
         if ((var7.FG == AutoWardenManager.l1I1IlllIlI.FO || var7.FG == AutoWardenManager.l1I1IlllIlI.FP) && var7.FH > var1) {
            long var8 = var7.FH - var1;
            if (var4 < 0L || var8 < var4) {
               var4 = var8;
            }
         }
      }

      return var4;
   }

   private static BlockPos llIll1lIlIIlIlII(BlockPos var0) {
      BlockState var1 = GC.world.getBlockState(var0);
      if (var1.getBlock() instanceof ChestBlock && var1.contains(Properties.CHEST_TYPE) && var1.get(Properties.CHEST_TYPE) != ChestType.SINGLE) {
         BlockPos var2 = var0.offset(ChestBlock.getFacing(var1));
         return GC.world.getBlockState(var2).getBlock() instanceof ChestBlock ? var2 : null;
      } else {
         return null;
      }
   }

   private static Text II1Il11I11lIlII1I1l11lIlIIl1l(Entity var0) {
      return var0 instanceof TextDisplayEntity var1 && var1.getText() != null && !var1.getText().getString().isEmpty() ? var1.getText() : var0.getCustomName();
   }

   public static boolean lll111IIIlI1Il1l1Ill1Il1l(BlockPos var0) {
      AutoWardenManager.II1Il11l111II11IIl var1 = var0 == null ? null : lll1ll1IlIlII11l1IlI11111l11().get(var0);
      return var1 != null && var1.FL;
   }

   private static void CancellableEvent(double var0) {
      Fu[Fw] = var0;
      Fw = (Fw + 1) % Fu.length;
      Fv = Math.min(Fv + 1, Fu.length);
   }

   private static double l11IllI1I11(Vec3d var0, Vec3d var1) {
      return Math.hypot(var0.x - var1.x, var0.z - var1.z);
   }

   private static void RenderScreenEvent(long var0) {
      if (__avt == 23070) {
         if (!Fk) {
            Fk = true;
            if (Fi.isFile()) {
               try {
                  for (String var3 : Files.readAllLines(Fi.toPath())) {
                     String[] var4 = var3.trim().split(" ");
                     if (var4.length == 9) {
                        long var5 = Long.parseLong(var4[7]);
                        long var7 = Long.parseLong(var4[6]);
                        long var9 = Long.parseLong(var4[8]);
                        long var11 = Long.parseLong(var4[5]);
                        if (var0 - Math.max(Math.max(var5, var7), Math.max(var9, var11)) <= 3600000L) {
                           BlockPos var13 = new BlockPos(Integer.parseInt(var4[1]), Integer.parseInt(var4[2]), Integer.parseInt(var4[3]));
                           Map var14 = Fh.computeIfAbsent(Integer.parseInt(var4[0]), var0x -> new HashMap<>());
                           if (!var14.containsKey(var13)) {
                              AutoWardenManager.II1Il11l111II11IIl var15 = new AutoWardenManager.II1Il11l111II11IIl(var13);
                              var15.FG = AutoWardenManager.l1I1IlllIlI.valueOf(var4[4]);
                              var15.FH = var11;
                              var15.FI = var7;
                              var15.ll1lII11I1II1Il = var5;
                              var15.openedAt = var9;
                              var14.put(var13, var15);
                           }
                        }
                     }
                  }
               } catch (Exception var16) {
                  ED.warn("не прочитал {}: {}", Fi, var16.toString());
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static double II11IIIIllI1II() {
      if (Fv < 3) {
         return 14.0;
      }

      double[] var0 = Arrays.copyOf(Fu, Fv);
      Arrays.sort(var0);
      double var1 = var0[var0.length / 2];
      return Math.max(10.0, Math.min(80.0, var1 - 2.0));
   }

   private static void Animation(Map<Integer, AutoWardenManager.IllI1l1l1> var0) {
      for (Entry var2 : var0.entrySet()) {
         if (!Fy.containsKey(var2.getKey())) {
            AutoWardenManager.IllI1l1l1 var3 = (AutoWardenManager.IllI1l1l1)var2.getValue();
            FA = Math.max(FA, var3.I1II1lI1I1IlI());
            FB = FB + var3.I1II1lI1I1IlI();
            FC++;
            ED.info(
               "[holo] появилась над {} на {} блоков, таймер {} сек",
               new Object[]{
                  var3.I1l1lIllI1IllI111lI11().toShortString(), String.format(Locale.ROOT, "%.1f", var3.I1II1lI1I1IlI()), var3.Il1lIlll1lI11IllIIll() / 1000L
               }
            );
         }
      }

      for (Entry var6 : Fy.entrySet()) {
         if (!var0.containsKey(var6.getKey())) {
            AutoWardenManager.IllI1l1l1 var7 = (AutoWardenManager.IllI1l1l1)var6.getValue();
            boolean var4 = var7.Il1lIlll1lI11IllIIll() <= 2000L;
            if (!var4) {
               FD = FD + var7.I1II1lI1I1IlI();
               FE++;
            }

            ED.info(
               "[holo] пропала над {} на {} блоков, таймер был {} сек — {}",
               new Object[]{
                  var7.I1l1lIllI1IllI111lI11().toShortString(),
                  String.format(Locale.ROOT, "%.1f", var7.I1II1lI1I1IlI()),
                  var7.Il1lIlll1lI11IllIIll() / 1000L,
                  var4 ? "обновление" : "ушла из прогрузки или нагрузка"
               }
            );
         }
      }

      Fy.clear();
      Fy.putAll(var0);
   }

   private AutoWardenManager() {
   }

   private static void ChatReceiveEvent(long var0) {
      int var2 = lIl111I1llll1IlIlllIlI1I();
      if (GC.world != ll11IIll1l11l1l1111I1 || var2 != lastAnarchy) {
         ll11IIll1l11l1l1111I1 = GC.world;
         lastAnarchy = var2;
         Fq = var0 + 3000L;
         Fm.clear();
         Fy.clear();
         Ft.clear();

         for (AutoWardenManager.II1Il11l111II11IIl var4 : lll1ll1IlIlII11l1IlI11111l11().values()) {
            var4.FK = 0L;
            var4.FL = false;
         }
      }
   }

   public static boolean lIl111lllIlIl() {
      if (GC.player != null && GC.inGameHud != null) {
         for (ClientBossBar var1 : GC.inGameHud.getBossBarHud().bossBars.values()) {
            String var2 = var1.getName().getString().toLowerCase(Locale.ROOT);
            if (var2.contains("pvp") || var2.contains("пвп") || var2.contains("дуэль") || var2.contains("режим боя")) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean I1lI1lII1l1111lII111l() {
      return System.currentTimeMillis() >= Fq;
   }

   public static boolean llI1lIII(Vec3d var0) {
      return var0.x >= -2070.0 && var0.x <= -1920.0 && var0.z >= -2076.0 && var0.z <= -1928.0 && var0.y >= -62.0 && var0.y <= -29.0;
   }

   public static double I1lIIII1III1lIlIl1l(int var0, long var1) {
      Map var3 = Fh.get(var0);
      if (var3 != null && !var3.isEmpty()) {
         double var4 = 0.0;
         double var6 = 0.0;

         for (AutoWardenManager.II1Il11l111II11IIl var9 : var3.values()) {
            double var10 = var9.lIll1l111l1l11II11I1II11II1(var1);
            if (!(var10 < 0.25)) {
               if (var9.FG == AutoWardenManager.l1I1IlllIlI.FM) {
                  var6 += var10;
               } else {
                  var4 += var10;
               }
            }
         }

         return var4 + Math.min(var6, 3.0);
      } else {
         return -1.0;
      }
   }

   private static Map<BlockPos, AutoWardenManager.II1Il11l111II11IIl> lll1ll1IlIlII11l1IlI11111l11() {
      int var0 = lIl111I1llll1IlIlllIlI1I();
      if (var0 < 0) {
         return Collections.emptyMap();
      }

      Map var1 = Fh.get(var0);
      return var1 == null ? Collections.emptyMap() : var1;
   }

   private static boolean I1lllIIlIlll(BlockPos var0) {
      return GC.world.isChunkLoaded(var0.getX() >> 4, var0.getZ() >> 4);
   }

   public static final class II1Il11l111II11IIl {
      private final BlockPos FF;
      private Vec3d lII1lll1Il1I11l;
      private AutoWardenManager.l1I1IlllIlI FG = AutoWardenManager.l1I1IlllIlI.FM;
      private long FH;
      private long FI;
      private long ll1lII11I1II1Il;
      private long FJ;
      private long openedAt;
      private long FK;
      private boolean FL;
      private static final int __avt = 23070;

      private II1Il11l111II11IIl(BlockPos var1) {
         this.FF = var1;
      }

      private static double IllIII11lll1lIl11I(long var0) {
         return Math.max(0.3, Math.exp(-Math.max(0L, var0) / 300000.0));
      }

      private void lIllI1llllIII1(long var1) {
         if ((this.FG == AutoWardenManager.l1I1IlllIlI.FO || this.FG == AutoWardenManager.l1I1IlllIlI.FP)
            && this.FH > 0L
            && this.FH <= var1) {
            this.FG = AutoWardenManager.l1I1IlllIlI.FN;
            this.FI = this.FH;
            this.FH = 0L;
         } else if (this.FH == 0L
            && (
               this.FG == AutoWardenManager.l1I1IlllIlI.FP && var1 - this.ll1lII11I1II1Il >= 600000L
                  || this.FG == AutoWardenManager.l1I1IlllIlI.FO && var1 - this.openedAt >= 600000L
            )) {
            this.FG = AutoWardenManager.l1I1IlllIlI.FM;
         }
      }

      private double lIll1l111l1l11II11I1II11II1(long var1) {
         return switch (this.FG) {
            case FM -> 0.45;
            case FN -> IllIII11lll1lIl11I(var1 - this.FI);
            case FO -> this.FH > 0L && this.FH <= var1 ? IllIII11lll1lIl11I(var1 - this.FH) : 0.15;
            case FP -> this.FH > 0L ? (this.FH <= var1 ? IllIII11lll1lIl11I(var1 - this.FH) : 0.0) : (var1 - this.ll1lII11I1II1Il >= 600000L ? 0.45 : 0.0);
         };
      }

      private boolean PacketEvent(long var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return var1 - this.FJ < 3000L || var1 - this.ll1lII11I1II1Il < 20000L;
         }
      }

      private void l111IlI1IIIl11I1II1l1l(long var1) {
         if (this.FG != AutoWardenManager.l1I1IlllIlI.FP || (this.FH == 0L ? var1 - this.ll1lII11I1II1Il >= 300000L : this.FH <= var1)) {
            if (this.FG != AutoWardenManager.l1I1IlllIlI.FO || this.FH - var1 <= 10000L) {
               this.FG = AutoWardenManager.l1I1IlllIlI.FN;
               this.FH = 0L;
               this.FI = var1;
            }
         }
      }

      private void II1Il11l111II11IIl(long var1, long var3, double var5, double var7) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         long var9 = var1 + var3;
         if (this.FH == 0L || Math.abs(var9 - this.FH) > 5000L) {
            this.FH = var9;
         }

         if (this.FG == AutoWardenManager.l1I1IlllIlI.FN && this.FK != 0L && var1 - this.FK > 3000L && var5 < var7 - 3.0 && !this.PacketEvent(var1)) {
            AutoWardenManager.Fn.add(this.lII1lll1Il1I11l);
         }

         if (this.FG != AutoWardenManager.l1I1IlllIlI.FP && this.FG != AutoWardenManager.l1I1IlllIlI.FO) {
            this.FG = AutoWardenManager.l1I1IlllIlI.FO;
            this.openedAt = var1;
         }

         this.FK = 0L;
      }

      private void lll111IIIlI1Il1l1Ill1Il1l(long var1) {
         if (!this.PacketEvent(var1)) {
            AutoWardenManager.Fn.add(this.lII1lll1Il1I11l);
            if (this.FG == AutoWardenManager.l1I1IlllIlI.FN || this.FG == AutoWardenManager.l1I1IlllIlI.FM) {
               this.FG = AutoWardenManager.l1I1IlllIlI.FO;
               this.openedAt = var1;
            }
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class IllI1l1l1 {
      private final BlockPos FR;
      private final double FS;
      private final long FT;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.FR, this.FS, this.FT);
      }

      @Override
      public final String toString() {
         return "IllI1l1l1[" + "chest=" + this.FR + ", " + "distance=" + this.FS + ", " + "millis=" + this.FT + "]";
      }

      public BlockPos I1l1lIllI1IllI111lI11() {
         return this.FR;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public double I1II1lI1I1IlI() {
         return this.FS;
      }

      public long Il1lIlll1lI11IllIIll() {
         return this.FT;
      }

      private IllI1l1l1(BlockPos var1, double var2, long var4) {
         this.FR = var1;
         this.FS = var2;
         this.FT = var4;
      }
   }

   public enum l1I1IlllIlI {
      FM,
      FN,
      FO,
      FP;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private void vleelivv() {
      }
   }
}
