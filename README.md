# 💸 Expense Tracker

A simple, fast Android app to log daily expenses and see your total spending at a glance. Built with a clean Material 3 dark UI.

<p align="center">
  <img src="screenshots/home.png" width="250" alt="Home screen" />
  <img src="screenshots/add_expense.png" width="250" alt="Add expense screen" />
</p>

---

## 🧩 Problem

Most people don't know where their money goes. Small daily purchases (snacks, rides, shopping) add up, but:

- Notes apps and spreadsheets are slow to open and tedious to update.
- Full finance apps are bloated, need sign-ups, and ask for bank access.
- Without a running total, it's hard to notice overspending until the month ends.

## ✅ Solution

Expense Tracker lets you record an expense in under 10 seconds: enter a title, amount, pick a category and date, and save. The home screen always shows your **total spending**, so you know where you stand instantly. Everything is stored locally on your device. No account, no internet, no ads.

---

## ✨ Features

- ➕ **Quick add**: title, amount (₹), category, date, optional note
- 🏷️ **Categories**: Food 🍔, Travel ✈️, Shopping 🛍️
- 📅 **Date picker**: defaults to today, editable for past expenses
- 📝 **Optional notes** for extra context
- 💰 **Live total spending** card on the home screen
- 🗂️ **Expense list** with an empty state ("No expenses yet. Tap + to add one.")
- 🌙 **Material 3 dark theme** with teal and purple accents
- 🔒 **Offline-first**: all data stays on your device

### Roadmap

- [ ] Edit / delete expenses (swipe to delete)
- [ ] More categories and custom categories
- [ ] Monthly filter and category-wise breakdown charts
- [ ] Budget limits with alerts
- [ ] Export to CSV
- [ ] Light theme toggle

---

## 🏗️ Architecture

The app follows **MVVM (Model–View–ViewModel)** with a single-source-of-truth repository and unidirectional data flow.

```
┌────────────────────────────────────────────────────┐
│                      UI Layer                      │
│  HomeScreen (list + total)   AddExpenseScreen      │
└───────────────▲─────────────────────┬──────────────┘
                │ observes state      │ user events
┌───────────────┴─────────────────────▼──────────────┐
│                    ViewModel                       │
│  ExpenseViewModel: holds UI state, validates input │
└───────────────▲─────────────────────┬──────────────┘
                │ Flow / stream       │ insert / delete
┌───────────────┴─────────────────────▼──────────────┐
│                   Repository                       │
│  ExpenseRepository: abstracts the data source      │
└───────────────▲─────────────────────┬──────────────┘
                │                     │
┌───────────────┴─────────────────────▼──────────────┐
│                  Local Database                    │
│  Expense entity  ·  ExpenseDao  ·  AppDatabase     │
└────────────────────────────────────────────────────┘
```

### Data flow

1. User fills in the **Add expense** form and taps **Save**.
2. The ViewModel validates the input (title not empty, amount > 0).
3. The Repository writes the expense to the local database.
4. The database emits the updated list, and the Home screen re-renders with the new list and recalculated total.

### Data model

| Field    | Type   | Description                      |
|----------|--------|----------------------------------|
| `id`     | Int    | Auto-generated primary key       |
| `title`  | String | What the expense was for         |
| `amount` | Double | Amount in ₹                      |
| `category` | Enum | Food, Travel, or Shopping        |
| `date`   | Long   | Expense date (epoch millis)      |
| `note`   | String? | Optional extra detail           |

### Suggested project structure

```
app/
└── src/main/java/com/example/expensetracker/
    ├── data/
    │   ├── Expense.kt
    │   ├── ExpenseDao.kt
    │   ├── AppDatabase.kt
    │   └── ExpenseRepository.kt
    ├── ui/
    │   ├── home/HomeScreen.kt
    │   ├── add/AddExpenseScreen.kt
    │   └── theme/
    ├── viewmodel/ExpenseViewModel.kt
    └── MainActivity.kt
```

---

## 🛠️ Tech Stack

| Layer        | Technology                                  |
|--------------|---------------------------------------------|
| Language     | Kotlin                                      |
| UI           | Jetpack Compose + Material 3                |
| Architecture | MVVM, Repository pattern                    |
| State        | ViewModel, StateFlow / Kotlin Coroutines    |
| Navigation   | Navigation Compose                          |
| Storage      | Room (SQLite)                               |
| Build        | Gradle (Kotlin DSL), Android Studio         |
| Min SDK      | 24 (Android 7.0)                            |

> **Note:** adjust this section to match your actual stack (e.g. Flutter, SharedPreferences, Hilt).

---

## 🚀 Getting Started

### Prerequisites

- Android Studio (latest stable)
- JDK 17
- An Android device or emulator (API 24+)

### Run locally

```bash
git clone https://github.com/<your-username>/expense-tracker.git
cd expense-tracker
```

1. Open the project in Android Studio.
2. Let Gradle sync finish.
3. Select a device/emulator and click **Run ▶**.

### Build APK

```bash
./gradlew assembleDebug
```

The APK will be at `app/build/outputs/apk/debug/`.

---

## 📱 Usage

1. Open the app. The home screen shows total spending and your expenses.
2. Tap the **+** button.
3. Enter a **title** and **amount**, choose a **category** and **date**, and optionally add a **note**.
4. Tap **Save**. Your total updates immediately.

---

## 🤝 Contributing

Contributions are welcome!

1. Fork the repo
2. Create a branch: `git checkout -b feature/my-feature`
3. Commit your changes: `git commit -m "Add my feature"`
4. Push and open a Pull Request

## 📄 License

This project is licensed under the MIT License. See [LICENSE](LICENSE) for details.
