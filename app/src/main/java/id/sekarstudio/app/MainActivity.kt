package id.sekarstudio.app

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Collections
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Photo
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

private val Navy = Color(0xFF080D19)
private val Panel = Color(0xFF101A2B)
private val Panel2 = Color(0xFF14243A)
private val Blue = Color(0xFF5BA8FF)
private val Cyan = Color(0xFF6DE0E5)
private val Soft = Color(0xFF91A2BC)
private val White = Color(0xFFEDF4FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(8, 13, 25)
        window.navigationBarColor = android.graphics.Color.rgb(8, 13, 25)
        window.decorView.systemUiVisibility = 0
        setContent { SekarApp() }
    }
}

private enum class StudioTab(val title: String) {
    PHOTO("Photo Studio"), VIDEO("Video Studio"), CHARACTER("Character Lab"), GALLERY("My Gallery"), COMPANION("Sekar 3D")
}

@Composable
private fun SekarApp() {
    var tab by remember { mutableStateOf(StudioTab.PHOTO) }
    var selectedUri by remember { mutableStateOf<Uri?>(null) }
    var prompt by remember { mutableStateOf("") }
    var strength by remember { mutableFloatStateOf(0.65f) }
    var notice by remember { mutableStateOf("Mesin AI lokal belum dipasang. Ini adalah fondasi aplikasi native.") }
    val context = LocalContext.current
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        selectedUri = uri
        if (uri != null) notice = "Gambar berhasil dipilih dari perangkat."
    }
    val bitmap by produceState<Bitmap?>(initialValue = null, selectedUri) {
        value = selectedUri?.let { uri ->
            withContext(Dispatchers.IO) {
                runCatching { context.contentResolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it) } }.getOrNull()
            }
        }
    }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Navy, surface = Panel, primary = Blue, secondary = Cyan,
        onBackground = White, onSurface = White, onPrimary = Navy
    )) {
        Scaffold(containerColor = Navy, bottomBar = {
            NavigationBar(containerColor = Panel, contentColor = White) {
                StudioTab.entries.forEach { item ->
                    val icon = when (item) {
                        StudioTab.PHOTO -> Icons.Default.Photo
                        StudioTab.VIDEO -> Icons.Default.Movie
                        StudioTab.CHARACTER -> Icons.Default.Person
                        StudioTab.GALLERY -> Icons.Default.Collections
                        StudioTab.COMPANION -> Icons.Default.Person
                    }
                    NavigationBarItem(
                        selected = tab == item, onClick = { tab = item },
                        icon = { Icon(icon, contentDescription = item.title) },
                        label = { Text(item.title.substringBefore(' '), fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Blue, selectedTextColor = Blue,
                            indicatorColor = Panel2, unselectedIconColor = Soft, unselectedTextColor = Soft
                        )
                    )
                }
            }
        }) { padding ->
            Column(
                Modifier.fillMaxSize().padding(padding).background(Navy)
                    .padding(horizontal = 18.dp, vertical = 16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Surface(shape = RoundedCornerShape(13.dp), color = Panel2,
                        border = androidx.compose.foundation.BorderStroke(1.dp, Blue.copy(alpha = .5f))) {
                        Box(Modifier.size(42.dp), contentAlignment = Alignment.Center) {
                            Text("∞", color = Cyan, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("SEKAR STUDIO", color = White, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                        Text("CREATIVE WORKSPACE", color = Soft, fontSize = 9.sp, letterSpacing = 1.5.sp)
                    }
                    IconButton(onClick = { notice = "Pengaturan perangkat dan model akan ditambahkan pada tahap berikutnya." }) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings", tint = Soft)
                    }
                }
                Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                    Text("YOUR CREATIVE SPACE", color = Blue, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                    Text(
                        when (tab) {
                            StudioTab.PHOTO -> "Bring your ideas to life."
                            StudioTab.VIDEO -> "Give images a sense of motion."
                            StudioTab.CHARACTER -> "Build a consistent character."
                            StudioTab.GALLERY -> "Your creative work, in one place."
                            StudioTab.COMPANION -> "Meet your virtual companion."
                        },
                        color = White, fontSize = 27.sp, fontWeight = FontWeight.Bold, lineHeight = 32.sp
                    )
                    Text("Ruang kerja kreatif yang dirancang untuk berjalan langsung di perangkat.", color = Soft, fontSize = 13.sp)
                }
                Card(
                    colors = CardDefaults.cardColors(containerColor = Panel),
                    shape = RoundedCornerShape(18.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF23334C))
                ) {
                    Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(tab.title, color = White, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                            Text("NATIVE APP · 0.1", color = Soft, fontSize = 10.sp)
                        }
                        if (tab == StudioTab.PHOTO || tab == StudioTab.VIDEO || tab == StudioTab.CHARACTER) {
                            Box(
                                Modifier.fillMaxWidth().height(220.dp).background(Navy, RoundedCornerShape(14.dp))
                                    .border(1.dp, Color(0xFF38516F), RoundedCornerShape(14.dp))
                                    .clickable { picker.launch("image/*") },
                                contentAlignment = Alignment.Center
                            ) {
                                if (bitmap != null) {
                                    Image(bitmap!!.asImageBitmap(), contentDescription = "Selected image",
                                        modifier = Modifier.fillMaxSize().padding(8.dp), contentScale = ContentScale.Fit)
                                } else {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Text("＋", color = Blue, fontSize = 32.sp)
                                        Text(
                                            when (tab) {
                                                StudioTab.VIDEO -> "Pilih gambar untuk dianimasikan"
                                                StudioTab.CHARACTER -> "Tambahkan referensi karakter"
                                                else -> "Mulai dari sebuah gambar"
                                            }, color = White, fontWeight = FontWeight.SemiBold
                                        )
                                        Text("Ketuk untuk memilih foto dari perangkat", color = Soft, fontSize = 11.sp)
                                    }
                                }
                            }
                            OutlinedTextField(
                                value = prompt, onValueChange = { prompt = it }, modifier = Modifier.fillMaxWidth(),
                                label = { Text("Prompt / deskripsi") },
                                placeholder = { Text("Ceritakan visual yang ingin dibuat...") },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = Blue, unfocusedBorderColor = Color(0xFF2B405B),
                                    focusedLabelColor = Blue, cursorColor = Blue
                                )
                            )
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("Strength", color = Soft, fontSize = 12.sp, modifier = Modifier.weight(1f))
                                Text("${(strength * 100).toInt()}%", color = White, fontSize = 12.sp)
                            }
                            Slider(value = strength, onValueChange = { strength = it },
                                colors = SliderDefaults.colors(thumbColor = Blue, activeTrackColor = Blue))
                            Button(
                                onClick = {
                                    notice = if (selectedUri == null) "Pilih gambar terlebih dahulu."
                                    else "Input siap. Generator AI belum terintegrasi; belum ada proses generasi yang dijalankan."
                                },
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(containerColor = Blue, contentColor = Navy),
                                shape = RoundedCornerShape(11.dp)
                            ) { Text(if (tab == StudioTab.VIDEO) "Prepare video project" else "Prepare image project", fontWeight = FontWeight.Bold) }
                        } else if (tab == StudioTab.COMPANION) {
                            SekarCompanionScreen()
                        } else {
                            Text("Galeri akan menampilkan hasil yang disimpan secara lokal setelah mesin generasi terintegrasi.", color = Soft, fontSize = 13.sp)
                        }
                        Text(notice, color = Soft, fontSize = 11.sp)
                    }
                }
                Text("LOCAL-FIRST FOUNDATION  •  MODEL ENGINE COMING NEXT", color = Soft, fontSize = 9.sp, letterSpacing = 1.sp)
            }
        }
    }
}
