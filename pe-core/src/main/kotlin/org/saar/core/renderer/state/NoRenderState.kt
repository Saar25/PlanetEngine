package org.saar.core.renderer.state

import org.saar.rhi.RenderState

object NoRenderState : RenderState {
    override fun apply() = Unit
}