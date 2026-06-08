package com.android.systemui.keyguard.data.repository;

import android.util.Log;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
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
final class BiometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ AuthController $authController;
    final /* synthetic */ int $currentUserId;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1(AuthController authController, int i, Continuation continuation) {
        super(2, continuation);
        this.$authController = authController;
        this.$currentUserId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BiometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1 biometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1 = new BiometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1(this.$authController, this.$currentUserId, continuation);
        biometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1.L$0 = obj;
        return biometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BiometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int i2 = this.$currentUserId;
            BiometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1$callback$1 biometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1$callback$1 = new BiometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1$callback$1();
            biometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1$callback$1.$currentUserId = i2;
            biometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1$callback$1.$$this$callbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.$authController.addCallback(biometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1$callback$1);
            AuthController authController = this.$authController;
            int i3 = this.$currentUserId;
            Boolean bool = (Boolean) ((HashMap) authController.mFpEnrolledForUser).getOrDefault(Integer.valueOf(i3), Boolean.FALSE);
            bool.booleanValue();
            Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(bool);
            if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                Log.e("BiometricsRepositoryImpl", "Failed to send Initial value of fingerprint enrollment - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
            }
            AuthController authController2 = this.$authController;
            BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1.AnonymousClass1 anonymousClass1 = new BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1.AnonymousClass1(1);
            anonymousClass1.$authController = authController2;
            anonymousClass1.$callback = biometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, anonymousClass1, this) == coroutineSingletons) {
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
