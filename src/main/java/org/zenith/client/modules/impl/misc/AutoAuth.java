package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import com.google.gson.JsonObject;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.ButtonSetting;
import org.zenith.Module;
import org.zenith.StringSetting;
import org.zenith.BooleanSetting;
import org.zenith.PacketEvent;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "AutoAuth", category = ModuleCategory.MISC, description = "module.autoauth.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class AutoAuth extends Module {
   public static final AutoAuth l11lll1IIl = new AutoAuth();
   private final StringSetting l11II1111lI = (new StringSetting(
         "autoauth.passSetting.command", "autoauth.passSetting.command.desc", "BogdanSuperCoder", "Default password"
      ) {
         private static final int __avt = 23070;

         @Override
         public void safe(JsonObject var1) {
            if (__avt != 23070) {
               throw new IllegalStateException();
            }
         }

         private static int __aetherealVaultGate() {
            return 23070;
         }

         @Override
         public void load(JsonObject var1) {
            if (__avt != 23070) {
               throw new IllegalStateException();
            }
         }

         @Override
         public boolean l1Illl11lI1l11I1lI1llII1l11I1(String var1) {
            boolean var2 = !var1.equals(this.getValue());
            if (!super.l1Illl11lI1l11I1lI1llII1l11I1(var1)) {
               return false;
            }

            if (var2) {
               AutoAuth.this.II11l1IIIll1lIIllI111l1II();
            }

            return true;
         }
      })
      .I1llllIlIlllI1I111();
   private final BooleanSetting randomPass = new BooleanSetting("autoauth.randomPass", "autoauth.randomPass.description", true);
   private final File I1ll1IIlIlIl1 = new File("autoauth_accounts.txt");
   private final BooleanSetting login = new BooleanSetting("autoauth.loginSetting.login", "autoauth.loginSetting.description", true);
   private final ButtonSetting openFile = new ButtonSetting("autoauth.openFile", "K", () -> {
      try {
         String var1 = this.I1ll1IIlIlIl1.getAbsolutePath();
         new ProcessBuilder("cmd", "/c", "start", "", "\"" + var1 + "\"").start();
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   });
   private final Map<String, String> l1lI1I1I1lIIIIl11lII1l1Il1l1I = new HashMap<>();
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void II11l1IIIll1lIIllI111l1II() {
      if (__avt == 23070) {
         try {
            StringBuilder var1 = new StringBuilder();
            var1.append("default : ").append(this.l11II1111lI.getValue()).append("\n");

            for (Entry var3 : this.l1lI1I1I1lIIIIl11lII1l1Il1l1I.entrySet()) {
               String var4 = (String)var3.getKey();
               String var5 = (String)var3.getValue();
               String[] var6 = var4.split(":", 2);
               String var7 = var6[0];
               String var8 = var6[1];
               var1.append(var7).append(" : ").append(var8).append(" : ").append(var5).append("\n");
            }

            Files.writeString(this.I1ll1IIlIlIl1.toPath(), var1.toString(), StandardOpenOption.TRUNCATE_EXISTING);
         } catch (Exception var9) {
            var9.printStackTrace();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl()) {
         if (var1.lII11l1II11lllI111I1l1I1l1() instanceof GameMessageS2CPacket var2) {
            if (GC.getNetworkHandler() != null) {
               String var6 = var2.content().getString().toLowerCase();
               boolean var4 = var6.contains("/register") || var6.contains("зарегистрируйтесь");
               boolean var5 = this.login.isEnabled() && (var6.contains("/login") || var6.contains("/ʟ [пᴀᴘᴏль]"));
               if (var4 || var5) {
                  GC.execute(() -> this.Il1II11Ill1Il11l1llIl11lIIIIl(var4));
               }
            }
         }
      }
   }

   private String BooleanSetting(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         String[] var2 = var1.split("\\.");
         return var2.length >= 2 ? var2[var2.length - 2] : var1;
      } else {
         return "unknown";
      }
   }

   private AutoAuth() {
      this.II11lIIIIlIIIlI();
   }

   private void II11lIIIIlIIIlI() {
      if (__avt == 23070) {
         try {
            if (!this.I1ll1IIlIlIl1.exists()) {
               this.I1ll1IIlIlIl1.createNewFile();
               this.II11l1IIIll1lIIllI111l1II();
               return;
            }

            for (String var3 : Files.readAllLines(this.I1ll1IIlIlIl1.toPath())) {
               if (var3.contains(":")) {
                  String[] var4 = var3.split(":", 2);
                  if (var4[0].trim().equalsIgnoreCase("default")) {
                     this.l11II1111lI.setValue(var4[1].trim());
                  } else {
                     String[] var5 = var3.split(":", 3);
                     if (var5.length >= 3) {
                        String var6 = var5[0].trim().toLowerCase();
                        String var7 = var5[1].trim();
                        String var8 = var5[2].trim();
                        String var9 = var6 + ":" + var7.toLowerCase();
                        this.l1lI1I1I1lIIIIl11lII1l1Il1l1I.put(var9, var8);
                     }
                  }
               }
            }
         } catch (Exception var10) {
            var10.printStackTrace();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void Il1II11Ill1Il11l1llIl11lIIIIl(boolean var1) {
      if (GC.getNetworkHandler() != null) {
         String var2 = GC.getCurrentServerEntry() != null ? GC.getCurrentServerEntry().address : "";
         String var3 = this.BooleanSetting(var2).toLowerCase();
         String var4 = GC.getSession().getUsername().toLowerCase();
         String var5 = var3 + ":" + var4;
         String var6 = this.l1lI1I1I1lIIIIl11lII1l1Il1l1I.getOrDefault(var5, null);
         if (var1) {
            if (var6 == null) {
               var6 = this.randomPass.isEnabled() ? this.lIll1111l1l1llll111llIIll() : this.l11II1111lI.getValue();
            }

            this.l1lI1I1I1lIIIIl11lII1l1Il1l1I.put(var5, var6);
            this.II11l1IIIll1lIIllI111l1II();
            GC.getNetworkHandler().sendChatCommand("register %s %s".formatted(var6, var6));
         } else {
            if (var6 == null) {
               var6 = this.l11II1111lI.getValue();
               this.l1lI1I1I1lIIIIl11lII1l1Il1l1I.put(var5, var6);
               this.II11l1IIIll1lIIllI111l1II();
            }

            GC.getNetworkHandler().sendChatCommand("login " + var6);
         }
      }
   }

   private String lIll1111l1l1llll111llIIll() {
      String var1 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%&*";
      Random var2 = new Random();
      StringBuilder var3 = new StringBuilder();

      for (int var4 = 0; var4 < 12; var4++) {
         var3.append(var1.charAt(var2.nextInt(var1.length())));
      }

      return var3.toString();
   }
}
