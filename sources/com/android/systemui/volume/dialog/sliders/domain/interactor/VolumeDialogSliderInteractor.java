package com.android.systemui.volume.dialog.sliders.domain.interactor;

import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogSliderInteractor {
    public CoroutineContext backgroundContext;
    public Flow isDisabledByZenMode;
    public FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 slider;
    public VolumeDialogSliderType sliderType;
    public VolumeDialogController volumeDialogController;

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSliderInteractor$setStreamVolume$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $userLevel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Continuation continuation) {
            super(2, continuation);
            this.$userLevel = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumeDialogSliderInteractor.this.new AnonymousClass2(this.$userLevel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VolumeDialogSliderInteractor volumeDialogSliderInteractor = VolumeDialogSliderInteractor.this;
            VolumeDialogController volumeDialogController = volumeDialogSliderInteractor.volumeDialogController;
            VolumeDialogSliderType volumeDialogSliderType = volumeDialogSliderInteractor.sliderType;
            volumeDialogController.setStreamVolume(volumeDialogSliderType.getAudioStream(), this.$userLevel, true);
            volumeDialogController.setActiveStream(volumeDialogSliderType.getAudioStream(), true);
            return Unit.INSTANCE;
        }
    }

    public final Object setStreamVolume(int i, Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundContext, new AnonymousClass2(i, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }
}
