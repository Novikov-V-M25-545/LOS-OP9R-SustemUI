package com.android.systemui.keyguard.data.repository;

import com.android.keyguard.logging.TrustRepositoryLogger$$ExternalSyntheticLambda0;
import com.android.systemui.keyguard.shared.model.ActiveUnlockModel;
import com.android.systemui.keyguard.shared.model.TrustManagedModel;
import com.android.systemui.keyguard.shared.model.TrustModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class TrustRepositoryImpl$trust$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TrustRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrustRepositoryImpl$trust$2(TrustRepositoryImpl trustRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = trustRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TrustRepositoryImpl$trust$2 trustRepositoryImpl$trust$2 = new TrustRepositoryImpl$trust$2(this.this$0, continuation);
        trustRepositoryImpl$trust$2.L$0 = obj;
        return trustRepositoryImpl$trust$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TrustRepositoryImpl$trust$2 trustRepositoryImpl$trust$2 = (TrustRepositoryImpl$trust$2) create(obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        trustRepositoryImpl$trust$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2 = this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (obj2 instanceof TrustModel) {
            Map map = this.this$0.latestTrustModelForUser;
            TrustModel trustModel = (TrustModel) obj2;
            int i = trustModel.userId;
            map.put(new Integer(i), obj2);
            LogBuffer logBuffer = this.this$0.logger.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("TrustRepositoryLog", LogLevel.DEBUG, new TrustRepositoryLogger$$ExternalSyntheticLambda0(5), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.int1 = i;
            logMessageImpl.bool1 = trustModel.isTrusted;
            logBuffer.commit(logMessageObtain);
        } else if (obj2 instanceof ActiveUnlockModel) {
            Map map2 = this.this$0.activeUnlockRunningForUser;
            ActiveUnlockModel activeUnlockModel = (ActiveUnlockModel) obj2;
            int i2 = activeUnlockModel.userId;
            map2.put(new Integer(i2), obj2);
            LogBuffer logBuffer2 = this.this$0.logger.logBuffer;
            LogMessage logMessageObtain2 = logBuffer2.obtain("TrustRepositoryLog", LogLevel.DEBUG, new TrustRepositoryLogger$$ExternalSyntheticLambda0(2), null);
            LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
            logMessageImpl2.int1 = i2;
            logMessageImpl2.bool1 = activeUnlockModel.isRunning;
            logBuffer2.commit(logMessageObtain2);
        } else if (obj2 instanceof TrustManagedModel) {
            Map map3 = this.this$0.trustManagedForUser;
            TrustManagedModel trustManagedModel = (TrustManagedModel) obj2;
            int i3 = trustManagedModel.userId;
            map3.put(new Integer(i3), obj2);
            LogBuffer logBuffer3 = this.this$0.logger.logBuffer;
            LogMessage logMessageObtain3 = logBuffer3.obtain("TrustRepositoryLog", LogLevel.DEBUG, new TrustRepositoryLogger$$ExternalSyntheticLambda0(0), null);
            LogMessageImpl logMessageImpl3 = (LogMessageImpl) logMessageObtain3;
            logMessageImpl3.bool1 = trustManagedModel.isTrustManaged;
            logMessageImpl3.int1 = i3;
            logBuffer3.commit(logMessageObtain3);
        }
        return Unit.INSTANCE;
    }
}
