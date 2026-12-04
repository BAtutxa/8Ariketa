package com.example.a8ariketa

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a8ariketa.data.DatuakIrakurri
import com.example.a8ariketa.data.Txakurra
import com.example.a8ariketa.ui.theme.AppTheme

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

@SuppressLint("DiscouragedApi", "LocalContextResourcesRead")
@Composable
fun TxakurraItem(
    txakurra: Txakurra
){
    var expanded by remember {mutableStateOf(false)}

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
        Column(
            modifier = Modifier
                .animateContentSize(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioHighBouncy,
                        stiffness = Spring.StiffnessHigh
                    )
                )
        ){
            Row(
                modifier = Modifier
                    .fillMaxWidth().padding(5.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TxakurraIcon(txakurraIcon = imageResId)
                Spacer(modifier = Modifier.width(10.dp))
                TxakurraInformazioa(
                    izena = txakurra.izena,
                    adina = txakurra.adina
                )

                Spacer(modifier=Modifier.weight(1f))
                TxakurraIkonoa(
                    expanded = expanded,
                    onClick = {expanded != expanded}
                )
            }

            if (expanded) {
                TxakurraDeskribapena(
                    deskribapena = txakurra.deskribapena,
                    modifier = Modifier.padding(
                        start = 16.dp,
                        top = 4.dp,
                        end = 16.dp,
                        bottom = 16.dp
                    )
                )
            }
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
    modifier: Modifier = Modifier
) {
    Column(modifier=modifier){
        Text(
            text = izena,
            style = MaterialTheme.typography.displayMedium
        )
        Text(
            text = "$adina "+stringResource(R.string.def_age),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
fun TxakurraDeskribapena(
    deskribapena: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = stringResource(R.string.def_deskribapena),
            style = MaterialTheme.typography.labelSmall
        )
        Text(
            text = deskribapena,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
fun TxakurraIkonoa(
    expanded: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(onClick = onClick, modifier = modifier) {
        Icon(
            imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
            contentDescription = if (expanded) stringResource(R.string.def_showless) else stringResource(R.string.def_showmore),
            tint = MaterialTheme.colorScheme.secondary
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TxakurraPreview() {
    AppTheme {
        TxakurrakAPP()
    }
}