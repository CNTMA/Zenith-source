package com.altsmod.gui;

import com.altsmod.auth.AccountStorage;
import com.altsmod.auth.MicrosoftOAuth;
import com.altsmod.auth.SessionHelper;
import com.mojang.authlib.GameProfile;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_7532;
import net.minecraft.class_8685;

public class AltManagerScreen extends class_437 {
   private final class_437 parent;
   private final List<AccountEntry> accounts = new ArrayList<>();
   private final List<AccountEntry> filteredAccounts = new ArrayList<>();
   private final Map<String, Supplier<class_8685>> skinCache = new HashMap<>();
   private AccountEntry selectedAccount = null;
   private class_342 searchBox;
   private class_4185 loginButton;
   private int scrollOffset = 0;
   private final int itemHeight = 24;
   private String status = "§7Готов к работе";
   private boolean authenticating = false;

   public AltManagerScreen(class_437 parent) {
      super(class_2561.method_43470("Alt Manager"));
      this.parent = parent;
   }

   protected void method_25426() {
      this.loadAccounts();
      int listX = 20;
      int listWidth = 190;
      this.searchBox = new class_342(this.field_22793, listX, 30, listWidth, 18, class_2561.method_43470("Поиск..."));
      this.searchBox.method_47404(class_2561.method_43470("Поиск аккаунта..."));
      this.searchBox.method_1863(this::onSearchChanged);
      this.method_37063(this.searchBox);
      int contentCenterX = (listX + listWidth + 20 + this.field_22789) / 2;
      int btnW = 200;
      int btnX = contentCenterX - btnW / 2;
      int btnStartY = 70;
      this.loginButton = class_4185.method_46430(class_2561.method_43470("▶ ВОЙТИ"), btn -> this.loginWithSelectedAccount())
         .method_46434(btnX, btnStartY, btnW, 22)
         .method_46431();
      this.loginButton.field_22763 = this.selectedAccount != null;
      this.method_37063(this.loginButton);
      this.method_37063(
         class_4185.method_46430(class_2561.method_43470("\ud83d\udcc1 Добавить файл (Cookie / Token)"), btn -> this.selectFileAndLogin())
            .method_46434(btnX, btnStartY + 26, btnW, 20)
            .method_46431()
      );
      this.method_37063(
         class_4185.method_46430(class_2561.method_43470("\ud83c\udf10 Войти через браузер"), btn -> this.loginViaBrowser())
            .method_46434(btnX, btnStartY + 50, btnW, 20)
            .method_46431()
      );
      this.method_37063(
         class_4185.method_46430(class_2561.method_43470("\ud83d\udcc2 Папка Alts"), btn -> this.openAltsFolder())
            .method_46434(btnX, btnStartY + 74, btnW, 20)
            .method_46431()
      );
      this.method_37063(class_4185.method_46430(class_2561.method_43470("\ud83d\udd04 Обновить список"), btn -> {
         this.loadAccounts();
         this.setStatus("§7Список аккаунтов обновлен.");
      }).method_46434(btnX, btnStartY + 98, btnW, 20).method_46431());
      this.method_37063(class_4185.method_46430(class_2561.method_43470("Назад"), btn -> {
         if (this.field_22787 != null) {
            this.field_22787.method_1507(this.parent);
         }
      }).method_46434(btnX, btnStartY + 126, btnW, 20).method_46431());
   }

   private void onSearchChanged(String query) {
      this.updateFilteredAccounts();
   }

   private void loadAccounts() {
      this.accounts.clear();
      if (this.field_22787 != null) {
         this.accounts.addAll(AccountStorage.loadAccounts(this.field_22787));
      }

      this.updateFilteredAccounts();
   }

   private void updateFilteredAccounts() {
      this.filteredAccounts.clear();
      String query = this.searchBox != null ? this.searchBox.method_1882().trim().toLowerCase(Locale.ROOT) : "";

      for (AccountEntry entry : this.accounts) {
         if (query.isEmpty() || entry.displayName().toLowerCase(Locale.ROOT).contains(query)) {
            this.filteredAccounts.add(entry);
         }
      }
   }

   private void updateLoginButton() {
      if (this.loginButton != null) {
         if (this.selectedAccount != null) {
            this.loginButton.method_25355(class_2561.method_43470("§a▶ ВОЙТИ: " + this.selectedAccount.displayName()));
            this.loginButton.field_22763 = true;
         } else {
            this.loginButton.method_25355(class_2561.method_43470("▶ ВОЙТИ (Выберите аккаунт)"));
            this.loginButton.field_22763 = false;
         }
      }
   }

   private class_8685 getSkin(AccountEntry entry) {
      if (this.field_22787 == null) {
         return null;
      }

      Supplier<class_8685> supp = this.skinCache.computeIfAbsent(entry.displayName(), name -> {
         UUID uuid = entry.uuid() != null ? entry.uuid() : UUID.nameUUIDFromBytes(name.getBytes(StandardCharsets.UTF_8));
         return this.field_22787.method_1582().method_73544(new GameProfile(uuid, name), true);
      });
      return supp != null ? supp.get() : null;
   }

   private void loginWithSelectedAccount() {
      if (this.selectedAccount != null && !this.authenticating) {
         if (this.selectedAccount.credential() != null && !this.selectedAccount.credential().isBlank()) {
            this.authenticateFromCredential(this.selectedAccount.credential(), this.selectedAccount.displayName());
         } else if (this.selectedAccount.path() != null && Files.exists(this.selectedAccount.path())) {
            this.authenticateFromFile(this.selectedAccount.path());
         }
      }
   }

   private void authenticateFromCredential(String credential, String name) {
      this.setAuthenticating(true);
      this.setStatus("§eАвторизация [" + name + "]...");
      MicrosoftOAuth.loginFromStoredCredential(credential).whenComplete((login, error) -> {
         this.setAuthenticating(false);
         if (error != null) {
            System.err.println("[AltsMod] Login error: " + MicrosoftOAuth.friendlyMessage(error));
            error.printStackTrace();
            this.setStatus("§cОшибка входа: " + MicrosoftOAuth.friendlyMessage(error));
         } else if (login != null) {
            this.applyLoginResult(login);
         }
      });
   }

   private void selectFileAndLogin() {
      if (!this.authenticating) {
         this.setStatus("§eВыбор файла...");
         NativeTextFilePicker.chooseCredentialFile().whenComplete((optPath, error) -> {
            if (error != null) {
               this.setStatus("§cОшибка: " + error.getMessage());
            } else if (optPath.isEmpty()) {
               this.setStatus("§7Выбор файла отменен.");
            } else {
               this.authenticateFromFile(optPath.get());
            }
         });
      }
   }

   private void authenticateFromFile(Path path) {
      this.setAuthenticating(true);
      this.setStatus("§eАвторизация [" + path.getFileName() + "]...");
      MicrosoftOAuth.loginFromCredentialFile(path).whenComplete((login, error) -> {
         this.setAuthenticating(false);
         if (error != null) {
            System.err.println("[AltsMod] Login error: " + MicrosoftOAuth.friendlyMessage(error));
            error.printStackTrace();
            this.setStatus("§cОшибка входа: " + MicrosoftOAuth.friendlyMessage(error));
         } else if (login != null) {
            this.applyLoginResult(login);
         }
      });
   }

   private void loginViaBrowser() {
      if (!this.authenticating) {
         this.setAuthenticating(true);
         this.setStatus("§eОжидание входа в браузере...");
         MicrosoftOAuth.loginInBrowser().whenComplete((login, error) -> {
            this.setAuthenticating(false);
            if (error != null) {
               System.err.println("[AltsMod] Browser login error: " + MicrosoftOAuth.friendlyMessage(error));
               error.printStackTrace();
               this.setStatus("§cОшибка входа: " + MicrosoftOAuth.friendlyMessage(error));
            } else if (login != null) {
               this.applyLoginResult(login);
            }
         });
      }
   }

   private void openAltsFolder() {
      CompletableFuture.runAsync(() -> {
         try {
            if (this.field_22787 == null) {
               return;
            }

            Path altsDir = AccountStorage.getAltsDir(this.field_22787);
            new ProcessBuilder("explorer.exe", altsDir.toAbsolutePath().toString()).start();
         } catch (Throwable e) {
            this.setStatus("§cНе удалось открыть папку: " + e.getMessage());
         }
      });
   }

   private void applyLoginResult(MicrosoftOAuth.LoginResult login) {
      class_310 mc = this.field_22787;
      if (mc != null) {
         mc.execute(
            () -> {
               try {
                  class_320 session = new class_320(
                     login.username(), login.uuid(), login.minecraftAccessToken(), toOptional(login.xuid()), toOptional(login.clientId())
                  );
                  SessionHelper.applySession(mc, session);
                  AccountStorage.saveAccount(mc, login.username(), login.uuid(), login.refreshToken());
                  this.loadAccounts();

                  for (AccountEntry a : this.accounts) {
                     if (a.name().equalsIgnoreCase(login.username())) {
                        this.selectedAccount = a;
                        break;
                     }
                  }

                  this.setStatus("§aУспешный вход! Ник: §f" + login.username());
                  System.out.println("[AltsMod] Logged in as: " + login.username() + " (" + login.uuid() + ")");
                  this.updateLoginButton();
               } catch (Throwable e) {
                  System.err.println("[AltsMod] Session apply error: " + e.getMessage());
                  e.printStackTrace();
                  this.setStatus("§cОшибка применения сессии: " + e.getMessage());
               }
            }
         );
      }
   }

   private static Optional<String> toOptional(String value) {
      return value != null && !value.isBlank() ? Optional.of(value) : Optional.empty();
   }

   private void setStatus(String message) {
      this.status = message;
   }

   private void setAuthenticating(boolean state) {
      this.authenticating = state;
   }

   public boolean method_25402(class_11909 click, boolean doubled) {
      int listX = 20;
      int listWidth = 190;
      int listY = 56;
      int listHeight = this.field_22790 - 76;
      if (click.comp_4798() >= listX && click.comp_4798() <= listX + listWidth && click.comp_4799() >= listY && click.comp_4799() <= listY + listHeight) {
         int relativeY = (int)(click.comp_4799() - listY + this.scrollOffset);
         int index = relativeY / 24;
         if (index >= 0 && index < this.filteredAccounts.size()) {
            this.selectedAccount = this.filteredAccounts.get(index);
            this.setStatus("§7Выбран: §e" + this.selectedAccount.displayName());
            this.updateLoginButton();
            if (doubled) {
               this.loginWithSelectedAccount();
            }

            return true;
         }
      }

      return super.method_25402(click, doubled);
   }

   public boolean method_25401(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      int listX = 20;
      int listWidth = 190;
      int listY = 56;
      int listHeight = this.field_22790 - 76;
      if (mouseX >= listX && mouseX <= listX + listWidth && mouseY >= listY && mouseY <= listY + listHeight) {
         int maxScroll = Math.max(0, this.filteredAccounts.size() * 24 - listHeight);
         this.scrollOffset = Math.max(0, Math.min(maxScroll, (int)(this.scrollOffset - verticalAmount * 18.0)));
         return true;
      } else {
         return super.method_25401(mouseX, mouseY, horizontalAmount, verticalAmount);
      }
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(this.parent);
      }
   }

   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      context.method_25294(0, 0, this.field_22789, this.field_22790, -805306368);
      int listX = 20;
      int listWidth = 190;
      int listY = 56;
      int listHeight = this.field_22790 - 76;
      context.method_51433(this.field_22793, "§fСписок аккаунтов (§7" + this.filteredAccounts.size() + "§f)", listX, 18, -1, true);
      context.method_25294(listX, listY, listX + listWidth, listY + listHeight, -2146430960);
      context.method_25294(listX - 1, listY - 1, listX + listWidth + 1, listY, -13421773);
      context.method_25294(listX - 1, listY + listHeight, listX + listWidth + 1, listY + listHeight + 1, -13421773);
      context.method_25294(listX - 1, listY, listX, listY + listHeight, -13421773);
      context.method_25294(listX + listWidth, listY, listX + listWidth + 1, listY + listHeight, -13421773);
      String currentNick = this.field_22787 != null && this.field_22787.method_1548() != null ? this.field_22787.method_1548().method_1676() : "";

      for (int i = 0; i < this.filteredAccounts.size(); i++) {
         int itemY = listY + i * 24 - this.scrollOffset;
         if (itemY + 24 >= listY && itemY <= listY + listHeight) {
            AccountEntry entry = this.filteredAccounts.get(i);
            boolean isSelected = entry == this.selectedAccount;
            boolean isHovered = mouseX >= listX
               && mouseX <= listX + listWidth
               && mouseY >= Math.max(listY, itemY)
               && mouseY <= Math.min(listY + listHeight, itemY + 24);
            int drawHeight = Math.min(24, listY + listHeight - itemY);
            if (drawHeight > 0) {
               if (isSelected) {
                  context.method_25294(listX + 1, itemY, listX + listWidth - 1, itemY + drawHeight, -2145033237);
               } else if (isHovered) {
                  context.method_25294(listX + 1, itemY, listX + listWidth - 1, itemY + drawHeight, 721420287);
               }

               try {
                  class_8685 skin = this.getSkin(entry);
                  if (skin != null) {
                     class_7532.method_52722(context, skin, listX + 4, itemY + 4, 16);
                  }
               } catch (Throwable var31) {
               }

               boolean isCurrentActive = entry.displayName().equalsIgnoreCase(currentNick);
               String nameText = (isCurrentActive ? "§a✔ " : (isSelected ? "§b" : "§f")) + entry.displayName();
               context.method_51433(this.field_22793, nameText, listX + 24, itemY + 8, -1, true);
            }
         }
      }

      int contentCenterX = (listX + listWidth + 20 + this.field_22789) / 2;
      String prefix = "Made by ";
      String brand = "PremiumAlts";
      int prefixW = this.field_22793.method_1727(prefix);
      int brandW = this.field_22793.method_1727(brand);
      int fullW = prefixW + brandW;
      context.method_51448().pushMatrix();
      float scale = 1.35F;
      context.method_51448().translate(contentCenterX, 18.0F);
      context.method_51448().scale(scale, scale);
      int baseX = -fullW / 2;
      context.method_51433(this.field_22793, prefix, baseX, 0, -1, true);
      long time = System.currentTimeMillis();
      int brandStartX = baseX + prefixW;

      for (int i = 0; i < brand.length(); i++) {
         char ch = brand.charAt(i);
         int charOffset = this.field_22793.method_1727(brand.substring(0, i));
         double wave = Math.sin(time * 0.004 + i * 0.4);
         float factor = (float)(0.5 + 0.5 * wave);
         int r = 255;
         int g = (int)(165.0F + 77.0F * factor);
         int b = (int)(0.0F + 117.0F * factor);
         int goldColor = 0xFF000000 | r << 16 | g << 8 | b;
         context.method_51433(this.field_22793, String.valueOf(ch), brandStartX + charOffset, 0, goldColor, true);
      }

      context.method_51448().popMatrix();
      String activeText = "§7Текущий аккаунт: §a" + (currentNick.isEmpty() ? "Offline" : currentNick);
      context.method_51433(this.field_22793, activeText, contentCenterX - this.field_22793.method_1727(activeText) / 2, 40, -1, true);
      String selText = "§7Выбран: §e" + (this.selectedAccount != null ? this.selectedAccount.displayName() : "не выбран");
      context.method_51433(this.field_22793, selText, contentCenterX - this.field_22793.method_1727(selText) / 2, 52, -1, true);
      if (this.status != null) {
         context.method_51433(this.field_22793, this.status, contentCenterX - this.field_22793.method_1727(this.status) / 2, this.field_22790 - 24, -1, true);
      }

      super.method_25394(context, mouseX, mouseY, delta);
   }
}
