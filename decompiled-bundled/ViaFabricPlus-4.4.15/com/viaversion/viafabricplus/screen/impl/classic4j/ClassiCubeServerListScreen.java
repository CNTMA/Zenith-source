package com.viaversion.viafabricplus.screen.impl.classic4j;

import com.viaversion.viafabricplus.ViaFabricPlusImpl;
import com.viaversion.viafabricplus.protocoltranslator.impl.provider.vialegacy.ViaFabricPlusClassicMPPassProvider;
import com.viaversion.viafabricplus.save.SaveManager;
import com.viaversion.viafabricplus.screen.VFPList;
import com.viaversion.viafabricplus.screen.VFPListEntry;
import com.viaversion.viafabricplus.screen.VFPScreen;
import com.viaversion.viafabricplus.settings.impl.AuthenticationSettings;
import com.viaversion.viafabricplus.util.ConnectionUtil;
import de.florianreuth.classic4j.ClassiCubeHandler;
import de.florianreuth.classic4j.model.classicube.account.CCAccount;
import de.florianreuth.classic4j.model.classicube.server.CCServerInfo;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4185;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;

public final class ClassiCubeServerListScreen extends VFPScreen {
   public static final ClassiCubeServerListScreen INSTANCE = new ClassiCubeServerListScreen();
   private static List<CCServerInfo> SERVER_LIST;
   private static final String CLASSICUBE_SERVER_LIST_URL = "https://www.classicube.net/server/list/";

   public ClassiCubeServerListScreen() {
      super("ClassiCube", true);
   }

   @Override
   protected void method_25426() {
      CCAccount account = SaveManager.INSTANCE.getAccountsSave().getClassicubeAccount();
      if (SERVER_LIST == null) {
         ClassiCubeHandler.requestServerList(account, serverList -> {
            SERVER_LIST = new ArrayList<>(serverList.servers());
            this.open(this.prevScreen);
            this.setupUrlSubtitle("https://www.classicube.net/server/list/");
         }, throwable -> {
            ViaFabricPlusImpl.INSTANCE.getLogger().error("Error while loading ClassiCube servers!", throwable);
            showErrorScreen(INSTANCE.method_25440(), throwable, this.prevScreen);
         });
         this.setupSubtitle(class_2561.method_43471("betacraft.viafabricplus.loading"));
      } else {
         int entryHeight = (9 + 2) * 3;
         this.method_37063(new ClassiCubeServerListScreen.SlotList(this.field_22787, this.field_22789, this.field_22790, 6 + entryHeight, -5, entryHeight));
         this.method_37063(class_4185.method_46430(class_2561.method_43471("base.viafabricplus.logout"), button -> {
            SaveManager.INSTANCE.getAccountsSave().setClassicubeAccount(null);
            SERVER_LIST = null;
            this.method_25419();
         }).method_46433(this.field_22789 - 60 - 5, 5).method_46437(60, 20).method_46431());
         super.method_25426();
      }
   }

   @Override
   public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
      super.method_25394(context, mouseX, mouseY, delta);
      if (SERVER_LIST != null) {
         CCAccount account = SaveManager.INSTANCE.getAccountsSave().getClassicubeAccount();
         context.method_27535(this.field_22793, class_2561.method_43471("classicube.viafabricplus.profile"), 32, 6, -1);
         context.method_27535(this.field_22793, class_2561.method_30163(account.username()), 32, 16, -1);
      }
   }

   @Override
   protected boolean subtitleCentered() {
      return SERVER_LIST == null;
   }

   public static class ServerSlot extends VFPListEntry {
      private final CCServerInfo classiCubeServerInfo;

      public ServerSlot(CCServerInfo classiCubeServerInfo) {
         this.classiCubeServerInfo = classiCubeServerInfo;
      }

      public class_2561 method_37006() {
         return class_2561.method_30163(this.classiCubeServerInfo.name());
      }

      @Override
      public void mappedMouseClicked(double mouseX, double mouseY, int button) {
         boolean selectCPE = (Boolean)AuthenticationSettings.INSTANCE.automaticallySelectCPEInClassiCubeServerList.getValue();
         ViaFabricPlusClassicMPPassProvider.classicubeMPPass = this.classiCubeServerInfo.mpPass();
         ConnectionUtil.connect(
            this.classiCubeServerInfo.name(),
            this.classiCubeServerInfo.ip() + ":" + this.classiCubeServerInfo.port(),
            selectCPE ? LegacyProtocolVersion.c0_30cpe : null
         );
      }

      @Override
      public void mappedRender(class_332 context, int x, int y, int entryWidth, int entryHeight, int mouseX, int mouseY, boolean hovered, float tickDelta) {
         class_327 textRenderer = class_310.method_1551().field_1772;
         context.method_25300(textRenderer, this.classiCubeServerInfo.name(), entryWidth / 2, entryHeight / 2 - 9 / 2, -1);
         context.method_25303(textRenderer, this.classiCubeServerInfo.software().replace('&', '§'), 1, 1, -1);
         String playerText = this.classiCubeServerInfo.players() + "/" + this.classiCubeServerInfo.maxPlayers();
         context.method_25303(textRenderer, playerText, entryWidth - textRenderer.method_1727(playerText) - 1, 1, -1);
      }
   }

   public static class SlotList extends VFPList {
      private static double scrollAmount;

      public SlotList(class_310 minecraftClient, int width, int height, int top, int bottom, int entryHeight) {
         super(minecraftClient, width, height, top, bottom, entryHeight);
         ClassiCubeServerListScreen.SERVER_LIST.forEach(serverInfo -> this.method_25321(new ClassiCubeServerListScreen.ServerSlot(serverInfo)));
         this.initScrollY(scrollAmount);
      }

      public int method_25322() {
         return super.method_25322() + 140;
      }

      @Override
      protected void updateSlotAmount(double amount) {
         scrollAmount = amount;
      }
   }
}
