plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.multiplatform.library)
    alias(libs.plugins.multiplatform.compose)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.maven.publish)
}

group = "io.github.velord.horizonbloom"
version = providers.gradleProperty("RELEASE_VERSION").orElse("0.1.1-SNAPSHOT").get()

kotlin {
    android {
        namespace = "com.velord.horizonbloom"
        compileSdk = 37
        minSdk = 26
    }
    jvm("desktop")
    iosArm64()
    iosSimulatorArm64()
    jvmToolchain(21)

    sourceSets {
        commonMain.dependencies {
            api(libs.compose.runtime)
            api(libs.compose.ui)
            implementation(libs.compose.foundation)
            implementation(libs.compose.ui.tooling.preview)
        }
    }
}

mavenPublishing {
    coordinates(group.toString(), "core", version.toString())
    publishToMavenCentral()
    signAllPublications()

    pom {
        name = "Horizon Bloom Core"
        description = "A configurable Compose Multiplatform horizon light scene."
        inceptionYear = "2026"
        url = "https://github.com/Velord/HorizonBloom"
        licenses {
            license {
                name = "Strict No-AI Software License"
                url = "https://github.com/Velord/HorizonBloom/blob/main/LICENSE"
                distribution = "repo"
            }
        }
        developers {
            developer {
                id = "Velord"
                name = "Velord"
                providers.gradleProperty("POM_DEVELOPER_EMAIL").orNull?.let { publicEmail ->
                    email = publicEmail
                }
                organization = "Velord"
                organizationUrl = "https://github.com/Velord"
                url = "https://github.com/Velord"
            }
        }
        scm {
            url = "https://github.com/Velord/HorizonBloom"
            connection = "scm:git:https://github.com/Velord/HorizonBloom.git"
            developerConnection = "scm:git:ssh://git@github.com/Velord/HorizonBloom.git"
        }
    }
}
