package com.example.a8ariketa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a8ariketa.datuak.Txakurra
import com.example.a8ariketa.datuak.txakurZerrenda
import com.example.a8ariketa.ui.theme._8AriketaTheme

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

@Composable
fun TxakurrakAPP(modifier: Modifier = Modifier
                 ) {
    val context = LocalContext.current
    val txakurrak = remember { txakurZerrenda().datuakKargatu(context)}
        LazyColumn(modifier = Modifier.fillMaxSize()){
            items(txakurrak){txakurra -> TxakurraItem(txakurra)}
        }
}

@Composable
fun TxakurraItem(txakurra : Txakurra) {
    Card(modifier = Modifier.padding(10.dp)){
        Row (modifier = Modifier.padding(10.dp)){
            TxakurraIcon(txakurra.irudia)
            TxakurraInformazioa(txakurra.izena, txakurra.adina, txakurra.deskribapena)
        }

    }
}

@Composable
fun TxakurraIcon(stringIrudi : String, modifier: Modifier = Modifier) {
    val irudia = when (stringIrudi){
        "argia" -> R.drawable.argia
        "beltza" -> R.drawable.beltza
        "haizea" -> R.drawable.haizea
        "izar" -> R.drawable.izar
        "lagun" -> R.drawable.lagun
        "lur" -> R.drawable.lur
        "mendia" -> R.drawable.mendia
        "sua" -> R.drawable.sua
        else -> {R.drawable.txiki}
    }
    val aukeratuta = painterResource(irudia)

    Image(
        painter = aukeratuta,
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = modifier
            .size(70.dp)
            .clip(CircleShape)
    )
}

@Composable
fun TxakurraInformazioa(izena : String, adina : Int, deskribapena : String, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(text = izena, style = MaterialTheme.typography.displayMedium)
        Text(text = "$adina urte", style = MaterialTheme.typography.bodyLarge)
        Text(text = deskribapena, style = MaterialTheme.typography.bodyLarge)
    }
}



@Preview(showBackground = true)
@Composable
fun TxakurraPreview() {
    _8AriketaTheme {
        TxakurrakAPP()
    }
}