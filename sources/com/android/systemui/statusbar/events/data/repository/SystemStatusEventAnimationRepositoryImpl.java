package com.android.systemui.statusbar.events.data.repository;

import com.android.systemui.statusbar.events.SystemStatusAnimationSchedulerImpl;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemStatusEventAnimationRepositoryImpl {
    public final ReadonlyStateFlow animationState;

    public SystemStatusEventAnimationRepositoryImpl(SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl) {
        this.animationState = systemStatusAnimationSchedulerImpl.animationState;
    }
}
