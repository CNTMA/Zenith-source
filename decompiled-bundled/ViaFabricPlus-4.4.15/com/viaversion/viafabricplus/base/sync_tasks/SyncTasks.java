package com.viaversion.viafabricplus.base.sync_tasks;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import net.minecraft.class_2540;
import net.minecraft.class_310;
import net.minecraft.class_9129;

public final class SyncTasks {
   private static final Map<String, Consumer<class_9129>> PENDING_EXECUTION_TASKS = new ConcurrentHashMap<>();
   public static final String PACKET_SYNC_IDENTIFIER = UUID.randomUUID() + ":" + UUID.randomUUID();

   public static void init() {
      DataCustomPayload.init();
   }

   public static String executeSyncTask(Consumer<class_9129> task) {
      String uuid = UUID.randomUUID().toString();
      PENDING_EXECUTION_TASKS.put(uuid, task);
      return uuid;
   }

   public static void handleSyncTask(class_2540 buf) {
      String uuid = buf.method_19772();
      if (PENDING_EXECUTION_TASKS.containsKey(uuid)) {
         class_310.method_1551().execute(() -> {
            Consumer<class_9129> task = PENDING_EXECUTION_TASKS.remove(uuid);
            task.accept(new class_9129(buf, class_310.method_1551().method_1562().method_29091()));
         });
      }
   }
}
