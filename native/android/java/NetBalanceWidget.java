package com.tarsi.offlinefinance;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.widget.RemoteViews;

public class NetBalanceWidget extends AppWidgetProvider {
    @Override
    public void onUpdate(Context c, AppWidgetManager mgr, int[] ids) {
        for (int id : ids) {
            RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.tarsi_widget_net);
            v.setTextViewText(R.id.w_net, WidgetUtil.get(c, "net", "₱0.00"));
            v.setTextViewText(R.id.w_accounts, WidgetUtil.get(c, "accounts", "Open Tarsi to sync"));
            String today = WidgetUtil.isFresh(c) ? WidgetUtil.get(c, "spent", "₱0.00") : WidgetUtil.get(c, "zero", "₱0.00");
            v.setTextViewText(R.id.w_today, "Today " + today);
            v.setOnClickPendingIntent(R.id.w_root, WidgetUtil.launch(c, "open", 10));
            mgr.updateAppWidget(id, v);
        }
    }
}
