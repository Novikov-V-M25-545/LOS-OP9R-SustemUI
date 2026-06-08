package com.android.systemui.screenshot;

import com.android.internal.infra.AndroidFuture;
import com.android.systemui.screenshot.proxy.ScreenshotProxyClient;
import com.android.systemui.screenshot.proxy.ScreenshotProxyClient$getFocusedDisplay$2$1;
import com.android.systemui.screenshot.proxy.ScreenshotProxyClient$getFocusedDisplay$2$2;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class TakeScreenshotExecutorImpl$getFocusedDisplay$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ TakeScreenshotExecutorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakeScreenshotExecutorImpl$getFocusedDisplay$2(TakeScreenshotExecutorImpl takeScreenshotExecutorImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = takeScreenshotExecutorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TakeScreenshotExecutorImpl$getFocusedDisplay$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TakeScreenshotExecutorImpl$getFocusedDisplay$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        ScreenshotProxyClient screenshotProxyClient = this.this$0.screenshotProxy;
        this.label = 1;
        screenshotProxyClient.getClass();
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
        AndroidFuture androidFuturePostForResult = screenshotProxyClient.proxyConnector.postForResult(ScreenshotProxyClient$getFocusedDisplay$2$1.INSTANCE);
        ScreenshotProxyClient$getFocusedDisplay$2$2 screenshotProxyClient$getFocusedDisplay$2$2 = new ScreenshotProxyClient$getFocusedDisplay$2$2(0);
        screenshotProxyClient$getFocusedDisplay$2$2.$k = safeContinuation;
        VarHandle.storeStoreFence();
        androidFuturePostForResult.whenComplete(screenshotProxyClient$getFocusedDisplay$2$2);
        Object orThrow = safeContinuation.getOrThrow();
        return orThrow == coroutineSingletons ? coroutineSingletons : orThrow;
    }
}
