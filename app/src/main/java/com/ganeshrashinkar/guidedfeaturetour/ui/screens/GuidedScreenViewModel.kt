package com.ganeshrashinkar.guidedfeaturetour.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ganeshrashinkar.guidedfeaturetour.data.DataStoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GuidedScreenViewModel(
    val repository: DataStoreRepository
) : ViewModel() {

    private val _state = MutableStateFlow(GuidedScreenState())
    val state = _state
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = GuidedScreenState()
        )
    val showBottomSheetFlow = repository.showBottomSheetFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = true
        )
    fun onAction(action: GuidedScreenAction) {
        when (action) {
            GuidedScreenAction.OnSkipTour -> {

                viewModelScope.launch {
                    repository.updateStatus(false)
                }
            }
            GuidedScreenAction.OnStartTour -> {
                _state.value = _state.value.copy(
                    showBottomSheet = false,
                    showGuide = true,
                    step = 1
                )
            }

            GuidedScreenAction.OnNextButton->{
                if(_state.value.step < _state.value.totalSteps){
                    _state.update {
                        it.copy(step = it.step+1)
                    }
                }
                else{
                    _state.update {
                        it.copy(showGuide = false, showBottomSheet = false, step = 0)
                    }
                    viewModelScope.launch {
                        repository.updateStatus(false)
                    }
                }
            }
        }
    }

}