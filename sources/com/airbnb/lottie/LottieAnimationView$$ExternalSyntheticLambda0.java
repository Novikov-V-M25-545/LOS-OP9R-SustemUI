package com.airbnb.lottie;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LottieAnimationView$$ExternalSyntheticLambda0 implements Callable {
    public /* synthetic */ LottieAnimationView f$0;
    public /* synthetic */ String f$1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        LottieAnimationView lottieAnimationView = this.f$0;
        String str = this.f$1;
        if (!lottieAnimationView.cacheComposition) {
            return LottieCompositionFactory.fromAssetSync(lottieAnimationView.getContext(), str, null);
        }
        Context context = lottieAnimationView.getContext();
        Map map = LottieCompositionFactory.taskCache;
        return LottieCompositionFactory.fromAssetSync(context, str, "asset_" + str);
    }
}
