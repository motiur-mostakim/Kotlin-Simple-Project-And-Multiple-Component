package com.example.component_project

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DividerExample(modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp,),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Motiur-Mostakim")
        HorizontalDivider(thickness = 2.dp)
        Text("This is Motiur-Mostakim")
        Spacer(modifier = modifier.height(200.dp))
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = modifier.fillMaxWidth()
//                .height(IntrinsicSize.Min)
        ) {
            Text("Motiur-Mostakim")
            VerticalDivider(thickness = 2.dp, modifier = Modifier.height(10.dp).padding(horizontal = 16.dp))
            Text("This is Motiur-Mostakim")
        }
    }
}