package com.habibicodz.networksniffer

import android.app.Activity
import android.content.Intent
import android.net.VpnService
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.habibicodz.networksniffer.services.ProxySniffService

class MainActivity : AppCompatActivity() {
    companion object {
        private const val VPN_PREPARED_CODE = 0x0FFF
    }


    private lateinit var connectButton: Button
    private lateinit var vpnService: VpnService.Builder

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        vpnService = ProxySniffService().Builder()

        connectButton = findViewById(R.id.connect_button)

        connectButton.setOnClickListener {
            val vpnIntent: Intent? = VpnService.prepare(applicationContext)
            vpnIntent?.let {
                startActivityForResult(vpnIntent, VPN_PREPARED_CODE)
            }
        }
    }

    @Deprecated(
        "Deprecated in Java", ReplaceWith(
            "super.onActivityResult(requestCode, resultCode, data)",
            "androidx.appcompat.app.AppCompatActivity"
        )
    )
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == VPN_PREPARED_CODE && resultCode == Activity.RESULT_OK) {
            startVpnService()
        }
    }

    private fun startVpnService() {
        val vpnService = ProxySniffService().Builder()
        vpnService.establish()
    }
}