package com.android.systemui.volume.dialog.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class VolumeDialogCallbacksInteractor$event$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ VolumeDialogCallbacksInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogCallbacksInteractor$event$1(VolumeDialogCallbacksInteractor volumeDialogCallbacksInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = volumeDialogCallbacksInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VolumeDialogCallbacksInteractor$event$1 volumeDialogCallbacksInteractor$event$1 = new VolumeDialogCallbacksInteractor$event$1(this.this$0, continuation);
        volumeDialogCallbacksInteractor$event$1.L$0 = obj;
        return volumeDialogCallbacksInteractor$event$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VolumeDialogCallbacksInteractor$event$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006d, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r4, r6) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.L$0
            kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r6.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L28
            if (r2 == r4) goto L20
            if (r2 != r3) goto L18
            java.lang.Object r6 = r6.L$1
            com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor$VolumeDialogEventModelProducer r6 = (com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor.VolumeDialogEventModelProducer) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L70
        L18:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L20:
            java.lang.Object r2 = r6.L$1
            com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor$VolumeDialogEventModelProducer r2 = (com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor.VolumeDialogEventModelProducer) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L54
        L28:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor$VolumeDialogEventModelProducer r2 = new com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor$VolumeDialogEventModelProducer
            com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor r7 = r6.this$0
            r2.<init>()
            r2.this$0 = r7
            r2.scope = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.plugins.VolumeDialogController r5 = r7.volumeDialogController
            android.os.Handler r7 = r7.bgHandler
            r5.addCallback(r2, r7)
            r6.L$0 = r0
            r6.L$1 = r2
            r6.label = r4
            r7 = r0
            kotlinx.coroutines.channels.ProducerCoroutine r7 = (kotlinx.coroutines.channels.ProducerCoroutine) r7
            kotlinx.coroutines.channels.BufferedChannel r7 = r7._channel
            com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel$SubscribedToEvents r4 = com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel.SubscribedToEvents.INSTANCE
            java.lang.Object r7 = r7.send(r4, r6)
            if (r7 != r1) goto L54
            goto L6f
        L54:
            com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor r7 = r6.this$0
            com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor$event$1$$ExternalSyntheticLambda0 r4 = new com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor$event$1$$ExternalSyntheticLambda0
            r4.<init>()
            r4.f$0 = r7
            r4.f$1 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r7 = 0
            r6.L$0 = r7
            r6.L$1 = r7
            r6.label = r3
            java.lang.Object r6 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r4, r6)
            if (r6 != r1) goto L70
        L6f:
            return r1
        L70:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor$event$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
