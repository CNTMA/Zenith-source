// 
// Decompiled by Procyon v0.6.0
// 

package baritone.cache;

import net.minecraft.class_2841;
import net.minecraft.class_2826;
import net.minecraft.class_2680;
import baritone.api.utils.BetterBlockPos;
import baritone.api.cache.ICachedWorld;
import net.minecraft.class_2802;
import java.util.Collections;
import net.minecraft.class_1923;
import net.minecraft.class_2818;
import java.util.Collection;
import net.minecraft.class_2806;
import java.util.Comparator;
import java.util.stream.IntStream;
import net.minecraft.class_631;
import java.util.ArrayList;
import net.minecraft.class_2338;
import java.util.List;
import baritone.api.utils.BlockOptionalMetaLookup;
import baritone.api.utils.IPlayerContext;
import baritone.api.cache.IWorldScanner;

public enum WorldScanner implements IWorldScanner
{
    a;
    
    @Override
    public final List<class_2338> scanChunkRadius(final IPlayerContext playerContext, final BlockOptionalMetaLookup blockOptionalMetaLookup, final int n, final int n2, int n3) {
        final ArrayList list = new ArrayList();
        if (blockOptionalMetaLookup.blocks().isEmpty()) {
            return list;
        }
        final class_631 class_631 = (class_631)playerContext.world().method_8398();
        final int n4 = n3;
        n3 = n4 * n4;
        final int n5 = playerContext.playerFeet().method_10263() >> 4;
        final int n6 = playerContext.playerFeet().method_10260() >> 4;
        final int n7 = playerContext.playerFeet().method_10264() - playerContext.world().method_8597().comp_651();
        final int[] array = IntStream.range(0, playerContext.world().method_8597().comp_652() / 16).boxed().sorted(Comparator.comparingInt(n15 -> Math.abs(n15 - n14))).mapToInt(n16 -> n16).toArray();
        int n8 = 0;
        boolean b = false;
        while (true) {
            boolean b2 = true;
            boolean b3 = false;
            for (int i = -n8; i <= n8; ++i) {
                for (int j = -n8; j <= n8; ++j) {
                    final int n9 = i;
                    final int n10 = n9 * n9;
                    final int n11 = j;
                    if (n10 + n11 * n11 == n8) {
                        b3 = true;
                        final int n12 = i + n5;
                        final int n13 = j + n6;
                        final class_2818 method_2857;
                        if ((method_2857 = class_631.method_2857(n12, n13, (class_2806)null, false)) != null) {
                            b2 = false;
                            if (a(n12 << 4, n13 << 4, playerContext.world().method_8597().comp_651(), method_2857, blockOptionalMetaLookup, list, n, n2, n7, array)) {
                                b = true;
                            }
                        }
                    }
                }
            }
            if ((b2 && b3) || (list.size() >= n && (n8 > n3 || (n8 > 1 && b)))) {
                break;
            }
            ++n8;
        }
        return list;
    }
    
    @Override
    public final List<class_2338> scanChunk(final IPlayerContext playerContext, final BlockOptionalMetaLookup blockOptionalMetaLookup, final class_1923 class_1923, final int n, final int n2) {
        if (blockOptionalMetaLookup.blocks().isEmpty()) {
            return Collections.emptyList();
        }
        final class_2818 method_2857 = ((class_631)playerContext.world().method_8398()).method_2857(class_1923.field_9181, class_1923.field_9180, (class_2806)null, false);
        final int method_2858 = playerContext.playerFeet().method_10264();
        if (method_2857 == null || method_2857.method_12223()) {
            return Collections.emptyList();
        }
        final ArrayList list = new ArrayList();
        a(class_1923.field_9181 << 4, class_1923.field_9180 << 4, playerContext.world().method_8597().comp_651(), method_2857, blockOptionalMetaLookup, list, n, n2, method_2858, IntStream.range(0, playerContext.world().method_8597().comp_652() / 16).toArray());
        return list;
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
    
    private static boolean a(final int n, final int n2, final int n3, final class_2818 class_2818, final BlockOptionalMetaLookup blockOptionalMetaLookup, final Collection<class_2338> collection, final int n4, final int n5, final int n6, final int[] array) {
        final class_2826[] method_12006 = class_2818.method_12006();
        boolean b = false;
        for (final int n7 : array) {
            final class_2826 class_2819;
            if ((class_2819 = method_12006[n7]) != null && !class_2819.method_38292()) {
                final int n8 = n7 << 4;
                final class_2841 method_12007 = class_2819.method_12265();
                for (int j = 0; j < 16; ++j) {
                    for (int k = 0; k < 16; ++k) {
                        for (int l = 0; l < 16; ++l) {
                            if (blockOptionalMetaLookup.has((class_2680)method_12007.method_12321(l, j, k))) {
                                final int n9 = n8 | j;
                                if (collection.size() >= n4) {
                                    if (Math.abs(n9 - n6) < n5) {
                                        b = true;
                                    }
                                    else if (b) {
                                        return true;
                                    }
                                }
                                collection.add(new class_2338(n | l, n9 + n3, n2 | k));
                            }
                        }
                    }
                }
            }
        }
        return b;
    }
}
