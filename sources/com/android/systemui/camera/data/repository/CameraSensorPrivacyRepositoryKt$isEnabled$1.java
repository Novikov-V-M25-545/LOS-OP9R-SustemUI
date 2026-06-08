package com.android.systemui.camera.data.repository;

import android.hardware.SensorPrivacyManager;
import android.os.UserHandle;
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
final class CameraSensorPrivacyRepositoryKt$isEnabled$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SensorPrivacyManager $this_isEnabled;
    final /* synthetic */ UserHandle $userHandle;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraSensorPrivacyRepositoryKt$isEnabled$1(SensorPrivacyManager sensorPrivacyManager, UserHandle userHandle, Continuation continuation) {
        super(2, continuation);
        this.$this_isEnabled = sensorPrivacyManager;
        this.$userHandle = userHandle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CameraSensorPrivacyRepositoryKt$isEnabled$1 cameraSensorPrivacyRepositoryKt$isEnabled$1 = new CameraSensorPrivacyRepositoryKt$isEnabled$1(this.$this_isEnabled, this.$userHandle, continuation);
        cameraSensorPrivacyRepositoryKt$isEnabled$1.L$0 = obj;
        return cameraSensorPrivacyRepositoryKt$isEnabled$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CameraSensorPrivacyRepositoryKt$isEnabled$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CameraSensorPrivacyRepositoryKt$isEnabled$1$privacyCallback$1 cameraSensorPrivacyRepositoryKt$isEnabled$1$privacyCallback$1 = new CameraSensorPrivacyRepositoryKt$isEnabled$1$privacyCallback$1();
            cameraSensorPrivacyRepositoryKt$isEnabled$1$privacyCallback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.$this_isEnabled.addSensorPrivacyListener(2, this.$userHandle.getIdentifier(), cameraSensorPrivacyRepositoryKt$isEnabled$1$privacyCallback$1);
            SensorPrivacyManager sensorPrivacyManager = this.$this_isEnabled;
            CameraSensorPrivacyRepositoryKt$isEnabled$1$$ExternalSyntheticLambda0 cameraSensorPrivacyRepositoryKt$isEnabled$1$$ExternalSyntheticLambda0 = new CameraSensorPrivacyRepositoryKt$isEnabled$1$$ExternalSyntheticLambda0();
            cameraSensorPrivacyRepositoryKt$isEnabled$1$$ExternalSyntheticLambda0.f$0 = sensorPrivacyManager;
            cameraSensorPrivacyRepositoryKt$isEnabled$1$$ExternalSyntheticLambda0.f$1 = cameraSensorPrivacyRepositoryKt$isEnabled$1$privacyCallback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, cameraSensorPrivacyRepositoryKt$isEnabled$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
