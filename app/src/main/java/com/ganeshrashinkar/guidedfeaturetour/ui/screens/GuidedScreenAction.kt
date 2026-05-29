package com.ganeshrashinkar.guidedfeaturetour.ui.screens

sealed interface GuidedScreenAction {
    object OnSkipTour: GuidedScreenAction
    object OnStartTour: GuidedScreenAction
    object OnNextButton: GuidedScreenAction
}