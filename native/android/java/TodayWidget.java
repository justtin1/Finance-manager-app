package com.tarsi.offlinefinance;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.RemoteViews;

public class TodayWidget extends AppWidgetProvider {
    @Override
    public void onAppWidgetOptionsChanged(Context c, AppWidgetManager mgr, int id, Bundle opts) {
        onUpdate(c, mgr, new int[] { id });
    }

    @Override
    public void onUpdate(Context c, AppWidgetManager mgr, int[] ids) {
        boolean fresh = WidgetUtil.isFresh(c);
        for (int id : ids) {
            int[] sz = WidgetUtil.sizeDp(mgr, id);
            int w = sz[0], h = sz[1];
            RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.tarsi_widget_today);
            v.setTextViewText(R.id.w_spent, fresh ? WidgetUtil.get(c, "spent", "\u20b10.00") : WidgetUtil.get(c, "zero", "\u20b10.00"));
            v.setTextViewText(R.id.w_cat, fresh ? WidgetUtil.get(c, "topCat", "No spending yet") : "No spending yet");
            v.setTextViewText(R.id.w_pct, fresh ? WidgetUtil.get(c, "topPct", "") : "");
            float amt = (w < 140 ? 20f : w < 200 ? 26f : w < 280 ? 30f : 36f) * (h < 90 ? 0.9f : 1f);
            v.setTextViewTextSize(R.id.w_spent, TypedValue.COMPLEX_UNIT_SP, amt);
            v.setViewVisibility(R.id.w_cat, h >= 100 ? View.VISIBLE : View.GONE);
            v.setViewVisibility(R.id.w_pct, h >= 130 ? View.VISIBLE : View.GONE);
            v.setOnClickPendingIntent(R.id.w_root, WidgetUtil.launch(c, "open", 11));
            mgr.updateAppWidget(id, v);
        }
    }
}
