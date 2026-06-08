package com.airbnb.lottie;

import com.airbnb.lottie.LottieDrawable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LottieDrawable$$ExternalSyntheticLambda1 implements LottieDrawable.LazyCompositionTask {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LottieDrawable f$0;

    @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
    public final void run() {
        int i = this.$r8$classId;
        LottieDrawable lottieDrawable = this.f$0;
        switch (i) {
            case 0:
                lottieDrawable.resumeAnimation();
                break;
            default:
                lottieDrawable.playAnimation();
                break;
        }
    }
}
