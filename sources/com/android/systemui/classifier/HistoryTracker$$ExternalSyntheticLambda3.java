package com.android.systemui.classifier;

import com.android.systemui.classifier.HistoryTracker;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HistoryTracker$$ExternalSyntheticLambda3 implements Function {
    public /* synthetic */ long f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Double.valueOf((Math.pow(HistoryTracker.HISTORY_DECAY, (10000 - (r7.mExpiryMs - this.f$0)) / 100.0d) * (((HistoryTracker.CombinedResult) obj).mScore - 0.5d)) + 0.5d);
    }
}
