package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SharedNotificationContainerViewModel$hasActiveMedia$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SharedNotificationContainerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedNotificationContainerViewModel$hasActiveMedia$1(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = sharedNotificationContainerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SharedNotificationContainerViewModel$hasActiveMedia$1 sharedNotificationContainerViewModel$hasActiveMedia$1 = new SharedNotificationContainerViewModel$hasActiveMedia$1(this.this$0, continuation);
        sharedNotificationContainerViewModel$hasActiveMedia$1.L$0 = obj;
        return sharedNotificationContainerViewModel$hasActiveMedia$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SharedNotificationContainerViewModel$hasActiveMedia$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SharedNotificationContainerViewModel sharedNotificationContainerViewModel = this.this$0;
            SharedNotificationContainerViewModel$hasActiveMedia$1$listener$1 sharedNotificationContainerViewModel$hasActiveMedia$1$listener$1 = new SharedNotificationContainerViewModel$hasActiveMedia$1$listener$1();
            sharedNotificationContainerViewModel$hasActiveMedia$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            sharedNotificationContainerViewModel$hasActiveMedia$1$listener$1.this$0 = sharedNotificationContainerViewModel;
            VarHandle.storeStoreFence();
            sharedNotificationContainerViewModel.mediaDataManager.addListener(sharedNotificationContainerViewModel$hasActiveMedia$1$listener$1);
            ProducerCoroutine producerCoroutine = (ProducerCoroutine) producerScope;
            producerCoroutine.mo2676trySendJP2dKIU(Boolean.valueOf(this.this$0.mediaDataManager.hasActiveMedia()));
            SharedNotificationContainerViewModel sharedNotificationContainerViewModel2 = this.this$0;
            SharedNotificationContainerViewModel$$ExternalSyntheticLambda0 sharedNotificationContainerViewModel$$ExternalSyntheticLambda0 = new SharedNotificationContainerViewModel$$ExternalSyntheticLambda0(i2);
            sharedNotificationContainerViewModel$$ExternalSyntheticLambda0.f$0 = sharedNotificationContainerViewModel2;
            sharedNotificationContainerViewModel$$ExternalSyntheticLambda0.f$1 = sharedNotificationContainerViewModel$hasActiveMedia$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerCoroutine, sharedNotificationContainerViewModel$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
