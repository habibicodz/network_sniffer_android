package com.habibicodz.networksniffer.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.habibicodz.networksniffer.util.ServiceUtil
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class VpnStatusViewModel(
    @JvmField val application: Application
): AndroidViewModel(application) {
    private val _status = MutableStateFlow(false)
    val status = _status.asStateFlow()

    private val _channel = Channel<UiEvent>()
    val channel = _channel.receiveAsFlow()


    fun toggleVpn() {
        viewModelScope.launch {
            _channel.send (
                UiEvent.VpnToggle(!ServiceUtil.isVpnRunning(application.applicationContext))
            )
        }
    }
}


sealed class UiEvent {
    data class VpnToggle(val boolean: Boolean) : UiEvent()
    data object InstallProfile : UiEvent()
}