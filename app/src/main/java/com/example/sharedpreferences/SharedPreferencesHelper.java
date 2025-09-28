package com.example.sharedpreferences;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Set;

/**
 * SharedPreferencesHelper - A utility class demonstrating best practices
 * for working with SharedPreferences in Android
 *
 * This class shows:
 * - Singleton pattern for SharedPreferences management
 * - Type-safe methods for different data types
 * - Centralized key management
 * - Easy-to-use API for common operations
 */
public class SharedPreferencesHelper {

    private static final String PREF_FILE_NAME = "app_preferences";
    private static SharedPreferencesHelper instance;
    private SharedPreferences sharedPreferences;

    // Private constructor to prevent direct instantiation
    private SharedPreferencesHelper(Context context) {
        sharedPreferences = context.getApplicationContext()
                .getSharedPreferences(PREF_FILE_NAME, Context.MODE_PRIVATE);
    }

    /**
     * Get singleton instance of SharedPreferencesHelper
     * @param context Application context
     * @return SharedPreferencesHelper instance
     */
    public static synchronized SharedPreferencesHelper getInstance(Context context) {
        if (instance == null) {
            instance = new SharedPreferencesHelper(context);
        }
        return instance;
    }

    // ========== STRING OPERATIONS ==========

    /**
     * Save a string value
     */
    public void putString(String key, String value) {
        sharedPreferences.edit().putString(key, value).apply();
    }

    /**
     * Get a string value with default
     */
    public String getString(String key, String defaultValue) {
        return sharedPreferences.getString(key, defaultValue);
    }

    /**
     * Get a string value (returns empty string if not found)
     */
    public String getString(String key) {
        return getString(key, "");
    }

    // ========== INTEGER OPERATIONS ==========

    /**
     * Save an integer value
     */
    public void putInt(String key, int value) {
        sharedPreferences.edit().putInt(key, value).apply();
    }

    /**
     * Get an integer value with default
     */
    public int getInt(String key, int defaultValue) {
        return sharedPreferences.getInt(key, defaultValue);
    }

    /**
     * Get an integer value (returns 0 if not found)
     */
    public int getInt(String key) {
        return getInt(key, 0);
    }

    // ========== BOOLEAN OPERATIONS ==========

    /**
     * Save a boolean value
     */
    public void putBoolean(String key, boolean value) {
        sharedPreferences.edit().putBoolean(key, value).apply();
    }

    /**
     * Get a boolean value with default
     */
    public boolean getBoolean(String key, boolean defaultValue) {
        return sharedPreferences.getBoolean(key, defaultValue);
    }

    /**
     * Get a boolean value (returns false if not found)
     */
    public boolean getBoolean(String key) {
        return getBoolean(key, false);
    }

    // ========== LONG OPERATIONS ==========

    /**
     * Save a long value
     */
    public void putLong(String key, long value) {
        sharedPreferences.edit().putLong(key, value).apply();
    }

    /**
     * Get a long value with default
     */
    public long getLong(String key, long defaultValue) {
        return sharedPreferences.getLong(key, defaultValue);
    }

    /**
     * Get a long value (returns 0 if not found)
     */
    public long getLong(String key) {
        return getLong(key, 0L);
    }

    // ========== FLOAT OPERATIONS ==========

    /**
     * Save a float value
     */
    public void putFloat(String key, float value) {
        sharedPreferences.edit().putFloat(key, value).apply();
    }

    /**
     * Get a float value with default
     */
    public float getFloat(String key, float defaultValue) {
        return sharedPreferences.getFloat(key, defaultValue);
    }

    /**
     * Get a float value (returns 0.0f if not found)
     */
    public float getFloat(String key) {
        return getFloat(key, 0.0f);
    }

    // ========== STRING SET OPERATIONS ==========

    /**
     * Save a string set
     */
    public void putStringSet(String key, Set<String> value) {
        sharedPreferences.edit().putStringSet(key, value).apply();
    }

    /**
     * Get a string set with default
     */
    public Set<String> getStringSet(String key, Set<String> defaultValue) {
        return sharedPreferences.getStringSet(key, defaultValue);
    }

    // ========== UTILITY OPERATIONS ==========

    /**
     * Check if a key exists
     */
    public boolean contains(String key) {
        return sharedPreferences.contains(key);
    }

    /**
     * Remove a specific key
     */
    public void remove(String key) {
        sharedPreferences.edit().remove(key).apply();
    }

    /**
     * Clear all preferences
     */
    public void clear() {
        sharedPreferences.edit().clear().apply();
    }

    /**
     * Get all preferences as a map
     */
    public java.util.Map<String, ?> getAll() {
        return sharedPreferences.getAll();
    }

    /**
     * Register a listener for preference changes
     */
    public void registerOnSharedPreferenceChangeListener(
            SharedPreferences.OnSharedPreferenceChangeListener listener) {
        sharedPreferences.registerOnSharedPreferenceChangeListener(listener);
    }

    /**
     * Unregister a preference change listener
     */
    public void unregisterOnSharedPreferenceChangeListener(
            SharedPreferences.OnSharedPreferenceChangeListener listener) {
        sharedPreferences.unregisterOnSharedPreferenceChangeListener(listener);
    }

    // ========== BATCH OPERATIONS ==========

    /**
     * Batch editor for multiple operations
     * Use this when you need to save multiple values at once
     */
    public static class BatchEditor {
        private SharedPreferences.Editor editor;

        private BatchEditor(SharedPreferences.Editor editor) {
            this.editor = editor;
        }

        public BatchEditor putString(String key, String value) {
            editor.putString(key, value);
            return this;
        }

        public BatchEditor putInt(String key, int value) {
            editor.putInt(key, value);
            return this;
        }

        public BatchEditor putBoolean(String key, boolean value) {
            editor.putBoolean(key, value);
            return this;
        }

        public BatchEditor putLong(String key, long value) {
            editor.putLong(key, value);
            return this;
        }

        public BatchEditor putFloat(String key, float value) {
            editor.putFloat(key, value);
            return this;
        }

        public BatchEditor remove(String key) {
            editor.remove(key);
            return this;
        }

        /**
         * Apply all changes asynchronously
         */
        public void apply() {
            editor.apply();
        }

        /**
         * Commit all changes synchronously
         * @return true if successful
         */
        public boolean commit() {
            return editor.commit();
        }
    }

    /**
     * Start a batch edit session
     */
    public BatchEditor edit() {
        return new BatchEditor(sharedPreferences.edit());
    }
}
