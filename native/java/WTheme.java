package com.sprintly.app;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.widget.RemoteViews;

/**
 * Widget colours follow the PHONE's own light / dark setting (res/values and res/values-night),
 * with Sprintly red as the only accent. Soft rounded cards, pill rows, round check boxes.
 */
final class WTheme {
    private WTheme() {}
    private static int col(Context c, int id) { return androidx.core.content.ContextCompat.getColor(c, id); }
    static int surface(Context c) { return col(c, R.color.w_surface); }
    static int row(Context c) { return col(c, R.color.w_row); }
    static int text(Context c) { return col(c, R.color.w_text); }
    static int muted(Context c) { return col(c, R.color.w_muted); }
    static int line(Context c) { return col(c, R.color.w_line); }
    static int accent(Context c) { return col(c, R.color.w_accent); }
    static int fill(Context c) { return accent(c); }
    static int onFill(Context c) { return col(c, R.color.w_onaccent); }

    private static void frame(RemoteViews rv, Context c) {
        rv.setInt(R.id.wbg, "setColorFilter", surface(c));
    }

    static void routine(RemoteViews rv, Context c) {
        frame(rv, c);
        rv.setTextColor(R.id.pct, text(c));
        rv.setTextColor(R.id.rtxt, text(c));
        rv.setTextColor(R.id.left, muted(c));
        rv.setTextColor(R.id.streak, accent(c));
        rv.setTextColor(R.id.rstreaklbl, muted(c));
        rv.setTextColor(R.id.rtap, muted(c));
        rv.setTextColor(R.id.rup, accent(c));
        rv.setTextColor(R.id.rdown, accent(c));
        rv.setTextColor(R.id.rempty, muted(c));
        rv.setInt(R.id.rdiv, "setBackgroundColor", 0);
    }

    static void todo(RemoteViews rv, Context c) {
        frame(rv, c);
        rv.setTextColor(R.id.ttxt, text(c));
        rv.setTextColor(R.id.tcount, muted(c));
        rv.setTextColor(R.id.tup, accent(c));
        rv.setTextColor(R.id.tdown, accent(c));
        rv.setTextColor(R.id.tempty, muted(c));
        rv.setTextColor(R.id.tadd, accent(c));
        rv.setInt(R.id.addline, "setColorFilter", line(c));
    }

    static void notes(RemoteViews rv, Context c) {
        frame(rv, c);
        rv.setTextColor(R.id.ntxt, text(c));
        rv.setTextColor(R.id.ncount, muted(c));
        rv.setTextColor(R.id.nempty, muted(c));
        rv.setTextColor(R.id.nadd, muted(c));
        rv.setInt(R.id.addline, "setColorFilter", line(c));
    }

    /** Pill / tonal row used by every list item. */
    static void rowCard(RemoteViews rv, Context c) {
        rv.setInt(R.id.item_bg, "setColorFilter", row(c));
    }

    /** Round check box: outline when open, accent fill plus tick when done. */
    static void box(RemoteViews rv, Context c, int boxId, int tickId, boolean done) {
        rv.setImageViewResource(boxId, done ? R.drawable.ic_check_fill : R.drawable.ic_check_off);
        rv.setInt(boxId, "setColorFilter", done ? accent(c) : line(c));
        rv.setInt(tickId, "setColorFilter", onFill(c));
        rv.setViewVisibility(tickId, done ? android.view.View.VISIBLE : android.view.View.GONE);
    }

    static float dp(Context c, float v) { return v * c.getResources().getDisplayMetrics().density; }

    static GradientDrawable popCard(Context c) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(surface(c)); g.setCornerRadius(dp(c, 28));
        return g;
    }

    static GradientDrawable field(Context c) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(row(c)); g.setCornerRadius(dp(c, 16));
        return g;
    }

    static GradientDrawable button(Context c) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(accent(c)); g.setCornerRadius(dp(c, 22));
        return g;
    }
}
