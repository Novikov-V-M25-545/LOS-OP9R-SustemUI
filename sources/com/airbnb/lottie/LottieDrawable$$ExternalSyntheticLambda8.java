package com.airbnb.lottie;

import com.airbnb.lottie.LottieDrawable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LottieDrawable$$ExternalSyntheticLambda8 implements LottieDrawable.LazyCompositionTask {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LottieDrawable f$0;
    public /* synthetic */ float f$1;

    @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.setMinProgress(this.f$1);
                break;
            case 1:
                this.f$0.setMaxProgress(this.f$1);
                break;
            default:
                this.f$0.setProgress(this.f$1);
                break;
        }
    }
}
