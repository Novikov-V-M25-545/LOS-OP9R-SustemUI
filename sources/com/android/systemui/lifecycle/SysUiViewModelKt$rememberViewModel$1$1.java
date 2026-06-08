package com.android.systemui.lifecycle;

import android.os.Trace;
import com.android.app.tracing.coroutines.DebugSysProps;
import com.android.app.tracing.coroutines.TraceContextElementKt;
import com.android.app.tracing.coroutines.TraceStorage;
import java.util.concurrent.ThreadLocalRandom;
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
final class SysUiViewModelKt$rememberViewModel$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Object $instance;
    final /* synthetic */ String $traceName;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SysUiViewModelKt$rememberViewModel$1$1(String str, Object obj, Continuation continuation) {
        super(2, continuation);
        this.$traceName = str;
        this.$instance = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SysUiViewModelKt$rememberViewModel$1$1 sysUiViewModelKt$rememberViewModel$1$1 = new SysUiViewModelKt$rememberViewModel$1$1(this.$traceName, this.$instance, continuation);
        sysUiViewModelKt$rememberViewModel$1$1.L$0 = obj;
        return sysUiViewModelKt$rememberViewModel$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((SysUiViewModelKt$rememberViewModel$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        long j;
        String str;
        TraceStorage traceStorage;
        TraceStorage traceStorage2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String str2 = this.$traceName;
            Object obj2 = this.$instance;
            int iNextInt = ThreadLocalRandom.current().nextInt();
            Trace.asyncTraceForTrackBegin(4096L, "SystemUI.rememberViewModel", str2, iNextInt);
            try {
                if (DebugSysProps.coroutineTracingEnabled && (traceStorage = (TraceStorage) TraceContextElementKt.traceThreadLocal.get()) != null) {
                    traceStorage.beginCoroutineTrace(str2);
                }
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = "SystemUI.rememberViewModel";
                this.L$4 = null;
                this.L$5 = null;
                this.L$6 = null;
                this.L$7 = null;
                this.L$8 = null;
                this.I$0 = 0;
                this.J$0 = 4096L;
                this.I$1 = 0;
                this.I$2 = iNextInt;
                this.I$3 = 0;
                this.I$4 = 0;
                this.I$5 = 0;
                this.I$6 = 0;
                this.label = 1;
                ((Activatable) obj2).activate(this);
                return coroutineSingletons;
            } catch (Throwable th) {
                th = th;
                i = iNextInt;
                j = 4096;
                str = "SystemUI.rememberViewModel";
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$2;
            j = this.J$0;
            str = (String) this.L$3;
            try {
                ResultKt.throwOnFailure(obj);
                throw new KotlinNothingValueException();
            } catch (Throwable th2) {
                th = th2;
            }
        }
        try {
            if (DebugSysProps.coroutineTracingEnabled && (traceStorage2 = (TraceStorage) TraceContextElementKt.traceThreadLocal.get()) != null) {
                traceStorage2.endCoroutineTrace();
            }
            throw th;
        } catch (Throwable th3) {
            Trace.asyncTraceForTrackEnd(j, str, i);
            throw th3;
        }
    }
}
