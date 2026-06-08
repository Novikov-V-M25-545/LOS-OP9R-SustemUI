package com.android.systemui.screencapture.common.ui.viewmodel;

import com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureRecentTaskInteractor;
import com.android.systemui.screencapture.common.domain.interactor.ScreenCaptureRecentTaskInteractor$special$$inlined$map$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RecentTasksViewModelImpl {
    public final ScreenCaptureRecentTaskInteractor$special$$inlined$map$1 recentTasks;

    public RecentTasksViewModelImpl(ScreenCaptureRecentTaskInteractor screenCaptureRecentTaskInteractor) {
        this.recentTasks = screenCaptureRecentTaskInteractor.recentTasks;
    }
}
