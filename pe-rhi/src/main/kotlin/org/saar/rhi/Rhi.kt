package org.saar.rhi

import java.util.ServiceLoader

object Rhi {
    @Volatile
    private var installedBackend: RenderingBackend? = null

    private val discoveredBackend: RenderingBackend by lazy {
        ServiceLoader.load(RenderingBackend::class.java).firstOrNull()
            ?: error("No RHI rendering backend found on the classpath")
    }

    val backend: RenderingBackend
        get() = this.installedBackend ?: this.discoveredBackend

    fun install(backend: RenderingBackend) {
        this.installedBackend = backend
    }

    fun reset() {
        this.installedBackend = null
    }
}
