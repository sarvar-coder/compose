package com.bss.banking

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bss.banking.ui.theme.BlueEnd
import com.bss.banking.ui.theme.BlueStart
import com.bss.banking.ui.theme.GreenEnd
import com.bss.banking.ui.theme.GreenStart
import com.bss.banking.ui.theme.OrangeEnd
import com.bss.banking.ui.theme.OrangeStart
import com.bss.banking.ui.theme.PurpleEnd
import com.bss.banking.ui.theme.PurpleStart

data class Card(
    val cardType: String,
    val cardNumber: String,
    val balance: Double,
    val color: Brush,
    val cardName: String
)

val cardItems = listOf(
    Card(
        cardType = "MasterCard",
        cardNumber = "6772 3452 7445 3673",
        balance = 345.23,
        color = getGradient(PurpleStart, PurpleEnd),
        cardName = "Business"
    ),
    Card(
        cardType = "Visa",
        cardNumber = "2344 789w 0932 2002",
        balance = 8983.23,
        color = getGradient(GreenStart, GreenEnd),
        cardName = "Trip"
    ),
    Card(
        cardType = "Uzcard",
        cardNumber = "8600 0893 3424 2442",
        balance = 23456.23,
        color = getGradient(BlueStart, BlueEnd),
        cardName = "Study"
    ),
    Card(
        cardType = "Humo",
        cardNumber = "9860 0841 1606 4688",
        balance = 6542.23,
        color = getGradient(OrangeStart, OrangeEnd),
        cardName = "Grocery"
    )
)

fun getGradient(startColor: Color, endColor: Color): Brush {
return Brush.horizontalGradient(
    colors = listOf(startColor, endColor)
)
}

@Preview(showSystemUi = true)
@Composable
fun CardSection() {
    LazyRow() {
        items(cardItems.size) { index ->
            CardItem(index = index)
        }
    }
}

@Composable
fun CardItem(index: Int) {
    val card = cardItems[index]
    var lastItempaddinEnd = 0.dp
    if (index == cardItems.size - 1) {
        lastItempaddinEnd = 60.dp
    }
    val image = painterResource(if (index % 2 == 0) R.drawable.ic_mastercard else R.drawable.ic_mastercard)

    Box(
        modifier = Modifier
            .padding(start = 16.dp, end = lastItempaddinEnd)
    ) {
        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(25))
                .background(card.color)
                .width(250.dp)
                .height(160.dp)
                .clickable {}
                .padding(vertical = 12.dp, horizontal = 16.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Image(
                painter = image,
                contentDescription = card.cardName,
                modifier = Modifier.width(50.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                card.cardName,
                color = Color.White,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
            )

            Text(
                "${card.balance}",
                color = Color.White,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
            )
            Text(
                card.cardNumber,
                color = Color.White,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
            )

        }
    }
}