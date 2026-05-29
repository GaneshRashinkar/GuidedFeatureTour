package com.ganeshrashinkar.guidedfeaturetour.ui.screens

data class GuidedScreenState(
    val pageIndex:Int=0,
    var showBottomSheet: Boolean=true,
    val step: Int=0,
    val totalSteps:Int=4,
    val showGuide:Boolean=false
)