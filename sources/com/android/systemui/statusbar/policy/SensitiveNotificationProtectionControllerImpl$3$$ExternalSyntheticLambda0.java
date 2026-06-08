package com.android.systemui.statusbar.policy;

import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SensitiveNotificationProtectionControllerImpl$3$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SensitiveNotificationProtectionControllerImpl.AnonymousClass3 f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        SensitiveNotificationProtectionControllerImpl.this.mDisableScreenShareProtections = this.f$1;
    }
}
