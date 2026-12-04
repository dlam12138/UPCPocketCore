plugins {
    kotlin("multiplatform") version "2.3.10" apply false
}

allprojects {
    group = "io.github.dlam12138.upcpocket"
    version = rootProject.file("VERSION").readText().trim()
}
