## tiktokyou (reversed)
i decompiled and made the code (almost) readable and compilable :)

made in 2 days with deepseek v4.1 flash & gemini 3.8 flash

### credits & toolchain
the models that did the reading and writing:
- **opus 5.5**: bytecode reading, method rebuilding, review
- **deepseek v4.1 flash**: source recovery, compile fixing, docs
- **gemini 3.8 flash**: the first port

the tools that did the heavy lifting:
- [jadx](https://github.com/skylot/jadx), main decompiler, used with `-m fallback` and checked against the raw listing
- `dexdump` (Android build-tools), lambda and raw Dalvik listings from `assets/tty/bundled/classes.dex`
- `apktool` (`tools/bin/apktool.jar`), vanilla APK patching and resource overlay
- `baksmali` / `smali`, disassembly when a method needed to be read instruction by instruction
- `dex2jar`: host classpath generation for `libGen`
- python 3: the actual build, extract and patch scripts in `tools/`

### modifications i made after finishing src recovery
- bypassed anti-tamper & signature verification
- fixed app icon rendering bugs
- fixed runtime crashes and hook constructor issues

### decompilation progress

jadx left 136 methods of TikTok You 5.3 as stubs that only throw
`UnsupportedOperationException("Method not decompiled: …")`. 83 of them are real Java now, 53 are left:

```bash
git grep -c "Method not decompiled" -- src
```

These 83 were first rebuilt for 5.2 and then checked against the 5.3 bytecode, method by method:

| compared with 5.2 | methods |
|---|---:|
| 5.3 bytecode is the same (same instructions, jumps, `catch` ranges and registers) | 62 |
| changed in 5.3, the change was read from the bytecode and applied | 21 |
| **total** | **83** |

How the work was checked:
- Each rebuilt method was resolved with `javac` and its set of calls, fields and strings was compared with the
  5.3 dex. What still differs is dead log text, the parameter names Kotlin adds for null checks, and
  try-with-resources.
- The dex is the one bundled in `TikTok_You-5.3(48.2.4).apk` (dynamic 1797959742). The tree is from the later
  update 1797972630. None of the members these methods use changed between the two.
- The tree was compiled against TikTok 48.2.4 classes. The rebuilt code adds no compile errors, and the total went
  from 1,696 to 840. All 661 "unreported exception" errors are gone: each call now declares the exception in its method
  or rethrows the same object through `Z.SneakyThrow`, as the original Kotlin code does.
- `./gradlew buildDex` does not pass yet because of the remaining errors, so 5.3 with these changes has not been
  run on a phone.

Things found along the way:
- `tools/rename_hooks.py` still gives 3 classes misleading names:

  | file | what the class really is |
  |---|---|
  | `com.windukk.mod.hooks.BrowserHooks` | the `Z.y1` JSON serializer |
  | `com.windukk.mod.hooks.PhotoHooks` | the `Z.cc` ScrollView with a maximum height |
  | `com.windukk.mod.hooks.download.DownloadMediaStoreHooks` | the `Z.m3` DASH track: URL, file id, codec, format, bitrate, headers |
- R8 overloads methods by return type, for example `v1.a(String)` returns `boolean` and `v1.a(CharSequence)`
  returns `String`. Some calls cast their argument so that Java picks the same method as the bytecode.

### guide
0. if you want update tiktokyou sources, run `./gradlew extract TikTok_You*.apk`
1. download vanilla tiktok apk from apkmirror/apkpure.. _(if the TikTok You apk you downloaded is based on 48.2.4, download 48.2.4 (arm7+arm8 ver!!!))_
2. run `./gradlew libGen com.zhiliaoapp.musically*.apk`, it'll generate `tiktok.jar` in `libs/`
3. run `./gradlew supportJar` to compile the support layer (stable hooks, HookBridge, etc.); dependencies are fetched from Maven automatically
4. run `./gradlew buildDex`, it'll build the mod, output will be in `build/mod`
5. and finally run `./gradlew patch com.zhiliaoapp.musically*.apk` to patch vanilla tiktok

### run status
it boots! tested on ASUS Zenfone 3 (2017), Android 9

<img height="400px" src="img/Screenshot_20260928-143302_TikTok.png">

### before calling me a bad guy for "leaking" sources

tty dev approved lol

<img height="200px" src="img/paravozik.png">