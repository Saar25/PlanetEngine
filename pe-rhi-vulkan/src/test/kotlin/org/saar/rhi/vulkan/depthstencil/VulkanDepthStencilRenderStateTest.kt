package org.saar.rhi.vulkan.depthstencil

import kotlin.test.Test
import kotlin.test.assertFailsWith
import kotlin.test.assertSame
import org.saar.rhi.depthstencil.DepthStencilState

class VulkanDepthStencilRenderStateTest {

    @Test
    fun `retains the Vulkan depth stencil state`() {
        val givenState = givenDepthStencilState()

        val actual = VulkanDepthStencilRenderState(givenState).state

        assertSame(givenState, actual)
    }

    @Test
    fun `apply is unsupported for Vulkan depth stencil render states`() {
        val givenRenderState = VulkanDepthStencilRenderState(givenDepthStencilState())

        assertFailsWith<UnsupportedOperationException> {
            givenRenderState.apply()
        }
    }

    private fun givenDepthStencilState(): DepthStencilState = DepthStencilState()
}
