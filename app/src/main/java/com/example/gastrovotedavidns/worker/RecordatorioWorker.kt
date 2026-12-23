package com.example.gastrovotedavidns.worker

import android.content.Context
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.example.gastrovotedavidns.data.PreferenciasApp
import com.example.gastrovotedavidns.data.repository.GastroVoteRepository
import com.example.gastrovotedavidns.notificaciones.notificarRecordatorio
import java.util.concurrent.TimeUnit

const val NOMBRE_TRABAJO_RECORDATORIO = "recordatorio_diario"

class RecordatorioWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        //Si no tenemos el permiso de las notificaciones, hacemos return
        if (!PreferenciasApp(applicationContext).notificacionesActivas()) {
            return Result.success()
        }

        //Si los bares que quedan por reseñar, son mas que 0, soltamos la notificacion
        val restantes = GastroVoteRepository(applicationContext).baresRestantes()
        if (restantes > 0) {
            notificarRecordatorio(applicationContext, restantes)
        }

        return Result.success()
    }
}

//Un worker, funciona por constrains, que es cuando se permite, en este caso, la bateria no puede ser baja
private fun condicionesRecordatorio(): Constraints =
    Constraints.Builder()
        .setRequiresBatteryNotLow(true)
        .build()

//Lo programamos cada dia, con la bateria no baja
fun programarRecordatorio(context: Context) {
    val peticion = PeriodicWorkRequestBuilder<RecordatorioWorker>(1, TimeUnit.DAYS)
        .setConstraints(condicionesRecordatorio())
        .build()

    WorkManager.getInstance(context).enqueueUniquePeriodicWork(
        NOMBRE_TRABAJO_RECORDATORIO,
        ExistingPeriodicWorkPolicy.KEEP,
        peticion
    )
}

fun probarRecordatorio(context: Context) {
    val peticion = OneTimeWorkRequestBuilder<RecordatorioWorker>()
        .setConstraints(condicionesRecordatorio())
        .build()

    WorkManager.getInstance(context).enqueue(peticion)
}
