package com.android.systemui.lottie;

import com.airbnb.lottie.LottieTask;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LottieTaskExtKt$await$2$1 implements Function1 {
    public /* synthetic */ LottieTaskExtKt$await$2$resultListener$1 $failureListener;
    public /* synthetic */ LottieTaskExtKt$await$2$resultListener$1 $resultListener;
    public /* synthetic */ LottieTask $this_await;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LottieTask lottieTask = this.$this_await;
        LottieTaskExtKt$await$2$resultListener$1 lottieTaskExtKt$await$2$resultListener$1 = this.$resultListener;
        synchronized (lottieTask) {
            lottieTask.successListeners.remove(lottieTaskExtKt$await$2$resultListener$1);
        }
        LottieTaskExtKt$await$2$resultListener$1 lottieTaskExtKt$await$2$resultListener$12 = this.$failureListener;
        synchronized (lottieTask) {
            lottieTask.failureListeners.remove(lottieTaskExtKt$await$2$resultListener$12);
        }
        return Unit.INSTANCE;
    }
}
