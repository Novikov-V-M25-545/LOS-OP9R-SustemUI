package com.android.settingslib.inputmethod;

import android.content.DialogInterface;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class InputMethodPreference$$ExternalSyntheticLambda0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ InputMethodPreference f$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.$r8$classId;
        InputMethodPreference inputMethodPreference = this.f$0;
        switch (i2) {
            case 0:
                int i3 = InputMethodPreference.$r8$clinit;
                inputMethodPreference.setChecked(true);
                throw null;
            case 1:
                int i4 = InputMethodPreference.$r8$clinit;
                inputMethodPreference.setChecked(false);
                throw null;
            case 2:
                if (inputMethodPreference.mImi.getServiceInfo().directBootAware || inputMethodPreference.isTv$2()) {
                    inputMethodPreference.setChecked(true);
                    throw null;
                }
                inputMethodPreference.showDirectBootWarnDialog();
                return;
            default:
                int i5 = InputMethodPreference.$r8$clinit;
                inputMethodPreference.setChecked(false);
                throw null;
        }
    }
}
