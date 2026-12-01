plugins {
    id("java")
}

group = "ru.inkrouz"
version = "1.0.0"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
    maven("https://repo.luminiadev.com/releases")
}

dependencies {
    compileOnly("com.koshakmine:Lumi:1.6.4")
    compileOnly("org.jetbrains:annotations:26.0.2")
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

tasks.withType<ProcessResources> {
    options.encoding = "UTF-8"
}
