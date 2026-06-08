package com.android.systemui.biometrics;

import java.util.function.BiFunction;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FaceHelpMessageDebouncer$getMostFrequentHelpMessageSurpassingThreshold$1 implements BiFunction {
    public /* synthetic */ FaceHelpMessageDebouncer this$0;

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        return Integer.valueOf(((Integer) obj2).intValue() + this.this$0.shownFaceMessageFrequencyBoost);
    }
}
