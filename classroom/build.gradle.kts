import org.gradle.api.publish.maven.MavenPublication
import org.gradle.jvm.tasks.Jar
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("multiplatform")
    `maven-publish`
}

group = "io.github.dlam12138.upcpocket"
version = "0.1.0-local.1"

kotlin {
    jvm {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
        }
    }
    iosArm64()
    iosSimulatorArm64()
    iosX64()
    sourceSets {
        commonMain.dependencies {
            api("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.3")
        }
        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}

tasks.withType<Jar>().configureEach {
    from(rootProject.file("LICENSE")) {
        into("META-INF")
    }
}

publishing {
    publications.withType<MavenPublication>().configureEach {
        artifact(rootProject.file("LICENSE")) {
            classifier = "license"
            extension = "txt"
        }
        pom {
            licenses {
                license {
                    name.set("MIT License")
                    url.set("https://opensource.org/license/mit")
                    distribution.set("repo")
                }
            }
        }
    }
    repositories {
        maven {
            name = "localCandidate"
            val defaultDir = rootProject.layout.buildDirectory.dir("local-candidate")
            val repositoryDir = providers.gradleProperty("coreMavenDir")
                .orElse(defaultDir.map { it.asFile.absolutePath })
            url = uri(repositoryDir.get())
        }
    }
}
