package com.android.systemui.keyguard.domain.interactor;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowManagerLockscreenVisibilityInteractor$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ WindowManagerLockscreenVisibilityInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowManagerLockscreenVisibilityInteractor$special$$inlined$flatMapLatest$2(WindowManagerLockscreenVisibilityInteractor windowManagerLockscreenVisibilityInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = windowManagerLockscreenVisibilityInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        WindowManagerLockscreenVisibilityInteractor$special$$inlined$flatMapLatest$2 windowManagerLockscreenVisibilityInteractor$special$$inlined$flatMapLatest$2 = new WindowManagerLockscreenVisibilityInteractor$special$$inlined$flatMapLatest$2(this.this$0, (Continuation) obj3);
        windowManagerLockscreenVisibilityInteractor$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        windowManagerLockscreenVisibilityInteractor$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return windowManagerLockscreenVisibilityInteractor$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                WindowManagerLockscreenVisibilityInteractor windowManagerLockscreenVisibilityInteractor = this.this$0;
                flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(windowManagerLockscreenVisibilityInteractor.transitionSpecificSurfaceBehindVisibility, windowManagerLockscreenVisibilityInteractor.defaultSurfaceBehindVisibility, new WindowManagerLockscreenVisibilityInteractor$surfaceBehindVisibility$2$1(3, null));
            } else {
                flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = this.this$0.defaultSurfaceBehindVisibility;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, this) == coroutineSingletons) {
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
