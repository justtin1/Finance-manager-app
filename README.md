# Finance-manager-app (Tarsi)

An offline-first personal finance tracker for Android. No accounts, no cloud, no network calls. Everything is stored on the device (SQLite through Capacitor, with an IndexedDB/localStorage fallback in the browser).

The whole UI lives in one file, `dist/index.html`, so there is no bundler. Capacitor wraps it into an APK.

## Features

- Wallets (cash, e-wallets, banks), transfers, net worth, hide-balances mode
- Income, expense, refund, debt payment and balance adjustment entries
- **Quick log bar** on Home: type `lunch 150 gcash` or `+ salary 25k`. The amount, account and category are detected locally from your words
- Category budgets (daily to annual) with over-budget warnings
- Goals, debts, receivables, bill split, recurring rules that auto-log
- Spending-by-category donut with savings rate, 6-month income vs spending chart, 7-day / month bars
- Offline Tarsi assistant (rule-based, no AI service) and a financial health score
- Receipt scanner, templates, recently-deleted trash
- 4-digit PIN lock
- JSON backup and restore, SQLite `.sql` export
- **CSV import and export** (Settings): import from Excel, Google Sheets or another finance app. Columns are auto-detected (date, amount, debit/credit, category, account, transfers), with a preview, a column-mapping fix-up, duplicate skipping, and auto-creation of missing accounts/categories. Exports include a UTF-8 BOM so Excel opens them correctly, and a template can be downloaded
- Backup reminder when you have data but no recent backup
- Dark mode by default, light theme available

## Build the APK

```bash
npm install
npx cap add android   # first time only
npx cap sync android
npx cap open android  # build / run from Android Studio
```

Or push to GitHub: `.github/workflows/build-apk.yml` builds the APK in CI.

## Design notes

Dark-first fintech dashboard: near-black tinted surfaces, a single emerald accent, tabular numerals for all money values, 44px touch targets, labelled chart legends (colour is never the only signal), and `prefers-reduced-motion` support.

## iOS version

The same `dist/index.html` runs on iPhone through Capacitor. iOS can only be built on macOS, so
`.github/workflows/build-ios.yml` does it on GitHub's macOS runner:

1. GitHub → **Actions** → **Build Tarsi iOS** → **Run workflow**.
2. Download the `tarsi-finance-ios-unsigned-ipa` artifact (`Tarsi-Finance-unsigned.ipa`).
3. Install it on your iPhone with **AltStore** or **Sideloadly** using your Apple ID
   (free accounts must re-sign every 7 days; a paid $99/yr Developer account lasts a year).

For TestFlight / App Store you need a paid Apple Developer account and signing certificates;
on a Mac run `npm install && npx cap add ios && npx cap open ios` and archive from Xcode.

CSV / backup exports open the iOS share sheet (Save to Files, AirDrop, etc.).

## Android home-screen widgets

Three widgets ship with the Android build (long-press the home screen → Widgets → Tarsi Finance):

| Widget | Shows |
| --- | --- |
| **Net balance** | Total across included accounts, account count, spent today |
| **Today** | Spent today, top category and its share |
| **Quick log** | One-tap Expense, Income, Transfer, Adjust (and "+") that open the matching form |

How it works: `native/android/` holds the widget classes, layouts and a tiny Capacitor plugin
(`TarsiWidget`). `scripts/add-android-widgets.js` copies them into the generated `android/` project and
registers them in the manifest (the build workflow runs it automatically). The app pushes fresh numbers to
the widgets after every save; "today" figures reset to zero on a new day even if the app wasn't opened.
If you hide balances in Settings, the widgets show dots instead of amounts.
