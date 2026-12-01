package com.example.gastrovotedavidns.notificaciones

import android.Manifest
import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.gastrovotedavidns.R
import com.example.gastrovotedavidns.data.PreferenciasApp

const val ID_CANAL = "canal_notificaciones_resenias"
const val ID_NOTIFICACION_RESENIA_NORMAL = 1
const val ID_NOTIFICACION_FINALIZAR_RUTA = 2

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
fun notificarResenia(context: Context, reseniados: Int, total: Int, estabaReseniado : Boolean) {
    if(!tienePermisoNotificaciones(context)){
        return
    }else{
            val notificacion = NotificationCompat.Builder(context, ID_CANAL)
                .setSmallIcon(R.drawable.notificaciones)
                .setContentTitle(context.getString(R.string.notificacion_resenia_titulo))
                .setContentText(context.getString(R.string.notificacion_resenia_texto, reseniados, total))
                .setAutoCancel(true)
                .build()
            NotificationManagerCompat.from(context).notify(ID_NOTIFICACION_RESENIA_NORMAL, notificacion)

        if (reseniados == total && !estabaReseniado) { // Si la reseña que estamos publicando es la ultima de la ruta, eviamos una notificacion indicandolo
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
