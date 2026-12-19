-- Tarsi Offline Personal Finance — SQLite Relational Schema
PRAGMA foreign_keys = ON;

CREATE TABLE IF NOT EXISTS account_groups (id TEXT PRIMARY KEY, name TEXT NOT NULL, sort_order INTEGER DEFAULT 0);
CREATE TABLE IF NOT EXISTS accounts (id TEXT PRIMARY KEY, name TEXT NOT NULL, type TEXT, currency TEXT DEFAULT 'PHP', icon TEXT, color TEXT, fg_color TEXT, mark TEXT, template_id TEXT, starting_balance REAL DEFAULT 0, maintaining_balance REAL DEFAULT 0, annual_interest_rate REAL DEFAULT 0, interest_frequency TEXT DEFAULT 'Monthly', withholding_tax_rate REAL DEFAULT 20, include_in_net INTEGER DEFAULT 1, archived INTEGER DEFAULT 0, group_id TEXT, due_date TEXT, credit_limit REAL DEFAULT 0, notes TEXT, sort_order INTEGER DEFAULT 0);
CREATE TABLE IF NOT EXISTS categories (id TEXT PRIMARY KEY, name TEXT NOT NULL, kind TEXT NOT NULL, icon TEXT, color TEXT, budget_amount REAL DEFAULT 0, budget_period TEXT DEFAULT 'Monthly', rollover INTEGER DEFAULT 0, enabled INTEGER DEFAULT 1, is_default INTEGER DEFAULT 0, sort_order INTEGER DEFAULT 0);
CREATE TABLE IF NOT EXISTS transactions (id TEXT PRIMARY KEY, type TEXT NOT NULL, amount REAL NOT NULL, category_id TEXT, account_id TEXT NOT NULL, to_account_id TEXT, debt_id TEXT, date TEXT NOT NULL, time TEXT, title TEXT, notes TEXT, attachment TEXT, recurring_freq TEXT, deleted INTEGER DEFAULT 0, deleted_at TEXT, created_at TEXT);
CREATE TABLE IF NOT EXISTS goals (id TEXT PRIMARY KEY, name TEXT NOT NULL, target_amount REAL NOT NULL, current_amount REAL DEFAULT 0, target_date TEXT, description TEXT, icon TEXT, color TEXT, linked_account_id TEXT);
CREATE TABLE IF NOT EXISTS debts (id TEXT PRIMARY KEY, creditor TEXT NOT NULL, title TEXT, original_amount REAL NOT NULL, paid_amount REAL DEFAULT 0, interest_rate REAL DEFAULT 0, due_date TEXT, notes TEXT, closed INTEGER DEFAULT 0);
CREATE TABLE IF NOT EXISTS receivables (id TEXT PRIMARY KEY, borrower TEXT NOT NULL, amount REAL NOT NULL, collected REAL DEFAULT 0, date_borrowed TEXT, due_date TEXT, notes TEXT, paid INTEGER DEFAULT 0);
CREATE TABLE IF NOT EXISTS app_state (key TEXT PRIMARY KEY, json TEXT NOT NULL, updated_at TEXT);
CREATE TABLE IF NOT EXISTS app_meta (key TEXT PRIMARY KEY, value TEXT);
