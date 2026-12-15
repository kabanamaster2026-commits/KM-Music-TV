package com.mochyy.mochymusic.ui.tv

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
internal fun TvMochyScreen(profile: com.mochyy.mochymusic.link.tv.TvProfile) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("KM Music by Neves", style = TvText.PageTitle)
    }
}
