package com.example.bookvault.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class PreferenceHelper {
    private static final String PREF_NAME = "book_vault_prefs";
    private static final String KEY_IS_GRID = "key_is_grid_layout";

    public static void setLayoutAsGrid(Context context, boolean isGrid) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit().putBoolean(KEY_IS_GRID, isGrid).apply();
    }

    public static boolean isGridLayout(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getBoolean(KEY_IS_GRID, false); // الافتراضي هو الوضع الخطي Linear
    }
}
