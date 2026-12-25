package org.saar.rhi.shader

interface ShaderCompiler<T : CompiledShaderProgram> {
    fun compile(program: ShaderProgram): T
}
