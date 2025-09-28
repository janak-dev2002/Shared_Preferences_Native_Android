package com.example.sharedpreferences;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.textfield.TextInputEditText;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    // SharedPreferences file names - different files for different types of data
    private static final String USER_PREFS = "com.example.sharedpreferences.user_preferences";
    // Note: For app settings, we now use getDefaultSharedPreferences() as per Android documentation
    private static final String COUNTER_PREFS = "com.example.sharedpreferences.counter_preferences";

    // Keys for SharedPreferences
    private static final String KEY_USERNAME = "username";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_NOTIFICATIONS = "notifications_enabled";
    private static final String KEY_DARK_MODE = "dark_mode_enabled";
    private static final String KEY_REMEMBER_LOGIN = "remember_login";
    private static final String KEY_LAUNCH_COUNT = "launch_count";
    private static final String KEY_LAST_LAUNCH = "last_launch_time";

    // UI Components
    private TextInputEditText etUsername, etEmail;
    private Switch switchNotifications, switchDarkMode, switchRememberLogin;
    private TextView tvLaunchCount, tvLastLaunched;
    private Button btnSaveProfile, btnLoadProfile, btnResetCounter, btnClearAll, btnShowData;

    // SharedPreferences instances
    private SharedPreferences userPrefs;
    private SharedPreferences settingsPrefs; // This will now use default shared preferences
    private SharedPreferences counterPrefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initializeSharedPreferences();
        initializeViews();
        setupClickListeners();
        loadSavedData();
        updateLaunchCounter();
    }

    /**
     * Initialize SharedPreferences instances
     * MODE_PRIVATE: Only this app can access the preferences
     */
    private void initializeSharedPreferences() {
        userPrefs = getSharedPreferences(USER_PREFS, MODE_PRIVATE);
        settingsPrefs = PreferenceManager.getDefaultSharedPreferences(this); // Using default shared preferences
        counterPrefs = getSharedPreferences(COUNTER_PREFS, MODE_PRIVATE);
    }

    /**
     * Initialize UI components
     */
    private void initializeViews() {
        // Text inputs
        etUsername = findViewById(R.id.etUsername);
        etEmail = findViewById(R.id.etEmail);

        // Switches
        switchNotifications = findViewById(R.id.switchNotifications);
        switchDarkMode = findViewById(R.id.switchDarkMode);
        switchRememberLogin = findViewById(R.id.switchRememberLogin);

        // TextViews
        tvLaunchCount = findViewById(R.id.tvLaunchCount);
        tvLastLaunched = findViewById(R.id.tvLastLaunched);

        // Buttons
        btnSaveProfile = findViewById(R.id.btnSaveProfile);
        btnLoadProfile = findViewById(R.id.btnLoadProfile);
        btnResetCounter = findViewById(R.id.btnResetCounter);
        btnClearAll = findViewById(R.id.btnClearAll);
        btnShowData = findViewById(R.id.btnShowData);
    }

    /**
     * Setup click listeners for all interactive components
     */
    private void setupClickListeners() {
        // Profile buttons
        btnSaveProfile.setOnClickListener(v -> saveUserProfile());
        btnLoadProfile.setOnClickListener(v -> loadUserProfile());

        // Settings switches - save immediately when changed
        switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
            settingsPrefs.edit().putBoolean(KEY_NOTIFICATIONS, isChecked).apply();
            String message = getString(isChecked ? R.string.notifications_enabled : R.string.notifications_disabled);
            showToast(message);
        });

        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            settingsPrefs.edit().putBoolean(KEY_DARK_MODE, isChecked).apply();
            String message = getString(isChecked ? R.string.dark_mode_enabled : R.string.dark_mode_disabled);
            showToast(message);
        });

        switchRememberLogin.setOnCheckedChangeListener((buttonView, isChecked) -> {
            settingsPrefs.edit().putBoolean(KEY_REMEMBER_LOGIN, isChecked).apply();
            String message = getString(isChecked ? R.string.remember_login_enabled : R.string.remember_login_disabled);
            showToast(message);
        });

        // Counter and utility buttons
        btnResetCounter.setOnClickListener(v -> resetLaunchCounter());
        btnClearAll.setOnClickListener(v -> clearAllData());
        btnShowData.setOnClickListener(v -> showAllStoredData());
    }

    /**
     * Load all saved data when the app starts
     */
    private void loadSavedData() {
        loadUserProfile();
        loadSettings();
        loadCounterData();
    }

    /**
     * Save user profile data to SharedPreferences
     * Demonstrates: putString() and apply() vs commit()
     */
    private void saveUserProfile() {
        String username = "";
        String email = "";

        // Safe null checks for EditText content
        if (etUsername.getText() != null) {
            username = etUsername.getText().toString().trim();
        }
        if (etEmail.getText() != null) {
            email = etEmail.getText().toString().trim();
        }

        if (TextUtils.isEmpty(username) || TextUtils.isEmpty(email)) {
            showToast(getString(R.string.enter_username_email));
            return;
        }

        // Using Editor to save multiple values
        SharedPreferences.Editor editor = userPrefs.edit();
        editor.putString(KEY_USERNAME, username);
        editor.putString(KEY_EMAIL, email);

        // apply() is asynchronous and faster
        // commit() is synchronous and returns boolean
        editor.apply();

        showToast(getString(R.string.profile_saved));
    }

    /**
     * Load user profile data from SharedPreferences
     * Demonstrates: getString() with default values
     */
    private void loadUserProfile() {

        // Using default values to handle cases where data doesn't exist
        String username = userPrefs.getString(KEY_USERNAME, "");
        String email = userPrefs.getString(KEY_EMAIL, "");

        etUsername.setText(username);
        etEmail.setText(email);

        if (!TextUtils.isEmpty(username) && !TextUtils.isEmpty(email)) {
            showToast(getString(R.string.profile_loaded_format, username));
        }
    }

    /**
     * Load settings from SharedPreferences
     * Demonstrates: getBoolean() with default values
     */
    private void loadSettings() {
        // Load boolean preferences with default values
        boolean notificationsEnabled = settingsPrefs.getBoolean(KEY_NOTIFICATIONS, true);
        boolean darkModeEnabled = settingsPrefs.getBoolean(KEY_DARK_MODE, false);
        boolean rememberLogin = settingsPrefs.getBoolean(KEY_REMEMBER_LOGIN, false);

        // Set switch states without triggering listeners
        switchNotifications.setOnCheckedChangeListener(null);
        switchDarkMode.setOnCheckedChangeListener(null);
        switchRememberLogin.setOnCheckedChangeListener(null);

        switchNotifications.setChecked(notificationsEnabled);
        switchDarkMode.setChecked(darkModeEnabled);
        switchRememberLogin.setChecked(rememberLogin);

        // Re-attach listeners
        setupSwitchListeners();
    }

    /**
     * Re-attach switch listeners after loading saved states
     */
    private void setupSwitchListeners() {

        switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
            settingsPrefs.edit().putBoolean(KEY_NOTIFICATIONS, isChecked).apply();
            String message = getString(isChecked ? R.string.notifications_enabled : R.string.notifications_disabled);
            showToast(message);
        });

        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            settingsPrefs.edit().putBoolean(KEY_DARK_MODE, isChecked).apply();
            String message = getString(isChecked ? R.string.dark_mode_enabled : R.string.dark_mode_disabled);
            showToast(message);
        });

        switchRememberLogin.setOnCheckedChangeListener((buttonView, isChecked) -> {
            settingsPrefs.edit().putBoolean(KEY_REMEMBER_LOGIN, isChecked).apply();
            String message = getString(isChecked ? R.string.remember_login_enabled : R.string.remember_login_disabled);
            showToast(message);
        });
    }

    /**
     * Update launch counter and last launch time
     * Demonstrates: putInt(), putLong() and working with timestamps
     */
    private void updateLaunchCounter() {
        SharedPreferences.Editor editor = counterPrefs.edit();

        // Increment launch count
        int currentCount = counterPrefs.getInt(KEY_LAUNCH_COUNT, 0);
        editor.putInt(KEY_LAUNCH_COUNT, currentCount + 1);

        // Save current timestamp
        long currentTime = System.currentTimeMillis();
        editor.putLong(KEY_LAST_LAUNCH, currentTime);

        editor.apply();

        loadCounterData();
    }

    /**
     * Load and display counter data
     * Demonstrates: getInt(), getLong() and date formatting
     */
    private void loadCounterData() {
        int launchCount = counterPrefs.getInt(KEY_LAUNCH_COUNT, 0);
        long lastLaunchTime = counterPrefs.getLong(KEY_LAST_LAUNCH, 0);

        tvLaunchCount.setText(getString(R.string.launch_count_format, launchCount));

        if (lastLaunchTime > 0) {
            SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy 'at' HH:mm", Locale.getDefault());
            String lastLaunchStr = sdf.format(new Date(lastLaunchTime));
            tvLastLaunched.setText(getString(R.string.last_launched_format, lastLaunchStr));
        } else {
            tvLastLaunched.setText(getString(R.string.last_launched_never));
        }
    }

    /**
     * Reset launch counter
     * Demonstrates: remove() and clear() methods
     */
    private void resetLaunchCounter() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.reset_counter_title)
                .setMessage(R.string.reset_counter_message)
                .setPositiveButton(R.string.yes, (dialog, which) -> {
                    SharedPreferences.Editor editor = counterPrefs.edit();
                    editor.remove(KEY_LAUNCH_COUNT);
                    editor.remove(KEY_LAST_LAUNCH);
                    editor.apply();

                    loadCounterData();
                    showToast(getString(R.string.counter_reset));
                })
                .setNegativeButton(R.string.no, null)
                .show();
    }

    /**
     * Clear all SharedPreferences data
     * Demonstrates: clear() method for complete cleanup
     */
    private void clearAllData() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.clear_all_title)
                .setMessage(R.string.clear_all_message)
                .setPositiveButton(R.string.yes, (dialog, which) -> {
                    // Clear all SharedPreferences files
                    userPrefs.edit().clear().apply();
                    settingsPrefs.edit().clear().apply();
                    counterPrefs.edit().clear().apply();

                    // Reset UI to default state
                    etUsername.setText("");
                    etEmail.setText("");
                    switchNotifications.setChecked(true);
                    switchDarkMode.setChecked(false);
                    switchRememberLogin.setChecked(false);
                    tvLaunchCount.setText(getString(R.string.launch_count_zero));
                    tvLastLaunched.setText(getString(R.string.last_launched_never));

                    showToast(getString(R.string.all_data_cleared));
                })
                .setNegativeButton(R.string.no, null)
                .show();
    }

    /**
     * Show all stored data in a dialog
     * Demonstrates: getAll() method to retrieve all key-value pairs
     */
    private void showAllStoredData() {
        StringBuilder data = new StringBuilder();

        // Get all data from each SharedPreferences file
        data.append(getString(R.string.user_preferences_header)).append("\n");
        Map<String, ?> userMap = userPrefs.getAll();
        for (Map.Entry<String, ?> entry : userMap.entrySet()) {
            data.append("• ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }

        data.append("\n").append(getString(R.string.settings_preferences_header)).append("\n");
        Map<String, ?> settingsMap = settingsPrefs.getAll();
        for (Map.Entry<String, ?> entry : settingsMap.entrySet()) {
            data.append("• ").append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }

        data.append("\n").append(getString(R.string.counter_preferences_header)).append("\n");
        Map<String, ?> counterMap = counterPrefs.getAll();
        for (Map.Entry<String, ?> entry : counterMap.entrySet()) {
            String value = entry.getValue().toString();
            if (entry.getKey().equals(KEY_LAST_LAUNCH) && !value.equals("0")) {
                // Format timestamp for better readability
                long timestamp = Long.parseLong(value);
                SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy 'at' HH:mm", Locale.getDefault());
                value = sdf.format(new Date(timestamp));
            }
            data.append("• ").append(entry.getKey()).append(": ").append(value).append("\n");
        }

        String finalData = data.toString().trim();
        String expectedEmpty = getString(R.string.user_preferences_header) + "\n\n" +
                              getString(R.string.settings_preferences_header) + "\n\n" +
                              getString(R.string.counter_preferences_header);

        if (finalData.equals(expectedEmpty)) {
            finalData = getString(R.string.no_data_stored);
        }

        new AlertDialog.Builder(this)
                .setTitle(R.string.all_stored_data_title)
                .setMessage(finalData)
                .setPositiveButton(R.string.ok, null)
                .show();
    }

    /**
     * Utility method to show toast messages
     */
    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}