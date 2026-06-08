package com.android.systemui.classifier;

import com.android.systemui.classifier.HistoryTracker;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HistoryTracker$$ExternalSyntheticLambda2 implements Function {
    public /* synthetic */ double f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Double.valueOf(Math.pow(((HistoryTracker.CombinedResult) obj).mScore - this.f$0, 2.0d));
    }
}
