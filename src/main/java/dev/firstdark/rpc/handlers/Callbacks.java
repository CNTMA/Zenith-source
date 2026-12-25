package dev.firstdark.rpc.handlers;

import dev.firstdark.rpc.enums.ErrorCode;
import dev.firstdark.rpc.models.User;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
public class Callbacks {
   public interface Connected {
      void accept(User var1);
   }

   public interface Disconnected {
      void accept(ErrorCode var1, @Nullable String var2);
   }
}
