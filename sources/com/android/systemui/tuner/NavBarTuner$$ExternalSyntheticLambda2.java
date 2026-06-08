package com.android.systemui.tuner;

import android.os.Handler;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import com.android.systemui.tuner.TunerService;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NavBarTuner$$ExternalSyntheticLambda2 implements TunerService.Tunable {
    public /* synthetic */ NavBarTuner f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ ListPreference f$2;
    public /* synthetic */ ListPreference f$3;
    public /* synthetic */ Preference f$4;

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        NavBarTuner navBarTuner = this.f$0;
        String str3 = this.f$1;
        ListPreference listPreference = this.f$2;
        ListPreference listPreference2 = this.f$3;
        Preference preference = this.f$4;
        Handler handler = navBarTuner.mHandler;
        NavBarTuner$$ExternalSyntheticLambda8 navBarTuner$$ExternalSyntheticLambda8 = new NavBarTuner$$ExternalSyntheticLambda8();
        navBarTuner$$ExternalSyntheticLambda8.f$0 = navBarTuner;
        navBarTuner$$ExternalSyntheticLambda8.f$1 = str2;
        navBarTuner$$ExternalSyntheticLambda8.f$2 = str3;
        navBarTuner$$ExternalSyntheticLambda8.f$3 = listPreference;
        navBarTuner$$ExternalSyntheticLambda8.f$4 = listPreference2;
        navBarTuner$$ExternalSyntheticLambda8.f$5 = preference;
        VarHandle.storeStoreFence();
        handler.post(navBarTuner$$ExternalSyntheticLambda8);
    }
}
