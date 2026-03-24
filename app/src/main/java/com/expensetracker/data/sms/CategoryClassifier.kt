package com.expensetracker.data.sms

import com.expensetracker.domain.model.Category
import com.expensetracker.domain.model.TransactionType
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CategoryClassifier @Inject constructor() {

    private val categoryRules: Map<Category, List<String>> = mapOf(
        Category.FOOD to listOf(
            "swiggy", "zomato", "foodpanda", "mcdonalds", "mcdonald", "dominos", "domino",
            "pizza", "kfc", "subway", "burger", "cafe", "restaurant", "dining",
            "hotel", "bakery", "biryani", "dhaba", "starbucks", "chaayos", "chai",
            "dunkin", "baskin", "ice cream", "haldiram", "barbeque", "barbeque nation",
            "wow momo", "fassos", "box8", "rebel foods"
        ),
        Category.TRANSPORT to listOf(
            "uber", "ola", "rapido", "meru", "taxi", "cab", "auto",
            "metro", "dmrc", "bmtc", "ksrtc", "msrtc", "bus", "railway", "irctc",
            "train", "redbus", "abhibus", "shuttle", "rickshaw", "porter", "blablacar",
            "yulu", "bounce", "vogo", "drivezy"
        ),
        Category.FUEL to listOf(
            "petrol", "diesel", "fuel", "hpcl", "bpcl", "iocl", "indianoil",
            "bharat petroleum", "reliance petroleum", "shell", "essar", "nayara",
            "petrol pump", "filling station", "cng"
        ),
        Category.GROCERIES to listOf(
            "bigbasket", "grofers", "blinkit", "zepto", "jiomart", "dmart",
            "reliance fresh", "more", "spencer", "nature's basket", "godrej nature",
            "supermarket", "grocery", "kirana", "vegetables", "fruits", "dairy",
            "milkbasket", "supr daily", "country delight"
        ),
        Category.SHOPPING to listOf(
            "amazon", "flipkart", "myntra", "ajio", "nykaa", "meesho", "snapdeal",
            "shopclues", "tatacliq", "tata cliq", "firstcry", "limeroad", "jabong",
            "westside", "pantaloons", "shoppers stop", "central", "lifestyle",
            "h&m", "zara", "max fashion", "v-mart", "reliance trends"
        ),
        Category.BILLS to listOf(
            "electricity", "bescom", "msedcl", "tata power", "adani electricity",
            "water bill", "gas bill", "mgl", "igl", "adani gas", "indane", "hp gas",
            "bharat gas", "internet", "broadband", "airtel", "jio", "bsnl", "act",
            "hathway", "d2h", "tata sky", "dish tv", "cable", "rent", "maintenance",
            "society", "insurance", "emi", "loan", "premium"
        ),
        Category.RECHARGE to listOf(
            "recharge", "mobile recharge", "prepaid", "postpaid", "data plan",
            "talk time", "calling plan", "vi ", "vodafone", "idea", "airtel prepaid",
            "jio prepaid", "bsnl prepaid"
        ),
        Category.HEALTH to listOf(
            "pharmacy", "medical", "hospital", "clinic", "doctor", "medicine",
            "apollo", "fortis", "max hospital", "aiims", "medplus", "1mg",
            "pharmeasy", "netmeds", "health", "dental", "lab test", "diagnostic",
            "thyrocare", "dr lal", "pathlab", "wellness"
        ),
        Category.ENTERTAINMENT to listOf(
            "netflix", "amazon prime", "hotstar", "disney", "zee5", "sonyliv",
            "voot", "mxplayer", "youtube premium", "spotify", "gaana", "jiosaavn",
            "wynk", "bookmyshow", "pvr", "inox", "cinepolis", "moviemax",
            "gaming", "steam", "playstation", "xbox", "concert", "event", "show"
        ),
        Category.TRAVEL to listOf(
            "makemytrip", "goibibo", "yatra", "cleartrip", "ixigo", "kayak",
            "hotel booking", "oyo", "treebo", "fab hotels", "airbnb", "zostel",
            "flight", "air india", "indigo", "spicejet", "vistara", "goair",
            "akasa", "airlines", "airport", "boarding pass"
        ),
        Category.EDUCATION to listOf(
            "byjus", "byju", "unacademy", "vedantu", "upgrad", "coursera",
            "udemy", "skill india", "google pay scholarship", "school", "college",
            "university", "fees", "tuition", "coaching", "books", "stationery"
        ),
        Category.TRANSFER to listOf(
            "transfer", "sent to", "paid to", "neft", "rtgs", "imps", "upi transfer",
            "wallet", "paytm wallet", "phonepe wallet", "gpay", "google pay"
        ),
        Category.INCOME to listOf(
            "salary", "wages", "stipend", "freelance", "payment received",
            "refund", "cashback", "reward", "bonus", "incentive", "commission",
            "dividend", "interest credited"
        )
    )

    fun classify(merchant: String, smsBody: String, transactionType: TransactionType): Category {
        if (transactionType == TransactionType.CREDIT) {
            val combinedText = "${merchant.lowercase()} ${smsBody.lowercase()}"
            if (Category.INCOME.getKeywords().any { combinedText.contains(it) }) {
                return Category.INCOME
            }
        }

        val combinedText = "${merchant.lowercase()} ${smsBody.lowercase()}"

        for ((category, keywords) in categoryRules) {
            if (keywords.any { keyword -> combinedText.contains(keyword) }) {
                return category
            }
        }

        return Category.OTHER
    }

    private fun Category.getKeywords(): List<String> =
        categoryRules[this] ?: emptyList()
}
