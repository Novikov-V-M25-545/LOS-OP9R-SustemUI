package com.android.systemui.globalactions;

import android.window.OnBackInvokedCallback;
import com.android.systemui.globalactions.GlobalActionsDialogLite;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda8 implements OnBackInvokedCallback {
    public /* synthetic */ GlobalActionsDialogLite.AnonymousClass4 f$0;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        GlobalActionsDialogLite.AnonymousClass4 anonymousClass4 = this.f$0;
        int i = GlobalActionsDialogLite.ActionsDialogLite.$r8$clinit;
        anonymousClass4.mUiEventLogger.log(GlobalActionsDialogLite.GlobalActionsEvent.GA_CLOSE_BACK);
        anonymousClass4.dismiss();
    }
}
