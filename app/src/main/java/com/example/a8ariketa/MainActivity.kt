package com.example.a8ariketa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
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
        LazyColumn(modifier = modifier.fillMaxSize()){
            items(txakurrak){txakurra -> TxakurraItem(txakurra)}
        }
}

@Composable
fun TxakurraItem(txakurra : Txakurra) {
    var handitu by remember {mutableStateOf(false)}
    Card(modifier = Modifier.fillMaxWidth().padding(dimensionResource(R.dimen.padding_card)).animateContentSize(
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioHighBouncy,//errebotea
                stiffness = Spring.StiffnessHigh //gogortasuna
            )
            ), shape = MaterialTheme.shapes.medium
    ){
        Column(){
            Row (modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.padding_card)),
                verticalAlignment = Alignment.CenterVertically){
                TxakurraIcon(txakurra.irudia)
                Spacer(modifier = Modifier.width(16.dp))
                TxakurraInformazioa(txakurra.izena, txakurra.adina, modifier = Modifier.weight(1f))
                txakurraIkonoa(handitu = handitu, onClick = {handitu = !handitu})
            }
            if(handitu){
               Text(
                   text = txakurra.deskribapena,
                   style = MaterialTheme.typography.bodyLarge,
                   modifier = Modifier.padding(5.dp)
               )

            }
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
            .size(dimensionResource(R.dimen.irudi_txikia))
            .clip(MaterialTheme.shapes.small)
    )
}

@Composable
fun TxakurraInformazioa(izena : String, adina : Int, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(text = izena, style = MaterialTheme.typography.displayMedium)
        Text(text = "$adina urte", style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun txakurraIkonoa(
    handitu:Boolean,
    onClick:() -> Unit,
    modifier:Modifier = Modifier
){
    IconButton(onClick = onClick, modifier = modifier
    ){
        Icon(
            imageVector = if (handitu) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
            contentDescription = null
        )}
}





@Preview(showBackground = true)
@Composable
fun TxakurraPreview() {
    _8AriketaTheme {
        TxakurrakAPP()
    }
}