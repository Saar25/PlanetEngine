plugins {
    kotlin("jvm")
}

val lwjglNatives = "natives-linux"

dependencies {
    api(project(":pe-rhi"))
    api(libs.org.lwjgl.lwjgl.vulkan)
    api(libs.org.lwjgl.lwjgl.vma)
    api(libs.org.lwjgl.lwjgl.shaderc)
    runtimeOnly(variantOf(libs.org.lwjgl.lwjgl.vma) { classifier(lwjglNatives) })
    runtimeOnly(variantOf(libs.org.lwjgl.lwjgl.shaderc) { classifier(lwjglNatives) })
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}

description = "pe-rhi-vulkan"
