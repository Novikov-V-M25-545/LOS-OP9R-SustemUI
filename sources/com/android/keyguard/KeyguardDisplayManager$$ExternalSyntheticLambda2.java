package com.android.keyguard;

import android.app.Presentation;
import android.content.DialogInterface;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardDisplayManager$$ExternalSyntheticLambda2 implements DialogInterface.OnDismissListener {
    public /* synthetic */ KeyguardDisplayManager f$0;
    public /* synthetic */ Presentation f$1;
    public /* synthetic */ int f$2;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        KeyguardDisplayManager keyguardDisplayManager = this.f$0;
        Presentation presentation = this.f$1;
        int i = this.f$2;
        if (presentation.equals(keyguardDisplayManager.mPresentations.get(i))) {
            keyguardDisplayManager.mPresentations.remove(i);
        }
    }
}
