package com.android.settingslib.wifi;

import android.net.wifi.WifiManager;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class WifiUtils$Companion$queryWepAllowed$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ WifiManager $this_queryWepAllowed;
    int I$0;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WifiUtils$Companion$queryWepAllowed$2(WifiManager wifiManager, Continuation continuation) {
        super(2, continuation);
        this.$this_queryWepAllowed = wifiManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WifiUtils$Companion$queryWepAllowed$2(this.$this_queryWepAllowed, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WifiUtils$Companion$queryWepAllowed$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        WifiManager wifiManager = this.$this_queryWepAllowed;
        this.L$0 = wifiManager;
        this.I$0 = 0;
        this.label = 1;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
        cancellableContinuationImpl.initCancellability();
        Executor executorAsExecutor = ExecutorsKt.asExecutor(Dispatchers.Default);
        WifiUtils$Companion$queryWepAllowed$2$1$1 wifiUtils$Companion$queryWepAllowed$2$1$1 = new WifiUtils$Companion$queryWepAllowed$2$1$1();
        wifiUtils$Companion$queryWepAllowed$2$1$1.$continuation = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        wifiManager.queryWepAllowed(executorAsExecutor, wifiUtils$Companion$queryWepAllowed$2$1$1);
        Object result = cancellableContinuationImpl.getResult();
        return result == coroutineSingletons ? coroutineSingletons : result;
    }
}
