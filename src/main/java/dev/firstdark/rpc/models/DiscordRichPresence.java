package dev.firstdark.rpc.models;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import dev.firstdark.rpc.enums.ActivityType;
import dev.firstdark.rpc.enums.PartyPrivacy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class DiscordRichPresence {
   private String state;
   private String details;
   private long startTimestamp;
   private long endTimestamp;
   private String largeImageKey;
   private String largeImageText;
   private String smallImageKey;
   private String smallImageText;
   private String partyId;
   private int partySize;
   private int partyMax;
   private String matchSecret;
   private String joinSecret;
   private String spectateSecret;
   private boolean instance;
   private PartyPrivacy privacy;
   private ActivityType activityType;
   private List<DiscordRichPresence.RPCButton> buttons = new ArrayList<>();

   public void addButton(String var1, String var2) {
      if (this.buttons.size() + 1 <= 2) {
         this.buttons.add(new DiscordRichPresence.RPCButton(var1, var2));
      }
   }

   public void clearButtons() {
      this.buttons.clear();
   }

   public JsonObject toJson(long var1, long var3) {
      JsonObject var5 = new JsonObject();
      var5.addProperty("nonce", var3);
      var5.addProperty("cmd", "SET_ACTIVITY");
      JsonObject var6 = new JsonObject();
      var6.addProperty("pid", var1);
      JsonObject var7 = new JsonObject();
      if (this.isNotNullOrEmpty(this.state)) {
         var7.addProperty("state", this.state);
      }

      if (this.isNotNullOrEmpty(this.details)) {
         var7.addProperty("details", this.details);
      }

      if (this.startTimestamp != 0L || this.endTimestamp != 0L) {
         JsonObject var8 = new JsonObject();
         if (this.startTimestamp != 0L) {
            var8.addProperty("start", this.startTimestamp);
         }

         if (this.endTimestamp != 0L) {
            var8.addProperty("end", this.endTimestamp);
         }

         var7.add("timestamps", var8);
      }

      if (this.isNotNullOrEmpty(this.largeImageKey)
         || this.isNotNullOrEmpty(this.largeImageText)
         || this.isNotNullOrEmpty(this.smallImageKey)
         || this.isNotNullOrEmpty(this.smallImageText)) {
         JsonObject var10 = new JsonObject();
         if (this.isNotNullOrEmpty(this.largeImageKey)) {
            var10.addProperty("large_image", this.largeImageKey);
         }

         if (this.isNotNullOrEmpty(this.largeImageText)) {
            var10.addProperty("large_text", this.largeImageText);
         }

         if (this.isNotNullOrEmpty(this.smallImageKey)) {
            var10.addProperty("small_image", this.smallImageKey);
         }

         if (this.isNotNullOrEmpty(this.smallImageText)) {
            var10.addProperty("small_text", this.smallImageText);
         }

         var7.add("assets", var10);
      }

      if (this.isNotNullOrEmpty(this.partyId) || this.partySize > 0 || this.partyMax > 0) {
         JsonObject var11 = new JsonObject();
         if (this.isNotNullOrEmpty(this.partyId)) {
            var11.addProperty("id", this.partyId);
         }

         if (this.partySize != 0) {
            JsonArray var9 = new JsonArray();
            var9.add(this.partySize);
            if (this.partyMax > 0) {
               var9.add(this.partyMax);
            }

            var11.add("size", var9);
         }

         var11.addProperty("privacy", this.privacy.ordinal());
         var7.add("party", var11);
      }

      if (this.isNotNullOrEmpty(this.matchSecret) || this.isNotNullOrEmpty(this.spectateSecret) || this.isNotNullOrEmpty(this.joinSecret)) {
         JsonObject var12 = new JsonObject();
         if (this.isNotNullOrEmpty(this.matchSecret)) {
            var12.addProperty("match", this.matchSecret);
         }

         if (this.isNotNullOrEmpty(this.joinSecret)) {
            var12.addProperty("join", this.joinSecret);
         }

         if (this.isNotNullOrEmpty(this.spectateSecret)) {
            var12.addProperty("spectate", this.spectateSecret);
         }

         var7.add("secrets", var12);
      }

      if (!this.buttons.isEmpty()) {
         List var13 = this.buttons.stream().filter(DiscordRichPresence.RPCButton::isValid).collect(Collectors.toList());
         if (var13.size() > 2) {
            var13 = var13.subList(0, 2);
         }

         JsonArray var14 = new JsonArray();
         var13.forEach(var1x -> var14.add(var1x.toJson()));
         var7.add("buttons", var14);
      }

      var7.addProperty("type", this.activityType.ordinal());
      var7.addProperty("instance", this.instance);
      var6.add("activity", var7);
      var5.add("args", var6);
      return var5;
   }

   private boolean isNotNullOrEmpty(String var1) {
      return var1 != null && !var1.trim().isEmpty();
   }

   private static PartyPrivacy $default$privacy() {
      return PartyPrivacy.PRIVATE;
   }

   private static ActivityType $default$activityType() {
      return ActivityType.PLAYING;
   }

   public static DiscordRichPresence.DiscordRichPresenceBuilder builder() {
      return new DiscordRichPresence.DiscordRichPresenceBuilder();
   }

   private DiscordRichPresence() {
      this.privacy = $default$privacy();
      this.activityType = $default$activityType();
   }

   DiscordRichPresence(
      String var1,
      String var2,
      long var3,
      long var5,
      String var7,
      String var8,
      String var9,
      String var10,
      String var11,
      int var12,
      int var13,
      String var14,
      String var15,
      String var16,
      boolean var17,
      PartyPrivacy var18,
      ActivityType var19,
      List<DiscordRichPresence.RPCButton> var20
   ) {
      this.state = var1;
      this.details = var2;
      this.startTimestamp = var3;
      this.endTimestamp = var5;
      this.largeImageKey = var7;
      this.largeImageText = var8;
      this.smallImageKey = var9;
      this.smallImageText = var10;
      this.partyId = var11;
      this.partySize = var12;
      this.partyMax = var13;
      this.matchSecret = var14;
      this.joinSecret = var15;
      this.spectateSecret = var16;
      this.instance = var17;
      this.privacy = var18;
      this.activityType = var19;
      this.buttons = var20;
   }

   public String getState() {
      return this.state;
   }

   public String getDetails() {
      return this.details;
   }

   public long getStartTimestamp() {
      return this.startTimestamp;
   }

   public long getEndTimestamp() {
      return this.endTimestamp;
   }

   public String getLargeImageKey() {
      return this.largeImageKey;
   }

   public String getLargeImageText() {
      return this.largeImageText;
   }

   public String getSmallImageKey() {
      return this.smallImageKey;
   }

   public String getSmallImageText() {
      return this.smallImageText;
   }

   public String getPartyId() {
      return this.partyId;
   }

   public int getPartySize() {
      return this.partySize;
   }

   public int getPartyMax() {
      return this.partyMax;
   }

   public String getMatchSecret() {
      return this.matchSecret;
   }

   public String getJoinSecret() {
      return this.joinSecret;
   }

   public String getSpectateSecret() {
      return this.spectateSecret;
   }

   public boolean isInstance() {
      return this.instance;
   }

   public PartyPrivacy getPrivacy() {
      return this.privacy;
   }

   public ActivityType getActivityType() {
      return this.activityType;
   }

   public List<DiscordRichPresence.RPCButton> getButtons() {
      return this.buttons;
   }

   public static class DiscordRichPresenceBuilder {
      private String state;
      private String details;
      private long startTimestamp;
      private long endTimestamp;
      private String largeImageKey;
      private String largeImageText;
      private String smallImageKey;
      private String smallImageText;
      private String partyId;
      private int partySize;
      private int partyMax;
      private String matchSecret;
      private String joinSecret;
      private String spectateSecret;
      private boolean instance;
      private boolean privacy$set;
      private PartyPrivacy privacy$value;
      private boolean activityType$set;
      private ActivityType activityType$value;
      private ArrayList<DiscordRichPresence.RPCButton> buttons;

      DiscordRichPresenceBuilder() {
      }

      public DiscordRichPresence.DiscordRichPresenceBuilder state(String var1) {
         this.state = var1;
         return this;
      }

      public DiscordRichPresence.DiscordRichPresenceBuilder details(String var1) {
         this.details = var1;
         return this;
      }

      public DiscordRichPresence.DiscordRichPresenceBuilder startTimestamp(long var1) {
         this.startTimestamp = var1;
         return this;
      }

      public DiscordRichPresence.DiscordRichPresenceBuilder endTimestamp(long var1) {
         this.endTimestamp = var1;
         return this;
      }

      public DiscordRichPresence.DiscordRichPresenceBuilder largeImageKey(String var1) {
         this.largeImageKey = var1;
         return this;
      }

      public DiscordRichPresence.DiscordRichPresenceBuilder largeImageText(String var1) {
         this.largeImageText = var1;
         return this;
      }

      public DiscordRichPresence.DiscordRichPresenceBuilder smallImageKey(String var1) {
         this.smallImageKey = var1;
         return this;
      }

      public DiscordRichPresence.DiscordRichPresenceBuilder smallImageText(String var1) {
         this.smallImageText = var1;
         return this;
      }

      public DiscordRichPresence.DiscordRichPresenceBuilder partyId(String var1) {
         this.partyId = var1;
         return this;
      }

      public DiscordRichPresence.DiscordRichPresenceBuilder partySize(int var1) {
         this.partySize = var1;
         return this;
      }

      public DiscordRichPresence.DiscordRichPresenceBuilder partyMax(int var1) {
         this.partyMax = var1;
         return this;
      }

      public DiscordRichPresence.DiscordRichPresenceBuilder matchSecret(String var1) {
         this.matchSecret = var1;
         return this;
      }

      public DiscordRichPresence.DiscordRichPresenceBuilder joinSecret(String var1) {
         this.joinSecret = var1;
         return this;
      }

      public DiscordRichPresence.DiscordRichPresenceBuilder spectateSecret(String var1) {
         this.spectateSecret = var1;
         return this;
      }

      public DiscordRichPresence.DiscordRichPresenceBuilder instance(boolean var1) {
         this.instance = var1;
         return this;
      }

      public DiscordRichPresence.DiscordRichPresenceBuilder privacy(PartyPrivacy var1) {
         this.privacy$value = var1;
         this.privacy$set = true;
         return this;
      }

      public DiscordRichPresence.DiscordRichPresenceBuilder activityType(ActivityType var1) {
         this.activityType$value = var1;
         this.activityType$set = true;
         return this;
      }

      public DiscordRichPresence.DiscordRichPresenceBuilder button(DiscordRichPresence.RPCButton var1) {
         if (this.buttons == null) {
            this.buttons = new ArrayList<>();
         }

         this.buttons.add(var1);
         return this;
      }

      public DiscordRichPresence.DiscordRichPresenceBuilder buttons(Collection<? extends DiscordRichPresence.RPCButton> var1) {
         if (var1 == null) {
            throw new NullPointerException("buttons cannot be null");
         }

         if (this.buttons == null) {
            this.buttons = new ArrayList<>();
         }

         this.buttons.addAll(var1);
         return this;
      }

      public DiscordRichPresence.DiscordRichPresenceBuilder clearButtons() {
         if (this.buttons != null) {
            this.buttons.clear();
         }

         return this;
      }

      public DiscordRichPresence build() {
         List var1 = switch (this.buttons == null ? 0 : this.buttons.size()) {
            case 0 -> Collections.emptyList();
            case 1 -> Collections.singletonList(this.buttons.get(0));
            default -> Collections.unmodifiableList(new ArrayList<>(this.buttons));
         };
         PartyPrivacy var2 = this.privacy$value;
         if (!this.privacy$set) {
            var2 = DiscordRichPresence.$default$privacy();
         }

         ActivityType var3 = this.activityType$value;
         if (!this.activityType$set) {
            var3 = DiscordRichPresence.$default$activityType();
         }

         return new DiscordRichPresence(
            this.state,
            this.details,
            this.startTimestamp,
            this.endTimestamp,
            this.largeImageKey,
            this.largeImageText,
            this.smallImageKey,
            this.smallImageText,
            this.partyId,
            this.partySize,
            this.partyMax,
            this.matchSecret,
            this.joinSecret,
            this.spectateSecret,
            this.instance,
            var2,
            var3,
            var1
         );
      }

      @Override
      public String toString() {
         return "DiscordRichPresence.DiscordRichPresenceBuilder(state="
            + this.state
            + ", details="
            + this.details
            + ", startTimestamp="
            + this.startTimestamp
            + ", endTimestamp="
            + this.endTimestamp
            + ", largeImageKey="
            + this.largeImageKey
            + ", largeImageText="
            + this.largeImageText
            + ", smallImageKey="
            + this.smallImageKey
            + ", smallImageText="
            + this.smallImageText
            + ", partyId="
            + this.partyId
            + ", partySize="
            + this.partySize
            + ", partyMax="
            + this.partyMax
            + ", matchSecret="
            + this.matchSecret
            + ", joinSecret="
            + this.joinSecret
            + ", spectateSecret="
            + this.spectateSecret
            + ", instance="
            + this.instance
            + ", privacy$value="
            + this.privacy$value
            + ", activityType$value="
            + this.activityType$value
            + ", buttons="
            + this.buttons
            + ")";
      }
   }

   public static class RPCButton {
      private final String label;
      private final String url;

      public boolean isValid() {
         return this.label != null && !this.label.isEmpty() && this.url != null && !this.url.isEmpty();
      }

      public JsonObject toJson() {
         JsonObject var1 = new JsonObject();
         var1.addProperty("label", this.label.substring(0, Math.min(this.label.length(), 32)));
         var1.addProperty("url", this.url);
         return var1;
      }

      private RPCButton(String var1, String var2) {
         this.label = var1;
         this.url = var2;
      }

      public static DiscordRichPresence.RPCButton of(String var0, String var1) {
         return new DiscordRichPresence.RPCButton(var0, var1);
      }

      public String getLabel() {
         return this.label;
      }

      public String getUrl() {
         return this.url;
      }
   }
}
