package com.viaversion.vialoader.util;

import com.viaversion.viaversion.api.platform.PlatformTask;
import com.viaversion.viaversion.api.scheduler.Task;

public final class VLTask implements PlatformTask<Task> {
   private final Task task;

   public VLTask(Task var1) {
      this.task = var1;
   }

   public void cancel() {
      this.task.cancel();
   }
}
