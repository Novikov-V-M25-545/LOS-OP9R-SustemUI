package com.android.systemui.bouncer.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor$special$$inlined$filter$1;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor$special$$inlined$map$1;
import com.android.systemui.bouncer.ui.BouncerViewImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardBouncerViewModel extends ViewModel {
    public StateFlow bouncerExpansionAmount;
    public FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 bouncerShowMessage;
    public PrimaryBouncerInteractor interactor;
    public PrimaryBouncerInteractor$special$$inlined$map$1 isInteractable;
    public ReadonlyStateFlow isReadyToDismissSecureLockDeviceOnUnlock;
    public ReadonlyStateFlow isShowing;
    public Flow isTransitionToGoneFinished;
    public FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 keyguardAuthenticated;
    public FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 keyguardPosition;
    public StateFlow lastShownSecurityMode;
    public ReadonlyStateFlow requiresPrimaryAuthForSecureLockDevice;
    public ReadonlyStateFlow requiresStrongBiometricAuthForSecureLockDevice;
    public ReadonlyStateFlow showConfirmBiometricAuthButton;
    public ReadonlyStateFlow showTryAgainButton;
    public ReadonlyStateFlow showingError;
    public FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 startDisappearAnimation;
    public PrimaryBouncerInteractor$special$$inlined$map$1 startingToHide;
    public PrimaryBouncerInteractor$special$$inlined$filter$1 updateResources;
    public BouncerViewImpl view;
}
