plugins {
    id("java")
    id("net.serenity-bdd.serenity-gradle-plugin") version "4.3.2"
    //Plugin Sonarqube
    id("org.sonarqube") version "7.2.2.6593"
}

sonar {
    properties {
        property("sonar.sources", "src/test/java") // Apuntamos a tus tests
        property("sonar.projectKey", "Proyecto-SQA-Reto_Tecnico")
        property("sonar.host.url", "http://localhost:9000")
        property("sonar.java.binaries", "build/classes")
    }
}

group = "org.bohorquez.automation"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    val serenityVersion = "4.3.2"

    //JUnit 5 y Cucumber
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("org.junit.platform:junit-platform-suite")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("io.cucumber:cucumber-junit-platform-engine:7.16.1")

    //Serenity BDD
    implementation("net.serenity-bdd:serenity-core:$serenityVersion")
    implementation("net.serenity-bdd:serenity-junit5:$serenityVersion")
    implementation("net.serenity-bdd:serenity-cucumber:$serenityVersion")
    implementation("net.serenity-bdd:serenity-screenplay:$serenityVersion")
    implementation("net.serenity-bdd:serenity-screenplay-webdriver:$serenityVersion")
    implementation("net.serenity-bdd:serenity-model:${serenityVersion}")
    implementation("net.java.dev.jna:jna:5.14.0")
    implementation("net.java.dev.jna:jna-platform:5.14.0")

}

tasks.test {
    useJUnitPlatform()
}