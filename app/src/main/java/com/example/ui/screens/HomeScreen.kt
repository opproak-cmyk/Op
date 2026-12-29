package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.Checklist
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.HomeWork
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.NepaliConstructionRepository
import com.example.model.AppTab
import com.example.model.BestPracticeTip
import com.example.model.DetailSheetContent
import com.example.model.EssentialsSubTab
import com.example.model.TipsSubTab
import com.example.ui.GharUiState
import com.example.ui.components.CategoryPill
import com.example.ui.components.EditorialPhoto
import com.example.ui.components.PhotoHubCard
import com.example.ui.components.SearchTriggerBar
import com.example.ui.components.SectionHeader

@Composable
fun HomeScreen(
    uiState: GharUiState,
    onOpenSearch: () -> Unit,
    onOpenEssentials: (EssentialsSubTab) -> Unit,
    onOpenTab: (AppTab) -> Unit,
    onOpenTips: (TipsSubTab) -> Unit,
    onTipClick: (BestPracticeTip) -> Unit,
    modifier: Modifier = Modifier
) {
    val animatedProgress by animateFloatAsState(
        targetValue = uiState.progressFraction,
        animationSpec = tween(500),
        label = "home_progress"
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Editorial Hero Banner
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .clip(RoundedCornerShape(26.dp))
            ) {
                EditorialPhoto(
                    resId = R.drawable.img_hero_house_1798548788686,
                    contentDescription = stringResource(R.string.cd_hero_house),
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 10.5f)
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color(0x18150F0B),
                                    Color(0x66150F0B),
                                    Color(0xE8150F0B)
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .matchParentSize()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = Color.Black.copy(alpha = 0.42f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.HomeWork,
                                    contentDescription = null,
                                    tint = Color(0xFFFFD6B0),
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "घर निर्माण गाइड",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color.White
                                )
                            }
                        }
                        Surface(
                            onClick = { onOpenTips(TipsSubTab.CHECKLIST) },
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.94f),
                            modifier = Modifier.testTag("hero_progress_pill")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                CircularProgressIndicator(
                                    progress = { animatedProgress },
                                    modifier = Modifier.size(16.dp),
                                    color = Color.White,
                                    trackColor = Color.White.copy(alpha = 0.28f),
                                    strokeWidth = 2.5.dp
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "${uiState.completedCount}/${uiState.allTasks.size} पूरा",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color.White
                                )
                            }
                        }
                    }

                    Column {
                        Text(
                            text = "तपाईंको सपनाको घर,\nसही योजनाबाट सुरु गर्नुहोस्",
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "सामग्री, कागजात, अनलाइन नक्सा पास (e-BPS) र बलियो घर बनाउने भरपर्दो टिप्स",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFF3E9DE)
                        )
                    }
                }
            }
        }

        // Global Search Bar Trigger
        item {
            SearchTriggerBar(
                placeholder = "लालपुर्जा, e-BPS, सिमेन्ट वा टिप्स खोज्नुहोस्...",
                onClick = onOpenSearch,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        // Quick 4-Tile Action Strip
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                QuickShortcutTile(
                    icon = Icons.Rounded.Description,
                    label = "कागजात",
                    tint = MaterialTheme.colorScheme.primary,
                    bg = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                    onClick = { onOpenEssentials(EssentialsSubTab.DOCUMENTS) },
                    testTag = "quick_docs_tile",
                    modifier = Modifier.weight(1f)
                )
                QuickShortcutTile(
                    icon = Icons.Rounded.Public,
                    label = "e-BPS",
                    tint = MaterialTheme.colorScheme.secondary,
                    bg = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                    onClick = { onOpenTab(AppTab.ONLINE) },
                    testTag = "quick_online_tile",
                    modifier = Modifier.weight(1f)
                )
                QuickShortcutTile(
                    icon = Icons.Rounded.Calculate,
                    label = "लागत हिसाब",
                    tint = MaterialTheme.colorScheme.tertiary,
                    bg = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                    onClick = { onOpenEssentials(EssentialsSubTab.CALCULATOR) },
                    testTag = "quick_calc_tile",
                    modifier = Modifier.weight(1f)
                )
                QuickShortcutTile(
                    icon = Icons.Rounded.Checklist,
                    label = "चेकलिस्ट",
                    tint = MaterialTheme.colorScheme.primary,
                    bg = MaterialTheme.colorScheme.surfaceVariant,
                    onClick = { onOpenTips(TipsSubTab.CHECKLIST) },
                    testTag = "quick_checklist_tile",
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Live Cost Estimator Preview Card
        item {
            val est = uiState.costEstimate
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                tonalElevation = 1.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            CategoryPill(
                                text = "अनुमानित बजेट · ${uiState.calcFloors} तल्ला",
                                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
                                icon = Icons.Rounded.Calculate
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "रु. ${NepaliConstructionRepository.formatNprLakhs(est.totalCostNpr)}",
                                style = MaterialTheme.typography.headlineLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${est.totalBuiltUpSqFt.toInt()} वर्गफिट · ${uiState.calcFinishTier.label} स्तर",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Button(
                            onClick = { onOpenEssentials(EssentialsSubTab.CALCULATOR) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary
                            ),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.testTag("home_open_calculator_button")
                        ) {
                            Text("हिसाब बदल्नुहोस्")
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        MiniMaterialChip(
                            label = "सिमेन्ट",
                            value = "${est.cementBags} बोरा",
                            modifier = Modifier.weight(1f)
                        )
                        MiniMaterialChip(
                            label = "डण्डी",
                            value = "${est.steelTons} टन",
                            modifier = Modifier.weight(1f)
                        )
                        MiniMaterialChip(
                            label = "इँटा",
                            value = "${(est.bricksCount / 1000)} हजार",
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        // 3 Core Pillars (User's 3 exact questions!)
        item {
            SectionHeader(
                title = "मुख्य ३ खण्डहरू",
                subtitle = "सुरुदेखि घर सर्ने बेलासम्मको पूर्ण मार्गदर्शन",
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        item {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PhotoHubCard(
                    imageRes = R.drawable.img_materials_site_1798548788047,
                    imageContentDesc = stringResource(R.string.cd_materials_site),
                    badge = "०१ · सामग्री र कागजात",
                    title = "घर बनाउन के के चाहिन्छ?",
                    subtitle = "लालपुर्जा, चारकिल्ला, सिमेन्ट, डण्डी, इँटा र गुणस्तर परीक्षण गाइड",
                    accentColor = MaterialTheme.colorScheme.primary,
                    onClick = { onOpenEssentials(EssentialsSubTab.MATERIALS) },
                    testTag = "hub_essentials_card"
                )
                PhotoHubCard(
                    imageRes = R.drawable.img_online_blueprint_1798548787918,
                    imageContentDesc = stringResource(R.string.cd_online_blueprint),
                    badge = "०२ · डिजिटल सेवा",
                    title = "अनलाइन वर्कहरु (e-BPS)",
                    subtitle = "अनलाइन नक्सा पास, मेरो कित्ता, बिजुली मिटर र राजस्व भुक्तानी",
                    accentColor = MaterialTheme.colorScheme.secondary,
                    onClick = { onOpenTab(AppTab.ONLINE) },
                    testTag = "hub_online_card"
                )
                PhotoHubCard(
                    imageRes = R.drawable.img_best_practices_1798548789398,
                    imageContentDesc = stringResource(R.string.cd_best_practices),
                    badge = "०३ · उत्तम निर्माण सल्लाह",
                    title = "के गर्दा राम्रो हुन्छ?",
                    subtitle = "भूकम्प सुरक्षा, १४–२१ दिन क्युरिङ, घाम-हावा र बजेट बचत उपाय",
                    accentColor = MaterialTheme.colorScheme.tertiary,
                    onClick = { onOpenTips(TipsSubTab.BEST_PRACTICES) },
                    testTag = "hub_tips_card"
                )
            }
        }

        // Featured Golden Rules Carousel
        item {
            SectionHeader(
                title = "अनिवार्य सुनौला नियमहरू",
                subtitle = "खर्च बचाउने र घर बलियो बनाउने टिप्स",
                actionLabel = "सबै हेर्नुहोस्",
                onActionClick = { onOpenTips(TipsSubTab.BEST_PRACTICES) },
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(uiState.bestPractices.take(5), key = { it.id }) { tip ->
                    Surface(
                        onClick = { onTipClick(tip) },
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        tonalElevation = 1.dp,
                        modifier = Modifier
                            .width(268.dp)
                            .testTag("featured_tip_${tip.id}")
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                CategoryPill(
                                    text = tip.category.label,
                                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                    icon = Icons.Rounded.Lightbulb
                                )
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = tip.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = tip.benefitHighlight,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.secondary,
                                maxLines = 3,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }

        // Common Mistakes Banner
        item {
            Surface(
                onClick = { onOpenTips(TipsSubTab.MISTAKES) },
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.25f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .testTag("home_mistakes_banner")
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.error.copy(alpha = 0.14f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Shield,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.error,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "बच्नुपर्ने ६ ठूला गल्तीहरू",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "सानो लापरवाहीले पछि लाखौँ खर्च र जोखिम नबढाउनुहोस्।",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickShortcutTile(
    icon: ImageVector,
    label: String,
    tint: Color,
    bg: Color,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(18.dp),
        color = bg,
        modifier = modifier.testTag(testTag)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = tint,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun MiniMaterialChip(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1
            )
        }
    }
}
