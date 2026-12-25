package org.zenith.base.filemanager.impl.way;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.zenith.Color;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.I1lllIIlIlll;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.Render2DEvent;
import org.zenith.Globals;
import org.zenith.lIlIIlI1IlllI11;
import org.zenith.ChatReceiveEvent;
import org.zenith.ll1IIIII1I11l11;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.render.EntityESP;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;

public class WayManager extends I1lllIIlIlll<Way> implements Globals {
   private static final Pattern CHAT_COORDS_PATTERN = Pattern.compile("(?<!\\range)(-?\\range+)\\s+(-?\\range+)\\s+(-?\\range+)(?!\\range)");
   private int pendingEventMessages;
   private static final int __avt = __aetherealVaultGate();

   public void onCheckMessage(String var1) {
      Matcher var2 = CHAT_COORDS_PATTERN.matcher(var1);
      if (var2.find()) {
         int var3 = Integer.parseInt(var2.group(1));
         int var4 = Integer.parseInt(var2.group(2));
         int var5 = Integer.parseInt(var2.group(3));
         this.deleteWay("event");
         this.addWay(new Way("event", new BlockPos(var3, var4, var5), this.getCurrentServer()));
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Точка event добавлена: " + var3 + " " + var4 + " " + var5);
         this.pendingEventMessages = 0;
      }
   }

   public void deleteWay(String var1) {
      this.items.removeIf(var1x -> var1x.name().equalsIgnoreCase(var1));
   }

   @Override
   protected Gson createGson() {
      if (__avt == 23070) {
         return new GsonBuilder().registerTypeAdapter(Way.class, new WayAdapter()).create();
      } else {
         throw new IllegalStateException();
      }
   }

   public Way getWay(String var1) {
      return this.items.stream().filter(var1x -> var1x.name().equalsIgnoreCase(var1)).findAny().orElse(null);
   }

   public void addWay(String var1, BlockPos var2, String var3) {
      this.items.add(new Way(var1, var2, var3));
   }

   public void startEventCapture() {
      this.pendingEventMessages = 2;
   }

   private void pushCenteredScale(CustomDrawContext var1, float var2, float var3, float var4, float var5) {
      var1.pushMatrix();
      var1.getMatrices().translate(var2, var3);
      var1.getMatrices().scale(var4 * EntityESP.dm.getSize(), var5 * EntityESP.dm.getSize());
      var1.getMatrices().translate(-var2, -var3);
   }

   @EventTarget
   public void onChatReceive(ChatReceiveEvent var1) {
      if (this.pendingEventMessages > 0) {
         this.pendingEventMessages--;
         this.onCheckMessage(var1.I1I1111111I1l1lIll11().getString());
      }
   }

   public WayManager() {
      super("way", "", (new TypeToken<ArrayList<Way>>() {
         private static final int __avt = 0;

         private static int __aetherealVaultGate() {
            return 0;
         }
      }).getType(), ArrayList::new);
      EventManager.register(this);
   }

   private void pop(CustomDrawContext var1) {
      var1.popMatrix();
   }

   public boolean isEmpty() {
      if (__avt == 23070) {
         return this.items.isEmpty();
      } else {
         throw new IllegalStateException();
      }
   }

   public void clearList() {
      if (!this.isEmpty()) {
         this.items.clear();
      }
   }

   public boolean hasWay(String var1) {
      return this.items.stream().anyMatch(var1x -> var1x.name().equalsIgnoreCase(var1));
   }

   private String getCurrentServer() {
      return GC.getNetworkHandler() != null && GC.getNetworkHandler().getServerInfo() != null ? GC.getNetworkHandler().getServerInfo().address : "VANILLA";
   }

   @EventTarget
   public void onRender2D(Render2DEvent var1) {
      if (!this.isEmpty() && GC.world != null) {
         this.items
            .forEach(
               var2 -> {
                  Vec3d var3 = var2.pos().toCenterPos();
                  Vec3d var4 = ll1IIIII1I11l11.lllI1l1lllIl1l1(var3);
                  if (ll1IIIII1I11l11.lllIlIIIII1l(var3)
                     && var2.server()
                        .equalsIgnoreCase(
                           GC.getNetworkHandler() != null && GC.getNetworkHandler().getServerInfo() != null
                              ? GC.getNetworkHandler().getServerInfo().address
                              : "VANILLA"
                        )) {
                     String var5 = (int)lIlIIlI1IlllI11.FriendPreferences(GC.getEntityRenderDispatcher().camera.getCameraPos().distanceTo(var3), 1.0) + "m";
                     ZenithStyle var6 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
                     Font var7 = Fonts.NEW_MEDIUM.getFont(8.0F);
                     float var8 = GuiStyle.PADDING.intValue();
                     float var9 = var7.height() + GuiStyle.PADDING.intValue() + 1.0F;
                     float var10 = var8 + var7.width(var2.name()) + var8 + var7.width(var5) + var8 + var8 / 2.0F;
                     float var11 = (float)(var4.getX() - var10 / 2.0F);
                     float var12 = (float)(var4.getY() - var9 / 2.0F);
                     this.pushCenteredScale(var1.l1llII1IIlIlIIlI1(), (float)var4.x, (float)var4.y, 1.0F, 1.0F);
                     org.zenith.utility.render.display.base.II1Il11l111II11IIl var13 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
                        Interface.IlIll1l111II1I() * 0.6F
                     );
                     IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(
                        l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.l1llII1IIlIlIIlI1().getMatrices()),
                        var11,
                        var12,
                        var10,
                        var9,
                        22.0F,
                        var13,
                        Color.Sa,
                        EntityESP.dm.I11ll1IllI11Il1().isEnabled() && EntityESP.dm.I11ll1IllI11Il1().isVisible(),
                        EntityESP.dm.lllIl1IIlI1I1lII().isEnabled() && EntityESP.dm.lllIl1IIlI1I1lII().isVisible()
                     );
                     var1.l1llII1IIlIlIIlI1().drawRoundedRect(var11, var12, var10, var9, var13, var6.getHudBackground().lI11lIl11Il11111llll());
                     float var14 = var12 + (var9 - 1.0F - var7.height()) / 2.0F;
                     var1.l1llII1IIlIlIIlI1()
                        .drawRoundedRect(var11, var12, var8 + var7.width(var2.name()) + var8, var9, var13, var6.getHudBackground().lI11lIl11Il11111llll());
                     var1.l1llII1IIlIlIIlI1().drawText(var7, var2.name(), var11 + var8, var14, var6.getTextEnable().lI11lIl11Il11111llll());
                     var1.l1llII1IIlIlIIlI1()
                        .drawText(var7, var5, var11 + var8 + var7.width(var2.name()) + var8 + var8 / 2.0F, var14, var6.getTextEnable().lI11lIl11Il11111llll());
                     this.pop(var1.l1llII1IIlIlIIlI1());
                  }
               }
            );
      }
   }

   public void addWay(Way var1) {
      this.items.add(var1);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
