package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.text.ClickEvent.SuggestCommand;
import net.minecraft.text.HoverEvent.ShowText;
import net.minecraft.util.Formatting;

public class III1lII1lI1llIlllIl11lI1I1I1l1 extends I1lllIIlIlll<III1lII1lI1llIlllIl11lI1I1I1l1.II1Il11l111II11IIl> implements Globals {
   private static final int __avt = 23070;

   public III1lII1lI1llIlllIl11lI1I1I1l1() {
      super("macros", "", (new TypeToken<ArrayList<III1lII1lI1llIlllIl11lI1I1I1l1.II1Il11l111II11IIl>>() {
         private static final int __avt = 0;

         private static int __aetherealVaultGate() {
            return 0;
         }
      }).getType(), ArrayList::new);
      EventManager.register(this);
   }

   public boolean I1IIIIl1lIIlI1Il1lIl1lIII1lI(String var1) {
      return this.IIIlIIllI1I1lI111I11lIl1lIIl(var1) != null;
   }

   public void II1Il11l111II11IIl(III1lII1lI1llIlllIl11lI1I1I1l1.II1Il11l111II11IIl var1) {
      this.items.add(var1);
   }

   public void II1Il11l111II11IIl(String var1, int var2, String var3) {
      this.items.add(new III1lII1lI1llIlllIl11lI1I1I1l1.II1Il11l111II11IIl(var1, var2, var3));
   }

   public III1lII1lI1llIlllIl11lI1I1I1l1.II1Il11l111II11IIl IIIlIIllI1I1lI111I11lIl1lIIl(String var1) {
      return this.items.stream().filter(var1x -> var1x.name().equalsIgnoreCase(var1)).findFirst().orElse(null);
   }

   @Override
   protected Gson createGson() {
      if (__avt == 23070) {
         return new GsonBuilder()
            .registerTypeAdapter(III1lII1lI1llIlllIl11lI1I1I1l1.II1Il11l111II11IIl.class, new III1lII1lI1llIlllIl11lI1I1I1l1.l1I1IlllIlI())
            .setPrettyPrinting()
            .create();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void IllllI1lIIIIl1I1lll111(String var1) {
      this.items.removeIf(var1x -> var1x.name().equalsIgnoreCase(var1));
   }

   private void l1I1IlllIlI(III1lII1lI1llIlllIl11lI1I1I1l1.II1Il11l111II11IIl var1) {
      if (var1.ll1Il11ll1l11l1lIl().startsWith("/")) {
         GC.player.networkHandler.sendChatCommand(var1.ll1Il11ll1l11l1lIl().substring(1));
      } else {
         GC.player.networkHandler.sendChatMessage(var1.ll1Il11ll1l11l1lIl());
      }
   }

   public boolean isEmpty() {
      if (__avt == 23070) {
         return this.items.isEmpty();
      } else {
         throw new IllegalStateException();
      }
   }

   public void clear() {
      this.items.clear();
   }

   @EventTarget
   public void onKey(KeyEvent var1) {
      if (GC.player != null) {
         for (III1lII1lI1llIlllIl11lI1I1I1l1.II1Il11l111II11IIl var3 : this.items) {
            if (var1.l1IIIIl1lII1IlIIIll1(var3.I1Il1I11IlI11())) {
               this.l1I1IlllIlI(var3);
            }
         }
      }
   }

   public static class II1Il11l111II11IIl {
      @SerializedName("name")
      private final String lllII11l1I1;
      @SerializedName("key")
      private final int Il1l1l1lIll11Il111IlIIlIIll;
      @SerializedName("command")
      private final String lIIIII1I1I1I1I11I11l1;
      private static final int __avt = 23070;

      public String name() {
         if (__avt == 23070) {
            return this.lllII11l1I1;
         } else {
            throw new IllegalStateException();
         }
      }

      public II1Il11l111II11IIl(String var1, int var2, String var3) {
         this.lllII11l1I1 = var1;
         this.Il1l1l1lIll11Il111IlIIlIIll = var2;
         this.lIIIII1I1I1I1I11I11l1 = var3;
      }

      public String ll1Il11ll1l11l1lIl() {
         return this.lIIIII1I1I1I1I11I11l1;
      }

      public Text toText() {
         String var1 = this.lllII11l1I1.replace("\"", "\\\"");
         MutableText var2 = Text.literal(" " + this.lllII11l1I1).formatted(new Formatting[]{Formatting.GOLD, Formatting.BOLD});
         MutableText var3 = Text.literal(" [  " + Type.KEYSYM.createFromCode(this.Il1l1l1lIll11Il111IlIIlIIll).getLocalizedText().getString() + "  ]")
            .formatted(Formatting.AQUA);
         MutableText var4 = Text.literal(" -> " + this.lIIIII1I1I1I1I11I11l1).formatted(Formatting.GRAY);
         MutableText var5 = Text.literal("  [Удалить]")
            .formatted(new Formatting[]{Formatting.RED, Formatting.BOLD})
            .styled(
               var2x -> var2x.withHoverEvent(new ShowText(Text.literal("Подставить команду удаления макроса " + this.lllII11l1I1)))
                  .withClickEvent(new SuggestCommand(".macro remove " + var1))
            );
         return Text.empty().append(var2).append(var3).append(var4).append(var5);
      }

      public int I1Il1I11IlI11() {
         if (__avt == 23070) {
            return this.Il1l1l1lIll11Il111IlIIlIIll;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static class l1I1IlllIlI
      implements JsonDeserializer<III1lII1lI1llIlllIl11lI1I1I1l1.II1Il11l111II11IIl>,
      JsonSerializer<III1lII1lI1llIlllIl11lI1I1I1l1.II1Il11l111II11IIl> {
      private static final int __avt = 23070;

      private static JsonElement getString(Object var0, java.lang.reflect.Type var1, JsonSerializationContext var2) {
         return null;
      }

      public III1lII1lI1llIlllIl11lI1I1I1l1.II1Il11l111II11IIl II1Il11l111II11IIl(
         JsonElement var1, java.lang.reflect.Type var2, JsonDeserializationContext var3
      ) throws JsonParseException {
         if (__avt == 23070) {
            JsonObject var4 = var1.getAsJsonObject();
            String var5 = getString(var4, "name", "");
            int var6 = getInt(var4, "key");
            String var7 = getString(var4, "command", "");
            return new III1lII1lI1llIlllIl11lI1I1I1l1.II1Il11l111II11IIl(var5, var6, var7);
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public JsonElement II1Il11l111II11IIl(III1lII1lI1llIlllIl11lI1I1I1l1.II1Il11l111II11IIl var1, java.lang.reflect.Type var2, JsonSerializationContext var3) {
         if (__avt == 23070) {
            JsonObject var4 = new JsonObject();
            var4.addProperty("name", var1.name());
            var4.addProperty("key", var1.I1Il1I11IlI11());
            var4.addProperty("command", var1.ll1Il11ll1l11l1lIl());
            return var4;
         } else {
            throw new IllegalStateException();
         }
      }

      private static String getString(JsonObject var0, String var1, String var2) {
         JsonElement var3 = var0.get(var1);
         return var3 != null && !var3.isJsonNull() ? var3.getAsString() : var2;
      }

      private static int getInt(JsonObject var0, String var1) {
         JsonElement var2 = var0.get(var1);
         if (var2 != null && !var2.isJsonNull()) {
            return var2.getAsInt();
         } else {
            throw new JsonParseException("Missing key " + var1);
         }
      }
   }
}
