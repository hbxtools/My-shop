package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AdminDepositRequest
import com.example.data.AdminOrderStatus
import com.example.data.AdminTab
import com.example.data.AdminUserAccount
import com.example.data.BottomNavTab
import com.example.data.CurrencyDisplay
import com.example.data.DepositMethod
import com.example.data.DepositRequestStatus
import com.example.data.ExportFileFormat
import com.example.data.MailProduct
import com.example.data.MbCheckerMode
import com.example.data.OrderRecord
import com.example.data.ProxyProvider
import com.example.data.SampleShopCatalog
import com.example.data.ShopNotification
import com.example.data.SmsServiceCategory
import com.example.data.SmsServiceItem
import com.example.data.SmsSortMode
import com.example.data.StoreCategory
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.max
import kotlin.math.min

data class MbCheckResult(
    val entry: String,
    val status: String,
    val isLive: Boolean,
)

data class ShopUiState(
    val isLoadingSplash: Boolean = true,
    val splashProgress: Int = 25,
    val selectedTab: BottomNavTab = BottomNavTab.HOME,
    val isViewingProductDetails: Boolean = false,
    val isAdminPanelOpen: Boolean = false,
    val selectedAdminTab: AdminTab = AdminTab.OVERVIEW,
    val isInstantDeliveryEnabled: Boolean = true,
    val isFlashPromoVisible: Boolean = true,
    val products: List<MailProduct> = SampleShopCatalog.products,
    val selectedProductId: String = "hotmail_trusted_v1",
    val searchQuery: String = "",
    val selectedCategory: StoreCategory = StoreCategory.ALL,
    val quantity: Int = 1,
    val selectedFormat: ExportFileFormat = ExportFileFormat.EXCEL_CSV,
    val favoriteProductIds: Set<String> = emptySet(),
    val walletBalanceBdt: Double = 11.83,
    val totalOrdersCount: Int = 9,
    val totalSpentBdt: Double = 153.17,
    val cancelledOrdersCount: Int = 2,
    val currencyDisplay: CurrencyDisplay = CurrencyDisplay.BDT,
    val darkThemePreview: Boolean = false,
    val notifications: List<ShopNotification> = SampleShopCatalog.initialNotifications,
    val showNotificationsSheet: Boolean = false,
    val showSupportDialog: Boolean = false,
    val latestOrder: OrderRecord? = null,
    val orderHistory: List<OrderRecord> = SampleShopCatalog.initialOrders,
    // Admin datasets
    val adminDepositRequests: List<AdminDepositRequest> = SampleShopCatalog.initialDepositRequests,
    val adminUsers: List<AdminUserAccount> = SampleShopCatalog.initialUsers,
    // Num & Mail screen state
    val numMailIsSms: Boolean = true,
    val numMailBrowseTab: Boolean = true,
    val smsSearchQuery: String = "",
    val smsCategory: SmsServiceCategory = SmsServiceCategory.ALL,
    val smsSortMode: SmsSortMode = SmsSortMode.POPULAR,
    val smsServices: List<SmsServiceItem> = SampleShopCatalog.smsServices,
    val bookedSmsOrders: List<String> = emptyList(),
    // Deposit screen state
    val depositMethods: List<DepositMethod> = SampleShopCatalog.depositMethods,
    val selectedDepositMethodId: String = "bkash",
    val selectedDepositAmount: Double = 100.0,
    // MB Checker screen state
    val mbCheckerMode: MbCheckerMode = MbCheckerMode.MB_CHECK,
    val proxyProviders: List<ProxyProvider> = SampleShopCatalog.proxyProviders,
    val selectedProxyProviderId: String = "h143",
    val mbCheckInput: String = "",
    val mbCheckResults: List<MbCheckResult> = emptyList(),
    val snackbarMessage: String? = null,
) {
    val selectedProduct: MailProduct
        get() = products.firstOrNull { it.id == selectedProductId } ?: products.first()

    val isCurrentFavorite: Boolean
        get() = favoriteProductIds.contains(selectedProduct.id)

    val unreadNotificationCount: Int
        get() = notifications.count { it.isUnread }

    val totalPriceBdt: Double
        get() = selectedProduct.unitPrice * quantity

    val activeProducts: List<MailProduct>
        get() = products.filter { it.isActive }

    val filteredProducts: List<MailProduct>
        get() = activeProducts.filter { product ->
            val matchesQuery = searchQuery.isBlank() ||
                product.name.contains(searchQuery, ignoreCase = true) ||
                product.brandLabel.contains(searchQuery, ignoreCase = true) ||
                product.categoryBadge.contains(searchQuery, ignoreCase = true)
            val matchesCategory = selectedCategory == StoreCategory.ALL || product.category == selectedCategory
            matchesQuery && matchesCategory
        }

    val filteredSmsServices: List<SmsServiceItem>
        get() {
            val base = smsServices.filter { svc ->
                val matchesQ = smsSearchQuery.isBlank() || svc.name.contains(smsSearchQuery, ignoreCase = true)
                val matchesCat = smsCategory == SmsServiceCategory.ALL || svc.category == smsCategory
                matchesQ && matchesCat
            }
            return when (smsSortMode) {
                SmsSortMode.POPULAR -> base
                SmsSortMode.CHEAPEST -> base.sortedBy { it.minPrice }
                SmsSortMode.MOST_STOCK -> base.sortedByDescending { it.availableCount }
            }
        }

    val totalStoreRevenueBdt: Double
        get() = totalSpentBdt + orderHistory.filter { it.status == AdminOrderStatus.DELIVERED }.sumOf { it.totalPaidBdt }

    val pendingDepositsCount: Int
        get() = adminDepositRequests.count { it.status == DepositRequestStatus.PENDING }
}

class ShopViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ShopUiState())
    val uiState: StateFlow<ShopUiState> = _uiState.asStateFlow()

    val quickSelectQuantities = listOf(1, 5, 10, 25, 50, 100)

    init {
        viewModelScope.launch {
            val stages = listOf(38, 72, 100)
            for (progress in stages) {
                delay(190)
                _uiState.update { it.copy(splashProgress = progress) }
            }
            delay(140)
            _uiState.update { it.copy(isLoadingSplash = false) }
        }
    }

    fun skipSplash() {
        _uiState.update { it.copy(isLoadingSplash = false, splashProgress = 100) }
    }

    fun selectTab(tab: BottomNavTab) {
        _uiState.update { state ->
            state.copy(
                selectedTab = tab,
                isViewingProductDetails = false,
                isAdminPanelOpen = false,
            )
        }
    }

    fun openProductDetails(productId: String) {
        _uiState.update { state ->
            val target = state.products.firstOrNull { it.id == productId } ?: return@update state
            state.copy(
                selectedProductId = productId,
                isViewingProductDetails = true,
                isAdminPanelOpen = false,
                quantity = min(max(1, state.quantity), max(1, target.stockCount)),
            )
        }
    }

    fun navigateBackFromProductDetails() {
        _uiState.update { it.copy(isViewingProductDetails = false) }
    }

    // Admin Panel Navigation & Controls
    fun openAdminPanel() {
        _uiState.update {
            it.copy(
                isAdminPanelOpen = true,
                isViewingProductDetails = false,
            )
        }
    }

    fun closeAdminPanel() {
        _uiState.update { it.copy(isAdminPanelOpen = false) }
    }

    fun selectAdminTab(tab: AdminTab) {
        _uiState.update { it.copy(selectedAdminTab = tab) }
    }

    fun toggleInstantDelivery(enabled: Boolean) {
        _uiState.update {
            it.copy(
                isInstantDeliveryEnabled = enabled,
                snackbarMessage = if (enabled) "Instant Telegram delivery enabled" else "Manual order review mode enabled",
            )
        }
    }

    fun toggleFlashPromo(visible: Boolean) {
        _uiState.update { it.copy(isFlashPromoVisible = visible) }
    }

    fun addNewProduct(
        name: String,
        brand: String,
        category: StoreCategory,
        unitPrice: Double,
        stockCount: Int,
        badgeTag: String,
    ) {
        val cleanName = name.trim()
        if (cleanName.isEmpty() || unitPrice <= 0.0) {
            _uiState.update { it.copy(snackbarMessage = "Enter a valid product name and price") }
            return
        }
        val cleanBrand = brand.trim().ifEmpty { cleanName.substringBefore(" ") }
        val newProduct = MailProduct(
            id = "prod_${System.currentTimeMillis()}",
            name = cleanName,
            brandLabel = cleanBrand,
            category = if (category == StoreCategory.ALL) StoreCategory.EMAIL else category,
            categoryBadge = if (category == StoreCategory.ALL) "Email" else category.label,
            unitPrice = unitPrice,
            badgeTag = badgeTag.trim().ifEmpty { null },
            stockCount = max(1, stockCount),
            stockShortLabel = formatShortStock(max(1, stockCount)),
            soldCount = 0,
            soldShortLabel = "0 sold",
            deliveryType = if (_uiState.value.isInstantDeliveryEnabled) "Instant" else "Queue",
            recoveryStatus = "Verified Stock",
            region = "Global Mix",
            isActive = true,
        )
        _uiState.update { state ->
            state.copy(
                products = listOf(newProduct) + state.products,
                snackbarMessage = "Added \"$cleanName\" to VoltMail Store",
            )
        }
    }

    fun updateProduct(
        productId: String,
        newPrice: Double,
        newStock: Int,
        isActive: Boolean,
    ) {
        if (newPrice <= 0.0) return
        _uiState.update { state ->
            val updated = state.products.map { item ->
                if (item.id == productId) {
                    val safeStock = max(0, newStock)
                    item.copy(
                        unitPrice = newPrice,
                        stockCount = safeStock,
                        stockShortLabel = formatShortStock(safeStock),
                        isActive = isActive,
                    )
                } else {
                    item
                }
            }
            state.copy(
                products = updated,
                snackbarMessage = "Product updated",
            )
        }
    }

    fun restockProduct(productId: String, deltaStock: Int) {
        _uiState.update { state ->
            val updated = state.products.map { item ->
                if (item.id == productId) {
                    val nextStock = max(0, item.stockCount + deltaStock)
                    item.copy(
                        stockCount = nextStock,
                        stockShortLabel = formatShortStock(nextStock),
                    )
                } else {
                    item
                }
            }
            state.copy(
                products = updated,
                snackbarMessage = "Added +$deltaStock pcs to stock",
            )
        }
    }

    fun deleteProduct(productId: String) {
        _uiState.update { state ->
            if (state.products.size <= 1) {
                return@update state.copy(snackbarMessage = "At least one product must remain in store")
            }
            val remaining = state.products.filterNot { it.id == productId }
            val safeSelectedId = if (state.selectedProductId == productId) remaining.first().id else state.selectedProductId
            state.copy(
                products = remaining,
                selectedProductId = safeSelectedId,
                snackbarMessage = "Product removed from catalog",
            )
        }
    }

    fun updateOrderStatus(orderId: String, newStatus: AdminOrderStatus) {
        _uiState.update { state ->
            val updated = state.orderHistory.map { order ->
                if (order.orderId == orderId) order.copy(status = newStatus) else order
            }
            state.copy(
                orderHistory = updated,
                snackbarMessage = "Order $orderId marked ${newStatus.label}",
            )
        }
    }

    fun handleDepositRequest(requestId: String, approve: Boolean) {
        _uiState.update { state ->
            val req = state.adminDepositRequests.firstOrNull { it.id == requestId } ?: return@update state
            if (req.status != DepositRequestStatus.PENDING) return@update state

            val updatedRequests = state.adminDepositRequests.map { item ->
                if (item.id == requestId) {
                    item.copy(status = if (approve) DepositRequestStatus.APPROVED else DepositRequestStatus.REJECTED)
                } else {
                    item
                }
            }

            var nextBalance = state.walletBalanceBdt
            val updatedUsers = state.adminUsers.map { user ->
                if (approve && user.username == req.username) {
                    val updatedBal = user.balanceBdt + req.amountBdt
                    if (user.username == "@rasibhasan00009") {
                        nextBalance = updatedBal
                    }
                    user.copy(balanceBdt = updatedBal)
                } else {
                    user
                }
            }

            state.copy(
                adminDepositRequests = updatedRequests,
                adminUsers = updatedUsers,
                walletBalanceBdt = nextBalance,
                snackbarMessage = if (approve) {
                    "Approved ৳${formatAmount(req.amountBdt)} for ${req.username}"
                } else {
                    "Rejected deposit ${req.trxId}"
                },
            )
        }
    }

    fun adjustUserBalance(userId: String, deltaBdt: Double) {
        _uiState.update { state ->
            var nextWalletBalance = state.walletBalanceBdt
            val updatedUsers = state.adminUsers.map { user ->
                if (user.id == userId) {
                    val nextBal = max(0.0, user.balanceBdt + deltaBdt)
                    if (user.username == "@rasibhasan00009") {
                        nextWalletBalance = nextBal
                    }
                    user.copy(balanceBdt = nextBal)
                } else {
                    user
                }
            }
            state.copy(
                adminUsers = updatedUsers,
                walletBalanceBdt = nextWalletBalance,
                snackbarMessage = "Updated user wallet balance",
            )
        }
    }

    fun toggleUserVerified(userId: String) {
        _uiState.update { state ->
            val updated = state.adminUsers.map { user ->
                if (user.id == userId) user.copy(isVerified = !user.isVerified) else user
            }
            state.copy(adminUsers = updated)
        }
    }

    fun sendAdminBroadcast(title: String, message: String) {
        val cleanTitle = title.trim()
        val cleanMsg = message.trim()
        if (cleanTitle.isEmpty() || cleanMsg.isEmpty()) {
            _uiState.update { it.copy(snackbarMessage = "Enter broadcast title and message") }
            return
        }
        val newNotice = ShopNotification(
            id = "admin_${System.currentTimeMillis()}",
            title = cleanTitle,
            message = cleanMsg,
            timeAgo = "Just now",
            isUnread = true,
        )
        _uiState.update { state ->
            state.copy(
                notifications = listOf(newNotice) + state.notifications,
                snackbarMessage = "Broadcast sent to all VoltMail users",
            )
        }
    }

    // Storefront Actions
    fun updateSearchQuery(query: String) {
        _uiState.update { state ->
            state.copy(
                searchQuery = query,
                isViewingProductDetails = if (query.isNotBlank()) false else state.isViewingProductDetails,
                selectedTab = if (query.isNotBlank()) BottomNavTab.HOME else state.selectedTab,
            )
        }
    }

    fun selectCategory(category: StoreCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun incrementQuantity() {
        _uiState.update { state ->
            val maxStock = state.selectedProduct.stockCount
            state.copy(quantity = min(state.quantity + 1, maxStock))
        }
    }

    fun decrementQuantity() {
        _uiState.update { state ->
            state.copy(quantity = max(1, state.quantity - 1))
        }
    }

    fun selectQuantity(value: Int) {
        _uiState.update { state ->
            state.copy(quantity = min(max(1, value), max(1, state.selectedProduct.stockCount)))
        }
    }

    fun selectFileFormat(format: ExportFileFormat) {
        _uiState.update { it.copy(selectedFormat = format) }
    }

    fun toggleFavorite(productId: String = _uiState.value.selectedProductId) {
        _uiState.update { state ->
            val updated = state.favoriteProductIds.toMutableSet()
            val added = if (updated.contains(productId)) {
                updated.remove(productId)
                false
            } else {
                updated.add(productId)
                true
            }
            state.copy(
                favoriteProductIds = updated,
                snackbarMessage = if (added) "Saved to favorites" else "Removed from favorites",
            )
        }
    }

    fun toggleNotificationsSheet(show: Boolean) {
        _uiState.update { it.copy(showNotificationsSheet = show) }
    }

    fun toggleSupportDialog(show: Boolean) {
        _uiState.update { it.copy(showSupportDialog = show) }
    }

    fun markAllNotificationsRead() {
        _uiState.update { state ->
            state.copy(
                notifications = state.notifications.map { it.copy(isUnread = false) },
                snackbarMessage = "All notifications marked as read",
            )
        }
    }

    fun buyNow() {
        _uiState.update { state ->
            val product = state.selectedProduct
            val qty = state.quantity
            val totalBdt = product.unitPrice * qty
            if (product.stockCount < qty) {
                return@update state.copy(snackbarMessage = "Insufficient stock available")
            }
            if (state.walletBalanceBdt < totalBdt) {
                return@update state.copy(
                    snackbarMessage = "Insufficient balance (${formatCurrency(state.walletBalanceBdt, state.currencyDisplay)}). Please deposit funds.",
                )
            }

            val orderNumber = "VM-${1042 + state.orderHistory.size}"
            val sampleLines = buildSampleExport(product, qty, state.selectedFormat)
            val newStatus = if (state.isInstantDeliveryEnabled) AdminOrderStatus.DELIVERED else AdminOrderStatus.PENDING
            val newOrder = OrderRecord(
                orderId = orderNumber,
                productName = product.name,
                customerUsername = "@rasibhasan00009",
                quantity = qty,
                format = state.selectedFormat,
                totalPaidBdt = totalBdt,
                timestampLabel = "Just now",
                samplePayload = sampleLines,
                status = newStatus,
            )

            val updatedProducts = state.products.map { item ->
                if (item.id == product.id) {
                    val nextStock = max(0, item.stockCount - qty)
                    val nextSold = item.soldCount + qty
                    item.copy(
                        stockCount = nextStock,
                        stockShortLabel = formatShortStock(nextStock),
                        soldCount = nextSold,
                        soldShortLabel = formatShortSold(nextSold),
                    )
                } else {
                    item
                }
            }

            val nextBalance = state.walletBalanceBdt - totalBdt
            val updatedUsers = state.adminUsers.map { user ->
                if (user.username == "@rasibhasan00009") {
                    user.copy(balanceBdt = nextBalance, ordersCount = user.ordersCount + 1)
                } else {
                    user
                }
            }

            state.copy(
                products = updatedProducts,
                adminUsers = updatedUsers,
                walletBalanceBdt = nextBalance,
                totalOrdersCount = state.totalOrdersCount + 1,
                totalSpentBdt = state.totalSpentBdt + totalBdt,
                latestOrder = newOrder,
                orderHistory = listOf(newOrder) + state.orderHistory,
            )
        }
    }

    fun dismissOrderModal() {
        _uiState.update { it.copy(latestOrder = null) }
    }

    // Num & Mail Actions
    fun setNumMailMode(isSms: Boolean) {
        _uiState.update { it.copy(numMailIsSms = isSms) }
    }

    fun setNumMailBrowseTab(isBrowse: Boolean) {
        _uiState.update { it.copy(numMailBrowseTab = isBrowse) }
    }

    fun updateSmsSearch(query: String) {
        _uiState.update { it.copy(smsSearchQuery = query) }
    }

    fun selectSmsCategory(category: SmsServiceCategory) {
        _uiState.update { it.copy(smsCategory = category) }
    }

    fun selectSmsSort(sortMode: SmsSortMode) {
        _uiState.update { it.copy(smsSortMode = sortMode) }
    }

    fun orderSmsService(service: SmsServiceItem) {
        _uiState.update { state ->
            val price = service.minPrice
            if (state.walletBalanceBdt < price) {
                return@update state.copy(
                    snackbarMessage = "Need ${formatCurrency(price, state.currencyDisplay)} for ${service.name}. Tap Deposit!",
                )
            }
            val fakeNumber = "+880 17${(10000000..99999999).random()}"
            val entry = "${service.name} • $fakeNumber (Waiting for OTP)"
            val nextBalance = state.walletBalanceBdt - price
            val updatedUsers = state.adminUsers.map { user ->
                if (user.username == "@rasibhasan00009") user.copy(balanceBdt = nextBalance, ordersCount = user.ordersCount + 1)
                else user
            }
            state.copy(
                walletBalanceBdt = nextBalance,
                adminUsers = updatedUsers,
                totalOrdersCount = state.totalOrdersCount + 1,
                totalSpentBdt = state.totalSpentBdt + price,
                bookedSmsOrders = listOf(entry) + state.bookedSmsOrders,
                numMailBrowseTab = false,
                snackbarMessage = "Assigned $fakeNumber for ${service.name}",
            )
        }
    }

    // Deposit Actions
    fun selectDepositMethod(methodId: String) {
        _uiState.update { it.copy(selectedDepositMethodId = methodId) }
    }

    fun selectDepositAmount(amount: Double) {
        _uiState.update { it.copy(selectedDepositAmount = amount) }
    }

    fun confirmDeposit() {
        _uiState.update { state ->
            val methodName = state.depositMethods
                .firstOrNull { it.id == state.selectedDepositMethodId }?.name ?: "Mobile Banking"
            val amount = state.selectedDepositAmount
            val nextBalance = state.walletBalanceBdt + amount
            val updatedUsers = state.adminUsers.map { user ->
                if (user.username == "@rasibhasan00009") user.copy(balanceBdt = nextBalance) else user
            }
            val approvedRecord = AdminDepositRequest(
                id = "dep_${System.currentTimeMillis()}",
                username = "@rasibhasan00009",
                methodName = methodName,
                trxId = "VM${(100000..999999).random()}",
                amountBdt = amount,
                timeAgo = "Just now",
                status = DepositRequestStatus.APPROVED,
            )
            state.copy(
                walletBalanceBdt = nextBalance,
                adminUsers = updatedUsers,
                adminDepositRequests = listOf(approvedRecord) + state.adminDepositRequests,
                snackbarMessage = "Added ৳${formatAmount(amount)} via $methodName",
            )
        }
    }

    // MB Checker Actions
    fun selectMbMode(mode: MbCheckerMode) {
        _uiState.update { it.copy(mbCheckerMode = mode, mbCheckResults = emptyList()) }
    }

    fun selectProxyProvider(providerId: String) {
        _uiState.update { it.copy(selectedProxyProviderId = providerId) }
    }

    fun updateMbCheckInput(text: String) {
        _uiState.update { it.copy(mbCheckInput = text) }
    }

    fun pasteSampleProxies() {
        val sample = when (_uiState.value.mbCheckerMode) {
            MbCheckerMode.MB_CHECK -> "192.168.10.24:8080:user01:pass99\n45.89.112.14:9000:h143_u2:secret22\n103.42.90.11:8000:bad_auth:000"
            MbCheckerMode.OUTLOOK_CODE -> "aged_36m@outlook.com:VmS#912!\nwarm_box@hotmail.com:VmS#441!"
            MbCheckerMode.GMAIL_CODE -> "linkedin_v2@gmail.com:Pass#881!\nverified_acc@gmail.com:Pass#304!"
            MbCheckerMode.OTP_MAIL -> "meta_bot_01@hotmail.com\nfb_otp_99@outlook.com"
        }
        _uiState.update { it.copy(mbCheckInput = sample) }
    }

    fun clearMbInput() {
        _uiState.update { it.copy(mbCheckInput = "", mbCheckResults = emptyList()) }
    }

    fun runMbCheck() {
        _uiState.update { state ->
            val lines = state.mbCheckInput.lines().map { it.trim() }.filter { it.isNotEmpty() }.take(20)
            if (lines.isEmpty()) {
                return@update state.copy(snackbarMessage = "Paste at least 1 item (or tap Paste)")
            }
            val results = lines.mapIndexed { idx, line ->
                val isLive = idx % 3 != 2
                val statusText = when (state.mbCheckerMode) {
                    MbCheckerMode.MB_CHECK -> if (isLive) "1.84 GB left • Fast" else "Expired / Timeout"
                    MbCheckerMode.OUTLOOK_CODE -> if (isLive) "OTP: 482910 (Fresh)" else "No recent mail"
                    MbCheckerMode.GMAIL_CODE -> if (isLive) "OTP: 773104 (Verified)" else "Session expired"
                    MbCheckerMode.OTP_MAIL -> if (isLive) "Inbox Active" else "Locked"
                }
                MbCheckResult(entry = line, status = statusText, isLive = isLive)
            }
            state.copy(mbCheckResults = results)
        }
    }

    // Profile Preferences
    fun setCurrencyDisplay(currency: CurrencyDisplay) {
        _uiState.update { it.copy(currencyDisplay = currency) }
    }

    fun toggleDarkThemePreview(enabled: Boolean) {
        _uiState.update {
            it.copy(
                darkThemePreview = enabled,
                snackbarMessage = if (enabled) "Light theme locked for optimal contrast" else "Light theme active",
            )
        }
    }

    fun clearSnackbar() {
        _uiState.update { it.copy(snackbarMessage = null) }
    }

    private fun buildSampleExport(
        product: MailProduct,
        quantity: Int,
        format: ExportFileFormat,
    ): String {
        val previewCount = min(quantity, 4)
        val domain = when {
            product.id.contains("hotmail") -> "hotmail.com"
            product.id.contains("outlook") -> "outlook.com"
            product.id.contains("gmail") -> "gmail.com"
            else -> "voltmail.io"
        }
        val rows = (1..previewCount).map { idx ->
            val user = "${product.brandLabel.lowercase().replace(" ", "")}_v1_${100 + idx}@$domain"
            val pass = "VmS#${8390 + idx * 17}!"
            if (format == ExportFileFormat.TXT) {
                "$user:$pass"
            } else {
                "$user,$pass,${product.recoveryStatus},${product.region}"
            }
        }
        val header = if (format == ExportFileFormat.EXCEL_CSV) {
            listOf("email,password,status,region") + rows
        } else {
            rows
        }
        val footer = if (quantity > previewCount) {
            "\n... (+${quantity - previewCount} more items in ${format.extension} file)"
        } else {
            ""
        }
        return header.joinToString("\n") + footer
    }

    private fun formatShortStock(stock: Int): String = when {
        stock >= 1000 -> "${stock / 1000}k PCS"
        else -> "$stock PCS"
    }

    private fun formatShortSold(sold: Int): String = when {
        sold >= 1000 -> String.format(Locale.US, "%.1fk sold", sold / 1000.0)
        else -> "$sold sold"
    }
}

fun formatNumber(value: Int): String =
    NumberFormat.getNumberInstance(Locale.US).format(value)

fun formatAmount(value: Double): String =
    String.format(Locale.US, "%.2f", value)

fun formatCurrency(bdtAmount: Double, currency: CurrencyDisplay): String {
    val converted = bdtAmount * currency.rateFromBdt
    return if (currency == CurrencyDisplay.USDT) {
        String.format(Locale.US, "$%.3f", converted)
    } else {
        "৳${formatAmount(converted)}"
    }
}
