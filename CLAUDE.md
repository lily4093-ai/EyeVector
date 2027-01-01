# CLAUDE.md

Branch `1.21.1`: NeoForge-only backport of EyeVector for Minecraft 1.21.1 (NeoForge 21.1+, Java 21). `main` holds the current Fabric + NeoForge builds and the full architecture notes.

- Build: `./gradlew build` → `neoforge/build/libs/`
- Triangulation/tracking logic mirrors `neoforge/src/.../EyeVectorMod.java` on `main`; apply logic fixes to both branches.
- `neoforge.mods.toml` needs `modLoader`/`loaderVersion` on this Minecraft version.
