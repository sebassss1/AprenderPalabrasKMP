@file:JvmName("AndroidDataStore")
package com.sebas.aprenderpalabraskmp.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences

lateinit var appContext: Context

actual fun provideDataStore(): DataStore<Preferences> {
    return createDataStore {
        appContext.filesDir.resolve(DATASTORE_FILE_NAME).absolutePath
    }
}
