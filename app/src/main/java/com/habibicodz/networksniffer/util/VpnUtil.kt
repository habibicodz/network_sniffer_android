package com.habibicodz.networksniffer.util

import android.content.Context
import android.net.VpnService

object VpnUtil {
    @JvmStatic
    fun isVpnProfileInstalled(context: Context) = VpnService.prepare(context.applicationContext) == null
}