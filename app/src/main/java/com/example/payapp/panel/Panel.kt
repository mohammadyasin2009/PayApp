package com.example.payapp.panel


import android.annotation.SuppressLint
import android.app.Activity
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.times
import androidx.navigation.NavController
import com.example.payapp.R
import com.example.payapp.navigation.Routes
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.roundToInt
// ایراد اندازه پنل برای اینکه اسکرول میشه ولی بیشتر از حد یعنی اندازه پنل از ارتقاع زیاده الکی انگار 0.2f
@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
fun Panel(navController: NavController , toppageViewmodel: TopPage_ViewModel) {
    val context = LocalContext.current
    val senoghte = toppageViewmodel.panel
    val configuration = LocalConfiguration.current
    val maxwidth = configuration.screenWidthDp.dp
    val maxheight = configuration.screenHeightDp.dp
    //screen size
    val phone_tablet_width = maxheight < maxwidth
    val leftpadding = if(!phone_tablet_width) 0.2f * maxwidth else 0.60f * maxwidth
    val halfpanel = if(!phone_tablet_width) {2f} else {8f}
    //Screen Size
    val panelWidthFraction = 1f
    val screenWidthPx = with(LocalDensity.current){ maxwidth.toPx() }
    val panelWidthPx = screenWidthPx * panelWidthFraction
    //Box Size
    val closedOffset = screenWidthPx
    val openOffset = screenWidthPx - panelWidthPx
    val drawerOffset = remember { mutableStateOf(closedOffset) }
    //Dragging
    var isDragging by remember { mutableStateOf(false) }
    val animatedOffset by animateFloatAsState(targetValue = drawerOffset.value, animationSpec = if(isDragging){ tween(durationMillis = 0) }
    else{ tween(durationMillis = 400, easing = FastOutSlowInEasing)
    })

    LaunchedEffect(senoghte) {
        drawerOffset.value = if (senoghte) openOffset else closedOffset
    }
    Box(
        modifier = Modifier.fillMaxHeight().padding(start = leftpadding).width(with(LocalDensity.current){ panelWidthPx.toDp() }).offset { IntOffset(animatedOffset.roundToInt(), 0) }
            .draggable(orientation = Orientation.Horizontal, state = rememberDraggableState { delta -> drawerOffset.value = (drawerOffset.value + delta).coerceIn(openOffset, closedOffset) },
                onDragStopped = {
                    isDragging = false
                    drawerOffset.value = if (drawerOffset.value < (closedOffset + openOffset)/halfpanel) openOffset else closedOffset
                    toppageViewmodel.panel = drawerOffset.value == openOffset
                }, onDragStarted = {
                    isDragging = true
                }
            ).background(Color.Black.copy(alpha = 0.8f)),contentAlignment = Alignment.BottomEnd)
    {
        Box(
            modifier = Modifier.fillMaxSize()
                .background(Color(0xFF1C1C1C)).verticalScroll(rememberScrollState()).clickable(onClick = {}, indication = null, interactionSource = remember { MutableInteractionSource() })
        ) {
            Column {
                Row(modifier = Modifier.fillMaxWidth().padding(end = 10.dp, top = 30.dp), horizontalArrangement = Arrangement.End) {
                    Image(painter = painterResource(id = R.drawable.oplogo), contentDescription = null, modifier = Modifier.size(100.dp))
                }
                Row(
                    modifier = Modifier.fillMaxWidth().padding(end = 25.dp, top = 10.dp, bottom = 10.dp), horizontalArrangement = Arrangement.End
                ) {
                    Text("آسان پرداخت", style = MaterialTheme.typography.headlineLarge, color = Color.White, fontWeight = FontWeight.W900)
                }
                Divider(
                    modifier = Modifier.fillMaxWidth().fillMaxHeight(0.003f), color = Color.White
                )
                PanelItems(
                    text = "زبان",
                    onclick = {
                        toppageViewmodel.Panel()
                    },
                    icon = Icons.Default.Language
                )
                PanelItems(
                    text = "صفحه اصلی",
                    onclick = {
                        toppageViewmodel.Panel()
                    },
                    icon = Icons.Default.Home
                )
                PanelItems(
                    text = "جست و جو",
                    onclick = {
                        toppageViewmodel.Panel()
                        navigationBar(navController = navController, routes = Routes.HomeScreen)
                    },
                    icon = Icons.Default.Search
                )
                PanelItems(
                    text = "تنظیمات",
                    onclick = {
                        toppageViewmodel.Panel()
                    },
                    icon = Icons.Default.Settings
                )
                PanelItems(
                    text = "موضوعات مورد علاقه",
                    onclick = {
                        toppageViewmodel.Panel()
                    },
                    icon = Icons.Default.Favorite
                )
                PanelItems(
                    text = "امتیاز به برنامه",
                    onclick = {
                        toppageViewmodel.Panel()
                    },
                    icon = Icons.Default.Star
                )
                PanelItems(
                    text = "درباره ما",
                    onclick = {
                        toppageViewmodel.Panel()
                    },
                    icon = Icons.Default.Info
                )
                PanelItems(
                    text = "خروج",
                    onclick = { (context as? Activity)?.finishAffinity() },
                    icon = Icons.Default.ExitToApp
                )
            }
        }
    }
}

@Composable
fun PanelItems(text: String , onclick:() -> Unit , icon: ImageVector){
    Row(horizontalArrangement = Arrangement.End,modifier = Modifier.fillMaxWidth().padding(end = 15.dp, top = 20.dp)
        .clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = ripple(color = Color.White)
        ) {
            onclick()
        }
    ) {
        Text(
            text = text, style = MaterialTheme.typography.headlineSmall, color = Color.White, fontWeight = FontWeight.W800, modifier = Modifier.padding(end = 15.dp)
        )
        Icon(
            imageVector = icon, contentDescription = null, modifier = Modifier.size(38.dp), tint = Color.White
        )
    }
}

fun navigationBar(navController: NavController , routes: String){
    CoroutineScope(Dispatchers.Main).launch{ delay(30)
        navController.navigate(routes)
    }
}