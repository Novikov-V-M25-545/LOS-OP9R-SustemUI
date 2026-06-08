package com.android.systemui.util.condition;

import com.android.systemui.shared.condition.Monitor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ConditionalCoreStartable$$ExternalSyntheticLambda0 implements Monitor.Callback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ConditionalCoreStartable f$0;

    @Override // com.android.systemui.shared.condition.Monitor.Callback
    public final void onConditionsChanged(boolean z) {
        int i = this.$r8$classId;
        ConditionalCoreStartable conditionalCoreStartable = this.f$0;
        switch (i) {
            case 0:
                if (!z) {
                    conditionalCoreStartable.getClass();
                } else {
                    conditionalCoreStartable.mMonitor.removeSubscription(conditionalCoreStartable.mBootCompletedToken);
                    conditionalCoreStartable.mBootCompletedToken = null;
                }
                break;
            default:
                if (z) {
                    conditionalCoreStartable.mMonitor.removeSubscription(conditionalCoreStartable.mStartToken);
                    conditionalCoreStartable.mStartToken = null;
                    conditionalCoreStartable.onStart();
                }
                break;
        }
    }
}
