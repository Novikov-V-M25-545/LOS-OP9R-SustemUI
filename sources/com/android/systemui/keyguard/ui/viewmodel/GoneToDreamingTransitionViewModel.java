package com.android.systemui.keyguard.ui.viewmodel;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.domain.interactor.FromGoneTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.scene.shared.model.Scenes;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GoneToDreamingTransitionViewModel {
    public final Lazy shadeInteractor;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 statusBarAlpha;
    public final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public GoneToDreamingTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, Lazy lazy) {
        this.shadeInteractor = lazy;
        long j = FromGoneTransitionInteractor.TO_DREAMING_DURATION;
        Edge.Companion companion = Edge.Companion;
        SceneKey sceneKey = Scenes.Gone;
        KeyguardState keyguardState = KeyguardState.DREAMING;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM = AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticOutline0.m(KeyguardState.GONE, keyguardState, keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(j, Edge.Companion.create((ContentKey) sceneKey, keyguardState)));
        this.transitionAnimation = flowBuilderM;
        this.statusBarAlpha = flowBuilderM.immediatelyTransitionTo(0.0f);
    }

    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 lockscreenAlpha() {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        int i = Duration.$r8$clinit;
        long duration = DurationKt.toDuration(250, DurationUnit.MILLISECONDS);
        GoneToDreamingTransitionViewModel$$ExternalSyntheticLambda0 goneToDreamingTransitionViewModel$$ExternalSyntheticLambda0 = new GoneToDreamingTransitionViewModel$$ExternalSyntheticLambda0();
        goneToDreamingTransitionViewModel$$ExternalSyntheticLambda0.f$0 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        GoneToDreamingTransitionViewModel$$ExternalSyntheticLambda1 goneToDreamingTransitionViewModel$$ExternalSyntheticLambda1 = new GoneToDreamingTransitionViewModel$$ExternalSyntheticLambda1();
        goneToDreamingTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$BooleanRef;
        goneToDreamingTransitionViewModel$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(this.transitionAnimation, duration, goneToDreamingTransitionViewModel$$ExternalSyntheticLambda0, 0L, goneToDreamingTransitionViewModel$$ExternalSyntheticLambda1, null, null, null, "GONE->DREAMING: lockscreenAlpha", 116);
    }
}
