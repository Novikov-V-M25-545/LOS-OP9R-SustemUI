package com.android.systemui.biometrics;

import android.database.ContentObserver;
import android.provider.Settings;
import com.android.systemui.util.settings.SecureSettingsImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class FingerprintInteractiveToAuthProviderImpl$enabledForCurrentUser$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $currentUserId;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ FingerprintInteractiveToAuthProviderImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.FingerprintInteractiveToAuthProviderImpl$enabledForCurrentUser$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function0 {
        public /* synthetic */ FingerprintInteractiveToAuthProviderImpl$enabledForCurrentUser$1$1$callback$1 $callback;
        public /* synthetic */ FingerprintInteractiveToAuthProviderImpl this$0;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            this.this$0.secureSettings.unregisterContentObserverSync(this.$callback);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FingerprintInteractiveToAuthProviderImpl$enabledForCurrentUser$1$1(FingerprintInteractiveToAuthProviderImpl fingerprintInteractiveToAuthProviderImpl, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = fingerprintInteractiveToAuthProviderImpl;
        this.$currentUserId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FingerprintInteractiveToAuthProviderImpl$enabledForCurrentUser$1$1 fingerprintInteractiveToAuthProviderImpl$enabledForCurrentUser$1$1 = new FingerprintInteractiveToAuthProviderImpl$enabledForCurrentUser$1$1(this.this$0, this.$currentUserId, continuation);
        fingerprintInteractiveToAuthProviderImpl$enabledForCurrentUser$1$1.L$0 = obj;
        return fingerprintInteractiveToAuthProviderImpl$enabledForCurrentUser$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FingerprintInteractiveToAuthProviderImpl$enabledForCurrentUser$1$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.database.ContentObserver, com.android.systemui.biometrics.FingerprintInteractiveToAuthProviderImpl$enabledForCurrentUser$1$1$callback$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final FingerprintInteractiveToAuthProviderImpl fingerprintInteractiveToAuthProviderImpl = this.this$0;
            final int i2 = this.$currentUserId;
            ?? r6 = new ContentObserver() { // from class: com.android.systemui.biometrics.FingerprintInteractiveToAuthProviderImpl$enabledForCurrentUser$1$1$callback$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null);
                }

                @Override // android.database.ContentObserver
                public final void onChange(boolean z) {
                    ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(Boolean.valueOf(fingerprintInteractiveToAuthProviderImpl.isEnabled(i2)));
                }
            };
            SecureSettingsImpl secureSettingsImpl = (SecureSettingsImpl) this.this$0.secureSettings;
            secureSettingsImpl.getClass();
            secureSettingsImpl.registerContentObserverSync(Settings.Secure.getUriFor("sfps_performant_auth_enabled_v2"), true, r6);
            ProducerCoroutine producerCoroutine = (ProducerCoroutine) producerScope;
            producerCoroutine.mo2676trySendJP2dKIU(Boolean.valueOf(this.this$0.isEnabled(this.$currentUserId)));
            FingerprintInteractiveToAuthProviderImpl fingerprintInteractiveToAuthProviderImpl2 = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = fingerprintInteractiveToAuthProviderImpl2;
            anonymousClass1.$callback = r6;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerCoroutine, anonymousClass1, this) == coroutineSingletons) {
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
