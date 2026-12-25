package org.zenith.client.screens.nlgui.elements;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.ToIntFunction;
import net.minecraft.block.AbstractFurnaceBlock;
import net.minecraft.block.AirBlock;
import net.minecraft.block.BarrelBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.CrafterBlock;
import net.minecraft.block.DispenserBlock;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.block.HopperBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.SpawnerBlock;
import net.minecraft.block.TrialSpawnerBlock;
import net.minecraft.block.VaultBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix3x2fStack;
import org.zenith.Color;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Il111IlI1lI1I1IIIl11lll11l1I;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.TextBox;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.HoverInfo;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.MojangApi;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public final class BlockPicker {
   private static final float TOP_PAD = 2.0F;
   private static final float BOTTOM_PAD = 6.0F;
   private static final float GAP = 4.0F;
   private static final float SEARCH_HEIGHT = 11.0F;
   private static final float FOOTER_HEIGHT = 6.0F;
   private static final float PANEL_PAD = 2.0F;
   private static final float PANEL_ROUND = 3.0F;
   private static final float LANE = 3.0F;
   private static final float CELL_MIN = 15.0F;
   private static final float CELL_GAP = 2.0F;
   private static final float CELL_ROUND = 2.5F;
   private static final int VISIBLE_ROWS = 5;
   private static final float ICON = 12.0F;
   private static final float BADGE = 4.0F;
   private static final float SUMMARY_ICON = 7.0F;
   private static final float SUMMARY_STEP = 5.0F;
   private static final int SUMMARY_LIMIT = 3;
   private static final float SCROLL_SPEED = 18.0F;
   private static final long POP_MS = 260L;
   public static final float SUMMARY_WIDTH = 17.0F;
   private static final BlockPicker.Filter[] FILTERS = BlockPicker.Filter.values();
   private static final String[] BLOCK_FILTERS = new String[]{
      "gui.blocks.filter.all", "gui.blocks.filter.selected", "gui.blocks.filter.ores", "gui.blocks.filter.storage", "gui.blocks.filter.special"
   };
   private static final String[] ITEM_FILTERS = new String[]{
      "gui.items.filter.all", "gui.items.filter.selected", "gui.items.filter.custom", "gui.items.filter.gear", "gui.items.filter.valuable"
   };
   private static final Set<String> NO_ITEM_KEYS = Set.of("water", "lava", "fire", "soul_fire", "nether_portal", "end_portal", "end_gateway");
   private static final Set<String> STORAGE_KEYS = Set.of("decorated_pot", "chiseled_bookshelf", "brewing_stand", "lectern", "jukebox");
   private static final Set<String> SPECIAL_KEYS = Set.of(
      "nether_portal",
      "end_portal",
      "end_portal_frame",
      "end_gateway",
      "beacon",
      "conduit",
      "respawn_anchor",
      "lodestone",
      "enchanting_table",
      "anvil",
      "chipped_anvil",
      "damaged_anvil",
      "budding_amethyst",
      "suspicious_sand",
      "suspicious_gravel",
      "sculk_shrieker",
      "sculk_catalyst",
      "reinforced_deepslate",
      "dragon_egg",
      "dragon_head",
      "bedrock",
      "crying_obsidian",
      "heavy_core",
      "creaking_heart"
   );
   private static final Set<String> VALUABLE_ITEM_KEYS = Set.of(
      "gold_ingot",
      "gold_block",
      "golden_apple",
      "golden_carrot",
      "experience_bottle",
      "end_crystal",
      "ender_pearl",
      "player_head",
      "obsidian",
      "respawn_anchor",
      "glowstone",
      "iron_block",
      "lapis_block",
      "redstone_block",
      "ancient_debris",
      "blaze_rod",
      "shulker_shell"
   );
   private static BlockPicker.Catalog blockCatalog;
   private static BlockPicker.Catalog itemCatalog;
   private static int catalogGeneration;
   private static BlockPicker focused;
   private final Il111IlI1lI1I1IIIl11lll11l1I setting;
   private final String[] filterLabels;
   private final ChipStrip chips;
   private final Scrollbar scrollbar = new Scrollbar();
   private final Animation focusAnimation = new Animation(160L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private final Map<String, BlockPicker.Cell> cells = new HashMap<>();
   private final List<BlockPicker.Cell> drawnCells = new ArrayList<>();
   private TextBox search;
   private BlockPicker.Filter filter = BlockPicker.Filter.ALL;
   private BlockPicker.Catalog ownCatalog;
   private BlockPicker.Catalog ownBase;
   private List<BlockPicker.Entry> shown = List.of();
   private String shownQuery;
   private BlockPicker.Filter shownFilter;
   private int shownGeneration = -1;
   private float scroll;
   private float scrollTarget;
   private float maxScroll;
   private long lastFrameNanos;
   private int columns = 1;
   private float cell = 15.0F;
   private int summaryVersion = -1;
   private final List<BlockPicker.Entry> summary = new ArrayList<>();
   private MojangApi bounds;
   private MojangApi searchBounds;
   private MojangApi clearBounds;
   private MojangApi viewBounds;
   private MojangApi selectShownBounds;
   private MojangApi resetBounds;
   private static final int __avt = __aetherealVaultGate();

   private void renderFooter(
      org.zenith.utility.render.display.base.Animation var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8
   ) {
      Font var9 = Fonts.NEW_MEDIUM.getFont(4.0F);
      Color var10 = var8.getTextTertiary().lI11lIl11Il11111llll();
      int var11 = this.setting.ll1l1l1I1l1II111l1IIllIl1lI1I().size();
      String var12 = HoverInfo.spaced((translate("gui.blocks.selected") + " " + var11).toUpperCase(Locale.ROOT));
      var1.drawText(var9, var12, var4, var5, (var11 > 0 ? var8.getTextSecondary().lI11lIl11Il11111llll() : var10).I1lllIIlIlll(var7));
      float var13 = var4 + var6;
      this.resetBounds = null;
      this.selectShownBounds = null;
      if (var11 > 0) {
         this.resetBounds = this.footerButton(var1, var9, translate("gui.blocks.clear"), var13, var5, var2, var3, var7, var8);
         var13 = this.resetBounds.WeatherRenderer() - 6.0F;
      }

      boolean var14 = !this.shownQuery.isEmpty()
         || this.filter == BlockPicker.Filter.GROUP1
         || this.filter == BlockPicker.Filter.GROUP2
         || this.filter == BlockPicker.Filter.GROUP3;
      if (var14 && this.hasUnselectedShown()) {
         float var15 = var4 + var9.width(var12) + 6.0F;
         MojangApi var16 = footerRect(var9, translate("gui.blocks.selectShown"), var13, var5);
         if (var16.WeatherRenderer() >= var15) {
            this.selectShownBounds = this.footerButton(var1, var9, translate("gui.blocks.selectShown"), var13, var5, var2, var3, var7, var8);
         }
      }
   }

   private BlockPicker.Catalog catalog() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (!this.setting.lIIIIIIll1l()) {
         return blockCatalog();
      }

      BlockPicker.Catalog var1 = itemCatalog();
      if (this.setting.l11I11l1l1IlI1l1l11I1lllll1().isEmpty()) {
         return var1;
      }

      if (this.ownCatalog != null && this.ownBase == var1) {
         return this.ownCatalog;
      }

      ArrayList var2 = new ArrayList();
      HashMap var3 = new HashMap();

      for (Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl var5 : this.setting.l11I11l1l1IlI1l1l11I1lllll1()) {
         String var6 = translate(var5.name());
         String var7 = translate(var5.description());
         BlockPicker.Entry var8 = new BlockPicker.Entry(
            var5.key(),
            null,
            var5.I11lI1II1().getDefaultStack(),
            var6,
            (var6 + " " + var5.key().replace('_', ' ')).toLowerCase(Locale.ROOT),
            var7,
            true,
            false,
            false
         );
         var2.add(var8);
         var3.put(var8.key(), var8);
      }

      var2.addAll(var1.entries());
      var3.putAll(var1.byKey());
      this.ownBase = var1;
      this.ownCatalog = new BlockPicker.Catalog(var2, var3, var1.language(), ++catalogGeneration);
      return this.ownCatalog;
   }

   private static Set<String> keysOf(List<BlockPicker.Entry> var0) {
      HashSet var1 = new HashSet();

      for (BlockPicker.Entry var3 : var0) {
         var1.add(var3.key());
      }

      return var1;
   }

   private float viewHeight() {
      return 5.0F * this.cell + 8.0F;
   }

   private boolean matches(BlockPicker.Entry var1) {
      return switch (this.filter) {
         case ALL -> true;
         case SELECTED -> this.selected(var1);
         case GROUP1 -> var1.group1();
         case GROUP2 -> var1.group2();
         case GROUP3 -> var1.group3();
      };
   }

   private MojangApi footerButton(
      org.zenith.utility.render.display.base.Animation var1,
      Font var2,
      String var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      ZenithStyle var9
   ) {
      MojangApi var10 = footerRect(var2, var3, var4, var5);
      String var11 = HoverInfo.spaced(var3.toUpperCase(Locale.ROOT));
      boolean var12 = var10.contains(var6, var7);
      Color var13 = var12 ? var9.getPrimaryColor().lI11lIl11Il11111llll() : var9.getTextTertiary().lI11lIl11Il11111llll();
      var1.drawText(var2, var11, var10.WeatherRenderer(), var5, var13.I1lllIIlIlll(var8));
      if (var12) {
         var1.drawRect(var10.WeatherRenderer(), var5 + var2.height() + 0.8F, var10.width(), 0.5F, var13.I1lllIIlIlll(0.7F * var8));
      }

      return var10;
   }

   private void ensureSearch() {
      if (this.search == null) {
         this.search = new TextBox(new Vector2f(0.0F, 0.0F), Fonts.NEW_MEDIUM.getFont(5.01F), "", 0.0F);
         this.search.II1Il11l111II11IIl(TextBox.II1Il11l111II11IIl.Ri);
         this.search.setMaxLength(32);
      }
   }

   private static boolean isMouseInsideClip(org.zenith.utility.render.display.base.Animation var0, float var1, float var2) {
      ScreenRect var3 = var0.scissorStack.peekLast();
      if (var3 == null) {
         return true;
      }

      Matrix3x2fStack var4 = var0.getMatrices();
      float var5 = var4.m00() * var1 + var4.m10() * var2 + var4.m20();
      float var6 = var4.m01() * var1 + var4.m11() * var2 + var4.m21();
      return var5 >= var3.getLeft() && var5 < var3.getRight() && var6 >= var3.getTop() && var6 < var3.getBottom();
   }

   private static BlockPicker.Catalog itemCatalog() {
      String var0 = MinecraftClient.getInstance().getLanguageManager().getLanguage();
      if (itemCatalog != null && Objects.equals(var0, itemCatalog.language())) {
         return itemCatalog;
      }

      ArrayList var1 = new ArrayList();
      HashMap var2 = new HashMap();

      for (Item var4 : Registries.ITEM) {
         if (var4 != Items.AIR) {
            String var5 = Il111IlI1lI1I1IIIl11lll11l1I.II1Il11l111II11IIl(var4);
            if (!var2.containsKey(var5)) {
               ItemStack var6 = var4.getDefaultStack();
               String var7 = var6.getName().getString();
               String var8 = (var7 + " " + var5.replace('_', ' ')).toLowerCase(Locale.ROOT);
               boolean var9 = var6.isDamageable() || var6.contains(DataComponentTypes.EQUIPPABLE);
               boolean var10 = var6.getRarity() != Rarity.COMMON
                  || VALUABLE_ITEM_KEYS.contains(var5)
                  || var5.contains("diamond")
                  || var5.contains("netherite")
                  || var5.contains("emerald")
                  || var5.endsWith("shulker_box");
               String var11 = var5.indexOf(58) >= 0 ? var5 : "minecraft:" + var5;
               BlockPicker.Entry var12 = new BlockPicker.Entry(var5, null, var6, var7, var8, var11, false, var9, var10);
               var1.add(var12);
               var2.put(var5, var12);
            }
         }
      }

      itemCatalog = new BlockPicker.Catalog(var1, var2, var0, ++catalogGeneration);
      return itemCatalog;
   }

   public boolean keyPressed(int var1, int var2, int var3) {
      if (this.search != null && this.search.isSelected()) {
         boolean var4 = this.search.keyPressed(var1, var2, var3);
         if (!this.search.isSelected() && focused == this) {
            focused = null;
         }

         return var4;
      } else {
         return false;
      }
   }

   private static ItemStack iconOf(Block var0) {
      Item var1 = var0.asItem();
      if (var1 != Items.AIR) {
         return var1.getDefaultStack();
      }

      Item var2 = var0 == Blocks.WATER
         ? Items.WATER_BUCKET
         : (
            var0 == Blocks.LAVA
               ? Items.LAVA_BUCKET
               : (
                  var0 == Blocks.FIRE
                     ? Items.FLINT_AND_STEEL
                     : (
                        var0 == Blocks.SOUL_FIRE
                           ? Items.SOUL_TORCH
                           : (var0 == Blocks.END_PORTAL ? Items.ENDER_EYE : (var0 == Blocks.END_GATEWAY ? Items.ENDER_PEARL : null))
                     )
               )
         );
      return var2 == null ? null : var2.getDefaultStack();
   }

   public boolean mouseScrolled(double var1, double var3, double var5) {
      if (this.viewBounds != null && this.viewBounds.contains(var1, var3) && var5 != 0.0) {
         if ((!(var5 > 0.0) || !(this.scrollTarget <= 0.01F)) && (!(var5 < 0.0) || !(this.scrollTarget >= this.maxScroll - 0.01F))) {
            this.scrollTarget = MathHelper.clamp(this.scrollTarget - (float)var5 * (this.cell + 2.0F) * 1.5F, 0.0F, this.maxScroll);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void render(
      org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6, float var7
   ) {
      ZenithStyle var8 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      if (var8 != null && !(var7 <= 0.001F) && !(var6 <= 0.0F)) {
         this.ensureSearch();
         this.refresh(false);
         this.layout(var6);
         this.bounds = new MojangApi(var4, var5, var6, this.height(var6));
         boolean var9 = isMouseInsideClip(var1, var2, var3);
         float var10 = var9 ? var2 : Float.NaN;
         float var11 = var9 ? var3 : Float.NaN;
         float var12 = var5 + 2.0F;
         this.renderSearch(var1, var10, var11, var4, var12, var6, var7, var8);
         float var13 = var12 + 11.0F + 4.0F;
         int var14 = var9 ? (int)Math.floor(var2) : -1073741824;
         int var15 = var9 ? (int)Math.floor(var3) : -1073741824;
         this.chips.render(var1, var14, var15, var4, var13, var6, this.filter.ordinal(), var7, var8);
         if (this.chips.hovered() >= 0) {
            HoverInfo.request(this.chips.label(this.chips.hovered()), translate(this.filterLabels[this.chips.hovered()] + ".desc"));
         }

         float var16 = var13 + this.chips.height(var6) + 4.0F;
         float var17 = this.viewHeight() + 4.0F;
         this.renderGrid(var1, var10, var11, var4, var16, var6, var17, var7, var8);
         this.renderFooter(var1, var10, var11, var4, var16 + var17 + 4.0F, var6, var7, var8);
      }
   }

   public boolean onMouseDragged(double var1) {
      float var3 = this.scrollbar.onMouseDragged(var1);
      if (Float.isNaN(var3)) {
         return false;
      }

      this.scrollTarget = -var3;
      return true;
   }

   public boolean charTyped(char var1, int var2) {
      return this.search != null && this.search.isSelected() && this.search.charTyped(var1, var2);
   }

   private static BlockPicker.Catalog blockCatalog() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      String var0 = MinecraftClient.getInstance().getLanguageManager().getLanguage();
      if (blockCatalog != null && Objects.equals(var0, blockCatalog.language())) {
         return blockCatalog;
      }

      ArrayList var1 = new ArrayList();
      HashMap var2 = new HashMap();

      for (Block var4 : Registries.BLOCK) {
         if (!(var4 instanceof AirBlock)) {
            Identifier var5 = Registries.BLOCK.getId(var4);
            if ("minecraft".equals(var5.getNamespace())) {
               String var6 = var4.getTranslationKey().replace("block.minecraft.", "");
               if (!var2.containsKey(var6)) {
                  ItemStack var7 = iconOf(var4);
                  if (var7 != null || NO_ITEM_KEYS.contains(var6)) {
                     String var8 = var4.getName().getString();
                     String var9 = (var8 + " " + var6.replace('_', ' ')).toLowerCase(Locale.ROOT);
                     BlockPicker.Entry var10 = new BlockPicker.Entry(
                        var6, var4, var7, var8, var9, "minecraft:" + var6, isOre(var4, var6), isStorage(var4, var6), isSpecial(var4, var6)
                     );
                     var1.add(var10);
                     var2.put(var6, var10);
                  }
               }
            }
         }
      }

      blockCatalog = new BlockPicker.Catalog(var1, var2, var0, ++catalogGeneration);
      return blockCatalog;
   }

   public static BlockPicker.Catalog footerButton() {
      return null;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public float height(float var1) {
      this.layout(var1);
      return 17.0F + this.chips.height(var1) + 4.0F + this.viewHeight() + 4.0F + 4.0F + 6.0F + 6.0F;
   }

   private void renderSearch(
      org.zenith.utility.render.display.base.Animation var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      ZenithStyle var8
   ) {
      this.searchBounds = new MojangApi(var4, var5, var6, 11.0F);
      boolean var9 = this.search.isSelected();
      float var10 = this.focusAnimation.II1Il11l111II11IIl(var9 ? 1.0F : 0.0F);
      boolean var11 = this.searchBounds.contains(var2, var3);
      Color var12 = var8.getPrimaryColor().lI11lIl11Il11111llll();
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var13 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.5F);
      var1.drawRoundedRect(var4, var5, var6, 11.0F, var13, var8.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var7 * (var11 ? 3.5F : 2.5F)));
      Color var14 = var8.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(4.0F).IllI1l1l1(var12.I1lllIIlIlll(0.8F), var10);
      var1.drawRoundedBorder(var4, var5, var6, 11.0F, 0.1F, var13, var14.I1lllIIlIlll(var7));
      float var15 = 5.0F;
      Color var16 = var8.getTextTertiary().lI11lIl11Il11111llll().IllI1l1l1(var12, var10);
      MenuGlyph.SEARCH.svg().draw(var1, var4 + 3.5F, var5 + (11.0F - var15) / 2.0F, var15, var16.I1lllIIlIlll(var7));
      Font var17 = Fonts.NEW_MEDIUM.getFont(5.01F);
      float var18 = var4 + 3.5F + var15 + 3.0F;
      boolean var19 = this.search.isEmpty();
      float var20 = 4.0F;
      this.clearBounds = var19 ? null : new MojangApi(var4 + var6 - 11.0F, var5, 11.0F, 11.0F);
      float var21 = var19 ? var4 + var6 - 3.5F : this.clearBounds.WeatherRenderer();
      this.search.l1l11lll1IIIlll11I1IIlI(translate(this.setting.lIIIIIIll1l() ? "gui.items.search" : "gui.blocks.search"));
      this.search.setWidth(Math.max(4.0F, var21 - var18));
      this.search
         .II1Il11l111II11IIl(
            var1,
            var18,
            var5 + (11.0F - var17.height()) / 2.0F,
            var8.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var7),
            var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var7)
         );
      if (this.clearBounds != null) {
         boolean var22 = this.clearBounds.contains(var2, var3);
         MenuGlyph.CLOSE
            .svg()
            .draw(
               var1,
               this.clearBounds.WeatherRenderer() + (this.clearBounds.width() - var20) / 2.0F,
               var5 + (11.0F - var20) / 2.0F,
               var20,
               (var22 ? var8.getTextEnable() : var8.getTextTertiary()).lI11lIl11Il11111llll().I1lllIIlIlll(var7)
            );
      }
   }

   public void open() {
      this.ensureSearch();
      this.refresh(true);
   }

   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (this.bounds != null && this.bounds.contains(var1, var3)) {
         this.ensureSearch();
         if (this.searchBounds != null && this.searchBounds.contains(var1, var3)) {
            if (this.clearBounds != null && this.clearBounds.contains(var1, var3)) {
               this.search.setText("");
               this.search.llIl1l1lII1IllIIlI1(0);
               II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(true);
            } else {
               this.search.onMouseClicked(var1, var3, var5);
            }

            this.search.I1lIl1II11ll111l1lI1Il(true);
            focused = this;
            return true;
         } else {
            this.blur();
            int var6 = this.chips.hovered();
            if (var6 >= 0 && var6 < FILTERS.length) {
               if (var5 == ll1111Il1l1l1lII111.vZ && FILTERS[var6] != this.filter) {
                  this.filter = FILTERS[var6];
                  this.refresh(true);
                  II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(false);
               }

               return true;
            } else {
               float var7 = this.scrollbar.onMouseClicked(var1, var3);
               if (this.scrollbar.isDragging()) {
                  if (!Float.isNaN(var7)) {
                     this.scrollTarget = -var7;
                  }

                  return true;
               } else if (this.viewBounds != null && this.viewBounds.contains(var1, var3)) {
                  if (var5 != ll1111Il1l1l1lII111.vZ && var5 != ll1111Il1l1l1lII111.wa) {
                     return true;
                  }

                  for (BlockPicker.Cell var11 : this.drawnCells) {
                     if (var11.bounds != null && var11.bounds.contains(var1, var3)) {
                        this.toggle(var11);
                        return true;
                     }
                  }

                  return true;
               } else {
                  if (var5 == ll1111Il1l1l1lII111.vZ && this.resetBounds != null && this.resetBounds.contains(var1, var3)) {
                     this.setting.clear();
                     II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(true);
                     return true;
                  }

                  if (var5 == ll1111Il1l1l1lII111.vZ && this.selectShownBounds != null && this.selectShownBounds.contains(var1, var3)) {
                     for (BlockPicker.Entry var9 : this.shown) {
                        if (!this.selected(var9)) {
                           this.setting.lI11lIlllIIlIIl1IlIll1II1(var9.key());
                        }
                     }

                     II1Il11l111II11IIl.l1I1IlllIlI().Animation().lIIIII1IIlIll1Il11();
                     return true;
                  } else {
                     return true;
                  }
               }
            }
         }
      } else {
         this.blur();
         return false;
      }
   }

   private void toggle(BlockPicker.Cell var1) {
      String var2 = var1.entry.key();
      boolean var3 = this.setting.contains(var2);
      if (var3) {
         this.setting.remove(var2);
      } else {
         this.setting.lI11lIlllIIlIIl1IlIll1II1(var2);
      }

      var1.popAt = System.currentTimeMillis();
      II1Il11l111II11IIl.l1I1IlllIlI().Animation().PotionItemFilter(var3);
   }

   private boolean selected(BlockPicker.Entry var1) {
      return this.setting.contains(var1.key());
   }

   public BlockPicker(Il111IlI1lI1I1IIIl11lll11l1I var1) {
      this.setting = var1;
      this.filterLabels = var1.lIIIIIIll1l() ? ITEM_FILTERS : BLOCK_FILTERS;
      this.chips = new ChipStrip(this.filterLabels);
   }

   private static MojangApi footerRect(Font var0, String var1, float var2, float var3) {
      String var4 = HoverInfo.spaced(var1.toUpperCase(Locale.ROOT));
      float var5 = var0.width(var4);
      return new MojangApi(var2 - var5, var3 - 2.0F, var5, 8.0F);
   }

   private void refresh(boolean var1) {
      BlockPicker.Catalog var2 = this.catalog();
      String var3 = this.search == null ? "" : this.search.getText().trim().toLowerCase(Locale.ROOT);
      boolean var4 = !var3.equals(this.shownQuery) || this.filter != this.shownFilter;
      if (var1 || var4 || this.shownGeneration != var2.generation()) {
         ArrayList var5 = new ArrayList();
         ArrayList var6 = new ArrayList();

         for (BlockPicker.Entry var8 : var2.entries()) {
            if (this.matches(var8) && (var3.isEmpty() || var8.search().contains(var3))) {
               (this.selected(var8) ? var5 : var6).add(var8);
            }
         }

         var5.addAll(var6);
         this.shown = var5;
         this.shownQuery = var3;
         this.shownFilter = this.filter;
         this.shownGeneration = var2.generation();
         this.cells.keySet().retainAll(keysOf(this.shown));
         if (var4 || var1) {
            this.scrollTarget = 0.0F;
            this.scroll = 0.0F;
         }
      }
   }

   private static void drawStack(
      org.zenith.utility.render.display.base.Animation var0, ItemStack var1, float var2, float var3, float var4, float var5
   ) {
      if (var1 != null && !var1.isEmpty() && !(var5 <= 0.6F)) {
         var0.getMatrices().pushMatrix();
         var0.getMatrices().translate(var2, var3);
         float var6 = var4 / 16.0F;
         var0.getMatrices().scale(var6, var6);
         var0.drawItem(var1, 0, 0);
         var0.getMatrices().popMatrix();
      }
   }

   private static boolean isOre(Block var0, String var1) {
      return var1.endsWith("_ore") || var0 == Blocks.ANCIENT_DEBRIS;
   }

   public void close() {
      this.blur();
      this.scrollbar.release();
   }

   public static void blurOutside(double var0, double var2) {
      BlockPicker var4 = focused;
      if (var4 != null && (var4.searchBounds == null || !var4.searchBounds.contains(var0, var2))) {
         var4.blur();
      }
   }

   public void onMouseReleased() {
      this.scrollbar.release();
   }

   private void renderGrid(
      org.zenith.utility.render.display.base.Animation var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      ZenithStyle var9
   ) {
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var10 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F);
      var1.drawRoundedRect(var4, var5, var6, var7, var10, var9.getFieldSurfaceBackground().lI11lIl11Il11111llll().I1lllIIlIlll(var8));
      var1.drawRoundedBorder(var4, var5, var6, var7, 0.35F, var10, var9.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(0.45F * var8));
      float var11 = var4 + 2.0F;
      float var12 = var5 + 2.0F;
      float var13 = var6 - 4.0F - 3.0F;
      float var14 = this.viewHeight();
      this.viewBounds = new MojangApi(var11, var12, var13, var14);
      float var15 = this.cell + 2.0F;
      int var16 = (this.shown.size() + this.columns - 1) / this.columns;
      float var17 = Math.max(0.0F, var16 * var15 - 2.0F);
      this.maxScroll = Math.max(0.0F, var17 - var14);
      this.scrollTarget = MathHelper.clamp(this.scrollTarget, 0.0F, this.maxScroll);
      long var18 = System.nanoTime();
      float var20 = this.lastFrameNanos == 0L ? 1.0F : Math.min(0.1F, (float)(var18 - this.lastFrameNanos) / 1.0E9F);
      this.lastFrameNanos = var18;
      this.scroll = this.scrollbar.isDragging()
         ? this.scrollTarget
         : this.scroll + (this.scrollTarget - this.scroll) * (1.0F - (float)Math.exp(-18.0F * var20));
      if (Math.abs(this.scrollTarget - this.scroll) < 0.05F) {
         this.scroll = this.scrollTarget;
      }

      this.drawnCells.clear();
      if (this.shown.isEmpty()) {
         Font var21 = Fonts.NEW_MEDIUM.getFont(5.01F);
         String var22 = translate(this.filter == BlockPicker.Filter.SELECTED && this.shownQuery.isEmpty() ? "gui.blocks.empty.selected" : "gui.blocks.empty");
         var22 = var21.clip(var22, var13 - 6.0F);
         var1.drawText(
            var21,
            var22,
            var11 + (var13 - var21.width(var22)) / 2.0F,
            var12 + (var14 - var21.height()) / 2.0F,
            var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var8)
         );
      } else {
         boolean var36 = this.viewBounds.contains(var2, var3);
         int var38 = Math.max(0, (int)Math.floor(this.scroll / var15));
         int var23 = Math.min(var16 - 1, (int)Math.ceil((this.scroll + var14) / var15));
         ToIntFunction var24 = this.setting.lI1IlIlIl111();
         long var25 = System.currentTimeMillis();
         var1.enableScissor(var11, var12, var11 + var13, var12 + var14);

         try {
            for (int var27 = var38 * this.columns; var27 < this.shown.size() && var27 < (var23 + 1) * this.columns; var27++) {
               BlockPicker.Entry var28 = this.shown.get(var27);
               BlockPicker.Cell var29 = this.cells.computeIfAbsent(var28.key(), var0 -> new BlockPicker.Cell());
               var29.entry = var28;
               float var30 = var11 + var27 % this.columns * var15;
               float var31 = var12 + var27 / this.columns * var15 - this.scroll;
               var29.bounds = new MojangApi(var30, var31, this.cell, this.cell);
               this.drawnCells.add(var29);
               boolean var32 = var36 && var29.bounds.contains(var2, var3);
               this.renderCell(var1, var29, var30, var31, var32, var24, var25, var8, var9);
            }
         } finally {
            var1.disableScissor();
         }
      }

      this.scrollbar
         .render(var1, var4 + var6 - 2.0F - 1.5F, var12, var14, var17, -this.scroll, var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var8 * 0.6F));
   }

   private static boolean isStorage(Block var0, String var1) {
      return var0 instanceof ChestBlock
         || var0 instanceof EnderChestBlock
         || var0 instanceof BarrelBlock
         || var0 instanceof ShulkerBoxBlock
         || var0 instanceof HopperBlock
         || var0 instanceof DispenserBlock
         || var0 instanceof AbstractFurnaceBlock
         || var0 instanceof CrafterBlock
         || STORAGE_KEYS.contains(var1);
   }

   private static String translate(String var0) {
      return II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var0);
   }

   private boolean hasUnselectedShown() {
      for (BlockPicker.Entry var2 : this.shown) {
         if (!this.selected(var2)) {
            return true;
         }
      }

      return false;
   }

   private static boolean isSpecial(Block var0, String var1) {
      return var0 instanceof SpawnerBlock || var0 instanceof TrialSpawnerBlock || var0 instanceof VaultBlock || SPECIAL_KEYS.contains(var1);
   }

   private void blur() {
      if (this.search != null) {
         this.search.I1lIl1II11ll111l1lI1Il(false);
      }

      if (focused == this) {
         focused = null;
      }
   }

   public float renderSummary(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4) {
      int var5 = this.setting.l1l1Il1I11IlI1I1l1IIl1l1111lIl();
      if (var5 != this.summaryVersion || this.summary.isEmpty() && !this.setting.ll1l1l1I1l1II111l1IIllIl1lI1I().isEmpty()) {
         this.summaryVersion = var5;
         this.summary.clear();
         Map var6 = this.catalog().byKey();

         for (Object var10 : this.setting.ll1l1l1I1l1II111l1IIllIl1lI1I().toArray()) {
            BlockPicker.Entry var11 = (BlockPicker.Entry)var6.get((String)var10);
            if (var11 != null && var11.icon() != null) {
               this.summary.add(var11);
               if (this.summary.size() >= 3) {
                  break;
               }
            }
         }
      }

      if (this.summary.isEmpty()) {
         return var2;
      }

      float var12 = var2 - 7.0F - 5.0F * (this.summary.size() - 1);

      for (int var13 = this.summary.size() - 1; var13 >= 0; var13--) {
         drawStack(var1, this.summary.get(var13).icon(), var12 + 5.0F * (this.summary.size() - 1 - var13), var3 - 3.5F, 7.0F, var4);
      }

      return var12;
   }

   private void layout(float var1) {
      float var2 = Math.max(15.0F, var1 - 4.0F - 3.0F);
      this.columns = Math.max(1, (int)((var2 + 2.0F) / 17.0F));
      this.cell = (var2 - 2.0F * (this.columns - 1)) / this.columns;
   }

   private void renderCell(
      org.zenith.utility.render.display.base.Animation var1,
      BlockPicker.Cell var2,
      float var3,
      float var4,
      boolean var5,
      ToIntFunction<Block> var6,
      long var7,
      float var9,
      ZenithStyle var10
   ) {
      BlockPicker.Entry var11 = var2.entry;
      boolean var12 = this.selected(var11);
      float var13 = var2.hover.II1Il11l111II11IIl(var5 ? 1.0F : 0.0F);
      float var14 = var2.selection.II1Il11l111II11IIl(var12 ? 1.0F : 0.0F);
      Color var15 = var10.getPrimaryColor().lI11lIl11Il11111llll();
      Color var16 = var10.getTextEnable().lI11lIl11Il11111llll();
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var17 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.5F);
      var1.drawRoundedRect(
         var3,
         var4,
         this.cell,
         this.cell,
         var17,
         var10.getFieldSurfaceBackground()
            .lI11lIl11Il11111llll()
            .I1lllIIlIlll(2.5F)
            .IllI1l1l1(var16.CosmeticsCatalog(0.07F), var13)
            .I1lllIIlIlll(var9)
      );
      if (var14 > 0.01F) {
         var1.drawRoundedRect(var3, var4, this.cell, this.cell, var17, var15.CosmeticsCatalog(0.16F * var14 * var9));
         var1.drawRoundedBorder(var3, var4, this.cell, this.cell, 0.35F, var17, var15.CosmeticsCatalog((0.6F + 0.25F * var13) * var14 * var9));
      }

      if (var13 * (1.0F - var14) > 0.01F) {
         var1.drawRoundedBorder(var3, var4, this.cell, this.cell, 0.35F, var17, var16.CosmeticsCatalog(0.2F * var13 * (1.0F - var14) * var9));
      }

      float var18 = 0.0F;
      if (var2.popAt >= 0L) {
         float var19 = MathHelper.clamp((float)(var7 - var2.popAt) / 260.0F, 0.0F, 1.0F);
         var18 = MathHelper.sin(var19 * (float) Math.PI);
         if (var19 >= 1.0F) {
            var2.popAt = -1L;
         }
      }

      float var28 = 12.0F * (1.0F - 0.18F * var18 + 0.06F * var13);
      float var20 = var3 + (this.cell - var28) / 2.0F;
      float var21 = var4 + (this.cell - var28) / 2.0F - 0.6F * var13;
      int var22 = var6 != null && var11.block() != null ? var6.applyAsInt(var11.block()) : -1;
      if (var11.icon() != null) {
         drawStack(var1, var11.icon(), var20, var21, var28, var9);
      } else {
         float var23 = var28 * 0.1F;
         var1.drawRoundedRect(
            var20 + var23,
            var21 + var23,
            var28 - var23 * 2.0F,
            var28 - var23 * 2.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.0F),
            Color.Ill1lI1l1IlI1ll1llll(var22).CosmeticsCatalog(0.6F * var9)
         );
         Font var24 = Fonts.NEW_MEDIUM.getFont(5.5F);
         String var25 = var11.name().isEmpty() ? "?" : var11.name().substring(0, 1).toUpperCase(Locale.ROOT);
         var1.drawText(var24, var25, var20 + (var28 - var24.width(var25)) / 2.0F, var21 + (var28 - var24.height()) / 2.0F, var16.I1lllIIlIlll(var9));
      }

      if (this.setting.lIIIIIIll1l() && var11.group1()) {
         var1.drawRoundedRect(
            var3 + 1.2F, var4 + 1.2F, 2.0F, 2.0F, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(1.0F), var15.I1lllIIlIlll(var9)
         );
      }

      float var29 = Math.max(var14, var13 * 0.5F);
      if (var6 != null && var11.block() != null && var29 > 0.01F) {
         float var30 = (this.cell - 6.0F) * var29;
         var1.drawRoundedRect(
            var3 + (this.cell - var30) / 2.0F,
            var4 + this.cell - 1.6F,
            var30,
            0.8F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.4F),
            Color.Ill1lI1l1IlI1ll1llll(var22).CosmeticsCatalog(var9 * Math.max(0.5F, var14))
         );
      }

      if (var14 > 0.01F) {
         float var31 = 4.0F * (0.6F + 0.4F * var14);
         float var33 = var3 + this.cell - var31 - 0.8F;
         float var26 = var4 + 0.8F;
         var1.drawRoundedRect(
            var33, var26, var31, var31, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var31 / 2.0F), var15.I1lllIIlIlll(var14 * var9)
         );
         float var27 = var31 * 0.8F;
         MenuGlyph.CHECK
            .svg()
            .draw(
               var1,
               var33 + (var31 - var27) / 2.0F,
               var26 + (var31 - var27) / 2.0F,
               var27,
               Color.Sb.CosmeticsCatalog(0.85F * var14 * var9)
            );
      }

      if (var5) {
         String var32 = this.setting.lIIIIIIll1l() ? "gui.items.hint." : "gui.blocks.hint.";
         String var34 = translate(var32 + (var12 ? "remove" : "add"));
         HoverInfo.request(var11.name(), var11.hint() + " · " + var34);
      }
   }

   public static final class Catalog {
      private final List<BlockPicker.Entry> entries;
      private final Map<String, BlockPicker.Entry> byKey;
      private final String language;
      private final int generation;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "Catalog[" + "entries=" + this.entries + ", " + "byKey=" + this.byKey + ", " + "language=" + this.language + ", " + "generation=" + this.generation + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.entries, this.byKey, this.language, this.generation);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private Catalog(List<BlockPicker.Entry> var1, Map<String, BlockPicker.Entry> var2, String var3, int var4) {
         this.entries = var1;
         this.byKey = var2;
         this.language = var3;
         this.generation = var4;
      }
   }

   public static final class Cell {
      final Animation hover = new Animation(110L, 0.0F, Ill111IlI11l.ll1I1II1Il);
      final Animation selection = new Animation(170L, 0.0F, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
      long popAt = -1L;
      BlockPicker.Entry entry;
      MojangApi bounds;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class Entry {
      private final String key;
      private final Block block;
      private final ItemStack icon;
      private final String name;
      private final String search;
      private final String hint;
      private final boolean group1;
      private final boolean group2;
      private final boolean group3;
      private static final int __avt = 23070;

      private Entry(String var1, Block var2, ItemStack var3, String var4, String var5, String var6, boolean var7, boolean var8, boolean var9) {
         this.key = var1;
         this.block = var2;
         this.icon = var3;
         this.name = var4;
         this.search = var5;
         this.hint = var6;
         this.group1 = var7;
         this.group2 = var8;
         this.group3 = var9;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.key, this.block, this.icon, this.name, this.search, this.hint, this.group1, this.group2, this.group3);
      }

      public boolean toString() {
         return false;
      }

      public final String toString_R1() {
         return "Entry[" + "key=" + this.key + ", " + "block=" + this.block + ", " + "icon=" + this.icon + ", " + "name=" + this.name + ", " + "search=" + this.search + ", " + "hint=" + this.hint + ", " + "group1=" + this.group1 + ", " + "group2=" + this.group2 + ", " + "group3=" + this.group3 + "]";
      }
   }

   enum Filter {
      ALL,
      SELECTED,
      GROUP1,
      GROUP2,
      GROUP3;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
