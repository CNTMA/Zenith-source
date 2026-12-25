package org.apache.bcel.verifier;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

public class VerifierFactory {
   private static final Map<String, Verifier> MAP = new HashMap<>();
   private static final List<VerifierFactoryObserver> OBSVERVERS = new Vector<>();

   public static void attach(VerifierFactoryObserver var0) {
      OBSVERVERS.add(var0);
   }

   static void clear() {
      MAP.clear();
      OBSVERVERS.clear();
   }

   public static void detach(VerifierFactoryObserver var0) {
      OBSVERVERS.remove(var0);
   }

   public static Verifier getVerifier(String var0) {
      return MAP.computeIfAbsent(var0, var0x -> {
         Verifier var1 = new Verifier(var0x);
         notify(var0x);
         return var1;
      });
   }

   public static Verifier[] getVerifiers() {
      return MAP.values().toArray(Verifier.EMPTY_ARRAY);
   }

   private static void notify(String var0) {
      OBSVERVERS.forEach(var1 -> var1.update(var0));
   }

   private VerifierFactory() {
   }
}
