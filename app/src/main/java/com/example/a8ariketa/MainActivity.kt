package com.example.a8ariketa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a8ariketa.data.Txakurra
import com.example.a8ariketa.data.irakurriTxakurrak
import com.example.a8ariketa.ui.theme._8AriketaTheme

// APLIKAZIOAREN JARDUERA NAGUSIA
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // PANTAILA OSOA ERABILTZEKO AUKERA GAITU
        enableEdgeToEdge()
        // APLIKAZIOAREN INTERFAZEA KARGATU
        setContent {
            _8AriketaTheme {
                TxakurrakAPP()
            }
        }
    }
}

// TXAKURREN ZERRENDA ERAKUSTEN DUEN FUNTZIO NAGUSIA
@Composable
fun TxakurrakAPP() {
    val context = LocalContext.current
    // JSON FITXATEGITIK TXAKURREN ZERRENDA KARGATU ETA MEMORIAN GORDE
    val txakurrak = remember { irakurriTxakurrak(context) }

    // PANTAILAREN EGITURA NAGUSIA (SCAFFOLD)
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TxakurrakTopAppBar()
        }
    ) { innerPadding ->

        // ZERRENDA BERTIKALA (LAZYCOLUMN)
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // TXAKUR BAKOITZARENTZAT TXARTEL BAT SORTU
            items(txakurrak) { txakurra ->
                TxakurraItem(txakurra = txakurra)
            }
        }
    }
}

// GOIKO BARRA MARRAZTEN DUEN FUNTZIOA
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TxakurrakTopAppBar(modifier: Modifier = Modifier) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = "Txakurrak",
                style = MaterialTheme.typography.displayLarge
            )
        },
        modifier = modifier
    )
}

// TXAKUR BAKOITZAREN TXARTELA (CARD) MARRAZTEN DUEN FUNTZIOA
@Composable
fun TxakurraItem(
    txakurra: Txakurra,
    modifier: Modifier = Modifier
) {
    // TXARTELA ZABALIK DAGOEN EDO EZ GORDETZEKO EGOERA
    var zabalduta by remember { mutableStateOf(false) }

    // TXARTELARI MEDIUM SHAPE ETA KOLOREA APLIKATU
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        // SPRING ANIMAZIOA (GOGORTASUN HANDIA ETA ERREBOTE HANDIA)
        Column(
            modifier = Modifier
                .animateContentSize(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioHighBouncy,
                        stiffness = Spring.StiffnessHigh
                    )
                )
                .padding(12.dp)
        ) {
            // IRUDIA, INFORMAZIOA ETA BOTOIA HORIZONTALEAN KOKATZEKO ERRENKADA (ROW)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // TXAKURRAREN ARGAZKIA ERAKUTSI
                TxakurraIcon(irudiaIzena = txakurra.irudia)

                // IRUDIAREN ETA TESTUAREN ARTEKO TARTEA
                Spacer(modifier = Modifier.width(16.dp))

                // TXAKURRAREN IZENA ETA ADINA ERAKUTSI
                TxakurraInformazioa(
                    izena = txakurra.izena,
                    adina = txakurra.adina
                )

                // BOTOIA ESKUINERA BULTZATZEKO TARTE MALGUA
                Spacer(modifier = Modifier.weight(1f))

                // TXARTELA ZABALTZEKO BOTOIA DEITU ETA ANIMAZIOA MARTXAN JARRI
                TxakurraBotoia(
                    zabalduta = zabalduta,
                    onClick = { zabalduta = !zabalduta }
                )
            }

            // IKONOA KLIKATZEAN ANIMAZIOAREKIN ERAKUSTEN DEN DESKRIBAPENA
            if (zabalduta) {
                TxakurraDeskribapena(
                    deskribapena = lortuTxakurDeskribapena(txakurra.izena),
                    modifier = Modifier.padding(
                        top = 12.dp,
                        start = 4.dp,
                        end = 4.dp,
                        bottom = 4.dp
                    )
                )
            }
        }
    }
}

// TXAKURRAREN DESKRIBAPENA ERAKUSTEN DUEN FUNTZIOA
@Composable
fun TxakurraDeskribapena(
    deskribapena: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = "Deskribapena:",
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = deskribapena,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

// TXAKURRAREN ARGAZKIAREN ARABERA EUSKARAZKO DESKRIBAPENA ITZULTZEN DUEN FUNTZIOA
fun lortuTxakurDeskribapena(izena: String): String {
    return when (izena) {
        "Beltza" -> "Harri gainean etzanda dagoen txakur zuri alaia."
        "Lur" -> "Elur-orein adarrak dituen txakur marroi maitagarria."
        "Txiki" -> "Manta gainean etzanda dagoen txakurkume iletsu lasaia."
        "Haizea" -> "Belardian jolastea gustuko duen corgi bizkorra."
        "Lagun" -> "Begirada goxoa duen txakur beltz iletsu eta leiala."
        "Sua" -> "Horma koloretsu baten aurrean eserita dagoen txakurra."
        "Izar" -> "Manta artean goxo-goxo ezkutatzen den corgi txikia."
        "Mendia" -> "Kuxin gainean lo kuluxka egiten ari den txakurra."
        "Argia" -> "Ohe txurian etzanda dagoen txakur beltz iletsua."
        else -> "Txakur jator eta maitagarria."
    }
}

// TXAKURRAREN TXARTELA ZABALTZEKO BOTOIA MARRAZTEN DUEN FUNTZIOA
@Composable
fun TxakurraBotoia(
    zabalduta: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            imageVector = if (zabalduta) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
            contentDescription = null
        )
    }
}

// TXAKURRAREN ARGAZKIA BOROBILEAN ERAKUSTEN DUEN FUNTZIOA
@Composable
fun TxakurraIcon(
    irudiaIzena: String,
    modifier: Modifier = Modifier
) {
    // UNEKO TESTUINGURUA LORTU
    val context = LocalContext.current
    // DRAWABLE KARPETATIK IRUDIAREN ID-A LORTU IZENAREN BIDEZ
    val imageResId = remember(irudiaIzena) {
        context.resources.getIdentifier(irudiaIzena, "drawable", context.packageName)
    }

    // IRUDIA EXISTITZEN BADA, PANTAILAN MARRAZTU
    if (imageResId != 0) {
        // ARGAZKIA GUZTIZ BOROBILA SMALL SHAPE ETA CROP ERABILIZ
        Image(
            painter = painterResource(id = imageResId),
            contentDescription = irudiaIzena,
            contentScale = ContentScale.Crop,
            modifier = modifier
                .size(64.dp)
                .clip(MaterialTheme.shapes.small)
        )
    }
}

// TXAKURRAREN IZENA ETA ADINA ERAKUSTEN DITUEN FUNTZIOA
@Composable
fun TxakurraInformazioa(
    izena: String,
    adina: Int,
    modifier: Modifier = Modifier
) {
    // DATUAK BERTIKALEAN KOKATZEKO ZUTABEA (COLUMN)
    Column(modifier = modifier) {
        // TXAKURRAREN IZENA
        Text(
            text = izena,
            style = MaterialTheme.typography.displayMedium
        )
        // TXAKURRAREN ADINA BODYLARGE ESTILOAREKIN
        Text(
            text = "$adina urte",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

// DESIGN PANELEAN AURREIKUSPENA IKUSTEKO FUNTZIOA
@Preview(showBackground = true)
@Composable
fun TxakurraPreview() {
    _8AriketaTheme {
        TxakurrakAPP()
    }
}