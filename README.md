# 💰 Expense Tracker — Android App

Automatic expense tracking by parsing bank/UPI SMS alerts. 100% on-device. No cloud. Privacy-first.

## Features
- 📲 Auto-parse SMS from HDFC, ICICI, SBI, Axis, Kotak, UPI (GPay, PhonePe, Paytm)
- 🤖 Regex-based SMS parser with deduplication
- 🏷️ 14 auto-categories (Food, Transport, Fuel, Bills, Shopping…)
- 📊 Dashboard with monthly balance, income vs expense
- 📈 Analytics with category breakdown & daily bar chart
- ✍️ Manual transaction entry
- 🔄 Bulk import from existing SMS inbox
- 🌙 Dark mode support
- 🔔 Daily spend notification

## Tech Stack
| Layer | Technology |
|-------|-----------|
| Language | Kotlin |
| UI | Jetpack Compose + Material3 |
| Architecture | MVVM + Clean Architecture |
| DI | Hilt |
| Database | Room |
| Async | Coroutines + Flow |
| Background | WorkManager + BroadcastReceiver |
| Permissions | Accompanist Permissions |

## Project Structure
```
app/src/main/java/com/expensetracker/
├── data/
│   ├── db/
│   │   ├── AppDatabase.kt
│   │   ├── dao/TransactionDao.kt
│   │   └── entities/TransactionEntity.kt
│   ├── repository/TransactionRepository.kt
│   └── sms/
│       ├── SmsParser.kt          ← Regex SMS parsing engine
│       └── CategoryClassifier.kt ← Rule-based auto-categorisation
├── di/AppModule.kt
├── domain/model/
│   ├── Transaction.kt
│   └── MonthlyStats.kt
├── service/
│   ├── SmsReceiver.kt            ← BroadcastReceiver for live SMS
│   └── BootReceiver.kt
├── ui/
│   ├── NavGraph.kt
│   ├── dashboard/
│   ├── transactions/
│   ├── analytics/
│   ├── manual/
│   ├── settings/
│   ├── components/
│   └── theme/
└── worker/
    ├── SmsProcessWorker.kt       ← WorkManager for SMS processing
    ├── DailySummaryWorker.kt     ← Daily notification
    └── SmsBulkImportWorker.kt    ← Import existing SMS inbox
```

## How to Run

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or newer
- JDK 17+
- Android SDK 35
- A physical Android device (SMS doesn't work on emulators)

### Steps
1. Open the project in Android Studio
2. Wait for Gradle sync to complete
3. Run on a physical device (API 26+)
4. Grant READ_SMS and RECEIVE_SMS permissions when prompted

## SMS Parsing

The parser handles formats like:

**HDFC:**
```
INR 1,234.00 debited from HDFC Bank Account XX1234 on 15-Jan-25 at Swiggy. Available balance: INR 45,678.00
```

**ICICI UPI:**
```
Rs.500.00 debited from your account XX6789 via UPI on 15-Jan-25. UPI Ref: 123456789. -ICICI Bank
```

**SBI:**
```
Your A/c XX4321 is debited by Rs.2500 on 15/01/25 transfer to XYZ via NEFT. Avl Bal:Rs.12345.67
```

## Permissions
| Permission | Purpose |
|-----------|---------|
| READ_SMS | Parse existing bank SMS messages |
| RECEIVE_SMS | Auto-detect new transactions in real time |
| POST_NOTIFICATIONS | Daily spend summary notification |

All data stays on-device. No internet permission requested.
