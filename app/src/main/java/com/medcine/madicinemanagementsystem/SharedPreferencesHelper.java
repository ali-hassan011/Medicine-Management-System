package com.medcine.madicinemanagementsystem;

import android.content.Context;
import android.content.SharedPreferences;

public class SharedPreferencesHelper {
    private static final String PREF_NAME = "MedicinePrefs";
    private static final String KEY_API_BASE_URL = "api_base_url";

    private SharedPreferences prefs;

    public SharedPreferencesHelper(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void setApiBaseUrl(String url) {
        prefs.edit().putString(KEY_API_BASE_URL, url).apply();
    }

    public String getApiBaseUrl(String defaultUrl) {
        return prefs.getString(KEY_API_BASE_URL, defaultUrl);
    }
}
