package com.android.systemui.tuner;

import android.os.Handler;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.SwitchPreferenceCompat;
import com.android.systemui.Dependency;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class LockscreenFragment extends PreferenceFragmentCompat {
    public final ArrayList mTunables = new ArrayList();
    public TunerService mTunerService;

    @Override // androidx.preference.PreferenceFragmentCompat
    public final void onCreatePreferences(String str) {
        this.mTunerService = (TunerService) Dependency.sDependency.getDependencyInner(TunerService.class);
        new Handler();
        setPreferencesFromResource(R.xml.lockscreen_settings, str);
        setupGroup("sysui_keyguard_left", "sysui_keyguard_left_unlock");
        setupGroup("sysui_keyguard_right", "sysui_keyguard_right_unlock");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.mCalled = true;
        ArrayList arrayList = this.mTunables;
        LockscreenFragment$$ExternalSyntheticLambda1 lockscreenFragment$$ExternalSyntheticLambda1 = new LockscreenFragment$$ExternalSyntheticLambda1();
        lockscreenFragment$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        arrayList.forEach(lockscreenFragment$$ExternalSyntheticLambda1);
    }

    public final void setupGroup(String str, String str2) {
        Preference preferenceFindPreference = findPreference(str);
        SwitchPreferenceCompat switchPreferenceCompat = (SwitchPreferenceCompat) findPreference(str2);
        LockscreenFragment$$ExternalSyntheticLambda0 lockscreenFragment$$ExternalSyntheticLambda0 = new LockscreenFragment$$ExternalSyntheticLambda0();
        lockscreenFragment$$ExternalSyntheticLambda0.f$0 = this;
        lockscreenFragment$$ExternalSyntheticLambda0.f$1 = switchPreferenceCompat;
        lockscreenFragment$$ExternalSyntheticLambda0.f$2 = preferenceFindPreference;
        VarHandle.storeStoreFence();
        this.mTunables.add(lockscreenFragment$$ExternalSyntheticLambda0);
        this.mTunerService.addTunable(lockscreenFragment$$ExternalSyntheticLambda0, str);
    }
}
