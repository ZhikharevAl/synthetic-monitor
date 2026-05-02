plugins {
    java
    checkstyle
}

group = "com.example.syntheticmonitor"
version = "0.1.0"

repositories {
    mavenCentral()
}

checkstyle {
    toolVersion = "13.4.0"
    config = resources.text.fromFile(rootProject.file("checkstyle.xml"))
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<Checkstyle> {
    reports {
        xml.required.set(true)
        html.required.set(true)
    }
}

tasks.test {
    useJUnitPlatform()
}
