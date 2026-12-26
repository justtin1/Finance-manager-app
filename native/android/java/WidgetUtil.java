package com.tarsi.offlinefinance;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class WidgetUtil {
    static final String PREFS = "tarsi_widget";

    static SharedPreferences sp(Context c) { return c.getSharedPreferences(PREFS, Context.MODE_PRIVATE); }

    static String get(Context c, String k, String d) { return sp(c).getString(k, d); }

    /** True when the data was pushed today; otherwise "today" figures must read as zero. */
    static boolean isFresh(Context c) {
        String day = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
        return day.equals(get(c, "day", ""));
    }

    static PendingIntent launch(Context c, String action, int code) {
        Intent i = new Intent(c, MainActivity.class);
        i.setAction(Intent.ACTION_MAIN);
        i.addCategory(Intent.CATEGORY_LAUNCHER);
        i.putExtra("tarsi_action", action);
        i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        return PendingIntent.getActivity(c, code, i, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    static void refreshAll(Context c) {
        Class<?>[] all = { NetBalanceWidget.class, TodayWidget.class, QuickLogWidget.class };
        AppWidgetManager mgr = AppWidgetManager.getInstance(c);
        for (Class<?> cls : all) {
            int[] ids = mgr.getAppWidgetIds(new ComponentName(c, cls));
            if (ids != null && ids.length > 0) {
                Intent i = new Intent(c, cls);
                i.setAction(AppWidgetManager.ACTION_APPWIDGET_UPDATE);
                i.putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, ids);
                c.sendBroadcast(i);
            }
        }
    }

    /** Current widget size in dp: {width, height}. Falls back to sensible defaults. */
    static int[] sizeDp(AppWidgetManager mgr, int id) {
        Bundle o = mgr.getAppWidgetOptions(id);
        int w = o == null ? 0 : o.getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_WIDTH, 0);
        int h = o == null ? 0 : o.getInt(AppWidgetManager.OPTION_APPWIDGET_MAX_HEIGHT, 0);
        if (h == 0 && o != null) h = o.getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_HEIGHT, 0);
        return new int[] { w > 0 ? w : 180, h > 0 ? h : 120 };
    }
}
