plugins {
    id("java")
    id("com.miui.hades.stub")
}

group = "com.miui.hades.sample"
version = "unspecified"

stub {
    compileSdk(32)
}

dependencies {
    compileOnly("com.miui.hades:annotation")
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.8.1")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.8.1")
}

tasks.getByName<Test>("test") {
    useJUnitPlatform()
}

java {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
}