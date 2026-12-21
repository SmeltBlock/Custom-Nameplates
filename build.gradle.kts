plugins {
    id("java")
    id("com.gradleup.shadow") version "9.4.1"
}

val git : String = versionBanner()
val builder : String = builder()
ext["git_version"] = git
ext["builder"] = builder

val yamlProperties = listOf("project_version", "config_version").associateWith { property(it) }
val pluginProperties = properties.filterKeys { it.endsWith("_version") || it == "builder" || it == "lang" }

subprojects {
    apply(plugin = "java")
    apply(plugin = "com.gradleup.shadow")

    repositories {
        mavenCentral()
    }

    tasks.processResources {
        filteringCharset = "UTF-8"
        inputs.properties(yamlProperties)

        if (project.path == ":backend") {
            inputs.property("pluginProperties", pluginProperties)
            filesMatching("custom-nameplates.properties") {
                expand(pluginProperties)
            }
        }

        filesMatching(arrayListOf("*.yml", "*/*.yml")) {
            expand(yamlProperties)
        }
    }
}

fun versionBanner(): String = project.providers.exec {
    commandLine("git", "rev-parse", "--short=8", "HEAD")
}.standardOutput.asText.map { it.trim() }.getOrElse("Unknown")

fun builder(): String = project.providers.exec {
    commandLine("git", "config", "user.name")
}.standardOutput.asText.map { it.trim() }.getOrElse("Unknown")
