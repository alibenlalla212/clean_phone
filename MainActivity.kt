package com.ista.cleanphone

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.work.Constraints
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import java.util.concurrent.TimeUnit

class MainActivity : AppCompatActivity() {

    private lateinit var textResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnClean = findViewById<Button>(R.id.btnClean)
        val btnCancel = findViewById<Button>(R.id.btnCancel)

        textResult = findViewById(R.id.textResult)

        btnClean.setOnClickListener {
            startCleaning()
        }

        btnCancel.setOnClickListener {
            WorkManager.getInstance(this).cancelAllWork()
            textResult.text = "nettoyage annule"
        }
    }

    private fun startCleaning() {

        val constraints = Constraints.Builder()
            .setRequiresCharging(true)
            .setRequiresBatteryNotLow(true)
            .build()

        val request = OneTimeWorkRequestBuilder<CleanCacheWorker>()
            .setInputData(workDataOf("folder" to "images"))
            .setConstraints(constraints)
            .setInitialDelay(5, TimeUnit.SECONDS)
            .build()

        WorkManager.getInstance(this).enqueue(request)

        textResult.text = "nettoyage"
    }

    override fun onResume() {
        super.onResume()

        val prefs = getSharedPreferences(
            "CleanPhonePrefs",
            Context.MODE_PRIVATE
        )

        val result = prefs.getString("last_result", "aucun")

        textResult.text = "Dernier nettoyage : $result"
    }
}