package com.nutrisport.app.shared_resorce

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import nutrisport2.shared_resorce.generated.resources.Res
import nutrisport2.shared_resorce.generated.resources.bebas_neue_regular
import nutrisport2.shared_resorce.generated.resources.roboto_condensed_medium
import org.jetbrains.compose.resources.Font

@Composable
fun BebasNueeFont(): FontFamily {
    return FontFamily(
        Font(Res.font.bebas_neue_regular)
    )
}

@Composable
fun robotoCondensed(): FontFamily {
    return FontFamily(
        Font(Res.font.roboto_condensed_medium)
    )
}