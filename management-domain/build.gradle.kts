import io.freefair.gradle.plugins.aspectj.AjcAction
import kotlinx.kover.gradle.plugin.dsl.AggregationType.COVERED_PERCENTAGE
import kotlinx.kover.gradle.plugin.dsl.CoverageUnit.BRANCH
import kotlinx.kover.gradle.plugin.dsl.CoverageUnit.INSTRUCTION
import kotlinx.kover.gradle.plugin.dsl.CoverageUnit.LINE
import kotlinx.kover.gradle.plugin.dsl.GroupingEntityType.APPLICATION
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    alias(libs.plugins.aspectj.weaving)
}

kotlin {
    jvmToolchain(libs.versions.jdk.get().toInt())
}

dependencies {

    implementation(projects.managementEntity)
    implementation(projects.managementResource)

    aspect(libs.thomas.lib.core)
    aspect(libs.aspectj.weaver)

}

tasks.withType<KotlinCompile> {
        configure<AjcAction> {
            enabled = true
            classpath
            options {
                aspectpath.setFrom(configurations.aspect)
                compilerArgs = listOf(
                    "-showWeaveInfo",
                    "-verbose",
                    "-XnoInline",
                    "-Xlint:adviceDidNotMatch=ignore"
                )
            }
        }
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

kover {
    currentProject {
        sources {
            excludedSourceSets.addAll("test", "testFixtures")
        }
    }
    reports {
        filters {
            excludes {
                classes(
                    "com.thomas.core.model.security.SecurityRole*",
                    "com.thomas.core.model.security.SecurityRoleGroup*",
                    "com.thomas.core.model.security.SecurityRoleSubgroup*",
                )
            }
        }
        total {
            verify {
                onCheck = false
                rule("Branch Coverage of Tests must be more than 95%") {
                    disabled = false
                    groupBy = APPLICATION
                    bound {
                        aggregationForGroup = COVERED_PERCENTAGE
                        coverageUnits = BRANCH
                        minValue = 95
                    }
                }
                rule("Line Coverage of Tests must be more than 95%") {
                    disabled = false
                    groupBy = APPLICATION
                    bound {
                        aggregationForGroup = COVERED_PERCENTAGE
                        coverageUnits = LINE
                        minValue = 95
                    }
                }
                rule("Instruction Coverage of Tests must be more than 95%") {
                    disabled = false
                    groupBy = APPLICATION
                    bound {
                        aggregationForGroup = COVERED_PERCENTAGE
                        coverageUnits = INSTRUCTION
                        minValue = 95
                    }
                }
            }
            xml {
                onCheck = false
            }
            html {
                onCheck = false
            }
        }
    }
}

sonar {
    properties {
        property("sonar.projectKey", "${rootProject.name}:${project.name}")
        property("sonar.projectName", "T.H.O.M.A.S. Service Management - Domain Module")
        property("sonar.sources", file("$projectDir/src/main/kotlin/"))
        property("sonar.tests", file("$projectDir/src/test/kotlin/"))
    }
}
