package com.sprintly.app;

import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import androidx.activity.OnBackPressedCallback;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        registerPlugin(SprintlyWidgetsPlugin.class);
        super.onCreate(savedInstanceState);
        remember(getIntent());
        // Back closes the open note / pop-up / page first; the app only closes from the home screen.
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                final OnBackPressedCallback self = this;
                WebView w = getBridge() == null ? null : getBridge().getWebView();
                if (w == null) { passOn(self); return; }
                w.evaluateJavascript(
                    "(function(){try{return !!(window.__sprintlyBack&&window.__sprintlyBack());}catch(e){return false;}})()",
                    v -> { if (!"true".equals(v)) passOn(self); });
            }
        });
    }

    private void passOn(OnBackPressedCallback cb) {
        cb.setEnabled(false);
        getOnBackPressedDispatcher().onBackPressed();
        cb.setEnabled(true);
    }

    @Override
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        remember(intent);
    }

    /** A widget tap says where to go (e.g. the Notes page); the web app picks it up with SprintlyWidgets.pull(). */
    private void remember(Intent i) {
        if (i == null) return;
        String t = i.getStringExtra("sprintly_open");
        if (t != null) {
            WidgetStore.setOpen(this, t);
            i.removeExtra("sprintly_open");
        }
    }
}
