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

rootProject.name = "Toudo"
include(":app")
include(":feature:dashboard-customer")
include(":feature:auth")
include(":feature:dashboard-merchant")
include(":core:network")
include(":core:ui")
include(":core:local")
include(":core:data")
include(":core:domain")
include(":core:utils")
include(":feature:onboarding")
include(":feature:calendar")
include(":core:navigation")
