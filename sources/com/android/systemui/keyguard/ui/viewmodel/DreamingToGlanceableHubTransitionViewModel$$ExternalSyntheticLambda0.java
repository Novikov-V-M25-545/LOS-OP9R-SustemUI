package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import kotlin.jvm.functions.Function0;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DreamingToGlanceableHubTransitionViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DreamingToGlanceableHubTransitionViewModel dreamingToGlanceableHubTransitionViewModel = this.f$0;
        if (!dreamingToGlanceableHubTransitionViewModel.communalSettingsInteractor.repository.getV2FlagEnabled()) {
            return dreamingToGlanceableHubTransitionViewModel.transitionAnimation.immediatelyTransitionTo(1.0f);
        }
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = dreamingToGlanceableHubTransitionViewModel.transitionAnimation;
        int i = Duration.$r8$clinit;
        return KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilder, DurationKt.toDuration(250, DurationUnit.MILLISECONDS), new DreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda1(1), 0L, null, null, null, null, "DREAMING->GLANCEABLE_HUB: dreamAlpha", 124);
    }
}
