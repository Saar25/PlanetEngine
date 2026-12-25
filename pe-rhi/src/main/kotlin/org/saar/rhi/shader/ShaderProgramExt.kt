package org.saar.rhi.shader

import org.saar.rhi.Rhi

fun ShaderProgram.compile(): RenderShaderProgram = Rhi.backend.compile(this)
