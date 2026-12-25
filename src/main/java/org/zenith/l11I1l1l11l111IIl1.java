package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import lombok.Generated;
import org.zenith.client.modules.impl.combat.AimAssist;
import org.zenith.client.modules.impl.combat.AntiBot;
import org.zenith.client.modules.impl.combat.Aura;
import org.zenith.client.modules.impl.combat.AutoExplosion;
import org.zenith.client.modules.impl.combat.AutoMace;
import org.zenith.client.modules.impl.combat.AutoPotion;
import org.zenith.client.modules.impl.combat.AutoSwap;
import org.zenith.client.modules.impl.combat.AutoThrow;
import org.zenith.client.modules.impl.combat.AutoTotem;
import org.zenith.client.modules.impl.combat.AutoTrap;
import org.zenith.client.modules.impl.combat.Backtrack;
import org.zenith.client.modules.impl.combat.Blink;
import org.zenith.client.modules.impl.combat.Criticals;
import org.zenith.client.modules.impl.combat.CrystalAura;
import org.zenith.client.modules.impl.combat.FakeLag;
import org.zenith.client.modules.impl.combat.FastBow;
import org.zenith.client.modules.impl.combat.OffHandManager;
import org.zenith.client.modules.impl.combat.PvpHelper;
import org.zenith.client.modules.impl.combat.Reach;
import org.zenith.client.modules.impl.combat.RotationRecorder;
import org.zenith.client.modules.impl.combat.SpearExploit;
import org.zenith.client.modules.impl.combat.TargetPearl;
import org.zenith.client.modules.impl.combat.TrapTp;
import org.zenith.client.modules.impl.combat.TriggerBot;
import org.zenith.client.modules.impl.misc.ActionMap;
import org.zenith.client.modules.impl.misc.AimBot;
import org.zenith.client.modules.impl.misc.AntiCheatProbe;
import org.zenith.client.modules.impl.misc.AuctionScan;
import org.zenith.client.modules.impl.misc.AutoAccept;
import org.zenith.client.modules.impl.misc.AutoAuth;
import org.zenith.client.modules.impl.misc.AutoBuy;
import org.zenith.client.modules.impl.misc.AutoCapcha;
import org.zenith.client.modules.impl.misc.AutoCraft;
import org.zenith.client.modules.impl.misc.AutoDuels;
import org.zenith.client.modules.impl.misc.AutoLeave;
import org.zenith.client.modules.impl.misc.AutoPay;
import org.zenith.client.modules.impl.misc.AutoRespawn;
import org.zenith.client.modules.impl.misc.AutoSbor;
import org.zenith.client.modules.impl.misc.AutoTool;
import org.zenith.client.modules.impl.misc.AutoUse;
import org.zenith.client.modules.impl.misc.AutoWeb;
import org.zenith.client.modules.impl.misc.BowAimBot;
import org.zenith.client.modules.impl.misc.ChestStealer;
import org.zenith.client.modules.impl.misc.ClickAction;
import org.zenith.client.modules.impl.misc.CommandProbe;
import org.zenith.client.modules.impl.misc.ContainerHelper;
import org.zenith.client.modules.impl.misc.CrystalOptimizer;
import org.zenith.client.modules.impl.misc.DualClient;
import org.zenith.client.modules.impl.misc.ElytraHelper;
import org.zenith.client.modules.impl.misc.Emotes;
import org.zenith.client.modules.impl.misc.EventTracker;
import org.zenith.client.modules.impl.misc.FakePlayer;
import org.zenith.client.modules.impl.misc.FastBreak;
import org.zenith.client.modules.impl.misc.FreeCam;
import org.zenith.client.modules.impl.misc.InventorySetting;
import org.zenith.client.modules.impl.misc.ItemDebug;
import org.zenith.client.modules.impl.misc.ItemScroller;
import org.zenith.client.modules.impl.misc.NameProtect;
import org.zenith.client.modules.impl.misc.NoFriendDamage;
import org.zenith.client.modules.impl.misc.NoInteract;
import org.zenith.client.modules.impl.misc.OpenWals;
import org.zenith.client.modules.impl.misc.PacketAudit;
import org.zenith.client.modules.impl.misc.PathTeleport;
import org.zenith.client.modules.impl.misc.PotionThrower;
import org.zenith.client.modules.impl.misc.PvpSafe;
import org.zenith.client.modules.impl.misc.SRPSpoof;
import org.zenith.client.modules.impl.misc.SelfFlag;
import org.zenith.client.modules.impl.misc.ServerHelper;
import org.zenith.client.modules.impl.misc.ServerProbe;
import org.zenith.client.modules.impl.misc.ShulkerPreview;
import org.zenith.client.modules.impl.misc.StaffExploit;
import org.zenith.client.modules.impl.misc.StreamerMode;
import org.zenith.client.modules.impl.misc.TapeMouse;
import org.zenith.client.modules.impl.misc.TridentAimbot;
import org.zenith.client.modules.impl.misc.ViaFabricFix;
import org.zenith.client.modules.impl.movement.AirSuck;
import org.zenith.client.modules.impl.movement.AutoElytraArmor;
import org.zenith.client.modules.impl.movement.AutoSprint;
import org.zenith.client.modules.impl.movement.BoatFly;
import org.zenith.client.modules.impl.movement.BoatHighJump;
import org.zenith.client.modules.impl.movement.BoatLongJump;
import org.zenith.client.modules.impl.movement.ElytraBooster;
import org.zenith.client.modules.impl.movement.ElytraFly;
import org.zenith.client.modules.impl.movement.ElytraMotion;
import org.zenith.client.modules.impl.movement.ElytraTarget;
import org.zenith.client.modules.impl.movement.FlyBypass;
import org.zenith.client.modules.impl.movement.GrimGlide;
import org.zenith.client.modules.impl.movement.GuiWalk;
import org.zenith.client.modules.impl.movement.NoDelay;
import org.zenith.client.modules.impl.movement.NoFall;
import org.zenith.client.modules.impl.movement.NoPush;
import org.zenith.client.modules.impl.movement.NoSlow;
import org.zenith.client.modules.impl.movement.NoSweetSlow;
import org.zenith.client.modules.impl.movement.NoWeb;
import org.zenith.client.modules.impl.movement.Shulkerjump;
import org.zenith.client.modules.impl.movement.SlimeFlight;
import org.zenith.client.modules.impl.movement.Speed;
import org.zenith.client.modules.impl.movement.Spider;
import org.zenith.client.modules.impl.movement.Strafe;
import org.zenith.client.modules.impl.movement.Timer;
import org.zenith.client.modules.impl.movement.Velocity;
import org.zenith.client.modules.impl.movement.WallBypass;
import org.zenith.client.modules.impl.movement.WaterRise;
import org.zenith.client.modules.impl.player.AHHelper;
import org.zenith.client.modules.impl.player.AncientFarm;
import org.zenith.client.modules.impl.player.AppleFarm;
import org.zenith.client.modules.impl.player.AutoFarmRW;
import org.zenith.client.modules.impl.player.AutoLoot;
import org.zenith.client.modules.impl.player.AutoMine;
import org.zenith.client.modules.impl.player.AutoMineFT;
import org.zenith.client.modules.impl.player.AutoPotionBrewing;
import org.zenith.client.modules.impl.player.AutoWarden;
import org.zenith.client.modules.impl.player.AutoZamok;
import org.zenith.client.modules.impl.player.BaseFinder;
import org.zenith.client.modules.impl.player.Bot;
import org.zenith.client.modules.impl.player.ChestSorter;
import org.zenith.client.modules.impl.player.EndLooter;
import org.zenith.client.modules.impl.player.FtMineDebug;
import org.zenith.client.modules.impl.player.MilanaFarm;
import org.zenith.client.modules.impl.player.Nuker;
import org.zenith.client.modules.impl.player.TpKeyFinder;
import org.zenith.client.modules.impl.player.TpLoot;
import org.zenith.client.modules.impl.player.WarpFarm;
import org.zenith.client.modules.impl.player.XrayBypass;
import org.zenith.client.modules.impl.render.AmbientParticles;
import org.zenith.client.modules.impl.render.AntiInvisible;
import org.zenith.client.modules.impl.render.Arrows;
import org.zenith.client.modules.impl.render.BetterMinecraft;
import org.zenith.client.modules.impl.render.BlockESP;
import org.zenith.client.modules.impl.render.CameraTweaks;
import org.zenith.client.modules.impl.render.Chams;
import org.zenith.client.modules.impl.render.ChestLabels;
import org.zenith.client.modules.impl.render.Cigarette;
import org.zenith.client.modules.impl.render.CloudWaypoints;
import org.zenith.client.modules.impl.render.Crosshair;
import org.zenith.client.modules.impl.render.ESP;
import org.zenith.client.modules.impl.render.EntityESP;
import org.zenith.client.modules.impl.render.FireWorkESP;
import org.zenith.client.modules.impl.render.Hands;
import org.zenith.client.modules.impl.render.HitParticles;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.client.modules.impl.render.JumpCircle;
import org.zenith.client.modules.impl.render.Menu;
import org.zenith.client.modules.impl.render.NoRender;
import org.zenith.client.modules.impl.render.Optimization;
import org.zenith.client.modules.impl.render.Particles;
import org.zenith.client.modules.impl.render.PartyMarks;
import org.zenith.client.modules.impl.render.ShaderHand;
import org.zenith.client.modules.impl.render.SwingAnimation;
import org.zenith.client.modules.impl.render.TargetESP;
import org.zenith.client.modules.impl.render.TotemParticles;
import org.zenith.client.modules.impl.render.ViewArmorDurability;
import org.zenith.client.modules.impl.render.ViewModel;
import org.zenith.client.modules.impl.render.WorldSeasons;
import org.zenith.client.modules.impl.render.WorldSky;
import org.zenith.client.modules.impl.render.WorldTweaks;
import org.zenith.client.modules.impl.render.WorldVisuals;
import org.zenith.client.modules.impl.render.WorldWeather;
import org.zenith.client.modules.impl.render.embers.CrimsonEmbers;
import org.zenith.client.modules.impl.render.predictions.Predictions;
import org.zenith.client.modules.impl.render.shaderesp.ShaderESP;
import org.zenith.client.screens.nlgui.BindCapture;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST, ignoreVirtualization = false)
public final class l11I1l1l11l111IIl1 implements Globals {
   private final List<Module> Ill11I11I1I = new CopyOnWriteArrayList<>();
   private static final int __avt = 23070;

   @EventTarget
   public void onKey(KeyEvent var1) {
      if (var1.I1IlllII1ll1() == 1) {
         if (!BindCapture.isActive() || GC.currentScreen == null || GC.currentScreen != II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI()) {
            int var2 = var1.getKeyCode();
            int var3 = var1.getModifiers();
            int var4 = I1llIl11Il.I1lIIII1III1lIlIl1l(Menu.iH.getKeyCode(), Menu.iH.getKeyModifiers(), var2, var3);
            int var5 = -1;
            if (GC.currentScreen == null) {
               for (Module var7 : this.Ill11I11I1I) {
                  var5 = Math.max(var5, I1llIl11Il.I1lIIII1III1lIlIl1l(var7.getKeyCode(), var7.getKeyModifiers(), var2, var3));
               }
            }

            if (var4 >= 0 && var4 >= var5) {
               Menu.iH.toggle();
            } else if (GC.currentScreen == null && var5 >= 0) {
               for (Module var9 : this.Ill11I11I1I) {
                  if (I1llIl11Il.I1lIIII1III1lIlIl1l(var9.getKeyCode(), var9.getKeyModifiers(), var2, var3) == var5) {
                     var9.toggle();
                  }
               }
            }
         }
      }
   }

   private void init() {
      if (__avt == 23070) {
         this.IllI1llIlI11I11II1Ill1I();
         this.lllII1l1I1ll11IlII1lIlll1l1l();
         this.ll1l1IIlIIIIl1l11lll();
         this.l1IlIIllI1lllIIIIII1ll();
         this.l1lIlI1I1IIIIIlIIIlII11II();
         Interface.hr.setToggled(true);
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public List<Module> l111lll1lIlIIIIll1Il1IlIl1() {
      return this.Ill11I11I1I;
   }

   private void ll1l1IIlIIIIl1l11lll() {
      this.II1Il11l111II11IIl(Interface.hr);
      this.II1Il11l111II11IIl(BetterMinecraft.Il1Il111ll11lIll);
      this.II1Il11l111II11IIl(Optimization.iX);
      this.II1Il11l111II11IIl(AntiInvisible.I1lIl1l111lI1lllIlIl);
      this.II1Il11l111II11IIl(Arrows.l1lIl11lIl11llII1lIllII1);
      this.II1Il11l111II11IIl(Menu.iH);
      this.II1Il11l111II11IIl(NoRender.iP);
      this.II1Il11l111II11IIl(Predictions.rL);
      this.II1Il11l111II11IIl(ESP.de);
      this.II1Il11l111II11IIl(BlockESP.o);
      this.II1Il11l111II11IIl(ChestLabels.aR);
      this.II1Il11l111II11IIl(Hands.gE);
      this.II1Il11l111II11IIl(SwingAnimation.ko);
      this.II1Il11l111II11IIl(Crosshair.cO);
      this.II1Il11l111II11IIl(ViewModel.lZ);
      this.II1Il11l111II11IIl(Cigarette.br);
      this.II1Il11l111II11IIl(WorldTweaks.mJ);
      this.II1Il11l111II11IIl(WorldSeasons.mf);
      this.II1Il11l111II11IIl(WorldWeather.mY);
      this.II1Il11l111II11IIl(WorldSky.mB);
      this.II1Il11l111II11IIl(WorldVisuals.mP);
      this.II1Il11l111II11IIl(Chams.Y);
      this.II1Il11l111II11IIl(EntityESP.dm);
      this.II1Il11l111II11IIl(CloudWaypoints.ch);
      this.II1Il11l111II11IIl(PartyMarks.jn);
      this.II1Il11l111II11IIl(TargetESP.kB);
      this.II1Il11l111II11IIl(CrimsonEmbers.pD);
      this.II1Il11l111II11IIl(ShaderHand.jH);
      this.II1Il11l111II11IIl(AutoExplosion.ll111ll1Il11lIlI);
      this.II1Il11l111II11IIl(JumpCircle.ir);
      this.II1Il11l111II11IIl(AmbientParticles.I1l11lI1lI1lllIll1IllI111IIl1);
      this.II1Il11l111II11IIl(HitParticles.gJ);
      this.II1Il11l111II11IIl(TotemParticles.lC);
      this.II1Il11l111II11IIl(Particles.ji);
      this.II1Il11l111II11IIl(ViewArmorDurability.lW);
      this.II1Il11l111II11IIl(FireWorkESP.fH);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void lllII1l1I1ll11IlII1lIlll1l1l() {
      this.II1Il11l111II11IIl(AutoSprint.Il1II1I1Illlll);
      this.II1Il11l111II11IIl(ElytraBooster.lIIllII1l1I1IlI11II1l1I1IllIII);
      this.II1Il11l111II11IIl(FlyBypass.IIl1Il11l11lllIllI1lI11I1l1Il);
      this.II1Il11l111II11IIl(GrimGlide.I111lllIl1IlII11111lll);
      this.II1Il11l111II11IIl(SlimeFlight.Ill1l11IIll1lllI1lI1);
      this.II1Il11l111II11IIl(ElytraFly.IIl1Ill1ll1II1lIIIlI1Il11l1I1l);
      this.II1Il11l111II11IIl(Velocity.llIl1l1I1ll1I11Il1I1);
      this.II1Il11l111II11IIl(NoWeb.llIIIl1l1IlI1II11IlI11IlIIIII);
      this.II1Il11l111II11IIl(GuiWalk.IlIl1III111l1);
      this.II1Il11l111II11IIl(NoSlow.l1lllll111I1);
      this.II1Il11l111II11IIl(NoFall.II1II1ll1I1);
      this.II1Il11l111II11IIl(WaterRise.IIIllllIllII1lII);
      this.II1Il11l111II11IIl(Spider.II11I1I11lIlllI11IlI1IIII);
      this.II1Il11l111II11IIl(Speed.l1IIII111Il);
      this.II1Il11l111II11IIl(Timer.l111l1IlI11IllIllIl1I1IIl);
      this.II1Il11l111II11IIl(ElytraMotion.II1l1ll1lll11);
      this.II1Il11l111II11IIl(AutoElytraArmor.l11l1lI11l1lll1l1l1lIIl1);
      this.II1Il11l111II11IIl(BoatHighJump.lll1lIlllI1IIlIl1l11);
      this.II1Il11l111II11IIl(BoatLongJump.llIIl1l1I1lIl1ll1Ill1lI11I);
      this.II1Il11l111II11IIl(BoatFly.I1I1IlIl1I1II1l);
      this.II1Il11l111II11IIl(Shulkerjump.I1IIl1lIl1I1I1III1III1llI);
      this.II1Il11l111II11IIl(Strafe.l11ll1llll1I);
      this.II1Il11l111II11IIl(AirSuck.Il11l1lll111lI);
      this.II1Il11l111II11IIl(WallBypass.IIl1l1lI1I11llIlIl11);
   }

   public l11I1l1l11l111IIl1() {
      this.init();
      EventManager.register(this);
   }

   public void l1I1IlllIlI(Module var1) {
      Objects.requireNonNull(var1, "module");
      if (this.Ill11I11I1I.stream().anyMatch(var1x -> var1x.getId().equals(var1.getId()))) {
         throw new IllegalArgumentException("Duplicate module id: " + var1.getId());
      }

      this.Ill11I11I1I.add(var1);
   }

   private void II1Il11l111II11IIl(Module var1) {
      this.l1I1IlllIlI(var1);
   }

   private boolean l1IlIIllI1lllIIIIII1ll(double var1, double var3, float var5, float var6) {
      return false;
   }

   public boolean IllI1l1l1(Module var1) {
      if (var1 == null) {
         return false;
      }

      var1.setToggled(false);
      return this.Ill11I11I1I.remove(var1);
   }

   public Set<Module> l11I111Il11I() {
      LinkedHashSet var1 = new LinkedHashSet();

      for (Module var3 : this.Ill11I11I1I) {
         if (var3.isEnabled()) {
            var1.add(var3);
         }
      }

      return var1;
   }

   private void IllI1llIlI11I11II1Ill1I() {
      if (__avt == 23070) {
         if (II1Il11l111II11IIl.II1Il11l111II11IIl()) {
            this.II1Il11l111II11IIl(RotationRecorder.l1llI1IllIlI);
         }

         this.II1Il11l111II11IIl(AimAssist.Ill1II11IIlI1I1I1l);
         this.II1Il11l111II11IIl(Aura.lIII11IlIIIlIIl1llllI11I);
         this.II1Il11l111II11IIl(FastBow.llIIl1lIIlll1lI1llIl11l1111);
         this.II1Il11l111II11IIl(SpearExploit.III1Il11llII11l1ll);
         this.II1Il11l111II11IIl(Reach.II1IIl1l1l1I);
         this.II1Il11l111II11IIl(AutoSwap.lI1lIl1lI1IIlll);
         this.II1Il11l111II11IIl(TriggerBot.llI1l11l11IllI1I1I1l1lI11lII);
         this.II1Il11l111II11IIl(OffHandManager.lI11III1IIll11l1II1l1IIII);
         this.II1Il11l111II11IIl(ElytraTarget.lIll1lI1lI1II11lllI);
         this.II1Il11l111II11IIl(Criticals.lI1Il1llIIlI1l1l1I11Ill11IIl1I);
         this.II1Il11l111II11IIl(AutoMace.Il1llIlI1l11IlIlII1lIIl);
         this.II1Il11l111II11IIl(TargetPearl.I1Ill1IlllI11llIl);
         this.II1Il11l111II11IIl(AutoTrap.lIlIII1Il11lll1IlIllIIl1);
         this.II1Il11l111II11IIl(CrystalAura.lllI1ll1IlI1l1111IlIlII);
         this.II1Il11l111II11IIl(AutoTotem.l1ll11lllIlIlll1l11I1II1lll);
         this.II1Il11l111II11IIl(AntiBot.I1lI1111lII);
         this.II1Il11l111II11IIl(InventorySetting.lI11l1I1l);
         this.II1Il11l111II11IIl(Blink.II1I1I1lIlIIIIIlIlIlI);
         this.II1Il11l111II11IIl(TrapTp.ll1Illl1ll11I1IlI1lIl1llI11);
         this.II1Il11l111II11IIl(FakeLag.lIIll11IlI1111l);
         this.II1Il11l111II11IIl(Backtrack.I1l1ll1IllllI);
         this.II1Il11l111II11IIl(AutoThrow.lllIIIl1III11l1l11II1I1l1);
         this.II1Il11l111II11IIl(AutoPotion.l11Il1llIIlIlI1IlllI1l);
         this.II1Il11l111II11IIl(PvpHelper.I1IIl1I1111IlIllIlII1l1II111I1);
      } else {
         throw new IllegalStateException();
      }
   }

   private void l1IlIIllI1lllIIIIII1ll() {
      this.II1Il11l111II11IIl(AutoTool.l1II1IlIlI1Il11lllllIIII);
      this.II1Il11l111II11IIl(NoDelay.l1I1II111I);
      this.II1Il11l111II11IIl(NoSweetSlow.IlIIIllIllIII11l);
      this.II1Il11l111II11IIl(NoPush.IllIIIIl1lI1111);
      this.II1Il11l111II11IIl(OpenWals.lIl1111IIIlI1Il);
      this.II1Il11l111II11IIl(BaseFinder.II1lI1llII1IIlIIlIl1Il);
      this.II1Il11l111II11IIl(AppleFarm.llII1l1IlI11I1IIl11llII);
      this.II1Il11l111II11IIl(AncientFarm.Il1Ill11IIll1llII1I);
      this.II1Il11l111II11IIl(FastBreak.l11l1111111I11l11l1IIIlllI1);
      this.II1Il11l111II11IIl(AutoLoot.I1lI1IIl11IIIl1l1l);
      this.II1Il11l111II11IIl(AutoMine.Il1I11I1111IIIlIIlI);
      this.II1Il11l111II11IIl(AutoMineFT.III1I11II11l1llIl);
      this.II1Il11l111II11IIl(Nuker.l1I1IIl11ll11IllllIIIl);
      this.II1Il11l111II11IIl(MilanaFarm.Ill1II11IlI11l1l1);
      this.II1Il11l111II11IIl(AutoZamok.Il1I11III11lI11Il11I1lIl);
      this.II1Il11l111II11IIl(AutoPotionBrewing.IIII1I1II1l1II1Ill);
      this.II1Il11l111II11IIl(Bot.ll111l111l1IIIll11I1I);
      this.II1Il11l111II11IIl(AutoWarden.l1Il11l1III1I1l11lIl1lI11IIIl);
      this.II1Il11l111II11IIl(EndLooter.IlIlIIl1IllllIlIIllI1);
      if (II1Il11l111II11IIl.II1Il11l111II11IIl()) {
         this.II1Il11l111II11IIl(FtMineDebug.I111IIlIIIlll11Ill);
      }

      this.II1Il11l111II11IIl(ChestSorter.I111I1Ill1I1I1l11l11I11I1111Il);
      this.II1Il11l111II11IIl(WarpFarm.l1IIl111lIlIl11lIIlI1l1l);
      this.II1Il11l111II11IIl(AutoFarmRW.l1111lIlIl1llIl1IIlIl1I);
      this.II1Il11l111II11IIl(TpLoot.l111lIIlIIIIl);
      this.II1Il11l111II11IIl(TpKeyFinder.l1II111lll11I11I1IllIIl1I);
   }

   private void l1lIlI1I1IIIIIlIIIlII11II() {
      this.II1Il11l111II11IIl(SRPSpoof.lI11ll1l1l1I111II11);
      this.II1Il11l111II11IIl(ViaFabricFix.Il1l11lII);
      this.II1Il11l111II11IIl(CrystalOptimizer.l1II11ll1llII);
      this.II1Il11l111II11IIl(Emotes.l1l1IlIIIIIlIll11l);
      this.II1Il11l111II11IIl(AimBot.lI11lll1I1IlIlll11l11);
      this.II1Il11l111II11IIl(BowAimBot.lllI1l11III);
      this.II1Il11l111II11IIl(TridentAimbot.lIIll1lll1);
      this.II1Il11l111II11IIl(AuctionScan.I11111lIl11l11II11I1);
      if (II1Il11l111II11IIl.II1Il11l111II11IIl()) {
         this.II1Il11l111II11IIl(ItemDebug.lI11l11IIlII1III1l1111);
         this.II1Il11l111II11IIl(ServerProbe.I11III1I1I1lllIlII11);
         this.II1Il11l111II11IIl(PacketAudit.l1IIl11Il1111l1l1llIl);
         this.II1Il11l111II11IIl(CommandProbe.I1l1I11IIlI1IIIlIII1I11lIlIIlI);
         this.II1Il11l111II11IIl(AntiCheatProbe.lIlI11lIIIl);
         this.II1Il11l111II11IIl(ActionMap.Illl11I1lllIl);
         this.II1Il11l111II11IIl(SelfFlag.Il11l1lI1II1II);
         this.II1Il11l111II11IIl(FakePlayer.Ill111l1I11lIIl1ll1I);
         this.II1Il11l111II11IIl(PathTeleport.IlI1llll1IIl);
      }

      this.II1Il11l111II11IIl(ShaderESP.sw);
      this.II1Il11l111II11IIl(ShulkerPreview.l1lll11lI1I11l1l1IIl1IllIl1l1l);
      this.II1Il11l111II11IIl(ServerHelper.lIIl1l11IllIll1l11lI1ll1II);
      this.II1Il11l111II11IIl(DualClient.l1lllllIlllIl1I1);
      this.II1Il11l111II11IIl(StaffExploit.III1l1lll);
      this.II1Il11l111II11IIl(PotionThrower.llI1l1I1Il1I1);
      this.II1Il11l111II11IIl(ElytraHelper.l1Ill1Il1111111I1I1l);
      this.II1Il11l111II11IIl(ItemScroller.l11llIIll1ll);
      this.II1Il11l111II11IIl(ClickAction.lII11llIlllIIlI1Il1Ill1);
      this.II1Il11l111II11IIl(FreeCam.Il1II11llI1111llll);
      this.II1Il11l111II11IIl(PvpSafe.I11llIII1I111111IIIIlIl1);
      this.II1Il11l111II11IIl(CameraTweaks.M);
      this.II1Il11l111II11IIl(AutoAuth.l11lll1IIl);
      this.II1Il11l111II11IIl(AutoCapcha.lllI1III11lI1IIl1);
      this.II1Il11l111II11IIl(AutoPay.lIIlIIIlIll11Ill1Ill1I);
      this.II1Il11l111II11IIl(AutoDuels.lI111l1IIlIlI1lIllll1l1lI);
      this.II1Il11l111II11IIl(AutoLeave.llIll11I1111ll11lIl1lll11I);
      this.II1Il11l111II11IIl(AHHelper.llIlIl1Ill11ll11lll11lI1Il1Il);
      this.II1Il11l111II11IIl(AutoSbor.Il1II111IIIIlIll11II1llII11II1);
      this.II1Il11l111II11IIl(AutoBuy.l1IllIlllIlI11l11);
      this.II1Il11l111II11IIl(AutoCraft.I111lllIllI1l);
      this.II1Il11l111II11IIl(ContainerHelper.I1ll1IlIlIlIl11I11);
      this.II1Il11l111II11IIl(NoInteract.IlIllIlII1lllIll11);
      this.II1Il11l111II11IIl(NoFriendDamage.Il1IlIlIlI1I1II111);
      this.II1Il11l111II11IIl(ChestStealer.lIll1lll111I111II1IIII);
      this.II1Il11l111II11IIl(AutoAccept.IlI11l1IlIIIIII);
      this.II1Il11l111II11IIl(EventTracker.III1llI1l1IIIll111IlI1l1111);
      this.II1Il11l111II11IIl(AutoUse.l11l111I111);
      this.II1Il11l111II11IIl(TapeMouse.I1l1111III);
      this.II1Il11l111II11IIl(AutoRespawn.llII1IIlI11III1I1);
      this.II1Il11l111II11IIl(NameProtect.IIIlIlIl11I1lllIIlIIIIII);
      this.II1Il11l111II11IIl(AutoWeb.lllIl11l1111lIllIIIIllIIII11ll);
      this.II1Il11l111II11IIl(XrayBypass.IIIIllIIlll11lllIl1l11lIll1Il);
      this.II1Il11l111II11IIl(StreamerMode.IlIII1IIlIlll);
   }

   public Module l1lI1IIlI1lI1l11I11IlII111(String var1) {
      return this.Ill11I11I1I.stream().filter(var1x -> var1x.getName().equalsIgnoreCase(var1)).findFirst().orElse(null);
   }
}
