package com.android.wm.shell.windowdecor.common.viewhost;

import android.content.Context;
import android.view.Display;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.widget.FrameLayout;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class PooledWindowDecorViewHostSupplier$preWarmViewHosts$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $displayId;
    final /* synthetic */ int $preWarmSize;
    int label;
    final /* synthetic */ PooledWindowDecorViewHostSupplier this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PooledWindowDecorViewHostSupplier$preWarmViewHosts$1(PooledWindowDecorViewHostSupplier pooledWindowDecorViewHostSupplier, int i, int i2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = pooledWindowDecorViewHostSupplier;
        this.$displayId = i;
        this.$preWarmSize = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PooledWindowDecorViewHostSupplier$preWarmViewHosts$1(this.this$0, this.$displayId, this.$preWarmSize, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PooledWindowDecorViewHostSupplier$preWarmViewHosts$1 pooledWindowDecorViewHostSupplier$preWarmViewHosts$1 = (PooledWindowDecorViewHostSupplier$preWarmViewHosts$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        pooledWindowDecorViewHostSupplier$preWarmViewHosts$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Context displayContext;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        PooledWindowDecorViewHostSupplier pooledWindowDecorViewHostSupplier = this.this$0;
        if (pooledWindowDecorViewHostSupplier.enablePerDisplayPool) {
            displayContext = pooledWindowDecorViewHostSupplier.displayController.getDisplayContext(this.$displayId);
            if (displayContext != null) {
            }
            return Unit.INSTANCE;
        }
        displayContext = pooledWindowDecorViewHostSupplier.context;
        Context context = displayContext;
        int i = this.$preWarmSize;
        PooledWindowDecorViewHostSupplier pooledWindowDecorViewHostSupplier2 = this.this$0;
        for (int i2 = 0; i2 < i; i2++) {
            Display display = context.getDisplay();
            CoroutineScope coroutineScope = pooledWindowDecorViewHostSupplier2.mainScope;
            int i3 = pooledWindowDecorViewHostSupplier2.nextDecorViewHostId;
            pooledWindowDecorViewHostSupplier2.nextDecorViewHostId = i3 + 1;
            ReusableWindowDecorViewHost reusableWindowDecorViewHost = new ReusableWindowDecorViewHost(context, coroutineScope, display, i3, new SurfaceControlViewHostAdapter(context, display), new FrameLayout(context));
            SurfaceControlViewHost surfaceControlViewHost = reusableWindowDecorViewHost.viewHostAdapter.viewHost;
            if ((surfaceControlViewHost != null ? surfaceControlViewHost.getView() : null) == null) {
                reusableWindowDecorViewHost.reset();
            }
            pooledWindowDecorViewHostSupplier2.release(reusableWindowDecorViewHost, transaction);
        }
        return Unit.INSTANCE;
    }
}
