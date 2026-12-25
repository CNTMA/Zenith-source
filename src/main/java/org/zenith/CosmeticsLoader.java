/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 */
package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.ByteArrayInputStream;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.zenith.I1II1Il1I1ll11Il1I1llI11;
import org.zenith.II1IIlI11I1IlIllIIIIII111lll1I;
import org.zenith.IIIl1lIl1I1111llIlI1IIlIlI;
import org.zenith.IIIl1llll1lIIlI1lIlII1l1lI1III;
import org.zenith.CloudManager;
import org.zenith.Il1II11Ill1Il11l1llIl11lIIIIl;
import org.zenith.IlI11II1l1Ill1lllIl1;
import org.zenith.IlII1lII1lIIIll;
import org.zenith.Ill1lI1III11I111IlIIl;
import org.zenith.NetRegionManager;
import org.zenith.l11Il1Il1IIl;
import org.zenith.StoreManager;
import org.zenith.lIl11I1111lIll1lIll;
import org.zenith.lIl1IllIII1lI;
import org.zenith.Globals;
import org.zenith.llI1l111111I1lll1IIl11lllIIl1;
import org.zenith.lll11lIl1IlllI11lIlI1IlIlIIIIl;
import org.zenith.CosmeticsAssets;
import org.zenith.lllI1IIllI1II1;
import org.zenith.lllllll1II111IlII1;

public final class CosmeticsLoader
implements Globals {
    private static final Logger lI1lIIIl1IlIl1I;
    private static final String llI1lII1lllI1l = "cosmetics.json";
    private static final String lll11l11111l1l1 = "cache";
    private static final String I1I11l1l11 = "zenith.cosmetics.url";
    private static final int IIlIIIl1lI1l = 64;
    private static final long lI11lI1lI1I11IllI1 = 250000000L;
    private static final int lI111I1l1ll11Ill111IIIIl = 128;
    private static final int IlllIII11II11Il11 = 2;
    private static final String lIl1I1I111llll11 = "\u043f\u0440\u043e\u0447\u0435\u0435";
    private final Path lIl1IlI111;
    private final Path ll1IlIl1IIIIl11l;
    private final IIIl1lIl1I1111llIlI1IIlIlI I1lIIl1lI1IlI11I1llIll11;
    private final CosmeticsAssets II111l1llI1l1111IlIllI1l1Il1 = new CosmeticsAssets();
    private final lllI1IIllI1II1 IIlI1l11lIlI11I;
    private final IlII1lII1lIIIll lll1ll11IIIll1II1l11l11IIl;
    private final LinkedBlockingDeque<Runnable> Il1IIl11I1Il1l1II1III1 = new LinkedBlockingDeque<Runnable>(){
        private static final int __avt = 23070;

        public boolean I1lIIII1III1lIlIl1l(Runnable runnable) {
            if (__avt == 23070) {
                if (runnable instanceof II1Il11l111II11IIl && this.size() >= 128) {
                    Runnable runnable2 = (Runnable)this.pollLast();
                    if (runnable2 instanceof II1Il11l111II11IIl) {
                        II1Il11l111II11IIl iI1Il11l111II11IIl = (II1Il11l111II11IIl)runnable2;
                        iI1Il11l111II11IIl.ll1lI1l111lllllI1();
                    } else if (runnable2 != null) {
                        this.offerLast(runnable2);
                    }
                }
                return this.offerFirst(runnable);
            }
            throw new IllegalStateException();
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        @Override
        public /* synthetic */ boolean offer(Object object) {
            if (__avt == 23070) {
                return this.I1lIIII1III1lIlIl1l((Runnable)object);
            }
            throw new IllegalStateException();
        }
    };
    private final ExecutorService IlllIllllII;
    private volatile List<I1II1Il1I1ll11Il1I1llI11> llllIll1l11l11I1l11l11 = List.of();
    private volatile Map<String, I1II1Il1I1ll11Il1I1llI11> llIl11llllIllIIll1lll1I1l = Map.of();
    private volatile List<String> ll1l1IIlIl1Il1 = List.of();
    private volatile Map<String, List<I1II1Il1I1ll11Il1I1llI11>> Il1IllII1I1I1l11l1ll1l1I111 = Map.of();
    private final LinkedHashMap<String, lIl1IllIII1lI> llIl1II1I111IlIIlIl = new LinkedHashMap(32, 0.75f, true);
    private final Map<String, Long> IlIl1lll1Il11I1Illll1IIl = new HashMap<String, Long>();
    private final Set<String> I11IIll1l1I1I1Il1I1 = ConcurrentHashMap.newKeySet();
    private final Set<String> ll1lI1l111I1ll1I1I = ConcurrentHashMap.newKeySet();
    private final Map<String, IllI1l1l1> I1IllIIl1l111Ill1ll1l1IIl11 = new ConcurrentHashMap<String, IllI1l1l1>();
    private static final int IIIlII1I1I = 3;
    private static final long l1lIIII11lI1Il1111IllII1II1lI = 4000L;
    private final Set<String> IlIlI1lIllIl1l1I1IIIlllI11 = new LinkedHashSet<String>();
    private volatile Set<String> l1lI1IIllIIl = Set.of();
    private volatile List<String> llI11II11lI1IllIllIIIIIlI1l1l = List.of();
    private volatile int I1l1IIlll11l1llIlI;
    private String url = "";
    private String I1III1lI1l11lllIII11Il1IlIIl1I = "";
    private float l1l11IlII = 1.35f;
    private final Map<String, l11Il1Il1IIl> lII1lIlI11l1IIl111I1l1I1Illll = new ConcurrentHashMap<String, l11Il1Il1IIl>();
    private final Map<String, l11Il1Il1IIl> IIII1l1IlII1I11l11l = new ConcurrentHashMap<String, l11Il1Il1IIl>();
    private final Set<String> ll11ll1llIlIlIIII11l = ConcurrentHashMap.newKeySet();
    private static final int __avt = 23070;

    public lllI1IIllI1II1 IlI111l1l1IlllIIl111I1Il1IIl() {
        return this.IIlI1l11lIlI11I;
    }

    private boolean I1Illl111l11Illl1Il111(String string) {
        for (lIl1IllIII1lI lIl1IllIII1lI2 : this.llIl1II1I111IlIIlIl.values()) {
            if (!lIl1IllIII1lI2.llllIIl1IIlIl11l1I().IIlIlIIIIlIII11lllI1IllIll1lII().equals(string)) continue;
            return true;
        }
        return false;
    }

    public Set<String> l1l1IIlI11l11I1l1l() {
        return this.l1lI1IIllIIl;
    }

    public void II1Il11l111II11IIl(l11Il1Il1IIl l11Il1Il1IIl2, boolean bl) {
        if (l11Il1Il1IIl2 == null) {
            return;
        }
        l11Il1Il1IIl l11Il1Il1IIl3 = this.IIII1l1IlII1I11l11l.get(l11Il1Il1IIl2.userId());
        if (!bl && l11Il1Il1IIl3 != null && !l11Il1Il1IIl2.II1Il11l111II11IIl(l11Il1Il1IIl3)) {
            return;
        }
        this.IIII1l1IlII1I11l11l.put(l11Il1Il1IIl2.userId(), l11Il1Il1IIl2);
        if (l11Il1Il1IIl3 != null && l11Il1Il1IIl3.name() != null && !l11Il1Il1IIl3.name().isBlank()) {
            this.lII1lIlI11l1IIl111I1l1I1Illll.remove(l11Il1Il1IIl3.name().toLowerCase(Locale.ROOT));
        }
        if (l11Il1Il1IIl2.name() != null && !l11Il1Il1IIl2.name().isBlank()) {
            this.lII1lIlI11l1IIl111I1l1I1Illll.put(l11Il1Il1IIl2.name().toLowerCase(Locale.ROOT), l11Il1Il1IIl2);
        }
        for (Il1II11Ill1Il11l1llIl11lIIIIl il1II11Ill1Il11l1llIl11lIIIIl : l11Il1Il1IIl2.llI1I11I1I1l11Il1I111I1lllIII1()) {
            this.I1I1l1I11l(il1II11Ill1Il11l1llIl11lIIIIl.RotationManager());
        }
    }

    public String I1lllIIlIlll() {
        return this.I1III1lI1l11lllIII11Il1IlIIl1I;
    }

    public boolean IllI1IIIllIll111l(String string) {
        return string != null && this.ll1lI1l111I1ll1I1I.contains(string);
    }

    public void Il111IllIIlIIIIIlIIl1Il() {
        this.I1lIIl1lI1IlI11I1llIll11.Il111IllIIlIIIIIlIIl1Il();
        this.l1IIl11lI(this::reload);
    }

    public void II1Il11l111II11IIl(Consumer<String> consumer) {
        JsonObject jsonObject = this.IIlI1l11lIlI11I.ll1I11lIl1lI1lll1();
        if (jsonObject.isEmpty()) {
            consumer.accept("\u041f\u0440\u0430\u0432\u0438\u0442\u044c \u043d\u0435\u0447\u0435\u0433\u043e: \u0441\u0432\u043e\u0438\u0445 \u043f\u0440\u0430\u0432\u043e\u043a \u043d\u0435\u0442");
            return;
        }
        if (this.I1III1lI1l11lllIII11Il1IlIIl1I.isBlank()) {
            consumer.accept("\u041d\u0443\u0436\u0435\u043d \u0441\u0435\u043a\u0440\u0435\u0442 \u0443\u0437\u043b\u0430: .cosmetics secret <\u0441\u0435\u043a\u0440\u0435\u0442>");
            return;
        }
        int n = jsonObject.size();
        byte[] byArray = jsonObject.toString().getBytes(StandardCharsets.UTF_8);
        this.l1IIl11lI(() -> {
            String string = this.I1lIIl1lI1IlI11I1llIll11.l1I1IlllIlI(byArray, this.I1III1lI1l11lllIII11Il1IlIIl1I);
            byte[] byArray2 = string == null ? null : this.I1lIIl1lI1IlI11I1llIll11.lll1lI1I1l1l();
            GC.execute(() -> {
                if (string == null) {
                    consumer.accept("\u041d\u0435 \u043e\u0442\u043f\u0440\u0430\u0432\u0438\u043b\u043e\u0441\u044c: " + this.I1lIIl1lI1IlI11I1llIll11.lIll1l1lllIlIlIl1I());
                    return;
                }
                if (byArray2 != null) {
                    this.IIlI1l11lIlI11I.lIll1Il1lll111l11l1I1llllI(byArray2);
                }
                consumer.accept("\u041f\u0440\u0438\u043c\u0435\u043d\u0435\u043d\u043e \u0432\u0441\u0435\u043c: " + n + " " + (n == 1 ? "\u0432\u0435\u0449\u044c" : "\u0432\u0435\u0449\u0435\u0439"));
            });
        });
    }

    public I1II1Il1I1ll11Il1I1llI11 I1II11IlIl1Il1II(String string) {
        return string == null ? null : this.llIl11llllIllIIll1lll1I1l.get(string);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void llII1lIlI1l11lIIlI11IllIlIII() {
        List<String> list = List.copyOf(this.IlIlI1lIllIl1l1I1IIIlllI11);
        LinkedHashMap<String, lIl1IllIII1lI> linkedHashMap = this.llIl1II1I111IlIIlIl;
        synchronized (linkedHashMap) {
            this.llIl1II1I111IlIIlIl.clear();
            this.IlIl1lll1Il11I1Illll1IIl.clear();
        }
        this.ll1lI1l111I1ll1I1I.clear();
        for (String string : list) {
            this.I1I1l1I11l(string);
        }
        ++this.I1l1IIlll11l1llIlI;
    }

    private static String l1I1IlllIlI(I1II1Il1I1ll11Il1I1llI11 i1II1Il1I1ll11Il1I1llI11) {
        if (i1II1Il1I1ll11Il1I1llI11.I1llIl11Il() != null && !i1II1Il1I1ll11Il1I1llI11.I1llIl11Il().isBlank()) {
            return i1II1Il1I1ll11Il1I1llI11.I1llIl11Il();
        }
        if (i1II1Il1I1ll11Il1I1llI11.Il11Il111I11lIl1I1I() != null && !i1II1Il1I1ll11Il1I1llI11.Il11Il111I11lIl1I1I().isBlank()) {
            return i1II1Il1I1ll11Il1I1llI11.Il11Il111I11lIl1I1I();
        }
        return lIl1I1I111llll11;
    }

    public void l1IIl11lI(String string, boolean bl) {
        lllI1IIllI1II1.II1Il11l111II11IIl iI1Il11l111II11IIl;
        this.IIlI1l11lIlI11I.II1Il11l111II11IIl(string, CosmeticsLoader.II1Il11l111II11IIl(iI1Il11l111II11IIl, (iI1Il11l111II11IIl = this.IIlI1l11lIlI11I.lIlIlI1l1IIl(string)) == null ? null : iI1Il11l111II11IIl.I1ll1lllIII11l1(), bl, CosmeticsLoader.II1Il11l111II11IIl(iI1Il11l111II11IIl), CosmeticsLoader.l1I1IlllIlI(iI1Il11l111II11IIl)));
        if (bl) {
            this.II1ll11lIl1l1I1ll1lllI1l(string);
        }
        this.EventEntityHitBox(string);
    }

    public void lIIl11l111lIIl1ll(String string, boolean bl) {
        if (string == null || string.isBlank()) {
            return;
        }
        String string2 = string.toLowerCase(Locale.ROOT);
        if (bl ? this.ll11ll1llIlIlIIII11l.add(string2) : this.ll11ll1llIlIlIIII11l.remove(string2)) {
            ++this.I1l1IIlll11l1llIlI;
        }
    }

    public void IllIl1l1llll1lll1I1() {
        this.lII1lIlI11l1IIl111I1l1I1Illll.clear();
        this.IIII1l1IlII1I11l11l.clear();
    }

    private static String l1I1IlllIlI(lllI1IIllI1II1.II1Il11l111II11IIl iI1Il11l111II11IIl) {
        return iI1Il11l111II11IIl == null || iI1Il11l111II11IIl.TextBox() == null ? "" : iI1Il11l111II11IIl.TextBox();
    }

    public void l1lll11l1l(Collection<String> collection) {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<String>();
        if (collection != null) {
            for (String string : collection) {
                if (string == null || string.isBlank() || this.I1II11IlIl1Il1II(string) == null) continue;
                linkedHashSet.add(string);
            }
        }
        if (linkedHashSet.equals(this.IlIlI1lIllIl1l1I1IIIlllI11)) {
            return;
        }
        this.IlIlI1lIllIl1l1I1IIIlllI11.clear();
        this.IlIlI1lIllIl1l1I1IIIlllI11.addAll(linkedHashSet);
        this.RenderState();
    }

    public void load(JsonObject jsonObject) {
        this.IlIlI1lIllIl1l1I1IIIlllI11.clear();
        if (jsonObject != null && jsonObject.has("equipped") && jsonObject.get("equipped").isJsonArray()) {
            for (JsonElement object : jsonObject.getAsJsonArray("equipped")) {
                if (!object.isJsonPrimitive()) continue;
                this.IlIlI1lIllIl1l1I1IIIlllI11.add(object.getAsString());
            }
        }
        this.l1lI1IIllIIl = Collections.unmodifiableSet(new LinkedHashSet<String>(this.IlIlI1lIllIl1l1I1IIIlllI11));
        this.llI11II11lI1IllIllIIIIIlI1l1l = List.copyOf(this.IlIlI1lIllIl1l1I1IIIlllI11);
        ++this.I1l1IIlll11l1llIlI;
        if (this.ModeSetting()) {
            for (String string : this.IlIlI1lIllIl1l1I1IIIlllI11) {
                this.I1I1l1I11l(string);
            }
        }
    }

    private void reload() {
        List<I1II1Il1I1ll11Il1I1llI11> list = this.I1lIIl1lI1IlI11I1llIll11.lI11l1IIl1II11l11lI11();
        GC.execute(() -> this.l1IIIIl1lII1IlIIIll1(list));
        this.lII111IIl1lI1I11lIIlIl1III1I();
    }

    public boolean EventDirection(String string) {
        return this.IIlI1l11lIlI11I.EventDirection(string);
    }

    public List<String> l11llIIll11l11I1IIllIll1() {
        Object object;
        CloudManager iIl1Il1lI1lIl111lIll1lllI11ll;
        String string = System.getProperty(I1I11l1l11, "").strip();
        if (!string.isEmpty()) {
            return List.of(string);
        }
        if (!this.url.isBlank()) {
            return List.of(this.url);
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        org.zenith.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
        CloudManager iIl1Il1lI1lIl111lIll1lllI11ll2 = iIl1Il1lI1lIl111lIll1lllI11ll = iI1Il11l111II11IIl == null ? null : iI1Il11l111II11IIl.FriendPreferences();
        if (iIl1Il1lI1lIl111lIll1lllI11ll != null && !((String)(object = StoreManager.lIIl1llIlI1I11Il1I1Illll(iIl1Il1lI1lIl111lIll1lllI11ll.IllIII11lll1lIl11I()))).isEmpty()) {
            arrayList.add((String)object);
        }
        for (String string2 : NetRegionManager.I1llIIIll1Il1l1lIlII1lIIl()) {
            String string3 = StoreManager.lIIl1llIlI1I11Il1I1Illll(string2);
            if (string3.isEmpty() || arrayList.contains(string3)) continue;
            arrayList.add(string3);
        }
        return arrayList;
    }

    public void Illll1l1l1Il(String string, String string2) {
        lllI1IIllI1II1.II1Il11l111II11IIl iI1Il11l111II11IIl;
        this.IIlI1l11lIlI11I.II1Il11l111II11IIl(string, CosmeticsLoader.II1Il11l111II11IIl(iI1Il11l111II11IIl, (iI1Il11l111II11IIl = this.IIlI1l11lIlI11I.lIlIlI1l1IIl(string)) == null ? null : iI1Il11l111II11IIl.I1ll1lllIII11l1(), iI1Il11l111II11IIl != null && iI1Il11l111II11IIl.llIIl1lllllII(), CosmeticsLoader.II1Il11l111II11IIl(iI1Il11l111II11IIl), string2 == null ? "" : string2.strip()));
        ++this.I1l1IIlll11l1llIlI;
    }

    public boolean II1Il11l111II11IIl(I1II1Il1I1ll11Il1I1llI11 i1II1Il1I1ll11Il1I1llI11) {
        return i1II1Il1I1ll11Il1I1llI11 != null && this.I1lIIl1lI1IlI11I1llIll11.II1Il11l111II11IIl(i1II1Il1I1ll11Il1I1llI11);
    }

    private void l1lllII11IIIlll1I1IIII1I11() {
        if (this.llIl1II1I111IlIIlIl.size() <= 64) {
            return;
        }
        long tracers = System.nanoTime();
        Iterator<Map.Entry<String, lIl1IllIII1lI>> iterator2 = this.llIl1II1I111IlIIlIl.entrySet().iterator();
        while (this.llIl1II1I111IlIIlIl.size() > 64 && iterator2.hasNext()) {
            Map.Entry<String, lIl1IllIII1lI> entry = iterator2.next();
            String string = entry.getKey();
            if (this.IlIlI1lIllIl1l1I1IIIlllI11.contains(string) || this.l1I1IlllIlI(string, tracers)) continue;
            String string2 = entry.getValue().llllIIl1IIlIl11l1I().IIlIlIIIIlIII11lllI1IllIll1lII();
            iterator2.remove();
            this.IlIl1lll1Il11I1Illll1IIl.remove(string);
            if (this.I1Illl111l11Illl1Il111(string2)) continue;
            this.II111l1llI1l1111IlIllI1l1Il1.PlayerTickEvent(string2);
        }
    }

    private void load(String string) {
        l1I1IlllIlI l1I1IlllIlI2 = null;
        boolean bl = false;
        try {
            l1I1IlllIlI2 = this.IllI1l1l1(this.I1II11IlIl1Il1II(string));
        }
        catch (Exception exception) {
            bl = true;
            lI1lIIIl1IlIl1I.warn("\u041a\u043e\u0441\u043c\u0435\u0442\u0438\u043a\u0430: {} \u043d\u0435 \u0437\u0430\u0433\u0440\u0443\u0437\u0438\u043b\u0441\u044f: {}", (Object)string, (Object)exception.toString());
        }
        l1I1IlllIlI l1I1IlllIlI3 = l1I1IlllIlI2;
        boolean bl2 = bl;
        GC.execute(() -> this.II1Il11l111II11IIl(string, l1I1IlllIlI3, bl2));
    }

    public static CosmeticsLoader lII11I1III1lll1I11I() {
        if (__avt == 23070) {
            org.zenith.II1Il11l111II11IIl iI1Il11l111II11IIl = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI();
            return iI1Il11l111II11IIl == null ? null : iI1Il11l111II11IIl.I111IIll11l();
        }
        throw new IllegalStateException();
    }

    private boolean l1I1IlllIlI(BlockPos blockPos, double range, double d2) {
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void I1I1l1I11l(String string) {
        if (!this.ModeSetting() || string == null || string.isBlank() || this.ll1lI1l111I1ll1I1I.contains(string)) {
            return;
        }
        IllI1l1l1 illI1l1l1 = this.I1IllIIl1l111Ill1ll1l1IIl11.get(string);
        if (illI1l1l1 != null && System.currentTimeMillis() < illI1l1l1.IlI1Il1I11()) {
            return;
        }
        LinkedHashMap<String, lIl1IllIII1lI> linkedHashMap = this.llIl1II1I111IlIIlIl;
        synchronized (linkedHashMap) {
            if (this.llIl1II1I111IlIIlIl.containsKey(string)) {
                return;
            }
        }
        if (!this.I11IIll1l1I1I1Il1I1.add(string)) {
            return;
        }
        if (!this.l1IIl11lI(new II1Il11l111II11IIl(string))) {
            this.I11IIll1l1I1I1Il1I1.remove(string);
        }
    }

    public String url() {
        String string = System.getProperty(I1I11l1l11, "").strip();
        if (!string.isEmpty()) {
            return string;
        }
        if (!this.url.isBlank()) {
            return this.url;
        }
        return this.l11llIIll11l11I1IIllIll1().get(0);
    }

    public void IIll1ll1I111lI() {
        if (__avt == 23070) {
            this.l1IIl11lI(this::reload);
            return;
        }
        throw new IllegalStateException();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void II1Il11l111II11IIl(String string, l1I1IlllIlI l1I1IlllIlI2, boolean bl) {
        Object object;
        int n;
        this.I11IIll1l1I1I1Il1I1.remove(string);
        if (l1I1IlllIlI2 == null) {
            if (bl && this.Il11lIll1lIl1l1IIll(string)) {
                return;
            }
            this.ll1lI1l111I1ll1I1I.add(string);
            this.I1IllIIl1l111Ill1ll1l1IIl11.remove(string);
            return;
        }
        String string2 = l1I1IlllIlI2.llllIIl1IIlIl11l1I().IIlIlIIIIlIII11lllI1IllIll1lII();
        String[] stringArray = l1I1IlllIlI2.IllIIlIlIl1I1I111111IIlI11().III111Il11l1I1l1II11l();
        Identifier[] identifierArray = new Identifier[l1I1IlllIlI2.l1l1Il1l1lIIl1lI().length];
        for (n = 0; n < identifierArray.length; ++n) {
            object = n < stringArray.length ? stringArray[n] : "";
            identifierArray[n] = this.II111l1llI1l1111IlIllI1l1Il1.l1I1IlllIlI(CosmeticsAssets.IlIlII1l1lI1I1l1III1llllI1111(string2, (String)object), l1I1IlllIlI2.l1l1Il1l1lIIl1lI()[n]);
        }
        if (identifierArray[0] == null) {
            this.ll1lI1l111I1ll1I1I.add(string);
            this.I1IllIIl1l111Ill1ll1l1IIl11.remove(string);
            return;
        }
        for (n = 1; n < identifierArray.length; ++n) {
            if (identifierArray[n] != null) continue;
            identifierArray[n] = identifierArray[0];
        }
        this.I1IllIIl1l111Ill1ll1l1IIl11.remove(string);
        lIl1IllIII1lI lIl1IllIII1lI2 = new lIl1IllIII1lI(l1I1IlllIlI2.llllIIl1IIlIl11l1I(), l1I1IlllIlI2.IllIIlIlIl1I1I111111IIlI11(), identifierArray, l1I1IlllIlI2.ll11II111111I1I1IlIIl11111lI1(), this.IIlI1l11lIlI11I);
        object = this.llIl1II1I111IlIIlIl;
        synchronized (object) {
            this.llIl1II1I111IlIIlIl.put(string, lIl1IllIII1lI2);
            this.l1lllII11IIIlll1I1IIII1I11();
        }
    }

    private boolean l1IIl11lI(Runnable runnable) {
        try {
            this.IlllIllllII.execute(runnable);
            return true;
        }
        catch (RejectedExecutionException rejectedExecutionException) {
            return false;
        }
    }

    private void RenderState() {
        this.l1lI1IIllIIl = Collections.unmodifiableSet(new LinkedHashSet<String>(this.IlIlI1lIllIl1l1I1IIIlllI11));
        this.llI11II11lI1IllIllIIIIIlI1l1l = List.copyOf(this.IlIlI1lIllIl1l1I1IIIlllI11);
        ++this.I1l1IIlll11l1llIlI;
        for (String string : this.IlIlI1lIllIl1l1I1IIIlllI11) {
            this.I1I1l1I11l(string);
        }
        this.l1I1IlIlI11III1l111IllI11llIll();
    }

    public void l11Il1Il1IIl(String string) {
        this.url = string == null ? "" : string.strip();
        this.l1I1IlIlI11III1l111IllI11llIll();
        this.Il111IllIIlIIIIIlIIl1Il();
    }

    public void Animation(float f) {
        this.l1l11IlII = CosmeticsLoader.Ill111IlI11l(f);
        this.l1I1IlIlI11III1l111IllI11llIll();
    }

    public boolean IIl111l1IIl11I1IIII11(String string) {
        return string != null && this.I11IIll1l1I1I1Il1I1.contains(string);
    }

    public boolean PlayerInputEvent(String string) {
        return string != null && this.l1lI1IIllIIl.contains(string);
    }

    public float l1I1ll1IIl1l1() {
        return this.l1l11IlII;
    }

    public int l1IIl11l11IIl111lllI() {
        return this.I11IIll1l1I1I1Il1I1.size();
    }

    public IIIl1lIl1I1111llIlI1IIlIlI Il1l1II1lI1IIlII111() {
        return this.I1lIIl1lI1IlI11I1llIll11;
    }

    public void rename(String string, String string2) {
        lllI1IIllI1II1.II1Il11l111II11IIl iI1Il11l111II11IIl;
        this.IIlI1l11lIlI11I.II1Il11l111II11IIl(string, CosmeticsLoader.II1Il11l111II11IIl(iI1Il11l111II11IIl, (iI1Il11l111II11IIl = this.IIlI1l11lIlI11I.lIlIlI1l1IIl(string)) == null ? null : iI1Il11l111II11IIl.I1ll1lllIII11l1(), iI1Il11l111II11IIl != null && iI1Il11l111II11IIl.llIIl1lllllII(), string2 == null ? "" : string2.strip(), CosmeticsLoader.l1I1IlllIlI(iI1Il11l111II11IIl)));
        ++this.I1l1IIlll11l1llIlI;
    }

    private void l1I1IlIlI11III1l111IllI11llIll() {
        JsonObject jsonObject = this.save();
        jsonObject.addProperty("url", this.url);
        jsonObject.addProperty("secret", this.I1III1lI1l11lllIII11Il1IlIIl1I);
        jsonObject.addProperty("petScale", (Number)Float.valueOf(this.l1l11IlII));
        lllllll1II111IlII1.II1Il11l111II11IIl(this.ll1IlIl1IIIIl11l, jsonObject);
    }

    static {
        __avt = CosmeticsLoader.__aetherealVaultGate();
        lI1lIIIl1IlIl1I = LoggerFactory.getLogger((String)"Zenith/Cosmetics");
    }

    public List<String> ll1Ill11IIlIIl1Il111I1II() {
        return this.ll1l1IIlIl1Il1;
    }

    private l1I1IlllIlI IllI1l1l1(I1II1Il1I1ll11Il1I1llI11 i1II1Il1I1ll11Il1I1llI11) throws Exception {
        Object object;
        lll11lIl1IlllI11lIlI1IlIlIIIIl lll11lIl1IlllI11lIlI1IlIlIIIIl2;
        if (i1II1Il1I1ll11Il1I1llI11 == null) {
            return null;
        }
        II1IIlI11I1IlIllIIIIII111lll1I iI1IIlI11I1IlIllIIIIII111lll1I = II1IIlI11I1IlIllIIIIII111lll1I.II1Il11l111II11IIl(new ByteArrayInputStream(this.I1lIIl1lI1IlI11I1llIll11.I1lIIII1III1lIlIl1l(i1II1Il1I1ll11Il1I1llI11)));
        switch (iI1IIlI11I1IlIllIIIIII111lll1I.Il1I11IIlllIl111l11I1I11()) {
            default: {
                throw new MatchException(null, null);
            }
            case IlIIlI1l1IlII1lI1l: {
                lll11lIl1IlllI11lIlI1IlIlIIIIl lll11lIl1IlllI11lIlI1IlIlIIIIl3 = IlI11II1l1Ill1lllIl1.NbtItemFilter(iI1IIlI11I1IlIllIIIIII111lll1I.ll1lI1l111lllllI1(iI1IIlI11I1IlIllIIIIII111lll1I.lIll1llIl11()), iI1IIlI11I1IlIllIIIIII111lll1I.ll1lI1l111lllllI1(iI1IIlI11I1IlIllIIIIII111lll1I.lII1I1l1IlIIl1I()));
                break;
            }
            case IIII1Il1lIllIII11: {
                lll11lIl1IlllI11lIlI1IlIlIIIIl lll11lIl1IlllI11lIlI1IlIlIIIIl3 = lIl11I1111lIll1lIll.NbtItemFilter(iI1IIlI11I1IlIllIIIIII111lll1I.ll1lI1l111lllllI1(iI1IIlI11I1IlIllIIIIII111lll1I.lIll1llIl11()), i1II1Il1I1ll11Il1I1llI11.Color());
                break;
            }
            case II11IlllI1111Ill11II: {
                lll11lIl1IlllI11lIlI1IlIlIIIIl lll11lIl1IlllI11lIlI1IlIlIIIIl3 = llI1l111111I1lll1IIl11lllIIl1.NbtItemFilter(iI1IIlI11I1IlIllIIIIII111lll1I.ll1lI1l111lllllI1(iI1IIlI11I1IlIllIIIIII111lll1I.lIll1llIl11()), i1II1Il1I1ll11Il1I1llI11.Color());
                break;
            }
            case l1lI1l1IIIIlI11lllllll11I1l: {
                lll11lIl1IlllI11lIlI1IlIlIIIIl lll11lIl1IlllI11lIlI1IlIlIIIIl3 = lll11lIl1IlllI11lIlI1IlIlIIIIl2 = null;
            }
        }
        if (lll11lIl1IlllI11lIlI1IlIlIIIIl2 == null || lll11lIl1IlllI11lIlI1IlIlIIIIl2.Il1IIlI11IIIIIlIl1lIIIIlI1Il() == 0) {
            return null;
        }
        String[] stringArray = lll11lIl1IlllI11lIlI1IlIlIIIIl2.III111Il11l1I1l1II11l();
        byte[][] byArrayArray = new byte[Math.max(1, stringArray.length)][];
        for (int i = 0; i < byArrayArray.length; ++i) {
            object = i < stringArray.length && !stringArray[i].isBlank() ? stringArray[i] : i1II1Il1I1ll11Il1I1llI11.Color();
            byArrayArray[i] = iI1IIlI11I1IlIllIIIIII111lll1I.I1I11llII1ll11lII1ll1IllIl111((String)object);
        }
        String string = iI1IIlI11I1IlIllIIIIII111lll1I.ll1lI1l111lllllI1(iI1IIlI11I1IlIllIIIIII111lll1I.ll1lIIIIlII());
        object = string == null ? null : IIIl1llll1lIIlI1lIlII1l1lI1III.Render3DEvent(string);
        return new l1I1IlllIlI(i1II1Il1I1ll11Il1I1llI11, lll11lIl1IlllI11lIlI1IlIlIIIIl2, byArrayArray, (IIIl1llll1lIIlI1lIlII1l1lI1III)object);
    }

    public void RenderTickEvent(String string) {
        this.I1III1lI1l11lllIII11Il1IlIIl1I = string == null ? "" : string.strip();
        this.l1I1IlIlI11III1l111IllI11llIll();
    }

    public int lIl1l1l1l1IIIlIl1lI11IlI11l() {
        return this.I1l1IIlll11l1llIlI;
    }

    public String lIll1l1lllIlIlIl1I() {
        return this.I1lIIl1lI1IlI11I1llIll11.lIll1l1lllIlIlIl1I();
    }

    private static String II1Il11l111II11IIl(lllI1IIllI1II1.II1Il11l111II11IIl iI1Il11l111II11IIl) {
        return iI1Il11l111II11IIl == null || iI1Il11l111II11IIl.name() == null ? "" : iI1Il11l111II11IIl.name();
    }

    public List<Il1II11Ill1Il11l1llIl11lIIIIl> ll1I1II1Il(String string) {
        if (string == null || string.isBlank()) {
            return List.of();
        }
        String string2 = string.toLowerCase(Locale.ROOT);
        if (this.ll11ll1llIlIlIIII11l.contains(string2)) {
            return List.of();
        }
        l11Il1Il1IIl l11Il1Il1IIl2 = this.lII1lIlI11l1IIl111I1l1I1Illll.get(string2);
        return l11Il1Il1IIl2 == null ? List.of() : l11Il1Il1IIl2.llI1I11I1I1l11Il1I111I1lllIII1();
    }

    public JsonObject save() {
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        for (String string : this.IlIlI1lIllIl1l1I1IIIlllI11) {
            jsonArray.add(string);
        }
        jsonObject.add("equipped", (JsonElement)jsonArray);
        return jsonObject;
    }

    public void IlI1I11I1II111() {
        if (this.IlIlI1lIllIl1l1I1IIIlllI11.isEmpty()) {
            return;
        }
        this.IlIlI1lIllIl1l1I1IIIlllI11.clear();
        this.RenderState();
    }

    public List II1Il11l111II11IIl() {
        return null;
    }

    public List<I1II1Il1I1ll11Il1I1llI11> all() {
        return this.llllIll1l11l11I1l11l11;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public int Illlll1IlII11I1llI1111111() {
        LinkedHashMap<String, lIl1IllIII1lI> linkedHashMap = this.llIl1II1I111IlIIlIl;
        synchronized (linkedHashMap) {
            return this.llIl1II1I111IlIIlIl.size();
        }
    }

    public List<I1II1Il1I1ll11Il1I1llI11> lll1IIll1Il1lIIIIIllI11I1l1l1(String string) {
        List<I1II1Il1I1ll11Il1I1llI11> list = this.Il1IllII1I1I1l11l1ll1l1I111.get(string);
        return list == null ? List.of() : list;
    }

    public void l1I1IlllIlI(l11Il1Il1IIl l11Il1Il1IIl2) {
        this.II1Il11l111II11IIl(l11Il1Il1IIl2, false);
    }

    public void II1ll11lIl1l1I1ll1lllI1l(String string) {
        if (string != null && this.IlIlI1lIllIl1l1I1IIIlllI11.remove(string)) {
            this.RenderState();
        }
    }

    private boolean Il11lIll1lIl1l1IIll(String string) {
        int n;
        IllI1l1l1 illI1l1l1 = this.I1IllIIl1l111Ill1ll1l1IIl11.get(string);
        int n2 = n = illI1l1l1 == null ? 1 : illI1l1l1.I111lIIlI1I1IIIl() + 1;
        if (n >= 3) {
            return false;
        }
        this.I1IllIIl1l111Ill1ll1l1IIl11.put(string, new IllI1l1l1(n, System.currentTimeMillis() + 4000L * (long)n));
        return true;
    }

    public boolean l1llIlll1IIIIll11l1l11lII(String string) {
        return string != null && this.ll11ll1llIlIlIIII11l.contains(string.toLowerCase(Locale.ROOT));
    }

    private static float Ill111IlI11l(float f) {
        return Math.max(0.4f, Math.min(4.0f, f));
    }

    public l11Il1Il1IIl PreRenderTickEvent(String string) {
        return string == null ? null : this.IIII1l1IlII1I11l11l.get(string);
    }

    public IlII1lII1lIIIll I1Ill1ll1IIlIIIllIIlI() {
        return this.lll1ll11IIIll1II1l11l11IIl;
    }

    private void IllIlIll11lIlI1() {
        JsonObject jsonObject = lllllll1II111IlII1.l1IIl11lI(this.ll1IlIl1IIIIl11l);
        if (jsonObject == null) {
            return;
        }
        if (jsonObject.has("url")) {
            this.url = jsonObject.get("url").getAsString();
        }
        if (jsonObject.has("secret")) {
            this.I1III1lI1l11lllIII11Il1IlIIl1I = jsonObject.get("secret").getAsString();
        }
        if (jsonObject.has("petScale")) {
            this.l1l11IlII = CosmeticsLoader.Ill111IlI11l(jsonObject.get("petScale").getAsFloat());
        }
        if (jsonObject.has("equipped")) {
            this.load(jsonObject);
        }
    }

    public CosmeticsLoader(Path path) {
        this.lIl1IlI111 = path.resolve("cosmetics");
        this.ll1IlIl1IIIIl11l = this.lIl1IlI111.resolve(llI1lII1lllI1l);
        this.I1lIIl1lI1IlI11I1llIll11 = new IIIl1lIl1I1111llIlI1IIlIlI(this.lIl1IlI111.resolve(lll11l11111l1l1), this::l11llIIll11l11I1IIllIll1);
        this.IIlI1l11lIlI11I = new lllI1IIllI1II1(this.lIl1IlI111);
        this.lll1ll11IIIll1II1l11l11IIl = new IlII1lII1lIIIll(this.lIl1IlI111);
        AtomicInteger atomicInteger = new AtomicInteger();
        this.IlllIllllII = new ThreadPoolExecutor(2, 2, 0L, TimeUnit.MILLISECONDS, this.Il1IIl11I1Il1l1II1III1, runnable -> {
            Thread thread2 = new Thread(runnable, "Nexus-Cosmetics-" + atomicInteger.incrementAndGet());
            thread2.setDaemon(true);
            thread2.setPriority(1);
            return thread2;
        });
        this.IllIlIll11lIlI1();
    }

    public boolean ClientTickEvent(String string) {
        return string != null && this.lII1lIlI11l1IIl111I1l1I1Illll.containsKey(string.toLowerCase(Locale.ROOT));
    }

    public List<I1II1Il1I1ll11Il1I1llI11> AttackEntityEvent(String string) {
        if (string == null || string.isBlank()) {
            return this.llllIll1l11l11I1l11l11;
        }
        String string2 = string.strip().toLowerCase(Locale.ROOT);
        ArrayList<I1II1Il1I1ll11Il1I1llI11> arrayList = new ArrayList<I1II1Il1I1ll11Il1I1llI11>();
        for (I1II1Il1I1ll11Il1I1llI11 i1II1Il1I1ll11Il1I1llI11 : this.llllIll1l11l11I1l11l11) {
            if (this.IIlI1l11lIlI11I.EventDirection(i1II1Il1I1ll11Il1I1llI11.RotationManager()) || !this.IIlI1l11lIlI11I.l1lll11l1l(i1II1Il1I1ll11Il1I1llI11).toLowerCase(Locale.ROOT).contains(string2) && !i1II1Il1I1ll11Il1I1llI11.l1111IlIlIII1ll1I().toLowerCase(Locale.ROOT).contains(string2) && !CosmeticsLoader.l1I1IlllIlI(i1II1Il1I1ll11Il1I1llI11).toLowerCase(Locale.ROOT).contains(string2)) continue;
            arrayList.add(i1II1Il1I1ll11Il1I1llI11);
        }
        return List.copyOf(arrayList);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public lIl1IllIII1lI IlI11I1Il11(String string) {
        if (string == null) {
            return null;
        }
        LinkedHashMap<String, lIl1IllIII1lI> linkedHashMap = this.llIl1II1I111IlIIlIl;
        synchronized (linkedHashMap) {
            lIl1IllIII1lI lIl1IllIII1lI2 = this.llIl1II1I111IlIIlIl.get(string);
            if (lIl1IllIII1lI2 != null) {
                this.IlIl1lll1Il11I1Illll1IIl.put(string, System.nanoTime());
            }
            return lIl1IllIII1lI2;
        }
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void EventEntityHitBox(String string) {
        if (string == null) {
            return;
        }
        LinkedHashMap<String, lIl1IllIII1lI> linkedHashMap = this.llIl1II1I111IlIIlIl;
        synchronized (linkedHashMap) {
            this.llIl1II1I111IlIIlIl.remove(string);
            this.IlIl1lll1Il11I1Illll1IIl.remove(string);
        }
        this.ll1lI1l111I1ll1I1I.remove(string);
        this.I1I1l1I11l(string);
    }

    private static lllI1IIllI1II1.II1Il11l111II11IIl II1Il11l111II11IIl(lllI1IIllI1II1.II1Il11l111II11IIl iI1Il11l111II11IIl, Ill1lI1III11I111IlIIl ill1lI1III11I111IlIIl, boolean bl, String string, String string2) {
        float[] fArray;
        float[] fArray2 = iI1Il11l111II11IIl == null ? new float[3] : iI1Il11l111II11IIl.I11ll11IlIllI1II1Il11();
        float[] fArray3 = iI1Il11l111II11IIl == null ? new float[3] : iI1Il11l111II11IIl.II11lI1lIlIlI1IlllIlII();
        if (iI1Il11l111II11IIl == null) {
            float[] fArray4 = new float[3];
            fArray4[0] = 1.0f;
            fArray4[1] = 1.0f;
            fArray = fArray4;
            fArray4[2] = 1.0f;
        } else {
            fArray = iI1Il11l111II11IIl.I11llII1IlIll1lllllII1IlI();
        }
        return new lllI1IIllI1II1.II1Il11l111II11IIl(ill1lI1III11I111IlIIl, fArray2, fArray3, fArray, bl, string, string2);
    }

    public boolean ModeSetting() {
        return !this.llllIll1l11l11I1l11l11.isEmpty();
    }

    public int lIIIIIIIl1lI1() {
        int n = 0;
        for (I1II1Il1I1ll11Il1I1llI11 i1II1Il1I1ll11Il1I1llI11 : this.llllIll1l11l11I1l11l11) {
            if (!this.IIlI1l11lIlI11I.EventDirection(i1II1Il1I1ll11Il1I1llI11.RotationManager())) continue;
            this.l1IIl11lI(i1II1Il1I1ll11Il1I1llI11.RotationManager(), false);
            ++n;
        }
        if (n > 0) {
            ++this.I1l1IIlll11l1llIlI;
        }
        return n;
    }

    public int IlIlllI1I1lI1lI1() {
        return this.ll1lI1l111I1ll1I1I.size();
    }

    public List<String> llII1IlIl1l1IIl1llI11Ill() {
        return this.llI11II11lI1IllIllIIIIIlI1l1l;
    }

    private boolean l1I1IlllIlI(String string, long tracers) {
        Long l2 = this.IlIl1lll1Il11I1Illll1IIl.get(string);
        return l2 != null && tracers - l2 < 250000000L;
    }

    private void l1IIIIl1lII1IlIIIll1(List<I1II1Il1I1ll11Il1I1llI11> list) {
        if (list.isEmpty()) {
            lI1lIIIl1IlIl1I.warn("\u041a\u043e\u0441\u043c\u0435\u0442\u0438\u043a\u0430: \u043a\u0430\u0442\u0430\u043b\u043e\u0433 \u043f\u0443\u0441\u0442 \u2014 \u0443\u0437\u0435\u043b \u043d\u0435\u0434\u043e\u0441\u0442\u0443\u043f\u0435\u043d \u0438 \u043a\u0435\u0448\u0430 \u043d\u0435\u0442");
            String string2 = this.I1lIIl1lI1IlI11I1llIll11.lIll1l1lllIlIlIl1I();
            lI1lIIIl1IlIl1I.warn("\u041a\u043e\u0441\u043c\u0435\u0442\u0438\u043a\u0430: \u043a\u0430\u0442\u0430\u043b\u043e\u0433 \u043d\u0435 \u043f\u0440\u0438\u0435\u0445\u0430\u043b \u2014 " + (string2.isEmpty() ? "\u0443\u0437\u0435\u043b \u043d\u0435\u0434\u043e\u0441\u0442\u0443\u043f\u0435\u043d" : string2));
            return;
        }
        LinkedHashMap<String, List> linkedHashMap = new LinkedHashMap<String, List>();
        HashMap<String, I1II1Il1I1ll11Il1I1llI11> hashMap = new HashMap<String, I1II1Il1I1ll11Il1I1llI11>(list.size() * 2);
        int n = 0;
        for (I1II1Il1I1ll11Il1I1llI11 object2 : list) {
            if (!object2.I111llllll1ll1l1Il()) {
                ++n;
                continue;
            }
            hashMap.putIfAbsent(object2.RotationManager(), object2);
            linkedHashMap.computeIfAbsent(CosmeticsLoader.l1I1IlllIlI(object2), string -> new ArrayList()).add(object2);
        }
        if (linkedHashMap.isEmpty()) {
            lI1lIIIl1IlIl1I.warn("\u041a\u043e\u0441\u043c\u0435\u0442\u0438\u043a\u0430: \u0432 \u043a\u0430\u0442\u0430\u043b\u043e\u0433\u0435 {} \u0437\u0430\u043f\u0438\u0441\u0435\u0439, \u0438 \u043d\u0438 \u043e\u0434\u043d\u043e\u0439 \u043f\u0440\u0438\u0433\u043e\u0434\u043d\u043e\u0439", (Object)list.size());
            return;
        }
        Comparator<I1II1Il1I1ll11Il1I1llI11> comparator = Comparator.comparing(I1II1Il1I1ll11Il1I1llI11::l1111IlIlIII1ll1I, String.CASE_INSENSITIVE_ORDER).thenComparing(I1II1Il1I1ll11Il1I1llI11::RotationManager);
        ArrayList arrayList = new ArrayList(list.size());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ((List)entry.getValue()).sort(comparator);
            linkedHashMap2.put((String)entry.getKey(), List.copyOf((Collection)entry.getValue()));
            arrayList.addAll((Collection)entry.getValue());
        }
        this.ll1lI1l111I1ll1I1I.clear();
        this.I1IllIIl1l111Ill1ll1l1IIl11.clear();
        this.llllIll1l11l11I1l11l11 = List.copyOf(arrayList);
        this.llIl11llllIllIIll1lll1I1l = Map.copyOf(hashMap);
        this.Il1IllII1I1I1l11l1ll1l1I111 = Collections.unmodifiableMap(linkedHashMap2);
        this.ll1l1IIlIl1Il1 = List.copyOf(linkedHashMap2.keySet());
        lI1lIIIl1IlIl1I.info("\u041a\u043e\u0441\u043c\u0435\u0442\u0438\u043a\u0430: \u043a\u0430\u0442\u0430\u043b\u043e\u0433 {} \u044d\u043b\u0435\u043c\u0435\u043d\u0442\u043e\u0432, {} \u043a\u0430\u0442\u0435\u0433\u043e\u0440\u0438\u0439 (\u043f\u0440\u043e\u043f\u0443\u0449\u0435\u043d\u043e \u043d\u0435\u043f\u0440\u0438\u0433\u043e\u0434\u043d\u044b\u0445: {})", new Object[]{this.llllIll1l11l11I1l11l11.size(), this.ll1l1IIlIl1Il1.size(), n});
        ++this.I1l1IIlll11l1llIlI;
        for (String string2 : this.IlIlI1lIllIl1l1I1IIIlllI11) {
            this.I1I1l1I11l(string2);
        }
    }

    public void l11Il1I1IIl1lll111l1111lllIIl(String string) {
        if (this.I1II11IlIl1Il1II(string) == null) {
            return;
        }
        if (this.IlIlI1lIllIl1l1I1IIIlllI11.add(string)) {
            this.RenderState();
        }
        this.I1I1l1I11l(string);
    }

    public String Il1III11llIlIlIl1l1IlI1IIlI() {
        if (!System.getProperty(I1I11l1l11, "").strip().isEmpty()) {
            return "-Dzenith.cosmetics.url";
        }
        if (!this.url.isBlank()) {
            return llI1lII1lllI1l;
        }
        return "\u0443\u0437\u0435\u043b \u043e\u0431\u043b\u0430\u043a\u0430 Nexus";
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public long lI1l1l1Il11I1ll() {
        long tracers = this.I1lIIl1lI1IlI11I1llIll11.lI1l1l1Il11I1ll();
        this.ll1lI1l111I1ll1I1I.clear();
        this.I1IllIIl1l111Ill1ll1l1IIl11.clear();
        LinkedHashMap<String, lIl1IllIII1lI> linkedHashMap = this.llIl1II1I111IlIIlIl;
        synchronized (linkedHashMap) {
            this.llIl1II1I111IlIIlIl.clear();
            this.IlIl1lll1Il11I1Illll1IIl.clear();
        }
        this.II111l1llI1l1111IlIllI1l1Il1.releaseAll();
        this.l1IIl11lI(this::reload);
        return tracers;
    }

    private void lII111IIl1lI1I11lIIlIl1III1I() {
        byte[] byArray = this.I1lIIl1lI1IlI11I1llIll11.lll1lI1I1l1l();
        if (byArray == null) {
            return;
        }
        GC.execute(() -> {
            int n = this.IIlI1l11lIlI11I.lIll1Il1lll111l11l1I1llllI(byArray);
            if (n >= 0) {
                this.llII1lIlI1l11lIIlI11IllIlIII();
            }
        });
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void shutdown() {
        this.IlllIllllII.shutdownNow();
        this.II111l1llI1l1111IlIllI1l1Il1.releaseAll();
        LinkedHashMap<String, lIl1IllIII1lI> linkedHashMap = this.llIl1II1I111IlIIlIl;
        synchronized (linkedHashMap) {
            this.llIl1II1I111IlIIlIl.clear();
            this.IlIl1lll1Il11I1Illll1IIl.clear();
        }
    }

    public static final class IllI1l1l1
    {
        private final int IllIlIl1I1;
        private final long lI1llIlIlllIllIlIIllIll1lI11;
        private static final int __avt = 23070;

        private static int __aetherealVaultGate() {
            return 23070;
        }

        private IllI1l1l1(int n, long tracers) {
            this.IllIlIl1I1 = n;
            this.lI1llIlIlllIllIlIIllIll1lI11 = tracers;
        }

        public long IlI1Il1I11() {
            return this.lI1llIlIlllIllIlIIllIll1lI11;
        }

        public int I111lIIlI1I1IIIl() {
            return this.IllIlIl1I1;
        }
    }

    final class II1Il11l111II11IIl
    implements Runnable {
        private final String lll11ll1Ill1IllIllIllIIIll;
        private static final int __avt = 23070;

        private void ll1lI1l111lllllI1() {
            if (__avt == 23070) {
                CosmeticsLoader.this.I11IIll1l1I1I1Il1I1.remove(this.lll11ll1Ill1IllIllIllIIIll);
                return;
            }
            throw new IllegalStateException();
        }

        private II1Il11l111II11IIl(String string) {
            this.lll11ll1Ill1IllIllIllIIIll = string;
        }

        @Override
        public void run() {
            if (__avt == 23070) {
                CosmeticsLoader.this.load(this.lll11ll1Ill1IllIllIllIIIll);
                return;
            }
            throw new IllegalStateException();
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }
    }

    public static final class l1I1IlllIlI
    {
        private final I1II1Il1I1ll11Il1I1llI11 IlI1l1lIIIlllI;
        private final lll11lIl1IlllI11lIlI1IlIlIIIIl IIlI111l1llIIl111;
        private final byte[][] Il11ll1lllll1l;
        private final IIIl1llll1lIIlI1lIlII1l1lI1III IlII11l1l111ll1l1l1l1I11IIlI;
        private static final int __avt = 23070;

        private l1I1IlllIlI(I1II1Il1I1ll11Il1I1llI11 i1II1Il1I1ll11Il1I1llI11, lll11lIl1IlllI11lIlI1IlIlIIIIl lll11lIl1IlllI11lIlI1IlIlIIIIl2, byte[][] byArray, IIIl1llll1lIIlI1lIlII1l1lI1III iIIl1llll1lIIlI1lIlII1l1lI1III) {
            this.IlI1l1lIIIlllI = i1II1Il1I1ll11Il1I1llI11;
            this.IIlI111l1llIIl111 = lll11lIl1IlllI11lIlI1IlIlIIIIl2;
            this.Il11ll1lllll1l = byArray;
            this.IlII11l1l111ll1l1l1l1I11IIlI = iIIl1llll1lIIlI1lIlII1l1lI1III;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public lll11lIl1IlllI11lIlI1IlIlIIIIl IllIIlIlIl1I1I111111IIlI11() {
            return this.IIlI111l1llIIl111;
        }

        public I1II1Il1I1ll11Il1I1llI11 llllIIl1IIlIl11l1I() {
            return this.IlI1l1lIIIlllI;
        }

        public byte[][] l1l1Il1l1lIIl1lI() {
            return this.Il11ll1lllll1l;
        }

        public IIIl1llll1lIIlI1lIlII1l1lI1III ll11II111111I1I1IlIIl11111lI1() {
            return this.IlII11l1l111ll1l1l1l1I11IIlI;
        }
    }
}

