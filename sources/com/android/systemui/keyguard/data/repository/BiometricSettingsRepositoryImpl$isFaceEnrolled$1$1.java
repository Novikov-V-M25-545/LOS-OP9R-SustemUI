package com.android.systemui.keyguard.data.repository;

import android.util.Log;
import com.android.systemui.biometrics.AuthController;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ AuthController $authController;
    final /* synthetic */ int $selectedUserId;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function0 {
        public /* synthetic */ AuthController $authController;
        public /* synthetic */ AuthController.Callback $callback;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            switch (this.$r8$classId) {
                case 0:
                    this.$authController.removeCallback((BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1$callback$1) this.$callback);
                    break;
                default:
                    this.$authController.removeCallback((BiometricSettingsRepositoryImpl$isFingerprintEnrolled$1$1$callback$1) this.$callback);
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1(AuthController authController, int i, Continuation continuation) {
        super(2, continuation);
        this.$authController = authController;
        this.$selectedUserId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1 biometricSettingsRepositoryImpl$isFaceEnrolled$1$1 = new BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1(this.$authController, this.$selectedUserId, continuation);
        biometricSettingsRepositoryImpl$isFaceEnrolled$1$1.L$0 = obj;
        return biometricSettingsRepositoryImpl$isFaceEnrolled$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AuthController authController = this.$authController;
            int i2 = this.$selectedUserId;
            BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1$callback$1 biometricSettingsRepositoryImpl$isFaceEnrolled$1$1$callback$1 = new BiometricSettingsRepositoryImpl$isFaceEnrolled$1$1$callback$1();
            biometricSettingsRepositoryImpl$isFaceEnrolled$1$1$callback$1.$$this$callbackFlow = producerScope;
            biometricSettingsRepositoryImpl$isFaceEnrolled$1$1$callback$1.$authController = authController;
            biometricSettingsRepositoryImpl$isFaceEnrolled$1$1$callback$1.$selectedUserId = i2;
            VarHandle.storeStoreFence();
            authController.addCallback(biometricSettingsRepositoryImpl$isFaceEnrolled$1$1$callback$1);
            AuthController authController2 = this.$authController;
            int i3 = 0;
            Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(Boolean.valueOf(authController2.mFaceProps == null ? false : authController2.mFaceEnrolledForUser.get(this.$selectedUserId)));
            if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                Log.e("BiometricsRepositoryImpl", "Failed to send Initial value of face auth enrollment - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
            }
            AuthController authController3 = this.$authController;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(i3);
            anonymousClass1.$authController = authController3;
            anonymousClass1.$callback = biometricSettingsRepositoryImpl$isFaceEnrolled$1$1$callback$1;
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
