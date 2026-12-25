package io.netty.handler.codec.socksx.v5;

import io.netty.handler.codec.DecoderResult;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DefaultSocks5InitialRequest extends AbstractSocks5Message implements Socks5InitialRequest {
   private final List<Socks5AuthMethod> authMethods;

   public DefaultSocks5InitialRequest(Socks5AuthMethod... var1) {
      ObjectUtil.checkNotNull(var1, "authMethods");
      ArrayList var2 = new ArrayList(var1.length);

      for (Socks5AuthMethod var6 : var1) {
         if (var6 == null) {
            break;
         }

         var2.add(var6);
      }

      this.authMethods = Collections.unmodifiableList((List<? extends Socks5AuthMethod>)ObjectUtil.checkNonEmpty(var2, "list"));
   }

   public DefaultSocks5InitialRequest(Iterable<Socks5AuthMethod> var1) {
      ObjectUtil.checkNotNull(var1, "authSchemes");
      ArrayList var2 = new ArrayList();

      for (Socks5AuthMethod var4 : var1) {
         if (var4 == null) {
            break;
         }

         var2.add(var4);
      }

      this.authMethods = Collections.unmodifiableList((List<? extends Socks5AuthMethod>)ObjectUtil.checkNonEmpty(var2, "list"));
   }

   @Override
   public List<Socks5AuthMethod> authMethods() {
      return this.authMethods;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder(StringUtil.simpleClassName(this));
      DecoderResult var2 = this.decoderResult();
      if (!var2.isSuccess()) {
         var1.append("(decoderResult: ");
         var1.append(var2);
         var1.append(", authMethods: ");
      } else {
         var1.append("(authMethods: ");
      }

      var1.append(this.authMethods());
      var1.append(')');
      return var1.toString();
   }
}
