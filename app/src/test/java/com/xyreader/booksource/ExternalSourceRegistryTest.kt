package com.xyreader.booksource

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExternalSourceRegistryTest {

    @Test fun providersNeverThrowsAndReturnsUniqueIds() {
        val providers = ExternalSourceRegistry.providers()
        val ids = providers.map { it.id }
        assertEquals(ids.size, ids.toSet().size)

        val hasServiceDescriptor = javaClass.classLoader
            ?.getResources("META-INF/services/com.xyreader.booksource.ExternalSourceProvider")
            ?.hasMoreElements() == true
        if (!hasServiceDescriptor) {
            assertTrue("无可选外部源模块时列表应为空", providers.isEmpty())
        }
    }
}
