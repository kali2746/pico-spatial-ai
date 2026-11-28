package com.icneuralsystems.spatialai.platform

import android.app.Application
import com.pico.spatial.ui.foundation.dsl.launch
import com.icneuralsystems.spatialai.mainApp

class SpatialApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        launch(::mainApp)
    }
}
