package com.example.mob1_final_project_deema_al_maqadma_23230766.utils;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * أداة لحفظ واسترجاع نمط عرض القائمة (Linear أو Grid) عبر SharedPreferences.
 */
public class LayoutPrefsManager {

    private static final String PREF_NAME = "lexicon_shelf_prefs";
    private static final String KEY_IS_GRID = "is_grid_layout";

    private final SharedPreferences sharedPreferences;

    public LayoutPrefsManager(Context context) {
        this.sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void saveGridMode(boolean isGrid) {
        sharedPreferences.edit().putBoolean(KEY_IS_GRID, isGrid).apply();
    }

    public boolean isGridMode() {
        return sharedPreferences.getBoolean(KEY_IS_GRID, false);
    }
}