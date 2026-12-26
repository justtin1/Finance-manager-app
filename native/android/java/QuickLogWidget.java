package com.tarsi.offlinefinance;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.widget.RemoteViews;

public class QuickLogWidget extends AppWidgetProvider {
    @Override
    public void onUpdate(Context c, AppWidgetManager mgr, int[] ids) {
        for (int id : ids) {
            RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.tarsi_widget_quick);
            v.setOnClickPendingIntent(R.id.q_exp, WidgetUtil.launch(c, "expense", 20));
            v.setOnClickPendingIntent(R.id.q_inc, WidgetUtil.launch(c, "income", 21));
            v.setOnClickPendingIntent(R.id.q_tr, WidgetUtil.launch(c, "transfer", 22));
            v.setOnClickPendingIntent(R.id.q_adj, WidgetUtil.launch(c, "adjust", 23));
            v.setOnClickPendingIntent(R.id.q_add, WidgetUtil.launch(c, "expense", 24));
            mgr.updateAppWidget(id, v);
        }
    }
}
