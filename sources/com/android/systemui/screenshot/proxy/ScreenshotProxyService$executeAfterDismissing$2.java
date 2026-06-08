package com.android.systemui.screenshot.proxy;

import android.os.RemoteException;
import android.util.Log;
import com.android.systemui.plugins.ActivityStarter;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenshotProxyService$executeAfterDismissing$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ IOnDoneCallback $callback;
    int label;
    final /* synthetic */ ScreenshotProxyService this$0;

    /* JADX INFO: renamed from: com.android.systemui.screenshot.proxy.ScreenshotProxyService$executeAfterDismissing$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ IOnDoneCallback $callback;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.$callback.onDone();
            } catch (RemoteException e) {
                Log.w("ScreenshotProxyService", "Failed to complete callback transaction", e);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenshotProxyService$executeAfterDismissing$2(ScreenshotProxyService screenshotProxyService, IOnDoneCallback iOnDoneCallback, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenshotProxyService;
        this.$callback = iOnDoneCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenshotProxyService$executeAfterDismissing$2(this.this$0, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ScreenshotProxyService$executeAfterDismissing$2 screenshotProxyService$executeAfterDismissing$2 = (ScreenshotProxyService$executeAfterDismissing$2) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        screenshotProxyService$executeAfterDismissing$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ActivityStarter activityStarter = this.this$0.activityStarter;
        IOnDoneCallback iOnDoneCallback = this.$callback;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$callback = iOnDoneCallback;
        VarHandle.storeStoreFence();
        activityStarter.executeRunnableDismissingKeyguard(anonymousClass1, null, true, true, true);
        return Unit.INSTANCE;
    }
}
