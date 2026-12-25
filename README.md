# Goodforgesd — Fabric 1.21.11

This repository is configured as a Java 21 / Fabric Loom project for Minecraft 1.21.11.

## Where your source code goes

- Java classes: `src/main/java/`
- Mod metadata: `src/main/resources/fabric.mod.json`
- Textures, models, sounds, language files and other assets: `src/main/resources/assets/goodforgesd/`
- Data and recipes: `src/main/resources/data/goodforgesd/`

Keep each Java file inside folders matching its `package` declaration. For example,
`package com.example.mymod;` belongs at
`src/main/java/com/example/mymod/YourClass.java`.

The starter entrypoint is
`src/main/java/com/azoolotl/goodforgesd/Goodforgesd.java`.
If your source code already has a Fabric `ModInitializer`, update the
`entrypoints.main` value in `src/main/resources/fabric.mod.json` to its
fully-qualified class name.

## Build

The GitHub Actions workflow builds on every push to `main` and can also be
started manually from the Actions tab. It uses Java 21 and Gradle 8.14.

The remapped mod JAR is produced in `build/libs/`. The CI workflow publishes
it as an artifact named `goodforgesd-fabric-1.21.11`.
