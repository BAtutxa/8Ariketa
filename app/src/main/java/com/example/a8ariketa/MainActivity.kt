package com.example.a8ariketa

import android.annotation.*
import android.content.*
import android.os.*
import androidx.activity.*
import androidx.activity.compose.*
import androidx.annotation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.*
import androidx.compose.ui.layout.*
import androidx.compose.ui.tooling.preview.*
import com.example.a8ariketa.ui.theme.AppTheme
import kotlin.collections.*
import com.google.gson.*
import com.google.gson.reflect.*
import androidx.compose.ui.platform.*
import androidx.compose.ui.res.*
import androidx.compose.ui.text.font.*
import androidx.compose.ui.unit.*
import com.example.a8ariketa.data.Txakurra
import com.example.a8ariketa.data.DatuakIrakurri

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

@Composable
fun TxakurrakAPP(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val txakurZerrenda = remember { DatuakIrakurri().datuakKargatu(context) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(txakurZerrenda) { txakurra ->
            TxakurraItem(txakurra = txakurra)
        }
    }
}

@SuppressLint("DiscouragedApi")
@Composable
fun TxakurraItem(
    txakurra: Txakurra
){
    val context = LocalContext.current
    val imageResId = remember(txakurra.irudia) {
        val id = context.resources.getIdentifier(
            txakurra.irudia.substringBeforeLast("."),
            "drawable",
            context.packageName
        )
        if (id != 0) id else R.drawable.ic_launcher_foreground
    }

    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = MaterialTheme.shapes.medium
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth().padding(5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TxakurraIcon(txakurraIcon = imageResId)
            Spacer(modifier = Modifier.width(10.dp))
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
   @DrawableRes txakurraIcon: Int
) {
    Image(
        painterResource(id = txakurraIcon),
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .size(64.dp)
            .clip(MaterialTheme.shapes.small)
    )
}

@Composable
fun TxakurraInformazioa(
    izena: String,
    adina: Int,
    deskribapena: String,
    modifier: Modifier = Modifier
) {
    Column(modifier=modifier){
        // Txakurraren izena displaymedium styloa aplikatuko zaio
        Text(
            text = izena,
            style = MaterialTheme.typography.displayMedium
        )
        // Eta beste informazioari bodyLarge
        Text(
            text = "$adina urte",
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            text = deskribapena,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
fun TxakurraIkonoa(
    onClick:() -> Unit,
    modifier:Modifier = Modifier
){
    IconButton(onClick = onClick, modifier = modifier){
        
    }
}


@Preview(showBackground = true)
@Composable
fun TxakurraPreview() {
    AppTheme {
        TxakurrakAPP()
    }
}