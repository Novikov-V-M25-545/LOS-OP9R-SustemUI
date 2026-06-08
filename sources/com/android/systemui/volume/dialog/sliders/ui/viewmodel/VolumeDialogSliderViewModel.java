package com.android.systemui.volume.dialog.sliders.ui.viewmodel;

import android.content.Context;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.volume.Events;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor;
import com.android.systemui.volume.dialog.shared.VolumeDialogLogger;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel;
import com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInputEventsInteractor;
import com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor;
import com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogSliderViewModel {
    public final Context context;
    public final VolumeDialogSliderInputEventsInteractor inputEventsInteractor;
    public final VolumeDialogSliderInteractor interactor;
    public final VolumeDialogLogger logger;
    public final FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 model;
    public final VolumeDialogSliderType sliderType;
    public final FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 state;
    public final SystemClock systemClock;
    public final UiEventLogger uiEventLogger;
    public final StateFlowImpl userVolumeUpdates;
    public final VolumeDialogVisibilityInteractor visibilityInteractor;
    public final VolumeDialogSliderIconProvider volumeDialogSliderIconProvider;

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = VolumeDialogSliderViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.I$0 = ((Number) obj).intValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object[] objArr;
            int i;
            int i2;
            Object[] objArr2;
            int i3 = this.I$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i4 = this.label;
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                VolumeDialogSliderInteractor volumeDialogSliderInteractor = VolumeDialogSliderViewModel.this.interactor;
                this.I$0 = i3;
                this.label = 1;
                if (volumeDialogSliderInteractor.setStreamVolume(i3, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = this.I$2;
                i = this.I$1;
                objArr = (Object[]) this.L$1;
                objArr2 = (Object[]) this.L$0;
                ResultKt.throwOnFailure(obj);
                objArr[i2] = new Integer(((VolumeDialogStreamModel) obj).stream);
                objArr2[1] = new Integer(i3);
                Events.writeEvent(i, objArr2);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            Object[] objArr3 = new Object[2];
            FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 = VolumeDialogSliderViewModel.this.model;
            this.L$0 = objArr3;
            this.L$1 = objArr3;
            this.I$0 = i3;
            this.I$1 = 9;
            this.I$2 = 0;
            this.label = 2;
            Object objFirst = FlowKt.first(this, flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1);
            if (objFirst != coroutineSingletons) {
                objArr = objArr3;
                i = 9;
                i2 = 0;
                obj = objFirst;
                objArr2 = objArr;
                objArr[i2] = new Integer(((VolumeDialogStreamModel) obj).stream);
                objArr2[1] = new Integer(i3);
                Events.writeEvent(i, objArr2);
                return Unit.INSTANCE;
            }
            return coroutineSingletons;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class VolumeUpdate {
        public long timestampMillis;
        public float volume;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VolumeUpdate)) {
                return false;
            }
            VolumeUpdate volumeUpdate = (VolumeUpdate) obj;
            return Float.compare(this.volume, volumeUpdate.volume) == 0 && this.timestampMillis == volumeUpdate.timestampMillis;
        }

        public final int hashCode() {
            return Long.hashCode(this.timestampMillis) + (Float.hashCode(this.volume) * 31);
        }

        public final String toString() {
            return "VolumeUpdate(volume=" + this.volume + ", timestampMillis=" + this.timestampMillis + ")";
        }
    }

    public VolumeDialogSliderViewModel(Context context, VolumeDialogSliderType volumeDialogSliderType, VolumeDialogSliderInteractor volumeDialogSliderInteractor, VolumeDialogVisibilityInteractor volumeDialogVisibilityInteractor, CoroutineScope coroutineScope, VolumeDialogSliderIconProvider volumeDialogSliderIconProvider, VolumeDialogSliderInputEventsInteractor volumeDialogSliderInputEventsInteractor, SystemClock systemClock, VolumeDialogLogger volumeDialogLogger, UiEventLogger uiEventLogger) {
        this.context = context;
        this.sliderType = volumeDialogSliderType;
        this.interactor = volumeDialogSliderInteractor;
        this.visibilityInteractor = volumeDialogVisibilityInteractor;
        this.volumeDialogSliderIconProvider = volumeDialogSliderIconProvider;
        this.inputEventsInteractor = volumeDialogSliderInputEventsInteractor;
        this.systemClock = systemClock;
        this.logger = volumeDialogLogger;
        this.uiEventLogger = uiEventLogger;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.userVolumeUpdates = stateFlowImplMutableStateFlow;
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 = volumeDialogSliderInteractor.slider;
        this.model = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
        this.state = FlowKt.filterNotNull(FlowKt.stateIn(FlowKt.combine(volumeDialogSliderInteractor.isDisabledByZenMode, flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1, FlowKt.transformLatest(flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1, new VolumeDialogSliderViewModel$special$$inlined$flatMapLatest$1(this, null)), stateFlowImplMutableStateFlow, new VolumeDialogSliderViewModel$state$2(this, null)), coroutineScope, SharingStarted.Companion.Eagerly, null));
        VolumeDialogSliderViewModel$special$$inlined$mapNotNull$1 volumeDialogSliderViewModel$special$$inlined$mapNotNull$1 = new VolumeDialogSliderViewModel$special$$inlined$mapNotNull$1();
        volumeDialogSliderViewModel$special$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = stateFlowImplMutableStateFlow;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(volumeDialogSliderViewModel$special$$inlined$mapNotNull$1), new AnonymousClass2(null)), coroutineScope);
    }
}
