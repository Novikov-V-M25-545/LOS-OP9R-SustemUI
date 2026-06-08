package com.android.systemui.qs.pipeline.data.repository;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.qs.pipeline.data.model.RestoreData;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger$$ExternalSyntheticLambda0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class QSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ QSPipelineLogger $logger;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$3(QSPipelineLogger qSPipelineLogger, Continuation continuation) {
        super(2, continuation);
        this.$logger = qSPipelineLogger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        QSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$3 qSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$3 = new QSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$3(this.$logger, continuation);
        qSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$3.L$0 = obj;
        return qSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        QSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$3 qSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$3 = (QSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$3) create((RestoreData) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        qSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$3.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RestoreData restoreData = (RestoreData) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        QSPipelineLogger qSPipelineLogger = this.$logger;
        int i = restoreData.userId;
        LogBuffer logBuffer = qSPipelineLogger.restoreLogBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("QSRestoreLog", LogLevel.DEBUG, new QSPipelineLogger$$ExternalSyntheticLambda0(7), null);
        ((LogMessageImpl) logMessageObtain).int1 = i;
        logBuffer.commit(logMessageObtain);
        return Unit.INSTANCE;
    }
}
