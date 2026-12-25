// 
// Decompiled by Procyon v0.6.0
// 

package baritone.cache;

import net.minecraft.class_2359;
import net.minecraft.class_2540;
import io.netty.buffer.Unpooled;
import net.minecraft.class_2816;
import java.util.Iterator;
import baritone.api.utils.BlockOptionalMeta;
import net.minecraft.class_2248;
import net.minecraft.class_6490;
import net.minecraft.class_2837;
import net.minecraft.class_2841;
import net.minecraft.class_6564;
import baritone.utils.accessor.IPalettedContainer;
import net.minecraft.class_2826;
import net.minecraft.class_2818;
import baritone.api.utils.BetterBlockPos;
import baritone.api.cache.ICachedWorld;
import net.minecraft.class_2802;
import java.util.stream.Stream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraft.class_1923;
import java.util.ArrayList;
import net.minecraft.class_2338;
import java.util.List;
import baritone.api.utils.BlockOptionalMetaLookup;
import baritone.api.utils.IPlayerContext;
import net.minecraft.class_2680;
import baritone.api.cache.IWorldScanner;

public enum FasterWorldScanner implements IWorldScanner
{
    a;
    
    private static final class_2680[] a;
    private static final /* synthetic */ FasterWorldScanner[] a;
    private static /* synthetic */ boolean a;
    
    @Override
    public final List<class_2338> scanChunkRadius(final IPlayerContext playerContext, final BlockOptionalMetaLookup blockOptionalMetaLookup, final int n, int n2, final int n3) {
        if (!FasterWorldScanner.a && playerContext.world() == null) {
            throw new AssertionError();
        }
        if (n3 < 0) {
            throw new IllegalArgumentException("chunkRange must be >= 0");
        }
        final int n4 = playerContext.playerFeet().x >> 4;
        final int n5 = playerContext.playerFeet().z >> 4;
        n2 = n3;
        final int n6 = n5;
        final int n7 = n4;
        final ArrayList list;
        (list = new ArrayList()).add(new class_1923(n7, n6));
        for (int i = 1; i < n2; ++i) {
            for (int j = 0; j <= i; ++j) {
                list.add(new class_1923(n7 - j, n6 - i));
                if (j != 0) {
                    list.add(new class_1923(n7 + j, n6 - i));
                    list.add(new class_1923(n7 - j, n6 + i));
                }
                list.add(new class_1923(n7 + j, n6 + i));
                if (j != i) {
                    list.add(new class_1923(n7 - i, n6 - j));
                    list.add(new class_1923(n7 + i, n6 - j));
                    if (j != 0) {
                        list.add(new class_1923(n7 - i, n6 + j));
                        list.add(new class_1923(n7 + i, n6 + j));
                    }
                }
            }
        }
        return this.a(playerContext, blockOptionalMetaLookup, list, n);
    }
    
    @Override
    public final List<class_2338> scanChunk(final IPlayerContext playerContext, final BlockOptionalMetaLookup blockOptionalMetaLookup, final class_1923 class_1923, final int n, final int n2) {
        Stream<class_2338> stream = a(playerContext, blockOptionalMetaLookup, class_1923);
        if (n >= 0) {
            stream = stream.limit(n);
        }
        return stream.collect((Collector<? super class_2338, ?, List<class_2338>>)Collectors.toList());
    }
    
    @Override
    public final int repack(final IPlayerContext playerContext) {
        return this.repack(playerContext, 40);
    }
    
    @Override
    public final int repack(final IPlayerContext playerContext, int n) {
        final class_2802 method_8398 = playerContext.world().method_8398();
        final ICachedWorld cachedWorld = playerContext.worldData().getCachedWorld();
        final BetterBlockPos playerFeet;
        final int n2 = (playerFeet = playerContext.playerFeet()).method_10263() >> 4;
        final int n3 = playerFeet.method_10260() >> 4;
        int i = n2 - n;
        final int n4 = n3 - n;
        final int n5 = n2 + n;
        final int n6 = n3 + n;
        n = 0;
        while (i <= n5) {
            for (int j = n4; j <= n6; ++j) {
                final class_2818 method_8399;
                if ((method_8399 = method_8398.method_12126(i, j, false)) != null && !method_8399.method_12223()) {
                    ++n;
                    cachedWorld.queueForPacking(method_8399);
                }
            }
            ++i;
        }
        return n;
    }
    
    private List<class_2338> a(final IPlayerContext playerContext, final BlockOptionalMetaLookup blockOptionalMetaLookup, final List<class_1923> list, final int n) {
        if (!FasterWorldScanner.a && playerContext.world() == null) {
            throw new AssertionError();
        }
        try {
            Stream<Object> stream = list.parallelStream().flatMap(class_1923 -> a(playerContext2, blockOptionalMetaLookup2, class_1923));
            if (n >= 0) {
                stream = stream.limit(n);
            }
            return stream.collect((Collector<? super Object, ?, List<class_2338>>)Collectors.toList());
        }
        catch (Exception ex) {
            final Exception ex2;
            ex = ex2;
            final Throwable t;
            t.printStackTrace();
            throw ex;
        }
    }
    
    private static Stream<class_2338> a(final IPlayerContext playerContext, final BlockOptionalMetaLookup blockOptionalMetaLookup, final class_1923 class_1923) {
        final class_2802 method_8398;
        if (!(method_8398 = playerContext.world().method_8398()).method_12123(class_1923.field_9181, class_1923.field_9180)) {
            return Stream.empty();
        }
        return (Stream<class_2338>)a(blockOptionalMetaLookup, method_8398.method_12126(class_1923.field_9181, class_1923.field_9180, false), (long)class_1923.field_9181 << 4, (long)class_1923.field_9180 << 4, playerContext.playerFeet().y - playerContext.world().method_31607() >> 4).stream();
    }
    
    private static List<class_2338> a(final BlockOptionalMetaLookup blockOptionalMetaLookup, final class_2818 class_2818, final long n, final long n2, int n3) {
        final ArrayList list = new ArrayList();
        final int method_31607 = class_2818.method_31607();
        class_2826[] method_31608;
        for (int length = (method_31608 = class_2818.method_12006()).length, n4 = n3 - 1; n4 >= 0 || n3 < length; ++n3, --n4) {
            if (n3 < length) {
                a(blockOptionalMetaLookup, method_31608[n3], list, n, method_31607 + (n3 << 4), n2);
            }
            if (n4 >= 0) {
                a(blockOptionalMetaLookup, method_31608[n4], list, n, method_31607 + (n4 << 4), n2);
            }
        }
        return list;
    }
    
    private static void a(final BlockOptionalMetaLookup blockOptionalMetaLookup, final class_2826 class_2826, final List<class_2338> list, final long n, final int n2, final long n3) {
        if (class_2826 == null || class_2826.method_38292()) {
            return;
        }
        final class_2841 method_12265;
        if (((IPalettedContainer<class_2680>)(method_12265 = class_2826.method_12265())).getStorage() == null) {
            return;
        }
        final net.minecraft.class_2837<class_2680> palette;
        if ((palette = ((IPalettedContainer<class_2680>)method_12265).getPalette()) instanceof class_6564) {
            if (blockOptionalMetaLookup.has((class_2680)palette.method_12288(0))) {
                for (int i = 0; i < 16; ++i) {
                    for (int j = 0; j < 16; ++j) {
                        for (int k = 0; k < 16; ++k) {
                            list.add(new class_2338((int)n + i, n2 + j, (int)n3 + k));
                        }
                    }
                }
            }
            return;
        }
        final boolean[] a;
        if ((a = a(blockOptionalMetaLookup, palette)).length == 0) {
            return;
        }
        final class_6490 storage;
        final long[] method_12266 = (storage = ((IPalettedContainer)class_2826.method_12265()).getStorage()).method_15212();
        final int method_12267 = storage.method_15215();
        final int method_12268 = storage.method_34896();
        final long n4 = (1L << method_12268) - 1L;
        for (int n5 = 0, n6 = 0; n5 < method_12266.length && n6 < method_12267; ++n5) {
            final long n7 = method_12266[n5];
            for (int n8 = 0; n8 <= 64 - method_12268 && n6 < method_12267; n8 += method_12268, ++n6) {
                if (a[(int)(n7 >> n8 & n4)]) {
                    list.add(new class_2338((int)n + (n6 & 0xFF & 0xF), n2 + (n6 >> 8), (int)n3 + ((n6 & 0xFF) >> 4)));
                }
            }
        }
    }
    
    private static boolean[] a(final BlockOptionalMetaLookup blockOptionalMetaLookup, final class_2837<class_2680> class_2837) {
        boolean b = false;
        final class_2680[] a;
        if ((a = a(class_2837)) == FasterWorldScanner.a) {
            return a(blockOptionalMetaLookup);
        }
        final int length;
        final boolean[] array = new boolean[length = a.length];
        for (int i = 0; i < length; ++i) {
            if (blockOptionalMetaLookup.has(a[i])) {
                array[i] = true;
                b = true;
            }
            else {
                array[i] = false;
            }
        }
        if (!b) {
            return new boolean[0];
        }
        return array;
    }
    
    private static boolean[] a(final BlockOptionalMetaLookup blockOptionalMetaLookup) {
        final boolean[] array = new boolean[class_2248.field_10651.method_10204()];
        final Iterator<BlockOptionalMeta> iterator = blockOptionalMetaLookup.blocks().iterator();
        while (iterator.hasNext()) {
            final Iterator<class_2680> iterator2 = iterator.next().getAllBlockStates().iterator();
            while (iterator2.hasNext()) {
                array[class_2248.field_10651.method_10206((Object)iterator2.next())] = true;
            }
        }
        return array;
    }
    
    private static class_2680[] a(final class_2837<class_2680> class_2837) {
        if (class_2837 instanceof class_2816) {
            return FasterWorldScanner.a;
        }
        final class_2540 class_2838 = new class_2540(Unpooled.buffer());
        class_2837.method_12287(class_2838, (class_2359)class_2248.field_10651);
        final int method_10816;
        final class_2680[] array = new class_2680[method_10816 = class_2838.method_10816()];
        for (int i = 0; i < method_10816; ++i) {
            final class_2680 class_2839 = (class_2680)class_2248.field_10651.method_10200(class_2838.method_10816());
            if (!FasterWorldScanner.a && class_2839 == null) {
                throw new AssertionError();
            }
            array[i] = class_2839;
        }
        return array;
    }
    
    static {
        FasterWorldScanner.a = !FasterWorldScanner.class.desiredAssertionStatus();
        a = new class_2680[0];
    }
}
