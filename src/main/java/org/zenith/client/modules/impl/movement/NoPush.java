/*
 * Decompiled with CFR 0.152.
 */
package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import org.zenith.I1I11lIII111lIll1;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.ListSetting;
import org.zenith.Ill1I111I1l1;
import org.zenith.Module;

@ModuleInfo(name="NoPush", description="module.nopush.description", category=ModuleCategory.MOVEMENT)
public final class NoPush
extends Module {
    private final ListSetting l11l1II1l11I1I11II1Il = ListSetting.II1Il11l111II11IIl("module.noPush.ignoreSetting", "module.noPush.ignoreSetting.desc", List.of("module.noPush.ignoreSetting.water", "module.noPush.ignoreSetting.blocks", "module.noPush.ignoreSetting.entities", "module.noPush.ignoreSetting.snow", "module.noPush.ignoreSetting.berries"));
    public static final NoPush IllIIIIl1lI1111;
    private static final int __avt = 23070;

    @EventTarget
    public void II1Il11l111II11IIl(I1I11lIII111lIll1 i1I11lIII111lIll1) {
        if (__avt == 23070) {
            switch (i1I11lIII111lIll1.IlIllII1I1I1l1lI111IIlI()) {
                case I1IIlll111: {
                    i1I11lIII111lIll1.setCancelled(this.l11l1II1l11I1I11II1Il.EmoteManager(2));
                    break;
                }
                case IlII1lIIlII1lIl: {
                    i1I11lIII111lIll1.setCancelled(this.l11l1II1l11I1I11II1Il.EmoteManager(0));
                    break;
                }
                case lll1lI1Il1l1IlIl: {
                    i1I11lIII111lIll1.setCancelled(this.l11l1II1l11I1I11II1Il.EmoteManager(1));
                }
            }
            return;
        }
        throw new IllegalStateException();
    }

    public void lcin1l() {
    }

    private NoPush() {
    }

    @EventTarget
    public void II1Il11l111II11IIl(Ill1I111I1l1 ill1I111I1l1) {
        if (__avt == 23070) {
            Block block = ill1I111I1l1.IllIlIII1I1IIIIll1ll();
            if (block.equals(Blocks.POWDER_SNOW)) {
                ill1I111I1l1.setCancelled(this.l11l1II1l11I1I11II1Il.EmoteManager(3));
            } else if (block.equals(Blocks.SWEET_BERRY_BUSH)) {
                ill1I111I1l1.setCancelled(this.l11l1II1l11I1I11II1Il.EmoteManager(4));
            }
            return;
        }
        throw new IllegalStateException();
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    static {
        __avt = NoPush.__aetherealVaultGate();
        IllIIIIl1lI1111 = new NoPush();
    }
}

