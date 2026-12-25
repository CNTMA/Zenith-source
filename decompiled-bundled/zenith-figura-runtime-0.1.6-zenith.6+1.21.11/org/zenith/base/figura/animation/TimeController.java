package org.zenith.base.figura.animation;

import net.minecraft.class_156;
import net.minecraft.class_310;
import org.zenith.base.figura.mixin.MinecraftAccessor;

public class TimeController {
   private long lastTime;
   private long time;
   private long pauseTime;

   public void init() {
      this.pauseTime = 0L;
      this.lastTime = this.time = class_156.method_658();
   }

   public void tick() {
      this.lastTime = this.time;
      this.time = class_156.method_658();
   }

   public void reset() {
      this.lastTime = this.time = this.pauseTime = 0L;
   }

   public void pause() {
      this.lastTime = this.time;
      this.pauseTime = class_156.method_658();
   }

   public void resume() {
      long diff = class_156.method_658() - this.pauseTime;
      this.lastTime += diff;
      this.time += diff;
   }

   public float getDiff() {
      return class_310.method_1551().method_1493()
         ? 0.0F
         : (float)(this.time - this.lastTime) / ((MinecraftAccessor)class_310.method_1551()).figura$getTargetMillisPerTick(50.0F) / 20.0F;
   }
}
