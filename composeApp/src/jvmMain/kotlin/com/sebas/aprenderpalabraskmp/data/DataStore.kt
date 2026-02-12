@file:JvmName("JvmDataStore")
package com.sebas.aprenderpalabraskmp.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import java.io.File

actual fun provideDataStore(): DataStore<Preferences> {
    return createDataStore {
        val dataDir = File(System.getProperty("user.home"), ".aprenderpalabraskmp")
        if (!dataDir.exists()) dataDir.mkdirs()
        File(dataDir, DATASTORE_FILE_NAME).absolutePath
    }
}
