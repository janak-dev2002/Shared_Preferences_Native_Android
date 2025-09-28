# SharedPreferences Demo App

## Overview

This Android application demonstrates comprehensive usage of SharedPreferences for storing and managing persistent data in Android. It's designed as an educational tool to help developers learn about SharedPreferences through practical examples.

## Features Demonstrated

### 1. **User Profile Management**
- Save and load user information (username, email)
- Form validation and error handling
- String data storage with proper null checking

### 2. **App Settings**
- Toggle switches for notifications, dark mode, and login preferences
- Immediate persistence of boolean values
- Real-time feedback through toast messages

### 3. **Usage Analytics**
- Launch counter that increments each time the app starts
- Last launch timestamp tracking
- Integer and Long data type demonstration

### 4. **Data Management**
- View all stored SharedPreferences data
- Clear specific data (reset counter)
- Clear all application data
- Multiple SharedPreferences files organization

## Key Learning Points

### SharedPreferences Concepts Covered:
- **Multiple preference files** for data organization
- **All supported data types**: String, int, long, boolean, float, Set<String>
- **Editor operations**: apply() vs commit()
- **Default values** for safe data retrieval
- **Null safety** and proper error handling
- **Batch operations** for efficiency
- **Data visualization** using getAll()
- **Key management** with constants

### Best Practices Demonstrated:
- Using string resources for internationalization
- Proper null checks for EditText content
- Organizing preferences by functionality
- Providing user feedback for all operations
- Safe UI updates after data operations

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
- Click "Save Profile" to store the data
- Click "Load Profile" to retrieve stored data
- Try restarting the app to see persistence

### 2. **Settings Section**
- Toggle any of the three switches
- Notice immediate toast feedback
- Restart the app to verify settings are saved

### 3. **Usage Counter Section**
- Observe the launch count increment on each app start
- View the formatted timestamp of last launch
- Use "Reset Counter" to clear the data

### 4. **Data Management Section**
- Click "Show All Data" to see everything stored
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

### Basic SharedPreferences Usage
```java
// Get SharedPreferences instance
SharedPreferences prefs = getSharedPreferences("my_prefs", MODE_PRIVATE);

// Save data
SharedPreferences.Editor editor = prefs.edit();
editor.putString("username", "john_doe");
editor.putBoolean("notifications", true);
editor.apply(); // or commit()

// Read data
String username = prefs.getString("username", "default_user");
boolean notifications = prefs.getBoolean("notifications", true);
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
- [ ] Verify launch counter increments correctly
- [ ] Test "Show All Data" displays current state
- [ ] Confirm "Clear All Data" resets everything
- [ ] Test "Reset Counter" affects only counter data
- [ ] Verify proper error handling with empty form fields

### What to Observe
1. **Data Persistence**: All data survives app restarts
2. **Multiple Files**: Different types of data are stored separately
3. **Real-time Updates**: Settings changes are immediately saved
4. **User Feedback**: All operations provide clear feedback
5. **Error Handling**: Invalid inputs are handled gracefully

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

### User Preferences
- Theme selection (dark/light mode)
- Notification settings
- Language preferences
- Font size settings

### App State Management
- Login status tracking
- First-run detection
- Usage analytics
- Feature flags

### Data Storage Patterns
- User profile information
- Configuration settings
- Cache management
- Session data

## Performance Considerations

### Demonstrated Best Practices
- **apply() vs commit()**: Using appropriate methods for performance
- **Batch operations**: Grouping multiple edits together
- **Default values**: Preventing null pointer exceptions
- **Data organization**: Using multiple preference files
- **Memory efficiency**: Not storing large amounts of data

## Troubleshooting

### Common Issues
1. **Data not persisting**: Ensure you call apply() or commit()
2. **NullPointerException**: Always provide default values
3. **UI not updating**: Reload data after clearing preferences
4. **Build errors**: Check Android SDK and Gradle versions

### Debug Tips
- Use "Show All Data" feature to inspect stored values
- Check device logs for SharedPreferences file locations
- Verify key names match between save and load operations

## Next Steps

After understanding this demo:
1. Implement SharedPreferences in your own projects
2. Create custom preference classes for specific needs
3. Learn about PreferenceFragment for settings screens
4. Explore data migration strategies for app updates
5. Consider Room Database for complex data storage needs

## Contributing

This is an educational project. Feel free to:
- Add more examples
- Improve code comments
- Enhance the UI/UX
- Add unit tests
- Translate string resources

## License

This project is for educational purposes. Use the code examples freely in your own projects.
