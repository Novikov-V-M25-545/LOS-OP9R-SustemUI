package com.android.settingslib.mobile;

import com.android.settingslib.mobile.MobileStatusTracker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MobileStatusTracker$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ MobileStatusTracker f$0;

    @Override // java.lang.Runnable
    public final void run() {
        MobileStatusTracker mobileStatusTracker = this.f$0;
        mobileStatusTracker.mCallback.onMobileStatusChanged(false, new MobileStatusTracker.MobileStatus(mobileStatusTracker.mMobileStatus));
    }
}
