plugins {
    java

    // Resolved via the Gradle Plugin Portal, which redirects its dependencies to Maven Central.
    // Not applied, resolving the plugin classpath is enough to hit Central.
    // 3.5, as Gradle 7 can't resolve 4.x.
    id("org.springframework.boot") version "3.5.16" apply false
}

group = "com.example"
version = "0.0.1-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.apache.commons:commons-lang3:3.22.0")

    testImplementation(platform("org.junit:junit-bom:6.1.3"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<JavaCompile>().configureEach {
    // set(), as Gradle 7 doesn't support assigning properties. 17, as Gradle 7 and 8 don't run on 25.
    options.release.set(17)
}

tasks.test {
    useJUnitPlatform()
}
