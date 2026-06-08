package com.android.systemui.classifier;

import com.android.systemui.classifier.BrightLineFalsingManager;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HistoryTracker$$ExternalSyntheticLambda5 implements Consumer {
    public /* synthetic */ HistoryTracker f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        double dFalseBelief = this.f$0.falseBelief();
        BrightLineFalsingManager brightLineFalsingManager = ((BrightLineFalsingManager.AnonymousClass2) obj).this$0;
        BrightLineFalsingManager.logInfo("{belief=" + brightLineFalsingManager.mHistoryTracker.falseBelief() + " confidence=" + brightLineFalsingManager.mHistoryTracker.falseConfidence() + "}");
        if (dFalseBelief <= 0.9d || brightLineFalsingManager.skipFalsing(7)) {
            return;
        }
        ((ArrayList) brightLineFalsingManager.mFalsingBeliefListeners).forEach(new BrightLineFalsingManager$$ExternalSyntheticLambda0(4));
        BrightLineFalsingManager.logInfo("Triggering False Event (Threshold: 0.9)");
    }
}
