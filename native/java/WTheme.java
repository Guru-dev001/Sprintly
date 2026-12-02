package com.sprintly.app;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.widget.RemoteViews;

/**
 * Colours the widgets take from the app's CURRENT theme (pushed by the app on every sync).
 * Defaults are the app's dark theme, so a widget looks right even before the app has synced.
 * Style = the app's: surface card, 2dp slate/ink outline, hard offset shadow, red fill.
 */
final class WTheme {
    private WTheme() {}
    static int bg(Context c) { return WidgetStore.col(c, "bg", 0xFF11161F); }
    static int surface(Context c) { return WidgetStore.col(c, "surface", 0xFF1A212D); }
    static int row(Context c) { return WidgetStore.col(c, "surface2", 0xFF242C3B); }
    static int ink(Context c) { return WidgetStore.col(c, "ink", 0xFF3B4A63); }
    static int shadow(Context c) { return WidgetStore.col(c, "shc", 0xFF080C12); }
    static int text(Context c) { return WidgetStore.col(c, "text", 0xFFF6EEDB); }
    static int muted(Context c) { return WidgetStore.col(c, "muted", 0xFF9AA1AE); }
    static int accent(Context c) { return WidgetStore.col(c, "accent", 0xFFFF6B5C); }
    static int fill(Context c) { return WidgetStore.col(c, "fill", 0xFFDE3C31); }
    static int onFill(Context c) { return WidgetStore.col(c, "onfill", 0xFFFFFFFF); }

    private static void frame(RemoteViews rv, Context c) {
        rv.setInt(R.id.wsh, "setColorFilter", shadow(c));
        rv.setInt(R.id.wbg, "setColorFilter", surface(c));
        rv.setInt(R.id.wline, "setColorFilter", ink(c));
    }

    static void routine(RemoteViews rv, Context c) {
        frame(rv, c);
        rv.setTextColor(R.id.pct, text(c));
        rv.setTextColor(R.id.rtxt, text(c));
        rv.setTextColor(R.id.left, muted(c));
        rv.setTextColor(R.id.streak, accent(c));
        rv.setTextColor(R.id.rstreaklbl, text(c));
        rv.setTextColor(R.id.rtap, muted(c));
        rv.setTextColor(R.id.rup, accent(c));
        rv.setTextColor(R.id.rdown, accent(c));
        rv.setTextColor(R.id.rempty, muted(c));
        rv.setInt(R.id.rdiv, "setBackgroundColor", ink(c));
    }

    static void todo(RemoteViews rv, Context c) {
        frame(rv, c);
        rv.setTextColor(R.id.ttxt, text(c));
        rv.setTextColor(R.id.tcount, muted(c));
        rv.setTextColor(R.id.tup, accent(c));
        rv.setTextColor(R.id.tdown, accent(c));
        rv.setTextColor(R.id.tempty, muted(c));
        rv.setTextColor(R.id.tadd, accent(c));
        rv.setInt(R.id.addline, "setColorFilter", ink(c));
    }

    static void notes(RemoteViews rv, Context c) {
        frame(rv, c);
        rv.setTextColor(R.id.ntxt, text(c));
        rv.setTextColor(R.id.ncount, muted(c));
        rv.setTextColor(R.id.nempty, muted(c));
        rv.setTextColor(R.id.nadd, muted(c));
        rv.setInt(R.id.addline, "setColorFilter", ink(c));
    }

    /** Outlined row card used by every list item. */
    static void rowCard(RemoteViews rv, Context c) {
        rv.setInt(R.id.item_bg, "setColorFilter", row(c));
        rv.setInt(R.id.item_line, "setColorFilter", ink(c));
    }

    /** Check box: outline when open, red fill plus tick when done (same as the app's check boxes). */
    static void box(RemoteViews rv, Context c, int boxId, int tickId, boolean done) {
        rv.setImageViewResource(boxId, done ? R.drawable.ic_check_fill : R.drawable.ic_check_off);
        rv.setInt(boxId, "setColorFilter", done ? fill(c) : muted(c));
        rv.setInt(tickId, "setColorFilter", onFill(c));
        rv.setViewVisibility(tickId, done ? android.view.View.VISIBLE : android.view.View.GONE);
    }

    static float dp(Context c, float v) { return v * c.getResources().getDisplayMetrics().density; }

    /** Card background for the quick-add pop-up: outline + hard shadow, built from the live theme. */
    static LayerDrawable popCard(Context c) {
        int sh = Math.round(dp(c, 3));
        GradientDrawable s = new GradientDrawable();
        s.setColor(shadow(c)); s.setCornerRadius(dp(c, 22));
        GradientDrawable f = new GradientDrawable();
        f.setColor(surface(c)); f.setCornerRadius(dp(c, 22)); f.setStroke(Math.round(dp(c, 2)), ink(c));
        LayerDrawable l = new LayerDrawable(new android.graphics.drawable.Drawable[] { s, f });
        l.setLayerInset(0, sh, sh, 0, 0);
        l.setLayerInset(1, 0, 0, sh, sh);
        return l;
    }

    static GradientDrawable field(Context c) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(row(c)); g.setCornerRadius(dp(c, 12)); g.setStroke(Math.round(dp(c, 1.5f)), ink(c));
        return g;
    }

    static GradientDrawable button(Context c) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(fill(c)); g.setCornerRadius(dp(c, 14)); g.setStroke(Math.round(dp(c, 2)), ink(c));
        return g;
    }
}
