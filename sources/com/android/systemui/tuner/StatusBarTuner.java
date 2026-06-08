package com.android.systemui.tuner;

import android.os.Bundle;
import com.android.internal.logging.MetricsLogger;
import com.android.settingslib.widget.SettingsBasePreferenceFragment;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class StatusBarTuner extends SettingsBasePreferenceFragment {
    public MetricsLogger mMetricsLogger;

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mMetricsLogger = new MetricsLogger();
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    public final void onCreatePreferences(String str) {
        setPreferencesFromResource(R.xml.status_bar_prefs, str);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        this.mCalled = true;
        this.mMetricsLogger.visibility(227, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        this.mCalled = true;
        this.mMetricsLogger.visibility(227, true);
    }
}
