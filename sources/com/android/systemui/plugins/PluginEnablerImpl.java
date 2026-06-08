package com.android.systemui.plugins;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.util.Log;
import com.android.systemui.shared.plugins.PluginEnabler;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PluginEnablerImpl implements PluginEnabler {
    private static final String CRASH_DISABLED_PLUGINS_PREF_FILE = "auto_disabled_plugins_prefs";
    private static final String TAG = "PluginEnablerImpl";
    private final SharedPreferences autoDisabledPrefs;
    private final Context hostContext;
    private final PackageManager packageManager;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public PluginEnablerImpl(Context context, PackageManager packageManager) {
        this.hostContext = context;
        this.packageManager = packageManager;
        this.autoDisabledPrefs = context.getSharedPreferences(CRASH_DISABLED_PLUGINS_PREF_FILE, 0);
    }

    @Override // com.android.systemui.shared.plugins.PluginEnabler
    public PluginEnabler.DisableReason getDisableReason(ComponentName componentName) {
        if (isEnabled(componentName)) {
            return PluginEnabler.DisableReason.ENABLED;
        }
        PluginEnabler.DisableReason.Companion companion = PluginEnabler.DisableReason.Companion;
        SharedPreferences sharedPreferences = this.autoDisabledPrefs;
        String strFlattenToString = componentName.flattenToString();
        PluginEnabler.DisableReason disableReason = PluginEnabler.DisableReason.DISABLED_UNKNOWN;
        int i = sharedPreferences.getInt(strFlattenToString, disableReason.getValue());
        companion.getClass();
        PluginEnabler.DisableReason disableReason2 = (PluginEnabler.DisableReason) ((Map) PluginEnabler.DisableReason.valueMap$delegate.getValue()).get(Integer.valueOf(i));
        return disableReason2 == null ? disableReason : disableReason2;
    }

    @Override // com.android.systemui.shared.plugins.PluginEnabler
    public boolean isEnabled(ComponentName componentName) {
        try {
            return this.packageManager.getComponentEnabledSetting(componentName) != 2;
        } catch (IllegalArgumentException e) {
            Log.e(TAG, "Package Manager Exception", e);
            return false;
        }
    }

    @Override // com.android.systemui.shared.plugins.PluginEnabler
    public void setDisabled(ComponentName componentName, PluginEnabler.DisableReason disableReason) {
        boolean z = disableReason == PluginEnabler.DisableReason.ENABLED;
        this.packageManager.setComponentEnabledSetting(componentName, z ? 1 : 2, 1);
        SharedPreferences.Editor editorEdit = this.autoDisabledPrefs.edit();
        String strFlattenToString = componentName.flattenToString();
        if (z) {
            editorEdit.remove(strFlattenToString);
        } else {
            editorEdit.putInt(strFlattenToString, disableReason.getValue());
        }
        editorEdit.apply();
    }

    @Override // com.android.systemui.shared.plugins.PluginEnabler
    public void setEnabled(ComponentName componentName) {
        setDisabled(componentName, PluginEnabler.DisableReason.ENABLED);
    }

    public /* synthetic */ PluginEnablerImpl(Context context, PackageManager packageManager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? context.getPackageManager() : packageManager);
    }
}
