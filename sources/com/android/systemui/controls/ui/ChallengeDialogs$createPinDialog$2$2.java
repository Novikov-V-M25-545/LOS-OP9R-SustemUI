package com.android.systemui.controls.ui;

import android.content.DialogInterface;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeDialogs$createPinDialog$2$2 implements DialogInterface.OnClickListener {
    public /* synthetic */ Function0 $onCancel;
    public final /* synthetic */ int $r8$classId;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$r8$classId) {
            case 0:
                this.$onCancel.invoke();
                dialogInterface.cancel();
                break;
            default:
                this.$onCancel.invoke();
                dialogInterface.cancel();
                break;
        }
    }
}
