package com.android.systemui.dreams.conditions;

import android.app.DreamManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.shared.condition.Condition;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DreamCondition extends Condition {
    public DreamManager _dreamManager;
    public KeyguardUpdateMonitorCallback _updateCallback;
    public KeyguardUpdateMonitor _updateMonitor;

    @Override // com.android.systemui.shared.condition.Condition
    public final void start() {
        this._updateMonitor.registerCallback(this._updateCallback);
        updateCondition(this._dreamManager.isDreaming());
    }

    @Override // com.android.systemui.shared.condition.Condition
    public final void stop() {
        this._updateMonitor.removeCallback(this._updateCallback);
    }
}
