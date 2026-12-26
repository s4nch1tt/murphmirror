package com.personal.murphmirror.bridge;

import android.app.Activity;
import android.app.SearchManager;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import java.util.regex.Pattern;

/**
 * Receives Alexa "on YouTube" requests. Searches naming NetMirror go to MurphMirror,
 * everything else goes to SmartTube unchanged.
 */
public class BridgeActivity extends Activity {

    private static final String TARGET_PACKAGE = "com.personal.murphmirror.tv";
    private static final String TARGET_ACTIVITY = TARGET_PACKAGE + ".VoiceBridgeActivity";

    /** "netmirror", "net mirror", "murphmirror", with an optional leading "in" or "on". */
    private static final Pattern MIRROR = Pattern.compile(
            "(\\b(in|on)\\s+)?\\b(net|murph)[\\s-]*mirror\\b", Pattern.CASE_INSENSITIVE);

    private static final String SMARTTUBE_ACTIVITY =
            "com.liskovsoft.smartyoutubetv2.tv.ui.main.SplashActivity";
    private static final String[] SMARTTUBE_PACKAGES = {
        "org.smarttube.stable",
        "org.smarttube.beta",
        "app.smarttube.fdroid",
        "com.armanich.youtube",
        "com.armanych.youtube",
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        forward(getIntent());
        finish();
    }

    private void forward(Intent source) {
        String query = queryFrom(source);
        if (query != null && MIRROR.matcher(query).find()) {
            openMirror(MIRROR.matcher(query).replaceAll(" ").replaceAll("\\s+", " ").trim());
        } else if (!openSmartTube(source)) {
            if (query != null) {
                openMirror(query);
            } else {
                show("Install SmartTube or MurphMirror first");
            }
        }
    }

    private void openMirror(String query) {
        Intent search = new Intent("android.media.action.MEDIA_PLAY_FROM_SEARCH")
                .setClassName(TARGET_PACKAGE, TARGET_ACTIVITY)
                .putExtra(SearchManager.QUERY, query)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        if (!start(search)) {
            show("Install MurphMirror first");
        }
    }

    /** Hands the original request to whichever SmartTube build is installed. */
    private boolean openSmartTube(Intent source) {
        for (String packageName : SMARTTUBE_PACKAGES) {
            Intent copy = new Intent(source)
                    .setClassName(packageName, SMARTTUBE_ACTIVITY)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    .putExtra("bridge_package_name", getPackageName());
            if (start(copy)) {
                return true;
            }
        }
        return false;
    }

    private boolean start(Intent intent) {
        try {
            startActivity(intent);
            return true;
        } catch (ActivityNotFoundException | SecurityException e) {
            return false;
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
