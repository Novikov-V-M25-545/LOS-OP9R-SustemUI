package com.android.systemui.process.condition;

import com.android.systemui.process.ProcessWrapper;
import com.android.systemui.shared.condition.Condition;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemProcessCondition extends Condition {
    public ProcessWrapper processWrapper;

    @Override // com.android.systemui.shared.condition.Condition
    public final void start() {
        this.processWrapper.getClass();
        updateCondition(ProcessWrapper.isSystemUser());
    }

    @Override // com.android.systemui.shared.condition.Condition
    public final void stop() {
    }
}
