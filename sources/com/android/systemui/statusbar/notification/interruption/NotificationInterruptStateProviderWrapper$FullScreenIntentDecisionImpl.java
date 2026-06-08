package com.android.systemui.statusbar.notification.interruption;

import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationInterruptStateProviderWrapper$FullScreenIntentDecisionImpl implements VisualInterruptionDecisionProvider.FullScreenIntentDecision {
    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider.Decision
    public final String getLogReason() {
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider.Decision
    public final boolean getShouldInterrupt() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider.FullScreenIntentDecision
    public final boolean getWouldInterruptWithoutDnd() {
        return false;
    }
}
