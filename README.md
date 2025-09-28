# SharedPreferences Demo App

## Overview

This Android application demonstrates comprehensive usage of SharedPreferences for storing and managing persistent data in Android. It's designed as an educational tool to help developers learn about SharedPreferences through practical examples, following Android's official documentation and best practices.

## Features Demonstrated

### 1. **User Profile Management**
- Save and load user information (username, email)
- Form validation and error handling
- String data storage with proper null checking
- Uses custom named SharedPreferences file

### 2. **App Settings (Following Android Best Practices)**
- Toggle switches for notifications, dark mode, and login preferences
- **Uses `getDefaultSharedPreferences()`** as recommended by Android documentation
- Immediate persistence of boolean values
- Real-time feedback through toast messages
- Compatible with Android's preference framework

### 3. **Usage Analytics**
- Launch counter that increments each time the app starts
- Last launch timestamp tracking
- Integer and Long data type demonstration
- Uses custom named SharedPreferences file

### 4. **Data Management**
- View all stored SharedPreferences data from multiple files
- Clear specific data (reset counter)
- Clear all application data
- **Demonstrates three different SharedPreferences approaches**

## Key Learning Points

### SharedPreferences Concepts Covered:
- **Multiple preference files** for data organization
- **Default SharedPreferences** for app settings (Android best practice)
- **Custom named files** for specific data types
- **All supported data types**: String, int, long, boolean, float, Set<String>
- **Editor operations**: apply() vs commit()
- **Default values** for safe data retrieval
- **Null safety** and proper error handling
- **Batch operations** for efficiency
- **Data visualization** using getAll()
- **Key management** with constants

### Best Practices Demonstrated:
- Using `PreferenceManager.getDefaultSharedPreferences()` for app settings
- Using string resources for internationalization
- Proper null checks for EditText content
- Organizing preferences by functionality
- Providing user feedback for all operations
- Safe UI updates after data operations

## SharedPreferences Architecture

The app demonstrates three different approaches to SharedPreferences usage:

### 1. **Default SharedPreferences (App Settings)**
```java
// Recommended by Android for app-wide settings
SharedPreferences settingsPrefs = PreferenceManager.getDefaultSharedPreferences(this);
```
- **Used for**: Notifications, Dark Mode, Remember Login settings
- **Benefits**: Framework integration, PreferenceFragment compatibility
- **File location**: Uses Android's default preference file

### 2. **Custom Named Files (User Data)**
```java
// For specific data types that need isolation
SharedPreferences userPrefs = getSharedPreferences("com.example.sharedpreferences.user_preferences", MODE_PRIVATE);
```
- **Used for**: Username, Email (user profile data)
- **Benefits**: Data isolation, custom organization

### 3. **Custom Named Files (Analytics)**
```java
// For analytics or temporary data
SharedPreferences counterPrefs = getSharedPreferences("com.example.sharedpreferences.counter_preferences", MODE_PRIVATE);
```
- **Used for**: Launch count, Last launch timestamp
- **Benefits**: Separate analytics data, easy to clear independently

## Project Structure

```
app/
├── src/main/
│   ├── java/com/example/sharedpreferences/
│   │   ├── MainActivity.java              # Main activity with all SharedPreferences examples
│   │   └── SharedPreferencesHelper.java   # Utility class demonstrating best practices
│   ├── res/
│   │   ├── layout/
│   │   │   └── activity_main.xml          # Modern Material Design UI
│   │   └── values/
│   │       └── strings.xml                # All text resources for internationalization
│   └── AndroidManifest.xml
├── SharedPreferences_Learning_Guide.md    # Comprehensive learning documentation
└── README.md                             # This file
```

## How to Use the Demo

### 1. **User Profile Section**
- Enter a username and email address
- Click "Save Profile" to store in custom SharedPreferences file
- Click "Load Profile" to retrieve stored data
- Try restarting the app to see persistence

### 2. **Settings Section (Default SharedPreferences)**
- Toggle any of the three switches (Notifications, Dark Mode, Remember Login)
- Notice immediate toast feedback
- **These settings use Android's default SharedPreferences**
- Restart the app to verify settings are saved
- Compatible with Android's preference framework

### 3. **Usage Counter Section**
- Observe the launch count increment on each app start
- View the formatted timestamp of last launch
- Use "Reset Counter" to clear only counter data

### 4. **Data Management Section**
- Click "Show All Data" to see data from all three SharedPreferences files
- Use "Clear All Data" to reset the entire app state

## Building and Running

### Prerequisites
- Android Studio Arctic Fox or newer
- Android SDK API 21+ (Android 5.0)
- Java 8 or newer

### Setup Instructions
1. Clone or download this project
2. Open in Android Studio
3. Sync Gradle files
4. Run on device or emulator (API 21+)

### Build Commands
```bash
# Clean build
./gradlew clean

# Build debug APK
./gradlew assembleDebug

# Install on connected device
./gradlew installDebug

# Run tests
./gradlew test
```

## Code Examples

### Default SharedPreferences (Recommended for Settings)
```java
// Get default SharedPreferences (recommended for app settings)
SharedPreferences settingsPrefs = PreferenceManager.getDefaultSharedPreferences(this);

// Save settings
settingsPrefs.edit()
    .putBoolean("notifications_enabled", true)
    .putBoolean("dark_mode_enabled", false)
    .apply();

// Read settings
boolean notifications = settingsPrefs.getBoolean("notifications_enabled", true);
boolean darkMode = settingsPrefs.getBoolean("dark_mode_enabled", false);
```

### Custom Named SharedPreferences (For Specific Data)
```java
// Get custom SharedPreferences for user data
SharedPreferences userPrefs = getSharedPreferences("user_preferences", MODE_PRIVATE);

// Save user data
userPrefs.edit()
    .putString("username", "john_doe")
    .putString("email", "john@example.com")
    .apply();

// Read user data
String username = userPrefs.getString("username", "");
String email = userPrefs.getString("email", "");
```

### Using the Helper Class
```java
SharedPreferencesHelper helper = SharedPreferencesHelper.getInstance(this);

// Save data
helper.putString("key", "value");
helper.putBoolean("setting", true);

// Read data
String value = helper.getString("key", "default");
boolean setting = helper.getBoolean("setting", false);

// Batch operations
helper.edit()
    .putString("name", "John")
    .putInt("age", 25)
    .putBoolean("active", true)
    .apply();
```

## Testing the App

### Manual Testing Checklist
- [ ] Save user profile and verify persistence after app restart
- [ ] Toggle settings switches and check immediate feedback
- [ ] Verify settings use default SharedPreferences (check with "Show All Data")
- [ ] Verify launch counter increments correctly
- [ ] Test "Show All Data" displays data from all three preference files
- [ ] Confirm "Clear All Data" resets everything
- [ ] Test "Reset Counter" affects only counter data
- [ ] Verify proper error handling with empty form fields

### What to Observe
1. **Data Persistence**: All data survives app restarts
2. **Multiple Files**: Three different SharedPreferences files are used appropriately
3. **Default vs Custom**: Settings use default preferences, other data uses custom files
4. **Real-time Updates**: Settings changes are immediately saved
5. **User Feedback**: All operations provide clear feedback
6. **Error Handling**: Invalid inputs are handled gracefully

## Android Documentation Compliance

This project follows Android's official SharedPreferences recommendations:

### ✅ **What We Do Right**
- **App Settings**: Use `getDefaultSharedPreferences()` for app-wide settings
- **Data Organization**: Separate different types of data into appropriate files
- **Framework Integration**: Settings are compatible with PreferenceFragment
- **Performance**: Use `apply()` for asynchronous operations
- **Safety**: Always provide default values when reading preferences

### 📖 **Official Documentation References**
- [Android SharedPreferences Guide](https://developer.android.com/guide/topics/data/data-storage#pref)
- [PreferenceManager.getDefaultSharedPreferences()](https://developer.android.com/reference/android/preference/PreferenceManager#getDefaultSharedPreferences(android.content.Context))

## Learning Resources

### Included Documentation
- `SharedPreferences_Learning_Guide.md` - Complete theoretical guide
- Inline code comments explaining every operation
- `SharedPreferencesHelper.java` - Best practices utility class

### Key Files to Study
1. **MainActivity.java** - Real-world implementation examples
2. **SharedPreferencesHelper.java** - Reusable utility patterns
3. **strings.xml** - Proper resource management
4. **activity_main.xml** - Material Design integration

## Common Use Cases Covered

### App Settings (Default SharedPreferences)
- Theme selection (dark/light mode)
- Notification preferences
- User interface settings
- Accessibility options

### User Data (Custom SharedPreferences)
- Profile information
- Login credentials
- User preferences specific to content

### Analytics & Tracking (Custom SharedPreferences)
- Usage statistics
- Feature usage tracking
- App performance metrics
- User behavior data

## Performance Considerations

### Demonstrated Best Practices
- **apply() vs commit()**: Using appropriate methods for performance
- **Batch operations**: Grouping multiple edits together
- **Default values**: Preventing null pointer exceptions
- **Data organization**: Using appropriate SharedPreferences files
- **Memory efficiency**: Not storing large amounts of data

## Troubleshooting

### Common Issues
1. **Data not persisting**: Ensure you call apply() or commit()
2. **Settings not compatible with PreferenceFragment**: Make sure you use `getDefaultSharedPreferences()`
3. **NullPointerException**: Always provide default values
4. **UI not updating**: Reload data after clearing preferences
5. **Build errors**: Check Android SDK and Gradle versions

### Debug Tips
- Use "Show All Data" feature to inspect stored values from all files
- Check device logs for SharedPreferences file locations
- Verify key names match between save and load operations
- Test with PreferenceFragment to ensure default preferences work correctly

## Next Steps

After understanding this demo:
1. Implement SharedPreferences in your own projects
2. **Use `getDefaultSharedPreferences()` for app settings**
3. Create PreferenceFragment for proper settings screens
4. Learn about data migration strategies for app updates
5. Consider Room Database for complex data storage needs

## Contributing

This is an educational project. Feel free to:
- Add more examples
- Improve code comments
- Enhance the UI/UX
- Add unit tests
- Translate string resources
- Add PreferenceFragment examples

## License

This project is for educational purposes. Use the code examples freely in your own projects.
