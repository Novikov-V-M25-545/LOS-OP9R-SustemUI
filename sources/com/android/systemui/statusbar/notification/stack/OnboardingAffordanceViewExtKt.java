package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class OnboardingAffordanceViewExtKt {
    public static final Flow getOnDismissClicked(OnboardingAffordanceView onboardingAffordanceView) {
        return FlowConflatedKt.conflatedCallbackFlow(new OnboardingAffordanceViewExtKt$onDismissClicked$1(onboardingAffordanceView, null));
    }

    public static final Flow getOnTurnOnClicked(OnboardingAffordanceView onboardingAffordanceView) {
        return FlowConflatedKt.conflatedCallbackFlow(new OnboardingAffordanceViewExtKt$onTurnOnClicked$1(onboardingAffordanceView, null));
    }
}
