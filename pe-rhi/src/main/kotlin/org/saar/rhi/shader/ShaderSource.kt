package org.saar.rhi.shader

data class ShaderSource(
    val code: String,
    val name: String = "<inline>",
) {
    fun withVersion(version: GlslVersion): ShaderSource {
        return copy(code = "${version}\n${this.code}")
    }

    companion object {
        @JvmStatic
        fun load(file: String): ShaderSource {
            return ShaderSource(GlslSourceLoader.loadSource(file), file)
        }

        @JvmStatic
        fun fromString(source: String): ShaderSource {
            return ShaderSource(source)
        }
    }
}
