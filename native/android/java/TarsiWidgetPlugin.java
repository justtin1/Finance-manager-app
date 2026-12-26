package com.tarsi.offlinefinance;

import android.content.Intent;
import android.content.SharedPreferences;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "TarsiWidget")
public class TarsiWidgetPlugin extends Plugin {
    private String pending = null;

    @Override
    public void load() {
        pending = extract(getActivity().getIntent());
    }

    private String extract(Intent i) {
        if (i == null) return null;
        String a = i.getStringExtra("tarsi_action");
        if (a != null) i.removeExtra("tarsi_action");
        return a;
    }

    @Override
    protected void handleOnNewIntent(Intent intent) {
        super.handleOnNewIntent(intent);
        String a = extract(intent);
        if (a != null) {
            JSObject o = new JSObject();
            o.put("type", a);
            notifyListeners("widgetAction", o, true);
        }
    }

    @PluginMethod
    public void getLaunchAction(PluginCall call) {
        JSObject o = new JSObject();
        o.put("type", pending == null ? "" : pending);
        pending = null;
        call.resolve(o);
    }

    @PluginMethod
    public void update(PluginCall call) {
        SharedPreferences.Editor e = WidgetUtil.sp(getContext()).edit();
        String[] keys = { "net", "accounts", "spent", "zero", "topCat", "topPct", "day" };
        for (String k : keys) {
            String v = call.getString(k);
            if (v != null) e.putString(k, v);
        }
        e.apply();
        WidgetUtil.refreshAll(getContext());
        call.resolve();
    }
}
