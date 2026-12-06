package com.tsuketsu.os;

import android.app.AppOpsManager;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import java.util.Calendar;
import java.util.Map;

@CapacitorPlugin(name = "ScreenTime")
public class ScreenTimePlugin extends Plugin {

  private boolean granted() {
    AppOpsManager a = (AppOpsManager) getContext().getSystemService(Context.APP_OPS_SERVICE);
    int m = a.checkOpNoThrow(AppOpsManager.OPSTR_GET_USAGE_STATS, android.os.Process.myUid(), getContext().getPackageName());
    return m == AppOpsManager.MODE_ALLOWED;
  }

  @PluginMethod
  public void hasAccess(PluginCall call) {
    JSObject r = new JSObject();
    r.put("granted", granted());
    call.resolve(r);
  }

  @PluginMethod
  public void openSettings(PluginCall call) {
    Intent i = new Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS);
    i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
    getContext().startActivity(i);
    call.resolve();
  }

  @PluginMethod
  public void today(PluginCall call) {
    if (!granted()) { call.reject("permission"); return; }
    UsageStatsManager u = (UsageStatsManager) getContext().getSystemService(Context.USAGE_STATS_SERVICE);
    Calendar c = Calendar.getInstance();
    c.set(Calendar.HOUR_OF_DAY, 0); c.set(Calendar.MINUTE, 0); c.set(Calendar.SECOND, 0); c.set(Calendar.MILLISECOND, 0);
    Map<String, UsageStats> m = u.queryAndAggregateUsageStats(c.getTimeInMillis(), System.currentTimeMillis());
    long t = 0;
    for (UsageStats x : m.values()) {
      if (x.getPackageName().equals(getContext().getPackageName())) continue;
      t += x.getTotalTimeInForeground();
    }
    JSObject r = new JSObject();
    r.put("hours", t / 3600000.0);
    call.resolve(r);
  }
}
