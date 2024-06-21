package com.habibicodz.networksniffer.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.habibicodz.networksniffer.databinding.VpnMainBinding
import com.habibicodz.networksniffer.viewmodel.VpnStatusViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class VpnMainFragment: Fragment() {
    private lateinit var binding: VpnMainBinding
    private lateinit var vpnStatusViewModel: VpnStatusViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        vpnStatusViewModel = ViewModelProvider(requireActivity())[VpnStatusViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = VpnMainBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.switchToggle.setOnClickListener {
            vpnStatusViewModel.toggleVpn()
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    vpnStatusViewModel.status.collectLatest {
                        binding.switchToggle.isChecked = it
                    }
                }
            }
        }
    }
}