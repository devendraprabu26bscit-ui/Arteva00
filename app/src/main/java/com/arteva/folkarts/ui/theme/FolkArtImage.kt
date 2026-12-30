package com.arteva.folkarts.ui.theme

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import coil.compose.AsyncImage
import coil.request.ImageRequest

/**
 * Loads a real folk art photograph via Coil with crossfade and a local vector drawable
 * as placeholder, error, and offline fallback.
 */
@Composable
fun FolkArtImage(
    imageUrl: String,
    @DrawableRes fallbackRes: Int,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
) {
    val fallbackPainter = painterResource(id = fallbackRes)
    val context = LocalContext.current

    AsyncImage(
        model = ImageRequest.Builder(context)
            .data(imageUrl)
            .addHeader("User-Agent", "ARTEVA-Android/1.0 (https://github.com/devendraprabu26bscit-ui/Arteva00)")
            .crossfade(true)
            .build(),
        contentDescription = contentDescription,
        placeholder = fallbackPainter,
        error = fallbackPainter,
        fallback = fallbackPainter,
        contentScale = contentScale,
        modifier = modifier
    )
}
