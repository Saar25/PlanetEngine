package org.saar.rhi.opengl.shader

import org.lwjgl.opengl.GL20
import org.lwjgl.opengl.GL30
import org.saar.rhi.shader.RenderShaderProgram
import org.saar.rhi.shader.ShaderCompiler
import org.saar.rhi.shader.ShaderProgram

object OpenglShaderCompiler : ShaderCompiler<OpenglShaderProgram> {
    override fun compile(program: ShaderProgram): OpenglShaderProgram {
        val shaders = program.stages.map { it.toOpengl() }

        return OpenglShaderProgram.create(shaders)
    }
}

fun ShaderProgram.toOpengl(): OpenglShaderProgram = OpenglShaderCompiler.compile(this)

class OpenglShaderProgram private constructor(private val id: Int) : RenderShaderProgram {

    override fun bindAttribute(location: Int, name: String) =
        GL20.glBindAttribLocation(this.id, location, name)

    override fun bindFragmentOutput(location: Int, name: String) =
        GL30.glBindFragDataLocation(this.id, location, name)

    override fun getUniformLocation(name: String) = GL20.glGetUniformLocation(this.id, name)

    override fun bind() = GL20.glUseProgram(this.id)

    override fun delete() = GL20.glDeleteProgram(this.id)

    companion object {
        val NULL = OpenglShaderProgram(0)

        fun create(shaders: Iterable<OpenglShaderStage>): OpenglShaderProgram {
            val id = GL20.glCreateProgram().also { id ->
                shaders.forEach { it.attach(id) }
                GL20.glLinkProgram(id)
                GL20.glValidateProgram(id)

                if (GL20.glGetProgrami(id, GL20.GL_LINK_STATUS) == GL20.GL_FALSE) {
                    val log = GL20.glGetProgramInfoLog(id)
                    GL20.glDeleteProgram(id)
                    shaders.forEach(OpenglShaderStage::delete)
                    throw RuntimeException("Shader program link failed: $log")
                }

                shaders.forEach {
                    it.detach(id)
                    it.delete()
                }
            }

            return OpenglShaderProgram(id)
        }
    }
}

fun OpenglShaderProgram.bindAttributes(vararg names: String) = names.forEachIndexed(::bindAttribute)

fun OpenglShaderProgram.bindFragmentOutputs(vararg names: String) = names.forEachIndexed(::bindFragmentOutput)

fun OpenglShaderProgram.unbind() = OpenglShaderProgram.NULL.bind()
