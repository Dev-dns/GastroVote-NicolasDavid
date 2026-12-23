package com.example.gastrovotedavidns.notificaciones

import android.Manifest
import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.gastrovotedavidns.EXTRA_ID_BAR
import com.example.gastrovotedavidns.MainActivity
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.ui.detalleBar.DetalleBarActivity

const val ID_CANAL = "canal_notificaciones_resenias"
const val ID_NOTIFICACION_RESENIA_NORMAL = 1
const val ID_NOTIFICACION_FINALIZAR_RUTA = 2

const val ID_NOTIFICACION_RECORDATORIO = 3

//Funcion para crear el canal, la utilizaremos nada mas lanzar la app, en el oncreate del mainactivity
fun crearCanalNotificaciones(context: Context) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        val canal = NotificationChannel(
            ID_CANAL,
            context.getString(R.string.canal_notificaciones_nombre),
            NotificationManager.IMPORTANCE_DEFAULT
        )
        canal.description =
            context.getString(R.string.canal_notificaciones_descripcion)
        context.getSystemService(NotificationManager::class.java).createNotificationChannel(canal)
    }
}
//Comprobamos si tenemos el permiso de las notificaciones
fun tienePermisoNotificaciones(context: Context): Boolean =
    Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) ==
            PackageManager.PERMISSION_GRANTED


//Funcion para lanzar la notificacion
@SuppressLint("MissingPermission") // Para que no me salga el error del notification manager de no haber comprobación de permisos, pero eso lo hago en tienePermisoNotificaciones
fun notificarResenia(context: Context, barId: Int, reseniados: Int, total: Int, rutaCompletada: Boolean) {
    if(!tienePermisoNotificaciones(context)){
        return
    }else{

            //Ampliacion opcional - Notificación que, al pulsarla, abre la ficha del bar reseñado (PendingIntent).
            val intentFicha = Intent(context, DetalleBarActivity::class.java).apply {
                putExtra(EXTRA_ID_BAR, barId)
            }

            val pendingIntent = PendingIntent.getActivity(
                context,
                barId,
                intentFicha,
                PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
            )

            //Builder de la notificacion
            val notificacion = NotificationCompat.Builder(context, ID_CANAL)
                .setSmallIcon(R.drawable.notificaciones)
                .setContentTitle(context.getString(R.string.notificacion_resenia_titulo))
                .setContentText(context.getString(R.string.notificacion_resenia_texto, reseniados, total))
                .setAutoCancel(true)
                .setContentIntent(pendingIntent) // agregamos el contentintent con el intent creado
                .build()
            NotificationManagerCompat.from(context).notify(ID_NOTIFICACION_RESENIA_NORMAL, notificacion)

        if (rutaCompletada ) { // Si la reseña que estamos publicando es la ultima de la ruta, eviamos una notificacion indicandolo
            val completada = NotificationCompat.Builder(context, ID_CANAL)
                .setSmallIcon(R.drawable.notificaciones)
                .setContentTitle(context.getString(R.string.notificacion_ruta_titulo))
                .setContentText(context.getString(R.string.notificacion_ruta_texto))
                .setAutoCancel(true)
                .build()
            NotificationManagerCompat.from(context).notify(ID_NOTIFICACION_FINALIZAR_RUTA, completada)   // otro id para que no sustituya a la primera

        }

    }
}

@SuppressLint("MissingPermission")
fun notificarRecordatorio(context: Context, restantes : Int){
    if(!tienePermisoNotificaciones(context)){
        return
    }else{
        val intentInicio = Intent(context, MainActivity::class.java)

        val pendingIntent = PendingIntent.getActivity(
            context,
            ID_NOTIFICACION_RECORDATORIO,
            intentInicio,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        val notificacion = NotificationCompat.Builder(context, ID_CANAL)
            .setSmallIcon(R.drawable.notificaciones)
            .setContentTitle(context.getString(R.string.notificacion_recordatorio_titulo))
            .setContentText(
                context.resources.getQuantityString(R.plurals.notificacion_recordatorio_texto, restantes, restantes)
            )
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .build()
        NotificationManagerCompat.from(context).notify(ID_NOTIFICACION_RECORDATORIO, notificacion)
    }
}


