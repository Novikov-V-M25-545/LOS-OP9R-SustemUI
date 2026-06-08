package com.android.systemui.statusbar.policy;

import android.os.Trace;
import android.util.ArraySet;
import com.android.systemui.util.Assert;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SensitiveNotificationProtectionControllerImpl$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ SensitiveNotificationProtectionControllerImpl f$0;
    public /* synthetic */ ArraySet f$1;
    public /* synthetic */ ArraySet f$2;

    @Override // java.lang.Runnable
    public final void run() {
        SensitiveNotificationProtectionControllerImpl sensitiveNotificationProtectionControllerImpl = this.f$0;
        ArraySet arraySet = this.f$1;
        ArraySet arraySet2 = this.f$2;
        sensitiveNotificationProtectionControllerImpl.getClass();
        Trace.beginSection("SNPC.exemptPackagesUpdated");
        try {
            Assert.isMainThread();
            sensitiveNotificationProtectionControllerImpl.mSessionProtectionExemptPackages.addAll(arraySet);
            sensitiveNotificationProtectionControllerImpl.mNotificationProtectionExemptPackages.addAll(arraySet2);
            if (sensitiveNotificationProtectionControllerImpl.mProjection != null) {
                sensitiveNotificationProtectionControllerImpl.updateProjectionStateAndNotifyListeners(sensitiveNotificationProtectionControllerImpl.mProjection);
            }
        } finally {
            Trace.endSection();
        }
    }
}
