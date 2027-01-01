package com.aleixof.multipapp.features.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aleixof.multipapp.R
import com.aleixof.multipapp.ui.theme.BackgroundApp
import com.aleixof.multipapp.ui.theme.BackgroundComponent
import com.aleixof.multipapp.ui.theme.SecondaryText
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(onBackSelected: () -> Unit) {

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope ()
    val settingsDataStore = remember { SettingsDataStore(context) }

    val notificationsEnabled by settingsDataStore.notificationsEnabled.collectAsState(true)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Ajustes") },
                navigationIcon = {
                    IconButton(onClick = { onBackSelected() }) {
                        Icon(painter = painterResource(R.drawable.ic_back), contentDescription = "")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BackgroundApp,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text(
                "CUENTA",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium, color = SecondaryText
            )
            Spacer(Modifier.height(12.dp))
            //Profile Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = BackgroundComponent)
            ){
                TextField(value = "ALEIX", onValueChange = {})
            }
            Spacer(Modifier.height(32.dp))

            //Preference User
            Text(
                "PREFERENCIAS",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium, color = SecondaryText
            )
            Spacer(Modifier.height(12.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = BackgroundComponent)
            ){
                Column(){
                    Switch(notificationsEnabled, onCheckedChange = {
                        coroutineScope.launch {
                            settingsDataStore.setNotificationsEnabled(it)
                        }
                    })
                    Switch(false, onCheckedChange = {})
                    Switch(true, onCheckedChange = {})
                }
            }

            Spacer(Modifier.height(32.dp))

            Button({}) { Text("RESTABLECER AJUSTES") }
        }

    }
}