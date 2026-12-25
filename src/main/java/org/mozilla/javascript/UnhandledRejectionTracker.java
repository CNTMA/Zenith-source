package org.mozilla.javascript;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

public class UnhandledRejectionTracker {
   private boolean enabled = false;
   private static final IdentityHashMap<NativePromise, NativePromise> unhandled = new IdentityHashMap<>(0);

   public void process(Consumer<Object> var1) {
      Iterator var2 = unhandled.values().iterator();

      while (var2.hasNext()) {
         try {
            var1.accept(((NativePromise)var2.next()).getResult());
         } finally {
            var2.remove();
         }
      }
   }

   public List<Object> enumerate() {
      ArrayList var1 = new ArrayList();

      for (NativePromise var3 : unhandled.values()) {
         var1.add(var3.getResult());
      }

      return var1;
   }

   void enable(boolean var1) {
      this.enabled = var1;
   }

   void promiseRejected(NativePromise var1) {
      if (this.enabled) {
         unhandled.put(var1, var1);
      }
   }

   void promiseHandled(NativePromise var1) {
      if (this.enabled) {
         unhandled.remove(var1);
      }
   }
}
