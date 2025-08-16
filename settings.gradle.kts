rootProject.name = "NutriSport2"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
                includeGroupAndSubgroups("com.google.firebase")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
                includeGroupAndSubgroups("com.google.firebase")
            }
        }
        mavenCentral()
    }
}
include(":composeApp")

include(":core_di")

include(":feature:adminpanel:data")
include(":feature:adminpanel:domain")
include(":feature:adminpanel:ui")

include(":core_network")
include(":shared_resorce")
include(":logging")

include(":feature:Home:data")
include(":feature:Home:domain")
include(":feature:Home:ui")

include(":feature:profile:data")
include(":feature:profile:domain")
include(":feature:profile:ui")

include(":shared:data")
include(":shared:domain")
include(":shared:ui")

include(":feature:auth:data")
include(":feature:auth:domain")
include(":feature:auth:ui")

include(":feature:manageproduct:data")
include(":feature:manageproduct:domain")
include(":feature:manageproduct:ui")

include(":feature:cart:data")
include(":feature:cart:domain")
include(":feature:cart:ui")

include(":feature:product_overview:data")
include(":feature:product_overview:domain")
include(":feature:product_overview:ui")

include(":feature:product_details:data")
include(":feature:product_details:domain")
include(":feature:product_details:ui")
