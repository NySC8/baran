@file:OptIn(ExperimentalMaterial3Api::class)

package ir.baran.redesign

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
private fun Page(content: @Composable ColumnScope.() -> Unit) = Column(
    Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp), content = content,
)

private class Item(val id: String, val label: String, val icon: ImageVector)

private val homeItems = listOf(
    Item("transfer", "انتقال پول", Icons.AutoMirrored.Filled.Send),
    Item("bills", "پرداخت قبوض", Icons.Filled.Email),
    Item("internet", "بسته اینترنت", Icons.Filled.Info),
    Item("charge", "خرید شارژ", Icons.Filled.Phone),
    Item("statement", "صورت‌حساب", Icons.AutoMirrored.Filled.List),
    Item("cheque", "خدمات چک", Icons.Filled.Create),
)

@Composable
fun HomeScreen(go: (String) -> Unit) {
    val c = MaterialTheme.colorScheme
    val toast = rememberToast()
    var show by remember { mutableStateOf(false) }
    Page {
        Text("سلام، کاربر نمونه", style = MaterialTheme.typography.headlineMedium)
        Column(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp))
                .background(Brush.linearGradient(listOf(c.primary, c.primary.copy(alpha = 0.78f))))
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text("موجودی حساب", color = c.onPrimary, style = MaterialTheme.typography.bodyMedium)
            Text(if (show) "۱۲٬۵۰۰٬۰۰۰ ریال" else "••••••••", color = c.onPrimary, style = MaterialTheme.typography.headlineMedium)
            TextButton({ show = !show }) {
                Text(if (show) "پنهان کردن موجودی" else "نمایش موجودی", color = c.onPrimary, style = MaterialTheme.typography.labelLarge)
            }
        }
        homeItems.chunked(2).forEach { row ->
            Row2 {
                row.forEach { i ->
                    Tile(i.icon, i.label, Modifier.weight(1f)) {
                        if (i.id == "transfer" || i.id == "bills") go(i.id) else toast("در نسخه نمایشی فعال نیست")
                    }
                }
            }
        }
    }
}

@Composable
fun AccountsScreen() {
    val toast = rememberToast()
    Page {
        Text("حساب‌ها", style = MaterialTheme.typography.titleLarge)
        listOf("سپرده کوتاه‌مدت عادی" to "۱۲۳۴۵۶۷۸۹۰", "سپرده قرض‌الحسنه جاری" to "۰۹۸۷۶۵۴۳۲۱").forEach { (kind, no) ->
            Panel {
                Text(kind, style = MaterialTheme.typography.titleMedium)
                Text("شماره حساب: $no", color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("وضعیت: باز", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.titleSmall)
                Row2 {
                    BigButton("صورت‌حساب", Modifier.weight(1f), outlined = true) { toast("نمایشی") }
                    BigButton("دریافت شبا", Modifier.weight(1f), outlined = true) { toast("نمایشی") }
                }
            }
        }
    }
}

@Composable
fun CardsScreen() {
    val c = MaterialTheme.colorScheme
    val toast = rememberToast()
    Page {
        Text("کارت‌ها", style = MaterialTheme.typography.titleLarge)
        Column(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp))
                .background(Brush.linearGradient(listOf(c.primary, c.primary.copy(alpha = 0.7f))))
                .padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Text("بانک کشاورزی", color = c.onPrimary, style = MaterialTheme.typography.titleMedium)
            Text("۶۰۳۷ - ۹۹•• - •••• - ۱۲۳۴", color = c.onPrimary, style = MaterialTheme.typography.titleLarge)
            Text("کاربر نمونه", color = c.onPrimary, style = MaterialTheme.typography.bodyLarge)
        }
        Row2 {
            Tile(Icons.Filled.Lock, "رمز پویا", Modifier.weight(1f)) { toast("نمایشی") }
            Tile(Icons.AutoMirrored.Filled.Send, "کارت به کارت", Modifier.weight(1f)) { toast("نمایشی") }
        }
        Row2 {
            Tile(Icons.Filled.Settings, "مدیریت کارت", Modifier.weight(1f)) { toast("نمایشی") }
            Tile(Icons.Filled.Check, "فعال‌سازی کارت", Modifier.weight(1f)) { toast("نمایشی") }
        }
    }
}

@Composable
fun LoansScreen() {
    val toast = rememberToast()
    Page {
        Text("تسهیلات", style = MaterialTheme.typography.titleLarge)
        Panel {
            Text("تسهیلات فعالی برای نمایش وجود ندارد.", style = MaterialTheme.typography.bodyLarge)
        }
        BigButton("درخواست تسهیلات") { toast("نمایشی") }
        BigButton("پرداخت قسط", outlined = true) { toast("نمایشی") }
        BigButton("جدول اقساط", outlined = true) { toast("نمایشی") }
    }
}

@Composable
fun TransferScreen() {
    val toast = rememberToast()
    var src by remember { mutableStateOf("") }
    var dst by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf(false) }
    val num = KeyboardOptions(keyboardType = KeyboardType.Number)
    Page {
        Text("انتقال پول", style = MaterialTheme.typography.titleLarge)
        Text("انتقال وجه حسابی، کارت به کارت، پل، پایا و ساتنا", color = MaterialTheme.colorScheme.onSurfaceVariant)
        OutlinedTextField(src, { src = it }, Modifier.fillMaxWidth(), label = { Text("مبدا (شماره کارت یا حساب)") }, keyboardOptions = num, singleLine = true)
        OutlinedTextField(dst, { dst = it }, Modifier.fillMaxWidth(), label = { Text("مقصد (کارت، حساب یا شبا)") }, singleLine = true)
        OutlinedTextField(amount, { amount = it }, Modifier.fillMaxWidth(), label = { Text("مبلغ (ریال)") }, keyboardOptions = num, singleLine = true)
        BigButton("ادامه") { if (src.isBlank() || dst.isBlank() || amount.isBlank()) toast("همه فیلدها را پر کنید") else confirm = true }
    }
    if (confirm) AlertDialog(
        onDismissRequest = { confirm = false },
        title = { Text("تأیید انتقال") },
        text = { Text("مبلغ ${amount.fa()} ریال به مقصد ${dst.fa()} منتقل شود؟\n(نسخه نمایشی؛ تراکنشی انجام نمی‌شود)") },
        confirmButton = { TextButton({ confirm = false; toast("نمایشی: انجام نشد") }) { Text("تأیید") } },
        dismissButton = { TextButton({ confirm = false }) { Text("انصراف") } },
    )
}

@Composable
fun BillsScreen() {
    val toast = rememberToast()
    Page {
        Text("پرداخت قبوض", style = MaterialTheme.typography.titleLarge)
        listOf(
            Triple("تلفن همراه", "با شماره همراه", Icons.Filled.Phone),
            Triple("تلفن ثابت", "با شماره و کدشهر", Icons.Filled.Call),
            Triple("برق", "با شناسه قبض", Icons.Filled.Star),
            Triple("گاز", "با شماره اشتراک", Icons.Filled.Home),
        ).forEach { (t, s, ic) ->
            Surface(
                onClick = { toast("نمایشی") }, shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface, border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            ) {
                Row(Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.spacedBy(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(ic, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(32.dp))
                    Column { Text(t, style = MaterialTheme.typography.titleMedium); Text(s, color = MaterialTheme.colorScheme.onSurfaceVariant) }
                }
            }
        }
    }
}

@Composable
fun SettingsScreen(themeId: String, scale: Float, onTheme: (String) -> Unit, onScale: (Float) -> Unit) {
    Page {
        Text("تنظیمات", style = MaterialTheme.typography.titleLarge)
        Panel {
            Text("پوسته (تم)", style = MaterialTheme.typography.titleMedium)
            Palettes.forEach { p ->
                Row(Modifier.fillMaxWidth().clickable { onTheme(p.id) }.heightIn(min = 52.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    RadioButton(themeId == p.id, { onTheme(p.id) })
                    Box(Modifier.size(24.dp).clip(CircleShape).background(p.primary))
                    Box(Modifier.size(24.dp).clip(CircleShape).background(p.accent))
                    Text(p.name, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
        Panel {
            Text("اندازه متن", style = MaterialTheme.typography.titleMedium)
            listOf("عادی" to 1f, "بزرگ" to 1.15f, "خیلی بزرگ" to 1.3f).forEach { (n, v) ->
                Row(Modifier.fillMaxWidth().clickable { onScale(v) }.heightIn(min = 52.dp), verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(scale == v, { onScale(v) })
                    Text(n, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
        Panel {
            Text("درباره", style = MaterialTheme.typography.titleMedium)
            Text("طراحی مجدد رابط کاربری باران؛ نسخه نمایشی با داده‌های ساختگی. وابسته به بانک کشاورزی نیست.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
