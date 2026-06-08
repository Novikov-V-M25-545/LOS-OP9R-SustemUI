package com.android.wm.shell.compatui;

import android.view.View;
import android.widget.CheckBox;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RestartDialogLayout$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public /* synthetic */ RestartDialogWindowManager$$ExternalSyntheticLambda3 f$0;
    public /* synthetic */ CheckBox f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        RestartDialogWindowManager$$ExternalSyntheticLambda3 restartDialogWindowManager$$ExternalSyntheticLambda3 = this.f$0;
        CheckBox checkBox = this.f$1;
        int i = RestartDialogLayout.$r8$clinit;
        restartDialogWindowManager$$ExternalSyntheticLambda3.accept(Boolean.valueOf(checkBox.isChecked()));
    }
}
