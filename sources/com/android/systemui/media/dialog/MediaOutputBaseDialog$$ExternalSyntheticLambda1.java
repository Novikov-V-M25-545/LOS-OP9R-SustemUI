package com.android.systemui.media.dialog;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaOutputBaseDialog$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaOutputBaseDialog f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        MediaOutputBaseDialog mediaOutputBaseDialog = this.f$0;
        switch (i) {
            case 0:
                mediaOutputBaseDialog.onStopButtonClick();
                break;
            case 1:
                mediaOutputBaseDialog.dismiss();
                break;
            default:
                mediaOutputBaseDialog.onStopButtonClick();
                break;
        }
    }
}
