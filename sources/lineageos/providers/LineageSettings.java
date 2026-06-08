package lineageos.providers;

import android.content.ContentResolver;
import android.content.IContentProvider;
import android.net.Uri;
import android.provider.Settings;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LineageSettings {
    public static final AnonymousClass1 sBooleanValidator = new AnonymousClass1();
    public static final AnonymousClass1 sNonNegativeIntegerValidator = new AnonymousClass1();
    public static final AnonymousClass1 sColorValidator = new AnonymousClass1();
    public static final AnonymousClass1 sSecondsFromMidnightValidator = new AnonymousClass1();
    public static final AnonymousClass1 sHardwareKeyActionvalidator = new AnonymousClass1();
    public static final AnonymousClass1 sAlwaysTrueValidator = new AnonymousClass1();

    /* JADX INFO: renamed from: lineageos.providers.LineageSettings$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ContentProviderHolder {
        public IContentProvider mContentProvider;
        public final Object mLock = new Object();
        public final Uri mUri;

        public ContentProviderHolder(Uri uri) {
            this.mUri = uri;
        }

        public final IContentProvider getProvider(ContentResolver contentResolver) {
            IContentProvider iContentProvider;
            synchronized (this.mLock) {
                try {
                    if (this.mContentProvider == null) {
                        this.mContentProvider = contentResolver.acquireProvider(this.mUri.getAuthority());
                    }
                    iContentProvider = this.mContentProvider;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return iContentProvider;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Global extends Settings.NameValueTable {
        public static final AnonymousClass1 TRUST_RESTRICT_USB_VALIDATOR = null;
        public static final AnonymousClass1 __MAGICAL_TEST_PASSING_ENABLER_VALIDATOR = null;
        public static final NameValueCache sNameValueCache;

        static {
            Uri uri = Uri.parse("content://lineagesettings/global");
            sNameValueCache = new NameValueCache("sys.lineage_settings_global_version", uri, "GET_global", "PUT_global", new ContentProviderHolder(uri));
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            AnonymousClass1 anonymousClass12 = LineageSettings.sAlwaysTrueValidator;
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("trust_restrict_usb", anonymousClass1);
            arrayMap.put("___magical_test_passing_enabler", anonymousClass12);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NameValueCache {
        public static final String[] SELECT_VALUE_PROJECTION = {"value"};
        public final String mCallGetCommand;
        public final String mCallSetCommand;
        public final ContentProviderHolder mProviderHolder;
        public final Uri mUri;
        public final HashMap mValues = new HashMap();
        public long mValuesVersion = 0;
        public final String mVersionSystemProperty;

        public NameValueCache(String str, Uri uri, String str2, String str3, ContentProviderHolder contentProviderHolder) {
            this.mVersionSystemProperty = str;
            this.mUri = uri;
            this.mCallGetCommand = str2;
            this.mCallSetCommand = str3;
            this.mProviderHolder = contentProviderHolder;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:77:0x010f  */
        /* JADX WARN: Removed duplicated region for block: B:94:? A[SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r9v0 */
        /* JADX WARN: Type inference failed for: r9v1, types: [android.database.Cursor] */
        /* JADX WARN: Type inference failed for: r9v2 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.String getStringForUser(android.content.ContentResolver r11, java.lang.String r12, int r13) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 275
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: lineageos.providers.LineageSettings.NameValueCache.getStringForUser(android.content.ContentResolver, java.lang.String, int):java.lang.String");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Secure extends Settings.NameValueTable {
        public static final AnonymousClass1 BERRY_BLACK_THEME_VALIDATOR = null;
        public static final Uri CONTENT_URI;
        public static final AnonymousClass1 GESTURE_BACK_EXCLUDE_TOP_VALIDATOR = null;
        public static final ArraySet MOVED_TO_GLOBAL;
        public static final AnonymousClass1 NETWORK_TRAFFIC_AUTOHIDE_VALIDATOR = null;
        public static final AnonymousClass1 NETWORK_TRAFFIC_HIDE_ARROWS_VALIDATOR = null;
        public static final AnonymousClass1 NETWORK_TRAFFIC_MODE_VALIDATOR = null;
        public static final AnonymousClass1 NETWORK_TRAFFIC_POSITION_VALIDATOR = null;
        public static final AnonymousClass1 NETWORK_TRAFFIC_SHOW_UNITS_VALIDATOR = null;
        public static final AnonymousClass1 NETWORK_TRAFFIC_UNITS_VALIDATOR = null;
        public static final AnonymousClass1 TRUST_WARNINGS_VALIDATOR = null;
        public static final AnonymousClass1 VOLUME_PANEL_ON_LEFT_VALIDATOR = null;
        public static final NameValueCache sNameValueCache;

        static {
            Uri uri = Uri.parse("content://lineagesettings/secure");
            CONTENT_URI = uri;
            sNameValueCache = new NameValueCache("sys.lineage_settings_secure_version", uri, "GET_secure", "PUT_secure", new ContentProviderHolder(uri));
            MOVED_TO_GLOBAL = new ArraySet(1);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            AnonymousClass1 anonymousClass12 = new AnonymousClass1();
            AnonymousClass1 anonymousClass13 = new AnonymousClass1();
            AnonymousClass1 anonymousClass14 = LineageSettings.sBooleanValidator;
            AnonymousClass1 anonymousClass15 = new AnonymousClass1();
            AnonymousClass1 anonymousClass16 = new AnonymousClass1();
            AnonymousClass1 anonymousClass17 = new AnonymousClass1();
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("berry_black_theme", anonymousClass14);
            arrayMap.put("gesture_back_exclude_top", anonymousClass1);
            arrayMap.put("network_traffic_mode", anonymousClass12);
            arrayMap.put("network_traffic_position", anonymousClass13);
            arrayMap.put("network_traffic_autohide", anonymousClass14);
            arrayMap.put("network_traffic_hide_arrows", anonymousClass14);
            arrayMap.put("network_traffic_units", anonymousClass15);
            arrayMap.put("network_traffic_show_units", anonymousClass16);
            arrayMap.put("trust_warnings", anonymousClass17);
            arrayMap.put("volume_panel_on_left", anonymousClass14);
        }

        public static int getIntForUser(ContentResolver contentResolver, String str, int i, int i2) {
            String stringForUser = getStringForUser(contentResolver, str, i2);
            if (stringForUser != null) {
                try {
                    return Integer.parseInt(stringForUser);
                } catch (NumberFormatException unused) {
                }
            }
            return i;
        }

        public static String getStringForUser(ContentResolver contentResolver, String str, int i) {
            if (!MOVED_TO_GLOBAL.contains(str)) {
                return sNameValueCache.getStringForUser(contentResolver, str, i);
            }
            Log.w("LineageSettings", "Setting " + str + " has moved from LineageSettings.Secure to LineageSettings.Global, value is unchanged.");
            return Global.sNameValueCache.getStringForUser(contentResolver, str, i);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class System extends Settings.NameValueTable {
        public static final AnonymousClass1 APP_SWITCH_WAKE_SCREEN_VALIDATOR = null;
        public static final AnonymousClass1 ASSIST_WAKE_SCREEN_VALIDATOR = null;
        public static final AnonymousClass1 AUTO_BRIGHTNESS_ONE_SHOT_VALIDATOR = null;
        public static final AnonymousClass1 BACK_WAKE_SCREEN_VALIDATOR = null;
        public static final AnonymousClass1 BATTERY_LIGHT_BRIGHTNESS_LEVEL_VALIDATOR = null;
        public static final AnonymousClass1 BATTERY_LIGHT_ENABLED_VALIDATOR = null;
        public static final AnonymousClass1 BATTERY_LIGHT_FULL_CHARGE_DISABLED_VALIDATOR = null;
        public static final AnonymousClass1 BATTERY_LIGHT_FULL_COLOR_VALIDATOR = null;
        public static final AnonymousClass1 BATTERY_LIGHT_LOW_COLOR_VALIDATOR = null;
        public static final AnonymousClass1 BATTERY_LIGHT_MEDIUM_COLOR_VALIDATOR = null;
        public static final AnonymousClass1 BATTERY_LIGHT_PULSE_VALIDATOR = null;
        public static final AnonymousClass1 BLUETOOTH_ACCEPT_ALL_FILES_VALIDATOR = null;
        public static final AnonymousClass1 BUTTON_BACKLIGHT_ONLY_WHEN_PRESSED_VALIDATOR = null;
        public static final AnonymousClass1 CALL_RECORDING_FORMAT_VALIDATOR = null;
        public static final AnonymousClass1 CAMERA_LAUNCH_VALIDATOR = null;
        public static final AnonymousClass1 CAMERA_SLEEP_ON_RELEASE_VALIDATOR = null;
        public static final AnonymousClass1 CAMERA_WAKE_SCREEN_VALIDATOR = null;
        public static final AnonymousClass1 CHARGING_CONTROL_ENABLED_VALIDATOR = null;
        public static final AnonymousClass1 CHARGING_CONTROL_LIMIT_VALIDATOR = null;
        public static final AnonymousClass1 CHARGING_CONTROL_MODE_VALIDATOR = null;
        public static final AnonymousClass1 CHARGING_CONTROL_START_TIME_VALIDATOR = null;
        public static final AnonymousClass1 CHARGING_CONTROL_TARGET_TIME_VALIDATOR = null;
        public static final AnonymousClass1 CLICK_PARTIAL_SCREENSHOT_VALIDATOR = null;
        public static final Uri CONTENT_URI;
        public static final AnonymousClass1 DISPLAY_ANTI_FLICKER_VALIDATOR = null;
        public static final AnonymousClass1 DISPLAY_AUTO_CONTRAST_VALIDATOR = null;
        public static final AnonymousClass1 DISPLAY_AUTO_OUTDOOR_MODE_VALIDATOR = null;
        public static final AnonymousClass1 DISPLAY_CABC_VALIDATOR = null;
        public static final AnonymousClass1 DISPLAY_COLOR_ADJUSTMENT_VALIDATOR = null;
        public static final AnonymousClass1 DISPLAY_COLOR_ENHANCE_VALIDATOR = null;
        public static final AnonymousClass1 DISPLAY_PICTURE_ADJUSTMENT_VALIDATOR = null;
        public static final AnonymousClass1 DISPLAY_READING_MODE_VALIDATOR = null;
        public static final AnonymousClass1 DISPLAY_TEMPERATURE_DAY_VALIDATOR = null;
        public static final AnonymousClass1 DISPLAY_TEMPERATURE_MODE_VALIDATOR = null;
        public static final AnonymousClass1 DISPLAY_TEMPERATURE_NIGHT_VALIDATOR = null;
        public static final AnonymousClass1 DOUBLE_TAP_SLEEP_GESTURE_VALIDATOR = null;
        public static final AnonymousClass1 ENABLE_MWI_NOTIFICATION_VALIDATOR = null;
        public static final AnonymousClass1 ENABLE_TASKBAR_VALIDATOR = null;
        public static final AnonymousClass1 FAST_CHARGE_MODE_VALIDATOR = null;
        public static final AnonymousClass1 FORCE_SHOW_NAVBAR_VALIDATOR = null;
        public static final AnonymousClass1 HEADSET_CONNECT_PLAYER_VALIDATOR = null;
        public static final AnonymousClass1 HIGH_TOUCH_POLLING_RATE_ENABLE_VALIDATOR = null;
        public static final AnonymousClass1 HIGH_TOUCH_SENSITIVITY_ENABLE_VALIDATOR = null;
        public static final AnonymousClass1 HOME_WAKE_SCREEN_VALIDATOR = null;
        public static final AnonymousClass1 INCREASING_RING_RAMP_UP_TIME_VALIDATOR = null;
        public static final AnonymousClass1 INCREASING_RING_START_VOLUME_VALIDATOR = null;
        public static final AnonymousClass1 INCREASING_RING_VALIDATOR = null;
        public static final AnonymousClass1 KEY_APP_SWITCH_ACTION_VALIDATOR = null;
        public static final AnonymousClass1 KEY_APP_SWITCH_LONG_PRESS_ACTION_VALIDATOR = null;
        public static final AnonymousClass1 KEY_ASSIST_ACTION_VALIDATOR = null;
        public static final AnonymousClass1 KEY_ASSIST_LONG_PRESS_ACTION_VALIDATOR = null;
        public static final AnonymousClass1 KEY_BACK_LONG_PRESS_ACTION_VALIDATOR = null;
        public static final AnonymousClass1 KEY_EDGE_LONG_SWIPE_ACTION_VALIDATOR = null;
        public static final AnonymousClass1 KEY_HOME_DOUBLE_TAP_ACTION_VALIDATOR = null;
        public static final AnonymousClass1 KEY_HOME_LONG_PRESS_ACTION_VALIDATOR = null;
        public static final AnonymousClass1 KEY_MENU_ACTION_VALIDATOR = null;
        public static final AnonymousClass1 KEY_MENU_LONG_PRESS_ACTION_VALIDATOR = null;
        public static final AnonymousClass1 LIVE_DISPLAY_HINTED_VALIDATOR = null;
        public static final AnonymousClass1 LOCKSCREEN_PIN_SCRAMBLE_LAYOUT_VALIDATOR = null;
        public static final AnonymousClass1 LOCKSCREEN_ROTATION_VALIDATOR = null;
        public static final AnonymousClass1 LONG_SCREEN_APPS_VALIDATOR = null;
        public static final AnonymousClass1 MENU_WAKE_SCREENN_VALIDATOR = null;
        public static final ArraySet MOVED_TO_SECURE;
        public static final AnonymousClass1 NAVBAR_LEFT_IN_LANDSCAPE_VALIDATOR = null;
        public static final AnonymousClass1 NAVIGATION_BAR_HINT_VALIDATOR = null;
        public static final AnonymousClass1 NAVIGATION_BAR_MENU_ARROW_KEYS_VALIDATOR = null;
        public static final AnonymousClass1 NAV_BUTTONS_VALIDATOR = null;
        public static final AnonymousClass1 NOTIFICATION_LIGHT_BRIGHTNESS_LEVEL_VALIDATOR = null;
        public static final AnonymousClass1 NOTIFICATION_LIGHT_COLOR_AUTO_VALIDATOR = null;
        public static final AnonymousClass1 NOTIFICATION_LIGHT_PULSE_CALL_COLOR_VALIDATOR = null;
        public static final AnonymousClass1 NOTIFICATION_LIGHT_PULSE_CALL_LED_OFF_VALIDATOR = null;
        public static final AnonymousClass1 NOTIFICATION_LIGHT_PULSE_CALL_LED_ON_VALIDATOR = null;
        public static final AnonymousClass1 NOTIFICATION_LIGHT_PULSE_CUSTOM_ENABLE_VALIDATOR = null;
        public static final AnonymousClass1 NOTIFICATION_LIGHT_PULSE_CUSTOM_VALUES_VALIDATOR = null;
        public static final AnonymousClass1 NOTIFICATION_LIGHT_PULSE_DEFAULT_COLOR_VALIDATOR = null;
        public static final AnonymousClass1 NOTIFICATION_LIGHT_PULSE_DEFAULT_LED_OFF_VALIDATOR = null;
        public static final AnonymousClass1 NOTIFICATION_LIGHT_PULSE_DEFAULT_LED_ON_VALIDATOR = null;
        public static final AnonymousClass1 NOTIFICATION_LIGHT_PULSE_VMAIL_COLOR_VALIDATOR = null;
        public static final AnonymousClass1 NOTIFICATION_LIGHT_PULSE_VMAIL_LED_OFF_VALIDATOR = null;
        public static final AnonymousClass1 NOTIFICATION_LIGHT_PULSE_VMAIL_LED_ON_VALIDATOR = null;
        public static final AnonymousClass1 NOTIFICATION_LIGHT_SCREEN_ON_VALIDATOR = null;
        public static final AnonymousClass1 NOTIFICATION_PLAY_QUEUE_VALIDATOR = null;
        public static final AnonymousClass1 PROXIMITY_ON_WAKE_VALIDATOR = null;
        public static final AnonymousClass1 QS_SHOW_BRIGHTNESS_SLIDER_VALIDATOR = null;
        public static final AnonymousClass1 RECENTS_SHOW_SEARCH_BAR_VALIDATOR = null;
        public static final AnonymousClass1 SHOW_ALARM_ICON_VALIDATOR = null;
        public static final AnonymousClass1 STATUS_BAR_AM_PM_VALIDATOR = null;
        public static final AnonymousClass1 STATUS_BAR_BATTERY_STYLE_VALIDATOR = null;
        public static final AnonymousClass1 STATUS_BAR_CLOCK_AUTO_HIDE_VALIDATOR = null;
        public static final AnonymousClass1 STATUS_BAR_CLOCK_VALIDATOR = null;
        public static final AnonymousClass1 STATUS_BAR_IME_SWITCHER_VALIDATOR = null;
        public static final AnonymousClass1 STATUS_BAR_QUICK_QS_PULLDOWN_VALIDATOR = null;
        public static final AnonymousClass1 STATUS_BAR_SHOW_BATTERY_PERCENT_VALIDATOR = null;
        public static final AnonymousClass1 STYLUS_ICON_ENABLED_VALIDATOR = null;
        public static final AnonymousClass1 SWAP_VOLUME_KEYS_ON_ROTATION_VALIDATOR = null;
        public static final AnonymousClass1 SYSTEM_PROFILES_ENABLED_VALIDATOR = null;
        public static final AnonymousClass1 T9_SEARCH_INPUT_LOCALE_VALIDATOR = null;
        public static final AnonymousClass1 TORCH_LONG_PRESS_POWER_GESTURE_VALIDATOR = null;
        public static final AnonymousClass1 TORCH_LONG_PRESS_POWER_TIMEOUT_VALIDATOR = null;
        public static final AnonymousClass1 TOUCHSCREEN_GESTURE_HAPTIC_FEEDBACK_VALIDATOR = null;
        public static final AnonymousClass1 TRUST_INTERFACE_HINTED_VALIDATOR = null;
        public static final AnonymousClass1 USE_EDGE_SERVICE_FOR_GESTURES_VALIDATOR = null;
        public static final AnonymousClass1 VOLBTN_MUSIC_CONTROLS_VALIDATOR = null;
        public static final AnonymousClass1 VOLUME_ADJUST_SOUNDS_ENABLED_VALIDATOR = null;
        public static final AnonymousClass1 VOLUME_ANSWER_CALL_VALIDATOR = null;
        public static final AnonymousClass1 VOLUME_UP_AND_DOWN_MUTE_VALIDATOR = null;
        public static final AnonymousClass1 VOLUME_WAKE_SCREEN_VALIDATOR = null;
        public static final AnonymousClass1 ZEN_ALLOW_LIGHTS_VALIDATOR = null;
        public static final AnonymousClass1 ZEN_PRIORITY_ALLOW_LIGHTS_VALIDATOR = null;
        public static final AnonymousClass1 ZEN_PRIORITY_VIBRATION_VALIDATOR = null;
        public static final AnonymousClass1 __MAGICAL_TEST_PASSING_ENABLER_VALIDATOR = null;
        public static final NameValueCache sNameValueCache;

        static {
            Uri uri = Uri.parse("content://lineagesettings/system");
            CONTENT_URI = uri;
            sNameValueCache = new NameValueCache("sys.lineage_settings_system_version", uri, "GET_system", "PUT_system", new ContentProviderHolder(uri));
            MOVED_TO_SECURE = new ArraySet(1);
            AnonymousClass1 anonymousClass1 = LineageSettings.sBooleanValidator;
            AnonymousClass1 anonymousClass12 = new AnonymousClass1();
            AnonymousClass1 anonymousClass13 = new AnonymousClass1();
            AnonymousClass1 anonymousClass14 = new AnonymousClass1();
            AnonymousClass1 anonymousClass15 = new AnonymousClass1();
            AnonymousClass1 anonymousClass16 = new AnonymousClass1();
            AnonymousClass1 anonymousClass17 = new AnonymousClass1();
            AnonymousClass1 anonymousClass18 = new AnonymousClass1();
            String[] strArr = {"empty", BcSmartspaceDataPlugin.UI_SURFACE_HOME_SCREEN, "back", "search", "recent", "menu0", "menu1", "menu2", "dpad_left", "dpad_right"};
            AnonymousClass1 anonymousClass19 = new AnonymousClass1();
            new ArraySet(Arrays.asList(strArr));
            AnonymousClass1 anonymousClass110 = LineageSettings.sHardwareKeyActionvalidator;
            AnonymousClass1 anonymousClass111 = new AnonymousClass1();
            AnonymousClass1 anonymousClass112 = new AnonymousClass1();
            AnonymousClass1 anonymousClass113 = new AnonymousClass1();
            AnonymousClass1 anonymousClass114 = LineageSettings.sSecondsFromMidnightValidator;
            AnonymousClass1 anonymousClass115 = new AnonymousClass1();
            String.valueOf(1);
            String.valueOf(2);
            String.valueOf(4);
            AnonymousClass1 anonymousClass116 = new AnonymousClass1();
            AnonymousClass1 anonymousClass117 = LineageSettings.sColorValidator;
            AnonymousClass1 anonymousClass118 = new AnonymousClass1();
            AnonymousClass1 anonymousClass119 = new AnonymousClass1();
            AnonymousClass1 anonymousClass120 = new AnonymousClass1();
            AnonymousClass1 anonymousClass121 = new AnonymousClass1();
            AnonymousClass1 anonymousClass122 = new AnonymousClass1();
            AnonymousClass1 anonymousClass123 = new AnonymousClass1();
            AnonymousClass1 anonymousClass124 = new AnonymousClass1();
            AnonymousClass1 anonymousClass125 = new AnonymousClass1();
            AnonymousClass1 anonymousClass126 = new AnonymousClass1();
            AnonymousClass1 anonymousClass127 = new AnonymousClass1();
            AnonymousClass1 anonymousClass128 = new AnonymousClass1();
            AnonymousClass1 anonymousClass129 = LineageSettings.sNonNegativeIntegerValidator;
            AnonymousClass1 anonymousClass130 = new AnonymousClass1();
            AnonymousClass1 anonymousClass131 = new AnonymousClass1();
            AnonymousClass1 anonymousClass132 = LineageSettings.sAlwaysTrueValidator;
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("notification_play_queue", anonymousClass1);
            arrayMap.put("high_touch_polling_rate_enable", anonymousClass1);
            arrayMap.put("high_touch_sensitivity_enable", anonymousClass1);
            arrayMap.put("system_profiles_enabled", anonymousClass1);
            arrayMap.put("status_bar_clock", anonymousClass12);
            arrayMap.put("status_bar_clock_auto_hide", anonymousClass1);
            arrayMap.put("status_bar_am_pm", anonymousClass14);
            arrayMap.put("status_bar_battery_style", anonymousClass15);
            arrayMap.put("status_bar_show_battery_percent", anonymousClass16);
            arrayMap.put("increasing_ring", anonymousClass1);
            arrayMap.put("increasing_ring_start_vol", anonymousClass17);
            arrayMap.put("increasing_ring_ramp_up_time", anonymousClass18);
            arrayMap.put("volume_adjust_sounds_enabled", anonymousClass1);
            arrayMap.put("nav_buttons", anonymousClass19);
            arrayMap.put("navigation_bar_menu_arrow_keys", anonymousClass1);
            arrayMap.put("navigation_bar_hint", anonymousClass1);
            arrayMap.put("key_back_long_press_action", anonymousClass110);
            arrayMap.put("key_home_long_press_action", anonymousClass110);
            arrayMap.put("key_home_double_tap_action", anonymousClass110);
            arrayMap.put("back_wake_screen", anonymousClass1);
            arrayMap.put("volume_up_and_down_mute", anonymousClass1);
            arrayMap.put("menu_wake_screen", anonymousClass1);
            arrayMap.put("volume_answer_call", anonymousClass1);
            arrayMap.put("volume_wake_screen", anonymousClass1);
            arrayMap.put("key_menu_action", anonymousClass110);
            arrayMap.put("key_menu_long_press_action", anonymousClass110);
            arrayMap.put("key_assist_action", anonymousClass110);
            arrayMap.put("key_assist_long_press_action", anonymousClass110);
            arrayMap.put("key_app_switch_action", anonymousClass110);
            arrayMap.put("key_app_switch_long_press_action", anonymousClass110);
            arrayMap.put("key_edge_long_swipe_action", anonymousClass110);
            arrayMap.put("home_wake_screen", anonymousClass1);
            arrayMap.put("assist_wake_screen", anonymousClass1);
            arrayMap.put("app_switch_wake_screen", anonymousClass1);
            arrayMap.put("camera_wake_screen", anonymousClass1);
            arrayMap.put("camera_sleep_on_release", anonymousClass1);
            arrayMap.put("camera_launch", anonymousClass1);
            arrayMap.put("stylus_icon_enabled", anonymousClass1);
            arrayMap.put("swap_volume_keys_on_rotation", anonymousClass111);
            arrayMap.put("torch_long_press_power_gesture", anonymousClass1);
            arrayMap.put("torch_long_press_power_timeout", anonymousClass112);
            arrayMap.put("button_backlight_only_when_pressed", anonymousClass1);
            arrayMap.put("charging_control_enabled", anonymousClass1);
            arrayMap.put("charging_control_mode", anonymousClass113);
            arrayMap.put("charging_control_start_time", anonymousClass114);
            arrayMap.put("charging_control_target_time", anonymousClass114);
            arrayMap.put("charging_control_charging_limit", anonymousClass115);
            arrayMap.put("fast_charge_mode", anonymousClass116);
            arrayMap.put("battery_light_enabled", anonymousClass1);
            arrayMap.put("battery_light_full_charge_disabled", anonymousClass1);
            arrayMap.put("battery_light_pulse", anonymousClass1);
            arrayMap.put("battery_light_low_color", anonymousClass117);
            arrayMap.put("battery_light_medium_color", anonymousClass117);
            arrayMap.put("battery_light_full_color", anonymousClass117);
            arrayMap.put("enable_mwi_notification", anonymousClass1);
            arrayMap.put("proximity_on_wake", anonymousClass1);
            arrayMap.put("display_temperature_day", anonymousClass118);
            arrayMap.put("display_temperature_night", anonymousClass119);
            arrayMap.put("display_temperature_mode", anonymousClass120);
            arrayMap.put("display_auto_contrast", anonymousClass1);
            arrayMap.put("display_auto_outdoor_mode", anonymousClass1);
            arrayMap.put("display_anti_flicker", anonymousClass1);
            arrayMap.put("display_reading_mode", anonymousClass1);
            arrayMap.put("display_low_power", anonymousClass1);
            arrayMap.put("display_color_enhance", anonymousClass1);
            arrayMap.put("display_color_adjustment", anonymousClass121);
            arrayMap.put("live_display_hinted", anonymousClass122);
            arrayMap.put("trust_interface_hinted", anonymousClass1);
            arrayMap.put("double_tap_sleep_gesture", anonymousClass1);
            arrayMap.put("recents_show_search_bar", anonymousClass1);
            arrayMap.put("navigation_bar_left", anonymousClass1);
            arrayMap.put("t9_search_input_locale", anonymousClass123);
            arrayMap.put("bluetooth_accept_all_files", anonymousClass1);
            arrayMap.put("lockscreen_scramble_pin_layout", anonymousClass1);
            arrayMap.put("lockscreen_rotation", anonymousClass1);
            arrayMap.put("show_alarm_icon", anonymousClass1);
            arrayMap.put("status_bar_ime_switcher", anonymousClass1);
            arrayMap.put("qs_quick_pulldown", anonymousClass124);
            arrayMap.put("qs_show_brightness_slider", anonymousClass125);
            arrayMap.put("volbtn_music_controls", anonymousClass1);
            arrayMap.put("edge_service_for_gestures", anonymousClass1);
            arrayMap.put("call_recording_format", anonymousClass126);
            arrayMap.put("battery_light_brightness_level", anonymousClass127);
            arrayMap.put("battery_light_brightness_level_zen", anonymousClass127);
            arrayMap.put("notification_light_brightness_level", anonymousClass128);
            arrayMap.put("notification_light_brightness_level_zen", anonymousClass128);
            arrayMap.put("notification_light_screen_on_enable", anonymousClass1);
            arrayMap.put("notification_light_pulse_default_color", anonymousClass117);
            arrayMap.put("notification_light_pulse_default_led_on", anonymousClass129);
            arrayMap.put("notification_light_pulse_default_led_off", anonymousClass129);
            arrayMap.put("notification_light_pulse_call_color", anonymousClass117);
            arrayMap.put("notification_light_pulse_call_led_on", anonymousClass129);
            arrayMap.put("notification_light_pulse_call_led_off", anonymousClass129);
            arrayMap.put("notification_light_pulse_vmail_color", anonymousClass117);
            arrayMap.put("notification_light_pulse_vmail_led_on", anonymousClass129);
            arrayMap.put("notification_light_pulse_vmail_led_off", anonymousClass129);
            arrayMap.put("notification_light_pulse_custom_enable", anonymousClass1);
            arrayMap.put("notification_light_pulse_custom_values", anonymousClass130);
            arrayMap.put("notification_light_color_auto", anonymousClass1);
            arrayMap.put("auto_brightness_one_shot", anonymousClass1);
            arrayMap.put("headset_connect_player", anonymousClass1);
            arrayMap.put("allow_lights", anonymousClass1);
            arrayMap.put("zen_priority_allow_lights", anonymousClass1);
            arrayMap.put("zen_priority_vibration_mode", anonymousClass13);
            arrayMap.put("touchscreen_gesture_haptic_feedback", anonymousClass1);
            arrayMap.put("display_picture_adjustment", anonymousClass131);
            arrayMap.put("long_screen_apps", anonymousClass132);
            arrayMap.put("force_show_navbar", anonymousClass1);
            arrayMap.put("click_partial_screenshot", anonymousClass1);
            arrayMap.put("enable_taskbar", anonymousClass1);
            arrayMap.put("___magical_test_passing_enabler", anonymousClass132);
        }

        public static int getIntForUser(ContentResolver contentResolver, String str, int i, int i2) throws Throwable {
            String stringForUser;
            if (MOVED_TO_SECURE.contains(str)) {
                Log.w("LineageSettings", "Setting " + str + " has moved from LineageSettings.System to LineageSettings.Secure, value is unchanged.");
                stringForUser = Secure.getStringForUser(contentResolver, str, i2);
            } else {
                stringForUser = sNameValueCache.getStringForUser(contentResolver, str, i2);
            }
            if (stringForUser != null) {
                try {
                    return Integer.parseInt(stringForUser);
                } catch (NumberFormatException unused) {
                }
            }
            return i;
        }
    }
}
