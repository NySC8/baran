package ir.baran.redesign

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = Prefs(this)
        setContent { BaranApp(prefs) }
    }
}

private class NavTab(val label: String, val icon: ImageVector)

private val tabs = listOf(
    NavTab("خانه", Icons.Filled.Home),
    NavTab("حساب‌ها", Icons.AutoMirrored.Filled.List),
    NavTab("کارت‌ها", Icons.Filled.AccountBox),
    NavTab("تسهیلات", Icons.Filled.DateRange),
    NavTab("تنظیمات", Icons.Filled.Settings),
)

@Composable
fun BaranApp(prefs: Prefs) {
    var themeId by remember { mutableStateOf(prefs.theme) }
    var scale by remember { mutableStateOf(prefs.scale) }
    val palette = Palettes.firstOrNull { it.id == themeId } ?: Palettes[0]
    val d = LocalDensity.current
    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Rtl,
        LocalDensity provides Density(d.density, d.fontScale * scale),
    ) {
        BaranTheme(palette) {
            Root(themeId, scale, { themeId = it; prefs.theme = it }, { scale = it; prefs.scale = it })
        }
    }
}

@Composable
private fun Root(themeId: String, scale: Float, onTheme: (String) -> Unit, onScale: (Float) -> Unit) {
    var tab by remember { mutableStateOf(0) }
    var sub by remember { mutableStateOf<String?>(null) }
    BackHandler(sub != null) { sub = null }
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { TopBar(sub) { sub = null } },
        bottomBar = {
            if (sub == null) NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                tabs.forEachIndexed { i, t ->
                    NavigationBarItem(
                        selected = tab == i, onClick = { tab = i },
                        icon = { Icon(t.icon, null) }, label = { Text(t.label, maxLines = 1) },
                    )
                }
            }
        },
    ) { pad ->
        Box(Modifier.padding(pad)) {
            when (sub) {
                "transfer" -> TransferScreen()
                "bills" -> BillsScreen()
                else -> when (tab) {
                    0 -> HomeScreen { sub = it }
                    1 -> AccountsScreen()
                    2 -> CardsScreen()
                    3 -> LoansScreen()
                    else -> SettingsScreen(themeId, scale, onTheme, onScale)
                }
            }
        }
    }
}

@Composable
private fun TopBar(sub: String?, back: () -> Unit) {
    Surface(color = MaterialTheme.colorScheme.surface, shadowElevation = 2.dp) {
        Row(
            Modifier.fillMaxWidth().statusBarsPadding().height(64.dp).padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            if (sub != null) IconButton(back) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "بازگشت") }
            Image(painterResource(R.drawable.ic_logo), null, Modifier.size(44.dp))
            Text("باران", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
        }
    }
}
