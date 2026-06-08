package com.android.settingslib.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.flagging.AconfigPackage;
import android.util.Log;
import com.android.settingslib.widget.theme.flags.FeatureFlagsImpl;
import java.util.Arrays;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SettingsThemeHelper {
    public static final boolean isExpressiveTheme(Context context) {
        boolean zBooleanValue;
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
            zBooleanValue = ((Boolean) clsLoadClass.getMethod("getBoolean", (Class[]) Arrays.copyOf(new Class[]{String.class, Boolean.TYPE}, 2)).invoke(clsLoadClass, Arrays.copyOf(new Object[]{"is_expressive_design_enabled", Boolean.FALSE}, 2))).booleanValue();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception unused) {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            return true;
        }
        while (!(context instanceof Activity) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (!FeatureFlagsImpl.isCached) {
            try {
                FeatureFlagsImpl.isExpressiveDesignEnabled = AconfigPackage.load("com.android.settingslib.widget.theme.flags").getBooleanFlagValue("is_expressive_design_enabled", false);
            } catch (Exception e2) {
                Log.e("FeatureFlagsImplExport", e2.toString());
            } catch (LinkageError e3) {
                Log.w("FeatureFlagsImplExport", e3.toString());
            }
            FeatureFlagsImpl.isCached = true;
        }
        return FeatureFlagsImpl.isExpressiveDesignEnabled;
    }
}
