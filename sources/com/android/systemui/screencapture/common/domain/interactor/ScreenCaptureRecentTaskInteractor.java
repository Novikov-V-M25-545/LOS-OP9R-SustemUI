package com.android.systemui.screencapture.common.domain.interactor;

import com.android.systemui.screencapture.common.data.repository.ScreenCaptureRecentTaskRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureRecentTaskInteractor {
    public final ScreenCaptureRecentTaskInteractor$special$$inlined$map$1 recentTasks;

    public ScreenCaptureRecentTaskInteractor(ScreenCaptureRecentTaskRepositoryImpl screenCaptureRecentTaskRepositoryImpl) {
        ReadonlyStateFlow readonlyStateFlow = screenCaptureRecentTaskRepositoryImpl.recentTasks;
        ScreenCaptureRecentTaskInteractor$special$$inlined$map$1 screenCaptureRecentTaskInteractor$special$$inlined$map$1 = new ScreenCaptureRecentTaskInteractor$special$$inlined$map$1();
        screenCaptureRecentTaskInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.recentTasks = screenCaptureRecentTaskInteractor$special$$inlined$map$1;
    }
}
