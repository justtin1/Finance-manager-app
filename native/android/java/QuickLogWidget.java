package com.tarsi.offlinefinance;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.RemoteViews;

public class QuickLogWidget extends AppWidgetProvider {
    @Override
    public void onAppWidgetOptionsChanged(Context c, AppWidgetManager mgr, int id, Bundle opts) {
        onUpdate(c, mgr, new int[] { id });
    }

    @Override
    public void onUpdate(Context c, AppWidgetManager mgr, int[] ids) {
        for (int id : ids) {
            int[] sz = WidgetUtil.sizeDp(mgr, id);
            int w = sz[0], h = sz[1];
            boolean row = h < 140;
            RemoteViews v = new RemoteViews(c.getPackageName(), row ? R.layout.tarsi_widget_quick_row : R.layout.tarsi_widget_quick);
            int[] labels = { R.id.q_l_exp, R.id.q_l_inc, R.id.q_l_tr, R.id.q_l_adj };
            int labelVis = (row ? w >= 230 : w >= 150) ? View.VISIBLE : View.GONE;
            for (int l : labels) v.setViewVisibility(l, labelVis);
            if (!row) v.setViewVisibility(R.id.q_head, h >= 170 ? View.VISIBLE : View.GONE);
            v.setOnClickPendingIntent(R.id.q_exp, WidgetUtil.launch(c, "expense", 20));
            v.setOnClickPendingIntent(R.id.q_inc, WidgetUtil.launch(c, "income", 21));
            v.setOnClickPendingIntent(R.id.q_tr, WidgetUtil.launch(c, "transfer", 22));
            v.setOnClickPendingIntent(R.id.q_adj, WidgetUtil.launch(c, "adjust", 23));
            v.setOnClickPendingIntent(R.id.q_add, WidgetUtil.launch(c, "expense", 24));
            mgr.updateAppWidget(id, v);
        }
    }
}
