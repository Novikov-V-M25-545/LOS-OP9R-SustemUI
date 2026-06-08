package com.android.settingslib.inputmethod;

import android.view.View;
import android.widget.CompoundButton;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class InputMethodPreference$$ExternalSyntheticLambda5 implements View.OnClickListener {
    public /* synthetic */ InputMethodPreference f$0;
    public /* synthetic */ CompoundButton f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InputMethodPreference inputMethodPreference = this.f$0;
        CompoundButton compoundButton = this.f$1;
        int i = InputMethodPreference.$r8$clinit;
        if (compoundButton.isEnabled()) {
            CompoundButton compoundButton2 = inputMethodPreference.mSwitch;
            boolean z = false;
            boolean z2 = !(compoundButton2 != null && inputMethodPreference.mChecked);
            if (compoundButton2 != null && inputMethodPreference.mChecked) {
                z = true;
            }
            compoundButton.setChecked(z);
            inputMethodPreference.callChangeListener(Boolean.valueOf(z2));
        }
    }
}
