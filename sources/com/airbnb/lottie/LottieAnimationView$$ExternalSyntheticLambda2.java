package com.airbnb.lottie;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LottieAnimationView$$ExternalSyntheticLambda2 implements Callable {
    public /* synthetic */ LottieAnimationView f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        LottieAnimationView lottieAnimationView = this.f$0;
        int i = this.f$1;
        if (!lottieAnimationView.cacheComposition) {
            return LottieCompositionFactory.fromRawResSync(lottieAnimationView.getContext(), null, i);
        }
        Context context = lottieAnimationView.getContext();
        return LottieCompositionFactory.fromRawResSync(context, LottieCompositionFactory.rawResCacheKey(i, context), i);
    }
}
