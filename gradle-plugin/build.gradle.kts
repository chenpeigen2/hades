plugins {
    id("java")
    `java-gradle-plugin`
    id("org.jetbrains.kotlin.jvm") version "1.6.20"
}

java {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
}

group = "com.miui.hades"
version = "unspecified"

gradlePlugin {
    plugins {
        create("hades.expose") {
            id = "com.miui.hades.expose"
            displayName = "plugin to resolve hidden api dependencies"
            description = "expose hidden api"
            implementationClass = "com.miui.hades.gradle.ExposePlugin"
        }

        create("hades.stub") {
            id = "com.miui.hades.stub"
            displayName = "Hades Stub Compile Plugin"
            description = "Plugin used for compiling hades stub library"
            implementationClass = "com.miui.hades.gradle.StubPlugin"
        }
    }
}

dependencies {
    implementation(gradleApi())
    implementation(project(":core"))
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.8.1")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.8.1")
}

tasks.getByName<Test>("test") {
    useJUnitPlatform()
}
