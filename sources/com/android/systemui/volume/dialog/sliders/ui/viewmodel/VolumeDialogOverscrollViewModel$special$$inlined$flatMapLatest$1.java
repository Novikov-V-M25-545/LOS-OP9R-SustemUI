package com.android.systemui.volume.dialog.sliders.ui.viewmodel;

import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogOverscrollViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogOverscrollViewModel$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ VolumeDialogOverscrollViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogOverscrollViewModel$special$$inlined$flatMapLatest$1(Continuation continuation, VolumeDialogOverscrollViewModel volumeDialogOverscrollViewModel) {
        super(3, continuation);
        this.this$0 = volumeDialogOverscrollViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        VolumeDialogOverscrollViewModel$special$$inlined$flatMapLatest$1 volumeDialogOverscrollViewModel$special$$inlined$flatMapLatest$1 = new VolumeDialogOverscrollViewModel$special$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0);
        volumeDialogOverscrollViewModel$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        volumeDialogOverscrollViewModel$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return volumeDialogOverscrollViewModel$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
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
            float fFloatValue = ((Number) obj2).floatValue();
            if (fFloatValue == 0.0f) {
                flow = FlowKt.flowOf(new VolumeDialogOverscrollViewModel.OverscrollEventModel.Animate());
            } else {
                VolumeDialogOverscrollViewModel volumeDialogOverscrollViewModel = this.this$0;
                volumeDialogOverscrollViewModel.getClass();
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ChannelLimitedFlowMerge channelLimitedFlowMerge = volumeDialogOverscrollViewModel.inputEventsInteractor.event;
                VolumeDialogOverscrollViewModel$overscrollEvents$$inlined$mapNotNull$1 volumeDialogOverscrollViewModel$overscrollEvents$$inlined$mapNotNull$1 = new VolumeDialogOverscrollViewModel$overscrollEvents$$inlined$mapNotNull$1();
                volumeDialogOverscrollViewModel$overscrollEvents$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = channelLimitedFlowMerge;
                VarHandle.storeStoreFence();
                flow = FlowKt.flow(new VolumeDialogOverscrollViewModel$overscrollEvents$$inlined$transform$1(volumeDialogOverscrollViewModel$overscrollEvents$$inlined$mapNotNull$1, null, ref$ObjectRef, volumeDialogOverscrollViewModel, fFloatValue));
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
