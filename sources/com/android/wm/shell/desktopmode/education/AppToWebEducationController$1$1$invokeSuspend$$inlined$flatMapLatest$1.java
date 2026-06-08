package com.android.wm.shell.desktopmode.education;

import android.os.SystemProperties;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppToWebEducationController$1$1$invokeSuspend$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AppToWebEducationController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppToWebEducationController$1$1$invokeSuspend$$inlined$flatMapLatest$1(AppToWebEducationController appToWebEducationController, Continuation continuation) {
        super(3, continuation);
        this.this$0 = appToWebEducationController;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AppToWebEducationController$1$1$invokeSuspend$$inlined$flatMapLatest$1 appToWebEducationController$1$1$invokeSuspend$$inlined$flatMapLatest$1 = new AppToWebEducationController$1$1$invokeSuspend$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        appToWebEducationController$1$1$invokeSuspend$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        appToWebEducationController$1$1$invokeSuspend$$inlined$flatMapLatest$1.L$1 = obj2;
        return appToWebEducationController$1$1$invokeSuspend$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flow;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                flow = EmptyFlow.INSTANCE;
            } else {
                Flow flowDebounce = FlowKt.debounce(this.this$0.windowDecorCaptionRepository.captionStateFlow, SystemProperties.getLong("persist.windowing_app_handle_education_delay", 3000L));
                AppToWebEducationController appToWebEducationController = this.this$0;
                AppToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1 appToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1 = new AppToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1(0);
                appToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1.$this_unsafeTransform$inlined = flowDebounce;
                appToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1.this$0 = appToWebEducationController;
                VarHandle.storeStoreFence();
                flow = appToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flow, this) == coroutineSingletons) {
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
