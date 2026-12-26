// Copies the Tarsi home-screen widgets into the generated android/ project
// and registers them in AndroidManifest.xml. Safe to run more than once.
const fs = require('fs');
const path = require('path');

const src = path.join(__dirname, '..', 'native', 'android');
const dst = path.join(__dirname, '..', 'android', 'app', 'src', 'main');
if (!fs.existsSync(dst)) { console.error('android/ project not found - run "npx cap add android" first'); process.exit(1); }

function copyDir(from, to) {
  fs.mkdirSync(to, { recursive: true });
  for (const f of fs.readdirSync(from)) {
    const a = path.join(from, f), b = path.join(to, f);
    if (fs.statSync(a).isDirectory()) copyDir(a, b); else fs.copyFileSync(a, b);
  }
}
copyDir(path.join(src, 'res'), path.join(dst, 'res'));
copyDir(path.join(src, 'java'), path.join(dst, 'java', 'com', 'tarsi', 'offlinefinance'));

const mp = path.join(dst, 'AndroidManifest.xml');
let m = fs.readFileSync(mp, 'utf8');
if (!m.includes('NetBalanceWidget')) {
  const rcv = (name, xml) => `
        <receiver android:name=".${name}" android:exported="false">
            <intent-filter><action android:name="android.appwidget.action.APPWIDGET_UPDATE" /></intent-filter>
            <meta-data android:name="android.appwidget.provider" android:resource="@xml/${xml}" />
        </receiver>`;
  const block = rcv('NetBalanceWidget', 'tarsi_widget_net') + rcv('TodayWidget', 'tarsi_widget_today') + rcv('QuickLogWidget', 'tarsi_widget_quick') + '\n    ';
  m = m.replace('</application>', block + '</application>');
  fs.writeFileSync(mp, m);
  console.log('Registered widgets in AndroidManifest.xml');
}
console.log('Tarsi widgets installed');
