package com.android.systemui.lottie;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieListener;
import kotlin.ResultKt;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LottieTaskExtKt$await$2$resultListener$1 implements LottieListener {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public final /* synthetic */ int $r8$classId;

    @Override // com.airbnb.lottie.LottieListener
    public final void onResult(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                LottieComposition lottieComposition = (LottieComposition) obj;
                CancellableContinuationImpl cancellableContinuationImpl = this.$continuation;
                if (!cancellableContinuationImpl.isCancelled$1() && !cancellableContinuationImpl.isCompleted()) {
                    cancellableContinuationImpl.resumeWith(lottieComposition);
                    break;
                }
                break;
            default:
                Throwable th = (Throwable) obj;
                CancellableContinuationImpl cancellableContinuationImpl2 = this.$continuation;
                if (!cancellableContinuationImpl2.isCancelled$1() && !cancellableContinuationImpl2.isCompleted()) {
                    th.getClass();
                    cancellableContinuationImpl2.resumeWith(ResultKt.createFailure(th));
                    break;
                }
                break;
        }
    }
}
