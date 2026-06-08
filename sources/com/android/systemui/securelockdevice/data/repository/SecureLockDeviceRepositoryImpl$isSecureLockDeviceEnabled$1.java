package com.android.systemui.securelockdevice.data.repository;

import android.security.authenticationpolicy.AuthenticationPolicyManager;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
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
final class SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ AuthenticationPolicyManager $authenticationPolicyManager;
    final /* synthetic */ Executor $backgroundExecutor;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1(AuthenticationPolicyManager authenticationPolicyManager, Executor executor, Continuation continuation) {
        super(2, continuation);
        this.$authenticationPolicyManager = authenticationPolicyManager;
        this.$backgroundExecutor = executor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1 secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1 = new SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1(this.$authenticationPolicyManager, this.$backgroundExecutor, continuation);
        secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1.L$0 = obj;
        return secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda0 secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda0 = new SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda0();
            secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda0.f$0 = producerScope;
            VarHandle.storeStoreFence();
            SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1 secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1 = new SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1();
            secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1.$updateSecureLockDeviceEnabledState = secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda0.invoke(Boolean.FALSE);
            AuthenticationPolicyManager authenticationPolicyManager = this.$authenticationPolicyManager;
            if (authenticationPolicyManager != null) {
                authenticationPolicyManager.registerSecureLockDeviceStatusListener(this.$backgroundExecutor, secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1);
            }
            AuthenticationPolicyManager authenticationPolicyManager2 = this.$authenticationPolicyManager;
            SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda1 secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda1 = new SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda1();
            secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda1.f$0 = authenticationPolicyManager2;
            secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda1.f$1 = secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda1, this) == coroutineSingletons) {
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
