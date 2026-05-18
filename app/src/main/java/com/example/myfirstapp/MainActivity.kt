package com.example.myfirstapp

import android.graphics.fonts.FontStyle
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.myfirstapp.ui.theme.MyfirstAppTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.res.painterResource
import androidx.compose.material3.Button
import androidx.compose.ui.Alignment
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.clickable

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Card
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CardDefaults
import kotlin.collections.emptyList
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.PlaceholderVerticalAlign
import kotlinx.serialization.Contextual
import androidx.compose.runtime.MutableState
import androidx.compose.material3.Slider
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import org.intellij.lang.annotations.JdkConstants


class CollageCellData(
    val img : MutableState<Int?> = mutableStateOf(null)
)


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyfirstAppTheme {
                EditorScreen()


            }
        }
    }
}
enum class Layouts{
    NONE,
    TWO_IMAGE,
    THREE_IMAGE,
    FOUR_IMAGE
}
val availableimages = listOf(
    R.drawable.image5,
    R.drawable.image2,
    R.drawable.image3,
    R.drawable.image4,
    R.drawable.image6,
    R.drawable.image7,
    R.drawable.image8
)

@Composable
fun EditorScreen(){
    var selected by remember{mutableStateOf(Layouts.NONE)}
    var radius by remember{mutableStateOf(20f)}
    var spacing by remember{mutableStateOf(8f)}
    val collageCells = remember{mutableStateListOf(
        CollageCellData(),
        CollageCellData(),
        CollageCellData(),
        CollageCellData(),
        )}
    val availableimages = listOf(
        R.drawable.image5,
        R.drawable.image2,
        R.drawable.image3,
        R.drawable.image4,
        R.drawable.image6,
        R.drawable.image7,
        R.drawable.image8
    )
    var selectedCell by remember{mutableStateOf<Int?>(null)}
    Column(
        modifier= Modifier
            .fillMaxSize()
            .background(
                brush= Brush.horizontalGradient(listOf(
                    Color(0xffE7D7FF),
                    Color(0xffD9C2FF),
                    Color(0xFFFFD6EC)
                ))
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ){
        Text(
            text="WELCOME TO COLLAGE EDITOR !",
            color=Color(0xFF1F1A4D),
            fontWeight = FontWeight.Bold
        )
        Spacer(
            modifier=Modifier.size(50.dp)
        )

        Text(
            text="CHOOSE COLLAGE LAYOUT",
            color=Color(0xFF1F1A4D),
            fontWeight = FontWeight.Bold
      )
        Spacer(
            modifier=Modifier.size(50.dp)
        )
        Card(
            modifier=Modifier.size(160.dp,160.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Color.White)
                .padding(2.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White,
                contentColor =  Color.White

            ),
            onClick = {selected=Layouts.TWO_IMAGE}
        ){
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painterResource(R.drawable.img),
                    contentDescription = null,
                    contentScale = ContentScale.Crop

                )

            }
        }
        Spacer(
            modifier=Modifier.size(9.dp)
        )
        Card(
            modifier=Modifier.size(160.dp,160.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Color.White)
                .padding(2.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White,
                contentColor =  Color.White
            ),
            onClick = {selected=Layouts.THREE_IMAGE
            }
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painterResource(R.drawable.img2),
                    contentDescription = null,
                    contentScale = ContentScale.Crop

                )

            }
        }
        Spacer(
            modifier=Modifier.size(9.dp)
        )
        Card(
            modifier=Modifier.size(160.dp,160.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Color.White)
                .padding(2.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color.White,
                contentColor =  Color.White
            ),
            onClick = {selected=Layouts.FOUR_IMAGE

            }
        ){
            Box(
                modifier = Modifier.fillMaxSize()
                    .clip(RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painterResource(R.drawable.img3),
                    contentDescription = null,
                    contentScale = ContentScale.Crop

                )

            }
        }
    }
    if(selected!=Layouts.NONE){
        Column(
            modifier=Modifier
                .fillMaxSize()
                .background(Color(0XFFE7D7FF))
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(350.dp)
                    .background(color = Color.White)

            ) {
                when (selected) {
                    Layouts.FOUR_IMAGE -> {
                        FourImage(collageCells, OnCellClicked = { index -> selectedCell = index },spacing,radius)
                    }

                    Layouts.THREE_IMAGE -> {
                        ThreeImage(collageCells, OnCellClicked = { index -> selectedCell = index },spacing,radius)

                    }

                    Layouts.TWO_IMAGE -> {
                        TwoImage(collageCells, OnCellClicked = { index -> selectedCell = index},spacing,radius)

                    }

                    Layouts.NONE -> {}
                }
            }
            if (selectedCell != null) {
                ImageSelector(
                    images = availableimages,
                    onImageSelected = { imageClicked: Int ->
                        collageCells[selectedCell!!].img.value = imageClicked
                        selectedCell = null

                    }
                )

            }
            Slider(
                value = spacing,
                onValueChange = { spacing = it },
                steps= 30,
                valueRange = 0f..30f
            )
            Box(
                modifier = Modifier
                    .size(width = 199.dp,height=20.dp)
                    .background(Color.White)
                    .clip(RoundedCornerShape(20.dp))


            ){
                Text(
                    text = "Spacing = $spacing",
                    color = Color.Black
                )
            }
            Slider(
                value = radius,
                onValueChange = { radius= it },
                steps= 50,
                valueRange = 0f..50f
            )
            Box(
                modifier = Modifier
                    .size(width = 199.dp,height=20.dp)
                    .background(Color.White)
                    .clip(RoundedCornerShape(20.dp))


            ){
                Text(
                    text = "Radius = $radius     ",
                    color = Color.Black
                )
            }
        }

    }






}
@Composable
fun ImageSelector(images:List<Int>, onImageSelected:(Int)->Unit)
{
    Column(
        modifier=Modifier.background(Color(0xffE7D7FF))
    ) {
        Box(
            modifier=Modifier.background(Color.White)
        ){
            Text(text = "Select an Image ",
                color=Color(0xFF1F1A4D))
        }
        Spacer(
            modifier=Modifier.size(10.dp)
        )



        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(15.dp)

        ) {
            items(images) { imageRes: Int ->
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(RoundedCornerShape(8.dp)),

                    ) {
                    Image(
                        painterResource(imageRes),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.clickable(onClick = {
                            onImageSelected(imageRes)
                        })
                    )
                }
            }
        }
    }
}






@Composable
fun ImageCell(image:Int){
    var scale by remember{mutableFloatStateOf(1f)}
    var offset by remember{mutableStateOf(Offset.Zero)}
    var rotate by remember{mutableFloatStateOf(0f)}
    val curState = rememberTransformableState { zoomChange, panChange, rotationChange ->
        scale *= zoomChange
        offset += panChange
        rotate += rotationChange
    }

        Image(

            painterResource(image),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.graphicsLayer(
                scaleX = scale,
                scaleY = scale,
                translationX = offset.x,
                translationY = offset.y,
                rotationZ = rotate
            )
                .transformable(curState)
                .fillMaxSize()
        )



   }
@Composable
fun TwoImage(cells: List<CollageCellData>, OnCellClicked:(Int)->Unit,spacing:Float,rad:Float){

    Row(
        modifier=Modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.spacedBy(space=spacing.dp),
        verticalAlignment = Alignment.CenterVertically,

    ){

        Box(
            modifier = Modifier.weight(1f)
                .clip(RoundedCornerShape(rad.dp))
        ){
            if(cells[0].img.value!=null){
                ImageCell(cells[0].img.value!!)
            }
            else{
                Box(
                    modifier=Modifier
                        .fillMaxSize()
                        .background(Color(0xFFD9C2FF))
                        .clickable(onClick ={OnCellClicked(0)} ),
                    contentAlignment = Alignment.Center
                ){
                    Text(text="Tap to Add")
                }

            }

        }
        Box(
            modifier = Modifier.weight(1f)
                .clip(RoundedCornerShape(rad.dp))
        ){
            if(cells[1].img.value!=null) {
                ImageCell(cells[1].img.value!!)
            }
            else{
                Box(
                    modifier=Modifier
                        .fillMaxSize()
                        .background(Color(0xFFD9C2FF))
                        .clickable(onClick ={OnCellClicked(1)}),
                    contentAlignment = Alignment.Center
                ){
                    Text(text="Tap to Add")
                }

           }


        }
    }
}
@Composable
fun FourImage(cells: List<CollageCellData>,OnCellClicked:(Int)->Unit,spacing:Float,rad:Float){
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(spacing.dp)
    )
    {
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(spacing.dp)

        ){
            Box(
                modifier = Modifier.weight(1f)
                    .clip(RoundedCornerShape(rad.dp))
            ){
                if(cells[0].img.value!=null) {
                    ImageCell(cells[0].img.value!!)
                }
                else {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0xFFD9C2FF))
                            .clickable(onClick = { OnCellClicked(0) }),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "Tap to Add")
                    }
                }
            }
            Box(
                modifier = Modifier.weight(1f)
                    .clip(RoundedCornerShape(rad.dp))
            ){
                if(cells[1].img.value!=null) {
                    ImageCell(cells[1].img.value!!)
                }
                else {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0xFFD9C2FF))
                            .clickable(onClick = { OnCellClicked(1) }),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "Tap to Add")
                    }
                }
            }


        }
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(spacing.dp)

        ){
            Box(
                modifier = Modifier.weight(1f)
                    .clip(RoundedCornerShape(rad.dp))
            ){
                if(cells[2].img.value!=null) {
                    ImageCell(cells[2].img.value!!)
                }
                else {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0xFFD9C2FF))
                            .clickable(onClick = { OnCellClicked(2) }),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "Tap to Add")
                    }
                }
            }
            Box(
                modifier = Modifier.weight(1f)
                    .clip(RoundedCornerShape(rad.dp))
            ){
                if(cells[3].img.value!=null) {
                    ImageCell(cells[3].img.value!!)
                }
                else {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0xFFD9C2FF))
                            .clickable(onClick = { OnCellClicked(3) }),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "Tap to Add")
                    }
                }
            }
        }
    }
}

@Composable
fun ThreeImage(cells: List<CollageCellData>, OnCellClicked:(Int)->Unit,spacing:Float,rad:Float){
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(spacing.dp)
    )
    {
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(spacing.dp)

        ){
            Box(
                modifier = Modifier.weight(1f)
                    .clip(RoundedCornerShape(rad.dp))
            ){
                if(cells[0].img.value!=null) {
                    ImageCell(cells[0].img.value!!)
                }
                else {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0xFFD9C2FF))
                            .clickable(onClick = { OnCellClicked(0) }),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "Tap to Add")
                    }
                }
            }
            Box(
                modifier = Modifier.weight(1f)
                    .clip(RoundedCornerShape(rad.dp))
            ){
                if(cells[1].img.value!=null) {
                    ImageCell(cells[1].img.value!!)
                }
                else {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0xFFD9C2FF))
                            .clickable(onClick = { OnCellClicked(1) }),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "Tap to Add")
                    }
                }
            }
        }
        Row(
            modifier = Modifier.weight(1f)

        ) {
            Box(
                modifier = Modifier.weight(1f)
                    .clip(RoundedCornerShape(rad.dp))
            ){
                if(cells[2].img.value!=null) {
                    ImageCell(cells[2].img.value!!)
                }
                else {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0xFFD9C2FF))
                            .clickable(onClick = { OnCellClicked(2) }),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "Tap to Add")
                    }
                }
            }

        }
    }


}






