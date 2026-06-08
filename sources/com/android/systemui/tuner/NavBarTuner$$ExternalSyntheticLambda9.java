package com.android.systemui.tuner;

import android.content.DialogInterface;
import android.widget.EditText;
import androidx.preference.ListPreference;
import androidx.preference.Preference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NavBarTuner$$ExternalSyntheticLambda9 implements DialogInterface.OnClickListener {
    public /* synthetic */ NavBarTuner f$0;
    public /* synthetic */ EditText f$1;
    public /* synthetic */ Preference f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ ListPreference f$4;
    public /* synthetic */ ListPreference f$5;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2;
        EditText editText = this.f$1;
        Preference preference = this.f$2;
        String str = this.f$3;
        ListPreference listPreference = this.f$4;
        ListPreference listPreference2 = this.f$5;
        int[][] iArr = NavBarTuner.ICONS;
        try {
            i2 = Integer.parseInt(editText.getText().toString());
        } catch (Exception unused) {
            i2 = 66;
        }
        preference.setSummary(i2 + "");
        NavBarTuner.setValue(str, listPreference, preference, listPreference2);
    }
}
