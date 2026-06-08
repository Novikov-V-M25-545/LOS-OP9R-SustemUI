package com.android.systemui.volume.dialog.sliders.domain.interactor;

import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor;
import com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel;
import com.android.systemui.volume.dialog.sliders.data.repository.VolumeDialogSliderTouchEventsRepository;
import com.android.systemui.volume.dialog.sliders.shared.model.SliderInputEvent;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogSliderInputEventsInteractor {
    public final ChannelLimitedFlowMerge event;
    public final VolumeDialogSliderTouchEventsRepository repository;
    public final VolumeDialogVisibilityInteractor visibilityInteractor;

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInputEventsInteractor$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumeDialogSliderInputEventsInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((SliderInputEvent) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VolumeDialogSliderInputEventsInteractor.this.visibilityInteractor.resetDismissTimeout();
            return Unit.INSTANCE;
        }
    }

    public VolumeDialogSliderInputEventsInteractor(CoroutineScope coroutineScope, VolumeDialogCallbacksInteractor volumeDialogCallbacksInteractor, VolumeDialogVisibilityInteractor volumeDialogVisibilityInteractor, VolumeDialogSliderTouchEventsRepository volumeDialogSliderTouchEventsRepository) {
        this.visibilityInteractor = volumeDialogVisibilityInteractor;
        this.repository = volumeDialogSliderTouchEventsRepository;
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 = volumeDialogSliderTouchEventsRepository.sliderTouchEvent;
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1FilterIsInstance = FlowKt.filterIsInstance(volumeDialogCallbacksInteractor.event, Reflection.getOrCreateKotlinClass(VolumeDialogEventModel.VolumeChangedFromKey.class));
        VolumeDialogSliderInputEventsInteractor$special$$inlined$map$1 volumeDialogSliderInputEventsInteractor$special$$inlined$map$1 = new VolumeDialogSliderInputEventsInteractor$special$$inlined$map$1();
        volumeDialogSliderInputEventsInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1FilterIsInstance;
        VarHandle.storeStoreFence();
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1, volumeDialogSliderInputEventsInteractor$special$$inlined$map$1);
        this.event = channelLimitedFlowMergeMerge;
        FlowKt.launchIn(FlowKt.onEach(channelLimitedFlowMergeMerge, new AnonymousClass1(null)), coroutineScope);
    }
}
