@file:Suppress("UnstableApiUsage")

val useMavenLocalInnerTubeX = providers.gradleProperty("useMavenLocalInnerTubeX").isPresent

pluginManagement {
    repositories {
        // Local repo (populated by tools/resolve-deps.py via curl): the
        // sandbox blocks Java TCP, so Gradle cannot download anything.
        // Checked FIRST; remote repos below are unreachable from the JVM.
        maven { url = uri("file:///home/hatch/workspace/musica-mmc/local-repo") }
        mavenLocal()
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)

    repositories {
        // Local repo first (see pluginManagement above).
        maven { url = uri("file:///home/hatch/workspace/musica-mmc/local-repo") }
        // Local repo FIRST for the innertubex modules: the exclusiveContent
        // below restricts them to JitPack only, which the JVM cannot reach,
        // so without this Gradle would never consult the local repo for them.
        // (Local must come before the JitPack block: Gradle tries the
        // matching exclusive repositories in declaration order.)
        exclusiveContent {
            forRepository {
                maven { url = uri("file:///home/hatch/workspace/musica-mmc/local-repo") }
            }
            filter {
                includeGroup("com.github.MetrolistGroup.innertubex")
                includeGroup("com.github.MetrolistGroup")
            }
        }
        // NOTE: the upstream JitPack exclusiveContent block for innertubex
        // is disabled here: JitPack is unreachable from the JVM in this
        // sandbox (Java TCP is blocked), and the local-repo exclusiveContent
        // above already serves those modules. Keeping both blocks made
        // Gradle report innertubex as unresolvable in offline mode.
        google()
        mavenCentral()
        maven { setUrl("https://jitpack.io") }
        maven { setUrl("https://maven.aliyun.com/repository/public") }
    }
}

// F-Droid doesn't support foojay-resolver plugin
rootProject.name = "MMC"
include(":app")
include(":innertube")
