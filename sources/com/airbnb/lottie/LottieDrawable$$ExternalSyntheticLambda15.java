package com.airbnb.lottie;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.LottieValueCallback;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LottieDrawable$$ExternalSyntheticLambda15 implements LottieDrawable.LazyCompositionTask {
    public /* synthetic */ LottieDrawable f$0;
    public /* synthetic */ KeyPath f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ LottieValueCallback f$3;

    @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
    public final void run() {
        this.f$0.addValueCallback(this.f$1, this.f$2, this.f$3);
    }
}
