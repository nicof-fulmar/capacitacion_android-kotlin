plugins {
    kotlin("jvm") version "2.3.10"
}

group = "com.fulmar.android.sdk"
version = "1.0-SNAPSHOT"

dependencies {
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(24)
}

tasks.test {
    useJUnitPlatform()
}