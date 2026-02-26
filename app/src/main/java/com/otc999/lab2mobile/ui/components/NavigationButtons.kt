package com.otc999.lab2mobile.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.otc999.lab2mobile.R

@Composable
fun NavigationButtons(
    clickPrev: () -> Unit,
    clickNext: () -> Unit,
    prevBtnState : Boolean,
    nextBtnState : Boolean,
    modifier: Modifier
) {
    val buttonColors = ButtonColors(
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.tertiary,
        disabledContainerColor = MaterialTheme.colorScheme.surface,
        disabledContentColor = MaterialTheme.colorScheme.tertiary
    )
    Surface(
        color = Color.Transparent,
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(4.dp)
        ) {
            Button(
                onClick = clickPrev,
                modifier = Modifier,
                enabled = prevBtnState,
                colors = buttonColors,
                content = {Text(stringResource(R.string.prev_button), style = MaterialTheme.typography.labelSmall)}
            )
            Button(
                onClick = clickNext,
                modifier = Modifier,
                enabled = nextBtnState,
                colors = buttonColors,
                content = {Text(stringResource(R.string.next_button), style = MaterialTheme.typography.labelSmall)}
            )
        }
    }
}