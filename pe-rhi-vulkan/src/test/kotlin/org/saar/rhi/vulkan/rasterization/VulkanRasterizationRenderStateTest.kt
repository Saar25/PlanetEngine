package org.saar.rhi.vulkan.rasterization

import kotlin.test.Test
import kotlin.test.assertFailsWith
import kotlin.test.assertSame
import org.saar.rhi.rasterization.RasterizationState

class VulkanRasterizationRenderStateTest {

    @Test
    fun `retains the Vulkan rasterization state`() {
        val givenState = givenRasterizationState()

        val actual = VulkanRasterizationRenderState(givenState).state

        assertSame(givenState, actual)
    }

    @Test
    fun `apply is unsupported for Vulkan rasterization render states`() {
        val givenRenderState = VulkanRasterizationRenderState(givenRasterizationState())

        assertFailsWith<UnsupportedOperationException> {
            givenRenderState.apply()
        }
    }

    private fun givenRasterizationState(): RasterizationState = RasterizationState()
}
