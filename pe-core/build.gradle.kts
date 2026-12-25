plugins {
    kotlin("jvm")
}

dependencies {
    api(project(":pe-lwjgl-binding"))
    api(project(":pe-rhi"))
}

description = "pe-core"
