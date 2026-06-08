package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.InWindowLauncherUnlockAnimationInteractor;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InWindowLauncherAnimationViewModel {
    public final ReadonlyStateFlow shouldPrepareForInWindowAnimation;
    public final ReadonlyStateFlow shouldStartInWindowAnimation;

    public InWindowLauncherAnimationViewModel(InWindowLauncherUnlockAnimationInteractor inWindowLauncherUnlockAnimationInteractor) {
        this.shouldPrepareForInWindowAnimation = inWindowLauncherUnlockAnimationInteractor.transitioningToGoneWithInWindowAnimation;
        this.shouldStartInWindowAnimation = inWindowLauncherUnlockAnimationInteractor.shouldStartInWindowAnimation;
    }
}
