package com.example.imgcoroutines

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.example.imgcoroutines.ui.theme.ImgCoroutinesTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ImgCoroutinesTheme {
                ImagesGrid()
            }
        }
    }
}

@Composable
fun ImagesGrid() {
    val images = mapOf<String, String>(
        "https://lh3.googleusercontent.com/p/AF1QipMW-K24JSp770xP-2uETqys_S8Urzkgcgt8cLOk=s680-w680-h510-rw" to "1",
        "https://lh3.googleusercontent.com/p/AF1QipMbyTzvK1XAYXFyfV6IiFIz63Vo7PaAU_Cz_OLY=s680-w680-h510-rw" to "2",
        "https://lh3.googleusercontent.com/gps-cs-s/AG0ilSwQ3OFbtonZuWC8GOoi3K9sktnK5LkPme6Xx5URvNnCY63koCP6TToW1t7_ZtYokRKTw7wbFvd3WkV58AI70ujV-4RS3PCNwGQKOjtaQbdKuhUuxB7neRkgeM8l8cSDe_GJYZdC--ymaC0Y=s680-w680-h510-rw" to "3",
        "https://lh3.googleusercontent.com/p/AF1QipOP89IzL5mjdIb4Dqjdj_vwlHP6fewDlApVRLko=s680-w680-h510-rw" to "4",
        "https://lh3.googleusercontent.com/gps-cs-s/AG0ilSyaStHdIao9QtcwCxz3cpA9UNKJyLniLKOWHCLm8C-g5dsoJnwBkWithYniCSzAPEh7072hhPam3CY13pKaO3xLTKVDQI2O1veoo3rk6PM5-91BmE8ZAdLpPmEfRkVpITkl0LVBCoEr6R4=s680-w680-h510-rw" to "5",
        "https://lh3.googleusercontent.com/p/AF1QipPxy9A60W6vqnsPZ75pG8Fb52TaKhxL4uZzueKO=s680-w680-h510-rw" to "6",
        "https://lh3.googleusercontent.com/p/AF1QipMSGGCLNIFKb_qo75YCYue0qKUZQ1xSgwFXwP3P=s680-w680-h510-rw" to "7",
        "https://lh3.googleusercontent.com/p/AF1QipOjgFxVtTf1jcBMTqL3I5p-cpH1x0yFMlmkLwzd=s680-w680-h510-rw" to "8",
        "https://lh3.googleusercontent.com/p/AF1QipOijxZjy9oqyREgwu-ty4Z0X0iUEeVZLLpMO2lP=s680-w680-h510-rw" to "9",
        "https://lh3.googleusercontent.com/p/AF1QipPj4ezAb6CfOr9Ol5aR6ZC3jcSvRphCY49lYDn3=s680-w680-h510-rw" to "10",
        "https://lh3.googleusercontent.com/p/AF1QipNFWM9C9ktEq49YuHBzj2bEQLFoYszrZOTFeJwo=s680-w680-h510-rw" to "11",
        "https://lh3.googleusercontent.com/gps-cs-s/AG0ilSypqGmnIpak0rrPcz11mbQAO0OCGB706dOqLYzKG8dRXnXtKZrCHDAiImtxsinCwlFPOBkQNCmx0LmBGJq-hAfhwhSQBdsyedujMyFLkeHZSPHclditBB9mI-Y3vXEZ__LPcOBI_q7iqwBW=s680-w680-h510-rw" to "12",
        "https://lh3.googleusercontent.com/p/AF1QipOaQYNmGCv43Tr9X75_tjN7E1qUQBMfWflhWaOR=s680-w680-h510-rw" to "13",
        "https://lh3.googleusercontent.com/gps-cs-s/AG0ilSxqRVoZ5Z0PGyiYdbvkk-BhU93nSgtAFS6BlcK3M17W8sOJIrwI1sIDhm7611ggb0ldsodtu5KwZPxlHTiB8T3WXrccAWycW9BzEdggruIeSZB-cdbJjJ0rnlRbR-DkKg35kaKZzEnGfa3v=s680-w680-h510-rw" to "11",
//        "https://ichef.bbci.co.uk/images/ic/512xn/p0mpktt9.jpg.webp" to "Maritime lion",
//        "https://ichef.bbci.co.uk/images/ic/512xn/p0mpkv18.jpg.webp" to "Ghost town hyena",
//        "https://ichef.bbci.co.uk/images/ic/512xn/p0mpkv5n.jpg.webp" to "Amazonian 'great thieves'",
//        "https://ichef.bbci.co.uk/images/ic/512xn/p0mpkv5z.jpg.webp" to "Polar bears in pink",
//        "https://ichef.bbci.co.uk/images/ic/512xn/p0mpkvlc.jpg.webp" to "Mountaintop cat",
//        "https://ichef.bbci.co.uk/images/ic/512xn/p0mpkvxm.jpg.webp" to "What a catch!",
//        "https://ichef.bbci.co.uk/images/ic/512xn/p0mpkvnr.jpg.webp" to "High-kicking gorilla",
//        "https://ichef.bbci.co.uk/images/ic/512xn/p0mpkvsp.jpg.webp" to "Underwater 'aurora'",
//        "https://ichef.bbci.co.uk/images/ic/512xn/p0mpkvlp.jpg.webp" to "Ocean engineer",
//        "https://ichef.bbci.co.uk/images/ic/512xn/p0mpkvyd.jpg.webp" to "Gobbleguts",
//        "https://ichef.bbci.co.uk/images/ic/512xn/p0mpkw08.jpg.webp" to "Mad Hatterpillar",
//        "https://ichef.bbci.co.uk/images/ic/512xn/p0mpkw1f.jpg.webp" to "Spider lights",
//        "https://ichef.bbci.co.uk/images/ic/512xn/p0mpkw2l.jpg.webp" to "Glowing pitcher"
    )

    Scaffold(modifier = Modifier.fillMaxSize()) { paddingValues ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            content = {
                items(images.entries.toList()) { item ->
                    ImageCard(imageUrl = item.key, title = item.value)
                }
            }
        )
    }
}

@Composable
fun ImageCard(imageUrl: String, title: String) {
    val state = produceState<ImageLoadState>(initialValue = ImageLoadState.Loading, key1 = imageUrl) {
        val bitmap = withContext(Dispatchers.IO) { downloadBitmap(imageUrl) }
        value = if (bitmap != null) ImageLoadState.Success(bitmap.asImageBitmap()) else ImageLoadState.Error
    }

    Card(
        modifier = Modifier
            .padding(6.dp)
            .fillMaxWidth()
            .height(120.dp),
        shape = RoundedCornerShape(10.dp)
    ) {
        when (val st = state.value) {
            is ImageLoadState.Loading -> Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            is ImageLoadState.Error -> Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "Error", color = Color.Red)
            }
            is ImageLoadState.Success -> {
                Column(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Image(
                        bitmap = st.bitmap,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    )
                    Text(
                        text = title,
                        modifier = Modifier.padding(6.dp)
                    )
                }
            }
        }
    }
}

fun downloadBitmap(imgUrl: String): Bitmap? {
    var connection: HttpURLConnection? = null
    try {
        connection = URL(imgUrl).openConnection() as HttpURLConnection
        connection.connect()
        if (connection.responseCode != HttpURLConnection.HTTP_OK) return null
        connection.inputStream.use { inputStream ->
            return BitmapFactory.decodeStream(inputStream)
        }
    } catch (e: IOException) {
        Log.e("Img", "Exception: $e")
        return null
    } finally {
        connection?.disconnect()
        Log.i("Img", "Connection disconnected")
    }
}

sealed interface ImageLoadState {
    object Loading : ImageLoadState
    data class Success(val bitmap: ImageBitmap) : ImageLoadState
    object Error : ImageLoadState
}