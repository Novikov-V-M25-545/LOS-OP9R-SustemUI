package com.android.systemui.volume.dialog.domain.interactor;

import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.volume.dialog.data.repository.VolumeDialogStateRepository;
import com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogCsdWarningModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogSafetyWarningModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogStateInteractor {
    public final VolumeDialogController volumeDialogController;
    public final ReadonlyStateFlow volumeDialogState;
    public final VolumeDialogStateRepository volumeDialogStateRepository;

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogStateInteractor$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = VolumeDialogStateInteractor.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((VolumeDialogEventModel) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object value2;
            VolumeDialogEventModel volumeDialogEventModel = (VolumeDialogEventModel) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (volumeDialogEventModel instanceof VolumeDialogEventModel.StateChanged) {
                VolumeDialogStateInteractor volumeDialogStateInteractor = VolumeDialogStateInteractor.this;
                VolumeDialogStateRepository volumeDialogStateRepository = volumeDialogStateInteractor.volumeDialogStateRepository;
                VolumeDialogStateInteractor$1$$ExternalSyntheticLambda0 volumeDialogStateInteractor$1$$ExternalSyntheticLambda0 = new VolumeDialogStateInteractor$1$$ExternalSyntheticLambda0();
                volumeDialogStateInteractor$1$$ExternalSyntheticLambda0.f$0 = volumeDialogStateInteractor;
                volumeDialogStateInteractor$1$$ExternalSyntheticLambda0.f$1 = volumeDialogEventModel;
                VarHandle.storeStoreFence();
                StateFlowImpl stateFlowImpl = volumeDialogStateRepository.mutableState;
                do {
                    value2 = stateFlowImpl.getValue();
                } while (!stateFlowImpl.compareAndSet(value2, volumeDialogStateInteractor$1$$ExternalSyntheticLambda0.invoke(value2)));
            } else if (volumeDialogEventModel instanceof VolumeDialogEventModel.AccessibilityModeChanged) {
                StateFlowImpl stateFlowImpl2 = VolumeDialogStateInteractor.this.volumeDialogStateRepository.mutableState;
                do {
                    value = stateFlowImpl2.getValue();
                } while (!stateFlowImpl2.compareAndSet(value, VolumeDialogStateModel.copy$default((VolumeDialogStateModel) value, ((VolumeDialogEventModel.AccessibilityModeChanged) volumeDialogEventModel).showA11yStream, null, null, false, null, 0, 0, 0, null, null, 0, false, false, false, false, 32766)));
            } else if (volumeDialogEventModel instanceof VolumeDialogEventModel.ShowSafetyWarning) {
                VolumeDialogStateInteractor volumeDialogStateInteractor2 = VolumeDialogStateInteractor.this;
                int i = ((VolumeDialogEventModel.ShowSafetyWarning) volumeDialogEventModel).flags;
                VolumeDialogSafetyWarningModel.Visible visible = new VolumeDialogSafetyWarningModel.Visible();
                visible.flags = i;
                VarHandle.storeStoreFence();
                volumeDialogStateInteractor2.setSafetyWarning(visible);
            } else if (volumeDialogEventModel instanceof VolumeDialogEventModel.ShowCsdWarning) {
                VolumeDialogStateInteractor volumeDialogStateInteractor3 = VolumeDialogStateInteractor.this;
                VolumeDialogEventModel.ShowCsdWarning showCsdWarning = (VolumeDialogEventModel.ShowCsdWarning) volumeDialogEventModel;
                int i2 = showCsdWarning.csdWarning;
                int i3 = Duration.$r8$clinit;
                long duration = DurationKt.toDuration(showCsdWarning.durationMs, DurationUnit.MILLISECONDS);
                VolumeDialogCsdWarningModel.Visible visible2 = new VolumeDialogCsdWarningModel.Visible();
                visible2.warning = i2;
                visible2.duration = duration;
                VarHandle.storeStoreFence();
                volumeDialogStateInteractor3.setCsdWarning(visible2);
            } else if (volumeDialogEventModel instanceof VolumeDialogEventModel.SubscribedToEvents) {
                VolumeDialogStateInteractor.this.volumeDialogController.getState();
            }
            return Unit.INSTANCE;
        }
    }

    public VolumeDialogStateInteractor(VolumeDialogCallbacksInteractor volumeDialogCallbacksInteractor, VolumeDialogController volumeDialogController, VolumeDialogStateRepository volumeDialogStateRepository, CoroutineScope coroutineScope) {
        this.volumeDialogController = volumeDialogController;
        this.volumeDialogStateRepository = volumeDialogStateRepository;
        FlowKt.launchIn(FlowKt.onEach(volumeDialogCallbacksInteractor.event, new AnonymousClass1(null)), coroutineScope);
        this.volumeDialogState = volumeDialogStateRepository.state;
    }

    public final void setCsdWarning(VolumeDialogCsdWarningModel volumeDialogCsdWarningModel) {
        Object value;
        StateFlowImpl stateFlowImpl = this.volumeDialogStateRepository.mutableState;
        do {
            value = stateFlowImpl.getValue();
        } while (!stateFlowImpl.compareAndSet(value, VolumeDialogStateModel.copy$default((VolumeDialogStateModel) value, false, null, volumeDialogCsdWarningModel, false, null, 0, 0, 0, null, null, 0, false, false, false, false, 32763)));
    }

    public final void setSafetyWarning(VolumeDialogSafetyWarningModel volumeDialogSafetyWarningModel) {
        Object value;
        StateFlowImpl stateFlowImpl = this.volumeDialogStateRepository.mutableState;
        do {
            value = stateFlowImpl.getValue();
        } while (!stateFlowImpl.compareAndSet(value, VolumeDialogStateModel.copy$default((VolumeDialogStateModel) value, false, volumeDialogSafetyWarningModel, null, false, null, 0, 0, 0, null, null, 0, false, false, false, false, 32765)));
    }
}
