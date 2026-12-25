package org.saar.rhi.opengl

import java.util.ServiceLoader
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import org.saar.rhi.RenderingApi
import org.saar.rhi.RenderingBackend

class OpenglRenderingBackendTest {

    @Test
    fun `service loader discovers the OpenGL rendering backend`() {
        val actual = ServiceLoader.load(RenderingBackend::class.java).single()

        assertIs<OpenglRenderingBackend>(actual)
    }

    @Test
    fun `OpenGL rendering backend reports the OpenGL api`() {
        val givenBackend = OpenglRenderingBackend()

        val actual = givenBackend.api

        assertEquals(RenderingApi.OPENGL, actual)
    }
}
