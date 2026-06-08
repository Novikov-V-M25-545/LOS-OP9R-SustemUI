package com.android.systemui.statusbar.disableflags.data.repository;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.disableflags.DisableFlagsLogger;
import com.android.systemui.statusbar.disableflags.shared.model.DisableFlagsModel;
import com.android.systemui.statusbar.disableflags.shared.model.DisableFlagsModel$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class DisableFlagsRepositoryImpl$disableFlags$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DisableFlagsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisableFlagsRepositoryImpl$disableFlags$2(DisableFlagsRepositoryImpl disableFlagsRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = disableFlagsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DisableFlagsRepositoryImpl$disableFlags$2 disableFlagsRepositoryImpl$disableFlags$2 = new DisableFlagsRepositoryImpl$disableFlags$2(this.this$0, continuation);
        disableFlagsRepositoryImpl$disableFlags$2.L$0 = obj;
        return disableFlagsRepositoryImpl$disableFlags$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        DisableFlagsRepositoryImpl$disableFlags$2 disableFlagsRepositoryImpl$disableFlags$2 = (DisableFlagsRepositoryImpl$disableFlags$2) create((DisableFlagsModel) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        disableFlagsRepositoryImpl$disableFlags$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DisableFlagsModel disableFlagsModel = (DisableFlagsModel) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        DisableFlagsRepositoryImpl disableFlagsRepositoryImpl = this.this$0;
        LogBuffer logBuffer = disableFlagsRepositoryImpl.logBuffer;
        DisableFlagsLogger disableFlagsLogger = disableFlagsRepositoryImpl.disableFlagsLogger;
        disableFlagsModel.getClass();
        LogLevel logLevel = LogLevel.INFO;
        DisableFlagsModel$$ExternalSyntheticLambda0 disableFlagsModel$$ExternalSyntheticLambda0 = new DisableFlagsModel$$ExternalSyntheticLambda0();
        disableFlagsModel$$ExternalSyntheticLambda0.f$0 = disableFlagsLogger;
        VarHandle.storeStoreFence();
        LogMessage logMessageObtain = logBuffer.obtain("DisableFlagsModel", logLevel, disableFlagsModel$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = disableFlagsModel.disable1;
        logMessageImpl.int2 = disableFlagsModel.disable2;
        logBuffer.commit(logMessageObtain);
        return Unit.INSTANCE;
    }
}
