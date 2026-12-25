package org.zenith;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import io.netty.buffer.Unpooled;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.network.PacketByteBuf;
import org.zenith.client.screens.nlgui.MenuGlyph;

public final class I111IIll11l {
   public static final int JumpCircleRenderer = 5;
   public static final int lIII1Il1l1I1l1111l1IllIl = 1;
   public static final int lI1II1lII1IlIIIlll1Ill1 = 2;
   public static final int IllIIlIIl11111Il1I1l1I11l1 = 3;
   public static final int lll1llIl1lIIl11111l111lI1l1l = 4;
   public static final int llIlII11IIll = 5;
   public static final int ll1II1111l11l1IlI = 6;
   public static final int RenderManager = 16;
   public static final int l1IllIl1l1llIlI11I11Il1l1l1lI1 = 17;
   public static final int l11II1lIlIIIlll11lIII = 18;
   public static final int lIl1llIlIlllIl111 = 19;
   public static final int IlI1I11lIlll1111Il = 20;
   public static final int l1IllI1lII1111II1III1lllII = 32;
   public static final int III1Illl11III1II11IlIll1III = 33;
   public static final int I111llllll1ll1l1Il = 34;
   public static final int lI1IlI1I1I11I11ll1II1 = 35;
   public static final int l1l1lIIlI1l11 = 36;
   public static final int I1llIl11Il = 128;
   public static final int Il11Il111I11lIl1I1I = 129;
   public static final int IIlI1l1IllIIII1I1ll1l1l = 130;
   public static final int TextBox = 131;
   public static final int IIlIlIIIIlIII11lllI1IllIll1lII = 132;
   public static final int Color = 133;
   public static final int l1lII1IIl1lllll1II11l11IIl = 134;
   public static final int Il11II1l1111lIIlllI1I1llII = 135;
   public static final int lI11l1I1l11 = 136;
   public static final int I1Il1lIIlIll1I111IlII = 128;
   public static final int IIll1ll1I111lI = 0;
   public static final int lII11I1III1lll1I11I = 1;
   public static final int IllIl1l1llll1lll1I1 = 2;
   public static final int ll1Ill11IIlIIl1Il111I1II = 0;
   public static final int Il111IllIIlIIIIIlIIl1Il = 1;
   public static final int Il1l1II1lI1IIlII111 = 0;
   public static final int IlI111l1l1IlllIIl111I1Il1IIl = 1;
   public static final int I1Ill1ll1IIlIIIllIIlI = 0;
   public static final int lIIIIIIIl1lI1 = 1;
   public static final int lI1l1l1Il11I1ll = 1;
   public static final int Illlll1IlII11I1llI1111111 = 2;
   public static final int l1IIl11l11IIl111lllI = 3;
   public static final int IlIlllI1I1lI1lI1 = 4;
   public static final int l1l1IIlI11l11I1l1l = 5;
   public static final int llII1IlIl1l1IIl1llI11Ill = 6;
   public static final int lIl1l1l1l1IIIlIl1lI11IlI11l = 32;
   public static final int IlI1I11I1II111 = 16;
   public static final int RenderState = 200;
   public static final int l11llIIll11l11I1IIllIll1 = 64;
   public static final int Il1III11llIlIlIl1l1IlI1IIlI = 96;
   public static final int IllIlIll11lIlI1 = 40;
   public static final int l1I1IlIlI11III1l111IllI11llIll = 12;
   public static final int l1I1ll1IIl1l1 = 63;
   public static final int lII111IIl1lI1I11lIIlIl1III1I = 36;
   public static final int llII1lIlI1l11lIIlI11IllIlIII = 256;
   public static final int l1lllII11IIIlll1I1IIII1I11 = 32;
   public static final int llllIIl1IIlIl11l1I = 32;
   public static final int IllIIlIlIl1I1I111111IIlI11 = 48;
   public static final int l1l1Il1l1lIIl1lI = 32;
   public static final int ll11II111111I1I1IlIIl11111lI1 = 2048;
   public static final int I111lIIlI1I1IIIl = 1;
   public static final int IlI1Il1I11 = 2;
   public static final int II1I1Il1II1llIIIlIl11lll = 4;
   public static final int III1l1lIl1lI1Il11l1 = 37;
   public static final int IIIlI1lI11l1111IlIl11 = 8192;
   public static final int WeatherRenderer = 4;
   public static final int WeatherPresets = 8;
   public static final int lIl111lll1llIlI = 16;
   public static final int l11lIIlIIllIllIl = 1;
   public static final int IIIIII11l1IIl1l11lI1l1ll = 2;
   public static final int I11Il11Il11Il1ll1ll1 = 3;
   public static final int lI1I1lIl1llIIIII = 4;
   public static final int lllIl1Ill1lll1llllIlII = 5;
   public static final int ll1I11lIl1lI1lll1 = 6;
   public static final int IlI1IlI1lIIlll1 = 7;
   public static final int I11ll11IlIllI1II1Il11 = 8;
   public static final int II11lI1lIlIlI1IlllIlII = 9;
   public static final int I11llII1IlIll1lllllII1IlI = 10;
   public static final int llIIl1lllllII = 11;
   public static final int IlI1IllI111lllllIIlllIll = 12;
   public static final int l1l11Il1l11IlllIIllI = 13;
   public static final int I1llllIIIIllIl = 14;
   public static final int lI11l1IIl1II11l11lI11 = 15;
   public static final int lll1lI1I1l1l = 16;
   public static final int l1lIII1l1I = 17;
   public static final int lII1lllIlllIllII = 18;
   public static final int lI1I11Ill1l = 19;
   public static final int ll1l1I1ll111lll1l = 20;
   public static final int l1l11l1llIIllIIII1lIl = 21;
   public static final int ll1l1l1I1I = 22;
   public static final int llIllIlIIIlIl1I1l1l = 23;
   public static final int l1111IIIII1l = 24;
   public static final int WProf = 40;
   public static final int lIl1lllI1IlIl11lI1llllIll = 41;
   public static final int l1I11Il1lllI = 42;
   public static final int lI1Il11I1l1III11IIlI1lI1II11I = 43;
   public static final int llIII1ll1IlllllIlI = 44;
   public static final int II1IIll1IlI1llII1lIlI1I1 = 45;
   public static final int IIIlI1I1111l1I1IIll = 46;
   public static final int IllI1lIlllll11I11l = 47;
   public static final int III111Il11l1I1l1II11l = 48;
   public static final int Il1IIlI11IIIIIlIl1lIIIIlI1Il = 49;
   public static final int Illl1IIIIlIIIll1lllIlI = 50;
   public static final int l11l1lII = 51;
   public static final int l1l1lI111l1II1Illl111l1l1ll1l = 1;
   public static final int l1ll1I1lll11l1llIlIlIIIlI11I = 2;
   public static final int llI1lll1lIllII11I1111Illl = 1;
   public static final int llIl1II1l1ll11 = 2;
   public static final int lII111I11I1Il111l = 400;
   private static final int __avt = 23070;

   public static I111IIll11l.IIIlll111l111 I1l11IIlIIIll1l1lI1II(PacketByteBuf var0) {
      return new I111IIll11l.IIIlll111l111(var0.readVarLong(), var0.readString(64), var0.readString(64));
   }

   public static I111IIll11l.lIIIlI1III1 IllI1l1l1(PacketByteBuf var0) {
      long var1 = var0.readVarLong();
      short var3 = var0.readUnsignedByte();
      short var4 = var0.readUnsignedByte();
      int var5 = var0.readUnsignedShort();
      int var6 = var0.readableBytes();
      if (var6 > 400) {
         throw new IllegalStateException("голос: " + var6 + " байт");
      }

      byte[] var7 = new byte[var6];
      var0.readBytes(var7);
      return new I111IIll11l.lIIIlI1III1(var1, var3, var4, var5, var7);
   }

   public static I111IIll11l.l11II1IIl1IIlIll1IIl IIIlll111l111(PacketByteBuf var0) {
      return new I111IIll11l.l11II1IIl1IIlIll1IIl(
         var0.readVarLong(),
         var0.readString(32),
         var0.readString(64),
         var0.readString(64),
         var0.readDouble(),
         var0.readDouble(),
         var0.readDouble(),
         var0.readString(32),
         var0.readInt(),
         var0.readString(36)
      );
   }

   public static ByteBuffer MojangApi(String var0, String var1) {
      PacketByteBuf var2 = II1Il11l111II11IIl(16, 128);
      var2.writeString(IllI1l1l1(var0, 64), 64);
      var2.writeString(IllI1l1l1(var1, 64), 64);
      return lI1IlIl1I11II111l11l(var2);
   }

   public static List II1Il11l111II11IIl(PacketByteBuf var0) {
      return null;
   }

   public static I111IIll11l.IIl1IlII1III1IIl1IIl l1lll11l1l(PacketByteBuf var0) {
      return new I111IIll11l.IIl1IlII1III1IIl1IIl(var0.readVarLong(), var0.readUnsignedByte());
   }

   public static ByteBuffer l1I1IlllIlI(int var0, int var1, int var2, byte[] var3, int var4) {
      ByteBuffer var5 = ByteBuffer.allocate(5 + var4);
      var5.put((byte)35);
      var5.put((byte)var0);
      var5.put((byte)Math.max(0, Math.min(255, var1)));
      var5.putShort((short)var2);
      var5.put(var3, 0, var4);
      return var5.flip();
   }

   public static long MojangApi(PacketByteBuf var0) {
      return var0.readVarLong();
   }

   public static I111IIll11l.II1Il11l111II11IIl II1Il11l111II11IIl_R1(PacketByteBuf var0) {
      return new I111IIll11l.II1Il11l111II11IIl(var0.readVarInt(), var0.readString(64), var0.readBoolean());
   }

   public static I111IIll11l.lIll1Il1lll111l11l1I1llllI lIIl11l111lIIl1ll(PacketByteBuf var0) {
      int var1 = var0.readVarInt();
      long var2 = var0.readVarLong();
      String var4 = var0.readString(32);
      String var5 = var0.readString(1048576);
      JsonElement var6 = JsonParser.parseString(var5.isEmpty() ? "{}" : var5);
      return new I111IIll11l.lIll1Il1lll111l11l1I1llllI(var1, var2, var4, var6.isJsonObject() ? var6.getAsJsonObject() : new JsonObject());
   }

   public static ByteBuffer l1I1IlllIlI(Collection<String> var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      ArrayList var1 = new ArrayList(Math.min(var0.size(), 200));

      for (String var3 : var0) {
         if (var1.size() >= 200) {
            break;
         }

         if (var3 != null && !var3.isEmpty() && var3.length() <= 32) {
            var1.add(var3);
         }
      }

      int var6 = var1.size();
      PacketByteBuf var7 = II1Il11l111II11IIl(2, 16 + var6 * 20);
      var7.writeVarInt(var6);

      for (String var5 : var1) {
         var7.writeString(var5, 32);
      }

      return lI1IlIl1I11II111l11l(var7);
   }

   public static I111IIll11l.I1l11IIlIIIll1l1lI1II I1I1lI111lII1(PacketByteBuf var0) {
      return new I111IIll11l.I1l11IIlIIIll1l1lI1II(
         var0.readVarLong(), var0.readDouble(), var0.readDouble(), var0.readDouble(), var0.readFloat(), var0.readFloat()
      );
   }

   public static ByteBuffer MojangApi(List<I111IIll11l.Animation> var0) {
      PacketByteBuf var1 = II1Il11l111II11IIl(19, 16 + var0.size() * 24);
      var1.writeVarInt(var0.size());

      for (I111IIll11l.Animation var3 : var0) {
         var1.writeString(var3.RotationManager().length() > 96 ? "" : var3.RotationManager(), 96);
         var1.writeByte(var3.count());
         var1.writeVarInt(var3.IlI1111II1l1lI());
      }

      return lI1IlIl1I11II111l11l(var1);
   }

   public static ByteBuffer IllI1l1l1(int var0, String var1) {
      PacketByteBuf var2 = II1Il11l111II11IIl(3, 32);
      var2.writeByte(var0);
      var2.writeString(var1, 32);
      return lI1IlIl1I11II111l11l(var2);
   }

   public static I111IIll11l.Ill111IlI11l I1lIIII1III1lIlIl1l(PacketByteBuf var0) {
      return new I111IIll11l.Ill111IlI11l(var0.readVarLong(), var0.readString(32), var0.readString(16));
   }

   public static ByteBuffer l1I1IlllIlI(float var0, float var1, float var2, int var3) {
      PacketByteBuf var4 = II1Il11l111II11IIl(18, 16);
      var4.writeFloat(var0);
      var4.writeFloat(var1);
      var4.writeFloat(var2);
      var4.writeByte(var3);
      return lI1IlIl1I11II111l11l(var4);
   }

   public static I111IIll11l.l1lll11l1l IIl1IlII1III1IIl1IIl(PacketByteBuf var0) {
      long var1 = var0.readVarLong();
      String var3 = var0.readString(16);
      int var4 = var0.readVarInt();
      if (var4 >= 0 && var4 <= 12) {
         I111IIll11l.IllI1l1l1[] var5 = new I111IIll11l.IllI1l1l1[var4];

         for (int var6 = 0; var6 < var4; var6++) {
            var5[var6] = new I111IIll11l.IllI1l1l1(var0.readString(40), var0.readVarInt(), var0.readInt());
         }

         return new I111IIll11l.l1lll11l1l(var1, var3, List.of(var5));
      } else {
         throw new IllegalStateException("косметика: " + var4 + " слотов");
      }
   }

   public static ByteBuffer CosmeticsConfig(String var0) {
      PacketByteBuf var1 = II1Il11l111II11IIl(4, 24);
      var1.writeString(var0, 32);
      return lI1IlIl1I11II111l11l(var1);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static ByteBuffer lI1IlIl1I11II111l11l(PacketByteBuf var0) {
      return var0.nioBuffer();
   }

   public static I111IIll11l.l1I1IlllIlI l11II1IIl1IIlIll1IIl(PacketByteBuf var0) {
      long var1 = var0.readVarLong();
      String var3 = var0.readString(32);
      short var4 = var0.readUnsignedByte();
      long var5 = var0.readLong();
      String var7 = var0.readString(256);
      long var8 = var0.isReadable() ? var0.readVarLong() : 0L;
      return new I111IIll11l.l1I1IlllIlI(var1, var3, var4, var5, var7, var8);
   }

   public static ByteBuffer lIIl11l111lIIl1ll(int var0, String var1) {
      PacketByteBuf var2 = II1Il11l111II11IIl(37, 16 + var1.length() * 3);
      var2.writeVarInt(var0);
      var2.writeString(var1, 8192);
      return lI1IlIl1I11II111l11l(var2);
   }

   public static ByteBuffer Ill1lI1III11I111IlIIl(String var0) {
      PacketByteBuf var1 = II1Il11l111II11IIl(6, 40);
      var1.writeString(var0, 32);
      return lI1IlIl1I11II111l11l(var1);
   }

   public static PacketByteBuf II1Il11l111II11IIl(ByteBuffer var0) {
      return new PacketByteBuf(Unpooled.wrappedBuffer(var0));
   }

   public static I111IIll11l.I1I1lI111lII1 l1IIl11lI(PacketByteBuf var0) {
      return new I111IIll11l.I1I1lI111lII1(var0.readUnsignedByte(), var0.readString(256));
   }

   public static ByteBuffer l1I1IlllIlI(String var0, List<I111IIll11l.IllI1l1l1> var1) {
      int var2 = Math.min(var1.size(), 12);
      PacketByteBuf var3 = II1Il11l111II11IIl(20, 16 + var2 * 48);
      var3.writeString(IllI1l1l1(var0, 16), 16);
      var3.writeVarInt(var2);

      for (int var4 = 0; var4 < var2; var4++) {
         I111IIll11l.IllI1l1l1 var5 = (I111IIll11l.IllI1l1l1)var1.get(var4);
         var3.writeString(var5.RotationManager(), 40);
         var3.writeVarInt(var5.lllllIIII1l1111IllI());
         var3.writeInt(var5.I1lll11l());
      }

      return lI1IlIl1I11II111l11l(var3);
   }

   public static I111IIll11l.MojangApi lIIIlI1III1(PacketByteBuf var0) {
      long var1 = var0.readVarLong();
      int var3 = var0.readVarInt();
      if (var3 >= 0 && var3 <= 48) {
         I111IIll11l.Animation[] var4 = new I111IIll11l.Animation[var3];

         for (int var5 = 0; var5 < var3; var5++) {
            String var6 = var0.readString(96);
            short var7 = var0.readUnsignedByte();
            int var8 = var0.readVarInt();
            var4[var5] = var6.isEmpty() ? I111IIll11l.Animation.lI11l11111lI1lII : new I111IIll11l.Animation(var6, var7, var8);
         }

         return new I111IIll11l.MojangApi(var1, var4);
      } else {
         throw new IllegalStateException("инвентарь: " + var3 + " слотов");
      }
   }

   public static ByteBuffer l1lll11l1l(int var0, String var1) {
      PacketByteBuf var2 = II1Il11l111II11IIl(32, 16 + var1.length() * 3);
      var2.writeByte(var0);
      var2.writeString(var1, 256);
      return lI1IlIl1I11II111l11l(var2);
   }

   public static ByteBuffer lIIl11l111lIIl1ll(int var0) {
      return ByteBuffer.wrap(new byte[]{36, (byte)var0});
   }

   public static I111IIll11l.l1I1IIl111Il1l1l l1I1IlllIlI(PacketByteBuf var0) {
      long var1 = var0.readVarLong();
      String var3 = var0.readString(32);
      long var4 = var0.readLong();
      int var6 = var0.readVarInt();
      int var7 = var0.isReadable() ? var0.readVarInt() : 0;
      String var8 = var0.isReadable() ? var0.readString(128) : "";
      return new I111IIll11l.l1I1IIl111Il1l1l(var1, var3, var4, var6, var7, var8);
   }

   private I111IIll11l() {
   }

   public static I111IIll11l.I1lIIII1III1lIlIl1l lIll1Il1lll111l11l1I1llllI(PacketByteBuf var0) {
      return new I111IIll11l.I1lIIII1III1lIlIl1l(var0.readVarLong(), var0.readFloat(), var0.readFloat(), var0.readFloat(), var0.readUnsignedByte());
   }

   public static I111IIll11l.lIIl11l111lIIl1ll Ill111IlI11l(PacketByteBuf var0) {
      return new I111IIll11l.lIIl11l111lIIl1ll(var0.readString(32), var0.readUnsignedByte());
   }

   public static ByteBuffer CosmeticsAssets(String var0) {
      PacketByteBuf var1 = II1Il11l111II11IIl(5, 40);
      var1.writeString(var0, 32);
      return lI1IlIl1I11II111l11l(var1);
   }

   public static ByteBuffer II1Il11l111II11IIl(long var0, String var2, String var3, String var4, String var5, byte[] var6, String var7) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      boolean var8 = var7 != null && !var7.isEmpty() && var7.length() <= 2048;
      PacketByteBuf var9 = II1Il11l111II11IIl(1, 128 + (var8 ? var7.length() + 3 : 0));
      var9.writeVarInt(5);
      var9.writeVarLong(var0);
      var9.writeString(var2, 32);
      var9.writeString(var3, 16);
      var9.writeString(var4, 36);
      var9.writeString(var5, 32);
      var9.writeBytes(var6, 0, 32);
      if (var8) {
         var9.writeString(var7, 2048);
      }

      return lI1IlIl1I11II111l11l(var9);
   }

   private static String IllI1l1l1(String var0, int var1) {
      if (var0 == null) {
         return "";
      } else {
         return var0.length() > var1 ? var0.substring(0, var1) : var0;
      }
   }

   public static ByteBuffer II1Il11l111II11IIl(String var0, String var1, double var2, double var4, double var6, String var8, int var9, String var10) {
      PacketByteBuf var11 = II1Il11l111II11IIl(33, 232);
      var11.writeString(IllI1l1l1(var0, 64), 64);
      var11.writeString(IllI1l1l1(var1, 64), 64);
      var11.writeDouble(var2);
      var11.writeDouble(var4);
      var11.writeDouble(var6);
      var11.writeString(var8, 32);
      var11.writeInt(var9);
      var11.writeString(var10, 36);
      return lI1IlIl1I11II111l11l(var11);
   }

   public static ByteBuffer l1I1IlllIlI(double var0, double var2, double var4, float var6, float var7) {
      PacketByteBuf var8 = II1Il11l111II11IIl(17, 40);
      var8.writeDouble(var0);
      var8.writeDouble(var2);
      var8.writeDouble(var4);
      var8.writeFloat(var6);
      var8.writeFloat(var7);
      return lI1IlIl1I11II111l11l(var8);
   }

   private static PacketByteBuf II1Il11l111II11IIl(int var0, int var1) {
      PacketByteBuf var2 = new PacketByteBuf(Unpooled.buffer(var1));
      var2.writeByte(var0);
      return var2;
   }

   public static long l1I1IIl111Il1l1l(PacketByteBuf var0) {
      return var0.readVarLong();
   }

   public static ByteBuffer I1I1lI111lII1(long var0) {
      PacketByteBuf var2 = II1Il11l111II11IIl(34, 10);
      var2.writeVarLong(var0);
      return lI1IlIl1I11II111l11l(var2);
   }

   public static List<I111IIll11l.l1IIl11lI> Animation(PacketByteBuf var0) {
      int var1 = var0.readVarInt();
      if (var1 == 0) {
         return List.of();
      }

      if (var1 >= 0 && var1 <= 200) {
         ArrayList var2 = new ArrayList(var1);

         for (int var3 = 0; var3 < var1; var3++) {
            var2.add(new I111IIll11l.l1IIl11lI(var0.readString(32), var0.readUnsignedByte() == 1));
         }

         return var2;
      } else {
         return null;
      }
   }

   public static final class I1I1lI111lII1 {
      private final int I111lIlIl1111I1IIIIII11I;
      private final String llllllIllIIl1Il1lIlI1I1lIIl11l;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I111lIlIl1111I1IIIIII11I, this.llllllIllIIl1Il1lIlI1I1lIIl11l);
      }

      public int IlI11I1111I() {
         return this.I111lIlIl1111I1IIIIII11I;
      }

      public I1I1lI111lII1(int var1, String var2) {
         this.I111lIlIl1111I1IIIIII11I = var1;
         this.llllllIllIIl1Il1lIlI1I1lIIl11l = var2;
      }

      public String l1lI1IIlI1lI1l11I11IlII111() {
         return this.llllllIllIIl1Il1lIlI1I1lIIl11l;
      }

      @Override
      public final String toString() {
         return "I1I1lI111lII1[" + "code=" + this.I111lIlIl1111I1IIIIII11I + ", " + "reason=" + this.llllllIllIIl1Il1lIlI1I1lIIl11l + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class I1l11IIlIIIll1l1lI1II {
      private final long III1l1I1I1IlI;
      private final double II1lll1l1l1lII1l111;
      private final double lIIlllI1lIIl1ll1l111II1Il;
      private final double IIlIIII11Il;
      private final float I1Il11II1llIII;
      private final float lIlIll11l1l;
      private static final int __avt = 23070;

      public double l11I1l1l11l111IIl1() {
         return this.IIlIIII11Il;
      }

      public I1l11IIlIIIll1l1lI1II(long var1, double var3, double var5, double var7, float var9, float var10) {
         this.III1l1I1I1IlI = var1;
         this.II1lll1l1l1lII1l111 = var3;
         this.lIIlllI1lIIl1ll1l111II1Il = var5;
         this.IIlIIII11Il = var7;
         this.I1Il11II1llIII = var9;
         this.lIlIll11l1l = var10;
      }

      public float I1l11l1lI1l1I() {
         return this.lIlIll11l1l;
      }

      @Override
      public final String toString() {
         return "I1l11IIlIIIll1l1lI1II[" + "uid=" + this.III1l1I1I1IlI + ", " + "x=" + this.II1lll1l1l1lII1l111 + ", " + "y=" + this.lIIlllI1lIIl1ll1l111II1Il + ", " + "z=" + this.IIlIIII11Il + ", " + "yaw=" + this.I1Il11II1llIII + ", " + "pitch=" + this.lIlIll11l1l + "]";
      }

      public double ll1II11l1lI1llI() {
         return this.lIIlllI1lIIl1ll1l111II1Il;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public double ll1I1I1Il1l111l1I11Ill11I11l1() {
         return this.II1lll1l1l1lII1l111;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.III1l1I1I1IlI, this.II1lll1l1l1lII1l111, this.lIIlllI1lIIl1ll1l111II1Il, this.IIlIIII11Il, this.I1Il11II1llIII, this.lIlIll11l1l);
      }

      public long uid() {
         return this.III1l1I1I1IlI;
      }

      public float Il1II1lIlll11II1111II1() {
         return this.I1Il11II1llIII;
      }
   }

   public static final class I1lIIII1III1lIlIl1l {
      private final long Il1IIllllIIIll1I1IIIIIlI;
      private final float IIl11llIllllI1lI11I;
      private final float II1lIllIlI1ll1I1I1Illl1I;
      private final float l1II11IllIl1IIII1l1lIllI1l1;
      private final int Il1II11IIIl1I1Il1Il1I1Illl11;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public long uid() {
         return this.Il1IIllllIIIll1I1IIIIIlI;
      }

      public int IlII1lIIlllIlll11IIl11lIl1ll() {
         return this.Il1II11IIIl1I1Il1Il1I1Illl11;
      }

      @Override
      public final String toString() {
         return "I1lIIII1III1lIlIl1l[" + "uid=" + this.Il1IIllllIIIll1I1IIIIIlI + ", " + "health=" + this.IIl11llIllllI1lI11I + ", " + "maxHealth=" + this.II1lIllIlI1ll1I1I1Illl1I + ", " + "absorption=" + this.l1II11IllIl1IIII1l1lIllI1l1 + ", " + "food=" + this.Il1II11IIIl1I1Il1Il1I1Illl11 + "]";
      }

      public float IIlI1IIllllIIIl() {
         return this.l1II11IllIl1IIII1l1lIllI1l1;
      }

      public I1lIIII1III1lIlIl1l(long var1, float var3, float var4, float var5, int var6) {
         this.Il1IIllllIIIll1I1IIIIIlI = var1;
         this.IIl11llIllllI1lI11I = var3;
         this.II1lIllIlI1ll1I1I1Illl1I = var4;
         this.l1II11IllIl1IIII1l1lIllI1l1 = var5;
         this.Il1II11IIIl1I1Il1Il1I1Illl11 = var6;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.Il1IIllllIIIll1I1IIIIIlI, this.IIl11llIllllI1lI11I, this.II1lIllIlI1ll1I1I1Illl1I, this.l1II11IllIl1IIII1l1lIllI1l1, this.Il1II11IIIl1I1Il1Il1I1Illl11);
      }

      public float I111II1l11() {
         return this.IIl11llIllllI1lI11I;
      }

      public float l1Illl1lllllll1l1l1l1IlI11l1() {
         return this.II1lIllIlI1ll1I1I1Illl1I;
      }
   }

   public static final class II1Il11l111II11IIl {
      private final int IlI1I1II1lI;
      private final String llllIII11IIl1ll1llI1lII1I;
      private final boolean ll1I1IlIIIIII;
      private static final int __avt = 23070;

      public int protocol() {
         return this.IlI1I1II1lI;
      }

      public String l1ll111IIIl() {
         return this.llllIII11IIl1ll1llI1lII1I;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "protocol=" + this.IlI1I1II1lI + ", " + "nonce=" + this.llllIII11IIl1ll1llI1lII1I + ", " + "requireMojang=" + this.ll1I1IlIIIIII + "]";
      }

      public boolean Ill11II1IlIl1lIIlI1IlIIl() {
         return this.ll1I1IlIIIIII;
      }

      public II1Il11l111II11IIl(int var1, String var2, boolean var3) {
         this.IlI1I1II1lI = var1;
         this.llllIII11IIl1ll1llI1lII1I = var2;
         this.ll1I1IlIIIIII = var3;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.IlI1I1II1lI, this.llllIII11IIl1ll1llI1lII1I, this.ll1I1IlIIIIII);
      }
   }

   public static final class IIIlll111l111 {
      private final long l1l111ll1111lII;
      private final String I1lll1IlllI1l1IlIl11ll11;
      private final String IllIIlIIll1l1lIIl1IIl;
      private static final int __avt = 23070;

      public String dimension() {
         return this.IllIIlIIll1l1lIIl1IIl;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public long uid() {
         return this.l1l111ll1111lII;
      }

      public IIIlll111l111(long var1, String var3, String var4) {
         this.l1l111ll1111lII = var1;
         this.I1lll1IlllI1l1IlIl11ll11 = var3;
         this.IllIIlIIll1l1lIIl1IIl = var4;
      }

      public String server() {
         return this.I1lll1IlllI1l1IlIl11ll11;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.l1l111ll1111lII, this.I1lll1IlllI1l1IlIl11ll11, this.IllIIlIIll1l1lIIl1IIl);
      }

      @Override
      public final String toString() {
         return "IIIlll111l111[" + "uid=" + this.l1l111ll1111lII + ", " + "server=" + this.I1lll1IlllI1l1IlIl11ll11 + ", " + "dimension=" + this.IllIIlIIll1l1lIIl1IIl + "]";
      }
   }

   public static final class IIl1IlII1III1IIl1IIl {
      private final long llII1I11ll1I1lI1IIIll1l1I1lI1;
      private final int I1ll1llllI1ll;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "IIl1IlII1III1IIl1IIl[" + "uid=" + this.llII1I11ll1I1lI1IIIll1l1I1lI1 + ", " + "flags=" + this.I1ll1llllI1ll + "]";
      }

      public int I1l1I1II1ll1ll1111() {
         return this.I1ll1llllI1ll;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.llII1I11ll1I1lI1IIIll1l1I1lI1, this.I1ll1llllI1ll);
      }

      public long uid() {
         return this.llII1I11ll1I1lI1IIIll1l1I1lI1;
      }

      public IIl1IlII1III1IIl1IIl(long var1, int var3) {
         this.llII1I11ll1I1lI1IIIll1l1I1lI1 = var1;
         this.I1ll1llllI1ll = var3;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class Animation {
      private final String l1l11lIIlIlll1llI;
      private final int l11ll1l1I1I1I1lIl1ll11IlI1IlI;
      private final int lI1IIllII11I;
      public static final I111IIll11l.Animation lI11l11111lI1lII = new I111IIll11l.Animation("", 0, 0);
      private static final int __avt = __aetherealVaultGate();

      public int IlI1111II1l1lI() {
         return this.lI1IIllII11I;
      }

      public Animation(String var1, int var2, int var3) {
         this.l1l11lIIlIlll1llI = var1;
         this.l11ll1l1I1I1I1lIl1ll11IlI1IlI = var2;
         this.lI1IIllII11I = var3;
      }

      public boolean isEmpty() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return this.l1l11lIIlIlll1llI.isEmpty() || this.l11ll1l1I1I1I1lIl1ll11IlI1IlI <= 0;
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public int count() {
         return this.l11ll1l1I1I1I1lIl1ll11IlI1IlI;
      }

      public String RotationManager() {
         return this.l1l11lIIlIlll1llI;
      }

      @Override
      public final String toString() {
         return "Animation[" + "id=" + this.l1l11lIIlIlll1llI + ", " + "count=" + this.l11ll1l1I1I1I1lIl1ll11IlI1IlI + ", " + "damage=" + this.lI1IIllII11I + "]";
      }
   }

   public static final class Ill111IlI11l {
      private final long lIIIIl11ll1l1lll1l1I11I1llll;
      private final String Ill1lIll111;
      private final String Il11l1I1Ill1IIIIl;
      private static final int __avt = 23070;

      public String CosmeticsCatalog() {
         return this.Il11l1I1Ill1IIIIl;
      }

      public long uid() {
         return this.lIIIIl11ll1l1lll1l1I11I1llll;
      }

      @Override
      public final String toString() {
         return "Ill111IlI11l[" + "uid=" + this.lIIIIl11ll1l1lll1l1I11I1llll + ", " + "username=" + this.Ill1lIll111 + ", " + "mcName=" + this.Il11l1I1Ill1IIIIl + "]";
      }

      public Ill111IlI11l(long var1, String var3, String var4) {
         this.lIIIIl11ll1l1lll1l1I11I1llll = var1;
         this.Ill1lIll111 = var3;
         this.Il11l1I1Ill1IIIIl = var4;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lIIIIl11ll1l1lll1l1I11I1llll, this.Ill1lIll111, this.Il11l1I1Ill1IIIIl);
      }

      public String username() {
         return this.Ill1lIll111;
      }
   }

   public static final class IllI1l1l1 {
      private final String lIll1llIl11;
      private final int ll1lIIIIlII;
      private final int lII1I1l1IlIIl1I;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "IllI1l1l1[" + "id=" + this.lIll1llIl11 + ", " + "slot=" + this.ll1lIIIIlII + ", " + "argb=" + this.lII1I1l1IlIIl1I + "]";
      }

      public IllI1l1l1(String var1, int var2, int var3) {
         this.lIll1llIl11 = var1;
         this.ll1lIIIIlII = var2;
         this.lII1I1l1IlIIl1I = var3;
      }

      public int I1lll11l() {
         return this.lII1I1l1IlIIl1I;
      }

      public String RotationManager() {
         return this.lIll1llIl11;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public Ill1lI1III11I111IlIIl I1ll1lllIII11l1() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         Ill1lI1III11I111IlIIl[] var1 = Ill1lI1III11I111IlIIl.values();
         return this.ll1lIIIIlII >= 0 && this.ll1lIIIIlII < var1.length ? var1[this.ll1lIIIIlII] : Ill1lI1III11I111IlIIl.IlII1l11I11lIll11l1I1lII;
      }

      public int lllllIIII1l1111IllI() {
         return this.ll1lIIIIlII;
      }
   }

   public static final class l11II1IIl1IIlIll1IIl {
      private final long I1IIII11I1IlI1lIlI1;
      private final String Il1l1I1111II1IlllIIl1lIlIll11;
      private final String I1l111I11lIII11;
      private final String I1I1111111I1l1lIll11;
      private final double I1IIlI11I;
      private final double lII11l1II11lllI111I1l1I1l1;
      private final double I1I11111I1lIll1;
      private final String l1Il1lIlIlI1I11I1IlI1;
      private final int l1lIlIl1I1;
      private final String l1lI1Ill11lIII1IIlI1;
      private static final int __avt = 23070;

      public l11II1IIl1IIlIll1IIl(
         long var1, String var3, String var4, String var5, double var6, double var8, double var10, String var12, int var13, String var14
      ) {
         this.I1IIII11I1IlI1lIlI1 = var1;
         this.Il1l1I1111II1IlllIIl1lIlIll11 = var3;
         this.I1l111I11lIII11 = var4;
         this.I1I1111111I1l1lIll11 = var5;
         this.I1IIlI11I = var6;
         this.lII11l1II11lllI111I1l1I1l1 = var8;
         this.I1I11111I1lIll1 = var10;
         this.l1Il1lIlIlI1I11I1IlI1 = var12;
         this.l1lIlIl1I1 = var13;
         this.l1lI1Ill11lIII1IIlI1 = var14;
      }

      public String username() {
         return this.Il1l1I1111II1IlllIIl1lIlIll11;
      }

      public double ll1I1I1Il1l111l1I11Ill11I11l1() {
         return this.I1IIlI11I;
      }

      public double l11I1l1l11l111IIl1() {
         return this.I1I11111I1lIll1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String dimension() {
         return this.I1I1111111I1l1lIll11;
      }

      @Override
      public final String toString() {
         return "l11II1IIl1IIlIll1IIl[" + "uid=" + this.I1IIII11I1IlI1lIlI1 + ", " + "username=" + this.Il1l1I1111II1IlllIIl1lIlIll11 + ", " + "server=" + this.I1l111I11lIII11 + ", " + "dimension=" + this.I1I1111111I1l1lIll11 + ", " + "x=" + this.I1IIlI11I + ", " + "y=" + this.lII11l1II11lllI111I1l1I1l1 + ", " + "z=" + this.I1I11111I1lIll1 + ", " + "label=" + this.l1Il1lIlIlI1I11I1IlI1 + ", " + "argb=" + this.l1lIlIl1I1 + ", " + "entity=" + this.l1lI1Ill11lIII1IIlI1 + "]";
      }

      public String label() {
         return this.l1Il1lIlIlI1I11I1IlI1;
      }

      public String BcErrorRotationConfig() {
         return this.l1lI1Ill11lIII1IIlI1;
      }

      public String server() {
         return this.I1l111I11lIII11;
      }

      public int I1lll11l() {
         return this.l1lIlIl1I1;
      }

      public long uid() {
         return this.I1IIII11I1IlI1lIlI1;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I1IIII11I1IlI1lIlI1, this.Il1l1I1111II1IlllIIl1lIlIll11, this.I1l111I11lIII11, this.I1I1111111I1l1lIll11, this.I1IIlI11I, this.lII11l1II11lllI111I1l1I1l1, this.I1I11111I1lIll1, this.l1Il1lIlIlI1I11I1IlI1, this.l1lIlIl1I1, this.l1lI1Ill11lIII1IIlI1);
      }

      public double ll1II11l1lI1llI() {
         return this.lII11l1II11lllI111I1l1I1l1;
      }
   }

   public static final class MojangApi {
      private final long lI11I111IlIIIlII11l11I1II1;
      private final I111IIll11l.Animation[] l1l1IIl11IIl1lIlI1Il1lIIl1I1l1;
      private static final int __avt = 23070;

      public final void uid(long var1, I111IIll11l.Animation[] var3) {
      }

      public I111IIll11l.Animation[] lIl1IIlI1I1l1111I11() {
         return this.l1l1IIl11IIl1lIlI1Il1lIIl1I1l1;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lI11I111IlIIIlII11l11I1II1, this.l1l1IIl11IIl1lIlI1Il1lIIl1I1l1);
      }

      public MojangApi(long var1, I111IIll11l.Animation[] var3) {
         this.lI11I111IlIIIlII11l11I1II1 = var1;
         this.l1l1IIl11IIl1lIlI1Il1lIIl1I1l1 = var3;
      }

      @Override
      public final String toString() {
         return "MojangApi[" + "uid=" + this.lI11I111IlIIIlII11l11I1II1 + ", " + "slots=" + this.l1l1IIl11IIl1lIlI1Il1lIIl1I1l1 + "]";
      }

      public long uid() {
         return this.lI11I111IlIIIlII11l11I1II1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1I1IIl111Il1l1l {
      private final long lllIII1IIl111l111lI;
      private final String lI1llI1lII1l11I1I;
      private final long llIIl1ll1l1;
      private final int Il1IIlI11I;
      private final int IlII1Ill;
      private final String IIIlIII1llI1I1ll11Il1lII;
      private static final int __avt = 23070;

      public String username() {
         return this.lI1llI1lII1l11I1I;
      }

      @Override
      public final String toString() {
         return "l1I1IIl111Il1l1l[" + "uid=" + this.lllIII1IIl111l111lI + ", " + "username=" + this.lI1llI1lII1l11I1I + ", " + "serverTime=" + this.llIIl1ll1l1 + ", " + "online=" + this.Il1IIlI11I + ", " + "features=" + this.IlII1Ill + ", " + "modelKey=" + this.IIIlIII1llI1I1ll11Il1lII + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public int BcTestNervRotationConfig() {
         return this.IlII1Ill;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lllIII1IIl111l111lI, this.lI1llI1lII1l11I1I, this.llIIl1ll1l1, this.Il1IIlI11I, this.IlII1Ill, this.IIIlIII1llI1I1ll11Il1lII);
      }

      public long uid() {
         return this.lllIII1IIl111l111lI;
      }

      public long BcHandRotationConfig() {
         return this.llIIl1ll1l1;
      }

      public String II1IIIl1ll111III11II1IlllII1() {
         return this.IIIlIII1llI1I1ll11Il1lII;
      }

      public l1I1IIl111Il1l1l(long var1, String var3, long var4, int var6, int var7, String var8) {
         this.lllIII1IIl111l111lI = var1;
         this.lI1llI1lII1l11I1I = var3;
         this.llIIl1ll1l1 = var4;
         this.Il1IIlI11I = var6;
         this.IlII1Ill = var7;
         this.IIIlIII1llI1I1ll11Il1lII = var8;
      }

      public int BcTestNerv2RotationConfig() {
         return this.Il1IIlI11I;
      }
   }

   public static final class l1I1IlllIlI {
      private final long l1l1II1I1ll11l1IlI1lI11l1;
      private final String IIl111lI11I1Il1l1ll1l1111II11;
      private final int II11II1lIlIl1IIIlII1I1;
      private final long I1l11l1IlI1I11ll11I1I1;
      private final String llI1llI1lI1l1;
      private final long Il1I11IIlllIl111l11I1I11;
      private static final int __avt = 23070;

      public l1I1IlllIlI(long var1, String var3, int var4, long var5, String var7, long var8) {
         this.l1l1II1I1ll11l1IlI1lI11l1 = var1;
         this.IIl111lI11I1Il1l1ll1l1111II11 = var3;
         this.II11II1lIlIl1IIIlII1I1 = var4;
         this.I1l11l1IlI1I11ll11I1I1 = var5;
         this.llI1llI1lI1l1 = var7;
         this.Il1I11IIlllIl111l11I1I11 = var8;
      }

      public String username() {
         return this.IIl111lI11I1Il1l1ll1l1111II11;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.l1l1II1I1ll11l1IlI1lI11l1, this.IIl111lI11I1Il1l1ll1l1111II11, this.II11II1lIlIl1IIIlII1I1, this.I1l11l1IlI1I11ll11I1I1, this.llI1llI1lI1l1, this.Il1I11IIlllIl111l11I1I11);
      }

      public int I1I1lll1lIII1Il1llll1() {
         return this.II11II1lIlIl1IIIlII1I1;
      }

      public long time() {
         return this.I1l11l1IlI1I11ll11I1I1;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "uid=" + this.l1l1II1I1ll11l1IlI1lI11l1 + ", " + "username=" + this.IIl111lI11I1Il1l1ll1l1111II11 + ", " + "scope=" + this.II11II1lIlIl1IIIlII1I1 + ", " + "time=" + this.I1l11l1IlI1I11ll11I1I1 + ", " + "text=" + this.llI1llI1lI1l1 + ", " + "id=" + this.Il1I11IIlllIl111l11I1I11 + "]";
      }

      public String text() {
         return this.llI1llI1lI1l1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public long uid() {
         return this.l1l1II1I1ll11l1IlI1lI11l1;
      }

      public long lIllIIIll11llIlll1ll1l() {
         return this.Il1I11IIlllIl111l11I1I11;
      }
   }

   public static final class l1IIl11lI {
      private final String lll1lI1llll1IIllIIIII1lll;
      private final boolean Il1llI11l1;
      private static final int __avt = 23070;

      public boolean l1lI1l1() {
         return this.Il1llI11l1;
      }

      @Override
      public final String toString() {
         return "l1IIl11lI[" + "username=" + this.lll1lI1llll1IIllIIIII1lll + ", " + "mutual=" + this.Il1llI11l1 + "]";
      }

      public String username() {
         return this.lll1lI1llll1IIllIIIII1lll;
      }

      public l1IIl11lI(String var1, boolean var2) {
         this.lll1lI1llll1IIllIIIII1lll = var1;
         this.Il1llI11l1 = var2;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lll1lI1llll1IIllIIIII1lll, this.Il1llI11l1);
      }
   }

   public static final class l1lll11l1l {
      private final long I1lII1lllll11IIlIIl1l11lII;
      private final String llIllllIlI;
      private final List<I111IIll11l.IllI1l1l1> llI11IllI1111Il;
      private static final int __avt = 23070;

      public List<I111IIll11l.IllI1l1l1> llI1I11I1I1l11Il1I111I1lllIII1() {
         return this.llI11IllI1111Il;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public l1lll11l1l(long var1, String var3, List<I111IIll11l.IllI1l1l1> var4) {
         this.I1lII1lllll11IIlIIl1l11lII = var1;
         this.llIllllIlI = var3;
         this.llI11IllI1111Il = var4;
      }

      public String CosmeticsCatalog() {
         return this.llIllllIlI;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.I1lII1lllll11IIlIIl1l11lII, this.llIllllIlI, this.llI11IllI1111Il);
      }

      public long uid() {
         return this.I1lII1lllll11IIlIIl1l11lII;
      }

      @Override
      public final String toString() {
         return "l1lll11l1l[" + "uid=" + this.I1lII1lllll11IIlIIl1l11lII + ", " + "mcName=" + this.llIllllIlI + ", " + "slots=" + this.llI11IllI1111Il + "]";
      }

      public final void CosmeticsCatalog(Item var1, Object var2, Object var3, Object var4, Object var5, Object var6) {
      }
   }

   public static final class lIIIlI1III1 {
      private final long Ill111II1lI11IlII1llI111I1;
      private final int lI11ll11ll1l11II1l111;
      private final int I1IIl11I11l;
      private final int IIl111I1I11Il;
      private final byte[] ll1llIllIl11;
      private static final int __avt = 23070;

      public lIIIlI1III1(long var1, int var3, int var4, int var5, byte[] var6) {
         this.Ill111II1lI11IlII1llI111I1 = var1;
         this.lI11ll11ll1l11II1l111 = var3;
         this.I1IIl11I11l = var4;
         this.IIl111I1I11Il = var5;
         this.ll1llIllIl11 = var6;
      }

      public int I1l1I1II1ll1ll1111() {
         return this.lI11ll11ll1l11II1l111;
      }

      public int AgentRotationConfig() {
         return this.I1IIl11I11l;
      }

      public boolean llIl1I1l1Il1IlIlI() {
         if (__avt == 23070) {
            return (this.lI11ll11ll1l11II1l111 & 2) != 0;
         } else {
            throw new IllegalStateException();
         }
      }

      public byte[] BcCameraRotationConfig() {
         return this.ll1llIllIl11;
      }

      public static void equals(String var0, String var1, MenuGlyph var2, Runnable var3, String var4, MenuGlyph var5, Runnable var6) {
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public boolean lIlIl1I111ll111lI11l1l1() {
         if (__avt == 23070) {
            return (this.lI11ll11ll1l11II1l111 & 1) != 0;
         } else {
            throw new IllegalStateException();
         }
      }

      public int BcCamera2RotationConfig() {
         return this.IIl111I1I11Il;
      }

      public long uid() {
         return this.Ill111II1lI11IlII1llI111I1;
      }
   }

   public static final class lIIl11l111lIIl1ll {
      private final String lIIll1ll11111I1llII111IllI1ll;
      private final int Ill1l1IlIll;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lIIll1ll11111I1llII111IllI1ll, this.Ill1l1IlIll);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String query() {
         return this.lIIll1ll11111I1llII111IllI1ll;
      }

      public int IlI11I1111I() {
         return this.Ill1l1IlIll;
      }

      @Override
      public final String toString() {
         return "lIIl11l111lIIl1ll[" + "query=" + this.lIIll1ll11111I1llII111IllI1ll + ", " + "code=" + this.Ill1l1IlIll + "]";
      }

      public lIIl11l111lIIl1ll(String var1, int var2) {
         this.lIIll1ll11111I1llII111IllI1ll = var1;
         this.Ill1l1IlIll = var2;
      }
   }

   public static final class lIll1Il1lll111l11l1I1llllI {
      private final int lI1111I1l1l1llI;
      private final long IllIlIl1l11l111lII1lIlIlIl1l1;
      private final String lIlII1II11II;
      private final JsonObject lIllI1I1I1;
      private static final int __avt = 23070;

      public lIll1Il1lll111l11l1I1llllI(int var1, long var2, String var4, JsonObject var5) {
         this.lI1111I1l1l1llI = var1;
         this.IllIlIl1l11l111lII1lIlIlIl1l1 = var2;
         this.lIlII1II11II = var4;
         this.lIllI1I1I1 = var5;
      }

      public String username() {
         return this.lIlII1II11II;
      }

      public int kind() {
         return this.lI1111I1l1l1llI;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public long uid() {
         return this.IllIlIl1l11l111lII1lIlIlIl1l1;
      }

      @Override
      public final String toString() {
         return "lIll1Il1lll111l11l1I1llllI[" + "kind=" + this.lI1111I1l1l1llI + ", " + "uid=" + this.IllIlIl1l11l111lII1lIlIlIl1l1 + ", " + "username=" + this.lIlII1II11II + ", " + "json=" + this.lIllI1I1I1 + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lI1111I1l1l1llI, this.IllIlIl1l11l111lII1lIlIlIl1l1, this.lIlII1II11II, this.lIllI1I1I1);
      }

      public JsonObject lIll1II1l111IIIIII1l() {
         return this.lIllI1I1I1;
      }
   }
}
