package com.android.systemui.tuner;

import androidx.preference.ListPreference;
import androidx.preference.Preference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NavBarTuner$$ExternalSyntheticLambda7 implements Runnable {
    public /* synthetic */ NavBarTuner f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ ListPreference f$2;
    public /* synthetic */ Preference f$3;
    public /* synthetic */ ListPreference f$4;

    @Override // java.lang.Runnable
    public final void run() {
        NavBarTuner navBarTuner = this.f$0;
        String str = this.f$1;
        ListPreference listPreference = this.f$2;
        Preference preference = this.f$3;
        ListPreference listPreference2 = this.f$4;
        NavBarTuner.setValue(str, listPreference, preference, listPreference2);
        navBarTuner.updateSummary(listPreference2);
    }
}
