// 
// Decompiled by Procyon v0.6.0
// 

package baritone.utils.schematic;

import java.util.Collection;
import java.util.function.Function;
import java.util.List;
import java.util.Optional;
import java.io.File;
import java.util.stream.Stream;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.Arrays;
import baritone.utils.schematic.format.DefaultSchematicFormats;
import baritone.api.schematic.format.ISchematicFormat;
import baritone.api.command.registry.Registry;
import baritone.api.schematic.ISchematicSystem;

public enum SchematicSystem implements ISchematicSystem
{
    a;
    
    private final Registry<ISchematicFormat> a;
    
    private SchematicSystem() {
        this.a = new Registry<ISchematicFormat>();
        final Stream<DefaultSchematicFormats> stream = Arrays.stream(DefaultSchematicFormats.values());
        final Registry<ISchematicFormat> a = this.a;
        Objects.requireNonNull(a);
        stream.forEach(a::register);
    }
    
    @Override
    public final Registry<ISchematicFormat> getRegistry() {
        return this.a;
    }
    
    @Override
    public final Optional<ISchematicFormat> getByFile(final File file) {
        return this.a.stream().filter(schematicFormat -> schematicFormat.isFileType(file2)).findFirst();
    }
    
    @Override
    public final List<String> getFileExtensions() {
        return this.a.stream().map((Function<? super ISchematicFormat, ?>)ISchematicFormat::getFileExtensions).flatMap((Function<? super Object, ? extends Stream<? extends String>>)Collection::stream).toList();
    }
}
