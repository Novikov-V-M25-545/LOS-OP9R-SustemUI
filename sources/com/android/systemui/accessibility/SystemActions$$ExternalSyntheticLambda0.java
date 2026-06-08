package com.android.systemui.accessibility;

import com.android.systemui.statusbar.phone.StatusBarWindowCallback;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SystemActions$$ExternalSyntheticLambda0 implements StatusBarWindowCallback {
    public /* synthetic */ SystemActions f$0;

    @Override // com.android.systemui.statusbar.phone.StatusBarWindowCallback
    public final void onStateChanged(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.f$0.registerOrUnregisterDismissNotificationShadeAction();
    }
}
