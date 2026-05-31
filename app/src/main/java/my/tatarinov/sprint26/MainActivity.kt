package my.tatarinov.sprint26

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ContactDetails(
                Contact(
                    name = "Артем",
                    surname = "Артемович",
                    familyName = "Артемович",
                    imageRes = R.drawable.avatar,
                    isFavorite = true,
                    phone = "8 999 999 99 99",
                    address = "Россия, город Москва, улица Цветной бульвар",
                    email = "artem77@gmail.com"
                )
            )
        }
    }
}

@Composable
fun ContactDetails(contact: Contact) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        Photo(contact.imageRes, "${contact.name.take(1)}${contact.surname?.take(1)}")
        Spacer(modifier = Modifier.height(16.dp))
        Name(
            firstName = contact.name,
            lastName = contact.surname ?: "",
            familyName = contact.familyName,
            isFavorite = contact.isFavorite
        )
        Spacer(modifier = Modifier.height(40.dp))
        InfoItem(stringResource(R.string.phone), contact.phone)
        InfoItem(stringResource(R.string.address), contact.address)
        if (!contact.email.isNullOrEmpty()) {
            InfoItem(stringResource(R.string.email), contact.email)
        }

    }
}

@Composable
fun InfoItem(title: String, info: String) {
    Row(
        Modifier.padding(top = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "$title: ",
            fontStyle = FontStyle.Italic,
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.End
        )
        Text(
            text = info, modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun Name(firstName: String, lastName: String, familyName: String? = "", isFavorite: Boolean) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            text = "$firstName $familyName",
            fontWeight = FontWeight.SemiBold,
            fontSize = 18.sp
        )
        Row(
            modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center
        ) {
            if (isFavorite) {
                Spacer(modifier = Modifier.width(29.dp))
                Text(
                    textAlign = TextAlign.Center, text = lastName, fontSize = 24.sp,
                )
                Spacer(modifier = Modifier.width(5.dp))
                Image(
                    painterResource(android.R.drawable.star_big_on), contentDescription = null
                )
            } else {
                Text(
                    textAlign = TextAlign.Center, text = lastName, fontSize = 24.sp,
                )
            }
        }
    }
}

@Composable
fun Photo(imageRes: Int?, initials: String) {
    if (imageRes == null) {
        Box(
            contentAlignment = Alignment.Center,
        ) {
            Image(
                painter = painterResource(R.drawable.circle),
                contentDescription = null,
                modifier = Modifier.size(72.dp)
            )
            Text(
                text = initials, fontWeight = FontWeight.SemiBold, fontSize = 18.sp
            )
        }
    } else {
        Image(
            painter = painterResource(imageRes),
            contentDescription = null,
            contentScale = ContentScale.Inside,
            modifier = Modifier.height(130.dp)
        )
    }
}

@Composable
@Preview(showSystemUi = true)
fun ContactDetailsPreview() {
    ContactDetails(
        contact = Contact(
            name = "Артем",
            surname = "Артемович",
            familyName = "Артемович",
            imageRes = R.drawable.avatar,
            isFavorite = true,
            phone = "8 999 999 99 99",
            address = "Россия, город Москва, улица Цветной бульвар",
            email = "artem77@gmail.com"
        )
    )
}

@Composable
@Preview(showSystemUi = true)
fun ContactDetailsPreview2() {
    ContactDetails(
        contact = Contact(
            name = "Илья",
            surname = "Татаринов",
            familyName = "Иванович",
            isFavorite = false,
            phone = "---",
            address = "Россия, город Москва, улица Новаторов д.22"
        )
    )
}
