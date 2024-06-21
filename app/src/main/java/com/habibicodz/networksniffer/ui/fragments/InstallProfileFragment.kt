package com.habibicodz.networksniffer.ui.fragments

import android.net.VpnService
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.habibicodz.networksniffer.constants.PermissionCode
import com.habibicodz.networksniffer.databinding.InstallProfileBinding

class InstallProfileFragment: Fragment() {
    private lateinit var binding: InstallProfileBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = InstallProfileBinding.inflate(layoutInflater)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.installBtn.setOnClickListener {
            val intent = VpnService.prepare(requireContext().applicationContext)
            startActivityForResult(intent, PermissionCode.VPN_INSTALL_PROFILE_CODE)
        }
    }
}