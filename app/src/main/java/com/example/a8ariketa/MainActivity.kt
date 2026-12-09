
package com.example.a8ariketa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a8ariketa.ui.theme.AppTheme
import org.json.JSONArray

// Txakurraren datuak gordetzeko klasea
data class Txakurra(
    val izena: String,
    val adina: Int,
    val deskribapena: String
)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TxakurrakAPP(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

// JSON fitxategia irakurtzeko funtzioa
fun TxakurrakKargatu(context: android.content.Context): List<Txakurra> {
    return runCatching {
        val json = context.assets.open("txakurrak.json")
            .bufferedReader()
            .use { it.readText() }

        val jsonArray = JSONArray(json)

        buildList {
            for (i in 0 until jsonArray.length()) {
                val objektua = jsonArray.getJSONObject(i)

                add(
                    Txakurra(
                        izena = objektua.optString("izena", "Izenik gabe"),
                        adina = objektua.optInt("adina", 0),
                        deskribapena = objektua.optString("deskribapena", "")
                    )
                )
            }
        }
    }.getOrElse { emptyList() }
}

// Txakurren zerrenda erakusten du
@Composable
fun TxakurrakAPP(modifier: Modifier = Modifier) {

    val context = LocalContext.current

    val txakurrak = remember {
        TxakurrakKargatu(context)
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            txakurrak,
            key = { "${it.izena}_${it.adina}" }
        ) { txakurra ->
            TxakurraItem(txakurra)
        }
    }
}

// Txakur bakoitzaren txartela erakusten du
@Composable
fun TxakurraItem(txakurra: Txakurra) {

    // Deskribapena erakutsi edo ezkutatzeko egoera
    var zabalik by remember {
        mutableStateOf(false)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioHighBouncy,
                    stiffness = Spring.StiffnessHigh
                )
            ),
        shape = MaterialTheme.shapes.medium
    ) {

        Column(
            modifier = Modifier.padding(12.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                // Txakurraren argazkia
                TxakurraIcon(txakurra)

                Spacer(modifier = Modifier.width(12.dp))

                // Txakurraren izena eta adina
                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = txakurra.izena,
                        style = MaterialTheme.typography.displayMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = "${txakurra.adina} urte",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

                // ExpandMore eta ExpandLess ikonoak
                if (txakurra.deskribapena.isNotBlank()) {

                    IconButton(
                        onClick = {
                            zabalik = !zabalik
                        }
                    ) {

                        Icon(
                            imageVector = if (zabalik) {
                                Icons.Filled.ExpandLess
                            } else {
                                Icons.Filled.ExpandMore
                            },
                            contentDescription = if (zabalik) {
                                "Deskribapena ezkutatu"
                            } else {
                                "Deskribapena erakutsi"
                            }
                        )
                    }
                }
            }

            // Deskribapenaren animazioa
            AnimatedVisibility(
                visible = zabalik,
                enter = expandVertically(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioHighBouncy,
                        stiffness = Spring.StiffnessHigh
                    )
                ) + fadeIn(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioHighBouncy,
                        stiffness = Spring.StiffnessHigh
                    )
                ),
                exit = shrinkVertically(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioHighBouncy,
                        stiffness = Spring.StiffnessHigh
                    )
                ) + fadeOut()
            ) {

                Text(
                    text = txakurra.deskribapena,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp)
                )
            }
        }
    }
}

// Txakurraren argazkia erakusten du
@Composable
fun TxakurraIcon(txakurra: Txakurra) {

    val context = LocalContext.current

    val irudiId = remember(txakurra.izena) {

        val baliabideIzena = txakurra.izena
            .lowercase()
            .replace(" ", "_")

        context.resources.getIdentifier(
            baliabideIzena,
            "drawable",
            context.packageName
        )
    }

    if (irudiId != 0) {

        Image(
            painter = painterResource(id = irudiId),
            contentDescription = txakurra.izena,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
        )
    }
}

// Diseinuaren aurrebista erakusten du
@Preview(showBackground = true)
@Composable
fun TxakurraPreview() {

    AppTheme {
        TxakurraItem(
            Txakurra(
                izena = "Beltza",
                adina = 2,
                deskribapena = "Oso txakur jolastia da."
            )
        )
    }
}
