package com.android.systemui.privacy;

import com.android.systemui.privacy.PrivacyConfig;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppOpsPrivacyItemMonitor$configCallback$1 implements PrivacyConfig.Callback {
    public /* synthetic */ AppOpsPrivacyItemMonitor this$0;

    @Override // com.android.systemui.privacy.PrivacyConfig.Callback
    public final void onFlagMicCameraChanged(boolean z) {
        AppOpsPrivacyItemMonitor appOpsPrivacyItemMonitor = this.this$0;
        synchronized (appOpsPrivacyItemMonitor.lock) {
            appOpsPrivacyItemMonitor.micCameraAvailable = appOpsPrivacyItemMonitor.privacyConfig.micCameraAvailable;
            appOpsPrivacyItemMonitor.setListeningStateLocked();
        }
        this.this$0.dispatchOnPrivacyItemsChanged();
    }
}
