package com.otc999.lab2mobile.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.otc999.lab2mobile.R
import com.otc999.lab2mobile.ui.theme.Lab2MobileTheme

@Composable
fun GalleryScreen() {
    val artworks = listOf(
        ArtWork(R.drawable.picture1, R.string.artwork1_label, R.string.artwork1_author),
        ArtWork(R.drawable.picture2, R.string.artwork2_label, R.string.artwork2_author),
        ArtWork(R.drawable.picture3, R.string.artwork3_label, R.string.artwork3_author),
    )
    val modifier = Modifier
        .padding(8.dp)

    val size = artworks.size
    var currentId by rememberSaveable { mutableIntStateOf(0) }
    val currentDesc = "${stringResource(artworks[currentId].label)} - ${stringResource(artworks[currentId].author)}"
    var prevBtnState = currentId > 0
    var nextBtnState = currentId < size - 1
    val onClickPrev = { currentId-- }
    val onClickNext = { currentId++ }

    Background()

    when (LocalConfiguration.current.orientation) {
        Configuration.ORIENTATION_PORTRAIT -> {
            PortraitLayout(artworks, currentDesc, currentId, {onClickPrev()}, {onClickNext()}, prevBtnState, nextBtnState)
        }
        else -> {
            LandscapeLayout(artworks, currentDesc, currentId, {onClickPrev()}, {onClickNext()}, prevBtnState, nextBtnState)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GalleryScreenPreview() {
    Lab2MobileTheme(dynamicColor = false) {
        GalleryScreen()
    }
}

data class ArtWork (val picture: Int, val label: Int, val author: Int)