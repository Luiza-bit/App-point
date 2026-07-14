plugins {
    // AGP 9.1.1 é o ponto seguro para Android API 37 no Android Studio Panda 4.
    id("com.android.application") version "9.1.1" apply false

    // Kotlin 2.3.21 + KSP 2.3.7 alinhados para o fluxo moderno sem kapt.
    id("org.jetbrains.kotlin.plugin.compose") version "2.3.21" apply false
    id("org.jetbrains.kotlin.plugin.serialization") version "2.3.21" apply false
    id("com.google.devtools.ksp") version "2.3.7" apply false

    id("com.google.dagger.hilt.android") version "2.59.2" apply false
}
