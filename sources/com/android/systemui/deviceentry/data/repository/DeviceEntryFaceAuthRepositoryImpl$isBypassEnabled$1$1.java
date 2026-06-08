package com.android.systemui.deviceentry.data.repository;

import android.util.Log;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ KeyguardBypassController $it;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1(KeyguardBypassController keyguardBypassController, Continuation continuation) {
        super(2, continuation);
        this.$it = keyguardBypassController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1 deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1 = new DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1(this.$it, continuation);
        deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1.L$0 = obj;
        return deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$callback$1 deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$callback$1 = new DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$callback$1();
            deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.$it.registerOnBypassStateChangedListener(deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$callback$1);
            Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(Boolean.valueOf(this.$it.getBypassEnabled()));
            if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                Log.e("DeviceEntryFaceAuthRepository", "Failed to send BypassStateChanged - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
            }
            KeyguardBypassController keyguardBypassController = this.$it;
            DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$$ExternalSyntheticLambda0 deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$$ExternalSyntheticLambda0 = new DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$$ExternalSyntheticLambda0();
            deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$$ExternalSyntheticLambda0.f$0 = keyguardBypassController;
            deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$$ExternalSyntheticLambda0.f$1 = deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
