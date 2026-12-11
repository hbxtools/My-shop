package com.example.ui.screens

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.AlternateEmail
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.ContentPaste
import androidx.compose.material.icons.rounded.CurrencyExchange
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.GroupAdd
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.MailOutline
import androidx.compose.material.icons.rounded.MarkEmailRead
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.SupportAgent
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.CurrencyDisplay
import com.example.data.DepositMethod
import com.example.data.MailProduct
import com.example.data.MbCheckerMode
import com.example.data.OrderRecord
import com.example.data.ProxyProvider
import com.example.data.SmsServiceCategory
import com.example.data.SmsServiceItem
import com.example.data.SmsSortMode
import com.example.data.StoreCategory
import com.example.ui.theme.AmberActiveText
import com.example.ui.theme.AmberLight
import com.example.ui.theme.AmberOrange
import com.example.ui.theme.AmberTintBg
import com.example.ui.theme.BadgeRed
import com.example.ui.theme.DividerLight
import com.example.ui.theme.EmeraldBg
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.HotmailOrange
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMuted
import com.example.ui.theme.PoppinsFontFamily
import com.example.ui.theme.SoftBorder
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.amberPrimaryBrush
import com.example.viewmodel.MbCheckResult
import com.example.viewmodel.formatAmount
import com.example.viewmodel.formatCurrency
import com.example.viewmodel.formatNumber

@Composable
fun NumAndMailScreen(
    isSmsMode: Boolean,
    isBrowseTab: Boolean,
    smsSearchQuery: String,
    smsCategory: SmsServiceCategory,
    smsSortMode: SmsSortMode,
    smsServices: List<SmsServiceItem>,
    mailProducts: List<MailProduct>,
    bookedSmsOrders: List<String>,
    currency: CurrencyDisplay,
    onToggleSmsMode: (Boolean) -> Unit,
    onToggleBrowseTab: (Boolean) -> Unit,
    onSearchChange: (String) -> Unit,
    onSelectCategory: (SmsServiceCategory) -> Unit,
    onSelectSort: (SmsSortMode) -> Unit,
    onOrderSmsService: (SmsServiceItem) -> Unit,
    onOpenMailProduct: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 600.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            // Header Row: Title + SMS/Mail toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Number & Mail",
                        style = MaterialTheme.typography.headlineSmall,
                        color = InkDark,
                    )
                    Text(
                        text = if (isSmsMode) {
                            "Temp numbers for SMS verification"
                        } else {
                            "Instant disposable & aged mail packs"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = InkMuted,
                    )
                }

                // SMS | Mail pill toggle
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color(0xFFE2EFF1))
                        .padding(3.dp),
                ) {
                    SegmentMiniChip(
                        label = "SMS",
                        selected = isSmsMode,
                        onClick = { onToggleSmsMode(true) },
                    )
                    SegmentMiniChip(
                        label = "Mail",
                        selected = !isSmsMode,
                        onClick = { onToggleSmsMode(false) },
                    )
                }
            }

            if (!isSmsMode) {
                // Mail mode shows Email products directly
                mailProducts.filter { it.category == StoreCategory.EMAIL }.forEach { product ->
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = SurfaceWhite,
                        shadowElevation = 2.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, SoftBorder, RoundedCornerShape(18.dp))
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onOpenMailProduct(product.id) },
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(AmberTintBg),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.MarkEmailRead,
                                    contentDescription = null,
                                    tint = HotmailOrange,
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = product.name,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = InkDark,
                                )
                                Text(
                                    text = "${formatNumber(product.stockCount)} in stock • ${product.deliveryType}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkMuted,
                                )
                            }
                            Text(
                                text = formatCurrency(product.unitPrice, currency),
                                fontFamily = PoppinsFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = AmberActiveText,
                            )
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                                contentDescription = null,
                                tint = InkMuted,
                            )
                        }
                    }
                }
            } else {
                // Browse | My orders Segmented Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFFE3EEF0))
                        .padding(4.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(40.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (isBrowseTab) SurfaceWhite else Color.Transparent)
                            .clickable { onToggleBrowseTab(true) },
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = "Browse",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (isBrowseTab) InkDark else InkMuted,
                        )
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(40.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (!isBrowseTab) SurfaceWhite else Color.Transparent)
                            .clickable { onToggleBrowseTab(false) },
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = "My orders (${bookedSmsOrders.size})",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (!isBrowseTab) InkDark else InkMuted,
                        )
                    }
                }

                if (!isBrowseTab) {
                    if (bookedSmsOrders.isEmpty()) {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = SurfaceWhite,
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, SoftBorder, RoundedCornerShape(18.dp)),
                        ) {
                            Column(
                                modifier = Modifier.padding(28.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.PhoneAndroid,
                                    contentDescription = null,
                                    tint = InkMuted,
                                    modifier = Modifier.size(34.dp),
                                )
                                Text("No active numbers yet", style = MaterialTheme.typography.titleSmall, color = InkDark)
                                Text(
                                    "Pick WhatsApp, Telegram, or any service in Browse to get an instant OTP number.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkMuted,
                                )
                            }
                        }
                    } else {
                        bookedSmsOrders.forEach { entry ->
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = SurfaceWhite,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(1.dp, SoftBorder, RoundedCornerShape(16.dp)),
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    Icon(Icons.Rounded.PhoneAndroid, null, tint = AmberActiveText)
                                    Text(entry, style = MaterialTheme.typography.bodyMedium, color = InkDark)
                                }
                            }
                        }
                    }
                } else {
                    // Search WhatsApp, Telegram...
                    OutlinedTextField(
                        value = smsSearchQuery,
                        onValueChange = onSearchChange,
                        placeholder = { Text("Search WhatsApp, Telegram...", color = InkMuted) },
                        leadingIcon = { Icon(Icons.Rounded.Search, null, tint = InkMuted) },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = SurfaceWhite,
                            unfocusedContainerColor = SurfaceWhite,
                            focusedBorderColor = AmberOrange,
                            unfocusedBorderColor = SoftBorder,
                        ),
                        modifier = Modifier.fillMaxWidth(),
                    )

                    // Category Pills: All, General, Social, Messenger
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        SmsServiceCategory.entries.forEach { cat ->
                            val selected = cat == smsCategory
                            Box(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(50))
                                    .then(
                                        if (selected) Modifier.background(amberPrimaryBrush())
                                        else Modifier
                                            .background(SurfaceWhite)
                                            .border(1.dp, SoftBorder, RoundedCornerShape(50)),
                                    )
                                    .clickable { onSelectCategory(cat) }
                                    .padding(horizontal = 16.dp, vertical = 9.dp),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    text = cat.label,
                                    style = MaterialTheme.typography.labelLarge,
                                    fontSize = 13.sp,
                                    color = if (selected) InkDark else InkMuted,
                                )
                            }
                        }
                    }

                    // Popular Horizontal Box
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color(0xFFEAF3F5),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, SurfaceWhite, RoundedCornerShape(20.dp)),
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Text(
                                text = "Popular",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = InkDark,
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                smsServices.forEach { svc ->
                                    Surface(
                                        shape = RoundedCornerShape(16.dp),
                                        color = SurfaceWhite,
                                        shadowElevation = 1.dp,
                                        modifier = Modifier
                                            .width(86.dp)
                                            .clip(RoundedCornerShape(16.dp))
                                            .clickable { onOrderSmsService(svc) },
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(vertical = 12.dp, horizontal = 6.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.spacedBy(6.dp),
                                        ) {
                                            ServiceBadgeIcon(svc.id)
                                            Text(
                                                text = svc.name,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = InkDark,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // ALL SERVICES · 1103
                    Text(
                        text = "ALL SERVICES · 1103",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = InkMuted,
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        SmsSortMode.entries.forEach { mode ->
                            val selected = mode == smsSortMode
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .then(
                                        if (selected) Modifier.background(AmberTintBg).border(1.dp, AmberOrange, RoundedCornerShape(50))
                                        else Modifier.background(SurfaceWhite).border(1.dp, SoftBorder, RoundedCornerShape(50)),
                                    )
                                    .clickable { onSelectSort(mode) }
                                    .padding(horizontal = 12.dp, vertical = 6.dp),
                            ) {
                                Text(
                                    text = mode.label,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (selected) AmberActiveText else InkMuted,
                                )
                            }
                        }
                    }

                    // Service List Rows
                    smsServices.forEach { svc ->
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = SurfaceWhite,
                            shadowElevation = 1.dp,
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(1.dp, SoftBorder, RoundedCornerShape(18.dp))
                                .clip(RoundedCornerShape(18.dp))
                                .clickable { onOrderSmsService(svc) },
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                            ) {
                                ServiceBadgeIcon(svc.id)
                                Text(
                                    text = svc.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = InkDark,
                                    modifier = Modifier.weight(1f),
                                )
                                Column(horizontalAlignment = Alignment.End) {
                                    Text(
                                        text = "${formatCurrency(svc.minPrice, currency)}–${svc.maxPrice.toInt()}",
                                        fontFamily = PoppinsFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp,
                                        color = AmberActiveText,
                                    )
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
                                            text = "${formatNumber(svc.availableCount)} avail",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = InkMuted,
                                        )
                                    }
                                }
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                                    contentDescription = null,
                                    tint = InkMuted,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SegmentMiniChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(11.dp))
            .background(if (selected) SurfaceWhite else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 7.dp),
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            fontSize = 13.sp,
            color = if (selected) InkDark else InkMuted,
        )
    }
}

@Composable
private fun ServiceBadgeIcon(serviceId: String) {
    val (bg, text, fg) = when (serviceId) {
        "wa" -> Triple(Color(0xFFDCFCE7), "WA", Color(0xFF16A34A))
        "tg" -> Triple(Color(0xFFE0F2FE), "TG", Color(0xFF0284C7))
        "fb" -> Triple(Color(0xFFDBEAFE), "f", Color(0xFF2563EB))
        "ig" -> Triple(Color(0xFFFCE7F3), "IG", Color(0xFFDB2777))
        else -> Triple(Color(0xFFFEE2E2), "G", Color(0xFFDC2626))
    }
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(bg),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            fontFamily = PoppinsFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = fg,
        )
    }
}

@Composable
fun DepositScreen(
    walletBalanceBdt: Double,
    methods: List<DepositMethod>,
    selectedMethodId: String,
    selectedAmount: Double,
    onSelectMethod: (String) -> Unit,
    onSelectAmount: (Double) -> Unit,
    onConfirmDeposit: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val quickAmounts = listOf(100.0, 200.0, 500.0, 1000.0)

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 600.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Column {
                Text(
                    text = "Add Balance",
                    style = MaterialTheme.typography.headlineSmall,
                    color = InkDark,
                )
                Text(
                    text = "Fast top-up · Instant after payment",
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkMuted,
                )
            }

            // Sleek Dark Balance & Auto-Deposit Banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(3.dp, RoundedCornerShape(22.dp))
                    .clip(RoundedCornerShape(22.dp))
                    .background(
                        Brush.linearGradient(listOf(Color(0xFF0F172A), Color(0xFF1E293B))),
                    )
                    .padding(20.dp),
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "CURRENT WALLET BALANCE",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFF94A3B8),
                    )
                    Text(
                        text = "৳${formatAmount(walletBalanceBdt)}",
                        fontFamily = PoppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 32.sp,
                        color = SurfaceWhite,
                    )
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(AmberLight.copy(alpha = 0.2f))
                            .padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = AmberLight,
                            modifier = Modifier.size(14.dp),
                        )
                        Text(
                            text = "24/7 Automated Payment Verification",
                            style = MaterialTheme.typography.labelSmall,
                            color = AmberLight,
                        )
                    }
                }
            }

            Text(
                text = "SUPPORTED METHODS",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = InkMuted,
            )

            // 4-Column Supported Methods Grid (bKash, Nagad, Rocket, Binance)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                methods.forEach { method ->
                    val isSelected = method.id == selectedMethodId
                    val (bgTint, labelColor, badge) = when (method.id) {
                        "bkash" -> Triple(Color(0xFFFCE7F3), Color(0xFFDB2777), "bKash")
                        "nagad" -> Triple(Color(0xFFFFEDD5), Color(0xFFEA580C), "নগদ")
                        "rocket" -> Triple(Color(0xFFF3E8FF), Color(0xFF7E22CE), "রকেট")
                        else -> Triple(Color(0xFFFEF3C7), Color(0xFFD97706), "BNB")
                    }

                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = if (isSelected) AmberTintBg else SurfaceWhite,
                        shadowElevation = if (isSelected) 3.dp else 1.dp,
                        modifier = Modifier
                            .weight(1f)
                            .height(74.dp)
                            .border(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) AmberOrange else SoftBorder,
                                shape = RoundedCornerShape(16.dp),
                            )
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onSelectMethod(method.id) },
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(bgTint)
                                    .padding(horizontal = 8.dp, vertical = 4.dp),
                            ) {
                                Text(
                                    text = badge,
                                    fontFamily = PoppinsFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp,
                                    color = labelColor,
                                    maxLines = 1,
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = method.name.substringBefore(" "),
                                style = MaterialTheme.typography.labelSmall,
                                color = InkDark,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }
            }

            // Info Box
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFFE6F2F4))
                    .border(1.dp, SoftBorder, RoundedCornerShape(16.dp))
                    .padding(14.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.Top,
            ) {
                Icon(
                    imageVector = Icons.Rounded.Info,
                    contentDescription = null,
                    tint = InkMuted,
                    modifier = Modifier.size(18.dp),
                )
                Text(
                    text = "Deposits are always in BDT. Minimum amount applies. Balance updates after successful payment.",
                    style = MaterialTheme.typography.bodySmall,
                    color = InkDark,
                )
            }

            Text(
                text = "QUICK DEPOSIT",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = InkMuted,
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                quickAmounts.forEach { amount ->
                    val isSelected = selectedAmount == amount
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(14.dp))
                            .then(
                                if (isSelected) Modifier.background(amberPrimaryBrush())
                                else Modifier
                                    .background(SurfaceWhite)
                                    .border(1.dp, SoftBorder, RoundedCornerShape(14.dp)),
                            )
                            .clickable { onSelectAmount(amount) },
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = "৳${amount.toInt()}",
                            fontFamily = PoppinsFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = InkDark,
                        )
                    }
                }
            }

            // Amber Gradient "+ Add Balance" CTA
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .minimumInteractiveComponentSize()
                    .shadow(4.dp, RoundedCornerShape(18.dp))
                    .clip(RoundedCornerShape(18.dp))
                    .background(amberPrimaryBrush())
                    .clickable(onClick = onConfirmDeposit)
                    .testTag("deposit_confirm_button"),
                contentAlignment = Alignment.Center,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Icon(Icons.Rounded.Add, null, tint = InkDark, modifier = Modifier.size(20.dp))
                    Text(
                        text = "Add Balance (৳${formatAmount(selectedAmount)})",
                        fontFamily = PoppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = InkDark,
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(18.dp),
                color = SurfaceWhite,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, SoftBorder, RoundedCornerShape(18.dp)),
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Icon(Icons.Rounded.AccountBalanceWallet, null, tint = AmberActiveText)
                    Column {
                        Text(
                            text = "Mobile Banking",
                            style = MaterialTheme.typography.titleSmall,
                            color = InkDark,
                        )
                        Text(
                            text = "Send money & instant auto-credit via bKash, Nagad, Rocket or Binance.",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkMuted,
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MbCheckScreen(
    mode: MbCheckerMode,
    providers: List<ProxyProvider>,
    selectedProviderId: String,
    inputText: String,
    results: List<MbCheckResult>,
    onSelectMode: (MbCheckerMode) -> Unit,
    onSelectProvider: (String) -> Unit,
    onInputChange: (String) -> Unit,
    onPasteSample: () -> Unit,
    onClear: () -> Unit,
    onRunCheck: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val lineCount = inputText.lines().count { it.isNotBlank() }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 600.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            // Gradient Header Banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(3.dp, RoundedCornerShape(22.dp))
                    .clip(RoundedCornerShape(22.dp))
                    .background(
                        Brush.linearGradient(listOf(Color(0xFF477685), Color(0xFF6B9CAC))),
                    )
                    .padding(18.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(SurfaceWhite.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Speed,
                            contentDescription = null,
                            tint = SurfaceWhite,
                            modifier = Modifier.size(26.dp),
                        )
                    }
                    Column {
                        Text(
                            text = "MB Checker",
                            fontFamily = PoppinsFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            color = SurfaceWhite,
                        )
                        Text(
                            text = "Check remaining proxy traffic in seconds",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFE2F1F4),
                        )
                    }
                }
            }

            // Mode Switcher Bar: MB Check | Outlook Code | Gmail Code | OTP Mail
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = SurfaceWhite,
                shadowElevation = 1.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, SoftBorder, RoundedCornerShape(18.dp)),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    MbCheckerMode.entries.forEach { m ->
                        val isSelected = m == mode
                        val icon: ImageVector = when (m) {
                            MbCheckerMode.MB_CHECK -> Icons.Rounded.Speed
                            MbCheckerMode.OUTLOOK_CODE -> Icons.Rounded.MailOutline
                            MbCheckerMode.GMAIL_CODE -> Icons.Rounded.AlternateEmail
                            MbCheckerMode.OTP_MAIL -> Icons.Rounded.Link
                        }
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .then(
                                    if (isSelected) Modifier.background(amberPrimaryBrush())
                                    else Modifier.background(Color.Transparent),
                                )
                                .clickable { onSelectMode(m) }
                                .padding(vertical = 8.dp, horizontal = 4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = m.label,
                                tint = if (isSelected) InkDark else InkMuted,
                                modifier = Modifier.size(18.dp),
                            )
                            Text(
                                text = m.label,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) InkDark else InkMuted,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }
            }

            if (mode == MbCheckerMode.MB_CHECK) {
                // Step 1: Select provider 2-column grid
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    StepCircleBadge("1")
                    Text(
                        text = "Select provider",
                        style = MaterialTheme.typography.titleMedium,
                        color = InkDark,
                    )
                }

                providers.chunked(2).forEach { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        pair.forEach { provider ->
                            val isSelected = provider.id == selectedProviderId
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = if (isSelected) AmberTintBg else SurfaceWhite,
                                shadowElevation = 1.dp,
                                modifier = Modifier
                                    .weight(1f)
                                    .border(
                                        width = if (isSelected) 2.dp else 1.dp,
                                        color = if (isSelected) AmberOrange else SoftBorder,
                                        shape = RoundedCornerShape(16.dp),
                                    )
                                    .clip(RoundedCornerShape(16.dp))
                                    .clickable { onSelectProvider(provider.id) },
                            ) {
                                Row(
                                    modifier = Modifier.padding(11.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(9.dp),
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(34.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(if (isSelected) AmberOrange else Color(0xFF2563EB)),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Text(
                                            text = provider.badgeText,
                                            fontFamily = PoppinsFontFamily,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 10.sp,
                                            color = if (isSelected) InkDark else SurfaceWhite,
                                        )
                                    }
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = provider.name,
                                            style = MaterialTheme.typography.labelLarge,
                                            fontSize = 12.sp,
                                            color = InkDark,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                        Text(
                                            text = provider.subtitle,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = InkMuted,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                    }
                                    if (isSelected) {
                                        Icon(
                                            imageVector = Icons.Rounded.CheckCircle,
                                            contentDescription = "Selected",
                                            tint = AmberOrange,
                                            modifier = Modifier.size(16.dp),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Step 2: Paste proxies / emails
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    StepCircleBadge(if (mode == MbCheckerMode.MB_CHECK) "2" else "1")
                    Text(
                        text = when (mode) {
                            MbCheckerMode.MB_CHECK -> "Paste proxies"
                            MbCheckerMode.OUTLOOK_CODE -> "Paste Outlook accounts"
                            MbCheckerMode.GMAIL_CODE -> "Paste Gmail accounts"
                            MbCheckerMode.OTP_MAIL -> "Paste OTP emails"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        color = InkDark,
                    )
                }
                Text(
                    text = "$lineCount / 20",
                    style = MaterialTheme.typography.labelMedium,
                    color = InkMuted,
                )
            }

            OutlinedTextField(
                value = inputText,
                onValueChange = onInputChange,
                minLines = 4,
                maxLines = 6,
                placeholder = {
                    Text(
                        text = if (mode == MbCheckerMode.MB_CHECK) {
                            "One proxy per line\nuser:password\nserver:port:user:password\nuser:password@server:port"
                        } else {
                            "email@domain.com:password"
                        },
                        fontFamily = FontFamily.Monospace,
                        fontSize = 12.sp,
                        color = InkMuted,
                    )
                },
                textStyle = MaterialTheme.typography.bodySmall.copy(
                    fontFamily = FontFamily.Monospace,
                    color = InkDark,
                ),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = SurfaceWhite,
                    unfocusedContainerColor = SurfaceWhite,
                    focusedBorderColor = AmberOrange,
                    unfocusedBorderColor = SoftBorder,
                ),
                modifier = Modifier.fillMaxWidth(),
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                SmallActionOutlineButton(
                    icon = Icons.Rounded.ContentPaste,
                    label = "Paste",
                    onClick = onPasteSample,
                )
                SmallActionOutlineButton(
                    icon = Icons.Rounded.Clear,
                    label = "Clear",
                    onClick = onClear,
                )
                Spacer(modifier = Modifier.weight(1f))
                Box(
                    modifier = Modifier
                        .height(42.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(amberPrimaryBrush())
                        .clickable(onClick = onRunCheck)
                        .padding(horizontal = 20.dp)
                        .testTag("run_mb_check_button"),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "Check Now",
                        fontFamily = PoppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = InkDark,
                    )
                }
            }

            if (results.isNotEmpty()) {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = SurfaceWhite,
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, SoftBorder, RoundedCornerShape(18.dp)),
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = "Results (${results.size})",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = InkDark,
                        )
                        results.forEachIndexed { idx, res ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = res.entry,
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 11.sp,
                                    color = InkDark,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f),
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Row(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(50))
                                        .background(if (res.isLive) EmeraldBg else Color(0xFFFEE2E2))
                                        .padding(horizontal = 9.dp, vertical = 3.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    Icon(
                                        imageVector = if (res.isLive) Icons.Rounded.CheckCircle else Icons.Rounded.ErrorOutline,
                                        contentDescription = null,
                                        tint = if (res.isLive) EmeraldDark else BadgeRed,
                                        modifier = Modifier.size(12.dp),
                                    )
                                    Text(
                                        text = res.status,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (res.isLive) EmeraldDark else BadgeRed,
                                    )
                                }
                            }
                            if (idx < results.lastIndex) HorizontalDivider(color = DividerLight)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StepCircleBadge(step: String) {
    Box(
        modifier = Modifier
            .size(22.dp)
            .clip(CircleShape)
            .background(Color(0xFFD5E6E9)),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = step,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = InkDark,
        )
    }
}

@Composable
private fun SmallActionOutlineButton(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .height(42.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceWhite)
            .border(1.dp, SoftBorder, RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
    ) {
        Icon(icon, null, tint = InkDark, modifier = Modifier.size(15.dp))
        Text(label, style = MaterialTheme.typography.labelLarge, fontSize = 13.sp, color = InkDark)
    }
}

@Composable
fun ProfileScreen(
    walletBalanceBdt: Double,
    ordersCount: Int,
    spentBdt: Double,
    cancelledCount: Int,
    currency: CurrencyDisplay,
    darkThemePreview: Boolean,
    orders: List<OrderRecord>,
    onToggleCurrency: (CurrencyDisplay) -> Unit,
    onToggleThemePreview: (Boolean) -> Unit,
    onOpenAdminPanel: () -> Unit,
    onOpenMbChecker: () -> Unit,
    onOpenSupport: () -> Unit,
    onReferralClick: () -> Unit,
    onOpenOrder: (OrderRecord) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 600.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            // 1. User Hero Card
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = Color(0xFFE7F3F5),
                shadowElevation = 2.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, SurfaceWhite, RoundedCornerShape(22.dp)),
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_red_panda_1796981905265),
                        contentDescription = "CRAZY PANDA avatar",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(62.dp)
                            .clip(CircleShape)
                            .border(2.dp, SurfaceWhite, CircleShape),
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Text(
                                text = "모 CRAZY PANDA",
                                fontFamily = PoppinsFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 17.sp,
                                color = InkDark,
                            )
                            Icon(
                                imageVector = Icons.Rounded.Verified,
                                contentDescription = "Verified",
                                tint = Color(0xFF0EA5E9),
                                modifier = Modifier.size(18.dp),
                            )
                        }
                        Text(
                            text = "@rasibhasan00009",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkMuted,
                        )
                        Text(
                            text = "ID: 8888945037",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkMuted,
                        )
                    }
                }
            }

            // 2. 3-Column Stats Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                ProfileStatBox(ordersCount.toString(), "Orders", Modifier.weight(1f))
                ProfileStatBox(formatAmount(spentBdt), "Spent TK", Modifier.weight(1f))
                ProfileStatBox(cancelledCount.toString(), "Cancelled", Modifier.weight(1f))
            }

            // 3. PREFERENCES Card
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = SurfaceWhite,
                shadowElevation = 2.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, SoftBorder, RoundedCornerShape(20.dp)),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text(
                        text = "PREFERENCES",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = InkMuted,
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            PreferenceIconBox(Icons.Rounded.LightMode)
                            Column {
                                Text("Theme", style = MaterialTheme.typography.titleSmall, color = InkDark)
                                Text("Light", style = MaterialTheme.typography.bodySmall, color = InkMuted)
                            }
                        }
                        Switch(
                            checked = darkThemePreview,
                            onCheckedChange = onToggleThemePreview,
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = InkDark,
                                checkedTrackColor = AmberOrange,
                            ),
                        )
                    }

                    HorizontalDivider(color = DividerLight)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            PreferenceIconBox(Icons.Rounded.Language)
                            Column {
                                Text("Language", style = MaterialTheme.typography.titleSmall, color = InkDark)
                                Text("EN", style = MaterialTheme.typography.bodySmall, color = InkMuted)
                            }
                        }
                        Text(
                            text = "English",
                            style = MaterialTheme.typography.labelMedium,
                            color = InkMuted,
                        )
                    }

                    HorizontalDivider(color = DividerLight)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            PreferenceIconBox(Icons.Rounded.CurrencyExchange)
                            Column {
                                Text("Currency", style = MaterialTheme.typography.titleSmall, color = InkDark)
                                Text("Display prices in", style = MaterialTheme.typography.bodySmall, color = InkMuted)
                            }
                        }
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(DividerLight)
                                .border(1.dp, SoftBorder, RoundedCornerShape(50))
                                .padding(3.dp),
                        ) {
                            CurrencyDisplay.entries.forEach { curr ->
                                val selected = curr == currency
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(50))
                                        .then(
                                            if (selected) Modifier.background(amberPrimaryBrush())
                                            else Modifier.background(Color.Transparent),
                                        )
                                        .clickable { onToggleCurrency(curr) }
                                        .padding(horizontal = 12.dp, vertical = 5.dp),
                                ) {
                                    Text(
                                        text = curr.code,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = if (selected) InkDark else InkMuted,
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 4. Account Info Card
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = SurfaceWhite,
                shadowElevation = 2.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, SoftBorder, RoundedCornerShape(20.dp)),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    ProfileKeyValue("Name", "모 CRAZY PANDA")
                    HorizontalDivider(color = DividerLight)
                    ProfileKeyValue("Username", "@rasibhasan00009")
                    HorizontalDivider(color = DividerLight)
                    ProfileKeyValue("Account ID", "8888945037")
                    HorizontalDivider(color = DividerLight)
                    ProfileKeyValue("Balance", formatCurrency(walletBalanceBdt, currency))
                    HorizontalDivider(color = DividerLight)
                    ProfileKeyValue("Referred By", "—")
                    HorizontalDivider(color = DividerLight)
                    ProfileKeyValue("Joined At", "Oct 6, 2026")
                    HorizontalDivider(color = DividerLight)
                    ProfileKeyValue("Language", "English")
                }
            }

            // 5. Referral & Earnings Amber CTA
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .minimumInteractiveComponentSize()
                    .shadow(3.dp, RoundedCornerShape(16.dp))
                    .clip(RoundedCornerShape(16.dp))
                    .background(amberPrimaryBrush())
                    .clickable(onClick = onReferralClick),
                contentAlignment = Alignment.Center,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(Icons.Rounded.GroupAdd, null, tint = InkDark, modifier = Modifier.size(20.dp))
                    Text(
                        text = "Referral & Earnings",
                        fontFamily = PoppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = InkDark,
                    )
                }
            }

            // 6. Admin Console Entry Card + Action Rows
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = Color(0xFF0F172A),
                shadowElevation = 3.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .clickable(onClick = onOpenAdminPanel)
                    .testTag("profile_open_admin_button"),
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(amberPrimaryBrush()),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(Icons.Rounded.AdminPanelSettings, null, tint = InkDark, modifier = Modifier.size(22.dp))
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Admin Console",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = SurfaceWhite,
                        )
                        Text(
                            text = "Manage products, stock, deposits & users",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF94A3B8),
                        )
                    }
                    Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, null, tint = AmberLight)
                }
            }

            ProfileActionTile(
                icon = Icons.Rounded.Description,
                title = "Purchase History (${orders.size})",
                subtitle = "View delivered products & files",
                onClick = {
                    val first = orders.firstOrNull()
                    if (first != null) onOpenOrder(first) else onReferralClick()
                },
            )
            ProfileActionTile(
                icon = Icons.Rounded.Speed,
                title = "MB Checker",
                subtitle = "Check remaining proxy traffic",
                onClick = onOpenMbChecker,
            )
            ProfileActionTile(
                icon = Icons.Rounded.SupportAgent,
                title = "Live Support",
                subtitle = "24/7 Telegram desk assistance",
                onClick = onOpenSupport,
            )
        }
    }
}

@Composable
private fun ProfileStatBox(
    value: String,
    label: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = SurfaceWhite,
        shadowElevation = 1.dp,
        modifier = modifier.border(1.dp, SoftBorder, RoundedCornerShape(16.dp)),
    ) {
        Column(
            modifier = Modifier.padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = value,
                fontFamily = PoppinsFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = AmberActiveText,
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = InkMuted,
            )
        }
    }
}

@Composable
private fun PreferenceIconBox(icon: ImageVector) {
    Box(
        modifier = Modifier
            .size(36.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(Color(0xFFE7F3F5)),
        contentAlignment = Alignment.Center,
    ) {
        Icon(icon, null, tint = InkDark, modifier = Modifier.size(18.dp))
    }
}

@Composable
private fun ProfileKeyValue(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = InkMuted)
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = InkDark,
        )
    }
}

@Composable
private fun ProfileActionTile(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = SurfaceWhite,
        shadowElevation = 1.dp,
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, SoftBorder, RoundedCornerShape(18.dp))
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            PreferenceIconBox(icon)
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = InkDark)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = InkMuted)
            }
            Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, null, tint = InkMuted)
        }
    }
}
