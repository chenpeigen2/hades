plugins {
    id("java")
}

group = "com.miui.hades.sample"
version = "unspecified"

repositories {
    mavenCentral()
}

dependencies {
    compileOnly("com.miui.hades:annotation")
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.8.1")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.8.1")
}

tasks.getByName<Test>("test") {
    useJUnitPlatform()
}