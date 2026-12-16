pluginManagement {
    repositories {
//        mavenLocal()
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
//plugins {
//    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
//}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
//        mavenLocal()
        google()
        mavenCentral()
        maven(url = uri("https://jitpack.io"))
    }
}

//rootProject.name = "UTurn"
include(":app")

//   includeBuild("../PodciniLib") {
//       dependencySubstitution {
//           substitute(module("com.github.XilinJia:PodciniLib"))
//               .using(project(":"))
//       }
//   }
//
//   includeBuild("../NPEConnector") {
//       dependencySubstitution {
//           substitute(module("com.github.XilinJia:NPEConnector"))
//               .using(project(":"))
//       }
//   }
