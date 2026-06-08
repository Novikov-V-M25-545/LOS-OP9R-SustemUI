package com.airbnb.lottie;

import com.airbnb.lottie.model.layer.CompositionLayer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LottieDrawable$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ LottieDrawable f$0;

    @Override // java.lang.Runnable
    public final void run() {
        LottieDrawable lottieDrawable = this.f$0;
        CompositionLayer compositionLayer = lottieDrawable.compositionLayer;
        if (compositionLayer == null) {
            return;
        }
        try {
            lottieDrawable.setProgressDrawLock.acquire();
            compositionLayer.setProgress(lottieDrawable.animator.getAnimatedValueAbsolute());
        } catch (InterruptedException unused) {
        } catch (Throwable th) {
            lottieDrawable.setProgressDrawLock.release();
            throw th;
        }
        lottieDrawable.setProgressDrawLock.release();
    }
}
