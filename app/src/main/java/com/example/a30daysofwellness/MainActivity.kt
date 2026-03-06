package com.example.a30daysofwellness

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a30daysofwellness.ui.theme._30DaysOfWellnessTheme

// --- DATA MODEL ---
data class WellnessDay(
    val dayNumber: Int,
    @get:StringRes val titleRes: Int,
    @get:StringRes val descriptionRes: Int,
    @get:DrawableRes val imageRes: Int
)

// Helper function to get image resource cycling through 10 available images
private fun getRepeatedImage(day: Int): Int {
    return when ((day - 1) % 10 + 1) {
        1 -> R.drawable.image_1
        2 -> R.drawable.image_2
        3 -> R.drawable.image_3
        4 -> R.drawable.image_4
        5 -> R.drawable.image_5
        6 -> R.drawable.image_6
        7 -> R.drawable.image_7
        8 -> R.drawable.image_8
        9 -> R.drawable.image_9
        10 -> R.drawable.image_10
        else -> R.drawable.image_1
    }
}

// List of wellness days for the full 30-day challenge using repeated images
val wellnessDays = listOf(
    WellnessDay(1, R.string.day_1_title, R.string.day_1_desc, getRepeatedImage(1)),
    WellnessDay(2, R.string.day_2_title, R.string.day_2_desc, getRepeatedImage(2)),
    WellnessDay(3, R.string.day_3_title, R.string.day_3_desc, getRepeatedImage(3)),
    WellnessDay(4, R.string.day_4_title, R.string.day_4_desc, getRepeatedImage(4)),
    WellnessDay(5, R.string.day_5_title, R.string.day_5_desc, getRepeatedImage(5)),
    WellnessDay(6, R.string.day_6_title, R.string.day_6_desc, getRepeatedImage(6)),
    WellnessDay(7, R.string.day_7_title, R.string.day_7_desc, getRepeatedImage(7)),
    WellnessDay(8, R.string.day_8_title, R.string.day_8_desc, getRepeatedImage(8)),
    WellnessDay(9, R.string.day_9_title, R.string.day_9_desc, getRepeatedImage(9)),
    WellnessDay(10, R.string.day_10_title, R.string.day_10_desc, getRepeatedImage(10)),
    WellnessDay(11, R.string.day_11_title, R.string.day_11_desc, getRepeatedImage(11)),
    WellnessDay(12, R.string.day_12_title, R.string.day_12_desc, getRepeatedImage(12)),
    WellnessDay(13, R.string.day_13_title, R.string.day_13_desc, getRepeatedImage(13)),
    WellnessDay(14, R.string.day_14_title, R.string.day_14_desc, getRepeatedImage(14)),
    WellnessDay(15, R.string.day_15_title, R.string.day_15_desc, getRepeatedImage(15)),
    WellnessDay(16, R.string.day_16_title, R.string.day_16_desc, getRepeatedImage(16)),
    WellnessDay(17, R.string.day_17_title, R.string.day_17_desc, getRepeatedImage(17)),
    WellnessDay(18, R.string.day_18_title, R.string.day_18_desc, getRepeatedImage(18)),
    WellnessDay(19, R.string.day_19_title, R.string.day_19_desc, getRepeatedImage(19)),
    WellnessDay(20, R.string.day_20_title, R.string.day_20_desc, getRepeatedImage(20)),
    WellnessDay(21, R.string.day_21_title, R.string.day_21_desc, getRepeatedImage(21)),
    WellnessDay(22, R.string.day_22_title, R.string.day_22_desc, getRepeatedImage(22)),
    WellnessDay(23, R.string.day_23_title, R.string.day_23_desc, getRepeatedImage(23)),
    WellnessDay(24, R.string.day_24_title, R.string.day_24_desc, getRepeatedImage(24)),
    WellnessDay(25, R.string.day_25_title, R.string.day_25_desc, getRepeatedImage(25)),
    WellnessDay(26, R.string.day_26_title, R.string.day_26_desc, getRepeatedImage(26)),
    WellnessDay(27, R.string.day_27_title, R.string.day_27_desc, getRepeatedImage(27)),
    WellnessDay(28, R.string.day_28_title, R.string.day_28_desc, getRepeatedImage(28)),
    WellnessDay(29, R.string.day_29_title, R.string.day_29_desc, getRepeatedImage(29)),
    WellnessDay(30, R.string.day_30_title, R.string.day_30_desc, getRepeatedImage(30)),
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            _30DaysOfWellnessTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    WellnessApp()
                }
            }
        }
    }
}

@Composable
fun WellnessApp() {
    Scaffold(
        topBar = { WellnessTopAppBar() }
    ) { innerPadding ->
        LazyColumn(contentPadding = innerPadding) {
            items(wellnessDays) { day ->
                WellnessItem(
                    wellnessDay = day,
                    modifier = Modifier.padding(dimensionResource(R.dimen.padding_small))
                )
            }
        }
    }
}

@Composable
fun WellnessItem(
    wellnessDay: WellnessDay,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    Card(modifier = modifier) {
        Column(
            modifier = Modifier.animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioNoBouncy,
                    stiffness = Spring.StiffnessMedium
                )
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(dimensionResource(R.dimen.padding_small))
            ) {
                WellnessIcon(wellnessDay.imageRes)
                WellnessInformation(wellnessDay.dayNumber, wellnessDay.titleRes)
                Spacer(Modifier.weight(1f))
                WellnessItemButton(
                    expanded = expanded,
                    onClick = { expanded = !expanded },
                )
            }
            if (expanded) {
                WellnessHobby(
                    wellnessDay.descriptionRes,
                    modifier = Modifier.padding(
                        start = dimensionResource(R.dimen.padding_medium),
                        top = dimensionResource(R.dimen.padding_small),
                        bottom = dimensionResource(R.dimen.padding_medium),
                        end = dimensionResource(R.dimen.padding_medium)
                    )
                )
            }
        }
    }
}

@Composable
private fun WellnessItemButton(
    expanded: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(onClick = onClick, modifier = modifier) {
        Icon(
            imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
            contentDescription = stringResource(R.string.expand_button_content_description),
            tint = MaterialTheme.colorScheme.secondary
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WellnessTopAppBar(modifier: Modifier = Modifier) {
    CenterAlignedTopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    modifier = Modifier
                        .size(60.dp) // Set a specific size for the logo
                        .padding(8.dp)
                        .clip(MaterialTheme.shapes.small),
                    painter = painterResource(R.drawable.image_191), // Change this to your desired logo image
                    contentDescription = null,
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.displayLarge
                )
            }
        },
        modifier = modifier
    )
}

@Composable
fun WellnessIcon(
    @DrawableRes imageRes: Int,
    modifier: Modifier = Modifier
) {
    Image(
        modifier = modifier
            .size(dimensionResource(R.dimen.image_size))
            .padding(dimensionResource(R.dimen.padding_small))
            .clip(MaterialTheme.shapes.small),
        contentScale = ContentScale.Crop,
        painter = painterResource(imageRes),
        contentDescription = null
    )
}

@Composable
fun WellnessInformation(
    dayNumber: Int,
    @StringRes titleRes: Int,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = "Day $dayNumber",
            style = MaterialTheme.typography.labelLarge
        )
        Text(
            text = stringResource(titleRes),
            style = MaterialTheme.typography.displayMedium
        )
    }
}

@Composable
fun WellnessHobby(
    @StringRes descriptionRes: Int,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = stringResource(R.string.about),
            style = MaterialTheme.typography.labelSmall
        )
        Text(
            text = stringResource(descriptionRes),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview(showBackground = true)
@Composable
fun WellnessPreview() {
    _30DaysOfWellnessTheme {
        WellnessApp()
    }
}
