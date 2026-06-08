package com.android.systemui.keyguard.ui.viewmodel;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.OverlayKey;
import com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.statusbar.phone.ScrimState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PrimaryBouncerToDreamingTransitionViewModel implements PrimaryBouncerTransition {
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 bouncerAlpha;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 notificationBlurRadius;
    public final PrimaryBouncerToDreamingTransitionViewModel$special$$inlined$map$1 scrimAlpha;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 windowBlurRadius;

    public PrimaryBouncerToDreamingTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, BlurConfig blurConfig) {
        long j = FromPrimaryBouncerTransitionInteractor.TO_DREAMING_DURATION;
        Edge.Companion companion = Edge.Companion;
        OverlayKey overlayKey = Overlays.Bouncer;
        KeyguardState keyguardState = KeyguardState.DREAMING;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM = AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticOutline0.m(KeyguardState.PRIMARY_BOUNCER, keyguardState, keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(j, Edge.Companion.create((ContentKey) overlayKey, keyguardState)));
        final int i = 0;
        this.bouncerAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM, j, new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Float f = (Float) obj;
                switch (i) {
                    case 0:
                        return Float.valueOf(1.0f - f.floatValue());
                    default:
                        return Float.valueOf(ScrimState.BOUNCER.getBehindAlpha() * (1 - f.floatValue()));
                }
            }
        }, 0L, null, null, null, null, null, 252);
        PrimaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda1 primaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda1 = new PrimaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda1();
        primaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda1.f$0 = blurConfig;
        primaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        PrimaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda2 primaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda2 = new PrimaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda2();
        primaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda2.f$0 = blurConfig;
        VarHandle.storeStoreFence();
        this.windowBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m2322sharedFlowWithShade74qcysc$default(flowBuilderM, 0L, primaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda1, null, primaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda2, 221);
        blurConfig.getClass();
        this.notificationBlurRadius = flowBuilderM.immediatelyTransitionTo(0.0f);
        final int i2 = 1;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM, j, new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Float f = (Float) obj;
                switch (i2) {
                    case 0:
                        return Float.valueOf(1.0f - f.floatValue());
                    default:
                        return Float.valueOf(ScrimState.BOUNCER.getBehindAlpha() * (1 - f.floatValue()));
                }
            }
        }, 0L, null, new PrimaryBouncerToDreamingTransitionViewModel$$ExternalSyntheticLambda4(), new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 204);
        PrimaryBouncerToDreamingTransitionViewModel$special$$inlined$map$1 primaryBouncerToDreamingTransitionViewModel$special$$inlined$map$1 = new PrimaryBouncerToDreamingTransitionViewModel$special$$inlined$map$1();
        primaryBouncerToDreamingTransitionViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default;
        VarHandle.storeStoreFence();
        this.scrimAlpha = primaryBouncerToDreamingTransitionViewModel$special$$inlined$map$1;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition
    public final Flow getNotificationBlurRadius() {
        return this.notificationBlurRadius;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition
    public final Flow getWindowBlurRadius() {
        return this.windowBlurRadius;
    }
}
