plugins {
    id("com.microej.gradle.library") version "2.0.0"
}

group = "com.mycompany"
version = "0.1.0-RC"


dependencies {
    implementation("ej.api:edc:1.3.7")
    implementation("ej.api:bon:1.4.4")

    // Replace this dependency to set the VEE Port or Kernel to use
    testMicroejVee("com.microej.veeport.imx93:vee-port:3.2.0")
}

testing {
    suites {
        val test by getting(JvmTestSuite::class) {
            microej.useMicroejTestEngine(this)

            dependencies {
                implementation(project())
                implementation("ej.api:edc:1.3.7")
                implementation("ej.api:bon:1.4.4")
                implementation("ej.library.test:junit:1.12.0")
            }
        }
    }
}
