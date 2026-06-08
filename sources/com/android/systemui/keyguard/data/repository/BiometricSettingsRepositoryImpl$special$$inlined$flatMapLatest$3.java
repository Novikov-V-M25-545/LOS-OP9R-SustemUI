package com.android.systemui.keyguard.data.repository;

import android.content.pm.UserInfo;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$3 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BiometricSettingsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$3(BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = biometricSettingsRepositoryImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$3 biometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$3 = new BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$3(this.this$0, (Continuation) obj3);
        biometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$3.L$0 = (FlowCollector) obj;
        biometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$3.L$1 = obj2;
        return biometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl = this.this$0;
        ReadonlyStateFlow readonlyStateFlow = biometricSettingsRepositoryImpl.areBiometricsEnabledForDeviceEntryFromUserSetting;
        this.L$0 = null;
        this.L$1 = null;
        this.label = 1;
        FlowKt.ensureActive(flowCollector);
        BiometricSettingsRepositoryImpl$isFingerprintEnabledForCurrentUser$lambda$8$$inlined$map$1$2 biometricSettingsRepositoryImpl$isFingerprintEnabledForCurrentUser$lambda$8$$inlined$map$1$2 = new BiometricSettingsRepositoryImpl$isFingerprintEnabledForCurrentUser$lambda$8$$inlined$map$1$2();
        biometricSettingsRepositoryImpl$isFingerprintEnabledForCurrentUser$lambda$8$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
        biometricSettingsRepositoryImpl$isFingerprintEnabledForCurrentUser$lambda$8$$inlined$map$1$2.this$0 = biometricSettingsRepositoryImpl;
        biometricSettingsRepositoryImpl$isFingerprintEnabledForCurrentUser$lambda$8$$inlined$map$1$2.$userInfo$inlined = (UserInfo) obj2;
        VarHandle.storeStoreFence();
        Object objCollect = readonlyStateFlow.$$delegate_0.collect(biometricSettingsRepositoryImpl$isFingerprintEnabledForCurrentUser$lambda$8$$inlined$map$1$2, this);
        if (objCollect != coroutineSingletons) {
            objCollect = unit;
        }
        if (objCollect != coroutineSingletons) {
            objCollect = unit;
        }
        return objCollect == coroutineSingletons ? coroutineSingletons : unit;
    }
}
