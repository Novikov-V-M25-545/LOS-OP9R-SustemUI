package com.android.settingslib.fuelgauge;

import android.app.KeyguardManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.PowerManager;
import android.provider.Settings;
import android.util.KeyValueListParser;
import android.util.Log;
import android.util.Slog;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BatterySaverUtils {
    public static void sendSystemUiBroadcast(Context context, String str, Bundle bundle) {
        Intent intent = new Intent(str);
        intent.setFlags(268435456);
        intent.setPackage("com.android.systemui");
        intent.putExtras(bundle);
        context.sendBroadcast(intent);
    }

    public static synchronized void setPowerSaveMode(Context context, boolean z, boolean z2, int i) {
        ContentResolver contentResolver = context.getContentResolver();
        PowerManager powerManager = (PowerManager) context.getSystemService(PowerManager.class);
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService(KeyguardManager.class);
        if (z && z2 && keyguardManager != null && keyguardManager.isDeviceLocked()) {
            Log.d("BatterySaverUtils", "Device is locked, setPowerSaveModeEnabled by default. " + powerManager.setPowerSaveModeEnabled(true));
            return;
        }
        Bundle bundle = new Bundle(1);
        bundle.putBoolean("extra_confirm_only", false);
        if (z && z2 && (Settings.Secure.getInt(context.getContentResolver(), "low_power_warning_acknowledged", 0) == 0 || Settings.Secure.getInt(context.getContentResolver(), "extra_low_power_warning_acknowledged", 0) == 0)) {
            sendSystemUiBroadcast(context, "PNW.startSaverConfirmation", bundle);
            return;
        }
        if (z && !z2) {
            Settings.Secure.putInt(context.getContentResolver(), "low_power_warning_acknowledged", 1);
            Settings.Secure.putInt(context.getContentResolver(), "extra_low_power_warning_acknowledged", 1);
        }
        if (powerManager.setPowerSaveModeEnabled(z)) {
            if (z) {
                int i2 = Settings.Secure.getInt(contentResolver, "low_power_manual_activation_count", 0) + 1;
                Settings.Secure.putInt(contentResolver, "low_power_manual_activation_count", i2);
                String string = Settings.Global.getString(context.getContentResolver(), "low_power_mode_suggestion_params");
                KeyValueListParser keyValueListParser = new KeyValueListParser(',');
                try {
                    keyValueListParser.setString(string);
                } catch (IllegalArgumentException unused) {
                    Slog.wtf("BatterySaverUtils", "Bad constants: " + string);
                }
                int i3 = keyValueListParser.getInt("start_nth", 4);
                int i4 = keyValueListParser.getInt("end_nth", 8);
                if (i2 >= i3 && i2 <= i4 && Settings.Global.getInt(contentResolver, "low_power_trigger_level", 0) == 0 && Settings.Secure.getInt(contentResolver, "suppress_auto_battery_saver_suggestion", 0) == 0) {
                    sendSystemUiBroadcast(context, "PNW.autoSaverSuggestion", bundle);
                }
            }
            Bundle bundle2 = new Bundle(2);
            bundle2.putInt("extra_power_save_mode_manual_enabled_reason", i);
            bundle2.putBoolean("extra_power_save_mode_manual_enabled", z);
            sendSystemUiBroadcast(context, "com.android.settingslib.fuelgauge.ACTION_SAVER_STATE_MANUAL_UPDATE", bundle2);
        }
    }
}
