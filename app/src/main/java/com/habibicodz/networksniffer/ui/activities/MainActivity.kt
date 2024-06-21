package com.habibicodz.networksniffer.ui.activities

import android.content.Intent
import android.net.VpnService
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.habibicodz.networksniffer.R
import com.habibicodz.networksniffer.constants.PermissionCode
import com.habibicodz.networksniffer.databinding.ActivityMainBinding
import com.habibicodz.networksniffer.services.ProxySniffService
import com.habibicodz.networksniffer.ui.fragments.InstallProfileFragment
import com.habibicodz.networksniffer.ui.fragments.VpnMainFragment
import com.habibicodz.networksniffer.util.ServiceUtil
import com.habibicodz.networksniffer.util.VpnUtil
import com.habibicodz.networksniffer.viewmodel.UiEvent
import com.habibicodz.networksniffer.viewmodel.VpnStatusViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var mViewModel: VpnStatusViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mViewModel = ViewModelProvider(this)[VpnStatusViewModel::class.java]


        checkFragments()

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    mViewModel.channel.collectLatest {
                        when (it) {
                            is UiEvent.VpnToggle -> {
                                if (ServiceUtil.isVpnRunning(applicationContext)) {
                                    stopVpnService()
                                } else {
                                    runVpnService()
                                }
                            }

                            else -> {

                            }
                        }
                    }
                }
            }
        }
    }

    private fun runVpnService() {
        if (established()) {
            startService(Intent(applicationContext, ProxySniffService::class.java))
            return
        }

        Toast.makeText(this, "Error while establishing VPN", Toast.LENGTH_SHORT).show()
    }

    private fun stopVpnService() {
        stopService(
            Intent(applicationContext, ProxySniffService::class.java)
        )
    }


    @Deprecated("Deprecated in Java", ReplaceWith(
        "super.onActivityResult(requestCode, resultCode, data)",
        "androidx.appcompat.app.AppCompatActivity")
    )
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        Log.d("analyze","RequestCode: $requestCode  \nresultCode: $resultCode \ndata: ${data.toString()} VpnInstalled: \n${VpnUtil.isVpnProfileInstalled(applicationContext)}")

        checkFragments()
    }

    private fun checkFragments() {
        val fragment: Fragment = if (VpnUtil.isVpnProfileInstalled(applicationContext)) {
            VpnMainFragment()
        } else {
            InstallProfileFragment()
        }

        if (fragment is InstallProfileFragment && binding.fragmentContainerView.findViewById<View>(R.id.install_btn) != null) {
            return
        }

        supportFragmentManager
            .beginTransaction()
            .replace(R.id.fragment_container_view, fragment)
            .commitNowAllowingStateLoss()
    }

    private fun established(): Boolean {
        val builder = ProxySniffService().Builder()
        builder.setSession("NetworkInterceptor")
        builder.addAddress("10.0.0.2", 24)
        builder.addRoute("0.0.0.0", 0)
        builder.addDnsServer("8.8.8.8")
        builder.setMtu(1500)

        return builder.establish() != null
    }
}