import com.thomas.project.extension.testImplementationWithFixture
import com.thomas.project.task.versioning.currentVersion
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile


plugins {
    alias(libs.plugins.kotlin.lang)
    alias(libs.plugins.kotlinx.kover)
    alias(libs.plugins.project.plugin)
    alias(libs.plugins.sonarqube.scanner)
    java
}

group = "com.thomas"
version = project.currentVersion

java.sourceCompatibility = JavaVersion.valueOf(libs.versions.target.get())
java.targetCompatibility = JavaVersion.valueOf(libs.versions.target.get())

tasks.sonar {
    dependsOn(subprojects.map { "${it.path}:koverXmlReport" })
}

allprojects {

    val libs = rootProject.libs

    group = "com.thomas"

    apply {
        plugin(libs.plugins.kotlin.lang.get().pluginId)
        plugin(libs.plugins.kotlinx.kover.get().pluginId)
        plugin(libs.plugins.sonarqube.scanner.get().pluginId)
    }

    tasks.withType<KotlinCompile> {
        compilerOptions {
            jvmTarget.set(JvmTarget.valueOf(libs.versions.jvm.get()))
            freeCompilerArgs.addAll(
                "-Xjsr305=strict",
                "-Xcontext-receivers",
                "-opt-in=kotlin.RequiresOptIn",
                "-opt-in=kotlinx.coroutines.ExperimentalCoroutinesApi",
                "-java-parameters",
                "-Xconcurrent-gc"
            )
        }
    }

    dependencies {
        implementation(libs.bundles.kotlin.stdlib.all)
        implementation(libs.bundles.kotlinx.coroutines.all)
        implementation(libs.bundles.log.logback.all)
        implementation(libs.bundles.aspectj.all)
        implementation(libs.bundles.thomas.all)

        testImplementation(libs.bundles.junit.all)
        testImplementationWithFixture(libs.thomas.lib.core)
    }

    tasks.test {
        useJUnitPlatform()
        systemProperty("file.encoding", "UTF-8")
        systemProperty("user.timezone", "UTC")
        maxHeapSize = "1g"

        testLogging {
            events("passed", "skipped", "failed")
            exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
        }
    }

}

kover {
    reports {
        total {
            xml {
                onCheck = true
            }
            html {
                onCheck = true
            }
        }
    }
}

sonar {
    properties {
        property("sonar.projectKey", "thomas-service-management")
        property("sonar.projectName", "T.H.O.M.A.S. Service Management")
        property("sonar.host.url", System.getenv("SONAR_URL"))
        property("sonar.login", System.getenv("SERVICE_MANAGEMENT_SONAR_LOGIN"))
        property("sonar.sources", file("$projectDir/src/main/kotlin/"))
        property("sonar.tests", file("$projectDir/src/test/kotlin/"))
        property("sonar.sourceEncoding", "UTF-8")
        property(
            "sonar.coverage.jacoco.xmlReportPaths",
            subprojects.joinToString(",") { "${layout.buildDirectory.get()}/reports/kover/report.xml" })
        property("sonar.kotlin.file.suffixes", ".kt")
        property("sonar.java.file.suffixes", ".java")
        property("sonar.verbose", true)
        property("sonar.qualitygate.wait", true)
        property(
            "sonar.exclusions", listOf(
                "**/build/**",
                "**/target/**",
                "**/*.jar",
            ).joinToString(separator = ",")
        )
        property(
            "sonar.test.exclusions", listOf(
                "**/build/**",
                "**/target/**",
            ).joinToString(separator = ",")
        )
    }
}
