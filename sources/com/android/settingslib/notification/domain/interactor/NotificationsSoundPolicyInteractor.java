package com.android.settingslib.notification.domain.interactor;

import com.android.settingslib.notification.data.repository.ZenModeRepositoryImpl;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class NotificationsSoundPolicyInteractor {
    public NotificationsSoundPolicyInteractor$special$$inlined$map$1 areAlarmsAllowed;
    public NotificationsSoundPolicyInteractor$special$$inlined$map$1 isMediaAllowed;
    public NotificationsSoundPolicyInteractor$special$$inlined$map$1 isRingerAllowed;
    public NotificationsSoundPolicyInteractor$special$$inlined$map$1 isSystemAllowed;
    public ZenModeRepositoryImpl repository;

    /* JADX INFO: renamed from: isZenMuted-tLTdkI8, reason: not valid java name */
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 m905isZenMutedtLTdkI8(int i) {
        return FlowKt.combine(FlowKt.filterNotNull((StateFlow) this.repository.globalZenMode$delegate.getValue()), FlowKt.filterNotNull(this.areAlarmsAllowed), FlowKt.filterNotNull(this.isMediaAllowed), FlowKt.filterNotNull(this.isRingerAllowed), FlowKt.filterNotNull(this.isSystemAllowed), new NotificationsSoundPolicyInteractor$isZenMuted$1(i, null));
    }
}
