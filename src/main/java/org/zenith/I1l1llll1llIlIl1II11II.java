package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.ChatMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.ProfilelessChatMessageS2CPacket;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;

public final class I1l1llll1llIlIl1II11II implements Globals {
   private static final DateTimeFormatter l1111l1llIlllllllIllI1I = DateTimeFormatter.ofPattern("HH:mm:ss");
   private static final Pattern I1l1I11I1111l11IIl1II = Pattern.compile("§.");
   private static final long llIll1lI1llIIIlIII1I = 200L;
   private static final long l1II1IIlII1I11lIll1lll = 200L;
   private static final long I1l1II1IIl111IIlI1ll1l111II = 33554432L;
   private final File lllIlIlI1lI1111l = new File(II1Il11l111II11IIl.lIIl11l111lIIl1ll, "bridge");
   private final File l1II111lII11lIlIllI11Illl = new File(this.lllIlIlI1lI1111l, "in.txt");
   private final File lIII1111lIIII1lll1ll11Il1 = new File(this.lllIlIlI1lI1111l, "out.log");
   private PrintWriter llll1Il1lII1;
   private int ll1ll1l1lll1Il11I1I;
   private long lastPoll;
   private long II1l11Il1IIlIlIIl;
   private boolean dirty;
   private long llIllll1I1I11IIII1II11Il = -1L;
   private long Ill11lI1lIlllIl = -1L;
   private static final int __avt = __aetherealVaultGate();

   private void ItemFilter(String var1) {
      if (GC.player != null && GC.interactionManager != null && GC.player.currentScreenHandler != null) {
         String[] var2 = var1.split("\\s+");
         int var3 = Integer.parseInt(var2[0]);
         int var4 = var2.length > 1 ? Integer.parseInt(var2[1]) : 0;
         GC.interactionManager.clickSlot(GC.player.currentScreenHandler.syncId, var3, var4, SlotActionType.PICKUP, GC.player);
         this.write("click| " + var3 + " button=" + var4);
      }
   }

   private void l11Il1I1IIl1lll111l1111lllIIl() {
      try {
         if (this.lIII1111lIIII1lll1ll11Il1.length() <= 33554432L) {
            return;
         }

         File var1 = new File(this.lllIlIlI1lI1111l, "out.old.log");
         Files.deleteIfExists(var1.toPath());
         this.lIII1111lIIII1lll1ll11Il1.renameTo(var1);
      } catch (Exception var2) {
      }
   }

   private void IllI1IIIllIll111l() {
      if (GC.player != null && GC.player.currentScreenHandler != null) {
         ScreenHandler var1 = GC.player.currentScreenHandler;
         this.write("screen| syncId=" + var1.syncId + " slots=" + var1.slots.size());
         int var2 = Math.max(0, var1.slots.size() - 36);

         for (int var3 = 0; var3 < var2; var3++) {
            ItemStack var4 = var1.getSlot(var3).getStack();
            if (!var4.isEmpty()) {
               this.write("slot| " + var3 + " " + this.l1lll11l1l(var4));
            }
         }
      } else {
         this.write("screen| нет окна");
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt == 23070) {
         long var2 = System.currentTimeMillis();
         if (var2 - this.lastPoll >= 200L) {
            this.lastPoll = var2;
            this.EventEntityHitBox();
            this.flush();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void IIl111l1IIl11I1IIII11() {
      if (GC.world != null && GC.player != null) {
         for (PlayerEntity var2 : GC.world.getPlayers()) {
            if (var2 != GC.player) {
               this.write(
                  String.format(
                     Locale.ROOT,
                     "player| %s %.0f %.0f %.0f dist=%.1f hand=%s",
                     var2.getGameProfile().name(),
                     var2.getX(),
                     var2.getY(),
                     var2.getZ(),
                     GC.player.distanceTo(var2),
                     this.l1lll11l1l(var2.getMainHandStack())
                  )
               );
            }
         }
      } else {
         this.write("players| нет мира");
      }
   }

   private void PlayerInputEvent() {
      try {
         this.llll1Il1lII1 = new PrintWriter(new BufferedWriter(new FileWriter(this.lIII1111lIIII1lll1ll11Il1, true)), false);
      } catch (Exception var2) {
         this.llll1Il1lII1 = null;
      }
   }

   private void IlI11I1Il11() {
      if (GC.player != null && GC.world != null) {
         this.write(
            String.format(
               Locale.ROOT,
               "pos| %.1f %.1f %.1f dim=%s server=%s",
               GC.player.getX(),
               GC.player.getY(),
               GC.player.getZ(),
               GC.world.getRegistryKey().getValue(),
               GC.getCurrentServerEntry() == null ? "-" : GC.getCurrentServerEntry().address
            )
         );
      } else {
         this.write("pos| нет мира");
      }
   }

   public I1l1llll1llIlIl1II11II() {
      if (!this.lllIlIlI1lI1111l.exists()) {
         this.lllIlIlI1lI1111l.mkdirs();
      }

      this.l11Il1I1IIl1lll111l1111lllIIl();
      this.ll1ll1l1lll1Il11I1I = this.EventDirection();
      this.PlayerInputEvent();
      EventManager.register(this);
      this.write("bridge ready");
      this.flush();
      Runtime.getRuntime().addShutdownHook(new Thread(this::flush, "zenith-bridge-flush"));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private int EventDirection() {
      if (!this.l1II111lII11lIlIllI11Illl.exists()) {
         return 0;
      }

      try {
         return Files.readAllLines(this.l1II111lII11lIlIllI11Illl.toPath(), StandardCharsets.UTF_8).size();
      } catch (Exception var2) {
         return 0;
      }
   }

   private void l11IllI1I11(String var1) {
      String[] var2 = var1.split("\\s+");
      if (var2.length != 0 && !var2[0].isEmpty()) {
         Module var3 = II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().l1lI1IIlI1lI1l11I11IlII111(var2[0]);
         if (var3 == null) {
            this.write("module| не найден " + var2[0]);
         } else {
            boolean var4 = var2.length < 2 ? !var3.isEnabled() : var2[1].equalsIgnoreCase("on");
            var3.setToggled(var4);
            this.write("module| " + var3.getName() + " = " + var3.isEnabled());
         }
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (__avt == 23070) {
         if (var1.Ill1ll1I11l1lllIIl()) {
            Packet var2 = var1.lII11l1II11lllI111I1l1I1l1();
            Text var3 = null;
            if (var2 instanceof GameMessageS2CPacket var4) {
               var3 = var4.content();
            } else if (var2 instanceof ProfilelessChatMessageS2CPacket var5) {
               var3 = var5.message();
            } else if (var2 instanceof ChatMessageS2CPacket var6) {
               var3 = var6.unsignedContent();
            }

            if (var3 != null) {
               String var7 = I1l1I11I1111l11IIl1II.matcher(var3.getString()).replaceAll("").trim();
               if (!var7.isEmpty()) {
                  this.write("chat| " + var7);
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private String l1lll11l1l(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         StringBuilder var2 = new StringBuilder(var1.getItem().toString());
         var2.append(" x").append(var1.getCount());
         String var3 = I1l1I11I1111l11IIl1II.matcher(var1.getName().getString()).replaceAll("");
         var2.append(" \"").append(var3).append('"');
         List var4 = llI11Il1II1ll1I1IIIII11.Animation(var1);
         if (!var4.isEmpty()) {
            var2.append(" ench=").append(String.join(",", var4));
         }

         LoreComponent var5 = (LoreComponent)var1.get(DataComponentTypes.LORE);
         if (var5 != null && !var5.lines().isEmpty()) {
            var2.append(" lore=").append(var5.lines().size());
         }

         return var2.toString();
      } else {
         return "-";
      }
   }

   private synchronized void flush() {
      this.II1l11Il1IIlIlIIl = System.currentTimeMillis();
      if (this.dirty && this.llll1Il1lII1 != null) {
         this.dirty = false;
         this.llll1Il1lII1.flush();
      }
   }

   private void l1IIIIl1lII1IlIIIll1(String var1) {
      String[] var2 = var1.split("\\s+", 2);
      String var3 = var2[0].toLowerCase(Locale.ROOT);
      String var4 = var2.length > 1 ? var2[1] : "";
      this.write("> " + var1);
      switch (var3) {
         case "cmd":
            if (GC.getNetworkHandler() == null) {
               return;
            }

            GC.getNetworkHandler().sendChatCommand(var4.startsWith("/") ? var4.substring(1) : var4);
            break;
         case "chat":
            if (GC.getNetworkHandler() == null) {
               return;
            }

            GC.getNetworkHandler().sendChatMessage(var4);
            break;
         case "module":
            this.l11IllI1I11(var4);
            break;
         case "pos":
            this.IlI11I1Il11();
            break;
         case "players":
            this.IIl111l1IIl11I1IIII11();
            break;
         case "screen":
            this.IllI1IIIllIll111l();
            break;
         case "click":
            this.ItemFilter(var4);
            break;
         case "close":
            if (GC.player != null) {
               GC.player.closeHandledScreen();
            }
            break;
         case "names":
            this.write("names| " + llI11Il1II1ll1I1IIIII11.size());
            break;
         case "target":
            this.I1I1l1I11l();
            break;
         default:
            this.write("unknown| " + var3);
      }
   }

   private synchronized void write(String var1) {
      if (this.llll1Il1lII1 == null) {
         this.PlayerInputEvent();
      }

      if (this.llll1Il1lII1 != null) {
         this.llll1Il1lII1.println("[" + l1111l1llIlllllllIllI1I.format(LocalTime.now()) + "] " + var1);
         this.dirty = true;
         if (System.currentTimeMillis() - this.II1l11Il1IIlIlIIl >= 200L) {
            this.flush();
         }
      }
   }

   private void EventEntityHitBox() {
      if (this.l1II111lII11lIlIllI11Illl.exists()) {
         long var1 = this.l1II111lII11lIlIllI11Illl.length();
         long var3 = this.l1II111lII11lIlIllI11Illl.lastModified();
         if (var1 != this.llIllll1I1I11IIII1II11Il || var3 != this.Ill11lI1lIlllIl) {
            List var5;
            try {
               var5 = Files.readAllLines(this.l1II111lII11lIlIllI11Illl.toPath(), StandardCharsets.UTF_8);
            } catch (Exception var10) {
               return;
            }

            this.llIllll1I1I11IIII1II11Il = var1;
            this.Ill11lI1lIlllIl = var3;
            if (var5.size() <= this.ll1ll1l1lll1Il11I1I) {
               if (var5.size() < this.ll1ll1l1lll1Il11I1I) {
                  this.ll1ll1l1lll1Il11I1I = 0;
                  this.llIllll1I1I11IIII1II11Il = -1L;
               }
            } else {
               for (int var6 = this.ll1ll1l1lll1Il11I1I; var6 < var5.size(); var6++) {
                  String var7 = ((String)var5.get(var6)).trim();
                  this.ll1ll1l1lll1Il11I1I = var6 + 1;
                  if (!var7.isEmpty() && !var7.startsWith("#")) {
                     try {
                        this.l1IIIIl1lII1IlIIIll1(var7);
                     } catch (Exception var9) {
                        this.write("error| " + var7 + " -> " + var9);
                     }
                  }
               }
            }
         }
      }
   }

   private void I1I1l1I11l() {
      if (GC.targetedEntity instanceof PlayerEntity var1) {
         this.write(
            "target| " + var1.getGameProfile().name() + " main=" + this.l1lll11l1l(var1.getMainHandStack()) + " off=" + this.l1lll11l1l(var1.getOffHandStack())
         );
      } else {
         this.write("target| нет цели");
      }
   }
}
