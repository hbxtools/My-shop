package com.example.data

enum class BottomNavTab(val label: String) {
    HOME("Home"),
    NUM_AND_MAIL("Num & Mail"),
    DEPOSIT("Deposit"),
    MB_CHECK("MB Check"),
    PROFILE("Profile"),
}

enum class AdminTab(val label: String) {
    OVERVIEW("Overview"),
    PRODUCTS("Products"),
    ORDERS("Orders"),
    USERS("Users"),
}

enum class AdminOrderStatus(val label: String) {
    DELIVERED("Delivered"),
    PENDING("Pending"),
    REFUNDED("Refunded"),
}

enum class DepositRequestStatus(val label: String) {
    PENDING("Pending"),
    APPROVED("Approved"),
    REJECTED("Rejected"),
}

enum class ExportFileFormat(
    val title: String,
    val extension: String,
    val subtitle: String,
) {
    TXT(
        title = "TXT file",
        extension = ".txt",
        subtitle = "One account per line",
    ),
    EXCEL_CSV(
        title = "Excel / CSV",
        extension = ".csv",
        subtitle = "Opens in Excel / Sheets",
    ),
}

enum class StoreCategory(val label: String) {
    ALL("All"),
    EMAIL("Email"),
    PROXY("Proxy"),
    VPN("VPN"),
    SOCIAL("Social"),
}

enum class CurrencyDisplay(val code: String, val symbol: String, val rateFromBdt: Double) {
    BDT("BDT", "৳", 1.0),
    USDT("USDT", "$", 1.0 / 120.0),
}

enum class MbCheckerMode(val label: String) {
    MB_CHECK("MB Check"),
    OUTLOOK_CODE("Outlook Code"),
    GMAIL_CODE("Gmail Code"),
    OTP_MAIL("OTP Mail"),
}

enum class SmsServiceCategory(val label: String) {
    ALL("All"),
    GENERAL("General"),
    SOCIAL("Social"),
    MESSENGER("Messenger"),
}

enum class SmsSortMode(val label: String) {
    POPULAR("Popular"),
    CHEAPEST("Cheapest"),
    MOST_STOCK("Most stock"),
}

data class MailProduct(
    val id: String,
    val name: String,
    val brandLabel: String,
    val category: StoreCategory,
    val categoryBadge: String,
    val unitPrice: Double,
    val originalPrice: Double? = null,
    val discountPercent: Int? = null,
    val badgeTag: String? = null,
    val stockCount: Int,
    val stockShortLabel: String,
    val soldCount: Int,
    val soldShortLabel: String,
    val deliveryType: String,
    val recoveryStatus: String,
    val region: String,
    val countdownLabel: String? = null,
    val isActive: Boolean = true,
)

data class SmsServiceItem(
    val id: String,
    val name: String,
    val category: SmsServiceCategory,
    val minPrice: Double,
    val maxPrice: Double,
    val availableCount: Int,
    val isPopular: Boolean = true,
)

data class ProxyProvider(
    val id: String,
    val name: String,
    val subtitle: String,
    val badgeText: String,
)

data class DepositMethod(
    val id: String,
    val name: String,
    val subtitle: String,
)

data class ShopNotification(
    val id: String,
    val title: String,
    val message: String,
    val timeAgo: String,
    val isUnread: Boolean = true,
)

data class OrderRecord(
    val orderId: String,
    val productName: String,
    val customerUsername: String = "@rasibhasan00009",
    val quantity: Int,
    val format: ExportFileFormat,
    val totalPaidBdt: Double,
    val timestampLabel: String,
    val samplePayload: String,
    val status: AdminOrderStatus = AdminOrderStatus.DELIVERED,
)

data class AdminDepositRequest(
    val id: String,
    val username: String,
    val methodName: String,
    val trxId: String,
    val amountBdt: Double,
    val timeAgo: String,
    val status: DepositRequestStatus = DepositRequestStatus.PENDING,
)

data class AdminUserAccount(
    val id: String,
    val displayName: String,
    val username: String,
    val balanceBdt: Double,
    val ordersCount: Int,
    val isVerified: Boolean,
    val isBanned: Boolean = false,
)

object SampleShopCatalog {
    val products: List<MailProduct> = listOf(
        MailProduct(
            id = "hotmail_trusted_v1",
            name = "Hotmail Trusted V1",
            brandLabel = "Hotmail",
            category = StoreCategory.EMAIL,
            categoryBadge = "Email",
            unitPrice = 0.63,
            stockCount = 9972,
            stockShortLabel = "10k PCS",
            soldCount = 6541,
            soldShortLabel = "6.5k sold",
            deliveryType = "Instant",
            recoveryStatus = "IMAP / POP3 Ready",
            region = "Global Mix",
        ),
        MailProduct(
            id = "outlook_36_mo",
            name = "Outlook.com — 36 mo",
            brandLabel = "Outlook",
            category = StoreCategory.EMAIL,
            categoryBadge = "Email",
            unitPrice = 0.29,
            badgeTag = "36 mo",
            stockCount = 38420,
            stockShortLabel = "38k PCS",
            soldCount = 9071,
            soldShortLabel = "9.1k sold",
            deliveryType = "Instant",
            recoveryStatus = "SMTP / IMAP Ready",
            region = "Global Mix",
        ),
        MailProduct(
            id = "gmail_otp_linkedin_v2",
            name = "Gmail OTP – Linkedin V2",
            brandLabel = "Gmail OTP LinkedIn",
            category = StoreCategory.EMAIL,
            categoryBadge = "Email",
            unitPrice = 6.00,
            badgeTag = "Verified",
            stockCount = 19120,
            stockShortLabel = "19k PCS",
            soldCount = 4210,
            soldShortLabel = "4.2k sold",
            deliveryType = "Instant",
            recoveryStatus = "OTP Ready",
            region = "USA / EU",
        ),
        MailProduct(
            id = "hotmail_trusted_36mo",
            name = "Hotmail Trusted",
            brandLabel = "Hotmail",
            category = StoreCategory.EMAIL,
            categoryBadge = "Email",
            unitPrice = 0.76,
            badgeTag = "Standard - 36 mo",
            stockCount = 50240,
            stockShortLabel = "50k PCS",
            soldCount = 4320,
            soldShortLabel = "4.3k sold",
            deliveryType = "Instant",
            recoveryStatus = "Recovery Mail Added",
            region = "Global Mix",
        ),
        MailProduct(
            id = "number_meta_ai",
            name = "number meta ai",
            brandLabel = "Number Meta",
            category = StoreCategory.SOCIAL,
            categoryBadge = "Social",
            unitPrice = 0.70,
            originalPrice = 1.00,
            discountPercent = 30,
            badgeTag = "Instagram via Meta AI",
            stockCount = 926,
            stockShortLabel = "926 PCS",
            soldCount = 27257,
            soldShortLabel = "27k sold",
            deliveryType = "Instant",
            recoveryStatus = "Auto Code Read",
            region = "Global Mix",
            countdownLabel = "Ends in 2d 9h",
        ),
        MailProduct(
            id = "number_otp_facebook",
            name = "number otp facebook",
            brandLabel = "Number OTP Facebook",
            category = StoreCategory.SOCIAL,
            categoryBadge = "Social",
            unitPrice = 1.99,
            badgeTag = "OTP Validity: 6 Hours",
            stockCount = 51,
            stockShortLabel = "51 PCS",
            soldCount = 736,
            soldShortLabel = "736 sold",
            deliveryType = "Instant",
            recoveryStatus = "6h Active Window",
            region = "Multi Country",
        ),
        MailProduct(
            id = "residential_proxy_gb",
            name = "Residential Proxy 5GB",
            brandLabel = "H143 Proxy",
            category = StoreCategory.PROXY,
            categoryBadge = "Proxy",
            unitPrice = 45.00,
            badgeTag = "Rotating IP",
            stockCount = 1240,
            stockShortLabel = "1.2k PCS",
            soldCount = 1840,
            soldShortLabel = "1.8k sold",
            deliveryType = "Instant",
            recoveryStatus = "SOCKS5 / HTTP",
            region = "190+ Countries",
        ),
        MailProduct(
            id = "nord_vpn_shared",
            name = "Premium VPN 12-Mo",
            brandLabel = "VPN Pro",
            category = StoreCategory.VPN,
            categoryBadge = "VPN",
            unitPrice = 32.00,
            badgeTag = "Multi Device",
            stockCount = 680,
            stockShortLabel = "680 PCS",
            soldCount = 945,
            soldShortLabel = "945 sold",
            deliveryType = "Instant",
            recoveryStatus = "Auto-Login Key",
            region = "Global",
        ),
    )

    val smsServices: List<SmsServiceItem> = listOf(
        SmsServiceItem("wa", "WhatsApp", SmsServiceCategory.MESSENGER, 16.0, 10293.0, 23_914_026),
        SmsServiceItem("tg", "Telegram", SmsServiceCategory.MESSENGER, 27.0, 4117.0, 22_473_708),
        SmsServiceItem("fb", "Facebook", SmsServiceCategory.SOCIAL, 3.07, 710.0, 18_390_120),
        SmsServiceItem("ig", "Instagram", SmsServiceCategory.SOCIAL, 4.50, 620.0, 14_820_410),
        SmsServiceItem("gg", "Google, YouTube", SmsServiceCategory.GENERAL, 8.20, 940.0, 19_410_550),
    )

    val proxyProviders: List<ProxyProvider> = listOf(
        ProxyProvider("h143", "H143 Proxy", "Residential traffic balan...", "H143"),
        ProxyProvider("9proxy", "9Proxy", "User-pass traffic usage", "9"),
        ProxyProvider("rapid", "Rapidproxy", "Rotating residential tra...", "iR"),
        ProxyProvider("hub", "HubProxy", "Residential sub-accoun...", "HUB"),
        ProxyProvider("711", "711 Proxy", "Residential sub-user tra...", "711"),
        ProxyProvider("thordata", "Thordata Proxy", "Residential proxy-user t...", "TD"),
        ProxyProvider("cliproxy", "CliProxy", "Residential sub-user tra...", "C"),
        ProxyProvider("novproxy", "NovProxy", "Residential sub-user tra...", "N"),
    )

    val depositMethods: List<DepositMethod> = listOf(
        DepositMethod("bkash", "bKash", "Mobile Banking • Instant"),
        DepositMethod("nagad", "নগদ (Nagad)", "Mobile Banking • Instant"),
        DepositMethod("rocket", "Rocket (রকেট)", "Mobile Banking • Instant"),
        DepositMethod("binance", "Binance Pay", "USDT TRC20 / BEP20"),
    )

    val initialOrders: List<OrderRecord> = listOf(
        OrderRecord(
            orderId = "VM-1041",
            productName = "Hotmail Trusted V1",
            customerUsername = "@rasibhasan00009",
            quantity = 10,
            format = ExportFileFormat.EXCEL_CSV,
            totalPaidBdt = 6.30,
            timestampLabel = "18m ago",
            samplePayload = "email,password,status,region\nhotmail_v1_101@hotmail.com,FmS#8407!,IMAP / POP3 Ready,Global Mix",
            status = AdminOrderStatus.DELIVERED,
        ),
        OrderRecord(
            orderId = "VM-1040",
            productName = "Outlook.com — 36 mo",
            customerUsername = "@tanvir_dev",
            quantity = 50,
            format = ExportFileFormat.TXT,
            totalPaidBdt = 14.50,
            timestampLabel = "1h ago",
            samplePayload = "outlook_v1_101@outlook.com:FmS#8407!",
            status = AdminOrderStatus.DELIVERED,
        ),
    )

    val initialDepositRequests: List<AdminDepositRequest> = listOf(
        AdminDepositRequest(
            id = "dep_1",
            username = "@rasibhasan00009",
            methodName = "bKash",
            trxId = "BKH94K201P",
            amountBdt = 200.00,
            timeAgo = "3m ago",
        ),
        AdminDepositRequest(
            id = "dep_2",
            username = "@arif_otp",
            methodName = "নগদ (Nagad)",
            trxId = "NGD7182QX9",
            amountBdt = 500.00,
            timeAgo = "11m ago",
        ),
        AdminDepositRequest(
            id = "dep_3",
            username = "@sadia_mail",
            methodName = "Binance Pay",
            trxId = "TX88392012",
            amountBdt = 1200.00,
            timeAgo = "27m ago",
        ),
    )

    val initialUsers: List<AdminUserAccount> = listOf(
        AdminUserAccount("8888945037", "모 CRAZY PANDA", "@rasibhasan00009", 11.83, 9, isVerified = true),
        AdminUserAccount("8888945102", "Arif Rahman", "@arif_otp", 420.50, 24, isVerified = true),
        AdminUserAccount("8888945288", "Tanvir Ahmed", "@tanvir_dev", 89.20, 15, isVerified = true),
        AdminUserAccount("8888945314", "Sadia Akter", "@sadia_mail", 12.00, 3, isVerified = false),
    )

    val initialNotifications: List<ShopNotification> = List(14) { index ->
        when (index) {
            0 -> ShopNotification(
                id = "n_0",
                title = "Welcome to VoltMail Pro",
                message = "Rebranded storefront & Admin Console live with instant delivery.",
                timeAgo = "Just now",
            )
            1 -> ShopNotification(
                id = "n_1",
                title = "Restock Alert: Hotmail Trusted V1",
                message = "9,972 fresh Hotmail Trusted V1 accounts added to instant stock.",
                timeAgo = "5m ago",
            )
            2 -> ShopNotification(
                id = "n_2",
                title = "Flash Promo: -30% on Number Meta",
                message = "number meta ai dropped from ৳1.00 to ৳0.70 for the next 2d 9h.",
                timeAgo = "14m ago",
            )
            else -> ShopNotification(
                id = "n_$index",
                title = "System Update #${15 - index}",
                message = "VoltMail automated delivery gateway & MB Checker running smoothly.",
                timeAgo = "${index}h ago",
            )
        }
    }
}
