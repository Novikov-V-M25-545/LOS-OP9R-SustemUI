package com.android.systemui.accessibility.data.repository;

import android.hardware.display.NightDisplayListener;
import android.os.UserHandle;
import com.android.systemui.dagger.NightDisplayListenerModule$Builder;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class NightDisplayRepository$colorDisplayManagerChangeEventFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ UserHandle $user;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ NightDisplayRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NightDisplayRepository$colorDisplayManagerChangeEventFlow$1(NightDisplayRepository nightDisplayRepository, UserHandle userHandle, Continuation continuation) {
        super(2, continuation);
        this.this$0 = nightDisplayRepository;
        this.$user = userHandle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NightDisplayRepository$colorDisplayManagerChangeEventFlow$1 nightDisplayRepository$colorDisplayManagerChangeEventFlow$1 = new NightDisplayRepository$colorDisplayManagerChangeEventFlow$1(this.this$0, this.$user, continuation);
        nightDisplayRepository$colorDisplayManagerChangeEventFlow$1.L$0 = obj;
        return nightDisplayRepository$colorDisplayManagerChangeEventFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NightDisplayRepository$colorDisplayManagerChangeEventFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            NightDisplayListenerModule$Builder nightDisplayListenerModule$Builder = this.this$0.nightDisplayListenerBuilder;
            nightDisplayListenerModule$Builder.mUserId = this.$user.getIdentifier();
            NightDisplayListener nightDisplayListener = new NightDisplayListener(nightDisplayListenerModule$Builder.mContext, nightDisplayListenerModule$Builder.mUserId, nightDisplayListenerModule$Builder.mBgHandler);
            NightDisplayRepository$colorDisplayManagerChangeEventFlow$1$nightDisplayCallback$1 nightDisplayRepository$colorDisplayManagerChangeEventFlow$1$nightDisplayCallback$1 = new NightDisplayRepository$colorDisplayManagerChangeEventFlow$1$nightDisplayCallback$1();
            nightDisplayRepository$colorDisplayManagerChangeEventFlow$1$nightDisplayCallback$1.$$this$callbackFlow = producerScope;
            VarHandle.storeStoreFence();
            nightDisplayListener.setCallback(nightDisplayRepository$colorDisplayManagerChangeEventFlow$1$nightDisplayCallback$1);
            NightDisplayRepository$colorDisplayManagerChangeEventFlow$1$$ExternalSyntheticLambda0 nightDisplayRepository$colorDisplayManagerChangeEventFlow$1$$ExternalSyntheticLambda0 = new NightDisplayRepository$colorDisplayManagerChangeEventFlow$1$$ExternalSyntheticLambda0();
            nightDisplayRepository$colorDisplayManagerChangeEventFlow$1$$ExternalSyntheticLambda0.f$0 = nightDisplayListener;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, nightDisplayRepository$colorDisplayManagerChangeEventFlow$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
