package com.personal.murphmirror.bridge;

import android.app.Activity;
import android.app.SearchManager;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

/** Passes the title from an Alexa "on YouTube" request to MurphMirror, then closes. */
public class BridgeActivity extends Activity {

    private static final String TARGET_PACKAGE = "com.personal.murphmirror.tv";
    private static final String TARGET_ACTIVITY = TARGET_PACKAGE + ".VoiceBridgeActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        forward(getIntent());
        finish();
    }

    private void forward(Intent source) {
        String query = queryFrom(source);
        if (query == null) {
            // Shows what Alexa actually sent, so an unknown format can be added.
            show("No search text found: " + source.toUri(0));
            return;
        }
        Intent search = new Intent("android.media.action.MEDIA_PLAY_FROM_SEARCH")
                .setClassName(TARGET_PACKAGE, TARGET_ACTIVITY)
                .putExtra(SearchManager.QUERY, query)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        try {
            startActivity(search);
        } catch (ActivityNotFoundException e) {
            show("Install MurphMirror first");
        }
    }

    private static String queryFrom(Intent intent) {
        String extra = intent.getStringExtra(SearchManager.QUERY);
        if (extra != null && !extra.trim().isEmpty()) {
            return extra.trim();
        }
        Uri data = intent.getData();
        if (data == null || !data.isHierarchical()) {
            return null;
        }
        for (String key : new String[] {"search_query", "query", "q"}) {
            String value = data.getQueryParameter(key);
            if (value != null && !value.trim().isEmpty()) {
                return value.trim();
            }
        }
        return null;
    }

    private void show(String message) {
        Toast.makeText(getApplicationContext(), message, Toast.LENGTH_LONG).show();
    }
}
