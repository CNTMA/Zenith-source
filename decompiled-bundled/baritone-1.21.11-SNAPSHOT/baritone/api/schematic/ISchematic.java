// 
// Decompiled by Procyon v0.6.0
// 

package baritone.api.schematic;

import java.util.List;
import net.minecraft.class_2350;
import net.minecraft.class_2680;

public interface ISchematic
{
    default boolean inSchematic(final int n, final int n2, final int n3, final class_2680 class_2680) {
        return n >= 0 && n < this.widthX() && n2 >= 0 && n2 < this.heightY() && n3 >= 0 && n3 < this.lengthZ();
    }
    
    default int size(final class_2350.class_2351 obj) {
        switch (obj) {
            case field_11048: {
                return this.widthX();
            }
            case field_11052: {
                return this.heightY();
            }
            case field_11051: {
                return this.lengthZ();
            }
            default: {
                throw new UnsupportedOperationException(String.valueOf(obj));
            }
        }
    }
    
    class_2680 desiredState(final int p0, final int p1, final int p2, final class_2680 p3, final List<class_2680> p4);
    
    default void reset() {
    }
    
    int widthX();
    
    int heightY();
    
    int lengthZ();
}
