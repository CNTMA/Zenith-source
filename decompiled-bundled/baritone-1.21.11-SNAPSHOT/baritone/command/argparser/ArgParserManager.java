// 
// Decompiled by Procyon v0.6.0
// 

package baritone.command.argparser;

import baritone.api.command.exception.CommandInvalidTypeException;
import baritone.api.command.exception.CommandNoParserForTypeException;
import baritone.api.command.argument.ICommandArgument;
import java.util.stream.Stream;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.List;
import java.util.function.Consumer;
import java.util.Objects;
import baritone.api.command.argparser.IArgParser;
import baritone.api.command.registry.Registry;
import baritone.api.command.argparser.IArgParserManager;

public enum ArgParserManager implements IArgParserManager
{
    a;
    
    private Registry<IArgParser> a;
    
    private ArgParserManager() {
        this.a = new Registry<IArgParser>();
        final List<IArgParser<?>> a = DefaultArgParsers.a;
        final Registry<IArgParser> a2 = this.a;
        Objects.requireNonNull(a2);
        a.forEach(a2::register);
    }
    
    @Override
    public final <T> IArgParser.Stateless<T> getParserStateless(final Class<T> clazz) {
        final Stream<IArgParser> descendingStream = this.a.descendingStream();
        final Class<IArgParser.Stateless> obj = IArgParser.Stateless.class;
        Objects.requireNonNull(obj);
        final Stream<IArgParser> filter = descendingStream.filter(obj::isInstance);
        final Class<IArgParser.Stateless> obj2 = IArgParser.Stateless.class;
        Objects.requireNonNull(obj2);
        return filter.map((Function<? super IArgParser, ?>)obj2::cast).filter(stateless -> stateless.getTarget().isAssignableFrom(clazz2)).findFirst().orElse(null);
    }
    
    @Override
    public final <T, S> IArgParser.Stated<T, S> getParserStated(final Class<T> clazz, final Class<S> clazz2) {
        final Stream<IArgParser> descendingStream = this.a.descendingStream();
        final Class<IArgParser.Stated> obj = IArgParser.Stated.class;
        Objects.requireNonNull(obj);
        final Stream<IArgParser> filter = descendingStream.filter(obj::isInstance);
        final Class<IArgParser.Stated> obj2 = IArgParser.Stated.class;
        Objects.requireNonNull(obj2);
        final Stream<Object> filter2 = filter.map((Function<? super IArgParser, ?>)obj2::cast).filter(stated -> stated.getTarget().isAssignableFrom(clazz3)).filter(stated2 -> stated2.getStateType().isAssignableFrom(clazz4));
        final Class<IArgParser.Stated> obj3 = IArgParser.Stated.class;
        Objects.requireNonNull(obj3);
        return filter2.map((Function<? super Object, ?>)obj3::cast).findFirst().orElse(null);
    }
    
    @Override
    public final <T> T parseStateless(final Class<T> clazz, final ICommandArgument commandArgument) {
        final IArgParser.Stateless<T> parserStateless;
        if ((parserStateless = this.getParserStateless(clazz)) == null) {
            throw new CommandNoParserForTypeException(clazz);
        }
        try {
            return parserStateless.parseArg(commandArgument);
        }
        catch (final Exception ex) {
            throw new CommandInvalidTypeException(commandArgument, clazz.getSimpleName());
        }
    }
    
    @Override
    public final <T, S> T parseStated(final Class<T> clazz, final Class<S> clazz2, final ICommandArgument commandArgument, final S n) {
        final IArgParser.Stated<T, S> parserStated;
        if ((parserStated = this.getParserStated(clazz, clazz2)) == null) {
            throw new CommandNoParserForTypeException(clazz);
        }
        try {
            return parserStated.parseArg(commandArgument, n);
        }
        catch (final Exception ex) {
            throw new CommandInvalidTypeException(commandArgument, clazz.getSimpleName());
        }
    }
    
    @Override
    public final Registry<IArgParser> getRegistry() {
        return this.a;
    }
}
