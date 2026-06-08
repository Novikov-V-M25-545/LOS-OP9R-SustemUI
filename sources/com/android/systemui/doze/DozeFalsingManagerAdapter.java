package com.android.systemui.doze;

import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.doze.DozeMachine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DozeFalsingManagerAdapter implements DozeMachine.Part {
    public FalsingCollector mFalsingCollector;

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void transitionTo(DozeMachine.State state, DozeMachine.State state2) {
        FalsingCollector falsingCollector = this.mFalsingCollector;
        int iOrdinal = state2.ordinal();
        falsingCollector.setShowingAod(iOrdinal == 4 || iOrdinal == 12 || iOrdinal == 13);
    }
}
