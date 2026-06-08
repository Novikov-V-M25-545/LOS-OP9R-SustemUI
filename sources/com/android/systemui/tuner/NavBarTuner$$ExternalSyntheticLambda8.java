package com.android.systemui.tuner;

import androidx.preference.ListPreference;
import androidx.preference.Preference;
import com.android.systemui.navigationbar.views.NavigationBarInflaterView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NavBarTuner$$ExternalSyntheticLambda8 implements Runnable {
    public /* synthetic */ NavBarTuner f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ ListPreference f$3;
    public /* synthetic */ ListPreference f$4;
    public /* synthetic */ Preference f$5;

    @Override // java.lang.Runnable
    public final void run() {
        NavBarTuner navBarTuner = this.f$0;
        String str = this.f$1;
        String str2 = this.f$2;
        ListPreference listPreference = this.f$3;
        ListPreference listPreference2 = this.f$4;
        Preference preference = this.f$5;
        int[][] iArr = NavBarTuner.ICONS;
        if (str == null) {
            str = str2;
        }
        String strExtractButton = NavigationBarInflaterView.extractButton(str);
        if (!strExtractButton.startsWith("key")) {
            listPreference.setValue(strExtractButton);
            preference.setVisible(false);
            listPreference2.setVisible(false);
            return;
        }
        listPreference.setValue("key");
        String strSubstring = !strExtractButton.contains(":") ? null : strExtractButton.substring(strExtractButton.indexOf(":") + 1, strExtractButton.indexOf(")"));
        int i = !strExtractButton.contains("(") ? 1 : Integer.parseInt(strExtractButton.substring(strExtractButton.indexOf("(") + 1, strExtractButton.indexOf(":")));
        listPreference2.setValue(strSubstring);
        navBarTuner.updateSummary(listPreference2);
        preference.setSummary(i + "");
        preference.setVisible(true);
        listPreference2.setVisible(true);
    }
}
