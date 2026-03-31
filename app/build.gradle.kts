plugins {
    java
    application
}

repositories {
    mavenCentral()
}

dependencies {
    // Tomcat Embedded
    implementation("org.apache.tomcat.embed:tomcat-embed-core:10.1.39")
    implementation("org.apache.tomcat.embed:tomcat-embed-jasper:10.1.39")

    // Testing
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    implementation(libs.guava)
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

application {
    mainClass = "fr.simplon.App"
}

tasks.named<Test>("test") {
    useJUnitPlatform()
}
