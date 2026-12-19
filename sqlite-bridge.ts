import { CapacitorSQLite, SQLiteConnection, SQLiteDBConnection } from '@capacitor-community/sqlite';

const sqlite = new SQLiteConnection(CapacitorSQLite);
let db: SQLiteDBConnection | null = null;

export async function openTarsiDB(): Promise<SQLiteDBConnection> {
  if (db) return db;
  db = await sqlite.createConnection('tarsi_finance', false, 'no-encryption', 1, false);
  await db.open();
  await db.execute('CREATE TABLE IF NOT EXISTS app_state (key TEXT PRIMARY KEY, json TEXT NOT NULL, updated_at TEXT);');
  return db;
}

export async function saveTarsiSnapshot(stateObj: unknown): Promise<void> {
  const conn = await openTarsiDB();
  await conn.run(
    'INSERT OR REPLACE INTO app_state (key, json, updated_at) VALUES (?, ?, ?)',
    ['main', JSON.stringify(stateObj), new Date().toISOString()]
  );
}

export async function loadTarsiSnapshot<T>(): Promise<T | null> {
  const conn = await openTarsiDB();
  const res = await conn.query('SELECT json FROM app_state WHERE key = ?', ['main']);
  return res.values && res.values[0] ? (JSON.parse(res.values[0].json) as T) : null;
}
