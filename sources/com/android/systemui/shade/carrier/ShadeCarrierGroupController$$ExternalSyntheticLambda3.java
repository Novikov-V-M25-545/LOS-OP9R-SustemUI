package com.android.systemui.shade.carrier;

import android.content.Intent;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShadeCarrierGroupController$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public /* synthetic */ ShadeCarrierGroupController f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ShadeCarrierGroupController shadeCarrierGroupController = this.f$0;
        shadeCarrierGroupController.getClass();
        if (view.isVisibleToUser()) {
            shadeCarrierGroupController.mActivityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.WIRELESS_SETTINGS"), 0);
        }
    }
}
