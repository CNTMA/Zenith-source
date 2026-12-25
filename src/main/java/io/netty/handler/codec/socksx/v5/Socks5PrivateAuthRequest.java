package io.netty.handler.codec.socksx.v5;

public interface Socks5PrivateAuthRequest extends Socks5Message {
   byte[] privateToken();
}
