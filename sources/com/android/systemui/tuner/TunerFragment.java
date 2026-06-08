package com.android.systemui.tuner;

import android.hardware.display.AmbientDisplayConfiguration;
import android.os.Build;
import androidx.preference.Preference;
import com.android.internal.logging.MetricsLogger;
import com.android.settingslib.widget.SettingsBasePreferenceFragment;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class TunerFragment extends SettingsBasePreferenceFragment {
    public static final String[] DEBUG_ONLY = {"nav_bar", BcSmartspaceDataPlugin.UI_SURFACE_LOCK_SCREEN_AOD, "picture_in_picture"};

    @Override // androidx.preference.PreferenceFragmentCompat
    public final void onCreatePreferences(String str) {
        setPreferencesFromResource(R.xml.tuner_prefs, str);
        int i = 0;
        if (!getContext().getSharedPreferences("plugin_prefs", 0).getBoolean("plugins", false)) {
            getPreferenceScreen().removePreference(findPreference("plugins"));
        }
        if (!new AmbientDisplayConfiguration(getContext()).alwaysOnAvailable()) {
            getPreferenceScreen().removePreference(findPreference("doze"));
        }
        if (Build.IS_DEBUGGABLE) {
            return;
        }
        while (true) {
            String[] strArr = DEBUG_ONLY;
            if (i >= 3) {
                return;
            }
            Preference preferenceFindPreference = findPreference(strArr[i]);
            if (preferenceFindPreference != null) {
                getPreferenceScreen().removePreference(preferenceFindPreference);
            }
            i++;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        this.mCalled = true;
        MetricsLogger.visibility(getContext(), 227, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        this.mCalled = true;
        getActivity().setTitle(R.string.system_ui_tuner);
        MetricsLogger.visibility(getContext(), 227, true);
    }
}
