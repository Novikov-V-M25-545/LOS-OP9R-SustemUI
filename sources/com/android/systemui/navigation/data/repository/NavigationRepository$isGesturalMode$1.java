package com.android.systemui.navigation.data.repository;

import com.android.systemui.shared.system.QuickStepContract;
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
final class NavigationRepository$isGesturalMode$1 extends SuspendLambda implements Function2 {
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ NavigationRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationRepository$isGesturalMode$1(NavigationRepository navigationRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = navigationRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NavigationRepository$isGesturalMode$1 navigationRepository$isGesturalMode$1 = new NavigationRepository$isGesturalMode$1(this.this$0, continuation);
        navigationRepository$isGesturalMode$1.L$0 = obj;
        return navigationRepository$isGesturalMode$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NavigationRepository$isGesturalMode$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            NavigationRepository$isGesturalMode$1$listener$1 navigationRepository$isGesturalMode$1$listener$1 = new NavigationRepository$isGesturalMode$1$listener$1();
            navigationRepository$isGesturalMode$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            int iAddListener = this.this$0.controller.addListener(navigationRepository$isGesturalMode$1$listener$1);
            ProducerCoroutine producerCoroutine = (ProducerCoroutine) producerScope;
            producerCoroutine.mo2676trySendJP2dKIU(Boolean.valueOf(QuickStepContract.isGesturalMode(iAddListener)));
            NavigationRepository navigationRepository = this.this$0;
            NavigationRepository$isGesturalMode$1$$ExternalSyntheticLambda0 navigationRepository$isGesturalMode$1$$ExternalSyntheticLambda0 = new NavigationRepository$isGesturalMode$1$$ExternalSyntheticLambda0();
            navigationRepository$isGesturalMode$1$$ExternalSyntheticLambda0.f$0 = navigationRepository;
            navigationRepository$isGesturalMode$1$$ExternalSyntheticLambda0.f$1 = navigationRepository$isGesturalMode$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.I$0 = iAddListener;
            this.label = 1;
            if (ProduceKt.awaitClose(producerCoroutine, navigationRepository$isGesturalMode$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
