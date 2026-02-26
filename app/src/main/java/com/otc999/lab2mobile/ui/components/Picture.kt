package com.otc999.lab2mobile.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun Picture(
    @DrawableRes picture: Int,
    description: String,
    modifier: Modifier
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RectangleShape,
        shadowElevation = 4.dp,
        modifier = modifier
    ) {
        Image(
            painter = painterResource(picture),
            contentDescription = description,
            contentScale = ContentScale.Fit,
            modifier = Modifier.padding(16.dp)
        )
    }
}