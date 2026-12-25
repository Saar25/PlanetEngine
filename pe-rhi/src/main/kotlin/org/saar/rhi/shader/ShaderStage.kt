package org.saar.rhi.shader

data class ShaderStage(
    val source: ShaderSource,
    val type: ShaderStageType,
    val entryPoint: String? = null,
)
