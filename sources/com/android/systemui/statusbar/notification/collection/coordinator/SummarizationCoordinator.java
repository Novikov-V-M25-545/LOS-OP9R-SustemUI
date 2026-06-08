package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.OnboardingAffordanceManager;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SummarizationCoordinator implements Coordinator {
    public OnboardingAffordanceManager onboardingAffordanceManager;
    public CoroutineScope scope;

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        SummarizationCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1 summarizationCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1 = new SummarizationCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1("summarization onboarding");
        notifPipeline.addPreRenderInvalidator(summarizationCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1);
        BuildersKt.launch$default(this.scope, null, null, new SummarizationCoordinator$bindOnboardingAffordanceInvalidator$1(this, summarizationCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1, null), 3);
    }
}
