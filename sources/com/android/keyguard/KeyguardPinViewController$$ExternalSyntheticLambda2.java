package com.android.keyguard;

import com.android.systemui.statusbar.policy.DevicePostureController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPinViewController$$ExternalSyntheticLambda2 implements DevicePostureController.Callback {
    public /* synthetic */ KeyguardPinViewController f$0;

    @Override // com.android.systemui.statusbar.policy.DevicePostureController.Callback
    public final void onPostureChanged(int i) {
        ((KeyguardPINView) this.f$0.mView).onDevicePostureChanged(i);
    }
}
