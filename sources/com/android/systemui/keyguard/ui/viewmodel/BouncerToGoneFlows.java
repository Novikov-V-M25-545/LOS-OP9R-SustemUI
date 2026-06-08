package com.android.systemui.keyguard.ui.viewmodel;

import android.content.Context;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.ContentKey;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerToGoneFlows {
    public KeyguardTransitionAnimationFlow animationFlow;
    public Context context;
    public PrimaryBouncerInteractor primaryBouncerInteractor;
    public ShadeInteractor shadeInteractor;
    public StatusBarStateControllerImpl statusBarStateController;
    public WindowRootViewBlurInteractor windowRootViewBlurInteractor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StartState {
        public final float bouncerBehindAlpha;
        public final boolean isShadeExpanded;
        public final boolean leaveShadeOpen;
        public final float shadeBehindAlpha;
        public final float shadeNotifAlpha;
        public final boolean willRunDismissFromKeyguard;

        public StartState(boolean z, boolean z2, boolean z3, float f, float f2, float f3) {
            this.isShadeExpanded = z;
            this.leaveShadeOpen = z2;
            this.willRunDismissFromKeyguard = z3;
            this.shadeNotifAlpha = f;
            this.shadeBehindAlpha = f2;
            this.bouncerBehindAlpha = f3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StartState)) {
                return false;
            }
            StartState startState = (StartState) obj;
            return this.isShadeExpanded == startState.isShadeExpanded && this.leaveShadeOpen == startState.leaveShadeOpen && this.willRunDismissFromKeyguard == startState.willRunDismissFromKeyguard && Float.compare(this.shadeNotifAlpha, startState.shadeNotifAlpha) == 0 && Float.compare(this.shadeBehindAlpha, startState.shadeBehindAlpha) == 0 && Float.compare(this.bouncerBehindAlpha, startState.bouncerBehindAlpha) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.bouncerBehindAlpha) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isShadeExpanded) * 31, 31, this.leaveShadeOpen), 31, this.willRunDismissFromKeyguard), 31, false), this.shadeNotifAlpha, 31), this.shadeBehindAlpha, 31);
        }

        public final String toString() {
            StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("StartState(isShadeExpanded=", ", leaveShadeOpen=", ", willRunDismissFromKeyguard=", this.isShadeExpanded, this.leaveShadeOpen);
            sbM.append(this.willRunDismissFromKeyguard);
            sbM.append(", isBlurCurrentlySupported=false, shadeNotifAlpha=");
            sbM.append(this.shadeNotifAlpha);
            sbM.append(", shadeBehindAlpha=");
            sbM.append(this.shadeBehindAlpha);
            sbM.append(", bouncerBehindAlpha=");
            sbM.append(this.bouncerBehindAlpha);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* JADX INFO: renamed from: createScrimAlphaFlow-KLykuaI, reason: not valid java name */
    public final ChannelFlowTransformLatest m2327createScrimAlphaFlowKLykuaI(long j, KeyguardState keyguardState, Function0 function0) {
        Edge edgeM2319create;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        int i = 0;
        ref$ObjectRef.element = new StartState(false, false, false, 1.0f, 1.0f, 1.0f);
        KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow = this.animationFlow;
        if (keyguardState == KeyguardState.PRIMARY_BOUNCER) {
            edgeM2319create = Edge.INVALID;
        } else {
            Edge.Companion companion = Edge.Companion;
            edgeM2319create = Edge.Companion.m2319create((ContentKey) Scenes.Gone, keyguardState);
        }
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM = AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticOutline0.m(keyguardState, KeyguardState.GONE, keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(j, edgeM2319create));
        StateFlow anyExpansion = ((ShadeInteractorImpl) this.shadeInteractor).baseShadeInteractor.getAnyExpansion();
        BouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$map$1 bouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$map$1 = new BouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$map$1(i);
        bouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$map$1.$this_unsafeTransform$inlined = anyExpansion;
        VarHandle.storeStoreFence();
        return FlowKt.transformLatest(FlowKt.distinctUntilChanged(bouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$map$1), new BouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$flatMapLatest$1(null, flowBuilderM, j, ref$ObjectRef, this, function0));
    }

    /* JADX INFO: renamed from: showAllNotifications-VtjQ1oo, reason: not valid java name */
    public final Flow m2328showAllNotificationsVtjQ1oo(long j, KeyguardState keyguardState) {
        Edge edgeM2319create;
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow = this.animationFlow;
        if (keyguardState == KeyguardState.PRIMARY_BOUNCER) {
            edgeM2319create = Edge.INVALID;
        } else {
            Edge.Companion companion = Edge.Companion;
            edgeM2319create = Edge.Companion.m2319create((ContentKey) Scenes.Gone, keyguardState);
        }
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM = AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticOutline0.m(keyguardState, KeyguardState.GONE, keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(j, edgeM2319create));
        BouncerToGoneFlows$$ExternalSyntheticLambda0 bouncerToGoneFlows$$ExternalSyntheticLambda0 = new BouncerToGoneFlows$$ExternalSyntheticLambda0();
        bouncerToGoneFlows$$ExternalSyntheticLambda0.f$0 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        BouncerToGoneFlows$$ExternalSyntheticLambda1 bouncerToGoneFlows$$ExternalSyntheticLambda1 = new BouncerToGoneFlows$$ExternalSyntheticLambda1();
        bouncerToGoneFlows$$ExternalSyntheticLambda1.f$0 = ref$BooleanRef;
        bouncerToGoneFlows$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM, j, bouncerToGoneFlows$$ExternalSyntheticLambda0, 0L, bouncerToGoneFlows$$ExternalSyntheticLambda1, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 196);
        BouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$map$1 bouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$map$1 = new BouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$map$1(1);
        bouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$map$1.$this_unsafeTransform$inlined = keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(bouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$map$1);
    }
}
