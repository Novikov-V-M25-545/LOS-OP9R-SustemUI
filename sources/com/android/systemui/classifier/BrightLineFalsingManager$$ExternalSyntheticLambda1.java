package com.android.systemui.classifier;

import com.android.systemui.classifier.FalsingClassifier;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BrightLineFalsingManager$$ExternalSyntheticLambda1 implements Function {
    public /* synthetic */ BrightLineFalsingManager f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean[] f$2;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        BrightLineFalsingManager brightLineFalsingManager = this.f$0;
        int i = this.f$1;
        boolean[] zArr = this.f$2;
        HistoryTracker historyTracker = brightLineFalsingManager.mHistoryTracker;
        historyTracker.falseBelief();
        historyTracker.falseConfidence();
        FalsingClassifier.Result resultCalculateFalsingResult = ((FalsingClassifier) obj).calculateFalsingResult(i);
        zArr[0] = zArr[0] | resultCalculateFalsingResult.mFalsed;
        return resultCalculateFalsingResult;
    }
}
