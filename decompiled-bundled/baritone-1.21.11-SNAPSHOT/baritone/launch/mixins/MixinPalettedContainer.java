// 
// Decompiled by Procyon v0.6.0
// 

package baritone.launch.mixins;

import java.lang.reflect.Field;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import org.spongepowered.asm.mixin.Unique;
import net.minecraft.class_6490;
import net.minecraft.class_2837;
import java.lang.invoke.MethodHandle;
import net.minecraft.class_2841;
import org.spongepowered.asm.mixin.Mixin;
import baritone.utils.accessor.IPalettedContainer;

@Mixin({ class_2841.class })
public abstract class MixinPalettedContainer<T> implements IPalettedContainer<T>
{
    private static final MethodHandle DATA_GETTER;
    
    @Override
    public class_2837<T> getPalette() {
        return this.data().getPalette();
    }
    
    @Override
    public class_6490 getStorage() {
        return this.data().getStorage();
    }
    
    @Unique
    private IData<T> data() {
        try {
            return (IData)MixinPalettedContainer.DATA_GETTER.invoke((class_2841)this);
        }
        catch (final Throwable t) {
            throw sneaky(t, RuntimeException.class);
        }
    }
    
    @Unique
    private static <T extends Throwable> T sneaky(final Throwable t, final Class<T> clazz) throws T {
        throw t;
    }
    
    static {
        Field f = null;
        Field[] declaredFields;
        for (int length = (declaredFields = class_2841.class.getDeclaredFields()).length, i = 0; i < length; ++i) {
            final Field field;
            if (IData.class.isAssignableFrom((field = declaredFields[i]).getType()) && (field.getModifiers() & 0x18) == 0x0 && !field.isSynthetic()) {
                if (f != null) {
                    throw new IllegalStateException("PalettedContainer has more than one Data field.");
                }
                f = field;
            }
        }
        if (f == null) {
            throw new IllegalStateException("PalettedContainer has no Data field.");
        }
        MethodHandle unreflectGetter;
        try {
            unreflectGetter = MethodHandles.lookup().unreflectGetter(f);
        }
        catch (final IllegalAccessException cause) {
            throw new IllegalStateException("PalettedContainer may not access its own field?!", cause);
        }
        DATA_GETTER = MethodHandles.explicitCastArguments(unreflectGetter, MethodType.methodType(IData.class, class_2841.class));
    }
}
