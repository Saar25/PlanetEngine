package org.saar.core.common.renderpass

import org.saar.core.mesh.common.QuadMesh
import org.saar.core.renderer.RenderContext
import org.saar.core.renderer.RenderPass
import org.saar.core.renderer.Renderers
import org.saar.core.renderer.ShadersLink
import org.saar.rhi.opengl.shader.toOpengl
import org.saar.rhi.shader.*

class Random3fRenderPass : RenderPass {

    private val shadersLink = Random3fPainterPrototype

    override fun render(context: RenderContext) {
        this.shadersLink.shadersProgram.bind()

        QuadMesh.draw()
    }

    override fun delete() = this.shadersLink.shadersProgram.delete()

    private object Random3fPainterPrototype : ShadersLink {

        override val shadersProgram = ShaderProgram(
            ShaderStage(
                type = ShaderStageType.VERTEX,
                source = ShaderSource.fromString(GlslVersion.V400.toString() + "\n" + Renderers.quadVertexSource)
            ),
            ShaderStage(
                type = ShaderStageType.FRAGMENT,
                source = ShaderSource.fromString(GlslVersion.V400.toString() + "\n" + GlslSourceLoader.loadSource("/shaders/painting/random3f.fragment.glsl"))
            ),
        ).toOpengl()
    }
}