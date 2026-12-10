plugins {
    java
}

// Resolves while the build script runs, before Gradle's afterProject, e.g. Micrometer's -javaagent:
// https://github.com/micrometer-metrics/micrometer/blob/244c6c98e83c75f334ca61c83d1a92f1df0aa80a/micrometer-test-aspectj-ltw/build.gradle#L21
repositories {
    mavenCentral()
}

val agents = configurations.create("agents")

dependencies {
    agents("org.aspectj:aspectjweaver:1.9.27")
}

tasks.test {
    jvmArgs("-javaagent:${agents.singleFile}")
}

// Resolves a subproject's configuration before the subproject is evaluated
project(":library") {
    repositories {
        mavenCentral()
    }

    val tools = configurations.create("tools")

    dependencies {
        tools("org.apache.commons:commons-lang3:3.22.0")
    }

    println("Resolved ${tools.singleFile.name}")
}
