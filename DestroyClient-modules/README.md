# Destroy Client — module catalog (port a GrowClient)

- Fuente: `DestroyModules.java` (25040 bytes, 63 modulos)
- Clases compiladas: `classes/dev/slinky/module/impl/DestroyModules*.class` (64 archivos)
- Registro: `DestroyModules.registerExtras(ModuleManager)` (agrega los extras sin pisar el catalogo de Grow)
- Base: cada modulo extiende `dev.slinky.module.GrowModule` (vive en GrowClient, no en esta carpeta)

| # | id | nombre | categoria | clase | settings | descripcion |
|---|---|---|---|---|---|---|
| 1 | `killaura` | KillAura | COMBAT | `KillAuraModule` | 18 | Attacks nearby targets |
| 2 | `morekb` | MoreKB | COMBAT | `MoreKbModule` | 4 | Extra knockback by sprint reset timing |
| 3 | `jumpreset` | Jump Reset | COMBAT | `JumpResetModule` | 1 | Jumps on hit to reduce knockback |
| 4 | `hittiming` | Hit Timing | COMBAT | `HitTimingModule` | 3 | Times hits for knockback/crit windows |
| 5 | `autoarmor` | AutoArmor | UTILITY | `AutoArmorModule` | 3 | Equips best armor automatically |
| 6 | `armorswitch` | ArmorSwitch | UTILITY | `ArmorSwitchModule` | 3 | Switches armor sets on key |
| 7 | `fastbow` | FastBow | COMBAT | `FastBowModule` | 3 | Fires bows faster |
| 8 | `flypunch` | FlyPunch | COMBAT | `FlyPunchModule` | 0 | Punches players upward while flying |
| 9 | `wtap_destroy` | W-Tap | COMBAT | `WTapDestroyModule` | 0 | W-tap sprint reset (Destroy profile) |
| 10 | `airstuck` | Air Stuck | MOVEMENT | `AirStuckModule` | 3 | Freezes movement in air |
| 11 | `scaffold` | Scaffold | MOVEMENT | `ScaffoldModule` | 10 | Places blocks under you |
| 12 | `spider` | Spider | MOVEMENT | `SpiderModule` | 1 | Climbs walls |
| 13 | `speedbuilder` | SpeedBuilder | MOVEMENT | `SpeedBuilderModule` | 0 | Faster bridge building assist |
| 14 | `displace` | Displace | MOVEMENT | `DisplaceModule` | 0 | Displaces knockback movement |
| 15 | `silentlava` | Silent Lava | MOVEMENT | `SilentLavaModule` | 0 | Silently handles lava interactions |
| 16 | `antidisabler` | Anti Disabler | UTILITY | `AntiDisablerModule` | 7 | Detects and counters anticheat disabler checks |
| 17 | `antidisarmor` | AntiDisarmor | UTILITY | `AntiDisarmorModule` | 1 | Prevents armor from being removed |
| 18 | `antifireball` | AntiFireball | UTILITY | `AntiFireballModule` | 5 | Deflects/knocks fireballs away |
| 19 | `antimixer` | AntiMixer | UTILITY | `AntiMixerModule` | 1 | Prevents mixer-related abuse |
| 20 | `autoconfig` | Auto Config | UTILITY | `AutoConfigModule` | 0 | Auto-loads config per server |
| 21 | `autominer` | AutoMiner | UTILITY | `AutoMinerModule` | 0 | Mines blocks automatically |
| 22 | `beddefend` | Bed Defend | UTILITY | `BedDefendModule` | 0 | Defends bed automatically |
| 23 | `bedplates` | Bed Plates | RENDER | `BedPlatesModule` | 0 | Shows bed cover blocks |
| 24 | `blockoverlay` | Block Overlay | RENDER | `BlockOverlayModule` | 0 | Highlights targeted block |
| 25 | `body` | Body | RENDER | `BodyModule` | 0 | Body rotation/pose options |
| 26 | `bots` | Bots | UTILITY | `BotsModule` | 0 | Flags known bots |
| 27 | `chatblur` | Chat Blur | VISUALS | `ChatBlurModule` | 0 | Blurs chat background |
| 28 | `cleanhud` | Clean HUD | VISUALS | `CleanHudModule` | 0 | Hides vanilla HUD elements |
| 29 | `colors` | Colors | VISUALS | `ColorsModule` | 0 | Global client colors |
| 30 | `configs` | Configs | UTILITY | `ConfigsModule` | 0 | Config manager UI |
| 31 | `custommodel` | Custom Model | RENDER | `CustomModelModule` | 0 | Custom player model |
| 32 | `destroycosmetics` | Destroy Cosmetics | VISUALS | `DestroyCosmeticsModule` | 0 | Destroy client cosmetics |
| 33 | `disabler` | Disabler | UTILITY | `DisablerModule` | 5 | Disables anticheat checks (server-specific) |
| 34 | `disarmsync` | DisarmSync | COMBAT | `DisarmSyncModule` | 0 | Syncs disarm state |
| 35 | `focus` | Focus | COMBAT | `FocusModule` | 0 | Focuses a single target |
| 36 | `gapplewarn` | Gapple Warn | VISUALS | `GappleWarnModule` | 0 | Warns when enemy gaps |
| 37 | `generatortimer` | Generator Timer | VISUALS | `GeneratorTimerModule` | 0 | Shows generator timers |
| 38 | `hudeditor` | HUD Editor | VISUALS | `HudEditorModule` | 0 | Edit HUD element positions |
| 39 | `interface` | Interface | VISUALS | `InterfaceModule` | 0 | Client interface settings |
| 40 | `irc` | IRC | UTILITY | `IrcModule` | 0 | Client IRC chat |
| 41 | `killmessage` | Kill Message | UTILITY | `KillMessageModule` | 0 | Sends message on kill |
| 42 | `killeffect` | KillEffect | RENDER | `KillEffectModule` | 0 | Effect on kill |
| 43 | `loadout` | Loadout | UTILITY | `LoadoutModule` | 0 | Auto loadout selection |
| 44 | `lunarcosmetics` | Lunar Cosmetics | VISUALS | `LunarCosmeticsModule` | 0 | Lunar cosmetics tweaks |
| 45 | `mousedelayfix` | MouseDelayFix | UTILITY | `MouseDelayFixModule` | 0 | Removes 1.8 mouse delay |
| 46 | `packethandler` | Packet Handler | UTILITY | `PacketHandlerModule` | 0 | Packet debug/handling |
| 47 | `partygames` | PartyGames | UTILITY | `PartyGamesModule` | 0 | Party games helpers |
| 48 | `playermodel` | Player Model | RENDER | `PlayerModelModule` | 0 | Custom local player model |
| 49 | `pushback` | Pushback | MOVEMENT | `PushbackModule` | 0 | Pushback control |
| 50 | `scoreboard` | Scoreboard | VISUALS | `ScoreboardModule` | 0 | Scoreboard customization |
| 51 | `spammer` | Spammer | UTILITY | `SpammerModule` | 1 | Chat spammer |
| 52 | `spectator` | Spectator | UTILITY | `SpectatorModule` | 0 | Spectator mode helper |
| 53 | `spotify` | Spotify | VISUALS | `SpotifyModule` | 0 | Spotify overlay |
| 54 | `statusbar` | Status Bar | VISUALS | `StatusBarModule` | 0 | HUD status bar |
| 55 | `target` | Target | COMBAT | `TargetModule` | 0 | Target selection settings |
| 56 | `targethud` | Target HUD | VISUALS | `TargetHudModule` | 0 | Shows current target info |
| 57 | `timerrangev2` | Timer Range V2 | COMBAT | `TimerRangeV2Module` | 0 | Timer range v2 |
| 58 | `tnttag` | TntTag | UTILITY | `TntTagModule` | 0 | TNT Tag helpers |
| 59 | `togglealerts` | Toggle Alerts | VISUALS | `ToggleAlertsModule` | 0 | Alerts on module toggle |
| 60 | `tracers` | Tracers | RENDER | `TracersModule` | 0 | Draws lines to players |
| 61 | `watermark` | Watermark | VISUALS | `WatermarkModule` | 0 | Client watermark |
| 62 | `arraylist` | ArrayList | VISUALS | `ArrayListModule` | 0 | Shows enabled modules list |
| 63 | `freecam` | Freecam | RENDER | `FreecamModule` | 1 | Detaches camera for free movement |

## Settings por modulo

### KillAura (`killaura`) — COMBAT
- `mode` (Mode) — opciones: Single, Switch, Multi · default idx 0
- `rotations` (Rotations) — opciones: None, Silent, Lock · default idx 1
- `attack_range` (Attack Range) — default 3.0 · rango 1.0..6.0 · paso 0.05
- `swing_range` (Swing Range) — default 3.5 · rango 1.0..6.0 · paso 0.05
- `block_range` (Block Range) — default 3.5 · rango 1.0..6.0 · paso 0.05
- `fov` (FOV) — default 360.0 · rango 1.0..360.0 · paso 1.0
- `min_aps` (Min APS) — default 11.0 · rango 1.0..20.0 · paso 1.0
- `max_aps` (Max APS) — default 14.0 · rango 1.0..20.0 · paso 1.0
- `sort` (Sort) — opciones: Distance, Health, HurtTime, FOV · default idx 0
- `move_fix` (Move Fix) — opciones: None, Silent · default idx 1
- `autoblock` (Autoblock) — default false
- `players` (Players) — default true
- `mobs` (Mobs) — default false
- `animals` (Animals) — default false
- `teams` (Teams) — default false
- `through_walls` (Through Walls) — default false
- `require_press` (Require Press) — default false
- `switch_delay` (Switch Delay) — default 150.0 · rango 0.0..1000.0 · paso 10.0

### MoreKB (`morekb`) — COMBAT
- `mode` (Mode) — opciones: Legit, Legit Fast, Packet · default idx 0
- `min_delay_ticks` (Min Delay (ticks)) — default 2.0 · rango 0.0..20.0 · paso 1.0
- `max_delay_ticks` (Max Delay (ticks)) — default 2.0 · rango 0.0..20.0 · paso 1.0
- `chance` (Chance (%)) — default 100.0 · rango 0.0..100.0 · paso 1.0

### Jump Reset (`jumpreset`) — COMBAT
- `chance` (Chance (%)) — default 100.0 · rango 0.0..100.0 · paso 1.0

### Hit Timing (`hittiming`) — COMBAT
- `mode` (Mode) — opciones: Hold, Release · default idx 0
- `priority` (Priority) — opciones: Knockback, Damage · default idx 0
- `chance` (Chance) — default 90.0 · rango 0.0..100.0 · paso 1.0

### AutoArmor (`autoarmor`) — UTILITY
- `delay_ms` (Delay (ms)) — default 50.0 · rango 0.0..500.0 · paso 10.0
- `legit_mode` (Legit Mode) — default false
- `on_inventory_open` (On Inventory Open) — default false

### ArmorSwitch (`armorswitch`) — UTILITY
- `set_1` (Set 1) — opciones: Diamond, Iron, Gold, Leather · default idx 0
- `set_2` (Set 2) — opciones: Diamond, Iron, Gold, Leather · default idx 1
- `legit_mode` (Legit Mode) — default false

### FastBow (`fastbow`) — COMBAT
- `mode` (Mode) — opciones: Legit, Packet · default idx 0
- `charge` (Charge) — default 20.0 · rango 1.0..20.0 · paso 1.0
- `require_bow` (Require Bow) — default false

### FlyPunch (`flypunch`) — COMBAT
- (sin settings)

### W-Tap (`wtap_destroy`) — COMBAT
- (sin settings)

### Air Stuck (`airstuck`) — MOVEMENT
- `sneak` (Sneak) — default false
- `mode` (Mode) — opciones: NoRotate, Rotate · default idx 0
- `only_in_air` (OnlyInAir) — default false

### Scaffold (`scaffold`) — MOVEMENT
- `mode` (Mode) — opciones: Humanized, Legit, Godbridge · default idx 0
- `swing` (Swing) — default false
- `tower` (Tower) — default false
- `tower_mode` (Tower Mode) — opciones: Legit, Vanilla · default idx 0
- `tower_while_moving` (Tower While Moving) — default false
- `same_y` (Same Y) — default false
- `safe_walk` (Safe Walk) — default false
- `auto_swap` (Auto Swap) — default false
- `rotation_speed` (Rotation Speed) — default 140.0 · rango 1.0..180.0 · paso 1.0
- `silent_switch_delay` (Silent Switch Delay) — default 0.0 · rango 0.0..10.0 · paso 1.0

### Spider (`spider`) — MOVEMENT
- `mode` (Mode) — opciones: Vanilla, Jump · default idx 0

### SpeedBuilder (`speedbuilder`) — MOVEMENT
- (sin settings)

### Displace (`displace`) — MOVEMENT
- (sin settings)

### Silent Lava (`silentlava`) — MOVEMENT
- (sin settings)

### Anti Disabler (`antidisabler`) — UTILITY
- `guard_delay` (Guard Delay) — default 90.0 · rango 0.0..500.0 · paso 1.0
- `self_disabler_guard` (Self Disabler Guard) — default false
- `chat_flood_alert` (Chat Flood Alert) — default false
- `sound_flood_alert` (Sound Flood Alert) — default false
- `disconnect_analyzer` (Disconnect Analyzer) — default false
- `chat_limit` (Chat/s Limit) — default 25.0 · rango 1.0..100.0 · paso 1.0
- `sound_limit` (Sound/s Limit) — default 60.0 · rango 1.0..200.0 · paso 1.0

### AntiDisarmor (`antidisarmor`) — UTILITY
- `reequip_after_removal` (Re-equip After Removal) — default false

### AntiFireball (`antifireball`) — UTILITY
- `range` (Range) — default 3.4 · rango 1.0..8.0 · paso 0.1
- `auto_move` (Auto Move) — default false
- `direction` (Direction) — opciones: Crosshair, Away · default idx 0
- `rotation` (Rotation) — opciones: Silent, Legit · default idx 0
- `rotation_speed` (Rotation Speed) — default 80.0 · rango 1.0..180.0 · paso 1.0

### AntiMixer (`antimixer`) — UTILITY
- `watch_ms` (Watch (ms)) — default 1000.0 · rango 100.0..5000.0 · paso 50.0

### Auto Config (`autoconfig`) — UTILITY
- (sin settings)

### AutoMiner (`autominer`) — UTILITY
- (sin settings)

### Bed Defend (`beddefend`) — UTILITY
- (sin settings)

### Bed Plates (`bedplates`) — RENDER
- (sin settings)

### Block Overlay (`blockoverlay`) — RENDER
- (sin settings)

### Body (`body`) — RENDER
- (sin settings)

### Bots (`bots`) — UTILITY
- (sin settings)

### Chat Blur (`chatblur`) — VISUALS
- (sin settings)

### Clean HUD (`cleanhud`) — VISUALS
- (sin settings)

### Colors (`colors`) — VISUALS
- (sin settings)

### Configs (`configs`) — UTILITY
- (sin settings)

### Custom Model (`custommodel`) — RENDER
- (sin settings)

### Destroy Cosmetics (`destroycosmetics`) — VISUALS
- (sin settings)

### Disabler (`disabler`) — UTILITY
- `delay_mode` (Delay Mode) — opciones: Configurable, Auto · default idx 0
- `delay` (Delay) — default 1500.0 · rango 0.0..5000.0 · paso 50.0
- `c00_mode` (C00 Mode) — opciones: Off, On · default idx 0
- `show_0ms_tab` (Show 0ms in Tab) — default false
- `lobby_grace` (Lobby Grace) — default false

### DisarmSync (`disarmsync`) — COMBAT
- (sin settings)

### Focus (`focus`) — COMBAT
- (sin settings)

### Gapple Warn (`gapplewarn`) — VISUALS
- (sin settings)

### Generator Timer (`generatortimer`) — VISUALS
- (sin settings)

### HUD Editor (`hudeditor`) — VISUALS
- (sin settings)

### Interface (`interface`) — VISUALS
- (sin settings)

### IRC (`irc`) — UTILITY
- (sin settings)

### Kill Message (`killmessage`) — UTILITY
- (sin settings)

### KillEffect (`killeffect`) — RENDER
- (sin settings)

### Loadout (`loadout`) — UTILITY
- (sin settings)

### Lunar Cosmetics (`lunarcosmetics`) — VISUALS
- (sin settings)

### MouseDelayFix (`mousedelayfix`) — UTILITY
- (sin settings)

### Packet Handler (`packethandler`) — UTILITY
- (sin settings)

### PartyGames (`partygames`) — UTILITY
- (sin settings)

### Player Model (`playermodel`) — RENDER
- (sin settings)

### Pushback (`pushback`) — MOVEMENT
- (sin settings)

### Scoreboard (`scoreboard`) — VISUALS
- (sin settings)

### Spammer (`spammer`) — UTILITY
- `delay_ms` (Delay (ms)) — default 3000.0 · rango 100.0..20000.0 · paso 100.0

### Spectator (`spectator`) — UTILITY
- (sin settings)

### Spotify (`spotify`) — VISUALS
- (sin settings)

### Status Bar (`statusbar`) — VISUALS
- (sin settings)

### Target (`target`) — COMBAT
- (sin settings)

### Target HUD (`targethud`) — VISUALS
- (sin settings)

### Timer Range V2 (`timerrangev2`) — COMBAT
- (sin settings)

### TntTag (`tnttag`) — UTILITY
- (sin settings)

### Toggle Alerts (`togglealerts`) — VISUALS
- (sin settings)

### Tracers (`tracers`) — RENDER
- (sin settings)

### Watermark (`watermark`) — VISUALS
- (sin settings)

### ArrayList (`arraylist`) — VISUALS
- (sin settings)

### Freecam (`freecam`) — RENDER
- `speed` (Speed) — default 1.0 · rango 0.1..5.0 · paso 0.1

## Recompilar

Los modulos dependen del resto de GrowClient (`dev.slinky.module.GrowModule`, settings, `ClientContext`, `ActionAccess`, ...) y de Minecraft 1.8.9 named:

```powershell
$jdk = "C:\Program Files\Eclipse Adoptium\jdk-17.0.21.10002-hotspot\bin\javac.exe"
$cp  = "C:\Users\Administrator\GrowClient\deps\minecraft-1.8.9-named.jar;" + (Get-ChildItem "C:\Users\Administrator\GrowClient\deps\libraries\*.jar" | ForEach-Object FullName) -join ";"
& $jdk --release 8 -encoding UTF-8 -cp $cp -d "$out\classes" (Get-ChildItem "C:\Users\Administrator\GrowClient\java\src\main\java" -Recurse -Filter *.java | ForEach-Object FullName)
```

O directamente `C:\Users\Administrator\GrowClient\build.ps1` (recompila todo el payload Grow; `DestroyModules.registerExtras(manager)` se llama desde el bootstrap).
