package com.android.systemui.biometrics;

import android.hardware.fingerprint.IUdfpsOverlayControllerCallback;
import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UdfpsShell$showOverlay$1 extends IUdfpsOverlayControllerCallback.Stub {
    public final void onUserCanceled() {
        Log.e("UdfpsShell", "User cancelled");
    }
}
