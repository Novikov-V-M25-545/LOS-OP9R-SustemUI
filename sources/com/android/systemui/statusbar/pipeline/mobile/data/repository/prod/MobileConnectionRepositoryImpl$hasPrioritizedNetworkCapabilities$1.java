package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.net.ConnectivityManager;
import android.net.Network;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticLambda0;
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
final class MobileConnectionRepositoryImpl$hasPrioritizedNetworkCapabilities$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ConnectivityManager $connectivityManager;
    final /* synthetic */ MobileInputLogger $logger;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MobileConnectionRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileConnectionRepositoryImpl$hasPrioritizedNetworkCapabilities$1(ConnectivityManager connectivityManager, MobileConnectionRepositoryImpl mobileConnectionRepositoryImpl, MobileInputLogger mobileInputLogger, Continuation continuation) {
        super(2, continuation);
        this.$connectivityManager = connectivityManager;
        this.this$0 = mobileConnectionRepositoryImpl;
        this.$logger = mobileInputLogger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MobileConnectionRepositoryImpl$hasPrioritizedNetworkCapabilities$1 mobileConnectionRepositoryImpl$hasPrioritizedNetworkCapabilities$1 = new MobileConnectionRepositoryImpl$hasPrioritizedNetworkCapabilities$1(this.$connectivityManager, this.this$0, this.$logger, continuation);
        mobileConnectionRepositoryImpl$hasPrioritizedNetworkCapabilities$1.L$0 = obj;
        return mobileConnectionRepositoryImpl$hasPrioritizedNetworkCapabilities$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MobileConnectionRepositoryImpl$hasPrioritizedNetworkCapabilities$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final MobileInputLogger mobileInputLogger = this.$logger;
            ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$hasPrioritizedNetworkCapabilities$1$callback$1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onAvailable(Network network) {
                    MobileInputLogger mobileInputLogger2 = mobileInputLogger;
                    int netId = network.getNetId();
                    LogBuffer logBuffer = mobileInputLogger2.buffer;
                    LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", LogLevel.INFO, new MobileInputLogger$$ExternalSyntheticLambda0(7), null);
                    ((LogMessageImpl) logMessageObtain).int1 = netId;
                    logBuffer.commit(logMessageObtain);
                    ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(Boolean.TRUE);
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onLost(Network network) {
                    MobileInputLogger mobileInputLogger2 = mobileInputLogger;
                    int netId = network.getNetId();
                    LogBuffer logBuffer = mobileInputLogger2.buffer;
                    LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", LogLevel.INFO, new MobileInputLogger$$ExternalSyntheticLambda0(15), null);
                    ((LogMessageImpl) logMessageObtain).int1 = netId;
                    logBuffer.commit(logMessageObtain);
                    ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(Boolean.FALSE);
                }
            };
            this.$connectivityManager.registerNetworkCallback(this.this$0.networkSliceRequest, networkCallback);
            ConnectivityManager connectivityManager = this.$connectivityManager;
            MobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0 mobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0 = new MobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0(2);
            mobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0.f$0 = connectivityManager;
            mobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0.f$1 = networkCallback;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, mobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
