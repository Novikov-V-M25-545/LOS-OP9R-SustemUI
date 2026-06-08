package com.android.systemui.lottie;

import com.airbnb.lottie.LottieTask;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LottieTaskExtKt {
    public static final Object await(LottieTask lottieTask, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        cancellableContinuationImpl.initCancellability();
        LottieTaskExtKt$await$2$resultListener$1 lottieTaskExtKt$await$2$resultListener$1 = new LottieTaskExtKt$await$2$resultListener$1(0);
        lottieTaskExtKt$await$2$resultListener$1.$continuation = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        LottieTaskExtKt$await$2$resultListener$1 lottieTaskExtKt$await$2$resultListener$12 = new LottieTaskExtKt$await$2$resultListener$1(1);
        lottieTaskExtKt$await$2$resultListener$12.$continuation = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        lottieTask.addListener(lottieTaskExtKt$await$2$resultListener$1);
        lottieTask.addFailureListener(lottieTaskExtKt$await$2$resultListener$12);
        LottieTaskExtKt$await$2$1 lottieTaskExtKt$await$2$1 = new LottieTaskExtKt$await$2$1();
        lottieTaskExtKt$await$2$1.$this_await = lottieTask;
        lottieTaskExtKt$await$2$1.$resultListener = lottieTaskExtKt$await$2$resultListener$1;
        lottieTaskExtKt$await$2$1.$failureListener = lottieTaskExtKt$await$2$resultListener$12;
        VarHandle.storeStoreFence();
        cancellableContinuationImpl.invokeOnCancellation(lottieTaskExtKt$await$2$1);
        Object result = cancellableContinuationImpl.getResult();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return result;
    }
}
