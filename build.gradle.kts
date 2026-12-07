plugins {
    id("java")
    kotlin("jvm")
    application
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation(kotlin("test"))
}
tasks.named<JavaExec>("run") {
    mainClass.set("org.example.Main")
    classpath = sourceSets["main"].runtimeClasspath
    standardInput = System.`in`
}
tasks.test {
    useJUnitPlatform()
}
tasks.withType<JavaExec> {
    jvmArgs("-Dfile.encoding=UTF-8", "-Dstdout.encoding=UTF-8", "-Dstderr.encoding=UTF-8")
}
kotlin {
    jvmToolchain(25)
}