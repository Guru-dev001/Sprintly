package com.sprintly.app;

import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.StrikethroughSpan;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import org.json.JSONArray;
import org.json.JSONObject;

/** Feeds the scrollable habit list of the Today's Routine widget. */
public class RoutineWidgetService extends RemoteViewsService {
    @Override
    public RemoteViewsFactory onGetViewFactory(Intent intent) {
        return new Factory(getApplicationContext());
    }

    static class Factory implements RemoteViewsFactory {
        private final Context c;
        private JSONArray a = new JSONArray();

        Factory(Context c) { this.c = c; }

        @Override public void onCreate() {}
        @Override public void onDataSetChanged() { a = WidgetStore.arr(c, "routine"); }
        @Override public void onDestroy() {}
        @Override public int getCount() { return a.length(); }

        @Override
        public RemoteViews getViewAt(int pos) {
            RemoteViews rv = new RemoteViews(c.getPackageName(), R.layout.widget_routine_item);
            JSONObject o = a.optJSONObject(pos);
            boolean d = o != null && o.optBoolean("d");
            SpannableString s = new SpannableString(o == null ? "" : o.optString("t"));
            if (d && s.length() > 0) s.setSpan(new StrikethroughSpan(), 0, s.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            rv.setTextViewText(R.id.r_text, s);
            rv.setTextColor(R.id.r_text, d ? WTheme.muted(c) : WTheme.text(c));
            rv.setInt(R.id.item_bg, "setColorFilter", WTheme.row(c));
            WTheme.box(rv, c, R.id.r_box, R.id.r_tick, d);
            Intent fill = new Intent();
            fill.putExtra("i", pos);
            rv.setOnClickFillInIntent(R.id.r_root, fill);
            return rv;
        }

        @Override public RemoteViews getLoadingView() { return null; }
        @Override public int getViewTypeCount() { return 1; }
        @Override public long getItemId(int position) { return position; }
        @Override public boolean hasStableIds() { return false; }
    }
}
