package org.saar.rhi

import kotlin.test.Test
import kotlin.test.assertSame
import org.saar.rhi.blending.BlendState
import org.saar.rhi.blending.toRenderState
import org.saar.rhi.depthstencil.DepthStencilState
import org.saar.rhi.depthstencil.toRenderState
import org.saar.rhi.rasterization.RasterizationState
import org.saar.rhi.rasterization.toRenderState
import org.saar.rhi.shader.RenderShaderProgram
import org.saar.rhi.shader.ShaderProgram
import org.saar.rhi.shader.compile

class RhiTest {

    @Test
    fun `compile delegates to the installed backend`() {
        val givenBackend = givenRenderingBackend()
        val givenProgram = ShaderProgram()
        Rhi.install(givenBackend)
        try {
            val actual = givenProgram.compile()

            assertSame(givenBackend.compiledProgram, actual)
        } finally {
            Rhi.reset()
        }
    }

    @Test
    fun `blend state conversion delegates to the installed backend`() {
        val givenBackend = givenRenderingBackend()
        Rhi.install(givenBackend)
        try {
            val actual = BlendState().toRenderState()

            assertSame(givenBackend.blendRenderState, actual)
        } finally {
            Rhi.reset()
        }
    }

    @Test
    fun `depth stencil state conversion delegates to the installed backend`() {
        val givenBackend = givenRenderingBackend()
        Rhi.install(givenBackend)
        try {
            val actual = DepthStencilState().toRenderState()

            assertSame(givenBackend.depthStencilRenderState, actual)
        } finally {
            Rhi.reset()
        }
    }

    @Test
    fun `rasterization state conversion delegates to the installed backend`() {
        val givenBackend = givenRenderingBackend()
        Rhi.install(givenBackend)
        try {
            val actual = RasterizationState().toRenderState()

            assertSame(givenBackend.rasterizationRenderState, actual)
        } finally {
            Rhi.reset()
        }
    }

    private fun givenRenderingBackend(): FakeRenderingBackend = FakeRenderingBackend()

    private class FakeRenderingBackend : RenderingBackend {
        val blendRenderState = FakeRenderState()
        val depthStencilRenderState = FakeRenderState()
        val rasterizationRenderState = FakeRenderState()
        val compiledProgram = FakeShaderProgram()

        override fun compile(program: ShaderProgram): RenderShaderProgram = this.compiledProgram

        override fun renderState(state: BlendState): RenderState = this.blendRenderState

        override fun renderState(state: DepthStencilState): RenderState = this.depthStencilRenderState

        override fun renderState(state: RasterizationState): RenderState = this.rasterizationRenderState
    }

    private class FakeRenderState : RenderState {
        override fun apply() = Unit
    }

    private class FakeShaderProgram : RenderShaderProgram {
        override fun bind() = Unit

        override fun getUniformLocation(name: String): Int = 0

        override fun bindAttribute(location: Int, name: String) = Unit

        override fun bindFragmentOutput(location: Int, name: String) = Unit

        override fun delete() = Unit
    }
}
