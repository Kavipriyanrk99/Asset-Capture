package io.github.kavipriyanrk99.assetcapture.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [],
    version = 1,
    exportSchema = true
)
abstract class AssetCaptureDatabase : RoomDatabase() {
    companion object {
        private var INSTANCE: AssetCaptureDatabase? = null

        fun getInstance(context: Context) = INSTANCE ?: synchronized(this) {
            INSTANCE ?: Room.databaseBuilder<AssetCaptureDatabase>(context, "asset-capture.db")
                .build()
                .apply { INSTANCE = this }
        }
    }
}