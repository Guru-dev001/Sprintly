package com.sprintly.app;

import android.content.Context;
import android.widget.RemoteViews;

/** Colours the widgets take from the app's current theme (pushed by the app on every sync). */
final class WTheme {
    private WTheme() {}
    static int surface(Context c) { return WidgetStore.col(c, "surface", 0xFF151D28); }
    static int row(Context c) { return WidgetStore.col(c, "surface2", 0xFF1D2735); }
    static int line(Context c) { return WidgetStore.col(c, "border", 0xFF2A3547); }
    static int text(Context c) { return WidgetStore.col(c, "text", 0xFFF3EEE6); }
    static int muted(Context c) { return WidgetStore.col(c, "muted", 0xFF8E99AB); }
    static int accent(Context c) { return WidgetStore.col(c, "accent", 0xFFE8702A); }

    private static void frame(RemoteViews rv, Context c) {
        rv.setInt(R.id.wbg, "setColorFilter", surface(c));
        rv.setInt(R.id.wline, "setColorFilter", line(c));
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
        rv.setInt(R.id.rdiv, "setBackgroundColor", line(c));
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

    /** Check box: outline when open, accent fill plus tick when done. */
    static void box(RemoteViews rv, Context c, int boxId, int tickId, boolean done) {
        rv.setImageViewResource(boxId, done ? R.drawable.ic_check_fill : R.drawable.ic_check_off);
        rv.setInt(boxId, "setColorFilter", done ? accent(c) : muted(c));
        rv.setViewVisibility(tickId, done ? android.view.View.VISIBLE : android.view.View.GONE);
    }
}
