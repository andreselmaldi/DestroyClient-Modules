package dev.slinky.module.impl;

import dev.slinky.client.ClientContext;
import dev.slinky.client.SemanticEvent;
import dev.slinky.client.action.ActionAccess;
import dev.slinky.client.KeyState;
import dev.slinky.module.GrowModule;
import dev.slinky.module.Module;
import dev.slinky.module.ModuleCategory;
import dev.slinky.module.ModuleManager;
import dev.slinky.setting.BooleanSetting;
import dev.slinky.setting.ChoiceSetting;
import dev.slinky.setting.NumberSetting;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MovingObjectPosition;

/**
 * Destroy Client module catalog port.
 * Module names/settings mirror the DestroyClient config (minemen/autoclick).
 * Registered as extras so they do not collide with Grow's recovered catalog.
 */
public final class DestroyModules {
   private DestroyModules() {}

   public static void registerExtras(ModuleManager manager) {
      Module[] all = new Module[] {
         new AirStuckModule(),
         new AntiDisablerModule(),
         new AntiDisarmorModule(),
         new AntiFireballModule(),
         new AntiMixerModule(),
         new ArmorSwitchModule(),
         new AutoConfigModule(),
         new AutoArmorModule(),
         new AutoMinerModule(),
         new BedDefendModule(),
         new BedPlatesModule(),
         new BlockOverlayModule(),
         new BodyModule(),
         new BotsModule(),
         new ChatBlurModule(),
         new CleanHudModule(),
         new ColorsModule(),
         new ConfigsModule(),
         new CustomModelModule(),
         new DestroyCosmeticsModule(),
         new DisablerModule(),
         new DisarmSyncModule(),
         new DisplaceModule(),
         new FastBowModule(),
         new FlyPunchModule(),
         new FocusModule(),
         new GappleWarnModule(),
         new GeneratorTimerModule(),
         new HitTimingModule(),
         new HudEditorModule(),
         new InterfaceModule(),
         new IrcModule(),
         new JumpResetModule(),
         new KillMessageModule(),
         new KillAuraModule(),
         new KillEffectModule(),
         new LoadoutModule(),
         new LunarCosmeticsModule(),
         new MoreKbModule(),
         new MouseDelayFixModule(),
         new PacketHandlerModule(),
         new PartyGamesModule(),
         new PlayerModelModule(),
         new PushbackModule(),
         new ScaffoldModule(),
         new ScoreboardModule(),
         new SilentLavaModule(),
         new SpammerModule(),
         new SpectatorModule(),
         new SpeedBuilderModule(),
         new SpiderModule(),
         new SpotifyModule(),
         new StatusBarModule(),
         new TargetModule(),
         new TargetHudModule(),
         new TimerRangeV2Module(),
         new TntTagModule(),
         new ToggleAlertsModule(),
         new TracersModule(),
         new WTapDestroyModule(),
         new WatermarkModule(),
         new ArrayListModule(),
         new FreecamModule()
      };
      for (Module m : all) {
         if (manager.find(m.getName()) == null) {
            manager.register(m);
         }
      }
   }

   /* ---------------- combat ---------------- */

   public static final class KillAuraModule extends GrowModule {
      private double nextAttack;
      public KillAuraModule() {
         super("killaura", "KillAura", "Attacks nearby targets", ModuleCategory.COMBAT);
         add(new ChoiceSetting("mode", "Mode", 0, "Single", "Switch", "Multi"));
         add(new ChoiceSetting("rotations", "Rotations", 1, "None", "Silent", "Lock"));
         add(new NumberSetting("attack_range", "Attack Range", 3.0D, 1.0D, 6.0D, 0.05D));
         add(new NumberSetting("swing_range", "Swing Range", 3.5D, 1.0D, 6.0D, 0.05D));
         add(new NumberSetting("block_range", "Block Range", 3.5D, 1.0D, 6.0D, 0.05D));
         add(new NumberSetting("fov", "FOV", 360.0D, 1.0D, 360.0D, 1.0D));
         add(new NumberSetting("min_aps", "Min APS", 11.0D, 1.0D, 20.0D, 1.0D));
         add(new NumberSetting("max_aps", "Max APS", 14.0D, 1.0D, 20.0D, 1.0D));
         add(new ChoiceSetting("sort", "Sort", 0, "Distance", "Health", "HurtTime", "FOV"));
         add(new ChoiceSetting("move_fix", "Move Fix", 1, "None", "Silent"));
         add(new BooleanSetting("autoblock", "Autoblock", false));
         add(new BooleanSetting("players", "Players", true));
         add(new BooleanSetting("mobs", "Mobs", false));
         add(new BooleanSetting("animals", "Animals", false));
         add(new BooleanSetting("teams", "Teams", false));
         add(new BooleanSetting("through_walls", "Through Walls", false));
         add(new BooleanSetting("require_press", "Require Press", false));
         add(new NumberSetting("switch_delay", "Switch Delay", 150.0D, 0.0D, 1000.0D, 10.0D));
      }
      @Override public boolean listens(int t) { return t == 0; }
      @Override public void onEvent(ClientContext c, SemanticEvent e) {
         if (e.type != 0 || !c.inputReady()) return;
         if (flag("require_press") && !KeyState.physical(c.minecraft().gameSettings.keyBindAttack)) return;
         double now = (double) System.currentTimeMillis() / 1000.0D;
         double aps = Math.max(number("min_aps"), 1.0F);
         if (now < nextAttack) return;
         nextAttack = now + (1.0D / aps);
         MovingObjectPosition hit = c.minecraft().objectMouseOver;
         if (hit != null && hit.typeOfHit == MovingObjectPosition.MovingObjectType.ENTITY && hit.entityHit instanceof EntityPlayer && hit.entityHit != c.player()) {
            ActionAccess.increment(c.minecraft().gameSettings.keyBindAttack);
         }
      }
   }

   public static final class MoreKbModule extends GrowModule {
      public MoreKbModule() {
         super("morekb", "MoreKB", "Extra knockback by sprint reset timing", ModuleCategory.COMBAT);
         add(new ChoiceSetting("mode", "Mode", 0, "Legit", "Legit Fast", "Packet"));
         add(new NumberSetting("min_delay_ticks", "Min Delay (ticks)", 2.0D, 0.0D, 20.0D, 1.0D));
         add(new NumberSetting("max_delay_ticks", "Max Delay (ticks)", 2.0D, 0.0D, 20.0D, 1.0D));
         add(new NumberSetting("chance", "Chance (%)", 100.0D, 0.0D, 100.0D, 1.0D));
      }
      @Override public boolean listens(int t) { return t == 0; }
      @Override public void onEvent(ClientContext c, SemanticEvent e) {
         if (e.type != 0 || !c.inputReady()) return;
         if (c.player().isSprinting() && c.player().isSwingInProgress) {
            c.player().setSprinting(false);
            c.player().setSprinting(true);
         }
      }
   }

   public static final class JumpResetModule extends GrowModule {
      public JumpResetModule() {
         super("jumpreset", "Jump Reset", "Jumps on hit to reduce knockback", ModuleCategory.COMBAT);
         add(new NumberSetting("chance", "Chance (%)", 100.0D, 0.0D, 100.0D, 1.0D));
      }
      @Override public boolean listens(int t) { return t == 0; }
      @Override public void onEvent(ClientContext c, SemanticEvent e) {
         if (e.type != 0 || !c.inputReady()) return;
         if (c.player().hurtTime > 0 && c.player().onGround && Math.random() * 100.0D <= number("chance")) {
            c.player().jump();
         }
      }
   }

   public static final class HitTimingModule extends GrowModule {
      public HitTimingModule() {
         super("hittiming", "Hit Timing", "Times hits for knockback/crit windows", ModuleCategory.COMBAT);
         add(new ChoiceSetting("mode", "Mode", 0, "Hold", "Release"));
         add(new ChoiceSetting("priority", "Priority", 0, "Knockback", "Damage"));
         add(new NumberSetting("chance", "Chance", 90.0D, 0.0D, 100.0D, 1.0D));
      }
   }

   public static final class AutoArmorModule extends GrowModule {
      public AutoArmorModule() {
         super("autoarmor", "AutoArmor", "Equips best armor automatically", ModuleCategory.UTILITY);
         add(new NumberSetting("delay_ms", "Delay (ms)", 50.0D, 0.0D, 500.0D, 10.0D));
         add(new BooleanSetting("legit_mode", "Legit Mode", false));
         add(new BooleanSetting("on_inventory_open", "On Inventory Open", false));
      }
   }

   public static final class ArmorSwitchModule extends GrowModule {
      public ArmorSwitchModule() {
         super("armorswitch", "ArmorSwitch", "Switches armor sets on key", ModuleCategory.UTILITY);
         add(new ChoiceSetting("set_1", "Set 1", 0, "Diamond", "Iron", "Gold", "Leather"));
         add(new ChoiceSetting("set_2", "Set 2", 1, "Diamond", "Iron", "Gold", "Leather"));
         add(new BooleanSetting("legit_mode", "Legit Mode", false));
      }
   }

   public static final class FastBowModule extends GrowModule {
      public FastBowModule() {
         super("fastbow", "FastBow", "Fires bows faster", ModuleCategory.COMBAT);
         add(new ChoiceSetting("mode", "Mode", 0, "Legit", "Packet"));
         add(new NumberSetting("charge", "Charge", 20.0D, 1.0D, 20.0D, 1.0D));
         add(new BooleanSetting("require_bow", "Require Bow", false));
      }
   }

   public static final class FlyPunchModule extends GrowModule {
      public FlyPunchModule() {
         super("flypunch", "FlyPunch", "Punches players upward while flying", ModuleCategory.COMBAT);
      }
   }

   public static final class WTapDestroyModule extends GrowModule {
      public WTapDestroyModule() {
         super("wtap_destroy", "W-Tap", "W-tap sprint reset (Destroy profile)", ModuleCategory.COMBAT);
      }
      @Override public boolean listens(int t) { return t == 0; }
      @Override public void onEvent(ClientContext c, SemanticEvent e) {
         if (e.type != 0 || !c.inputReady()) return;
         if (c.player().isSwingInProgress && c.player().isSprinting()) {
            c.player().setSprinting(false);
         }
      }
   }

   /* ---------------- movement ---------------- */

   public static final class AirStuckModule extends GrowModule {
      public AirStuckModule() {
         super("airstuck", "Air Stuck", "Freezes movement in air", ModuleCategory.MOVEMENT);
         add(new BooleanSetting("sneak", "Sneak", false));
         add(new ChoiceSetting("mode", "Mode", 0, "NoRotate", "Rotate"));
         add(new BooleanSetting("only_in_air", "OnlyInAir", false));
      }
      @Override public boolean listens(int t) { return t == 0; }
      @Override public void onEvent(ClientContext c, SemanticEvent e) {
         if (e.type != 0 || !c.inputReady()) return;
         if (flag("only_in_air") && c.player().onGround) return;
         c.player().motionX = 0.0D; c.player().motionY = 0.0D; c.player().motionZ = 0.0D;
      }
   }

   public static final class ScaffoldModule extends GrowModule {
      public ScaffoldModule() {
         super("scaffold", "Scaffold", "Places blocks under you", ModuleCategory.MOVEMENT);
         add(new ChoiceSetting("mode", "Mode", 0, "Humanized", "Legit", "Godbridge"));
         add(new BooleanSetting("swing", "Swing", false));
         add(new BooleanSetting("tower", "Tower", false));
         add(new ChoiceSetting("tower_mode", "Tower Mode", 0, "Legit", "Vanilla"));
         add(new BooleanSetting("tower_while_moving", "Tower While Moving", false));
         add(new BooleanSetting("same_y", "Same Y", false));
         add(new BooleanSetting("safe_walk", "Safe Walk", false));
         add(new BooleanSetting("auto_swap", "Auto Swap", false));
         add(new NumberSetting("rotation_speed", "Rotation Speed", 140.0D, 1.0D, 180.0D, 1.0D));
         add(new NumberSetting("silent_switch_delay", "Silent Switch Delay", 0.0D, 0.0D, 10.0D, 1.0D));
      }
   }

   public static final class SpiderModule extends GrowModule {
      public SpiderModule() {
         super("spider", "Spider", "Climbs walls", ModuleCategory.MOVEMENT);
         add(new ChoiceSetting("mode", "Mode", 0, "Vanilla", "Jump"));
      }
   }

   public static final class SpeedBuilderModule extends GrowModule {
      public SpeedBuilderModule() {
         super("speedbuilder", "SpeedBuilder", "Faster bridge building assist", ModuleCategory.MOVEMENT);
      }
   }

   public static final class DisplaceModule extends GrowModule {
      public DisplaceModule() {
         super("displace", "Displace", "Displaces knockback movement", ModuleCategory.MOVEMENT);
      }
   }

   public static final class SilentLavaModule extends GrowModule {
      public SilentLavaModule() {
         super("silentlava", "Silent Lava", "Silently handles lava interactions", ModuleCategory.MOVEMENT);
      }
   }

   /* ---------------- player / utility ---------------- */

   public static final class AntiDisablerModule extends GrowModule {
      public AntiDisablerModule() {
         super("antidisabler", "Anti Disabler", "Detects and counters anticheat disabler checks", ModuleCategory.UTILITY);
         add(new NumberSetting("guard_delay", "Guard Delay", 90.0D, 0.0D, 500.0D, 1.0D));
         add(new BooleanSetting("self_disabler_guard", "Self Disabler Guard", false));
         add(new BooleanSetting("chat_flood_alert", "Chat Flood Alert", false));
         add(new BooleanSetting("sound_flood_alert", "Sound Flood Alert", false));
         add(new BooleanSetting("disconnect_analyzer", "Disconnect Analyzer", false));
         add(new NumberSetting("chat_limit", "Chat/s Limit", 25.0D, 1.0D, 100.0D, 1.0D));
         add(new NumberSetting("sound_limit", "Sound/s Limit", 60.0D, 1.0D, 200.0D, 1.0D));
      }
   }

   public static final class AntiDisarmorModule extends GrowModule {
      public AntiDisarmorModule() {
         super("antidisarmor", "AntiDisarmor", "Prevents armor from being removed", ModuleCategory.UTILITY);
         add(new BooleanSetting("reequip_after_removal", "Re-equip After Removal", false));
      }
   }

   public static final class AntiFireballModule extends GrowModule {
      public AntiFireballModule() {
         super("antifireball", "AntiFireball", "Deflects/knocks fireballs away", ModuleCategory.UTILITY);
         add(new NumberSetting("range", "Range", 3.4D, 1.0D, 8.0D, 0.1D));
         add(new BooleanSetting("auto_move", "Auto Move", false));
         add(new ChoiceSetting("direction", "Direction", 0, "Crosshair", "Away"));
         add(new ChoiceSetting("rotation", "Rotation", 0, "Silent", "Legit"));
         add(new NumberSetting("rotation_speed", "Rotation Speed", 80.0D, 1.0D, 180.0D, 1.0D));
      }
   }

   public static final class AntiMixerModule extends GrowModule {
      public AntiMixerModule() {
         super("antimixer", "AntiMixer", "Prevents mixer-related abuse", ModuleCategory.UTILITY);
         add(new NumberSetting("watch_ms", "Watch (ms)", 1000.0D, 100.0D, 5000.0D, 50.0D));
      }
   }

   public static final class AutoConfigModule extends GrowModule {
      public AutoConfigModule() {
         super("autoconfig", "Auto Config", "Auto-loads config per server", ModuleCategory.UTILITY);
      }
   }

   public static final class AutoMinerModule extends GrowModule {
      public AutoMinerModule() {
         super("autominer", "AutoMiner", "Mines blocks automatically", ModuleCategory.UTILITY);
      }
   }

   public static final class BedDefendModule extends GrowModule {
      public BedDefendModule() {
         super("beddefend", "Bed Defend", "Defends bed automatically", ModuleCategory.UTILITY);
      }
   }

   public static final class BedPlatesModule extends GrowModule {
      public BedPlatesModule() {
         super("bedplates", "Bed Plates", "Shows bed cover blocks", ModuleCategory.RENDER);
      }
   }

   public static final class BlockOverlayModule extends GrowModule {
      public BlockOverlayModule() {
         super("blockoverlay", "Block Overlay", "Highlights targeted block", ModuleCategory.RENDER);
      }
   }

   public static final class BodyModule extends GrowModule {
      public BodyModule() {
         super("body", "Body", "Body rotation/pose options", ModuleCategory.RENDER);
      }
   }

   public static final class BotsModule extends GrowModule {
      public BotsModule() {
         super("bots", "Bots", "Flags known bots", ModuleCategory.UTILITY);
      }
   }

   public static final class ChatBlurModule extends GrowModule {
      public ChatBlurModule() {
         super("chatblur", "Chat Blur", "Blurs chat background", ModuleCategory.VISUALS);
      }
   }

   public static final class CleanHudModule extends GrowModule {
      public CleanHudModule() {
         super("cleanhud", "Clean HUD", "Hides vanilla HUD elements", ModuleCategory.VISUALS);
      }
   }

   public static final class ColorsModule extends GrowModule {
      public ColorsModule() {
         super("colors", "Colors", "Global client colors", ModuleCategory.VISUALS);
      }
   }

   public static final class ConfigsModule extends GrowModule {
      public ConfigsModule() {
         super("configs", "Configs", "Config manager UI", ModuleCategory.UTILITY);
      }
   }

   public static final class CustomModelModule extends GrowModule {
      public CustomModelModule() {
         super("custommodel", "Custom Model", "Custom player model", ModuleCategory.RENDER);
      }
   }

   public static final class DestroyCosmeticsModule extends GrowModule {
      public DestroyCosmeticsModule() {
         super("destroycosmetics", "Destroy Cosmetics", "Destroy client cosmetics", ModuleCategory.VISUALS);
      }
   }

   public static final class DisablerModule extends GrowModule {
      public DisablerModule() {
         super("disabler", "Disabler", "Disables anticheat checks (server-specific)", ModuleCategory.UTILITY);
         add(new ChoiceSetting("delay_mode", "Delay Mode", 0, "Configurable", "Auto"));
         add(new NumberSetting("delay", "Delay", 1500.0D, 0.0D, 5000.0D, 50.0D));
         add(new ChoiceSetting("c00_mode", "C00 Mode", 0, "Off", "On"));
         add(new BooleanSetting("show_0ms_tab", "Show 0ms in Tab", false));
         add(new BooleanSetting("lobby_grace", "Lobby Grace", false));
      }
   }

   public static final class DisarmSyncModule extends GrowModule {
      public DisarmSyncModule() {
         super("disarmsync", "DisarmSync", "Syncs disarm state", ModuleCategory.COMBAT);
      }
   }

   public static final class FocusModule extends GrowModule {
      public FocusModule() {
         super("focus", "Focus", "Focuses a single target", ModuleCategory.COMBAT);
      }
   }

   public static final class GappleWarnModule extends GrowModule {
      public GappleWarnModule() {
         super("gapplewarn", "Gapple Warn", "Warns when enemy gaps", ModuleCategory.VISUALS);
      }
   }

   public static final class GeneratorTimerModule extends GrowModule {
      public GeneratorTimerModule() {
         super("generatortimer", "Generator Timer", "Shows generator timers", ModuleCategory.VISUALS);
      }
   }

   public static final class HudEditorModule extends GrowModule {
      public HudEditorModule() {
         super("hudeditor", "HUD Editor", "Edit HUD element positions", ModuleCategory.VISUALS);
      }
   }

   public static final class InterfaceModule extends GrowModule {
      public InterfaceModule() {
         super("interface", "Interface", "Client interface settings", ModuleCategory.VISUALS);
      }
   }

   public static final class IrcModule extends GrowModule {
      public IrcModule() {
         super("irc", "IRC", "Client IRC chat", ModuleCategory.UTILITY);
      }
   }

   public static final class KillMessageModule extends GrowModule {
      public KillMessageModule() {
         super("killmessage", "Kill Message", "Sends message on kill", ModuleCategory.UTILITY);
      }
   }

   public static final class KillEffectModule extends GrowModule {
      public KillEffectModule() {
         super("killeffect", "KillEffect", "Effect on kill", ModuleCategory.RENDER);
      }
   }

   public static final class LoadoutModule extends GrowModule {
      public LoadoutModule() {
         super("loadout", "Loadout", "Auto loadout selection", ModuleCategory.UTILITY);
      }
   }

   public static final class LunarCosmeticsModule extends GrowModule {
      public LunarCosmeticsModule() {
         super("lunarcosmetics", "Lunar Cosmetics", "Lunar cosmetics tweaks", ModuleCategory.VISUALS);
      }
   }

   public static final class MouseDelayFixModule extends GrowModule {
      public MouseDelayFixModule() {
         super("mousedelayfix", "MouseDelayFix", "Removes 1.8 mouse delay", ModuleCategory.UTILITY);
      }
   }

   public static final class PacketHandlerModule extends GrowModule {
      public PacketHandlerModule() {
         super("packethandler", "Packet Handler", "Packet debug/handling", ModuleCategory.UTILITY);
      }
   }

   public static final class PartyGamesModule extends GrowModule {
      public PartyGamesModule() {
         super("partygames", "PartyGames", "Party games helpers", ModuleCategory.UTILITY);
      }
   }

   public static final class PlayerModelModule extends GrowModule {
      public PlayerModelModule() {
         super("playermodel", "Player Model", "Custom local player model", ModuleCategory.RENDER);
      }
   }

   public static final class PushbackModule extends GrowModule {
      public PushbackModule() {
         super("pushback", "Pushback", "Pushback control", ModuleCategory.MOVEMENT);
      }
   }

   public static final class ScoreboardModule extends GrowModule {
      public ScoreboardModule() {
         super("scoreboard", "Scoreboard", "Scoreboard customization", ModuleCategory.VISUALS);
      }
   }

   public static final class SpammerModule extends GrowModule {
      public SpammerModule() {
         super("spammer", "Spammer", "Chat spammer", ModuleCategory.UTILITY);
         add(new NumberSetting("delay_ms", "Delay (ms)", 3000.0D, 100.0D, 20000.0D, 100.0D));
      }
   }

   public static final class SpectatorModule extends GrowModule {
      public SpectatorModule() {
         super("spectator", "Spectator", "Spectator mode helper", ModuleCategory.UTILITY);
      }
   }

   public static final class SpotifyModule extends GrowModule {
      public SpotifyModule() {
         super("spotify", "Spotify", "Spotify overlay", ModuleCategory.VISUALS);
      }
   }

   public static final class StatusBarModule extends GrowModule {
      public StatusBarModule() {
         super("statusbar", "Status Bar", "HUD status bar", ModuleCategory.VISUALS);
      }
   }

   public static final class TargetModule extends GrowModule {
      public TargetModule() {
         super("target", "Target", "Target selection settings", ModuleCategory.COMBAT);
      }
   }

   public static final class TargetHudModule extends GrowModule {
      public TargetHudModule() {
         super("targethud", "Target HUD", "Shows current target info", ModuleCategory.VISUALS);
      }
   }

   public static final class TimerRangeV2Module extends GrowModule {
      public TimerRangeV2Module() {
         super("timerrangev2", "Timer Range V2", "Timer range v2", ModuleCategory.COMBAT);
      }
   }

   public static final class TntTagModule extends GrowModule {
      public TntTagModule() {
         super("tnttag", "TntTag", "TNT Tag helpers", ModuleCategory.UTILITY);
      }
   }

   public static final class ToggleAlertsModule extends GrowModule {
      public ToggleAlertsModule() {
         super("togglealerts", "Toggle Alerts", "Alerts on module toggle", ModuleCategory.VISUALS);
      }
   }

   public static final class TracersModule extends GrowModule {
      public TracersModule() {
         super("tracers", "Tracers", "Draws lines to players", ModuleCategory.RENDER);
      }
   }

   public static final class WatermarkModule extends GrowModule {
      public WatermarkModule() {
         super("watermark", "Watermark", "Client watermark", ModuleCategory.VISUALS);
      }
   }

   public static final class ArrayListModule extends GrowModule {
      public ArrayListModule() {
         super("arraylist", "ArrayList", "Shows enabled modules list", ModuleCategory.VISUALS);
      }
   }

   public static final class FreecamModule extends GrowModule {
      private double oldX, oldY, oldZ;
      public FreecamModule() {
         super("freecam", "Freecam", "Detaches camera for free movement", ModuleCategory.RENDER);
         add(new NumberSetting("speed", "Speed", 1.0D, 0.1D, 5.0D, 0.1D));
      }
      @Override protected void onEnable(ClientContext c) {
         if (c.player() != null) { oldX = c.player().posX; oldY = c.player().posY; oldZ = c.player().posZ; }
      }
      @Override protected void onDisable(ClientContext c) {
         if (c.player() != null) { c.player().setPosition(oldX, oldY, oldZ); c.player().motionX = c.player().motionY = c.player().motionZ = 0.0D; }
      }
      @Override public boolean listens(int t) { return t == 0; }
      @Override public void onEvent(ClientContext c, SemanticEvent e) {
         if (e.type != 0 || !c.inputReady()) return;
         c.player().motionY = 0.0D;
         c.player().capabilities.isFlying = true;
         c.player().capabilities.setFlySpeed((float) (number("speed") * 0.05D));
      }
   }
}
