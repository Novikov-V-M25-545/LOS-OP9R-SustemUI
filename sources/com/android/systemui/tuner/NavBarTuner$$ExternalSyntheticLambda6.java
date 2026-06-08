package com.android.systemui.tuner;

import androidx.preference.ListPreference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NavBarTuner$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ String f$0;
    public /* synthetic */ ListPreference f$1;

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f$0;
        ListPreference listPreference = this.f$1;
        int[][] iArr = NavBarTuner.ICONS;
        if (str == null) {
            str = "default";
        }
        listPreference.setValue(str);
    }
}
