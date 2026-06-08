package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.domain.interactor.FromDozingTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.minmode.MinModeManagerImpl;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.ui.viewmodel.NotificationShadeWindowModel;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LockscreenAlphaViewModel extends HydratedActivatable {
    public final ParcelableSnapshotMutableState alpha$delegate;
    public final OffToLockscreenTransitionViewModel offToLockscreenTransitionViewModel;

    public LockscreenAlphaViewModel(KeyguardTransitionInteractor keyguardTransitionInteractor, Optional optional, NotificationShadeWindowModel notificationShadeWindowModel, AlternateBouncerToAodTransitionViewModel alternateBouncerToAodTransitionViewModel, AlternateBouncerToGoneTransitionViewModel alternateBouncerToGoneTransitionViewModel, AlternateBouncerToLockscreenTransitionViewModel alternateBouncerToLockscreenTransitionViewModel, AlternateBouncerToOccludedTransitionViewModel alternateBouncerToOccludedTransitionViewModel, AodToLockscreenTransitionViewModel aodToLockscreenTransitionViewModel, AodToOccludedTransitionViewModel aodToOccludedTransitionViewModel, DozingToLockscreenTransitionViewModel dozingToLockscreenTransitionViewModel, DozingToOccludedTransitionViewModel dozingToOccludedTransitionViewModel, LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel, LockscreenToDozingTransitionViewModel lockscreenToDozingTransitionViewModel, LockscreenToOccludedTransitionViewModel lockscreenToOccludedTransitionViewModel, OccludedToAlternateBouncerTransitionViewModel occludedToAlternateBouncerTransitionViewModel, OccludedToAodTransitionViewModel occludedToAodTransitionViewModel, OccludedToDozingTransitionViewModel occludedToDozingTransitionViewModel, OccludedToLockscreenTransitionViewModel occludedToLockscreenTransitionViewModel, OffToLockscreenTransitionViewModel offToLockscreenTransitionViewModel, KeyguardInteractor keyguardInteractor, ViewStateAccessor viewStateAccessor) {
        FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf;
        super(false);
        this.offToLockscreenTransitionViewModel = offToLockscreenTransitionViewModel;
        if (optional.isPresent()) {
            ((MinModeManagerImpl) optional.get()).getClass();
            flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf = FlowKt.flowOf(Boolean.FALSE);
        } else {
            flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf = FlowKt.flowOf(Boolean.FALSE);
        }
        Flow flow = notificationShadeWindowModel.isKeyguardOccluded;
        MutableSharedFlow transitionValueFlow = keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.OFF);
        LockscreenAlphaViewModel$special$$inlined$map$1 lockscreenAlphaViewModel$special$$inlined$map$1 = new LockscreenAlphaViewModel$special$$inlined$map$1();
        lockscreenAlphaViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = transitionValueFlow;
        lockscreenAlphaViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(lockscreenAlphaViewModel$special$$inlined$map$1, new LockscreenAlphaViewModel$hideKeyguard$2(2, null));
        SceneKey sceneKey = Scenes.Communal;
        MutableSharedFlow transitionValueFlow2 = keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.GONE);
        LockscreenAlphaViewModel$special$$inlined$map$2 lockscreenAlphaViewModel$special$$inlined$map$2 = new LockscreenAlphaViewModel$special$$inlined$map$2();
        lockscreenAlphaViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = transitionValueFlow2;
        VarHandle.storeStoreFence();
        Flow flowAny = BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf, flow, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, FlowKt.onStart(lockscreenAlphaViewModel$special$$inlined$map$2, new LockscreenAlphaViewModel$hideKeyguard$4(2, null))}));
        Flow flow2 = keyguardInteractor.dismissAlpha;
        Flow flowLockscreenAlpha = alternateBouncerToAodTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        Flow flowLockscreenAlpha2 = alternateBouncerToGoneTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        Flow flowLockscreenAlpha3 = alternateBouncerToLockscreenTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 = alternateBouncerToOccludedTransitionViewModel.lockscreenAlpha;
        Flow flowLockscreenAlpha4 = aodToLockscreenTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        Flow flowLockscreenAlpha5 = aodToOccludedTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        dozingToLockscreenTransitionViewModel.getClass();
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = 1.0f;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = dozingToLockscreenTransitionViewModel.transitionAnimation;
        long j = FromDozingTransitionInteractor.TO_LOCKSCREEN_DURATION;
        DozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 dozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 = new DozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda0();
        dozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda0.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        DozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda1 dozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda1 = new DozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda1();
        dozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$FloatRef;
        dozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda1.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.flowCombine(flowAny, FlowKt.onStart(FlowKt.merge(flow2, flowLockscreenAlpha, flowLockscreenAlpha2, flowLockscreenAlpha3, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1, flowLockscreenAlpha4, flowLockscreenAlpha5, KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilder, j, dozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda0, 0L, dozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda1, null, null, null, null, 244), dozingToOccludedTransitionViewModel.lockscreenAlpha(viewStateAccessor), lockscreenToAodTransitionViewModel.lockscreenAlpha(viewStateAccessor), lockscreenToAodTransitionViewModel.lockscreenAlphaOnFold, lockscreenToDozingTransitionViewModel.lockscreenAlpha, lockscreenToOccludedTransitionViewModel.lockscreenAlpha, occludedToAlternateBouncerTransitionViewModel.lockscreenAlpha, occludedToAodTransitionViewModel.lockscreenAlpha, occludedToDozingTransitionViewModel.lockscreenAlpha, occludedToLockscreenTransitionViewModel.lockscreenAlpha, offToLockscreenTransitionViewModel.lockscreenAlpha), new LockscreenAlphaViewModel$alpha$3(2, null)), new LockscreenAlphaViewModel$alpha$4(3, null)));
        this.alpha$delegate = this.hydrator.hydratedStateOf("alpha", Float.valueOf(0.0f), flowDistinctUntilChanged);
    }
}
