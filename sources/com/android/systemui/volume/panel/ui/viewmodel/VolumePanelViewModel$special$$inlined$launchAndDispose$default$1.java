package com.android.systemui.volume.panel.ui.viewmodel;

import com.android.systemui.util.kotlin.DisposableHandleExtKt;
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
public final class VolumePanelViewModel$special$$inlined$launchAndDispose$default$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ VolumePanelViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumePanelViewModel$special$$inlined$launchAndDispose$default$1(VolumePanelViewModel volumePanelViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = volumePanelViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VolumePanelViewModel$special$$inlined$launchAndDispose$default$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VolumePanelViewModel$special$$inlined$launchAndDispose$default$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        VolumePanelViewModel volumePanelViewModel = this.this$0;
        volumePanelViewModel.dumpManager.registerNormalDumpable("VolumePanelViewModel", volumePanelViewModel);
        VolumePanelViewModel volumePanelViewModel2 = this.this$0;
        VolumePanelViewModel$1$1 volumePanelViewModel$1$1 = new VolumePanelViewModel$1$1();
        volumePanelViewModel$1$1.this$0 = volumePanelViewModel2;
        VarHandle.storeStoreFence();
        this.label = 1;
        DisposableHandleExtKt.awaitCancellationThenDispose(volumePanelViewModel$1$1, this);
        return coroutineSingletons;
    }
}
