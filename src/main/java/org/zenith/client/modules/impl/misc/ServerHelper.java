package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.particle.ExplosionSmokeParticle.Factory;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.entity.data.DataTracker.SerializedEntry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityTrackerUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.ParticleS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.particle.TintedParticleEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.ClickEvent.RunCommand;
import net.minecraft.text.ClickEvent.SuggestCommand;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.math.Direction.AxisDirection;
import org.apache.commons.lang3.StringUtils;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;
import org.zenith.Color;
import org.zenith.I111lIlIIll1III1IIII1;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.I1I1lll1lIII1Il1llll1;
import org.zenith.ModuleCategory;
import org.zenith.RenderState;
import org.zenith.IIlIlIl11II1I;
import org.zenith.Il1II11111lIl1l1lllllllI11I;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.IlIIl1l1Ill1;
import org.zenith.KeybindSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.l11I1lIll1III;
import org.zenith.KeyEvent;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.l1I1IlIlI11III1l111IllI11llIll;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.l1lII1IIl1lllll1II11l11IIl;
import org.zenith.l1lII1IllIII;
import org.zenith.BooleanSetting;
import org.zenith.Setting;
import org.zenith.Render2DEvent;
import org.zenith.PlayerTickEvent;
import org.zenith.lIlIIlI1IlllI11;
import org.zenith.ll1IIIII1I11l11;
import org.zenith.PlayerInputEvent;
import org.zenith.llIllll1I1I11IIII1II11Il;
import org.zenith.PacketEvent;
import org.zenith.ModeSetting;
import org.zenith.Render3DEvent;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.modules.impl.render.predictions.Predictions;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.mixin.accessors.MinecraftClientAccessor;
import org.zenith.utility.render.display.base.CustomDrawContext;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "ServerHelper", category = ModuleCategory.MISC, description = "module.serverhelper.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class ServerHelper extends Module {
   private static final long l1IIIl1llll11ll111IllllIl1lI1 = 2000L;
   private final LinkedHashMap<BlockPos, ServerHelper.lIIl11l111lIIl1ll> l1lIIIlll111l1Il11lIl = new LinkedHashMap<>();
   private final List<ServerHelper.IllI1l1l1> Illl11l11IIIlIll1lII11Il11 = new ArrayList<>();
   private final List<ServerHelper.l1lll11l1l> II1IllIl1l1l111II11llI11lI111 = new ArrayList<>();
   private final List<ServerHelper.l1I1IlllIlI> I111Il11Ill1II1lI1 = new ArrayList<>();
   private final Map<Integer, ServerHelper.II1Il11l111II11IIl> I1ll11l1l1Ill = new ConcurrentHashMap<>();
   private final Map<BlockPos, Boolean> lll1I11I1IlIIll = new HashMap<>();
   private final Map<BlockPos, Boolean> lllIII1lllIl11IllIlll1I1Il = new HashMap<>();
   private static final long ll1l11lIIIIll1l11IIlI = 1000L;
   private final Map<BlockPos, Long> IlIII1III11II1I1I1Il1I1lIlI = new HashMap<>();
   private final Map<BlockPos, Long> IlIl11l1l1llI1ll = new HashMap<>();
   public static final ServerHelper lIIl1l11IllIll1l11lI1ll1II = new ServerHelper();
   private final ModeSetting serverMode = new ModeSetting(
      "module.serverHelper.serverMode", "module.serverHelper.serverMode.desc", "Auto", "HolyWorld", "FunTime", "ReallyWorld"
   );
   private final BooleanSetting consumablesSetting = new BooleanSetting(
      "module.serverHelper.consumablesSetting",
      "module.serverHelper.consumablesSetting.desc",
      true,
      () -> this.llll1Il1lll1l1l1IlI11lI1l1I1I() || this.IIlI1IIII1IIl1ll1lIl()
   );
   private final ModeSetting trapSounds = new ModeSetting(
      "module.serverHelper.trapSounds",
      "module.serverHelper.trapSounds.desc",
      () -> this.consumablesSetting.isEnabled() && this.llll1Il1lll1l1l1IlI11lI1l1I1I(),
      "module.serverHelper.trapSounds.funtime",
      "module.serverHelper.trapSounds.spookytime"
   );
   private final ModeSetting itemDetection = new ModeSetting(
      "module.serverHelper.itemDetection",
      "module.serverHelper.itemDetection.desc",
      this::llll1Il1lll1l1l1IlI11lI1l1I1I,
      "module.serverHelper.itemDetection.attribute",
      "module.serverHelper.itemDetection.name"
   );
   private final BooleanSetting bulldozerProjection = new BooleanSetting(
      "module.serverHelper.bulldozerProjection", "module.serverHelper.bulldozerProjection.desc", true, this::llll1Il1lll1l1l1IlI11lI1l1I1I
   );
   private final BooleanSetting autoPointSetting = new BooleanSetting(
      "module.serverHelper.autoPointSetting", "module.serverHelper.autoPointSetting.desc", true, this::llll1Il1lll1l1l1IlI11lI1l1I1I
   );
   private final BooleanSetting hitDisplaySetting = new BooleanSetting(
      "module.serverHelper.hitDisplaySetting", "module.serverHelper.hitDisplaySetting.desc", true, this::IIlI1IIII1IIl1ll1lIl
   );
   private final KeybindSetting shulkerKey = new KeybindSetting(
      "module.serverHelper.shulkerKey", "module.serverHelper.shulkerKey.desc", -1, this::IIlI1IIII1IIl1ll1lIl
   );
   private final BooleanSetting closeMenu = new BooleanSetting(
      "module.serverHelper.closeMenu", "module.serverHelper.closeMenu.desc", false, this::Illll11Il1lll1II1IIII
   );
   private final BooleanSetting chatFilter = new BooleanSetting(
      "module.serverHelper.chatFilter", "module.serverHelper.chatFilter.desc", false, this::Illll11Il1lll1II1IIII
   );
   private final BooleanSetting autoFixAll = new BooleanSetting(
      "module.serverHelper.autoFixAll", "module.serverHelper.autoFixAll.desc", false, this::Illll11Il1lll1II1IIII
   );
   private final BooleanSetting antiFlyRadius = new BooleanSetting(
      "module.serverHelper.antiFlyRadius", "module.serverHelper.antiFlyRadius.desc", false, this::Illll11Il1lll1II1IIII
   );
   private static final String lIIIllIlll1lI1lI11 = "ꈁꀀꈂꌁꈂꀁ§0ꈃꄀ";
   private static final float IlIIl1IllIll = 16.0F;
   private static final long ll1llI11I1l11II = 2000L;
   private static final Pattern l11IlIIlIIIl11lIl = Pattern.compile(
      "(?<![\\p{L}\\range])(?:акриен(?:а|у|ом|е|чик)?|рич(?:а|у|ом|ей|е)?|ньюкод(?:ом|а|у|ами|ик|е)?|экспенсив(?:ом|а|у|ами|е)?|импакт(?:ом|а|у|ами|ик|е)?|экселлент(?:ом|а|у|ами|ик|е)?|экселент(?:ом|а|у|ами|ик)?|катлаван(?:ом|а|у|ами|чик)?|катлован(?:ом|а|у|ами|чик)?|целестиал(?:ом|а|у|ами|е)?|целк(?:ой|а|у|ами|очка|е)?|матикс(?:ом|а|у|ами|е)?|инерти(?:я|ей|ю|ями|е)?|эксп(?:а|ой|ою|у|уличка|е)?|флюгер(?:ом|а|у|ами)?|рикер(?:а|у|ом|очек)?|фанпе(?:й|ю|я|ем|е|йчик)?|вексайд(?:ом|а|у|ами|ик|е)?|нурсултан(?:а|у|е|ом|чик)?|нурик(?:а|у|ом|е)?|нурлан(?:а|у|ом|чик|е)?|векс(?:ом|у|а|ами|ик|е)?|релейк(?:ом|у|а|ами|е)?|арбуз(?:ом|а|у|ами|ик|е)?|вилд(?:ом|у|а|ами|ик|е)?|фантайм(?:е|а|у)?|холик(?:е|а|у)?|холиворлд(?:а|у|е)?|рокстар(?:ом|а|у|ами|чик|е)?|рогалик(?:а|у|ом|е)?|тандерхак(?:ом|у|и|ами|а|е)?|ликвидбаунс(?:а|у|ами|е)?|expensive|celestial|newcode|arbuz|akrien|nursultan|relake|wild|wurst|catlovan|excellent|rockstar|catlavan|impact|matix|inertia|wexside|wex|nurik|nurlan|rich|funpay|fluger|riker|funtime|holyworld|wwe|hvh|rogalik|thunderhack|liquidbounce)(?![\\p{L}\\range])",
      66
   );
   private final IlI11lIIlIl1Il1I1lI II1l111lIll1IlII11IlIIl11 = new IlI11lIIlIl1Il1I1lI();
   private boolean lIIIl11l1I1lIIll1IlII111;
   private final IlIIl1l1Ill1 IlIl11lI1lI1lI = new IlIIl1l1Ill1();
   private static final double llI1I11IIll = 0.28;
   private static final int lIIl1l11IIlIlI11I1l1111l1l1 = new Color(40, 255, 180, 90).getRGB();
   private Box lIlIl1111II11l1;
   private Slot l11I11l1l11lll1llIlIIIIl = null;
   private final IlI11lIIlIl1Il1I1lI IIlI1lI1I = new IlI11lIIlIl1Il1I1lI();
   private static final int __avt = __aetherealVaultGate();

   private boolean l1l1I1I1II1Il1l1lI(BlockPos var1) {
      long var2 = System.currentTimeMillis();
      if (this.IlIl11l1l1llI1ll.containsKey(var1) && var2 - this.IlIl11l1l1llI1ll.get(var1) < 1000L) {
         return this.lllIII1lllIl11IllIlll1I1Il.get(var1);
      }

      boolean var4 = this.Il1lI1l1I1II1I1IIIllI(var1);
      this.lllIII1lllIl11IllIlll1I1Il.put(var1, var4);
      this.IlIl11l1l1llI1ll.put(var1, var2);
      return var4;
   }

   @EventTarget
   public void II1Il11l111II11IIl(IIlIlIl11II1I var1) {
      if (var1.I1lll1IlllI1l1IlIl11ll11() && this.chatFilter.isEnabled() && this.Illll11Il1lll1II1IIII()) {
         String var2 = var1.getMessage();
         if (var2 != null && !var2.startsWith(".")) {
            if (l11IlIIlIIIl11lIl.matcher(var2).find()) {
               var1.cancel();
               I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("В сообщении запретное для RW слово — отправка отменена");
            }
         }
      }
   }

   private boolean lI11II1lI11llI1I1lIIl(BlockPos var1) {
      int var2 = 0;

      for (BlockPos var4 : IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(var1, 2.0F)) {
         if (lIlIIlI1IlllI11.IlIlII1l1lI1I1l1III1llllI1111(var4.toCenterPos(), var1.toCenterPos()) < 2.0) {
            BlockState var5 = this.II1Il11I11lIlII1I1l11lIlIIl1l(var4);
            if (var5 != null && !var5.isAir()) {
               var2++;
            }
         } else if (!var4.equals(var1.up(2).north().east())
            && !var4.equals(var1.up(2).north().west())
            && !var4.equals(var1.up(2).south().east())
            && !var4.equals(var1.up(2).south().west())) {
            BlockState var6 = this.II1Il11I11lIlII1I1l11lIlIIl1l(var4);
            if (var6 == null || var6.isAir()) {
               var2++;
            }
         }

         if (var2 > 1) {
            return false;
         }
      }

      return true;
   }

   private boolean StoreManager(BlockPos var1) {
      long var2 = System.currentTimeMillis();
      if (this.IlIII1III11II1I1I1Il1I1lIlI.containsKey(var1) && var2 - this.IlIII1III11II1I1I1Il1I1lIlI.get(var1) < 1000L) {
         return this.lll1I11I1IlIIll.get(var1);
      }

      boolean var4 = this.lI11II1lI11llI1I1lIIl(var1);
      this.lll1I11I1IlIIll.put(var1, var4);
      this.IlIII1III11II1I1I1Il1I1lIlI.put(var1, var2);
      return var4;
   }

   private void lll1ll11lI11lIIIl11lI() {
      if (this.bulldozerProjection.isEnabled()
         && this.llll1Il1lll1l1l1IlI11lI1l1I1I()
         && l1lIIl1IlI1IIII1llIII1l1lI(GC.player.getMainHandStack())
         && GC.crosshairTarget instanceof BlockHitResult var1
         && var1.getType() == Type.BLOCK
         && !GC.world.getBlockState(var1.getBlockPos()).isAir()) {
         Box var3 = II1Il11l111II11IIl(var1.getBlockPos(), var1.getSide());
         this.lIlIl1111II11l1 = this.lIlIl1111II11l1 == null ? var3 : II1Il11l111II11IIl(this.lIlIl1111II11l1, var3);
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(this.lIlIl1111II11l1, lIIl1l11IIlIlI11I1l1111l1l1, 2.0F, true, true, true);
      } else {
         this.lIlIl1111II11l1 = null;
      }
   }

   @EventTarget
   public void onKey(KeyEvent var1) {
      this.I111Il11Ill1II1lI1
         .stream()
         .filter(var1x -> var1.l1IIIIl1lII1IlIIIll1(var1x.l11ll1II.getKeyCode()) && var1x.l11ll1II.isVisible() && var1x.Ill1llII11111() != null)
         .forEach(var0 -> var0.IlIII11lll11IlIIl1II1ll1I1l.I1IIIlll11l1llIl1ll(true));
      this.I111Il11Ill1II1lI1.stream().filter(var1x -> var1.l11IllI1I11(var1x.l11ll1II.getKeyCode()) && var1x.l11ll1II.isVisible()).forEach(var1x -> {
         if (this.l1II1IlIlIlIlI11I1(var1x.IlIl1llI1lIlIlIIII1IIII)) {
            l1lII1IllIII.l1I1IlllIlI(var1x.l1llIlII1llI1l1llllll1llII1l1(), var1x.ll1I111Il1llIlI1l11IlI1I());
         }

         var1x.IlIII11lll11IlIIl1II1ll1I1l.I1IIIlll11l1llIl1ll(false);
      });
      if (var1.l11IllI1I11(this.shulkerKey.getKeyCode())) {
         Slot var2 = l1lII1IllIII.l1I1IIl111Il1l1l(var0 -> var0.getStack().getItem() instanceof BlockItem var1x && var1x.getBlock() instanceof ShulkerBoxBlock);
         if (var2 == null) {
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
               .CaptchaLogger()
               .II1Il11l111II11IIl(
                  "M",
                  Text.of(
                     Text.of("Шалкер")
                        .copy()
                        .setStyle(Style.EMPTY.withColor(Gy.MojangApi().getCurrentStyle().getPrimaryColor().IIlI1l1l1Il1()))
                        .append(
                           Text.of(" не найден")
                              .copy()
                              .setStyle(
                                 Style.EMPTY
                                    .withColor(Gy.MojangApi().getCurrentStyle().getTextEnable().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI())
                              )
                        )
                  )
               );
            return;
         }

         this.l11I11l1l11lll1llIlIIIIl = var2;
         I1I1lll1lIII1Il1llll1.l1I1IlllIlI var3 = new I1I1lll1lIII1Il1llll1.l1I1IlllIlI(ServerHelper.class);
         var3.II1Il11l111II11IIl(
            I111lIlIIll1III1IIII1.class,
            var1x -> {
               if (!GC.player.lastPlayerInput.jump()
                  && !GC.player.isSprinting()
                  && !GC.player.lastPlayerInput.forward()
                  && !GC.player.lastPlayerInput.backward()
                  && !GC.player.lastPlayerInput.left()
                  && !GC.player.lastPlayerInput.right()) {
                  l1lII1IllIII.II1Il11l111II11IIl(var2, Hand.MAIN_HAND, false);
                  l1lII1IllIII.closeScreen();
                  return true;
               } else {
                  return false;
               }
            }
         );
         var3.II1Il11l111II11IIl(I111lIlIIll1III1IIII1.class, var0 -> true);
         var3.II1Il11l111II11IIl(
            Il1II11111lIl1l1lllllllI11I.class,
            var1x -> {
               if (var1x.isCancelled()) {
                  return false;
               } else if (!GC.player.lastPlayerInput.jump()
                  && !GC.player.isSprinting()
                  && !GC.player.lastPlayerInput.forward()
                  && !GC.player.lastPlayerInput.backward()
                  && !GC.player.lastPlayerInput.left()
                  && !GC.player.lastPlayerInput.right()) {
                  IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
                  var1x.cancel();
                  this.IIlI1lI1I.reset();
                  return true;
               } else {
                  return false;
               }
            }
         );
         var3.II1Il11l111II11IIl(
            I111lIlIIll1III1IIII1.class,
            var2x -> {
               if (!GC.player.lastPlayerInput.jump()
                  && !GC.player.isSprinting()
                  && !GC.player.lastPlayerInput.forward()
                  && !GC.player.lastPlayerInput.backward()
                  && !GC.player.lastPlayerInput.left()
                  && !GC.player.lastPlayerInput.right()) {
                  if (GC.player.currentScreenHandler instanceof PlayerScreenHandler) {
                     if (this.IIlI1lI1I.IIIIlIllI1111I1lIl(1000L)) {
                        l1lII1IllIII.II1Il11l111II11IIl(var2, Hand.MAIN_HAND, true);
                        l1lII1IllIII.closeScreen();
                        return true;
                     }
                  } else {
                     this.IIlI1lI1I.III1lII1lI1llIlllIl11lI1I1I1l1(0L);
                  }

                  return false;
               } else {
                  return false;
               }
            }
         );
         var3.l1I1IlllIlI(PlayerInputEvent.class, var0 -> {
            var0.IllIIll11lIIll1lIl111();
            return true;
         });
         org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1I1IIl111Il1l1l().II1Il11l111II11IIl(var3);
      }
   }

   private boolean Il1lI1l1I1II1I1IIIllI(BlockPos var1) {
      int var2 = 0;

      for (BlockPos var4 : IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(var1, 3.0F)) {
         if (Math.abs(var4.getX() - var1.getX()) <= 2 && Math.abs(var4.getY() - var1.getY()) <= 2 && Math.abs(var4.getZ() - var1.getZ()) <= 2) {
            BlockState var6 = this.II1Il11I11lIlII1I1l11lIlIIl1l(var4);
            if (var6 != null && !var6.isAir()) {
               var2++;
            }
         } else if (!var4.equals(var1.up(3))) {
            BlockState var5 = this.II1Il11I11lIlII1I1l11lIlIIl1l(var4);
            if (var5 == null || var5.isAir()) {
               var2++;
            }
         }

         if (var2 > 1) {
            return false;
         }
      }

      return true;
   }

   private Vector4f II1Il11l111II11IIl(Font var1, List<String> var2, int var3, float var4) {
      if (var3 == 0) {
         float var8 = var1.width((String)var2.get(var3 + 1));
         return var8 >= var4 ? new Vector4f(2.0F, 0.0F, 2.0F, 0.0F) : new Vector4f(2.0F);
      } else if (var3 == var2.size() - 1) {
         float var7 = var1.width((String)var2.get(var3 - 1));
         return var7 >= var4 ? new Vector4f(0.0F, 2.0F, 0.0F, 2.0F) : new Vector4f(2.0F);
      } else {
         float var5 = var1.width((String)var2.get(var3 - 1));
         float var6 = var1.width((String)var2.get(var3 + 1));
         return var5 >= var4 ? (var6 >= var4 ? new Vector4f() : new Vector4f(0.0F, 2.0F, 0.0F, 2.0F)) : new Vector4f(2.0F);
      }
   }

   private void IIl1l1IlIl() {
      long var1 = System.currentTimeMillis();
      this.IlIII1III11II1I1I1Il1I1lIlI.entrySet().removeIf(var2 -> var1 - var2.getValue() > 1000L);
      this.lll1I11I1IlIIll.entrySet().removeIf(var1x -> !this.IlIII1III11II1I1I1Il1I1lIlI.containsKey(var1x.getKey()));
      this.IlIl11l1l1llI1ll.entrySet().removeIf(var2 -> var1 - var2.getValue() > 1000L);
      this.lllIII1lllIl11IllIlll1I1Il.entrySet().removeIf(var1x -> !this.IlIl11l1l1llI1ll.containsKey(var1x.getKey()));
      if (this.lll1I11I1IlIIll.size() > 1000) {
         this.lll1I11I1IlIIll.clear();
         this.IlIII1III11II1I1I1Il1I1lIlI.clear();
      }

      if (this.lllIII1lllIl11IllIlll1I1Il.size() > 1000) {
         this.lllIII1lllIl11IllIlll1I1Il.clear();
         this.IlIl11l1l1llI1ll.clear();
      }
   }

   private void II1Il11l111II11IIl(Item var1, Vec3d var2, double var3) {
      if (!GC.isOnThread()) {
         GC.execute(() -> this.II1Il11l111II11IIl(var1, var2, var3));
      } else {
         if (this.II1IllIl1l1l111II11llI11lI111.stream().noneMatch(var1x -> var1x.lIlll11I1l11I111.equals(var2))) {
            long var5 = (long)(var3 - System.currentTimeMillis());
            String var7 = var1 == Items.NETHER_STAR ? "beacon" : "blast";
            llIllll1I1I11IIII1II11Il.l1lll11l1l(var7, var5);
            this.II1IllIl1l1l111II11llI11lI111
               .add(
                  new ServerHelper.l1lll11l1l(
                     var1,
                     var2,
                     org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().I1l1Il1111I1IIl(),
                     org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().lll1I1l1l111ll(),
                     var3
                  )
               );
         }
      }
   }

   private void l1I1IlllIlI(Vec3d var1, int var2, float var3, int var4, boolean var5) {
      float var6 = var5 ? var4 : -var4;
      l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var1, var1.add(0.0, 5.0, 0.0), var2, var3, true);
      Vec3d var8;
      l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var8 = var1.add(var6, 0.0, 0.0), var8.add(0.0, 5.0, 0.0), var2, var3, true);

      for (int var7 = 0; var7 < 4; var7++) {
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var8 = var8.add(var6, 0.0, var4), var8.add(0.0, 5.0, 0.0), var2, var3, true);
      }

      l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var1 = var8.add(0.0, 0.0, var4), var1.add(0.0, 5.0, 0.0), var2, var3, true);
      Vec3d var10;
      l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var10 = var1.add(var6 * -2.0F, 0.0, 0.0), var10.add(0.0, 5.0, 0.0), var2, var3, true);

      for (int var11 = 0; var11 < 3; var11++) {
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var10 = var10.add(var6 * -1.0F, 0.0, var4 * -1), var10.add(0.0, 5.0, 0.0), var2, var3, true);
      }
   }

   @Override
   public List<Setting> getSettings() {
      ArrayList var1 = new ArrayList<>(
         List.of(
            this.serverMode,
            this.consumablesSetting,
            this.trapSounds,
            this.itemDetection,
            this.bulldozerProjection,
            this.autoPointSetting,
            this.hitDisplaySetting,
            this.shulkerKey,
            this.closeMenu,
            this.chatFilter,
            this.autoFixAll,
            this.antiFlyRadius
         )
      );
      var1.addAll(this.I111Il11Ill1II1lI1.stream().map(ServerHelper.l1I1IlllIlI::lIIl1Il11111lIlI1I1lll1l11ll1).toList());
      return var1;
   }

   private void Animation(CustomDrawContext var1) {
      if (GC.player != null && GC.world != null) {
         long var2 = System.currentTimeMillis();
         this.I1ll11l1l1Ill
            .entrySet()
            .removeIf(var2x -> var2x.getValue().l1I1Il111l1l1() <= var2 || !(GC.world.getEntityById(var2x.getKey()) instanceof PlayerEntity));

         for (PlayerEntity var5 : GC.world.getPlayers()) {
            if (var5 != GC.player) {
               ServerHelper.II1Il11l111II11IIl var6 = this.I1ll11l1l1Ill.get(var5.getId());
               if (var6 != null && var6.l1I1Il111l1l1() > var2) {
                  Vec3d var7 = lIlIIlI1IlllI11.StoreManager(var5).add(0.0, var5.getHeight() * 0.5, 0.0);
                  if (ll1IIIII1I11l11.lllIlIIIII1l(var7)) {
                     Vec3d var8 = ll1IIIII1I11l11.lllI1l1lllIl1l1(var7);
                     if (!(var8.z <= 0.0) && !(var8.z >= 1.0)) {
                        float var9 = 18.0F;
                        float var10 = MathHelper.clamp((float)(var6.l1I1Il111l1l1() - var2) / 10000.0F, 0.0F, 1.0F);
                        float var11 = this.II1Il11l111II11IIl(var6, var2);
                        float var12 = (float)var8.x - var9 / 2.0F;
                        float var13 = (float)var8.y - var9 / 2.0F;
                        this.l1I1IlllIlI(var1, var12, var13, var9, var10, var11);
                     }
                  }
               }
            }
         }
      }
   }

   private Boolean Animation() {
      return null;
   }

   private void II1Il11l111II11IIl(BlockPos var1, Vec3d var2, float var3, int var4) {
      Box var5 = new Box(var1.up()).offset(var2).contract(0.0, 0.2F, 0.0).expand(var3);
      boolean var6 = GC.world
         .getPlayers()
         .stream()
         .anyMatch(
            var1x -> var1x != GC.player
               && var5.intersects(var1x.getBoundingBox())
               && !org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1l1I1I1II1Il1l1lI(var1x.getGameProfile().name())
         );
      l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
         var5,
         var6
            ? org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
               .MojangApi()
               .getCurrentStyle()
               .getPrimaryColor()
               .lI11lIl11Il11111llll()
               .II11IllIIll1Ill1llIIlllIlI()
            : var4,
         3.0F,
         true,
         true,
         true
      );
   }

   private void II1Il11l111II11IIl(Vec3d var1, int var2, int var3, boolean var4) {
      var1 = var1.add(0.0, 0.001, 0.0);
      float var5 = var4 ? var3 : -var3;
      l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var1, var1.add(var5, 0.0, 0.0), var1.add(var5, 0.0, var3 * 2), var1.add(0.0, 0.0, var3 * 2), var2, true);

      for (int var6 = 0; var6 < 3; var6++) {
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
            var1 = var1.add(var5, 0.0, var3), var1.add(var5, 0.0, 0.0), var1.add(var5, 0.0, var3 * 2), var1.add(0.0, 0.0, var3 * 2), var2, true
         );
      }

      Vec3d var8;
      l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
         var8 = var1.add(var5, 0.0, var3), var8.add(var5, 0.0, 0.0), var8.add(var5, 0.0, var3), var8.add(0.0, 0.0, var3), var2, true
      );
   }

   private void II1Il11l111II11IIl(String var1, String var2, String var3, Vec3d var4, String var5, int var6, int var7) {
      if (!GC.isOnThread()) {
         GC.execute(() -> this.II1Il11l111II11IIl(var1, var2, var3, var4, var5, var6, var7));
      } else {
         if (this.Illl11l11IIIlIll1lII11Il11.stream().noneMatch(var1x -> var1x.Il1l111I1IIl1llI.equals(var4))) {
            llIllll1I1I11IIII1II11Il.lIIl11l111lIIl1ll(var1, var6 * 1000L);
            long var8 = System.currentTimeMillis() + var6 * 1000L;
            long var10 = var8 + var7 * 1000L;
            this.Illl11l11IIIlIll1lII11Il11
               .add(
                  new ServerHelper.IllI1l1l1(
                     var1, var2, var3, var4, var5, org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().lll1I1l1l111ll(), var8, var10
                  )
               );
         }
      }
   }

   private static Box II1Il11l111II11IIl(BlockPos var0, Direction var1) {
      int var2 = var1.getAxis() == Axis.freeLookClip && var1.getDirection() == AxisDirection.NEGATIVE ? var0.getX() : var0.getX() - 4;
      int var3 = var1.getAxis() == Axis.Y && var1.getDirection() == AxisDirection.NEGATIVE ? var0.getY() : var0.getY() - 4;
      int var4 = var1.getAxis() == Axis.Z && var1.getDirection() == AxisDirection.NEGATIVE ? var0.getZ() : var0.getZ() - 4;
      int var5 = var1 == Direction.EAST ? var0.getX() + 1 : var0.getX() + 5;
      int var6 = var1 == Direction.UP ? var0.getY() + 1 : var0.getY() + 5;
      int var7 = var1 == Direction.SOUTH ? var0.getZ() + 1 : var0.getZ() + 5;
      return new Box(var2, var3, var4, var5, var6, var7);
   }

   private void II1Il11l111II11IIl(EntityTrackerUpdateS2CPacket var1, long var2) {
      for (SerializedEntry var5 : var1.trackedValues()) {
         if (var5.id() == 10) {
            if (this.l1I1IIl111Il1l1l(var5.value())) {
               ServerHelper.II1Il11l111II11IIl var6 = this.I1ll11l1l1Ill.get(var1.id());
               if (var6 == null || var6.l1I1Il111l1l1() <= var2) {
                  this.I1ll11l1l1Ill.put(var1.id(), new ServerHelper.II1Il11l111II11IIl(var2, var2 + 10000L));
               }
            }

            return;
         }
      }
   }

   private static boolean IllI1l1l1(ItemStack var0, String var1) {
      LoreComponent var2 = (LoreComponent)var0.get(DataComponentTypes.LORE);
      return var2 != null && var2.lines().stream().anyMatch(var1x -> var1x.getString().contains(var1));
   }

   private boolean II1Il11l111II11IIl(TintedParticleEffect var1) {
      return Math.abs(var1.getRed() - 0.29411766F) <= 1.0E-4F
         && Math.abs(var1.getGreen() - 0.34509805F) <= 1.0E-4F
         && Math.abs(var1.getBlue() - 0.4117647F) <= 1.0E-4F;
   }

   private void l1I1IlllIlI(CustomDrawContext var1, float var2, float var3, float var4, float var5, float var6) {
      ZenithStyle var7 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      RenderState.IIlIlll11I1III1IIlIl111111ll(1.0F, 1.0F, 1.0F, var6);

      try {
         var1.drawArcBorder(var2, var3, var4, var4, 1.0F, 360.0F, 0.5F, var7.getFieldBorder().lI11lIl11Il11111llll());
         var1.drawArcBorder(var2, var3, var4, var4, 1.0F, 360.0F * var5, 0.5F, var7.getPrimaryColor().lI11lIl11Il11111llll());
         float var8 = 0.65F;
         float var9 = (var4 - 16.0F * var8) / 2.0F;
         var1.getMatrices().pushMatrix();
         var1.getMatrices().translate(var2 + var9, var3 + var9);
         var1.getMatrices().scale(var8, var8);
         var1.drawItem(Items.SNOWBALL.getDefaultStack(), 0, 0);
         var1.getMatrices().popMatrix();
      } finally {
         RenderState.IIlIlll11I1III1IIlIl111111ll(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   public boolean Il1III1Il111IIl11IlIl111lI1l() {
      return this.serverMode.lI1IlIl1I11II111l11l(2);
   }

   public Slot I1l1111IlllI() {
      return l1lII1IllIII.l1I1IIl111Il1l1l(var0 -> var0.getStack().getItem() instanceof BlockItem var1 && var1.getBlock() instanceof ShulkerBoxBlock);
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (this.consumablesSetting.isEnabled() && this.llll1Il1lll1l1l1IlI11lI1l1I1I()) {
         this.IlIl11lI1lI1lI.CosmeticsAssets(this.trapSounds.lI1IlIl1I11II111l11l(1));
      } else {
         this.IlIl11lI1lI1lI.clear();
      }

      if (this.autoFixAll.isEnabled() && this.Illll11Il1lll1II1IIII()) {
         if (org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().lII1III1lIlIIll1l11ll1I()) {
            this.lIIIl11l1I1lIIll1IlII111 = true;
            this.II1l111lIll1IlII11IlIIl11.reset();
         } else if (this.lIIIl11l1I1lIIll1IlII111 && this.II1l111lIll1IlII11IlIIl11.IIIIlIllI1111I1lIl(2000L)) {
            this.lIIIl11l1I1lIIll1IlII111 = false;
            GC.player.networkHandler.sendChatCommand("fix all");
         }
      } else {
         this.lIIIl11l1I1lIIll1IlII111 = false;
      }
   }

   private void Ill111IlI11l(PacketEvent var1) {
      if (this.hitDisplaySetting.isEnabled() && this.hitDisplaySetting.getVisible().get() && GC.world != null) {
         long var2 = System.currentTimeMillis();
         if (var1.lII11l1II11lllI111I1l1I1l1() instanceof EntityTrackerUpdateS2CPacket var4) {
            this.II1Il11l111II11IIl(var4, var2);
         }
      } else {
         if (!this.I1ll11l1l1Ill.isEmpty()) {
            this.I1ll11l1l1Ill.clear();
         }
      }
   }

   public boolean Illll11Il1lll1II1IIII() {
      if (__avt == 23070) {
         return this.serverMode.lI1IlIl1I11II111l11l(0)
            ? org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().Illll11Il1lll1II1IIII()
            : this.serverMode.lI1IlIl1I11II111l11l(3);
      } else {
         throw new IllegalStateException();
      }
   }

   private static Box II1Il11l111II11IIl(Box var0, Box var1) {
      return new Box(
         MathHelper.lerp(0.28, var0.minX, var1.minX),
         MathHelper.lerp(0.28, var0.minY, var1.minY),
         MathHelper.lerp(0.28, var0.minZ, var1.minZ),
         MathHelper.lerp(0.28, var0.maxX, var1.maxX),
         MathHelper.lerp(0.28, var0.maxY, var1.maxY),
         MathHelper.lerp(0.28, var0.maxZ, var1.maxZ)
      );
   }

   private static boolean l1IIl11lI(BlockState var0) {
      return var0 != null && !var0.isAir();
   }

   private void II1Il11l111II11IIl(Render2DEvent var1, Item var2, Vec3d var3, String var4, int var5, double var6) {
      Vec3d var8 = ll1IIIII1I11l11.lllI1l1lllIl1l1(var3);
      String var9 = lIlIIlI1IlllI11.FriendPreferences(var6, 0.1F) + "с";
      Font var10 = Fonts.MEDIUM.getFont(10.0F);
      float var11 = var10.width(var9);
      float var12 = (float)(var8.x - var11 / 2.0F);
      float var13 = (float)var8.y;
      if (ll1IIIII1I11l11.lllIlIIIII1l(var3)
         && var5 == org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().lll1I1l1l111ll()
         && org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().I1l1Il1111I1IIl().equals(var4)) {
         IlI111l1l1IlllIIl111I1Il1IIl.lIIl11l111lIIl1ll(
            l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.l1llII1IIlIlIIlI1().getMatrices()),
            var12 - 4.0F,
            var13 - 4.0F,
            16.8F + var10.width(var9) + 8.0F,
            20.8F,
            22.0F,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0F),
            Color.Sa
         );
         var1.l1llII1IIlIlIIlI1()
            .drawRoundedRect(
               var12 - 4.0F,
               var13 - 4.0F,
               16.8F + var10.width(var9) + 8.0F,
               20.8F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0F),
               org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle().getHudBackground().lI11lIl11Il11111llll()
            );
         IlI111l1l1IlllIIl111I1Il1IIl.l1I1IlllIlI(
            l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.l1llII1IIlIlIIlI1().getMatrices()),
            var12 - 4.0F,
            var13 - 4.0F,
            16.8F + var10.width(var9) + 8.0F,
            20.8F,
            0.1F,
            10.0F,
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle().getPrimaryColor().lI11lIl11Il11111llll(),
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(4.0F)
         );
         var1.l1llII1IIlIlIIlI1()
            .drawText(
               var10,
               var9,
               var12 + 12.8F + 4.0F,
               var13 + 2.5F,
               org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle().getPrimaryColor().lI11lIl11Il11111llll()
            );
         var1.l1llII1IIlIlIIlI1().getMatrices().pushMatrix();
         var1.l1llII1IIlIlIIlI1().getMatrices().translate(var12, var13);
         var1.l1llII1IIlIlIIlI1().getMatrices().scale(0.8F, 0.8F);
         var1.l1llII1IIlIlIIlI1().drawItem(var2.getDefaultStack(), 0, 0);
         var1.l1llII1IIlIlIIlI1().getMatrices().popMatrix();
      }
   }

   private boolean l1I1IIl111Il1l1l(Object var1) {
      return var1 instanceof List var2
         ? var2.stream().filter(TintedParticleEffect.class::isInstance).map(TintedParticleEffect.class::cast).anyMatch(this::II1Il11l111II11IIl)
         : false;
   }

   private boolean l1II1IlIlIlIlI11I1(float var1) {
      return var1 == 0.0F
         || GC.world
            .getPlayers()
            .stream()
            .anyMatch(
               var1x -> var1x != GC.player
                  && !org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1l1I1I1II1Il1l1lI(var1x.getGameProfile().name())
                  && GC.player.distanceTo(var1x) <= var1
            );
   }

   private float II1Il11l111II11IIl(ServerHelper.II1Il11l111II11IIl var1, long var2) {
      float var4 = MathHelper.clamp((float)(var2 - var1.llI1III11()) / 250.0F, 0.0F, 1.0F);
      float var5 = MathHelper.clamp((float)(var1.l1I1Il111l1l1() - var2) / 250.0F, 0.0F, 1.0F);
      return Math.min(var4, var5);
   }

   public List<ServerHelper.l1I1IlllIlI> l11l11Ill1l11Il() {
      return Collections.unmodifiableList(this.I111Il11Ill1II1lI1);
   }

   public boolean IIlI1IIII1IIl1ll1lIl() {
      return this.serverMode.lI1IlIl1I11II111l11l(0)
         ? org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().IIlI1IIII1IIl1ll1lIl()
         : this.serverMode.lI1IlIl1I11II111l11l(1);
   }

   private void II1Il11l111II11IIl(Vec3d var1, int var2, float var3, int var4, boolean var5) {
      float var6 = var5 ? var4 : -var4;
      Vec3d var7 = var1;
      Vec3d var9;
      l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var7, var9 = var7.add(var6, 0.0, 0.0), var2, var3, true);

      for (int var8 = 0; var8 < 4; var8++) {
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var9, var7 = var9.add(0.0, 0.0, var4), var2, var3, true);
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var7, var9 = var7.add(var6, 0.0, 0.0), var2, var3, true);
      }

      l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var9, var7 = var9.add(0.0, 0.0, var4), var2, var3, true);
      Vec3d var12;
      l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var7, var12 = var7.add(var6 * -2.0F, 0.0, 0.0), var2, var3, true);

      for (int var14 = 0; var14 < 3; var14++) {
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var12, var7 = var12.add(0.0, 0.0, var4 * -1), var2, var3, true);
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var7, var12 = var7.add(var6 * -1.0F, 0.0, 0.0), var2, var3, true);
      }

      l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var12, var12.add(0.0, 0.0, var4 * -2), var2, var3, true);
   }

   private static boolean l1lIIl1IlI1IIII1llIII1l1lI(ItemStack var0) {
      if (!var0.isOf(Items.NETHERITE_PICKAXE)) {
         return false;
      }

      StringBuilder var1 = new StringBuilder(var0.getName().getString());
      LoreComponent var2 = (LoreComponent)var0.get(DataComponentTypes.LORE);
      if (var2 != null) {
         var2.lines().forEach(var1x -> var1.append('\n').append(var1x.getString()));
      }

      String var3 = var1.toString().replaceAll("§.", "").toLowerCase(Locale.ROOT);
      return var3.contains("мега-бульдозер") || var3.contains("мега бульдозер");
   }

   private void II1Il11l111II11IIl(MatrixStack var1, float var2, int var3) {
      float var4 = GC.player.getWidth() / 2.0F;
      int var5 = this.l1II1IlIlIlIlI11I1(var2)
         ? org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
            .MojangApi()
            .getCurrentStyle()
            .getPrimaryColor()
            .lI11lIl11Il11111llll()
            .II11IllIIll1Ill1llIIlllIlI()
         : var3;
      Vec3d var6 = lIlIIlI1IlllI11.StoreManager(GC.player).add(var4, 0.02, var4);
      Vec3d var7 = var6.subtract(GC.getEntityRenderDispatcher().camera.getCameraPos());
      GL11.glEnable(2881);
      RenderState.lllllll1ll11I();
      RenderState.II1Il1ll1I1I11I1IIl1I();
      RenderState.I11ll1111lIl11I(false);
      RenderState.IlI1I1llIIlI();
      RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_CONSTANT_ALPHA);
      RenderState.Il11l1Il11("core/position_color");
      BufferBuilder var8 = Tessellator.getInstance().begin(DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);
      int var9 = 0;

      for (byte var10 = 90; var9 <= var10; var9++) {
         Vec3d var11 = lIlIIlI1IlllI11.II1Il11l111II11IIl(var9, var10, var2);
         Vec3d var12 = lIlIIlI1IlllI11.II1Il11l111II11IIl(var9 + 1, var10, var2);
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
            var1,
            var8,
            var7.add(var11),
            var7.add(var11.x, var11.y + 2.0, var11.z),
            l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var5, 0.2F),
            l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var5, 0.0F)
         );
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var6.add(var11), var6.add(var12), var5, 2.0F, true);
      }

      var9 = 0;

      for (byte var14 = 90; var9 <= var14; var9++) {
         Vec3d var15 = lIlIIlI1IlllI11.II1Il11l111II11IIl(var9, var14, var2);
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
            var1,
            var8,
            var7.add(var15),
            var7.add(var15.x, var15.y - 2.0, var15.z),
            l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var5, 0.2F),
            l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var5, 0.0F)
         );
      }

      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var8.end());
      RenderState.I11lI1lII1ll1IIlIIllI11l1l111();
      RenderState.I11ll1111lIl11I(true);
      RenderState.III11lIlI();
      GL11.glDisable(2881);
   }

   private void l1II1IlIlIlIlI11I1(long var1) {
      Iterator var3 = this.l1lIIIlll111l1Il11lIl.values().iterator();

      while (var3.hasNext() && var1 - ((ServerHelper.lIIl11l111lIIl1ll)var3.next()).time() > 2000L) {
         var3.remove();
      }
   }

   private boolean II1Il11l111II11IIl(BlockPos var1, byte[][][] var2, int var3, int var4) {
      int var5 = 0;
      Mutable var6 = new Mutable();

      for (int var7 = -var3; var7 <= var3; var7++) {
         for (int var8 = -var3; var8 <= var3; var8++) {
            for (int var9 = -var3; var9 <= var3; var9++) {
               byte var10 = var2[var7 + var3][var8 + var3][var9 + var3];
               if (var10 != -1) {
                  var6.set(var1.getX() + var9, var1.getY() + var7, var1.getZ() + var8);
                  BlockState var11 = this.II1Il11I11lIlII1I1l11lIlIIl1l(var6);
                  boolean var12 = l1IIl11lI(var11);
                  if (var10 == 1 && !var12 || var10 == 0 && var12) {
                     if (++var5 > var4) {
                        return false;
                     }
                  }
               }
            }
         }
      }

      return true;
   }

   private Predicate<Slot> Il1lI1l1I1II1I1IIIllI(String var1, String var2) {
      return var3 -> {
         if (!this.llll1Il1lll1l1l1IlI11lI1l1I1I()) {
            return true;
         }

         ItemStack var4 = var3.getStack();
         String var5 = var4.getName().getString();
         return this.itemDetection.lI1IlIl1I11II111l11l(1)
            ? var5.toLowerCase(Locale.ROOT).contains(var1.toLowerCase(Locale.ROOT))
            : var5.contains(var1) && (var2 == null || IllI1l1l1(var4, var2));
      };
   }

   public void initialize() {
      this.I111Il11Ill1II1lI1
         .add(
            new ServerHelper.l1I1IlllIlI(
               Items.FIREWORK_STAR,
               new KeybindSetting("module.serverHelper.antiFly", "module.serverHelper.antiFly.desc", this::Illll11Il1lll1II1IIII),
               0.0F,
               new l11I1lIll1III()
            )
         );
      this.I111Il11Ill1II1lI1
         .add(
            new ServerHelper.l1I1IlllIlI(
               Items.FLOWER_BANNER_PATTERN,
               new KeybindSetting("module.serverHelper.scrollExp", "module.serverHelper.scrollExp.desc", this::Illll11Il1lll1II1IIII),
               0.0F,
               new l11I1lIll1III()
            )
         );
      this.I111Il11Ill1II1lI1
         .add(
            new ServerHelper.l1I1IlllIlI(
               Items.HEART_OF_THE_SEA,
               new KeybindSetting("module.serverHelper.enderTrap", "module.serverHelper.enderTrap.desc", this::Illll11Il1lll1II1IIII),
               0.0F,
               new l11I1lIll1III(),
               var0 -> var0.getStack().getName().getString().equals("Эндер Ловушка")
            )
         );
      this.I111Il11Ill1II1lI1
         .add(
            new ServerHelper.l1I1IlllIlI(
               Items.HEART_OF_THE_SEA,
               new KeybindSetting("module.serverHelper.reallyWorldTrap", "module.serverHelper.reallyWorldTrap.desc", this::Illll11Il1lll1II1IIII),
               0.0F,
               new l11I1lIll1III(),
               var0 -> var0.getStack().getName().getString().equals("Ловушка")
            )
         );
      this.I111Il11Ill1II1lI1
         .add(
            new ServerHelper.l1I1IlllIlI(
               Items.PRISMARINE_SHARD,
               new KeybindSetting("module.serverHelper.explosiveTrap", "module.serverHelper.explosiveTrap.desc", this::IIlI1IIII1IIl1ll1lIl),
               5.0F,
               new l11I1lIll1III()
            )
         );
      this.I111Il11Ill1II1lI1
         .add(
            new ServerHelper.l1I1IlllIlI(
               Items.POPPED_CHORUS_FRUIT,
               new KeybindSetting("module.serverHelper.normalTrap", "module.serverHelper.normalTrap.desc", this::IIlI1IIII1IIl1ll1lIl),
               0.0F,
               new l11I1lIll1III()
            )
         );
      this.I111Il11Ill1II1lI1
         .add(
            new ServerHelper.l1I1IlllIlI(
               Items.NETHER_STAR,
               new KeybindSetting("module.serverHelper.stun", "module.serverHelper.stun.desc", this::IIlI1IIII1IIl1ll1lIl),
               30.0F,
               new l11I1lIll1III()
            )
         );
      this.I111Il11Ill1II1lI1
         .add(
            new ServerHelper.l1I1IlllIlI(
               Items.FIRE_CHARGE,
               new KeybindSetting("module.serverHelper.explosiveThing", "module.serverHelper.explosiveThing.desc", this::IIlI1IIII1IIl1ll1lIl),
               0.0F,
               new l11I1lIll1III()
            )
         );
      this.I111Il11Ill1II1lI1
         .add(
            new ServerHelper.l1I1IlllIlI(
               Items.SNOWBALL,
               new KeybindSetting(
                  "module.serverHelper.snowball",
                  "module.serverHelper.snowball.desc",
                  () -> this.llll1Il1lll1l1l1IlI11lI1l1I1I() || this.IIlI1IIII1IIl1ll1lIl()
               ),
               0.0F,
               new l11I1lIll1III(),
               this.Il1lI1l1I1II1I1IIIllI("Снежок заморозка", "Каст: Ледяная сфера")
            )
         );
      this.I111Il11Ill1II1lI1
         .add(
            new ServerHelper.l1I1IlllIlI(
               Items.PHANTOM_MEMBRANE,
               new KeybindSetting("module.serverHelper.holyAura", "module.serverHelper.holyAura.desc", this::llll1Il1lll1l1l1IlI11lI1l1I1I),
               0.0F,
               new l11I1lIll1III(),
               this.Il1lI1l1I1II1I1IIIllI("Божья аура", "Каст: Божественная аура")
            )
         );
      this.I111Il11Ill1II1lI1
         .add(
            new ServerHelper.l1I1IlllIlI(
               Items.NETHERITE_SCRAP,
               new KeybindSetting("module.serverHelper.trap", "module.serverHelper.trap.desc", this::llll1Il1lll1l1l1IlI11lI1l1I1I),
               0.0F,
               new l11I1lIll1III(),
               this.Il1lI1l1I1II1I1IIIllI("Трапка", "Каст: Нерушимая клетка")
            )
         );
      this.I111Il11Ill1II1lI1
         .add(
            new ServerHelper.l1I1IlllIlI(
               Items.DRIED_KELP,
               new KeybindSetting("module.serverHelper.plast", "module.serverHelper.plast.desc", this::llll1Il1lll1l1l1IlI11lI1l1I1I),
               0.0F,
               new l11I1lIll1III(),
               this.Il1lI1l1I1II1I1IIIllI("Пласт", "Каст: Нерушимая стена")
            )
         );
      this.I111Il11Ill1II1lI1
         .add(
            new ServerHelper.l1I1IlllIlI(
               Items.SUGAR,
               new KeybindSetting("module.serverHelper.clearDust", "module.serverHelper.clearDust.desc", this::llll1Il1lll1l1l1IlI11lI1l1I1I),
               10.0F,
               new l11I1lIll1III(),
               this.Il1lI1l1I1II1I1IIIllI("Явная пыль", "Каст: Световая вспышка")
            )
         );
      Predicate var1 = this.Il1lI1l1I1II1I1IIIllI("Огненный шар", null);
      Predicate var2 = this.Il1lI1l1I1II1I1IIIllI("Огненный смерч", null);
      this.I111Il11Ill1II1lI1
         .add(
            new ServerHelper.l1I1IlllIlI(
               Items.FIRE_CHARGE,
               new KeybindSetting("module.serverHelper.fireTornado", "module.serverHelper.fireTornado.desc", this::llll1Il1lll1l1l1IlI11lI1l1I1I),
               10.0F,
               new l11I1lIll1III(),
               var1.or(var2)
            )
         );
      this.I111Il11Ill1II1lI1
         .add(
            new ServerHelper.l1I1IlllIlI(
               Items.ENDER_EYE,
               new KeybindSetting("module.serverHelper.disorient", "module.serverHelper.disorient.desc", this::llll1Il1lll1l1l1IlI11lI1l1I1I),
               10.0F,
               new l11I1lIll1III(),
               this.Il1lI1l1I1II1I1IIIllI("Дезориентация", "Чем ближе цель")
            )
         );
   }

   public boolean llll1Il1lll1l1l1IlI11lI1l1I1I() {
      if (__avt == 23070) {
         return this.serverMode.lI1IlIl1I11II111l11l(0)
            ? org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().l1I1IIll1IlI111IlI11III1Ill1Il()
            : this.serverMode.lI1IlIl1I11II111l11l(2);
      } else {
         throw new IllegalStateException();
      }
   }

   private BlockState II1Il11I11lIlII1I1l11lIlIIl1l(BlockPos var1) {
      ServerHelper.lIIl11l111lIIl1ll var2 = this.l1lIIIlll111l1Il11lIl.get(var1);
      return var2 == null ? null : var2.state();
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl()
         && var1.lII11l1II11lllI111I1l1I1l1() instanceof OpenScreenS2CPacket var2
         && this.closeMenu.isEnabled()
         && this.Illll11Il1lll1II1IIII()
         && GC.player != null
         && GC.player.age < 100
         && var2.getName().getString().contains("ꈁꀀꈂꌁꈂꀁ§0ꈃꄀ")) {
         var1.cancel();
         int var21 = var2.getSyncId();
         GC.execute(() -> {
            if (GC.getNetworkHandler() != null) {
               GC.getNetworkHandler().sendPacket(new CloseHandledScreenC2SPacket(var21));
            }
         });
      } else {
         this.Ill111IlI11l(var1);
         if (this.consumablesSetting.isEnabled()) {
            if (this.llll1Il1lll1l1l1IlI11lI1l1I1I() && var1.lII11l1II11lllI111I1l1I1l1() instanceof ChunkDeltaUpdateS2CPacket var11) {
               GC.execute(() -> this.II1Il11l111II11IIl(var11));
            }

            if (var1.lII11l1II11lllI111I1l1I1l1() instanceof PlaySoundS2CPacket var12) {
               if (this.llll1Il1lll1l1l1IlI11lI1l1I1I()) {
                  this.IlIl11lI1lI1lI
                     .II1Il11l111II11IIl(
                        ((SoundEvent)var12.getSound().value()).id().getPath(), var12.getPitch(), var12.getVolume(), var12.getX(), var12.getY(), var12.getZ()
                     );
               }

               if (org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().IIlI1IIII1IIl1ll1lIl()
                  && var12.getSound().getKey().isPresent()
                  && ((RegistryKey)var12.getSound().getKey().get()).getValue().getPath().equals("block.beacon.deactivate")) {
                  this.II1Il11l111II11IIl(Items.NETHER_STAR, new Vec3d(var12.getX(), var12.getY(), var12.getZ()), System.currentTimeMillis() + 15000L);
               }
            }

            if (org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().IIlI1IIII1IIl1ll1lIl()
               && var1.lII11l1II11lllI111I1l1I1l1() instanceof ParticleS2CPacket var13) {
               Object var18 = ((MinecraftClientAccessor)GC)
                  .zenith$particleSpriteManager()
                  .getParticleFactories()
                  .get(Registries.PARTICLE_TYPE.getRawId(var13.getParameters().getType()));
               if (var18 != null && var18.getClass() == Factory.class) {
                  this.II1Il11l111II11IIl(Items.PRISMARINE_SHARD, new Vec3d(var13.getX(), var13.getY(), var13.getZ()), System.currentTimeMillis() + 11000L);
               }
            }
         }

         if (var1.lII11l1II11lllI111I1l1I1l1() instanceof GameMessageS2CPacket var14
            && this.autoPointSetting.isEnabled()
            && this.autoPointSetting.getVisible().get()) {
            Text var20 = var14.content();
            String var4 = var20.getString();
            String var5 = StringUtils.substringBetween(var4, "|||   [", "]   ");
            if (var5 != null) {
               Vec3d var6 = l1IIl11lI(var20);
               String var7 = StringUtils.substringBetween(var4, "Уровень лута: ", "\n ║");
               String var8 = StringUtils.substringBetween(var4, "Призван игроком: ", "\n ║");
               if (var6 != null) {
                  switch (var5) {
                     case "Мистический сундук":
                        this.II1Il11l111II11IIl(var5, var7, var8, var6, "overworld", 300, 0);
                        break;
                     case "Вулкан":
                        this.II1Il11l111II11IIl(var5, var7, var8, var6, "overworld", 300, 120);
                        break;
                     case "Метеоритный дождь":
                     case "Маяк убийца":
                     case "Мистический Алтарь":
                        this.II1Il11l111II11IIl(var5, var7, var8, var6, "overworld", 360, 0);
                        break;
                     case "Загадочный маяк":
                        this.II1Il11l111II11IIl(var5, var7, var8, var6, "overworld", 60, 180);
                  }
               } else {
                  switch (var5) {
                     case "Сундук смерти":
                        this.II1Il11l111II11IIl(var5, var7, var8, BlockPos.ofFloored(-155.0, 64.0, 205.0).toCenterPos(), "lobby", 300, 0);
                        break;
                     case "Адская резня":
                        this.II1Il11l111II11IIl(var5, var7, var8, BlockPos.ofFloored(48.0, 87.0, 73.0).toCenterPos(), "lobby", 180, 120);
                  }
               }
            }
         }
      }
   }

   private void II1Il11l111II11IIl(ChunkDeltaUpdateS2CPacket var1) {
      long var2 = System.currentTimeMillis();
      this.l1II1IlIlIlIlI11I1(var2);
      var1.visitUpdates((var3, var4) -> {
         BlockPos var5 = var3.toImmutable();
         this.l1lIIIlll111l1Il11lIl.remove(var5);
         this.l1lIIIlll111l1Il11lIl.put(var5, new ServerHelper.lIIl11l111lIIl1ll(var4, var2));
      });
      var1.visitUpdates((var1x, var2x) -> {
         Vec3d var3 = var1x.add(0, 0, 0).toCenterPos();
         if (this.l1lIIIlll111l1Il11lIl.size() > 50 && this.l1lIIIlll111l1Il11lIl.size() < 600) {
            if (this.StoreManager(var1x.up(2))) {
               this.IlIl11lI1lI1lI.II1Il11l111II11IIl(var3, IlIIl1l1Ill1.IllI1l1l1.l1Il11lII1llII1l1I1, 15000L);
            } else if (this.l1l1I1I1II1Il1l1lI(var1x.up(3))) {
               this.IlIl11lI1lI1lI.II1Il11l111II11IIl(var3, IlIIl1l1Ill1.IllI1l1l1.lIIIl1l1Il11II1II1, 30000L);
            }
         }
      });
   }

   private void II1Il11l111II11IIl(MatrixStack var1, Font var2, List<String> var3, Vec3d var4) {
      float var5 = 0.0F;

      for (int var6 = 0; var6 < var3.size(); var6++) {
         String var7 = (String)var3.get(var6);
         float var8 = var2.width(var7);
         float var9 = (float)(var4.x - var8 / 2.0F);
         var5 += 10.0F;
      }
   }

   private static Vec3d l1IIl11lI(Text var0) {
      String var1 = (String)var0.visit((var0x, var1x) -> {
         ClickEvent var2x = var0x.getClickEvent();
         String var3 = var2x instanceof RunCommand var5 ? var5.command() : (var2x instanceof SuggestCommand var4x ? var4x.command() : null);
         return var3 != null && var3.startsWith("/gps ") ? Optional.of(var3) : Optional.empty();
      }, Style.EMPTY).orElse(null);
      if (var1 == null) {
         return null;
      }

      String[] var2 = var1.substring("/gps ".length()).trim().split("\\s+");
      if (var2.length < 3) {
         return null;
      }

      try {
         return BlockPos.ofFloored(Double.parseDouble(var2[0]), Double.parseDouble(var2[1]), Double.parseDouble(var2[2])).toCenterPos();
      } catch (NumberFormatException var4) {
         return null;
      }
   }

   public KeybindSetting IIIllllllll11lIllll1III1lIIl() {
      return this.shulkerKey;
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      long var2 = System.currentTimeMillis();
      if (var2 % 5000L < 16L) {
         this.IIl1l1IlIl();
      }

      BlockPos var4 = GC.player.getBlockPos();
      Vec3d var5 = Vec3d.ZERO;
      MatrixStack var6 = var1.IIlIIl1I111lIl11l();
      this.I111Il11Ill1II1lI1
         .stream()
         .filter(var0 -> var0.IlIII11lll11IlIIl1II1ll1I1l.isValue())
         .forEach(
            var4x -> {
               switch (var4x.l11ll1II.getKey()) {
                  case "module.serverHelper.trap":
                  case "module.serverHelper.normalTrap":
                     this.II1Il11l111II11IIl(
                        var4, var5, 1.99F, org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI()
                     );
                     break;
                  case "module.serverHelper.disorient":
                  case "module.serverHelper.fireTornado":
                  case "module.serverHelper.clearDust":
                     this.II1Il11l111II11IIl(var6, var4x.IlIl1llI1lIlIlIIII1IIII, l1lII1IIl1lllll1II11l11IIl.Sp);
                     break;
                  case "module.serverHelper.explosiveThing":
                     this.II1Il11l111II11IIl(
                        var6, 5.0F, org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI()
                     );
                     break;
                  case "module.serverHelper.plast":
                     float var7 = MathHelper.wrapDegrees(GC.player.getYaw());
                     if (Math.abs(GC.player.getPitch()) > 60.0F) {
                        BlockPos var8 = var4.up().offset(GC.player.getFacing(), 3);
                        Vec3d var9 = Vec3d.of(var8.east(3).south(3).down()).add(var5);
                        Vec3d var10 = Vec3d.of(var8.west(2).north(2).up()).add(var5);
                        l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
                           new Box(var9, var10),
                           org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI(),
                           3.0F,
                           true,
                           true,
                           true
                        );
                     } else if (var7 <= -157.5F || var7 >= 157.5F) {
                        BlockPos var14 = var4.north(3).up();
                        Vec3d var18 = Vec3d.of(var14.down(2).east(3)).add(var5);
                        Vec3d var22 = Vec3d.of(var14.up(3).west(2).south(2)).add(var5);
                        l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
                           new Box(var18, var22),
                           org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI(),
                           3.0F,
                           true,
                           true,
                           true
                        );
                     } else if (var7 <= -112.5F) {
                        this.II1Il11l111II11IIl(
                           var4.east(5).south().down(),
                           var5,
                           org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI(),
                           -1,
                           true
                        );
                     } else if (var7 <= -67.5F) {
                        BlockPos var11 = var4.east(2).up();
                        Vec3d var15 = Vec3d.of(var11.down(2).south(3)).add(var5);
                        Vec3d var19 = Vec3d.of(var11.up(3).north(2).east(2)).add(var5);
                        l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
                           new Box(var15, var19),
                           org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI(),
                           3.0F,
                           true,
                           true,
                           true
                        );
                     } else if (var7 <= -22.5F) {
                        this.II1Il11l111II11IIl(
                           var4.east(5).down(),
                           var5,
                           org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI(),
                           1,
                           false
                        );
                     } else if (var7 >= -22.5 && var7 <= 22.5) {
                        BlockPos var13 = var4.south(2).up();
                        Vec3d var17 = Vec3d.of(var13.down(2).east(3)).add(var5);
                        Vec3d var21 = Vec3d.of(var13.up(3).west(2).south(2)).add(var5);
                        l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
                           new Box(var17, var21),
                           org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI(),
                           3.0F,
                           true,
                           true,
                           true
                        );
                     } else if (var7 <= 67.5F) {
                        this.II1Il11l111II11IIl(
                           var4.west(4).down(),
                           var5,
                           org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI(),
                           1,
                           true
                        );
                     } else if (var7 <= 112.5F) {
                        BlockPos var12 = var4.west(3).up();
                        Vec3d var16 = Vec3d.of(var12.down(2).south(3)).add(var5);
                        Vec3d var20 = Vec3d.of(var12.up(3).north(2).east(2)).add(var5);
                        l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
                           new Box(var16, var20),
                           org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI(),
                           3.0F,
                           true,
                           true,
                           true
                        );
                     } else if (var7 <= 157.5F) {
                        this.II1Il11l111II11IIl(
                           var4.west(4).south().down(),
                           var5,
                           org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI(),
                           -1,
                           false
                        );
                     }
                     break;
                  case "module.serverHelper.explosiveTrap":
                     this.II1Il11l111II11IIl(var4, var5, 3.99F, l1lII1IIl1lllll1II11l11IIl.Sp);
                     break;
                  case "module.serverHelper.stun":
                     this.II1Il11l111II11IIl(var4, var5, 15.01F, l1lII1IIl1lllll1II11l11IIl.Sp);
                     break;
                  case "module.serverHelper.snowball":
                     Predictions.rL.II1Il11l111II11IIl(var6, Predictions.rM);
               }
            }
         );
      if (this.antiFlyRadius.isEnabled()
         && this.Illll11Il1lll1II1IIII()
         && (GC.player.getMainHandStack().isOf(Items.FIREWORK_STAR) || GC.player.getOffHandStack().isOf(Items.FIREWORK_STAR))) {
         this.II1Il11l111II11IIl(var6, 16.0F, l1lII1IIl1lllll1II11l11IIl.Sp);
      }

      this.lll1ll11lI11lIIIl11lI();
      this.II1IllIl1l1l111II11llI11lI111
         .forEach(
            var2x -> {
               if (var2x.l1IlIll1lIlIl1Il == Items.NETHER_STAR) {
                  this.II1Il11l111II11IIl(
                     BlockPos.ofFloored(var2x.lIlll11I1l11I111),
                     var5,
                     15.01F,
                     org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI()
                  );
               }
            }
         );
   }

   public void II1Il11l111II11IIl(BlockPos var1, Vec3d var2, int var3, int var4, boolean var5) {
      Vec3d var6 = Vec3d.of(var1).add(var2);
      float var7 = 2.0F;
      int var8 = l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var3, 0.15F);
      this.II1Il11l111II11IIl(var6, var3, var7, var4, var5);
      this.II1Il11l111II11IIl(var6, var3, var7, var4, var5);
      this.l1I1IlllIlI(var6, var3, var7, var4, var5);
      this.II1Il11l111II11IIl(var6, var8, var4, var5);
      this.II1Il11l111II11IIl(var6, var8, var4, var5);
      this.l1I1IlllIlI(var6, var8, var4, var5);
   }

   private ServerHelper() {
      this.initialize();
   }

   private void l1I1IlllIlI(Vec3d var1, int var2, int var3, boolean var4) {
      float var5 = var4 ? var3 : -var3;
      l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var1, var1.add(var5, 0.0, 0.0), var1.add(var5, 5.0, 0.0), var1.add(0.0, 5.0, 0.0), var2, true);

      for (int var6 = 0; var6 < 4; var6++) {
         Vec3d var7;
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
            var7 = var1.add(var5, 0.0, 0.0), var7.add(0.0, 0.0, var3), var7.add(0.0, 5.0, var3), var7.add(0.0, 5.0, 0.0), var2, true
         );
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
            var1 = var7.add(0.0, 0.0, var3), var1.add(var5, 0.0, 0.0), var1.add(var5, 5.0, 0.0), var1.add(0.0, 5.0, 0.0), var2, true
         );
      }

      Vec3d var8;
      l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
         var8 = var1.add(var5, 0.0, 0.0), var8.add(0.0, 0.0, var3), var8.add(0.0, 5.0, var3), var8.add(0.0, 5.0, 0.0), var2, true
      );
      l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
         var1 = var8.add(0.0, 0.0, var3), var1.add(var5 * -2.0F, 0.0, 0.0), var1.add(var5 * -2.0F, 5.0, 0.0), var1.add(0.0, 5.0, 0.0), var2, true
      );
      var1 = var1.add(var5 * -1.0F, 0.0, 0.0);

      for (int var13 = 0; var13 < 3; var13++) {
         Vec3d var11;
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
            var11 = var1.add(var5 * -1.0F, 0.0, 0.0), var11.add(0.0, 0.0, var3 * -1), var11.add(0.0, 5.0, var3 * -1), var11.add(0.0, 5.0, 0.0), var2, true
         );
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
            var1 = var11.add(0.0, 0.0, var3 * -1), var1.add(var5 * -1.0F, 0.0, 0.0), var1.add(var5 * -1.0F, 5.0, 0.0), var1.add(0.0, 5.0, 0.0), var2, true
         );
      }

      Vec3d var12;
      l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
         var12 = var1.add(var5 * -1.0F, 0.0, 0.0), var12.add(0.0, 0.0, var3 * -2), var12.add(0.0, 5.0, var3 * -2), var12.add(0.0, 5.0, 0.0), var2, true
      );
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void onRender2D(Render2DEvent var1) {
      CustomDrawContext var2 = var1.l1llII1IIlIlIIlI1();
      MatrixStack var3 = l11llIIll11l11I1IIllIll1.l1I1IlllIlI(var2.getMatrices());
      if (this.hitDisplaySetting.isEnabled() && this.hitDisplaySetting.getVisible().get()) {
         this.Animation(var2);
      }

      this.II1IllIl1l1l111II11llI11lI111
         .forEach(
            var2x -> this.II1Il11l111II11IIl(
               var1,
               var2x.l1IlIll1lIlIl1Il,
               var2x.lIlll11I1l11I111,
               var2x.l1lIlIIll11l1,
               var2x.IlII1IIIIIIl1IIIllIlI1I,
               (var2x.l111l1IlIl1llIllll - System.currentTimeMillis()) / 1000.0
            )
         );
      long var4 = System.currentTimeMillis();
      this.IlIl11lI1lI1lI
         .entries()
         .forEach(
            var4x -> this.II1Il11l111II11IIl(
               var1,
               var4x.ll1IIIllIlI1ll().lIlIIIIIl1(),
               var4x.IlI1IIII111I1I1IlllII11111I(),
               var4x.I11llllIII1lIllIl1Il11(),
               var4x.lll1I1l1l111ll(),
               var4x.I111lIlIIll1III1IIII1(var4) / 1000.0
            )
         );
      this.II1IllIl1l1l111II11llI11lI111.removeIf(var0 -> var0.l111l1IlIl1llIllll - System.currentTimeMillis() <= 0.0);
      this.Illl11l11IIIlIll1lII11Il11.removeIf(var0 -> var0.IIII1l111l11IlIllII11lI + 90000.0 - System.currentTimeMillis() <= 0.0);
   }

   public static final class II1Il11l111II11IIl {
      private final long ll1I11I1I1llIl11Il11IIlllI1;
      private final long l11II1IlIlI1I1;
      private static final int __avt = 23070;

      public long l1I1Il111l1l1() {
         return this.l11II1IlIlI1I1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public long llI1III11() {
         return this.ll1I11I1I1llIl11Il11IIlllI1;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "startTime=" + this.ll1I11I1I1llIl11Il11IIlllI1 + ", " + "endTime=" + this.l11II1IlIlI1I1 + "]";
      }

      private II1Il11l111II11IIl(long var1, long var3) {
         this.ll1I11I1I1llIl11Il11IIlllI1 = var1;
         this.l11II1IlIlI1I1 = var3;
      }

      private long lll111() {
         return 0L;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.ll1I11I1I1llIl11Il11IIlllI1, this.l11II1IlIlI1I1);
      }
   }

   public static final class IllI1l1l1 {
      private final String III11I111llIlI1Ill1;
      private final String l11lIIII1I1llllII1lIIl1;
      private final String l1l1lII1ll;
      private final Vec3d Il1l111I1IIl1llI;
      private final String lIII1I1ll111Il1l;
      private final int IIlIlI1l1llIlII1;
      private final double Il1IllI1lll1;
      private final double IIII1l111l11IlIllII11lI;
      private static final int __avt = 23070;

      public String IIIllllIll111IlIII1lII1() {
         return this.lIII1I1ll111Il1l;
      }

      public Vec3d ll11llI11IIlIll1() {
         return this.Il1l111I1IIl1llI;
      }

      public String ll111lIII1l11I1111lllIlII() {
         return this.l11lIIII1I1llllII1lIIl1;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.III11I111llIlI1Ill1, this.l11lIIII1I1llllII1lIIl1, this.l1l1lII1ll, this.Il1l111I1IIl1llI, this.lIII1I1ll111Il1l, this.IIlIlI1l1llIlII1, this.Il1IllI1lll1, this.IIII1l111l11IlIllII11lI);
      }

      public String name() {
         return this.III11I111llIlI1Ill1;
      }

      public IllI1l1l1(String var1, String var2, String var3, Vec3d var4, String var5, int var6, double var7, double var9) {
         this.III11I111llIlI1Ill1 = var1;
         this.l11lIIII1I1llllII1lIIl1 = var2;
         this.l1l1lII1ll = var3;
         this.Il1l111I1IIl1llI = var4;
         this.lIII1I1ll111Il1l = var5;
         this.IIlIlI1l1llIlII1 = var6;
         this.Il1IllI1lll1 = var7;
         this.IIII1l111l11IlIllII11lI = var9;
      }

      public String I1lllI11l1111lIl111ll() {
         return this.l1l1lII1ll;
      }

      public double lIlIIII11llIllI1lIlIl() {
         return this.Il1IllI1lll1;
      }

      @Override
      public final String toString() {
         return "IllI1l1l1[" + "name=" + this.III11I111llIlI1Ill1 + ", " + "lvl=" + this.l11lIIII1I1llllII1lIIl1 + ", " + "owner=" + this.l1l1lII1ll + ", " + "vec=" + this.Il1l111I1IIl1llI + ", " + "world=" + this.lIII1I1ll111Il1l + ", " + "anarchy=" + this.IIlIlI1l1llIlII1 + ", " + "timeOpen=" + this.Il1IllI1lll1 + ", " + "timeEnd=" + this.IIII1l111l11IlIllII11lI + "]";
      }

      public double I1IIIIII1I11lI1lIIIlIlllIllI() {
         return this.IIII1l111l11IlIllII11lI;
      }

      public String equals() {
         return null;
      }

      public int IlI1lllII1IllIl11I1lIIIl() {
         return this.IIlIlI1l1llIlII1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1I1IlllIlI {
      private final Item IlII1I1ll;
      private final KeybindSetting l11ll1II;
      private final float IlIl1llI1lIlIlIIII1IIII;
      private final l11I1lIll1III IlIII11lll11IlIIl1II1ll1I1l;
      private final Predicate<Slot> lIllI11l1lIl1Il1IIII11;
      private static final int __avt = 23070;

      public Predicate<Slot> ll1I111Il1llIlI1l11IlI1I() {
         if (__avt == 23070) {
            return this.lIllI11l1lIl1Il1IIII11 != null ? this.lIllI11l1lIl1Il1IIII11 : var0 -> true;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public Slot Ill1llII11111() {
         if (__avt == 23070) {
            return this.lIllI11l1lIl1Il1IIII11 != null
               ? l1lII1IllIII.II1Il11l111II11IIl(this.IlII1I1ll, this.lIllI11l1lIl1Il1IIII11)
               : l1lII1IllIII.l11IllI1I11(this.IlII1I1ll);
         } else {
            throw new IllegalStateException();
         }
      }

      public l11I1lIll1III II11Illll11l1lIIlIIl1II1l11() {
         return this.IlIII11lll11IlIIl1II1ll1I1l;
      }

      public Predicate<Slot> Il1llI11II1l() {
         return this.lIllI11l1lIl1Il1IIII11;
      }

      public l1I1IlllIlI(Item var1, KeybindSetting var2, float var3, l11I1lIll1III var4, Predicate<Slot> var5) {
         this.IlII1I1ll = var1;
         this.l11ll1II = var2;
         this.IlIl1llI1lIlIlIIII1IIII = var3;
         this.IlIII11lll11IlIIl1II1ll1I1l = var4;
         this.lIllI11l1lIl1Il1IIII11 = var5;
      }

      public Item l1llIlII1llI1l1llllll1llII1l1() {
         return this.IlII1I1ll;
      }

      public l1I1IlllIlI(Item var1, KeybindSetting var2, float var3, l11I1lIll1III var4) {
         this(var1, var2, var3, var4, null);
      }

      public KeybindSetting lIIl1Il11111lIlI1I1lll1l11ll1() {
         return this.l11ll1II;
      }

      public float l1lII1Ill() {
         return this.IlIl1llI1lIlIlIIII1IIII;
      }
   }

   public static final class l1lll11l1l {
      private final Item l1IlIll1lIlIl1Il;
      private final Vec3d lIlll11I1l11I111;
      private final String l1lIlIIll11l1;
      private final int IlII1IIIIIIl1IIIllIlI1I;
      private final double l111l1IlIl1llIllll;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "l1lll11l1l[" + "item=" + this.l1IlIll1lIlIl1Il + ", " + "vec=" + this.lIlll11I1l11I111 + ", " + "world=" + this.l1lIlIIll11l1 + ", " + "anarchy=" + this.IlII1IIIIIIl1IIIllIlI1I + ", " + "time=" + this.l111l1IlIl1llIllll + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String IIIllllIll111IlIII1lII1() {
         return this.l1lIlIIll11l1;
      }

      public int IlI1lllII1IllIl11I1lIIIl() {
         return this.IlII1IIIIIIl1IIIllIlI1I;
      }

      public Vec3d ll11llI11IIlIll1() {
         return this.lIlll11I1l11I111;
      }

      public Item l1llIlII1llI1l1llllll1llII1l1() {
         return this.l1IlIll1lIlIl1Il;
      }

      public double time() {
         return this.l111l1IlIl1llIllll;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.l1IlIll1lIlIl1Il, this.lIlll11I1l11I111, this.l1lIlIIll11l1, this.IlII1IIIIIIl1IIIllIlI1I, this.l111l1IlIl1llIllll);
      }

      public l1lll11l1l(Item var1, Vec3d var2, String var3, int var4, double var5) {
         this.l1IlIll1lIlIl1Il = var1;
         this.lIlll11I1l11I111 = var2;
         this.l1lIlIIll11l1 = var3;
         this.IlII1IIIIIIl1IIIllIlI1I = var4;
         this.l111l1IlIl1llIllll = var5;
      }
   }

   public static final class lIIl11l111lIIl1ll {
      private final BlockState lII1I1l11llI1IlIIlII1I11llIIl;
      private final long l11lI11l1lIII;
      private static final int __avt = 23070;

      public long time() {
         return this.l11lI11l1lIII;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lII1I1l11llI1IlIIlII1I11llIIl, this.l11lI11l1lIII);
      }

      public BlockState state() {
         return this.lII1I1l11llI1IlIIlII1I11llIIl;
      }

      private lIIl11l111lIIl1ll(BlockState var1, long var2) {
         this.lII1I1l11llI1IlIIlII1I11llIIl = var1;
         this.l11lI11l1lIII = var2;
      }

      @Override
      public final String toString() {
         return "lIIl11l111lIIl1ll[" + "state=" + this.lII1I1l11llI1IlIIlII1I11llIIl + ", " + "time=" + this.l11lI11l1lIII + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
