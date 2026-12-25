package org.saar.rhi

import java.util.ServiceLoader

object Rhi {
    @Volatile
    private var installedBackends: Map<RenderingApi, RenderingBackend> = emptyMap()

    @Volatile
    private var activeApi: RenderingApi? = null

    private val discoveredBackends: Map<RenderingApi, RenderingBackend> by lazy {
        val backends = ServiceLoader.load(RenderingBackend::class.java).toList()
        val duplicates = backends.groupBy(RenderingBackend::api).filterValues { it.size > 1 }
        check(duplicates.isEmpty()) {
            "Multiple RHI rendering backends discovered for: ${duplicates.keys.joinToString()}"
        }
        backends.associateBy(RenderingBackend::api)
    }

    val backend: RenderingBackend
        get() = this.resolvedActiveBackend()

    fun backend(api: RenderingApi): RenderingBackend =
        this.installedBackends[api]
            ?: this.discoveredBackends[api]
            ?: error("No $api RHI rendering backend installed or found on the classpath")

    fun install(backend: RenderingBackend) {
        this.installedBackends = this.installedBackends + (backend.api to backend)
        this.activeApi = backend.api
    }

    fun select(api: RenderingApi): RenderingBackend {
        val selectedBackend = this.backend(api)
        this.activeApi = api
        return selectedBackend
    }

    fun reset() {
        this.installedBackends = emptyMap()
        this.activeApi = null
    }

    private fun resolvedActiveBackend(): RenderingBackend {
        this.activeApi?.let { return this.backend(it) }
        val backends = this.discoveredBackends.values.toList()
        if (backends.isEmpty()) error("No RHI rendering backend found on the classpath")
        if (backends.size > 1) {
            error(
                "Multiple RHI rendering backends discovered (${this.discoveredBackends.keys.joinToString()}); " +
                    "call Rhi.select(...) to choose one",
            )
        }
        return backends.single()
    }
}
