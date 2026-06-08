package com.android.systemui.qs.tiles.dialog;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InternetDialogDelegateLegacy$$ExternalSyntheticLambda8 implements View.OnLongClickListener {
    public /* synthetic */ InternetDialogDelegateLegacy f$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        InternetDialogDelegateLegacy internetDialogDelegateLegacy = this.f$0;
        InternetDetailsContentController internetDetailsContentController = internetDialogDelegateLegacy.mInternetDetailsContentController;
        if (internetDetailsContentController.isDeviceLocked()) {
            return false;
        }
        internetDetailsContentController.launchMobileNetworkSettings(view, internetDialogDelegateLegacy.mDefaultDataSubId);
        return true;
    }
}
