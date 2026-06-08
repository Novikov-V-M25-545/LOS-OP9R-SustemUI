package com.android.systemui.keyguard;

import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardSliceProvider$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ KeyguardSliceProvider f$0;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardSliceProvider keyguardSliceProvider = this.f$0;
        Object obj = KeyguardSliceProvider.sInstanceLock;
        keyguardSliceProvider.getClass();
        try {
            keyguardSliceProvider.mContentResolver.notifyChange(keyguardSliceProvider.mSliceUri, null);
        } catch (Exception e) {
            Log.e("KgdSliceProvider", "Error on mContentResolver.notifyChange()", e);
        }
    }
}
