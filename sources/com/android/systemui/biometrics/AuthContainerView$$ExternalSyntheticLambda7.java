package com.android.systemui.biometrics;

import android.content.DialogInterface;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AuthContainerView$$ExternalSyntheticLambda7 implements DialogInterface.OnDismissListener {
    public /* synthetic */ AuthContainerView f$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f$0.animateAway(5, true);
    }
}
