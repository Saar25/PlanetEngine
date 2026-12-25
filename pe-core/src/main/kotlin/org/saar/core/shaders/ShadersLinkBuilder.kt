package org.saar.core.shaders

import org.saar.core.renderer.ShadersLink
import org.saar.lwjgl.opengl.shader.uniforms.UniformContainer
import org.saar.rhi.shader.ShaderProgram
import org.saar.rhi.shader.compile

class ShadersLinkBuilder {

    var vertexAttributes: Array<out String> = arrayOf()

    var fragmentOutputs: Array<out String> = arrayOf()

    var uniforms = mutableListOf<UniformContainer>()

    lateinit var shadersProgram: ShaderProgram

    fun build(): ShadersLink = object : ShadersLink {
        override val shadersProgram = this@ShadersLinkBuilder.shadersProgram.compile()

        override val vertexAttributes = this@ShadersLinkBuilder.vertexAttributes

        override val fragmentOutputs = this@ShadersLinkBuilder.fragmentOutputs

        override val uniforms = this@ShadersLinkBuilder.uniforms
    }
}