# Jack's Safari

Fabric mod for Minecraft 26.3 (Java 25). Look at animals through a spyglass to earn advancements, rewards and placeable trophies. Mod id: `wildlifespotter`.

## Where this source came from

This branch holds the source of release **2026.12.06** (`JacksSafari-2026.12.06-26.3.jar`, SHA-256 `cb4f833de9aca94a1993ca855d1567d6c0575a91455de555c4c2ce5ada979107`), taken from the jar installed in the TEST instance on 2026-12-18.

- `src/main/resources/` is every non-class file from the jar, byte for byte (313 files). The jar's `META-INF/MANIFEST.MF` is left out because the build tool writes its own.
- `src/main/java/` holds the 4 classes, decompiled with Vineflower 1.12.0. Local variable names were not in the jar, so they were named by hand; parameter names in the mixin follow Alex's Mobs' own `drawEntityOnScreen`.

## How the Java source was checked

The source was compiled with OpenJDK 25 (`javac --release 25`) against the Minecraft 26.3 jar, Alex's Mobs 2.3.0 (fabric, 26.3), Fabric Loader 0.20.1, Sponge Mixin 0.17.5+mixin.0.8.7, and the Mojang libraries listed in the 26.3 version file, with `CreativeModeTab$Output` widened to public (as Fabric does at runtime). The result was compared with the jar's classes using `javap -v`:

- `Trophies`, `TrophyBlock`, `EmfCompat`: bytecode identical.
- `AlexIconCenterMixin`: bytecode identical. Two annotation encodings differ, because the original was compiled against stand-in Mixin annotations: `@Unique` is stored as invisible there (real Mixin marks it runtime-visible), and `@Redirect(at = ...)` is stored as a single value there (real Mixin declares an array). The source is the same either way.

No jar was built or installed from this source.

There is no Gradle/Loom project yet.
