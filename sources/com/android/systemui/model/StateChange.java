package com.android.systemui.model;

import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.systemui.shared.system.QuickStepContract;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StateChange {
    public long flagsToClear;
    public long flagsToSet;

    public final void setFlag(long j, boolean z) {
        if (z) {
            this.flagsToSet |= j;
            this.flagsToClear = (~j) & this.flagsToClear;
        } else {
            this.flagsToClear |= j;
            this.flagsToSet = (~j) & this.flagsToSet;
        }
    }

    public final String toString() {
        return MotionLayout$$ExternalSyntheticOutline0.m("StateChange(flagsToSet=", QuickStepContract.getSystemUiStateString(this.flagsToSet), ", flagsToClear=", QuickStepContract.getSystemUiStateString(this.flagsToClear), ")");
    }
}
