package io.netty.handler.codec.socksx.v5;

public interface Socks5PrivateAuthResponse extends Socks5Message {
   Socks5PrivateAuthStatus status();
}
