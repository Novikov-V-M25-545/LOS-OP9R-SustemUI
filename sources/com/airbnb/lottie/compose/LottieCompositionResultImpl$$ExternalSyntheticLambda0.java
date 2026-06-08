package com.airbnb.lottie.compose;

import com.airbnb.lottie.LottieComposition;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LottieCompositionResultImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LottieCompositionResultImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        LottieCompositionResultImpl lottieCompositionResultImpl = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(((LottieComposition) lottieCompositionResultImpl.value$delegate.getValue()) == null && ((Throwable) lottieCompositionResultImpl.error$delegate.getValue()) == null);
            case 1:
                return Boolean.valueOf((((LottieComposition) lottieCompositionResultImpl.value$delegate.getValue()) == null && ((Throwable) lottieCompositionResultImpl.error$delegate.getValue()) == null) ? false : true);
            case 2:
                return Boolean.valueOf(((Throwable) lottieCompositionResultImpl.error$delegate.getValue()) != null);
            default:
                return Boolean.valueOf(((LottieComposition) lottieCompositionResultImpl.value$delegate.getValue()) != null);
        }
    }
}
