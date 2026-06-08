package com.android.systemui.statusbar.notification.interruption;

import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationInterruptStateProviderWrapper$DecisionImpl implements VisualInterruptionDecisionProvider.Decision {
    public static final /* synthetic */ NotificationInterruptStateProviderWrapper$DecisionImpl[] $VALUES;
    public static final NotificationInterruptStateProviderWrapper$DecisionImpl SHOULD_INTERRUPT = null;
    public static final NotificationInterruptStateProviderWrapper$DecisionImpl SHOULD_NOT_INTERRUPT = null;
    private final String logReason = "unknown";
    private final boolean shouldInterrupt;

    static {
        NotificationInterruptStateProviderWrapper$DecisionImpl[] notificationInterruptStateProviderWrapper$DecisionImplArr = {new NotificationInterruptStateProviderWrapper$DecisionImpl(0, "SHOULD_INTERRUPT", true), new NotificationInterruptStateProviderWrapper$DecisionImpl(1, "SHOULD_NOT_INTERRUPT", false)};
        $VALUES = notificationInterruptStateProviderWrapper$DecisionImplArr;
        EnumEntriesKt.enumEntries(notificationInterruptStateProviderWrapper$DecisionImplArr);
    }

    public NotificationInterruptStateProviderWrapper$DecisionImpl(int i, String str, boolean z) {
        this.shouldInterrupt = z;
    }

    public static NotificationInterruptStateProviderWrapper$DecisionImpl valueOf(String str) {
        return (NotificationInterruptStateProviderWrapper$DecisionImpl) Enum.valueOf(NotificationInterruptStateProviderWrapper$DecisionImpl.class, str);
    }

    public static NotificationInterruptStateProviderWrapper$DecisionImpl[] values() {
        return (NotificationInterruptStateProviderWrapper$DecisionImpl[]) $VALUES.clone();
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider.Decision
    public final String getLogReason() {
        return this.logReason;
    }

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider.Decision
    public final boolean getShouldInterrupt() {
        return this.shouldInterrupt;
    }
}
