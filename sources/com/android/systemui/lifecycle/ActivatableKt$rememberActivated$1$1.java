package com.android.systemui.lifecycle;

import com.android.app.tracing.coroutines.DebugSysProps;
import com.android.app.tracing.coroutines.TraceContextElementKt;
import com.android.app.tracing.coroutines.TraceStorage;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ActivatableKt$rememberActivated$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Activatable $instance;
    final /* synthetic */ String $traceName;
    int I$0;
    int I$1;
    int I$2;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivatableKt$rememberActivated$1$1(String str, Activatable activatable, Continuation continuation) {
        super(2, continuation);
        this.$traceName = str;
        this.$instance = activatable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ActivatableKt$rememberActivated$1$1 activatableKt$rememberActivated$1$1 = new ActivatableKt$rememberActivated$1$1(this.$traceName, this.$instance, continuation);
        activatableKt$rememberActivated$1$1.L$0 = obj;
        return activatableKt$rememberActivated$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((ActivatableKt$rememberActivated$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TraceStorage traceStorage;
        TraceStorage traceStorage2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                throw new KotlinNothingValueException();
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$traceName;
            Activatable activatable = this.$instance;
            if (DebugSysProps.coroutineTracingEnabled && (traceStorage2 = (TraceStorage) TraceContextElementKt.traceThreadLocal.get()) != null) {
                traceStorage2.beginCoroutineTrace(str);
            }
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.I$0 = 0;
            this.I$1 = 0;
            this.I$2 = 0;
            this.label = 1;
            activatable.activate(this);
            return coroutineSingletons;
        } catch (Throwable th) {
            if (DebugSysProps.coroutineTracingEnabled && (traceStorage = (TraceStorage) TraceContextElementKt.traceThreadLocal.get()) != null) {
                traceStorage.endCoroutineTrace();
            }
            throw th;
        }
    }
}
