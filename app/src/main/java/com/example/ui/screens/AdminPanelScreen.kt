package com.example.ui.screens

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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.People
import androidx.compose.material.icons.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.Speed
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.AdminDepositRequest
import com.example.data.AdminOrderStatus
import com.example.data.AdminTab
import com.example.data.AdminUserAccount
import com.example.data.CurrencyDisplay
import com.example.data.DepositRequestStatus
import com.example.data.MailProduct
import com.example.data.OrderRecord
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
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMuted
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianDark
import com.example.ui.theme.PoppinsFontFamily
import com.example.ui.theme.SoftBorder
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.amberPrimaryBrush
import com.example.ui.theme.mintBackgroundBrush
import com.example.ui.theme.obsidianHeroBrush
import com.example.viewmodel.ShopUiState
import com.example.viewmodel.formatAmount
import com.example.viewmodel.formatCurrency
import com.example.viewmodel.formatNumber

@Composable
fun AdminPanelScreen(
    uiState: ShopUiState,
    onCloseAdmin: () -> Unit,
    onSelectAdminTab: (AdminTab) -> Unit,
    onToggleInstantDelivery: (Boolean) -> Unit,
    onToggleFlashPromo: (Boolean) -> Unit,
    onAddProduct: (String, String, StoreCategory, Double, Int, String) -> Unit,
    onUpdateProduct: (String, Double, Int, Boolean) -> Unit,
    onRestockProduct: (String, Int) -> Unit,
    onDeleteProduct: (String) -> Unit,
    onUpdateOrderStatus: (String, AdminOrderStatus) -> Unit,
    onHandleDepositRequest: (String, Boolean) -> Unit,
    onAdjustUserBalance: (String, Double) -> Unit,
    onToggleUserVerified: (String) -> Unit,
    onSendBroadcast: (String, String) -> Unit,
) {
    var showAddProductDialog by remember { mutableStateOf(false) }
    var editingProduct by remember { mutableStateOf<MailProduct?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(mintBackgroundBrush),
    ) {
        // Obsidian Admin Header
        Surface(
            color = ObsidianDark,
            shadowElevation = 6.dp,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.White.copy(alpha = 0.1f))
                            .clickable(onClick = onCloseAdmin)
                            .padding(horizontal = 10.dp, vertical = 7.dp)
                            .testTag("admin_back_button"),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowLeft,
                            contentDescription = "Back to Store",
                            tint = SurfaceWhite,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(
                            text = "Store",
                            style = MaterialTheme.typography.labelLarge,
                            fontSize = 13.sp,
                            color = SurfaceWhite,
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AdminPanelSettings,
                            contentDescription = null,
                            tint = AmberLight,
                            modifier = Modifier.size(20.dp),
                        )
                        Text(
                            text = "VoltMail Admin",
                            fontFamily = PoppinsFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = SurfaceWhite,
                        )
                    }

                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(EmeraldGreen.copy(alpha = 0.2f))
                            .padding(horizontal = 10.dp, vertical = 4.dp),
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
                            text = "LIVE",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = EmeraldBg,
                        )
                    }
                }

                // Admin Tab Strip
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    AdminTab.entries.forEach { tab ->
                        val isSelected = tab == uiState.selectedAdminTab
                        val icon: ImageVector = when (tab) {
                            AdminTab.OVERVIEW -> Icons.Rounded.Speed
                            AdminTab.PRODUCTS -> Icons.Rounded.Inventory2
                            AdminTab.ORDERS -> Icons.Rounded.ReceiptLong
                            AdminTab.USERS -> Icons.Rounded.People
                        }
                        Row(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(14.dp))
                                .then(
                                    if (isSelected) Modifier.background(amberPrimaryBrush())
                                    else Modifier.background(Color.White.copy(alpha = 0.08f)),
                                )
                                .clickable { onSelectAdminTab(tab) }
                                .padding(horizontal = 14.dp, vertical = 8.dp)
                                .testTag("admin_tab_${tab.name.lowercase()}"),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = tab.label,
                                tint = if (isSelected) InkDark else Color(0xFFCBD5E1),
                                modifier = Modifier.size(16.dp),
                            )
                            Text(
                                text = tab.label,
                                style = MaterialTheme.typography.labelLarge,
                                fontSize = 13.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) InkDark else Color(0xFFCBD5E1),
                            )
                        }
                    }
                }
            }
        }

        // Scrollable Tab Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 620.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                when (uiState.selectedAdminTab) {
                    AdminTab.OVERVIEW -> AdminOverviewSection(
                        uiState = uiState,
                        onToggleInstantDelivery = onToggleInstantDelivery,
                        onToggleFlashPromo = onToggleFlashPromo,
                        onJumpToOrders = { onSelectAdminTab(AdminTab.ORDERS) },
                        onJumpToProducts = { onSelectAdminTab(AdminTab.PRODUCTS) },
                    )
                    AdminTab.PRODUCTS -> AdminProductsSection(
                        products = uiState.products,
                        currency = uiState.currencyDisplay,
                        onOpenAddDialog = { showAddProductDialog = true },
                        onEditProduct = { editingProduct = it },
                        onRestockProduct = onRestockProduct,
                        onDeleteProduct = onDeleteProduct,
                    )
                    AdminTab.ORDERS -> AdminOrdersAndDepositsSection(
                        orders = uiState.orderHistory,
                        deposits = uiState.adminDepositRequests,
                        currency = uiState.currencyDisplay,
                        onUpdateOrderStatus = onUpdateOrderStatus,
                        onHandleDepositRequest = onHandleDepositRequest,
                    )
                    AdminTab.USERS -> AdminUsersAndBroadcastSection(
                        users = uiState.adminUsers,
                        currency = uiState.currencyDisplay,
                        onAdjustBalance = onAdjustUserBalance,
                        onToggleVerified = onToggleUserVerified,
                        onSendBroadcast = onSendBroadcast,
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

    if (showAddProductDialog) {
        AddProductModal(
            onDismiss = { showAddProductDialog = false },
            onSave = { name, brand, cat, price, stock, tag ->
                onAddProduct(name, brand, cat, price, stock, tag)
                showAddProductDialog = false
            },
        )
    }

    val productToEdit = editingProduct
    if (productToEdit != null) {
        EditProductModal(
            product = productToEdit,
            onDismiss = { editingProduct = null },
            onSave = { price, stock, active ->
                onUpdateProduct(productToEdit.id, price, stock, active)
                editingProduct = null
            },
        )
    }
}

@Composable
private fun AdminOverviewSection(
    uiState: ShopUiState,
    onToggleInstantDelivery: (Boolean) -> Unit,
    onToggleFlashPromo: (Boolean) -> Unit,
    onJumpToOrders: () -> Unit,
    onJumpToProducts: () -> Unit,
) {
    // Obsidian Revenue Hero
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(22.dp))
            .clip(RoundedCornerShape(22.dp))
            .background(obsidianHeroBrush)
            .border(1.dp, ObsidianBorder, RoundedCornerShape(22.dp))
            .padding(18.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "TOTAL STORE REVENUE",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFF94A3B8),
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(AmberLight.copy(alpha = 0.2f))
                        .padding(horizontal = 8.dp, vertical = 3.dp),
                ) {
                    Text(
                        text = "+18.4% today",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = AmberLight,
                    )
                }
            }
            Text(
                text = formatCurrency(uiState.totalStoreRevenueBdt, uiState.currencyDisplay),
                fontFamily = PoppinsFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
                color = SurfaceWhite,
            )
            Text(
                text = "${uiState.products.sumOf { it.stockCount }} total units in stock across ${uiState.products.size} packs",
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFFCBD5E1),
            )
        }
    }

    // 2x2 KPI Grid
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        AdminKpiCard(
            label = "Total Orders",
            value = uiState.totalOrdersCount.toString(),
            accent = AmberActiveText,
            onClick = onJumpToOrders,
            modifier = Modifier.weight(1f),
        )
        AdminKpiCard(
            label = "Active Products",
            value = uiState.activeProducts.size.toString(),
            accent = EmeraldDark,
            onClick = onJumpToProducts,
            modifier = Modifier.weight(1f),
        )
    }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        AdminKpiCard(
            label = "Pending Deposits",
            value = uiState.pendingDepositsCount.toString(),
            accent = if (uiState.pendingDepositsCount > 0) BadgeRed else EmeraldDark,
            onClick = onJumpToOrders,
            modifier = Modifier.weight(1f),
        )
        AdminKpiCard(
            label = "Registered Users",
            value = uiState.adminUsers.size.toString(),
            accent = InkDark,
            onClick = {},
            modifier = Modifier.weight(1f),
        )
    }

    // Storefront Controls Card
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
            Text(
                text = "Storefront Controls",
                style = MaterialTheme.typography.titleMedium,
                color = InkDark,
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Instant Telegram Delivery", style = MaterialTheme.typography.titleSmall, color = InkDark)
                    Text("Auto-deliver TXT / CSV immediately on Buy Now", style = MaterialTheme.typography.bodySmall, color = InkMuted)
                }
                Switch(
                    checked = uiState.isInstantDeliveryEnabled,
                    onCheckedChange = onToggleInstantDelivery,
                    colors = SwitchDefaults.colors(checkedThumbColor = InkDark, checkedTrackColor = AmberOrange),
                )
            }
            HorizontalDivider(color = DividerLight)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Home Hero Banner", style = MaterialTheme.typography.titleSmall, color = InkDark)
                    Text("Display VoltMail Pro welcome hero card on Home", style = MaterialTheme.typography.bodySmall, color = InkMuted)
                }
                Switch(
                    checked = uiState.isFlashPromoVisible,
                    onCheckedChange = onToggleFlashPromo,
                    colors = SwitchDefaults.colors(checkedThumbColor = InkDark, checkedTrackColor = AmberOrange),
                )
            }
        }
    }

    // Top Selling Breakdown Bars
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
            Text("Top Selling Velocity", style = MaterialTheme.typography.titleMedium, color = InkDark)
            val topFour = uiState.products.sortedByDescending { it.soldCount }.take(4)
            val maxSold = (topFour.maxOfOrNull { it.soldCount } ?: 1).coerceAtLeast(1)
            topFour.forEach { prod ->
                val ratio = (prod.soldCount.toFloat() / maxSold.toFloat()).coerceIn(0.08f, 1f)
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(prod.name, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold, color = InkDark)
                        Text("${formatNumber(prod.soldCount)} sold", style = MaterialTheme.typography.labelSmall, color = InkMuted)
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(50))
                            .background(DividerLight),
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(ratio)
                                .height(8.dp)
                                .clip(RoundedCornerShape(50))
                                .background(amberPrimaryBrush()),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminKpiCard(
    label: String,
    value: String,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = SurfaceWhite,
        shadowElevation = 1.dp,
        modifier = modifier
            .border(1.dp, SoftBorder, RoundedCornerShape(18.dp))
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(label, style = MaterialTheme.typography.bodySmall, color = InkMuted)
            Text(
                text = value,
                fontFamily = PoppinsFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                color = accent,
            )
        }
    }
}

@Composable
private fun AdminProductsSection(
    products: List<MailProduct>,
    currency: CurrencyDisplay,
    onOpenAddDialog: () -> Unit,
    onEditProduct: (MailProduct) -> Unit,
    onRestockProduct: (String, Int) -> Unit,
    onDeleteProduct: (String) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column {
            Text("Catalog Inventory", style = MaterialTheme.typography.titleLarge, color = InkDark)
            Text("${products.size} products configured", style = MaterialTheme.typography.bodySmall, color = InkMuted)
        }

        Box(
            modifier = Modifier
                .height(42.dp)
                .minimumInteractiveComponentSize()
                .shadow(3.dp, RoundedCornerShape(14.dp))
                .clip(RoundedCornerShape(14.dp))
                .background(amberPrimaryBrush())
                .clickable(onClick = onOpenAddDialog)
                .padding(horizontal = 14.dp)
                .testTag("admin_add_product_button"),
            contentAlignment = Alignment.Center,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Icon(Icons.Rounded.Add, null, tint = InkDark, modifier = Modifier.size(18.dp))
                Text(
                    text = "Add Product",
                    fontFamily = PoppinsFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = InkDark,
                )
            }
        }
    }

    products.forEach { prod ->
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = SurfaceWhite,
            shadowElevation = 2.dp,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, SoftBorder, RoundedCornerShape(18.dp)),
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = prod.name,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = InkDark,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = "${prod.categoryBadge} • ${formatCurrency(prod.unitPrice, currency)} • ${formatNumber(prod.stockCount)} in stock",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkMuted,
                        )
                    }
                    Text(
                        text = if (prod.isActive) "Active" else "Paused",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (prod.isActive) EmeraldDark else BadgeRed,
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(if (prod.isActive) EmeraldBg else Color(0xFFFEE2E2))
                            .padding(horizontal = 9.dp, vertical = 3.dp),
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .height(36.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(AmberTintBg)
                            .border(1.dp, AmberOrange, RoundedCornerShape(10.dp))
                            .clickable { onRestockProduct(prod.id, 100) }
                            .padding(horizontal = 12.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text("+100 Stock", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = AmberActiveText)
                    }

                    Row(
                        modifier = Modifier
                            .height(36.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(DividerLight)
                            .border(1.dp, SoftBorder, RoundedCornerShape(10.dp))
                            .clickable { onEditProduct(prod) }
                            .padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Icon(Icons.Rounded.Edit, null, tint = InkDark, modifier = Modifier.size(14.dp))
                        Text("Edit", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold, color = InkDark)
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFFFEE2E2))
                            .clickable { onDeleteProduct(prod.id) },
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(Icons.Rounded.DeleteOutline, "Delete", tint = BadgeRed, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminOrdersAndDepositsSection(
    orders: List<OrderRecord>,
    deposits: List<AdminDepositRequest>,
    currency: CurrencyDisplay,
    onUpdateOrderStatus: (String, AdminOrderStatus) -> Unit,
    onHandleDepositRequest: (String, Boolean) -> Unit,
) {
    Text("Deposit Requests Queue", style = MaterialTheme.typography.titleLarge, color = InkDark)

    deposits.forEach { dep ->
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = SurfaceWhite,
            shadowElevation = 2.dp,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, SoftBorder, RoundedCornerShape(18.dp)),
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column {
                        Text("${dep.username} • ${dep.methodName}", style = MaterialTheme.typography.titleSmall, color = InkDark)
                        Text("TrxID: ${dep.trxId} • ${dep.timeAgo}", style = MaterialTheme.typography.bodySmall, color = InkMuted)
                    }
                    Text(
                        text = formatCurrency(dep.amountBdt, currency),
                        fontFamily = PoppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = InkDark,
                    )
                }

                if (dep.status == DepositRequestStatus.PENDING) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier
                                .weight(1f)
                                .height(38.dp)
                                .clip(RoundedCornerShape(11.dp))
                                .background(amberPrimaryBrush())
                                .clickable { onHandleDepositRequest(dep.id, true) },
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                        ) {
                            Icon(Icons.Rounded.Check, null, tint = InkDark, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Approve", style = MaterialTheme.typography.labelLarge, fontSize = 13.sp, color = InkDark)
                        }
                        Row(
                            modifier = Modifier
                                .weight(1f)
                                .height(38.dp)
                                .clip(RoundedCornerShape(11.dp))
                                .background(Color(0xFFFEE2E2))
                                .clickable { onHandleDepositRequest(dep.id, false) },
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                        ) {
                            Icon(Icons.Rounded.Close, null, tint = BadgeRed, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Reject", style = MaterialTheme.typography.labelLarge, fontSize = 13.sp, color = BadgeRed)
                        }
                    }
                } else {
                    Text(
                        text = dep.status.label,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (dep.status == DepositRequestStatus.APPROVED) EmeraldDark else BadgeRed,
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(if (dep.status == DepositRequestStatus.APPROVED) EmeraldBg else Color(0xFFFEE2E2))
                            .padding(horizontal = 10.dp, vertical = 4.dp),
                    )
                }
            }
        }
    }

    Text("Recent Customer Orders", style = MaterialTheme.typography.titleLarge, color = InkDark)

    orders.forEach { order ->
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = SurfaceWhite,
            shadowElevation = 2.dp,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, SoftBorder, RoundedCornerShape(18.dp)),
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("${order.orderId} • ${order.productName}", style = MaterialTheme.typography.titleSmall, color = InkDark)
                        Text(
                            "${order.customerUsername} • ${order.quantity} pcs (${order.format.title}) • ${order.timestampLabel}",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkMuted,
                        )
                    }
                    Text(
                        text = formatCurrency(order.totalPaidBdt, currency),
                        fontFamily = PoppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        color = InkDark,
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    AdminOrderStatus.entries.forEach { st ->
                        val selected = st == order.status
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .then(
                                    if (selected) Modifier.background(amberPrimaryBrush())
                                    else Modifier.background(DividerLight).border(1.dp, SoftBorder, RoundedCornerShape(50)),
                                )
                                .clickable { onUpdateOrderStatus(order.orderId, st) }
                                .padding(horizontal = 10.dp, vertical = 5.dp),
                        ) {
                            Text(
                                text = st.label,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                color = InkDark,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminUsersAndBroadcastSection(
    users: List<AdminUserAccount>,
    currency: CurrencyDisplay,
    onAdjustBalance: (String, Double) -> Unit,
    onToggleVerified: (String) -> Unit,
    onSendBroadcast: (String, String) -> Unit,
) {
    var title by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    // Push Broadcast Card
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
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(Icons.Rounded.Campaign, null, tint = AmberActiveText)
                Text("Broadcast Notification", style = MaterialTheme.typography.titleMedium, color = InkDark)
            }
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Announcement title") },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AmberOrange, unfocusedBorderColor = SoftBorder),
                modifier = Modifier.fillMaxWidth(),
            )
            OutlinedTextField(
                value = message,
                onValueChange = { message = it },
                label = { Text("Message to all VoltMail users") },
                minLines = 2,
                maxLines = 4,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AmberOrange, unfocusedBorderColor = SoftBorder),
                modifier = Modifier.fillMaxWidth(),
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp)
                    .clip(RoundedCornerShape(13.dp))
                    .background(amberPrimaryBrush())
                    .clickable {
                        onSendBroadcast(title, message)
                        if (title.isNotBlank() && message.isNotBlank()) {
                            title = ""
                            message = ""
                        }
                    },
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "Push Notification",
                    fontFamily = PoppinsFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = InkDark,
                )
            }
        }
    }

    Text("User Accounts (${users.size})", style = MaterialTheme.typography.titleLarge, color = InkDark)

    users.forEach { user ->
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = SurfaceWhite,
            shadowElevation = 2.dp,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, SoftBorder, RoundedCornerShape(18.dp)),
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                        ) {
                            Text(user.displayName, style = MaterialTheme.typography.titleSmall, color = InkDark)
                            if (user.isVerified) {
                                Icon(Icons.Rounded.Verified, "Verified", tint = Color(0xFF0EA5E9), modifier = Modifier.size(16.dp))
                            }
                        }
                        Text("${user.username} • ${user.ordersCount} orders", style = MaterialTheme.typography.bodySmall, color = InkMuted)
                    }
                    Text(
                        text = formatCurrency(user.balanceBdt, currency),
                        fontFamily = PoppinsFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = AmberActiveText,
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(
                        modifier = Modifier
                            .height(34.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(amberPrimaryBrush())
                            .clickable { onAdjustBalance(user.id, 50.0) }
                            .padding(horizontal = 12.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text("+৳50", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = InkDark)
                    }
                    Box(
                        modifier = Modifier
                            .height(34.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(DividerLight)
                            .border(1.dp, SoftBorder, RoundedCornerShape(10.dp))
                            .clickable { onAdjustBalance(user.id, -50.0) }
                            .padding(horizontal = 12.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text("-৳50", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = InkDark)
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Box(
                        modifier = Modifier
                            .height(34.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (user.isVerified) EmeraldBg else DividerLight)
                            .clickable { onToggleVerified(user.id) }
                            .padding(horizontal = 12.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = if (user.isVerified) "Verified" else "Verify",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (user.isVerified) EmeraldDark else InkMuted,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AddProductModal(
    onDismiss: () -> Unit,
    onSave: (String, String, StoreCategory, Double, Int, String) -> Unit,
) {
    var name by remember { mutableStateOf("") }
    var brand by remember { mutableStateOf("") }
    var category by remember { mutableStateOf(StoreCategory.EMAIL) }
    var priceText by remember { mutableStateOf("1.50") }
    var stockText by remember { mutableStateOf("500") }
    var badge by remember { mutableStateOf("Fresh 2026") }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = SurfaceWhite,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, SoftBorder, RoundedCornerShape(24.dp)),
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text("Add New Product", style = MaterialTheme.typography.titleLarge, color = InkDark)
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Product Name (e.g. Yahoo Aged V2)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = brand,
                    onValueChange = { brand = it },
                    label = { Text("Brand Label") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    listOf(StoreCategory.EMAIL, StoreCategory.SOCIAL, StoreCategory.PROXY, StoreCategory.VPN).forEach { cat ->
                        val selected = cat == category
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .then(
                                    if (selected) Modifier.background(amberPrimaryBrush())
                                    else Modifier.background(DividerLight),
                                )
                                .clickable { category = cat }
                                .padding(horizontal = 12.dp, vertical = 6.dp),
                        ) {
                            Text(cat.label, style = MaterialTheme.typography.labelMedium, color = InkDark)
                        }
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = priceText,
                        onValueChange = { priceText = it },
                        label = { Text("Price (৳)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.weight(1f),
                    )
                    OutlinedTextField(
                        value = stockText,
                        onValueChange = { stockText = it },
                        label = { Text("Stock") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.weight(1f),
                    )
                }
                OutlinedTextField(
                    value = badge,
                    onValueChange = { badge = it },
                    label = { Text("Tag Badge (optional)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(DividerLight)
                            .clickable(onClick = onDismiss),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text("Cancel", style = MaterialTheme.typography.labelLarge, color = InkDark)
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(amberPrimaryBrush())
                            .clickable {
                                val price = priceText.toDoubleOrNull() ?: 1.0
                                val stock = stockText.toIntOrNull() ?: 100
                                onSave(name, brand, category, price, stock, badge)
                            },
                        contentAlignment = Alignment.Center,
                    ) {
                        Text("Create", fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, color = InkDark)
                    }
                }
            }
        }
    }
}

@Composable
private fun EditProductModal(
    product: MailProduct,
    onDismiss: () -> Unit,
    onSave: (Double, Int, Boolean) -> Unit,
) {
    var priceText by remember { mutableStateOf(formatAmount(product.unitPrice)) }
    var stockText by remember { mutableStateOf(product.stockCount.toString()) }
    var isActive by remember { mutableStateOf(product.isActive) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = SurfaceWhite,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, SoftBorder, RoundedCornerShape(24.dp)),
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text("Edit ${product.name}", style = MaterialTheme.typography.titleMedium, color = InkDark)
                OutlinedTextField(
                    value = priceText,
                    onValueChange = { priceText = it },
                    label = { Text("Unit Price (৳)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = stockText,
                    onValueChange = { stockText = it },
                    label = { Text("Stock Count") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text("Visible in Storefront", style = MaterialTheme.typography.titleSmall, color = InkDark)
                    Switch(
                        checked = isActive,
                        onCheckedChange = { isActive = it },
                        colors = SwitchDefaults.colors(checkedThumbColor = InkDark, checkedTrackColor = AmberOrange),
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(DividerLight)
                            .clickable(onClick = onDismiss),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text("Cancel", style = MaterialTheme.typography.labelLarge, color = InkDark)
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(amberPrimaryBrush())
                            .clickable {
                                val p = priceText.toDoubleOrNull() ?: product.unitPrice
                                val s = stockText.toIntOrNull() ?: product.stockCount
                                onSave(p, s, isActive)
                            },
                        contentAlignment = Alignment.Center,
                    ) {
                        Text("Save", fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, color = InkDark)
                    }
                }
            }
        }
    }
}
