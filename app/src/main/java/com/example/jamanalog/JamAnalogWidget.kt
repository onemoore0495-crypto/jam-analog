package com.example.jamanalog

import android.app.WallpaperManager
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.res.Configuration
import android.graphics.Color
import android.os.Build
import android.view.View
import android.widget.RemoteViews

class JamAnalogWidget : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (id in appWidgetIds) {
            val views = RemoteViews(context.packageName, R.layout.jam_widget)
            if (isWallpaperLight(context)) {
                views.setViewVisibility(R.id.clock_dark, View.VISIBLE)
                views.setViewVisibility(R.id.clock_light, View.GONE)
            } else {
                views.setViewVisibility(R.id.clock_light, View.VISIBLE)
                views.setViewVisibility(R.id.clock_dark, View.GONE)
            }
            appWidgetManager.updateAppWidget(id, views)
        }
    }

    private fun isWallpaperLight(context: Context): Boolean {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) {
            try {
                val wm = WallpaperManager.getInstance(context)
                val argb = wm.getWallpaperColors(WallpaperManager.FLAG_SYSTEM)
                    ?.primaryColor?.toArgb()
                if (argb != null) {
                    val lum = (0.299 * Color.red(argb) +
                               0.587 * Color.green(argb) +
                               0.114 * Color.blue(argb)) / 255.0
                    return lum > 0.5
                }
            } catch (_: Exception) {
            }
        }
        val night = context.resources.configuration.uiMode and
            Configuration.UI_MODE_NIGHT_MASK
        return night != Configuration.UI_MODE_NIGHT_YES
    }
}
