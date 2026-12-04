pluginManagement { repositories { gradlePluginPortal(); mavenCentral() } }
dependencyResolutionManagement { repositories { mavenCentral() } }
rootProject.name = "UPCPocketCore"
include(":classroom")
include(":schedule")
include(":campus")
