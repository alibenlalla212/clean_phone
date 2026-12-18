package com.ista.cleanphone

import android.content.Context
import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters
import androidx.work.workDataOf

class CleanCacheWorker(context: Context, params: WorkerParameters) :
    Worker(context, params) {

    override fun doWork(): Result {

        val folder = inputData.getString("folder")

        if (folder == null) {
            return Result.failure()
        }

        val nb_file = (10..50).random()

        for (i in 1..nb_file) {
            Thread.sleep(100)
        }

        val message = "$nb_file delet files"

Log.d("CleanPhone", message)

        applicationContext.getSharedPreferences(
            "CleanPhonePrefs",
            Context.MODE_PRIVATE
        )
            .edit()
            .putString("last_result", message)
            .apply()

        return Result.success(
            workDataOf("deleted" to nb_file)
        )
    }
}