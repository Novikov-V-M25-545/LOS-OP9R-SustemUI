package com.android.systemui.dreams.conditions;

import com.android.keyguard.KeyguardUpdateMonitorCallback;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DreamCondition$_updateCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ DreamCondition this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onDreamingStateChanged(boolean z) {
        this.this$0.updateCondition(z);
    }
}
