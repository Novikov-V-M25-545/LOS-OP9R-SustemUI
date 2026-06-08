package com.android.systemui.util.kotlin;

import com.android.systemui.statusbar.phone.ManagedProfileController;
import com.android.systemui.statusbar.phone.ManagedProfileControllerImpl;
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
/* JADX INFO: loaded from: classes2.dex */
final class ManagedProfileControllerExtKt$hasActiveWorkProfile$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ManagedProfileController $this_hasActiveWorkProfile;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManagedProfileControllerExtKt$hasActiveWorkProfile$1(ManagedProfileController managedProfileController, Continuation continuation) {
        super(2, continuation);
        this.$this_hasActiveWorkProfile = managedProfileController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ManagedProfileControllerExtKt$hasActiveWorkProfile$1 managedProfileControllerExtKt$hasActiveWorkProfile$1 = new ManagedProfileControllerExtKt$hasActiveWorkProfile$1(this.$this_hasActiveWorkProfile, continuation);
        managedProfileControllerExtKt$hasActiveWorkProfile$1.L$0 = obj;
        return managedProfileControllerExtKt$hasActiveWorkProfile$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ManagedProfileControllerExtKt$hasActiveWorkProfile$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ManagedProfileController managedProfileController = this.$this_hasActiveWorkProfile;
            ManagedProfileControllerExtKt$hasActiveWorkProfile$1$callback$1 managedProfileControllerExtKt$hasActiveWorkProfile$1$callback$1 = new ManagedProfileControllerExtKt$hasActiveWorkProfile$1$callback$1();
            managedProfileControllerExtKt$hasActiveWorkProfile$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            managedProfileControllerExtKt$hasActiveWorkProfile$1$callback$1.$this_hasActiveWorkProfile = managedProfileController;
            VarHandle.storeStoreFence();
            ((ManagedProfileControllerImpl) managedProfileController).addCallback(managedProfileControllerExtKt$hasActiveWorkProfile$1$callback$1);
            ManagedProfileController managedProfileController2 = this.$this_hasActiveWorkProfile;
            ManagedProfileControllerExtKt$hasActiveWorkProfile$1$$ExternalSyntheticLambda0 managedProfileControllerExtKt$hasActiveWorkProfile$1$$ExternalSyntheticLambda0 = new ManagedProfileControllerExtKt$hasActiveWorkProfile$1$$ExternalSyntheticLambda0();
            managedProfileControllerExtKt$hasActiveWorkProfile$1$$ExternalSyntheticLambda0.f$0 = managedProfileController2;
            managedProfileControllerExtKt$hasActiveWorkProfile$1$$ExternalSyntheticLambda0.f$1 = managedProfileControllerExtKt$hasActiveWorkProfile$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, managedProfileControllerExtKt$hasActiveWorkProfile$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
