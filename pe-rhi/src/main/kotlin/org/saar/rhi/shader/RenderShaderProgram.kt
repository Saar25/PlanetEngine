package org.saar.rhi.shader

interface RenderShaderProgram : CompiledShaderProgram {
    fun bind()

    fun getUniformLocation(name: String): Int

    fun bindAttribute(location: Int, name: String)

    fun bindFragmentOutput(location: Int, name: String)
}

fun RenderShaderProgram.bindAttributes(vararg names: String) = names.forEachIndexed(::bindAttribute)

fun RenderShaderProgram.bindFragmentOutputs(vararg names: String) = names.forEachIndexed(::bindFragmentOutput)
