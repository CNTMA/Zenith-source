// 
// Decompiled by Procyon v0.6.0
// 

package baritone.command.argparser;

import java.util.Locale;
import baritone.api.command.argument.ICommandArgument;
import java.util.Arrays;
import baritone.api.command.argparser.IArgParser;
import java.util.List;

public class DefaultArgParsers
{
    public static final List<IArgParser<?>> a;
    
    static {
        a = Arrays.asList(IntArgumentParser.a, LongArgumentParser.a, FloatArgumentParser.a, DoubleArgumentParser.a, BooleanArgumentParser.a);
    }
    
    public enum IntArgumentParser implements IArgParser.Stateless<Integer>
    {
        a;
        
        @Override
        public final Class<Integer> getTarget() {
            return Integer.class;
        }
    }
    
    public enum LongArgumentParser implements IArgParser.Stateless<Long>
    {
        a;
        
        @Override
        public final Class<Long> getTarget() {
            return Long.class;
        }
    }
    
    public enum FloatArgumentParser implements IArgParser.Stateless<Float>
    {
        a;
        
        @Override
        public final Class<Float> getTarget() {
            return Float.class;
        }
    }
    
    public enum DoubleArgumentParser implements IArgParser.Stateless<Double>
    {
        a;
        
        @Override
        public final Class<Double> getTarget() {
            return Double.class;
        }
    }
    
    public static class BooleanArgumentParser implements IArgParser.Stateless<Boolean>
    {
        public static final BooleanArgumentParser a;
        private static List<String> a;
        private static List<String> b;
        
        @Override
        public Class<Boolean> getTarget() {
            return Boolean.class;
        }
        
        static {
            a = new BooleanArgumentParser();
            BooleanArgumentParser.a = Arrays.asList("1", "true", "yes", "t", "y", "on", "enable");
            BooleanArgumentParser.b = Arrays.asList("0", "false", "no", "f", "n", "off", "disable");
        }
    }
}
