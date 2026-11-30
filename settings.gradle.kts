@file:Suppress("UnstableApiUsage")

val useMavenLocalInnerTubeX = providers.gradleProperty("useMavenLocalInnerTubeX").isPresent

// Local repo (populated by tools/resolve-deps.py via curl) exists ONLY in
// the sandbox, where Java TCP is blocked so Gradle cannot download
// anything. On GitHub Actions (and anywhere online) it does not exist and
// is skipped, so dependencies resolve from the remote repos.
val localRepoDir = file("local-repo")
val hasLocalRepo = localRepoDir.exists()

pluginManagement {
    repositories {
        if (hasLocalRepo) {
            maven { url = uri(localRepoDir) }
        }
        mavenLocal()
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)

    repositories {
        if (hasLocalRepo) {
            maven { url = uri(localRepoDir) }
        }
        // innertubex modules: from the local repo when it exists (sandbox),
        // otherwise from JitPack (upstream behaviour, works on GitHub Actions).
        exclusiveContent {
            forRepositories {
                if (hasLocalRepo) {
                    maven { url = uri(localRepoDir) }
                }
                maven { url = uri("https://jitpack.io") }
            }
            filter {
                includeGroup("com.github.MetrolistGroup.innertubex")
                includeGroup("com.github.MetrolistGroup")
            }
        }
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
