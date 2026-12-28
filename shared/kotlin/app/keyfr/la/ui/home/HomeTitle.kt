package app.keyfr.la.ui.home

import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import app.keyfr.la.ui.theme.Am

@Composable
internal fun HomeTitle() {
    Text(
        text = "KeyfR-LA",
        modifier = Modifier,
        style = LocalTextStyle.current.merge(
            TextStyle(
                color = Am.Navy,
                fontSize = 22.sp,
                fontWeight = FontWeight.Medium,
            )
        ),
    )
}
