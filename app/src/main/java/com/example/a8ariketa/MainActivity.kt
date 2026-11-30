package com.example.a8ariketa

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a8ariketa.ui.theme._8AriketaTheme
import org.json.JSONArray

data class Txakurra(
    val irudia: String,
    val izena: String,
    val adina: Int,
    val deskribapena: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _8AriketaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TxakurrakAPP(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

private fun kargatuTxakurrak(context: Context): List<Txakurra> {
    val jsonString = context.assets.open("txakurrak.json").bufferedReader().use { it.readText() }
    val jsonArray = JSONArray(jsonString)
    val txakurrak = mutableListOf<Txakurra>()
    for (i in 0 until jsonArray.length()) {
        val obj = jsonArray.getJSONObject(i)
        txakurrak.add(
            Txakurra(
                irudia = obj.getString("irudia"),
                izena = obj.getString("izena"),
                adina = obj.getInt("adina"),
                deskribapena = obj.getString("deskribapena")
            )
        )
    }
    return txakurrak
}

@DrawableRes
private fun lortuIrudia(context: Context, irudia: String): Int {
    return when (irudia) {
        "beltza" -> R.drawable.beltza
        "lur" -> R.drawable.lur
        "txiki" -> R.drawable.txiki
        "haizea" -> R.drawable.haizea
        "lagun" -> R.drawable.lagun
        "sua" -> R.drawable.sua
        "izar" -> R.drawable.izar
        "mendia" -> R.drawable.mendia
        "argia" -> R.drawable.argia
        else -> context.resources.getIdentifier(irudia, "drawable", context.packageName)
            .takeIf { it != 0 } ?: R.drawable.beltza
    }
}

@Composable
fun TxakurrakAPP(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val isPreview = LocalInspectionMode.current
    val txakurrak = remember(isPreview) {
        if (isPreview) {
            listOf(
                Txakurra("beltza", "Beltza", 2, "Oso txakur jolastia da eta parkean korrika egitea maite du."),
                Txakurra("lur", "Lur", 16, "Txakur lasaia eta jakintsua, eguzkitan lo egitea gustuko duena."),
                Txakurra("txiki", "Txiki", 2, "Energia handikoa, beti baloiaren atzetik ibiltzen da.")
            )
        } else {
            kargatuTxakurrak(context)
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(txakurrak) { txakurra ->
            TxakurraItem(txakurra = txakurra)
        }
    }
}

@Composable
fun TxakurraItem(
    txakurra: Txakurra,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TxakurraIcon(
                irudia = txakurra.irudia,
                izena = txakurra.izena
            )
            TxakurraInformazioa(
                izena = txakurra.izena,
                adina = txakurra.adina,
                deskribapena = txakurra.deskribapena
            )
        }
    }
}

@Composable
fun TxakurraIcon(
    irudia: String,
    izena: String,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val irudiaResId = lortuIrudia(context, irudia)
    Image(
        painter = painterResource(id = irudiaResId),
        contentDescription = izena,
        modifier = modifier
            .size(64.dp)
            .padding(8.dp)
    )
}

@Composable
fun TxakurraInformazioa(
    izena: String,
    adina: Int,
    deskribapena: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(start = 8.dp)) {
        Text(text = izena)
        Text(text = "$adina urte")
    }
}

@Preview(showBackground = true)
@Composable
fun TxakurraPreview() {
    _8AriketaTheme {
        TxakurrakAPP()
    }
}
