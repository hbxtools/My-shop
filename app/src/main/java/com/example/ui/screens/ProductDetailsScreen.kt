package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.MarkEmailRead
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.TableChart
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.CurrencyDisplay
import com.example.data.ExportFileFormat
import com.example.data.MailProduct
import com.example.data.StoreCategory
import com.example.ui.theme.AmberActiveText
import com.example.ui.theme.AmberOrange
import com.example.ui.theme.AmberTintBg
import com.example.ui.theme.BadgeRed
import com.example.ui.theme.DarkPillBg
import com.example.ui.theme.DividerLight
import com.example.ui.theme.EmeraldBg
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.FlameOrange
import com.example.ui.theme.HotmailOrange
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMuted
import com.example.ui.theme.LightPillBg
import com.example.ui.theme.PoppinsFontFamily
import com.example.ui.theme.SoftBorder
import com.example.ui.theme.SpreadsheetGreen
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.amberPrimaryBrush
import com.example.ui.theme.bannerBackgroundBrush
import com.example.viewmodel.formatCurrency
import com.example.viewmodel.formatNumber

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProductDetailsScreen(
    product: MailProduct,
    quantity: Int,
    quickQuantities: List<Int>,
    selectedFormat: ExportFileFormat,
    isFavorite: Boolean,
    totalPriceBdt: Double,
    walletBalanceBdt: Double,
    currency: CurrencyDisplay,
    onBackClick: () -> Unit,
    onToggleFavorite: () -> Unit,
    onIncrementQuantity: () -> Unit,
    onDecrementQuantity: () -> Unit,
    onSelectQuickQuantity: (Int) -> Unit,
    onSelectFormat: (ExportFileFormat) -> Unit,
    modifier: Modifier = Modifier,
) {
    val scrollState = rememberScrollState()
    val isSufficient = walletBalanceBdt >= totalPriceBdt

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 600.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            // 1. Breadcrumb / Back + Category Pill & Favorite Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = SurfaceWhite,
                        shadowElevation = 1.dp,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .border(1.dp, SoftBorder, RoundedCornerShape(14.dp))
                            .clip(RoundedCornerShape(14.dp))
                            .clickable(onClick = onBackClick)
                            .testTag("back_button"),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowLeft,
                                contentDescription = "Back",
                                tint = InkDark,
                                modifier = Modifier.size(20.dp),
                            )
                            Spacer(modifier = Modifier.width(2.dp))
                            Text(
                                text = stringResource(R.string.back_label),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = InkDark,
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(Color(0xFFE5F1F3))
                            .border(1.dp, SoftBorder, RoundedCornerShape(50))
                            .padding(horizontal = 12.dp, vertical = 6.dp),
                    ) {
                        Text(
                            text = product.categoryBadge,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = InkDark,
                        )
                    }
                }

                val favScale by animateFloatAsState(
                    targetValue = if (isFavorite) 1.12f else 1.0f,
                    animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                    label = "favorite_scale",
                )

                Surface(
                    shape = CircleShape,
                    color = SurfaceWhite,
                    shadowElevation = 1.dp,
                    modifier = Modifier
                        .size(48.dp)
                        .minimumInteractiveComponentSize()
                        .border(
                            1.dp,
                            if (isFavorite) BadgeRed.copy(alpha = 0.4f) else SoftBorder,
                            CircleShape,
                        )
                        .clip(CircleShape)
                        .clickable(onClick = onToggleFavorite)
                        .testTag("favorite_button"),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = if (isFavorite) "Remove from favorites" else "Add to favorites",
                            tint = if (isFavorite) BadgeRed else InkMuted,
                            modifier = Modifier
                                .size(22.dp)
                                .scale(favScale),
                        )
                    }
                }
            }

            // 2. Large Banner Box with Centered Orange Hotmail Logo & Dark Stock Pill
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(186.dp)
                    .shadow(3.dp, RoundedCornerShape(22.dp), ambientColor = Color.Black.copy(alpha = 0.06f))
                    .clip(RoundedCornerShape(22.dp))
                    .background(bannerBackgroundBrush)
                    .border(1.dp, SurfaceWhite, RoundedCornerShape(22.dp)),
            ) {
                Box(
                    modifier = Modifier
                        .size(150.dp)
                        .align(Alignment.Center)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    HotmailOrange.copy(alpha = 0.14f),
                                    Color.Transparent,
                                ),
                            ),
                            shape = CircleShape,
                        ),
                )

                Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    if (product.id.contains("hotmail") || product.id.contains("outlook")) {
                        Image(
                            painter = painterResource(id = R.drawable.img_hotmail_emblem),
                            contentDescription = "${product.brandLabel} logo",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.size(90.dp),
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .size(82.dp)
                                .clip(RoundedCornerShape(22.dp))
                                .background(Brush.linearGradient(listOf(HotmailOrange, AmberOrange))),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = if (product.category == StoreCategory.SOCIAL) {
                                    Icons.Rounded.PhoneAndroid
                                } else {
                                    Icons.Rounded.MarkEmailRead
                                },
                                contentDescription = product.brandLabel,
                                tint = SurfaceWhite,
                                modifier = Modifier.size(44.dp),
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = product.brandLabel,
                        fontFamily = PoppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = HotmailOrange,
                    )
                }

                Box(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(14.dp)
                        .clip(RoundedCornerShape(50))
                        .background(DarkPillBg)
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                ) {
                    Text(
                        text = "${formatNumber(product.stockCount)} in stock",
                        color = SurfaceWhite,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }

            // 3. Product Title, Price, and Status Section
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = SurfaceWhite,
                shadowElevation = 2.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, SoftBorder.copy(alpha = 0.7f), RoundedCornerShape(20.dp)),
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = product.name,
                            style = MaterialTheme.typography.headlineMedium,
                            color = InkDark,
                        )
                        Text(
                            text = "${product.stockCount} pcs available",
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkMuted,
                        )
                    }

                    HorizontalDivider(color = DividerLight, thickness = 1.dp)

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = stringResource(R.string.unit_price_label),
                            style = MaterialTheme.typography.labelSmall,
                            color = InkMuted,
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = formatCurrency(product.unitPrice, currency),
                                fontFamily = PoppinsFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 28.sp,
                                color = InkDark,
                            )

                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .background(EmeraldBg)
                                    .padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Schedule,
                                    contentDescription = "Instant delivery",
                                    tint = EmeraldDark,
                                    modifier = Modifier.size(14.dp),
                                )
                                Text(
                                    text = product.deliveryType,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = EmeraldDark,
                                )
                            }
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(EmeraldGreen),
                            )
                            Text(
                                text = if (product.stockCount > 0) stringResource(R.string.in_stock_label) else "Out of stock",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = EmeraldDark,
                            )
                        }

                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(LightPillBg)
                                .padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.LocalFireDepartment,
                                contentDescription = "Sold count",
                                tint = FlameOrange,
                                modifier = Modifier.size(15.dp),
                            )
                            Text(
                                text = "${formatNumber(product.soldCount)} sold",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = InkDark,
                            )
                        }
                    }
                }
            }

            // 4. Quantity Selector + Quick Select Pills
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = SurfaceWhite,
                shadowElevation = 2.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, SoftBorder.copy(alpha = 0.7f), RoundedCornerShape(20.dp)),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "QUANTITY",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = InkDark,
                        )
                        Text(
                            text = "Max ${product.stockCount} · ${formatCurrency(product.unitPrice, currency)}/pc",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkMuted,
                        )
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(DividerLight)
                            .padding(6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        AmberStepperButton(
                            isPlus = false,
                            enabled = quantity > 1,
                            onClick = onDecrementQuantity,
                            testTag = "qty_minus_button",
                        )

                        Text(
                            text = quantity.toString(),
                            fontFamily = PoppinsFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            color = InkDark,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("qty_value_text"),
                        )

                        AmberStepperButton(
                            isPlus = true,
                            enabled = quantity < product.stockCount,
                            onClick = onIncrementQuantity,
                            testTag = "qty_plus_button",
                        )
                    }

                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        quickQuantities.forEach { preset ->
                            val isSelected = quantity == preset
                            Box(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .shadow(
                                        elevation = if (isSelected) 2.dp else 0.dp,
                                        shape = RoundedCornerShape(50),
                                        ambientColor = AmberOrange.copy(alpha = 0.3f),
                                    )
                                    .clip(RoundedCornerShape(50))
                                    .then(
                                        if (isSelected) {
                                            Modifier.background(amberPrimaryBrush())
                                        } else {
                                            Modifier
                                                .background(SurfaceWhite)
                                                .border(1.dp, SoftBorder, RoundedCornerShape(50))
                                        },
                                    )
                                    .clickable { onSelectQuickQuantity(preset) }
                                    .padding(horizontal = 16.dp, vertical = 10.dp)
                                    .testTag("quick_qty_$preset"),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    text = preset.toString(),
                                    fontFamily = PoppinsFontFamily,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    fontSize = 13.sp,
                                    color = if (isSelected) InkDark else InkMuted,
                                )
                            }
                        }
                    }
                }
            }

            // 5. File Format Selector
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = SurfaceWhite,
                shadowElevation = 2.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, SoftBorder.copy(alpha = 0.7f), RoundedCornerShape(20.dp)),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "FILE FORMAT",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = InkDark,
                        )
                        Text(
                            text = "optional",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkMuted,
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        FileFormatOptionCard(
                            format = ExportFileFormat.TXT,
                            isSelected = selectedFormat == ExportFileFormat.TXT,
                            icon = {
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(Color(0xFFDBEAFE)),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Description,
                                        contentDescription = "TXT file",
                                        tint = Color(0xFF2563EB),
                                        modifier = Modifier.size(22.dp),
                                    )
                                }
                            },
                            onClick = { onSelectFormat(ExportFileFormat.TXT) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("format_txt_option"),
                        )

                        FileFormatOptionCard(
                            format = ExportFileFormat.EXCEL_CSV,
                            isSelected = selectedFormat == ExportFileFormat.EXCEL_CSV,
                            icon = {
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(Color(0xFFDCFCE7)),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.TableChart,
                                        contentDescription = "Excel CSV file",
                                        tint = SpreadsheetGreen,
                                        modifier = Modifier.size(22.dp),
                                    )
                                }
                            },
                            onClick = { onSelectFormat(ExportFileFormat.EXCEL_CSV) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("format_csv_option"),
                        )
                    }
                }
            }

            // 6. Product Details Box (matches screenshot 2 colored icon badge list)
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = SurfaceWhite,
                shadowElevation = 2.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, SoftBorder.copy(alpha = 0.7f), RoundedCornerShape(20.dp)),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text(
                        text = "PRODUCT DETAILS",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = InkDark,
                    )
                    Text(
                        text = "Instant delivery",
                        style = MaterialTheme.typography.bodyMedium,
                        color = InkMuted,
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(DividerLight)
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        ProductDetailBadgeRow(
                            icon = Icons.Rounded.Bolt,
                            badgeBg = Color(0xFFEDE2C4),
                            iconTint = Color(0xFFB45309),
                            label = "Delivery",
                            value = "Instant (file sent to Telegram)",
                        )
                        HorizontalDivider(color = Color(0xFFD5E6E9))
                        ProductDetailBadgeRow(
                            icon = Icons.Rounded.Inventory2,
                            badgeBg = Color(0xFFD1E5E8),
                            iconTint = Color(0xFF0F766E),
                            label = "Stock",
                            value = "${formatNumber(product.stockCount)} pcs",
                        )
                        HorizontalDivider(color = Color(0xFFD5E6E9))
                        ProductDetailBadgeRow(
                            icon = Icons.Rounded.LocalFireDepartment,
                            badgeBg = Color(0xFFEDE2C4),
                            iconTint = FlameOrange,
                            label = "Sold",
                            value = formatNumber(product.soldCount),
                        )
                    }
                }
            }

            // 7. Order Summary Box
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = SurfaceWhite,
                shadowElevation = 2.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, SoftBorder.copy(alpha = 0.7f), RoundedCornerShape(20.dp)),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text(
                        text = "ORDER SUMMARY",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = InkDark,
                    )
                    DetailKeyValueRow("Unit price", formatCurrency(product.unitPrice, currency))
                    DetailKeyValueRow("Quantity", "$quantity pcs")
                    DetailKeyValueRow("Format", selectedFormat.title)
                    DetailKeyValueRow("Subtotal", formatCurrency(totalPriceBdt, currency))

                    HorizontalDivider(color = SoftBorder)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column {
                            Text(
                                text = "Total",
                                style = MaterialTheme.typography.titleMedium,
                                color = InkDark,
                            )
                            Text(
                                text = "Delivered right after you buy",
                                style = MaterialTheme.typography.bodySmall,
                                color = InkMuted,
                            )
                        }
                        Text(
                            text = formatCurrency(totalPriceBdt, currency),
                            fontFamily = PoppinsFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            color = AmberActiveText,
                        )
                    }

                    HorizontalDivider(color = DividerLight)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "Your balance",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkMuted,
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Text(
                                text = formatCurrency(walletBalanceBdt, currency),
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold,
                                color = InkDark,
                            )
                            Text(
                                text = if (isSufficient) "Sufficient" else "Top up needed",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isSufficient) EmeraldDark else BadgeRed,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .background(if (isSufficient) EmeraldBg else Color(0xFFFEE2E2))
                                    .padding(horizontal = 8.dp, vertical = 2.dp),
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun ProductDetailBadgeRow(
    icon: ImageVector,
    badgeBg: Color,
    iconTint: Color,
    label: String,
    value: String,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Box(
            modifier = Modifier
                .size(width = 68.dp, height = 28.dp)
                .clip(RoundedCornerShape(50))
                .background(badgeBg),
            contentAlignment = Alignment.Center,
        ) {
            Icon(icon, null, tint = iconTint, modifier = Modifier.size(16.dp))
        }
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = InkMuted,
            modifier = Modifier.width(64.dp),
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = InkDark,
            textAlign = TextAlign.End,
            modifier = Modifier.weight(1f),
        )
    }
}

@Composable
private fun AmberStepperButton(
    isPlus: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
    testTag: String,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed && enabled) 0.94f else 1f,
        label = "stepper_scale",
    )

    Box(
        modifier = Modifier
            .size(48.dp)
            .minimumInteractiveComponentSize()
            .scale(scale)
            .shadow(
                elevation = if (enabled) 2.dp else 0.dp,
                shape = RoundedCornerShape(12.dp),
                ambientColor = AmberOrange.copy(alpha = 0.35f),
            )
            .clip(RoundedCornerShape(12.dp))
            .background(
                brush = if (enabled) {
                    amberPrimaryBrush(pressed = isPressed)
                } else {
                    Brush.linearGradient(listOf(Color(0xFFE5E7EB), Color(0xFFD1D5DB)))
                },
            )
            .clickable(
                enabled = enabled,
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick,
            )
            .testTag(testTag),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = if (isPlus) Icons.Rounded.Add else Icons.Rounded.Remove,
            contentDescription = if (isPlus) "Increase quantity" else "Decrease quantity",
            tint = if (enabled) InkDark else InkMuted,
            modifier = Modifier.size(22.dp),
        )
    }
}

@Composable
private fun FileFormatOptionCard(
    format: ExportFileFormat,
    isSelected: Boolean,
    icon: @Composable () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val borderColor by animateColorAsState(
        targetValue = if (isSelected) AmberOrange else SoftBorder,
        label = "format_border",
    )
    val bgColor by animateColorAsState(
        targetValue = if (isSelected) AmberTintBg else SurfaceWhite,
        label = "format_bg",
    )

    Box(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(16.dp))
            .background(bgColor)
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = borderColor,
                shape = RoundedCornerShape(16.dp),
            )
            .clickable(onClick = onClick)
            .padding(12.dp),
    ) {
        if (isSelected) {
            Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = "Selected",
                tint = AmberOrange,
                modifier = Modifier
                    .size(18.dp)
                    .align(Alignment.TopEnd),
            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            icon()
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = format.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = InkDark,
                )
                Text(
                    text = format.subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = InkMuted,
                )
            }
        }
    }
}

@Composable
private fun DetailKeyValueRow(
    label: String,
    value: String,
    valueColor: Color = InkDark,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = InkMuted,
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = valueColor,
        )
    }
}
