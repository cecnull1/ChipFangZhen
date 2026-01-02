import java.net.URI

plugins {
    kotlin("jvm") version "2.3.0"
    kotlin("plugin.serialization") version "2.3.0"
}

group = "com.github.cecnull1"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven {
        name = "TarsosDSP repository"
        url = URI("https://mvn.0110.be/releases")
    }
}

dependencies {
    implementation("be.tarsos.dsp:core:2.5")
    implementation("be.tarsos.dsp:jvm:2.5")

    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(22)
}