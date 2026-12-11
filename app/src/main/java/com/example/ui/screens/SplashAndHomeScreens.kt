package com.example.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Mail
import androidx.compose.material.icons.rounded.MarkEmailRead
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.ShoppingCart
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.CurrencyDisplay
import com.example.data.MailProduct
import com.example.data.StoreCategory
import com.example.ui.theme.AmberActiveText
import com.example.ui.theme.AmberLight
import com.example.ui.theme.BadgeRed
import com.example.ui.theme.DarkPillBg
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.FlameOrange
import com.example.ui.theme.HotmailOrange
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMuted
import com.example.ui.theme.InkSubtle
import com.example.ui.theme.OutlookBlue
import com.example.ui.theme.PoppinsFontFamily
import com.example.ui.theme.SoftBorder
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.amberPrimaryBrush
import com.example.ui.theme.mintBackgroundBrush
import com.example.ui.theme.obsidianHeroBrush
import com.example.viewmodel.formatCurrency
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun FastMailSplashScreen(
    progress: Int,
    onSkip: () -> Unit,
) {
    val animatedProgress by animateFloatAsState(
        targetValue = (progress / 100f).coerceIn(0f, 1f),
        animationSpec = tween(200),
        label = "splash_progress",
    )
    val infiniteTransition = rememberInfiniteTransition(label = "orbit")
    val orbitAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(9000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "orbit_angle",
    )

    val orbitBadges = listOf(
        Triple("WA", Color(0xFF22C55E), 0f),
        Triple("TG", Color(0xFF0EA5E9), 60f),
        Triple("G", Color(0xFFEF4444), 120f),
        Triple("f", Color(0xFF2563EB), 180f),
        Triple("IG", Color(0xFFEC4899), 240f),
        Triple("TT", Color(0xFF111827), 300f),
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(mintBackgroundBrush)
            .clickable(onClick = onSkip),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier.padding(24.dp),
        ) {
            Box(
                modifier = Modifier.size(220.dp),
                contentAlignment = Alignment.Center,
            ) {
                Canvas(modifier = Modifier.size(144.dp)) {
                    drawArc(
                        color = Color(0xFFE2E8F0),
                        startAngle = 0f,
                        sweepAngle = 360f,
                        useCenter = false,
                        style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round),
                    )
                    drawArc(
                        brush = amberPrimaryBrush(),
                        startAngle = -90f,
                        sweepAngle = 360f * animatedProgress,
                        useCenter = false,
                        style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round),
                    )
                }

                orbitBadges.forEach { (label, color, baseDeg) ->
                    val rad = Math.toRadians((baseDeg + orbitAngle * 0.4f).toDouble())
                    val radiusPx = 90.dp
                    Box(
                        modifier = Modifier
                            .offset {
                                val r = radiusPx.toPx()
                                IntOffset(
                                    (cos(rad) * r).roundToInt(),
                                    (sin(rad) * r).roundToInt(),
                                )
                            }
                            .size(36.dp)
                            .shadow(4.dp, CircleShape)
                            .clip(CircleShape)
                            .background(SurfaceWhite)
                            .border(1.dp, SoftBorder, CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = label,
                            fontFamily = PoppinsFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = color,
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = SurfaceWhite,
                    shadowElevation = 6.dp,
                    modifier = Modifier.size(92.dp),
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.fast_mail_icon_1796981904507),
                        contentDescription = "VoltMail emblem",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(24.dp)),
                    )
                }
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "VoltMail",
                    fontFamily = PoppinsFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 28.sp,
                    color = InkDark,
                )
                Text(
                    text = "Preparing storefront...",
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkMuted,
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.width(220.dp),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(50))
                        .background(Color(0xFFE2E8F0)),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(animatedProgress)
                            .height(6.dp)
                            .clip(RoundedCornerShape(50))
                            .background(amberPrimaryBrush()),
                    )
                }
                Text(
                    text = "$progress%",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = AmberActiveText,
                )
            }
        }
    }
}

@Composable
fun HomeStorefrontScreen(
    products: List<MailProduct>,
    topSellingProduct: MailProduct,
    selectedCategory: StoreCategory,
    currency: CurrencyDisplay,
    favoriteIds: Set<String>,
    isFlashPromoVisible: Boolean,
    onSelectCategory: (StoreCategory) -> Unit,
    onOpenProduct: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onOpenAdminPanel: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 600.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            // 1. Fresh, Spacious Dark Obsidian Hero Card
            if (isFlashPromoVisible) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(8.dp, RoundedCornerShape(24.dp), ambientColor = Color.Black.copy(alpha = 0.14f))
                        .clip(RoundedCornerShape(24.dp))
                        .background(obsidianHeroBrush)
                        .padding(22.dp),
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(Color(0xFF2D2618))
                                .padding(horizontal = 12.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Star,
                                contentDescription = null,
                                tint = AmberLight,
                                modifier = Modifier.size(13.dp),
                            )
                            Text(
                                text = "PREMIUM PACK",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = AmberLight,
                            )
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "Instant Mail & OTP Hub",
                                fontFamily = PoppinsFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 23.sp,
                                color = SurfaceWhite,
                            )
                            Text(
                                text = "Verified accounts, residential proxies & instant TXT / CSV export",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF94A3B8),
                                lineHeight = 18.sp,
                            )
                        }

                        Spacer(modifier = Modifier.height(2.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .background(amberPrimaryBrush())
                                    .clickable { onOpenProduct(topSellingProduct.id) }
                                    .padding(horizontal = 20.dp, vertical = 11.dp),
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    Icon(Icons.Rounded.Bolt, null, tint = InkDark, modifier = Modifier.size(16.dp))
                                    Text(
                                        text = "Quick Buy",
                                        fontFamily = PoppinsFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp,
                                        color = InkDark,
                                    )
                                }
                            }
                            Text(
                                text = "Live packs: ${products.size}",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF94A3B8),
                            )
                        }
                    }
                }
            }

            // 2. TOP SELLING Section
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.LocalFireDepartment,
                            contentDescription = null,
                            tint = FlameOrange,
                            modifier = Modifier.size(18.dp),
                        )
                        Text(
                            text = "TOP SELLING",
                            fontFamily = PoppinsFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = InkDark,
                        )
                    }
                    Text(
                        text = "Updated now",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSubtle,
                    )
                }

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = SurfaceWhite,
                    shadowElevation = 2.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .clickable { onOpenProduct(topSellingProduct.id) },
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color(0xFF3B82F6)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Mail,
                                contentDescription = topSellingProduct.brandLabel,
                                tint = SurfaceWhite,
                                modifier = Modifier.size(26.dp),
                            )
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(2.dp),
                        ) {
                            Text(
                                text = topSellingProduct.name,
                                fontFamily = PoppinsFontFamily,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 15.sp,
                                color = InkDark,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Text(
                                    text = formatCurrency(topSellingProduct.unitPrice, currency),
                                    fontFamily = PoppinsFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = InkDark,
                                )
                                Text(
                                    text = "${topSellingProduct.soldCount} sold",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkSubtle,
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(amberPrimaryBrush())
                                .clickable { onOpenProduct(topSellingProduct.id) }
                                .padding(horizontal = 18.dp, vertical = 10.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.ShoppingCart,
                                    contentDescription = null,
                                    tint = InkDark,
                                    modifier = Modifier.size(15.dp),
                                )
                                Text(
                                    text = "Buy",
                                    fontFamily = PoppinsFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = InkDark,
                                )
                            }
                        }
                    }
                }
            }

            // 3. Clean Vertical-Icon Category Tiles (Matches Fresh Minimal Mockup)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                StoreCategory.entries.forEach { cat ->
                    val isSelected = cat == selectedCategory
                    val (icon, iconTint, _) = categoryVisuals(cat)

                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = Color.Transparent,
                        shadowElevation = if (isSelected) 3.dp else 2.dp,
                        modifier = Modifier
                            .width(82.dp)
                            .height(86.dp)
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(18.dp))
                            .then(
                                if (isSelected) Modifier.background(amberPrimaryBrush())
                                else Modifier.background(SurfaceWhite),
                            )
                            .clickable { onSelectCategory(cat) },
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 6.dp, vertical = 12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = cat.label,
                                tint = if (isSelected) InkDark else iconTint,
                                modifier = Modifier.size(24.dp),
                            )
                            Text(
                                text = if (cat == StoreCategory.ALL) "All Products" else cat.label,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                fontSize = 11.sp,
                                color = InkDark,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                textAlign = TextAlign.Center,
                            )
                        }
                    }
                }
            }

            // 4. Featured Catalog Section Header
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(7.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Email,
                            contentDescription = null,
                            tint = InkMuted,
                            modifier = Modifier.size(18.dp),
                        )
                        Text(
                            text = if (selectedCategory == StoreCategory.ALL) "Featured Catalog" else selectedCategory.label,
                            fontFamily = PoppinsFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = InkDark,
                        )
                    }
                    Text(
                        text = "${products.size} items",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSubtle,
                    )
                }

                // 5. Pure White, Airy 2-Column Product Cards
                if (products.isEmpty()) {
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = SurfaceWhite,
                        shadowElevation = 2.dp,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Text("No matching products", style = MaterialTheme.typography.titleMedium, color = InkDark)
                            Text(
                                "Try searching another keyword or category.",
                                style = MaterialTheme.typography.bodySmall,
                                color = InkMuted,
                            )
                        }
                    }
                } else {
                    products.chunked(2).forEach { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            pair.forEach { product ->
                                FreshGridProductCard(
                                    product = product,
                                    currency = currency,
                                    isFavorite = favoriteIds.contains(product.id),
                                    onOpenProduct = { onOpenProduct(product.id) },
                                    onToggleFavorite = { onToggleFavorite(product.id) },
                                    modifier = Modifier.weight(1f),
                                )
                            }
                            if (pair.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
        }
    }
}

@Composable
private fun FreshGridProductCard(
    product: MailProduct,
    currency: CurrencyDisplay,
    isFavorite: Boolean,
    onOpenProduct: () -> Unit,
    onToggleFavorite: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = SurfaceWhite,
        shadowElevation = 2.dp,
        modifier = modifier
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onOpenProduct)
            .testTag("grid_product_${product.id}"),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            // Top Area: Dark Stock Pill top-right, Centered Squircle Icon, Subtle Heart
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(82.dp),
            ) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .clip(RoundedCornerShape(50))
                        .background(DarkPillBg)
                        .padding(horizontal = 9.dp, vertical = 3.dp),
                ) {
                    Text(
                        text = product.stockShortLabel.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp,
                        color = SurfaceWhite,
                    )
                }

                // Centered Clean Rounded-Square Brand Icon
                Box(
                    modifier = Modifier.align(Alignment.Center),
                ) {
                    CleanBrandSquircle(product = product)
                }

                // Subtle Heart Icon on right edge
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(30.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onToggleFavorite),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = if (isFavorite) BadgeRed else InkSubtle,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }

            // Title & Price
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = product.name,
                    fontFamily = PoppinsFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    lineHeight = 19.sp,
                    color = InkDark,
                    minLines = 2,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )

                Text(
                    text = formatCurrency(product.unitPrice, currency),
                    fontFamily = PoppinsFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = InkDark,
                )
            }

            // Status Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(EmeraldGreen),
                    )
                    Text(
                        text = if (product.stockCount > 0) "In stock" else "Out",
                        style = MaterialTheme.typography.labelSmall,
                        color = EmeraldDark,
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.LocalFireDepartment,
                        contentDescription = null,
                        tint = FlameOrange,
                        modifier = Modifier.size(12.dp),
                    )
                    Text(
                        text = product.soldShortLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = InkMuted,
                    )
                }
            }

            // Full-Width Pill Amber "Buy now" Button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(40.dp)
                    .minimumInteractiveComponentSize()
                    .clip(RoundedCornerShape(50))
                    .background(amberPrimaryBrush())
                    .clickable(onClick = onOpenProduct)
                    .testTag("grid_buy_${product.id}"),
                contentAlignment = Alignment.Center,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.ShoppingCart,
                        contentDescription = null,
                        tint = InkDark,
                        modifier = Modifier.size(15.dp),
                    )
                    Text(
                        text = "Buy now",
                        fontFamily = PoppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = InkDark,
                    )
                }
            }
        }
    }
}

@Composable
private fun CleanBrandSquircle(product: MailProduct) {
    val (bgColor, iconVector, textBadge) = when {
        product.id.contains("hotmail") -> Triple(HotmailOrange, Icons.Rounded.MarkEmailRead, null)
        product.id.contains("outlook") -> Triple(OutlookBlue, Icons.Rounded.Mail, null)
        product.id.contains("linkedin") -> Triple(Color(0xFF0A66C2), null, "in")
        product.id.contains("facebook") -> Triple(Color(0xFF1877F2), null, "f")
        product.id.contains("meta") -> Triple(Color(0xFF6366F1), Icons.Rounded.Verified, null)
        product.category == StoreCategory.PROXY -> Triple(EmeraldGreen, Icons.Rounded.Language, null)
        product.category == StoreCategory.VPN -> Triple(Color(0xFF8B5CF6), Icons.Rounded.Shield, null)
        else -> Triple(AmberLight, Icons.Rounded.Mail, null)
    }

    Box(
        modifier = Modifier
            .size(54.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(bgColor),
        contentAlignment = Alignment.Center,
    ) {
        if (iconVector != null) {
            Icon(
                imageVector = iconVector,
                contentDescription = product.brandLabel,
                tint = SurfaceWhite,
                modifier = Modifier.size(28.dp),
            )
        } else if (textBadge != null) {
            Text(
                text = textBadge,
                fontFamily = PoppinsFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = SurfaceWhite,
            )
        }
    }
}

private fun categoryVisuals(category: StoreCategory): Triple<ImageVector, Color, Color> = when (category) {
    StoreCategory.ALL -> Triple(Icons.Rounded.GridView, InkDark, Color.Transparent)
    StoreCategory.EMAIL -> Triple(Icons.Outlined.Email, Color(0xFF3B82F6), Color.Transparent)
    StoreCategory.PROXY -> Triple(Icons.Rounded.Public, Color(0xFF10B981), Color.Transparent)
    StoreCategory.VPN -> Triple(Icons.Rounded.Security, Color(0xFF8B5CF6), Color.Transparent)
    StoreCategory.SOCIAL -> Triple(Icons.Rounded.Share, Color(0xFFEC4899), Color.Transparent)
}
