package com.android.systemui.statusbar.policy.domain.interactor;

import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SensitiveNotificationProtectionInteractor {
    public final SensitiveNotificationProtectionController controller;
    public final Flow isSensitiveStateActive = FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new SensitiveNotificationProtectionInteractor$isSensitiveStateActive$1(this, null)));

    public SensitiveNotificationProtectionInteractor(SensitiveNotificationProtectionController sensitiveNotificationProtectionController) {
        this.controller = sensitiveNotificationProtectionController;
    }
}
