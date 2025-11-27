package com.android.ca1

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.android.ca1.ui.theme.CA1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Prev()

        }
    }
}




@Preview(showBackground = true,name="output")
@Composable
fun Prev(){
    val context = LocalContext.current


    Column(
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()

    ) {

        Image(painter = painterResource(R.drawable.yash_profile_pic),
            contentDescription = "yash_profile",
            modifier = Modifier.size(120.dp))
        Text("Mess Food Slip")
        TextField("Yashwanth Reddy",{})
        Text("Reg No.")
        TextField("12302404",{})
        Text("Period")
        TextField("Weekly/Monthly/Yearly",{})
        Text("Amount")
        TextField("Pay fee",{})
        Button({Toast.makeText(context,"Submitted",Toast.LENGTH_SHORT).show()}) {
            Text("Submit")
        }




    }

}
