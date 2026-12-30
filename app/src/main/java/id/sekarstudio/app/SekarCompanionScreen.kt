package id.sekarstudio.app

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val CompanionNavy = Color(0xFF080D19)
private val CompanionPanel = Color(0xFF14243A)
private val CompanionBlue = Color(0xFF5BA8FF)
private val CompanionSoft = Color(0xFF91A2BC)

@Composable
fun SekarCompanionScreen() {
    var emotion by remember { mutableStateOf("Senang") }
    var outfit by remember { mutableStateOf("Pearl Blue") }
    var reaction by remember { mutableStateOf("Hai, Kaisar! Senang bisa menemanimu.") }
    var message by remember { mutableStateOf("") }
    var sentMessage by remember { mutableStateOf("") }
    val scale by animateFloatAsState(if (emotion == "Terkejut") 1.06f else 1f, label = "avatarScale")
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("SEKAR · VIRTUAL COMPANION", color = CompanionBlue, fontSize = 10.sp, letterSpacing = 1.5.sp, fontWeight = FontWeight.Bold)
        Box(
            Modifier.fillMaxWidth().height(310.dp)
                .background(Brush.verticalGradient(listOf(Color(0xFF1A3554), Color(0xFF0B1424))), RoundedCornerShape(18.dp))
                .border(1.dp, Color(0xFF38516F), RoundedCornerShape(18.dp)),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.scale(scale)) {
                Box(Modifier.size(142.dp).background(Color(0xFF101A2B), CircleShape)
                    .border(2.dp, CompanionBlue.copy(alpha = .8f), CircleShape), contentAlignment = Alignment.Center) {
                    Text("👩🏻", fontSize = 94.sp)
                }
                Text("Sekar", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text("$emotion · $outfit", color = CompanionSoft, fontSize = 12.sp)
            }
            Column(Modifier.align(Alignment.BottomCenter).padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(reaction, color = Color.White, fontSize = 12.sp)
                Text("Avatar 3D model slot · sedang disiapkan", color = CompanionSoft, fontSize = 9.sp)
            }
        }
        Text("TOUCH INTERACTION", color = CompanionBlue, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            listOf("Kepala", "Tangan", "Bahu").forEach { part ->
                OutlinedButton(onClick = {
                    reaction = when (part) {
                        "Kepala" -> "Hehe, rambut Sekar geli kalau dielus!"
                        "Tangan" -> "Sekar menyambut sentuhan tanganmu."
                        else -> "Sekar menoleh dan tersenyum."
                    }
                    emotion = "Malu"
                }, modifier = Modifier.weight(1f), contentPadding = PaddingValues(horizontal = 4.dp)) {
                    Text(part, fontSize = 11.sp)
                }
            }
        }
        Text("EMOTION", color = CompanionBlue, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
            listOf("Senang", "Malu", "Sedih", "Kaget").forEach { mood ->
                FilterChip(selected = emotion == mood, onClick = {
                    emotion = mood
                    reaction = when (mood) {
                        "Senang" -> "Sekar tersenyum hangat."
                        "Malu" -> "Sekar tersipu malu."
                        "Sedih" -> "Sekar terlihat sedikit murung."
                        else -> "Eh? Sekar terkejut!"
                    }
                }, label = { Text(mood, fontSize = 10.sp) })
            }
        }
        Text("WARDROBE", color = CompanionBlue, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Pearl Blue", "Lavender", "Casual").forEach { style ->
                FilterChip(selected = outfit == style, onClick = {
                    outfit = style
                    reaction = "Outfit $style dipilih. Preview pakaian 3D akan mengikuti setelah model wardrobe tersedia."
                }, label = { Text(style, fontSize = 10.sp) })
            }
        }
        Text("CHAT WITH SEKAR", color = CompanionBlue, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
        OutlinedTextField(value = message, onValueChange = { message = it }, modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Tulis pesan untuk Sekar...") }, singleLine = true)
        Button(onClick = {
            if (message.isNotBlank()) {
                sentMessage = message
                reaction = "Pesanmu: $sentMessage"
                message = ""
            }
        }, modifier = Modifier.fillMaxWidth()) { Text("Kirim pesan") }
        Text("Tahap prototipe: kontrol ekspresi, reaksi sentuh, pilihan outfit, dan UI chat sudah disiapkan. Model 3D rigged, suara, dan koneksi AI belum terpasang.", color = CompanionSoft, fontSize = 10.sp)
    }
}
