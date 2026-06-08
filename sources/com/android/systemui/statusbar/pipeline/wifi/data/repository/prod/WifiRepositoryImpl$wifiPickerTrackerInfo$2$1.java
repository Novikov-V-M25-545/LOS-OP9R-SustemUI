package com.android.systemui.statusbar.pipeline.wifi.data.repository.prod;

import android.content.Context;
import com.android.wifitrackerlib.WifiPickerTracker;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class WifiRepositoryImpl$wifiPickerTrackerInfo$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $applicationContext;
    final /* synthetic */ Ref$ObjectRef $current;
    final /* synthetic */ WifiRepositoryImpl $this_run;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WifiRepositoryImpl$wifiPickerTrackerInfo$2$1(WifiRepositoryImpl wifiRepositoryImpl, Context context, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
        super(2, continuation);
        this.$this_run = wifiRepositoryImpl;
        this.$applicationContext = context;
        this.$current = ref$ObjectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WifiRepositoryImpl$wifiPickerTrackerInfo$2$1 wifiRepositoryImpl$wifiPickerTrackerInfo$2$1 = new WifiRepositoryImpl$wifiPickerTrackerInfo$2$1(this.$this_run, this.$applicationContext, this.$current, continuation);
        wifiRepositoryImpl$wifiPickerTrackerInfo$2$1.L$0 = obj;
        return wifiRepositoryImpl$wifiPickerTrackerInfo$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WifiRepositoryImpl$wifiPickerTrackerInfo$2$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            WifiRepositoryImpl wifiRepositoryImpl = this.$this_run;
            Ref$ObjectRef ref$ObjectRef = this.$current;
            WifiRepositoryImpl$wifiPickerTrackerInfo$2$1$callback$1 wifiRepositoryImpl$wifiPickerTrackerInfo$2$1$callback$1 = new WifiRepositoryImpl$wifiPickerTrackerInfo$2$1$callback$1();
            wifiRepositoryImpl$wifiPickerTrackerInfo$2$1$callback$1.$this_run = wifiRepositoryImpl;
            wifiRepositoryImpl$wifiPickerTrackerInfo$2$1$callback$1.$current = ref$ObjectRef;
            wifiRepositoryImpl$wifiPickerTrackerInfo$2$1$callback$1.$$this$callbackFlow = producerScope;
            VarHandle.storeStoreFence();
            WifiPickerTracker wifiPickerTrackerCreate = wifiRepositoryImpl.wifiPickerTrackerFactory.create(wifiRepositoryImpl.lifecycle, wifiRepositoryImpl$wifiPickerTrackerInfo$2$1$callback$1, "WifiRepository");
            if (wifiPickerTrackerCreate != null) {
                wifiPickerTrackerCreate.mIsScanningDisabled = true;
                wifiPickerTrackerCreate.mInjector.mIsVerboseLoggingDisabledByClient = true;
            }
            wifiRepositoryImpl.wifiPickerTracker = wifiPickerTrackerCreate;
            WifiRepositoryImpl wifiRepositoryImpl2 = this.$this_run;
            Executor executor = wifiRepositoryImpl2.mainExecutor;
            WifiRepositoryImpl$lifecycle$1$2 wifiRepositoryImpl$lifecycle$1$2 = new WifiRepositoryImpl$lifecycle$1$2(1);
            wifiRepositoryImpl$lifecycle$1$2.$it = wifiRepositoryImpl2;
            VarHandle.storeStoreFence();
            executor.execute(wifiRepositoryImpl$lifecycle$1$2);
            WifiRepositoryImpl wifiRepositoryImpl3 = this.$this_run;
            WifiRepositoryImpl$wifiPickerTrackerInfo$2$1$$ExternalSyntheticLambda0 wifiRepositoryImpl$wifiPickerTrackerInfo$2$1$$ExternalSyntheticLambda0 = new WifiRepositoryImpl$wifiPickerTrackerInfo$2$1$$ExternalSyntheticLambda0();
            wifiRepositoryImpl$wifiPickerTrackerInfo$2$1$$ExternalSyntheticLambda0.f$0 = wifiRepositoryImpl3;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, wifiRepositoryImpl$wifiPickerTrackerInfo$2$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
