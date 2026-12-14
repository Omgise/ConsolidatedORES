# ConsolidatedORES

ConsolidatedORES gives pack authors lower-yield ores for large veins. It covers copper, gold, iron, lead, tin, osmium and silver, with poor ore blocks, deepslate variants and raw ores.

- Smelt a poor or raw ore into three nuggets when a mod supplies that metal's nuggets.
- With [Mekanism CE](https://github.com/Thorfusion/Mekanism-Community-Edition), process two ores into one ingot in the Enrichment Chamber or three clumps in the Purification Chamber. Recipes use the available ore dictionary entries.
- Et Futurum Requiem adds deepslate and raw ore integration, including support for cinnabar and Magical Crops' Minicio.

The mod supplies blocks and items for pack recipes. Configure vein generation in your pack's world generator.

## Downloads

[GitHub releases](https://github.com/Thorfusion/ConsolidatedORES/releases) · [Maven versions](https://mavenfiles.thorfusion.com/thorfusion/com/thorfusion/consolidatedores/ConsolidatedORES/maven-metadata.xml)

Use Minecraft 1.7.10 with Forge and Java 8. Put the runtime JAR in `mods/` and remove older copies of the same mod.

## Build from source

Use JDK 25 to launch the Gradle 9.3.1 wrapper. RetroFuturaGradle compiles the mod with a Java 8 toolchain. The first build needs internet access to resolve dependencies.

```sh
./gradlew clean fullBuild
```

On Windows, run `.\gradlew.bat clean fullBuild`. The build checks the Forge JAR and its version metadata. Find the playable JAR in `build/libs/` without a `-dev` or `-sources` suffix.

## Releases

1. Set a new `mod_version` in [gradle.properties](gradle.properties).
2. In [release.properties](release.properties), set `curseforge_id` and `modrinth_id` for this fork. Leave an ID empty to skip that platform. Choose `stable`, `beta` or `alpha` for `release_type`. This setting controls both platforms independently of GitHub's prerelease checkbox.
3. Publish a GitHub release with a tag that matches `mod_version` exactly. The workflow attaches runtime, development and source JARs to the release. Only the runtime JAR goes to the configured mod platforms, using the release notes as the changelog.

Use `CURSEFORGE_TOKEN` and `MODRINTH_TOKEN` for enabled platforms. GitHub assets use the workflow token unless `RELEASE_GITHUB_TOKEN` is set. Release jobs use the `release` environment.

For Reposilite, set the `MAVEN_URL`, `MAVEN_USERNAME` and `MAVEN_TOKEN` secrets. Set `MAVEN_REPO` for releases and `MAVEN_DEVREPO` for development builds. An unset repository skips that upload. Local `./gradlew publish` writes to `build/maven-repository/` by default.

Branch pushes, scheduled runs and manual builds use the self-hosted runner when available and fall back to `ubuntu-latest`. Pull requests always build on GitHub without publishing. Actions keeps unpublished build artifacts for one day.

## Credits and license

ConsolidatedORES is maintained by Thorfusion. The bundled DeveloperCapes code retains its [MIT license](licenses/DeveloperCapes-MIT.txt).

Thorfusion's changes are covered by the [repository terms](LICENSE.md), including the [EUPL 1.2](licenses/EUPL-1.2.txt) with the Commons Clause. Artwork and other non-software assets use [CC BY-NC-SA 4.0](licenses/CC-BY-NC-SA-4.0.txt).
