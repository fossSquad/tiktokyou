## tiktokyou (reversed) :3
i decompiled and made the code (almost) readable and compilable :)

made in 2 days with deepseek v4.1 flash & gemini 3.8 flash

### credits & toolchain
the models that did the reading and writing:
- **opus 5.5** — bytecode reading, method rebuilding, review
- **deepseek v4.1 flash** — source recovery, compile fixing, docs
- **gemini 3.8 flash** — the first port

the tools that did the heavy lifting:
- [jadx](https://github.com/skylot/jadx) 1.5.7 — main decompiler, used with `-m fallback` and checked against the raw listing
- `dexdump` (Android build-tools) — lambda and raw Dalvik listings from `assets/tty/bundled/classes.dex`
- `apktool` (`tools/bin/apktool.jar`) — vanilla APK patching and resource overlay
- `baksmali` / `smali` — disassembly when a method needed to be read instruction by instruction
- `dex2jar` — host classpath generation for `libGen`
- python 3 — the actual build, extract and patch scripts in `tools/`

### modifications i made after finishing src recovery
- bypassed anti-tamper & signature verification
- fixed app icon rendering bugs
- fixed runtime crashes and hook constructor issues

### decompilation progress

![89 unfinished methods went to 0, 52 rebuilt by hand, 9,853 Dalvik instructions turned into Java, 3 wrong class names found](docs/images/summary.svg)

jadx could not decompile 89 methods and left stubs that only throw
`UnsupportedOperationException("Method not decompiled: …")`. All 89 are now real Java.
None is left in `src/`:

```bash
rg -c "Method not decompiled" src   # prints nothing
```

![Unfinished methods left after each round: 89, 50, 8, 0](docs/images/stubs-left.svg)

![How the 89 methods were recovered, by count and by bytecode size](docs/images/how-recovered.svg)

| round | how | methods | Dalvik instructions |
|---|---|---:|---:|
| 1 | jadx 1.5.7 output, kept only after a check against the bytecode (2 fixed by hand) | 39 | 1,974 |
| 2 | rebuilt by hand from the raw bytecode listing, smallest first | 42 | 4,468 |
| 3 | rebuilt by hand, the last 8 (all among the 10 biggest) | 8 | 3,411 |
| | **total** | **89** | **9,853** |

(Instruction counts are known for 81 of the 89 methods. The other 8, seven hook callbacks and `NativeCrashGuard.a`, are counted only in the method totals.)

![The 10 biggest methods that had to be rebuilt](docs/images/biggest-methods.svg)

![How each method was rebuilt: mod APK, raw bytecode, Java by hand, compile check, src updated](docs/images/pipeline.svg)

How the work was checked:
- jadx 1.5.7 output is used only where it matches the raw Dalvik listing (`jadx -m fallback`). On loops and
  `finally` blocks it often produces code that compiles but behaves differently: wrong loop bounds, missing
  `break`, and code moved into loops.
- Lambdas are not in the fallback listing, so they were read with `dexdump -d` from `assets/tty/bundled/classes.dex`.
  StringFog strings were decrypted.
- Every method was compiled with `javac` against the original tree. For that check, TikTok's own classes
  (`UrlModel`, `Video`, `Aweme`, …) were stubbed from the APK's dex files. Compared with the original tree, the
  rebuilt code adds no compile errors.
- The upstream 5.2 sources lost the `throws` clauses that the 5.0 sources had, so about 400 calls failed `javac`
  with "unreported exception". These are fixed now. Each such call either declares the exception in its method
  or rethrows the same exception object through `Z.SneakyThrow`, as the original Kotlin code does, so the app
  behaves the same. Other compile errors remain: about 300 with the partial classpath used here. The full build
  will show which of them are real.
- This check used a partial classpath. The full `./gradlew buildDex` (which needs `libGen`) and a run on a
  phone were not repeated after these changes.

Things found along the way:
- The rename map in `tools/rename_hooks.py` was written for TikTok You 5.0, and with 5.2 it gives 3 classes
  misleading names. They have not been renamed yet:

  | file | what the class really is |
  |---|---|
  | `com.windukk.mod.hooks.BrowserHooks` | the `Z.y1` JSON serializer |
  | `com.windukk.mod.hooks.PhotoHooks` | the `Z.cc` ScrollView with a maximum height |
  | `com.windukk.mod.hooks.download.DownloadMediaStoreHooks` | the `Z.m3` DASH track: URL, file id, codec, format, bitrate, headers |
- R8 overloads methods by return type, for example `v1.a(String)` returns `boolean` and `v1.a(CharSequence)`
  returns `String`. Some calls cast their argument so that Java picks the same method as the bytecode.

### guide
0. if you want update tiktokyou sources, run `./gradlew extract TikTok_You*.apk`
1. download vanilla tiktok apk from apkmirror/apkpure.. _(if the TikTok You apk you downloaded is based on 47.9.3, download 47.9.3 (arm7+arm8 ver!!!))_
2. run `./gradlew libGen com.zhiliaoapp.musically*.apk`, it'll generate `tiktok.jar` in `libs/`
3. run `./gradlew supportJar` to compile the support layer (stable hooks, HookBridge, etc.) — dependencies fetched from Maven automatically
4. run `./gradlew buildDex`, it'll build the mod, output will be in `build/mod`
5. and finally run `./gradlew patch com.zhiliaoapp.musically*.apk` to patch vanilla tiktok

### run status
it boots! tested on ASUS Zenfone 3 (2017), Android 9 :3

### screenshots

the app running on the test phone:

<p align="center">
  <img height="480px" src="img/Screenshot_20260928-143302_TikTok.png">
</p>

more shots (settings, hooks, patched build) go here as they get taken — drop them in `img/` and add a line.

### before calling me a bad guy for "leaking" sources

tty dev approved lol

<img height="200px" src="img/paravozik.png">