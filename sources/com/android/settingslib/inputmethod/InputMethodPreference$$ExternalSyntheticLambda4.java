package com.android.settingslib.inputmethod;

import android.content.DialogInterface;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class InputMethodPreference$$ExternalSyntheticLambda4 implements DialogInterface.OnCancelListener {
    public /* synthetic */ InputMethodPreference f$0;

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        InputMethodPreference inputMethodPreference = this.f$0;
        int i = InputMethodPreference.$r8$clinit;
        inputMethodPreference.setChecked(false);
        throw null;
    }
}
