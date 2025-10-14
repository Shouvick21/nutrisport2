package com.nutriSport2.ui.component

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.logging.app.Log
import com.nutrisport.app.shared.FontSize
import com.nutrisport.app.shared.TextPrimary
import com.nutrisport.app.shared.TextSecondary
import com.nutrisport.app.shared_resorce.BebasNueeFont
import com.nutrisport2.domain.DrawerItems
import com.shared.app.domain.model.Customer

@Composable
fun CustomDrawer(
    customer: Customer,
    onProfileClick: () -> Unit,
    onContactUsClick: () -> Unit,
    onSignOutClick: () -> Unit,
    onAdminPanelClick: () -> Unit,
    locationBtnEnable : Boolean
) {

    Column(
        modifier = Modifier
            .fillMaxHeight()
            .fillMaxWidth(0.6f)
            .padding(horizontal = 12.dp),
    ) {
        Spacer(modifier = Modifier.height(50.dp))
        Text(
            modifier = Modifier.fillMaxWidth(),
            text = "NUTRISPORT",
            textAlign = TextAlign.Center,
            color = TextSecondary,
            fontFamily = BebasNueeFont(),
            fontSize = FontSize.EXTRA_LARGE
        )
        Text(
            modifier = Modifier.fillMaxWidth(),
            text = "Healthy Lifestyle",
            textAlign = TextAlign.Center,
            color = TextPrimary,
            fontSize = FontSize.REGULAR
        )
        Spacer(modifier = Modifier.height(50.dp))
        DrawerItems.entries.take(5).forEach { drawerItems ->
            if(drawerItems.title.toString() == "Location" && !locationBtnEnable){
                Log.d("tag","if block executed -> ${drawerItems.title.toString()}")
            }
             else{
                Log.d("tag","else block executed -> ${drawerItems.title.toString()}")

                DrawerItemCard(
                    drawerItem = drawerItems,
                    onClick = {
                        when(drawerItems){
                            DrawerItems.Profile -> onProfileClick()
                            DrawerItems.Contacts -> onContactUsClick()
                            DrawerItems.SignOut -> onSignOutClick()
                            else -> {}
                        }
                    }
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
        Spacer(modifier = Modifier.weight(1f))
        AnimatedContent(
            targetState = customer
        ){customer ->
            if(customer.isAdmin){
                DrawerItemCard(
                    drawerItem = DrawerItems.Admin,
                    onClick = onAdminPanelClick
                )
            }
            Spacer(modifier = Modifier.height(24.dp))

        }

    }


}