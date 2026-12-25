package org.zenith.client.screens.override.button;

import java.util.Arrays;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.world.WorldIcon;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.network.ServerInfo.Status;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.network.NetworkingBackend;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.zenith.Color;
import org.zenith.I1lII1l11IIIlI;
import org.zenith.III11l1l1Il111lII1I1IIl;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.Globals;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.override.server.MenuMultiPlayerScreen;
import org.zenith.utility.render.display.base.II1Il11l111II11IIl;

public class ServerButton extends ButtonScreen implements Globals {
   private final ServerInfo serverInfo;
   private final WorldIcon icon;
   private final Animation hoverAnimation = new Animation(250L, Ill111IlI11l.I1I11lIII111lIll1);
   private final MenuMultiPlayerScreen multiplayerScreen;
   private static final ThreadPoolExecutor PINGER_EXECUTOR = (ThreadPoolExecutor)Executors.newFixedThreadPool(5);
   private byte[] lastFavicon;
   private String pingText = "...";
   private static final int __avt = __aetherealVaultGate();

   @Override
   public void onClick(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (var5 == ll1111Il1l1l1lII111.vZ) {
         ServerAddress var6 = ServerAddress.parse(this.serverInfo.address);
         ConnectScreen.connect(GC.currentScreen, GC, var6, this.serverInfo, false, null);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public ServerButton(MenuMultiPlayerScreen var1, ServerInfo var2, float var3, float var4) {
      super(var3, var4);
      this.multiplayerScreen = var1;
      this.serverInfo = var2;
      this.icon = WorldIcon.forServer(GC.getTextureManager(), var2.address);
      this.pingServer();
   }

   private void updateFavicon() {
      if (__avt == 23070) {
         byte[] var1 = this.serverInfo.getFavicon();
         if (!Arrays.equals(var1, this.lastFavicon) && var1 != null) {
            try {
               this.icon.load(NativeImage.read(var1));
               this.lastFavicon = var1;
            } catch (Exception var3) {
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public void close() {
      this.icon.close();
   }

   @Override
   public void render(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5) {
      super.render(var1, var2, var3, var4, var5);
      III11l1l1Il111lII1I1IIl var6 = III11l1l1Il111lII1I1IIl.l11I1llIlIlllIllI11Ill1;
      this.hoverAnimation.II1Il11l111II11IIl(this.bounds.contains(var2, var3));
      var1.drawRoundedRect(
         var4,
         var5,
         this.getWidth(),
         this.getHeight(),
         II1Il11l111II11IIl.RenderScreenEvent(6.0F),
         var6.l1l11Il11I1l1I1I1l1l11II().IllI1l1l1(var6.I1llIll111l1lll111lIIII1lII(), this.hoverAnimation.I1IlII1l1l1lll())
      );
      var1.drawRoundedBorder(var4, var5, this.getWidth(), this.getHeight(), -0.1F, II1Il11l111II11IIl.RenderScreenEvent(4.0F), var6.IlIlIl11lllI11lI1Ill1lIllI());
      this.updateFavicon();
      float var7 = 14.0F;
      float var8 = (this.getHeight() - var7) / 2.0F;
      Identifier var9 = this.icon.getTextureId();
      IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(
         l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()),
         var9,
         var4 + var8,
         var5 + var8,
         var7,
         var7,
         II1Il11l111II11IIl.RenderScreenEvent(2.0F),
         Color.Sa
      );
      Font var10 = Fonts.MEDIUM.getFont(8.0F);
      Font var11 = Fonts.MEDIUM.getFont(7.0F);
      float var12 = var4 + var8 + var7 + 6.0F;
      var1.drawText(var10, this.serverInfo.name, var12, var5 + var8 - 1.0F, Color.Sa);
      Text var13 = I1lII1l11IIIlI.ItemFilter(this.serverInfo.label != null ? this.serverInfo.label : Text.of(this.serverInfo.address));
      var1.enableScissor((int)var12, 0, (int)(var12 + 170.0F), GC.getWindow().getScaledHeight());
      var1.drawText(var11, var13, var12, var5 + var8 + var7 - var11.height(), var6.lI1IIlIIIlI1l11Il().II11IllIIll1Ill1llIIlllIlI());
      var1.disableScissor();
      String var14 = this.serverInfo.playerCountLabel != null ? this.serverInfo.playerCountLabel.getString() : "0/0";
      float var15 = var11.width(this.pingText);
      var1.drawText(var11, this.pingText, var4 + this.getWidth() - var15 - 5.0F, var5 + var8 - 1.0F, var6.l1I1I1II11I());
      var1.drawText(var11, var14, var4 + this.getWidth() - var11.width(var14) - 5.0F, var5 + var8 + 10.0F, var6.l1I1I1II11I());
      IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(
         l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()),
         var4,
         var5,
         this.getWidth(),
         this.getHeight(),
         0.1F,
         15.0F,
         Color.Sh
            .IllI1l1l1(
               org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle().getPrimaryColor().lI11lIl11Il11111llll(),
               this.hoverAnimation.I1IlII1l1l1lll()
            ),
         II1Il11l111II11IIl.RenderScreenEvent(4.0F)
      );
   }

   public void pingServer() {
      if (__avt == 23070) {
         this.serverInfo.setStatus(Status.PINGING);
         PINGER_EXECUTOR.submit(() -> {
            try {
               this.multiplayerScreen.getServerListPinger().add(this.serverInfo, () -> {
                  this.pingText = this.serverInfo.ping + "ms";
                  this.updateFavicon();
               }, () -> {}, NetworkingBackend.remote(false));
            } catch (Exception var2) {
               this.serverInfo.setStatus(Status.UNREACHABLE);
               this.pingText = "Error";
            }
         });
      } else {
         throw new IllegalStateException();
      }
   }
}
