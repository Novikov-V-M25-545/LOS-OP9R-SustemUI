package com.android.systemui.statusbar.pipeline.shared.data.repository;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityInputLogger;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityInputLogger$$ExternalSyntheticLambda0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ConnectivityRepositoryImpl$vcnSubId$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ ConnectivityInputLogger $logger;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectivityRepositoryImpl$vcnSubId$2(ConnectivityInputLogger connectivityInputLogger, Continuation continuation) {
        super(2, continuation);
        this.$logger = connectivityInputLogger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ConnectivityRepositoryImpl$vcnSubId$2 connectivityRepositoryImpl$vcnSubId$2 = new ConnectivityRepositoryImpl$vcnSubId$2(this.$logger, continuation);
        connectivityRepositoryImpl$vcnSubId$2.L$0 = obj;
        return connectivityRepositoryImpl$vcnSubId$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ConnectivityRepositoryImpl$vcnSubId$2 connectivityRepositoryImpl$vcnSubId$2 = (ConnectivityRepositoryImpl$vcnSubId$2) create((Integer) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        connectivityRepositoryImpl$vcnSubId$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer num = (Integer) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ConnectivityInputLogger connectivityInputLogger = this.$logger;
        int iIntValue = num != null ? num.intValue() : -2;
        LogBuffer logBuffer = connectivityInputLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("ConnectivityInputLogger", LogLevel.DEBUG, new ConnectivityInputLogger$$ExternalSyntheticLambda0(0), null);
        ((LogMessageImpl) logMessageObtain).int1 = iIntValue;
        logBuffer.commit(logMessageObtain);
        return Unit.INSTANCE;
    }
}
