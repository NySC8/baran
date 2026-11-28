@file:OptIn(ExperimentalMaterial3Api::class)

package ir.baran.redesign

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

fun String.fa() = map { if (it in '0'..'9') '۰' + (it - '0') else it }.joinToString("")

@Composable
fun rememberToast(): (String) -> Unit {
    val c = LocalContext.current
    return { m -> Toast.makeText(c, m, Toast.LENGTH_SHORT).show() }
}

@Composable
private fun edge() = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)

@Composable
fun Panel(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Surface(
        modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface, border = edge(),
    ) { Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp), content = content) }
}

@Composable
fun Tile(icon: ImageVector, label: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    val c = MaterialTheme.colorScheme
    Surface(
        onClick = onClick, modifier = modifier.heightIn(min = 120.dp),
        shape = RoundedCornerShape(20.dp), color = c.surface, border = edge(),
    ) {
        Column(Modifier.padding(12.dp), Arrangement.Center, Alignment.CenterHorizontally) {
            Box(Modifier.size(56.dp).clip(CircleShape).background(c.primary.copy(alpha = 0.12f)), Alignment.Center) {
                Icon(icon, null, tint = c.primary, modifier = Modifier.size(30.dp))
            }
            Spacer(Modifier.height(8.dp))
            Text(label, style = MaterialTheme.typography.titleSmall, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun BigButton(text: String, modifier: Modifier = Modifier, outlined: Boolean = false, onClick: () -> Unit) {
    val m = modifier.fillMaxWidth().height(56.dp)
    val shape = RoundedCornerShape(16.dp)
    if (outlined) OutlinedButton(onClick, m, shape = shape) { Text(text, style = MaterialTheme.typography.labelLarge) }
    else Button(onClick, m, shape = shape) { Text(text, style = MaterialTheme.typography.labelLarge) }
}

@Composable
fun Row2(content: @Composable RowScope.() -> Unit) =
    Row(Modifier.fillMaxWidth(), Arrangement.spacedBy(12.dp), content = content)
