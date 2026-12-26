package com.tarsi.offlinefinance;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.RemoteViews;

public class NetBalanceWidget extends AppWidgetProvider {
    @Override
    public void onAppWidgetOptionsChanged(Context c, AppWidgetManager mgr, int id, Bundle opts) {
        onUpdate(c, mgr, new int[] { id });
    }

    @Override
    public void onUpdate(Context c, AppWidgetManager mgr, int[] ids) {
        for (int id : ids) {
            int[] sz = WidgetUtil.sizeDp(mgr, id);
            int w = sz[0], h = sz[1];
            RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.tarsi_widget_net);
            v.setTextViewText(R.id.w_net, WidgetUtil.get(c, "net", "\u20b10.00"));
            v.setTextViewText(R.id.w_accounts, WidgetUtil.get(c, "accounts", "Open Tarsi to sync"));
            String today = WidgetUtil.isFresh(c) ? WidgetUtil.get(c, "spent", "\u20b10.00") : WidgetUtil.get(c, "zero", "\u20b10.00");
            v.setTextViewText(R.id.w_today, "Today " + today);
            float amt = (w < 140 ? 20f : w < 200 ? 26f : w < 280 ? 30f : 36f) * (h < 90 ? 0.9f : 1f);
            v.setTextViewTextSize(R.id.w_net, TypedValue.COMPLEX_UNIT_SP, amt);
            v.setViewVisibility(R.id.w_accounts, h >= 100 ? View.VISIBLE : View.GONE);
            v.setViewVisibility(R.id.w_today, h >= 130 ? View.VISIBLE : View.GONE);
            v.setOnClickPendingIntent(R.id.w_root, WidgetUtil.launch(c, "open", 10));
            mgr.updateAppWidget(id, v);
        }
    }
}
