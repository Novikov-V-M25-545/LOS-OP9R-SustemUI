package com.android.settingslib.widget;

import android.widget.CompoundButton;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MainSwitchBar$$ExternalSyntheticLambda0 implements CompoundButton.OnCheckedChangeListener {
    public /* synthetic */ MainSwitchBar f$0;

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        MainSwitchBar mainSwitchBar = this.f$0;
        int i = MainSwitchBar.$r8$clinit;
        CompoundButton compoundButton2 = mainSwitchBar.mSwitch;
        if (compoundButton2 != null) {
            compoundButton2.setChecked(z);
        }
        mainSwitchBar.mFrameView.setActivated(z);
    }
}
