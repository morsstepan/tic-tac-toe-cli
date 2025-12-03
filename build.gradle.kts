import se.bjurr.violations.gradle.plugin.ViolationConfig
import se.bjurr.violations.lib.reports.Parser

plugins {
    application
    jacoco
    checkstyle
    id("se.bjurr.violations.violations-gradle-plugin") version "4.1.2"
}

repositories {
    mavenCentral()
}

dependencies {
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
    mainClass = "com.morsstepan.challenge.tictactoe.App"
}

jacoco {
    toolVersion = "0.8.14"
}

tasks.run {
    standardInput = System.`in`
}

tasks.test {
    useJUnitPlatform()
    finalizedBy(tasks.jacocoTestReport) // report is always generated after tests run
}

tasks.jacocoTestReport {
    dependsOn(tasks.test)
    reports {
        xml.required.set(true)
        html.required.set(true)
        csv.required.set(false)
    }
}

tasks.jacocoTestCoverageVerification {
    dependsOn(tasks.test)
    violationRules {
        rule {
            limit {
                // Minimum code coverage of 90%
                minimum = BigDecimal("0.90")
            }
        }
    }
}

tasks.check {
    dependsOn(tasks.jacocoTestCoverageVerification)
}

tasks.jar {
    manifest {
        attributes(
            "Main-Class" to application.mainClass.get()
        )
    }

    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    from(configurations.runtimeClasspath.get().map { if (it.isDirectory) it else zipTree(it) })
}

tasks.register<se.bjurr.violations.gradle.plugin.ViolationsTask>("violations") {
    dependsOn("checkstyleMain")
    codeClimateFile.set(file("build/code-climate-file.json"))
    violationsFile.set(file("build/violations-file.json"))
    violations.set(listOf(
        ViolationConfig().apply {
            parser = Parser.CHECKSTYLE
            folder = "."
            pattern = ".*/checkstyle/.*\\.xml\$"
            reporter = "Checkstyle"
        }
    ))
}

checkstyle {
    toolVersion = "10.17.0"
    configFile = file("config/checkstyle/checkstyle.xml")
    isIgnoreFailures = true
}
