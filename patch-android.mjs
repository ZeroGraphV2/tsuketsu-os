// À lancer après « cap add android » : ajoute le plugin temps d'écran + permissions.
import fs from "fs";
const A = "android/app/src/main", J = A + "/java/com/tsuketsu/os";
fs.mkdirSync(J, { recursive: true });
fs.copyFileSync("native/ScreenTimePlugin.java", J + "/ScreenTimePlugin.java");
fs.writeFileSync(J + "/MainActivity.java",
`package com.tsuketsu.os;

import android.os.Bundle;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
  @Override
  public void onCreate(Bundle b) {
    registerPlugin(ScreenTimePlugin.class);
    super.onCreate(b);
  }
}
`);
const mp = A + "/AndroidManifest.xml";
let m = fs.readFileSync(mp, "utf8");
if (!m.includes("PACKAGE_USAGE_STATS")) {
  if (!m.includes("xmlns:tools")) m = m.replace("<manifest ", '<manifest xmlns:tools="http://schemas.android.com/tools" ');
  m = m.replace("</manifest>",
`    <uses-permission android:name="android.permission.PACKAGE_USAGE_STATS" tools:ignore="ProtectedPermissions" />
    <uses-permission android:name="android.permission.VIBRATE" />
    <uses-permission android:name="android.permission.POST_NOTIFICATIONS" />
</manifest>`);
  fs.writeFileSync(mp, m);
}
console.log("Android patché : plugin ScreenTime + permissions OK");
