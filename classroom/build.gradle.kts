import org.gradle.api.publish.maven.MavenPublication
import org.gradle.jvm.tasks.Jar
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("multiplatform")
    `maven-publish`
}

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
    from(rootProject.files("LICENSE", "UPCPocket-Android-MIT.txt")) {
        into("META-INF")
    }
}

publishing {
    publications.withType<MavenPublication>().configureEach {
        artifact(rootProject.file("LICENSE")) {
            classifier = "license"
            extension = "txt"
        }
        artifact(rootProject.file("UPCPocket-Android-MIT.txt")) {
            classifier = "upstream-mit-license"
            extension = "txt"
        }
        pom {
            licenses {
                license {
                    name.set("GNU Affero General Public License v3.0 only")
                    url.set("https://www.gnu.org/licenses/agpl-3.0.html")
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
