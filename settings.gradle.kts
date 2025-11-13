pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
        maven {
            url = uri("http://nexus.lcas/repository/maven-public/")
            isAllowInsecureProtocol = true
        }
        maven {
            url = uri("http://nexus.lcas/repository/google/")
            isAllowInsecureProtocol = true
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        maven {
            url = uri("http://nexus.lcas/repository/maven-central/")
            isAllowInsecureProtocol = true
        }
        maven {
            url = uri("http://nexus.lcas/repository/gradle-plugin-portal/")
            isAllowInsecureProtocol = true
        }
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven {
            url = uri("http://nexus.lcas/repository/maven-public/")
            isAllowInsecureProtocol = true
        }
        maven {
            url = uri("http://nexus.lcas/repository/google/")
            isAllowInsecureProtocol = true
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        maven {
            url = uri("http://nexus.lcas/repository/maven-central/")
            isAllowInsecureProtocol = true
        }
    }
}




rootProject.name = "PersiapanUTS"
include(":app")

