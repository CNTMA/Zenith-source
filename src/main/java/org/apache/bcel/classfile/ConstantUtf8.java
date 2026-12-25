package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.Map.Entry;

public final class ConstantUtf8 extends Constant {
   private static volatile int considered;
   private static volatile int created;
   private static volatile int hits;
   private static volatile int skipped;
   private static final String SYS_PROP_CACHE_MAX_ENTRIES = "bcel.maxcached";
   private static final String SYS_PROP_CACHE_MAX_ENTRY_SIZE = "bcel.maxcached.size";
   private static final String SYS_PROP_STATISTICS = "bcel.statistics";
   private final String value;

   public static synchronized void clearCache() {
      ConstantUtf8.Cache.CACHE.clear();
   }

   static synchronized void clearStats() {
      created = 0;
      skipped = 0;
      considered = 0;
      hits = 0;
   }

   public static ConstantUtf8 getCachedInstance(String var0) {
      if (var0.length() > ConstantUtf8.Cache.MAX_ENTRY_SIZE) {
         skipped++;
         return new ConstantUtf8(var0);
      }

      considered++;
      synchronized (ConstantUtf8.class) {
         ConstantUtf8 var2 = ConstantUtf8.Cache.CACHE.get(var0);
         if (var2 != null) {
            hits++;
            return var2;
         } else {
            var2 = new ConstantUtf8(var0);
            ConstantUtf8.Cache.CACHE.put(var0, var2);
            return var2;
         }
      }
   }

   public static ConstantUtf8 getInstance(DataInput var0) throws IOException {
      return getInstance(var0.readUTF());
   }

   public static ConstantUtf8 getInstance(String var0) {
      return ConstantUtf8.Cache.isEnabled() ? getCachedInstance(var0) : new ConstantUtf8(var0);
   }

   static void printStats() {
      String var0 = "[Apache Commons BCEL]";
      System.err.printf("%s Cache hit %,d/%,d, %d skipped.%n", "[Apache Commons BCEL]", hits, considered, skipped);
      System.err.printf("%s Total of %,d ConstantUtf8 objects created.%n", "[Apache Commons BCEL]", created);
      System.err
         .printf(
            "%s Configuration: %s=%,d, %s=%,d.%n",
            "[Apache Commons BCEL]",
            "bcel.maxcached",
            ConstantUtf8.Cache.MAX_ENTRIES,
            "bcel.maxcached.size",
            ConstantUtf8.Cache.MAX_ENTRY_SIZE
         );
   }

   public ConstantUtf8(ConstantUtf8 var1) {
      this(var1.getBytes());
   }

   ConstantUtf8(DataInput var1) throws IOException {
      super((byte)1);
      this.value = var1.readUTF();
      created++;
   }

   public ConstantUtf8(String var1) {
      super((byte)1);
      this.value = Objects.requireNonNull(var1, "value");
      created++;
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitConstantUtf8(this);
   }

   @Override
   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(super.getTag());
      var1.writeUTF(this.value);
   }

   public String getBytes() {
      return this.value;
   }

   @java.lang.Deprecated
   public void setBytes(String var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public String toString() {
      return super.toString() + "(\"" + Utility.replace(this.value, "\n", "\\n") + "\")";
   }

   static {
      if (ConstantUtf8.Cache.BCEL_STATISTICS) {
         Runtime.getRuntime().addShutdownHook(new Thread(ConstantUtf8::printStats));
      }
   }

   private static class Cache {
      private static final boolean BCEL_STATISTICS = Boolean.getBoolean("bcel.statistics");
      private static final int MAX_ENTRIES = Integer.getInteger("bcel.maxcached", 0);
      private static final int INITIAL_CAPACITY = (int)(MAX_ENTRIES / 0.75);
      private static final HashMap<String, ConstantUtf8> CACHE = new LinkedHashMap<String, ConstantUtf8>(INITIAL_CAPACITY, 0.75F, true) {
         private static final long serialVersionUID = -8506975356158971766L;

         @Override
         protected boolean removeEldestEntry(Entry<String, ConstantUtf8> var1) {
            return this.size() > ConstantUtf8.Cache.MAX_ENTRIES;
         }
      };
      private static final int MAX_ENTRY_SIZE = Integer.getInteger("bcel.maxcached.size", 200);

      static boolean isEnabled() {
         return MAX_ENTRIES > 0 && MAX_ENTRY_SIZE > 0;
      }
   }
}
