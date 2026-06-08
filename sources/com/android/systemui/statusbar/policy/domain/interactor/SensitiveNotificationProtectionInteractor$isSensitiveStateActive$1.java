package com.android.systemui.statusbar.policy.domain.interactor;

import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl;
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
final class SensitiveNotificationProtectionInteractor$isSensitiveStateActive$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SensitiveNotificationProtectionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SensitiveNotificationProtectionInteractor$isSensitiveStateActive$1(SensitiveNotificationProtectionInteractor sensitiveNotificationProtectionInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = sensitiveNotificationProtectionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SensitiveNotificationProtectionInteractor$isSensitiveStateActive$1 sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1 = new SensitiveNotificationProtectionInteractor$isSensitiveStateActive$1(this.this$0, continuation);
        sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1.L$0 = obj;
        return sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SensitiveNotificationProtectionInteractor$isSensitiveStateActive$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SensitiveNotificationProtectionInteractor sensitiveNotificationProtectionInteractor = this.this$0;
            SensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$listener$1 sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$listener$1 = new SensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$listener$1();
            sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$listener$1.this$0 = sensitiveNotificationProtectionInteractor;
            VarHandle.storeStoreFence();
            ((SensitiveNotificationProtectionControllerImpl) sensitiveNotificationProtectionInteractor.controller).mListeners.addIfAbsent(sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$listener$1);
            ProducerCoroutine producerCoroutine = (ProducerCoroutine) producerScope;
            producerCoroutine.mo2676trySendJP2dKIU(Boolean.valueOf(((SensitiveNotificationProtectionControllerImpl) this.this$0.controller).isSensitiveStateActive()));
            SensitiveNotificationProtectionInteractor sensitiveNotificationProtectionInteractor2 = this.this$0;
            SensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$$ExternalSyntheticLambda0 sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$$ExternalSyntheticLambda0 = new SensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$$ExternalSyntheticLambda0();
            sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$$ExternalSyntheticLambda0.f$0 = sensitiveNotificationProtectionInteractor2;
            sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$$ExternalSyntheticLambda0.f$1 = sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerCoroutine, sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
