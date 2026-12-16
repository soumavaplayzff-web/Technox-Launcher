package net.kdt.pojavlaunch.aerix.ui.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.FragmentActivity
import net.kdt.pojavlaunch.aerix.bridge.PojavAccountBridge
import net.kdt.pojavlaunch.aerix.social.SocialBackend
import net.kdt.pojavlaunch.aerix.ui.AerixNav
import net.kdt.pojavlaunch.aerix.ui.LauncherSection

private val TechnoxGold = Color(0xFFFFC107)
private val TechnoxGoldLight = Color(0xFFFFE082)
private val TechnoxObsidian = Color(0xFF0E0D0A)
private val TechnoxGoldBorder = Color(0x88FFD54F)

@Composable
fun AerixAccountSetupScreen(activity: FragmentActivity, onBack: () -> Unit) {
    LaunchedEffect(Unit) {
        PojavAccountBridge.ensureLoaded()
        SocialBackend.attach(activity)
    }
    if (SocialBackend.signedIn) {
        ProfileCosmeticsPage(activity, setupFlow = true, onBack = onBack)
        return
    }
    Box(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp), contentAlignment = Alignment.Center) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = TechnoxObsidian.copy(alpha = 0.92f),
            border = BorderStroke(1.5.dp, TechnoxGoldBorder),
            modifier = Modifier.fillMaxWidth().widthIn(max = 520.dp)
        ) {
            Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text("Technox Social", color = TechnoxGold, fontWeight = FontWeight.ExtraBold, fontSize = 23.sp)
                Text("Sign in or create a Technox account with Google. Then choose your Minecraft name, skin and cape.", color = TechnoxGoldLight.copy(alpha = 0.85f), fontSize = 13.sp)
                Button(
                    onClick = {
                        if (!SocialBackend.beginGoogleSignIn(activity, true))
                            Toast.makeText(activity, "Could not open Google sign-in", Toast.LENGTH_LONG).show()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = TechnoxGold, contentColor = Color(0xFF1A1400)),
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Continue with Google", fontWeight = FontWeight.Bold) }
                OutlinedButton(
                    onClick = { AerixNav.navigate(LauncherSection.SOCIALS) },
                    border = BorderStroke(1.dp, TechnoxGold),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = TechnoxGoldLight),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Use email instead")
                }
                Text("Your Technox account works on servers configured for Technox authentication. Microsoft-only servers require a Microsoft account; skins depend on the server and game version.", color = Color(0xFFB8A982), fontSize = 11.sp)
                OutlinedButton(
                    onClick = onBack,
                    border = BorderStroke(1.dp, TechnoxGoldBorder),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = TechnoxGoldLight)
                ) { Text("Back") }
            }
        }
    }
}
