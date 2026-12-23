# Restore map — R8 deobfuscation of TikTok You 5.3 (base TikTok 48.2.4, dynamic 1797972630)

## 0. 5.3 extraction notes (current tree)

APK and dynamic update:
- `TikTok_You-5.3(48.2.4).apk` has `stableApiVersion = dynamicVersion =
  1797959742` and bundled payload SHA-256
  `57a50747669c7ab2c847ab9ce594419dd3a43f2ae10e491b8f8ab5308ebde5c0`.
- `https://api.ttyou.app/api/v1/updates` lists three catalog entries for
  stable APIs `1792428213` (5.0), `1795797831` (5.2), and `1797959742` (5.3).
  Only the 5.3 entry matches this APK (`DynamicUpdates.preview` requires exact
  `stableApiVersion` equality); the 5.0/5.2 entries are incompatible.
- Selected 5.3 entry: `stable=1797959742`, `dynamic=1797972630`,
  `tty-release-3eb8ac94fa5c-full_d767b3cbc57e70ada5bd.ttydyn`
  (968999 bytes, sha256 `d767b3cbc57e70ada5bd302546b12a35a5c279efe34b754c003b37e74612dee8`).
  Unpacked full payload: `manifest.json` + `classes.dex` (1764992 bytes,
  sha256 `3eb8ac94fa5cd5cd7d37e6958a46d665758af2a4565e51484deb6252a9090d98`,
  matching manifest `targetDexSha256`) + `signature.der`.
- Payload sources and `src/assets/tty/bundled/manifest.json` were refreshed
  from that 1797972630 update; `Main.versionCode` is now 1797972630
  (`MOD_VERSION` remains `v5.3`).

Payload and support sources were extracted from `TikTok_You-5.3(48.2.4).apk`
with `extract_tty.py --dexes classes60.dex` (jadx 1.5.0, `--no-res`).  The
patched host `classes.dex` is no longer misidentified as stable: `extract_tty.py`
requires multiple `Lcom/windukk/stable/` references in a dex.

`Main.start` and the remaining new 5.3 methods skipped by jadx 1.5.0 were
recovered by decompiling just `com.windukk.mod.Main` with jadx 1.5.7 (single
class) and then applying the same StringFog/cleanup passes.

Post-processing (all scripts run on the updated 5.3 tree):

- `deobf_stringfog.py`: resolves direct 3-arg calls (including
  `StringFogRuntime.ALGORITHM_AES`), locals/branches, and 5.3 builder wrappers
  `dm.a`, `qp.a`, `ks.a`, `cm.a`, `x5.a`, plus support `a.c.a`/`c.a`
  (ALGORITHM_AES).  250 payload wrapper calls + 19 support wrapper calls were
  inlined; conditional `fm.java` / `rk.java` decrypt calls were resolved to
  plaintext ternaries.
- `fix_mangled_calls.py` + `fix_result_calls.py`: 520 JVM-mangled Kotlin
  `Result.*-impl` calls (50 files) rewritten through `Z.ResultCompat`.
- `rename_anon.py`: 85 metadata anonymous hook classes renamed; 7 orphans kept.
- `rename_main.py`: updated for `v5.3` / `versionCode 1797972630`; `Main`
  fields/methods (`MOD_VERSION`, `versionCode`, `userAgent`, `dp`,
  `getApplicationContext`, `verifySignature`) and call sites are normalized.
- `rename_hooks.py`: 5.3 map updates: `p2 -> ConfigHooks`,
  `rq -> DmFeedHooks`, `np -> CommentSelectionHooks`; stale 5.2 entries
  (`q2`, `o2`, `jd`, `od`, `t`) removed.  `b0` (`AutoStreakHooks`) stays
  deferred; `a5 -> FeedHooks` is moved manually.  52 files moved.
- `clean_jadx.py`: also removes provenance comments (`compiled from` /
  `loaded from`) and raw smali dump blocks left inside failed-decompile
  methods; final check 0 artifacts, 0 errors.
- `find_unused_imports.py`: rewritten imports after StringFog deobfuscation
  (376 files in the update pass).
- `check_balance.py`: final tree has 953 Java files, all balanced.
- New 5.3 hooks/helpers: `hooks/audioskip/*`, `hooks/commentimage/*`,
  `hooks/DmFeedHooks*`, `hooks/CommentSelectionHooks`,
  `com/windukk/stable/RemoteConfig`; `Z.ni` is again renamed to
  `Z.niDrawable` so it does not shadow `ni.shikatu`.
- Kotlin/OkHttp/Okio (`ni/shikatu/**`, 1333 files) and LSPosed
  HiddenApiBypass (`org.lsposed.hiddenapibypass/**`, 5 files) were removed
  from extracted output; Maven supplies both dependencies.
- jadx synthetic/lambda `.java` files were eliminated: `af$$ExternalSyntheticBackport0`
  became `Z.StringUtils.isBlank`, `i7$$ExternalSyntheticRecord0/1` were inlined,
  `e3`/`ng`/`og`/`NativeCrashGuard` lambda classes were inlined as anonymous
  classes, and `SettingsHooks$$ExternalSyntheticLambda9` was removed.
- Skipped (unrecovered) jadx methods remain as `UnsupportedOperationException`
  stubs; compile verification still needs the matching vanilla TikTok 48.2.4
  host jar (`libGen` + dex2jar).

## Historical map — TikTok You 4.4 (base TikTok 46.8.3)

Records every naming/structure change applied to `tty-src/src` during the R8
restoration pipeline, with the evidence that backs each rename.

Evidence levels used below:

| Level | Meaning |
|-------|---------|
| `metadata` | Kotlin `@Metadata` annotation (`d2` name table) from the shipped dex — authoritative |
| `log` | String literal inside the class (log tag, message) naming the feature |
| `label` | Module label string literal in `Main.start()` immediately before the call |
| `guess` | Behaviour-based inference, not authoritative |

## 1. Anonymous hook-lambda classes

37 `@Metadata`-carrying classes in `Z` are anonymous objects from inline
lambdas (`ni/shikatu/extensions/HookUtilsKt$before|after|replace$N`). Two carry
real outer-class FQNs (`metadata`), the rest were renamed by enclosing class +
lambda kind + instantiation order (`metadata` + position):

`rb→cc$after$1, sb→cc$before$1, tb→cc$after$2, ub→cc$after$3, vb→cc$after$4,
wb→cc$after$5, xb→cc$before$2, yb→cc$before$3, zb→cc$before$4, ac→cc$before$5,
bc→cc$before$6, qb→cc$before$7, bh→ch$init$1, dh→fh$after$1, eh→fh$before$1,
f3→i3$before$1, e3→i3$before$2, d3→i3$before$3, l3→m3$before$1,
j3→m3$after$1, k3→m3$after$2, ug→m3$hookPhotoGalleryTempDir$1, vg→m3$before$2,
wg→m3$before$3, lg→og$after$1, mg→og$before$1, ng→og$before$2, kg→og$before$3,
pg→qg$after$1, uc→wc$after$1, vc→wc$after$2`

(with `cc→PhotoHooks`, `ch→CleanLinkHooks`, `fh→SimpleModeHooks`, `i3→DownloadHooks`,
`m3→DownloadMediaStoreHooks`, `og→SettingsHooks`, `qg→UnlockLimitsHooks`,
`wc→PublishTabHooks` applied afterwards.)

Orphans (zero references, left unchanged): `a6, b6, w5, x5, y5, z5`.

## 2. `com.windukk.mod.Main` members

From `@Metadata` `d2` (`metadata`):

| Obfuscated | Restored |
|------------|----------|
| `a` (field) | `INSTANCE` |
| `b` | `MOD_VERSION` ("v4.4") |
| `c` | `versionCode` (1790876728) |
| `d` | `appContext` |
| `e` | `mainApplication` |
| `a()` | `getApplicationContext()` |
| `a(float)` | `dp(float)` |
| `a(Context)` | `verifySignature(Context)` |

34 files rewritten, 0 leftover `Main.<letter>` references.

## 3. Hook modules moved from `Z` to `com.windukk.mod.hooks`

`Z/` classes were moved to `com.windukk.mod.hooks.*` and renamed. Evidence:
`metadata` where noted, otherwise the module label in `Main.start()` or a unique
log string inside the class.

| Old | New | Evidence |
|-----|-----|----------|
| `ah` | `FrameMetricsLeakHooks` | log: "FrameMetricsLeakHooks init failed" |
| `og` | `SettingsHooks` | log: "ttmod_settings" |
| `wc` | `PublishTabHooks` | log: "PublishTabHooks initialization error" |
| `ch` | `CleanLinkHooks` | metadata FQN |
| `fh` | `SimpleModeHooks` | log: "Simple mode initialization error" |
| `me` | `SignatureFakerHooks` | label: signature_faker |
| `n6` | `MandatoryLoginHooks` | label: mandatory |
| `l1` | `BadgeHooks` | label: badge |
| `o2` | `CommentStickerHooks` | label: comment_sticker |
| `q2` | `ConfigHooks` | label: config |
| `jd` | `RegionHooks` | label: region |
| `a5` | `FeedHooks` | label: feed |
| `kc` | `EdgeSpeedupHooks` | log: "swipe_up_lock_persist" / EdgeSpeedupAssem |
| `xe` | `StoryEngagementHooks` | log: "Story viewer engagement counts initialized" |
| `yd` | `SearchHooks` | label: search |
| `cc` | `PhotoHooks` | label: photo |
| `od` | `SavePhotoHooks` | label: save_photo |
| `be` | `SeekBarHooks` | label: seek_bar |
| `qg` | `UnlockLimitsHooks` | label: unlock_limits |
| `kb` | `OfflineModeHooks` | label: offline_mode |
| `s5` | `FontHooks` | label: font |
| `ig` | `ThemeHooks` | label: theme |
| `l5` | `FlagSecureHooks` | label: flag_secure |
| `y1` | `BrowserHooks` | label: browser |
| `m3` | `DownloadMediaStoreHooks` (`hooks/download`) | metadata FQN |

53 files moved (parents + `$`-children), 103 imports added, 0 leftovers.

Still in `Z` (collide with jadx locals; require the refined classifier pass):

| Old | Planned | Evidence |
|-----|---------|----------|
| `n` | `AntiBurnoutHooks` | label: antiburnout |
| `i3` | `DownloadHooks` | label: download |
| `j2` | `CommentHooks` | label: comment |
| `q` | `AuthHooks` | label: auth |
| `e6` | `InboxHooks` | label: inbox |
| `t` | `AutoStreakHooks` | label: auto_streak |

Other labelled modules still to align: `i.e.` the code above; remaining hook
groups with no label/log evidence yet (`h6` logger, `k6` slot manager,
`j6` slot model, `m6`/`l6` i18n, `u2`, `qe`, `ta`, `pb`, `nb`) are pending
behaviour-based naming (`guess`).

## 4. Vendored shim `ni.shikatu`

`ni.shikatu.*` is not upstream Kotlin/OkHttp — it is the mod's own repackaged
shim, shipped as `classes52.dex` in the APK. Extracted with jadx and imported
into `tty-src/src/ni`:

- 1278 java files: `kotlin/`, `kotlinx/`, `okhttp3/`, `okio/`, `RuntimeRegistered.java`
- 0 unbalanced files after import
- No StringFog ciphertext in the shim

## 5. Pipeline tooling

| Tool | Purpose |
|------|---------|
| `tty-src/tools/deobf_stringfog.py` | StringFog string decryption (direct, wrapper, local-constant, branch-pair) |
| `tty-src/tools/rename_anon.py` | Anonymous hook-lambda class renames |
| `tty-src/tools/rename_main.py` | `Main` member restore from `@Metadata` |
| `tty-src/tools/rename_hooks.py` | Hook class renames + package moves + import insertion |
| `tty-src/tools/check_balance.py` | Brace-balance sanity scan |

## 6. Backups

| Archive | State |
|---------|-------|
| `/tmp/opencode/tty-src-pre-v2.tgz` | before StringFog wrapper/local phases |
| `/tmp/opencode/tty-src-pre-v3.tgz` | before branch-pair phase |
| `/tmp/opencode/tty-src-pre-v4.tgz` | before final StringFog cleanup |
| `/tmp/opencode/tty-src-deobf-full.tgz` | fully deobfuscated strings, pre-renames |
| `/tmp/opencode/tty-src-pre-hooks.tgz` | before hook class renames/moves |
