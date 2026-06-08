package com.android.systemui.volume;

import android.media.IVolumeController;
import com.android.settingslib.volume.data.model.VolumeControllerEvent;
import com.android.settingslib.volume.data.repository.AudioRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlySharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class VolumeControllerAdapter$collectToController$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ IVolumeController $controller;
    int label;
    final /* synthetic */ VolumeControllerAdapter this$0;

    /* JADX INFO: renamed from: com.android.systemui.volume.VolumeControllerAdapter$collectToController$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ IVolumeController $controller;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            VolumeControllerEvent volumeControllerEvent = (VolumeControllerEvent) obj;
            if (volumeControllerEvent instanceof VolumeControllerEvent.VolumeChanged) {
                VolumeControllerEvent.VolumeChanged volumeChanged = (VolumeControllerEvent.VolumeChanged) volumeControllerEvent;
                this.$controller.volumeChanged(volumeChanged.streamType, volumeChanged.flags);
            } else if (Intrinsics.areEqual(volumeControllerEvent, VolumeControllerEvent.Dismiss.INSTANCE)) {
                this.$controller.dismiss();
            } else if (volumeControllerEvent instanceof VolumeControllerEvent.DisplayCsdWarning) {
                VolumeControllerEvent.DisplayCsdWarning displayCsdWarning = (VolumeControllerEvent.DisplayCsdWarning) volumeControllerEvent;
                this.$controller.displayCsdWarning(displayCsdWarning.csdWarning, displayCsdWarning.displayDurationMs);
            } else if (volumeControllerEvent instanceof VolumeControllerEvent.DisplaySafeVolumeWarning) {
                this.$controller.displaySafeVolumeWarning(((VolumeControllerEvent.DisplaySafeVolumeWarning) volumeControllerEvent).flags);
            } else if (volumeControllerEvent instanceof VolumeControllerEvent.MasterMuteChanged) {
                this.$controller.masterMuteChanged(((VolumeControllerEvent.MasterMuteChanged) volumeControllerEvent).flags);
            } else if (volumeControllerEvent instanceof VolumeControllerEvent.SetA11yMode) {
                this.$controller.setA11yMode(((VolumeControllerEvent.SetA11yMode) volumeControllerEvent).mode);
            } else {
                if (!(volumeControllerEvent instanceof VolumeControllerEvent.SetLayoutDirection)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.$controller.setLayoutDirection(((VolumeControllerEvent.SetLayoutDirection) volumeControllerEvent).layoutDirection);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeControllerAdapter$collectToController$1(VolumeControllerAdapter volumeControllerAdapter, IVolumeController iVolumeController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = volumeControllerAdapter;
        this.$controller = iVolumeController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VolumeControllerAdapter$collectToController$1(this.this$0, this.$controller, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VolumeControllerAdapter$collectToController$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ReadonlySharedFlow readonlySharedFlow = ((AudioRepositoryImpl) this.this$0.audioRepository).volumeControllerEvents;
            IVolumeController iVolumeController = this.$controller;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$controller = iVolumeController;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (readonlySharedFlow.$$delegate_0.collect(anonymousClass1, this) == coroutineSingletons) {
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
