package com.android.systemui.volume.dialog.sliders.ui.viewmodel;

import com.android.settingslib.volume.data.repository.AudioRepositoryImpl;
import com.android.settingslib.volume.shared.model.AudioStream;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel;
import com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogSliderViewModel$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ VolumeDialogSliderViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogSliderViewModel$special$$inlined$flatMapLatest$1(VolumeDialogSliderViewModel volumeDialogSliderViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = volumeDialogSliderViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        VolumeDialogSliderViewModel$special$$inlined$flatMapLatest$1 volumeDialogSliderViewModel$special$$inlined$flatMapLatest$1 = new VolumeDialogSliderViewModel$special$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        volumeDialogSliderViewModel$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        volumeDialogSliderViewModel$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return volumeDialogSliderViewModel$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flow;
        Flow flowFlowOf;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) obj2;
            boolean z = volumeDialogStreamModel.muteSupported && volumeDialogStreamModel.muted;
            VolumeDialogSliderViewModel volumeDialogSliderViewModel = this.this$0;
            VolumeDialogSliderType volumeDialogSliderType = volumeDialogSliderViewModel.sliderType;
            VolumeDialogSliderIconProvider volumeDialogSliderIconProvider = volumeDialogSliderViewModel.volumeDialogSliderIconProvider;
            if (volumeDialogSliderType instanceof VolumeDialogSliderType.Stream) {
                int i2 = ((VolumeDialogSliderType.Stream) volumeDialogSliderType).audioStream;
                int i3 = volumeDialogStreamModel.level;
                int i4 = volumeDialogStreamModel.levelMin;
                int i5 = volumeDialogStreamModel.levelMax;
                boolean z2 = volumeDialogStreamModel.routedToBluetooth;
                ZenModeInteractor zenModeInteractor = volumeDialogSliderIconProvider.zenModeInteractor;
                if (AudioStream.supportedStreamTypes.contains(Integer.valueOf(i2))) {
                    AudioStream.m920constructorimpl(i2);
                    flowFlowOf = zenModeInteractor.zenModeByStreamPredicates.containsKey(Integer.valueOf(i2)) ? zenModeInteractor.m2597activeModesBlockingStreamtLTdkI8(i2) : FlowKt.flowOf(null);
                } else {
                    flowFlowOf = FlowKt.flowOf(null);
                }
                flow = FlowKt.flowCombine(flowFlowOf, (i2 == 2 || i2 == 5) ? ((AudioRepositoryImpl) volumeDialogSliderIconProvider.audioVolumeInteractor.audioRepository).ringerMode : FlowKt.flowOf(null), new VolumeDialogSliderIconProvider$getStreamIcon$1(volumeDialogSliderIconProvider, i2, i3, i4, i5, z, z2, null));
            } else if (volumeDialogSliderType instanceof VolumeDialogSliderType.RemoteMediaStream) {
                flow = FlowKt.flow(new VolumeDialogSliderIconProvider$getCastIcon$1(z, volumeDialogSliderIconProvider, null));
            } else {
                if (!(volumeDialogSliderType instanceof VolumeDialogSliderType.AudioSharingStream)) {
                    throw new NoWhenBranchMatchedException();
                }
                flow = FlowKt.flow(new VolumeDialogSliderIconProvider$getAudioSharingIcon$1(z, volumeDialogSliderIconProvider, null));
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
