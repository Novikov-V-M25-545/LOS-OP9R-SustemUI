package com.android.settingslib.widget;

import android.view.View;
import android.widget.CompoundButton;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainSwitchPreference$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ MainSwitchPreference f$0;
    public /* synthetic */ MainSwitchBar f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MainSwitchPreference mainSwitchPreference = this.f$0;
        MainSwitchBar mainSwitchBar = this.f$1;
        boolean z = mainSwitchPreference.mChecked;
        boolean z2 = !z;
        if (mainSwitchPreference.callChangeListener(Boolean.valueOf(z2))) {
            mainSwitchPreference.setChecked(z2);
            return;
        }
        CompoundButton compoundButton = mainSwitchBar.mSwitch;
        if (compoundButton != null) {
            compoundButton.setChecked(z);
        }
        mainSwitchBar.mFrameView.setActivated(z);
    }
}
