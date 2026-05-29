package com.ganeshrashinkar.guidedfeaturetour.ui.screens

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.toSize
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ganeshrashinkar.guidedfeaturetour.R
import com.ganeshrashinkar.guidedfeaturetour.data.DataStoreRepository
import com.ganeshrashinkar.guidedfeaturetour.ui.designsystem.PagerText
import com.ganeshrashinkar.guidedfeaturetour.ui.dimmed_overlay.CutoutOverlay
import com.ganeshrashinkar.guidedfeaturetour.ui.dimmed_overlay.model.HighlightArea
import com.ganeshrashinkar.guidedfeaturetour.ui.theme.BG
import com.ganeshrashinkar.guidedfeaturetour.ui.theme.GuidedFeatureTourTheme
import com.ganeshrashinkar.guidedfeaturetour.ui.theme.OnPrimary
import com.ganeshrashinkar.guidedfeaturetour.ui.theme.Outline
import com.ganeshrashinkar.guidedfeaturetour.ui.theme.Primary
import com.ganeshrashinkar.guidedfeaturetour.ui.theme.Surface
import com.ganeshrashinkar.guidedfeaturetour.ui.theme.TextPrimary
import com.ganeshrashinkar.guidedfeaturetour.ui.theme.TextSecondary

@Composable
fun GuidedScreenRoot(
    context: Context = LocalContext.current,
    viewModel: GuidedScreenViewModel = viewModel(
        factory =object: ViewModelProvider.Factory{
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return GuidedScreenViewModel(DataStoreRepository(context)) as T
            }
        }
    ),
    modifier: Modifier
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val showBottomSheet by viewModel.showBottomSheetFlow.collectAsStateWithLifecycle()
    GuidedScreenScreen(
        state = state,
        modifier = modifier,
        showBottomSheet = showBottomSheet,
        onAction = viewModel::onAction
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GuidedScreenScreen(
    state: GuidedScreenState,
    showBottomSheet:Boolean,
    modifier: Modifier = Modifier,
    onAction: (GuidedScreenAction) -> Unit,

) {
    val searchHighlightArea = remember { mutableStateOf<HighlightArea?>(null) }

    Column(modifier = modifier.fillMaxSize()) {
        Column(modifier=Modifier
            .background(Surface)
            .padding(horizontal = 16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier=Modifier.padding(top = 16.dp)
            )
            {
                Text(
                    stringResource(R.string.my_tasks),
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.weight(1f),
                )
                Box(
                    modifier = Modifier
                        .border(width = 1.dp, color = Outline, shape = RoundedCornerShape(10.dp))
                        .then(
                            if (state.step == 1) {
                                Modifier.onGloballyPositioned { coordinets ->
                                    val position = coordinets.positionInRoot()
                                    val size = coordinets.size.toSize()
                                    searchHighlightArea.value = HighlightArea(
                                        left = position.x,
                                        top = position.y,
                                        height = size.height,
                                        width = size.width
                                    )
                                }
                            } else Modifier
                        )
                ){
                    Icon(
                        painter = painterResource(R.drawable.ic_search),
                        contentDescription = stringResource(R.string.search_icon),
                        modifier = Modifier.padding(12.dp)
                    )
                }

            }
            Spacer(Modifier.height(16.dp))
            Row(
                Modifier
                    .onGloballyPositioned{
                    coordinates->
                    val position=coordinates.positionInRoot()
                    val size=coordinates.size.toSize()
                    if(state.step==2) {
                        searchHighlightArea.value = HighlightArea(
                            left = position.x,
                            top = position.y,
                            height = size.height,
                            width = size.width
                        )
                    }
                }
            ) {
                PagerText(
                    text = stringResource(R.string.all),
                    isSelected = state.pageIndex==0,
                    modifier = Modifier
                        .weight(1f)
                        .padding(top = 16.dp)
                )
                PagerText(
                    text = stringResource(R.string.active),
                    isSelected = state.pageIndex==1,
                    modifier = Modifier
                        .weight(1f)
                        .padding(top = 16.dp)
                )
                PagerText(
                    text = stringResource(R.string.completed),
                    isSelected = state.pageIndex==2,
                    modifier = Modifier
                        .weight(1f)
                        .padding(top = 16.dp)
                )
            }
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(BG)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .onGloballyPositioned { coordinates ->
                        val position = coordinates.positionInRoot()
                        val size = coordinates.size.toSize()
                        if (state.step == 3) {
                            searchHighlightArea.value = HighlightArea(
                                left = position.x,
                                top = position.y,
                                height = size.height,
                                width = size.width
                            )
                        }
                    },
                horizontalAlignment = Alignment.CenterHorizontally){
                Text(
                    stringResource(R.string.no_tasks_yet), style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.padding(top=16.dp)
                    )
                Text(
                    stringResource(R.string.tap_the_button_to_create_your_first_task),style=MaterialTheme.typography.bodyLarge,
                    color = TextSecondary,modifier = Modifier.padding(bottom=16.dp)
                )
            }

            Spacer(Modifier.weight(1f))
            FloatingActionButton(onClick = {},
                modifier=Modifier
                    .align(Alignment.End)
                    .onGloballyPositioned { coordinates ->
                        val position = coordinates.positionInRoot()
                        val size = coordinates.size.toSize()
                        if (state.step == 4) {
                            searchHighlightArea.value = HighlightArea(
                                left = position.x,
                                top = position.y,
                                height = size.height,
                                width = size.width
                            )
                        }
                    }
                ,
                containerColor = Primary
                ) {
                Text(
                    stringResource(R.string.plus_icon), color = OnPrimary,
                    fontSize = 32.sp
                    )
            }
        }
    }
    if(state.showGuide){
        searchHighlightArea.value?.let {
                rect->
            val holeRect = Rect(
                rect.left,
                rect.top,
                rect.left+rect.width,
                rect.top+rect.height
            )

           CutoutOverlay(holeRect = holeRect) {
                //selectedButtonIndex = null
            }
            if(state.step <= state.totalSteps){
                var width by remember { mutableStateOf(0) }
                var height by remember { mutableStateOf(0) }
                Column(
                    modifier = Modifier
                        .width(280.dp)
                        .onGloballyPositioned { coordinates ->
                            width = coordinates.size.width
                            height = coordinates.size.height
                        }
                        .graphicsLayer {
                            when (state.step) {
                                1 -> {
                                    translationX =
                                        (searchHighlightArea.value?.left ?: 0f) - width - 48
                                    translationY = (searchHighlightArea.value?.top ?: 0f) / 1.5f
                                }

                                2 -> {
                                    translationX = (searchHighlightArea.value?.left ?: 0f) + 48
                                    translationY = (searchHighlightArea.value?.top
                                        ?: 0f) + (searchHighlightArea.value?.height ?: 0f) + 48
                                }

                                3 -> {
                                    val diff =
                                        (searchHighlightArea.value?.width ?: 0f) / 2 - width / 2
                                    translationX = (searchHighlightArea.value?.left ?: 0f) + diff
                                    translationY = (searchHighlightArea.value?.top
                                        ?: 0f) + (searchHighlightArea.value?.height ?: 0f) + 48
                                }

                                4 -> {
                                    translationX = (searchHighlightArea.value?.left
                                        ?: 0f) + (searchHighlightArea?.value?.width ?: 0f) - width
                                    translationY =
                                        (searchHighlightArea.value?.top ?: 0f) - height - 48
                                }

                            }


                        }
                        .drawWithContent {
                            drawContent()
                            if (state.step == 1) {
                                rotate(
                                    degrees = 45f,
                                    pivot = Offset(
                                        width.toFloat() - 25f,
                                        (height / 5).toFloat()
                                    )
                                )
                                {
                                    drawRect(
                                        color = Surface,
                                        topLeft = Offset(
                                            width.toFloat(),
                                            (height / 5).toFloat()
                                        ),
                                        size = Size(50f, 50f),
                                    )
                                }
                            }
                            if (state.step == 2 || state.step == 3) {
                                rotate(
                                    degrees = 45f,
                                    pivot = Offset(
                                        width.toFloat() / 2,
                                        -25f
                                    )
                                ) {
                                    drawRect(
                                        color = Surface,
                                        topLeft = Offset(
                                            width.toFloat() / 2,
                                            -25f
                                        ),
                                        size = Size(50f, 50f),
                                    )
                                }

                            }
                            if (state.step == 4) {
                                rotate(
                                    degrees = 45f,
                                    pivot = Offset(
                                        width.toFloat() - rect.width / 2,
                                        (height).toFloat() - 48f
                                    )
                                )
                                {
                                    drawRect(
                                        color = Surface,
                                        topLeft = Offset(
                                            width.toFloat() - rect.width / 2,
                                            (height).toFloat() - 48f
                                        ),
                                        size = Size(50f, 50f),
                                    )
                                }
                            }

                        }
                        .clip(RoundedCornerShape(16.dp))
                        .background(Surface)
                        .padding(16.dp)
                    ,
                    horizontalAlignment = Alignment.CenterHorizontally

                ) {
                    Text(
                        stringResource(R.string.step, state.step, state.totalSteps),
                        style = MaterialTheme.typography.bodyLarge,
                        color = TextSecondary
                        )
                    Spacer(Modifier.height(8.dp))
                    Text(text=when(state.step) {
                        1-> stringResource(R.string.use_search_to_quickly_find_your_tasks)
                        2-> stringResource(R.string.filter_your_tasks_by_status)
                        3-> stringResource(R.string.your_tasks_will_appear_here)
                        4-> stringResource(R.string.tap_here_to_create_new_task)
                        else->"" }
                        ,
                        style = MaterialTheme.typography.labelLarge
                        )
                    Spacer(Modifier.height(8.dp))
                    Box(
                        modifier=Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(if (state.step < state.totalSteps) Surface else Primary)
                            .border(
                                2.dp, shape = RoundedCornerShape(16.dp),
                                color = Outline
                            )
                            .clickable {
                                onAction(GuidedScreenAction.OnNextButton)
                            }

                        ,
                        contentAlignment = Alignment.Center
                    ){
                        Text(if(state.step < state.totalSteps) stringResource(R.string.next) else stringResource(
                            R.string.finish
                        ),modifier=Modifier
                            .padding(12.dp)
                            .fillMaxWidth(),
                            textAlign = TextAlign.Center,
                            color = if(state.step < state.totalSteps) Primary else OnPrimary
                            )
                    }
                }
            }
        }
    }
    if(showBottomSheet&&state.step==0){
        ModalBottomSheet(onDismissRequest = {

        },
            sheetGesturesEnabled=false,
            dragHandle = {}
            ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    stringResource(R.string.take_a_quick_tour),
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary
                )
                Text(
                    stringResource(R.string.learn_how_to_manage_your_tasks_in_just_a_few_steps),
                    style = MaterialTheme.typography.bodyLarge,
                    color = TextSecondary,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(16.dp))
                Row{
                    Box(
                        modifier=Modifier
                            .border(
                                2.dp, shape = RoundedCornerShape(16.dp),
                                color = Outline
                            )
                            .weight(1f)
                            .clickable {
                                onAction(GuidedScreenAction.OnSkipTour)
                            }
                        ,
                        contentAlignment = Alignment.Center
                    ){
                        Text(stringResource(R.string.skip),modifier=Modifier.padding(16.dp))
                    }
                    Spacer(Modifier.width(8.dp))
                    Box(
                        modifier=Modifier
                            .clip(CircleShape.copy(CornerSize(16.dp)))
                            .background(Primary)
                            .weight(1f)
                            .clickable {
                                onAction(GuidedScreenAction.OnStartTour)
                            },
                        contentAlignment = Alignment.Center

                    ){
                        Text(
                            stringResource(R.string.start_tour),modifier=Modifier.padding(16.dp),
                            color = OnPrimary
                            )
                    }
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }

}
@Preview(showSystemUi = true)
@Composable
private fun Preview() {
    GuidedFeatureTourTheme {
        GuidedScreenScreen(
            state = GuidedScreenState(),
            showBottomSheet = false,
            onAction = {},
            modifier = Modifier.padding(
                top = 50.dp
            )
        )
    }
}