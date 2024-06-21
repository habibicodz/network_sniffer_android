package com.habibicodz.networksniffer.util

import android.app.ActivityManager
import android.content.Context
import com.habibicodz.networksniffer.services.ProxySniffService

object ServiceUtil {
    @JvmStatic
    fun isServiceRunning(context: Context, serviceClass: Class<*>): Boolean {
        val activityManager: ActivityManager? = context.applicationContext.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager?
        activityManager?.let {
            for (runningServiceInfo in it.getRunningServices(Int.MAX_VALUE)) {
                if (serviceClass.name == runningServiceInfo.service.className) {
                    return true
                }
            }
        }
        return false
    }

    @JvmStatic
    fun isVpnRunning(context: Context) = isServiceRunning(context, ProxySniffService::class.java)
}