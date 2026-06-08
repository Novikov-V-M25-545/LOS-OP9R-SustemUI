package com.android.app.tracing.coroutines;

import android.os.Trace;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DeferredCoroutine;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CoroutineTracingKt {

    /* JADX INFO: renamed from: com.android.app.tracing.coroutines.CoroutineTracingKt$launchInTraced$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Flow $this_launchInTraced;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Continuation continuation, Flow flow) {
            super(2, continuation);
            this.$this_launchInTraced = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(continuation, this.$this_launchInTraced);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = this.$this_launchInTraced;
                this.label = 1;
                if (FlowKt.collect(this, flow) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static DeferredCoroutine asyncTraced$default(CoroutineScope coroutineScope, String str, CoroutineContext coroutineContext, Function2 function2, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        if (DebugSysProps.coroutineTracingEnabled) {
            if (str == null) {
                str = StringsKt.substringAfterLast$default$1(function2.getClass().getName());
            }
            coroutineContext = CoroutineContext.DefaultImpls.plus(new CoroutineTraceName(str), coroutineContext);
        }
        return BuildersKt.async(coroutineScope, coroutineContext, coroutineStart, function2);
    }

    public static final void launchInTraced(Flow flow, String str, CoroutineScope coroutineScope) {
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(null, flow);
        CoroutineContext coroutineContextPlus = EmptyCoroutineContext.INSTANCE;
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        if (DebugSysProps.coroutineTracingEnabled) {
            coroutineContextPlus = CoroutineContext.DefaultImpls.plus(new CoroutineTraceName(str), coroutineContextPlus);
        }
        BuildersKt.launch(coroutineScope, coroutineContextPlus, coroutineStart, anonymousClass3);
    }

    public static Job launchTraced$default(CoroutineScope coroutineScope, String str, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 4) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        if (DebugSysProps.coroutineTracingEnabled) {
            if (str == null) {
                str = StringsKt.substringAfterLast$default$1(function2.getClass().getName());
            }
            coroutineContext = CoroutineContext.DefaultImpls.plus(new CoroutineTraceName(str), coroutineContext);
        }
        return BuildersKt.launch(coroutineScope, coroutineContext, coroutineStart, function2);
    }

    public static final Object runBlockingTraced(String str, CoroutineContext coroutineContext, Function2 function2) {
        if (!Trace.isTagEnabled(4096L)) {
            str = null;
        }
        boolean z = str != null;
        if (z) {
            str.getClass();
            Trace.traceBegin(4096L, str);
        }
        try {
            return BuildersKt.runBlocking(coroutineContext, function2);
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public static Object runBlockingTraced$default(CoroutineContext coroutineContext, Function2 function2, int i) {
        if ((i & 2) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        Trace.isTagEnabled(4096L);
        return BuildersKt.runBlocking(coroutineContext, function2);
    }
}
