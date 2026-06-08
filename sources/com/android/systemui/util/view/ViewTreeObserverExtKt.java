package com.android.systemui.util.view;

import android.view.ViewTreeObserver;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewTreeObserverExtKt {
    public static final Object listenToComputeInternalInsets(ViewTreeObserver viewTreeObserver, Function1 function1, SuspendLambda suspendLambda) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(suspendLambda));
        cancellableContinuationImpl.initCancellability();
        ViewTreeObserverExtKt$listenToComputeInternalInsets$2$listener$1 viewTreeObserverExtKt$listenToComputeInternalInsets$2$listener$1 = new ViewTreeObserverExtKt$listenToComputeInternalInsets$2$listener$1();
        viewTreeObserverExtKt$listenToComputeInternalInsets$2$listener$1.$fillBounds = function1;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnComputeInternalInsetsListener(viewTreeObserverExtKt$listenToComputeInternalInsets$2$listener$1);
        ViewTreeObserverExtKt$listenToComputeInternalInsets$2$1 viewTreeObserverExtKt$listenToComputeInternalInsets$2$1 = new ViewTreeObserverExtKt$listenToComputeInternalInsets$2$1();
        viewTreeObserverExtKt$listenToComputeInternalInsets$2$1.$this_listenToComputeInternalInsets = viewTreeObserver;
        viewTreeObserverExtKt$listenToComputeInternalInsets$2$1.$listener = viewTreeObserverExtKt$listenToComputeInternalInsets$2$listener$1;
        VarHandle.storeStoreFence();
        cancellableContinuationImpl.invokeOnCancellation(viewTreeObserverExtKt$listenToComputeInternalInsets$2$1);
        Object result = cancellableContinuationImpl.getResult();
        return result == CoroutineSingletons.COROUTINE_SUSPENDED ? result : Unit.INSTANCE;
    }
}
