// 
// Decompiled by Procyon v0.6.0
// 

package baritone.api.utils;

import java.io.BufferedReader;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.lang.reflect.ParameterizedType;
import net.minecraft.class_2470;
import net.minecraft.class_2415;
import java.awt.Color;
import net.minecraft.class_2382;
import net.minecraft.class_2248;
import net.minecraft.class_6880;
import net.minecraft.class_2960;
import net.minecraft.class_7923;
import net.minecraft.class_1792;
import java.util.stream.Stream;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.function.Function;
import baritone.api.BaritoneAPI;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_310;
import java.util.Iterator;
import java.io.BufferedWriter;
import java.nio.file.OpenOption;
import java.util.regex.Matcher;
import java.nio.file.NoSuchFileException;
import baritone.api.Settings;
import java.nio.file.Files;
import java.util.function.Consumer;
import java.nio.file.Path;
import java.util.regex.Pattern;

public class SettingsUtil
{
    public static final String SETTINGS_DEFAULT_NAME = "settings.txt";
    private static final Pattern SETTING_PATTERN;
    
    private static boolean isComment(final String s) {
        return s.startsWith("#") || s.startsWith("//");
    }
    
    private static void forEachLine(Path bufferedReader, final Consumer<String> consumer) {
        bufferedReader = (Path)Files.newBufferedReader(bufferedReader);
        try {
            String line;
            while ((line = ((BufferedReader)bufferedReader).readLine()) != null) {
                if (!line.isEmpty() && !isComment(line)) {
                    consumer.accept(line);
                }
            }
            if (bufferedReader != null) {
                ((BufferedReader)bufferedReader).close();
            }
        }
        catch (final Throwable t) {
            if (bufferedReader != null) {
                try {
                    ((BufferedReader)bufferedReader).close();
                }
                catch (final Throwable exception) {
                    t.addSuppressed(exception);
                }
            }
            throw t;
        }
    }
    
    public static void readAndApply(final Settings settings, final String s) {
        try {
            forEachLine(settingsByName(s), input -> {
                SettingsUtil.SETTING_PATTERN.matcher(input);
                final Object o;
                if (!((Matcher)o).matches()) {
                    Helper.HELPER.logDirect("Invalid syntax in setting file: " + input);
                }
                else {
                    final Matcher matcher;
                    matcher.group("setting").toLowerCase();
                    matcher.group("value");
                    String anObject = null;
                    if ("allowjumpat256".equals(anObject)) {
                        anObject = "allowjumpatbuildlimit";
                    }
                    try {
                        final String s2;
                        parseAndApply(settings2, anObject, s2);
                    }
                    catch (final Exception ex3) {
                        Helper.HELPER.logDirect("Unable to parse line " + input);
                        ex3.printStackTrace();
                    }
                }
            });
        }
        catch (final NoSuchFileException ex) {
            Helper.HELPER.logDirect("Baritone settings file not found, resetting.");
        }
        catch (final Exception ex2) {
            Helper.HELPER.logDirect("Exception while reading Baritone settings, some settings may be reset to default values!");
            ex2.printStackTrace();
        }
    }
    
    public static synchronized void save(final Settings t) {
        try {
            final BufferedWriter bufferedWriter = Files.newBufferedWriter(settingsByName("settings.txt"), new OpenOption[0]);
            try {
                final Iterator<Settings.Setting> iterator = (Iterator<Settings.Setting>)modifiedSettings((Settings)t).iterator();
                while (iterator.hasNext()) {
                    bufferedWriter.write(settingToString(iterator.next()));
                }
                if (bufferedWriter != null) {
                    bufferedWriter.close();
                }
            }
            catch (final Throwable t) {
                if (bufferedWriter != null) {
                    try {
                        bufferedWriter.close();
                    }
                    catch (final Throwable exception) {
                        t.addSuppressed(exception);
                    }
                }
                throw t;
            }
        }
        catch (final Exception ex) {
            Helper.HELPER.logDirect("Exception thrown while saving Baritone settings!");
            ex.printStackTrace();
        }
    }
    
    private static Path settingsByName(final String other) {
        return class_310.method_1551().field_1697.toPath().resolve("baritone").resolve(other);
    }
    
    public static List<Settings.Setting> modifiedSettings(final Settings settings) {
        final ArrayList list = new ArrayList();
        final Iterator<Settings.Setting<?>> iterator = settings.allSettings.iterator();
        while (iterator.hasNext()) {
            final Settings.Setting setting;
            if ((setting = iterator.next()).value == null) {
                System.out.println("NULL SETTING?" + setting.getName());
            }
            else {
                if (setting.isJavaOnly() || setting.value == setting.defaultValue) {
                    continue;
                }
                list.add(setting);
            }
        }
        return list;
    }
    
    public static String settingTypeToString(final Settings.Setting setting) {
        return setting.getType().getTypeName().replaceAll("(?:\\w+\\.)+(\\w+)", "$1");
    }
    
    public static <T> String settingValueToString(final Settings.Setting<T> setting, final T t) {
        final Parser parser;
        if ((parser = Parser.getParser(setting.getType())) == null) {
            throw new IllegalStateException("Missing " + String.valueOf(setting.getValueClass()) + " " + setting.getName());
        }
        return parser.toString(setting.getType(), t);
    }
    
    public static String settingValueToString(final Settings.Setting setting) {
        return settingValueToString(setting, setting.value);
    }
    
    public static String settingDefaultToString(final Settings.Setting setting) {
        return settingValueToString(setting, setting.defaultValue);
    }
    
    public static String maybeCensor(final int i) {
        if (BaritoneAPI.getSettings().censorCoordinates.value) {
            return "<censored>";
        }
        return Integer.toString(i);
    }
    
    public static String settingToString(final Settings.Setting setting) {
        if (setting.isJavaOnly()) {
            return setting.getName();
        }
        return setting.getName() + " " + settingValueToString(setting);
    }
    
    @Deprecated
    public static boolean javaOnlySetting(final Settings.Setting setting) {
        return setting.isJavaOnly();
    }
    
    public static void parseAndApply(final Settings settings, final String s, final String s2) {
        final Settings.Setting setting;
        if ((setting = settings.byLowerName.get(s)) == null) {
            throw new IllegalStateException("No setting by that name");
        }
        final Class valueClass = setting.getValueClass();
        final Parser parser;
        final Object parse = (parser = Parser.getParser(setting.getType())).parse(setting.getType(), s2);
        if (!valueClass.isInstance(parse)) {
            throw new IllegalStateException(String.valueOf(parser) + " parser returned incorrect type, expected " + String.valueOf(valueClass) + " got " + String.valueOf(parse) + " which is " + String.valueOf(parse.getClass()));
        }
        setting.value = (T)parse;
    }
    
    static {
        SETTING_PATTERN = Pattern.compile("^(?<setting>[^ ]+) +(?<value>.+)");
    }
    
    private enum Parser implements ISettingParser permits SettingsUtil$Parser$1, SettingsUtil$Parser$2
    {
        DOUBLE((Class<T>)Double.class, (Function<String, T>)Double::parseDouble), 
        BOOLEAN((Class<T>)Boolean.class, (Function<String, T>)Boolean::parseBoolean), 
        INTEGER((Class<T>)Integer.class, (Function<String, T>)Integer::parseInt), 
        FLOAT((Class<T>)Float.class, (Function<String, T>)Float::parseFloat), 
        LONG((Class<T>)Long.class, (Function<String, T>)Long::parseLong), 
        STRING((Class<T>)String.class, (Function<String, T>)String::new), 
        MIRROR((Class<T>)class_2415.class, (Function<String, T>)class_2415::valueOf, Enum::name), 
        ROTATION((Class<T>)class_2470.class, (Function<String, T>)class_2470::valueOf, Enum::name), 
        COLOR((Class<T>)Color.class, s -> new Color(Integer.parseInt(s.split(",")[0]), Integer.parseInt(s.split(",")[1]), Integer.parseInt(s.split(",")[2])), color -> color.getRed() + "," + color.getGreen() + "," + color.getBlue()), 
        VEC3I((Class<T>)class_2382.class, s3 -> new class_2382(Integer.parseInt(s3.split(",")[0]), Integer.parseInt(s3.split(",")[1]), Integer.parseInt(s3.split(",")[2])), class_2382 -> class_2382.method_10263() + "," + class_2382.method_10264() + "," + class_2382.method_10260()), 
        BLOCK((Class<T>)class_2248.class, s5 -> BlockUtils.stringToBlockRequired(s5.trim()), (Function<T, String>)BlockUtils::blockToString), 
        ITEM((Class<T>)class_1792.class, s7 -> class_7923.field_41178.method_10223(class_2960.method_60654(s7.trim())).map(class_6880.class_6883::comp_349).orElse(null), class_2383 -> class_7923.field_41178.method_10221((Object)class_2383).toString()), 
        LIST {
            @Override
            public final Object parse(Type type, final String s) {
                type = ((ParameterizedType)type).getActualTypeArguments()[0];
                return Stream.of(s.split(",")).map(s2 -> {
                    final Type type3;
                    Parser.getParser(type3);
                    return parser.parse(type2, s2);
                }).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList());
            }
            
            @Override
            public final String toString(Type type, final Object o) {
                type = ((ParameterizedType)type).getActualTypeArguments()[0];
                return (String)((List)o).stream().map(o3 -> {
                    final Type type3;
                    Parser.getParser(type3);
                    return parser.toString(type2, o3);
                }).collect(Collectors.joining(","));
            }
            
            @Override
            public final boolean accepts(final Type type) {
                return List.class.isAssignableFrom(TypeUtils.resolveBaseClass(type));
            }
        }, 
        MAPPING {
            @Override
            public final Object parse(Type type5, final String s) {
                final Type type4 = ((ParameterizedType)type5).getActualTypeArguments()[0];
                type5 = ((ParameterizedType)type5).getActualTypeArguments()[1];
                return Stream.of(s.split(",(?=[^,]*->)")).map(s2 -> s2.split("->")).collect(Collectors.toMap(array -> {
                    final Type type4;
                    Parser.getParser(type4);
                    return parser.parse(type3, array[0]);
                }, array2 -> {
                    Parser.getParser(type5);
                    return parser2.parse(type6, array2[1]);
                }));
            }
            
            @Override
            public final String toString(Type type3, final Object o) {
                final Type type6 = ((ParameterizedType)type3).getActualTypeArguments()[0];
                type3 = ((ParameterizedType)type3).getActualTypeArguments()[1];
                return (String)((Map)o).entrySet().stream().map(entry -> {
                    final Type type6;
                    Parser.getParser(type6);
                    Parser.getParser(type3);
                    return parser.toString(type4, entry.getKey()) + "->" + parser2.toString(type5, entry.getValue());
                }).collect(Collectors.joining(","));
            }
            
            @Override
            public final boolean accepts(final Type type) {
                return Map.class.isAssignableFrom(TypeUtils.resolveBaseClass(type));
            }
        };
        
        private final Class<?> cla$$;
        private final Function<String, Object> parser;
        private final Function<Object, String> toString;
        
        Parser() {
            this.cla$$ = null;
            this.parser = null;
            this.toString = null;
        }
        
        private <T> Parser(final Class<T> clazz, final Function<String, T> function) {
            this(clazz, function, Object::toString);
        }
        
        private <T> Parser(final Class<T> cla$$, final Function<String, T> obj, final Function<T, String> function) {
            this.cla$$ = cla$$;
            Objects.requireNonNull(obj);
            this.parser = obj::apply;
            this.toString = (o2 -> function2.apply(o2));
        }
        
        @Override
        public Object parse(final Type type, final String s) {
            final Object apply;
            Objects.requireNonNull(apply = this.parser.apply(s));
            return apply;
        }
        
        @Override
        public String toString(final Type type, final Object o) {
            return this.toString.apply(o);
        }
        
        @Override
        public boolean accepts(final Type type) {
            return type instanceof Class && this.cla$$.isAssignableFrom((Class<?>)type);
        }
        
        public static Parser getParser(final Type type) {
            return Stream.of(values()).filter(parser -> parser.accepts(type2)).findFirst().orElse(null);
        }
    }
    
    private interface ISettingParser<T>
    {
        T parse(final Type p0, final String p1);
        
        String toString(final Type p0, final T p1);
        
        boolean accepts(final Type p0);
    }
}
