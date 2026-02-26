package com.otc999.lab2mobile.ui.components

import android.accessibilityservice.GestureDescription
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LandscapeLayout(
    artworks: List<ArtWork>,
    description: String,
    currentId: Int,
    onClickPrev: () -> Unit,
    onClickNext: () -> Unit,
    prevBtnState: Boolean,
    nextBtnState: Boolean,
    modifier: Modifier = Modifier
) {
    val contentModifier = Modifier
        .width(300.dp)
        .padding(top = 8.dp)
    Column (
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .safeDrawingPadding(),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Picture(
            picture = artworks[currentId].picture,
            description = description,
            modifier = contentModifier.weight(3f)
        )
        MainInfo(
            label = artworks[currentId].label,
            author = artworks[currentId].author,
            modifier = contentModifier.weight(1f))
        NavigationButtons(
            clickPrev = { onClickPrev() },
            clickNext = { onClickNext() },
            prevBtnState = prevBtnState,
            nextBtnState = nextBtnState,
            modifier = contentModifier.weight(1f)
        )
    }
}