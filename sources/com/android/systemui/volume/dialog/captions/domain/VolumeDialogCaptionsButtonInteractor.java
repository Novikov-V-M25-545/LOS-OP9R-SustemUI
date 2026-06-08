package com.android.systemui.volume.dialog.captions.domain;

import com.android.systemui.accessibility.domain.interactor.CaptioningInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogCaptionsButtonInteractor {
    public CaptioningInteractor captioningInteractor;
    public CoroutineScope coroutineScope;
    public ReadonlyStateFlow isEnabled;
    public ReadonlyStateFlow isVisible;

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.captions.domain.VolumeDialogCaptionsButtonInteractor$onButtonClicked$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumeDialogCaptionsButtonInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VolumeDialogCaptionsButtonInteractor volumeDialogCaptionsButtonInteractor = VolumeDialogCaptionsButtonInteractor.this;
                CaptioningInteractor captioningInteractor = volumeDialogCaptionsButtonInteractor.captioningInteractor;
                boolean z = !((Boolean) volumeDialogCaptionsButtonInteractor.isEnabled.$$delegate_0.getValue()).booleanValue();
                this.label = 1;
                Object isSystemAudioCaptioningEnabled = captioningInteractor.repository.setIsSystemAudioCaptioningEnabled(z, this);
                if (isSystemAudioCaptioningEnabled != coroutineSingletons) {
                    isSystemAudioCaptioningEnabled = unit;
                }
                if (isSystemAudioCaptioningEnabled == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return unit;
        }
    }

    public final void onButtonClicked() {
        BuildersKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(null), 3);
    }
}
