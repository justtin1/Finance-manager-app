package com.tarsi.offlinefinance;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.widget.RemoteViews;

public class TodayWidget extends AppWidgetProvider {
    @Override
    public void onUpdate(Context c, AppWidgetManager mgr, int[] ids) {
        boolean fresh = WidgetUtil.isFresh(c);
        for (int id : ids) {
            RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.tarsi_widget_today);
            v.setTextViewText(R.id.w_spent, fresh ? WidgetUtil.get(c, "spent", "₱0.00") : WidgetUtil.get(c, "zero", "₱0.00"));
            v.setTextViewText(R.id.w_cat, fresh ? WidgetUtil.get(c, "topCat", "No spending yet") : "No spending yet");
            v.setTextViewText(R.id.w_pct, fresh ? WidgetUtil.get(c, "topPct", "") : "");
            v.setOnClickPendingIntent(R.id.w_root, WidgetUtil.launch(c, "open", 11));
            mgr.updateAppWidget(id, v);
        }
    }
}
