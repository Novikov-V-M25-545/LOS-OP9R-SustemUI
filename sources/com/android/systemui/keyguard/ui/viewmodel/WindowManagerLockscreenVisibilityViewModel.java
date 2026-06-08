package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor;
import kotlinx.coroutines.flow.DistinctFlowImpl;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowManagerLockscreenVisibilityViewModel {
    public final Flow aodVisibility;
    public final DistinctFlowImpl lockscreenVisibility;
    public final Flow surfaceBehindAnimating;
    public final Flow surfaceBehindVisibility;

    public WindowManagerLockscreenVisibilityViewModel(WindowManagerLockscreenVisibilityInteractor windowManagerLockscreenVisibilityInteractor) {
        this.surfaceBehindVisibility = windowManagerLockscreenVisibilityInteractor.surfaceBehindVisibility;
        this.surfaceBehindAnimating = windowManagerLockscreenVisibilityInteractor.usingKeyguardGoingAwayAnimation;
        this.lockscreenVisibility = windowManagerLockscreenVisibilityInteractor.lockscreenVisibility;
        this.aodVisibility = windowManagerLockscreenVisibilityInteractor.aodVisibility;
    }
}
