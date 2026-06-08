package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.ReadonlySharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityActionsViewModel {
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 accessibilityOverlayBoundsWhenListeningForUdfps;
    public final CommunalInteractor communalInteractor;
    public final ReadonlySharedFlow isCommunalAvailable;
    public final Flow isOnKeyguard;

    public AccessibilityActionsViewModel(CommunalInteractor communalInteractor, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardTouchHandlingViewModel.Factory factory) {
        this.communalInteractor = communalInteractor;
        this.accessibilityOverlayBoundsWhenListeningForUdfps = factory.create().accessibilityOverlayBoundsWhenListeningForUdfps;
        this.isCommunalAvailable = communalInteractor.isCommunalAvailable;
        MutableSharedFlow transitionValueFlow = keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.LOCKSCREEN);
        AccessibilityActionsViewModel$special$$inlined$map$1 accessibilityActionsViewModel$special$$inlined$map$1 = new AccessibilityActionsViewModel$special$$inlined$map$1();
        accessibilityActionsViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = transitionValueFlow;
        VarHandle.storeStoreFence();
        this.isOnKeyguard = FlowKt.distinctUntilChanged(FlowKt.flowCombine(accessibilityActionsViewModel$special$$inlined$map$1, keyguardInteractor.statusBarState, new AccessibilityActionsViewModel$isOnKeyguard$2(3, null)));
    }
}
