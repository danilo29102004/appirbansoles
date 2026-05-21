plugins {
    // Android
    id("com.android.application") version "8.1.0" apply false
    id("com.android.library") version "8.1.0" apply false

    // Kotlin
    kotlin("android") version "1.9.21" apply false
    kotlin("multiplatform") version "1.9.21" apply false
    kotlin("plugin.serialization") version "1.9.21" apply false
}

tasks.register("clean", Delete::class) {
    delete(rootProject.buildDir)
}
