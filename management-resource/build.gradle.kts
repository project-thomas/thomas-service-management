import com.thomas.project.extension.testFixturesImplementationWithFixture
import java.net.URI
import kotlinx.kover.gradle.plugin.dsl.AggregationType.COVERED_PERCENTAGE
import kotlinx.kover.gradle.plugin.dsl.CoverageUnit.BRANCH
import kotlinx.kover.gradle.plugin.dsl.CoverageUnit.INSTRUCTION
import kotlinx.kover.gradle.plugin.dsl.CoverageUnit.LINE
import kotlinx.kover.gradle.plugin.dsl.GroupingEntityType.APPLICATION

plugins {
    alias(libs.plugins.test.fixtures)
    alias(avro.plugins.gradle.avro.plugin)
    `maven-publish`
}

kotlin {
    jvmToolchain(libs.versions.jdk.get().toInt())
}

dependencies {
    testFixturesImplementation(libs.thomas.lib.core)
    testFixturesImplementationWithFixture(libs.thomas.lib.core)
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            groupId = project.group.toString()
            artifactId = project.name
            version = project.version.toString()
            from(components["kotlin"])
            artifact(tasks.named("testFixturesJar")) {
                classifier = "test-fixtures"

            }
            pom {
                packaging = "jar"
                name.set("T.H.O.M.A.S. Management Model")
                description.set("T.H.O.M.A.S. Management module that contains request, response and other models (except from entities).")
                licenses {
                    license {
                        name.set("MIT license")
                        url.set("https://opensource.org/licenses/MIT")
                    }
                }
                developers {
                    developer {
                        name.set("Nicanor Bondarenco")
                        email.set("nicanor_bondarenco@hotmail.com")
                    }
                }
                scm {
                    connection.set("scm:git:git://github.com/NicoBondarenco/thomas-service-management.git")
                    developerConnection.set("scm:git:ssh://github.com/NicoBondarenco/thomas-service-management.git")
                    url.set("https://github.com/NicoBondarenco/thomas-service-management")
                }

            }
        }
    }
    repositories {
        maven {
            val repository = if (project.version.toString().endsWith("SNAPSHOT")) {
                "snapshot"
            } else {
                "release"
            }
            url = URI.create("https://repo.repsy.io/mvn/${System.getenv("REPSY_USERNAME")}/thomas-$repository")
            credentials {
                username = System.getenv("REPSY_USERNAME")
                password = System.getenv("REPSY_PASSWORD")
            }
        }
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
        property("sonar.projectName", "T.H.O.M.A.S. Service Management - Model Module")
        property("sonar.sources", file("$projectDir/src/main/kotlin/"))
        property("sonar.tests", file("$projectDir/src/test/kotlin/"))
    }
}
