pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "My Application"
include(":app")
include(":app:unitconverter")
include(":app:calendar")
include(":app:quiz")
include(":app:lecture4")
include(":app:vocab")
include(":app:calculator")
include(":app:expensify")
include(":app:lecture5")
include(":app:music")
include(":app:cooking")
include(":app:week10homework")
