package com.android.systemui.communal.ui.viewmodel;

import com.android.app.tracing.coroutines.DebugSysProps;
import com.android.app.tracing.coroutines.TraceContextElementKt;
import com.android.app.tracing.coroutines.TraceStorage;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.ChannelAsFlow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalAppWidgetViewModel$onActivated$$inlined$coroutineScopeTraced$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $traceName$inlined;
    int I$0;
    int I$1;
    int I$2;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ CommunalAppWidgetViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalAppWidgetViewModel$onActivated$$inlined$coroutineScopeTraced$1(Continuation continuation, String str, CommunalAppWidgetViewModel communalAppWidgetViewModel) {
        super(2, continuation);
        this.$traceName$inlined = str;
        this.this$0 = communalAppWidgetViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CommunalAppWidgetViewModel$onActivated$$inlined$coroutineScopeTraced$1 communalAppWidgetViewModel$onActivated$$inlined$coroutineScopeTraced$1 = new CommunalAppWidgetViewModel$onActivated$$inlined$coroutineScopeTraced$1(continuation, this.$traceName$inlined, this.this$0);
        communalAppWidgetViewModel$onActivated$$inlined$coroutineScopeTraced$1.L$0 = obj;
        return communalAppWidgetViewModel$onActivated$$inlined$coroutineScopeTraced$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommunalAppWidgetViewModel$onActivated$$inlined$coroutineScopeTraced$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TraceStorage traceStorage;
        TraceStorage traceStorage2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (DebugSysProps.coroutineTracingEnabled && (traceStorage2 = (TraceStorage) TraceContextElementKt.traceThreadLocal.get()) != null) {
                    traceStorage2.beginCoroutineTrace(this.$traceName$inlined);
                }
                ChannelAsFlow channelAsFlowReceiveAsFlow = FlowKt.receiveAsFlow(this.this$0.requests);
                CommunalAppWidgetViewModel communalAppWidgetViewModel = this.this$0;
                CommunalAppWidgetViewModel$onActivated$2$1 communalAppWidgetViewModel$onActivated$2$1 = new CommunalAppWidgetViewModel$onActivated$2$1();
                communalAppWidgetViewModel$onActivated$2$1.this$0 = communalAppWidgetViewModel;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.label = 1;
                if (channelAsFlowReceiveAsFlow.collect(communalAppWidgetViewModel$onActivated$2$1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        } finally {
            if (DebugSysProps.coroutineTracingEnabled && (traceStorage = (TraceStorage) TraceContextElementKt.traceThreadLocal.get()) != null) {
                traceStorage.endCoroutineTrace();
            }
        }
    }
}
