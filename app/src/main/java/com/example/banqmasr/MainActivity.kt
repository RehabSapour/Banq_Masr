package com.example.banqmasr

import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.banqmasr.ui.theme.BanqMasrTheme
import com.example.banqmasr.ui.theme.darkRed

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            BanqMasrTheme {
                val context = LocalContext.current

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BankMasrPage(
                        Modifier.padding(innerPadding),
                        onLanguageChange = { language ->
                            setLocal(context, language)

                        }
                    )
                }
            }
        }
    }

}

fun Context.findActivity(): Activity? =
    when (this) {
        is Activity -> this
        is android.content.ContextWrapper -> baseContext.findActivity()
        else -> null
    }


fun setLocal(context: Context, language: String) {
    Log.d("lang", "setLocal: $language")
    val locale = java.util.Locale(language)
    java.util.Locale.setDefault(locale)
    val config = context.resources.configuration
    config.setLocale(locale)
    config.setLayoutDirection(locale)
    context.resources.updateConfiguration(config, context.resources.displayMetrics)
    context.findActivity()?.recreate()
}


@Composable
fun BankMasrPage(
    modifier: Modifier = Modifier,
    onLanguageChange: (String) -> Unit
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var currentLnaguage by rememberSaveable { mutableStateOf("en") }

    var passwordVisibility by remember { mutableStateOf(false) }
    val icon =
        if (passwordVisibility) painterResource(R.drawable.visibility)
        else painterResource(R.drawable.visibility_off)


    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        )
        {
            Image(
                painter = painterResource(R.drawable.banqmasr),
                contentDescription = "bank masr image",
                Modifier
                    .width(150.dp)
                    .height(100.dp)
                    .padding(start = 16.dp)
            )
            Text(
                text = stringResource(R.string.language),
                color = darkRed,
                fontWeight = FontWeight.SemiBold,
                fontSize = 18.sp, modifier = Modifier
                    .padding(top = 40.dp, end = 8.dp)
                    .clickable {
                        currentLnaguage = if (currentLnaguage == "en") "ar" else "en"
                        onLanguageChange(currentLnaguage)
                    }
            )

        }

        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth(),
            label = { Text(text = stringResource(R.string.username_label)) },
            placeholder = { Text(stringResource(R.string.username_placeholder)) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Gray,
                focusedLabelColor = Color.Gray,
                unfocusedLabelColor = Color.Gray,
                focusedTextColor = Color.Black,
            )
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 16.dp)
                .fillMaxWidth(),
            label = { Text(text = stringResource(R.string.password_label)) },
            placeholder = { Text(stringResource(R.string.password_placeholder)) },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Gray,
                focusedLabelColor = Color.Gray,
                unfocusedLabelColor = Color.Gray,
                focusedTextColor = Color.Black,
            ),
            trailingIcon = {
                IconButton(onClick = { passwordVisibility = !passwordVisibility }) {
                    Icon(
                        icon,
                        contentDescription = "Visibility icon"
                    )

                }
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            visualTransformation = if (passwordVisibility) VisualTransformation.None else PasswordVisualTransformation()
        )

        Text(
            text = stringResource(R.string.forgot_text),
            color = Color.Gray,
            modifier = Modifier.padding(start = 16.dp),
            textDecoration = TextDecoration.Underline
        )

        Button(
            onClick = {},
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 28.dp, start = 16.dp, end = 16.dp),
            colors = ButtonDefaults.buttonColors(
                contentColor = Color.White,
                containerColor = darkRed
            ),
            shape = RoundedCornerShape(12.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 10.dp),
            enabled = if (password.isNotBlank() && username.isNotBlank()) true else false,
            contentPadding = PaddingValues(vertical = 12.dp, horizontal = 24.dp),
        )
        {
            Text(
                stringResource(R.string.login_button),
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        }

        Text(
            text = buildAnnotatedString {
                append(stringResource(R.string.need_help))
                withLink(
                    LinkAnnotation.Url(
                        "https://www.google.com",
                        TextLinkStyles(
                            style = SpanStyle(
                                color = darkRed,
                                fontWeight = FontWeight.SemiBold,
                                textDecoration = TextDecoration.Underline
                            )
                        )
                    )
                ) { append(stringResource(R.string.contact_us)) }

            },
            modifier = Modifier.padding(start = 16.dp, top = 8.dp)
        )
        Spacer(Modifier.padding(top = 28.dp))

        HorizontalDivider(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp, horizontal = 24.dp),
        )

        Spacer(Modifier.padding(top = 28.dp))
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            contentPadding = PaddingValues(horizontal = 8.dp)
        ) {
            item {
                ItemOFList(
                    stringResource(R.string.our_products),
                    painterResource(R.drawable.ourproducts)
                )
            }
            item {
                ItemOFList(
                    stringResource(R.string.exchange_rate),
                    painterResource(R.drawable.exchange)
                )
            }
            item {
                ItemOFList(
                    stringResource(R.string.security_tips),
                    painterResource(R.drawable.security)
                )
            }
            item {
                ItemOFList(
                    stringResource(R.string.nearest_branch),
                    painterResource(R.drawable.nearest)
                )
            }
        }

    }
}

//@Preview(showBackground = true, showSystemUi = true)
//@Composable
//fun BankMasrPreview() {
//    BankMasrPage()
//}

@Composable
fun ItemOFList(desc: String, image: Painter) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(70.dp)
    ) {
        Image(
            painter = image,
            contentDescription = null,
            modifier = Modifier.size(50.dp)
        )

        Text(
            text = desc,
            color = Color.Black,
            fontWeight = FontWeight.SemiBold,
            fontSize = 12.sp,
            fontFamily = FontFamily.Serif,
            maxLines = 3,
            textAlign = TextAlign.Center,
        )
    }
}





