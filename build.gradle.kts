// build.gradle.kts (root)

plugins {
    // Tidak menambahkan plugin yang memerlukan repositories di sini
}

// Contoh task global
tasks.register("clean", Delete::class) {
    delete(rootProject.buildDir)
}
