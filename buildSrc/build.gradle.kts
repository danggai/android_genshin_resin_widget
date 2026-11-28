plugins {
    `kotlin-dsl`
}

repositories {
    google()
    mavenCentral()
}

dependencies {
    runtimeOnly("org.jetbrains.kotlin:kotlin-gradle-plugin:2.2.21")
    runtimeOnly("com.android.tools.build:gradle:8.13.2")
    runtimeOnly("com.android.tools.build:gradle-api:8.13.2")
    implementation("com.squareup:javapoet:1.13.0")
}